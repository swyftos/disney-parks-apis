package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class A {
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
    public String l;
    public String m;
    public String n;
    public String y;
    public String k = "";
    public String o = "Filter List";
    public String p = "Vendor's Type";
    public String q = "Purposes";
    public C r = new C();
    public C s = new C();
    public C t = new C();
    public C u = new C();
    public B v = new B();
    public C0150c w = new C0150c();
    public C0150c x = new C0150c();
    public v z = new v();
    public j A = new j();
    public final h B = new h();

    public final C0150c a() {
        return this.x;
    }

    public final h b() {
        return this.B;
    }

    public final String c() {
        return this.q;
    }

    public final String d() {
        return this.p;
    }

    public final String e() {
        return this.n;
    }

    public final String f() {
        return this.k;
    }

    public final String g() {
        return this.j;
    }

    public final B h() {
        return this.v;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OTVendorListUIProperty{backgroundColor='");
        sb.append(this.a);
        sb.append("', lineBreakColor='");
        sb.append(this.b);
        sb.append("', toggleThumbColorOn='");
        sb.append(this.c);
        sb.append("', toggleThumbColorOff='");
        sb.append(this.d);
        sb.append("', toggleTrackColor='");
        sb.append(this.e);
        sb.append("', filterOnColor='");
        sb.append(this.f);
        sb.append("', filterOffColor='");
        sb.append(this.g);
        sb.append("', rightChevronColor='");
        sb.append(this.m);
        sb.append("', filterSelectionColor='");
        sb.append(this.h);
        sb.append("', filterNavTextProperty=");
        StringBuilder sbA = k.a(this.u, k.a(this.t, k.a(this.s, k.a(this.r, sb, ", titleTextProperty="), ", allowAllToggleTextProperty="), ", filterItemTitleTextProperty="), ", searchBarProperty=");
        sbA.append(this.v.toString());
        sbA.append(", confirmMyChoiceProperty=");
        sbA.append(this.w.toString());
        sbA.append(", applyFilterButtonProperty=");
        sbA.append(this.x.toString());
        sbA.append(", backButtonColor='");
        sbA.append(this.y);
        sbA.append("', pageHeaderProperty=");
        sbA.append(this.z.toString());
        sbA.append(", backIconProperty=");
        sbA.append(this.A.toString());
        sbA.append(", filterIconProperty=");
        sbA.append(this.B.toString());
        sbA.append('}');
        return sbA.toString();
    }
}
