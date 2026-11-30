package g3;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aY\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00050\u0004¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "text", "Lg3/z2;", "style", "", "Lg3/e$d;", "Lg3/e$a;", "annotations", "Lu3/d;", "density", "Lk3/l$b;", "fontFamilyResolver", "Lg3/e0;", "placeholders", "Lg3/z;", "a", "(Ljava/lang/String;Lg3/z2;Ljava/util/List;Lu3/d;Lk3/l$b;Ljava/util/List;)Lg3/z;", "ui-text"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class a0 {
    public static final z a(String str, TextStyle textStyle, List<? extends e.Range<? extends e.a>> list, u3.d dVar, k3.l.b bVar, List<e.Range<Placeholder>> list2) {
        return o3.f.a(str, textStyle, list, list2, dVar, bVar);
    }

    public static /* synthetic */ z b(String str, TextStyle textStyle, List list, u3.d dVar, k3.l.b bVar, List list2, int i6, Object obj) {
        if ((i6 & 32) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        return a(str, textStyle, list, dVar, bVar, list2);
    }
}
