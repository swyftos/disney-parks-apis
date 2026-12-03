package com.braze.managers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f14750b;

    public w0(String str, long j5) {
        kotlin.jvm.internal.t.f(str, "id");
        this.f14749a = str;
        this.f14750b = j5;
    }

    public final String a() {
        return this.f14749a;
    }

    public final long b() {
        return this.f14750b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return kotlin.jvm.internal.t.a(this.f14749a, w0Var.f14749a) && this.f14750b == w0Var.f14750b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f14750b) + (this.f14749a.hashCode() * 31);
    }

    public final String toString() {
        return "CampaignData(id=" + this.f14749a + ", timestamp=" + this.f14750b + ")";
    }
}
