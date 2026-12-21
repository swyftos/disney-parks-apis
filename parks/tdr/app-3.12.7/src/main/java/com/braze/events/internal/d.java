package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.models.response.m f23927a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.braze.models.response.m f23928b;

    public d(com.braze.models.response.m oldConfig, com.braze.models.response.m newConfig) {
        C4448t.f(oldConfig, "oldConfig");
        C4448t.f(newConfig, "newConfig");
        this.f23927a = oldConfig;
        this.f23928b = newConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return C4448t.a(this.f23927a, dVar.f23927a) && C4448t.a(this.f23928b, dVar.f23928b);
    }

    public final int hashCode() {
        return this.f23928b.hashCode() + (this.f23927a.hashCode() * 31);
    }

    public final String toString() {
        return "ConfigChangeEvent(oldConfig=" + this.f23927a + ", newConfig=" + this.f23928b + ")";
    }
}
