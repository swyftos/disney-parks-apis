package com.disney.wdpro.dine.mvvm.conflict.adapter;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/DoubleConflictItemRecyclerModel;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemRecyclerModel;", "firstConflictItemModel", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "secondConflictItemModel", "isClickable", "", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;Z)V", "getFirstConflictItemModel", "()Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "getSecondConflictItemModel", "()Z", "setClickable", "(Z)V", "getViewType", "", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DoubleConflictItemRecyclerModel implements ConflictItemRecyclerModel {

    @NotNull
    private final ConflictItemModel firstConflictItemModel;
    private boolean isClickable;

    @NotNull
    private final ConflictItemModel secondConflictItemModel;

    public DoubleConflictItemRecyclerModel(@NotNull ConflictItemModel conflictItemModel, @NotNull ConflictItemModel conflictItemModel2, boolean z) {
        Intrinsics.checkNotNullParameter(conflictItemModel, "firstConflictItemModel");
        Intrinsics.checkNotNullParameter(conflictItemModel2, "secondConflictItemModel");
        this.firstConflictItemModel = conflictItemModel;
        this.secondConflictItemModel = conflictItemModel2;
        this.isClickable = z;
    }

    @NotNull
    public final ConflictItemModel getFirstConflictItemModel() {
        return this.firstConflictItemModel;
    }

    @NotNull
    public final ConflictItemModel getSecondConflictItemModel() {
        return this.secondConflictItemModel;
    }

    @Override // com.disney.wdpro.dine.mvvm.conflict.adapter.ConflictItemRecyclerModel, com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 203;
    }

    /* JADX INFO: renamed from: isClickable, reason: from getter */
    public final boolean getIsClickable() {
        return this.isClickable;
    }

    public final void setClickable(boolean z) {
        this.isClickable = z;
    }

    public /* synthetic */ DoubleConflictItemRecyclerModel(ConflictItemModel conflictItemModel, ConflictItemModel conflictItemModel2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conflictItemModel, conflictItemModel2, (i & 4) != 0 ? true : z);
    }
}
