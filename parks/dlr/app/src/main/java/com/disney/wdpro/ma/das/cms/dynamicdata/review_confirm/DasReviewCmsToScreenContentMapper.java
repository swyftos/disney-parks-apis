package com.disney.wdpro.ma.das.cms.dynamicdata.review_confirm;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCMSDocument;
import com.disney.wdpro.ma.das.cms.dynamicdata.DasCmsTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.Review;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasErrorBanner;
import com.disney.wdpro.ma.das.cms.dynamicdata.common.DasTextWithIcon;
import com.disney.wdpro.ma.das.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.das.cms.dynamicdata.crash.DasMissingMappingException;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import java.util.ArrayList;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010!R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\"R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#¨\u0006$"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/DasReviewCmsToScreenContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCmsTextWithIcon;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/common/DasTextWithIcon;", "assetTypeMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCMSDocument;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "input", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasReviewErrorBanners;", "mapErrorBanners", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;)Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasReviewErrorBanners;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$BookingNotAvailableDialog;", "mapBookingNotAvailableDialog", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;)Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$BookingNotAvailableDialog;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$ReviewStateScreenContent;", "getScreenStatesMap", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;)Ljava/util/Map;", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasOfferTime;", "mapOfferTime", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;)Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent$DasOfferTime;", "mapOfferTimeShow", "mapShowTime", "map", "(Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;)Lcom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/ReviewConfirmScreenContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasReviewCmsToScreenContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasReviewCmsToScreenContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/DasReviewCmsToScreenContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 CrashHelperExtensions.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/crash/CrashHelperExtensionsKt\n*L\n1#1,142:1\n1#2:143\n1#2:160\n1#2:175\n1#2:190\n126#3:144\n153#3,3:145\n136#3,9:150\n216#3:159\n217#3:161\n145#3:162\n136#3,9:165\n216#3:174\n217#3:176\n145#3:177\n136#3,9:180\n216#3:189\n217#3:191\n145#3:192\n11#4,2:148\n11#4,2:163\n11#4,2:178\n11#4,2:193\n*S KotlinDebug\n*F\n+ 1 DasReviewCmsToScreenContentMapper.kt\ncom/disney/wdpro/ma/das/cms/dynamicdata/review_confirm/DasReviewCmsToScreenContentMapper\n*L\n113#1:160\n124#1:175\n135#1:190\n100#1:144\n100#1:145,3\n113#1:150,9\n113#1:159\n113#1:161\n113#1:162\n124#1:165,9\n124#1:174\n124#1:176\n124#1:177\n135#1:180,9\n135#1:189\n135#1:191\n135#1:192\n106#1:148,2\n116#1:163,2\n127#1:178,2\n138#1:193,2\n*E\n"})
public final class DasReviewCmsToScreenContentMapper implements ModelMapper<Review, ReviewConfirmScreenContent> {

    @NotNull
    private final MAAssetCache<DasCMSDocument> assetCache;

    @NotNull
    private final ModelMapper<DasCmsTextWithIcon, DasTextWithIcon> assetTypeMapper;

    @NotNull
    private final o crashHelper;

    @Inject
    public DasReviewCmsToScreenContentMapper(@NotNull o oVar, @NotNull ModelMapper<DasCmsTextWithIcon, DasTextWithIcon> modelMapper, @NotNull MAAssetCache<DasCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(modelMapper, "assetTypeMapper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.assetTypeMapper = modelMapper;
        this.assetCache = mAAssetCache;
    }

    private final Map<String, ReviewConfirmScreenContent.ReviewStateScreenContent> getScreenStatesMap(Review input) {
        Map<String, Review.ReviewScreenState> state = input.getState();
        if (state != null) {
            ArrayList arrayList = new ArrayList(state.size());
            for (Map.Entry<String, Review.ReviewScreenState> entry : state.entrySet()) {
                TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
                arrayList.add(TuplesKt.to(entry.getKey(), new ReviewConfirmScreenContent.ReviewStateScreenContent(companion.toAccessibilityText(entry.getValue().getScreenTitle(), entry.getValue().getScreenTitleAccessibility()), companion.toAccessibilityText(entry.getValue().getFooterCta(), entry.getValue().getFooterCtaAccessibility()))));
            }
            Map<String, ReviewConfirmScreenContent.ReviewStateScreenContent> map = MapsKt.toMap(arrayList);
            if (map != null) {
                return map;
            }
        }
        this.crashHelper.recordHandledException(new DasMissingMappingException("state"));
        return MapsKt.emptyMap();
    }

    private final ReviewConfirmScreenContent.BookingNotAvailableDialog mapBookingNotAvailableDialog(Review input) {
        if (input.getBookingNotAvailableError() == null) {
            this.crashHelper.recordHandledException(new MagicAccessDocumentFieldsNotFoundException(ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "bookingNotAvailableError", (String) null, 4, (DefaultConstructorMarker) null));
            return new ReviewConfirmScreenContent.BookingNotAvailableDialog(ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD);
        }
        Review.BookingNotAvailableError bookingNotAvailableError = input.getBookingNotAvailableError();
        String title = bookingNotAvailableError.getTitle();
        if (title == null) {
            title = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "title");
        }
        String description = bookingNotAvailableError.getDescription();
        if (description == null) {
            description = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "description");
        }
        String ctaText = bookingNotAvailableError.getCtaText();
        if (ctaText == null) {
            ctaText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ctaText");
        }
        return new ReviewConfirmScreenContent.BookingNotAvailableDialog(title, description, ctaText);
    }

    private final ReviewConfirmScreenContent.DasReviewErrorBanners mapErrorBanners(Review input) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        if (input.getErrorBanners() == null) {
            this.crashHelper.recordHandledException(new DasMissingMappingException("errorBanners"));
        }
        Review.ErrorBanners errorBanners = input.getErrorBanners();
        if (errorBanners == null || (strRecordMissingFieldAndReturnString = errorBanners.getUnableToLoadSomeInformationBannerTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "unableToLoadSomeInformationBannerTitle");
        }
        Review.ErrorBanners errorBanners2 = input.getErrorBanners();
        if (errorBanners2 == null || (strRecordMissingFieldAndReturnString2 = errorBanners2.getUnableToLoadSomeInformationBannerMessage()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "unableToLoadSomeInformationBannerMessage");
        }
        return new ReviewConfirmScreenContent.DasReviewErrorBanners(new DasErrorBanner(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    private final ReviewConfirmScreenContent.DasOfferTime mapOfferTime(Review input) {
        Map mapEmptyMap;
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getOfferTimeLabel(), input.getOfferTimeLabelAccessibility());
        Map<String, DasCmsTextWithIcon> offerTimeState = input.getOfferTimeState();
        if (offerTimeState != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, DasCmsTextWithIcon> entry : offerTimeState.entrySet()) {
                DasTextWithIcon dasTextWithIcon = (DasTextWithIcon) this.assetTypeMapper.map(entry.getValue());
                Pair pair = dasTextWithIcon == null ? null : TuplesKt.to(entry.getKey(), dasTextWithIcon);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
                this.crashHelper.recordHandledException(new DasMissingMappingException("offerTimeState"));
                mapEmptyMap = MapsKt.emptyMap();
            }
        } else {
            this.crashHelper.recordHandledException(new DasMissingMappingException("offerTimeState"));
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new ReviewConfirmScreenContent.DasOfferTime(accessibilityText, mapEmptyMap);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    private final ReviewConfirmScreenContent.DasOfferTime mapOfferTimeShow(Review input) {
        Map mapEmptyMap;
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getOfferTimeShowTimeLabel(), input.getOfferTimeShowTimeLabelAccessibility());
        Map<String, DasCmsTextWithIcon> offerTimeShowTimeLabelState = input.getOfferTimeShowTimeLabelState();
        if (offerTimeShowTimeLabelState != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, DasCmsTextWithIcon> entry : offerTimeShowTimeLabelState.entrySet()) {
                DasTextWithIcon dasTextWithIcon = (DasTextWithIcon) this.assetTypeMapper.map(entry.getValue());
                Pair pair = dasTextWithIcon == null ? null : TuplesKt.to(entry.getKey(), dasTextWithIcon);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
                this.crashHelper.recordHandledException(new DasMissingMappingException("offerTimeShowTimeLabelState"));
                mapEmptyMap = MapsKt.emptyMap();
            }
        } else {
            this.crashHelper.recordHandledException(new DasMissingMappingException("offerTimeShowTimeLabelState"));
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new ReviewConfirmScreenContent.DasOfferTime(accessibilityText, mapEmptyMap);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    private final ReviewConfirmScreenContent.DasOfferTime mapShowTime(Review input) {
        Map mapEmptyMap;
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getShowTimeLabel(), input.getShowTimeLabelAccessibility());
        Map<String, DasCmsTextWithIcon> showTimeState = input.getShowTimeState();
        if (showTimeState != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, DasCmsTextWithIcon> entry : showTimeState.entrySet()) {
                DasTextWithIcon dasTextWithIcon = (DasTextWithIcon) this.assetTypeMapper.map(entry.getValue());
                Pair pair = dasTextWithIcon == null ? null : TuplesKt.to(entry.getKey(), dasTextWithIcon);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
                this.crashHelper.recordHandledException(new DasMissingMappingException("showTimeState"));
                mapEmptyMap = MapsKt.emptyMap();
            }
        } else {
            this.crashHelper.recordHandledException(new DasMissingMappingException("showTimeState"));
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new ReviewConfirmScreenContent.DasOfferTime(accessibilityText, mapEmptyMap);
    }

    @NotNull
    public ReviewConfirmScreenContent map(@NotNull Review input) {
        MAAssetType placeHolder;
        String strRecordMissingFieldAndReturnString;
        String screenTitle;
        String assetId;
        Intrinsics.checkNotNullParameter(input, "input");
        Review.RawFailedToLoadAnything failedToLoadAnythingError = input.getFailedToLoadAnythingError();
        if (failedToLoadAnythingError == null || (assetId = failedToLoadAnythingError.getAssetId()) == null || (placeHolder = this.assetCache.get(assetId)) == null) {
            placeHolder = DasDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        Review.RawFailedToLoadAnything failedToLoadAnythingError2 = input.getFailedToLoadAnythingError();
        String text = failedToLoadAnythingError2 != null ? failedToLoadAnythingError2.getText() : null;
        Review.RawFailedToLoadAnything failedToLoadAnythingError3 = input.getFailedToLoadAnythingError();
        DasTextWithIcon dasTextWithIcon = new DasTextWithIcon(placeHolder, companion.toAccessibilityText(text, failedToLoadAnythingError3 != null ? failedToLoadAnythingError3.getTextAccessibility() : null));
        Map<String, ReviewConfirmScreenContent.ReviewStateScreenContent> screenStatesMap = getScreenStatesMap(input);
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getLoaderText(), input.getLoaderTextAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getProductTypeSectionTitle(), input.getProductTypeSectionTitleAccessibility());
        String heightRequirementAccessibility = input.getHeightRequirementAccessibility();
        if (heightRequirementAccessibility == null) {
            heightRequirementAccessibility = ReviewConfirmScreenContent.HEIGHT_REQUIRED_PLACEHOLDER;
        }
        String str = heightRequirementAccessibility;
        String validDateLabel = input.getValidDateLabel();
        if (validDateLabel == null) {
            validDateLabel = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "validDateLabel");
        }
        String str2 = validDateLabel;
        Review.ImportantDetails importantDetails = input.getImportantDetails();
        String text2 = importantDetails != null ? importantDetails.getText() : null;
        Review.ImportantDetails importantDetails2 = input.getImportantDetails();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text2, importantDetails2 != null ? importantDetails2.getAccessibilityText() : null);
        Review.ImportantDetails importantDetails3 = input.getImportantDetails();
        if (importantDetails3 == null || (strRecordMissingFieldAndReturnString = importantDetails3.getLink()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "importantDetails");
        }
        ReviewConfirmScreenContent.DASImportantDetailsLink dASImportantDetailsLink = new ReviewConfirmScreenContent.DASImportantDetailsLink(accessibilityText3, strRecordMissingFieldAndReturnString);
        ReviewConfirmScreenContent.DasOfferTime dasOfferTimeMapOfferTime = mapOfferTime(input);
        ReviewConfirmScreenContent.DasOfferTime dasOfferTimeMapOfferTimeShow = mapOfferTimeShow(input);
        ReviewConfirmScreenContent.DasOfferTime dasOfferTimeMapShowTime = mapShowTime(input);
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getPartySectionTitle(), input.getPartySectionTitleAccessibility());
        ReviewConfirmScreenContent.BookingNotAvailableDialog bookingNotAvailableDialogMapBookingNotAvailableDialog = mapBookingNotAvailableDialog(input);
        Review.RawFailedToLoadAnything failedToLoadAnythingError4 = input.getFailedToLoadAnythingError();
        if (failedToLoadAnythingError4 == null || (screenTitle = failedToLoadAnythingError4.getScreenTitle()) == null) {
            screenTitle = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        ReviewConfirmScreenContent.DasFailedToLoadAnythingErrorContent dasFailedToLoadAnythingErrorContent = new ReviewConfirmScreenContent.DasFailedToLoadAnythingErrorContent(screenTitle, dasTextWithIcon);
        ReviewConfirmScreenContent.DasReviewErrorBanners dasReviewErrorBannersMapErrorBanners = mapErrorBanners(input);
        Review.ConfirmationDisclaimer confirmationDisclaimer = input.getConfirmationDisclaimer();
        String title = confirmationDisclaimer != null ? confirmationDisclaimer.getTitle() : null;
        Review.ConfirmationDisclaimer confirmationDisclaimer2 = input.getConfirmationDisclaimer();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(title, confirmationDisclaimer2 != null ? confirmationDisclaimer2.getTitleAccessibility() : null);
        Review.ConfirmationDisclaimer confirmationDisclaimer3 = input.getConfirmationDisclaimer();
        String message = confirmationDisclaimer3 != null ? confirmationDisclaimer3.getMessage() : null;
        Review.ConfirmationDisclaimer confirmationDisclaimer4 = input.getConfirmationDisclaimer();
        return new ReviewConfirmScreenContent(screenStatesMap, accessibilityText, accessibilityText2, str, str2, dASImportantDetailsLink, dasOfferTimeMapOfferTime, dasOfferTimeMapOfferTimeShow, dasOfferTimeMapShowTime, accessibilityText4, bookingNotAvailableDialogMapBookingNotAvailableDialog, dasFailedToLoadAnythingErrorContent, dasReviewErrorBannersMapErrorBanners, new ReviewConfirmScreenContent.ReviewConfirmationDisclaimer(accessibilityText5, companion.toAccessibilityText(message, confirmationDisclaimer4 != null ? confirmationDisclaimer4.getMessageAccessibility() : null)));
    }
}
