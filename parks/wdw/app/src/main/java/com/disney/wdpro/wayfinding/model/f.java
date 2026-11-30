package com.disney.wdpro.wayfinding.model;

/* JADX INFO: loaded from: classes30.dex */
public enum f {
    FERRY("ferry", true, false),
    BUS("bus", true, false),
    MONORAIL("monorail", true, false),
    WALKING("walking", false, true),
    SKYLINER("gondola_lift", true, false),
    DEFAULT("default", false, false);

    private String description;
    private boolean isTransit;
    private boolean isWalking;

    f(String str, boolean z, boolean z2) {
        this.description = str;
        this.isTransit = z;
        this.isWalking = z2;
    }

    public static f getTransportType(String str) {
        if (str != null) {
            for (f fVar : values()) {
                if (fVar.name().equalsIgnoreCase(str)) {
                    return fVar;
                }
            }
        }
        return DEFAULT;
    }

    public static f getTransportTypeByDescription(String str) {
        if (str != null) {
            for (f fVar : values()) {
                if (fVar.description.equalsIgnoreCase(str)) {
                    return fVar;
                }
            }
        }
        return DEFAULT;
    }

    public boolean isTransit() {
        return this.isTransit;
    }

    public boolean isWalking() {
        return this.isWalking;
    }
}
