package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class r {
    public String a;
    public String b;
    public String v;
    public C c = new C();
    public C d = new C();
    public C e = new C();
    public C f = new C();
    public C g = new C();
    public C0151d h = new C0151d();
    public C0150c i = new C0150c();
    public C0150c j = new C0150c();
    public C0150c k = new C0150c();
    public l l = new l();
    public l m = new l();
    public m n = new m();
    public boolean o = true;
    public String p = "";
    public String q = "right";
    public String r = "AfterDescription";
    public C0150c s = new C0150c();
    public final String t = "Scan the QR code below for <X>";
    public final String u = "Heading";
    public String w = "open in a new view";
    public String x = "";
    public String y = "link";

    public final C0150c a() {
        return this.i;
    }

    public final String b() {
        return this.a;
    }

    public final C0151d c() {
        return this.h;
    }

    public final String d() {
        return this.u;
    }

    public final String e() {
        return this.v;
    }

    public final m f() {
        return this.n;
    }

    public final String g() {
        return this.y;
    }

    public final String h() {
        return this.w;
    }

    public final l i() {
        return this.l;
    }

    public final String j() {
        return this.t;
    }

    public final C0150c k() {
        return this.j;
    }

    public final C0150c l() {
        return this.k;
    }

    public final C m() {
        return this.e;
    }

    public final l n() {
        return this.m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OTBannerUIProperty{backgroundColor='");
        sb.append(this.a);
        sb.append("', layoutHeight='");
        sb.append(this.b);
        sb.append("', summaryTitleTextProperty=");
        StringBuilder sbA = k.a(this.g, k.a(this.f, k.a(this.e, k.a(this.d, k.a(this.c, sb, ", iabTitleTextProperty="), ", summaryTitleDescriptionTextProperty="), ", iabTitleDescriptionTextProperty="), ", summaryAdditionalDescriptionTextProperty="), ", acceptAllButtonProperty=");
        sbA.append(this.i.toString());
        sbA.append(", rejectAllButtonProperty=");
        sbA.append(this.j.toString());
        sbA.append(", closeButtonProperty=");
        sbA.append(this.h.toString());
        sbA.append(", showPreferencesButtonProperty=");
        sbA.append(this.k.toString());
        sbA.append(", policyLinkProperty=");
        sbA.append(this.l.toString());
        sbA.append(", vendorListLinkProperty=");
        sbA.append(this.m.toString());
        sbA.append(", logoProperty=");
        sbA.append(this.n.toString());
        sbA.append(", applyUIProperty=");
        sbA.append(this.o);
        sbA.append('}');
        return sbA.toString();
    }
}
