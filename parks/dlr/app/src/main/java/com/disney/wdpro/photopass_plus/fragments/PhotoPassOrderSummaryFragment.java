package com.disney.wdpro.photopass_plus.fragments;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.checkout.errors.BookingApiErrorMessageInterface;
import com.disney.wdpro.base_sales_ui_lib.checkout.manager.TicketSalesCheckoutManager;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketBrickUiHelper;
import com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager;
import com.disney.wdpro.base_sales_ui_lib.ui.FocusAwareListeners;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.photopass_plus.R;
import com.disney.wdpro.photopass_plus.abtesting.ExperienceActions;
import com.disney.wdpro.photopass_plus.accessibility.PhotoPassOrderSummaryAccessibilityHelperImpl;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsConstants;
import com.disney.wdpro.photopass_plus.analytics.PhotoPassAnalyticsUtil;
import com.disney.wdpro.photopass_plus.checkout.errors.BookingApiErrorMessageProviderPP;
import com.disney.wdpro.photopass_plus.localization.PhotoPassGlueTextExtensionsKt;
import com.disney.wdpro.photopass_plus.models.CapturedMediaInfo;
import com.disney.wdpro.photopass_plus.utils.PhotoPassOrderSummaryHelper;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderFormBuilder;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_managers.CreateTicketOrderEvent;
import com.disney.wdpro.ticket_sales_managers.PurchaseTicketOrderEvent;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseOrderSummaryManagersFragment;
import com.google.common.base.s;
import com.google.common.collect.q1;
import com.squareup.otto.Subscribe;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public final class PhotoPassOrderSummaryFragment extends BaseOrderSummaryManagersFragment {
    private PhotoPassPaywallFragment.PayWallActions actionListener;
    private BookingApiErrorMessageInterface bookingApiErrorMessageProvider;
    private CheckBox expirationPolicyCheckBox;
    private PhotoPassOrderSummaryHelper photoPassOrderSummaryHelper;
    private Map<SupportedPaymentType, Integer> purchaseButtonCaptionMap = q1.s(SupportedPaymentType.class);
    private Map<SupportedPaymentType, List<Integer>> purchaseSpinnerMessageResourceList = q1.s(SupportedPaymentType.class);

    public static PhotoPassOrderSummaryFragment newInstance(SelectedTicketProducts selectedTicketProducts, int i, HashMap<SupportedPaymentType, Class<?>> map) {
        PhotoPassOrderSummaryFragment photoPassOrderSummaryFragment = new PhotoPassOrderSummaryFragment();
        BaseOrderSummaryFragment.ArgumentBuilder argumentBuilderCreateInstance = BaseOrderSummaryFragment.ArgumentBuilder.createInstance();
        argumentBuilderCreateInstance.withAnalyticsConstant("PhotoPass");
        argumentBuilderCreateInstance.withSelectedTicket(selectedTicketProducts);
        argumentBuilderCreateInstance.withViewLocation(i);
        argumentBuilderCreateInstance.withSellableOnDate((Calendar) selectedTicketProducts.getSellableOnDate().h());
        argumentBuilderCreateInstance.withSupportedPaymentTypes(map);
        argumentBuilderCreateInstance.withTermsAndConditionsCheckBoxHelper(new PhotoPassOrderSummaryAccessibilityHelperImpl());
        photoPassOrderSummaryFragment.setArguments(argumentBuilderCreateInstance.build());
        return photoPassOrderSummaryFragment;
    }

    private void populatePurchaseButtonCaptionMap() {
        this.purchaseButtonCaptionMap.put(SupportedPaymentType.CREDIT_CARD, Integer.valueOf(R.string.order_summary_purchase));
        this.purchaseButtonCaptionMap.put(SupportedPaymentType.ALIPAY, Integer.valueOf(R.string.order_summary_purchase));
        if (SupportedPaymentType.values().length != this.purchaseButtonCaptionMap.size()) {
            throw new IllegalStateException("Not all supported payment types are mapped for purchase button caption string id");
        }
    }

    private void populatePurchaseSpinnerMessageResourceList() {
        this.purchaseSpinnerMessageResourceList.put(SupportedPaymentType.CREDIT_CARD, new ArrayList(Arrays.asList(Integer.valueOf(R.string.order_summary_purchase_spinner_text_purchasing), Integer.valueOf(R.string.order_summary_purchase_spinner_text_verifying_order))));
        this.purchaseSpinnerMessageResourceList.put(SupportedPaymentType.ALIPAY, null);
        if (SupportedPaymentType.values().length != this.purchaseSpinnerMessageResourceList.size()) {
            throw new IllegalStateException("Not all supported payment types are mapped for purchase spinner message resource list id");
        }
    }

    private void populatePurchaseStringsBasedOnSupportedPayment() {
        populatePurchaseButtonCaptionMap();
        populatePurchaseSpinnerMessageResourceList();
    }

    protected void assignTicketToPurchaser(SelectedTicketProducts selectedTicketProducts) {
        TicketOrderForm ticketOrderForm = getTicketOrderForm();
        s.z(ticketOrderForm.getTicketCount() > 0, "No tickets found in ticket order.");
        ticketOrderForm.assignTicket(0, (UserDataContainer) ticketOrderForm.getPurchaser().c());
    }

    protected TicketOrderForm buildOrder(TicketSalesCheckoutManager ticketSalesCheckoutManager, SelectedTicketProducts selectedTicketProducts) {
        TicketOrderFormBuilder ticketOrderFormBuilderNewTicketOrderFormBuilder = ticketSalesCheckoutManager.newTicketOrderFormBuilder(selectedTicketProducts.getWebStoreId(), selectedTicketProducts.getProductCategoryType());
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < selectedTicketProducts.getNumberOfAllAgesTickets(); i++) {
            CapturedMediaInfo captureMediaInfo = this.actionListener.getCaptureMediaInfo();
            arrayList.add(new TicketItem.TicketItemBuilder().withProductInstanceId((String) selectedTicketProducts.getAllAgesProductInstanceId().c()).withSku((String) selectedTicketProducts.getAllAgesATSCode().c()).withPricing(selectedTicketProducts.getAllAgesPricing()).withCategoryId((String) selectedTicketProducts.getAllAgesCategoryId().c()).withDtiStoreId(selectedTicketProducts.getDtiStoreId()).withMediaId(captureMediaInfo != null ? captureMediaInfo.getGuestMediaId() : null).build());
        }
        ticketOrderFormBuilderNewTicketOrderFormBuilder.addTickets(arrayList);
        ticketOrderFormBuilderNewTicketOrderFormBuilder.setSessionId(selectedTicketProducts.getSessionId());
        ticketOrderFormBuilderNewTicketOrderFormBuilder.setPurchaserSwid(((f) this).authenticationManager.getUserSwid());
        ticketOrderFormBuilderNewTicketOrderFormBuilder.setDestinationId(selectedTicketProducts.getDestinationId());
        ticketOrderFormBuilderNewTicketOrderFormBuilder.setSellableOnDate((Calendar) selectedTicketProducts.getSellableOnDate().h());
        return ticketOrderFormBuilderNewTicketOrderFormBuilder.build();
    }

    protected TicketBrickUiHelper createTicketBrickUiHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper) {
        PhotoPassTicketBrickUiHelper photoPassTicketBrickUiHelper = new PhotoPassTicketBrickUiHelper(null, ticketSalesAnalyticsHelper);
        CapturedMediaInfo captureMediaInfo = this.actionListener.getCaptureMediaInfo();
        if (captureMediaInfo != null) {
            photoPassTicketBrickUiHelper.withCaptureMediaInfo(captureMediaInfo);
        }
        return photoPassTicketBrickUiHelper;
    }

    protected int getCommonErrorMessageResource() {
        return R.string.photo_pass_plus_common_error_message;
    }

    protected int getConnectionLostMessageResource() {
        return R.string.photo_pass_plus_purchase_lost_connection_message;
    }

    protected BookingApiErrorMessageInterface getErrorMessageProvider() {
        return this.bookingApiErrorMessageProvider;
    }

    protected int getNotAdultErrorMessageResource() {
        return R.string.photo_pass_plus_error_not_adult_message;
    }

    protected int getPurchaseButtonMessageResource(SupportedPaymentType supportedPaymentType) {
        return this.purchaseButtonCaptionMap.get(supportedPaymentType).intValue();
    }

    protected List<Integer> getPurchaseSpinnerMessageResourceList(SupportedPaymentType supportedPaymentType) {
        return this.purchaseSpinnerMessageResourceList.get(supportedPaymentType);
    }

    protected CharSequence getTitle() {
        return PhotoPassGlueTextExtensionsKt.asPhotoPassGlueText(getString(R.string.pp_order_summary_title));
    }

    public void onActivityCreated(Bundle bundle) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onActivityCreated(bundle);
        this.bookingApiErrorMessageProvider = new BookingApiErrorMessageProviderPP(getActivity(), ((SalesBaseFragment) this).formatters);
    }

    public void onAttach(Context context) {
        dagger.android.support.a.b(this);
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onAttach(context);
        Activity activity = context instanceof Activity ? (Activity) context : null;
        try {
            this.actionListener = (PhotoPassPaywallFragment.PayWallActions) activity;
            populatePurchaseStringsBasedOnSupportedPayment();
            ((ExperienceActions) activity).trackOrderSummaryAction();
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement PayWallActions, StringsProvider and ExperienceActions");
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Subscribe
    public void onCreateTicketOrderEvent(CreateTicketOrderEvent createTicketOrderEvent) {
        super.onCreateTicketOrderEvent(createTicketOrderEvent);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Subscribe
    public void onFetchUserIdentificationProfileAndPayment(ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onFetchUserIdentificationProfileAndPayment(userIdProfileAndPaymentEvent);
    }

    @Subscribe
    public void onPurchaseTicketOrderEvent(PurchaseTicketOrderEvent purchaseTicketOrderEvent) {
        super.onPurchaseTicketOrderEvent(purchaseTicketOrderEvent);
    }

    public void onTermsAndConditionsAccepted(boolean z) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onTermsAndConditionsAccepted(z);
        CheckBox checkBox = this.expirationPolicyCheckBox;
        if (checkBox != null) {
            checkBox.setChecked(true);
        }
        updatePurchaseButtonVisualState();
    }

    protected void populateExpirationPolicyCheckContainer(LinearLayout linearLayout) {
        SelectedTicketProducts selectedTicketProducts;
        CapturedMediaInfo captureMediaInfo = this.actionListener.getCaptureMediaInfo();
        if (captureMediaInfo == null || captureMediaInfo.getCaptureDate() == null || (selectedTicketProducts = ((BaseOrderSummaryFragment) this).selectedTicketProducts) == null || selectedTicketProducts.getProductCategoryType() == null) {
            return;
        }
        PhotoPassOrderSummaryHelper photoPassOrderSummaryHelper = new PhotoPassOrderSummaryHelper(getActivity(), captureMediaInfo, ((BaseOrderSummaryFragment) this).selectedTicketProducts);
        this.photoPassOrderSummaryHelper = photoPassOrderSummaryHelper;
        if (photoPassOrderSummaryHelper.isExpirationPolicyCheckBoxRequired()) {
            String expirationPolicyCheckBoxLabel = this.photoPassOrderSummaryHelper.getExpirationPolicyCheckBoxLabel();
            View viewInflate = getActivity().getLayoutInflater().inflate(R.layout.ticket_sales_fragment_expiration_policy_check, (ViewGroup) linearLayout, false);
            this.expirationPolicyCheckBox = (CheckBox) viewInflate.findViewById(R.id.expiration_policy_check_box);
            ((TextView) viewInflate.findViewById(R.id.expiration_policy_text_view)).setText(expirationPolicyCheckBoxLabel);
            this.expirationPolicyCheckBox.setOnClickListener(FocusAwareListeners.newViewClickListener());
            this.expirationPolicyCheckBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.photopass_plus.fragments.PhotoPassOrderSummaryFragment.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    if (compoundButton.isPressed()) {
                        ((BaseOrderSummaryFragment) PhotoPassOrderSummaryFragment.this).termsAndConditionsHelper.onExpirationPolicyCheckChange(z);
                    }
                }
            });
            this.expirationPolicyCheckBox.setContentDescription(expirationPolicyCheckBoxLabel);
            this.expirationPolicyCheckBox.setVisibility(4);
            if (isABHideCheckboxTestEnabled()) {
                return;
            }
            linearLayout.addView(viewInflate);
        }
    }

    protected void trackCCAddedManually() {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put("link.category", "PhotoPass");
        ((f) this).analyticsHelper.b(PhotoPassAnalyticsConstants.PHOTO_PASS_ACTION_ADD_CARD, mapR);
    }

    protected void trackCCRemove() {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put("link.category", "PhotoPass");
        ((f) this).analyticsHelper.b(PhotoPassAnalyticsConstants.PHOTO_PASS_ACTION_REPLACE_CARD, mapR);
    }

    protected void trackCreateOrderError(String str, String str2, Integer num) {
        trackOrderError(str, str2, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_FAILED_SERVICE, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_ON_CREATE_ORDER, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_STATUS_CODE, num);
    }

    protected void trackOrderSummaryState(SelectedTicketProducts selectedTicketProducts) {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRODUCT_STRING, PhotoPassAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
        mapR.put("link.category", "PhotoPass");
        mapR.put("store", PhotoPassAnalyticsUtil.getAnalyticsStoreName());
        mapR.put("&&events", String.format(PhotoPassAnalyticsConstants.PHOTO_PASS_VALUE_EVENT_STRING, ((BaseOrderSummaryManagersFragment) this).ticketSalesCheckoutManager.getOrderId(Long.valueOf(getTicketOrderForm().getFormId()))));
        CapturedMediaInfo captureMediaInfo = this.actionListener.getCaptureMediaInfo();
        if (captureMediaInfo != null) {
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_DATE_FORMAT, locale);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_TIME_FORMAT, locale);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_EXPERIENCE_ID, captureMediaInfo.getExperienceId());
            mapR.put("location", captureMediaInfo.getLocation());
            mapR.put("search.window", String.valueOf(captureMediaInfo.getSearchWindow()));
            mapR.put("assetid", captureMediaInfo.getAssetId());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PHOTO_TYPE, captureMediaInfo.getMediaCategory());
            String str = simpleDateFormat.format(captureMediaInfo.getCaptureDate());
            String str2 = simpleDateFormat2.format(captureMediaInfo.getCaptureDate());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_DATE, str);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_TIME, str2);
        }
        ((f) this).analyticsHelper.d(PhotoPassAnalyticsConstants.PHOTO_PASS_STATE_ORDER_SUMMARY, PhotoPassOrderSummaryFragment.class.getSimpleName(), mapR);
    }

    protected void trackPurchase(SelectedTicketProducts selectedTicketProducts) {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PRODUCT_STRING, PhotoPassAnalyticsUtil.getAnalyticsProductString(selectedTicketProducts));
        mapR.put("link.category", "PhotoPass");
        mapR.put("store", PhotoPassAnalyticsUtil.getAnalyticsStoreName());
        CapturedMediaInfo captureMediaInfo = this.actionListener.getCaptureMediaInfo();
        if (captureMediaInfo != null) {
            Locale locale = Locale.US;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_DATE_FORMAT, locale);
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(PhotoPassAnalyticsUtil.ANALYTICS_TIME_FORMAT, locale);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_EXPERIENCE_ID, captureMediaInfo.getExperienceId());
            mapR.put("location", captureMediaInfo.getLocation());
            mapR.put("search.window", String.valueOf(captureMediaInfo.getSearchWindow()));
            mapR.put("assetid", captureMediaInfo.getAssetId());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_PHOTO_TYPE, captureMediaInfo.getMediaCategory());
            String str = simpleDateFormat.format(captureMediaInfo.getCaptureDate());
            String str2 = simpleDateFormat2.format(captureMediaInfo.getCaptureDate());
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_DATE, str);
            mapR.put(PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_SEARCH_TIME, str2);
        }
        ((f) this).analyticsHelper.b("photopass.purchase", mapR);
    }

    protected void trackPurchaseOrderError(String str, String str2, Integer num) {
        trackOrderError(str, str2, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_FAILED_SERVICE, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_ON_PURCHASE_ORDER, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_STATUS_CODE, num);
    }

    protected void trackScanCC() {
        Map mapR = ((f) this).analyticsHelper.r();
        mapR.put("link.category", "PhotoPass");
        ((f) this).analyticsHelper.b(PhotoPassAnalyticsConstants.PHOTO_PASS_ACTION_SCAN_CARD, mapR);
    }

    protected void trackUserProfilePaymentError(String str, String str2, Integer num) {
        trackOrderError(str, str2, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_FAILED_SERVICE, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_ON_FETCH_PROFILE_AND_PAYMENT, PhotoPassAnalyticsConstants.PHOTO_PASS_KEY_ERROR_STATUS_CODE, num);
    }
}
