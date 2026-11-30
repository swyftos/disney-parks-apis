package com.disney.wdpro.ma.detail.ui.detail.models;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/detail/models/MAPassDetailsPartyMemberUIModel;", "", "avatar", "Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "name", "", "contentDescription", "experiencesInfo", "<init>", "(Lcom/disney/wdpro/ma/support/images/MAImageAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAvatar", "()Lcom/disney/wdpro/ma/support/images/MAImageAssetType;", "getName", "()Ljava/lang/String;", "getContentDescription", "getExperiencesInfo", "component1", "component2", "component3", "component4", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "ma-detail-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAPassDetailsPartyMemberUIModel {
    private final MAImageAssetType avatar;
    private final String contentDescription;
    private final String experiencesInfo;
    private final String name;

    public MAPassDetailsPartyMemberUIModel(MAImageAssetType mAImageAssetType, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(mAImageAssetType, "avatar");
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(str2, "contentDescription");
        this.avatar = mAImageAssetType;
        this.name = str;
        this.contentDescription = str2;
        this.experiencesInfo = str3;
    }

    public static /* synthetic */ MAPassDetailsPartyMemberUIModel copy$default(MAPassDetailsPartyMemberUIModel mAPassDetailsPartyMemberUIModel, MAImageAssetType mAImageAssetType, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            mAImageAssetType = mAPassDetailsPartyMemberUIModel.avatar;
        }
        if ((i & 2) != 0) {
            str = mAPassDetailsPartyMemberUIModel.name;
        }
        if ((i & 4) != 0) {
            str2 = mAPassDetailsPartyMemberUIModel.contentDescription;
        }
        if ((i & 8) != 0) {
            str3 = mAPassDetailsPartyMemberUIModel.experiencesInfo;
        }
        return mAPassDetailsPartyMemberUIModel.copy(mAImageAssetType, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MAImageAssetType getAvatar() {
        return this.avatar;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExperiencesInfo() {
        return this.experiencesInfo;
    }

    public final MAPassDetailsPartyMemberUIModel copy(MAImageAssetType avatar, String name, String contentDescription, String experiencesInfo) {
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        return new MAPassDetailsPartyMemberUIModel(avatar, name, contentDescription, experiencesInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPassDetailsPartyMemberUIModel)) {
            return false;
        }
        MAPassDetailsPartyMemberUIModel mAPassDetailsPartyMemberUIModel = (MAPassDetailsPartyMemberUIModel) other;
        return Intrinsics.areEqual(this.avatar, mAPassDetailsPartyMemberUIModel.avatar) && Intrinsics.areEqual(this.name, mAPassDetailsPartyMemberUIModel.name) && Intrinsics.areEqual(this.contentDescription, mAPassDetailsPartyMemberUIModel.contentDescription) && Intrinsics.areEqual(this.experiencesInfo, mAPassDetailsPartyMemberUIModel.experiencesInfo);
    }

    public final MAImageAssetType getAvatar() {
        return this.avatar;
    }

    public final String getContentDescription() {
        return this.contentDescription;
    }

    public final String getExperiencesInfo() {
        return this.experiencesInfo;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = ((((this.avatar.hashCode() * 31) + this.name.hashCode()) * 31) + this.contentDescription.hashCode()) * 31;
        String str = this.experiencesInfo;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "MAPassDetailsPartyMemberUIModel(avatar=" + this.avatar + ", name=" + this.name + ", contentDescription=" + this.contentDescription + ", experiencesInfo=" + this.experiencesInfo + ")";
    }
}
