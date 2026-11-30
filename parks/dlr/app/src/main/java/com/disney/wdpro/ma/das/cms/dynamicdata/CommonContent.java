package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.google.android.gms.vision.barcode.Barcode;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001:B\u009b\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\b\u0010#\u001a\u00020$H\u0016J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J±\u0001\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0003J\t\u00107\u001a\u000208HÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "requiredGuestTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "currentUserSuffix", "dlrAdmissionTypes", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent$AdmissionType;", "norgiExpandedAccessibility", "norgiCollapsedAccessibility", "itemPositionInList", "operationalDateToday", "idEnding", "nextShowtimeLabel", "showtimesLabel", "checkbox", "checkboxChecked", "checkboxUnchecked", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRequiredGuestTitle", "()Ljava/lang/String;", "getCurrentUserSuffix", "getDlrAdmissionTypes", "()Ljava/util/Map;", "getNorgiExpandedAccessibility", "getNorgiCollapsedAccessibility", "getItemPositionInList", "getOperationalDateToday", "getIdEnding", "getNextShowtimeLabel", "getShowtimesLabel", "getCheckbox", "getCheckboxChecked", "getCheckboxUnchecked", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "AdmissionType", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CommonContent implements MagicAccessDocumentValidation {

    @Nullable
    private final String checkbox;

    @Nullable
    private final String checkboxChecked;

    @Nullable
    private final String checkboxUnchecked;

    @Nullable
    private final String currentUserSuffix;

    @SerializedName(alternate = {"hkdlAdmissionTypes"}, value = "dlrAdmissionTypes")
    @Nullable
    private final Map<String, AdmissionType> dlrAdmissionTypes;

    @Nullable
    private final String idEnding;

    @Nullable
    private final String itemPositionInList;

    @Nullable
    private final String nextShowtimeLabel;

    @Nullable
    private final String norgiCollapsedAccessibility;

    @Nullable
    private final String norgiExpandedAccessibility;

    @Nullable
    private final String operationalDateToday;

    @Nullable
    private final String requiredGuestTitle;

    @Nullable
    private final String showtimesLabel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/CommonContent$AdmissionType;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "assetId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getMessage", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class AdmissionType {

        @Nullable
        private final String assetId;

        @Nullable
        private final String message;

        public AdmissionType(@Nullable String str, @Nullable String str2) {
            this.assetId = str;
            this.message = str2;
        }

        public static /* synthetic */ AdmissionType copy$default(AdmissionType admissionType, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = admissionType.assetId;
            }
            if ((i & 2) != 0) {
                str2 = admissionType.message;
            }
            return admissionType.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @NotNull
        public final AdmissionType copy(@Nullable String assetId, @Nullable String message) {
            return new AdmissionType(assetId, message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdmissionType)) {
                return false;
            }
            AdmissionType admissionType = (AdmissionType) other;
            return Intrinsics.areEqual(this.assetId, admissionType.assetId) && Intrinsics.areEqual(this.message, admissionType.message);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.message;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AdmissionType(assetId=" + this.assetId + ", message=" + this.message + ")";
        }
    }

    public CommonContent(@Nullable String str, @Nullable String str2, @Nullable Map<String, AdmissionType> map, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12) {
        this.requiredGuestTitle = str;
        this.currentUserSuffix = str2;
        this.dlrAdmissionTypes = map;
        this.norgiExpandedAccessibility = str3;
        this.norgiCollapsedAccessibility = str4;
        this.itemPositionInList = str5;
        this.operationalDateToday = str6;
        this.idEnding = str7;
        this.nextShowtimeLabel = str8;
        this.showtimesLabel = str9;
        this.checkbox = str10;
        this.checkboxChecked = str11;
        this.checkboxUnchecked = str12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommonContent copy$default(CommonContent commonContent, String str, String str2, Map map, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, Object obj) {
        if ((i & 1) != 0) {
            str = commonContent.requiredGuestTitle;
        }
        return commonContent.copy(str, (i & 2) != 0 ? commonContent.currentUserSuffix : str2, (i & 4) != 0 ? commonContent.dlrAdmissionTypes : map, (i & 8) != 0 ? commonContent.norgiExpandedAccessibility : str3, (i & 16) != 0 ? commonContent.norgiCollapsedAccessibility : str4, (i & 32) != 0 ? commonContent.itemPositionInList : str5, (i & 64) != 0 ? commonContent.operationalDateToday : str6, (i & Barcode.ITF) != 0 ? commonContent.idEnding : str7, (i & Barcode.QR_CODE) != 0 ? commonContent.nextShowtimeLabel : str8, (i & Barcode.UPC_A) != 0 ? commonContent.showtimesLabel : str9, (i & Barcode.UPC_E) != 0 ? commonContent.checkbox : str10, (i & Barcode.PDF417) != 0 ? commonContent.checkboxChecked : str11, (i & Barcode.AZTEC) != 0 ? commonContent.checkboxUnchecked : str12);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequiredGuestTitle() {
        return this.requiredGuestTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getShowtimesLabel() {
        return this.showtimesLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCheckbox() {
        return this.checkbox;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getCheckboxChecked() {
        return this.checkboxChecked;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCheckboxUnchecked() {
        return this.checkboxUnchecked;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @Nullable
    public final Map<String, AdmissionType> component3() {
        return this.dlrAdmissionTypes;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNorgiExpandedAccessibility() {
        return this.norgiExpandedAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getNorgiCollapsedAccessibility() {
        return this.norgiCollapsedAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getItemPositionInList() {
        return this.itemPositionInList;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getIdEnding() {
        return this.idEnding;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getNextShowtimeLabel() {
        return this.nextShowtimeLabel;
    }

    @NotNull
    public final CommonContent copy(@Nullable String requiredGuestTitle, @Nullable String currentUserSuffix, @Nullable Map<String, AdmissionType> dlrAdmissionTypes, @Nullable String norgiExpandedAccessibility, @Nullable String norgiCollapsedAccessibility, @Nullable String itemPositionInList, @Nullable String operationalDateToday, @Nullable String idEnding, @Nullable String nextShowtimeLabel, @Nullable String showtimesLabel, @Nullable String checkbox, @Nullable String checkboxChecked, @Nullable String checkboxUnchecked) {
        return new CommonContent(requiredGuestTitle, currentUserSuffix, dlrAdmissionTypes, norgiExpandedAccessibility, norgiCollapsedAccessibility, itemPositionInList, operationalDateToday, idEnding, nextShowtimeLabel, showtimesLabel, checkbox, checkboxChecked, checkboxUnchecked);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommonContent)) {
            return false;
        }
        CommonContent commonContent = (CommonContent) other;
        return Intrinsics.areEqual(this.requiredGuestTitle, commonContent.requiredGuestTitle) && Intrinsics.areEqual(this.currentUserSuffix, commonContent.currentUserSuffix) && Intrinsics.areEqual(this.dlrAdmissionTypes, commonContent.dlrAdmissionTypes) && Intrinsics.areEqual(this.norgiExpandedAccessibility, commonContent.norgiExpandedAccessibility) && Intrinsics.areEqual(this.norgiCollapsedAccessibility, commonContent.norgiCollapsedAccessibility) && Intrinsics.areEqual(this.itemPositionInList, commonContent.itemPositionInList) && Intrinsics.areEqual(this.operationalDateToday, commonContent.operationalDateToday) && Intrinsics.areEqual(this.idEnding, commonContent.idEnding) && Intrinsics.areEqual(this.nextShowtimeLabel, commonContent.nextShowtimeLabel) && Intrinsics.areEqual(this.showtimesLabel, commonContent.showtimesLabel) && Intrinsics.areEqual(this.checkbox, commonContent.checkbox) && Intrinsics.areEqual(this.checkboxChecked, commonContent.checkboxChecked) && Intrinsics.areEqual(this.checkboxUnchecked, commonContent.checkboxUnchecked);
    }

    @Nullable
    public final String getCheckbox() {
        return this.checkbox;
    }

    @Nullable
    public final String getCheckboxChecked() {
        return this.checkboxChecked;
    }

    @Nullable
    public final String getCheckboxUnchecked() {
        return this.checkboxUnchecked;
    }

    @Nullable
    public final String getCurrentUserSuffix() {
        return this.currentUserSuffix;
    }

    @Nullable
    public final Map<String, AdmissionType> getDlrAdmissionTypes() {
        return this.dlrAdmissionTypes;
    }

    @Nullable
    public final String getIdEnding() {
        return this.idEnding;
    }

    @Nullable
    public final String getItemPositionInList() {
        return this.itemPositionInList;
    }

    @Nullable
    public final String getNextShowtimeLabel() {
        return this.nextShowtimeLabel;
    }

    @Nullable
    public final String getNorgiCollapsedAccessibility() {
        return this.norgiCollapsedAccessibility;
    }

    @Nullable
    public final String getNorgiExpandedAccessibility() {
        return this.norgiExpandedAccessibility;
    }

    @Nullable
    public final String getOperationalDateToday() {
        return this.operationalDateToday;
    }

    @Nullable
    public final String getRequiredGuestTitle() {
        return this.requiredGuestTitle;
    }

    @Nullable
    public final String getShowtimesLabel() {
        return this.showtimesLabel;
    }

    public int hashCode() {
        String str = this.requiredGuestTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.currentUserSuffix;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, AdmissionType> map = this.dlrAdmissionTypes;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str3 = this.norgiExpandedAccessibility;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.norgiCollapsedAccessibility;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.itemPositionInList;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.operationalDateToday;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.idEnding;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.nextShowtimeLabel;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.showtimesLabel;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.checkbox;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.checkboxChecked;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.checkboxUnchecked;
        return iHashCode12 + (str12 != null ? str12.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.requiredGuestTitle;
        return (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("requiredGuestTitle") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "CommonContent(requiredGuestTitle=" + this.requiredGuestTitle + ", currentUserSuffix=" + this.currentUserSuffix + ", dlrAdmissionTypes=" + this.dlrAdmissionTypes + ", norgiExpandedAccessibility=" + this.norgiExpandedAccessibility + ", norgiCollapsedAccessibility=" + this.norgiCollapsedAccessibility + ", itemPositionInList=" + this.itemPositionInList + ", operationalDateToday=" + this.operationalDateToday + ", idEnding=" + this.idEnding + ", nextShowtimeLabel=" + this.nextShowtimeLabel + ", showtimesLabel=" + this.showtimesLabel + ", checkbox=" + this.checkbox + ", checkboxChecked=" + this.checkboxChecked + ", checkboxUnchecked=" + this.checkboxUnchecked + ")";
    }

    public /* synthetic */ CommonContent(String str, String str2, Map map, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, map, str3, str4, str5, str6, str7, str8, str9, (i & Barcode.UPC_E) != 0 ? null : str10, (i & Barcode.PDF417) != 0 ? null : str11, (i & Barcode.AZTEC) != 0 ? null : str12);
    }
}
