package com.disney.wdpro.ma.orion.cms.dynamicdata.oneclick.payment.order_confirmed.v2;

import android.R;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsLink;
import com.disney.wdpro.ma.orion.cms.dynamicdata.common.OrionImportantDetailsRawContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.crash.CrashHelperExtensionsKt;
import com.disney.wdpro.ma.orion.cms.dynamicdata.intro.OrionIntroScreenContent;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionCMSGeniePlusV2Document;
import com.disney.wdpro.ma.orion.cms.dynamicdata.v2.raw_content.OrionGenieOrderConfirmedV2RawContent;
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
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ToContentMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieOrderConfirmedV2RawContent;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionCMSGeniePlusV2Document;", "assetCache", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;)V", "input", "map", "(Lcom/disney/wdpro/ma/orion/cms/dynamicdata/v2/raw_content/OrionGenieOrderConfirmedV2RawContent;)Lcom/disney/wdpro/ma/orion/cms/dynamicdata/oneclick/payment/order_confirmed/v2/OrionPaymentOrderConfirmedV2ScreenContent;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/ma/support/assets/cache/MAAssetCache;", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class OrionPaymentOrderConfirmedV2ToContentMapper implements ModelMapper<OrionGenieOrderConfirmedV2RawContent, OrionPaymentOrderConfirmedV2ScreenContent> {

    @NotNull
    private final MAAssetCache<OrionCMSGeniePlusV2Document> assetCache;

    @NotNull
    private final o crashHelper;

    @Inject
    public OrionPaymentOrderConfirmedV2ToContentMapper(@NotNull o oVar, @NotNull MAAssetCache<OrionCMSGeniePlusV2Document> mAAssetCache) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(mAAssetCache, "assetCache");
        this.crashHelper = oVar;
        this.assetCache = mAAssetCache;
    }

    @NotNull
    public OrionPaymentOrderConfirmedV2ScreenContent map(@NotNull OrionGenieOrderConfirmedV2RawContent input) {
        OrionImportantDetailsLink orionImportantDetailsLink;
        int i;
        Intrinsics.checkNotNullParameter(input, "input");
        OrionImportantDetailsRawContent importantDetails = input.getImportantDetails();
        if (importantDetails != null) {
            String text = importantDetails.getText();
            if (text == null) {
                text = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT);
            }
            String accessibilityText = importantDetails.getAccessibilityText();
            if (accessibilityText == null) {
                accessibilityText = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "accessibilityText");
            }
            TextWithAccessibility textWithAccessibility = new TextWithAccessibility(text, accessibilityText);
            String link = importantDetails.getLink();
            if (link == null) {
                link = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "link");
            }
            orionImportantDetailsLink = new OrionImportantDetailsLink(textWithAccessibility, link);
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
        TextWithAccessibility textWithAccessibility2 = new TextWithAccessibility(screenTitle, screenTitleAccessibility);
        MAAssetType.MAImageAsset mAImageAsset = this.assetCache.get("flexBookingHero");
        if (mAImageAsset == null) {
            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl("url", (Integer) null, (Float) null, (MADrawableSpec) null, 12, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
        }
        OrionIntroScreenContent.OrionHeroAsset orionHeroAsset = new OrionIntroScreenContent.OrionHeroAsset(mAImageAsset, "");
        String confirmationMessage = input.getConfirmationMessage();
        if (confirmationMessage == null) {
            confirmationMessage = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "genieConfirmationMessage");
        }
        String confirmationMessageAccessibility = input.getConfirmationMessageAccessibility();
        if (confirmationMessageAccessibility == null) {
            confirmationMessageAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "genieConfirmationMessageAccessibility");
        }
        TextWithAccessibility textWithAccessibility3 = new TextWithAccessibility(confirmationMessage, confirmationMessageAccessibility);
        String confirmationNumber = input.getConfirmationNumber();
        if (confirmationNumber == null) {
            confirmationNumber = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "confirmationNumber");
        }
        String confirmationNumberAccessibility = input.getConfirmationNumberAccessibility();
        if (confirmationNumberAccessibility == null) {
            confirmationNumberAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "confirmationNumberAccessibility");
        }
        TextWithAccessibility textWithAccessibility4 = new TextWithAccessibility(confirmationNumber, confirmationNumberAccessibility);
        String orderDate = input.getOrderDate();
        if (orderDate == null) {
            orderDate = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "orderDate");
        }
        String orderDateAccessibility = input.getOrderDateAccessibility();
        if (orderDateAccessibility == null) {
            orderDateAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "orderDateAccessibility");
        }
        TextWithAccessibility textWithAccessibility5 = new TextWithAccessibility(orderDate, orderDateAccessibility);
        String validOn = input.getValidOn();
        if (validOn == null) {
            validOn = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "validOn");
        }
        String validOnAccessibility = input.getValidOnAccessibility();
        if (validOnAccessibility == null) {
            validOnAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "validOnAccessibility");
        }
        TextWithAccessibility textWithAccessibility6 = new TextWithAccessibility(validOn, validOnAccessibility);
        String emailTitle = input.getEmailTitle();
        if (emailTitle == null) {
            emailTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "emailTitle");
        }
        String emailAccessibility = input.getEmailAccessibility();
        if (emailAccessibility == null) {
            emailAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "emailAccessibility");
        }
        TextWithAccessibility textWithAccessibility7 = new TextWithAccessibility(emailTitle, emailAccessibility);
        String phoneTitle = input.getPhoneTitle();
        if (phoneTitle == null) {
            phoneTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "phoneTitle");
        }
        String phoneAccessibility = input.getPhoneAccessibility();
        if (phoneAccessibility == null) {
            phoneAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "phoneAccessibility");
        }
        TextWithAccessibility textWithAccessibility8 = new TextWithAccessibility(phoneTitle, phoneAccessibility);
        String subTotal = input.getSubTotal();
        if (subTotal == null) {
            subTotal = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "subTotal");
        }
        String subTotalAccessibility = input.getSubTotalAccessibility();
        if (subTotalAccessibility == null) {
            subTotalAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "subTotalAccessibility");
        }
        TextWithAccessibility textWithAccessibility9 = new TextWithAccessibility(subTotal, subTotalAccessibility);
        String subTotalGuestsTemplate = input.getSubTotalGuestsTemplate();
        if (subTotalGuestsTemplate == null) {
            subTotalGuestsTemplate = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "subTotalGuestsTemplate");
        }
        String subTotalGuestsTemplateAccessibility = input.getSubTotalGuestsTemplateAccessibility();
        if (subTotalGuestsTemplateAccessibility == null) {
            subTotalGuestsTemplateAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "subTotalGuestsTemplateAccessibility");
        }
        TextWithAccessibility textWithAccessibility10 = new TextWithAccessibility(subTotalGuestsTemplate, subTotalGuestsTemplateAccessibility);
        String taxTitle = input.getTaxTitle();
        if (taxTitle == null) {
            taxTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "taxTitle");
        }
        String taxAccessibility = input.getTaxAccessibility();
        if (taxAccessibility == null) {
            taxAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "taxAccessibility");
        }
        TextWithAccessibility textWithAccessibility11 = new TextWithAccessibility(taxTitle, taxAccessibility);
        String totalOrderPrice = input.getTotalOrderPrice();
        if (totalOrderPrice == null) {
            totalOrderPrice = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "totalOrderPrice");
        }
        String totalOrderPriceAccessibility = input.getTotalOrderPriceAccessibility();
        if (totalOrderPriceAccessibility == null) {
            totalOrderPriceAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "totalOrderPriceAccessibility");
        }
        TextWithAccessibility textWithAccessibility12 = new TextWithAccessibility(totalOrderPrice, totalOrderPriceAccessibility);
        String paidWithTitle = input.getPaidWithTitle();
        if (paidWithTitle == null) {
            paidWithTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "paidWithTitle");
        }
        String paidWithAccessibility = input.getPaidWithAccessibility();
        if (paidWithAccessibility == null) {
            paidWithAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "paidWithAccessibility");
        }
        TextWithAccessibility textWithAccessibility13 = new TextWithAccessibility(paidWithTitle, paidWithAccessibility);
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
        TextWithAccessibility textWithAccessibility14 = new TextWithAccessibility(authorizationTitle, authorizationAccessibility);
        String rrnTitle = input.getRrnTitle();
        if (rrnTitle == null) {
            rrnTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "rrnTitle");
        }
        String rrnAccessibility = input.getRrnAccessibility();
        if (rrnAccessibility == null) {
            rrnAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "rrnAccessibility");
        }
        TextWithAccessibility textWithAccessibility15 = new TextWithAccessibility(rrnTitle, rrnAccessibility);
        String contactUsTitle = input.getContactUsTitle();
        if (contactUsTitle == null) {
            contactUsTitle = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "contactUsTitle");
        }
        TextWithAccessibility textWithAccessibility16 = new TextWithAccessibility(contactUsTitle, (String) null, 2, (DefaultConstructorMarker) null);
        String contactUsDescription = input.getContactUsDescription();
        if (contactUsDescription == null) {
            contactUsDescription = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "contactUsDescription");
            i = 2;
        } else {
            i = 2;
        }
        TextWithAccessibility textWithAccessibility17 = new TextWithAccessibility(contactUsDescription, (String) null, i, (DefaultConstructorMarker) null);
        String cta = input.getCta();
        if (cta == null) {
            cta = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "cta");
        }
        String ctaAccessibility = input.getCtaAccessibility();
        if (ctaAccessibility == null) {
            ctaAccessibility = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "ctaAccessibility");
        }
        TextWithAccessibility textWithAccessibility18 = new TextWithAccessibility(cta, ctaAccessibility);
        String ctaViewMyDay = input.getCtaViewMyDay();
        if (ctaViewMyDay == null) {
            ctaViewMyDay = CrashHelperExtensionsKt.recordMissingFieldAndReturnString(this.crashHelper, "contactUsDescription");
        }
        return new OrionPaymentOrderConfirmedV2ScreenContent(textWithAccessibility2, orionHeroAsset, textWithAccessibility3, textWithAccessibility4, textWithAccessibility5, textWithAccessibility6, orionImportantDetailsLink2, textWithAccessibility7, textWithAccessibility8, textWithAccessibility9, textWithAccessibility10, textWithAccessibility11, textWithAccessibility12, textWithAccessibility13, cardInformation, textWithAccessibility14, textWithAccessibility15, textWithAccessibility16, textWithAccessibility17, textWithAccessibility18, null, null, new TextWithAccessibility(ctaViewMyDay, (String) null, 2, (DefaultConstructorMarker) null), null, null, R.string.config_defaultOnDeviceIntelligenceService, null);
    }
}
