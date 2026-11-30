package com.disney.wdpro.sag.stores.adapter;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.stores.di.StoreListFragmentModule;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\b\u0007\u0012\u001c\b\u0001\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreListAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "adapterMap", "<init>", "(Ljava/util/Map;)V", "", "indexes", "Lcom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreItemDelegateAdapter$Model;", "getStoreDelegateModels", "(Ljava/util/List;)Ljava/util/List;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScanAndGoStoreListAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScanAndGoStoreListAdapter.kt\ncom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreListAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n1869#2,2:27\n*S KotlinDebug\n*F\n+ 1 ScanAndGoStoreListAdapter.kt\ncom/disney/wdpro/sag/stores/adapter/ScanAndGoStoreListAdapter\n*L\n17#1:27,2\n*E\n"})
public final class ScanAndGoStoreListAdapter extends e<g> {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public ScanAndGoStoreListAdapter(@Named(StoreListFragmentModule.STORE_LIST_ADAPTER_MAP) @NotNull Map<Integer, c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "adapterMap");
    }

    @NotNull
    public final List<ScanAndGoStoreItemDelegateAdapter.Model> getStoreDelegateModels(@NotNull List<Integer> indexes) {
        Intrinsics.checkNotNullParameter(indexes, "indexes");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = indexes.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (iIntValue < getItemCount() && (((e) this).items.get(iIntValue) instanceof ScanAndGoStoreItemDelegateAdapter.Model)) {
                Object obj = ((e) this).items.get(iIntValue);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.wdpro.sag.stores.adapter.ScanAndGoStoreItemDelegateAdapter.Model");
                arrayList.add((ScanAndGoStoreItemDelegateAdapter.Model) obj);
            }
        }
        return arrayList;
    }
}
