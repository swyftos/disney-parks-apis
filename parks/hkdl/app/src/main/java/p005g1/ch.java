package p005g1;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.window.q;
import j1.g0;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.h;
import u3.i;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u001c\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\b\f\u0010\u001eR\u0011\u0010#\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\"¨\u0006%"}, d2 = {"Lg1/ch;", "", "<init>", "()V", "Lg1/ah;", "positioning", "Lu3/h;", "spacingBetweenTooltipAndAnchor", "Landroidx/compose/ui/window/q;", "e", "(IFLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/window/q;", "Lu3/k;", "b", "J", "getCaretSize-MYxV2XQ", "()J", "caretSize", "c", "F", "d", "()F", "plainTooltipMaxWidth", "getRichTooltipMaxWidth-D9Ej5fM", "richTooltipMaxWidth", "Lg1/s5;", "Lg1/s5;", "getDefaultCaretShape$material3", "()Lg1/s5;", "DefaultCaretShape", "Landroidx/compose/ui/graphics/x1;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/x1;", "plainTooltipContainerShape", "Landroidx/compose/ui/graphics/i0;", "a", "(Landroidx/compose/runtime/Composer;I)J", "plainTooltipContainerColor", "plainTooltipContentColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1654:1\n1#2:1655\n75#3:1656\n75#3:1663\n75#3:1670\n75#3:1677\n1282#4,6:1657\n1282#4,6:1664\n1282#4,6:1671\n1282#4,6:1678\n113#5:1684\n113#5:1685\n113#5:1686\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n*L\n710#1:1656\n749#1:1663\n802#1:1670\n852#1:1677\n711#1:1657,6\n750#1:1664,6\n803#1:1671,6\n853#1:1678,6\n638#1:1684\n641#1:1685\n644#1:1686\n*E\n"})
public final class ch {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ch f12918a = new ch();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long caretSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float plainTooltipMaxWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float richTooltipMaxWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private static final s5 DefaultCaretShape;

    static {
        long jA = i.a(h.h(16), h.h(8));
        caretSize = jA;
        plainTooltipMaxWidth = h.h(200);
        richTooltipMaxWidth = h.h(320);
        DefaultCaretShape = new s5(jA, null);
    }

    private ch() {
    }

    @JvmName(name = "getPlainTooltipContainerColor")
    public final long a(Composer composer, int i6) {
        if (d.P()) {
            d.Y(102696215, i6, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerColor> (Tooltip.kt:626)");
        }
        long jN = d2.n(g0.f17757a.a(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return jN;
    }

    @JvmName(name = "getPlainTooltipContainerShape")
    public final x1 b(Composer composer, int i6) {
        if (d.P()) {
            d.Y(49570325, i6, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerShape> (Tooltip.kt:622)");
        }
        x1 x1VarI = bc.i(g0.f17757a.b(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return x1VarI;
    }

    @JvmName(name = "getPlainTooltipContentColor")
    public final long c(Composer composer, int i6) {
        if (d.P()) {
            d.Y(-1982928937, i6, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContentColor> (Tooltip.kt:630)");
        }
        long jN = d2.n(g0.f17757a.c(), composer, 6);
        if (d.P()) {
            d.X();
        }
        return jN;
    }

    public final float d() {
        return plainTooltipMaxWidth;
    }

    public final q e(int i6, float f6, Composer composer, int i7, int i8) {
        if ((i8 & 2) != 0) {
            f6 = jh.p();
        }
        if (d.P()) {
            d.Y(-573803578, i7, -1, "androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider (Tooltip.kt:849)");
        }
        int iO1 = ((u3.d) composer.p(g1.f())).o1(f6);
        boolean z6 = composer.z(iO1) | ((((i7 & 14) ^ 6) > 4 && composer.z(i6)) || (i7 & 6) == 4);
        Object objO = composer.O();
        if (z6 || objO == Composer.INSTANCE.a()) {
            objO = new lh(i6, iO1, null);
            composer.I(objO);
        }
        lh lhVar = (lh) objO;
        if (d.P()) {
            d.X();
        }
        return lhVar;
    }
}
