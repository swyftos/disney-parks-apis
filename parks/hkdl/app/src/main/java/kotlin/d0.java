package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.util.Map;
import kotlin.collections.MapsKt;
import o0.d2;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {MMEConstants.EMPTY, MMEConstants.EMPTY, "Lo0/d2;", "content", "Lkh0/c0;", "a", "(Ljava/util/Map;Landroidx/compose/runtime/Composer;II)Lkh0/c0;", "multiplatform-markdown-renderer_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442, InMobileRootLogCallback.f2004420442}, xi = 48)
public final class d0 {
    public static final c0 a(Map<String, d2> map, Composer composer, int i, int i2) {
        composer.v(285421387);
        if ((i2 & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        if (d.P()) {
            d.Y(285421387, i, -1, "com.mikepenz.markdown.model.markdownInlineContent (MarkdownInlineContent.kt:21)");
        }
        C0085h c0085h = new C0085h(map);
        if (d.P()) {
            d.X();
        }
        composer.t();
        return c0085h;
    }
}
