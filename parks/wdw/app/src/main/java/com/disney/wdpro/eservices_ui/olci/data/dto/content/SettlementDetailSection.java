package com.disney.wdpro.eservices_ui.olci.data.dto.content;

import com.disney.wdpro.facility.model.ResortConfigurationModel;
import com.looksery.sdk.touch.Gestures;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003Jc\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0014\u0010\t\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\n\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f¨\u0006("}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/SettlementDetailSection;", "", "title", "", "titleAccessibility", ResortConfigurationModel.MB_DESC_KEY, "additionalInformation", "additionalInformationDetail", "additionalInformationDetailReview", "scanCardText", "addCardText", "updateCardText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getDescription", "getAdditionalInformation", "getAdditionalInformationDetail", "getAdditionalInformationDetailReview", "getScanCardText", "getAddCardText", "getUpdateCardText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SettlementDetailSection {
    public static final int $stable = 0;

    @NotNull
    private final String addCardText;

    @NotNull
    private final String additionalInformation;

    @NotNull
    private final String additionalInformationDetail;

    @NotNull
    private final String additionalInformationDetailReview;

    @NotNull
    private final String description;

    @NotNull
    private final String scanCardText;

    @NotNull
    private final String title;

    @NotNull
    private final String titleAccessibility;

    @NotNull
    private final String updateCardText;

    public SettlementDetailSection() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ SettlementDetailSection copy$default(SettlementDetailSection settlementDetailSection, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = settlementDetailSection.getTitle();
        }
        if ((i & 2) != 0) {
            str2 = settlementDetailSection.getTitleAccessibility();
        }
        if ((i & 4) != 0) {
            str3 = settlementDetailSection.getDescription();
        }
        if ((i & 8) != 0) {
            str4 = settlementDetailSection.getAdditionalInformation();
        }
        if ((i & 16) != 0) {
            str5 = settlementDetailSection.getAdditionalInformationDetail();
        }
        if ((i & 32) != 0) {
            str6 = settlementDetailSection.getAdditionalInformationDetailReview();
        }
        if ((i & 64) != 0) {
            str7 = settlementDetailSection.getScanCardText();
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            str8 = settlementDetailSection.getAddCardText();
        }
        if ((i & 256) != 0) {
            str9 = settlementDetailSection.getUpdateCardText();
        }
        String str10 = str8;
        String str11 = str9;
        String str12 = str6;
        String str13 = str7;
        String str14 = str5;
        String str15 = str3;
        return settlementDetailSection.copy(str, str2, str15, str4, str14, str12, str13, str10, str11);
    }

    @NotNull
    public final String component1() {
        return getTitle();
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
        return getAdditionalInformation();
    }

    @NotNull
    public final String component5() {
        return getAdditionalInformationDetail();
    }

    @NotNull
    public final String component6() {
        return getAdditionalInformationDetailReview();
    }

    @NotNull
    public final String component7() {
        return getScanCardText();
    }

    @NotNull
    public final String component8() {
        return getAddCardText();
    }

    @NotNull
    public final String component9() {
        return getUpdateCardText();
    }

    @NotNull
    public final SettlementDetailSection copy(@NotNull String title, @NotNull String titleAccessibility, @NotNull String description, @NotNull String additionalInformation, @NotNull String additionalInformationDetail, @NotNull String additionalInformationDetailReview, @NotNull String scanCardText, @NotNull String addCardText, @NotNull String updateCardText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        Intrinsics.checkNotNullParameter(description, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(additionalInformation, "additionalInformation");
        Intrinsics.checkNotNullParameter(additionalInformationDetail, "additionalInformationDetail");
        Intrinsics.checkNotNullParameter(additionalInformationDetailReview, "additionalInformationDetailReview");
        Intrinsics.checkNotNullParameter(scanCardText, "scanCardText");
        Intrinsics.checkNotNullParameter(addCardText, "addCardText");
        Intrinsics.checkNotNullParameter(updateCardText, "updateCardText");
        return new SettlementDetailSection(title, titleAccessibility, description, additionalInformation, additionalInformationDetail, additionalInformationDetailReview, scanCardText, addCardText, updateCardText);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SettlementDetailSection)) {
            return false;
        }
        SettlementDetailSection settlementDetailSection = (SettlementDetailSection) other;
        return Intrinsics.areEqual(getTitle(), settlementDetailSection.getTitle()) && Intrinsics.areEqual(getTitleAccessibility(), settlementDetailSection.getTitleAccessibility()) && Intrinsics.areEqual(getDescription(), settlementDetailSection.getDescription()) && Intrinsics.areEqual(getAdditionalInformation(), settlementDetailSection.getAdditionalInformation()) && Intrinsics.areEqual(getAdditionalInformationDetail(), settlementDetailSection.getAdditionalInformationDetail()) && Intrinsics.areEqual(getAdditionalInformationDetailReview(), settlementDetailSection.getAdditionalInformationDetailReview()) && Intrinsics.areEqual(getScanCardText(), settlementDetailSection.getScanCardText()) && Intrinsics.areEqual(getAddCardText(), settlementDetailSection.getAddCardText()) && Intrinsics.areEqual(getUpdateCardText(), settlementDetailSection.getUpdateCardText());
    }

    @NotNull
    public String getAddCardText() {
        return this.addCardText;
    }

    @NotNull
    public String getAdditionalInformation() {
        return this.additionalInformation;
    }

    @NotNull
    public String getAdditionalInformationDetail() {
        return this.additionalInformationDetail;
    }

    @NotNull
    public String getAdditionalInformationDetailReview() {
        return this.additionalInformationDetailReview;
    }

    @NotNull
    public String getDescription() {
        return this.description;
    }

    @NotNull
    public String getScanCardText() {
        return this.scanCardText;
    }

    @NotNull
    public String getTitle() {
        return this.title;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @NotNull
    public String getUpdateCardText() {
        return this.updateCardText;
    }

    public int hashCode() {
        return (((((((((((((((getTitle().hashCode() * 31) + getTitleAccessibility().hashCode()) * 31) + getDescription().hashCode()) * 31) + getAdditionalInformation().hashCode()) * 31) + getAdditionalInformationDetail().hashCode()) * 31) + getAdditionalInformationDetailReview().hashCode()) * 31) + getScanCardText().hashCode()) * 31) + getAddCardText().hashCode()) * 31) + getUpdateCardText().hashCode();
    }

    @NotNull
    public String toString() {
        return "SettlementDetailSection(title=" + getTitle() + ", titleAccessibility=" + getTitleAccessibility() + ", description=" + getDescription() + ", additionalInformation=" + getAdditionalInformation() + ", additionalInformationDetail=" + getAdditionalInformationDetail() + ", additionalInformationDetailReview=" + getAdditionalInformationDetailReview() + ", scanCardText=" + getScanCardText() + ", addCardText=" + getAddCardText() + ", updateCardText=" + getUpdateCardText() + ")";
    }

    public SettlementDetailSection(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @NotNull String str9) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        Intrinsics.checkNotNullParameter(str3, ResortConfigurationModel.MB_DESC_KEY);
        Intrinsics.checkNotNullParameter(str4, "additionalInformation");
        Intrinsics.checkNotNullParameter(str5, "additionalInformationDetail");
        Intrinsics.checkNotNullParameter(str6, "additionalInformationDetailReview");
        Intrinsics.checkNotNullParameter(str7, "scanCardText");
        Intrinsics.checkNotNullParameter(str8, "addCardText");
        Intrinsics.checkNotNullParameter(str9, "updateCardText");
        this.title = str;
        this.titleAccessibility = str2;
        this.description = str3;
        this.additionalInformation = str4;
        this.additionalInformationDetail = str5;
        this.additionalInformationDetailReview = str6;
        this.scanCardText = str7;
        this.addCardText = str8;
        this.updateCardText = str9;
    }

    public /* synthetic */ SettlementDetailSection(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? "" : str5, (i & 32) != 0 ? "" : str6, (i & 64) != 0 ? "" : str7, (i & Gestures.TYPE_LONG_PRESS) != 0 ? "" : str8, (i & 256) != 0 ? "" : str9);
    }
}
