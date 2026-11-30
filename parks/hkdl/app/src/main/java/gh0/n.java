package gh0;

import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import oo0.g2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "Lu3/h;", "thickness", MMEConstants.EMPTY, "b", "(Landroidx/compose/ui/Modifier;JFLandroidx/compose/runtime/Composer;II)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownDivider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownDivider.kt\ncom/mikepenz/markdown/compose/elements/MarkdownDividerKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,56:1\n75#2:57\n75#2:58\n75#2:59\n75#2:61\n75#2:62\n75#2:63\n123#3:60\n123#3:64\n*S KotlinDebug\n*F\n+ 1 MarkdownDivider.kt\ncom/mikepenz/markdown/compose/elements/MarkdownDividerKt\n*L\n21#1:57\n22#1:58\n25#1:59\n41#1:61\n42#1:62\n45#1:63\n25#1:60\n45#1:64\n*E\n"})
public final class n {
    public static final void b(Modifier modifier, long j, float f, Composer composer, final int i, final int i2) {
        int i3;
        final long j2;
        Composer composerD = composer.D(-1836373000);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && composerD.A(j)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && composerD.x(f)) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && composerD.c()) {
            composerD.r();
            j2 = j;
        } else {
            composerD.S();
            if ((i & 1) == 0 || composerD.s()) {
                if (i4 != 0) {
                    modifier = Modifier.a;
                }
                if ((i2 & 2) != 0) {
                    j = ((kotlin.u) composerD.p(g2.I())).getDividerColor();
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    f = ((kotlin.v) composerD.p(g2.K())).getDividerThickness();
                    i3 &= -897;
                }
            } else {
                composerD.r();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            long j3 = j;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1836373000, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownDivider (MarkdownDivider.kt:22)");
            }
            composerD.v(477112971);
            float fH = u3.h.l(f, u3.h.b.a()) ? u3.h.h(1.0f / ((u3.d) composerD.p(g1.f())).getDensity()) : f;
            composerD.t();
            androidx.compose.foundation.layout.p.b(androidx.compose.foundation.h.d(g3.i(g3.h(modifier, 0.0f, 1, (Object) null), fH), j3, (x1) null, 2, (Object) null), composerD, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            j2 = j3;
        }
        final float f2 = f;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier2 = modifier;
            d3VarF.a(new Function2() { // from class: gh0.m
                public final Object invoke(Object obj, Object obj2) {
                    return n.c(modifier2, j2, f2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(Modifier modifier, long j, float f, int i, int i2, Composer composer, int i3) {
        b(modifier, j, f, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
