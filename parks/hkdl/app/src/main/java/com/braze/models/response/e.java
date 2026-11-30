package com.braze.models.response;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e implements d {
    public final String a;
    public final com.braze.requests.n b;

    public e(String str, com.braze.requests.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "originalRequest");
        this.a = str;
        this.b = nVar;
    }

    @Override // com.braze.models.response.d
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.areEqual(this.a, eVar.a) && Intrinsics.areEqual(this.b, eVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "InvalidApiKeyError(errorMessage=" + this.a + ", originalRequest=" + this.b + ")";
    }
}
