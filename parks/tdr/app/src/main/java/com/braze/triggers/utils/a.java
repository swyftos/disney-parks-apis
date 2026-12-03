package com.braze.triggers.utils;

import kotlin.jvm.internal.t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.enums.b f15486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f15487b;

    public a(com.braze.triggers.enums.b bVar, String str) {
        t.f(bVar, "pathType");
        t.f(str, "remoteUrl");
        this.f15486a = bVar;
        this.f15487b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f15486a == aVar.f15486a && t.a(this.f15487b, aVar.f15487b);
    }

    public final int hashCode() {
        return this.f15487b.hashCode() + (this.f15486a.hashCode() * 31);
    }

    public final String toString() {
        return "RemotePath(pathType=" + this.f15486a + ", remoteUrl=" + this.f15487b + ")";
    }
}
