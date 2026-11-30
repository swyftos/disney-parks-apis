package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\tHÆ\u0003J\t\u0010*\u001a\u00020\tHÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u009d\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00106\u001a\u000207HÖ\u0001J\t\u00108\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\n\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0014\u0010\f\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0014\u0010\r\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0016\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u00069"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/Section;", "", "title", "", "titleAccessibility", ResortConfigurationModel.MB_DESC_KEY, "additionalInformationText", "petCount", "minPetCount", "", "maxPetCount", "accept", "done", "linkText", "linkTextAccessibility", "reservationFeeTitle", "reservationFeeDescription", "petPolicyAgreementTitle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getAdditionalInformationText", "getPetCount", "getMinPetCount", "()D", "getMaxPetCount", "getAccept", "getDone", "getLinkText", "getLinkTextAccessibility", "getReservationFeeTitle", "getReservationFeeDescription", "getPetPolicyAgreementTitle", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class Section {
    public static final int $stable = 0;

    @NotNull
    private final String accept;

    @NotNull
    private final String additionalInformationText;

    @NotNull
    private final String description;

    @NotNull
    private final String done;

    @NotNull
    private final String linkText;

    @Nullable
    private final String linkTextAccessibility;
    private final double maxPetCount;
    private final double minPetCount;

    @NotNull
    private final String petCount;

    @Nullable
    private final String petPolicyAgreementTitle;

    @Nullable
    private final String reservationFeeDescription;

    @Nullable
    private final String reservationFeeTitle;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    public Section() {
        this(null, null, null, null, null, 0.0d, 0.0d, null, null, null, null, null, null, null, 16383, null);
    }

    public static /* synthetic */ Section copy$default(Section section, String str, String str2, String str3, String str4, String str5, double d, double d2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        if (obj == null) {
            return section.copy((i & 1) != 0 ? section.getTitle() : str, (i & 2) != 0 ? section.getTitleAccessibility() : str2, (i & 4) != 0 ? section.getDescription() : str3, (i & 8) != 0 ? section.getAdditionalInformationText() : str4, (i & 16) != 0 ? section.getPetCount() : str5, (i & 32) != 0 ? section.getMinPetCount() : d, (i & 64) != 0 ? section.getMaxPetCount() : d2, (i & Gestures.TYPE_LONG_PRESS) != 0 ? section.getAccept() : str6, (i & 256) != 0 ? section.getDone() : str7, (i & 512) != 0 ? section.getLinkText() : str8, (i & 1024) != 0 ? section.getLinkTextAccessibility() : str9, (i & 2048) != 0 ? section.getReservationFeeTitle() : str10, (i & 4096) != 0 ? section.getReservationFeeDescription() : str11, (i & 8192) != 0 ? section.getPetPolicyAgreementTitle() : str12);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
    }

    @NotNull
    public final String component1() {
        return getTitle();
    }

    @NotNull
    public final String component10() {
        return getLinkText();
    }

    @Nullable
    public final String component11() {
        return getLinkTextAccessibility();
    }

    @Nullable
    public final String component12() {
        return getReservationFeeTitle();
    }

    @Nullable
    public final String component13() {
        return getReservationFeeDescription();
    }

    @Nullable
    public final String component14() {
        return getPetPolicyAgreementTitle();
    }

    @NotNull
    public final String component2() {
        return getTitleAccessibility();
    }

    @NotNull
    public final String component3() {
        return getDescription();
    }

    @NotNull
    public final String component4() {
        return getAdditionalInformationText();
    }

    @NotNull
    public final String component5() {
        return getPetCount();
    }

    public final double component6() {
        return getMinPetCount();
    }

    public final double component7() {
        return getMaxPetCount();
    }

    @NotNull
    public final String component8() {
        return getAccept();
    }

    @NotNull
    public final String component9() {
        return getDone();
    }

    @NotNull
    public final Section copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String description, @NotNull String additionalInformationText, @NotNull String petCount, double minPetCount, double maxPetCount, @NotNull String accept, @NotNull String done, @NotNull String linkText, @Nullable String linkTextAccessibility, @Nullable String reservationFeeTitle, @Nullable String reservationFeeDescription, @Nullable String petPolicyAgreementTitle) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(additionalInformationText, "additionalInformationText");
        Intrinsics.checkNotNullParameter(petCount, "petCount");
        Intrinsics.checkNotNullParameter(accept, "accept");
        Intrinsics.checkNotNullParameter(done, "done");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        return new Section(title, titleAccessibility, description, additionalInformationText, petCount, minPetCount, maxPetCount, accept, done, linkText, linkTextAccessibility, reservationFeeTitle, reservationFeeDescription, petPolicyAgreementTitle);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Section)) {
            return false;
        }
        Section section = (Section) other;
        return Intrinsics.areEqual(getTitle(), section.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), section.getTitleAccessibility()) && Intrinsics.areEqual(getDescription(), section.getDescription()) && Intrinsics.areEqual(getAdditionalInformationText(), section.getAdditionalInformationText()) && Intrinsics.areEqual(getPetCount(), section.getPetCount()) && Double.compare(getMinPetCount(), section.getMinPetCount()) == 0 && Double.compare(getMaxPetCount(), section.getMaxPetCount()) == 0 && Intrinsics.areEqual(getAccept(), section.getAccept()) && Intrinsics.areEqual(getDone(), section.getDone()) && Intrinsics.areEqual(getLinkText(), section.getLinkText()) && Intrinsics.areEqual(getLinkTextAccessibility(), section.getLinkTextAccessibility()) && Intrinsics.areEqual(getReservationFeeTitle(), section.getReservationFeeTitle()) && Intrinsics.areEqual(getReservationFeeDescription(), section.getReservationFeeDescription()) && Intrinsics.areEqual(getPetPolicyAgreementTitle(), section.getPetPolicyAgreementTitle());
    }

    @NotNull
    public String getAccept() {
        return this.accept;
    }

    @NotNull
    public String getAdditionalInformationText() {
        return this.additionalInformationText;
    }

    @NotNull
    public String getDescription() {
        return this.description;
    }

    @NotNull
    public String getDone() {
        return this.done;
    }

    @NotNull
    public String getLinkText() {
        return this.linkText;
    }

    @Nullable
    public String getLinkTextAccessibility() {
        return this.linkTextAccessibility;
    }

    public double getMaxPetCount() {
        return this.maxPetCount;
    }

    public double getMinPetCount() {
        return this.minPetCount;
    }

    @NotNull
    public String getPetCount() {
        return this.petCount;
    }

    @Nullable
    public String getPetPolicyAgreementTitle() {
        return this.petPolicyAgreementTitle;
    }

    @Nullable
    public String getReservationFeeDescription() {
        return this.reservationFeeDescription;
    }

    @Nullable
    public String getReservationFeeTitle() {
        return this.reservationFeeTitle;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getDescription().hashCode()) * 31) + getAdditionalInformationText().hashCode()) * 31) + getPetCount().hashCode()) * 31) + Double.hashCode(getMinPetCount())) * 31) + Double.hashCode(getMaxPetCount())) * 31) + getAccept().hashCode()) * 31) + getDone().hashCode()) * 31) + getLinkText().hashCode()) * 31) + (getLinkTextAccessibility() == null ? 0 : getLinkTextAccessibility().hashCode())) * 31) + (getReservationFeeTitle() == null ? 0 : getReservationFeeTitle().hashCode())) * 31) + (getReservationFeeDescription() == null ? 0 : getReservationFeeDescription().hashCode())) * 31) + (getPetPolicyAgreementTitle() != null ? getPetPolicyAgreementTitle().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Section(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", description=" + getDescription() + ", additionalInformationText=" + getAdditionalInformationText() + ", petCount=" + getPetCount() + ", minPetCount=" + getMinPetCount() + ", maxPetCount=" + getMaxPetCount() + ", accept=" + getAccept() + ", done=" + getDone() + ", linkText=" + getLinkText() + ", linkTextAccessibility=" + getLinkTextAccessibility() + ", reservationFeeTitle=" + getReservationFeeTitle() + ", reservationFeeDescription=" + getReservationFeeDescription() + ", petPolicyAgreementTitle=" + getPetPolicyAgreementTitle() + ")";
    }

    public Section(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, double d, double d2, @NotNull String str6, @NotNull String str7, @NotNull String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(str4, "additionalInformationText");
        Intrinsics.checkNotNullParameter(str5, "petCount");
        Intrinsics.checkNotNullParameter(str6, "accept");
        Intrinsics.checkNotNullParameter(str7, "done");
        Intrinsics.checkNotNullParameter(str8, "linkText");
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.additionalInformationText = str4;
        this.petCount = str5;
        this.minPetCount = d;
        this.maxPetCount = d2;
        this.accept = str6;
        this.done = str7;
        this.linkText = str8;
        this.linkTextAccessibility = str9;
        this.reservationFeeTitle = str10;
        this.reservationFeeDescription = str11;
        this.petPolicyAgreementTitle = str12;
    }

    public /* synthetic */ Section(String str, String str2, String str3, String str4, String str5, double d, double d2, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? 0.0d : d, (i & 64) != 0 ? 2.0d : d2, (i & Gestures.TYPE_LONG_PRESS) != 0 ? "" : str6, (i & 256) != 0 ? "" : str7, (i & 512) == 0 ? str8 : "", (i & 1024) != 0 ? null : str9, (i & 2048) != 0 ? null : str10, (i & 4096) != 0 ? null : str11, (i & 8192) != 0 ? null : str12);
    }
}
