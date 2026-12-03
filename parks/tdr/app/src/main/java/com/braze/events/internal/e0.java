package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14462a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.models.k f14463b;

    public e0(String str, com.braze.models.k kVar) {
        kotlin.jvm.internal.t.f(str, "campaignId");
        kotlin.jvm.internal.t.f(kVar, "pushClickEvent");
        this.f14462a = str;
        this.f14463b = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return kotlin.jvm.internal.t.a(this.f14462a, e0Var.f14462a) && kotlin.jvm.internal.t.a(this.f14463b, e0Var.f14463b);
    }

    public final int hashCode() {
        return this.f14463b.hashCode() + (this.f14462a.hashCode() * 31);
    }

    public final String toString() {
        return "TriggerEligiblePushClickEvent(campaignId=" + this.f14462a + ", pushClickEvent=" + this.f14463b + ")";
    }
}
