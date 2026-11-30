package kotlin;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.u;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import com.baidu.location.LocationConst;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\u00122\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0017\u0010 \u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b!\u0010\"R\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b$\u0010\u0018\u001a\u0004\b\u001d\u0010\"R\u0017\u0010(\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010\u0018\u001a\u0004\b'\u0010\"R\u0017\u0010*\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b)\u0010\"R\u0017\u0010,\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b+\u0010\"R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0018R\u0017\u00100\u001a\u00020\u001c8\u0006¢\u0006\f\n\u0004\b/\u0010\u001e\u001a\u0004\b&\u0010\u001fR\u0011\u00103\u001a\u0002018G¢\u0006\u0006\u001a\u0004\b$\u00102¨\u00064"}, d2 = {"Lb1/x;", "", "<init>", "()V", "Lu3/h;", "defaultElevation", "pressedElevation", "disabledElevation", "hoveredElevation", "focusedElevation", "Lb1/y;", "b", "(FFFFFLandroidx/compose/runtime/Composer;II)Lb1/y;", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "disabledBackgroundColor", "disabledContentColor", "Lb1/w;", "a", "(JJJJLandroidx/compose/runtime/Composer;II)Lb1/w;", "h", "(JJJLandroidx/compose/runtime/Composer;II)Lb1/w;", "i", "F", "ButtonHorizontalPadding", "c", "ButtonVerticalPadding", "Landroidx/compose/foundation/layout/r2;", "d", "Landroidx/compose/foundation/layout/r2;", "()Landroidx/compose/foundation/layout/r2;", "ContentPadding", "e", "()F", "MinWidth", "f", "MinHeight", "g", "getIconSize-D9Ej5fM", "IconSize", "getIconSpacing-D9Ej5fM", "IconSpacing", "getOutlinedBorderSize-D9Ej5fM", "OutlinedBorderSize", "j", "TextButtonHorizontalPadding", "k", "TextButtonContentPadding", "Landroidx/compose/foundation/t;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/t;", "outlinedBorder", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonDefaults\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,613:1\n113#2:614\n113#2:615\n113#2:616\n113#2:617\n113#2:618\n113#2:619\n113#2:620\n113#2:621\n113#2:622\n113#2:623\n113#2:630\n113#2:631\n113#2:632\n113#2:633\n113#2:634\n113#2:635\n113#2:636\n113#2:637\n1282#3,6:624\n*S KotlinDebug\n*F\n+ 1 Button.kt\nandroidx/compose/material/ButtonDefaults\n*L\n344#1:614\n345#1:615\n346#1:616\n352#1:617\n353#1:618\n370#1:619\n371#1:620\n372#1:621\n373#1:622\n374#1:623\n294#1:630\n295#1:631\n310#1:632\n316#1:633\n323#1:634\n330#1:635\n468#1:636\n479#1:637\n376#1:624,6\n*E\n"})
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f9848a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonHorizontalPadding;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float ButtonVerticalPadding;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final r2 ContentPadding;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final float MinWidth;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static final float MinHeight;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private static final float IconSize;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static final float IconSpacing;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static final float OutlinedBorderSize;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private static final float TextButtonHorizontalPadding;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private static final r2 TextButtonContentPadding;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f9859l = 0;

    static {
        float fH = h.h(16);
        ButtonHorizontalPadding = fH;
        float f6 = 8;
        float fH2 = h.h(f6);
        ButtonVerticalPadding = fH2;
        r2 r2VarH = o2.h(fH, fH2, fH, fH2);
        ContentPadding = r2VarH;
        MinWidth = h.h(64);
        MinHeight = h.h(36);
        IconSize = h.h(18);
        IconSpacing = h.h(f6);
        OutlinedBorderSize = h.h(1);
        float fH3 = h.h(f6);
        TextButtonHorizontalPadding = fH3;
        TextButtonContentPadding = o2.h(fH3, r2VarH.getTop(), fH3, r2VarH.getBottom());
    }

    private x() {
    }

    public final w a(long j6, long j7, long j8, long j9, Composer composer, int i6, int i7) {
        long jH;
        long j10 = (i7 & 1) != 0 ? s2.f9692a.a(composer, 6).j() : j6;
        long jD = (i7 & 2) != 0 ? f0.d(j10, composer, i6 & 14) : j7;
        if ((i7 & 4) != 0) {
            s2 s2Var = s2.f9692a;
            jH = k0.h(i0.p(s2Var.a(composer, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), s2Var.a(composer, 6).n());
        } else {
            jH = j8;
        }
        long jP = (i7 & 8) != 0 ? i0.p(s2.f9692a.a(composer, 6).i(), j0.f9263a.b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j9;
        if (d.P()) {
            d.Y(1870371134, i6, -1, "androidx.compose.material.ButtonDefaults.buttonColors (Button.kt:412)");
        }
        n0 n0Var = new n0(j10, jD, jH, jP, null);
        if (d.P()) {
            d.X();
        }
        return n0Var;
    }

    public final y b(float f6, float f7, float f8, float f9, float f10, Composer composer, int i6, int i7) {
        if ((i7 & 1) != 0) {
            f6 = h.h(2);
        }
        float f11 = f6;
        if ((i7 & 2) != 0) {
            f7 = h.h(8);
        }
        float f12 = f7;
        if ((i7 & 4) != 0) {
            f8 = h.h(0);
        }
        float f13 = f8;
        if ((i7 & 8) != 0) {
            f9 = h.h(4);
        }
        float f14 = f9;
        if ((i7 & 16) != 0) {
            f10 = h.h(4);
        }
        float f15 = f10;
        if (d.P()) {
            d.Y(-737170518, i6, -1, "androidx.compose.material.ButtonDefaults.elevation (Button.kt:374)");
        }
        boolean z6 = ((((i6 & 14) ^ 6) > 4 && composer.x(f11)) || (i6 & 6) == 4) | ((((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.x(f12)) || (i6 & 48) == 32) | ((((i6 & 896) ^ 384) > 256 && composer.x(f13)) || (i6 & 384) == 256) | ((((i6 & 7168) ^ 3072) > 2048 && composer.x(f14)) || (i6 & 3072) == 2048) | ((((57344 & i6) ^ 24576) > 16384 && composer.x(f15)) || (i6 & 24576) == 16384);
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            o0 o0Var = new o0(f11, f12, f13, f14, f15, null);
            composer.I(o0Var);
            objO = o0Var;
        }
        o0 o0Var2 = (o0) objO;
        if (d.P()) {
            d.X();
        }
        return o0Var2;
    }

    public final r2 c() {
        return ContentPadding;
    }

    public final float d() {
        return MinHeight;
    }

    public final float e() {
        return MinWidth;
    }

    @JvmName(name = "getOutlinedBorder")
    public final BorderStroke f(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-2091313033, i6, -1, "androidx.compose.material.ButtonDefaults.<get-outlinedBorder> (Button.kt:473)");
        }
        BorderStroke borderStrokeA = u.a(OutlinedBorderSize, i0.p(s2.f9692a.a(composer, 6).i(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null));
        if (d.P()) {
            d.X();
        }
        return borderStrokeA;
    }

    public final r2 g() {
        return TextButtonContentPadding;
    }

    public final w h(long j6, long j7, long j8, Composer composer, int i6, int i7) {
        long jN = (i7 & 1) != 0 ? s2.f9692a.a(composer, 6).n() : j6;
        long j9 = (i7 & 2) != 0 ? s2.f9692a.a(composer, 6).j() : j7;
        long jP = (i7 & 4) != 0 ? i0.p(s2.f9692a.a(composer, 6).i(), j0.f9263a.b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j8;
        if (d.P()) {
            d.Y(-2124406093, i6, -1, "androidx.compose.material.ButtonDefaults.outlinedButtonColors (Button.kt:434)");
        }
        n0 n0Var = new n0(jN, j9, jN, jP, null);
        if (d.P()) {
            d.X();
        }
        return n0Var;
    }

    public final w i(long j6, long j7, long j8, Composer composer, int i6, int i7) {
        long jH = (i7 & 1) != 0 ? i0.INSTANCE.h() : j6;
        long j9 = (i7 & 2) != 0 ? s2.f9692a.a(composer, 6).j() : j7;
        long jP = (i7 & 4) != 0 ? i0.p(s2.f9692a.a(composer, 6).i(), j0.f9263a.b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j8;
        if (d.P()) {
            d.Y(182742216, i6, -1, "androidx.compose.material.ButtonDefaults.textButtonColors (Button.kt:456)");
        }
        n0 n0Var = new n0(jH, j9, jH, jP, null);
        if (d.P()) {
            d.X();
        }
        return n0Var;
    }
}
