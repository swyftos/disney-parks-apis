package com.onetrust.otpublishers.headless.UI.UIProperty;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class a {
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
    public String o;
    public String x;
    public String k = "";
    public String p = "Filter List";
    public c q = new c();
    public c r = new c();
    public c s = new c();
    public c t = new c();
    public b u = new b();
    public h v = new h();
    public h w = new h();
    public a0 y = new a0();
    public o z = new o();
    public final m A = new m();

    public final h a() {
        return this.w;
    }

    public final m b() {
        return this.A;
    }

    public final String c() {
        return this.n;
    }

    public final b d() {
        return this.u;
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
        StringBuilder sbA = p.a(this.t, p.a(this.s, p.a(this.r, p.a(this.q, sb, ", titleTextProperty="), ", allowAllToggleTextProperty="), ", filterItemTitleTextProperty="), ", searchBarProperty=");
        sbA.append(this.u.toString());
        sbA.append(", confirmMyChoiceProperty=");
        sbA.append(this.v.toString());
        sbA.append(", applyFilterButtonProperty=");
        sbA.append(this.w.toString());
        sbA.append(", backButtonColor='");
        sbA.append(this.x);
        sbA.append("', pageHeaderProperty=");
        sbA.append(this.y.toString());
        sbA.append(", backIconProperty=");
        sbA.append(this.z.toString());
        sbA.append(", filterIconProperty=");
        sbA.append(this.A.toString());
        sbA.append('}');
        return sbA.toString();
    }
}
