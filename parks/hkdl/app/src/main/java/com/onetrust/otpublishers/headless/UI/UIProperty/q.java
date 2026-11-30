package com.onetrust.otpublishers.headless.UI.UIProperty;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class q {
    public c a = new c();
    public String b;
    public int c;
    public String d;
    public String e;

    public final String a() {
        String str = this.e;
        return str != null ? str : "activate";
    }

    public final c b() {
        return this.a;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sbA = p.a(this.a, new StringBuilder("LinkProperty{linkTextProperty="), "url=");
        sbA.append(this.b);
        sbA.append("actionDescription=");
        sbA.append(this.e);
        sbA.append('}');
        return sbA.toString();
    }
}
