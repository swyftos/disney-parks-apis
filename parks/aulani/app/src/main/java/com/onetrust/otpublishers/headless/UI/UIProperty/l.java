package com.onetrust.otpublishers.headless.UI.UIProperty;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public final class l {
    public C a = new C();
    public String b;
    public int c;
    public String d;
    public String e;

    public final String a() {
        String str = this.e;
        return str != null ? str : "activate";
    }

    public final C b() {
        return this.a;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.b;
    }

    public final String toString() {
        return k.a(this.a, new StringBuilder("LinkProperty{linkTextProperty="), "url=").append(this.b).append("actionDescription=").append(this.e).append('}').toString();
    }
}
