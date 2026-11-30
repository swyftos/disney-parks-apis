package com.onetrust.otpublishers.headless.UI.UIProperty;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class b0 {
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
    public c k = new c();
    public c l = new c();
    public c m = new c();
    public b n = new b();
    public c p = new c();
    public c q = new c();
    public h r = new h();
    public o s = new o();
    public final m t = new m();
    public String u = "Filter List";

    public final m a() {
        return this.t;
    }

    public final h b() {
        return this.r;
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
        StringBuilder sbA = p.a(this.l, p.a(this.k, sb, ", summaryDescription="), ", searchBarProperty=");
        sbA.append(this.n.toString());
        sbA.append(", filterList_SelectionColor='");
        sbA.append(this.o);
        sbA.append("', filterList_NavItem=");
        StringBuilder sbA2 = p.a(this.q, p.a(this.p, sbA, ", filterList_SDKItem="), ", backIconProperty=");
        sbA2.append(this.s.toString());
        sbA2.append(", filterIconProperty=");
        sbA2.append(this.t.toString());
        sbA2.append('}');
        return sbA2.toString();
    }
}
