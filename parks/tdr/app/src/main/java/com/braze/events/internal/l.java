package com.braze.events.internal;

import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f14475a;

    public l(List list) {
        kotlin.jvm.internal.t.f(list, "geofencesList");
        this.f14475a = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && kotlin.jvm.internal.t.a(this.f14475a, ((l) obj).f14475a);
    }

    public final int hashCode() {
        return this.f14475a.hashCode();
    }

    public final String toString() {
        return "GeofencesReceivedEvent(geofencesList=" + this.f14475a + ")";
    }
}
