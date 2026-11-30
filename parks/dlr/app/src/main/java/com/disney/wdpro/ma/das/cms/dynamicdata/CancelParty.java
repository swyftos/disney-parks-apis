package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001QB×\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\b\u00102\u001a\u000203H\u0016J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0018HÆ\u0003J\u0083\u0002\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u0018HÆ\u0001J\u0013\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010MHÖ\u0003J\t\u0010N\u001a\u00020OHÖ\u0001J\t\u0010P\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001cR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001cR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001cR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001cR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b0\u00101¨\u0006R"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "pageTitleAccessibility", "loaderText", "loaderTextAccessibility", "selectAllMessage", "selectAllMessageAccessibility", "selectedPartyTitle", "selectedPartyTitleAccessibility", "selectedPartyDisclaimerAsset", "selectedPartyDisclaimer", "selectedPartyDisclaimerAccessibility", "nonSelectedPartyTitle", "nonSelectedPartyTitleAccessibility", "selectGuestAccessibility", "disabledSelectGuestAccessibility", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "disabledSelectedGuestDisclaimerAccessibility", "continueCTA", "continueCTAAccessibility", "errorBanners", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty$ErrorBanners;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty$ErrorBanners;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getLoaderText", "getLoaderTextAccessibility", "getSelectAllMessage", "getSelectAllMessageAccessibility", "getSelectedPartyTitle", "getSelectedPartyTitleAccessibility", "getSelectedPartyDisclaimerAsset", "getSelectedPartyDisclaimer", "getSelectedPartyDisclaimerAccessibility", "getNonSelectedPartyTitle", "getNonSelectedPartyTitleAccessibility", "getSelectGuestAccessibility", "getDisabledSelectGuestAccessibility", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getDisabledSelectedGuestDisclaimerAccessibility", "getContinueCTA", "getContinueCTAAccessibility", "getErrorBanners", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty$ErrorBanners;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ErrorBanners", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CancelParty implements MagicAccessDocumentValidation {

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @Nullable
    private final String disabledSelectGuestAccessibility;

    @Nullable
    private final String disabledSelectedGuestDisclaimerAccessibility;

    @NotNull
    private final ErrorBanners errorBanners;

    @Nullable
    private final String guestAddedAccessibilityAnnouncement;

    @Nullable
    private final String guestRemovedAccessibilityAnnouncement;

    @Nullable
    private final String loaderText;

    @Nullable
    private final String loaderTextAccessibility;

    @Nullable
    private final String nonSelectedPartyTitle;

    @Nullable
    private final String nonSelectedPartyTitleAccessibility;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Nullable
    private final String selectAllMessage;

    @Nullable
    private final String selectAllMessageAccessibility;

    @Nullable
    private final String selectGuestAccessibility;

    @Nullable
    private final String selectedPartyDisclaimer;

    @Nullable
    private final String selectedPartyDisclaimerAccessibility;

    @Nullable
    private final String selectedPartyDisclaimerAsset;

    @Nullable
    private final String selectedPartyTitle;

    @Nullable
    private final String selectedPartyTitleAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/CancelParty$ErrorBanners;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "cancelFailureTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "cancelFailureMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCancelFailureTitle", "()Ljava/lang/String;", "getCancelFailureMessage", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanners {

        @Nullable
        private final String cancelFailureMessage;

        @Nullable
        private final String cancelFailureTitle;

        public ErrorBanners(@Nullable String str, @Nullable String str2) {
            this.cancelFailureTitle = str;
            this.cancelFailureMessage = str2;
        }

        public static /* synthetic */ ErrorBanners copy$default(ErrorBanners errorBanners, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorBanners.cancelFailureTitle;
            }
            if ((i & 2) != 0) {
                str2 = errorBanners.cancelFailureMessage;
            }
            return errorBanners.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCancelFailureTitle() {
            return this.cancelFailureTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCancelFailureMessage() {
            return this.cancelFailureMessage;
        }

        @NotNull
        public final ErrorBanners copy(@Nullable String cancelFailureTitle, @Nullable String cancelFailureMessage) {
            return new ErrorBanners(cancelFailureTitle, cancelFailureMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBanners)) {
                return false;
            }
            ErrorBanners errorBanners = (ErrorBanners) other;
            return Intrinsics.areEqual(this.cancelFailureTitle, errorBanners.cancelFailureTitle) && Intrinsics.areEqual(this.cancelFailureMessage, errorBanners.cancelFailureMessage);
        }

        @Nullable
        public final String getCancelFailureMessage() {
            return this.cancelFailureMessage;
        }

        @Nullable
        public final String getCancelFailureTitle() {
            return this.cancelFailureTitle;
        }

        public int hashCode() {
            String str = this.cancelFailureTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.cancelFailureMessage;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorBanners(cancelFailureTitle=" + this.cancelFailureTitle + ", cancelFailureMessage=" + this.cancelFailureMessage + ")";
        }
    }

    public CancelParty(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19, @Nullable String str20, @NotNull ErrorBanners errorBanners) {
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        this.pageTitle = str;
        this.pageTitleAccessibility = str2;
        this.loaderText = str3;
        this.loaderTextAccessibility = str4;
        this.selectAllMessage = str5;
        this.selectAllMessageAccessibility = str6;
        this.selectedPartyTitle = str7;
        this.selectedPartyTitleAccessibility = str8;
        this.selectedPartyDisclaimerAsset = str9;
        this.selectedPartyDisclaimer = str10;
        this.selectedPartyDisclaimerAccessibility = str11;
        this.nonSelectedPartyTitle = str12;
        this.nonSelectedPartyTitleAccessibility = str13;
        this.selectGuestAccessibility = str14;
        this.disabledSelectGuestAccessibility = str15;
        this.guestAddedAccessibilityAnnouncement = str16;
        this.guestRemovedAccessibilityAnnouncement = str17;
        this.disabledSelectedGuestDisclaimerAccessibility = str18;
        this.continueCTA = str19;
        this.continueCTAAccessibility = str20;
        this.errorBanners = errorBanners;
    }

    public static /* synthetic */ CancelParty copy$default(CancelParty cancelParty, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, ErrorBanners errorBanners, int i, Object obj) {
        ErrorBanners errorBanners2;
        String str21;
        String str22 = (i & 1) != 0 ? cancelParty.pageTitle : str;
        String str23 = (i & 2) != 0 ? cancelParty.pageTitleAccessibility : str2;
        String str24 = (i & 4) != 0 ? cancelParty.loaderText : str3;
        String str25 = (i & 8) != 0 ? cancelParty.loaderTextAccessibility : str4;
        String str26 = (i & 16) != 0 ? cancelParty.selectAllMessage : str5;
        String str27 = (i & 32) != 0 ? cancelParty.selectAllMessageAccessibility : str6;
        String str28 = (i & 64) != 0 ? cancelParty.selectedPartyTitle : str7;
        String str29 = (i & Barcode.ITF) != 0 ? cancelParty.selectedPartyTitleAccessibility : str8;
        String str30 = (i & Barcode.QR_CODE) != 0 ? cancelParty.selectedPartyDisclaimerAsset : str9;
        String str31 = (i & Barcode.UPC_A) != 0 ? cancelParty.selectedPartyDisclaimer : str10;
        String str32 = (i & Barcode.UPC_E) != 0 ? cancelParty.selectedPartyDisclaimerAccessibility : str11;
        String str33 = (i & Barcode.PDF417) != 0 ? cancelParty.nonSelectedPartyTitle : str12;
        String str34 = (i & Barcode.AZTEC) != 0 ? cancelParty.nonSelectedPartyTitleAccessibility : str13;
        String str35 = (i & 8192) != 0 ? cancelParty.selectGuestAccessibility : str14;
        String str36 = str22;
        String str37 = (i & 16384) != 0 ? cancelParty.disabledSelectGuestAccessibility : str15;
        String str38 = (i & 32768) != 0 ? cancelParty.guestAddedAccessibilityAnnouncement : str16;
        String str39 = (i & 65536) != 0 ? cancelParty.guestRemovedAccessibilityAnnouncement : str17;
        String str40 = (i & 131072) != 0 ? cancelParty.disabledSelectedGuestDisclaimerAccessibility : str18;
        String str41 = (i & 262144) != 0 ? cancelParty.continueCTA : str19;
        String str42 = (i & 524288) != 0 ? cancelParty.continueCTAAccessibility : str20;
        if ((i & 1048576) != 0) {
            str21 = str42;
            errorBanners2 = cancelParty.errorBanners;
        } else {
            errorBanners2 = errorBanners;
            str21 = str42;
        }
        return cancelParty.copy(str36, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str37, str38, str39, str40, str41, str21, errorBanners2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSelectedPartyDisclaimer() {
        return this.selectedPartyDisclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSelectedPartyDisclaimerAccessibility() {
        return this.selectedPartyDisclaimerAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getDisabledSelectedGuestDisclaimerAccessibility() {
        return this.disabledSelectedGuestDisclaimerAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getSelectAllMessageAccessibility() {
        return this.selectAllMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSelectedPartyDisclaimerAsset() {
        return this.selectedPartyDisclaimerAsset;
    }

    @NotNull
    public final CancelParty copy(@Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable String loaderText, @Nullable String loaderTextAccessibility, @Nullable String selectAllMessage, @Nullable String selectAllMessageAccessibility, @Nullable String selectedPartyTitle, @Nullable String selectedPartyTitleAccessibility, @Nullable String selectedPartyDisclaimerAsset, @Nullable String selectedPartyDisclaimer, @Nullable String selectedPartyDisclaimerAccessibility, @Nullable String nonSelectedPartyTitle, @Nullable String nonSelectedPartyTitleAccessibility, @Nullable String selectGuestAccessibility, @Nullable String disabledSelectGuestAccessibility, @Nullable String guestAddedAccessibilityAnnouncement, @Nullable String guestRemovedAccessibilityAnnouncement, @Nullable String disabledSelectedGuestDisclaimerAccessibility, @Nullable String continueCTA, @Nullable String continueCTAAccessibility, @NotNull ErrorBanners errorBanners) {
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        return new CancelParty(pageTitle, pageTitleAccessibility, loaderText, loaderTextAccessibility, selectAllMessage, selectAllMessageAccessibility, selectedPartyTitle, selectedPartyTitleAccessibility, selectedPartyDisclaimerAsset, selectedPartyDisclaimer, selectedPartyDisclaimerAccessibility, nonSelectedPartyTitle, nonSelectedPartyTitleAccessibility, selectGuestAccessibility, disabledSelectGuestAccessibility, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, disabledSelectedGuestDisclaimerAccessibility, continueCTA, continueCTAAccessibility, errorBanners);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelParty)) {
            return false;
        }
        CancelParty cancelParty = (CancelParty) other;
        return Intrinsics.areEqual(this.pageTitle, cancelParty.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, cancelParty.pageTitleAccessibility) && Intrinsics.areEqual(this.loaderText, cancelParty.loaderText) && Intrinsics.areEqual(this.loaderTextAccessibility, cancelParty.loaderTextAccessibility) && Intrinsics.areEqual(this.selectAllMessage, cancelParty.selectAllMessage) && Intrinsics.areEqual(this.selectAllMessageAccessibility, cancelParty.selectAllMessageAccessibility) && Intrinsics.areEqual(this.selectedPartyTitle, cancelParty.selectedPartyTitle) && Intrinsics.areEqual(this.selectedPartyTitleAccessibility, cancelParty.selectedPartyTitleAccessibility) && Intrinsics.areEqual(this.selectedPartyDisclaimerAsset, cancelParty.selectedPartyDisclaimerAsset) && Intrinsics.areEqual(this.selectedPartyDisclaimer, cancelParty.selectedPartyDisclaimer) && Intrinsics.areEqual(this.selectedPartyDisclaimerAccessibility, cancelParty.selectedPartyDisclaimerAccessibility) && Intrinsics.areEqual(this.nonSelectedPartyTitle, cancelParty.nonSelectedPartyTitle) && Intrinsics.areEqual(this.nonSelectedPartyTitleAccessibility, cancelParty.nonSelectedPartyTitleAccessibility) && Intrinsics.areEqual(this.selectGuestAccessibility, cancelParty.selectGuestAccessibility) && Intrinsics.areEqual(this.disabledSelectGuestAccessibility, cancelParty.disabledSelectGuestAccessibility) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, cancelParty.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, cancelParty.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.disabledSelectedGuestDisclaimerAccessibility, cancelParty.disabledSelectedGuestDisclaimerAccessibility) && Intrinsics.areEqual(this.continueCTA, cancelParty.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, cancelParty.continueCTAAccessibility) && Intrinsics.areEqual(this.errorBanners, cancelParty.errorBanners);
    }

    @Nullable
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    public final String getDisabledSelectGuestAccessibility() {
        return this.disabledSelectGuestAccessibility;
    }

    @Nullable
    public final String getDisabledSelectedGuestDisclaimerAccessibility() {
        return this.disabledSelectedGuestDisclaimerAccessibility;
    }

    @NotNull
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @Nullable
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    public final String getSelectAllMessageAccessibility() {
        return this.selectAllMessageAccessibility;
    }

    @Nullable
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    public final String getSelectedPartyDisclaimer() {
        return this.selectedPartyDisclaimer;
    }

    @Nullable
    public final String getSelectedPartyDisclaimerAccessibility() {
        return this.selectedPartyDisclaimerAccessibility;
    }

    @Nullable
    public final String getSelectedPartyDisclaimerAsset() {
        return this.selectedPartyDisclaimerAsset;
    }

    @Nullable
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @Nullable
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    public int hashCode() {
        String str = this.pageTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pageTitleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.loaderText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.loaderTextAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.selectAllMessage;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.selectAllMessageAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.selectedPartyTitle;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.selectedPartyTitleAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.selectedPartyDisclaimerAsset;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.selectedPartyDisclaimer;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.selectedPartyDisclaimerAccessibility;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.nonSelectedPartyTitle;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.nonSelectedPartyTitleAccessibility;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.selectGuestAccessibility;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.disabledSelectGuestAccessibility;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.guestAddedAccessibilityAnnouncement;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.guestRemovedAccessibilityAnnouncement;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.disabledSelectedGuestDisclaimerAccessibility;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.continueCTA;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.continueCTAAccessibility;
        return ((iHashCode19 + (str20 != null ? str20.hashCode() : 0)) * 31) + this.errorBanners.hashCode();
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.continueCTA;
        return (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("continueCTA") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "CancelParty(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", loaderText=" + this.loaderText + ", loaderTextAccessibility=" + this.loaderTextAccessibility + ", selectAllMessage=" + this.selectAllMessage + ", selectAllMessageAccessibility=" + this.selectAllMessageAccessibility + ", selectedPartyTitle=" + this.selectedPartyTitle + ", selectedPartyTitleAccessibility=" + this.selectedPartyTitleAccessibility + ", selectedPartyDisclaimerAsset=" + this.selectedPartyDisclaimerAsset + ", selectedPartyDisclaimer=" + this.selectedPartyDisclaimer + ", selectedPartyDisclaimerAccessibility=" + this.selectedPartyDisclaimerAccessibility + ", nonSelectedPartyTitle=" + this.nonSelectedPartyTitle + ", nonSelectedPartyTitleAccessibility=" + this.nonSelectedPartyTitleAccessibility + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", disabledSelectGuestAccessibility=" + this.disabledSelectGuestAccessibility + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", disabledSelectedGuestDisclaimerAccessibility=" + this.disabledSelectedGuestDisclaimerAccessibility + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ", errorBanners=" + this.errorBanners + ")";
    }
}
