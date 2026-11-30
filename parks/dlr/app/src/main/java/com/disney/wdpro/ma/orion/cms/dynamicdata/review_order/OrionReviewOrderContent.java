package com.disney.wdpro.ma.orion.cms.dynamicdata.review_order;

import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBanner;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionPartyIneligibleReason;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.newrelic.agent.android.util.Streams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001:\u0005cdefgBË\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\f\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\f\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u0012\u0006\u0010\u001d\u001a\u00020\u0003\u0012\u0006\u0010\u001e\u001a\u00020\u0003\u0012\u0006\u0010\u001f\u001a\u00020\u0003\u0012\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\"0!¢\u0006\u0004\b#\u0010$J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0003HÆ\u0003J\t\u0010G\u001a\u00020\u0006HÆ\u0003J\t\u0010H\u001a\u00020\u0006HÆ\u0003J\t\u0010I\u001a\u00020\u0006HÆ\u0003J\t\u0010J\u001a\u00020\u0006HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\fHÆ\u0003J\t\u0010M\u001a\u00020\u0003HÆ\u0003J\t\u0010N\u001a\u00020\u000fHÆ\u0003J\t\u0010O\u001a\u00020\u0011HÆ\u0003J\t\u0010P\u001a\u00020\u0003HÆ\u0003J\t\u0010Q\u001a\u00020\fHÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\t\u0010S\u001a\u00020\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0017HÆ\u0003J\t\u0010U\u001a\u00020\fHÆ\u0003J\t\u0010V\u001a\u00020\u001aHÆ\u0003J\t\u0010W\u001a\u00020\u001cHÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\u0003HÆ\u0003J\t\u0010Z\u001a\u00020\u0003HÆ\u0003J\u0015\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\"0!HÆ\u0003Jû\u0001\u0010\\\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\f2\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u00032\b\b\u0002\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u001f\u001a\u00020\u00032\u0014\b\u0002\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\"0!HÆ\u0001J\u0013\u0010]\u001a\u00020^2\b\u0010_\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010`\u001a\u00020aHÖ\u0001J\t\u0010b\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010&R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010)R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b+\u0010)R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b,\u0010)R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010&R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010&R\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b1\u00102R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010&R\u0011\u0010\u0013\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b6\u0010/R\u0011\u0010\u0014\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010&R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010&R\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0011\u0010\u0018\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b;\u0010/R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0011\u0010\u001d\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b@\u0010&R\u0011\u0010\u001e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bA\u0010&R\u0011\u0010\u001f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bB\u0010&R\u001d\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\"0!¢\u0006\b\n\u0000\u001a\u0004\bC\u0010D¨\u0006h"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "productType", "heightRequirementAccessibility", "", "totalPriceAccessibility", "validDateText", "pricePerGuestText", "arriveBetween", "flexBookingAfterPurchase", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "flexProductTypeText", "importantDetailsLink", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionImportantDetailsLink;", "offerTime", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;", "partySectionTitle", "ineligibleToBookState", "legalDisclaimer", "continueButton", "offerNotAvailableError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "failedToLoadAnythingError", "soldOutError", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;", "errorBanners", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;", "individualLightningLaneProductTitle", "geniePlusPurchaseProductTitle", "geniePlusLightningLaneProductTitle", "ineligibleReasons", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionPartyIneligibleReason;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionImportantDetailsLink;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getProductType", "getHeightRequirementAccessibility", "()Ljava/lang/String;", "getTotalPriceAccessibility", "getValidDateText", "getPricePerGuestText", "getArriveBetween", "getFlexBookingAfterPurchase", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "getFlexProductTypeText", "getImportantDetailsLink", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionImportantDetailsLink;", "getOfferTime", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;", "getPartySectionTitle", "getIneligibleToBookState", "getLegalDisclaimer", "getContinueButton", "getOfferNotAvailableError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "getFailedToLoadAnythingError", "getSoldOutError", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;", "getErrorBanners", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;", "getIndividualLightningLaneProductTitle", "getGeniePlusPurchaseProductTitle", "getGeniePlusLightningLaneProductTitle", "getIneligibleReasons", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", "", "other", "hashCode", "", "toString", "OrionExperienceSoldOutError", "OrionImportantDetailsLink", "OrionOfferNotAvailableDialog", "OrionOfferTime", "OrionReviewOrderErrorBanners", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionReviewOrderContent {

    @NotNull
    private final TextWithAccessibility arriveBetween;

    @NotNull
    private final TextWithAccessibility continueButton;

    @NotNull
    private final OrionReviewOrderErrorBanners errorBanners;

    @NotNull
    private final OrionTextWithIcon failedToLoadAnythingError;

    @NotNull
    private final OrionTextWithIcon flexBookingAfterPurchase;

    @NotNull
    private final TextWithAccessibility flexProductTypeText;

    @NotNull
    private final TextWithAccessibility geniePlusLightningLaneProductTitle;

    @NotNull
    private final TextWithAccessibility geniePlusPurchaseProductTitle;

    @NotNull
    private final String heightRequirementAccessibility;

    @NotNull
    private final OrionImportantDetailsLink importantDetailsLink;

    @NotNull
    private final TextWithAccessibility individualLightningLaneProductTitle;

    @NotNull
    private final Map<String, OrionPartyIneligibleReason> ineligibleReasons;

    @NotNull
    private final OrionTextWithIcon ineligibleToBookState;

    @NotNull
    private final TextWithAccessibility legalDisclaimer;

    @NotNull
    private final OrionOfferNotAvailableDialog offerNotAvailableError;

    @NotNull
    private final OrionOfferTime offerTime;

    @NotNull
    private final TextWithAccessibility partySectionTitle;

    @NotNull
    private final String pricePerGuestText;

    @NotNull
    private final TextWithAccessibility productType;

    @NotNull
    private final TextWithAccessibility screenTitle;

    @NotNull
    private final OrionExperienceSoldOutError soldOutError;

    @NotNull
    private final String totalPriceAccessibility;

    @NotNull
    private final String validDateText;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;", "", "screenTitle", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "experienceUnavailableRow", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;)V", "getScreenTitle", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getExperienceUnavailableRow", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionExperienceSoldOutError {

        @NotNull
        private final OrionTextWithIcon experienceUnavailableRow;

        @NotNull
        private final TextWithAccessibility screenTitle;

        public OrionExperienceSoldOutError(@NotNull TextWithAccessibility textWithAccessibility, @NotNull OrionTextWithIcon orionTextWithIcon) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
            Intrinsics.checkNotNullParameter(orionTextWithIcon, "experienceUnavailableRow");
            this.screenTitle = textWithAccessibility;
            this.experienceUnavailableRow = orionTextWithIcon;
        }

        public static /* synthetic */ OrionExperienceSoldOutError copy$default(OrionExperienceSoldOutError orionExperienceSoldOutError, TextWithAccessibility textWithAccessibility, OrionTextWithIcon orionTextWithIcon, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionExperienceSoldOutError.screenTitle;
            }
            if ((i & 2) != 0) {
                orionTextWithIcon = orionExperienceSoldOutError.experienceUnavailableRow;
            }
            return orionExperienceSoldOutError.copy(textWithAccessibility, orionTextWithIcon);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final OrionTextWithIcon getExperienceUnavailableRow() {
            return this.experienceUnavailableRow;
        }

        @NotNull
        public final OrionExperienceSoldOutError copy(@NotNull TextWithAccessibility screenTitle, @NotNull OrionTextWithIcon experienceUnavailableRow) {
            Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
            Intrinsics.checkNotNullParameter(experienceUnavailableRow, "experienceUnavailableRow");
            return new OrionExperienceSoldOutError(screenTitle, experienceUnavailableRow);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionExperienceSoldOutError)) {
                return false;
            }
            OrionExperienceSoldOutError orionExperienceSoldOutError = (OrionExperienceSoldOutError) other;
            return Intrinsics.areEqual(this.screenTitle, orionExperienceSoldOutError.screenTitle) && Intrinsics.areEqual(this.experienceUnavailableRow, orionExperienceSoldOutError.experienceUnavailableRow);
        }

        @NotNull
        public final OrionTextWithIcon getExperienceUnavailableRow() {
            return this.experienceUnavailableRow;
        }

        @NotNull
        public final TextWithAccessibility getScreenTitle() {
            return this.screenTitle;
        }

        public int hashCode() {
            return (this.screenTitle.hashCode() * 31) + this.experienceUnavailableRow.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionExperienceSoldOutError(screenTitle=" + this.screenTitle + ", experienceUnavailableRow=" + this.experienceUnavailableRow + ")";
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionImportantDetailsLink;", "", ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT, "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "link", "", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/String;)V", "getText", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getLink", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionImportantDetailsLink {

        @NotNull
        private final String link;

        @NotNull
        private final TextWithAccessibility text;

        public OrionImportantDetailsLink(@NotNull TextWithAccessibility textWithAccessibility, @NotNull String str) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(str, "link");
            this.text = textWithAccessibility;
            this.link = str;
        }

        public static /* synthetic */ OrionImportantDetailsLink copy$default(OrionImportantDetailsLink orionImportantDetailsLink, TextWithAccessibility textWithAccessibility, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionImportantDetailsLink.text;
            }
            if ((i & 2) != 0) {
                str = orionImportantDetailsLink.link;
            }
            return orionImportantDetailsLink.copy(textWithAccessibility, str);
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
        public final OrionImportantDetailsLink copy(@NotNull TextWithAccessibility text, @NotNull String link) {
            Intrinsics.checkNotNullParameter(text, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            Intrinsics.checkNotNullParameter(link, "link");
            return new OrionImportantDetailsLink(text, link);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionImportantDetailsLink)) {
                return false;
            }
            OrionImportantDetailsLink orionImportantDetailsLink = (OrionImportantDetailsLink) other;
            return Intrinsics.areEqual(this.text, orionImportantDetailsLink.text) && Intrinsics.areEqual(this.link, orionImportantDetailsLink.link);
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
            return "OrionImportantDetailsLink(text=" + this.text + ", link=" + this.link + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "", "title", "", AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE, "confirmationButton", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getConfirmationButton", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionOfferNotAvailableDialog {

        @NotNull
        private final String confirmationButton;

        @NotNull
        private final String description;

        @NotNull
        private final String title;

        public OrionOfferNotAvailableDialog(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "title");
            Intrinsics.checkNotNullParameter(str2, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(str3, "confirmationButton");
            this.title = str;
            this.description = str2;
            this.confirmationButton = str3;
        }

        public static /* synthetic */ OrionOfferNotAvailableDialog copy$default(OrionOfferNotAvailableDialog orionOfferNotAvailableDialog, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionOfferNotAvailableDialog.title;
            }
            if ((i & 2) != 0) {
                str2 = orionOfferNotAvailableDialog.description;
            }
            if ((i & 4) != 0) {
                str3 = orionOfferNotAvailableDialog.confirmationButton;
            }
            return orionOfferNotAvailableDialog.copy(str, str2, str3);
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
        public final OrionOfferNotAvailableDialog copy(@NotNull String title, @NotNull String description, @NotNull String confirmationButton) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
            Intrinsics.checkNotNullParameter(confirmationButton, "confirmationButton");
            return new OrionOfferNotAvailableDialog(title, description, confirmationButton);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionOfferNotAvailableDialog)) {
                return false;
            }
            OrionOfferNotAvailableDialog orionOfferNotAvailableDialog = (OrionOfferNotAvailableDialog) other;
            return Intrinsics.areEqual(this.title, orionOfferNotAvailableDialog.title) && Intrinsics.areEqual(this.description, orionOfferNotAvailableDialog.description) && Intrinsics.areEqual(this.confirmationButton, orionOfferNotAvailableDialog.confirmationButton);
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
            return "OrionOfferNotAvailableDialog(title=" + this.title + ", description=" + this.description + ", confirmationButton=" + this.confirmationButton + ")";
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;", "", "label", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "state", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/util/Map;)V", "getLabel", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getState", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionOfferTime {

        @NotNull
        private final TextWithAccessibility label;

        @NotNull
        private final Map<String, OrionTextWithIcon> state;

        public OrionOfferTime(@NotNull TextWithAccessibility textWithAccessibility, @NotNull Map<String, OrionTextWithIcon> map) {
            Intrinsics.checkNotNullParameter(textWithAccessibility, "label");
            Intrinsics.checkNotNullParameter(map, "state");
            this.label = textWithAccessibility;
            this.state = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionOfferTime copy$default(OrionOfferTime orionOfferTime, TextWithAccessibility textWithAccessibility, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                textWithAccessibility = orionOfferTime.label;
            }
            if ((i & 2) != 0) {
                map = orionOfferTime.state;
            }
            return orionOfferTime.copy(textWithAccessibility, map);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        public final Map<String, OrionTextWithIcon> component2() {
            return this.state;
        }

        @NotNull
        public final OrionOfferTime copy(@NotNull TextWithAccessibility label, @NotNull Map<String, OrionTextWithIcon> state) {
            Intrinsics.checkNotNullParameter(label, "label");
            Intrinsics.checkNotNullParameter(state, "state");
            return new OrionOfferTime(label, state);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionOfferTime)) {
                return false;
            }
            OrionOfferTime orionOfferTime = (OrionOfferTime) other;
            return Intrinsics.areEqual(this.label, orionOfferTime.label) && Intrinsics.areEqual(this.state, orionOfferTime.state);
        }

        @NotNull
        public final TextWithAccessibility getLabel() {
            return this.label;
        }

        @NotNull
        public final Map<String, OrionTextWithIcon> getState() {
            return this.state;
        }

        public int hashCode() {
            return (this.label.hashCode() * 31) + this.state.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionOfferTime(label=" + this.label + ", state=" + this.state + ")";
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;", "", "unableToLoadSomeInformation", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "<init>", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;)V", "getUnableToLoadSomeInformation", "()Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionErrorBanner;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionReviewOrderErrorBanners {

        @NotNull
        private final OrionErrorBanner unableToLoadSomeInformation;

        public OrionReviewOrderErrorBanners(@NotNull OrionErrorBanner orionErrorBanner) {
            Intrinsics.checkNotNullParameter(orionErrorBanner, "unableToLoadSomeInformation");
            this.unableToLoadSomeInformation = orionErrorBanner;
        }

        public static /* synthetic */ OrionReviewOrderErrorBanners copy$default(OrionReviewOrderErrorBanners orionReviewOrderErrorBanners, OrionErrorBanner orionErrorBanner, int i, Object obj) {
            if ((i & 1) != 0) {
                orionErrorBanner = orionReviewOrderErrorBanners.unableToLoadSomeInformation;
            }
            return orionReviewOrderErrorBanners.copy(orionErrorBanner);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final OrionErrorBanner getUnableToLoadSomeInformation() {
            return this.unableToLoadSomeInformation;
        }

        @NotNull
        public final OrionReviewOrderErrorBanners copy(@NotNull OrionErrorBanner unableToLoadSomeInformation) {
            Intrinsics.checkNotNullParameter(unableToLoadSomeInformation, "unableToLoadSomeInformation");
            return new OrionReviewOrderErrorBanners(unableToLoadSomeInformation);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OrionReviewOrderErrorBanners) && Intrinsics.areEqual(this.unableToLoadSomeInformation, ((OrionReviewOrderErrorBanners) other).unableToLoadSomeInformation);
        }

        @NotNull
        public final OrionErrorBanner getUnableToLoadSomeInformation() {
            return this.unableToLoadSomeInformation;
        }

        public int hashCode() {
            return this.unableToLoadSomeInformation.hashCode();
        }

        @NotNull
        public String toString() {
            return "OrionReviewOrderErrorBanners(unableToLoadSomeInformation=" + this.unableToLoadSomeInformation + ")";
        }
    }

    public OrionReviewOrderContent(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull TextWithAccessibility textWithAccessibility3, @NotNull OrionTextWithIcon orionTextWithIcon, @NotNull TextWithAccessibility textWithAccessibility4, @NotNull OrionImportantDetailsLink orionImportantDetailsLink, @NotNull OrionOfferTime orionOfferTime, @NotNull TextWithAccessibility textWithAccessibility5, @NotNull OrionTextWithIcon orionTextWithIcon2, @NotNull TextWithAccessibility textWithAccessibility6, @NotNull TextWithAccessibility textWithAccessibility7, @NotNull OrionOfferNotAvailableDialog orionOfferNotAvailableDialog, @NotNull OrionTextWithIcon orionTextWithIcon3, @NotNull OrionExperienceSoldOutError orionExperienceSoldOutError, @NotNull OrionReviewOrderErrorBanners orionReviewOrderErrorBanners, @NotNull TextWithAccessibility textWithAccessibility8, @NotNull TextWithAccessibility textWithAccessibility9, @NotNull TextWithAccessibility textWithAccessibility10, @NotNull Map<String, OrionPartyIneligibleReason> map) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "screenTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "productType");
        Intrinsics.checkNotNullParameter(str, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(str2, "totalPriceAccessibility");
        Intrinsics.checkNotNullParameter(str3, "validDateText");
        Intrinsics.checkNotNullParameter(str4, "pricePerGuestText");
        Intrinsics.checkNotNullParameter(textWithAccessibility3, "arriveBetween");
        Intrinsics.checkNotNullParameter(orionTextWithIcon, "flexBookingAfterPurchase");
        Intrinsics.checkNotNullParameter(textWithAccessibility4, "flexProductTypeText");
        Intrinsics.checkNotNullParameter(orionImportantDetailsLink, "importantDetailsLink");
        Intrinsics.checkNotNullParameter(orionOfferTime, "offerTime");
        Intrinsics.checkNotNullParameter(textWithAccessibility5, "partySectionTitle");
        Intrinsics.checkNotNullParameter(orionTextWithIcon2, "ineligibleToBookState");
        Intrinsics.checkNotNullParameter(textWithAccessibility6, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(textWithAccessibility7, "continueButton");
        Intrinsics.checkNotNullParameter(orionOfferNotAvailableDialog, "offerNotAvailableError");
        Intrinsics.checkNotNullParameter(orionTextWithIcon3, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(orionExperienceSoldOutError, "soldOutError");
        Intrinsics.checkNotNullParameter(orionReviewOrderErrorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(textWithAccessibility8, "individualLightningLaneProductTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility9, "geniePlusPurchaseProductTitle");
        Intrinsics.checkNotNullParameter(textWithAccessibility10, "geniePlusLightningLaneProductTitle");
        Intrinsics.checkNotNullParameter(map, "ineligibleReasons");
        this.screenTitle = textWithAccessibility;
        this.productType = textWithAccessibility2;
        this.heightRequirementAccessibility = str;
        this.totalPriceAccessibility = str2;
        this.validDateText = str3;
        this.pricePerGuestText = str4;
        this.arriveBetween = textWithAccessibility3;
        this.flexBookingAfterPurchase = orionTextWithIcon;
        this.flexProductTypeText = textWithAccessibility4;
        this.importantDetailsLink = orionImportantDetailsLink;
        this.offerTime = orionOfferTime;
        this.partySectionTitle = textWithAccessibility5;
        this.ineligibleToBookState = orionTextWithIcon2;
        this.legalDisclaimer = textWithAccessibility6;
        this.continueButton = textWithAccessibility7;
        this.offerNotAvailableError = orionOfferNotAvailableDialog;
        this.failedToLoadAnythingError = orionTextWithIcon3;
        this.soldOutError = orionExperienceSoldOutError;
        this.errorBanners = orionReviewOrderErrorBanners;
        this.individualLightningLaneProductTitle = textWithAccessibility8;
        this.geniePlusPurchaseProductTitle = textWithAccessibility9;
        this.geniePlusLightningLaneProductTitle = textWithAccessibility10;
        this.ineligibleReasons = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionReviewOrderContent copy$default(OrionReviewOrderContent orionReviewOrderContent, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, String str, String str2, String str3, String str4, TextWithAccessibility textWithAccessibility3, OrionTextWithIcon orionTextWithIcon, TextWithAccessibility textWithAccessibility4, OrionImportantDetailsLink orionImportantDetailsLink, OrionOfferTime orionOfferTime, TextWithAccessibility textWithAccessibility5, OrionTextWithIcon orionTextWithIcon2, TextWithAccessibility textWithAccessibility6, TextWithAccessibility textWithAccessibility7, OrionOfferNotAvailableDialog orionOfferNotAvailableDialog, OrionTextWithIcon orionTextWithIcon3, OrionExperienceSoldOutError orionExperienceSoldOutError, OrionReviewOrderErrorBanners orionReviewOrderErrorBanners, TextWithAccessibility textWithAccessibility8, TextWithAccessibility textWithAccessibility9, TextWithAccessibility textWithAccessibility10, Map map, int i, Object obj) {
        Map map2;
        TextWithAccessibility textWithAccessibility11;
        TextWithAccessibility textWithAccessibility12 = (i & 1) != 0 ? orionReviewOrderContent.screenTitle : textWithAccessibility;
        TextWithAccessibility textWithAccessibility13 = (i & 2) != 0 ? orionReviewOrderContent.productType : textWithAccessibility2;
        String str5 = (i & 4) != 0 ? orionReviewOrderContent.heightRequirementAccessibility : str;
        String str6 = (i & 8) != 0 ? orionReviewOrderContent.totalPriceAccessibility : str2;
        String str7 = (i & 16) != 0 ? orionReviewOrderContent.validDateText : str3;
        String str8 = (i & 32) != 0 ? orionReviewOrderContent.pricePerGuestText : str4;
        TextWithAccessibility textWithAccessibility14 = (i & 64) != 0 ? orionReviewOrderContent.arriveBetween : textWithAccessibility3;
        OrionTextWithIcon orionTextWithIcon4 = (i & Gestures.TYPE_LONG_PRESS) != 0 ? orionReviewOrderContent.flexBookingAfterPurchase : orionTextWithIcon;
        TextWithAccessibility textWithAccessibility15 = (i & 256) != 0 ? orionReviewOrderContent.flexProductTypeText : textWithAccessibility4;
        OrionImportantDetailsLink orionImportantDetailsLink2 = (i & 512) != 0 ? orionReviewOrderContent.importantDetailsLink : orionImportantDetailsLink;
        OrionOfferTime orionOfferTime2 = (i & Defaults.RESPONSE_BODY_LIMIT) != 0 ? orionReviewOrderContent.offerTime : orionOfferTime;
        TextWithAccessibility textWithAccessibility16 = (i & 2048) != 0 ? orionReviewOrderContent.partySectionTitle : textWithAccessibility5;
        OrionTextWithIcon orionTextWithIcon5 = (i & AnalyticsAttribute.ATTRIBUTE_VALUE_MAX_LENGTH) != 0 ? orionReviewOrderContent.ineligibleToBookState : orionTextWithIcon2;
        TextWithAccessibility textWithAccessibility17 = (i & 8192) != 0 ? orionReviewOrderContent.legalDisclaimer : textWithAccessibility6;
        TextWithAccessibility textWithAccessibility18 = textWithAccessibility12;
        TextWithAccessibility textWithAccessibility19 = (i & 16384) != 0 ? orionReviewOrderContent.continueButton : textWithAccessibility7;
        OrionOfferNotAvailableDialog orionOfferNotAvailableDialog2 = (i & MessageValidator.MAX_MESSAGE_LEN) != 0 ? orionReviewOrderContent.offerNotAvailableError : orionOfferNotAvailableDialog;
        OrionTextWithIcon orionTextWithIcon6 = (i & Streams.DEFAULT_BUFFER_SIZE) != 0 ? orionReviewOrderContent.failedToLoadAnythingError : orionTextWithIcon3;
        OrionExperienceSoldOutError orionExperienceSoldOutError2 = (i & 131072) != 0 ? orionReviewOrderContent.soldOutError : orionExperienceSoldOutError;
        OrionReviewOrderErrorBanners orionReviewOrderErrorBanners2 = (i & 262144) != 0 ? orionReviewOrderContent.errorBanners : orionReviewOrderErrorBanners;
        TextWithAccessibility textWithAccessibility20 = (i & 524288) != 0 ? orionReviewOrderContent.individualLightningLaneProductTitle : textWithAccessibility8;
        TextWithAccessibility textWithAccessibility21 = (i & 1048576) != 0 ? orionReviewOrderContent.geniePlusPurchaseProductTitle : textWithAccessibility9;
        TextWithAccessibility textWithAccessibility22 = (i & 2097152) != 0 ? orionReviewOrderContent.geniePlusLightningLaneProductTitle : textWithAccessibility10;
        if ((i & 4194304) != 0) {
            textWithAccessibility11 = textWithAccessibility22;
            map2 = orionReviewOrderContent.ineligibleReasons;
        } else {
            map2 = map;
            textWithAccessibility11 = textWithAccessibility22;
        }
        return orionReviewOrderContent.copy(textWithAccessibility18, textWithAccessibility13, str5, str6, str7, str8, textWithAccessibility14, orionTextWithIcon4, textWithAccessibility15, orionImportantDetailsLink2, orionOfferTime2, textWithAccessibility16, orionTextWithIcon5, textWithAccessibility17, textWithAccessibility19, orionOfferNotAvailableDialog2, orionTextWithIcon6, orionExperienceSoldOutError2, orionReviewOrderErrorBanners2, textWithAccessibility20, textWithAccessibility21, textWithAccessibility11, map2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final OrionImportantDetailsLink getImportantDetailsLink() {
        return this.importantDetailsLink;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final OrionOfferTime getOfferTime() {
        return this.offerTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final OrionTextWithIcon getIneligibleToBookState() {
        return this.ineligibleToBookState;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final TextWithAccessibility getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final TextWithAccessibility getContinueButton() {
        return this.continueButton;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final OrionOfferNotAvailableDialog getOfferNotAvailableError() {
        return this.offerNotAvailableError;
    }

    @NotNull
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final OrionTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @NotNull
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final OrionExperienceSoldOutError getSoldOutError() {
        return this.soldOutError;
    }

    @NotNull
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final OrionReviewOrderErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TextWithAccessibility getProductType() {
        return this.productType;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final TextWithAccessibility getIndividualLightningLaneProductTitle() {
        return this.individualLightningLaneProductTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final TextWithAccessibility getGeniePlusPurchaseProductTitle() {
        return this.geniePlusPurchaseProductTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final TextWithAccessibility getGeniePlusLightningLaneProductTitle() {
        return this.geniePlusLightningLaneProductTitle;
    }

    @NotNull
    public final Map<String, OrionPartyIneligibleReason> component23() {
        return this.ineligibleReasons;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTotalPriceAccessibility() {
        return this.totalPriceAccessibility;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getValidDateText() {
        return this.validDateText;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPricePerGuestText() {
        return this.pricePerGuestText;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final TextWithAccessibility getArriveBetween() {
        return this.arriveBetween;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionTextWithIcon getFlexBookingAfterPurchase() {
        return this.flexBookingAfterPurchase;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final TextWithAccessibility getFlexProductTypeText() {
        return this.flexProductTypeText;
    }

    @NotNull
    public final OrionReviewOrderContent copy(@NotNull TextWithAccessibility screenTitle, @NotNull TextWithAccessibility productType, @NotNull String heightRequirementAccessibility, @NotNull String totalPriceAccessibility, @NotNull String validDateText, @NotNull String pricePerGuestText, @NotNull TextWithAccessibility arriveBetween, @NotNull OrionTextWithIcon flexBookingAfterPurchase, @NotNull TextWithAccessibility flexProductTypeText, @NotNull OrionImportantDetailsLink importantDetailsLink, @NotNull OrionOfferTime offerTime, @NotNull TextWithAccessibility partySectionTitle, @NotNull OrionTextWithIcon ineligibleToBookState, @NotNull TextWithAccessibility legalDisclaimer, @NotNull TextWithAccessibility continueButton, @NotNull OrionOfferNotAvailableDialog offerNotAvailableError, @NotNull OrionTextWithIcon failedToLoadAnythingError, @NotNull OrionExperienceSoldOutError soldOutError, @NotNull OrionReviewOrderErrorBanners errorBanners, @NotNull TextWithAccessibility individualLightningLaneProductTitle, @NotNull TextWithAccessibility geniePlusPurchaseProductTitle, @NotNull TextWithAccessibility geniePlusLightningLaneProductTitle, @NotNull Map<String, OrionPartyIneligibleReason> ineligibleReasons) {
        Intrinsics.checkNotNullParameter(screenTitle, "screenTitle");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(heightRequirementAccessibility, "heightRequirementAccessibility");
        Intrinsics.checkNotNullParameter(totalPriceAccessibility, "totalPriceAccessibility");
        Intrinsics.checkNotNullParameter(validDateText, "validDateText");
        Intrinsics.checkNotNullParameter(pricePerGuestText, "pricePerGuestText");
        Intrinsics.checkNotNullParameter(arriveBetween, "arriveBetween");
        Intrinsics.checkNotNullParameter(flexBookingAfterPurchase, "flexBookingAfterPurchase");
        Intrinsics.checkNotNullParameter(flexProductTypeText, "flexProductTypeText");
        Intrinsics.checkNotNullParameter(importantDetailsLink, "importantDetailsLink");
        Intrinsics.checkNotNullParameter(offerTime, "offerTime");
        Intrinsics.checkNotNullParameter(partySectionTitle, "partySectionTitle");
        Intrinsics.checkNotNullParameter(ineligibleToBookState, "ineligibleToBookState");
        Intrinsics.checkNotNullParameter(legalDisclaimer, "legalDisclaimer");
        Intrinsics.checkNotNullParameter(continueButton, "continueButton");
        Intrinsics.checkNotNullParameter(offerNotAvailableError, "offerNotAvailableError");
        Intrinsics.checkNotNullParameter(failedToLoadAnythingError, "failedToLoadAnythingError");
        Intrinsics.checkNotNullParameter(soldOutError, "soldOutError");
        Intrinsics.checkNotNullParameter(errorBanners, "errorBanners");
        Intrinsics.checkNotNullParameter(individualLightningLaneProductTitle, "individualLightningLaneProductTitle");
        Intrinsics.checkNotNullParameter(geniePlusPurchaseProductTitle, "geniePlusPurchaseProductTitle");
        Intrinsics.checkNotNullParameter(geniePlusLightningLaneProductTitle, "geniePlusLightningLaneProductTitle");
        Intrinsics.checkNotNullParameter(ineligibleReasons, "ineligibleReasons");
        return new OrionReviewOrderContent(screenTitle, productType, heightRequirementAccessibility, totalPriceAccessibility, validDateText, pricePerGuestText, arriveBetween, flexBookingAfterPurchase, flexProductTypeText, importantDetailsLink, offerTime, partySectionTitle, ineligibleToBookState, legalDisclaimer, continueButton, offerNotAvailableError, failedToLoadAnythingError, soldOutError, errorBanners, individualLightningLaneProductTitle, geniePlusPurchaseProductTitle, geniePlusLightningLaneProductTitle, ineligibleReasons);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionReviewOrderContent)) {
            return false;
        }
        OrionReviewOrderContent orionReviewOrderContent = (OrionReviewOrderContent) other;
        return Intrinsics.areEqual(this.screenTitle, orionReviewOrderContent.screenTitle) && Intrinsics.areEqual(this.productType, orionReviewOrderContent.productType) && Intrinsics.areEqual(this.heightRequirementAccessibility, orionReviewOrderContent.heightRequirementAccessibility) && Intrinsics.areEqual(this.totalPriceAccessibility, orionReviewOrderContent.totalPriceAccessibility) && Intrinsics.areEqual(this.validDateText, orionReviewOrderContent.validDateText) && Intrinsics.areEqual(this.pricePerGuestText, orionReviewOrderContent.pricePerGuestText) && Intrinsics.areEqual(this.arriveBetween, orionReviewOrderContent.arriveBetween) && Intrinsics.areEqual(this.flexBookingAfterPurchase, orionReviewOrderContent.flexBookingAfterPurchase) && Intrinsics.areEqual(this.flexProductTypeText, orionReviewOrderContent.flexProductTypeText) && Intrinsics.areEqual(this.importantDetailsLink, orionReviewOrderContent.importantDetailsLink) && Intrinsics.areEqual(this.offerTime, orionReviewOrderContent.offerTime) && Intrinsics.areEqual(this.partySectionTitle, orionReviewOrderContent.partySectionTitle) && Intrinsics.areEqual(this.ineligibleToBookState, orionReviewOrderContent.ineligibleToBookState) && Intrinsics.areEqual(this.legalDisclaimer, orionReviewOrderContent.legalDisclaimer) && Intrinsics.areEqual(this.continueButton, orionReviewOrderContent.continueButton) && Intrinsics.areEqual(this.offerNotAvailableError, orionReviewOrderContent.offerNotAvailableError) && Intrinsics.areEqual(this.failedToLoadAnythingError, orionReviewOrderContent.failedToLoadAnythingError) && Intrinsics.areEqual(this.soldOutError, orionReviewOrderContent.soldOutError) && Intrinsics.areEqual(this.errorBanners, orionReviewOrderContent.errorBanners) && Intrinsics.areEqual(this.individualLightningLaneProductTitle, orionReviewOrderContent.individualLightningLaneProductTitle) && Intrinsics.areEqual(this.geniePlusPurchaseProductTitle, orionReviewOrderContent.geniePlusPurchaseProductTitle) && Intrinsics.areEqual(this.geniePlusLightningLaneProductTitle, orionReviewOrderContent.geniePlusLightningLaneProductTitle) && Intrinsics.areEqual(this.ineligibleReasons, orionReviewOrderContent.ineligibleReasons);
    }

    @NotNull
    public final TextWithAccessibility getArriveBetween() {
        return this.arriveBetween;
    }

    @NotNull
    public final TextWithAccessibility getContinueButton() {
        return this.continueButton;
    }

    @NotNull
    public final OrionReviewOrderErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @NotNull
    public final OrionTextWithIcon getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @NotNull
    public final OrionTextWithIcon getFlexBookingAfterPurchase() {
        return this.flexBookingAfterPurchase;
    }

    @NotNull
    public final TextWithAccessibility getFlexProductTypeText() {
        return this.flexProductTypeText;
    }

    @NotNull
    public final TextWithAccessibility getGeniePlusLightningLaneProductTitle() {
        return this.geniePlusLightningLaneProductTitle;
    }

    @NotNull
    public final TextWithAccessibility getGeniePlusPurchaseProductTitle() {
        return this.geniePlusPurchaseProductTitle;
    }

    @NotNull
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @NotNull
    public final OrionImportantDetailsLink getImportantDetailsLink() {
        return this.importantDetailsLink;
    }

    @NotNull
    public final TextWithAccessibility getIndividualLightningLaneProductTitle() {
        return this.individualLightningLaneProductTitle;
    }

    @NotNull
    public final Map<String, OrionPartyIneligibleReason> getIneligibleReasons() {
        return this.ineligibleReasons;
    }

    @NotNull
    public final OrionTextWithIcon getIneligibleToBookState() {
        return this.ineligibleToBookState;
    }

    @NotNull
    public final TextWithAccessibility getLegalDisclaimer() {
        return this.legalDisclaimer;
    }

    @NotNull
    public final OrionOfferNotAvailableDialog getOfferNotAvailableError() {
        return this.offerNotAvailableError;
    }

    @NotNull
    public final OrionOfferTime getOfferTime() {
        return this.offerTime;
    }

    @NotNull
    public final TextWithAccessibility getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @NotNull
    public final String getPricePerGuestText() {
        return this.pricePerGuestText;
    }

    @NotNull
    public final TextWithAccessibility getProductType() {
        return this.productType;
    }

    @NotNull
    public final TextWithAccessibility getScreenTitle() {
        return this.screenTitle;
    }

    @NotNull
    public final OrionExperienceSoldOutError getSoldOutError() {
        return this.soldOutError;
    }

    @NotNull
    public final String getTotalPriceAccessibility() {
        return this.totalPriceAccessibility;
    }

    @NotNull
    public final String getValidDateText() {
        return this.validDateText;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((((((((((this.screenTitle.hashCode() * 31) + this.productType.hashCode()) * 31) + this.heightRequirementAccessibility.hashCode()) * 31) + this.totalPriceAccessibility.hashCode()) * 31) + this.validDateText.hashCode()) * 31) + this.pricePerGuestText.hashCode()) * 31) + this.arriveBetween.hashCode()) * 31) + this.flexBookingAfterPurchase.hashCode()) * 31) + this.flexProductTypeText.hashCode()) * 31) + this.importantDetailsLink.hashCode()) * 31) + this.offerTime.hashCode()) * 31) + this.partySectionTitle.hashCode()) * 31) + this.ineligibleToBookState.hashCode()) * 31) + this.legalDisclaimer.hashCode()) * 31) + this.continueButton.hashCode()) * 31) + this.offerNotAvailableError.hashCode()) * 31) + this.failedToLoadAnythingError.hashCode()) * 31) + this.soldOutError.hashCode()) * 31) + this.errorBanners.hashCode()) * 31) + this.individualLightningLaneProductTitle.hashCode()) * 31) + this.geniePlusPurchaseProductTitle.hashCode()) * 31) + this.geniePlusLightningLaneProductTitle.hashCode()) * 31) + this.ineligibleReasons.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionReviewOrderContent(screenTitle=" + this.screenTitle + ", productType=" + this.productType + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", totalPriceAccessibility=" + this.totalPriceAccessibility + ", validDateText=" + this.validDateText + ", pricePerGuestText=" + this.pricePerGuestText + ", arriveBetween=" + this.arriveBetween + ", flexBookingAfterPurchase=" + this.flexBookingAfterPurchase + ", flexProductTypeText=" + this.flexProductTypeText + ", importantDetailsLink=" + this.importantDetailsLink + ", offerTime=" + this.offerTime + ", partySectionTitle=" + this.partySectionTitle + ", ineligibleToBookState=" + this.ineligibleToBookState + ", legalDisclaimer=" + this.legalDisclaimer + ", continueButton=" + this.continueButton + ", offerNotAvailableError=" + this.offerNotAvailableError + ", failedToLoadAnythingError=" + this.failedToLoadAnythingError + ", soldOutError=" + this.soldOutError + ", errorBanners=" + this.errorBanners + ", individualLightningLaneProductTitle=" + this.individualLightningLaneProductTitle + ", geniePlusPurchaseProductTitle=" + this.geniePlusPurchaseProductTitle + ", geniePlusLightningLaneProductTitle=" + this.geniePlusLightningLaneProductTitle + ", ineligibleReasons=" + this.ineligibleReasons + ")";
    }
}
