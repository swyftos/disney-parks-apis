package com.disney.wdpro.ma.das.ui.booking.party_selection.model;

import com.disney.wdpro.ma.das.domain.model.DasGuestModel;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.choose_party.accessibility.model.MAAccessibilityGuest;
import com.disney.wdpro.ma.support.choose_party.sorting.MASortableGuest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\tHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003JQ\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0004HÖ\u0001R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0014\u0010\u001a\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006*"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/booking/party_selection/model/DasPartySelectUiModel;", "Lcom/disney/wdpro/ma/support/choose_party/sorting/MASortableGuest;", "Lcom/disney/wdpro/ma/support/choose_party/accessibility/model/MAAccessibilityGuest;", "id", _UrlKt.FRAGMENT_ENCODE_SET, "avatar", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "displayedName", "isSelected", _UrlKt.FRAGMENT_ENCODE_SET, "isDasPrimary", "isAccountHolder", "admissionType", "Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;ZZZLcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;)V", "getId", "()Ljava/lang/String;", "getAvatar", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "getDisplayedName", "()Z", "getAdmissionType", "()Lcom/disney/wdpro/ma/das/domain/model/DasGuestModel$AdmissionType;", "uniqueId", "getUniqueId", "text", "getText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", _UrlKt.FRAGMENT_ENCODE_SET, "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasPartySelectUiModel implements MASortableGuest, MAAccessibilityGuest {
    public static final int $stable = 8;

    @Nullable
    private final DasGuestModel.AdmissionType admissionType;

    @NotNull
    private final MAAssetType avatar;

    @NotNull
    private final String displayedName;

    @NotNull
    private final String id;
    private final boolean isAccountHolder;
    private final boolean isDasPrimary;
    private final boolean isSelected;

    @NotNull
    private final String text;

    @NotNull
    private final String uniqueId;

    public DasPartySelectUiModel(@NotNull String str, @NotNull MAAssetType mAAssetType, @NotNull String str2, boolean z, boolean z2, boolean z3, @Nullable DasGuestModel.AdmissionType admissionType) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(mAAssetType, "avatar");
        Intrinsics.checkNotNullParameter(str2, "displayedName");
        this.id = str;
        this.avatar = mAAssetType;
        this.displayedName = str2;
        this.isSelected = z;
        this.isDasPrimary = z2;
        this.isAccountHolder = z3;
        this.admissionType = admissionType;
        this.uniqueId = getId();
        this.text = str2;
    }

    public static /* synthetic */ DasPartySelectUiModel copy$default(DasPartySelectUiModel dasPartySelectUiModel, String str, MAAssetType mAAssetType, String str2, boolean z, boolean z2, boolean z3, DasGuestModel.AdmissionType admissionType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasPartySelectUiModel.id;
        }
        if ((i & 2) != 0) {
            mAAssetType = dasPartySelectUiModel.avatar;
        }
        if ((i & 4) != 0) {
            str2 = dasPartySelectUiModel.displayedName;
        }
        if ((i & 8) != 0) {
            z = dasPartySelectUiModel.isSelected;
        }
        if ((i & 16) != 0) {
            z2 = dasPartySelectUiModel.isDasPrimary;
        }
        if ((i & 32) != 0) {
            z3 = dasPartySelectUiModel.isAccountHolder;
        }
        if ((i & 64) != 0) {
            admissionType = dasPartySelectUiModel.admissionType;
        }
        boolean z4 = z3;
        DasGuestModel.AdmissionType admissionType2 = admissionType;
        boolean z5 = z2;
        String str3 = str2;
        return dasPartySelectUiModel.copy(str, mAAssetType, str3, z, z5, z4, admissionType2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MAAssetType getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDisplayedName() {
        return this.displayedName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsDasPrimary() {
        return this.isDasPrimary;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsAccountHolder() {
        return this.isAccountHolder;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DasGuestModel.AdmissionType getAdmissionType() {
        return this.admissionType;
    }

    @NotNull
    public final DasPartySelectUiModel copy(@NotNull String id, @NotNull MAAssetType avatar, @NotNull String displayedName, boolean isSelected, boolean isDasPrimary, boolean isAccountHolder, @Nullable DasGuestModel.AdmissionType admissionType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(avatar, "avatar");
        Intrinsics.checkNotNullParameter(displayedName, "displayedName");
        return new DasPartySelectUiModel(id, avatar, displayedName, isSelected, isDasPrimary, isAccountHolder, admissionType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasPartySelectUiModel)) {
            return false;
        }
        DasPartySelectUiModel dasPartySelectUiModel = (DasPartySelectUiModel) other;
        return Intrinsics.areEqual(this.id, dasPartySelectUiModel.id) && Intrinsics.areEqual(this.avatar, dasPartySelectUiModel.avatar) && Intrinsics.areEqual(this.displayedName, dasPartySelectUiModel.displayedName) && this.isSelected == dasPartySelectUiModel.isSelected && this.isDasPrimary == dasPartySelectUiModel.isDasPrimary && this.isAccountHolder == dasPartySelectUiModel.isAccountHolder && this.admissionType == dasPartySelectUiModel.admissionType;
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

    @NotNull
    public String getId() {
        return this.id;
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
        int iHashCode = ((((((((((this.id.hashCode() * 31) + this.avatar.hashCode()) * 31) + this.displayedName.hashCode()) * 31) + Boolean.hashCode(this.isSelected)) * 31) + Boolean.hashCode(this.isDasPrimary)) * 31) + Boolean.hashCode(this.isAccountHolder)) * 31;
        DasGuestModel.AdmissionType admissionType = this.admissionType;
        return iHashCode + (admissionType == null ? 0 : admissionType.hashCode());
    }

    public final boolean isAccountHolder() {
        return this.isAccountHolder;
    }

    public final boolean isDasPrimary() {
        return this.isDasPrimary;
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    @NotNull
    public String toString() {
        return "DasPartySelectUiModel(id=" + this.id + ", avatar=" + this.avatar + ", displayedName=" + this.displayedName + ", isSelected=" + this.isSelected + ", isDasPrimary=" + this.isDasPrimary + ", isAccountHolder=" + this.isAccountHolder + ", admissionType=" + this.admissionType + ")";
    }
}
