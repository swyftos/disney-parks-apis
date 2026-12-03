package com.braze.models.response;

import com.braze.requests.o;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f14867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f14870d;

    public h(o oVar, int i5, String str, String str2) {
        t.f(oVar, "originalRequest");
        this.f14867a = oVar;
        this.f14868b = i5;
        this.f14869c = str;
        this.f14870d = str2;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.f14870d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return t.a(this.f14867a, hVar.f14867a) && this.f14868b == hVar.f14868b && t.a(this.f14869c, hVar.f14869c) && t.a(this.f14870d, hVar.f14870d);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f14868b) + (this.f14867a.hashCode() * 31)) * 31;
        String str = this.f14869c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f14870d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "{code = " + this.f14868b + ", reason = " + this.f14869c + ", message = " + this.f14870d + "}";
    }
}
