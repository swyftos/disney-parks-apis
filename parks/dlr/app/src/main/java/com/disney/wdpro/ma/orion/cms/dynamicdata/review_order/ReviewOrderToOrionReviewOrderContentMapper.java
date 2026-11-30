package com.disney.wdpro.ma.orion.cms.dynamicdata.review_order;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ImportantDetails;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCmsTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ReviewOrder;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionErrorBanner;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionPartyIneligibleReason;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionTextWithIcon;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.OrionMissingMappingException;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDocumentFieldsNotFoundException;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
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

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B5\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0001\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00120\u000e2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\"\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010'R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/ReviewOrderToOrionReviewOrderContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCmsTextWithIcon;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionTextWithIcon;", "assetTypeMapper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$PartyIneligibleReason;", "ineligibleReasons", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/common/OrionPartyIneligibleReason;", "mapIneligibleReasons", "(Ljava/util/Map;)Ljava/util/Map;", "input", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;", "mapOfferTime", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferTime;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "mapOfferNotAvailableDialog", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionOfferNotAvailableDialog;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$SoldOutState;", "error", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;", "mapFailedToLoadScreenError", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder$SoldOutState;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionExperienceSoldOutError;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;", "mapErrorBanners", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent$OrionReviewOrderErrorBanners;", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/ReviewOrder;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/OrionReviewOrderContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReviewOrderToOrionReviewOrderContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReviewOrderToOrionReviewOrderContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/ReviewOrderToOrionReviewOrderContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 CrashHelperExtensions.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/crash/CrashHelperExtensionsKt\n*L\n1#1,148:1\n1#2:149\n1#2:166\n463#3:150\n413#3:151\n1252#4,4:152\n136#5,9:156\n216#5:165\n217#5:167\n145#5:168\n11#6,2:169\n*S KotlinDebug\n*F\n+ 1 ReviewOrderToOrionReviewOrderContentMapper.kt\ncom/disney/wdpro/ma/orion/cms/dynamicdata/review_order/ReviewOrderToOrionReviewOrderContentMapper\n*L\n95#1:166\n84#1:150\n84#1:151\n84#1:152,4\n95#1:156,9\n95#1:165\n95#1:167\n95#1:168\n98#1:169,2\n*E\n"})
public final class ReviewOrderToOrionReviewOrderContentMapper implements ModelMapper<ReviewOrder, OrionReviewOrderContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> assetTypeMapper;

    @NotNull
    private final o crashHelper;

    @Inject
    public ReviewOrderToOrionReviewOrderContentMapper(@NotNull o oVar, @NotNull ModelMapper<OrionCmsTextWithIcon, OrionTextWithIcon> modelMapper, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(modelMapper, "assetTypeMapper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.assetTypeMapper = modelMapper;
        this.assetCache = mAAssetCache;
    }

    private final OrionReviewOrderContent.OrionReviewOrderErrorBanners mapErrorBanners(ReviewOrder input) {
        String strRecordMissingFieldAndReturnString;
        String strRecordMissingFieldAndReturnString2;
        if (input.getErrorBanners() == null) {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("errorBanners"));
        }
        ReviewOrder.ErrorBanners errorBanners = input.getErrorBanners();
        if (errorBanners == null || (strRecordMissingFieldAndReturnString = errorBanners.getUnableToLoadSomeInformationBannerTitle()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "unableToLoadSomeInformationBannerTitle");
        }
        ReviewOrder.ErrorBanners errorBanners2 = input.getErrorBanners();
        if (errorBanners2 == null || (strRecordMissingFieldAndReturnString2 = errorBanners2.getUnableToLoadSomeInformationBannerMessage()) == null) {
            strRecordMissingFieldAndReturnString2 = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "unableToLoadSomeInformationBannerMessage");
        }
        return new OrionReviewOrderContent.OrionReviewOrderErrorBanners(new OrionErrorBanner(strRecordMissingFieldAndReturnString, strRecordMissingFieldAndReturnString2));
    }

    private final OrionReviewOrderContent.OrionExperienceSoldOutError mapFailedToLoadScreenError(ReviewOrder.SoldOutState error) {
        MAAssetType orangeWarningIcon;
        if (error == null) {
            TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
            return new OrionReviewOrderContent.OrionExperienceSoldOutError(companion.empty(), new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getOrangeWarningIcon(), companion.empty()));
        }
        TextWithAccessibility.Companion companion2 = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion2.toAccessibilityText(error.getScreenTitle(), error.getScreenTitleAccessibility());
        String assetId = error.getAssetId();
        if (assetId == null || (orangeWarningIcon = this.assetCache.get(assetId)) == null) {
            orangeWarningIcon = OrionDefaultPeptasiaAssetTypes.INSTANCE.getOrangeWarningIcon();
        }
        return new OrionReviewOrderContent.OrionExperienceSoldOutError(accessibilityText, new OrionTextWithIcon(orangeWarningIcon, companion2.toAccessibilityText(error.getDescriptionText(), error.getDescriptionTextAccessibility())));
    }

    private final Map<String, OrionPartyIneligibleReason> mapIneligibleReasons(Map<String, ReviewOrder.PartyIneligibleReason> ineligibleReasons) {
        if (ineligibleReasons == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(ineligibleReasons.size()));
        Iterator<T> it = ineligibleReasons.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(entry.getKey(), new OrionPartyIneligibleReason(TextWithAccessibility.Companion.toAccessibilityText(((ReviewOrder.PartyIneligibleReason) entry.getValue()).getDescription(), ((ReviewOrder.PartyIneligibleReason) entry.getValue()).getDescriptionAccessibility())));
        }
        return linkedHashMap;
    }

    private final OrionReviewOrderContent.OrionOfferNotAvailableDialog mapOfferNotAvailableDialog(ReviewOrder input) {
        if (input.getOfferNotAvailableError() == null) {
            this.crashHelper.recordHandledException(new MagicAccessDocumentFieldsNotFoundException("", "offerNotAvailableError", (String) null, 4, (DefaultConstructorMarker) null));
            return new OrionReviewOrderContent.OrionOfferNotAvailableDialog("", "", "");
        }
        ReviewOrder.OfferNotAvailableError offerNotAvailableError = input.getOfferNotAvailableError();
        String title = offerNotAvailableError.getTitle();
        if (title == null) {
            title = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "title");
        }
        String description = offerNotAvailableError.getDescription();
        if (description == null) {
            description = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, AnalyticsAttribute.APP_EXIT_DESCRIPTION_ATTRIBUTE);
        }
        String ctaText = offerNotAvailableError.getCtaText();
        if (ctaText == null) {
            ctaText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ctaText");
        }
        return new OrionReviewOrderContent.OrionOfferNotAvailableDialog(title, description, ctaText);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0052  */
    private final OrionReviewOrderContent.OrionOfferTime mapOfferTime(ReviewOrder input) {
        Map mapEmptyMap;
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(input.getOfferTimeLabel(), input.getOfferTimeLabelAccessibility());
        Map<String, OrionCmsTextWithIcon> offerTimeState = input.getOfferTimeState();
        if (offerTimeState != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, OrionCmsTextWithIcon> entry : offerTimeState.entrySet()) {
                OrionTextWithIcon orionTextWithIcon = (OrionTextWithIcon) this.assetTypeMapper.map(entry.getValue());
                Pair pair = orionTextWithIcon == null ? null : TuplesKt.to(entry.getKey(), orionTextWithIcon);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            mapEmptyMap = MapsKt.toMap(arrayList);
            if (mapEmptyMap == null) {
                this.crashHelper.recordHandledException(new OrionMissingMappingException("offerTimeState"));
                mapEmptyMap = MapsKt.emptyMap();
            }
        } else {
            this.crashHelper.recordHandledException(new OrionMissingMappingException("offerTimeState"));
            mapEmptyMap = MapsKt.emptyMap();
        }
        return new OrionReviewOrderContent.OrionOfferTime(accessibilityText, mapEmptyMap);
    }

    @NotNull
    public OrionReviewOrderContent map(@NotNull ReviewOrder input) {
        OrionTextWithIcon orionTextWithIcon;
        String strRecordMissingFieldAndReturnString;
        OrionTextWithIcon orionTextWithIcon2;
        OrionTextWithIcon orionTextWithIcon3;
        Intrinsics.checkNotNullParameter(input, "input");
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(input.getScreenTitle(), input.getScreenTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(input.getProductTypeSectionTitle(), input.getProductTypeSectionTitleAccessibility());
        String heightRequirementAccessibility = input.getHeightRequirementAccessibility();
        if (heightRequirementAccessibility == null) {
            heightRequirementAccessibility = "{height}";
        }
        String str = heightRequirementAccessibility;
        String totalPriceAccessibility = input.getTotalPriceAccessibility();
        if (totalPriceAccessibility == null) {
            totalPriceAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "totalPriceAccessibility");
        }
        String str2 = totalPriceAccessibility;
        String validDateLabel = input.getValidDateLabel();
        if (validDateLabel == null) {
            validDateLabel = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "validDateLabel");
        }
        String str3 = validDateLabel;
        String pricePerGuest = input.getPricePerGuest();
        if (pricePerGuest == null) {
            pricePerGuest = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "pricePerGuest");
        }
        String str4 = pricePerGuest;
        String arriveBetweenLabel = input.getArriveBetweenLabel();
        if (arriveBetweenLabel == null) {
            arriveBetweenLabel = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "arriveBetweenLabel");
        }
        String arriveBetweenLabelAccessibility = input.getArriveBetweenLabelAccessibility();
        if (arriveBetweenLabelAccessibility == null) {
            arriveBetweenLabelAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "arriveBetweenLabelAccessibility");
        }
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(arriveBetweenLabel, arriveBetweenLabelAccessibility);
        OrionCmsTextWithIcon flexBookingAfterPurchaseMessage = input.getFlexBookingAfterPurchaseMessage();
        if (flexBookingAfterPurchaseMessage == null || (orionTextWithIcon = (OrionTextWithIcon) this.assetTypeMapper.map(flexBookingAfterPurchaseMessage)) == null) {
            orionTextWithIcon = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon4 = orionTextWithIcon;
        String flexProductTypeText = input.getFlexProductTypeText();
        if (flexProductTypeText == null) {
            flexProductTypeText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "flexProductTypeText");
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(flexProductTypeText, (String) null, 2, (DefaultConstructorMarker) null);
        ImportantDetails importantDetails = input.getImportantDetails();
        String text = importantDetails != null ? importantDetails.getText() : null;
        ImportantDetails importantDetails2 = input.getImportantDetails();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text, importantDetails2 != null ? importantDetails2.getAccessibilityText() : null);
        ImportantDetails importantDetails3 = input.getImportantDetails();
        if (importantDetails3 == null || (strRecordMissingFieldAndReturnString = importantDetails3.getLink()) == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "importantDetails");
        }
        OrionReviewOrderContent.OrionImportantDetailsLink orionImportantDetailsLink = new OrionReviewOrderContent.OrionImportantDetailsLink(accessibilityText3, strRecordMissingFieldAndReturnString);
        OrionReviewOrderContent.OrionOfferTime orionOfferTimeMapOfferTime = mapOfferTime(input);
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(input.getPartySectionTitle(), input.getPartySectionTitleAccessibility());
        OrionCmsTextWithIcon ineligibleForBookingMessage = input.getIneligibleForBookingMessage();
        if (ineligibleForBookingMessage == null || (orionTextWithIcon2 = (OrionTextWithIcon) this.assetTypeMapper.map(ineligibleForBookingMessage)) == null) {
            orionTextWithIcon2 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), companion.empty());
        }
        OrionTextWithIcon orionTextWithIcon5 = orionTextWithIcon2;
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(input.getLegalDisclaimerText(), input.getLegalDisclaimerTextAccessibility());
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(input.getContinueBtnCta(), input.getContinueBtnCtaAccessibility());
        OrionReviewOrderContent.OrionOfferNotAvailableDialog orionOfferNotAvailableDialogMapOfferNotAvailableDialog = mapOfferNotAvailableDialog(input);
        OrionCmsTextWithIcon failedToLoadAnythingError = input.getFailedToLoadAnythingError();
        if (failedToLoadAnythingError == null || (orionTextWithIcon3 = (OrionTextWithIcon) this.assetTypeMapper.map(failedToLoadAnythingError)) == null) {
            orionTextWithIcon3 = new OrionTextWithIcon(OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder(), companion.empty());
        }
        return new OrionReviewOrderContent(accessibilityText, accessibilityText2, str, str2, str3, str4, textWithAccessibility, orionTextWithIcon4, textWithAccessibility2, orionImportantDetailsLink, orionOfferTimeMapOfferTime, accessibilityText4, orionTextWithIcon5, accessibilityText5, accessibilityText6, orionOfferNotAvailableDialogMapOfferNotAvailableDialog, orionTextWithIcon3, mapFailedToLoadScreenError(input.getSoldOutError()), mapErrorBanners(input), companion.toAccessibilityText(input.getIndividualLightningLaneProductTitle(), input.getIndividualLightningLaneProductTitleAccessibility()), companion.toAccessibilityText(input.getGeniePlusPurchaseProductTitle(), input.getGeniePlusPurchaseProductTitleAccessibility()), companion.toAccessibilityText(input.getGeniePlusLightningLaneProductTitle(), input.getGeniePlusLightningLaneProductTitleAccessibility()), mapIneligibleReasons(input.getIneligibleReasons()));
    }
}
