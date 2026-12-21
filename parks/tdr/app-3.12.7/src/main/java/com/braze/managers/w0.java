package com.braze.managers;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f24228b;

    public w0(String id, long j10) {
        C4448t.f(id, "id");
        this.f24227a = id;
        this.f24228b = j10;
    }

    public final String a() {
        return this.f24227a;
    }

    public final long b() {
        return this.f24228b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return C4448t.a(this.f24227a, w0Var.f24227a) && this.f24228b == w0Var.f24228b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24228b) + (this.f24227a.hashCode() * 31);
    }

    public final String toString() {
        return "CampaignData(id=" + this.f24227a + ", timestamp=" + this.f24228b + ")";
    }
}
