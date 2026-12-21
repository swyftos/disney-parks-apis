package com.braze.models.response;

import com.braze.requests.o;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f24345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24348d;

    public h(o originalRequest, int i10, String str, String str2) {
        C4448t.f(originalRequest, "originalRequest");
        this.f24345a = originalRequest;
        this.f24346b = i10;
        this.f24347c = str;
        this.f24348d = str2;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.f24348d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return C4448t.a(this.f24345a, hVar.f24345a) && this.f24346b == hVar.f24346b && C4448t.a(this.f24347c, hVar.f24347c) && C4448t.a(this.f24348d, hVar.f24348d);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f24346b) + (this.f24345a.hashCode() * 31)) * 31;
        String str = this.f24347c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f24348d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "{code = " + this.f24346b + ", reason = " + this.f24347c + ", message = " + this.f24348d + "}";
    }
}
