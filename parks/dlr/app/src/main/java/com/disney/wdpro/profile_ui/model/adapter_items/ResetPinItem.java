package com.disney.wdpro.profile_ui.model.adapter_items;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0010\u0010\bJ\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0003\u0010\n\"\u0004\b\u0016\u0010\u0005¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/ResetPinItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "isPinSet", "<init>", "(Z)V", "", "getViewType", "()I", "component1", "()Z", "copy", "(Z)Lcom/disney/wdpro/profile_ui/model/adapter_items/ResetPinItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "setPinSet", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ResetPinItem implements g {
    private boolean isPinSet;

    public ResetPinItem() {
        this(false, 1, null);
    }

    public static /* synthetic */ ResetPinItem copy$default(ResetPinItem resetPinItem, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = resetPinItem.isPinSet;
        }
        return resetPinItem.copy(z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsPinSet() {
        return this.isPinSet;
    }

    @NotNull
    public final ResetPinItem copy(boolean isPinSet) {
        return new ResetPinItem(isPinSet);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ResetPinItem) && this.isPinSet == ((ResetPinItem) other).isPinSet;
    }

    public int getViewType() {
        return 8;
    }

    public int hashCode() {
        return Boolean.hashCode(this.isPinSet);
    }

    public final boolean isPinSet() {
        return this.isPinSet;
    }

    public final void setPinSet(boolean z) {
        this.isPinSet = z;
    }

    @NotNull
    public String toString() {
        return "ResetPinItem(isPinSet=" + this.isPinSet + ")";
    }

    public ResetPinItem(boolean z) {
        this.isPinSet = z;
    }

    public /* synthetic */ ResetPinItem(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
