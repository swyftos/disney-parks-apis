package com.disney.wdpro.dine.mvvm.conflict.adapter;

import android.text.SpannableString;
import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\r\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0007\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dine/mvvm/conflict/adapter/CurrentConflictItemRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "conflictItemModel", "Landroid/text/SpannableString;", "doubleConflictMessage", "", "isDoubleConflictMessageVisible", "<init>", "(Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;Landroid/text/SpannableString;Z)V", "", "getViewType", "()I", "Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "getConflictItemModel", "()Lcom/disney/wdpro/dine/mvvm/conflict/adapter/ConflictItemModel;", "Landroid/text/SpannableString;", "getDoubleConflictMessage", "()Landroid/text/SpannableString;", "Z", "()Z", "setDoubleConflictMessageVisible", "(Z)V", "dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CurrentConflictItemRecyclerModel implements g {

    @NotNull
    private final ConflictItemModel conflictItemModel;

    @NotNull
    private final SpannableString doubleConflictMessage;
    private boolean isDoubleConflictMessageVisible;

    public CurrentConflictItemRecyclerModel(@NotNull ConflictItemModel conflictItemModel, @NotNull SpannableString spannableString, boolean z) {
        Intrinsics.checkNotNullParameter(conflictItemModel, "conflictItemModel");
        Intrinsics.checkNotNullParameter(spannableString, "doubleConflictMessage");
        this.conflictItemModel = conflictItemModel;
        this.doubleConflictMessage = spannableString;
        this.isDoubleConflictMessageVisible = z;
    }

    @NotNull
    public final ConflictItemModel getConflictItemModel() {
        return this.conflictItemModel;
    }

    @NotNull
    public final SpannableString getDoubleConflictMessage() {
        return this.doubleConflictMessage;
    }

    @Override // com.disney.wdpro.commons.adapter.g
    public int getViewType() {
        return 204;
    }

    /* JADX INFO: renamed from: isDoubleConflictMessageVisible, reason: from getter */
    public final boolean getIsDoubleConflictMessageVisible() {
        return this.isDoubleConflictMessageVisible;
    }

    public final void setDoubleConflictMessageVisible(boolean z) {
        this.isDoubleConflictMessageVisible = z;
    }

    public /* synthetic */ CurrentConflictItemRecyclerModel(ConflictItemModel conflictItemModel, SpannableString spannableString, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(conflictItemModel, spannableString, (i & 4) != 0 ? false : z);
    }
}
