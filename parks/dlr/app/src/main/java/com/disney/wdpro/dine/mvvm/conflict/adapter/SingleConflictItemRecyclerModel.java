package com.disney.wdpro.dine.mvvm.conflict.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/SingleConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemRecyclerModel;", "conflictItemModel", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;)V", "getConflictItemModel", "()Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "getViewType", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class SingleConflictItemRecyclerModel implements ConflictItemRecyclerModel {

    @NotNull
    private final ConflictItemModel conflictItemModel;

    public SingleConflictItemRecyclerModel(@NotNull ConflictItemModel conflictItemModel) {
        Intrinsics.checkNotNullParameter(conflictItemModel, "conflictItemModel");
        this.conflictItemModel = conflictItemModel;
    }

    @NotNull
    public final ConflictItemModel getConflictItemModel() {
        return this.conflictItemModel;
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictItemRecyclerModel, com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 202;
    }
}
