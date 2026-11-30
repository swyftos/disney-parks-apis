package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001AB\u009d\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010(\u001a\u00020)H\u0016J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003HÆ\u0003J½\u0001\u00109\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010=HÖ\u0003J\t\u0010>\u001a\u00020?HÖ\u0001J\t\u0010@\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017¨\u0006B"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "pageTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "pageTitleAccessibility", "loaderText", "loaderTextAccessibility", "continueCTA", "continueCTAAccessibility", "unableToDisplayImg", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasUnableToDisplayAsset;", "unableToDisplayMessage", "unableToDisplayMessageAccessibility", "errorBanners", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest$ErrorBanners;", "selectGuestAccessibility", "headingTitle", "headingTitleAccessibility", "headingBody", "headingBodyAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasUnableToDisplayAsset;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest$ErrorBanners;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPageTitle", "()Ljava/lang/String;", "getPageTitleAccessibility", "getLoaderText", "getLoaderTextAccessibility", "getContinueCTA", "getContinueCTAAccessibility", "getUnableToDisplayImg", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasUnableToDisplayAsset;", "getUnableToDisplayMessage", "getUnableToDisplayMessageAccessibility", "getErrorBanners", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest$ErrorBanners;", "getSelectGuestAccessibility", "getHeadingTitle", "getHeadingTitleAccessibility", "getHeadingBody", "getHeadingBodyAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ErrorBanners", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PrimaryGuest implements MagicAccessDocumentValidation {

    @Nullable
    private final String continueCTA;

    @Nullable
    private final String continueCTAAccessibility;

    @Nullable
    private final ErrorBanners errorBanners;

    @Nullable
    private final String headingBody;

    @Nullable
    private final String headingBodyAccessibility;

    @Nullable
    private final String headingTitle;

    @Nullable
    private final String headingTitleAccessibility;

    @Nullable
    private final String loaderText;

    @Nullable
    private final String loaderTextAccessibility;

    @Nullable
    private final String pageTitle;

    @Nullable
    private final String pageTitleAccessibility;

    @Nullable
    private final String selectGuestAccessibility;

    @Nullable
    private final DasUnableToDisplayAsset unableToDisplayImg;

    @Nullable
    private final String unableToDisplayMessage;

    @Nullable
    private final String unableToDisplayMessageAccessibility;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/PrimaryGuest$ErrorBanners;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "unableToDisplayTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "unableToDisplayMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUnableToDisplayTitle", "()Ljava/lang/String;", "getUnableToDisplayMessage", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanners {

        @Nullable
        private final String unableToDisplayMessage;

        @Nullable
        private final String unableToDisplayTitle;

        public ErrorBanners(@Nullable String str, @Nullable String str2) {
            this.unableToDisplayTitle = str;
            this.unableToDisplayMessage = str2;
        }

        public static /* synthetic */ ErrorBanners copy$default(ErrorBanners errorBanners, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorBanners.unableToDisplayTitle;
            }
            if ((i & 2) != 0) {
                str2 = errorBanners.unableToDisplayMessage;
            }
            return errorBanners.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUnableToDisplayTitle() {
            return this.unableToDisplayTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUnableToDisplayMessage() {
            return this.unableToDisplayMessage;
        }

        @NotNull
        public final ErrorBanners copy(@Nullable String unableToDisplayTitle, @Nullable String unableToDisplayMessage) {
            return new ErrorBanners(unableToDisplayTitle, unableToDisplayMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBanners)) {
                return false;
            }
            ErrorBanners errorBanners = (ErrorBanners) other;
            return Intrinsics.areEqual(this.unableToDisplayTitle, errorBanners.unableToDisplayTitle) && Intrinsics.areEqual(this.unableToDisplayMessage, errorBanners.unableToDisplayMessage);
        }

        @Nullable
        public final String getUnableToDisplayMessage() {
            return this.unableToDisplayMessage;
        }

        @Nullable
        public final String getUnableToDisplayTitle() {
            return this.unableToDisplayTitle;
        }

        public int hashCode() {
            String str = this.unableToDisplayTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.unableToDisplayMessage;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorBanners(unableToDisplayTitle=" + this.unableToDisplayTitle + ", unableToDisplayMessage=" + this.unableToDisplayMessage + ")";
        }
    }

    public PrimaryGuest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable DasUnableToDisplayAsset dasUnableToDisplayAsset, @Nullable String str7, @Nullable String str8, @Nullable ErrorBanners errorBanners, @Nullable String str9, @Nullable String str10, @Nullable String str11, @Nullable String str12, @Nullable String str13) {
        this.pageTitle = str;
        this.pageTitleAccessibility = str2;
        this.loaderText = str3;
        this.loaderTextAccessibility = str4;
        this.continueCTA = str5;
        this.continueCTAAccessibility = str6;
        this.unableToDisplayImg = dasUnableToDisplayAsset;
        this.unableToDisplayMessage = str7;
        this.unableToDisplayMessageAccessibility = str8;
        this.errorBanners = errorBanners;
        this.selectGuestAccessibility = str9;
        this.headingTitle = str10;
        this.headingTitleAccessibility = str11;
        this.headingBody = str12;
        this.headingBodyAccessibility = str13;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getHeadingTitleAccessibility() {
        return this.headingTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getHeadingBody() {
        return this.headingBody;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getHeadingBodyAccessibility() {
        return this.headingBodyAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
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
    public final String getContinueCTA() {
        return this.continueCTA;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getContinueCTAAccessibility() {
        return this.continueCTAAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DasUnableToDisplayAsset getUnableToDisplayImg() {
        return this.unableToDisplayImg;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getUnableToDisplayMessage() {
        return this.unableToDisplayMessage;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getUnableToDisplayMessageAccessibility() {
        return this.unableToDisplayMessageAccessibility;
    }

    @NotNull
    public final PrimaryGuest copy(@Nullable String pageTitle, @Nullable String pageTitleAccessibility, @Nullable String loaderText, @Nullable String loaderTextAccessibility, @Nullable String continueCTA, @Nullable String continueCTAAccessibility, @Nullable DasUnableToDisplayAsset unableToDisplayImg, @Nullable String unableToDisplayMessage, @Nullable String unableToDisplayMessageAccessibility, @Nullable ErrorBanners errorBanners, @Nullable String selectGuestAccessibility, @Nullable String headingTitle, @Nullable String headingTitleAccessibility, @Nullable String headingBody, @Nullable String headingBodyAccessibility) {
        return new PrimaryGuest(pageTitle, pageTitleAccessibility, loaderText, loaderTextAccessibility, continueCTA, continueCTAAccessibility, unableToDisplayImg, unableToDisplayMessage, unableToDisplayMessageAccessibility, errorBanners, selectGuestAccessibility, headingTitle, headingTitleAccessibility, headingBody, headingBodyAccessibility);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryGuest)) {
            return false;
        }
        PrimaryGuest primaryGuest = (PrimaryGuest) other;
        return Intrinsics.areEqual(this.pageTitle, primaryGuest.pageTitle) && Intrinsics.areEqual(this.pageTitleAccessibility, primaryGuest.pageTitleAccessibility) && Intrinsics.areEqual(this.loaderText, primaryGuest.loaderText) && Intrinsics.areEqual(this.loaderTextAccessibility, primaryGuest.loaderTextAccessibility) && Intrinsics.areEqual(this.continueCTA, primaryGuest.continueCTA) && Intrinsics.areEqual(this.continueCTAAccessibility, primaryGuest.continueCTAAccessibility) && Intrinsics.areEqual(this.unableToDisplayImg, primaryGuest.unableToDisplayImg) && Intrinsics.areEqual(this.unableToDisplayMessage, primaryGuest.unableToDisplayMessage) && Intrinsics.areEqual(this.unableToDisplayMessageAccessibility, primaryGuest.unableToDisplayMessageAccessibility) && Intrinsics.areEqual(this.errorBanners, primaryGuest.errorBanners) && Intrinsics.areEqual(this.selectGuestAccessibility, primaryGuest.selectGuestAccessibility) && Intrinsics.areEqual(this.headingTitle, primaryGuest.headingTitle) && Intrinsics.areEqual(this.headingTitleAccessibility, primaryGuest.headingTitleAccessibility) && Intrinsics.areEqual(this.headingBody, primaryGuest.headingBody) && Intrinsics.areEqual(this.headingBodyAccessibility, primaryGuest.headingBodyAccessibility);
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
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final String getHeadingBody() {
        return this.headingBody;
    }

    @Nullable
    public final String getHeadingBodyAccessibility() {
        return this.headingBodyAccessibility;
    }

    @Nullable
    public final String getHeadingTitle() {
        return this.headingTitle;
    }

    @Nullable
    public final String getHeadingTitleAccessibility() {
        return this.headingTitleAccessibility;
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
    public final String getPageTitle() {
        return this.pageTitle;
    }

    @Nullable
    public final String getPageTitleAccessibility() {
        return this.pageTitleAccessibility;
    }

    @Nullable
    public final String getSelectGuestAccessibility() {
        return this.selectGuestAccessibility;
    }

    @Nullable
    public final DasUnableToDisplayAsset getUnableToDisplayImg() {
        return this.unableToDisplayImg;
    }

    @Nullable
    public final String getUnableToDisplayMessage() {
        return this.unableToDisplayMessage;
    }

    @Nullable
    public final String getUnableToDisplayMessageAccessibility() {
        return this.unableToDisplayMessageAccessibility;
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
        String str5 = this.continueCTA;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.continueCTAAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        DasUnableToDisplayAsset dasUnableToDisplayAsset = this.unableToDisplayImg;
        int iHashCode7 = (iHashCode6 + (dasUnableToDisplayAsset == null ? 0 : dasUnableToDisplayAsset.hashCode())) * 31;
        String str7 = this.unableToDisplayMessage;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.unableToDisplayMessageAccessibility;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        ErrorBanners errorBanners = this.errorBanners;
        int iHashCode10 = (iHashCode9 + (errorBanners == null ? 0 : errorBanners.hashCode())) * 31;
        String str9 = this.selectGuestAccessibility;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.headingTitle;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.headingTitleAccessibility;
        int iHashCode13 = (iHashCode12 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.headingBody;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.headingBodyAccessibility;
        return iHashCode14 + (str13 != null ? str13.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String str = this.continueCTA;
        return (str == null || str.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("continueCTA") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "PrimaryGuest(pageTitle=" + this.pageTitle + ", pageTitleAccessibility=" + this.pageTitleAccessibility + ", loaderText=" + this.loaderText + ", loaderTextAccessibility=" + this.loaderTextAccessibility + ", continueCTA=" + this.continueCTA + ", continueCTAAccessibility=" + this.continueCTAAccessibility + ", unableToDisplayImg=" + this.unableToDisplayImg + ", unableToDisplayMessage=" + this.unableToDisplayMessage + ", unableToDisplayMessageAccessibility=" + this.unableToDisplayMessageAccessibility + ", errorBanners=" + this.errorBanners + ", selectGuestAccessibility=" + this.selectGuestAccessibility + ", headingTitle=" + this.headingTitle + ", headingTitleAccessibility=" + this.headingTitleAccessibility + ", headingBody=" + this.headingBody + ", headingBodyAccessibility=" + this.headingBodyAccessibility + ")";
    }
}
