package com.disney.wdpro.ma.orion.ui.common.ui;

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
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BU\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010 \u001a\u00020\u0004HÆ\u0003J\t\u0010!\u001a\u00020\u0004HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\t\u0010%\u001a\u00020\u0004HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\rHÆ\u0003J\t\u0010'\u001a\u00020\u000fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003Jg\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010*\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0007HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\n\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0013R\u0016\u0010\f\u001a\u0004\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u000e\u001a\u00020\u000fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0014\u0010\u001e\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionIneligiblePartyUIModel;", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MASortableGuest;", "isSelected", "", "isAccountHolder", "guestId", "", "imageAssetType", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedText", "isCastIssuedPass", "admissionType", "Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "eligibilityState", "Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "segment", "<init>", "(ZZLjava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;ZLcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;Ljava/lang/String;)V", "()Z", "getGuestId", "()Ljava/lang/String;", "getImageAssetType", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedText", "getAdmissionType", "()Lcom/disney/wdpro/ma/orion/ui/common/enums/OrionAdmissionType;", "getEligibilityState", "()Lcom/disney/wdpro/ma/orion/ui/party/common/OrionPartyUIModel$OrionEligibilityState;", "getSegment", "uniqueId", "getUniqueId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionIneligiblePartyUIModel implements OrionPartyUIModel, MASortableGuest {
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

    @Nullable
    private final String segment;

    @NotNull
    private final String uniqueId;

    public OrionIneligiblePartyUIModel(boolean z, boolean z2, @NotNull String str, @NotNull MAAssetType mAAssetType, @NotNull String str2, boolean z3, @Nullable OrionAdmissionType orionAdmissionType, @NotNull OrionPartyUIModel.OrionEligibilityState orionEligibilityState, @Nullable String str3) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        Intrinsics.checkNotNullParameter(mAAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(str2, "displayedText");
        Intrinsics.checkNotNullParameter(orionEligibilityState, "eligibilityState");
        this.isSelected = z;
        this.isAccountHolder = z2;
        this.guestId = str;
        this.imageAssetType = mAAssetType;
        this.displayedText = str2;
        this.isCastIssuedPass = z3;
        this.admissionType = orionAdmissionType;
        this.eligibilityState = orionEligibilityState;
        this.segment = str3;
        this.uniqueId = getGuestId();
    }

    public static /* synthetic */ OrionIneligiblePartyUIModel copy$default(OrionIneligiblePartyUIModel orionIneligiblePartyUIModel, boolean z, boolean z2, String str, MAAssetType mAAssetType, String str2, boolean z3, OrionAdmissionType orionAdmissionType, OrionPartyUIModel.OrionEligibilityState orionEligibilityState, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = orionIneligiblePartyUIModel.isSelected;
        }
        if ((i & 2) != 0) {
            z2 = orionIneligiblePartyUIModel.isAccountHolder;
        }
        if ((i & 4) != 0) {
            str = orionIneligiblePartyUIModel.guestId;
        }
        if ((i & 8) != 0) {
            mAAssetType = orionIneligiblePartyUIModel.imageAssetType;
        }
        if ((i & 16) != 0) {
            str2 = orionIneligiblePartyUIModel.displayedText;
        }
        if ((i & 32) != 0) {
            z3 = orionIneligiblePartyUIModel.isCastIssuedPass;
        }
        if ((i & 64) != 0) {
            orionAdmissionType = orionIneligiblePartyUIModel.admissionType;
        }
        if ((i & 128) != 0) {
            orionEligibilityState = orionIneligiblePartyUIModel.eligibilityState;
        }
        if ((i & 256) != 0) {
            str3 = orionIneligiblePartyUIModel.segment;
        }
        OrionPartyUIModel.OrionEligibilityState orionEligibilityState2 = orionEligibilityState;
        String str4 = str3;
        boolean z4 = z3;
        OrionAdmissionType orionAdmissionType2 = orionAdmissionType;
        String str5 = str2;
        String str6 = str;
        return orionIneligiblePartyUIModel.copy(z, z2, str6, mAAssetType, str5, z4, orionAdmissionType2, orionEligibilityState2, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsAccountHolder() {
        return this.isAccountHolder;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuestId() {
        return this.guestId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAssetType getImageAssetType() {
        return this.imageAssetType;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayedText() {
        return this.displayedText;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsCastIssuedPass() {
        return this.isCastIssuedPass;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionAdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionPartyUIModel.OrionEligibilityState getEligibilityState() {
        return this.eligibilityState;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSegment() {
        return this.segment;
    }

    @NotNull
    public final OrionIneligiblePartyUIModel copy(boolean isSelected, boolean isAccountHolder, @NotNull String guestId, @NotNull MAAssetType imageAssetType, @NotNull String displayedText, boolean isCastIssuedPass, @Nullable OrionAdmissionType admissionType, @NotNull OrionPartyUIModel.OrionEligibilityState eligibilityState, @Nullable String segment) {
        Intrinsics.checkNotNullParameter(guestId, "guestId");
        Intrinsics.checkNotNullParameter(imageAssetType, "imageAssetType");
        Intrinsics.checkNotNullParameter(displayedText, "displayedText");
        Intrinsics.checkNotNullParameter(eligibilityState, "eligibilityState");
        return new OrionIneligiblePartyUIModel(isSelected, isAccountHolder, guestId, imageAssetType, displayedText, isCastIssuedPass, admissionType, eligibilityState, segment);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionIneligiblePartyUIModel)) {
            return false;
        }
        OrionIneligiblePartyUIModel orionIneligiblePartyUIModel = (OrionIneligiblePartyUIModel) other;
        return this.isSelected == orionIneligiblePartyUIModel.isSelected && this.isAccountHolder == orionIneligiblePartyUIModel.isAccountHolder && Intrinsics.areEqual(this.guestId, orionIneligiblePartyUIModel.guestId) && Intrinsics.areEqual(this.imageAssetType, orionIneligiblePartyUIModel.imageAssetType) && Intrinsics.areEqual(this.displayedText, orionIneligiblePartyUIModel.displayedText) && this.isCastIssuedPass == orionIneligiblePartyUIModel.isCastIssuedPass && this.admissionType == orionIneligiblePartyUIModel.admissionType && Intrinsics.areEqual(this.eligibilityState, orionIneligiblePartyUIModel.eligibilityState) && Intrinsics.areEqual(this.segment, orionIneligiblePartyUIModel.segment);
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
        int iHashCode = ((((((((((Boolean.hashCode(this.isSelected) * 31) + Boolean.hashCode(this.isAccountHolder)) * 31) + this.guestId.hashCode()) * 31) + this.imageAssetType.hashCode()) * 31) + this.displayedText.hashCode()) * 31) + Boolean.hashCode(this.isCastIssuedPass)) * 31;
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
        return "OrionIneligiblePartyUIModel(isSelected=" + this.isSelected + ", isAccountHolder=" + this.isAccountHolder + ", guestId=" + this.guestId + ", imageAssetType=" + this.imageAssetType + ", displayedText=" + this.displayedText + ", isCastIssuedPass=" + this.isCastIssuedPass + ", admissionType=" + this.admissionType + ", eligibilityState=" + this.eligibilityState + ", segment=" + this.segment + ")";
    }

    public /* synthetic */ OrionIneligiblePartyUIModel(boolean z, boolean z2, String str, MAAssetType mAAssetType, String str2, boolean z3, OrionAdmissionType orionAdmissionType, OrionPartyUIModel.OrionEligibilityState orionEligibilityState, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, z2, str, mAAssetType, str2, z3, orionAdmissionType, orionEligibilityState, (i & 256) != 0 ? null : str3);
    }
}
