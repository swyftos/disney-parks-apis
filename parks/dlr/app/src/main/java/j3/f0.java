package j3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0004¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "text", "Lj3/g3;", "style", "", "Lj3/e$d;", "Lj3/e$a;", "annotations", "Lx3/d;", "density", "Ln3/m$b;", "fontFamilyResolver", "Lj3/j0;", "placeholders", "Lj3/e0;", "a", "(Ljava/lang/String;Lj3/g3;Ljava/util/List;Lx3/d;Ln3/m$b;Ljava/util/List;)Lj3/e0;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class f0 {
    @NotNull
    public static final e0 a(@NotNull String str, @NotNull TextStyle textStyle, @NotNull List<? extends e.Range<? extends e.a>> list, @NotNull x3.d dVar, @NotNull n3.m.b bVar, @NotNull List<e.Range<Placeholder>> list2) {
        return r3.f.a(str, textStyle, list, list2, dVar, bVar);
    }

    public static /* synthetic */ e0 b(String str, TextStyle textStyle, List list, x3.d dVar, n3.m.b bVar, List list2, int i6, Object obj) {
        if ((i6 & 32) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return a(str, textStyle, list, dVar, bVar, list2);
    }
}
