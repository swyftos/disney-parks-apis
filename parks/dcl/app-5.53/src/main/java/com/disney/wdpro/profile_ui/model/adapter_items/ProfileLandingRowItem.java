package com.disney.wdpro.profile_ui.model.adapter_items;

import com.braze.models.inappmessage.InAppMessageBase;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.disney.wdpro.profile_ui.R$string;
import kotlin.Metadata;

/* JADX INFO: compiled from: ProfileLandingRowItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\f\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\nJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0006\u0010\u0017R\u0011\u0010\u0019\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\n¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "titleResourceId", "actionType", "", "isShowIcon", "<init>", "(IIZ)V", "getViewType", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getTitleResourceId", "getActionType", "Z", "()Z", "getIcon", InAppMessageBase.ICON, "Companion", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class ProfileLandingRowItem implements RecyclerViewType {
    private final int actionType;
    private final boolean isShowIcon;
    private final int titleResourceId;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileLandingRowItem)) {
            return false;
        }
        ProfileLandingRowItem profileLandingRowItem = (ProfileLandingRowItem) other;
        return this.titleResourceId == profileLandingRowItem.titleResourceId && this.actionType == profileLandingRowItem.actionType && this.isShowIcon == profileLandingRowItem.isShowIcon;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.titleResourceId) * 31) + Integer.hashCode(this.actionType)) * 31;
        boolean z = this.isShowIcon;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        return iHashCode + r2;
    }

    public String toString() {
        return "ProfileLandingRowItem(titleResourceId=" + this.titleResourceId + ", actionType=" + this.actionType + ", isShowIcon=" + this.isShowIcon + ")";
    }

    public ProfileLandingRowItem(int i, int i2, boolean z) {
        this.titleResourceId = i;
        this.actionType = i2;
        this.isShowIcon = z;
    }

    public final int getTitleResourceId() {
        return this.titleResourceId;
    }

    public final int getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: isShowIcon, reason: from getter */
    public final boolean getIsShowIcon() {
        return this.isShowIcon;
    }

    public final int getIcon() {
        if (this.actionType == 5) {
            return R$string.icon_scan_qr_code;
        }
        return R$string.icon_guest_entered_schedule_item;
    }
}
