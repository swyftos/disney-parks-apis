package m1;

import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.RoundedCornerShape;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0015\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0006\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0012\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0018\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0006\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u001a\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0006\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\"\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u0006\u001a\u0004\b!\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0006\u001a\u0004\b\u0013\u0010\bR\u0017\u0010-\u001a\u00020(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b.\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u00104\u001a\u0002008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b\u0019\u00103R\u0017\u00106\u001a\u0002008\u0006¢\u0006\f\n\u0004\b5\u00102\u001a\u0004\b\u001b\u00103R\u0017\u00108\u001a\u0002008\u0006¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b\u001e\u00103R\u0017\u0010:\u001a\u0002008\u0006¢\u0006\f\n\u0004\b9\u00102\u001a\u0004\b \u00103R\u0017\u0010<\u001a\u0002008\u0006¢\u0006\f\n\u0004\b;\u00102\u001a\u0004\b#\u00103R\u0017\u0010>\u001a\u0002008\u0006¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\b&\u00103R\u0017\u0010@\u001a\u0002008\u0006¢\u0006\f\n\u0004\b?\u00102\u001a\u0004\b)\u00103R\u0017\u0010B\u001a\u0002008\u0006¢\u0006\f\n\u0004\bA\u00102\u001a\u0004\b.\u00103R\u0017\u0010D\u001a\u0002008\u0006¢\u0006\f\n\u0004\bC\u00102\u001a\u0004\b1\u00103¨\u0006E"}, d2 = {"Lm1/n0;", "", "<init>", "()V", "Lo0/g;", "b", "Lo0/g;", "a", "()Lo0/g;", "CornerExtraExtraLarge", "c", "CornerExtraLarge", "d", "CornerExtraLargeIncreased", "e", "getCornerExtraLargeTop", "CornerExtraLargeTop", "f", "CornerExtraSmall", "g", "getCornerExtraSmallTop", "CornerExtraSmallTop", "h", "getCornerFull", "CornerFull", "i", "CornerLarge", "j", "getCornerLargeEnd", "CornerLargeEnd", "k", "CornerLargeIncreased", "l", "getCornerLargeStart", "CornerLargeStart", "m", "getCornerLargeTop", "CornerLargeTop", "n", "CornerMedium", "Landroidx/compose/ui/graphics/x1;", "o", "Landroidx/compose/ui/graphics/x1;", "getCornerNone", "()Landroidx/compose/ui/graphics/x1;", "CornerNone", "p", "CornerSmall", "Lo0/b;", "q", "Lo0/b;", "()Lo0/b;", "CornerValueExtraExtraLarge", "r", "CornerValueExtraLarge", "s", "CornerValueExtraLargeIncreased", "t", "CornerValueExtraSmall", "u", "CornerValueLarge", "v", "CornerValueLargeIncreased", "w", "CornerValueMedium", "x", "CornerValueNone", "y", "CornerValueSmall", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShapeTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShapeTokens.kt\nandroidx/compose/material3/tokens/ShapeTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,83:1\n118#2:84\n118#2:85\n118#2:86\n118#2:87\n118#2:88\n118#2:89\n118#2:90\n118#2:91\n118#2:92\n118#2:93\n118#2:94\n118#2:95\n118#2:96\n118#2:97\n118#2:98\n118#2:99\n118#2:100\n118#2:101\n118#2:102\n118#2:103\n118#2:104\n118#2:105\n118#2:106\n118#2:107\n118#2:108\n118#2:109\n118#2:110\n118#2:111\n118#2:112\n118#2:113\n118#2:114\n118#2:115\n118#2:116\n118#2:117\n118#2:118\n118#2:119\n118#2:120\n*S KotlinDebug\n*F\n+ 1 ShapeTokens.kt\nandroidx/compose/material3/tokens/ShapeTokens\n*L\n28#1:84\n29#1:85\n30#1:86\n33#1:87\n34#1:88\n35#1:89\n36#1:90\n38#1:91\n41#1:92\n42#1:93\n43#1:94\n44#1:95\n47#1:96\n50#1:97\n51#1:98\n52#1:99\n53#1:100\n55#1:101\n58#1:102\n59#1:103\n60#1:104\n61#1:105\n65#1:106\n66#1:107\n67#1:108\n68#1:109\n70#1:110\n72#1:111\n73#1:112\n74#1:113\n75#1:114\n76#1:115\n77#1:116\n78#1:117\n79#1:118\n80#1:119\n81#1:120\n*E\n"})
public final class n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerExtraExtraLarge;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerExtraLarge;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerExtraLargeIncreased;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerExtraLargeTop;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerExtraSmall;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerExtraSmallTop;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerLarge;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerLargeEnd;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerLargeIncreased;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerLargeStart;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerLargeTop;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerMedium;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerSmall;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final o0.b CornerValueExtraExtraLarge;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final o0.b CornerValueExtraLarge;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final o0.b CornerValueExtraLargeIncreased;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final o0.b CornerValueExtraSmall;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final o0.b CornerValueLarge;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final o0.b CornerValueLargeIncreased;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final o0.b CornerValueMedium;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final o0.b CornerValueNone;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final o0.b CornerValueSmall;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final n0 f18557a = new n0();

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final RoundedCornerShape CornerFull = o0.h.g();

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final x1 CornerNone = q1.a();

    static {
        float f6 = (float) 48.0d;
        CornerExtraExtraLarge = o0.h.d(x3.h.h(f6));
        float f7 = (float) 28.0d;
        CornerExtraLarge = o0.h.d(x3.h.h(f7));
        float f8 = (float) 32.0d;
        CornerExtraLargeIncreased = o0.h.d(x3.h.h(f8));
        float f9 = (float) 0.0d;
        CornerExtraLargeTop = o0.h.e(x3.h.h(f7), x3.h.h(f7), x3.h.h(f9), x3.h.h(f9));
        float f10 = (float) 4.0d;
        CornerExtraSmall = o0.h.d(x3.h.h(f10));
        CornerExtraSmallTop = o0.h.e(x3.h.h(f10), x3.h.h(f10), x3.h.h(f9), x3.h.h(f9));
        float f11 = (float) 16.0d;
        CornerLarge = o0.h.d(x3.h.h(f11));
        CornerLargeEnd = o0.h.e(x3.h.h(f9), x3.h.h(f11), x3.h.h(f11), x3.h.h(f9));
        float f12 = (float) 20.0d;
        CornerLargeIncreased = o0.h.d(x3.h.h(f12));
        CornerLargeStart = o0.h.e(x3.h.h(f11), x3.h.h(f9), x3.h.h(f9), x3.h.h(f11));
        CornerLargeTop = o0.h.e(x3.h.h(f11), x3.h.h(f11), x3.h.h(f9), x3.h.h(f9));
        float f13 = (float) 12.0d;
        CornerMedium = o0.h.d(x3.h.h(f13));
        float f14 = (float) 8.0d;
        CornerSmall = o0.h.d(x3.h.h(f14));
        CornerValueExtraExtraLarge = o0.c.b(x3.h.h(f6));
        CornerValueExtraLarge = o0.c.b(x3.h.h(f7));
        CornerValueExtraLargeIncreased = o0.c.b(x3.h.h(f8));
        CornerValueExtraSmall = o0.c.b(x3.h.h(f10));
        CornerValueLarge = o0.c.b(x3.h.h(f11));
        CornerValueLargeIncreased = o0.c.b(x3.h.h(f12));
        CornerValueMedium = o0.c.b(x3.h.h(f13));
        CornerValueNone = o0.c.b(x3.h.h(f9));
        CornerValueSmall = o0.c.b(x3.h.h(f14));
    }

    private n0() {
    }

    @NotNull
    public final RoundedCornerShape a() {
        return CornerExtraExtraLarge;
    }

    @NotNull
    public final RoundedCornerShape b() {
        return CornerExtraLarge;
    }

    @NotNull
    public final RoundedCornerShape c() {
        return CornerExtraLargeIncreased;
    }

    @NotNull
    public final RoundedCornerShape d() {
        return CornerExtraSmall;
    }

    @NotNull
    public final RoundedCornerShape e() {
        return CornerLarge;
    }

    @NotNull
    public final RoundedCornerShape f() {
        return CornerLargeIncreased;
    }

    @NotNull
    public final RoundedCornerShape g() {
        return CornerMedium;
    }

    @NotNull
    public final RoundedCornerShape h() {
        return CornerSmall;
    }

    @NotNull
    public final o0.b i() {
        return CornerValueExtraExtraLarge;
    }

    @NotNull
    public final o0.b j() {
        return CornerValueExtraLarge;
    }

    @NotNull
    public final o0.b k() {
        return CornerValueExtraLargeIncreased;
    }

    @NotNull
    public final o0.b l() {
        return CornerValueExtraSmall;
    }

    @NotNull
    public final o0.b m() {
        return CornerValueLarge;
    }

    @NotNull
    public final o0.b n() {
        return CornerValueLargeIncreased;
    }

    @NotNull
    public final o0.b o() {
        return CornerValueMedium;
    }

    @NotNull
    public final o0.b p() {
        return CornerValueNone;
    }

    @NotNull
    public final o0.b q() {
        return CornerValueSmall;
    }
}
