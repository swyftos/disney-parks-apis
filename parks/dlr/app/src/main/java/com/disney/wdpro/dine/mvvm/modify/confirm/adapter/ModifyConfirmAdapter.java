package com.disney.wdpro.dine.mvvm.modify.confirm.adapter;

import com.disney.wdpro.commons.adapter.c;
import com.disney.wdpro.commons.adapter.e;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.dine.mvvm.common.model.AdapterExtensionsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B#\u0012\u001a\u0010\u0006\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmAdapter;", "Lcom/disney/wdpro/commons/adapter/e;", "Lcom/disney/wdpro/commons/adapter/g;", "", "", "Lcom/disney/wdpro/commons/adapter/c;", "map", "<init>", "(Ljava/util/Map;)V", "Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmRecyclerModelWrapper;", "modelWrapper", "", "updateModel", "(Lcom/disney/wdpro/dine/mvvm/modify/confirm/adapter/ModifyConfirmRecyclerModelWrapper;)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ModifyConfirmAdapter extends e<g> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ModifyConfirmAdapter(@NotNull Map<Integer, ? extends c<?, ?>> map) {
        super(map);
        Intrinsics.checkNotNullParameter(map, "map");
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final void updateModel(@NotNull ModifyConfirmRecyclerModelWrapper modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        List<T> list = this.items;
        list.clear();
        list.add(modelWrapper.getReservationDateRecyclerModel());
        list.add(modelWrapper.getFacilityDetailsRecyclerModel());
        list.add(modelWrapper.getReservationInfoRecyclerModel());
        AdapterExtensionsKt.addAllIfPresent(this, modelWrapper.getAddOnModels());
        list.add(modelWrapper.getPrimaryContactRecyclerModel());
        list.add(modelWrapper.getEmailRecyclerModel());
        list.add(modelWrapper.getPhoneNumberRecyclerModel());
        list.add(modelWrapper.getPaymentInfoRecyclerModel());
        AdapterExtensionsKt.addIfPresent(this, modelWrapper.getConflictItemRecyclerModel());
        list.add(modelWrapper.getGuestPoliciesRecyclerModel());
        notifyDataSetChanged();
    }
}
