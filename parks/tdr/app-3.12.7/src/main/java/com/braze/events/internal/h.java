package com.braze.events.internal;

import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f23949c;

    public h(String mite, String host, String auth) {
        C4448t.f(mite, "mite");
        C4448t.f(host, "host");
        C4448t.f(auth, "auth");
        this.f23947a = mite;
        this.f23948b = host;
        this.f23949c = auth;
    }

    public final String a() {
        return this.f23948b;
    }

    public final String b() {
        return this.f23947a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return C4448t.a(this.f23947a, hVar.f23947a) && C4448t.a(this.f23948b, hVar.f23948b) && C4448t.a(this.f23949c, hVar.f23949c);
    }

    public final int hashCode() {
        return this.f23949c.hashCode() + ((this.f23948b.hashCode() + (this.f23947a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DustConfigReceivedEvent(mite=" + this.f23947a + ", host=" + this.f23948b + ", auth=" + this.f23949c + ")";
    }
}
