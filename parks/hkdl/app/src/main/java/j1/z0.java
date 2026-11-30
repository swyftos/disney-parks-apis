package j1;

import g3.TextStyle;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b@\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u0010>\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b=\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\b@\u0010\b¨\u0006D"}, d2 = {"Lj1/z0;", "", "<init>", "()V", "Lg3/z2;", "b", "Lg3/z2;", "a", "()Lg3/z2;", "BodyLarge", "c", "BodyMedium", "d", "e", "BodySmall", "g", "DisplayLarge", "f", "i", "DisplayMedium", "k", "DisplaySmall", "h", "m", "HeadlineLarge", "o", "HeadlineMedium", "j", "q", "HeadlineSmall", "s", "LabelLarge", "l", "u", "LabelMedium", "w", "LabelSmall", "n", "y", "TitleLarge", "A", "TitleMedium", "p", "C", "TitleSmall", "BodyLargeEmphasized", "r", "BodyMediumEmphasized", "BodySmallEmphasized", "t", "DisplayLargeEmphasized", "DisplayMediumEmphasized", "v", "DisplaySmallEmphasized", "HeadlineLargeEmphasized", "x", "HeadlineMediumEmphasized", "HeadlineSmallEmphasized", "z", "LabelLargeEmphasized", "LabelMediumEmphasized", "B", "LabelSmallEmphasized", "TitleLargeEmphasized", "D", "TitleMediumEmphasized", "E", "TitleSmallEmphasized", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z0 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final TextStyle LabelMediumEmphasized;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final TextStyle LabelSmallEmphasized;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final TextStyle TitleLargeEmphasized;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final TextStyle TitleMediumEmphasized;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final TextStyle TitleSmallEmphasized;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z0 f18423a = new z0();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle BodyLarge;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle BodyMedium;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle BodySmall;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle DisplayLarge;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle DisplayMedium;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle DisplaySmall;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle HeadlineLarge;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle HeadlineMedium;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle HeadlineSmall;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle LabelLarge;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle LabelMedium;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle LabelSmall;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle TitleLarge;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle TitleMedium;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle TitleSmall;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle BodyLargeEmphasized;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle BodyMediumEmphasized;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle BodySmallEmphasized;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle DisplayLargeEmphasized;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle DisplayMediumEmphasized;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle DisplaySmallEmphasized;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle HeadlineLargeEmphasized;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle HeadlineMediumEmphasized;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle HeadlineSmallEmphasized;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final TextStyle LabelLargeEmphasized;

    static {
        TextStyle textStyleA = a1.a();
        w0 w0Var = w0.f18288a;
        k3.h0 h0VarF = w0Var.f();
        BodyLarge = TextStyle.c(textStyleA, 0L, w0Var.h(), w0Var.j(), null, null, h0VarF, null, w0Var.i(), null, null, null, 0L, null, null, null, 0, 0, w0Var.g(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA2 = a1.a();
        k3.h0 h0VarP = w0Var.p();
        BodyMedium = TextStyle.c(textStyleA2, 0L, w0Var.r(), w0Var.t(), null, null, h0VarP, null, w0Var.s(), null, null, null, 0L, null, null, null, 0, 0, w0Var.q(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA3 = a1.a();
        k3.h0 h0VarZ = w0Var.z();
        BodySmall = TextStyle.c(textStyleA3, 0L, w0Var.B(), w0Var.D(), null, null, h0VarZ, null, w0Var.C(), null, null, null, 0L, null, null, null, 0, 0, w0Var.A(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA4 = a1.a();
        k3.h0 h0VarJ = w0Var.J();
        DisplayLarge = TextStyle.c(textStyleA4, 0L, w0Var.L(), w0Var.N(), null, null, h0VarJ, null, w0Var.M(), null, null, null, 0L, null, null, null, 0, 0, w0Var.K(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA5 = a1.a();
        k3.h0 h0VarT = w0Var.T();
        DisplayMedium = TextStyle.c(textStyleA5, 0L, w0Var.V(), w0Var.X(), null, null, h0VarT, null, w0Var.W(), null, null, null, 0L, null, null, null, 0, 0, w0Var.U(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA6 = a1.a();
        k3.h0 h0VarD0 = w0Var.d0();
        DisplaySmall = TextStyle.c(textStyleA6, 0L, w0Var.f0(), w0Var.h0(), null, null, h0VarD0, null, w0Var.g0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.e0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA7 = a1.a();
        k3.h0 h0VarN0 = w0Var.n0();
        HeadlineLarge = TextStyle.c(textStyleA7, 0L, w0Var.p0(), w0Var.r0(), null, null, h0VarN0, null, w0Var.q0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.o0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA8 = a1.a();
        k3.h0 h0VarX0 = w0Var.x0();
        HeadlineMedium = TextStyle.c(textStyleA8, 0L, w0Var.z0(), w0Var.B0(), null, null, h0VarX0, null, w0Var.A0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.y0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA9 = a1.a();
        k3.h0 h0VarH0 = w0Var.H0();
        HeadlineSmall = TextStyle.c(textStyleA9, 0L, w0Var.J0(), w0Var.L0(), null, null, h0VarH0, null, w0Var.K0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.I0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA10 = a1.a();
        k3.h0 h0VarR0 = w0Var.R0();
        LabelLarge = TextStyle.c(textStyleA10, 0L, w0Var.T0(), w0Var.V0(), null, null, h0VarR0, null, w0Var.U0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.S0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA11 = a1.a();
        k3.h0 h0VarB1 = w0Var.b1();
        LabelMedium = TextStyle.c(textStyleA11, 0L, w0Var.d1(), w0Var.f1(), null, null, h0VarB1, null, w0Var.e1(), null, null, null, 0L, null, null, null, 0, 0, w0Var.c1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA12 = a1.a();
        k3.h0 h0VarL1 = w0Var.l1();
        LabelSmall = TextStyle.c(textStyleA12, 0L, w0Var.n1(), w0Var.p1(), null, null, h0VarL1, null, w0Var.o1(), null, null, null, 0L, null, null, null, 0, 0, w0Var.m1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA13 = a1.a();
        k3.h0 h0VarV1 = w0Var.v1();
        TitleLarge = TextStyle.c(textStyleA13, 0L, w0Var.x1(), w0Var.z1(), null, null, h0VarV1, null, w0Var.y1(), null, null, null, 0L, null, null, null, 0, 0, w0Var.w1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA14 = a1.a();
        k3.h0 h0VarF1 = w0Var.F1();
        TitleMedium = TextStyle.c(textStyleA14, 0L, w0Var.H1(), w0Var.J1(), null, null, h0VarF1, null, w0Var.I1(), null, null, null, 0L, null, null, null, 0, 0, w0Var.G1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA15 = a1.a();
        k3.h0 h0VarP1 = w0Var.P1();
        TitleSmall = TextStyle.c(textStyleA15, 0L, w0Var.R1(), w0Var.T1(), null, null, h0VarP1, null, w0Var.S1(), null, null, null, 0L, null, null, null, 0, 0, w0Var.Q1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA16 = a1.a();
        k3.h0 h0VarA = w0Var.a();
        BodyLargeEmphasized = TextStyle.c(textStyleA16, 0L, w0Var.c(), w0Var.e(), null, null, h0VarA, null, w0Var.d(), null, null, null, 0L, null, null, null, 0, 0, w0Var.b(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA17 = a1.a();
        k3.h0 h0VarK = w0Var.k();
        BodyMediumEmphasized = TextStyle.c(textStyleA17, 0L, w0Var.m(), w0Var.o(), null, null, h0VarK, null, w0Var.n(), null, null, null, 0L, null, null, null, 0, 0, w0Var.l(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA18 = a1.a();
        k3.h0 h0VarU = w0Var.u();
        BodySmallEmphasized = TextStyle.c(textStyleA18, 0L, w0Var.w(), w0Var.y(), null, null, h0VarU, null, w0Var.x(), null, null, null, 0L, null, null, null, 0, 0, w0Var.v(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA19 = a1.a();
        k3.h0 h0VarE = w0Var.E();
        DisplayLargeEmphasized = TextStyle.c(textStyleA19, 0L, w0Var.G(), w0Var.I(), null, null, h0VarE, null, w0Var.H(), null, null, null, 0L, null, null, null, 0, 0, w0Var.F(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA20 = a1.a();
        k3.h0 h0VarO = w0Var.O();
        DisplayMediumEmphasized = TextStyle.c(textStyleA20, 0L, w0Var.Q(), w0Var.S(), null, null, h0VarO, null, w0Var.R(), null, null, null, 0L, null, null, null, 0, 0, w0Var.P(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA21 = a1.a();
        k3.h0 h0VarY = w0Var.Y();
        DisplaySmallEmphasized = TextStyle.c(textStyleA21, 0L, w0Var.a0(), w0Var.c0(), null, null, h0VarY, null, w0Var.b0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.Z(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA22 = a1.a();
        k3.h0 h0VarI0 = w0Var.i0();
        HeadlineLargeEmphasized = TextStyle.c(textStyleA22, 0L, w0Var.k0(), w0Var.m0(), null, null, h0VarI0, null, w0Var.l0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.j0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA23 = a1.a();
        k3.h0 h0VarS0 = w0Var.s0();
        HeadlineMediumEmphasized = TextStyle.c(textStyleA23, 0L, w0Var.u0(), w0Var.w0(), null, null, h0VarS0, null, w0Var.v0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.t0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA24 = a1.a();
        k3.h0 h0VarC0 = w0Var.C0();
        HeadlineSmallEmphasized = TextStyle.c(textStyleA24, 0L, w0Var.E0(), w0Var.G0(), null, null, h0VarC0, null, w0Var.F0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.D0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA25 = a1.a();
        k3.h0 h0VarM0 = w0Var.M0();
        LabelLargeEmphasized = TextStyle.c(textStyleA25, 0L, w0Var.O0(), w0Var.Q0(), null, null, h0VarM0, null, w0Var.P0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.N0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA26 = a1.a();
        k3.h0 h0VarW0 = w0Var.W0();
        LabelMediumEmphasized = TextStyle.c(textStyleA26, 0L, w0Var.Y0(), w0Var.a1(), null, null, h0VarW0, null, w0Var.Z0(), null, null, null, 0L, null, null, null, 0, 0, w0Var.X0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA27 = a1.a();
        k3.h0 h0VarG1 = w0Var.g1();
        LabelSmallEmphasized = TextStyle.c(textStyleA27, 0L, w0Var.i1(), w0Var.k1(), null, null, h0VarG1, null, w0Var.j1(), null, null, null, 0L, null, null, null, 0, 0, w0Var.h1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA28 = a1.a();
        k3.h0 h0VarQ1 = w0Var.q1();
        TitleLargeEmphasized = TextStyle.c(textStyleA28, 0L, w0Var.s1(), w0Var.u1(), null, null, h0VarQ1, null, w0Var.t1(), null, null, null, 0L, null, null, null, 0, 0, w0Var.r1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA29 = a1.a();
        k3.h0 h0VarA1 = w0Var.A1();
        TitleMediumEmphasized = TextStyle.c(textStyleA29, 0L, w0Var.C1(), w0Var.E1(), null, null, h0VarA1, null, w0Var.D1(), null, null, null, 0L, null, null, null, 0, 0, w0Var.B1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA30 = a1.a();
        k3.h0 h0VarK1 = w0Var.K1();
        TitleSmallEmphasized = TextStyle.c(textStyleA30, 0L, w0Var.M1(), w0Var.O1(), null, null, h0VarK1, null, w0Var.N1(), null, null, null, 0L, null, null, null, 0, 0, w0Var.L1(), null, null, null, 0, 0, null, 16645977, null);
    }

    private z0() {
    }

    public final TextStyle A() {
        return TitleMedium;
    }

    public final TextStyle B() {
        return TitleMediumEmphasized;
    }

    public final TextStyle C() {
        return TitleSmall;
    }

    public final TextStyle D() {
        return TitleSmallEmphasized;
    }

    public final TextStyle a() {
        return BodyLarge;
    }

    public final TextStyle b() {
        return BodyLargeEmphasized;
    }

    public final TextStyle c() {
        return BodyMedium;
    }

    public final TextStyle d() {
        return BodyMediumEmphasized;
    }

    public final TextStyle e() {
        return BodySmall;
    }

    public final TextStyle f() {
        return BodySmallEmphasized;
    }

    public final TextStyle g() {
        return DisplayLarge;
    }

    public final TextStyle h() {
        return DisplayLargeEmphasized;
    }

    public final TextStyle i() {
        return DisplayMedium;
    }

    public final TextStyle j() {
        return DisplayMediumEmphasized;
    }

    public final TextStyle k() {
        return DisplaySmall;
    }

    public final TextStyle l() {
        return DisplaySmallEmphasized;
    }

    public final TextStyle m() {
        return HeadlineLarge;
    }

    public final TextStyle n() {
        return HeadlineLargeEmphasized;
    }

    public final TextStyle o() {
        return HeadlineMedium;
    }

    public final TextStyle p() {
        return HeadlineMediumEmphasized;
    }

    public final TextStyle q() {
        return HeadlineSmall;
    }

    public final TextStyle r() {
        return HeadlineSmallEmphasized;
    }

    public final TextStyle s() {
        return LabelLarge;
    }

    public final TextStyle t() {
        return LabelLargeEmphasized;
    }

    public final TextStyle u() {
        return LabelMedium;
    }

    public final TextStyle v() {
        return LabelMediumEmphasized;
    }

    public final TextStyle w() {
        return LabelSmall;
    }

    public final TextStyle x() {
        return LabelSmallEmphasized;
    }

    public final TextStyle y() {
        return TitleLarge;
    }

    public final TextStyle z() {
        return TitleLargeEmphasized;
    }
}
