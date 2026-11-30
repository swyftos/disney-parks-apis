package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.couchbase.MagicAccessDocumentValidation;
import com.google.android.gms.vision.barcode.Barcode;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0006cdefghB\u009d\u0002\u0012\u0014\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004\u0012\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f\u0012\b\u0010 \u001a\u0004\u0018\u00010!¢\u0006\u0004\b\"\u0010#J\b\u0010B\u001a\u00020CH\u0016J\u0017\u0010D\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0017\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0017\u0010Q\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003HÆ\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0017\u0010T\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003HÆ\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u001bHÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u001dHÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u001fHÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010!HÆ\u0003JÍ\u0002\u0010[\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010!HÆ\u0001J\u0013\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010_HÖ\u0003J\t\u0010`\u001a\u00020aHÖ\u0001J\t\u0010b\u001a\u00020\u0004HÖ\u0001R\u001f\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010'R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010'R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010'R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b/\u0010'R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u0010'R\u001f\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010%R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b2\u0010'R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010'R\u001f\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010%R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b5\u0010'R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b6\u0010'R\u001f\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010%R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u0010'R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010'R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\b\n\u0000\u001a\u0004\b:\u0010;R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\b\n\u0000\u001a\u0004\b<\u0010=R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b>\u0010?R\u0013\u0010 \u001a\u0004\u0018\u00010!¢\u0006\b\n\u0000\u001a\u0004\b@\u0010A¨\u0006i"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "state", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ReviewScreenState;", "loaderText", "loaderTextAccessibility", "productTypeSectionTitle", "productTypeSectionTitleAccessibility", "heightRequirementAccessibility", "validDateLabel", "importantDetails", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ImportantDetails;", "offerTimeLabel", "offerTimeLabelAccessibility", "offerTimeState", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/DasCmsTextWithIcon;", "offerTimeShowTimeLabel", "offerTimeShowTimeLabelAccessibility", "offerTimeShowTimeLabelState", "showTimeLabel", "showTimeLabelAccessibility", "showTimeState", "partySectionTitle", "partySectionTitleAccessibility", "bookingNotAvailableError", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$BookingNotAvailableError;", "failedToLoadAnythingError", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$RawFailedToLoadAnything;", "errorBanners", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ErrorBanners;", "confirmationDisclaimer", "Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ConfirmationDisclaimer;", "<init>", "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ImportantDetails;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$BookingNotAvailableError;Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$RawFailedToLoadAnything;Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ErrorBanners;Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ConfirmationDisclaimer;)V", "getState", "()Ljava/util/Map;", "getLoaderText", "()Ljava/lang/String;", "getLoaderTextAccessibility", "getProductTypeSectionTitle", "getProductTypeSectionTitleAccessibility", "getHeightRequirementAccessibility", "getValidDateLabel", "getImportantDetails", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ImportantDetails;", "getOfferTimeLabel", "getOfferTimeLabelAccessibility", "getOfferTimeState", "getOfferTimeShowTimeLabel", "getOfferTimeShowTimeLabelAccessibility", "getOfferTimeShowTimeLabelState", "getShowTimeLabel", "getShowTimeLabelAccessibility", "getShowTimeState", "getPartySectionTitle", "getPartySectionTitleAccessibility", "getBookingNotAvailableError", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$BookingNotAvailableError;", "getFailedToLoadAnythingError", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$RawFailedToLoadAnything;", "getErrorBanners", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ErrorBanners;", "getConfirmationDisclaimer", "()Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ConfirmationDisclaimer;", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "BookingNotAvailableError", "ErrorBanners", "ConfirmationDisclaimer", "ReviewScreenState", "RawFailedToLoadAnything", "ImportantDetails", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Review implements MagicAccessDocumentValidation {

    @Nullable
    private final BookingNotAvailableError bookingNotAvailableError;

    @Nullable
    private final ConfirmationDisclaimer confirmationDisclaimer;

    @Nullable
    private final ErrorBanners errorBanners;

    @Nullable
    private final RawFailedToLoadAnything failedToLoadAnythingError;

    @Nullable
    private final String heightRequirementAccessibility;

    @Nullable
    private final ImportantDetails importantDetails;

    @Nullable
    private final String loaderText;

    @Nullable
    private final String loaderTextAccessibility;

    @Nullable
    private final String offerTimeLabel;

    @Nullable
    private final String offerTimeLabelAccessibility;

    @Nullable
    private final String offerTimeShowTimeLabel;

    @Nullable
    private final String offerTimeShowTimeLabelAccessibility;

    @Nullable
    private final Map<String, DasCmsTextWithIcon> offerTimeShowTimeLabelState;

    @Nullable
    private final Map<String, DasCmsTextWithIcon> offerTimeState;

    @Nullable
    private final String partySectionTitle;

    @Nullable
    private final String partySectionTitleAccessibility;

    @Nullable
    private final String productTypeSectionTitle;

    @Nullable
    private final String productTypeSectionTitleAccessibility;

    @Nullable
    private final String showTimeLabel;

    @Nullable
    private final String showTimeLabelAccessibility;

    @Nullable
    private final Map<String, DasCmsTextWithIcon> showTimeState;

    @Nullable
    private final Map<String, ReviewScreenState> state;

    @Nullable
    private final String validDateLabel;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$BookingNotAvailableError;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "title", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "description", "ctaText", "ctaAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getDescription", "getCtaText", "getCtaAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class BookingNotAvailableError {

        @Nullable
        private final String ctaAccessibility;

        @Nullable
        private final String ctaText;

        @Nullable
        private final String description;

        @Nullable
        private final String title;

        public BookingNotAvailableError(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.title = str;
            this.description = str2;
            this.ctaText = str3;
            this.ctaAccessibility = str4;
        }

        public static /* synthetic */ BookingNotAvailableError copy$default(BookingNotAvailableError bookingNotAvailableError, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bookingNotAvailableError.title;
            }
            if ((i & 2) != 0) {
                str2 = bookingNotAvailableError.description;
            }
            if ((i & 4) != 0) {
                str3 = bookingNotAvailableError.ctaText;
            }
            if ((i & 8) != 0) {
                str4 = bookingNotAvailableError.ctaAccessibility;
            }
            return bookingNotAvailableError.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getCtaAccessibility() {
            return this.ctaAccessibility;
        }

        @NotNull
        public final BookingNotAvailableError copy(@Nullable String title, @Nullable String description, @Nullable String ctaText, @Nullable String ctaAccessibility) {
            return new BookingNotAvailableError(title, description, ctaText, ctaAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BookingNotAvailableError)) {
                return false;
            }
            BookingNotAvailableError bookingNotAvailableError = (BookingNotAvailableError) other;
            return Intrinsics.areEqual(this.title, bookingNotAvailableError.title) && Intrinsics.areEqual(this.description, bookingNotAvailableError.description) && Intrinsics.areEqual(this.ctaText, bookingNotAvailableError.ctaText) && Intrinsics.areEqual(this.ctaAccessibility, bookingNotAvailableError.ctaAccessibility);
        }

        @Nullable
        public final String getCtaAccessibility() {
            return this.ctaAccessibility;
        }

        @Nullable
        public final String getCtaText() {
            return this.ctaText;
        }

        @Nullable
        public final String getDescription() {
            return this.description;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.description;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.ctaText;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.ctaAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "BookingNotAvailableError(title=" + this.title + ", description=" + this.description + ", ctaText=" + this.ctaText + ", ctaAccessibility=" + this.ctaAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ConfirmationDisclaimer;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "title", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "titleAccessibility", "message", "messageAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getTitleAccessibility", "getMessage", "getMessageAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ConfirmationDisclaimer {

        @Nullable
        private final String message;

        @Nullable
        private final String messageAccessibility;

        @Nullable
        private final String title;

        @Nullable
        private final String titleAccessibility;

        public ConfirmationDisclaimer(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.title = str;
            this.titleAccessibility = str2;
            this.message = str3;
            this.messageAccessibility = str4;
        }

        public static /* synthetic */ ConfirmationDisclaimer copy$default(ConfirmationDisclaimer confirmationDisclaimer, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = confirmationDisclaimer.title;
            }
            if ((i & 2) != 0) {
                str2 = confirmationDisclaimer.titleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = confirmationDisclaimer.message;
            }
            if ((i & 8) != 0) {
                str4 = confirmationDisclaimer.messageAccessibility;
            }
            return confirmationDisclaimer.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMessageAccessibility() {
            return this.messageAccessibility;
        }

        @NotNull
        public final ConfirmationDisclaimer copy(@Nullable String title, @Nullable String titleAccessibility, @Nullable String message, @Nullable String messageAccessibility) {
            return new ConfirmationDisclaimer(title, titleAccessibility, message, messageAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConfirmationDisclaimer)) {
                return false;
            }
            ConfirmationDisclaimer confirmationDisclaimer = (ConfirmationDisclaimer) other;
            return Intrinsics.areEqual(this.title, confirmationDisclaimer.title) && Intrinsics.areEqual(this.titleAccessibility, confirmationDisclaimer.titleAccessibility) && Intrinsics.areEqual(this.message, confirmationDisclaimer.message) && Intrinsics.areEqual(this.messageAccessibility, confirmationDisclaimer.messageAccessibility);
        }

        @Nullable
        public final String getMessage() {
            return this.message;
        }

        @Nullable
        public final String getMessageAccessibility() {
            return this.messageAccessibility;
        }

        @Nullable
        public final String getTitle() {
            return this.title;
        }

        @Nullable
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.titleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.message;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.messageAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ConfirmationDisclaimer(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", message=" + this.message + ", messageAccessibility=" + this.messageAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ErrorBanners;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "unableToLoadSomeInformationBannerTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "unableToLoadSomeInformationBannerMessage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getUnableToLoadSomeInformationBannerTitle", "()Ljava/lang/String;", "getUnableToLoadSomeInformationBannerMessage", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ErrorBanners {

        @Nullable
        private final String unableToLoadSomeInformationBannerMessage;

        @Nullable
        private final String unableToLoadSomeInformationBannerTitle;

        public ErrorBanners(@Nullable String str, @Nullable String str2) {
            this.unableToLoadSomeInformationBannerTitle = str;
            this.unableToLoadSomeInformationBannerMessage = str2;
        }

        public static /* synthetic */ ErrorBanners copy$default(ErrorBanners errorBanners, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = errorBanners.unableToLoadSomeInformationBannerTitle;
            }
            if ((i & 2) != 0) {
                str2 = errorBanners.unableToLoadSomeInformationBannerMessage;
            }
            return errorBanners.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getUnableToLoadSomeInformationBannerTitle() {
            return this.unableToLoadSomeInformationBannerTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUnableToLoadSomeInformationBannerMessage() {
            return this.unableToLoadSomeInformationBannerMessage;
        }

        @NotNull
        public final ErrorBanners copy(@Nullable String unableToLoadSomeInformationBannerTitle, @Nullable String unableToLoadSomeInformationBannerMessage) {
            return new ErrorBanners(unableToLoadSomeInformationBannerTitle, unableToLoadSomeInformationBannerMessage);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ErrorBanners)) {
                return false;
            }
            ErrorBanners errorBanners = (ErrorBanners) other;
            return Intrinsics.areEqual(this.unableToLoadSomeInformationBannerTitle, errorBanners.unableToLoadSomeInformationBannerTitle) && Intrinsics.areEqual(this.unableToLoadSomeInformationBannerMessage, errorBanners.unableToLoadSomeInformationBannerMessage);
        }

        @Nullable
        public final String getUnableToLoadSomeInformationBannerMessage() {
            return this.unableToLoadSomeInformationBannerMessage;
        }

        @Nullable
        public final String getUnableToLoadSomeInformationBannerTitle() {
            return this.unableToLoadSomeInformationBannerTitle;
        }

        public int hashCode() {
            String str = this.unableToLoadSomeInformationBannerTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.unableToLoadSomeInformationBannerMessage;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ErrorBanners(unableToLoadSomeInformationBannerTitle=" + this.unableToLoadSomeInformationBannerTitle + ", unableToLoadSomeInformationBannerMessage=" + this.unableToLoadSomeInformationBannerMessage + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ImportantDetails;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "text", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "accessibilityText", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getAccessibilityText", "getLink", "component1", "component2", "component3", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ImportantDetails {

        @Nullable
        private final String accessibilityText;

        @Nullable
        private final String link;

        @Nullable
        private final String text;

        public ImportantDetails(@Nullable String str, @Nullable String str2, @Nullable String str3) {
            this.text = str;
            this.accessibilityText = str2;
            this.link = str3;
        }

        public static /* synthetic */ ImportantDetails copy$default(ImportantDetails importantDetails, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = importantDetails.text;
            }
            if ((i & 2) != 0) {
                str2 = importantDetails.accessibilityText;
            }
            if ((i & 4) != 0) {
                str3 = importantDetails.link;
            }
            return importantDetails.copy(str, str2, str3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getAccessibilityText() {
            return this.accessibilityText;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getLink() {
            return this.link;
        }

        @NotNull
        public final ImportantDetails copy(@Nullable String text, @Nullable String accessibilityText, @Nullable String link) {
            return new ImportantDetails(text, accessibilityText, link);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImportantDetails)) {
                return false;
            }
            ImportantDetails importantDetails = (ImportantDetails) other;
            return Intrinsics.areEqual(this.text, importantDetails.text) && Intrinsics.areEqual(this.accessibilityText, importantDetails.accessibilityText) && Intrinsics.areEqual(this.link, importantDetails.link);
        }

        @Nullable
        public final String getAccessibilityText() {
            return this.accessibilityText;
        }

        @Nullable
        public final String getLink() {
            return this.link;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.accessibilityText;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.link;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ImportantDetails(text=" + this.text + ", accessibilityText=" + this.accessibilityText + ", link=" + this.link + ")";
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$RawFailedToLoadAnything;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "assetId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "screenTitle", "text", "textAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAssetId", "()Ljava/lang/String;", "getScreenTitle", "getText", "getTextAccessibility", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class RawFailedToLoadAnything {

        @Nullable
        private final String assetId;

        @Nullable
        private final String screenTitle;

        @Nullable
        private final String text;

        @Nullable
        private final String textAccessibility;

        public RawFailedToLoadAnything(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.assetId = str;
            this.screenTitle = str2;
            this.text = str3;
            this.textAccessibility = str4;
        }

        public static /* synthetic */ RawFailedToLoadAnything copy$default(RawFailedToLoadAnything rawFailedToLoadAnything, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = rawFailedToLoadAnything.assetId;
            }
            if ((i & 2) != 0) {
                str2 = rawFailedToLoadAnything.screenTitle;
            }
            if ((i & 4) != 0) {
                str3 = rawFailedToLoadAnything.text;
            }
            if ((i & 8) != 0) {
                str4 = rawFailedToLoadAnything.textAccessibility;
            }
            return rawFailedToLoadAnything.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        @NotNull
        public final RawFailedToLoadAnything copy(@Nullable String assetId, @Nullable String screenTitle, @Nullable String text, @Nullable String textAccessibility) {
            return new RawFailedToLoadAnything(assetId, screenTitle, text, textAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RawFailedToLoadAnything)) {
                return false;
            }
            RawFailedToLoadAnything rawFailedToLoadAnything = (RawFailedToLoadAnything) other;
            return Intrinsics.areEqual(this.assetId, rawFailedToLoadAnything.assetId) && Intrinsics.areEqual(this.screenTitle, rawFailedToLoadAnything.screenTitle) && Intrinsics.areEqual(this.text, rawFailedToLoadAnything.text) && Intrinsics.areEqual(this.textAccessibility, rawFailedToLoadAnything.textAccessibility);
        }

        @Nullable
        public final String getAssetId() {
            return this.assetId;
        }

        @Nullable
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        @Nullable
        public final String getTextAccessibility() {
            return this.textAccessibility;
        }

        public int hashCode() {
            String str = this.assetId;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.screenTitle;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.text;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.textAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RawFailedToLoadAnything(assetId=" + this.assetId + ", screenTitle=" + this.screenTitle + ", text=" + this.text + ", textAccessibility=" + this.textAccessibility + ")";
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/Review$ReviewScreenState;", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation;", "screenTitle", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "screenTitleAccessibility", "footerCta", "footerCtaAccessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getScreenTitle", "()Ljava/lang/String;", "getScreenTitleAccessibility", "getFooterCta", "getFooterCtaAccessibility", "isValid", "Lcom/disney/wdpro/ma/support/couchbase/MagicAccessDocumentValidation$ValidationResult;", "component1", "component2", "component3", "component4", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class ReviewScreenState implements MagicAccessDocumentValidation {

        @Nullable
        private final String footerCta;

        @Nullable
        private final String footerCtaAccessibility;

        @Nullable
        private final String screenTitle;

        @Nullable
        private final String screenTitleAccessibility;

        public ReviewScreenState(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.screenTitle = str;
            this.screenTitleAccessibility = str2;
            this.footerCta = str3;
            this.footerCtaAccessibility = str4;
        }

        public static /* synthetic */ ReviewScreenState copy$default(ReviewScreenState reviewScreenState, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = reviewScreenState.screenTitle;
            }
            if ((i & 2) != 0) {
                str2 = reviewScreenState.screenTitleAccessibility;
            }
            if ((i & 4) != 0) {
                str3 = reviewScreenState.footerCta;
            }
            if ((i & 8) != 0) {
                str4 = reviewScreenState.footerCtaAccessibility;
            }
            return reviewScreenState.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getFooterCta() {
            return this.footerCta;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getFooterCtaAccessibility() {
            return this.footerCtaAccessibility;
        }

        @NotNull
        public final ReviewScreenState copy(@Nullable String screenTitle, @Nullable String screenTitleAccessibility, @Nullable String footerCta, @Nullable String footerCtaAccessibility) {
            return new ReviewScreenState(screenTitle, screenTitleAccessibility, footerCta, footerCtaAccessibility);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReviewScreenState)) {
                return false;
            }
            ReviewScreenState reviewScreenState = (ReviewScreenState) other;
            return Intrinsics.areEqual(this.screenTitle, reviewScreenState.screenTitle) && Intrinsics.areEqual(this.screenTitleAccessibility, reviewScreenState.screenTitleAccessibility) && Intrinsics.areEqual(this.footerCta, reviewScreenState.footerCta) && Intrinsics.areEqual(this.footerCtaAccessibility, reviewScreenState.footerCtaAccessibility);
        }

        @Nullable
        public final String getFooterCta() {
            return this.footerCta;
        }

        @Nullable
        public final String getFooterCtaAccessibility() {
            return this.footerCtaAccessibility;
        }

        @Nullable
        public final String getScreenTitle() {
            return this.screenTitle;
        }

        @Nullable
        public final String getScreenTitleAccessibility() {
            return this.screenTitleAccessibility;
        }

        public int hashCode() {
            String str = this.screenTitle;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.screenTitleAccessibility;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.footerCta;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.footerCtaAccessibility;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public MagicAccessDocumentValidation.ValidationResult isValid() {
            String str = this.screenTitle;
            if (str == null || str.length() == 0) {
                return new MagicAccessDocumentValidation.ValidationResult.Failed("screenTitle");
            }
            String str2 = this.footerCta;
            return (str2 == null || str2.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("footerCta") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
        }

        @NotNull
        public String toString() {
            return "ReviewScreenState(screenTitle=" + this.screenTitle + ", screenTitleAccessibility=" + this.screenTitleAccessibility + ", footerCta=" + this.footerCta + ", footerCtaAccessibility=" + this.footerCtaAccessibility + ")";
        }
    }

    public Review(@Nullable Map<String, ReviewScreenState> map, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable ImportantDetails importantDetails, @Nullable String str7, @Nullable String str8, @Nullable Map<String, DasCmsTextWithIcon> map2, @Nullable String str9, @Nullable String str10, @Nullable Map<String, DasCmsTextWithIcon> map3, @Nullable String str11, @Nullable String str12, @Nullable Map<String, DasCmsTextWithIcon> map4, @Nullable String str13, @Nullable String str14, @Nullable BookingNotAvailableError bookingNotAvailableError, @Nullable RawFailedToLoadAnything rawFailedToLoadAnything, @Nullable ErrorBanners errorBanners, @Nullable ConfirmationDisclaimer confirmationDisclaimer) {
        this.state = map;
        this.loaderText = str;
        this.loaderTextAccessibility = str2;
        this.productTypeSectionTitle = str3;
        this.productTypeSectionTitleAccessibility = str4;
        this.heightRequirementAccessibility = str5;
        this.validDateLabel = str6;
        this.importantDetails = importantDetails;
        this.offerTimeLabel = str7;
        this.offerTimeLabelAccessibility = str8;
        this.offerTimeState = map2;
        this.offerTimeShowTimeLabel = str9;
        this.offerTimeShowTimeLabelAccessibility = str10;
        this.offerTimeShowTimeLabelState = map3;
        this.showTimeLabel = str11;
        this.showTimeLabelAccessibility = str12;
        this.showTimeState = map4;
        this.partySectionTitle = str13;
        this.partySectionTitleAccessibility = str14;
        this.bookingNotAvailableError = bookingNotAvailableError;
        this.failedToLoadAnythingError = rawFailedToLoadAnything;
        this.errorBanners = errorBanners;
        this.confirmationDisclaimer = confirmationDisclaimer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Review copy$default(Review review, Map map, String str, String str2, String str3, String str4, String str5, String str6, ImportantDetails importantDetails, String str7, String str8, Map map2, String str9, String str10, Map map3, String str11, String str12, Map map4, String str13, String str14, BookingNotAvailableError bookingNotAvailableError, RawFailedToLoadAnything rawFailedToLoadAnything, ErrorBanners errorBanners, ConfirmationDisclaimer confirmationDisclaimer, int i, Object obj) {
        ConfirmationDisclaimer confirmationDisclaimer2;
        ErrorBanners errorBanners2;
        Map map5 = (i & 1) != 0 ? review.state : map;
        String str15 = (i & 2) != 0 ? review.loaderText : str;
        String str16 = (i & 4) != 0 ? review.loaderTextAccessibility : str2;
        String str17 = (i & 8) != 0 ? review.productTypeSectionTitle : str3;
        String str18 = (i & 16) != 0 ? review.productTypeSectionTitleAccessibility : str4;
        String str19 = (i & 32) != 0 ? review.heightRequirementAccessibility : str5;
        String str20 = (i & 64) != 0 ? review.validDateLabel : str6;
        ImportantDetails importantDetails2 = (i & Barcode.ITF) != 0 ? review.importantDetails : importantDetails;
        String str21 = (i & Barcode.QR_CODE) != 0 ? review.offerTimeLabel : str7;
        String str22 = (i & Barcode.UPC_A) != 0 ? review.offerTimeLabelAccessibility : str8;
        Map map6 = (i & Barcode.UPC_E) != 0 ? review.offerTimeState : map2;
        String str23 = (i & Barcode.PDF417) != 0 ? review.offerTimeShowTimeLabel : str9;
        String str24 = (i & Barcode.AZTEC) != 0 ? review.offerTimeShowTimeLabelAccessibility : str10;
        Map map7 = (i & 8192) != 0 ? review.offerTimeShowTimeLabelState : map3;
        Map map8 = map5;
        String str25 = (i & 16384) != 0 ? review.showTimeLabel : str11;
        String str26 = (i & 32768) != 0 ? review.showTimeLabelAccessibility : str12;
        Map map9 = (i & 65536) != 0 ? review.showTimeState : map4;
        String str27 = (i & 131072) != 0 ? review.partySectionTitle : str13;
        String str28 = (i & 262144) != 0 ? review.partySectionTitleAccessibility : str14;
        BookingNotAvailableError bookingNotAvailableError2 = (i & 524288) != 0 ? review.bookingNotAvailableError : bookingNotAvailableError;
        RawFailedToLoadAnything rawFailedToLoadAnything2 = (i & 1048576) != 0 ? review.failedToLoadAnythingError : rawFailedToLoadAnything;
        ErrorBanners errorBanners3 = (i & 2097152) != 0 ? review.errorBanners : errorBanners;
        if ((i & 4194304) != 0) {
            errorBanners2 = errorBanners3;
            confirmationDisclaimer2 = review.confirmationDisclaimer;
        } else {
            confirmationDisclaimer2 = confirmationDisclaimer;
            errorBanners2 = errorBanners3;
        }
        return review.copy(map8, str15, str16, str17, str18, str19, str20, importantDetails2, str21, str22, map6, str23, str24, map7, str25, str26, map9, str27, str28, bookingNotAvailableError2, rawFailedToLoadAnything2, errorBanners2, confirmationDisclaimer2);
    }

    @Nullable
    public final Map<String, ReviewScreenState> component1() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getOfferTimeLabelAccessibility() {
        return this.offerTimeLabelAccessibility;
    }

    @Nullable
    public final Map<String, DasCmsTextWithIcon> component11() {
        return this.offerTimeState;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getOfferTimeShowTimeLabel() {
        return this.offerTimeShowTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getOfferTimeShowTimeLabelAccessibility() {
        return this.offerTimeShowTimeLabelAccessibility;
    }

    @Nullable
    public final Map<String, DasCmsTextWithIcon> component14() {
        return this.offerTimeShowTimeLabelState;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getShowTimeLabel() {
        return this.showTimeLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getShowTimeLabelAccessibility() {
        return this.showTimeLabelAccessibility;
    }

    @Nullable
    public final Map<String, DasCmsTextWithIcon> component17() {
        return this.showTimeState;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component19, reason: from getter */
    public final String getPartySectionTitleAccessibility() {
        return this.partySectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getLoaderText() {
        return this.loaderText;
    }

    @Nullable
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final BookingNotAvailableError getBookingNotAvailableError() {
        return this.bookingNotAvailableError;
    }

    @Nullable
    /* JADX INFO: renamed from: component21, reason: from getter */
    public final RawFailedToLoadAnything getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @Nullable
    /* JADX INFO: renamed from: component22, reason: from getter */
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    /* JADX INFO: renamed from: component23, reason: from getter */
    public final ConfirmationDisclaimer getConfirmationDisclaimer() {
        return this.confirmationDisclaimer;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLoaderTextAccessibility() {
        return this.loaderTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getProductTypeSectionTitle() {
        return this.productTypeSectionTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getProductTypeSectionTitleAccessibility() {
        return this.productTypeSectionTitleAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getValidDateLabel() {
        return this.validDateLabel;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final ImportantDetails getImportantDetails() {
        return this.importantDetails;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    @NotNull
    public final Review copy(@Nullable Map<String, ReviewScreenState> state, @Nullable String loaderText, @Nullable String loaderTextAccessibility, @Nullable String productTypeSectionTitle, @Nullable String productTypeSectionTitleAccessibility, @Nullable String heightRequirementAccessibility, @Nullable String validDateLabel, @Nullable ImportantDetails importantDetails, @Nullable String offerTimeLabel, @Nullable String offerTimeLabelAccessibility, @Nullable Map<String, DasCmsTextWithIcon> offerTimeState, @Nullable String offerTimeShowTimeLabel, @Nullable String offerTimeShowTimeLabelAccessibility, @Nullable Map<String, DasCmsTextWithIcon> offerTimeShowTimeLabelState, @Nullable String showTimeLabel, @Nullable String showTimeLabelAccessibility, @Nullable Map<String, DasCmsTextWithIcon> showTimeState, @Nullable String partySectionTitle, @Nullable String partySectionTitleAccessibility, @Nullable BookingNotAvailableError bookingNotAvailableError, @Nullable RawFailedToLoadAnything failedToLoadAnythingError, @Nullable ErrorBanners errorBanners, @Nullable ConfirmationDisclaimer confirmationDisclaimer) {
        return new Review(state, loaderText, loaderTextAccessibility, productTypeSectionTitle, productTypeSectionTitleAccessibility, heightRequirementAccessibility, validDateLabel, importantDetails, offerTimeLabel, offerTimeLabelAccessibility, offerTimeState, offerTimeShowTimeLabel, offerTimeShowTimeLabelAccessibility, offerTimeShowTimeLabelState, showTimeLabel, showTimeLabelAccessibility, showTimeState, partySectionTitle, partySectionTitleAccessibility, bookingNotAvailableError, failedToLoadAnythingError, errorBanners, confirmationDisclaimer);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Review)) {
            return false;
        }
        Review review = (Review) other;
        return Intrinsics.areEqual(this.state, review.state) && Intrinsics.areEqual(this.loaderText, review.loaderText) && Intrinsics.areEqual(this.loaderTextAccessibility, review.loaderTextAccessibility) && Intrinsics.areEqual(this.productTypeSectionTitle, review.productTypeSectionTitle) && Intrinsics.areEqual(this.productTypeSectionTitleAccessibility, review.productTypeSectionTitleAccessibility) && Intrinsics.areEqual(this.heightRequirementAccessibility, review.heightRequirementAccessibility) && Intrinsics.areEqual(this.validDateLabel, review.validDateLabel) && Intrinsics.areEqual(this.importantDetails, review.importantDetails) && Intrinsics.areEqual(this.offerTimeLabel, review.offerTimeLabel) && Intrinsics.areEqual(this.offerTimeLabelAccessibility, review.offerTimeLabelAccessibility) && Intrinsics.areEqual(this.offerTimeState, review.offerTimeState) && Intrinsics.areEqual(this.offerTimeShowTimeLabel, review.offerTimeShowTimeLabel) && Intrinsics.areEqual(this.offerTimeShowTimeLabelAccessibility, review.offerTimeShowTimeLabelAccessibility) && Intrinsics.areEqual(this.offerTimeShowTimeLabelState, review.offerTimeShowTimeLabelState) && Intrinsics.areEqual(this.showTimeLabel, review.showTimeLabel) && Intrinsics.areEqual(this.showTimeLabelAccessibility, review.showTimeLabelAccessibility) && Intrinsics.areEqual(this.showTimeState, review.showTimeState) && Intrinsics.areEqual(this.partySectionTitle, review.partySectionTitle) && Intrinsics.areEqual(this.partySectionTitleAccessibility, review.partySectionTitleAccessibility) && Intrinsics.areEqual(this.bookingNotAvailableError, review.bookingNotAvailableError) && Intrinsics.areEqual(this.failedToLoadAnythingError, review.failedToLoadAnythingError) && Intrinsics.areEqual(this.errorBanners, review.errorBanners) && Intrinsics.areEqual(this.confirmationDisclaimer, review.confirmationDisclaimer);
    }

    @Nullable
    public final BookingNotAvailableError getBookingNotAvailableError() {
        return this.bookingNotAvailableError;
    }

    @Nullable
    public final ConfirmationDisclaimer getConfirmationDisclaimer() {
        return this.confirmationDisclaimer;
    }

    @Nullable
    public final ErrorBanners getErrorBanners() {
        return this.errorBanners;
    }

    @Nullable
    public final RawFailedToLoadAnything getFailedToLoadAnythingError() {
        return this.failedToLoadAnythingError;
    }

    @Nullable
    public final String getHeightRequirementAccessibility() {
        return this.heightRequirementAccessibility;
    }

    @Nullable
    public final ImportantDetails getImportantDetails() {
        return this.importantDetails;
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
    public final String getOfferTimeLabel() {
        return this.offerTimeLabel;
    }

    @Nullable
    public final String getOfferTimeLabelAccessibility() {
        return this.offerTimeLabelAccessibility;
    }

    @Nullable
    public final String getOfferTimeShowTimeLabel() {
        return this.offerTimeShowTimeLabel;
    }

    @Nullable
    public final String getOfferTimeShowTimeLabelAccessibility() {
        return this.offerTimeShowTimeLabelAccessibility;
    }

    @Nullable
    public final Map<String, DasCmsTextWithIcon> getOfferTimeShowTimeLabelState() {
        return this.offerTimeShowTimeLabelState;
    }

    @Nullable
    public final Map<String, DasCmsTextWithIcon> getOfferTimeState() {
        return this.offerTimeState;
    }

    @Nullable
    public final String getPartySectionTitle() {
        return this.partySectionTitle;
    }

    @Nullable
    public final String getPartySectionTitleAccessibility() {
        return this.partySectionTitleAccessibility;
    }

    @Nullable
    public final String getProductTypeSectionTitle() {
        return this.productTypeSectionTitle;
    }

    @Nullable
    public final String getProductTypeSectionTitleAccessibility() {
        return this.productTypeSectionTitleAccessibility;
    }

    @Nullable
    public final String getShowTimeLabel() {
        return this.showTimeLabel;
    }

    @Nullable
    public final String getShowTimeLabelAccessibility() {
        return this.showTimeLabelAccessibility;
    }

    @Nullable
    public final Map<String, DasCmsTextWithIcon> getShowTimeState() {
        return this.showTimeState;
    }

    @Nullable
    public final Map<String, ReviewScreenState> getState() {
        return this.state;
    }

    @Nullable
    public final String getValidDateLabel() {
        return this.validDateLabel;
    }

    public int hashCode() {
        Map<String, ReviewScreenState> map = this.state;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        String str = this.loaderText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.loaderTextAccessibility;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productTypeSectionTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.productTypeSectionTitleAccessibility;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.heightRequirementAccessibility;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.validDateLabel;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        ImportantDetails importantDetails = this.importantDetails;
        int iHashCode8 = (iHashCode7 + (importantDetails == null ? 0 : importantDetails.hashCode())) * 31;
        String str7 = this.offerTimeLabel;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.offerTimeLabelAccessibility;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, DasCmsTextWithIcon> map2 = this.offerTimeState;
        int iHashCode11 = (iHashCode10 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str9 = this.offerTimeShowTimeLabel;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.offerTimeShowTimeLabelAccessibility;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Map<String, DasCmsTextWithIcon> map3 = this.offerTimeShowTimeLabelState;
        int iHashCode14 = (iHashCode13 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str11 = this.showTimeLabel;
        int iHashCode15 = (iHashCode14 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.showTimeLabelAccessibility;
        int iHashCode16 = (iHashCode15 + (str12 == null ? 0 : str12.hashCode())) * 31;
        Map<String, DasCmsTextWithIcon> map4 = this.showTimeState;
        int iHashCode17 = (iHashCode16 + (map4 == null ? 0 : map4.hashCode())) * 31;
        String str13 = this.partySectionTitle;
        int iHashCode18 = (iHashCode17 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.partySectionTitleAccessibility;
        int iHashCode19 = (iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31;
        BookingNotAvailableError bookingNotAvailableError = this.bookingNotAvailableError;
        int iHashCode20 = (iHashCode19 + (bookingNotAvailableError == null ? 0 : bookingNotAvailableError.hashCode())) * 31;
        RawFailedToLoadAnything rawFailedToLoadAnything = this.failedToLoadAnythingError;
        int iHashCode21 = (iHashCode20 + (rawFailedToLoadAnything == null ? 0 : rawFailedToLoadAnything.hashCode())) * 31;
        ErrorBanners errorBanners = this.errorBanners;
        int iHashCode22 = (iHashCode21 + (errorBanners == null ? 0 : errorBanners.hashCode())) * 31;
        ConfirmationDisclaimer confirmationDisclaimer = this.confirmationDisclaimer;
        return iHashCode22 + (confirmationDisclaimer != null ? confirmationDisclaimer.hashCode() : 0);
    }

    @NotNull
    public MagicAccessDocumentValidation.ValidationResult isValid() {
        String text;
        ImportantDetails importantDetails = this.importantDetails;
        return (importantDetails == null || (text = importantDetails.getText()) == null || text.length() == 0) ? new MagicAccessDocumentValidation.ValidationResult.Failed("importantDetails") : MagicAccessDocumentValidation.ValidationResult.Successful.INSTANCE;
    }

    @NotNull
    public String toString() {
        return "Review(state=" + this.state + ", loaderText=" + this.loaderText + ", loaderTextAccessibility=" + this.loaderTextAccessibility + ", productTypeSectionTitle=" + this.productTypeSectionTitle + ", productTypeSectionTitleAccessibility=" + this.productTypeSectionTitleAccessibility + ", heightRequirementAccessibility=" + this.heightRequirementAccessibility + ", validDateLabel=" + this.validDateLabel + ", importantDetails=" + this.importantDetails + ", offerTimeLabel=" + this.offerTimeLabel + ", offerTimeLabelAccessibility=" + this.offerTimeLabelAccessibility + ", offerTimeState=" + this.offerTimeState + ", offerTimeShowTimeLabel=" + this.offerTimeShowTimeLabel + ", offerTimeShowTimeLabelAccessibility=" + this.offerTimeShowTimeLabelAccessibility + ", offerTimeShowTimeLabelState=" + this.offerTimeShowTimeLabelState + ", showTimeLabel=" + this.showTimeLabel + ", showTimeLabelAccessibility=" + this.showTimeLabelAccessibility + ", showTimeState=" + this.showTimeState + ", partySectionTitle=" + this.partySectionTitle + ", partySectionTitleAccessibility=" + this.partySectionTitleAccessibility + ", bookingNotAvailableError=" + this.bookingNotAvailableError + ", failedToLoadAnythingError=" + this.failedToLoadAnythingError + ", errorBanners=" + this.errorBanners + ", confirmationDisclaimer=" + this.confirmationDisclaimer + ")";
    }
}
