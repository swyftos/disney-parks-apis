package com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasErrorBanner;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.PartyCountSubstitutionKt;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 [2\u00020\u0001:\tSTUVWXYZ[B\u0083\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0007\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u000e\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0004J\u0016\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u00042\u0006\u00107\u001a\u00020\u0004J\u000e\u00108\u001a\u00020\u00072\u0006\u00109\u001a\u00020:J\u000e\u0010;\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u0004J\u000e\u0010=\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u0004J\u0015\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0007HÆ\u0003J\t\u0010A\u001a\u00020\u0007HÆ\u0003J\t\u0010B\u001a\u00020\u0004HÆ\u0003J\t\u0010C\u001a\u00020\u0004HÆ\u0003J\t\u0010D\u001a\u00020\fHÆ\u0003J\t\u0010E\u001a\u00020\u000eHÆ\u0003J\t\u0010F\u001a\u00020\u000eHÆ\u0003J\t\u0010G\u001a\u00020\u000eHÆ\u0003J\t\u0010H\u001a\u00020\u0007HÆ\u0003J\t\u0010I\u001a\u00020\u0013HÆ\u0003J\t\u0010J\u001a\u00020\u0015HÆ\u0003J\t\u0010K\u001a\u00020\u0017HÆ\u0003J\t\u0010L\u001a\u00020\u0019HÆ\u0003J¡\u0001\u0010M\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019HÆ\u0001J\u0013\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010Q\u001a\u00020:HÖ\u0001J\t\u0010R\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\n\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000f\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0011\u0010\u0010\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0011\u0010\u0011\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0018\u001a\u00020\u0019¢\u0006\b\n\u0000\u001a\u0004\b1\u00102¨\u0006\\"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "state", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$ReviewStateScreenContent;", "loaderContent", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productType", "heightRequirementAccessibility", "validDateText", "importantDetailsLink", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DASImportantDetailsLink;", "offerTime", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasOfferTime;", "offerTimeShowTime", "showtime", "partySectionTitle", "bookingNotAvailableError", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$BookingNotAvailableDialog;", "failedToLoadAnythingError", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasFailedToLoadAnythingErrorContent;", "errorBanners", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasReviewErrorBanners;", "confirmationDisclaimer", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$ReviewConfirmationDisclaimer;", "<init>", "(Ljava/util/Map;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DASImportantDetailsLink;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasOfferTime;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasOfferTime;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasOfferTime;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$BookingNotAvailableDialog;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasFailedToLoadAnythingErrorContent;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasReviewErrorBanners;Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$ReviewConfirmationDisclaimer;)V", "getState", "()Ljava/util/Map;", "getLoaderContent", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductType", "getHeightRequirementAccessibility", "()Ljava/lang/String;", "getValidDateText", "getImportantDetailsLink", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DASImportantDetailsLink;", "getOfferTime", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasOfferTime;", "getOfferTimeShowTime", "getShowtime", "getPartySectionTitle", "getBookingNotAvailableError", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$BookingNotAvailableDialog;", "getFailedToLoadAnythingError", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasFailedToLoadAnythingErrorContent;", "getErrorBanners", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasReviewErrorBanners;", "getConfirmationDisclaimer", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$ReviewConfirmationDisclaimer;", "getReturnTimeText", "returnTimeString", "getReturnBetweenTimeText", "startTimeString", "endTimeString", "getPartySectionTitleTextWithAccessibility", "partySize", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getHeightRequirementAccessibilityText", "heightText", "getReturnShowtimeText", "returnShowString", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", "toString", "ReviewConfirmationDisclaimer", "DASImportantDetailsLink", "DasOfferTime", "DasOfferShowTime", "BookingNotAvailableDialog", "DasReviewErrorBanners", "DasFailedToLoadAnythingErrorContent", "ReviewStateScreenContent", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReviewConfirmScreenContent {

    @NotNull
    public static final String HEIGHT_REQUIRED_PLACEHOLDER = "{height}";

    @NotNull
    public static final String RETURN_TIME_END_TIME = "{endTime}";

    @NotNull
    private static final String RETURN_TIME_PLACEHOLDER = "{time}";

    @NotNull
    public static final String RETURN_TIME_START_TIME = "{startTime}";

    @NotNull
    private final BookingNotAvailableDialog bookingNotAvailableError;

    @NotNull
    private final ReviewConfirmationDisclaimer confirmationDisclaimer;

    @NotNull
    private final DasReviewErrorBanners errorBanners;

    @NotNull
    private final DasFailedToLoadAnythingErrorContent failedToLoadAnythingError;

    @NotNull
    private final String heightRequirementAccessibility;

    @NotNull
    private final DASImportantDetailsLink importantDetailsLink;

    @NotNull
    private final TextWithAccessibility loaderContent;

    @NotNull
    private final DasOfferTime offerTime;

    @NotNull
    private final DasOfferTime offerTimeShowTime;

    @NotNull
    private final TextWithAccessibility partySectionTitle;

    @NotNull
    private final TextWithAccessibility productType;

    @NotNull
    private final DasOfferTime showtime;

    @NotNull
    private final Map<String, ReviewStateScreenContent> state;

    @NotNull
    private final String validDateText;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$BookingNotAvailableDialog;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "title", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "description", "confirmationButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getConfirmationButton", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BookingNotAvailableDialog {

        @NotNull
        private final String confirmationButton;

        @NotNull
        private final String description;

        @NotNull
        private final String title;

        public BookingNotAvailableDialog(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, "description");
            Intrinsics.checkNotNullParameter(str3, "confirmationButton");
            this.title = str;
            this.description = str2;
            this.confirmationButton = str3;
        }

        public static /* synthetic */ BookingNotAvailableDialog copy$default(BookingNotAvailableDialog bookingNotAvailableDialog, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bookingNotAvailableDialog.title;
            }
            if ((i & 2) != 0) {
                str2 = bookingNotAvailableDialog.description;
            }
            if ((i & 4) != 0) {
                str3 = bookingNotAvailableDialog.confirmationButton;
            }
            return bookingNotAvailableDialog.copy(str, str2, str3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getConfirmationButton() {
            return this.confirmationButton;
        }

        @NotNull
        public final BookingNotAvailableDialog copy(@NotNull String title, @NotNull String description, @NotNull String confirmationButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(confirmationButton, "confirmationButton");
            return new BookingNotAvailableDialog(title, description, confirmationButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BookingNotAvailableDialog)) {
                return false;
            }
            BookingNotAvailableDialog bookingNotAvailableDialog = (BookingNotAvailableDialog) other;
            return Intrinsics.areEqual(this.title, bookingNotAvailableDialog.title) && Intrinsics.areEqual(this.description, bookingNotAvailableDialog.description) && Intrinsics.areEqual(this.confirmationButton, bookingNotAvailableDialog.confirmationButton);
        }

        @NotNull
        public final String getConfirmationButton() {
            return this.confirmationButton;
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.confirmationButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "BookingNotAvailableDialog(title=" + this.title + ", description=" + this.description + ", confirmationButton=" + this.confirmationButton + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DASImportantDetailsLink;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "text", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "link", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DASImportantDetailsLink {

        @NotNull
        private final String link;

        @NotNull
        private final TextWithAccessibility text;

        public DASImportantDetailsLink(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "text");
            Intrinsics.checkNotNullParameter(str, "link");
            this.text = textWithAccessibility;
            this.link = str;
        }

        public static /* synthetic */ DASImportantDetailsLink copy$default(DASImportantDetailsLink dASImportantDetailsLink, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = dASImportantDetailsLink.text;
            }
            if ((i & 2) != 0) {
                str = dASImportantDetailsLink.link;
            }
            return dASImportantDetailsLink.copy(textWithAccessibility, str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getText() {
            return this.text;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        @NotNull
        public final DASImportantDetailsLink copy(@NotNull TextWithAccessibility text, @NotNull String link) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(link, "link");
            return new DASImportantDetailsLink(text, link);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DASImportantDetailsLink)) {
                return false;
            }
            DASImportantDetailsLink dASImportantDetailsLink = (DASImportantDetailsLink) other;
            return Intrinsics.areEqual(this.text, dASImportantDetailsLink.text) && Intrinsics.areEqual(this.link, dASImportantDetailsLink.link);
        }

        @NotNull
        public final String getLink() {
            return this.link;
        }

        @NotNull
        public final TextWithAccessibility getText() {
            return this.text;
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.link.hashCode();
        }

        @NotNull
        public String toString() {
            return "DASImportantDetailsLink(text=" + this.text + ", link=" + this.link + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasFailedToLoadAnythingErrorContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "screenTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "errorMessage", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasTextWithIcon;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasTextWithIcon;)V", "getScreenTitle", "()Ljava/lang/String;", "getErrorMessage", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasTextWithIcon;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DasFailedToLoadAnythingErrorContent {

        @NotNull
        private final DasTextWithIcon errorMessage;

        @NotNull
        private final String screenTitle;

        public DasFailedToLoadAnythingErrorContent(@NotNull String str, @NotNull DasTextWithIcon dasTextWithIcon) {
            Intrinsics.checkNotNullParameter(str, "screenTitle");
            Intrinsics.checkNotNullParameter(dasTextWithIcon, "errorMessage");
            this.screenTitle = str;
            this.errorMessage = dasTextWithIcon;
        }

        public static /* synthetic */ DasFailedToLoadAnythingErrorContent copy$default(DasFailedToLoadAnythingErrorContent dasFailedToLoadAnythingErrorContent, String str, DasTextWithIcon dasTextWithIcon, int i, Object obj) {
            if ((i & 1) != 0) {
                str = dasFailedToLoadAnythingErrorContent.screenTitle;
            }
            if ((i & 2) != 0) {
                dasTextWithIcon = dasFailedToLoadAnythingErrorContent.errorMessage;
            }
            return dasFailedToLoadAnythingErrorContent.copy(str, dasTextWithIcon);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final DasTextWithIcon getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final DasFailedToLoadAnythingErrorContent copy(@NotNull String screenTitle, @NotNull DasTextWithIcon errorMessage) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            return new DasFailedToLoadAnythingErrorContent(screenTitle, errorMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DasFailedToLoadAnythingErrorContent)) {
                return false;
            }
            DasFailedToLoadAnythingErrorContent dasFailedToLoadAnythingErrorContent = (DasFailedToLoadAnythingErrorContent) other;
            return Intrinsics.areEqual(this.screenTitle, dasFailedToLoadAnythingErrorContent.screenTitle) && Intrinsics.areEqual(this.errorMessage, dasFailedToLoadAnythingErrorContent.errorMessage);
        }

        @NotNull
        public final DasTextWithIcon getErrorMessage() {
            return this.errorMessage;
        }

        @NotNull
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            return (this.screenTitle.hashCode() * 31) + this.errorMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "DasFailedToLoadAnythingErrorContent(screenTitle=" + this.screenTitle + ", errorMessage=" + this.errorMessage + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasOfferShowTime;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "label", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "state", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasTextWithIcon;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getState", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DasOfferShowTime {

        @NotNull
        public static final String CHANGED_KEY = "CHANGED";

        @NotNull
        private final TextWithAccessibility label;

        @NotNull
        private final Map<String, DasTextWithIcon> state;

        public DasOfferShowTime(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, DasTextWithIcon> map) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "label");
            Intrinsics.checkNotNullParameter(map, "state");
            this.label = textWithAccessibility;
            this.state = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DasOfferShowTime copy$default(DasOfferShowTime dasOfferShowTime, TextWithAccessibility textWithAccessibility, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = dasOfferShowTime.label;
            }
            if ((i & 2) != 0) {
                map = dasOfferShowTime.state;
            }
            return dasOfferShowTime.copy(textWithAccessibility, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        public final Map<String, DasTextWithIcon> component2() {
            return this.state;
        }

        @NotNull
        public final DasOfferShowTime copy(@NotNull TextWithAccessibility label, @NotNull Map<String, DasTextWithIcon> state) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(state, "state");
            return new DasOfferShowTime(label, state);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DasOfferShowTime)) {
                return false;
            }
            DasOfferShowTime dasOfferShowTime = (DasOfferShowTime) other;
            return Intrinsics.areEqual(this.label, dasOfferShowTime.label) && Intrinsics.areEqual(this.state, dasOfferShowTime.state);
        }

        @NotNull
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        public final Map<String, DasTextWithIcon> getState() {
            return this.state;
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.state.hashCode();
        }

        @NotNull
        public String toString() {
            return "DasOfferShowTime(label=" + this.label + ", state=" + this.state + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasOfferTime;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "label", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "state", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasTextWithIcon;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getState", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DasOfferTime {

        @NotNull
        public static final String CHANGED_KEY = "CHANGED";

        @NotNull
        private final TextWithAccessibility label;

        @NotNull
        private final Map<String, DasTextWithIcon> state;

        public DasOfferTime(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, DasTextWithIcon> map) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "label");
            Intrinsics.checkNotNullParameter(map, "state");
            this.label = textWithAccessibility;
            this.state = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DasOfferTime copy$default(DasOfferTime dasOfferTime, TextWithAccessibility textWithAccessibility, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = dasOfferTime.label;
            }
            if ((i & 2) != 0) {
                map = dasOfferTime.state;
            }
            return dasOfferTime.copy(textWithAccessibility, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        public final Map<String, DasTextWithIcon> component2() {
            return this.state;
        }

        @NotNull
        public final DasOfferTime copy(@NotNull TextWithAccessibility label, @NotNull Map<String, DasTextWithIcon> state) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(state, "state");
            return new DasOfferTime(label, state);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DasOfferTime)) {
                return false;
            }
            DasOfferTime dasOfferTime = (DasOfferTime) other;
            return Intrinsics.areEqual(this.label, dasOfferTime.label) && Intrinsics.areEqual(this.state, dasOfferTime.state);
        }

        @NotNull
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        public final Map<String, DasTextWithIcon> getState() {
            return this.state;
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.state.hashCode();
        }

        @NotNull
        public String toString() {
            return "DasOfferTime(label=" + this.label + ", state=" + this.state + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasReviewErrorBanners;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "unableToLoadSomeInformation", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasErrorBanner;", "<init>", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasErrorBanner;)V", "getUnableToLoadSomeInformation", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasErrorBanner;", "component1", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class DasReviewErrorBanners {

        @NotNull
        private final DasErrorBanner unableToLoadSomeInformation;

        public DasReviewErrorBanners(@NotNull DasErrorBanner dasErrorBanner) {
            Intrinsics.checkNotNullParameter(dasErrorBanner, "unableToLoadSomeInformation");
            this.unableToLoadSomeInformation = dasErrorBanner;
        }

        public static /* synthetic */ DasReviewErrorBanners copy$default(DasReviewErrorBanners dasReviewErrorBanners, DasErrorBanner dasErrorBanner, int i, Object obj) {
            if ((i & 1) != 0) {
                dasErrorBanner = dasReviewErrorBanners.unableToLoadSomeInformation;
            }
            return dasReviewErrorBanners.copy(dasErrorBanner);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final DasErrorBanner getUnableToLoadSomeInformation() {
            return this.unableToLoadSomeInformation;
        }

        @NotNull
        public final DasReviewErrorBanners copy(@NotNull DasErrorBanner unableToLoadSomeInformation) {
            Intrinsics.checkNotNullParameter(unableToLoadSomeInformation, "unableToLoadSomeInformation");
            return new DasReviewErrorBanners(unableToLoadSomeInformation);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DasReviewErrorBanners) && Intrinsics.areEqual(this.unableToLoadSomeInformation, ((DasReviewErrorBanners) other).unableToLoadSomeInformation);
        }

        @NotNull
        public final DasErrorBanner getUnableToLoadSomeInformation() {
            return this.unableToLoadSomeInformation;
        }

        public int hashCode() {
            return this.unableToLoadSomeInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "DasReviewErrorBanners(unableToLoadSomeInformation=" + this.unableToLoadSomeInformation + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$ReviewConfirmationDisclaimer;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMessage", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReviewConfirmationDisclaimer {

        @NotNull
        private final TextWithAccessibility message;

        @NotNull
        private final TextWithAccessibility title;

        public ReviewConfirmationDisclaimer(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "message");
            this.title = textWithAccessibility;
            this.message = textWithAccessibility2;
        }

        public static /* synthetic */ ReviewConfirmationDisclaimer copy$default(ReviewConfirmationDisclaimer reviewConfirmationDisclaimer, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = reviewConfirmationDisclaimer.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = reviewConfirmationDisclaimer.message;
            }
            return reviewConfirmationDisclaimer.copy(textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        @NotNull
        public final ReviewConfirmationDisclaimer copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility message) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(message, "message");
            return new ReviewConfirmationDisclaimer(title, message);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewConfirmationDisclaimer)) {
                return false;
            }
            ReviewConfirmationDisclaimer reviewConfirmationDisclaimer = (ReviewConfirmationDisclaimer) other;
            return Intrinsics.areEqual(this.title, reviewConfirmationDisclaimer.title) && Intrinsics.areEqual(this.message, reviewConfirmationDisclaimer.message);
        }

        @NotNull
        public final TextWithAccessibility getMessage() {
            return this.message;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.message.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewConfirmationDisclaimer(title=" + this.title + ", message=" + this.message + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$ReviewStateScreenContent;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "title", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "footer", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)V", "getTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getFooter", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Companion", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReviewStateScreenContent {

        @NotNull
        public static final String AVAILABLE_STATE_KEY = "AVAILABLE";

        @NotNull
        public static final String CONFIRMED_STATE_KEY = "CONFIRMED";

        @NotNull
        private final TextWithAccessibility footer;

        @NotNull
        private final TextWithAccessibility title;

        public ReviewStateScreenContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "title");
            Intrinsics.checkNotNullParameter(textWithAccessibility2, "footer");
            this.title = textWithAccessibility;
            this.footer = textWithAccessibility2;
        }

        public static /* synthetic */ ReviewStateScreenContent copy$default(ReviewStateScreenContent reviewStateScreenContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = reviewStateScreenContent.title;
            }
            if ((i & 2) != 0) {
                textWithAccessibility2 = reviewStateScreenContent.footer;
            }
            return reviewStateScreenContent.copy(textWithAccessibility, textWithAccessibility2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final TextWithAccessibility getFooter() {
            return this.footer;
        }

        @NotNull
        public final ReviewStateScreenContent copy(@NotNull TextWithAccessibility title, @NotNull TextWithAccessibility footer) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(footer, "footer");
            return new ReviewStateScreenContent(title, footer);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewStateScreenContent)) {
                return false;
            }
            ReviewStateScreenContent reviewStateScreenContent = (ReviewStateScreenContent) other;
            return Intrinsics.areEqual(this.title, reviewStateScreenContent.title) && Intrinsics.areEqual(this.footer, reviewStateScreenContent.footer);
        }

        @NotNull
        public final TextWithAccessibility getFooter() {
            return this.footer;
        }

        @NotNull
        public final TextWithAccessibility getTitle() {
            return this.title;
        }

        public int hashCode() {
            return (this.title.hashCode() * 31) + this.footer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ReviewStateScreenContent(title=" + this.title + ", footer=" + this.footer + ")";
        }
    }

    public ReviewConfirmScreenContent(@NotNull Map<String, ReviewStateScreenContent> map, @NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull String str2, @NotNull DASImportantDetailsLink dASImportantDetailsLink, @NotNull DasOfferTime dasOfferTime, @NotNull DasOfferTime dasOfferTime2, @NotNull DasOfferTime dasOfferTime3, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull BookingNotAvailableDialog bookingNotAvailableDialog, @NotNull DasFailedToLoadAnythingErrorContent dasFailedToLoadAnythingErrorContent, @NotNull DasReviewErrorBanners dasReviewErrorBanners, @NotNull ReviewConfirmationDisclaimer reviewConfirmationDisclaimer) {
        Intrinsics.checkNotNullParameter(map, "state");
        Intrinsics.checkNotNullParameter(textWithAccessibility, "loaderContent");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "productType");
        Intrinsics.checkNotNullParameter(str, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(str2, "validDateText");
        Intrinsics.checkNotNullParameter(dASImportantDetailsLink, "importantDetailsLink");
        Intrinsics.checkNotNullParameter(dasOfferTime, "offerTime");
        Intrinsics.checkNotNullParameter(dasOfferTime2, "offerTimeShowTime");
        Intrinsics.checkNotNullParameter(dasOfferTime3, "showtime");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "partySectionTitle");
        Intrinsics.checkNotNullParameter(bookingNotAvailableDialog, "bookingNotAvailableError");
        Intrinsics.checkNotNullParameter(dasFailedToLoadAnythingErrorContent, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(dasReviewErrorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(reviewConfirmationDisclaimer, "confirmationDisclaimer");
        this.state = map;
        this.loaderContent = textWithAccessibility;
        this.productType = textWithAccessibility2;
        this.heightRequirementAccessibility = str;
        this.validDateText = str2;
        this.importantDetailsLink = dASImportantDetailsLink;
        this.offerTime = dasOfferTime;
        this.offerTimeShowTime = dasOfferTime2;
        this.showtime = dasOfferTime3;
        this.partySectionTitle = textWithAccessibility3;
        this.bookingNotAvailableError = bookingNotAvailableDialog;
        this.failedToLoadAnythingError = dasFailedToLoadAnythingErrorContent;
        this.errorBanners = dasReviewErrorBanners;
        this.confirmationDisclaimer = reviewConfirmationDisclaimer;
    }

    @NotNull
    public final Map<String, ReviewStateScreenContent> component1() {
        return this.state;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final BookingNotAvailableDialog getBookingNotAvailableError() {
        return this.bookingNotAvailableError;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final DasFailedToLoadAnythingErrorContent getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final DasReviewErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final ReviewConfirmationDisclaimer getConfirmationDisclaimer() {
        return this.confirmationDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getLoaderContent() {
        return this.loaderContent;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TextWithAccessibility getProductType() {
        return this.productType;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValidDateText() {
        return this.validDateText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final DASImportantDetailsLink getImportantDetailsLink() {
        return this.importantDetailsLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final DasOfferTime getOfferTime() {
        return this.offerTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final DasOfferTime getOfferTimeShowTime() {
        return this.offerTimeShowTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final DasOfferTime getShowtime() {
        return this.showtime;
    }

    @NotNull
    public final ReviewConfirmScreenContent copy(@NotNull Map<String, ReviewStateScreenContent> state, @NotNull TextWithAccessibility loaderContent, @NotNull TextWithAccessibility productType, @NotNull String heightRequirementAccessibility, @NotNull String validDateText, @NotNull DASImportantDetailsLink importantDetailsLink, @NotNull DasOfferTime offerTime, @NotNull DasOfferTime offerTimeShowTime, @NotNull DasOfferTime showtime, @NotNull TextWithAccessibility partySectionTitle, @NotNull BookingNotAvailableDialog bookingNotAvailableError, @NotNull DasFailedToLoadAnythingErrorContent failedToLoadAnythingError, @NotNull DasReviewErrorBanners errorBanners, @NotNull ReviewConfirmationDisclaimer confirmationDisclaimer) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(loaderContent, "loaderContent");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(heightRequirementAccessibility, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(validDateText, "validDateText");
        Intrinsics.checkNotNullParameter(importantDetailsLink, "importantDetailsLink");
        Intrinsics.checkNotNullParameter(offerTime, "offerTime");
        Intrinsics.checkNotNullParameter(offerTimeShowTime, "offerTimeShowTime");
        Intrinsics.checkNotNullParameter(showtime, "showtime");
        Intrinsics.checkNotNullParameter(partySectionTitle, "partySectionTitle");
        Intrinsics.checkNotNullParameter(bookingNotAvailableError, "bookingNotAvailableError");
        Intrinsics.checkNotNullParameter(failedToLoadAnythingError, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(confirmationDisclaimer, "confirmationDisclaimer");
        return new ReviewConfirmScreenContent(state, loaderContent, productType, heightRequirementAccessibility, validDateText, importantDetailsLink, offerTime, offerTimeShowTime, showtime, partySectionTitle, bookingNotAvailableError, failedToLoadAnythingError, errorBanners, confirmationDisclaimer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewConfirmScreenContent)) {
            return false;
        }
        ReviewConfirmScreenContent reviewConfirmScreenContent = (ReviewConfirmScreenContent) other;
        return Intrinsics.areEqual(this.state, reviewConfirmScreenContent.state) && Intrinsics.areEqual(this.loaderContent, reviewConfirmScreenContent.loaderContent) && Intrinsics.areEqual(this.productType, reviewConfirmScreenContent.productType) && Intrinsics.areEqual(this.heightRequirementAccessibility, reviewConfirmScreenContent.heightRequirementAccessibility) && Intrinsics.areEqual(this.validDateText, reviewConfirmScreenContent.validDateText) && Intrinsics.areEqual(this.importantDetailsLink, reviewConfirmScreenContent.importantDetailsLink) && Intrinsics.areEqual(this.offerTime, reviewConfirmScreenContent.offerTime) && Intrinsics.areEqual(this.offerTimeShowTime, reviewConfirmScreenContent.offerTimeShowTime) && Intrinsics.areEqual(this.showtime, reviewConfirmScreenContent.showtime) && Intrinsics.areEqual(this.partySectionTitle, reviewConfirmScreenContent.partySectionTitle) && Intrinsics.areEqual(this.bookingNotAvailableError, reviewConfirmScreenContent.bookingNotAvailableError) && Intrinsics.areEqual(this.failedToLoadAnythingError, reviewConfirmScreenContent.failedToLoadAnythingError) && Intrinsics.areEqual(this.errorBanners, reviewConfirmScreenContent.errorBanners) && Intrinsics.areEqual(this.confirmationDisclaimer, reviewConfirmScreenContent.confirmationDisclaimer);
    }

    @NotNull
    public final BookingNotAvailableDialog getBookingNotAvailableError() {
        return this.bookingNotAvailableError;
    }

    @NotNull
    public final ReviewConfirmationDisclaimer getConfirmationDisclaimer() {
        return this.confirmationDisclaimer;
    }

    @NotNull
    public final DasReviewErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    public final DasFailedToLoadAnythingErrorContent getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @NotNull
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    public final String getHeightRequirementAccessibilityText(@NotNull String heightText) {
        Intrinsics.checkNotNullParameter(heightText, "heightText");
        return StringsKt.replace$default(this.heightRequirementAccessibility, HEIGHT_REQUIRED_PLACEHOLDER, heightText, false, 4, (Object) null);
    }

    @NotNull
    public final DASImportantDetailsLink getImportantDetailsLink() {
        return this.importantDetailsLink;
    }

    @NotNull
    public final TextWithAccessibility getLoaderContent() {
        return this.loaderContent;
    }

    @NotNull
    public final DasOfferTime getOfferTime() {
        return this.offerTime;
    }

    @NotNull
    public final DasOfferTime getOfferTimeShowTime() {
        return this.offerTimeShowTime;
    }

    @NotNull
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    public final TextWithAccessibility getPartySectionTitleTextWithAccessibility(int partySize) {
        return PartyCountSubstitutionKt.substitutingPartyCount(this.partySectionTitle, partySize);
    }

    @NotNull
    public final TextWithAccessibility getProductType() {
        return this.productType;
    }

    @NotNull
    public final TextWithAccessibility getReturnBetweenTimeText(@NotNull String startTimeString, @NotNull String endTimeString) {
        Intrinsics.checkNotNullParameter(startTimeString, "startTimeString");
        Intrinsics.checkNotNullParameter(endTimeString, "endTimeString");
        return new TextWithAccessibility(StringsKt.replace$default(StringsKt.replace$default(this.offerTimeShowTime.getLabel().getText(), RETURN_TIME_START_TIME, startTimeString, false, 4, (Object) null), RETURN_TIME_END_TIME, endTimeString, false, 4, (Object) null), StringsKt.replace$default(StringsKt.replace$default(this.offerTimeShowTime.getLabel().getAccessibilityText(), RETURN_TIME_START_TIME, startTimeString, false, 4, (Object) null), RETURN_TIME_END_TIME, endTimeString, false, 4, (Object) null));
    }

    @NotNull
    public final TextWithAccessibility getReturnShowtimeText(@NotNull String returnShowString) {
        Intrinsics.checkNotNullParameter(returnShowString, "returnShowString");
        return new TextWithAccessibility(StringsKt.replace$default(this.showtime.getLabel().getText(), RETURN_TIME_START_TIME, returnShowString, false, 4, (Object) null), StringsKt.replace$default(this.showtime.getLabel().getAccessibilityText(), RETURN_TIME_START_TIME, returnShowString, false, 4, (Object) null));
    }

    @NotNull
    public final TextWithAccessibility getReturnTimeText(@NotNull String returnTimeString) {
        Intrinsics.checkNotNullParameter(returnTimeString, "returnTimeString");
        return new TextWithAccessibility(StringsKt.replace$default(this.offerTime.getLabel().getText(), RETURN_TIME_PLACEHOLDER, returnTimeString, false, 4, (Object) null), StringsKt.replace$default(this.offerTime.getLabel().getAccessibilityText(), RETURN_TIME_PLACEHOLDER, returnTimeString, false, 4, (Object) null));
    }

    @NotNull
    public final DasOfferTime getShowtime() {
        return this.showtime;
    }

    @NotNull
    public final Map<String, ReviewStateScreenContent> getState() {
        return this.state;
    }

    @NotNull
    public final String getValidDateText() {
        return this.validDateText;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.state.hashCode() * 31) + this.loaderContent.hashCode()) * 31) + this.productType.hashCode()) * 31) + this.heightRequirementAccessibility.hashCode()) * 31) + this.validDateText.hashCode()) * 31) + this.importantDetailsLink.hashCode()) * 31) + this.offerTime.hashCode()) * 31) + this.offerTimeShowTime.hashCode()) * 31) + this.showtime.hashCode()) * 31) + this.partySectionTitle.hashCode()) * 31) + this.bookingNotAvailableError.hashCode()) * 31) + this.failedToLoadAnythingError.hashCode()) * 31) + this.errorBanners.hashCode()) * 31) + this.confirmationDisclaimer.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReviewConfirmScreenContent(state=" + this.state + ", loaderContent=" + this.loaderContent + ", productType=" + this.productType + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", validDateText=" + this.validDateText + ", importantDetailsLink=" + this.importantDetailsLink + ", offerTime=" + this.offerTime + ", offerTimeShowTime=" + this.offerTimeShowTime + ", showtime=" + this.showtime + ", partySectionTitle=" + this.partySectionTitle + ", bookingNotAvailableError=" + this.bookingNotAvailableError + ", failedToLoadAnythingError=" + this.failedToLoadAnythingError + ", errorBanners=" + this.errorBanners + ", confirmationDisclaimer=" + this.confirmationDisclaimer + ")";
    }
}
