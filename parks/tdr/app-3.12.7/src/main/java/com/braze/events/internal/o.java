package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.enums.e f23959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.enums.e f23960b;

    public o(com.braze.enums.e oldNetworkLevel, com.braze.enums.e newNetworkLevel) {
        C4448t.f(oldNetworkLevel, "oldNetworkLevel");
        C4448t.f(newNetworkLevel, "newNetworkLevel");
        this.f23959a = oldNetworkLevel;
        this.f23960b = newNetworkLevel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f23959a == oVar.f23959a && this.f23960b == oVar.f23960b;
    }

    public final int hashCode() {
        return this.f23960b.hashCode() + (this.f23959a.hashCode() * 31);
    }

    public final String toString() {
        return "NetworkLevelChangeEvent(oldNetworkLevel=" + this.f23959a + ", newNetworkLevel=" + this.f23960b + ")";
    }
}
