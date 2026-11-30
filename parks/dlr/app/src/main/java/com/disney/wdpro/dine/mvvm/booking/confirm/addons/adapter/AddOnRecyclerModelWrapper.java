package com.disney.wdpro.dine.mvvm.booking.confirm.addons.adapter;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnRecyclerModelWrapper;", "", "addOnHeaderRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnHeaderViewBinder$Model;", "addOnItemsModels", "", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnItemDA$Model;", "addOnFooterRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnFooterViewBinder$Model;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnHeaderViewBinder$Model;Ljava/util/List;Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnFooterViewBinder$Model;)V", "getAddOnHeaderRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnHeaderViewBinder$Model;", "getAddOnItemsModels", "()Ljava/util/List;", "getAddOnFooterRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/booking/confirm/addons/adapter/AddOnFooterViewBinder$Model;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class AddOnRecyclerModelWrapper {

    @NotNull
    private final AddOnFooterViewBinder.Model addOnFooterRecyclerModel;

    @NotNull
    private final AddOnHeaderViewBinder.Model addOnHeaderRecyclerModel;

    @NotNull
    private final List<AddOnItemDA.Model> addOnItemsModels;

    public AddOnRecyclerModelWrapper(@NotNull AddOnHeaderViewBinder.Model model, @NotNull List<AddOnItemDA.Model> list, @NotNull AddOnFooterViewBinder.Model model2) {
        Intrinsics.checkNotNullParameter(model, "addOnHeaderRecyclerModel");
        Intrinsics.checkNotNullParameter(list, "addOnItemsModels");
        Intrinsics.checkNotNullParameter(model2, "addOnFooterRecyclerModel");
        this.addOnHeaderRecyclerModel = model;
        this.addOnItemsModels = list;
        this.addOnFooterRecyclerModel = model2;
    }

    @NotNull
    public final AddOnFooterViewBinder.Model getAddOnFooterRecyclerModel() {
        return this.addOnFooterRecyclerModel;
    }

    @NotNull
    public final AddOnHeaderViewBinder.Model getAddOnHeaderRecyclerModel() {
        return this.addOnHeaderRecyclerModel;
    }

    @NotNull
    public final List<AddOnItemDA.Model> getAddOnItemsModels() {
        return this.addOnItemsModels;
    }
}
