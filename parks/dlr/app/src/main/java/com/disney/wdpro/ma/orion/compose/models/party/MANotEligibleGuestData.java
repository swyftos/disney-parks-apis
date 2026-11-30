package com.disney.wdpro.ma.orion.compose.models.party;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001d\u001a\u00020\tHÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0005HÆ\u0001J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012¨\u0006&"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MANotEligibleGuestData;", "", "guestId", "", "guestName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "avatarAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "guestType", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAGuestType;", "usesAdmissionTypeIcons", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/orion/compose/models/party/MAGuestType;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getGuestId", "()Ljava/lang/String;", "getGuestName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAvatarAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getGuestType", "()Lcom/disney/wdpro/ma/orion/compose/models/party/MAGuestType;", "getUsesAdmissionTypeIcons", "()Z", "getDescription", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MANotEligibleGuestData {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType avatarAsset;

    @NotNull
    private final TextWithAccessibility description;

    @NotNull
    private final String guestId;

    @NotNull
    private final TextWithAccessibility guestName;

    @NotNull
    private final MAGuestType guestType;
    private final boolean usesAdmissionTypeIcons;

    public MANotEligibleGuestData(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull MAGuestType mAGuestType, boolean z, @NotNull TextWithAccessibility textWithAccessibility2) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "guestName");
        Intrinsics.checkNotNullParameter(mAAssetType, "avatarAsset");
        Intrinsics.checkNotNullParameter(mAGuestType, "guestType");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        this.guestId = str;
        this.guestName = textWithAccessibility;
        this.avatarAsset = mAAssetType;
        this.guestType = mAGuestType;
        this.usesAdmissionTypeIcons = z;
        this.description = textWithAccessibility2;
    }

    public static /* synthetic */ MANotEligibleGuestData copy$default(MANotEligibleGuestData mANotEligibleGuestData, String str, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, MAGuestType mAGuestType, boolean z, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mANotEligibleGuestData.guestId;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = mANotEligibleGuestData.guestName;
        }
        if ((i & 4) != 0) {
            mAAssetType = mANotEligibleGuestData.avatarAsset;
        }
        if ((i & 8) != 0) {
            mAGuestType = mANotEligibleGuestData.guestType;
        }
        if ((i & 16) != 0) {
            z = mANotEligibleGuestData.usesAdmissionTypeIcons;
        }
        if ((i & 32) != 0) {
            textWithAccessibility2 = mANotEligibleGuestData.description;
        }
        boolean z2 = z;
        TextWithAccessibility textWithAccessibility3 = textWithAccessibility2;
        return mANotEligibleGuestData.copy(str, textWithAccessibility, mAAssetType, mAGuestType, z2, textWithAccessibility3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getGuestName() {
        return this.guestName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getAvatarAsset() {
        return this.avatarAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAGuestType getGuestType() {
        return this.guestType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final MANotEligibleGuestData copy(@NotNull String guestId, @NotNull TextWithAccessibility guestName, @NotNull MAAssetType avatarAsset, @NotNull MAGuestType guestType, boolean usesAdmissionTypeIcons, @NotNull TextWithAccessibility description) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        Intrinsics.checkNotNullParameter(avatarAsset, "avatarAsset");
        Intrinsics.checkNotNullParameter(guestType, "guestType");
        Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        return new MANotEligibleGuestData(guestId, guestName, avatarAsset, guestType, usesAdmissionTypeIcons, description);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MANotEligibleGuestData)) {
            return false;
        }
        MANotEligibleGuestData mANotEligibleGuestData = (MANotEligibleGuestData) other;
        return Intrinsics.areEqual(this.guestId, mANotEligibleGuestData.guestId) && Intrinsics.areEqual(this.guestName, mANotEligibleGuestData.guestName) && Intrinsics.areEqual(this.avatarAsset, mANotEligibleGuestData.avatarAsset) && this.guestType == mANotEligibleGuestData.guestType && this.usesAdmissionTypeIcons == mANotEligibleGuestData.usesAdmissionTypeIcons && Intrinsics.areEqual(this.description, mANotEligibleGuestData.description);
    }

    @NotNull
    public final MAAssetType getAvatarAsset() {
        return this.avatarAsset;
    }

    @NotNull
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    @NotNull
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    public final TextWithAccessibility getGuestName() {
        return this.guestName;
    }

    @NotNull
    public final MAGuestType getGuestType() {
        return this.guestType;
    }

    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    public int hashCode() {
        return (((((((((this.guestId.hashCode() * 31) + this.guestName.hashCode()) * 31) + this.avatarAsset.hashCode()) * 31) + this.guestType.hashCode()) * 31) + Boolean.hashCode(this.usesAdmissionTypeIcons)) * 31) + this.description.hashCode();
    }

    @NotNull
    public String toString() {
        return "MANotEligibleGuestData(guestId=" + this.guestId + ", guestName=" + this.guestName + ", avatarAsset=" + this.avatarAsset + ", guestType=" + this.guestType + ", usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ", description=" + this.description + ")";
    }
}
