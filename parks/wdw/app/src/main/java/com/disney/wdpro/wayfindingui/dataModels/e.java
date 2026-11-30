package com.disney.wdpro.wayfindingui.dataModels;

import r90.i;

/* JADX INFO: loaded from: classes30.dex */
public enum e {
    FORWARD("continue", i.icon_wayfinding_forward),
    TURN_LEFT("turn-left", i.icon_wayfinding_turn_left),
    TURN_RIGHT("turn-right", i.icon_wayfinding_turn_right),
    TURN_SLIGHT_LEFT("turn-slight-left", i.icon_wayfinding_turn_slight_left),
    TURN_SLIGHT_RIGHT("turn-slight-right", i.icon_wayfinding_turn_slight_right),
    KEEP_LEFT("keep-left", i.icon_wayfinding_keep_left),
    KEEP_RIGHT("keep-right", i.icon_wayfinding_keep_right),
    TURN_SHARP_RIGHT("turn-sharp-right", i.icon_wayfinding_turn_sharp_right),
    TURN_SHARP_LEFT("turn-sharp-left", i.icon_wayfinding_turn_sharp_left),
    ROUNDABOUT_LEFT("roundabout-left", i.icon_wayfinding_roundabout_left),
    ROUNDABOUT_RIGHT("roundabout-right", i.icon_wayfinding_roundabout_right),
    FORK_LEFT("fork-left", i.icon_wayfinding_fork_left),
    FORK_RIGHT("fork-right", i.icon_wayfinding_fork_right),
    RAMP_LEFT("ramp-left", i.icon_wayfinding_ramp_left),
    RAMP_RIGHT("ramp-right", i.icon_wayfinding_ramp_right),
    U_TURN_LEFT("uturn-left", i.icon_wayfinding_u_turn_left),
    U_TURN_RIGHT("uturn-right", i.icon_wayfinding_u_turn_right),
    MERGE("merge", i.icon_wayfinding_merge);

    private int iconResource;
    private String maneuver;

    e(String str, int i) {
        this.iconResource = i;
        this.maneuver = str;
    }

    public int getIconResource() {
        return this.iconResource;
    }

    public String getManeuverName() {
        return this.maneuver;
    }
}
