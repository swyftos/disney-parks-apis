package com.onetrust.otpublishers.headless.UI.UIProperty;

import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: hkdl-dex\classes5.dex */
public final class w {
    public String a;
    public String b;
    public String v;
    public String w;
    public c c = new c();
    public c d = new c();
    public c e = new c();
    public c f = new c();
    public c g = new c();
    public i h = new i();
    public h i = new h();
    public h j = new h();
    public h k = new h();
    public q l = new q();
    public q m = new q();
    public r n = new r();
    public boolean o = true;
    public String p = "";
    public String q = ComposeSessionReplayConstants.CSS.RIGHT;
    public String r = "AfterDescription";
    public h s = new h();
    public String t = "Scan the QR code below for <X>";
    public String u = "Heading";
    public String x = "open in a new view";
    public String y = "";
    public String z = "link";

    public final h a() {
        return this.i;
    }

    public final String b() {
        return this.a;
    }

    public final i c() {
        return this.h;
    }

    public final String d() {
        return this.u;
    }

    public final String e() {
        return this.w;
    }

    public final r f() {
        return this.n;
    }

    public final String g() {
        return this.z;
    }

    public final String h() {
        return this.x;
    }

    public final q i() {
        return this.l;
    }

    public final String j() {
        return this.t;
    }

    public final h k() {
        return this.j;
    }

    public final h l() {
        return this.k;
    }

    public final c m() {
        return this.e;
    }

    public final q n() {
        return this.m;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OTBannerUIProperty{backgroundColor='");
        sb.append(this.a);
        sb.append("', layoutHeight='");
        sb.append(this.b);
        sb.append("', summaryTitleTextProperty=");
        StringBuilder sbA = p.a(this.g, p.a(this.f, p.a(this.e, p.a(this.d, p.a(this.c, sb, ", iabTitleTextProperty="), ", summaryTitleDescriptionTextProperty="), ", iabTitleDescriptionTextProperty="), ", summaryAdditionalDescriptionTextProperty="), ", acceptAllButtonProperty=");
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
