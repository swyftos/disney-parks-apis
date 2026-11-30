package m1;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bd\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b*\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b0\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b2\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b4\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b6\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b8\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b:\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u0010=\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b<\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010?\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b>\u0010\u0006\u001a\u0004\b<\u0010\bR\u0017\u0010A\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b@\u0010\u0006\u001a\u0004\b>\u0010\bR\u0017\u0010C\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bB\u0010\u0006\u001a\u0004\b@\u0010\bR\u0017\u0010E\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bD\u0010\u0006\u001a\u0004\bB\u0010\bR\u0017\u0010G\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bF\u0010\u0006\u001a\u0004\bD\u0010\bR\u0017\u0010I\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bH\u0010\u0006\u001a\u0004\bF\u0010\bR\u0017\u0010K\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bJ\u0010\u0006\u001a\u0004\bH\u0010\bR\u0017\u0010L\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0006\u001a\u0004\bJ\u0010\bR\u0017\u0010N\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010\u0006\u001a\u0004\b\u0006\u0010\bR\u0017\u0010P\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bO\u0010\u0006\u001a\u0004\bM\u0010\bR\u0017\u0010R\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bQ\u0010\u0006\u001a\u0004\bO\u0010\bR\u0017\u0010T\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bS\u0010\u0006\u001a\u0004\bQ\u0010\bR\u0017\u0010V\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bU\u0010\u0006\u001a\u0004\bS\u0010\bR\u0017\u0010X\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bW\u0010\u0006\u001a\u0004\bU\u0010\bR\u0017\u0010Z\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bY\u0010\u0006\u001a\u0004\bW\u0010\bR\u0017\u0010]\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b[\u0010\u0006\u001a\u0004\b\\\u0010\bR\u0017\u0010_\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b^\u0010\u0006\u001a\u0004\bY\u0010\bR\u0017\u0010a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b`\u0010\u0006\u001a\u0004\b[\u0010\bR\u0017\u0010c\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bb\u0010\u0006\u001a\u0004\b^\u0010\bR\u0017\u0010e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bd\u0010\u0006\u001a\u0004\b`\u0010\bR\u0017\u0010g\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bf\u0010\u0006\u001a\u0004\bb\u0010\b¨\u0006h"}, d2 = {"Lm1/m;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/i0;", "b", "J", "a", "()J", "Background", "c", "Error", "d", "ErrorContainer", "e", "InverseOnSurface", "f", "InversePrimary", "g", "InverseSurface", "h", "OnBackground", "i", "OnError", "j", "OnErrorContainer", "k", "OnPrimary", "l", "OnPrimaryContainer", "m", "OnPrimaryFixed", "n", "OnPrimaryFixedVariant", "o", "OnSecondary", "p", "OnSecondaryContainer", "q", "OnSecondaryFixed", "r", "OnSecondaryFixedVariant", "s", "OnSurface", "t", "OnSurfaceVariant", "u", "OnTertiary", "v", "OnTertiaryContainer", "w", "OnTertiaryFixed", "x", "OnTertiaryFixedVariant", "y", "Outline", "z", "OutlineVariant", "A", "Primary", "B", "PrimaryContainer", "C", "PrimaryFixed", "D", "PrimaryFixedDim", "E", "Scrim", "F", "Secondary", "G", "SecondaryContainer", "H", "SecondaryFixed", "I", "SecondaryFixedDim", "Surface", "K", "SurfaceBright", "L", "SurfaceContainer", "M", "SurfaceContainerHigh", "N", "SurfaceContainerHighest", "O", "SurfaceContainerLow", "P", "SurfaceContainerLowest", "Q", "SurfaceDim", "R", "getSurfaceTint-0d7_KjU", "SurfaceTint", "S", "SurfaceVariant", "T", "Tertiary", "U", "TertiaryContainer", "V", "TertiaryFixed", "W", "TertiaryFixedDim", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class m {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private static final long Primary;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private static final long PrimaryContainer;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private static final long PrimaryFixed;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private static final long PrimaryFixedDim;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private static final long Scrim;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private static final long Secondary;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private static final long SecondaryContainer;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private static final long SecondaryFixed;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private static final long SecondaryFixedDim;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private static final long Surface;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private static final long SurfaceBright;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private static final long SurfaceContainer;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private static final long SurfaceContainerHigh;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private static final long SurfaceContainerHighest;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private static final long SurfaceContainerLow;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private static final long SurfaceContainerLowest;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private static final long SurfaceDim;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private static final long SurfaceTint;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private static final long SurfaceVariant;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    private static final long Tertiary;

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    private static final long TertiaryContainer;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    private static final long TertiaryFixed;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    private static final long TertiaryFixedDim;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final m f18531a = new m();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long Background;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final long Error;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final long ErrorContainer;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final long InverseOnSurface;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final long InversePrimary;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final long InverseSurface;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final long OnBackground;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final long OnError;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final long OnErrorContainer;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final long OnPrimary;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private static final long OnPrimaryContainer;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private static final long OnPrimaryFixed;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private static final long OnPrimaryFixedVariant;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    private static final long OnSecondary;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    private static final long OnSecondaryContainer;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private static final long OnSecondaryFixed;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private static final long OnSecondaryFixedVariant;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private static final long OnSurface;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    private static final long OnSurfaceVariant;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    private static final long OnTertiary;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private static final long OnTertiaryContainer;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private static final long OnTertiaryFixed;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private static final long OnTertiaryFixedVariant;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private static final long Outline;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private static final long OutlineVariant;

    static {
        g0 g0Var = g0.f18337a;
        Background = g0Var.x();
        Error = g0Var.e();
        ErrorContainer = g0Var.g();
        InverseOnSurface = g0Var.v();
        InversePrimary = g0Var.I();
        InverseSurface = g0Var.m();
        OnBackground = g0Var.i();
        OnError = g0Var.b();
        OnErrorContainer = g0Var.a();
        OnPrimary = g0Var.E();
        OnPrimaryContainer = g0Var.D();
        OnPrimaryFixed = g0Var.D();
        OnPrimaryFixedVariant = g0Var.G();
        OnSecondary = g0Var.L();
        OnSecondaryContainer = g0Var.K();
        OnSecondaryFixed = g0Var.K();
        OnSecondaryFixedVariant = g0Var.N();
        OnSurface = g0Var.i();
        OnSurfaceVariant = g0Var.y();
        OnTertiary = g0Var.S();
        OnTertiaryContainer = g0Var.R();
        OnTertiaryFixed = g0Var.R();
        OnTertiaryFixedVariant = g0Var.U();
        Outline = g0Var.z();
        OutlineVariant = g0Var.B();
        long jH = g0Var.H();
        Primary = jH;
        PrimaryContainer = g0Var.J();
        PrimaryFixed = g0Var.J();
        PrimaryFixedDim = g0Var.I();
        Scrim = g0Var.h();
        Secondary = g0Var.O();
        SecondaryContainer = g0Var.Q();
        SecondaryFixed = g0Var.Q();
        SecondaryFixedDim = g0Var.P();
        Surface = g0Var.x();
        SurfaceBright = g0Var.x();
        SurfaceContainer = g0Var.u();
        SurfaceContainerHigh = g0Var.t();
        SurfaceContainerHighest = g0Var.s();
        SurfaceContainerLow = g0Var.w();
        SurfaceContainerLowest = g0Var.j();
        SurfaceDim = g0Var.r();
        SurfaceTint = jH;
        SurfaceVariant = g0Var.C();
        Tertiary = g0Var.V();
        TertiaryContainer = g0Var.X();
        TertiaryFixed = g0Var.X();
        TertiaryFixedDim = g0Var.W();
    }

    private m() {
    }

    public final long A() {
        return PrimaryContainer;
    }

    public final long B() {
        return PrimaryFixed;
    }

    public final long C() {
        return PrimaryFixedDim;
    }

    public final long D() {
        return Scrim;
    }

    public final long E() {
        return Secondary;
    }

    public final long F() {
        return SecondaryContainer;
    }

    public final long G() {
        return SecondaryFixed;
    }

    public final long H() {
        return SecondaryFixedDim;
    }

    public final long I() {
        return Surface;
    }

    public final long J() {
        return SurfaceBright;
    }

    public final long K() {
        return SurfaceContainer;
    }

    public final long L() {
        return SurfaceContainerHigh;
    }

    public final long M() {
        return SurfaceContainerHighest;
    }

    public final long N() {
        return SurfaceContainerLow;
    }

    public final long O() {
        return SurfaceContainerLowest;
    }

    public final long P() {
        return SurfaceDim;
    }

    public final long Q() {
        return SurfaceVariant;
    }

    public final long R() {
        return Tertiary;
    }

    public final long S() {
        return TertiaryContainer;
    }

    public final long T() {
        return TertiaryFixed;
    }

    public final long U() {
        return TertiaryFixedDim;
    }

    public final long a() {
        return Background;
    }

    public final long b() {
        return Error;
    }

    public final long c() {
        return ErrorContainer;
    }

    public final long d() {
        return InverseOnSurface;
    }

    public final long e() {
        return InversePrimary;
    }

    public final long f() {
        return InverseSurface;
    }

    public final long g() {
        return OnBackground;
    }

    public final long h() {
        return OnError;
    }

    public final long i() {
        return OnErrorContainer;
    }

    public final long j() {
        return OnPrimary;
    }

    public final long k() {
        return OnPrimaryContainer;
    }

    public final long l() {
        return OnPrimaryFixed;
    }

    public final long m() {
        return OnPrimaryFixedVariant;
    }

    public final long n() {
        return OnSecondary;
    }

    public final long o() {
        return OnSecondaryContainer;
    }

    public final long p() {
        return OnSecondaryFixed;
    }

    public final long q() {
        return OnSecondaryFixedVariant;
    }

    public final long r() {
        return OnSurface;
    }

    public final long s() {
        return OnSurfaceVariant;
    }

    public final long t() {
        return OnTertiary;
    }

    public final long u() {
        return OnTertiaryContainer;
    }

    public final long v() {
        return OnTertiaryFixed;
    }

    public final long w() {
        return OnTertiaryFixedVariant;
    }

    public final long x() {
        return Outline;
    }

    public final long y() {
        return OutlineVariant;
    }

    public final long z() {
        return Primary;
    }
}
