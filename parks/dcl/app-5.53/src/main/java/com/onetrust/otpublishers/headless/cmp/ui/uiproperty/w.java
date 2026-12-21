package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class w {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String o;
    public C k = new C();
    public C l = new C();
    public C m = new C();
    public B n = new B();
    public C p = new C();
    public C q = new C();
    public C0150c r = new C0150c();
    public j s = new j();
    public final h t = new h();
    public String u = "Filter List";
    public String v = "Purposes";

    public final h a() {
        return this.t;
    }

    public final C0150c b() {
        return this.r;
    }

    public final B c() {
        return this.n;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OTSDKListUIProperty{backgroundColor='");
        sb.append(this.a);
        sb.append("', lineBreakColor='");
        sb.append(this.b);
        sb.append("', filterOnColor='");
        sb.append(this.c);
        sb.append("', filterOffColor='");
        sb.append(this.d);
        sb.append("', summaryTitle=");
        StringBuilder sbA = k.a(this.l, k.a(this.k, sb, ", summaryDescription="), ", searchBarProperty=");
        sbA.append(this.n.toString());
        sbA.append(", filterList_SelectionColor='");
        sbA.append(this.o);
        sbA.append("', filterList_NavItem=");
        StringBuilder sbA2 = k.a(this.q, k.a(this.p, sbA, ", filterList_SDKItem="), ", backIconProperty=");
        sbA2.append(this.s.toString());
        sbA2.append(", filterIconProperty=");
        sbA2.append(this.t.toString());
        sbA2.append('}');
        return sbA2.toString();
    }
}
