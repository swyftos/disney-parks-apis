package com.braze.models.response;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24352a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24353b;

    public j(int i10, int i11) {
        this.f24352a = i10;
        this.f24353b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f24352a == jVar.f24352a && this.f24353b == jVar.f24353b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24353b) + (Integer.hashCode(this.f24352a) * 31);
    }

    public final String toString() {
        return "RateLimitEndpointConfig(capacity=" + this.f24352a + ", refillRate=" + this.f24353b + ")";
    }
}
