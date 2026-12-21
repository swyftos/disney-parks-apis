package com.braze.triggers.utils;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.braze.triggers.enums.b f24964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f24965b;

    public a(com.braze.triggers.enums.b pathType, String remoteUrl) {
        C4448t.f(pathType, "pathType");
        C4448t.f(remoteUrl, "remoteUrl");
        this.f24964a = pathType;
        this.f24965b = remoteUrl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f24964a == aVar.f24964a && C4448t.a(this.f24965b, aVar.f24965b);
    }

    public final int hashCode() {
        return this.f24965b.hashCode() + (this.f24964a.hashCode() * 31);
    }

    public final String toString() {
        return "RemotePath(pathType=" + this.f24964a + ", remoteUrl=" + this.f24965b + ")";
    }
}
