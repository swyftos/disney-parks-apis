package com.braze.events.internal;

import java.util.List;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f23953a;

    public l(List geofencesList) {
        C4448t.f(geofencesList, "geofencesList");
        this.f23953a = geofencesList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && C4448t.a(this.f23953a, ((l) obj).f23953a);
    }

    public final int hashCode() {
        return this.f23953a.hashCode();
    }

    public final String toString() {
        return "GeofencesReceivedEvent(geofencesList=" + this.f23953a + ")";
    }
}
