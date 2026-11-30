package m1;

import j3.TextStyle;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b@\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0019\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010$\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b#\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b+\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u00100\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u00102\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\u001b\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u00106\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b%\u0010\bR\u0017\u00108\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b1\u0010\bR\u0017\u0010<\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u0010>\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0006\u001a\u0004\b7\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b=\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\b@\u0010\b¨\u0006D"}, d2 = {"Lm1/b1;", "", "<init>", "()V", "Lj3/g3;", "b", "Lj3/g3;", "a", "()Lj3/g3;", "BodyLarge", "c", "BodyMedium", "d", "e", "BodySmall", "g", "DisplayLarge", "f", "i", "DisplayMedium", "k", "DisplaySmall", "h", "m", "HeadlineLarge", "o", "HeadlineMedium", "j", "q", "HeadlineSmall", "s", "LabelLarge", "l", "u", "LabelMedium", "w", "LabelSmall", "n", "y", "TitleLarge", "A", "TitleMedium", "p", "C", "TitleSmall", "BodyLargeEmphasized", "r", "BodyMediumEmphasized", "BodySmallEmphasized", "t", "DisplayLargeEmphasized", "DisplayMediumEmphasized", "v", "DisplaySmallEmphasized", "HeadlineLargeEmphasized", "x", "HeadlineMediumEmphasized", "HeadlineSmallEmphasized", "z", "LabelLargeEmphasized", "LabelMediumEmphasized", "B", "LabelSmallEmphasized", "TitleLargeEmphasized", "D", "TitleMediumEmphasized", "E", "TitleSmallEmphasized", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b1 {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private static final TextStyle LabelMediumEmphasized;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private static final TextStyle LabelSmallEmphasized;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private static final TextStyle TitleLargeEmphasized;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private static final TextStyle TitleMediumEmphasized;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private static final TextStyle TitleSmallEmphasized;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final b1 f18177a = new b1();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle BodyLarge;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle BodyMedium;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle BodySmall;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle DisplayLarge;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle DisplayMedium;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle DisplaySmall;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle HeadlineLarge;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle HeadlineMedium;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle HeadlineSmall;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle LabelLarge;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle LabelMedium;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle LabelSmall;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle TitleLarge;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle TitleMedium;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle TitleSmall;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle BodyLargeEmphasized;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle BodyMediumEmphasized;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle BodySmallEmphasized;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle DisplayLargeEmphasized;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle DisplayMediumEmphasized;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle DisplaySmallEmphasized;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle HeadlineLargeEmphasized;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle HeadlineMediumEmphasized;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle HeadlineSmallEmphasized;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final TextStyle LabelLargeEmphasized;

    static {
        TextStyle textStyleA = c1.a();
        y0 y0Var = y0.f19006a;
        n3.i0 i0VarF = y0Var.f();
        BodyLarge = TextStyle.c(textStyleA, 0L, y0Var.h(), y0Var.j(), null, null, i0VarF, null, y0Var.i(), null, null, null, 0L, null, null, null, 0, 0, y0Var.g(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA2 = c1.a();
        n3.i0 i0VarP = y0Var.p();
        BodyMedium = TextStyle.c(textStyleA2, 0L, y0Var.r(), y0Var.t(), null, null, i0VarP, null, y0Var.s(), null, null, null, 0L, null, null, null, 0, 0, y0Var.q(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA3 = c1.a();
        n3.i0 i0VarZ = y0Var.z();
        BodySmall = TextStyle.c(textStyleA3, 0L, y0Var.B(), y0Var.D(), null, null, i0VarZ, null, y0Var.C(), null, null, null, 0L, null, null, null, 0, 0, y0Var.A(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA4 = c1.a();
        n3.i0 i0VarJ = y0Var.J();
        DisplayLarge = TextStyle.c(textStyleA4, 0L, y0Var.L(), y0Var.N(), null, null, i0VarJ, null, y0Var.M(), null, null, null, 0L, null, null, null, 0, 0, y0Var.K(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA5 = c1.a();
        n3.i0 i0VarT = y0Var.T();
        DisplayMedium = TextStyle.c(textStyleA5, 0L, y0Var.V(), y0Var.X(), null, null, i0VarT, null, y0Var.W(), null, null, null, 0L, null, null, null, 0, 0, y0Var.U(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA6 = c1.a();
        n3.i0 i0VarD0 = y0Var.d0();
        DisplaySmall = TextStyle.c(textStyleA6, 0L, y0Var.f0(), y0Var.h0(), null, null, i0VarD0, null, y0Var.g0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.e0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA7 = c1.a();
        n3.i0 i0VarN0 = y0Var.n0();
        HeadlineLarge = TextStyle.c(textStyleA7, 0L, y0Var.p0(), y0Var.r0(), null, null, i0VarN0, null, y0Var.q0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.o0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA8 = c1.a();
        n3.i0 i0VarX0 = y0Var.x0();
        HeadlineMedium = TextStyle.c(textStyleA8, 0L, y0Var.z0(), y0Var.B0(), null, null, i0VarX0, null, y0Var.A0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.y0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA9 = c1.a();
        n3.i0 i0VarH0 = y0Var.H0();
        HeadlineSmall = TextStyle.c(textStyleA9, 0L, y0Var.J0(), y0Var.L0(), null, null, i0VarH0, null, y0Var.K0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.I0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA10 = c1.a();
        n3.i0 i0VarR0 = y0Var.R0();
        LabelLarge = TextStyle.c(textStyleA10, 0L, y0Var.T0(), y0Var.V0(), null, null, i0VarR0, null, y0Var.U0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.S0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA11 = c1.a();
        n3.i0 i0VarB1 = y0Var.b1();
        LabelMedium = TextStyle.c(textStyleA11, 0L, y0Var.d1(), y0Var.f1(), null, null, i0VarB1, null, y0Var.e1(), null, null, null, 0L, null, null, null, 0, 0, y0Var.c1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA12 = c1.a();
        n3.i0 i0VarL1 = y0Var.l1();
        LabelSmall = TextStyle.c(textStyleA12, 0L, y0Var.n1(), y0Var.p1(), null, null, i0VarL1, null, y0Var.o1(), null, null, null, 0L, null, null, null, 0, 0, y0Var.m1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA13 = c1.a();
        n3.i0 i0VarV1 = y0Var.v1();
        TitleLarge = TextStyle.c(textStyleA13, 0L, y0Var.x1(), y0Var.z1(), null, null, i0VarV1, null, y0Var.y1(), null, null, null, 0L, null, null, null, 0, 0, y0Var.w1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA14 = c1.a();
        n3.i0 i0VarF1 = y0Var.F1();
        TitleMedium = TextStyle.c(textStyleA14, 0L, y0Var.H1(), y0Var.J1(), null, null, i0VarF1, null, y0Var.I1(), null, null, null, 0L, null, null, null, 0, 0, y0Var.G1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA15 = c1.a();
        n3.i0 i0VarP1 = y0Var.P1();
        TitleSmall = TextStyle.c(textStyleA15, 0L, y0Var.R1(), y0Var.T1(), null, null, i0VarP1, null, y0Var.S1(), null, null, null, 0L, null, null, null, 0, 0, y0Var.Q1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA16 = c1.a();
        n3.i0 i0VarA = y0Var.a();
        BodyLargeEmphasized = TextStyle.c(textStyleA16, 0L, y0Var.c(), y0Var.e(), null, null, i0VarA, null, y0Var.d(), null, null, null, 0L, null, null, null, 0, 0, y0Var.b(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA17 = c1.a();
        n3.i0 i0VarK = y0Var.k();
        BodyMediumEmphasized = TextStyle.c(textStyleA17, 0L, y0Var.m(), y0Var.o(), null, null, i0VarK, null, y0Var.n(), null, null, null, 0L, null, null, null, 0, 0, y0Var.l(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA18 = c1.a();
        n3.i0 i0VarU = y0Var.u();
        BodySmallEmphasized = TextStyle.c(textStyleA18, 0L, y0Var.w(), y0Var.y(), null, null, i0VarU, null, y0Var.x(), null, null, null, 0L, null, null, null, 0, 0, y0Var.v(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA19 = c1.a();
        n3.i0 i0VarE = y0Var.E();
        DisplayLargeEmphasized = TextStyle.c(textStyleA19, 0L, y0Var.G(), y0Var.I(), null, null, i0VarE, null, y0Var.H(), null, null, null, 0L, null, null, null, 0, 0, y0Var.F(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA20 = c1.a();
        n3.i0 i0VarO = y0Var.O();
        DisplayMediumEmphasized = TextStyle.c(textStyleA20, 0L, y0Var.Q(), y0Var.S(), null, null, i0VarO, null, y0Var.R(), null, null, null, 0L, null, null, null, 0, 0, y0Var.P(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA21 = c1.a();
        n3.i0 i0VarY = y0Var.Y();
        DisplaySmallEmphasized = TextStyle.c(textStyleA21, 0L, y0Var.a0(), y0Var.c0(), null, null, i0VarY, null, y0Var.b0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.Z(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA22 = c1.a();
        n3.i0 i0VarI0 = y0Var.i0();
        HeadlineLargeEmphasized = TextStyle.c(textStyleA22, 0L, y0Var.k0(), y0Var.m0(), null, null, i0VarI0, null, y0Var.l0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.j0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA23 = c1.a();
        n3.i0 i0VarS0 = y0Var.s0();
        HeadlineMediumEmphasized = TextStyle.c(textStyleA23, 0L, y0Var.u0(), y0Var.w0(), null, null, i0VarS0, null, y0Var.v0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.t0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA24 = c1.a();
        n3.i0 i0VarC0 = y0Var.C0();
        HeadlineSmallEmphasized = TextStyle.c(textStyleA24, 0L, y0Var.E0(), y0Var.G0(), null, null, i0VarC0, null, y0Var.F0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.D0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA25 = c1.a();
        n3.i0 i0VarM0 = y0Var.M0();
        LabelLargeEmphasized = TextStyle.c(textStyleA25, 0L, y0Var.O0(), y0Var.Q0(), null, null, i0VarM0, null, y0Var.P0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.N0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA26 = c1.a();
        n3.i0 i0VarW0 = y0Var.W0();
        LabelMediumEmphasized = TextStyle.c(textStyleA26, 0L, y0Var.Y0(), y0Var.a1(), null, null, i0VarW0, null, y0Var.Z0(), null, null, null, 0L, null, null, null, 0, 0, y0Var.X0(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA27 = c1.a();
        n3.i0 i0VarG1 = y0Var.g1();
        LabelSmallEmphasized = TextStyle.c(textStyleA27, 0L, y0Var.i1(), y0Var.k1(), null, null, i0VarG1, null, y0Var.j1(), null, null, null, 0L, null, null, null, 0, 0, y0Var.h1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA28 = c1.a();
        n3.i0 i0VarQ1 = y0Var.q1();
        TitleLargeEmphasized = TextStyle.c(textStyleA28, 0L, y0Var.s1(), y0Var.u1(), null, null, i0VarQ1, null, y0Var.t1(), null, null, null, 0L, null, null, null, 0, 0, y0Var.r1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA29 = c1.a();
        n3.i0 i0VarA1 = y0Var.A1();
        TitleMediumEmphasized = TextStyle.c(textStyleA29, 0L, y0Var.C1(), y0Var.E1(), null, null, i0VarA1, null, y0Var.D1(), null, null, null, 0L, null, null, null, 0, 0, y0Var.B1(), null, null, null, 0, 0, null, 16645977, null);
        TextStyle textStyleA30 = c1.a();
        n3.i0 i0VarK1 = y0Var.K1();
        TitleSmallEmphasized = TextStyle.c(textStyleA30, 0L, y0Var.M1(), y0Var.O1(), null, null, i0VarK1, null, y0Var.N1(), null, null, null, 0L, null, null, null, 0, 0, y0Var.L1(), null, null, null, 0, 0, null, 16645977, null);
    }

    private b1() {
    }

    @NotNull
    public final TextStyle A() {
        return TitleMedium;
    }

    @NotNull
    public final TextStyle B() {
        return TitleMediumEmphasized;
    }

    @NotNull
    public final TextStyle C() {
        return TitleSmall;
    }

    @NotNull
    public final TextStyle D() {
        return TitleSmallEmphasized;
    }

    @NotNull
    public final TextStyle a() {
        return BodyLarge;
    }

    @NotNull
    public final TextStyle b() {
        return BodyLargeEmphasized;
    }

    @NotNull
    public final TextStyle c() {
        return BodyMedium;
    }

    @NotNull
    public final TextStyle d() {
        return BodyMediumEmphasized;
    }

    @NotNull
    public final TextStyle e() {
        return BodySmall;
    }

    @NotNull
    public final TextStyle f() {
        return BodySmallEmphasized;
    }

    @NotNull
    public final TextStyle g() {
        return DisplayLarge;
    }

    @NotNull
    public final TextStyle h() {
        return DisplayLargeEmphasized;
    }

    @NotNull
    public final TextStyle i() {
        return DisplayMedium;
    }

    @NotNull
    public final TextStyle j() {
        return DisplayMediumEmphasized;
    }

    @NotNull
    public final TextStyle k() {
        return DisplaySmall;
    }

    @NotNull
    public final TextStyle l() {
        return DisplaySmallEmphasized;
    }

    @NotNull
    public final TextStyle m() {
        return HeadlineLarge;
    }

    @NotNull
    public final TextStyle n() {
        return HeadlineLargeEmphasized;
    }

    @NotNull
    public final TextStyle o() {
        return HeadlineMedium;
    }

    @NotNull
    public final TextStyle p() {
        return HeadlineMediumEmphasized;
    }

    @NotNull
    public final TextStyle q() {
        return HeadlineSmall;
    }

    @NotNull
    public final TextStyle r() {
        return HeadlineSmallEmphasized;
    }

    @NotNull
    public final TextStyle s() {
        return LabelLarge;
    }

    @NotNull
    public final TextStyle t() {
        return LabelLargeEmphasized;
    }

    @NotNull
    public final TextStyle u() {
        return LabelMedium;
    }

    @NotNull
    public final TextStyle v() {
        return LabelMediumEmphasized;
    }

    @NotNull
    public final TextStyle w() {
        return LabelSmall;
    }

    @NotNull
    public final TextStyle x() {
        return LabelSmallEmphasized;
    }

    @NotNull
    public final TextStyle y() {
        return TitleLarge;
    }

    @NotNull
    public final TextStyle z() {
        return TitleLargeEmphasized;
    }
}
