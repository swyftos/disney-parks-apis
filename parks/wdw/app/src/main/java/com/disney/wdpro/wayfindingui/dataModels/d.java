package com.disney.wdpro.wayfindingui.dataModels;

import android.content.Context;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.wayfinding.model.f;
import r90.g;
import r90.i;

/* JADX INFO: loaded from: classes30.dex */
public enum d {
    WALKING(f.WALKING, i.icon_walking),
    BUS(f.BUS, i.icon_bus),
    MONORAIL(f.MONORAIL, i.icon_monorail),
    FERRY(f.FERRY, i.icon_boat),
    SKYLINER(f.SKYLINER, i.icon_skyliner),
    DEFAULT(f.DEFAULT, i.icon_walking);

    private final int iconResource;
    private final f transportType;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType;

        static {
            int[] iArr = new int[d.values().length];
            $SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType = iArr;
            try {
                iArr[d.WALKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType[d.BUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType[d.MONORAIL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType[d.FERRY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType[d.SKYLINER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    d(f fVar, int i) {
        this.transportType = fVar;
        this.iconResource = i;
    }

    public static d getTravelType(String str) {
        if (str != null) {
            for (d dVar : values()) {
                if (dVar.transportType.toString().equalsIgnoreCase(str)) {
                    return dVar;
                }
            }
        }
        return DEFAULT;
    }

    public static boolean isWalkingType(String str) {
        return getTravelType(str) == WALKING;
    }

    public String getGlueTextAccessibilityName(Context context, l lVar) {
        int i = a.$SwitchMap$com$disney$wdpro$wayfindingui$dataModels$TravelType[ordinal()];
        if (i == 1) {
            return lVar.c(context.getString(i.cb_accessibility_tab_walking));
        }
        if (i == 2) {
            return lVar.c(context.getString(i.cb_accessibility_tab_bus));
        }
        if (i == 3) {
            return lVar.c(context.getString(i.cb_accessibility_tab_monorail));
        }
        if (i != 4) {
            return i != 5 ? "" : lVar.c(context.getString(i.cb_accessibility_tab_skyliner));
        }
        return lVar.c(context.getString(i.cb_accessibility_tab_ferry));
    }

    public int getIconResource() {
        return this.iconResource;
    }

    public int getTransportationFrequency() {
        if (this.transportType.equals(MONORAIL.transportType)) {
            return g.monorail_aprox_frequency;
        }
        return (this.transportType.equals(BUS.transportType) || this.transportType.equals(FERRY.transportType)) ? g.bus_ferry_aprox_frequency : g.default_aprox_frequency;
    }

    public String getTravelTypeName() {
        return this.transportType.toString();
    }

    public static boolean isWalkingType(com.disney.wdpro.wayfinding.model.d dVar) {
        return isWalkingType(dVar.m());
    }
}
