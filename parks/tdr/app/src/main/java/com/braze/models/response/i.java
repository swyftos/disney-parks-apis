package com.braze.models.response;

import com.braze.requests.o;
import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f14871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f14872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14873c;

    public i(o oVar, int i5, String str) {
        t.f(oVar, "originalRequest");
        this.f14871a = oVar;
        this.f14872b = i5;
        this.f14873c = str;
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
        return t.a(this.f14871a, iVar.f14871a) && this.f14872b == iVar.f14872b && t.a(this.f14873c, iVar.f14873c);
    }

    public final int hashCode() {
        int iHashCode = (Integer.hashCode(this.f14872b) + (this.f14871a.hashCode() * 31)) * 31;
        String str = this.f14873c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "{code = " + this.f14872b + ", reason = " + this.f14873c + "}";
    }
}
