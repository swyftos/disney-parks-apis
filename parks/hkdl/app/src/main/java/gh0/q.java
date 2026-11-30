package gh0;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import g3.z2;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a1\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {MMEConstants.EMPTY, "content", "Loo0/a;", "node", "Lg3/z2;", "style", "Lno0/a;", "contentChildType", MMEConstants.EMPTY, "c", "(Ljava/lang/String;Loo0/a;Lg3/z2;Lno0/a;Landroidx/compose/runtime/Composer;II)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownHeader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownHeader.kt\ncom/mikepenz/markdown/compose/elements/MarkdownHeaderKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,27:1\n1247#2,6:28\n*S KotlinDebug\n*F\n+ 1 MarkdownHeader.kt\ncom/mikepenz/markdown/compose/elements/MarkdownHeaderKt\n*L\n19#1:28,6\n*E\n"})
public final class q {
    public static final void c(final String str, final oo0.a aVar, final z2 z2Var, no0.a aVar2, Composer composer, final int i, final int i2) {
        int i3;
        no0.a aVar3;
        final no0.a aVar4;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Intrinsics.checkNotNullParameter(z2Var, "style");
        Composer composerD = composer.D(346510580);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerD.changed(z2Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                aVar3 = aVar2;
                int i4 = composerD.changed(aVar3) ? 2048 : 1024;
                i3 |= i4;
            } else {
                aVar3 = aVar2;
            }
            i3 |= i4;
        } else {
            aVar3 = aVar2;
        }
        if ((i3 & 1171) == 1170 && composerD.c()) {
            composerD.r();
            aVar4 = aVar3;
        } else {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                aVar3 = no0.e.t;
                i3 &= -7169;
            }
            no0.a aVar5 = aVar3;
            int i5 = i3;
            aVar4 = aVar5;
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(346510580, i5, -1, "com.mikepenz.markdown.compose.elements.MarkdownHeader (MarkdownHeader.kt:17)");
            }
            Modifier.a aVar6 = Modifier.a;
            composerD.v(1849434622);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: gh0.o
                    public final Object invoke(Object obj) {
                        return q.d((d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            composerD.t();
            u0.k(str, aVar, z2Var, d3.u.f(aVar6, false, (Function1) objO, 1, (Object) null), aVar4, null, composerD, (i5 & 1022) | ((i5 << 3) & 57344), 32);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gh0.p
                public final Object invoke(Object obj, Object obj2) {
                    return q.e(str, aVar, z2Var, aVar4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.s(f0Var);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, oo0.a aVar, z2 z2Var, no0.a aVar2, int i, int i2, Composer composer, int i3) {
        c(str, aVar, z2Var, aVar2, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
