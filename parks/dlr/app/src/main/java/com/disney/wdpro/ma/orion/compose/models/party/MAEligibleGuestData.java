package com.disney.wdpro.ma.orion.compose.models.party;

import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\r\u001a\u00020\u000b\u00126\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\tHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u000bHÆ\u0003J9\u0010)\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u00120\u000fHÆ\u0003J\u008b\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\r\u001a\u00020\u000b28\b\u0002\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u00120\u000fHÆ\u0001J\u0013\u0010+\u001a\u00020\u000b2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0018R\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001eRA\u0010\u000e\u001a2\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0002\u0012\u0004\u0012\u00020\u00120\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/compose/models/party/MAEligibleGuestData;", "", "guestId", "", "guestName", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "avatarAsset", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "guestType", "Lcom/disney/wdpro/ma/orion/compose/models/party/MAGuestType;", "usesAdmissionTypeIcons", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "isChecked", "onCheckListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Lcom/disney/wdpro/ma/orion/compose/models/party/MAGuestType;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;ZLkotlin/jvm/functions/Function2;)V", "getGuestId", "()Ljava/lang/String;", "getGuestName", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getAvatarAsset", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getGuestType", "()Lcom/disney/wdpro/ma/orion/compose/models/party/MAGuestType;", "getUsesAdmissionTypeIcons", "()Z", "getDescription", "getOnCheckListener", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "orion-compose-models_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MAEligibleGuestData {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetType avatarAsset;

    @Nullable
    private final TextWithAccessibility description;

    @NotNull
    private final String guestId;

    @NotNull
    private final TextWithAccessibility guestName;

    @NotNull
    private final MAGuestType guestType;
    private final boolean isChecked;

    @NotNull
    private final Function2<Boolean, String, Unit> onCheckListener;
    private final boolean usesAdmissionTypeIcons;

    /* JADX WARN: Multi-variable type inference failed */
    public MAEligibleGuestData(@NotNull String str, @NotNull TextWithAccessibility textWithAccessibility, @NotNull MAAssetType mAAssetType, @NotNull MAGuestType mAGuestType, boolean z, @Nullable TextWithAccessibility textWithAccessibility2, boolean z2, @NotNull Function2<? super Boolean, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "guestName");
        Intrinsics.checkNotNullParameter(mAAssetType, "avatarAsset");
        Intrinsics.checkNotNullParameter(mAGuestType, "guestType");
        Intrinsics.checkNotNullParameter(function2, "onCheckListener");
        this.guestId = str;
        this.guestName = textWithAccessibility;
        this.avatarAsset = mAAssetType;
        this.guestType = mAGuestType;
        this.usesAdmissionTypeIcons = z;
        this.description = textWithAccessibility2;
        this.isChecked = z2;
        this.onCheckListener = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAEligibleGuestData copy$default(MAEligibleGuestData mAEligibleGuestData, String str, TextWithAccessibility textWithAccessibility, MAAssetType mAAssetType, MAGuestType mAGuestType, boolean z, TextWithAccessibility textWithAccessibility2, boolean z2, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mAEligibleGuestData.guestId;
        }
        if ((i & 2) != 0) {
            textWithAccessibility = mAEligibleGuestData.guestName;
        }
        if ((i & 4) != 0) {
            mAAssetType = mAEligibleGuestData.avatarAsset;
        }
        if ((i & 8) != 0) {
            mAGuestType = mAEligibleGuestData.guestType;
        }
        if ((i & 16) != 0) {
            z = mAEligibleGuestData.usesAdmissionTypeIcons;
        }
        if ((i & 32) != 0) {
            textWithAccessibility2 = mAEligibleGuestData.description;
        }
        if ((i & 64) != 0) {
            z2 = mAEligibleGuestData.isChecked;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            function2 = mAEligibleGuestData.onCheckListener;
        }
        boolean z3 = z2;
        Function2 function3 = function2;
        boolean z4 = z;
        TextWithAccessibility textWithAccessibility3 = textWithAccessibility2;
        return mAEligibleGuestData.copy(str, textWithAccessibility, mAAssetType, mAGuestType, z4, textWithAccessibility3, z3, function3);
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

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final TextWithAccessibility getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsChecked() {
        return this.isChecked;
    }

    @NotNull
    public final Function2<Boolean, String, Unit> component8() {
        return this.onCheckListener;
    }

    @NotNull
    public final MAEligibleGuestData copy(@NotNull String guestId, @NotNull TextWithAccessibility guestName, @NotNull MAAssetType avatarAsset, @NotNull MAGuestType guestType, boolean usesAdmissionTypeIcons, @Nullable TextWithAccessibility description, boolean isChecked, @NotNull Function2<? super Boolean, ? super String, Unit> onCheckListener) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(guestName, "guestName");
        Intrinsics.checkNotNullParameter(avatarAsset, "avatarAsset");
        Intrinsics.checkNotNullParameter(guestType, "guestType");
        Intrinsics.checkNotNullParameter(onCheckListener, "onCheckListener");
        return new MAEligibleGuestData(guestId, guestName, avatarAsset, guestType, usesAdmissionTypeIcons, description, isChecked, onCheckListener);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAEligibleGuestData)) {
            return false;
        }
        MAEligibleGuestData mAEligibleGuestData = (MAEligibleGuestData) other;
        return Intrinsics.areEqual(this.guestId, mAEligibleGuestData.guestId) && Intrinsics.areEqual(this.guestName, mAEligibleGuestData.guestName) && Intrinsics.areEqual(this.avatarAsset, mAEligibleGuestData.avatarAsset) && this.guestType == mAEligibleGuestData.guestType && this.usesAdmissionTypeIcons == mAEligibleGuestData.usesAdmissionTypeIcons && Intrinsics.areEqual(this.description, mAEligibleGuestData.description) && this.isChecked == mAEligibleGuestData.isChecked && Intrinsics.areEqual(this.onCheckListener, mAEligibleGuestData.onCheckListener);
    }

    @NotNull
    public final MAAssetType getAvatarAsset() {
        return this.avatarAsset;
    }

    @Nullable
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

    @NotNull
    public final Function2<Boolean, String, Unit> getOnCheckListener() {
        return this.onCheckListener;
    }

    public final boolean getUsesAdmissionTypeIcons() {
        return this.usesAdmissionTypeIcons;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.guestId.hashCode() * 31) + this.guestName.hashCode()) * 31) + this.avatarAsset.hashCode()) * 31) + this.guestType.hashCode()) * 31) + Boolean.hashCode(this.usesAdmissionTypeIcons)) * 31;
        TextWithAccessibility textWithAccessibility = this.description;
        return ((((iHashCode + (textWithAccessibility == null ? 0 : textWithAccessibility.hashCode())) * 31) + Boolean.hashCode(this.isChecked)) * 31) + this.onCheckListener.hashCode();
    }

    public final boolean isChecked() {
        return this.isChecked;
    }

    @NotNull
    public String toString() {
        return "MAEligibleGuestData(guestId=" + this.guestId + ", guestName=" + this.guestName + ", avatarAsset=" + this.avatarAsset + ", guestType=" + this.guestType + ", usesAdmissionTypeIcons=" + this.usesAdmissionTypeIcons + ", description=" + this.description + ", isChecked=" + this.isChecked + ", onCheckListener=" + this.onCheckListener + ")";
    }
}
