package com.disney.wdpro.ma.das.ui.cancel.party_cancel.model;

import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.das.domain.type.DasGuestAccountType;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.choose_party.accessibility.model.MAAccessibilityGuest;
import com.disney.wdpro.ma.support.choose_party.sorting.MASortableGuest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B]\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010%\u001a\u00020\u0004HÆ\u0003J\t\u0010&\u001a\u00020\u0006HÆ\u0003J\t\u0010'\u001a\u00020\u0004HÆ\u0003J\t\u0010(\u001a\u00020\tHÆ\u0003J\t\u0010)\u001a\u00020\u0004HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010,\u001a\u00020\u000eHÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0011HÆ\u0003Js\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÆ\u0001J\u0013\u00100\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u000204HÖ\u0001J\t\u00105\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0016R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0014\u0010#\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u00066"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/cancel/party_cancel/model/DasCancelPartyUIModel;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MASortableGuest;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", "id", _UrlKt.FRAGMENT_ENCODE_SET, "isSelected", _UrlKt.FRAGMENT_ENCODE_SET, "planId", "avatar", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedName", "firstName", "lastName", "accountType", "Lcom/disney/wdpro/ma/das/domain/type/DasGuestAccountType;", "isDasPrimary", "admissionType", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/domain/type/DasGuestAccountType;ZLcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;)V", "getId", "()Ljava/lang/String;", "()Z", "getPlanId", "getAvatar", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedName", "getFirstName", "getLastName", "getAccountType", "()Lcom/disney/wdpro/ma/das/domain/type/DasGuestAccountType;", "getAdmissionType", "()Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "uniqueId", "getUniqueId", "text", "getText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasCancelPartyUIModel implements MASortableGuest, MAAccessibilityGuest {
    public static final int $stable = 8;

    @NotNull
    private final DasGuestAccountType accountType;

    @Nullable
    private final DasGuestModel.AdmissionType admissionType;

    @NotNull
    private final MAAssetType avatar;

    @NotNull
    private final String displayedName;

    @Nullable
    private final String firstName;

    @NotNull
    private final String id;
    private final boolean isDasPrimary;
    private final boolean isSelected;

    @Nullable
    private final String lastName;

    @NotNull
    private final String planId;

    @NotNull
    private final String text;

    @NotNull
    private final String uniqueId;

    public DasCancelPartyUIModel(@NotNull String str, boolean z, @NotNull String str2, @NotNull MAAssetType mAAssetType, @NotNull String str3, @Nullable String str4, @Nullable String str5, @NotNull DasGuestAccountType dasGuestAccountType, boolean z2, @Nullable DasGuestModel.AdmissionType admissionType) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "planId");
        Intrinsics.checkNotNullParameter(mAAssetType, "avatar");
        Intrinsics.checkNotNullParameter(str3, "displayedName");
        Intrinsics.checkNotNullParameter(dasGuestAccountType, "accountType");
        this.id = str;
        this.isSelected = z;
        this.planId = str2;
        this.avatar = mAAssetType;
        this.displayedName = str3;
        this.firstName = str4;
        this.lastName = str5;
        this.accountType = dasGuestAccountType;
        this.isDasPrimary = z2;
        this.admissionType = admissionType;
        this.uniqueId = getId();
        this.text = str3;
    }

    public static /* synthetic */ DasCancelPartyUIModel copy$default(DasCancelPartyUIModel dasCancelPartyUIModel, String str, boolean z, String str2, MAAssetType mAAssetType, String str3, String str4, String str5, DasGuestAccountType dasGuestAccountType, boolean z2, DasGuestModel.AdmissionType admissionType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasCancelPartyUIModel.id;
        }
        if ((i & 2) != 0) {
            z = dasCancelPartyUIModel.isSelected;
        }
        if ((i & 4) != 0) {
            str2 = dasCancelPartyUIModel.planId;
        }
        if ((i & 8) != 0) {
            mAAssetType = dasCancelPartyUIModel.avatar;
        }
        if ((i & 16) != 0) {
            str3 = dasCancelPartyUIModel.displayedName;
        }
        if ((i & 32) != 0) {
            str4 = dasCancelPartyUIModel.firstName;
        }
        if ((i & 64) != 0) {
            str5 = dasCancelPartyUIModel.lastName;
        }
        if ((i & 128) != 0) {
            dasGuestAccountType = dasCancelPartyUIModel.accountType;
        }
        if ((i & 256) != 0) {
            z2 = dasCancelPartyUIModel.isDasPrimary;
        }
        if ((i & 512) != 0) {
            admissionType = dasCancelPartyUIModel.admissionType;
        }
        boolean z3 = z2;
        DasGuestModel.AdmissionType admissionType2 = admissionType;
        String str6 = str5;
        DasGuestAccountType dasGuestAccountType2 = dasGuestAccountType;
        String str7 = str3;
        String str8 = str4;
        return dasCancelPartyUIModel.copy(str, z, str2, mAAssetType, str7, str8, str6, dasGuestAccountType2, z3, admissionType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final DasGuestModel.AdmissionType getAdmissionType() {
        return this.admissionType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPlanId() {
        return this.planId;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MAAssetType getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDisplayedName() {
        return this.displayedName;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DasGuestAccountType getAccountType() {
        return this.accountType;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getIsDasPrimary() {
        return this.isDasPrimary;
    }

    @NotNull
    public final DasCancelPartyUIModel copy(@NotNull String id, boolean isSelected, @NotNull String planId, @NotNull MAAssetType avatar, @NotNull String displayedName, @Nullable String firstName, @Nullable String lastName, @NotNull DasGuestAccountType accountType, boolean isDasPrimary, @Nullable DasGuestModel.AdmissionType admissionType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(planId, "planId");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(displayedName, "displayedName");
        Intrinsics.checkNotNullParameter(accountType, "accountType");
        return new DasCancelPartyUIModel(id, isSelected, planId, avatar, displayedName, firstName, lastName, accountType, isDasPrimary, admissionType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasCancelPartyUIModel)) {
            return false;
        }
        DasCancelPartyUIModel dasCancelPartyUIModel = (DasCancelPartyUIModel) other;
        return Intrinsics.areEqual(this.id, dasCancelPartyUIModel.id) && this.isSelected == dasCancelPartyUIModel.isSelected && Intrinsics.areEqual(this.planId, dasCancelPartyUIModel.planId) && Intrinsics.areEqual(this.avatar, dasCancelPartyUIModel.avatar) && Intrinsics.areEqual(this.displayedName, dasCancelPartyUIModel.displayedName) && Intrinsics.areEqual(this.firstName, dasCancelPartyUIModel.firstName) && Intrinsics.areEqual(this.lastName, dasCancelPartyUIModel.lastName) && this.accountType == dasCancelPartyUIModel.accountType && this.isDasPrimary == dasCancelPartyUIModel.isDasPrimary && this.admissionType == dasCancelPartyUIModel.admissionType;
    }

    @NotNull
    public final DasGuestAccountType getAccountType() {
        return this.accountType;
    }

    @Nullable
    public final DasGuestModel.AdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @NotNull
    public final MAAssetType getAvatar() {
        return this.avatar;
    }

    @NotNull
    public final String getDisplayedName() {
        return this.displayedName;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    @NotNull
    public String getId() {
        return this.id;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    @NotNull
    public final String getPlanId() {
        return this.planId;
    }

    @NotNull
    public String getText() {
        return this.text;
    }

    @NotNull
    public String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + Boolean.hashCode(this.isSelected)) * 31) + this.planId.hashCode()) * 31) + this.avatar.hashCode()) * 31) + this.displayedName.hashCode()) * 31;
        String str = this.firstName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastName;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.accountType.hashCode()) * 31) + Boolean.hashCode(this.isDasPrimary)) * 31;
        DasGuestModel.AdmissionType admissionType = this.admissionType;
        return iHashCode3 + (admissionType != null ? admissionType.hashCode() : 0);
    }

    public final boolean isDasPrimary() {
        return this.isDasPrimary;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        return "DasCancelPartyUIModel(id=" + this.id + ", isSelected=" + this.isSelected + ", planId=" + this.planId + ", avatar=" + this.avatar + ", displayedName=" + this.displayedName + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", accountType=" + this.accountType + ", isDasPrimary=" + this.isDasPrimary + ", admissionType=" + this.admissionType + ")";
    }
}
