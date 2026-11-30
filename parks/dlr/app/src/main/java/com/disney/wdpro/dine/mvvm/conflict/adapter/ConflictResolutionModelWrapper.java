package com.disney.wdpro.dine.mvvm.conflict.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictResolutionModelWrapper;", "", "currentConflictItemRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemRecyclerModel;", "conflictItemRecyclerModel", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemRecyclerModel;", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemRecyclerModel;Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemRecyclerModel;)V", "getCurrentConflictItemRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemRecyclerModel;", "getConflictItemRecyclerModel", "()Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemRecyclerModel;", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ConflictResolutionModelWrapper {

    @NotNull
    private final ConflictItemRecyclerModel conflictItemRecyclerModel;

    @NotNull
    private final CurrentConflictItemRecyclerModel currentConflictItemRecyclerModel;

    public ConflictResolutionModelWrapper(@NotNull CurrentConflictItemRecyclerModel currentConflictItemRecyclerModel, @NotNull ConflictItemRecyclerModel conflictItemRecyclerModel) {
        Intrinsics.checkNotNullParameter(currentConflictItemRecyclerModel, "currentConflictItemRecyclerModel");
        Intrinsics.checkNotNullParameter(conflictItemRecyclerModel, "conflictItemRecyclerModel");
        this.currentConflictItemRecyclerModel = currentConflictItemRecyclerModel;
        this.conflictItemRecyclerModel = conflictItemRecyclerModel;
    }

    @NotNull
    public final ConflictItemRecyclerModel getConflictItemRecyclerModel() {
        return this.conflictItemRecyclerModel;
    }

    @NotNull
    public final CurrentConflictItemRecyclerModel getCurrentConflictItemRecyclerModel() {
        return this.currentConflictItemRecyclerModel;
    }
}
