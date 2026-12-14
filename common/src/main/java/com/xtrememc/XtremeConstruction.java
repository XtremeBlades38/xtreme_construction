package com.xtrememc;

import com.xtrememc.modblocks.Modblocks;
import com.xtrememc.moditems.Moditems;
import com.xtrememc.modtabs.Modtabs;

public final class XtremeConstruction {
    public static final String MOD_ID = "xtreme_construction";

    public static void init() {
        // Write common init code here.
        Modtabs.register();

        Modblocks.register();
    }
}
