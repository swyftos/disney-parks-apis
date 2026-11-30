package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¥\u0001\u0010-\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u000202HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00064"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PetPolicyDetailView;", "", "title", "", "informationalText", "numberOfDogsLabel", "dogsPlaceholder", "numberOfDogsInfoText", "petFeeTitle", "petFeeDescription", "petAgreementTitle", "petAgreementDescription", "petAgreementLinkText", "minPetCount", "maxPetCount", "primaryButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getInformationalText", "getNumberOfDogsLabel", "getDogsPlaceholder", "getNumberOfDogsInfoText", "getPetFeeTitle", "getPetFeeDescription", "getPetAgreementTitle", "getPetAgreementDescription", "getPetAgreementLinkText", "getMinPetCount", "getMaxPetCount", "getPrimaryButtonText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PetPolicyDetailView {
    public static final int $stable = 0;

    @Nullable
    private final String dogsPlaceholder;

    @Nullable
    private final String informationalText;

    @Nullable
    private final String maxPetCount;

    @Nullable
    private final String minPetCount;

    @Nullable
    private final String numberOfDogsInfoText;

    @Nullable
    private final String numberOfDogsLabel;

    @Nullable
    private final String petAgreementDescription;

    @Nullable
    private final String petAgreementLinkText;

    @Nullable
    private final String petAgreementTitle;

    @Nullable
    private final String petFeeDescription;

    @Nullable
    private final String petFeeTitle;

    @Nullable
    private final String primaryButtonText;

    @Nullable
    private final String title;

    public PetPolicyDetailView(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13) {
        this.title = str;
        this.informationalText = str2;
        this.numberOfDogsLabel = str3;
        this.dogsPlaceholder = str4;
        this.numberOfDogsInfoText = str5;
        this.petFeeTitle = str6;
        this.petFeeDescription = str7;
        this.petAgreementTitle = str8;
        this.petAgreementDescription = str9;
        this.petAgreementLinkText = str10;
        this.minPetCount = str11;
        this.maxPetCount = str12;
        this.primaryButtonText = str13;
    }

    public static /* synthetic */ PetPolicyDetailView copy$default(PetPolicyDetailView petPolicyDetailView, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, int i, Object obj) {
        if ((i & 1) != 0) {
            str = petPolicyDetailView.title;
        }
        return petPolicyDetailView.copy(str, (i & 2) != 0 ? petPolicyDetailView.informationalText : str2, (i & 4) != 0 ? petPolicyDetailView.numberOfDogsLabel : str3, (i & 8) != 0 ? petPolicyDetailView.dogsPlaceholder : str4, (i & 16) != 0 ? petPolicyDetailView.numberOfDogsInfoText : str5, (i & 32) != 0 ? petPolicyDetailView.petFeeTitle : str6, (i & 64) != 0 ? petPolicyDetailView.petFeeDescription : str7, (i & Gestures.TYPE_LONG_PRESS) != 0 ? petPolicyDetailView.petAgreementTitle : str8, (i & 256) != 0 ? petPolicyDetailView.petAgreementDescription : str9, (i & 512) != 0 ? petPolicyDetailView.petAgreementLinkText : str10, (i & 1024) != 0 ? petPolicyDetailView.minPetCount : str11, (i & 2048) != 0 ? petPolicyDetailView.maxPetCount : str12, (i & 4096) != 0 ? petPolicyDetailView.primaryButtonText : str13);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPetAgreementLinkText() {
        return this.petAgreementLinkText;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getMinPetCount() {
        return this.minPetCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getMaxPetCount() {
        return this.maxPetCount;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getInformationalText() {
        return this.informationalText;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNumberOfDogsLabel() {
        return this.numberOfDogsLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDogsPlaceholder() {
        return this.dogsPlaceholder;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNumberOfDogsInfoText() {
        return this.numberOfDogsInfoText;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPetFeeTitle() {
        return this.petFeeTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPetFeeDescription() {
        return this.petFeeDescription;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getPetAgreementTitle() {
        return this.petAgreementTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPetAgreementDescription() {
        return this.petAgreementDescription;
    }

    @NotNull
    public final PetPolicyDetailView copy(@Nullable String title, @Nullable String informationalText, @Nullable String numberOfDogsLabel, @Nullable String dogsPlaceholder, @Nullable String numberOfDogsInfoText, @Nullable String petFeeTitle, @Nullable String petFeeDescription, @Nullable String petAgreementTitle, @Nullable String petAgreementDescription, @Nullable String petAgreementLinkText, @Nullable String minPetCount, @Nullable String maxPetCount, @Nullable String primaryButtonText) {
        return new PetPolicyDetailView(title, informationalText, numberOfDogsLabel, dogsPlaceholder, numberOfDogsInfoText, petFeeTitle, petFeeDescription, petAgreementTitle, petAgreementDescription, petAgreementLinkText, minPetCount, maxPetCount, primaryButtonText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PetPolicyDetailView)) {
            return false;
        }
        PetPolicyDetailView petPolicyDetailView = (PetPolicyDetailView) other;
        return Intrinsics.areEqual(this.title, petPolicyDetailView.title) && Intrinsics.areEqual(this.informationalText, petPolicyDetailView.informationalText) && Intrinsics.areEqual(this.numberOfDogsLabel, petPolicyDetailView.numberOfDogsLabel) && Intrinsics.areEqual(this.dogsPlaceholder, petPolicyDetailView.dogsPlaceholder) && Intrinsics.areEqual(this.numberOfDogsInfoText, petPolicyDetailView.numberOfDogsInfoText) && Intrinsics.areEqual(this.petFeeTitle, petPolicyDetailView.petFeeTitle) && Intrinsics.areEqual(this.petFeeDescription, petPolicyDetailView.petFeeDescription) && Intrinsics.areEqual(this.petAgreementTitle, petPolicyDetailView.petAgreementTitle) && Intrinsics.areEqual(this.petAgreementDescription, petPolicyDetailView.petAgreementDescription) && Intrinsics.areEqual(this.petAgreementLinkText, petPolicyDetailView.petAgreementLinkText) && Intrinsics.areEqual(this.minPetCount, petPolicyDetailView.minPetCount) && Intrinsics.areEqual(this.maxPetCount, petPolicyDetailView.maxPetCount) && Intrinsics.areEqual(this.primaryButtonText, petPolicyDetailView.primaryButtonText);
    }

    @Nullable
    public final String getDogsPlaceholder() {
        return this.dogsPlaceholder;
    }

    @Nullable
    public final String getInformationalText() {
        return this.informationalText;
    }

    @Nullable
    public final String getMaxPetCount() {
        return this.maxPetCount;
    }

    @Nullable
    public final String getMinPetCount() {
        return this.minPetCount;
    }

    @Nullable
    public final String getNumberOfDogsInfoText() {
        return this.numberOfDogsInfoText;
    }

    @Nullable
    public final String getNumberOfDogsLabel() {
        return this.numberOfDogsLabel;
    }

    @Nullable
    public final String getPetAgreementDescription() {
        return this.petAgreementDescription;
    }

    @Nullable
    public final String getPetAgreementLinkText() {
        return this.petAgreementLinkText;
    }

    @Nullable
    public final String getPetAgreementTitle() {
        return this.petAgreementTitle;
    }

    @Nullable
    public final String getPetFeeDescription() {
        return this.petFeeDescription;
    }

    @Nullable
    public final String getPetFeeTitle() {
        return this.petFeeTitle;
    }

    @Nullable
    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.informationalText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.numberOfDogsLabel;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dogsPlaceholder;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.numberOfDogsInfoText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.petFeeTitle;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.petFeeDescription;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.petAgreementTitle;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.petAgreementDescription;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.petAgreementLinkText;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.minPetCount;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.maxPetCount;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.primaryButtonText;
        return iHashCode12 + (str13 != null ? str13.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PetPolicyDetailView(title=" + this.title + ", informationalText=" + this.informationalText + ", numberOfDogsLabel=" + this.numberOfDogsLabel + ", dogsPlaceholder=" + this.dogsPlaceholder + ", numberOfDogsInfoText=" + this.numberOfDogsInfoText + ", petFeeTitle=" + this.petFeeTitle + ", petFeeDescription=" + this.petFeeDescription + ", petAgreementTitle=" + this.petAgreementTitle + ", petAgreementDescription=" + this.petAgreementDescription + ", petAgreementLinkText=" + this.petAgreementLinkText + ", minPetCount=" + this.minPetCount + ", maxPetCount=" + this.maxPetCount + ", primaryButtonText=" + this.primaryButtonText + ")";
    }
}
