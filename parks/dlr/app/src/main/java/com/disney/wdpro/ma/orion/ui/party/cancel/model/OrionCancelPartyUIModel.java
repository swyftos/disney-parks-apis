package com.disney.wdpro.ma.orion.ui.party.cancel.model;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.common.enums.OrionAdmissionType;
import com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.choose_party.sorting.MASortableGuest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B_\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010\"\u001a\u00020\u0004HÆ\u0003J\t\u0010#\u001a\u00020\u0004HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003Jq\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010-\u001a\u00020\u00072\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0017R\u0014\u0010\b\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0017R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u000b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0014\u0010\f\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0017R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0014\u0010 \u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015¨\u00063"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/cancel/model/OrionCancelPartyUIModel;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MASortableGuest;", OrionDeepLinkConstants.PLAN_ID_KEY, "", "guestId", "isSelected", "", "isAccountHolder", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "isCastIssuedPass", "admissionType", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "eligibilityState", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "segment", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZZLcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;Ljava/lang/String;)V", "getPlanId", "()Ljava/lang/String;", "getGuestId", "()Z", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "getAdmissionType", "()Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "getEligibilityState", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "getSegment", "uniqueId", "getUniqueId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCancelPartyUIModel implements OrionPartyUIModel, MASortableGuest {
    public static final int $stable = 8;

    @Nullable
    private final OrionAdmissionType admissionType;

    @NotNull
    private final String displayedText;

    @NotNull
    private final OrionPartyUIModel.OrionEligibilityState eligibilityState;

    @NotNull
    private final String guestId;

    @NotNull
    private final MAAssetType imageAssetType;
    private final boolean isAccountHolder;
    private final boolean isCastIssuedPass;
    private final boolean isSelected;

    @NotNull
    private final String planId;

    @Nullable
    private final String segment;

    @NotNull
    private final String uniqueId;

    public OrionCancelPartyUIModel(@NotNull String str, @NotNull String str2, boolean z, boolean z2, @NotNull MAAssetType mAAssetType, @NotNull String str3, boolean z3, @Nullable OrionAdmissionType orionAdmissionType, @NotNull OrionPartyUIModel.OrionEligibilityState orionEligibilityState, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.PLAN_ID_KEY);
        Intrinsics.checkNotNullParameter(str2, "guestId");
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(str3, "displayedText");
        Intrinsics.checkNotNullParameter(orionEligibilityState, "eligibilityState");
        this.planId = str;
        this.guestId = str2;
        this.isSelected = z;
        this.isAccountHolder = z2;
        this.imageAssetType = mAAssetType;
        this.displayedText = str3;
        this.isCastIssuedPass = z3;
        this.admissionType = orionAdmissionType;
        this.eligibilityState = orionEligibilityState;
        this.segment = str4;
        this.uniqueId = getGuestId();
    }

    public static /* synthetic */ OrionCancelPartyUIModel copy$default(OrionCancelPartyUIModel orionCancelPartyUIModel, String str, String str2, boolean z, boolean z2, MAAssetType mAAssetType, String str3, boolean z3, OrionAdmissionType orionAdmissionType, OrionPartyUIModel.OrionEligibilityState orionEligibilityState, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionCancelPartyUIModel.planId;
        }
        if ((i & 2) != 0) {
            str2 = orionCancelPartyUIModel.guestId;
        }
        if ((i & 4) != 0) {
            z = orionCancelPartyUIModel.isSelected;
        }
        if ((i & 8) != 0) {
            z2 = orionCancelPartyUIModel.isAccountHolder;
        }
        if ((i & 16) != 0) {
            mAAssetType = orionCancelPartyUIModel.imageAssetType;
        }
        if ((i & 32) != 0) {
            str3 = orionCancelPartyUIModel.displayedText;
        }
        if ((i & 64) != 0) {
            z3 = orionCancelPartyUIModel.isCastIssuedPass;
        }
        if ((i & 128) != 0) {
            orionAdmissionType = orionCancelPartyUIModel.admissionType;
        }
        if ((i & 256) != 0) {
            orionEligibilityState = orionCancelPartyUIModel.eligibilityState;
        }
        if ((i & 512) != 0) {
            str4 = orionCancelPartyUIModel.segment;
        }
        OrionPartyUIModel.OrionEligibilityState orionEligibilityState2 = orionEligibilityState;
        String str5 = str4;
        boolean z4 = z3;
        OrionAdmissionType orionAdmissionType2 = orionAdmissionType;
        MAAssetType mAAssetType2 = mAAssetType;
        String str6 = str3;
        return orionCancelPartyUIModel.copy(str, str2, z, z2, mAAssetType2, str6, z4, orionAdmissionType2, orionEligibilityState2, str5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSegment() {
        return this.segment;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsAccountHolder() {
        return this.isAccountHolder;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getIsCastIssuedPass() {
        return this.isCastIssuedPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionAdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionPartyUIModel.OrionEligibilityState getEligibilityState() {
        return this.eligibilityState;
    }

    @NotNull
    public final OrionCancelPartyUIModel copy(@NotNull String planId, @NotNull String guestId, boolean isSelected, boolean isAccountHolder, @NotNull MAAssetType imageAssetType, @NotNull String displayedText, boolean isCastIssuedPass, @Nullable OrionAdmissionType admissionType, @NotNull OrionPartyUIModel.OrionEligibilityState eligibilityState, @Nullable String segment) {
        Intrinsics.checkNotNullParameter(planId, OrionDeepLinkConstants.PLAN_ID_KEY);
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        Intrinsics.checkNotNullParameter(eligibilityState, "eligibilityState");
        return new OrionCancelPartyUIModel(planId, guestId, isSelected, isAccountHolder, imageAssetType, displayedText, isCastIssuedPass, admissionType, eligibilityState, segment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCancelPartyUIModel)) {
            return false;
        }
        OrionCancelPartyUIModel orionCancelPartyUIModel = (OrionCancelPartyUIModel) other;
        return Intrinsics.areEqual(this.planId, orionCancelPartyUIModel.planId) && Intrinsics.areEqual(this.guestId, orionCancelPartyUIModel.guestId) && this.isSelected == orionCancelPartyUIModel.isSelected && this.isAccountHolder == orionCancelPartyUIModel.isAccountHolder && Intrinsics.areEqual(this.imageAssetType, orionCancelPartyUIModel.imageAssetType) && Intrinsics.areEqual(this.displayedText, orionCancelPartyUIModel.displayedText) && this.isCastIssuedPass == orionCancelPartyUIModel.isCastIssuedPass && this.admissionType == orionCancelPartyUIModel.admissionType && Intrinsics.areEqual(this.eligibilityState, orionCancelPartyUIModel.eligibilityState) && Intrinsics.areEqual(this.segment, orionCancelPartyUIModel.segment);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel
    @Nullable
    public OrionAdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel
    @NotNull
    public String getDisplayedText() {
        return this.displayedText;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel
    @NotNull
    public OrionPartyUIModel.OrionEligibilityState getEligibilityState() {
        return this.eligibilityState;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel
    @NotNull
    public String getGuestId() {
        return this.guestId;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel
    @NotNull
    public MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    @NotNull
    public final String getPlanId() {
        return this.planId;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel
    @Nullable
    public String getSegment() {
        return this.segment;
    }

    @NotNull
    public String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.planId.hashCode() * 31) + this.guestId.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isAccountHolder)) * 31) + this.imageAssetType.hashCode()) * 31) + this.displayedText.hashCode()) * 31) + Boolean.hashCode(this.isCastIssuedPass)) * 31;
        OrionAdmissionType orionAdmissionType = this.admissionType;
        int iHashCode2 = (((iHashCode + (orionAdmissionType == null ? 0 : orionAdmissionType.hashCode())) * 31) + this.eligibilityState.hashCode()) * 31;
        String str = this.segment;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel
    public boolean isAccountHolder() {
        return this.isAccountHolder;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel
    public boolean isCastIssuedPass() {
        return this.isCastIssuedPass;
    }

    @Override // com.disney.wdpro.ma.orion.ui.party.common.OrionPartyUIModel
    public boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        return "OrionCancelPartyUIModel(planId=" + this.planId + ", guestId=" + this.guestId + ", isSelected=" + this.isSelected + ", isAccountHolder=" + this.isAccountHolder + ", imageAssetType=" + this.imageAssetType + ", displayedText=" + this.displayedText + ", isCastIssuedPass=" + this.isCastIssuedPass + ", admissionType=" + this.admissionType + ", eligibilityState=" + this.eligibilityState + ", segment=" + this.segment + ")";
    }

    public /* synthetic */ OrionCancelPartyUIModel(String str, String str2, boolean z, boolean z2, MAAssetType mAAssetType, String str3, boolean z3, OrionAdmissionType orionAdmissionType, OrionPartyUIModel.OrionEligibilityState orionEligibilityState, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, z, z2, mAAssetType, str3, z3, orionAdmissionType, (i & 256) != 0 ? new OrionPartyUIModel.OrionEligibilityState.Eligible(null, 1, null) : orionEligibilityState, (i & 512) != 0 ? null : str4);
    }
}
