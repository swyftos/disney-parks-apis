package com.disney.wdpro.ma.compose.party;

import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\u0017\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003JU\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0001J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u001f\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/compose/party/MAPartyItemData;", "", "nameConfig", "Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "descriptionConfig", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "checked", "", "isEligible", "onCheckedChange", "Lkotlin/Function1;", "", "<init>", "(Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;Lcom/disney/wdpro/ma/support/assets/MAAssetType;ZZLkotlin/jvm/functions/Function1;)V", "getNameConfig", "()Lcom/disney/wdpro/ma/jetpack/compose/common/MATextStyleConfig;", "getDescriptionConfig", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getChecked", "()Z", "getOnCheckedChange", "()Lkotlin/jvm/functions/Function1;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "ma-compose-party_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class MAPartyItemData {
    public static final int $stable = 8;
    private final boolean checked;

    @Nullable
    private final MATextStyleConfig descriptionConfig;

    @NotNull
    private final MAAssetType imageAssetType;
    private final boolean isEligible;

    @NotNull
    private final MATextStyleConfig nameConfig;

    @Nullable
    private final Function1<Boolean, Unit> onCheckedChange;

    /* JADX WARN: Multi-variable type inference failed */
    public MAPartyItemData(@NotNull MATextStyleConfig mATextStyleConfig, @Nullable MATextStyleConfig mATextStyleConfig2, @NotNull MAAssetType mAAssetType, boolean z, boolean z2, @Nullable Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(mATextStyleConfig, "nameConfig");
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
        this.nameConfig = mATextStyleConfig;
        this.descriptionConfig = mATextStyleConfig2;
        this.imageAssetType = mAAssetType;
        this.checked = z;
        this.isEligible = z2;
        this.onCheckedChange = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MAPartyItemData copy$default(MAPartyItemData mAPartyItemData, MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, MAAssetType mAAssetType, boolean z, boolean z2, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            mATextStyleConfig = mAPartyItemData.nameConfig;
        }
        if ((i & 2) != 0) {
            mATextStyleConfig2 = mAPartyItemData.descriptionConfig;
        }
        if ((i & 4) != 0) {
            mAAssetType = mAPartyItemData.imageAssetType;
        }
        if ((i & 8) != 0) {
            z = mAPartyItemData.checked;
        }
        if ((i & 16) != 0) {
            z2 = mAPartyItemData.isEligible;
        }
        if ((i & 32) != 0) {
            function1 = mAPartyItemData.onCheckedChange;
        }
        boolean z3 = z2;
        Function1 function2 = function1;
        return mAPartyItemData.copy(mATextStyleConfig, mATextStyleConfig2, mAAssetType, z, z3, function2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MATextStyleConfig getNameConfig() {
        return this.nameConfig;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MATextStyleConfig getDescriptionConfig() {
        return this.descriptionConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsEligible() {
        return this.isEligible;
    }

    @Nullable
    public final Function1<Boolean, Unit> component6() {
        return this.onCheckedChange;
    }

    @NotNull
    public final MAPartyItemData copy(@NotNull MATextStyleConfig nameConfig, @Nullable MATextStyleConfig descriptionConfig, @NotNull MAAssetType imageAssetType, boolean checked, boolean isEligible, @Nullable Function1<? super Boolean, Unit> onCheckedChange) {
        Intrinsics.checkNotNullParameter(nameConfig, "nameConfig");
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        return new MAPartyItemData(nameConfig, descriptionConfig, imageAssetType, checked, isEligible, onCheckedChange);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MAPartyItemData)) {
            return false;
        }
        MAPartyItemData mAPartyItemData = (MAPartyItemData) other;
        return Intrinsics.areEqual(this.nameConfig, mAPartyItemData.nameConfig) && Intrinsics.areEqual(this.descriptionConfig, mAPartyItemData.descriptionConfig) && Intrinsics.areEqual(this.imageAssetType, mAPartyItemData.imageAssetType) && this.checked == mAPartyItemData.checked && this.isEligible == mAPartyItemData.isEligible && Intrinsics.areEqual(this.onCheckedChange, mAPartyItemData.onCheckedChange);
    }

    public final boolean getChecked() {
        return this.checked;
    }

    @Nullable
    public final MATextStyleConfig getDescriptionConfig() {
        return this.descriptionConfig;
    }

    @NotNull
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    @NotNull
    public final MATextStyleConfig getNameConfig() {
        return this.nameConfig;
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnCheckedChange() {
        return this.onCheckedChange;
    }

    public int hashCode() {
        int iHashCode = this.nameConfig.hashCode() * 31;
        MATextStyleConfig mATextStyleConfig = this.descriptionConfig;
        int iHashCode2 = (((((((iHashCode + (mATextStyleConfig == null ? 0 : mATextStyleConfig.hashCode())) * 31) + this.imageAssetType.hashCode()) * 31) + Boolean.hashCode(this.checked)) * 31) + Boolean.hashCode(this.isEligible)) * 31;
        Function1<Boolean, Unit> function1 = this.onCheckedChange;
        return iHashCode2 + (function1 != null ? function1.hashCode() : 0);
    }

    public final boolean isEligible() {
        return this.isEligible;
    }

    @NotNull
    public String toString() {
        return "MAPartyItemData(nameConfig=" + this.nameConfig + ", descriptionConfig=" + this.descriptionConfig + ", imageAssetType=" + this.imageAssetType + ", checked=" + this.checked + ", isEligible=" + this.isEligible + ", onCheckedChange=" + this.onCheckedChange + ")";
    }

    public /* synthetic */ MAPartyItemData(MATextStyleConfig mATextStyleConfig, MATextStyleConfig mATextStyleConfig2, MAAssetType mAAssetType, boolean z, boolean z2, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(mATextStyleConfig, (i & 2) != 0 ? null : mATextStyleConfig2, mAAssetType, (i & 8) != 0 ? false : z, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? null : function1);
    }
}
