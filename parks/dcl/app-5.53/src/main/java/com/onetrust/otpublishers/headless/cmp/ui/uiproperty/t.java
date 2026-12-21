package com.onetrust.otpublishers.headless.cmp.ui.uiproperty;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public final class t {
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
    public C k = new C();
    public C l = new C();
    public C m = new C();
    public C n = new C();
    public C o = new C();
    public C p = new C();
    public l q = new l();
    public l r = new l();
    public l s = new l();
    public j t = new j();

    public final String a() {
        return this.j;
    }

    public final C b() {
        return this.p;
    }

    public final j c() {
        return this.t;
    }

    public final String d() {
        return this.a;
    }

    public final C e() {
        return this.n;
    }

    public final l f() {
        return this.s;
    }

    public final String g() {
        return this.i;
    }

    public final String h() {
        return this.h;
    }

    public final C i() {
        return this.o;
    }

    public final String j() {
        return this.b;
    }

    public final l k() {
        return this.q;
    }

    public final String l() {
        return this.g;
    }

    public final C m() {
        return this.l;
    }

    public final C n() {
        return this.m;
    }

    public final C o() {
        return this.k;
    }

    public final l p() {
        return this.r;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OTPCDetailsUIProperty{backgroundColor='");
        sb.append(this.a);
        sb.append("', lineBreakColor='");
        sb.append(this.b);
        sb.append("', toggleThumbColorOn='");
        sb.append(this.c);
        sb.append("', toggleThumbColorOff='");
        sb.append(this.d);
        sb.append("', toggleTrackColor='");
        sb.append(this.e);
        sb.append("', summaryTitleTextProperty=");
        StringBuilder sbA = k.a(this.p, k.a(this.o, k.a(this.n, k.a(this.m, k.a(this.k, sb, ", summaryTitleDescriptionTextProperty="), ", consentTitleTextProperty="), ", legitInterestTitleTextProperty="), ", alwaysActiveTextProperty="), ", sdkListLinkProperty=");
        sbA.append(this.q.toString());
        sbA.append(", vendorListLinkProperty=");
        sbA.append(this.r.toString());
        sbA.append(", fullLegalTextLinkProperty=");
        sbA.append(this.s.toString());
        sbA.append(", backIconProperty=");
        sbA.append(this.t.toString());
        sbA.append('}');
        return sbA.toString();
    }
}
