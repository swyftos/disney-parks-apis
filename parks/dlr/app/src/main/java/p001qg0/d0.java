package p001qg0;

import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.d2;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "", "Lp0/d2;", "content", "Lqg0/c0;", "a", "(Ljava/util/Map;Ln1/m;II)Lqg0/c0;", "multiplatform-markdown-renderer_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class d0 {
    @NotNull
    public static final c0 a(@Nullable Map<String, d2> map, @Nullable m mVar, int i, int i2) {
        mVar.s(285421387);
        if ((i2 & 1) != 0) {
            map = MapsKt.emptyMap();
        }
        if (w.P()) {
            w.Y(285421387, i, -1, "com.mikepenz.markdown.model.markdownInlineContent (MarkdownInlineContent.kt:21)");
        }
        C0104h c0104h = new C0104h(map);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return c0104h;
    }
}
