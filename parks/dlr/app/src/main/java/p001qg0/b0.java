package p001qg0;

import androidx.compose.ui.platform.g1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x3.d;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lqg0/z;", "a", "(Ln1/m;I)Lqg0/z;", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownImageState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownImageState.kt\ncom/mikepenz/markdown/model/MarkdownImageStateKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,58:1\n75#2:59\n1247#3,6:60\n*S KotlinDebug\n*F\n+ 1 MarkdownImageState.kt\ncom/mikepenz/markdown/model/MarkdownImageStateKt\n*L\n56#1:59\n57#1:60,6\n*E\n"})
public final class b0 {
    @NotNull
    public static final z a(@Nullable m mVar, int i) {
        mVar.s(1744408198);
        if (w.P()) {
            w.Y(1744408198, i, -1, "com.mikepenz.markdown.model.rememberMarkdownImageState (MarkdownImageState.kt:54)");
        }
        d dVar = (d) mVar.l(g1.f());
        mVar.s(5004770);
        boolean zChanged = mVar.changed(dVar);
        Object objN = mVar.N();
        if (zChanged || objN == m.a.a()) {
            objN = new a0(dVar);
            mVar.G(objN);
        }
        a0 a0Var = (a0) objN;
        mVar.q();
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return a0Var;
    }
}
