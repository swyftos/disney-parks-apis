package com.braze.triggers.utils;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class a {
    public final com.braze.triggers.enums.b a;
    public final String b;

    public a(com.braze.triggers.enums.b bVar, String str) {
        Intrinsics.checkNotNullParameter(bVar, "pathType");
        Intrinsics.checkNotNullParameter(str, "remoteUrl");
        this.a = bVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && Intrinsics.areEqual(this.b, aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RemotePath(pathType=" + this.a + ", remoteUrl=" + this.b + ")";
    }
}
