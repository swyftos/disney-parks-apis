package p004i1;

import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.window.q;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import m1.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.m;
import p008n1.w;
import x3.d;
import x3.h;
import x3.i;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0015\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u001a\u0010\u001c\u001a\u00020\u00188\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001f\u001a\u00020\u001d8G¢\u0006\u0006\u001a\u0004\b\f\u0010\u001eR\u0011\u0010#\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0011\u0010$\u001a\u00020 8G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\"¨\u0006%"}, d2 = {"Li1/ki;", "", "<init>", "()V", "Li1/ii;", "positioning", "Lx3/h;", "spacingBetweenTooltipAndAnchor", "Landroidx/compose/ui/window/q;", "e", "(IFLn1/m;II)Landroidx/compose/ui/window/q;", "Lx3/k;", "b", "J", "getCaretSize-MYxV2XQ", "()J", "caretSize", "c", "F", "d", "()F", "plainTooltipMaxWidth", "getRichTooltipMaxWidth-D9Ej5fM", "richTooltipMaxWidth", "Li1/w5;", "Li1/w5;", "getDefaultCaretShape$material3", "()Li1/w5;", "DefaultCaretShape", "Landroidx/compose/ui/graphics/x1;", "(Ln1/m;I)Landroidx/compose/ui/graphics/x1;", "plainTooltipContainerShape", "Landroidx/compose/ui/graphics/i0;", "a", "(Ln1/m;I)J", "plainTooltipContainerColor", "plainTooltipContentColor", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1654:1\n1#2:1655\n75#3:1656\n75#3:1663\n75#3:1670\n75#3:1677\n1282#4,6:1657\n1282#4,6:1664\n1282#4,6:1671\n1282#4,6:1678\n113#5:1684\n113#5:1685\n113#5:1686\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults\n*L\n710#1:1656\n749#1:1663\n802#1:1670\n852#1:1677\n711#1:1657,6\n750#1:1664,6\n803#1:1671,6\n853#1:1678,6\n638#1:1684\n641#1:1685\n644#1:1686\n*E\n"})
public final class ki {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final ki f14071a = new ki();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final long caretSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float plainTooltipMaxWidth;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private static final float richTooltipMaxWidth;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final w5 DefaultCaretShape;

    static {
        long jA = i.a(h.h(16), h.h(8));
        caretSize = jA;
        plainTooltipMaxWidth = h.h(200);
        richTooltipMaxWidth = h.h(320);
        DefaultCaretShape = new w5(jA, null);
    }

    private ki() {
    }

    @JvmName(name = "getPlainTooltipContainerColor")
    public final long a(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(102696215, i6, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerColor> (Tooltip.kt:626)");
        }
        long jN = h2.n(h0.f18415a.a(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    @JvmName(name = "getPlainTooltipContainerShape")
    @NotNull
    public final x1 b(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(49570325, i6, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContainerShape> (Tooltip.kt:622)");
        }
        x1 x1VarI = vc.i(h0.f18415a.b(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return x1VarI;
    }

    @JvmName(name = "getPlainTooltipContentColor")
    public final long c(@Nullable m mVar, int i6) {
        if (w.P()) {
            w.Y(-1982928937, i6, -1, "androidx.compose.material3.TooltipDefaults.<get-plainTooltipContentColor> (Tooltip.kt:630)");
        }
        long jN = h2.n(h0.f18415a.c(), mVar, 6);
        if (w.P()) {
            w.X();
        }
        return jN;
    }

    public final float d() {
        return plainTooltipMaxWidth;
    }

    @NotNull
    public final q e(int i6, float f6, @Nullable m mVar, int i7, int i8) {
        if ((i8 & 2) != 0) {
            f6 = ri.p();
        }
        if (w.P()) {
            w.Y(-573803578, i7, -1, "androidx.compose.material3.TooltipDefaults.rememberTooltipPositionProvider (Tooltip.kt:849)");
        }
        int iR1 = ((d) mVar.l(g1.f())).r1(f6);
        boolean zW = mVar.w(iR1) | ((((i7 & 14) ^ 6) > 4 && mVar.w(i6)) || (i7 & 6) == 4);
        Object objN = mVar.N();
        if (zW || objN == m.INSTANCE.a()) {
            objN = new ti(i6, iR1, null);
            mVar.G(objN);
        }
        ti tiVar = (ti) objN;
        if (w.P()) {
            w.X();
        }
        return tiVar;
    }
}
