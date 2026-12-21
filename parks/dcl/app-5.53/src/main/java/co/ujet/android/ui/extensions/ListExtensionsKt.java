package co.ujet.android.ui.extensions;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ListExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\u001a-\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u0001H\u0002H\u0000¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"addNotNull", "", "E", "element", "(Ljava/util/List;Ljava/lang/Object;)Ljava/util/List;", "ui_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class ListExtensionsKt {
    public static final <E> List<E> addNotNull(List<E> list, E e) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (e != null) {
            list.add(e);
        }
        return list;
    }
}
