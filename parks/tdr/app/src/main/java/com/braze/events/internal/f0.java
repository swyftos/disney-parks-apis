package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.events.d f14465a;

    public f0(com.braze.triggers.events.d dVar) {
        kotlin.jvm.internal.t.f(dVar, "triggerEvent");
        this.f14465a = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f0) && kotlin.jvm.internal.t.a(this.f14465a, ((f0) obj).f14465a);
    }

    public final int hashCode() {
        return this.f14465a.hashCode();
    }

    public final String toString() {
        return "TriggerEventEvent(triggerEvent=" + this.f14465a + ")";
    }
}
