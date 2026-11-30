package com.disney.wdpro.ma.support.core.extensions;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0003\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00032\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00040\u0006H\u0016J(\u0010\t\u001a\u0012\u0012\u0004\u0012\u0002H\u00040\nj\b\u0012\u0004\u0012\u0002H\u0004`\u000b\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\fH\u0016JR\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00100\u000e\"\b\b\u0000\u0010\u000f*\u00020\u0001\"\b\b\u0001\u0010\u0004*\u00020\u0001\"\u0004\b\u0002\u0010\u0010*\u000e\u0012\u0004\u0012\u0002H\u000f\u0012\u0004\u0012\u0002H\u00040\u000e2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\u0004\u0012\u0004\u0012\u0002H\u00100\u0006H\u0016¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions;", OppStringUtils.EMPTY_STRING, "update", OppStringUtils.EMPTY_STRING, "T", "searchPredicate", "Lkotlin/Function1;", OppStringUtils.EMPTY_STRING, "updateOperation", "toArrayList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", OppStringUtils.EMPTY_STRING, "transformMapValue", OppStringUtils.EMPTY_STRING, "K", "R", "valueTransformer", "ma-core_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCollectionsExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollectionsExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,59:1\n360#2,7:60\n1#3:67\n126#4:68\n153#4,3:69\n*S KotlinDebug\n*F\n+ 1 CollectionsExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/MACoreCollectionExtensions\n*L\n34#1:60,7\n54#1:68\n54#1:69,3\n*E\n"})
public interface MACoreCollectionExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static <T> ArrayList<T> toArrayList(@NotNull MACoreCollectionExtensions mACoreCollectionExtensions, @NotNull Collection<? extends T> collection) {
            Intrinsics.checkNotNullParameter(collection, "$receiver");
            return MACoreCollectionExtensions.super.toArrayList(collection);
        }

        @Deprecated
        @NotNull
        public static <K, T, R> Map<K, R> transformMapValue(@NotNull MACoreCollectionExtensions mACoreCollectionExtensions, @NotNull Map<K, ? extends T> map, @NotNull Function1<? super T, ? extends R> function1) {
            Intrinsics.checkNotNullParameter(map, "$receiver");
            Intrinsics.checkNotNullParameter(function1, "valueTransformer");
            return MACoreCollectionExtensions.super.transformMapValue(map, function1);
        }

        @Deprecated
        @NotNull
        public static <T> List<T> update(@NotNull MACoreCollectionExtensions mACoreCollectionExtensions, @NotNull List<? extends T> list, @NotNull Function1<? super T, Boolean> function1, @NotNull Function1<? super T, ? extends T> function2) {
            Intrinsics.checkNotNullParameter(list, "$receiver");
            Intrinsics.checkNotNullParameter(function1, "searchPredicate");
            Intrinsics.checkNotNullParameter(function2, "updateOperation");
            return MACoreCollectionExtensions.super.update(list, function1, function2);
        }
    }

    @NotNull
    default <T> ArrayList<T> toArrayList(@NotNull Collection<? extends T> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return new ArrayList<>(collection);
    }

    @NotNull
    default <K, T, R> Map<K, R> transformMapValue(@NotNull Map<K, ? extends T> map, @NotNull Function1<? super T, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(function1, "valueTransformer");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<K, ? extends T> entry : map.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getKey(), function1.invoke(entry.getValue())));
        }
        return MapsKt.toMap(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    default <T> List<T> update(@NotNull List<? extends T> list, @NotNull Function1<? super T, Boolean> function1, @NotNull Function1<? super T, ? extends T> function2) {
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
