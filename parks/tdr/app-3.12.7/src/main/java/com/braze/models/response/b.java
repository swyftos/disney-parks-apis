package com.braze.models.response;

import com.braze.requests.o;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f24321b;

    public b(String str, o originalRequest) {
        C4448t.f(originalRequest, "originalRequest");
        this.f24320a = str;
        this.f24321b = originalRequest;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.f24320a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return C4448t.a(this.f24320a, bVar.f24320a) && C4448t.a(this.f24321b, bVar.f24321b);
    }

    public final int hashCode() {
        String str = this.f24320a;
        return this.f24321b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "BasicResponseError(errorMessage=" + this.f24320a + ", originalRequest=" + this.f24321b + ")";
    }
}
