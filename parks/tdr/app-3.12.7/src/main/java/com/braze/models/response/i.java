package com.braze.models.response;

import com.braze.requests.o;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f24349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24351c;

    public i(o originalRequest, int i10, String str) {
        C4448t.f(originalRequest, "originalRequest");
        this.f24349a = originalRequest;
        this.f24350b = i10;
        this.f24351c = str;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return C4448t.a(this.f24349a, iVar.f24349a) && this.f24350b == iVar.f24350b && C4448t.a(this.f24351c, iVar.f24351c);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f24350b) + (this.f24349a.hashCode() * 31)) * 31;
        String str = this.f24351c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "{code = " + this.f24350b + ", reason = " + this.f24351c + "}";
    }
}
