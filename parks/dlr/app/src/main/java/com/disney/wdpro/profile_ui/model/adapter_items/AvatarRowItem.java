package com.disney.wdpro.profile_ui.model.adapter_items;

import com.disney.wdpro.commons.adapter.g;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ(\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\u0019R$\u0010\u001c\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\u0019R$\u0010\u001f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\u0019R\"\u0010\"\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/AvatarRowItem;", "Lcom/disney/wdpro/commons/adapter/g;", "", "userFullName", "avatarURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/profile_ui/model/adapter_items/AvatarRowItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserFullName", "setUserFullName", "(Ljava/lang/String;)V", "getAvatarURL", "setAvatarURL", "userFullNameContentDescription", "getUserFullNameContentDescription", "setUserFullNameContentDescription", "avatarName", "getAvatarName", "setAvatarName", "isShowChangeCharacterCTA", "Z", "()Z", "setShowChangeCharacterCTA", "(Z)V", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AvatarRowItem implements g {

    @Nullable
    private String avatarName;

    @Nullable
    private String avatarURL;
    private boolean isShowChangeCharacterCTA;

    @Nullable
    private String userFullName;

    @Nullable
    private String userFullNameContentDescription;

    /* JADX WARN: Illegal instructions before constructor call */
    public AvatarRowItem() {
        String str = null;
        this(str, str, 3, str);
    }

    public static /* synthetic */ AvatarRowItem copy$default(AvatarRowItem avatarRowItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = avatarRowItem.userFullName;
        }
        if ((i & 2) != 0) {
            str2 = avatarRowItem.avatarURL;
        }
        return avatarRowItem.copy(str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserFullName() {
        return this.userFullName;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAvatarURL() {
        return this.avatarURL;
    }

    @NotNull
    public final AvatarRowItem copy(@Nullable String userFullName, @Nullable String avatarURL) {
        return new AvatarRowItem(userFullName, avatarURL);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarRowItem)) {
            return false;
        }
        AvatarRowItem avatarRowItem = (AvatarRowItem) other;
        return Intrinsics.areEqual(this.userFullName, avatarRowItem.userFullName) && Intrinsics.areEqual(this.avatarURL, avatarRowItem.avatarURL);
    }

    @Nullable
    public final String getAvatarName() {
        return this.avatarName;
    }

    @Nullable
    public final String getAvatarURL() {
        return this.avatarURL;
    }

    @Nullable
    public final String getUserFullName() {
        return this.userFullName;
    }

    @Nullable
    public final String getUserFullNameContentDescription() {
        return this.userFullNameContentDescription;
    }

    public int getViewType() {
        return 2;
    }

    public int hashCode() {
        String str = this.userFullName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.avatarURL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    /* JADX INFO: renamed from: isShowChangeCharacterCTA, reason: from getter */
    public final boolean getIsShowChangeCharacterCTA() {
        return this.isShowChangeCharacterCTA;
    }

    public final void setAvatarName(@Nullable String str) {
        this.avatarName = str;
    }

    public final void setAvatarURL(@Nullable String str) {
        this.avatarURL = str;
    }

    public final void setShowChangeCharacterCTA(boolean z) {
        this.isShowChangeCharacterCTA = z;
    }

    public final void setUserFullName(@Nullable String str) {
        this.userFullName = str;
    }

    public final void setUserFullNameContentDescription(@Nullable String str) {
        this.userFullNameContentDescription = str;
    }

    @NotNull
    public String toString() {
        return "AvatarRowItem(userFullName=" + this.userFullName + ", avatarURL=" + this.avatarURL + ")";
    }

    public AvatarRowItem(@Nullable String str, @Nullable String str2) {
        this.userFullName = str;
        this.avatarURL = str2;
        this.isShowChangeCharacterCTA = true;
    }

    public /* synthetic */ AvatarRowItem(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
