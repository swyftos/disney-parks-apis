package gh0;

import androidx.compose.foundation.d1;
import androidx.compose.runtime.Composer;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import k1.d3;
import k1.k2;
import kotlin.ImageData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import oo0.g2;
import p001lh0.C0087c;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {MMEConstants.EMPTY, "content", "Loo0/a;", "node", MMEConstants.EMPTY, "c", "(Ljava/lang/String;Loo0/a;Landroidx/compose/runtime/Composer;I)V", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownImage.kt\ncom/mikepenz/markdown/compose/elements/MarkdownImageKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,28:1\n75#2:29\n*S KotlinDebug\n*F\n+ 1 MarkdownImage.kt\ncom/mikepenz/markdown/compose/elements/MarkdownImageKt\n*L\n16#1:29\n*E\n"})
public final class t {
    public static final void c(final String str, final oo0.a aVar, Composer composer, final int i) {
        int i2;
        String strC;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        Composer composerD = composer.D(174338955);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && composerD.c()) {
            composerD.r();
        } else {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(174338955, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownImage (MarkdownImage.kt:11)");
            }
            oo0.a aVarA = C0087c.a(aVar, no0.c.p);
            if (aVarA == null || (strC = C0087c.c(aVarA, str)) == null) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3 d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: gh0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return t.d(str, aVar, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ImageData imageDataA = ((kotlin.l) composerD.p(g2.F())).a(strC, composerD, 0);
            if (imageDataA != null) {
                d1.c(imageDataA.getPainter(), imageDataA.getContentDescription(), imageDataA.getModifier(), imageDataA.getAlignment(), imageDataA.getContentScale(), imageDataA.getAlpha(), imageDataA.getColorFilter(), composerD, 0, 0);
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }
        d3 d3VarF2 = composerD.F();
        if (d3VarF2 != null) {
            d3VarF2.a(new Function2() { // from class: gh0.s
                public final Object invoke(Object obj, Object obj2) {
                    return t.e(str, aVar, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, oo0.a aVar, int i, Composer composer, int i2) {
        c(str, aVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, oo0.a aVar, int i, Composer composer, int i2) {
        c(str, aVar, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
