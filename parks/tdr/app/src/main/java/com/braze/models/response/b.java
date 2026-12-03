package com.braze.models.response;

import com.braze.requests.o;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f14843b;

    public b(String str, o oVar) {
        t.f(oVar, "originalRequest");
        this.f14842a = str;
        this.f14843b = oVar;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.f14842a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return t.a(this.f14842a, bVar.f14842a) && t.a(this.f14843b, bVar.f14843b);
    }

    public final int hashCode() {
        String str = this.f14842a;
        return this.f14843b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "BasicResponseError(errorMessage=" + this.f14842a + ", originalRequest=" + this.f14843b + ")";
    }
}
