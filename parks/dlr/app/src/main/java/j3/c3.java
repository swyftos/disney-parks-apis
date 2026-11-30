package j3;

import androidx.compose.ui.platform.g1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001qg0.i0;
import p001qg0.l0;
import p001qg0.q;
import p002rg0.C0106c;
import ro0.w2;

/* JADX INFO: renamed from: jg0.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lj3/c3;", "linkTextSpanStyle", "Lj3/p2;", "codeSpanStyle", "Lqg0/q;", "annotator", "Lqg0/l0;", "referenceLinkHandler", "Landroidx/compose/ui/platform/c3;", "uriHandler", "Lj3/q;", "linkInteractionListener", "Ljg0/b;", "b", "(Lj3/c3;Lj3/p2;Lqg0/q;Lqg0/l0;Landroidx/compose/ui/platform/c3;Lj3/q;Ln1/m;II)Ljg0/b;", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnnotatorSettings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnnotatorSettings.kt\ncom/mikepenz/markdown/annotator/AnnotatorSettingsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,71:1\n75#2:72\n75#2:73\n75#2:74\n75#2:75\n75#2:76\n1247#3,6:77\n1#4:83\n*S KotlinDebug\n*F\n+ 1 AnnotatorSettings.kt\ncom/mikepenz/markdown/annotator/AnnotatorSettingsKt\n*L\n48#1:72\n49#1:73\n50#1:74\n51#1:75\n52#1:76\n53#1:77,6\n*E\n"})
public final class c3 {
    @NotNull
    public static final b b(@Nullable j3.c3 c3Var, @Nullable p2 p2Var, @Nullable q qVar, @Nullable l0 l0Var, @Nullable final androidx.compose.ui.platform.c3 c3Var2, @Nullable q qVar2, @Nullable m mVar, int i, int i2) {
        mVar.s(984527804);
        if ((i2 & 1) != 0) {
            c3Var = ((i0) mVar.l(w2.O())).getTextLink();
        }
        j3.c3 c3Var3 = c3Var;
        if ((i2 & 2) != 0) {
            p2Var = C0106c.b((i0) mVar.l(w2.O()), mVar, 0);
        }
        p2 p2Var2 = p2Var;
        if ((i2 & 4) != 0) {
            qVar = (q) mVar.l(w2.H());
        }
        q qVar3 = qVar;
        if ((i2 & 8) != 0) {
            l0Var = (l0) mVar.l(w2.Q());
        }
        final l0 l0Var2 = l0Var;
        if ((i2 & 16) != 0) {
            c3Var2 = (androidx.compose.ui.platform.c3) mVar.l(g1.r());
        }
        if ((i2 & 32) != 0) {
            mVar.s(-1633490746);
            boolean zP = mVar.P(c3Var2) | ((((i & 7168) ^ 3072) > 2048 && mVar.P(l0Var2)) || (i & 3072) == 2048);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new q() { // from class: jg0.c
                    public final void onClick(p pVar) {
                        c3.c(l0Var2, c3Var2, pVar);
                    }
                };
                mVar.G(objN);
            }
            qVar2 = (q) objN;
            mVar.q();
        }
        q qVar4 = qVar2;
        if (w.P()) {
            w.Y(984527804, i, -1, "com.mikepenz.markdown.annotator.annotatorSettings (AnnotatorSettings.kt:64)");
        }
        e eVar = new e(c3Var3, p2Var2, qVar3, l0Var2, qVar4);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c(l0 l0Var, androidx.compose.ui.platform.c3 c3Var, p pVar) {
        String strB;
        Intrinsics.checkNotNullParameter(pVar, "link");
        p.b bVar = pVar instanceof p.b ? (p.b) pVar : null;
        String strE = bVar != null ? bVar.e() : null;
        if (strE != null) {
            if (l0Var != null && (strB = l0Var.b(strE)) != null) {
                String str = strB.length() > 0 ? strB : null;
                if (str != null) {
                    strE = str;
                }
            }
            try {
                c3Var.a(strE);
            } catch (Throwable th) {
                System.out.println((Object) ("Could not open the provided url: " + strE + " // " + th.getMessage()));
            }
        }
    }
}
