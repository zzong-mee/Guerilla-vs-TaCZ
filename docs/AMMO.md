# Rifleman ammunition prototype

The supplied TaCZ 26.3 R1-hotfix3 bytecode confirms that non-player living entities check and consume ammunition, and that AbstractGunItem.canReload supports dummy ammunition when enabled by the item. The AK47 data specifies 30 rounds and 7.62x39 ammunition.

New NPC weapons receive 29 magazine rounds plus one chambered round and 120 dummy reserve rounds. Existing equipped guns are not refilled on goal restart. TaCZ controls reload timing and consumption; the adapter polls reload state and stops firing when the reserve and chamber are empty. Main-hand drop chance is set to zero through the vanilla mob API. Looting and other mods' drop hooks are not verified. A missing weapon can still be recreated by the existing first-attack provisioning path; this is not a fully persistent equipment issuance system.

Compile and test dummy-ammo activation, reserve decrement, reload completion, save/reload persistence, disarming, and equipment drops including Looting before release. No runtime tests have been performed.