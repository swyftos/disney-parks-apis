package com.google.android.gms.measurement.internal;

import android.text.TextUtils;
import com.google.android.gms.common.internal.C2608m;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.r2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3195r2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f30244A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f30245B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f30246C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f30247D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f30248E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W1 f30249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f30250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f30251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f30252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f30253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f30254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f30255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f30256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f30257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f30258j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f30259k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f30260l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f30261m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f30262n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30263o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f30264p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f30265q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Boolean f30266r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f30267s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f30268t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f30269u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f30270v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f30271w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f30272x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f30273y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f30274z;

    C3195r2(W1 w10, String str) {
        C2608m.l(w10);
        C2608m.f(str);
        this.f30249a = w10;
        this.f30250b = str;
        w10.a().h();
    }

    public final long A() {
        this.f30249a.a().h();
        return 0L;
    }

    public final void B(long j10) {
        C2608m.a(j10 >= 0);
        this.f30249a.a().h();
        this.f30246C |= this.f30255g != j10;
        this.f30255g = j10;
    }

    public final void C(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30256h != j10;
        this.f30256h = j10;
    }

    public final void D(boolean z10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30263o != z10;
        this.f30263o = z10;
    }

    public final void E(Boolean bool) {
        this.f30249a.a().h();
        this.f30246C |= !S4.l.a(this.f30266r, bool);
        this.f30266r = bool;
    }

    public final void F(String str) {
        this.f30249a.a().h();
        this.f30246C |= !S4.l.a(this.f30253e, str);
        this.f30253e = str;
    }

    public final void G(List list) {
        this.f30249a.a().h();
        if (S4.l.a(this.f30268t, list)) {
            return;
        }
        this.f30246C = true;
        this.f30268t = list != null ? new ArrayList(list) : null;
    }

    public final void H(String str) {
        this.f30249a.a().h();
        this.f30246C |= !S4.l.a(this.f30269u, str);
        this.f30269u = str;
    }

    public final boolean I() {
        this.f30249a.a().h();
        return this.f30264p;
    }

    public final boolean J() {
        this.f30249a.a().h();
        return this.f30263o;
    }

    public final boolean K() {
        this.f30249a.a().h();
        return this.f30246C;
    }

    public final long L() {
        this.f30249a.a().h();
        return this.f30259k;
    }

    public final long M() {
        this.f30249a.a().h();
        return this.f30247D;
    }

    public final long N() {
        this.f30249a.a().h();
        return this.f30273y;
    }

    public final long O() {
        this.f30249a.a().h();
        return this.f30274z;
    }

    public final long P() {
        this.f30249a.a().h();
        return this.f30272x;
    }

    public final long Q() {
        this.f30249a.a().h();
        return this.f30271w;
    }

    public final long R() {
        this.f30249a.a().h();
        return this.f30244A;
    }

    public final long S() {
        this.f30249a.a().h();
        return this.f30270v;
    }

    public final long T() {
        this.f30249a.a().h();
        return this.f30262n;
    }

    public final long U() {
        this.f30249a.a().h();
        return this.f30267s;
    }

    public final long V() {
        this.f30249a.a().h();
        return this.f30248E;
    }

    public final long W() {
        this.f30249a.a().h();
        return this.f30261m;
    }

    public final long X() {
        this.f30249a.a().h();
        return this.f30257i;
    }

    public final long Y() {
        this.f30249a.a().h();
        return this.f30255g;
    }

    public final long Z() {
        this.f30249a.a().h();
        return this.f30256h;
    }

    public final String a() {
        this.f30249a.a().h();
        return this.f30253e;
    }

    public final Boolean a0() {
        this.f30249a.a().h();
        return this.f30266r;
    }

    public final String b() {
        this.f30249a.a().h();
        return this.f30269u;
    }

    public final String b0() {
        this.f30249a.a().h();
        return this.f30265q;
    }

    public final List c() {
        this.f30249a.a().h();
        return this.f30268t;
    }

    public final String c0() {
        this.f30249a.a().h();
        String str = this.f30245B;
        y(null);
        return str;
    }

    public final void d() {
        this.f30249a.a().h();
        this.f30246C = false;
    }

    public final String d0() {
        this.f30249a.a().h();
        return this.f30250b;
    }

    public final void e() {
        this.f30249a.a().h();
        long j10 = this.f30255g + 1;
        if (j10 > 2147483647L) {
            this.f30249a.b().w().b("Bundle index overflow. appId", C3199s1.z(this.f30250b));
            j10 = 0;
        }
        this.f30246C = true;
        this.f30255g = j10;
    }

    public final String e0() {
        this.f30249a.a().h();
        return this.f30251c;
    }

    public final void f(String str) {
        this.f30249a.a().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f30246C |= true ^ S4.l.a(this.f30265q, str);
        this.f30265q = str;
    }

    public final String f0() {
        this.f30249a.a().h();
        return this.f30260l;
    }

    public final void g(boolean z10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30264p != z10;
        this.f30264p = z10;
    }

    public final String g0() {
        this.f30249a.a().h();
        return this.f30258j;
    }

    public final void h(String str) {
        this.f30249a.a().h();
        this.f30246C |= !S4.l.a(this.f30251c, str);
        this.f30251c = str;
    }

    public final String h0() {
        this.f30249a.a().h();
        return this.f30254f;
    }

    public final void i(String str) {
        this.f30249a.a().h();
        this.f30246C |= !S4.l.a(this.f30260l, str);
        this.f30260l = str;
    }

    public final String i0() {
        this.f30249a.a().h();
        return this.f30252d;
    }

    public final void j(String str) {
        this.f30249a.a().h();
        this.f30246C |= !S4.l.a(this.f30258j, str);
        this.f30258j = str;
    }

    public final String j0() {
        this.f30249a.a().h();
        return this.f30245B;
    }

    public final void k(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30259k != j10;
        this.f30259k = j10;
    }

    public final void l(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30247D != j10;
        this.f30247D = j10;
    }

    public final void m(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30273y != j10;
        this.f30273y = j10;
    }

    public final void n(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30274z != j10;
        this.f30274z = j10;
    }

    public final void o(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30272x != j10;
        this.f30272x = j10;
    }

    public final void p(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30271w != j10;
        this.f30271w = j10;
    }

    public final void q(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30244A != j10;
        this.f30244A = j10;
    }

    public final void r(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30270v != j10;
        this.f30270v = j10;
    }

    public final void s(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30262n != j10;
        this.f30262n = j10;
    }

    public final void t(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30267s != j10;
        this.f30267s = j10;
    }

    public final void u(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30248E != j10;
        this.f30248E = j10;
    }

    public final void v(String str) {
        this.f30249a.a().h();
        this.f30246C |= !S4.l.a(this.f30254f, str);
        this.f30254f = str;
    }

    public final void w(String str) {
        this.f30249a.a().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f30246C |= true ^ S4.l.a(this.f30252d, str);
        this.f30252d = str;
    }

    public final void x(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30261m != j10;
        this.f30261m = j10;
    }

    public final void y(String str) {
        this.f30249a.a().h();
        this.f30246C |= !S4.l.a(this.f30245B, str);
        this.f30245B = str;
    }

    public final void z(long j10) {
        this.f30249a.a().h();
        this.f30246C |= this.f30257i != j10;
        this.f30257i = j10;
    }
}
