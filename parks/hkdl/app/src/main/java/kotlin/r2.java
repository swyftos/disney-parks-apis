package kotlin;

import a1.SelectionColors;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\n\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a'\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lb1/d0;", "colors", "La1/o2;", "e", "(Lb1/d0;Landroidx/compose/runtime/Composer;I)La1/o2;", "Landroidx/compose/ui/graphics/i0;", "selectionColor", "textColor", "backgroundColor", "d", "(JJJ)J", "", "a", "(JJJ)F", "selectionColorAlpha", "c", "(JFJJ)F", "foreground", "background", "b", "(JJ)F", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMaterialTextSelectionColors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MaterialTextSelectionColors.kt\nandroidx/compose/material/MaterialTextSelectionColorsKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,244:1\n646#2:245\n635#2:246\n75#3:247\n1282#4,6:248\n*S KotlinDebug\n*F\n+ 1 MaterialTextSelectionColors.kt\nandroidx/compose/material/MaterialTextSelectionColorsKt\n*L\n45#1:245\n45#1:246\n45#1:247\n47#1:248,6\n*E\n"})
public final class r2 {
    private static final float a(long j6, long j7, long j8) {
        int i6 = 0;
        float f6 = 0.2f;
        float f7 = 0.4f;
        float f8 = 0.4f;
        while (i6 < 7) {
            long j9 = j6;
            long j10 = j7;
            long j11 = j8;
            float fC = (c(j9, f7, j10, j11) / 4.5f) - 1.0f;
            if (0.0f <= fC && fC <= 0.01f) {
                return f7;
            }
            if (fC < 0.0f) {
                f8 = f7;
            } else {
                f6 = f7;
            }
            f7 = (f8 + f6) / 2.0f;
            i6++;
            j6 = j9;
            j7 = j10;
            j8 = j11;
        }
        return f7;
    }

    public static final float b(long j6, long j7) {
        float fJ = k0.j(j6) + 0.05f;
        float fJ2 = k0.j(j7) + 0.05f;
        return Math.max(fJ, fJ2) / Math.min(fJ, fJ2);
    }

    private static final float c(long j6, float f6, long j7, long j8) {
        long jH = k0.h(i0.p(j6, f6, 0.0f, 0.0f, 0.0f, 14, null), j8);
        return b(k0.h(j7, jH), jH);
    }

    public static final long d(long j6, long j7, long j8) {
        float fA;
        float fC = c(j6, 0.4f, j7, j8);
        float fC2 = c(j6, 0.2f, j7, j8);
        if (fC >= 4.5f) {
            fA = 0.4f;
        } else {
            fA = fC2 < 4.5f ? 0.2f : a(j6, j7, j8);
        }
        return i0.p(j6, fA, 0.0f, 0.0f, 0.0f, 14, null);
    }

    public static final SelectionColors e(Colors colors, Composer composer, int i6) {
        if (d.P()) {
            d.Y(-721696685, i6, -1, "androidx.compose.material.rememberTextSelectionColors (MaterialTextSelectionColors.kt:35)");
        }
        long j6 = colors.j();
        long jC = colors.c();
        composer.v(-2060761573);
        long jC2 = f0.c(colors, jC);
        if (jC2 == 16) {
            jC2 = ((i0) composer.p(m0.a())).getValue();
        }
        long j7 = jC2;
        composer.t();
        long jP = i0.p(j7, j0.f9263a.d(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        boolean zA = composer.A(j6) | composer.A(jC) | composer.A(jP);
        Object objO = composer.O();
        if (zA || objO == Composer.INSTANCE.a()) {
            SelectionColors selectionColors = new SelectionColors(colors.j(), d(j6, jP, jC), null);
            composer.I(selectionColors);
            objO = selectionColors;
        }
        SelectionColors selectionColors2 = (SelectionColors) objO;
        if (d.P()) {
            d.X();
        }
        return selectionColors2;
    }
}
