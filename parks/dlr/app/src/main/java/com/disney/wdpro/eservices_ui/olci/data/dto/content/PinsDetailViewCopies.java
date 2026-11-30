package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0012HÆ\u0003J±\u0001\u00104\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u000209HÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006;"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;", "", "title", "", "informationalText", "yourPinLabel", "pinPlaceholder", "confirmPinPlaceholder", "applyPinToAllLabel", "useForEveryOneWithoutPinLabel", "pinsManagedBy", "pinSetLabel", "resetPinLabel", "pinsMatchedLabel", "primaryButtonText", "alertModal", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsAlertModal;", "errors", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsErrors;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsAlertModal;Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsErrors;)V", "getTitle", "()Ljava/lang/String;", "getInformationalText", "getYourPinLabel", "getPinPlaceholder", "getConfirmPinPlaceholder", "getApplyPinToAllLabel", "getUseForEveryOneWithoutPinLabel", "getPinsManagedBy", "getPinSetLabel", "getResetPinLabel", "getPinsMatchedLabel", "getPrimaryButtonText", "getAlertModal", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsAlertModal;", "getErrors", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsErrors;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PinsDetailViewCopies {
    public static final int $stable = 0;

    @Nullable
    private final PinsAlertModal alertModal;

    @Nullable
    private final String applyPinToAllLabel;

    @Nullable
    private final String confirmPinPlaceholder;

    @Nullable
    private final PinsErrors errors;

    @Nullable
    private final String informationalText;

    @Nullable
    private final String pinPlaceholder;

    @Nullable
    private final String pinSetLabel;

    @Nullable
    private final String pinsManagedBy;

    @Nullable
    private final String pinsMatchedLabel;

    @Nullable
    private final String primaryButtonText;

    @Nullable
    private final String resetPinLabel;

    @Nullable
    private final String title;

    @Nullable
    private final String useForEveryOneWithoutPinLabel;

    @Nullable
    private final String yourPinLabel;

    public PinsDetailViewCopies(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable PinsAlertModal pinsAlertModal, @Nullable PinsErrors pinsErrors) {
        this.title = str;
        this.informationalText = str2;
        this.yourPinLabel = str3;
        this.pinPlaceholder = str4;
        this.confirmPinPlaceholder = str5;
        this.applyPinToAllLabel = str6;
        this.useForEveryOneWithoutPinLabel = str7;
        this.pinsManagedBy = str8;
        this.pinSetLabel = str9;
        this.resetPinLabel = str10;
        this.pinsMatchedLabel = str11;
        this.primaryButtonText = str12;
        this.alertModal = pinsAlertModal;
        this.errors = pinsErrors;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getResetPinLabel() {
        return this.resetPinLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getPinsMatchedLabel() {
        return this.pinsMatchedLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final PinsAlertModal getAlertModal() {
        return this.alertModal;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final PinsErrors getErrors() {
        return this.errors;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInformationalText() {
        return this.informationalText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getYourPinLabel() {
        return this.yourPinLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPinPlaceholder() {
        return this.pinPlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getConfirmPinPlaceholder() {
        return this.confirmPinPlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getApplyPinToAllLabel() {
        return this.applyPinToAllLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getUseForEveryOneWithoutPinLabel() {
        return this.useForEveryOneWithoutPinLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPinsManagedBy() {
        return this.pinsManagedBy;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPinSetLabel() {
        return this.pinSetLabel;
    }

    @NotNull
    public final PinsDetailViewCopies copy(@Nullable String title, @Nullable String informationalText, @Nullable String yourPinLabel, @Nullable String pinPlaceholder, @Nullable String confirmPinPlaceholder, @Nullable String applyPinToAllLabel, @Nullable String useForEveryOneWithoutPinLabel, @Nullable String pinsManagedBy, @Nullable String pinSetLabel, @Nullable String resetPinLabel, @Nullable String pinsMatchedLabel, @Nullable String primaryButtonText, @Nullable PinsAlertModal alertModal, @Nullable PinsErrors errors) {
        return new PinsDetailViewCopies(title, informationalText, yourPinLabel, pinPlaceholder, confirmPinPlaceholder, applyPinToAllLabel, useForEveryOneWithoutPinLabel, pinsManagedBy, pinSetLabel, resetPinLabel, pinsMatchedLabel, primaryButtonText, alertModal, errors);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinsDetailViewCopies)) {
            return false;
        }
        PinsDetailViewCopies pinsDetailViewCopies = (PinsDetailViewCopies) other;
        return Intrinsics.areEqual(this.title, pinsDetailViewCopies.title) && Intrinsics.areEqual(this.informationalText, pinsDetailViewCopies.informationalText) && Intrinsics.areEqual(this.yourPinLabel, pinsDetailViewCopies.yourPinLabel) && Intrinsics.areEqual(this.pinPlaceholder, pinsDetailViewCopies.pinPlaceholder) && Intrinsics.areEqual(this.confirmPinPlaceholder, pinsDetailViewCopies.confirmPinPlaceholder) && Intrinsics.areEqual(this.applyPinToAllLabel, pinsDetailViewCopies.applyPinToAllLabel) && Intrinsics.areEqual(this.useForEveryOneWithoutPinLabel, pinsDetailViewCopies.useForEveryOneWithoutPinLabel) && Intrinsics.areEqual(this.pinsManagedBy, pinsDetailViewCopies.pinsManagedBy) && Intrinsics.areEqual(this.pinSetLabel, pinsDetailViewCopies.pinSetLabel) && Intrinsics.areEqual(this.resetPinLabel, pinsDetailViewCopies.resetPinLabel) && Intrinsics.areEqual(this.pinsMatchedLabel, pinsDetailViewCopies.pinsMatchedLabel) && Intrinsics.areEqual(this.primaryButtonText, pinsDetailViewCopies.primaryButtonText) && Intrinsics.areEqual(this.alertModal, pinsDetailViewCopies.alertModal) && Intrinsics.areEqual(this.errors, pinsDetailViewCopies.errors);
    }

    @Nullable
    public final PinsAlertModal getAlertModal() {
        return this.alertModal;
    }

    @Nullable
    public final String getApplyPinToAllLabel() {
        return this.applyPinToAllLabel;
    }

    @Nullable
    public final String getConfirmPinPlaceholder() {
        return this.confirmPinPlaceholder;
    }

    @Nullable
    public final PinsErrors getErrors() {
        return this.errors;
    }

    @Nullable
    public final String getInformationalText() {
        return this.informationalText;
    }

    @Nullable
    public final String getPinPlaceholder() {
        return this.pinPlaceholder;
    }

    @Nullable
    public final String getPinSetLabel() {
        return this.pinSetLabel;
    }

    @Nullable
    public final String getPinsManagedBy() {
        return this.pinsManagedBy;
    }

    @Nullable
    public final String getPinsMatchedLabel() {
        return this.pinsMatchedLabel;
    }

    @Nullable
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    public final String getResetPinLabel() {
        return this.resetPinLabel;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getUseForEveryOneWithoutPinLabel() {
        return this.useForEveryOneWithoutPinLabel;
    }

    @Nullable
    public final String getYourPinLabel() {
        return this.yourPinLabel;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.informationalText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.yourPinLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.pinPlaceholder;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.confirmPinPlaceholder;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.applyPinToAllLabel;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.useForEveryOneWithoutPinLabel;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.pinsManagedBy;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.pinSetLabel;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.resetPinLabel;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.pinsMatchedLabel;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.primaryButtonText;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        PinsAlertModal pinsAlertModal = this.alertModal;
        int iHashCode13 = (iHashCode12 + (pinsAlertModal == null ? 0 : pinsAlertModal.hashCode())) * 31;
        PinsErrors pinsErrors = this.errors;
        return iHashCode13 + (pinsErrors != null ? pinsErrors.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PinsDetailViewCopies(title=" + this.title + ", informationalText=" + this.informationalText + ", yourPinLabel=" + this.yourPinLabel + ", pinPlaceholder=" + this.pinPlaceholder + ", confirmPinPlaceholder=" + this.confirmPinPlaceholder + ", applyPinToAllLabel=" + this.applyPinToAllLabel + ", useForEveryOneWithoutPinLabel=" + this.useForEveryOneWithoutPinLabel + ", pinsManagedBy=" + this.pinsManagedBy + ", pinSetLabel=" + this.pinSetLabel + ", resetPinLabel=" + this.resetPinLabel + ", pinsMatchedLabel=" + this.pinsMatchedLabel + ", primaryButtonText=" + this.primaryButtonText + ", alertModal=" + this.alertModal + ", errors=" + this.errors + ")";
    }
}
