"""Generate original 64x64 humanoid skin using only Python standard library."""
import pathlib, struct, zlib, random
W = H = 64
pixels = bytearray(W * H * 4)
seed = 71
def choose(palette):
    global seed
    seed = (seed * 1664525 + 1013904223) & 0xffffffff
    return palette[seed % len(palette)]
def rect(x,y,w,h,palette):
    for j in range(y,y+h):
        for i in range(x,x+w):
            c = choose(palette)
            p = (j*W+i)*4
            pixels[p:p+4] = bytes((*c,255))
olive = [(70,83,46),(83,95,53),(51,64,38),(100,105,62)]
cloth = [(42,48,38),(49,55,42),(56,61,46)]
vest = [(102,83,53),(116,94,60),(85,69,46)]
skin = [(171,132,96),(183,143,105)]
boots = [(30,31,29),(39,40,36)]
# Standard classic 64x64 UV layout, all six faces for each base limb.
def cube(x,y,w,d,h,palette):
    rect(x+d,y,w,d,palette)
    rect(x+d+w,y,w,d,palette)
    rect(x,y+d,d,h,palette)
    rect(x+d,y+d,w,h,palette)
    rect(x+d+w,y+d,d,h,palette)
    rect(x+2*d+w,y+d,w,h,palette)
cube(0,0,8,8,8,cloth)
rect(8,10,8,3,skin)
rect(9,11,2,1,[(220,218,190)])
rect(13,11,2,1,[(220,218,190)])
rect(10,11,1,1,boots)
rect(14,11,1,1,boots)
cube(16,16,8,4,12,olive)
rect(20,21,8,8,vest)
rect(21,24,2,3,cloth)
rect(25,24,2,3,cloth)
rect(20,30,8,2,boots)
for x,y in [(40,16),(32,48)]:
    cube(x,y,4,4,12,olive)
    rect(x,y+13,16,3,cloth)
for x,y in [(0,16),(16,48)]:
    cube(x,y,4,4,12,olive)
    rect(x,y+12,16,4,boots)
def chunk(kind,data):
    return struct.pack(">I",len(data))+kind+data+struct.pack(">I",zlib.crc32(kind+data)&0xffffffff)
raw=b"".join(b"\x00"+pixels[y*W*4:(y+1)*W*4] for y in range(H))
png=b"\x89PNG\r\n\x1a\n"+chunk(b"IHDR",struct.pack(">IIBBBBB",W,H,8,6,0,0,0))+chunk(b"IDAT",zlib.compress(raw))+chunk(b"IEND",b"")
out=pathlib.Path(__file__).resolve().parents[1]/"src/main/resources/assets/tacz_guerilla/textures/entity/guerrilla_rifleman.png"
out.parent.mkdir(parents=True,exist_ok=True)
out.write_bytes(png)
