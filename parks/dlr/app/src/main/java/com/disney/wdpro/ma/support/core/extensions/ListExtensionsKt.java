package com.disney.wdpro.ma.support.core.extensions;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u001a)\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"intersperse", OppStringUtils.EMPTY_STRING, "T", "element", "(Ljava/util/List;Ljava/lang/Object;)Ljava/util/List;", "ma-core_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class ListExtensionsKt {
    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final <T> List<T> intersperse(@NotNull List<? extends T> list, T t) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (list.size() == 1) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (list.indexOf(obj) == CollectionsKt.getLastIndex(list)) {
                arrayList.add(obj);
            } else {
                arrayList.add(obj);
                arrayList.add(t);
            }
        }
        return CollectionsKt.toList(arrayList);
    }
}
