package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.platform.g1;
import com.coroutines.InMobileRootLogCallback;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lkh0/z;", "a", "(Landroidx/compose/runtime/Composer;I)Lkh0/z;", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nMarkdownImageState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MarkdownImageState.kt\ncom/mikepenz/markdown/model/MarkdownImageStateKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,58:1\n75#2:59\n1247#3,6:60\n*S KotlinDebug\n*F\n+ 1 MarkdownImageState.kt\ncom/mikepenz/markdown/model/MarkdownImageStateKt\n*L\n56#1:59\n57#1:60,6\n*E\n"})
public final class b0 {
    public static final z a(Composer composer, int i) {
        composer.v(1744408198);
        if (d.P()) {
            d.Y(1744408198, i, -1, "com.mikepenz.markdown.model.rememberMarkdownImageState (MarkdownImageState.kt:54)");
        }
        u3.d dVar = (u3.d) composer.p(g1.f());
        composer.v(5004770);
        boolean zChanged = composer.changed(dVar);
        Object objO = composer.O();
        if (zChanged || objO == Composer.a.a()) {
            objO = new a0(dVar);
            composer.I(objO);
        }
        a0 a0Var = (a0) objO;
        composer.t();
        if (d.P()) {
            d.X();
        }
        composer.t();
        return a0Var;
    }
}
