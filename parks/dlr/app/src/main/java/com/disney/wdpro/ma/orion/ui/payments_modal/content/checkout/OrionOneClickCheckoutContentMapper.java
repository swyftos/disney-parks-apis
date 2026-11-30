package com.disney.wdpro.ma.orion.ui.payments_modal.content.checkout;

import com.disney.wdpro.ma.orion.cms.dynamicdata.CommonContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OneClickPurchase;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentFullScreenLoader;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionDefaultPeptasiaAssetTypes;
import com.disney.wdpro.ma.orion.payments.data.content.OrionOneClickPaymentScreenContent;
import com.disney.wdpro.ma.orion.payments.data.content.OrionPaymentTextWithIcon;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.couchbase.dynamicdata.MagicAccessDynamicData;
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
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B)\b\u0007\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0010\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00060\bj\u0002`\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u001cH\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0007\u001a\f\u0012\u0004\u0012\u00020\u00060\bj\u0002`\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OrionOneClickCheckoutContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OneClickPurchaseCmsInfo;", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent;", "assetCache", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "cmsDynamicData", "Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDynamicData;", "<init>", "(Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;Lcom/disney/wdpro/ma/support/couchbase/dynamicdata/MagicAccessDynamicData;)V", "map", "input", "createPaymentErrors", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent$PaymentErrors;", "errors", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$ErrorsRaw;", "createSupportedCardsList", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent$SupportedCards;", "supportedPaymentMethods", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$SupportedPaymentMethodsRaw;", "createCardOnFileContent", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent$CardOnFileSection;", "cardOnFileRaw", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase$CardOnFileRaw;", "createPriceBreakDown", "Lcom/disney/wdpro/ma/orion/payments/data/content/OrionOneClickPaymentScreenContent$PriceBreakDownSection;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OneClickPurchase;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionOneClickCheckoutContentMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionOneClickCheckoutContentMapper.kt\ncom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OrionOneClickCheckoutContentMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,172:1\n1#2:173\n1#2:184\n1#2:201\n1617#3,9:174\n1869#3:183\n1870#3:185\n1626#3:186\n1563#3:187\n1634#3,3:188\n136#4,9:191\n216#4:200\n217#4:202\n145#4:203\n*S KotlinDebug\n*F\n+ 1 OrionOneClickCheckoutContentMapper.kt\ncom/disney/wdpro/ma/orion/ui/payments_modal/content/checkout/OrionOneClickCheckoutContentMapper\n*L\n59#1:184\n147#1:201\n59#1:174,9\n59#1:183\n59#1:185\n59#1:186\n137#1:187\n137#1:188,3\n147#1:191,9\n147#1:200\n147#1:202\n147#1:203\n*E\n"})
public final class OrionOneClickCheckoutContentMapper implements ModelMapper<OneClickPurchaseCmsInfo, OrionOneClickPaymentScreenContent> {
    public static final int $stable = 8;

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final MagicAccessDynamicData<OrionCMSDocument> cmsDynamicData;

    @Inject
    public OrionOneClickCheckoutContentMapper(@NotNull MAAssetCache<OrionCMSDocument> mAAssetCache, @NotNull MagicAccessDynamicData<OrionCMSDocument> magicAccessDynamicData) {
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        Intrinsics.checkNotNullParameter(magicAccessDynamicData, "cmsDynamicData");
        this.assetCache = mAAssetCache;
        this.cmsDynamicData = magicAccessDynamicData;
    }

    private final OrionOneClickPaymentScreenContent.CardOnFileSection createCardOnFileContent(OneClickPurchase.CardOnFileRaw cardOnFileRaw) {
        Map map;
        Pair pair;
        TextWithAccessibility accessibilityText = TextWithAccessibility.Companion.toAccessibilityText(cardOnFileRaw.getHeading(), cardOnFileRaw.getHeadingAccessibility());
        Map cards = cardOnFileRaw.getCards();
        if (cards == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : cards.entrySet()) {
            String cardTypeAccessibility = ((OneClickPurchase.CardOnFileRaw.CardRaw) entry.getValue()).getCardTypeAccessibility();
            if (cardTypeAccessibility == null) {
                pair = null;
            } else {
                MAAssetType.MAImageAsset placeHolder = this.assetCache.get(((OneClickPurchase.CardOnFileRaw.CardRaw) entry.getValue()).getAssetId());
                if (placeHolder == null) {
                    placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
                }
                pair = TuplesKt.to(entry.getKey(), new OrionOneClickPaymentScreenContent.CardOnFileSection.CardType(cardTypeAccessibility, placeHolder));
            }
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = null;
        }
        if (arrayList == null || (map = MapsKt.toMap(arrayList)) == null) {
            return null;
        }
        String paymentTypeAccessibility = cardOnFileRaw.getPaymentTypeAccessibility();
        if (paymentTypeAccessibility == null) {
            paymentTypeAccessibility = "";
        }
        String unknownCardFallback = cardOnFileRaw.getUnknownCardFallback();
        if (unknownCardFallback == null) {
            unknownCardFallback = "Unknown credit card";
        }
        return new OrionOneClickPaymentScreenContent.CardOnFileSection(accessibilityText, map, paymentTypeAccessibility, unknownCardFallback);
    }

    private final OrionOneClickPaymentScreenContent.PaymentErrors createPaymentErrors(OneClickPurchase.ErrorsRaw errors) {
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
        return new OrionOneClickPaymentScreenContent.PaymentErrors(orionPaymentTextWithIcon, new OrionPaymentTextWithIcon(placeHolder2, companion.toAccessibilityText(message2, generalPaymentError3 != null ? generalPaymentError3.getMessageAccessibility() : null)));
    }

    private final OrionOneClickPaymentScreenContent.PriceBreakDownSection createPriceBreakDown(OneClickPurchase input) {
        CommonContent common;
        String subtotalLabel = input.getSubtotalLabel();
        if (subtotalLabel == null) {
            subtotalLabel = "";
        }
        String subtotalAccessibility = input.getSubtotalAccessibility();
        if (subtotalAccessibility == null) {
            subtotalAccessibility = "";
        }
        String salesTaxLabel = input.getSalesTaxLabel();
        if (salesTaxLabel == null) {
            salesTaxLabel = "";
        }
        String salesTaxAccessibility = input.getSalesTaxAccessibility();
        if (salesTaxAccessibility == null) {
            salesTaxAccessibility = "";
        }
        String totalLabel = input.getTotalLabel();
        if (totalLabel == null) {
            totalLabel = "";
        }
        String totalAccessibility = input.getTotalAccessibility();
        String str = totalAccessibility != null ? totalAccessibility : "";
        OrionCMSDocument orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        return new OrionOneClickPaymentScreenContent.PriceBreakDownSection(subtotalLabel, subtotalAccessibility, salesTaxLabel, salesTaxAccessibility, totalLabel, str, (orionCMSDocument == null || (common = orionCMSDocument.getCommon()) == null) ? null : common.getUsd());
    }

    private final OrionOneClickPaymentScreenContent.SupportedCards createSupportedCardsList(OneClickPurchase.SupportedPaymentMethodsRaw supportedPaymentMethods) {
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
        return new OrionOneClickPaymentScreenContent.SupportedCards(accessibility, listEmptyList);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01de  */
    /* JADX WARN: Code duplicated, block: B:112:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:119:0x0212  */
    /* JADX WARN: Code duplicated, block: B:126:0x022b  */
    /* JADX WARN: Code duplicated, block: B:133:0x023f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0258  */
    /* JADX WARN: Code duplicated, block: B:149:0x0274  */
    /* JADX WARN: Code duplicated, block: B:156:0x0294  */
    /* JADX WARN: Code duplicated, block: B:163:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:170:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:177:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:184:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:193:0x030a  */
    /* JADX WARN: Code duplicated, block: B:202:0x033c  */
    /* JADX WARN: Code duplicated, block: B:64:0x0154  */
    /* JADX WARN: Code duplicated, block: B:73:0x0170  */
    /* JADX WARN: Code duplicated, block: B:80:0x018b  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c2  */
    @Nullable
    public OrionOneClickPaymentScreenContent map(@NotNull OneClickPurchaseCmsInfo input) {
        OrionOneClickPaymentScreenContent.CardOnFileSection cardOnFileSectionCreateCardOnFileContent;
        OrionOneClickPaymentScreenContent.SupportedCards supportedCardsCreateSupportedCardsList;
        String nonClickableText;
        String clickableText;
        MAAssetType placeHolder;
        OrionOneClickPaymentScreenContent.PaymentErrors paymentErrorsCreatePaymentErrors;
        TextWithAccessibility textWithAccessibility;
        List listEmptyList;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs;
        String title;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs2;
        String str;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs3;
        String description;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs4;
        String str2;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs5;
        String cta;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs6;
        String str3;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs7;
        String title2;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs8;
        String titleAccessibility;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs9;
        String description2;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs10;
        String descriptionAccessibility;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs11;
        String cta2;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs12;
        String str4;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs13;
        String title3;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs14;
        String titleAccessibility2;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs15;
        String description3;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs16;
        String descriptionAccessibility2;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs17;
        String cta3;
        OneClickPurchase.OrderReviewDialogs orderReviewDialogs18;
        String str5;
        OrionCMSDocument orionCMSDocument;
        String closeAccessibility;
        CommonContent common;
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
        String assetId;
        Intrinsics.checkNotNullParameter(input, "input");
        int secondsBeforeExpiryToShowWarning = input.getSecondsBeforeExpiryToShowWarning();
        OneClickPurchase oneClickPurchase = input.getOneClickPurchase();
        OneClickPurchase.CardOnFileRaw cardOnFile = oneClickPurchase.getCardOnFile();
        if (cardOnFile == null || (cardOnFileSectionCreateCardOnFileContent = createCardOnFileContent(cardOnFile)) == null) {
            return null;
        }
        OrionOneClickPaymentScreenContent.PriceBreakDownSection priceBreakDownSectionCreatePriceBreakDown = createPriceBreakDown(oneClickPurchase);
        OneClickPurchase.SupportedPaymentMethodsRaw supportedPaymentMethods = oneClickPurchase.getSupportedPaymentMethods();
        if (supportedPaymentMethods == null || (supportedCardsCreateSupportedCardsList = createSupportedCardsList(supportedPaymentMethods)) == null) {
            return null;
        }
        PaymentFullScreenLoader paymentFullScreenLoader = input.getPaymentFullScreenLoader();
        TextWithAccessibility.Companion companion = TextWithAccessibility.Companion;
        TextWithAccessibility accessibilityText = companion.toAccessibilityText(oneClickPurchase.getTitle(), oneClickPurchase.getTitleAccessibility());
        TextWithAccessibility accessibilityText2 = companion.toAccessibilityText(oneClickPurchase.getInlineLoaderText(), oneClickPurchase.getInlineLoaderTextAccessibility());
        TextWithAccessibility accessibilityText3 = companion.toAccessibilityText(oneClickPurchase.getContactInfoHeading(), oneClickPurchase.getContactInfoHeadingAccessibility());
        OneClickPurchase.DisclaimerRaw disclaimer = oneClickPurchase.getDisclaimer();
        if (disclaimer == null || (nonClickableText = disclaimer.getNonClickableText()) == null) {
            return null;
        }
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(nonClickableText, (String) null, 2, (DefaultConstructorMarker) null);
        OneClickPurchase.DisclaimerRaw disclaimer2 = oneClickPurchase.getDisclaimer();
        if (disclaimer2 == null || (clickableText = disclaimer2.getClickableText()) == null) {
            return null;
        }
        OrionOneClickPaymentScreenContent.Disclaimer disclaimer3 = new OrionOneClickPaymentScreenContent.Disclaimer(textWithAccessibility2, new TextWithAccessibility(clickableText, (String) null, 2, (DefaultConstructorMarker) null));
        OneClickPurchase.SponsoredCardRaw sponsoredCard = oneClickPurchase.getSponsoredCard();
        String message = sponsoredCard != null ? sponsoredCard.getMessage() : null;
        OneClickPurchase.SponsoredCardRaw sponsoredCard2 = oneClickPurchase.getSponsoredCard();
        TextWithAccessibility accessibilityText4 = companion.toAccessibilityText(message, sponsoredCard2 != null ? sponsoredCard2.getMessageAccessibility() : null);
        OneClickPurchase.SponsoredCardRaw sponsoredCard3 = oneClickPurchase.getSponsoredCard();
        if (sponsoredCard3 == null || (assetId = sponsoredCard3.getAssetId()) == null || (placeHolder = this.assetCache.get(assetId)) == null) {
            placeHolder = OrionDefaultPeptasiaAssetTypes.INSTANCE.getPlaceHolder();
        }
        OrionPaymentTextWithIcon orionPaymentTextWithIcon = new OrionPaymentTextWithIcon(placeHolder, accessibilityText4);
        TextWithAccessibility accessibilityText5 = companion.toAccessibilityText(oneClickPurchase.getOtherPaymentMethodCta(), oneClickPurchase.getOtherPaymentMethodCtaAccessibility());
        OneClickPurchase.ErrorsRaw errors = oneClickPurchase.getErrors();
        if (errors == null || (paymentErrorsCreatePaymentErrors = createPaymentErrors(errors)) == null) {
            return null;
        }
        TextWithAccessibility accessibilityText6 = companion.toAccessibilityText(paymentFullScreenLoader.getText(), paymentFullScreenLoader.getTextAccessibility());
        List assetIds = paymentFullScreenLoader.getAssetIds();
        if (assetIds != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = assetIds.iterator();
            while (it.hasNext()) {
                TextWithAccessibility textWithAccessibility3 = accessibilityText5;
                MAAssetType mAAssetType = this.assetCache.get((String) it.next());
                if (mAAssetType != null) {
                    arrayList.add(mAAssetType);
                }
                accessibilityText5 = textWithAccessibility3;
            }
            textWithAccessibility = accessibilityText5;
            listEmptyList = CollectionsKt.filterIsInstance(arrayList, MAAssetType.MALottieAsset.class);
            if (listEmptyList == null) {
            }
            OrionOneClickPaymentScreenContent.FullScreenLoaders fullScreenLoaders = new OrionOneClickPaymentScreenContent.FullScreenLoaders(accessibilityText6, listEmptyList);
            orderReviewDialogs = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs != null || (warning6 = orderReviewDialogs.getWarning()) == null || (title = warning6.getTitle()) == null) {
                title = "";
            }
            orderReviewDialogs2 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs2 != null || (warning5 = orderReviewDialogs2.getWarning()) == null || (titleAccessibility3 = warning5.getTitleAccessibility()) == null) {
                str = "";
            } else {
                str = titleAccessibility3;
            }
            TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(title, str);
            orderReviewDialogs3 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs3 != null || (warning4 = orderReviewDialogs3.getWarning()) == null || (description = warning4.getDescription()) == null) {
                description = "";
            }
            orderReviewDialogs4 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs4 != null || (warning3 = orderReviewDialogs4.getWarning()) == null || (descriptionAccessibility3 = warning3.getDescriptionAccessibility()) == null) {
                str2 = "";
            } else {
                str2 = descriptionAccessibility3;
            }
            TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(description, str2);
            orderReviewDialogs5 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs5 != null || (warning2 = orderReviewDialogs5.getWarning()) == null || (cta = warning2.getCta()) == null) {
                cta = "";
            }
            orderReviewDialogs6 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs6 != null || (warning = orderReviewDialogs6.getWarning()) == null || (ctaAccessibility3 = warning.getCtaAccessibility()) == null) {
                str3 = "";
            } else {
                str3 = ctaAccessibility3;
            }
            OrionOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog = new OrionOneClickPaymentScreenContent.OrderReviewDialog(textWithAccessibility4, textWithAccessibility5, new TextWithAccessibility(cta, str3));
            orderReviewDialogs7 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs7 != null || (expired6 = orderReviewDialogs7.getExpired()) == null || (title2 = expired6.getTitle()) == null) {
                title2 = "";
            }
            orderReviewDialogs8 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs8 != null || (expired5 = orderReviewDialogs8.getExpired()) == null || (titleAccessibility = expired5.getTitleAccessibility()) == null) {
                titleAccessibility = "";
            }
            TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility(title2, titleAccessibility);
            orderReviewDialogs9 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs9 != null || (expired4 = orderReviewDialogs9.getExpired()) == null || (description2 = expired4.getDescription()) == null) {
                description2 = "";
            }
            orderReviewDialogs10 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs10 != null || (expired3 = orderReviewDialogs10.getExpired()) == null || (descriptionAccessibility = expired3.getDescriptionAccessibility()) == null) {
                descriptionAccessibility = "";
            }
            TextWithAccessibility textWithAccessibility7 = new TextWithAccessibility(description2, descriptionAccessibility);
            orderReviewDialogs11 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs11 != null || (expired2 = orderReviewDialogs11.getExpired()) == null || (cta2 = expired2.getCta()) == null) {
                cta2 = "";
            }
            orderReviewDialogs12 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs12 != null || (expired = orderReviewDialogs12.getExpired()) == null || (ctaAccessibility2 = expired.getCtaAccessibility()) == null) {
                str4 = "";
            } else {
                str4 = ctaAccessibility2;
            }
            OrionOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog2 = new OrionOneClickPaymentScreenContent.OrderReviewDialog(textWithAccessibility6, textWithAccessibility7, new TextWithAccessibility(cta2, str4));
            orderReviewDialogs13 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs13 != null || (bookingFailure6 = orderReviewDialogs13.getBookingFailure()) == null || (title3 = bookingFailure6.getTitle()) == null) {
                title3 = "";
            }
            orderReviewDialogs14 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs14 != null || (bookingFailure5 = orderReviewDialogs14.getBookingFailure()) == null || (titleAccessibility2 = bookingFailure5.getTitleAccessibility()) == null) {
                titleAccessibility2 = "";
            }
            TextWithAccessibility textWithAccessibility8 = new TextWithAccessibility(title3, titleAccessibility2);
            orderReviewDialogs15 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs15 != null || (bookingFailure4 = orderReviewDialogs15.getBookingFailure()) == null || (description3 = bookingFailure4.getDescription()) == null) {
                description3 = "";
            }
            orderReviewDialogs16 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs16 != null || (bookingFailure3 = orderReviewDialogs16.getBookingFailure()) == null || (descriptionAccessibility2 = bookingFailure3.getDescriptionAccessibility()) == null) {
                descriptionAccessibility2 = "";
            }
            TextWithAccessibility textWithAccessibility9 = new TextWithAccessibility(description3, descriptionAccessibility2);
            orderReviewDialogs17 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs17 != null || (bookingFailure2 = orderReviewDialogs17.getBookingFailure()) == null || (cta3 = bookingFailure2.getCta()) == null) {
                cta3 = "";
            }
            orderReviewDialogs18 = oneClickPurchase.getOrderReviewDialogs();
            if (orderReviewDialogs18 != null || (bookingFailure = orderReviewDialogs18.getBookingFailure()) == null || (ctaAccessibility = bookingFailure.getCtaAccessibility()) == null) {
                str5 = "";
            } else {
                str5 = ctaAccessibility;
            }
            OrionOneClickPaymentScreenContent.OrderReviewDialogs orderReviewDialogs19 = new OrionOneClickPaymentScreenContent.OrderReviewDialogs(orderReviewDialog, orderReviewDialog2, new OrionOneClickPaymentScreenContent.OrderReviewDialog(textWithAccessibility8, textWithAccessibility9, new TextWithAccessibility(cta3, str5)));
            long oneClickGeniePlusExpiry = input.getOneClickGeniePlusExpiry();
            orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
            if (orionCMSDocument != null || (common = orionCMSDocument.getCommon()) == null || (closeAccessibility = common.getCloseAccessibility()) == null) {
                closeAccessibility = "Close, Button";
            }
            return new OrionOneClickPaymentScreenContent(accessibilityText, accessibilityText2, accessibilityText3, cardOnFileSectionCreateCardOnFileContent, priceBreakDownSectionCreatePriceBreakDown, disclaimer3, orionPaymentTextWithIcon, textWithAccessibility, supportedCardsCreateSupportedCardsList, paymentErrorsCreatePaymentErrors, fullScreenLoaders, secondsBeforeExpiryToShowWarning, orderReviewDialogs19, oneClickGeniePlusExpiry, closeAccessibility);
        }
        textWithAccessibility = accessibilityText5;
        listEmptyList = CollectionsKt.emptyList();
        OrionOneClickPaymentScreenContent.FullScreenLoaders fullScreenLoaders2 = new OrionOneClickPaymentScreenContent.FullScreenLoaders(accessibilityText6, listEmptyList);
        orderReviewDialogs = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs != null) {
            title = "";
        } else {
            title = "";
        }
        orderReviewDialogs2 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs2 != null) {
            str = "";
        } else {
            str = "";
        }
        TextWithAccessibility textWithAccessibility10 = new TextWithAccessibility(title, str);
        orderReviewDialogs3 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs3 != null) {
            description = "";
        } else {
            description = "";
        }
        orderReviewDialogs4 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs4 != null) {
            str2 = "";
        } else {
            str2 = "";
        }
        TextWithAccessibility textWithAccessibility11 = new TextWithAccessibility(description, str2);
        orderReviewDialogs5 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs5 != null) {
            cta = "";
        } else {
            cta = "";
        }
        orderReviewDialogs6 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs6 != null) {
            str3 = "";
        } else {
            str3 = "";
        }
        OrionOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog3 = new OrionOneClickPaymentScreenContent.OrderReviewDialog(textWithAccessibility10, textWithAccessibility11, new TextWithAccessibility(cta, str3));
        orderReviewDialogs7 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs7 != null) {
            title2 = "";
        } else {
            title2 = "";
        }
        orderReviewDialogs8 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs8 != null) {
            titleAccessibility = "";
        } else {
            titleAccessibility = "";
        }
        TextWithAccessibility textWithAccessibility12 = new TextWithAccessibility(title2, titleAccessibility);
        orderReviewDialogs9 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs9 != null) {
            description2 = "";
        } else {
            description2 = "";
        }
        orderReviewDialogs10 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs10 != null) {
            descriptionAccessibility = "";
        } else {
            descriptionAccessibility = "";
        }
        TextWithAccessibility textWithAccessibility13 = new TextWithAccessibility(description2, descriptionAccessibility);
        orderReviewDialogs11 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs11 != null) {
            cta2 = "";
        } else {
            cta2 = "";
        }
        orderReviewDialogs12 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs12 != null) {
            str4 = "";
        } else {
            str4 = "";
        }
        OrionOneClickPaymentScreenContent.OrderReviewDialog orderReviewDialog4 = new OrionOneClickPaymentScreenContent.OrderReviewDialog(textWithAccessibility12, textWithAccessibility13, new TextWithAccessibility(cta2, str4));
        orderReviewDialogs13 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs13 != null) {
            title3 = "";
        } else {
            title3 = "";
        }
        orderReviewDialogs14 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs14 != null) {
            titleAccessibility2 = "";
        } else {
            titleAccessibility2 = "";
        }
        TextWithAccessibility textWithAccessibility14 = new TextWithAccessibility(title3, titleAccessibility2);
        orderReviewDialogs15 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs15 != null) {
            description3 = "";
        } else {
            description3 = "";
        }
        orderReviewDialogs16 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs16 != null) {
            descriptionAccessibility2 = "";
        } else {
            descriptionAccessibility2 = "";
        }
        TextWithAccessibility textWithAccessibility15 = new TextWithAccessibility(description3, descriptionAccessibility2);
        orderReviewDialogs17 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs17 != null) {
            cta3 = "";
        } else {
            cta3 = "";
        }
        orderReviewDialogs18 = oneClickPurchase.getOrderReviewDialogs();
        if (orderReviewDialogs18 != null) {
            str5 = "";
        } else {
            str5 = "";
        }
        OrionOneClickPaymentScreenContent.OrderReviewDialogs orderReviewDialogs110 = new OrionOneClickPaymentScreenContent.OrderReviewDialogs(orderReviewDialog3, orderReviewDialog4, new OrionOneClickPaymentScreenContent.OrderReviewDialog(textWithAccessibility14, textWithAccessibility15, new TextWithAccessibility(cta3, str5)));
        long oneClickGeniePlusExpiry2 = input.getOneClickGeniePlusExpiry();
        orionCMSDocument = (OrionCMSDocument) this.cmsDynamicData.getDocument();
        if (orionCMSDocument != null) {
            closeAccessibility = "Close, Button";
        } else {
            closeAccessibility = "Close, Button";
        }
        return new OrionOneClickPaymentScreenContent(accessibilityText, accessibilityText2, accessibilityText3, cardOnFileSectionCreateCardOnFileContent, priceBreakDownSectionCreatePriceBreakDown, disclaimer3, orionPaymentTextWithIcon, textWithAccessibility, supportedCardsCreateSupportedCardsList, paymentErrorsCreatePaymentErrors, fullScreenLoaders2, secondsBeforeExpiryToShowWarning, orderReviewDialogs110, oneClickGeniePlusExpiry2, closeAccessibility);
    }
}
