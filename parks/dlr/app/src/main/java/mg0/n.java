package mg0;

import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.g1;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.Nullable;
import ro0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/i0;", "color", "Lx3/h;", "thickness", "", "b", "(Landroidx/compose/ui/e;JFLn1/m;II)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownDivider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownDivider.kt\ncom/mikepenz/markdown/compose/elements/MarkdownDividerKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,56:1\n75#2:57\n75#2:58\n75#2:59\n75#2:61\n75#2:62\n75#2:63\n123#3:60\n123#3:64\n*S KotlinDebug\n*F\n+ 1 MarkdownDivider.kt\ncom/mikepenz/markdown/compose/elements/MarkdownDividerKt\n*L\n21#1:57\n22#1:58\n25#1:59\n41#1:61\n42#1:62\n45#1:63\n25#1:60\n45#1:64\n*E\n"})
public final class n {
    public static final void b(@Nullable androidx.compose.ui.e eVar, long j, float f, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        final long j2;
        n1.m mVarA = mVar.A(-1836373000);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (mVarA.changed(eVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= ((i2 & 2) == 0 && mVarA.x(j)) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= ((i2 & 4) == 0 && mVarA.u(f)) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i3 & 147) == 146 && mVarA.b()) {
            mVarA.n();
            j2 = j;
        } else {
            mVarA.Q();
            if ((i & 1) == 0 || mVarA.p()) {
                if (i4 != 0) {
                    eVar = androidx.compose.ui.e.a;
                }
                if ((i2 & 2) != 0) {
                    j = ((p001qg0.u) mVarA.l(w2.I())).getDividerColor();
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    f = ((p001qg0.v) mVarA.l(w2.K())).getDividerThickness();
                    i3 &= -897;
                }
            } else {
                mVarA.n();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            }
            long j3 = j;
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1836373000, i3, -1, "com.mikepenz.markdown.compose.elements.MarkdownDivider (MarkdownDivider.kt:22)");
            }
            mVarA.s(477112971);
            float fH = x3.h.j(f, x3.h.b.a()) ? x3.h.h(1.0f / ((x3.d) mVarA.l(g1.f())).getDensity()) : f;
            mVarA.q();
            androidx.compose.foundation.layout.q.b(androidx.compose.foundation.h.d(i3.i(i3.h(eVar, 0.0f, 1, (Object) null), fH), j3, (x1) null, 2, (Object) null), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            j2 = j3;
        }
        final float f2 = f;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar2 = eVar;
            w3VarC.a(new Function2() { // from class: mg0.m
                public final Object invoke(Object obj, Object obj2) {
                    return n.c(eVar2, j2, f2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(androidx.compose.ui.e eVar, long j, float f, int i, int i2, n1.m mVar, int i3) {
        b(eVar, j, f, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
