package com.disney.wdpro.facilityui;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\n\u001a\u00020\t2$\u0010\b\u001a \u0012\t\u0012\u00070\u0005¢\u0006\u0002\b\u0006\u0012\u0011\u0012\u000f\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0007¢\u0006\u0002\b\u00060\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/facilityui/x1;", "", "<init>", "()V", "", "", "Lkotlin/jvm/JvmSuppressWildcards;", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/n;", "adapters", "Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;", "a", "(Ljava/util/Map;)Lcom/disney/wdpro/facilityui/fragments/maplist/adapters/l;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGenericMapListAdapterModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GenericMapListAdapterModule.kt\ncom/disney/wdpro/facilityui/GenericMapListAdapterModule\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,24:1\n221#2,2:25\n*S KotlinDebug\n*F\n+ 1 GenericMapListAdapterModule.kt\ncom/disney/wdpro/facilityui/GenericMapListAdapterModule\n*L\n17#1:25,2\n*E\n"})
public final class x1 {
    @NotNull
    public final com.disney.wdpro.facilityui.fragments.maplist.adapters.l a(@NotNull Map<Integer, com.disney.wdpro.facilityui.fragments.maplist.adapters.n<?, ?>> adapters) {
        Intrinsics.checkNotNullParameter(adapters, "adapters");
        HashMap map = new HashMap();
        for (Map.Entry<Integer, com.disney.wdpro.facilityui.fragments.maplist.adapters.n<?, ?>> entry : adapters.entrySet()) {
            Integer key = entry.getKey();
            com.disney.wdpro.facilityui.fragments.maplist.adapters.n<?, ?> value = entry.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.disney.wdpro.facilityui.fragments.maplist.adapters.GenericMapListDelegateAdapter<androidx.recyclerview.widget.RecyclerView.ViewHolder, com.disney.wdpro.commons.adapter.RecyclerViewType>");
            map.put(key, value);
        }
        return new com.disney.wdpro.facilityui.fragments.maplist.adapters.l(map);
    }
}
