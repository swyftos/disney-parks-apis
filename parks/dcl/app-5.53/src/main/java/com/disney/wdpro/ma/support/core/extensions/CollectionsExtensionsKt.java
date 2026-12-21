package com.disney.wdpro.ma.support.core.extensions;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CollectionsExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aF\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00020\u0004H\u0007¨\u0006\u0007"}, d2 = {"update", "", "T", "searchPredicate", "Lkotlin/Function1;", "", "updateOperation", "ma-core_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCollectionsExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionsExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/CollectionsExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n350#2,7:60\n1#3:67\n*S KotlinDebug\n*F\n+ 1 CollectionsExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/CollectionsExtensionsKt\n*L\n14#1:60,7\n*E\n"})
public final class CollectionsExtensionsKt {
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Use the function in the MACoreCollectionExtensions interface")
    public static final <T> List<T> update(List<? extends T> list, Function1<? super T, Boolean> searchPredicate, Function1<? super T, ? extends T> updateOperation) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(searchPredicate, "searchPredicate");
        Intrinsics.checkNotNullParameter(updateOperation, "updateOperation");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (searchPredicate.invoke((Object) it.next()).booleanValue()) {
                break;
            }
            i++;
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            Object obj = list.get(iIntValue);
            List mutableList = CollectionsKt.toMutableList((Collection) list);
            mutableList.remove(obj);
            mutableList.add(iIntValue, updateOperation.invoke(obj));
            List<T> list2 = CollectionsKt.toList(mutableList);
            if (list2 != null) {
                return list2;
            }
        }
        return list;
    }
}
