package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.models.k f23941b;

    public e0(String campaignId, com.braze.models.k pushClickEvent) {
        C4448t.f(campaignId, "campaignId");
        C4448t.f(pushClickEvent, "pushClickEvent");
        this.f23940a = campaignId;
        this.f23941b = pushClickEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e0)) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return C4448t.a(this.f23940a, e0Var.f23940a) && C4448t.a(this.f23941b, e0Var.f23941b);
    }

    public final int hashCode() {
        return this.f23941b.hashCode() + (this.f23940a.hashCode() * 31);
    }

    public final String toString() {
        return "TriggerEligiblePushClickEvent(campaignId=" + this.f23940a + ", pushClickEvent=" + this.f23941b + ")";
    }
}
