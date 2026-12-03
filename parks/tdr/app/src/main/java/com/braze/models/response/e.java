package com.braze.models.response;

import com.braze.requests.o;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class e implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f14849b;

    public e(String str, o oVar) {
        t.f(oVar, "originalRequest");
        this.f14848a = str;
        this.f14849b = oVar;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.f14848a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return t.a(this.f14848a, eVar.f14848a) && t.a(this.f14849b, eVar.f14849b);
    }

    public final int hashCode() {
        String str = this.f14848a;
        return this.f14849b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "InvalidApiKeyError(errorMessage=" + this.f14848a + ", originalRequest=" + this.f14849b + ")";
    }
}
