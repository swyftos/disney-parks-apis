package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.graphics.z1;
import e2.e;
import g2.d;
import g2.f;
import j1.i0;
import j1.k;
import j1.x;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.t;
import z.n1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0018\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R\u0017\u0010\u001d\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R \u0010!\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u0012\u0004\b \u0010\u0003\u001a\u0004\b\u001f\u0010\u0012R \u0010$\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0011\u0010\u0010\u0012\u0004\b#\u0010\u0003\u001a\u0004\b\"\u0010\u0012R \u0010'\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0010\u0012\u0004\b&\u0010\u0003\u001a\u0004\b\u001e\u0010\u0012R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(8\u0006¢\u0006\f\n\u0004\b\"\u0010*\u001a\u0004\b+\u0010,R\u0011\u0010/\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b%\u0010.R\u0011\u00100\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010.R\u0011\u00102\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b1\u0010.R\u0011\u00103\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001c\u0010.¨\u00064"}, d2 = {"Lg1/fa;", "", "<init>", "()V", "Lg2/f;", "drawScope", "Lu3/h;", "stopSize", "Landroidx/compose/ui/graphics/i0;", "color", "Landroidx/compose/ui/graphics/z1;", "strokeCap", "", "a", "(Lg2/f;FJI)V", "b", "F", "g", "()F", "CircularStrokeWidth", "c", "I", "j", "()I", "LinearStrokeCap", "d", "getCircularDeterminateStrokeCap-KaPHkGw", "CircularDeterminateStrokeCap", "e", "CircularIndeterminateStrokeCap", "f", "l", "getLinearTrackStopIndicatorSize-D9Ej5fM$annotations", "LinearTrackStopIndicatorSize", "i", "getLinearIndicatorTrackGapSize-D9Ej5fM$annotations", "LinearIndicatorTrackGapSize", "h", "getCircularIndicatorTrackGapSize-D9Ej5fM$annotations", "CircularIndicatorTrackGapSize", "Lz/n1;", "", "Lz/n1;", "getProgressAnimationSpec", "()Lz/n1;", "ProgressAnimationSpec", "(Landroidx/compose/runtime/Composer;I)J", "linearColor", "circularColor", "k", "linearTrackColor", "circularIndeterminateTrackColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProgressIndicator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorDefaults\n+ 2 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 6 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 7 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,1075:1\n61#2:1076\n61#2:1079\n57#2:1103\n61#2:1106\n57#2:1113\n61#2:1116\n70#3:1077\n70#3:1080\n60#3:1104\n70#3:1107\n53#3,3:1110\n60#3:1114\n70#3:1117\n53#3,3:1120\n53#3,3:1124\n22#4:1078\n22#4:1081\n22#4:1105\n22#4:1108\n22#4:1115\n22#4:1118\n74#5:1082\n167#6,6:1083\n249#6,14:1089\n30#7:1109\n30#7:1119\n33#8:1123\n*S KotlinDebug\n*F\n+ 1 ProgressIndicator.kt\nandroidx/compose/material3/ProgressIndicatorDefaults\n*L\n915#1:1076\n920#1:1079\n896#1:1103\n897#1:1106\n905#1:1113\n906#1:1116\n915#1:1077\n920#1:1080\n896#1:1104\n897#1:1107\n895#1:1110,3\n905#1:1114\n906#1:1117\n904#1:1120,3\n908#1:1124,3\n915#1:1078\n920#1:1081\n896#1:1105\n897#1:1108\n905#1:1115\n906#1:1118\n920#1:1082\n923#1:1083,6\n923#1:1089,14\n895#1:1109\n904#1:1119\n908#1:1123\n*E\n"})
public final class fa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final fa f13268a = new fa();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float CircularStrokeWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final int LinearStrokeCap;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final int CircularDeterminateStrokeCap;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final int CircularIndeterminateStrokeCap;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float LinearTrackStopIndicatorSize;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float LinearIndicatorTrackGapSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float CircularIndicatorTrackGapSize;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final n1<Float> ProgressAnimationSpec;

    static {
        k kVar = k.f17861a;
        CircularStrokeWidth = kVar.c();
        z1.Companion companion = z1.INSTANCE;
        LinearStrokeCap = companion.b();
        CircularDeterminateStrokeCap = companion.b();
        CircularIndeterminateStrokeCap = companion.b();
        x xVar = x.f18366a;
        LinearTrackStopIndicatorSize = xVar.b();
        LinearIndicatorTrackGapSize = xVar.c();
        CircularIndicatorTrackGapSize = kVar.b();
        ProgressAnimationSpec = new n1<>(1.0f, 50.0f, Float.valueOf(0.001f));
    }

    private fa() {
    }

    private static final void b(f fVar, int i6, long j6, float f6, float f7) {
        if (z1.e(i6, z1.INSTANCE.b())) {
            float f8 = f6 / 2.0f;
            float fIntBitsToFloat = (Float.intBitsToFloat((int) (fVar.b() >> 32)) - f8) - f7;
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) / 2.0f;
            f.g2(fVar, j6, f8, e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)))), 0.0f, null, null, 0, 120, null);
            return;
        }
        float fIntBitsToFloat3 = (Float.intBitsToFloat((int) (fVar.b() >> 32)) - f6) - f7;
        float fIntBitsToFloat4 = (Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) - f6) / 2.0f;
        f.L1(fVar, j6, e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L)), e2.k.d((((long) Float.floatToRawIntBits(f6)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f6)))), 0.0f, null, null, 0, 120, null);
    }

    public final void a(f drawScope, float stopSize, long color, int strokeCap) {
        float fMin = Math.min(drawScope.V1(stopSize), Float.intBitsToFloat((int) (drawScope.b() & 4294967295L)));
        float fV1 = drawScope.V1(C0338qa.D());
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (drawScope.b() & 4294967295L)) - fMin) / 2;
        float f6 = fIntBitsToFloat > fV1 ? fV1 : fIntBitsToFloat;
        if (drawScope.getLayoutDirection() != t.Rtl) {
            b(drawScope, strokeCap, color, fMin, f6);
            return;
        }
        long jH0 = drawScope.H0();
        d drawContext = drawScope.getDrawContext();
        long jB = drawContext.b();
        drawContext.e().u();
        try {
            drawContext.getTransform().f(-1.0f, 1.0f, jH0);
            b(drawScope, strokeCap, color, fMin, f6);
        } finally {
            drawContext.e().n();
            drawContext.f(jB);
        }
    }

    @JvmName(name = "getCircularColor")
    public final long c(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1803349725, i6, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularColor> (ProgressIndicator.kt:817)");
        }
        long jN = d2.n(i0.f17826a.a(), composer, 6);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return jN;
    }

    public final int d() {
        return CircularIndeterminateStrokeCap;
    }

    @JvmName(name = "getCircularIndeterminateTrackColor")
    public final long e(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1947901123, i6, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-circularIndeterminateTrackColor> (ProgressIndicator.kt:838)");
        }
        long jH = androidx.compose.ui.graphics.i0.INSTANCE.h();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return jH;
    }

    public final float f() {
        return CircularIndicatorTrackGapSize;
    }

    public final float g() {
        return CircularStrokeWidth;
    }

    @JvmName(name = "getLinearColor")
    public final long h(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-914312983, i6, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearColor> (ProgressIndicator.kt:813)");
        }
        long jN = d2.n(i0.f17826a.a(), composer, 6);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return jN;
    }

    public final float i() {
        return LinearIndicatorTrackGapSize;
    }

    public final int j() {
        return LinearStrokeCap;
    }

    @JvmName(name = "getLinearTrackColor")
    public final long k(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1677541593, i6, -1, "androidx.compose.material3.ProgressIndicatorDefaults.<get-linearTrackColor> (ProgressIndicator.kt:821)");
        }
        long jN = d2.n(i0.f17826a.b(), composer, 6);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return jN;
    }

    public final float l() {
        return LinearTrackStopIndicatorSize;
    }
}
