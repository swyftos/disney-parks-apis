package com.braze.models.response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f14874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14875b;

    public j(int i5, int i6) {
        this.f14874a = i5;
        this.f14875b = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f14874a == jVar.f14874a && this.f14875b == jVar.f14875b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f14875b) + (Integer.hashCode(this.f14874a) * 31);
    }

    public final String toString() {
        return "RateLimitEndpointConfig(capacity=" + this.f14874a + ", refillRate=" + this.f14875b + ")";
    }
}
