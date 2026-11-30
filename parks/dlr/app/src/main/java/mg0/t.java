package mg0;

import androidx.compose.foundation.d1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001qg0.ImageData;
import p002rg0.C0106c;
import ro0.w2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "content", "Lro0/a;", "node", "", "c", "(Ljava/lang/String;Lro0/a;Ln1/m;I)V", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownImage.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownImage.kt\ncom/mikepenz/markdown/compose/elements/MarkdownImageKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,28:1\n75#2:29\n*S KotlinDebug\n*F\n+ 1 MarkdownImage.kt\ncom/mikepenz/markdown/compose/elements/MarkdownImageKt\n*L\n16#1:29\n*E\n"})
public final class t {
    public static final void c(@NotNull final String str, @NotNull final ro0.a aVar, @Nullable n1.m mVar, final int i) {
        int i2;
        String strC;
        Intrinsics.checkNotNullParameter(str, "content");
        Intrinsics.checkNotNullParameter(aVar, "node");
        n1.m mVarA = mVar.A(174338955);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.changed(aVar) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && mVarA.b()) {
            mVarA.n();
        } else {
            if (n1.w.P()) {
                n1.w.Y(174338955, i2, -1, "com.mikepenz.markdown.compose.elements.MarkdownImage (MarkdownImage.kt:11)");
            }
            ro0.a aVarA = C0106c.a(aVar, qo0.c.p);
            if (aVarA == null || (strC = C0106c.c(aVarA, str)) == null) {
                if (n1.w.P()) {
                    n1.w.X();
                }
                w3 w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: mg0.r
                        public final Object invoke(Object obj, Object obj2) {
                            return t.d(str, aVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ImageData imageDataB = ((p001qg0.l) mVarA.l(w2.F())).b(strC, mVarA, 0);
            if (imageDataB != null) {
                d1.c(imageDataB.getPainter(), imageDataB.getContentDescription(), imageDataB.getModifier(), imageDataB.getAlignment(), imageDataB.getContentScale(), imageDataB.getAlpha(), imageDataB.getColorFilter(), mVarA, 0, 0);
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        }
        w3 w3VarC2 = mVarA.C();
        if (w3VarC2 != null) {
            w3VarC2.a(new Function2() { // from class: mg0.s
                public final Object invoke(Object obj, Object obj2) {
                    return t.e(str, aVar, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(String str, ro0.a aVar, int i, n1.m mVar, int i2) {
        c(str, aVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(String str, ro0.a aVar, int i, n1.m mVar, int i2) {
        c(str, aVar, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
