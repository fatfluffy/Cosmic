function execute(cmi, params) {
    cmi.message(`Hi ${cmi.getPlayer().getName()} (Level ${cmi.getPlayer().getLevel()})! This is an example command script.`);

    for (let i = 0; i < params.length; i++) {
        cmi.message(`Param ${i} = ${params[i]}`);
    }

    const msg = cmi.getFullMessage();
    cmi.message(msg);

    cmi.executeInternalCommand("warp", "910000000");
    cmi.message("You just ran the !warp command to Free Market.");

    cmi.gainItem(2340000, 1);
}