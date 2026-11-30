package com.disney.wdpro.ma.orion.ui.pam.payments_modal.content.checkout;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OneClickPurchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentFullScreenLoader;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.BannerTextWithAccessibility;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.Container;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.OneClickContainer;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.pre_arrival_common.Purchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.prearrival_media.AssetsRawData;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPamOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.pam.payments.data.content.OrionPaymentTextWithIcon;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B)\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00060\bj\u0002`\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J*\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0016\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u001c\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0018\u00010\u001bH\u0002J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010\r\u001a\u0004\u0018\u00010 H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00060\bj\u0002`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OrionPamOneClickCheckoutContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OneClickPurchaseCmsInfo;", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "cmsDynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "map", "input", "createPaymentErrors", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PaymentErrors;", "errors", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw;", "createSupportedCardsList", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$SupportedCards;", "supportedPaymentMethods", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SupportedPaymentMethodsRaw;", "createCardOnFileContent", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$CardOnFileSection;", "cardOnFileRaw", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$CardOnFileRaw;", "paymentCardAssets", "", "", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/prearrival_media/AssetsRawData;", "createPriceBreakDown", "Lcom/disney/wdpro/ma/orion/pam/payments/data/content/OrionPamOneClickPaymentScreenContent$PriceBreakDownSection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/pre_arrival_common/Purchase;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionPamOneClickCheckoutContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionPamOneClickCheckoutContentMapper.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OrionPamOneClickCheckoutContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,204:1\n1#2:205\n1#2:216\n1#2:233\n1617#3,9:206\n1869#3:215\n1870#3:217\n1626#3:218\n1563#3:219\n1634#3,3:220\n136#4,9:223\n216#4:232\n217#4:234\n145#4:235\n*S KotlinDebug\n*F\n+ 1 OrionPamOneClickCheckoutContentMapper.kt\ncom/disney/wdpro/ma/orion/ui/pam/payments_modal/content/checkout/OrionPamOneClickCheckoutContentMapper\n*L\n78#1:216\n173#1:233\n78#1:206,9\n78#1:215\n78#1:217\n78#1:218\n160#1:219\n160#1:220,3\n173#1:223,9\n173#1:232\n173#1:234\n173#1:235\n*E\n"})
public final class OrionPamOneClickCheckoutContentMapper implements ModelMapper<OneClickPurchaseCmsInfo, OrionPamOneClickPaymentScreenContent> {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> cmsDynamicData;

    @Inject
    public OrionPamOneClickCheckoutContentMapper(@NotNull MAAssetCache<OrionCMSDocument> mAAssetCache, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "cmsDynamicData");
        this.assetCache = mAAssetCache;
        this.cmsDynamicData = magicAccessDynamicData;
    }

    private final OrionPamOneClickPaymentScreenContent.CardOnFileSection createCardOnFileContent(OneClickPurchase.CardOnFileRaw cardOnFileRaw, Map<String, AssetsRawData> paymentCardAssets) {
        Map map;
        String src;
        OneClickPurchase.CardOnFileRaw.CardRaw cardRaw;
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(cardOnFileRaw.getHeading(), cardOnFileRaw.getHeadingAccessibility());
        if (paymentCardAssets != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry<String, AssetsRawData> entry : paymentCardAssets.entrySet()) {
                Map cards = cardOnFileRaw.getCards();
                String cardTypeAccessibility = (cards == null || (cardRaw = (OneClickPurchase.CardOnFileRaw.CardRaw) cards.get(entry.getKey())) == null) ? null : cardRaw.getCardTypeAccessibility();
                AssetsRawData value = entry.getValue();
                Pair pair = cardTypeAccessibility == null ? null : TuplesKt.to(entry.getKey(), new OrionPamOneClickPaymentScreenContent.CardOnFileSection.CardType(cardTypeAccessibility, (value == null || (src = value.getSrc()) == null) ? OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder() : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(src, (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null)));
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null && (map = MapsKt.toMap(arrayList)) != null) {
                String paymentTypeAccessibility = cardOnFileRaw.getPaymentTypeAccessibility();
                if (paymentTypeAccessibility == null) {
                    paymentTypeAccessibility = "";
                }
                String unknownCardFallback = cardOnFileRaw.getUnknownCardFallback();
                if (unknownCardFallback == null) {
                    unknownCardFallback = "Unknown credit card";
                }
                return new OrionPamOneClickPaymentScreenContent.CardOnFileSection(accessibilityText, map, paymentTypeAccessibility, unknownCardFallback);
            }
        }
        return null;
    }

    private final OrionPamOneClickPaymentScreenContent.PaymentErrors createPaymentErrors(OneClickPurchase.ErrorsRaw errors) {
        MAAssetType placeHolder;
        MAAssetType placeHolder2;
        String assetId;
        String assetId2;
        OneClickPurchase.ErrorsRaw.ErrorRaw cardPaymentError = errors.getCardPaymentError();
        if (cardPaymentError == null || (assetId2 = cardPaymentError.getAssetId()) == null || (placeHolder = this.assetCache.get(assetId2)) == null) {
            placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        OneClickPurchase.ErrorsRaw.ErrorRaw cardPaymentError2 = errors.getCardPaymentError();
        String message = cardPaymentError2 != null ? cardPaymentError2.getMessage() : null;
        OneClickPurchase.ErrorsRaw.ErrorRaw cardPaymentError3 = errors.getCardPaymentError();
        OrionPaymentTextWithIcon orionPaymentTextWithIcon = new OrionPaymentTextWithIcon(placeHolder, companion.toAccessibilityText(message, cardPaymentError3 != null ? cardPaymentError3.getMessageAccessibility() : null));
        OneClickPurchase.ErrorsRaw.ErrorRaw generalPaymentError = errors.getGeneralPaymentError();
        if (generalPaymentError == null || (assetId = generalPaymentError.getAssetId()) == null || (placeHolder2 = this.assetCache.get(assetId)) == null) {
            placeHolder2 = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        OneClickPurchase.ErrorsRaw.ErrorRaw generalPaymentError2 = errors.getGeneralPaymentError();
        String message2 = generalPaymentError2 != null ? generalPaymentError2.getMessage() : null;
        OneClickPurchase.ErrorsRaw.ErrorRaw generalPaymentError3 = errors.getGeneralPaymentError();
        return new OrionPamOneClickPaymentScreenContent.PaymentErrors(orionPaymentTextWithIcon, new OrionPaymentTextWithIcon(placeHolder2, companion.toAccessibilityText(message2, generalPaymentError3 != null ? generalPaymentError3.getMessageAccessibility() : null)));
    }

    private final OrionPamOneClickPaymentScreenContent.PriceBreakDownSection createPriceBreakDown(Purchase input) {
        String text;
        String accessibility;
        String text2;
        String accessibility2;
        String text3;
        CommonContent common;
        Container totalPrice;
        BannerTextWithAccessibility title;
        String accessibility3;
        Container totalPrice2;
        BannerTextWithAccessibility title2;
        Container tax;
        BannerTextWithAccessibility title3;
        Container tax2;
        BannerTextWithAccessibility title4;
        Container subtotal;
        BannerTextWithAccessibility title5;
        Container subtotal2;
        BannerTextWithAccessibility title6;
        String str = "";
        if (input == null || (subtotal2 = input.getSubtotal()) == null || (title6 = subtotal2.getTitle()) == null || (text = title6.getText()) == null) {
            text = "";
        }
        if (input == null || (subtotal = input.getSubtotal()) == null || (title5 = subtotal.getTitle()) == null || (accessibility = title5.getAccessibility()) == null) {
            accessibility = "";
        }
        if (input == null || (tax2 = input.getTax()) == null || (title4 = tax2.getTitle()) == null || (text2 = title4.getText()) == null) {
            text2 = "";
        }
        if (input == null || (tax = input.getTax()) == null || (title3 = tax.getTitle()) == null || (accessibility2 = title3.getAccessibility()) == null) {
            accessibility2 = "";
        }
        if (input == null || (totalPrice2 = input.getTotalPrice()) == null || (title2 = totalPrice2.getTitle()) == null || (text3 = title2.getText()) == null) {
            text3 = "";
        }
        if (input != null && (totalPrice = input.getTotalPrice()) != null && (title = totalPrice.getTitle()) != null && (accessibility3 = title.getAccessibility()) != null) {
            str = accessibility3;
        }
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        return new OrionPamOneClickPaymentScreenContent.PriceBreakDownSection(text, accessibility, text2, accessibility2, text3, str, (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null) ? null : common.getUsd());
    }

    private final OrionPamOneClickPaymentScreenContent.SupportedCards createSupportedCardsList(OneClickPurchase.SupportedPaymentMethodsRaw supportedPaymentMethods) {
        List listEmptyList;
        String accessibility = supportedPaymentMethods.getAccessibility();
        if (accessibility == null) {
            accessibility = "";
        }
        List cardAssetIds = supportedPaymentMethods.getCardAssetIds();
        if (cardAssetIds != null) {
            List list = cardAssetIds;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                MAAssetType.MAImageAsset placeHolder = this.assetCache.get((String) it.next());
                if (placeHolder == null) {
                    placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
                }
                listEmptyList.add(placeHolder);
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        return new OrionPamOneClickPaymentScreenContent.SupportedCards(accessibility, listEmptyList);
    }

    /* JADX WARN: Code duplicated, block: B:152:0x0236  */
    @Nullable
    public OrionPamOneClickPaymentScreenContent map(@NotNull OneClickPurchaseCmsInfo input) {
        OrionPamOneClickPaymentScreenContent.CardOnFileSection cardOnFileSectionCreateCardOnFileContent;
        OrionPamOneClickPaymentScreenContent.SupportedCards supportedCardsCreateSupportedCardsList;
        MAAssetType placeHolder;
        OrionPamOneClickPaymentScreenContent.PaymentErrors paymentErrorsCreatePaymentErrors;
        List listEmptyList;
        String description;
        String cta;
        String title;
        String titleAccessibility;
        String description2;
        String descriptionAccessibility;
        String cta2;
        String title2;
        String titleAccessibility2;
        String description3;
        String descriptionAccessibility2;
        String cta3;
        String text;
        String accessibility;
        String closeAccessibility;
        CommonContent common;
        Container purchaseButton;
        BannerTextWithAccessibility title3;
        Container purchaseButton2;
        BannerTextWithAccessibility title4;
        OneClickPurchase.OrderReviewDialog bookingFailure;
        String ctaAccessibility;
        OneClickPurchase.OrderReviewDialog bookingFailure2;
        OneClickPurchase.OrderReviewDialog bookingFailure3;
        OneClickPurchase.OrderReviewDialog bookingFailure4;
        OneClickPurchase.OrderReviewDialog bookingFailure5;
        OneClickPurchase.OrderReviewDialog bookingFailure6;
        OneClickPurchase.OrderReviewDialog expired;
        String ctaAccessibility2;
        OneClickPurchase.OrderReviewDialog expired2;
        OneClickPurchase.OrderReviewDialog expired3;
        OneClickPurchase.OrderReviewDialog expired4;
        OneClickPurchase.OrderReviewDialog expired5;
        OneClickPurchase.OrderReviewDialog expired6;
        OneClickPurchase.OrderReviewDialog warning;
        String ctaAccessibility3;
        OneClickPurchase.OrderReviewDialog warning2;
        OneClickPurchase.OrderReviewDialog warning3;
        String descriptionAccessibility3;
        OneClickPurchase.OrderReviewDialog warning4;
        OneClickPurchase.OrderReviewDialog warning5;
        String titleAccessibility3;
        OneClickPurchase.OrderReviewDialog warning6;
        String title5;
        Container changePaymentMethod;
        BannerTextWithAccessibility title6;
        Container changePaymentMethod2;
        BannerTextWithAccessibility title7;
        String assetId;
        Container sponsoredCard;
        BannerTextWithAccessibility title8;
        Container sponsoredCard2;
        BannerTextWithAccessibility title9;
        Container terms;
        BannerTextWithAccessibility description4;
        Container terms2;
        BannerTextWithAccessibility description5;
        Container terms3;
        BannerTextWithAccessibility title10;
        Container terms4;
        BannerTextWithAccessibility title11;
        Container contactTitle;
        BannerTextWithAccessibility title12;
        Container contactTitle2;
        BannerTextWithAccessibility title13;
        Container loadingPaymentInformation;
        BannerTextWithAccessibility title14;
        Container loadingPaymentInformation2;
        BannerTextWithAccessibility title15;
        Container heading;
        BannerTextWithAccessibility name;
        Container heading2;
        BannerTextWithAccessibility name2;
        Intrinsics.checkNotNullParameter(input, "input");
        int secondsBeforeExpiryToShowWarning = input.getSecondsBeforeExpiryToShowWarning();
        OneClickPurchase oneClickPurchase = input.getOneClickPurchase();
        Map<String, AssetsRawData> paymentCardAssets = input.getPaymentCardAssets();
        OneClickPurchase.CardOnFileRaw cardOnFile = oneClickPurchase.getCardOnFile();
        if (cardOnFile == null || (cardOnFileSectionCreateCardOnFileContent = createCardOnFileContent(cardOnFile, paymentCardAssets)) == null) {
            return null;
        }
        OrionPamOneClickPaymentScreenContent.PriceBreakDownSection priceBreakDownSectionCreatePriceBreakDown = createPriceBreakDown(input.getPamPurchaseData());
        OneClickPurchase.SupportedPaymentMethodsRaw supportedPaymentMethods = oneClickPurchase.getSupportedPaymentMethods();
        if (supportedPaymentMethods == null || (supportedCardsCreateSupportedCardsList = createSupportedCardsList(supportedPaymentMethods)) == null) {
            return null;
        }
        PaymentFullScreenLoader paymentFullScreenLoader = input.getPaymentFullScreenLoader();
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        Purchase pamPurchaseData = input.getPamPurchaseData();
        String text2 = (pamPurchaseData == null || (heading2 = pamPurchaseData.getHeading()) == null || (name2 = heading2.getName()) == null) ? null : name2.getText();
        Purchase pamPurchaseData2 = input.getPamPurchaseData();
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(text2, (pamPurchaseData2 == null || (heading = pamPurchaseData2.getHeading()) == null || (name = heading.getName()) == null) ? null : name.getAccessibility());
        OneClickContainer pamOneClickData = input.getPamOneClickData();
        String text3 = (pamOneClickData == null || (loadingPaymentInformation2 = pamOneClickData.getLoadingPaymentInformation()) == null || (title15 = loadingPaymentInformation2.getTitle()) == null) ? null : title15.getText();
        OneClickContainer pamOneClickData2 = input.getPamOneClickData();
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(text3, (pamOneClickData2 == null || (loadingPaymentInformation = pamOneClickData2.getLoadingPaymentInformation()) == null || (title14 = loadingPaymentInformation.getTitle()) == null) ? null : title14.getAccessibility());
        Purchase pamPurchaseData3 = input.getPamPurchaseData();
        String text4 = (pamPurchaseData3 == null || (contactTitle2 = pamPurchaseData3.getContactTitle()) == null || (title13 = contactTitle2.getTitle()) == null) ? null : title13.getText();
        Purchase pamPurchaseData4 = input.getPamPurchaseData();
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(text4, (pamPurchaseData4 == null || (contactTitle = pamPurchaseData4.getContactTitle()) == null || (title12 = contactTitle.getTitle()) == null) ? null : title12.getAccessibility());
        Purchase pamPurchaseData5 = input.getPamPurchaseData();
        String text5 = (pamPurchaseData5 == null || (terms4 = pamPurchaseData5.getTerms()) == null || (title11 = terms4.getTitle()) == null) ? null : title11.getText();
        Purchase pamPurchaseData6 = input.getPamPurchaseData();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(text5, (pamPurchaseData6 == null || (terms3 = pamPurchaseData6.getTerms()) == null || (title10 = terms3.getTitle()) == null) ? null : title10.getAccessibility());
        Purchase pamPurchaseData7 = input.getPamPurchaseData();
        String text6 = (pamPurchaseData7 == null || (terms2 = pamPurchaseData7.getTerms()) == null || (description5 = terms2.getDescription()) == null) ? null : description5.getText();
        Purchase pamPurchaseData8 = input.getPamPurchaseData();
        OrionPamOneClickPaymentScreenContent.Disclaimer disclaimer = new OrionPamOneClickPaymentScreenContent.Disclaimer(accessibilityText4, companion.toAccessibilityText(text6, (pamPurchaseData8 == null || (terms = pamPurchaseData8.getTerms()) == null || (description4 = terms.getDescription()) == null) ? null : description4.getAccessibility()));
        OneClickContainer pamOneClickData3 = input.getPamOneClickData();
        String text7 = (pamOneClickData3 == null || (sponsoredCard2 = pamOneClickData3.getSponsoredCard()) == null || (title9 = sponsoredCard2.getTitle()) == null) ? null : title9.getText();
        OneClickContainer pamOneClickData4 = input.getPamOneClickData();
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(text7, (pamOneClickData4 == null || (sponsoredCard = pamOneClickData4.getSponsoredCard()) == null || (title8 = sponsoredCard.getTitle()) == null) ? null : title8.getAccessibility());
        OneClickPurchase.SponsoredCardRaw sponsoredCard3 = oneClickPurchase.getSponsoredCard();
        if (sponsoredCard3 == null || (assetId = sponsoredCard3.getAssetId()) == null || (placeHolder = this.assetCache.get(assetId)) == null) {
            placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        OrionPaymentTextWithIcon orionPaymentTextWithIcon = new OrionPaymentTextWithIcon(placeHolder, accessibilityText5);
        OneClickContainer pamOneClickData5 = input.getPamOneClickData();
        String text8 = (pamOneClickData5 == null || (changePaymentMethod2 = pamOneClickData5.getChangePaymentMethod()) == null || (title7 = changePaymentMethod2.getTitle()) == null) ? null : title7.getText();
        OneClickContainer pamOneClickData6 = input.getPamOneClickData();
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(text8, (pamOneClickData6 == null || (changePaymentMethod = pamOneClickData6.getChangePaymentMethod()) == null || (title6 = changePaymentMethod.getTitle()) == null) ? null : title6.getAccessibility());
        OneClickPurchase.ErrorsRaw errors = oneClickPurchase.getErrors();
        if (errors == null || (paymentErrorsCreatePaymentErrors = createPaymentErrors(errors)) == null) {
            return null;
        }
        TextWithAccessibility accessibilityText7 = companion.toAccessibilityText(paymentFullScreenLoader.getText(), paymentFullScreenLoader.getTextAccessibility());
        List assetIds = paymentFullScreenLoader.getAssetIds();
        if (assetIds != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = assetIds.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                MAAssetType mAAssetType = this.assetCache.get((String) it.next());
                if (mAAssetType != null) {
                    arrayList.add(mAAssetType);
                }
                it = it2;
            }
            listEmptyList = CollectionsKt.filterIsInstance(arrayList, MAAssetType.MALottieAsset.class);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
        } else {
            listEmptyList = CollectionsKt.emptyList();
        }
        OrionPamOneClickPaymentScreenContent.FullScreenLoaders fullScreenLoaders = new OrionPamOneClickPaymentScreenContent.FullScreenLoaders(accessibilityText7, listEmptyList);
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs = oneClickPurchase.getOrderReviewDialogs();
        String str = (orderReviewDialogs == null || (warning6 = orderReviewDialogs.getWarning()) == null || (title5 = warning6.getTitle()) == null) ? "" : title5;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs2 = oneClickPurchase.getOrderReviewDialogs();
        TextWithAccessibility textWithAccessibility = new TextWithAccessibility(str, (orderReviewDialogs2 == null || (warning5 = orderReviewDialogs2.getWarning()) == null || (titleAccessibility3 = warning5.getTitleAccessibility()) == null) ? "" : titleAccessibility3);
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs3 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs3 == null || (warning4 = orderReviewDialogs3.getWarning()) == null || (description = warning4.getDescription()) == null) {
            description = "";
        }
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs4 = oneClickPurchase.getOrderReviewDialogs();
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(description, (orderReviewDialogs4 == null || (warning3 = orderReviewDialogs4.getWarning()) == null || (descriptionAccessibility3 = warning3.getDescriptionAccessibility()) == null) ? "" : descriptionAccessibility3);
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs5 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs5 == null || (warning2 = orderReviewDialogs5.getWarning()) == null || (cta = warning2.getCta()) == null) {
            cta = "";
        }
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs6 = oneClickPurchase.getOrderReviewDialogs();
        OrionPamOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog = new OrionPamOneClickPaymentScreenContent.OrderReviewDialog(textWithAccessibility, textWithAccessibility2, new TextWithAccessibility(cta, (orderReviewDialogs6 == null || (warning = orderReviewDialogs6.getWarning()) == null || (ctaAccessibility3 = warning.getCtaAccessibility()) == null) ? "" : ctaAccessibility3));
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs7 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs7 == null || (expired6 = orderReviewDialogs7.getExpired()) == null || (title = expired6.getTitle()) == null) {
            title = "";
        }
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs8 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs8 == null || (expired5 = orderReviewDialogs8.getExpired()) == null || (titleAccessibility = expired5.getTitleAccessibility()) == null) {
            titleAccessibility = "";
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(title, titleAccessibility);
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs9 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs9 == null || (expired4 = orderReviewDialogs9.getExpired()) == null || (description2 = expired4.getDescription()) == null) {
            description2 = "";
        }
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs10 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs10 == null || (expired3 = orderReviewDialogs10.getExpired()) == null || (descriptionAccessibility = expired3.getDescriptionAccessibility()) == null) {
            descriptionAccessibility = "";
        }
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(description2, descriptionAccessibility);
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs11 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs11 == null || (expired2 = orderReviewDialogs11.getExpired()) == null || (cta2 = expired2.getCta()) == null) {
            cta2 = "";
        }
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs12 = oneClickPurchase.getOrderReviewDialogs();
        OrionPamOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog2 = new OrionPamOneClickPaymentScreenContent.OrderReviewDialog(textWithAccessibility3, textWithAccessibility4, new TextWithAccessibility(cta2, (orderReviewDialogs12 == null || (expired = orderReviewDialogs12.getExpired()) == null || (ctaAccessibility2 = expired.getCtaAccessibility()) == null) ? "" : ctaAccessibility2));
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs13 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs13 == null || (bookingFailure6 = orderReviewDialogs13.getBookingFailure()) == null || (title2 = bookingFailure6.getTitle()) == null) {
            title2 = "";
        }
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs14 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs14 == null || (bookingFailure5 = orderReviewDialogs14.getBookingFailure()) == null || (titleAccessibility2 = bookingFailure5.getTitleAccessibility()) == null) {
            titleAccessibility2 = "";
        }
        TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(title2, titleAccessibility2);
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs15 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs15 == null || (bookingFailure4 = orderReviewDialogs15.getBookingFailure()) == null || (description3 = bookingFailure4.getDescription()) == null) {
            description3 = "";
        }
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs16 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs16 == null || (bookingFailure3 = orderReviewDialogs16.getBookingFailure()) == null || (descriptionAccessibility2 = bookingFailure3.getDescriptionAccessibility()) == null) {
            descriptionAccessibility2 = "";
        }
        TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility(description3, descriptionAccessibility2);
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs17 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs17 == null || (bookingFailure2 = orderReviewDialogs17.getBookingFailure()) == null || (cta3 = bookingFailure2.getCta()) == null) {
            cta3 = "";
        }
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs18 = oneClickPurchase.getOrderReviewDialogs();
        OrionPamOneClickPaymentScreenContent.OrderReviewDialogs orderReviewDialogs19 = new OrionPamOneClickPaymentScreenContent.OrderReviewDialogs(orderReviewDialog, orderReviewDialog2, new OrionPamOneClickPaymentScreenContent.OrderReviewDialog(textWithAccessibility5, textWithAccessibility6, new TextWithAccessibility(cta3, (orderReviewDialogs18 == null || (bookingFailure = orderReviewDialogs18.getBookingFailure()) == null || (ctaAccessibility = bookingFailure.getCtaAccessibility()) == null) ? "" : ctaAccessibility)));
        long oneClickGeniePlusExpiry = input.getOneClickGeniePlusExpiry();
        Purchase pamPurchaseData9 = input.getPamPurchaseData();
        if (pamPurchaseData9 == null || (purchaseButton2 = pamPurchaseData9.getPurchaseButton()) == null || (title4 = purchaseButton2.getTitle()) == null || (text = title4.getText()) == null) {
            text = "";
        }
        Purchase pamPurchaseData10 = input.getPamPurchaseData();
        if (pamPurchaseData10 == null || (purchaseButton = pamPurchaseData10.getPurchaseButton()) == null || (title3 = purchaseButton.getTitle()) == null || (accessibility = title3.getAccessibility()) == null) {
            accessibility = "";
        }
        TextWithAccessibility textWithAccessibility7 = new TextWithAccessibility(text, accessibility);
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        if (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null || (closeAccessibility = common.getCloseAccessibility()) == null) {
            closeAccessibility = "Close, Button";
        }
        return new OrionPamOneClickPaymentScreenContent(accessibilityText, accessibilityText2, accessibilityText3, cardOnFileSectionCreateCardOnFileContent, priceBreakDownSectionCreatePriceBreakDown, disclaimer, orionPaymentTextWithIcon, accessibilityText6, supportedCardsCreateSupportedCardsList, paymentErrorsCreatePaymentErrors, fullScreenLoaders, secondsBeforeExpiryToShowWarning, orderReviewDialogs19, oneClickGeniePlusExpiry, textWithAccessibility7, closeAccessibility);
    }
}
