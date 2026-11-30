package com.disney.wdpro.profile_ui.model.adapter_items;

import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.profile_ui.R;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u0006\u0010\u000eR\u0011\u0010\u001e\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\n¨\u0006 "}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "titleResourceId", "actionType", "", "isShowIcon", "<init>", "(IIZ)V", "getViewType", "()I", "component1", "component2", "component3", "()Z", "copy", "(IIZ)Lcom/disney/wdpro/profile_ui/model/adapter_items/ProfileLandingRowItem;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "I", "getTitleResourceId", "getActionType", "Z", "getIcon", "icon", "Companion", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProfileLandingRowItem implements g {
    public static final int ACCOUNT_SETTINGS_ACTION = 0;
    public static final int MAGICBANDS_AND_CARDS_ACTION = 1;
    public static final int MEMBERSHIPS_AND_PASSES_ACTION = 3;
    public static final int PAYMENT_METHOD_ACTION = 2;
    public static final int PUSH_NOTIFICATION_PREFERENCES_ACTION = 4;
    public static final int SHOW_QR_CODE_ACTION = 5;
    private final int actionType;
    private final boolean isShowIcon;
    private final int titleResourceId;

    public ProfileLandingRowItem(int i, int i2, boolean z) {
        this.titleResourceId = i;
        this.actionType = i2;
        this.isShowIcon = z;
    }

    public static /* synthetic */ ProfileLandingRowItem copy$default(ProfileLandingRowItem profileLandingRowItem, int i, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = profileLandingRowItem.titleResourceId;
        }
        if ((i3 & 2) != 0) {
            i2 = profileLandingRowItem.actionType;
        }
        if ((i3 & 4) != 0) {
            z = profileLandingRowItem.isShowIcon;
        }
        return profileLandingRowItem.copy(i, i2, z);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTitleResourceId() {
        return this.titleResourceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getActionType() {
        return this.actionType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsShowIcon() {
        return this.isShowIcon;
    }

    @NotNull
    public final ProfileLandingRowItem copy(int titleResourceId, int actionType, boolean isShowIcon) {
        return new ProfileLandingRowItem(titleResourceId, actionType, isShowIcon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileLandingRowItem)) {
            return false;
        }
        ProfileLandingRowItem profileLandingRowItem = (ProfileLandingRowItem) other;
        return this.titleResourceId == profileLandingRowItem.titleResourceId && this.actionType == profileLandingRowItem.actionType && this.isShowIcon == profileLandingRowItem.isShowIcon;
    }

    public final int getActionType() {
        return this.actionType;
    }

    public final int getIcon() {
        return this.actionType == 5 ? R.string.icon_scan_qr_code : R.string.icon_guest_entered_schedule_item;
    }

    public final int getTitleResourceId() {
        return this.titleResourceId;
    }

    public int getViewType() {
        return 3;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.titleResourceId) * 31) + Integer.hashCode(this.actionType)) * 31) + Boolean.hashCode(this.isShowIcon);
    }

    public final boolean isShowIcon() {
        return this.isShowIcon;
    }

    @NotNull
    public String toString() {
        return "ProfileLandingRowItem(titleResourceId=" + this.titleResourceId + ", actionType=" + this.actionType + ", isShowIcon=" + this.isShowIcon + ")";
    }
}
