package com.disney.wdpro.ma.orion.cms.dynamicdata;

import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001NBÍ\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\b\u00100\u001a\u000201H\u0016J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0013HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J÷\u0001\u0010F\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010G\u001a\u00020H2\b\u0010I\u001a\u0004\u0018\u00010JHÖ\u0003J\t\u0010K\u001a\u00020LHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001bR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001bR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001bR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001bR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001bR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001bR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001bR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001b¨\u0006O"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CancelParty;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageTitle", "", "pageTitleAccessibility", "productCancellationCallOut", "productCancellationCallOutAccessibility", "loaderText", "loaderTextAccessibility", "selectAllMessage", "selectAllMessageAccessibility", "selectedPartyTitle", "selectedPartyTitleAccessibility", "nonSelectedPartyTitle", "nonSelectedPartyTitleAccessibility", "selectGuestAccessibility", "guestAddedAccessibilityAnnouncement", "guestRemovedAccessibilityAnnouncement", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CancelParty$ErrorBanners;", "continueCTA", "continueCTAAccessibility", "genieProductText", "genieProductTextAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CancelParty$ErrorBanners;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getProductCancellationCallOut", "getProductCancellationCallOutAccessibility", "getLoaderText", "getLoaderTextAccessibility", "getSelectAllMessage", "getSelectAllMessageAccessibility", "getSelectedPartyTitle", "getSelectedPartyTitleAccessibility", "getNonSelectedPartyTitle", "getNonSelectedPartyTitleAccessibility", "getSelectGuestAccessibility", "getGuestAddedAccessibilityAnnouncement", "getGuestRemovedAccessibilityAnnouncement", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CancelParty$ErrorBanners;", "getContinueCTA", "getContinueCTAAccessibility", "getGenieProductText", "getGenieProductTextAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ErrorBanners", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CancelParty implements MagicAccessDocumentValidation {

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @NotNull
    private final ErrorBanners errorBanners;

    @Nullable
    private final String genieProductText;

    @Nullable
    private final String genieProductTextAccessibility;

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
    private final String productCancellationCallOut;

    @Nullable
    private final String productCancellationCallOutAccessibility;

    @Nullable
    private final String selectAllMessage;

    @Nullable
    private final String selectAllMessageAccessibility;

    @Nullable
    private final String selectGuestAccessibility;

    @Nullable
    private final String selectedPartyTitle;

    @Nullable
    private final String selectedPartyTitleAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/CancelParty$ErrorBanners;", "", "cancelFailureTitle", "", "cancelFailureMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCancelFailureTitle", "()Ljava/lang/String;", "getCancelFailureMessage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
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

    public CancelParty(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13, @Nullable String str14, @Nullable String str15, @NotNull ErrorBanners errorBanners, @Nullable String str16, @Nullable String str17, @Nullable String str18, @Nullable String str19) {
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        this.pageTitle = str;
        this.pageTitleAccessibility = str2;
        this.productCancellationCallOut = str3;
        this.productCancellationCallOutAccessibility = str4;
        this.loaderText = str5;
        this.loaderTextAccessibility = str6;
        this.selectAllMessage = str7;
        this.selectAllMessageAccessibility = str8;
        this.selectedPartyTitle = str9;
        this.selectedPartyTitleAccessibility = str10;
        this.nonSelectedPartyTitle = str11;
        this.nonSelectedPartyTitleAccessibility = str12;
        this.selectGuestAccessibility = str13;
        this.guestAddedAccessibilityAnnouncement = str14;
        this.guestRemovedAccessibilityAnnouncement = str15;
        this.errorBanners = errorBanners;
        this.continueCTA = str16;
        this.continueCTAAccessibility = str17;
        this.genieProductText = str18;
        this.genieProductTextAccessibility = str19;
    }

    public static /* synthetic */ CancelParty copy$default(CancelParty cancelParty, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, ErrorBanners errorBanners, String str16, String str17, String str18, String str19, int i, Object obj) {
        String str20;
        String str21;
        String str22 = (i & 1) != 0 ? cancelParty.pageTitle : str;
        String str23 = (i & 2) != 0 ? cancelParty.pageTitleAccessibility : str2;
        String str24 = (i & 4) != 0 ? cancelParty.productCancellationCallOut : str3;
        String str25 = (i & 8) != 0 ? cancelParty.productCancellationCallOutAccessibility : str4;
        String str26 = (i & 16) != 0 ? cancelParty.loaderText : str5;
        String str27 = (i & 32) != 0 ? cancelParty.loaderTextAccessibility : str6;
        String str28 = (i & 64) != 0 ? cancelParty.selectAllMessage : str7;
        String str29 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? cancelParty.selectAllMessageAccessibility : str8;
        String str30 = (i & 256) != 0 ? cancelParty.selectedPartyTitle : str9;
        String str31 = (i & 512) != 0 ? cancelParty.selectedPartyTitleAccessibility : str10;
        String str32 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? cancelParty.nonSelectedPartyTitle : str11;
        String str33 = (i & 2048) != 0 ? cancelParty.nonSelectedPartyTitleAccessibility : str12;
        String str34 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? cancelParty.selectGuestAccessibility : str13;
        String str35 = (i & 8192) != 0 ? cancelParty.guestAddedAccessibilityAnnouncement : str14;
        String str36 = str22;
        String str37 = (i & 16384) != 0 ? cancelParty.guestRemovedAccessibilityAnnouncement : str15;
        ErrorBanners errorBanners2 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? cancelParty.errorBanners : errorBanners;
        String str38 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? cancelParty.continueCTA : str16;
        String str39 = (i & 131072) != 0 ? cancelParty.continueCTAAccessibility : str17;
        String str40 = (i & 262144) != 0 ? cancelParty.genieProductText : str18;
        if ((i & 524288) != 0) {
            str21 = str40;
            str20 = cancelParty.genieProductTextAccessibility;
        } else {
            str20 = str19;
            str21 = str40;
        }
        return cancelParty.copy(str36, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str33, str34, str35, str37, errorBanners2, str38, str39, str21, str20);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSelectedPartyTitleAccessibility() {
        return this.selectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getNonSelectedPartyTitle() {
        return this.nonSelectedPartyTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getNonSelectedPartyTitleAccessibility() {
        return this.nonSelectedPartyTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getGuestAddedAccessibilityAnnouncement() {
        return this.guestAddedAccessibilityAnnouncement;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getGuestRemovedAccessibilityAnnouncement() {
        return this.guestRemovedAccessibilityAnnouncement;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getGenieProductText() {
        return this.genieProductText;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getGenieProductTextAccessibility() {
        return this.genieProductTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProductCancellationCallOut() {
        return this.productCancellationCallOut;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductCancellationCallOutAccessibility() {
        return this.productCancellationCallOutAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSelectAllMessage() {
        return this.selectAllMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSelectAllMessageAccessibility() {
        return this.selectAllMessageAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSelectedPartyTitle() {
        return this.selectedPartyTitle;
    }

    @NotNull
    public final CancelParty copy(@Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable String productCancellationCallOut, @Nullable String productCancellationCallOutAccessibility, @Nullable String loaderText, @Nullable String loaderTextAccessibility, @Nullable String selectAllMessage, @Nullable String selectAllMessageAccessibility, @Nullable String selectedPartyTitle, @Nullable String selectedPartyTitleAccessibility, @Nullable String nonSelectedPartyTitle, @Nullable String nonSelectedPartyTitleAccessibility, @Nullable String selectGuestAccessibility, @Nullable String guestAddedAccessibilityAnnouncement, @Nullable String guestRemovedAccessibilityAnnouncement, @NotNull ErrorBanners errorBanners, @Nullable String continueCTA, @Nullable String continueCTAAccessibility, @Nullable String genieProductText, @Nullable String genieProductTextAccessibility) {
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        return new CancelParty(pageTitle, pageTitleAccessibility, productCancellationCallOut, productCancellationCallOutAccessibility, loaderText, loaderTextAccessibility, selectAllMessage, selectAllMessageAccessibility, selectedPartyTitle, selectedPartyTitleAccessibility, nonSelectedPartyTitle, nonSelectedPartyTitleAccessibility, selectGuestAccessibility, guestAddedAccessibilityAnnouncement, guestRemovedAccessibilityAnnouncement, errorBanners, continueCTA, continueCTAAccessibility, genieProductText, genieProductTextAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CancelParty)) {
            return false;
        }
        CancelParty cancelParty = (CancelParty) other;
        return Intrinsics.areEqual(this.pageTitle, cancelParty.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, cancelParty.pageTitleAccessibility) && Intrinsics.areEqual(this.productCancellationCallOut, cancelParty.productCancellationCallOut) && Intrinsics.areEqual(this.productCancellationCallOutAccessibility, cancelParty.productCancellationCallOutAccessibility) && Intrinsics.areEqual(this.loaderText, cancelParty.loaderText) && Intrinsics.areEqual(this.loaderTextAccessibility, cancelParty.loaderTextAccessibility) && Intrinsics.areEqual(this.selectAllMessage, cancelParty.selectAllMessage) && Intrinsics.areEqual(this.selectAllMessageAccessibility, cancelParty.selectAllMessageAccessibility) && Intrinsics.areEqual(this.selectedPartyTitle, cancelParty.selectedPartyTitle) && Intrinsics.areEqual(this.selectedPartyTitleAccessibility, cancelParty.selectedPartyTitleAccessibility) && Intrinsics.areEqual(this.nonSelectedPartyTitle, cancelParty.nonSelectedPartyTitle) && Intrinsics.areEqual(this.nonSelectedPartyTitleAccessibility, cancelParty.nonSelectedPartyTitleAccessibility) && Intrinsics.areEqual(this.selectGuestAccessibility, cancelParty.selectGuestAccessibility) && Intrinsics.areEqual(this.guestAddedAccessibilityAnnouncement, cancelParty.guestAddedAccessibilityAnnouncement) && Intrinsics.areEqual(this.guestRemovedAccessibilityAnnouncement, cancelParty.guestRemovedAccessibilityAnnouncement) && Intrinsics.areEqual(this.errorBanners, cancelParty.errorBanners) && Intrinsics.areEqual(this.continueCTA, cancelParty.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, cancelParty.continueCTAAccessibility) && Intrinsics.areEqual(this.genieProductText, cancelParty.genieProductText) && Intrinsics.areEqual(this.genieProductTextAccessibility, cancelParty.genieProductTextAccessibility);
    }

    @Nullable
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @NotNull
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final String getGenieProductText() {
        return this.genieProductText;
    }

    @Nullable
    public final String getGenieProductTextAccessibility() {
        return this.genieProductTextAccessibility;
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
    public final String getProductCancellationCallOut() {
        return this.productCancellationCallOut;
    }

    @Nullable
    public final String getProductCancellationCallOutAccessibility() {
        return this.productCancellationCallOutAccessibility;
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
        String str3 = this.productCancellationCallOut;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productCancellationCallOutAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.loaderText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.loaderTextAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.selectAllMessage;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.selectAllMessageAccessibility;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.selectedPartyTitle;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.selectedPartyTitleAccessibility;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.nonSelectedPartyTitle;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.nonSelectedPartyTitleAccessibility;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.selectGuestAccessibility;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.guestAddedAccessibilityAnnouncement;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.guestRemovedAccessibilityAnnouncement;
        int iHashCode15 = (((iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31) + this.errorBanners.hashCode()) * 31;
        String str16 = this.continueCTA;
        int iHashCode16 = (iHashCode15 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.continueCTAAccessibility;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.genieProductText;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.genieProductTextAccessibility;
        return iHashCode18 + (str19 != null ? str19.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.pageTitle;
        if (str == null || str.length() == 0) {
            return new MagicAccessDocumentValidation.ValidationResult.Failed("pageTitle");
        }
        String str2 = this.continueCTA;
        return (str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("continueCTA") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "CancelParty(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", productCancellationCallOut=" + this.productCancellationCallOut + ", productCancellationCallOutAccessibility=" + this.productCancellationCallOutAccessibility + ", loaderText=" + this.loaderText + ", loaderTextAccessibility=" + this.loaderTextAccessibility + ", selectAllMessage=" + this.selectAllMessage + ", selectAllMessageAccessibility=" + this.selectAllMessageAccessibility + ", selectedPartyTitle=" + this.selectedPartyTitle + ", selectedPartyTitleAccessibility=" + this.selectedPartyTitleAccessibility + ", nonSelectedPartyTitle=" + this.nonSelectedPartyTitle + ", nonSelectedPartyTitleAccessibility=" + this.nonSelectedPartyTitleAccessibility + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", guestAddedAccessibilityAnnouncement=" + this.guestAddedAccessibilityAnnouncement + ", guestRemovedAccessibilityAnnouncement=" + this.guestRemovedAccessibilityAnnouncement + ", errorBanners=" + this.errorBanners + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ", genieProductText=" + this.genieProductText + ", genieProductTextAccessibility=" + this.genieProductTextAccessibility + ")";
    }
}
