package com.disney.wdpro.ma.support.core.extensions;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CollectionsExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", "", "ma-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface MACoreCollectionExtensions {

    /* JADX INFO: compiled from: CollectionsExtensions.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCollectionsExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionsExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions$DefaultImpls\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,59:1\n350#2,7:60\n1#3:67\n125#4:68\n152#4,3:69\n*S KotlinDebug\n*F\n+ 1 CollectionsExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions$DefaultImpls\n*L\n34#1:60,7\n54#1:68\n54#1:69,3\n*E\n"})
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static <T> List<T> update(MACoreCollectionExtensions mACoreCollectionExtensions, List<? extends T> receiver, Function1<? super T, Boolean> searchPredicate, Function1<? super T, ? extends T> updateOperation) {
            Intrinsics.checkNotNullParameter(receiver, "$receiver");
            Intrinsics.checkNotNullParameter(searchPredicate, "searchPredicate");
            Intrinsics.checkNotNullParameter(updateOperation, "updateOperation");
            Iterator it = receiver.iterator();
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
                Object obj = receiver.get(iIntValue);
                List mutableList = CollectionsKt.toMutableList((Collection) receiver);
                mutableList.remove(obj);
                mutableList.add(iIntValue, updateOperation.invoke(obj));
                List<T> list = CollectionsKt.toList(mutableList);
                if (list != null) {
                    return list;
                }
            }
            return receiver;
        }
    }
}
