package com.braze.models.response;

import com.braze.requests.o;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f24327b;

    public e(String str, o originalRequest) {
        C4448t.f(originalRequest, "originalRequest");
        this.f24326a = str;
        this.f24327b = originalRequest;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.f24326a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return C4448t.a(this.f24326a, eVar.f24326a) && C4448t.a(this.f24327b, eVar.f24327b);
    }

    public final int hashCode() {
        String str = this.f24326a;
        return this.f24327b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "InvalidApiKeyError(errorMessage=" + this.f24326a + ", originalRequest=" + this.f24327b + ")";
    }
}
