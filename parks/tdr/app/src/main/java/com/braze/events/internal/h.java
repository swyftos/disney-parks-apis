package com.braze.events.internal;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f14470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f14471c;

    public h(String str, String str2, String str3) {
        kotlin.jvm.internal.t.f(str, "mite");
        kotlin.jvm.internal.t.f(str2, "host");
        kotlin.jvm.internal.t.f(str3, "auth");
        this.f14469a = str;
        this.f14470b = str2;
        this.f14471c = str3;
    }

    public final String a() {
        return this.f14470b;
    }

    public final String b() {
        return this.f14469a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.t.a(this.f14469a, hVar.f14469a) && kotlin.jvm.internal.t.a(this.f14470b, hVar.f14470b) && kotlin.jvm.internal.t.a(this.f14471c, hVar.f14471c);
    }

    public final int hashCode() {
        return this.f14471c.hashCode() + ((this.f14470b.hashCode() + (this.f14469a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "DustConfigReceivedEvent(mite=" + this.f14469a + ", host=" + this.f14470b + ", auth=" + this.f14471c + ")";
    }
}
