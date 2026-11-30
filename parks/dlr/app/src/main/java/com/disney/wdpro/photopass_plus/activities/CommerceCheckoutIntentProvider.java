package com.disney.wdpro.photopass_plus.activities;

import android.content.Context;
import android.content.Intent;
import com.disney.wdpro.base_sales_ui_lib.providers.DLRCommerceCheckoutResourceProvider;
import com.disney.wdpro.bookingservices.model.Currency;
import com.disney.wdpro.bookingservices.model.PhotopassCheckoutBody;
import com.disney.wdpro.bookingservices.model.PolicyItem;
import com.disney.wdpro.bookingservices.model.Price;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutActivity;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.config.FastPassCtaAction;
import com.disney.wdpro.commercecheckout.ui.factory.ConfirmationPresenterSection;
import com.disney.wdpro.commercecheckout.ui.factory.ReviewAndPurchasePresenterSection;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ConfirmationConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.ReviewAndPurchaseConfiguration;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.CommerceCheckoutResourceProvider;
import com.disney.wdpro.commercecheckout.ui.fragments.modules.providers.WdwCommerceCheckoutResourceProvider;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.photopass_plus.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNameMap;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DisplayNames;
import com.disney.wdpro.ticket_sales_base_lib.business.product.Policy;
import com.disney.wdpro.ticket_sales_base_lib.business.product.PolicyGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.google.common.base.p;
import com.google.common.collect.d3;
import com.google.common.collect.e1;
import com.google.common.collect.n1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
final class CommerceCheckoutIntentProvider {
    private static final String LINE_BREAK_FORMAT = "%n%n";
    private static final int ONE_SELECTED_DAY = 1;
    private static final String PHOTO_PASS_STEM = "commerce/photopass/";
    private static final String BRICK_SELECTED_DATE_FORMAT = "EEEE, MMM dd, yyyy";
    private static final SimpleDateFormat BRICK_DATE_FORMAT = new SimpleDateFormat(BRICK_SELECTED_DATE_FORMAT);

    private CommerceCheckoutIntentProvider() {
    }

    private static CheckoutConfig buildCheckoutConfig(Context context, SelectedTicketProducts selectedTicketProducts, Calendar calendar, CapturedMediaInfo capturedMediaInfo, String str, String str2, PhotopassCheckoutBody.AnalyticsContextData analyticsContextData, boolean z) {
        String guestMediaId = capturedMediaInfo != null ? capturedMediaInfo.getGuestMediaId() : null;
        ArrayList arrayListI = n1.i();
        List<PolicyItem> listBuildImportantDetails = buildImportantDetails(selectedTicketProducts);
        for (int i = 0; i < selectedTicketProducts.getNumberOfAllAgesTickets(); i++) {
            arrayListI.add(new PhotopassCheckoutBody.TicketOrderItem((String) selectedTicketProducts.getAllAgesProductInstanceId().c(), selectedTicketProducts.getDtiStoreId(), (String) selectedTicketProducts.getAllAgesCategoryId().c(), guestMediaId, transformPrice(selectedTicketProducts.getCombinedTotal()), transformPrice(selectedTicketProducts.getCombinedTax()), listBuildImportantDetails));
        }
        return new CheckoutConfig.Builder().setCheckoutBody(new PhotopassCheckoutBody(selectedTicketProducts.getDestinationId().getId(), false, selectedTicketProducts.getWebStoreId().getId(), arrayListI, analyticsContextData)).setSellableOnDate(calendar).setReviewAndPurchaseConfiguration(getReviewAndPurchaseConfiguration()).setConfirmationConfiguration(getConfirmationConfiguration()).setCommerceCheckoutResourceProvider(getCommerceCheckoutResourceProvider(context, selectedTicketProducts, str, capturedMediaInfo, str2)).setAnalyticsConfiguration(getAnalyticsConfiguration(z)).build();
    }

    private static ExitCtaAction buildExitCtaAction(Context context) {
        return new ExitCtaAction.Builder().setText(resolveGlueText(context, R.string.order_confirmation_go_to_gallery)).setActionForAnalytics(PhotoPassAnalyticsConstants.PHOTO_PASS_ACTION_RETURN_GALLERY).build();
    }

    private static List<PolicyItem> buildImportantDetails(SelectedTicketProducts selectedTicketProducts) {
        ArrayList arrayList = new ArrayList();
        d3 d3VarJ = selectedTicketProducts.getMatchingPolicies(e1.A(PolicyGroup.TERMS_OF_USE), e1.A(PolicyGroup.PolicySubGroup.MATCH_ALL)).j();
        while (d3VarJ.hasNext()) {
            String str = (String) ((Policy) d3VarJ.next()).getPolicyDescriptionMap().get(PolicyGroup.PolicyDescriptionKey.TERMS_OF_USE_DESCRIPTION);
            if (str != null) {
                arrayList.add(new PolicyItem("", str.replace("\\\\", ""), (List) null));
            }
        }
        return arrayList;
    }

    private static AnalyticsConfiguration getAnalyticsConfiguration(boolean z) {
        return new AnalyticsConfiguration("PhotoPass", PHOTO_PASS_STEM, z);
    }

    private static CommerceCheckoutResourceProvider getCommerceCheckoutResourceProvider(Context context, SelectedTicketProducts selectedTicketProducts, String str, CapturedMediaInfo capturedMediaInfo, String str2) {
        String title;
        String subCaption;
        String caption;
        String strConcat = str.concat(LINE_BREAK_FORMAT).concat(resolveGlueText(context, R.string.photo_pass_order_confirmation_message));
        boolean zIsDLR = WebStoreId.isDLR(selectedTicketProducts.getWebStoreId());
        DisplayNames displayNames = (DisplayNames) selectedTicketProducts.getTicketDisplayNames().c();
        if (displayNames.getTicketTitle().d()) {
            DisplayNames.TicketTitle ticketTitle = (DisplayNames.TicketTitle) displayNames.getTicketTitle().c();
            DisplayNameMap.Type type = DisplayNameMap.Type.PLAIN_TEXT;
            title = ticketTitle.getTitle(type);
            caption = ticketTitle.getCaption(type);
            subCaption = ticketTitle.getSubCaption(type);
        } else {
            title = null;
            subCaption = null;
            caption = null;
        }
        String str3 = (capturedMediaInfo == null || selectedTicketProducts.getNumberOfSelectedDays().intValue() != 1) ? "" : BRICK_DATE_FORMAT.format(Long.valueOf(capturedMediaInfo.getCaptureDate().getTime()));
        CommerceCheckoutResourceProvider.Builder commerceResourceProvider = zIsDLR ? DLRCommerceCheckoutResourceProvider.getCommerceResourceProvider(context) : WdwCommerceCheckoutResourceProvider.getCommerceResourceProvider(context);
        if (!str2.isEmpty()) {
            commerceResourceProvider.setTermsAndConditionsCheck(resolveGlueText(context, R.string.photopass_terms_and_conditions_check).concat(str2));
        }
        return commerceResourceProvider.setPhotopassSummaryTagline(caption).setImportantDetailsHeader(resolveGlueText(context, R.string.photopass_commerce_checkout_important_details_header)).setBookedHeader(resolveGlueText(context, R.string.ticket_sales_order_confirmation_title)).setPhotopassSummaryTitle(title).setPhotopassSummaryDescription(subCaption).setOrderPendingHeader(resolveGlueText(context, R.string.ticket_sales_order_confirmation_pending_header)).setOrderPendingText(resolveGlueText(context, R.string.order_confirmation_pending_text)).setShowRefundableDisclaimer(false).setCongratulationsSubheader(resolveGlueText(context, R.string.order_confirmation_number)).setCongratulationsText(strConcat).setShowDeliveryMethodDescription(true).setReviewAndPurchaseTitle(resolveGlueText(context, R.string.photopass_commerce_checkout_review_and_purchase_title)).setPurchaseButtonText(resolveGlueText(context, R.string.purchase_button_text)).setConfirmationFinePrintDeltaDefault(!zIsDLR).setConfirmationFinePrintDLR(zIsDLR).setLoadingMessages(getLoadingMessages(context)).setPhotopassSummaryDate(str3).build();
    }

    private static ConfirmationConfiguration getConfirmationConfiguration() {
        return new ConfirmationConfiguration.Builder().addSection(ConfirmationPresenterSection.PHOTOPASS_SUMMARY).addSection(ConfirmationPresenterSection.ORDER_PENDING).addSection(ConfirmationPresenterSection.CONGRATULATIONS).addSection(ConfirmationPresenterSection.TICKET_INSTRUCTIONS).addSection(ConfirmationPresenterSection.PRICE_AND_PAYMENT_INFO).addSection(ConfirmationPresenterSection.MY_PHOTOS_EXIT_CTA).build();
    }

    static Intent getIntent(Context context, SelectedTicketProducts selectedTicketProducts, Calendar calendar, String str, CapturedMediaInfo capturedMediaInfo, String str2, PhotopassCheckoutBody.AnalyticsContextData analyticsContextData, boolean z) {
        return CheckoutActivity.createIntent(context, buildCheckoutConfig(context, selectedTicketProducts, calendar, capturedMediaInfo, str2, str, analyticsContextData, z), buildExitCtaAction(context), (FastPassCtaAction) null);
    }

    private static List<String> getLoadingMessages(Context context) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(resolveGlueText(context, R.string.order_summary_purchase_spinner_text_purchasing));
        arrayList.add(resolveGlueText(context, R.string.order_summary_purchase_spinner_text_verifying_order));
        return arrayList;
    }

    private static ReviewAndPurchaseConfiguration getReviewAndPurchaseConfiguration() {
        return new ReviewAndPurchaseConfiguration.Builder().withAssignTickets(true).withResetEntryPoint().withResidencyValidation(true).withResetFlowEnabled().withErrorBannerRetryButton().addSection(ReviewAndPurchasePresenterSection.PHOTOPASS_SUMMARY).addSection(ReviewAndPurchasePresenterSection.PAYMENT_WIDGET).addSection(ReviewAndPurchasePresenterSection.TOTAL).build();
    }

    private static String resolveGlueText(Context context, int i) {
        String string = context.getString(i);
        String resourceEntryName = context.getResources().getResourceEntryName(i);
        StringBuilder sb = new StringBuilder();
        sb.append("resolveGlueText: resource=");
        sb.append(resourceEntryName);
        sb.append(" | rawValue=[");
        sb.append(string);
        sb.append("]");
        String strAsPhotoPassGlueText = PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(string);
        if (a.a(strAsPhotoPassGlueText) || strAsPhotoPassGlueText.trim().isEmpty()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("resolveGlueText: resource=");
            sb2.append(resourceEntryName);
            sb2.append(" | resolved to BLANK, using fallback=[");
            sb2.append(string);
            sb2.append("]");
            if (string == null) {
                string = "";
            }
            strAsPhotoPassGlueText = string;
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("resolveGlueText: resource=");
        sb3.append(resourceEntryName);
        sb3.append(" | resolved=[");
        sb3.append(strAsPhotoPassGlueText);
        sb3.append("] | isBlank=");
        sb3.append(strAsPhotoPassGlueText.trim().isEmpty());
        return strAsPhotoPassGlueText;
    }

    private static Price transformPrice(p<com.disney.wdpro.ticket_sales_base_lib.business.Price> pVar) {
        if (pVar.d()) {
            return new Price(Currency.USD, ((com.disney.wdpro.ticket_sales_base_lib.business.Price) pVar.c()).getValue());
        }
        return null;
    }
}
