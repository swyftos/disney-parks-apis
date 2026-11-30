package com.disney.wdpro.ma.support.core.extensions;

import com.coroutines.InMobileRootLogCallback;
import com.coroutines.MMEConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aF\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00020\u0004H\u0007¨\u0006\u0007"}, d2 = {"update", MMEConstants.EMPTY, "T", "searchPredicate", "Lkotlin/Function1;", MMEConstants.EMPTY, "updateOperation", "ma-core_release"}, k = InMobileRootLogCallback.f210442, mv = {InMobileRootLogCallback.f210442, InMobileRootLogCallback.f210442, InMobileRootLogCallback.f2004420442}, xi = 48)
@SourceDebugExtension({"SMAP\nCollectionsExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionsExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/CollectionsExtensionsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n360#2,7:60\n1#3:67\n*S KotlinDebug\n*F\n+ 1 CollectionsExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/CollectionsExtensionsKt\n*L\n14#1:60,7\n*E\n"})
public final class CollectionsExtensionsKt {
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Use the function in the MACoreCollectionExtensions interface")
    public static final <T> List<T> update(List<? extends T> list, Function1<? super T, Boolean> function1, Function1<? super T, ? extends T> function2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(function1, "searchPredicate");
        Intrinsics.checkNotNullParameter(function2, "updateOperation");
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (((Boolean) function1.invoke(it.next())).booleanValue()) {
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
            List mutableList = CollectionsKt.toMutableList(list);
            mutableList.remove(obj);
            mutableList.add(iIntValue, function2.invoke(obj));
            List<T> list2 = CollectionsKt.toList(mutableList);
            if (list2 != null) {
                return list2;
            }
        }
        return list;
    }
}
