package p001qg0;

import a0.h0;
import androidx.compose.ui.e;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: qg0.p, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\u0003\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkotlin/Function1;", "Landroidx/compose/ui/e;", "Lkotlin/ExtensionFunctionType;", "animateTextSize", "Lqg0/n;", "b", "(Lkotlin/jvm/functions/Function1;Ln1/m;II)Lqg0/n;", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownAnimations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownAnimations.kt\ncom/mikepenz/markdown/model/MarkdownAnimationsKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,34:1\n1247#2,6:35\n*S KotlinDebug\n*F\n+ 1 MarkdownAnimations.kt\ncom/mikepenz/markdown/model/MarkdownAnimationsKt\n*L\n30#1:35,6\n*E\n"})
public final class Function1 {
    @NotNull
    public static final n b(@Nullable kotlin.jvm.functions.Function1<? super e, ? extends e> function1, @Nullable m mVar, int i, int i2) {
        mVar.s(-1421981431);
        if ((i2 & 1) != 0) {
            mVar.s(1849434622);
            Object objN = mVar.N();
            if (objN == m.a.a()) {
                objN = new kotlin.jvm.functions.Function1() { // from class: qg0.o
                    public final Object invoke(Object obj) {
                        return Function1.c((e) obj);
                    }
                };
                mVar.G(objN);
            }
            function1 = (kotlin.jvm.functions.Function1) objN;
            mVar.q();
        }
        if (w.P()) {
            w.Y(-1421981431, i, -1, "com.mikepenz.markdown.model.markdownAnimations (MarkdownAnimations.kt:30)");
        }
        b bVar = new b(function1);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e c(e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return androidx.compose.animation.e.b(eVar, (h0) null, (Function2) null, 3, (Object) null);
    }
}
