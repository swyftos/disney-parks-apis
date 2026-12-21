package com.disney.wdpro.profile_ui.model.adapter_items;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AvatarRowItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\tJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\u0015R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\u0015R$\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u000b\"\u0004\b\u001a\u0010\u0015R$\u0010\u001b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u0015R\"\u0010\u001e\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 \"\u0004\b!\u0010\"¨\u0006#"}, d2 = {"Lcom/disney/wdpro/profile_ui/model/adapter_items/AvatarRowItem;", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "", "userFullName", "avatarURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "getViewType", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getUserFullName", "setUserFullName", "(Ljava/lang/String;)V", "getAvatarURL", "setAvatarURL", "userFullNameContentDescription", "getUserFullNameContentDescription", "setUserFullNameContentDescription", "avatarName", "getAvatarName", "setAvatarName", "isShowChangeCharacterCTA", "Z", "()Z", "setShowChangeCharacterCTA", "(Z)V", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class AvatarRowItem implements RecyclerViewType {
    private String avatarName;
    private String avatarURL;
    private boolean isShowChangeCharacterCTA;
    private String userFullName;
    private String userFullNameContentDescription;

    /* JADX WARN: Illegal instructions before constructor call */
    public AvatarRowItem() {
        String str = null;
        this(str, str, 3, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarRowItem)) {
            return false;
        }
        AvatarRowItem avatarRowItem = (AvatarRowItem) other;
        return Intrinsics.areEqual(this.userFullName, avatarRowItem.userFullName) && Intrinsics.areEqual(this.avatarURL, avatarRowItem.avatarURL);
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return 2;
    }

    public int hashCode() {
        String str = this.userFullName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.avatarURL;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "AvatarRowItem(userFullName=" + this.userFullName + ", avatarURL=" + this.avatarURL + ")";
    }

    public AvatarRowItem(String str, String str2) {
        this.userFullName = str;
        this.avatarURL = str2;
        this.isShowChangeCharacterCTA = true;
    }

    public /* synthetic */ AvatarRowItem(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public final String getUserFullName() {
        return this.userFullName;
    }

    public final void setUserFullName(String str) {
        this.userFullName = str;
    }

    public final String getAvatarURL() {
        return this.avatarURL;
    }

    public final void setAvatarURL(String str) {
        this.avatarURL = str;
    }

    public final String getUserFullNameContentDescription() {
        return this.userFullNameContentDescription;
    }

    public final void setUserFullNameContentDescription(String str) {
        this.userFullNameContentDescription = str;
    }

    public final String getAvatarName() {
        return this.avatarName;
    }

    public final void setAvatarName(String str) {
        this.avatarName = str;
    }

    /* JADX INFO: renamed from: isShowChangeCharacterCTA, reason: from getter */
    public final boolean getIsShowChangeCharacterCTA() {
        return this.isShowChangeCharacterCTA;
    }
}
