package androidx.compose.foundation.text.input.internal;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: TextFieldLayoutStateCache.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u001a6\u0010\u0000\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u00012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u0002H\u0002\u0018\u00010\u0001H\u0002¨\u0006\u0005"}, d2 = {"mergeNullableLists", "", "T", "first", "second", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class TextFieldLayoutStateCacheKt {
    public static final /* synthetic */ List access$mergeNullableLists(List r0, List r1) {
        return mergeNullableLists(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> List<T> mergeNullableLists(List<? extends T> r2, List<? extends T> r3) {
        List<? extends T> r0 = r2;
        if (r0 != null) goto L5;
    L6:
        List<? extends T> r1 = r3;
        if (r1 != null) goto L9;
        return null;
    L9:
        if (r1.isEmpty() == true) goto L27;
    L11:
        if (r0 != null) goto L13;
    L22:
        return r3;
    L13:
        if (r0.isEmpty() == true) goto L22;
        List<? extends T> r4 = r3;
        if (r4 != null) goto L18;
        return r2;
    L18:
        if (r4.isEmpty() == true) goto L26;
        List r5 = CollectionsKt.createListBuilder();
        r5.addAll(r0);
        r5.addAll(r4);
        return CollectionsKt.build(r5);
    L26:
        return r2;
    L27:
        return null;
    L5:
        if (r0.isEmpty() == false) goto L11;
        goto L6
    }
}
