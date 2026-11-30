package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.ImportantDetails;
import com.disney.wdpro.ma.orion.cms.dynamicdata.OrionCMSDocument;
import com.disney.wdpro.ma.orion.cms.dynamicdata.PaymentConfirmed;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.assets.cache.MAAssetCache;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentConfirmed;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/OrionCMSDocument;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "input", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/PaymentConfirmed;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/OrionPaymentOrderConfirmedScreenContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentOrderConfirmedContentMapper implements ModelMapper<PaymentConfirmed, OrionPaymentOrderConfirmedScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSDocument> assetCache;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionPaymentOrderConfirmedContentMapper(@NotNull o oVar, @NotNull MAAssetCache<OrionCMSDocument> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public OrionPaymentOrderConfirmedScreenContent map(@NotNull PaymentConfirmed input) {
        OrionImportantDetailsLink orionImportantDetailsLink;
        String str;
        String strRecordMissingFieldAndReturnString;
        TextWithAccessibility textWithAccessibility;
        Intrinsics.checkNotNullParameter(input, "input");
        ImportantDetails importantDetails = input.getImportantDetails();
        if (importantDetails != null) {
            String text = importantDetails.getText();
            if (text == null) {
                text = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            }
            String accessibilityText = importantDetails.getAccessibilityText();
            if (accessibilityText == null) {
                accessibilityText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibilityText");
            }
            TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(text, accessibilityText);
            String link = importantDetails.getLink();
            if (link == null) {
                link = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "link");
            }
            orionImportantDetailsLink = new OrionImportantDetailsLink(textWithAccessibility2, link);
        } else {
            orionImportantDetailsLink = new OrionImportantDetailsLink(TextWithAccessibility.Companion.empty(), "");
        }
        OrionImportantDetailsLink orionImportantDetailsLink2 = orionImportantDetailsLink;
        String screenTitle = input.getScreenTitle();
        if (screenTitle == null) {
            screenTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "screenTitle");
        }
        String screenTitleAccessibility = input.getScreenTitleAccessibility();
        if (screenTitleAccessibility == null) {
            screenTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "screenTitleAccessibility");
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(screenTitle, screenTitleAccessibility);
        MAAssetType.MAImageAsset mAImageAsset = this.assetCache.get("paymentConfirmedHero");
        if (mAImageAsset == null) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("url", (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset = new OrionIntroScreenContent.OrionHeroAsset(mAImageAsset, "");
        String genieConfirmationMessage = input.getGenieConfirmationMessage();
        if (genieConfirmationMessage == null) {
            genieConfirmationMessage = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "genieConfirmationMessage");
        }
        String genieConfirmationMessageAccessibility = input.getGenieConfirmationMessageAccessibility();
        if (genieConfirmationMessageAccessibility == null) {
            genieConfirmationMessageAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "genieConfirmationMessageAccessibility");
        }
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(genieConfirmationMessage, genieConfirmationMessageAccessibility);
        String expeditedAccessConfirmationMessage = input.getExpeditedAccessConfirmationMessage();
        if (expeditedAccessConfirmationMessage == null) {
            expeditedAccessConfirmationMessage = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "expeditedAccessConfirmationMessage");
        }
        String expeditedAccessConfirmationMessageAccessibility = input.getExpeditedAccessConfirmationMessageAccessibility();
        if (expeditedAccessConfirmationMessageAccessibility == null) {
            expeditedAccessConfirmationMessageAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "expeditedAccessConfirmationMessageAccessibility");
        }
        TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(expeditedAccessConfirmationMessage, expeditedAccessConfirmationMessageAccessibility);
        String confirmationNumber = input.getConfirmationNumber();
        if (confirmationNumber == null) {
            confirmationNumber = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "confirmationNumber");
        }
        String confirmationNumberAccessibility = input.getConfirmationNumberAccessibility();
        if (confirmationNumberAccessibility == null) {
            confirmationNumberAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "confirmationNumberAccessibility");
        }
        TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility(confirmationNumber, confirmationNumberAccessibility);
        String orderDate = input.getOrderDate();
        if (orderDate == null) {
            orderDate = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "orderDate");
        }
        String orderDateAccessibility = input.getOrderDateAccessibility();
        if (orderDateAccessibility == null) {
            orderDateAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "orderDateAccessibility");
        }
        TextWithAccessibility textWithAccessibility7 = new TextWithAccessibility(orderDate, orderDateAccessibility);
        String genieServiceTitle = input.getGenieServiceTitle();
        if (genieServiceTitle == null) {
            genieServiceTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "genieServiceTitle");
        }
        String genieServiceTitleAccessibility = input.getGenieServiceTitleAccessibility();
        if (genieServiceTitleAccessibility == null) {
            genieServiceTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "genieServiceTitleAccessibility");
        }
        TextWithAccessibility textWithAccessibility8 = new TextWithAccessibility(genieServiceTitle, genieServiceTitleAccessibility);
        String expeditedAccessTitle = input.getExpeditedAccessTitle();
        if (expeditedAccessTitle == null) {
            expeditedAccessTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "expeditedAccessTitle");
        }
        String expeditedAccessTitleAccessibility = input.getExpeditedAccessTitleAccessibility();
        if (expeditedAccessTitleAccessibility == null) {
            expeditedAccessTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "expeditedAccessTitleAccessibility");
        }
        TextWithAccessibility textWithAccessibility9 = new TextWithAccessibility(expeditedAccessTitle, expeditedAccessTitleAccessibility);
        String validOn = input.getValidOn();
        if (validOn == null) {
            validOn = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "validOn");
        }
        String validOnAccessibility = input.getValidOnAccessibility();
        if (validOnAccessibility == null) {
            validOnAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "validOnAccessibility");
        }
        TextWithAccessibility textWithAccessibility10 = new TextWithAccessibility(validOn, validOnAccessibility);
        String redeemBetween = input.getRedeemBetween();
        if (redeemBetween == null) {
            redeemBetween = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "redeemBetween");
        }
        String redeemBetweenAccessibility = input.getRedeemBetweenAccessibility();
        if (redeemBetweenAccessibility == null) {
            redeemBetweenAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "redeemBetweenAccessibility");
        }
        TextWithAccessibility textWithAccessibility11 = new TextWithAccessibility(redeemBetween, redeemBetweenAccessibility);
        String pricePerGuest = input.getPricePerGuest();
        if (pricePerGuest == null) {
            pricePerGuest = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "pricePerGuest");
        }
        String pricePerGuestAccessibility = input.getPricePerGuestAccessibility();
        if (pricePerGuestAccessibility == null) {
            pricePerGuestAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "pricePerGuestAccessibility");
        }
        TextWithAccessibility textWithAccessibility12 = new TextWithAccessibility(pricePerGuest, pricePerGuestAccessibility);
        String partySectionTitle = input.getPartySectionTitle();
        if (partySectionTitle == null) {
            partySectionTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "partySectionTitle");
        }
        String partySectionTitleAccessibility = input.getPartySectionTitleAccessibility();
        if (partySectionTitleAccessibility == null) {
            partySectionTitleAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "partySectionTitleAccessibility");
        }
        TextWithAccessibility textWithAccessibility13 = new TextWithAccessibility(partySectionTitle, partySectionTitleAccessibility);
        String emailTitle = input.getEmailTitle();
        if (emailTitle == null) {
            emailTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "emailTitle");
        }
        String emailAccessibility = input.getEmailAccessibility();
        if (emailAccessibility == null) {
            emailAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "emailAccessibility");
        }
        TextWithAccessibility textWithAccessibility14 = new TextWithAccessibility(emailTitle, emailAccessibility);
        String phoneTitle = input.getPhoneTitle();
        if (phoneTitle == null) {
            phoneTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "phoneTitle");
        }
        String phoneAccessibility = input.getPhoneAccessibility();
        if (phoneAccessibility == null) {
            phoneAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "phoneAccessibility");
        }
        TextWithAccessibility textWithAccessibility15 = new TextWithAccessibility(phoneTitle, phoneAccessibility);
        String subTotal = input.getSubTotal();
        if (subTotal == null) {
            subTotal = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "subTotal");
        }
        String subTotalAccessibility = input.getSubTotalAccessibility();
        if (subTotalAccessibility == null) {
            subTotalAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "subTotalAccessibility");
        }
        TextWithAccessibility textWithAccessibility16 = new TextWithAccessibility(subTotal, subTotalAccessibility);
        String taxTitle = input.getTaxTitle();
        if (taxTitle == null) {
            taxTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "taxTitle");
        }
        String taxAccessibility = input.getTaxAccessibility();
        if (taxAccessibility == null) {
            taxAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "taxAccessibility");
        }
        TextWithAccessibility textWithAccessibility17 = new TextWithAccessibility(taxTitle, taxAccessibility);
        String totalOrderPrice = input.getTotalOrderPrice();
        if (totalOrderPrice == null) {
            totalOrderPrice = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "totalOrderPrice");
        }
        String totalOrderPriceAccessibility = input.getTotalOrderPriceAccessibility();
        if (totalOrderPriceAccessibility == null) {
            totalOrderPriceAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "totalOrderPriceAccessibility");
        }
        TextWithAccessibility textWithAccessibility18 = new TextWithAccessibility(totalOrderPrice, totalOrderPriceAccessibility);
        String paidWithTitle = input.getPaidWithTitle();
        if (paidWithTitle == null) {
            paidWithTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "paidWithTitle");
        }
        String paidWithAccessibility = input.getPaidWithAccessibility();
        if (paidWithAccessibility == null) {
            paidWithAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "paidWithAccessibility");
        }
        TextWithAccessibility textWithAccessibility19 = new TextWithAccessibility(paidWithTitle, paidWithAccessibility);
        String cardInformation = input.getCardInformation();
        if (cardInformation == null) {
            cardInformation = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "cardInformation");
        }
        String authorizationTitle = input.getAuthorizationTitle();
        if (authorizationTitle == null) {
            authorizationTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "authorizationTitle");
        }
        String authorizationAccessibility = input.getAuthorizationAccessibility();
        if (authorizationAccessibility == null) {
            authorizationAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "authorizationAccessibility");
        }
        TextWithAccessibility textWithAccessibility20 = new TextWithAccessibility(authorizationTitle, authorizationAccessibility);
        String rrnTitle = input.getRrnTitle();
        if (rrnTitle == null) {
            rrnTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "rrnTitle");
        }
        String rrnAccessibility = input.getRrnAccessibility();
        if (rrnAccessibility == null) {
            rrnAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "rrnAccessibility");
        }
        TextWithAccessibility textWithAccessibility21 = new TextWithAccessibility(rrnTitle, rrnAccessibility);
        String contactUsTitle = input.getContactUsTitle();
        if (contactUsTitle == null) {
            contactUsTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "contactUsTitle");
        }
        int i = 2;
        TextWithAccessibility textWithAccessibility22 = new TextWithAccessibility(contactUsTitle, (String) null, 2, (DefaultConstructorMarker) null);
        String contactUsDescription = input.getContactUsDescription();
        if (contactUsDescription == null) {
            strRecordMissingFieldAndReturnString = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "contactUsDescription");
            i = 2;
            textWithAccessibility = textWithAccessibility22;
            str = null;
        } else {
            str = null;
            strRecordMissingFieldAndReturnString = contactUsDescription;
            textWithAccessibility = textWithAccessibility22;
        }
        TextWithAccessibility textWithAccessibility23 = new TextWithAccessibility(strRecordMissingFieldAndReturnString, str, i, str);
        String cta = input.getCta();
        if (cta == null) {
            cta = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "cta");
        }
        String ctaAccessibility = input.getCtaAccessibility();
        if (ctaAccessibility == null) {
            ctaAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ctaAccessibility");
        }
        return new OrionPaymentOrderConfirmedScreenContent(textWithAccessibility3, orionHeroAsset, textWithAccessibility4, textWithAccessibility5, textWithAccessibility6, textWithAccessibility7, textWithAccessibility8, textWithAccessibility9, textWithAccessibility10, textWithAccessibility11, textWithAccessibility12, orionImportantDetailsLink2, textWithAccessibility13, textWithAccessibility14, textWithAccessibility15, textWithAccessibility16, textWithAccessibility17, textWithAccessibility18, textWithAccessibility19, cardInformation, textWithAccessibility20, textWithAccessibility21, textWithAccessibility, textWithAccessibility23, new TextWithAccessibility(cta, ctaAccessibility), null, null, null, null, 503316480, null);
    }
}
