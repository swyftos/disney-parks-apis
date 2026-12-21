package co.ujet.android.ui.domain;

import co.ujet.android.commons.libs.uson.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ChatActionsMenuStyle.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lco/ujet/android/ui/domain/ChatActionsMenuStyle;", "", "cameraIcon", "Lco/ujet/android/ui/domain/IconStyle;", "cobrowseIcon", "selectPhotoFromLibraryIcon", "(Lco/ujet/android/ui/domain/IconStyle;Lco/ujet/android/ui/domain/IconStyle;Lco/ujet/android/ui/domain/IconStyle;)V", "getCameraIcon", "()Lco/ujet/android/ui/domain/IconStyle;", "setCameraIcon", "(Lco/ujet/android/ui/domain/IconStyle;)V", "getCobrowseIcon", "setCobrowseIcon", "getSelectPhotoFromLibraryIcon", "setSelectPhotoFromLibraryIcon", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class ChatActionsMenuStyle {

    @SerializedName("camera_icon")
    private IconStyle cameraIcon;

    @SerializedName("cobrowse_icon")
    private IconStyle cobrowseIcon;

    @SerializedName("photo_library_icon")
    private IconStyle selectPhotoFromLibraryIcon;

    public ChatActionsMenuStyle() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ChatActionsMenuStyle copy$default(ChatActionsMenuStyle chatActionsMenuStyle, IconStyle iconStyle, IconStyle iconStyle2, IconStyle iconStyle3, int i, Object obj) {
        if ((i & 1) != 0) {
            iconStyle = chatActionsMenuStyle.cameraIcon;
        }
        if ((i & 2) != 0) {
            iconStyle2 = chatActionsMenuStyle.cobrowseIcon;
        }
        if ((i & 4) != 0) {
            iconStyle3 = chatActionsMenuStyle.selectPhotoFromLibraryIcon;
        }
        return chatActionsMenuStyle.copy(iconStyle, iconStyle2, iconStyle3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IconStyle getCameraIcon() {
        return this.cameraIcon;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final IconStyle getCobrowseIcon() {
        return this.cobrowseIcon;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final IconStyle getSelectPhotoFromLibraryIcon() {
        return this.selectPhotoFromLibraryIcon;
    }

    public final ChatActionsMenuStyle copy(IconStyle cameraIcon, IconStyle cobrowseIcon, IconStyle selectPhotoFromLibraryIcon) {
        return new ChatActionsMenuStyle(cameraIcon, cobrowseIcon, selectPhotoFromLibraryIcon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatActionsMenuStyle)) {
            return false;
        }
        ChatActionsMenuStyle chatActionsMenuStyle = (ChatActionsMenuStyle) other;
        return Intrinsics.areEqual(this.cameraIcon, chatActionsMenuStyle.cameraIcon) && Intrinsics.areEqual(this.cobrowseIcon, chatActionsMenuStyle.cobrowseIcon) && Intrinsics.areEqual(this.selectPhotoFromLibraryIcon, chatActionsMenuStyle.selectPhotoFromLibraryIcon);
    }

    public int hashCode() {
        IconStyle iconStyle = this.cameraIcon;
        int iHashCode = (iconStyle == null ? 0 : iconStyle.hashCode()) * 31;
        IconStyle iconStyle2 = this.cobrowseIcon;
        int iHashCode2 = (iHashCode + (iconStyle2 == null ? 0 : iconStyle2.hashCode())) * 31;
        IconStyle iconStyle3 = this.selectPhotoFromLibraryIcon;
        return iHashCode2 + (iconStyle3 != null ? iconStyle3.hashCode() : 0);
    }

    public String toString() {
        return "ChatActionsMenuStyle(cameraIcon=" + this.cameraIcon + ", cobrowseIcon=" + this.cobrowseIcon + ", selectPhotoFromLibraryIcon=" + this.selectPhotoFromLibraryIcon + ")";
    }

    public ChatActionsMenuStyle(IconStyle iconStyle, IconStyle iconStyle2, IconStyle iconStyle3) {
        this.cameraIcon = iconStyle;
        this.cobrowseIcon = iconStyle2;
        this.selectPhotoFromLibraryIcon = iconStyle3;
    }

    public /* synthetic */ ChatActionsMenuStyle(IconStyle iconStyle, IconStyle iconStyle2, IconStyle iconStyle3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : iconStyle, (i & 2) != 0 ? null : iconStyle2, (i & 4) != 0 ? null : iconStyle3);
    }

    public final IconStyle getCameraIcon() {
        return this.cameraIcon;
    }

    public final void setCameraIcon(IconStyle iconStyle) {
        this.cameraIcon = iconStyle;
    }

    public final IconStyle getCobrowseIcon() {
        return this.cobrowseIcon;
    }

    public final void setCobrowseIcon(IconStyle iconStyle) {
        this.cobrowseIcon = iconStyle;
    }

    public final IconStyle getSelectPhotoFromLibraryIcon() {
        return this.selectPhotoFromLibraryIcon;
    }

    public final void setSelectPhotoFromLibraryIcon(IconStyle iconStyle) {
        this.selectPhotoFromLibraryIcon = iconStyle;
    }
}
