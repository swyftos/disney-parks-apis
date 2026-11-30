package com.disney.wdpro.ap_commerce_checkout.fragments;

import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ap_commerce_checkout.ApUtils;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.ui.APConfirmationScreenUIHelper;
import com.disney.wdpro.ap_commerce_checkout.views.APCreditCardInformation;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.analytics.TicketSalesAnalyticsHelper;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketBrickUiHelper;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.utils.FlipCardAnimationUtils;
import com.disney.wdpro.base_sales_ui_lib.utils.SafeLinkMovementMethod;
import com.disney.wdpro.base_sales_ui_lib.utils.StringNameBuilder;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.base_sales_ui_lib.views.BaseCreditCardInformation;
import com.disney.wdpro.base_sales_ui_lib.views.PassHolderViewItem;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.BookingStatus;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.PaymentUsed;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.utils.SerializablePair;
import com.disney.wdpro.ticket_sales_base_lib.utils.StringUtils;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.ConfirmationPolicy;
import com.disney.wdpro.ticket_sales_booking_lib.business.checkout.models.PurchaseConfirmation;
import com.disney.wdpro.ticket_sales_managers.fragments.BaseConfirmationManagerFragment;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class APOrderConfirmationFragment extends BaseConfirmationManagerFragment {
    private static final String ANALYTICS_PRODUCT_STRING = "ANALYTICS_PRODUCT_STRING";
    private static final String ANALYTICS_TICKET_SALES_M_PURCHASE_DEFAULT = "1";
    private static final String ANALYTICS_TICKET_SALES_ORDER_PENDING_DEFAULT = "1";
    private static final int ANIMATION_DELAY = 500;
    private static final String DELIVERY_DESCRIPTION_CONFIRMATION_NUMBER = "{CONFIRMATION_NUMBER}";
    private static final String SAVE_PASSHOLDER_ITEMS = "SAVE_PASSHOLDER_ITEMS";
    private static final int ZERO = 0;
    private AffiliationType affiliationType;
    private String analyticsProductString;
    private APCreditCardInformation ccInfo;
    private LinearLayout confirmationContainerView;
    private TextView confirmationEmailTextView;
    private LinearLayout confirmationNumberAccessibilityContainer;
    private TextView orderConfirmationCodeHeader;
    private TextView orderConfirmationCodeText;
    private View orderConfirmationFinePrintSeparator;
    private TextView orderConfirmationFinePrintText;
    private LottieAnimationView orderConfirmationImageMickey;
    private LinearLayout orderConfirmationPolicyContainer;
    private View orderConfirmationPolicySeparator;
    private TextView orderDate;
    private ArrayList<SerializablePair<UserDataContainer, p<String>>> passHolderItems;
    private LinearLayout passHolderListView;
    private ViewGroup pendingOrderView;
    private TextView ticketInstructionsHeader;
    private View ticketInstructionsSeparator;
    private TextView ticketInstructionsText;
    private RelativeLayout ticketsAndPassesButton;
    private TextView ticketsAndPassesHeader;
    private View ticketsAndPassesSeparator;
    private TextView ticketsAndPassesText;
    private APConfirmationScreenUIHelper uiHelper;
    private TextView welcomeConfirmationText;

    protected static class APOrderConfirmationArgumentBuilder extends BaseConfirmationFragment.ArgumentBuilder {
        private String analyticsProductString;
        private ArrayList<SerializablePair<UserDataContainer, p<String>>> passHolderItems;

        protected APOrderConfirmationArgumentBuilder() {
        }

        public static APOrderConfirmationArgumentBuilder createInstance() {
            return new APOrderConfirmationArgumentBuilder();
        }

        public Bundle build() {
            Bundle bundleBuild = super.build();
            bundleBuild.putSerializable(APOrderConfirmationFragment.SAVE_PASSHOLDER_ITEMS, this.passHolderItems);
            bundleBuild.putString(APOrderConfirmationFragment.ANALYTICS_PRODUCT_STRING, this.analyticsProductString);
            return bundleBuild;
        }

        public APOrderConfirmationArgumentBuilder withAnalyticsProductString(String str) {
            this.analyticsProductString = str;
            return this;
        }

        public APOrderConfirmationArgumentBuilder withPassHolderItems(ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayList) {
            this.passHolderItems = arrayList;
            return this;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void addPolicyToView(ConfirmationPolicy confirmationPolicy) {
        StringBuilder sb = new StringBuilder();
        Iterator it = confirmationPolicy.getPolicyContent().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        TextView textView = new TextView(getContext());
        textView.setText(Html.fromHtml(sb.toString()));
        textView.setTextAppearance(R.style.TWDCFont_Light_C2_G);
        this.orderConfirmationPolicyContainer.addView(textView);
    }

    private String buildStringName(PersonName personName) {
        return new StringNameBuilder(personName).needTitle().needFirstName().needMiddleName().needLastName().needSuffix().buildStringName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initializeUiHelper() {
        this.uiHelper = new APConfirmationScreenUIHelper(getContext(), getSelectedTicketProducts(), Boolean.valueOf(((BaseConfirmationManagerFragment) this).confirmation.isGuestOnMonthlyPlan()));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment] */
    public static final APOrderConfirmationFragment newInstance(SelectedTicketProducts selectedTicketProducts, Long l, ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayList, String str) {
        ?? aPOrderConfirmationFragment = new APOrderConfirmationFragment();
        aPOrderConfirmationFragment.setArguments(APOrderConfirmationArgumentBuilder.createInstance().withPassHolderItems(arrayList).withAnalyticsProductString(str).withSelectedTicket(selectedTicketProducts).withTicketOrderForm(l).build());
        return aPOrderConfirmationFragment;
    }

    private void setTextCopy() {
        if (((SalesBaseFragment) this).purchaseFlowType == PurchaseFlowType.PURCHASE_ANNUAL_PASS_RENEWAL) {
            this.ticketsAndPassesText.setText(R.string.ap_renewals_confirmation_order_tickets_and_passes_text);
        } else {
            this.ticketsAndPassesText.setText(R.string.ap_confirmation_order_tickets_and_passes_text);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void updatePassHoldersList() {
        String string;
        this.passHolderListView.removeAllViews();
        for (SerializablePair<UserDataContainer, p<String>> serializablePair : this.passHolderItems) {
            PassHolderViewItem passHolderViewItem = new PassHolderViewItem(getContext());
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(0, getResources().getDimensionPixelOffset(R.dimen.margin_normal), 0, 0);
            passHolderViewItem.getChildAt(0).setLayoutParams(layoutParams);
            passHolderViewItem.setPassholderDetailsVisibility(8);
            this.affiliationType = null;
            if (o.a(((f) this).authenticationManager.getUserSwid(), ((UserDataContainer) serializablePair.first).getSwid())) {
                string = getString(R.string.ap_commerce_suffix_me);
                if (((UserDataContainer) serializablePair.first).getAffiliationType().d()) {
                    this.affiliationType = (AffiliationType) ((UserDataContainer) serializablePair.first).getAffiliationType().c();
                }
            } else {
                string = "";
            }
            String string2 = getString(R.string.ap_commerce_passholder_name, buildStringName(((UserDataContainer) serializablePair.first).getPersonName()), string);
            CharSequence charSequence = (CharSequence) ((p) serializablePair.second).g(getString(R.string.empty_string));
            passHolderViewItem.setPassholderName(string2);
            passHolderViewItem.setAnnualPassName(charSequence);
            passHolderViewItem.setGuestInformationContentDescription(string2, charSequence);
            if (this.uiHelper.shouldDisplayGuestAvatar()) {
                passHolderViewItem.setAvatar(((UserDataContainer) serializablePair.first).getAvatar().getImageAvatar(), R.drawable.default_avatar);
            }
            passHolderViewItem.setPassholderNameAppearance(R.style.TWDCFont_Heavy_B1_D);
            passHolderViewItem.setAnnualPassNameAppearance(R.style.TWDCFont_Light_B2_D);
            this.passHolderListView.addView(passHolderViewItem);
        }
    }

    protected TicketBrickUiHelper createTicketBrickUiHelper(FlipCardAnimationUtils.FlippedViewVisibilityNotifier flippedViewVisibilityNotifier, TicketSalesAnalyticsHelper ticketSalesAnalyticsHelper) {
        return new TicketBrickUiHelper() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment.4
            public View createSelectedProductsView(LayoutInflater layoutInflater, ViewGroup viewGroup, SelectedTicketProducts selectedTicketProducts) {
                return new View(APOrderConfirmationFragment.this.getActivity());
            }

            public void populateSelectedTicketHeader(TicketSalesConfigManager ticketSalesConfigManager, View view, boolean z, String str, boolean z2) {
            }
        };
    }

    public String getAnalyticsPageName() {
        return k.IGNORE;
    }

    protected BaseCreditCardInformation getCCInfo() {
        this.ccInfo.setIsMonthlyPayment(((BaseConfirmationManagerFragment) this).confirmation.isGuestOnMonthlyPlan());
        return this.ccInfo;
    }

    protected BaseConfirmationManagerFragment.ConfirmationTitles getConfirmationTitles(PurchaseConfirmation purchaseConfirmation) {
        return new BaseConfirmationManagerFragment.ConfirmationTitles(WebStoreId.isWDW(getSelectedTicketProducts().getWebStoreId()) ? R.string.ap_commerce_order_confirmation_title_wdw : R.string.ap_commerce_order_confirmation_title_dlr, R.string.ticket_sales_order_pending_title);
    }

    protected CharSequence getDeliveryInstructionsBodySpanned(String str, String str2) {
        return str;
    }

    protected BaseConfirmationManagerFragment.OrderPlacedUiHelper getOrderPlacedHelper() {
        return new BaseConfirmationManagerFragment.OrderPlacedUiHelper() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment.2
            public void updateOrderPlacedUi(PurchaseConfirmation purchaseConfirmation) {
            }
        };
    }

    protected View getTicketBrickView() {
        return null;
    }

    protected CharSequence getTitle() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            this.passHolderItems = (ArrayList) bundle.getSerializable(SAVE_PASSHOLDER_ITEMS);
            return;
        }
        Bundle arguments = getArguments();
        this.passHolderItems = (ArrayList) arguments.getSerializable(SAVE_PASSHOLDER_ITEMS);
        this.analyticsProductString = arguments.getString(ANALYTICS_PRODUCT_STRING);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        View viewInflate = layoutInflater.inflate(R.layout.ap_fragment_order_confirmation, viewGroup, false);
        this.pendingOrderView = (ViewGroup) viewInflate.findViewById(R.id.ap_commerce_order_confirmation_pending_order);
        this.welcomeConfirmationText = (TextView) viewInflate.findViewById(R.id.confirmation_welcome_text_view);
        this.confirmationNumberAccessibilityContainer = (LinearLayout) viewInflate.findViewById(R.id.accessibility_container_confirmation_number);
        this.confirmationEmailTextView = (TextView) viewInflate.findViewById(R.id.confirmation_email_text_view);
        this.ticketInstructionsHeader = (TextView) viewInflate.findViewById(R.id.ticket_instructions_header);
        this.ticketInstructionsText = (TextView) viewInflate.findViewById(R.id.ticket_instructions_text);
        this.ticketInstructionsSeparator = viewInflate.findViewById(R.id.ticket_instructions_separator);
        this.orderDate = (TextView) viewInflate.findViewById(R.id.confirmation_date_value);
        this.orderConfirmationImageMickey = viewInflate.findViewById(R.id.order_confirmation_animated_mickey);
        this.orderConfirmationCodeHeader = (TextView) viewInflate.findViewById(R.id.order_confirmation_code_header);
        this.orderConfirmationCodeText = (TextView) viewInflate.findViewById(R.id.order_confirmation_code_text);
        if (WebStoreId.isWDW(getSelectedTicketProducts().getWebStoreId())) {
            this.orderConfirmationImageMickey.setAnimation("animated_mickey_wdw.json");
            i = R.drawable.ap_tickets_and_passes_wdw;
        } else {
            this.orderConfirmationImageMickey.setAnimation("animated_mickey_dlr.json");
            i = R.drawable.ap_tickets_and_passes_dlr;
        }
        this.ticketsAndPassesButton = (RelativeLayout) viewInflate.findViewById(R.id.btn_tickets_and_passes);
        this.ticketsAndPassesSeparator = viewInflate.findViewById(R.id.tickets_and_passes_separator);
        this.ticketsAndPassesHeader = (TextView) viewInflate.findViewById(R.id.tickets_and_passes_header);
        this.ticketsAndPassesText = (TextView) viewInflate.findViewById(R.id.tickets_and_passes_text);
        this.confirmationContainerView = (LinearLayout) viewInflate.findViewById(R.id.ap_commerce_logo_container);
        this.ticketsAndPassesButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                APOrderConfirmationFragment.this.getActivity().setResult(-1);
                APOrderConfirmationFragment.this.setNextButtonAction();
            }
        });
        this.orderConfirmationFinePrintSeparator = viewInflate.findViewById(R.id.fine_print_text_separator);
        TextView textView = (TextView) viewInflate.findViewById(R.id.order_confirmation_fine_print_text);
        this.orderConfirmationFinePrintText = textView;
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        SelectedTicketProducts selectedTicketProducts = getSelectedTicketProducts();
        SelectedTicketProducts.PolicyUILocation policyUILocation = SelectedTicketProducts.PolicyUILocation.ORDER_SUMMARY_IMPORTANT_DETAILS;
        if (selectedTicketProducts.getPolicy(policyUILocation) != null) {
            this.orderConfirmationFinePrintText.setText(Html.fromHtml(getSelectedTicketProducts().getPolicy(policyUILocation).toString()));
            this.orderConfirmationFinePrintSeparator.setVisibility(0);
            this.orderConfirmationFinePrintText.setVisibility(0);
        }
        this.orderConfirmationPolicySeparator = viewInflate.findViewById(R.id.policy_text_separator);
        this.orderConfirmationPolicyContainer = (LinearLayout) viewInflate.findViewById(R.id.order_confirmation_policy_linear);
        this.ccInfo = (APCreditCardInformation) viewInflate.findViewById(R.id.credit_card_information);
        this.passHolderListView = (LinearLayout) viewInflate.findViewById(R.id.ap_commerce_passholder_list);
        ((TextView) viewInflate.findViewById(R.id.ap_ticket_and_passes_icon)).setCompoundDrawablesWithIntrinsicBounds(0, i, 0, 0);
        setTextCopy();
        return viewInflate;
    }

    public void onResume() {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment*/.onResume();
        new Handler().postDelayed(new Runnable() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.APOrderConfirmationFragment.1
            @Override // java.lang.Runnable
            public void run() {
                APOrderConfirmationFragment.this.orderConfirmationImageMickey.u();
            }
        }, 500L);
    }

    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putSerializable(SAVE_PASSHOLDER_ITEMS, this.passHolderItems);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void renderRemainingUi(PurchaseConfirmation purchaseConfirmation) {
        if (purchaseConfirmation.getOrderStatus() != BookingStatus.BOOKED) {
            this.confirmationContainerView.setVisibility(8);
            this.pendingOrderView.setVisibility(0);
            return;
        }
        if (this.uiHelper.shouldDisplayWelcomeText()) {
            this.welcomeConfirmationText.setText(getString(R.string.ap_sales_confirmation_welcome_text));
        }
        if (purchaseConfirmation.getFinePrint().d()) {
            this.orderConfirmationFinePrintText.setText(Html.fromHtml((String) purchaseConfirmation.getFinePrint().c()));
            this.orderConfirmationFinePrintText.setMovementMethod(SafeLinkMovementMethod.getInstance());
            this.orderConfirmationFinePrintSeparator.setVisibility(0);
            this.orderConfirmationFinePrintText.setVisibility(0);
        }
        this.confirmationContainerView.setVisibility(0);
        this.pendingOrderView.setVisibility(8);
        if (purchaseConfirmation.getConfirmationPolicy().d()) {
            this.orderConfirmationPolicySeparator.setVisibility(0);
            Iterator it = ((List) purchaseConfirmation.getConfirmationPolicy().c()).iterator();
            while (it.hasNext()) {
                addPolicyToView((ConfirmationPolicy) it.next());
            }
        }
    }

    protected void sendAnalyticsOrderConfirmationState(PurchaseConfirmation purchaseConfirmation, SelectedTicketProducts selectedTicketProducts) {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put(com.disney.wdpro.analytics.f.KEY_PRODUCTS, this.analyticsProductString);
        defaultContext.put("&&currencyCode", ((Price) selectedTicketProducts.getCombinedSubtotal().c()).getCurrency().getCurrencyCode());
        defaultContext.put("booking.partysize", String.valueOf(selectedTicketProducts.getGenericTickets().v().size()));
        defaultContext.put("store", "Consumer");
        p paymentUsed = purchaseConfirmation.getPaymentUsed();
        String strE = paymentUsed.d() ? y.e(((PaymentUsed) paymentUsed.c()).getCardSubType()) : "";
        defaultContext.put("affiliation", String.valueOf(this.affiliationType));
        defaultContext.put("paymentmethod", strE);
        if (purchaseConfirmation.getOrderStatus() == BookingStatus.PENDED) {
            defaultContext.put("orderpending", "1");
            defaultContext.put("m.purchaseid", purchaseConfirmation.getOrderId());
        } else {
            defaultContext.put("m.purchaseid", purchaseConfirmation.getOrderId());
            defaultContext.put("ap.confirmation", formatConfirmationNumbers(purchaseConfirmation));
        }
        defaultContext.put("m.purchase", "1");
        if (selectedTicketProducts.getTotalMonthlyPrice().d() && purchaseConfirmation.isGuestOnMonthlyPlan()) {
            defaultContext.put("s.list1", ((Price) selectedTicketProducts.getTotalMonthlyPrice().c()).getDisplayPrice());
        }
        String residentValidationEntryValue = ((SalesBaseFragment) this).profileManager.getResidentValidationEntryValue();
        if (!y.b(residentValidationEntryValue)) {
            defaultContext.put("resident.validation", residentValidationEntryValue);
        }
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackStateWithSTEM(((SalesBaseFragment) this).analyticsManager.getConfirmationState(), getClass().getSimpleName(), defaultContext);
    }

    protected void setConfirmationDate(CharSequence charSequence) {
        this.orderDate.setText(charSequence);
    }

    protected void trackNextAction() {
        Map defaultContext = ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.getDefaultContext();
        defaultContext.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(getSelectedTicketProducts()));
        ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.trackAction(((SalesBaseFragment) this).analyticsManager.getConfirmationNextAction(), defaultContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void updateConfirmationNumberUi(String str) {
        initializeUiHelper();
        int welcomeConfirmationResource = ApUtils.getWelcomeConfirmationResource(((SalesBaseFragment) this).productCategoryDetails.getProductCategoryType());
        if (welcomeConfirmationResource != -1) {
            this.welcomeConfirmationText.setText(getString(welcomeConfirmationResource));
        }
        String string = getString(R.string.ap_order_confirmation_code_header);
        String string2 = getString(R.string.ap_commerce_email_confirmation_title);
        this.confirmationEmailTextView.setText(string2);
        StringBuilder sb = new StringBuilder(string2);
        sb.append("\n");
        sb.append((CharSequence) string);
        sb.append("\n");
        sb.append(StringUtils.separate(y.e(str), getString(R.string.ticket_sales_non_breaking_space)));
        this.confirmationNumberAccessibilityContainer.setContentDescription(sb);
        updateHeaderBodyUi(BaseConfirmationManagerFragment.TextViewPair.create(this.orderConfirmationCodeHeader, string), BaseConfirmationManagerFragment.TextViewPair.create(this.orderConfirmationCodeText, y.a(str)), (View) null);
        updatePassHoldersList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void updateDeliveryInstructionsUi(CharSequence charSequence, CharSequence charSequence2, String str) {
        if (((SalesBaseFragment) this).purchaseFlowType == PurchaseFlowType.PURCHASE_ANNUAL_PASS_RENEWAL) {
            if (WebStoreId.isWDW(getSelectedTicketProducts().getWebStoreId())) {
                if (charSequence == null) {
                    charSequence = getString(R.string.ap_commerce_renewals_confirmation_delivery_instructions_header);
                }
                if (charSequence2 == null) {
                    String confirmationDeliveryInstructions = this.uiHelper.getConfirmationDeliveryInstructions(WebStoreId.isWDW(getSelectedTicketProducts().getWebStoreId()) ? getString(R.string.ap_commerce_renewals_magic_band) : getString(R.string.ap_commerce_renewals_card));
                    if (!y.b(confirmationDeliveryInstructions)) {
                        charSequence2 = confirmationDeliveryInstructions;
                    }
                }
                if (charSequence2 != null && charSequence2.toString().contains(DELIVERY_DESCRIPTION_CONFIRMATION_NUMBER)) {
                    charSequence2 = charSequence2.toString().replace(DELIVERY_DESCRIPTION_CONFIRMATION_NUMBER, str);
                }
            } else {
                charSequence = getString(R.string.ap_commerce_renewals_confirmation_delivery_instructions_header);
                String confirmationDeliveryInstructions2 = this.uiHelper.getConfirmationDeliveryInstructions(WebStoreId.isWDW(getSelectedTicketProducts().getWebStoreId()) ? getString(R.string.ap_commerce_renewals_magic_band) : getString(R.string.ap_commerce_renewals_card));
                if (!y.b(confirmationDeliveryInstructions2)) {
                    charSequence2 = confirmationDeliveryInstructions2;
                }
            }
        }
        updateHeaderBodyUi(BaseConfirmationManagerFragment.TextViewPair.create(this.ticketInstructionsHeader, charSequence), BaseConfirmationManagerFragment.TextViewPair.create(this.ticketInstructionsText, charSequence2), this.ticketInstructionsSeparator);
    }

    protected void updateNextCallToActionUi(PurchaseConfirmation purchaseConfirmation) {
        if (this.uiHelper.shouldDisplayTicketAndPassesSection(purchaseConfirmation.getOrderStatus())) {
            this.ticketsAndPassesButton.setVisibility(0);
            this.ticketsAndPassesSeparator.setVisibility(0);
            this.ticketsAndPassesHeader.setVisibility(0);
            this.ticketsAndPassesText.setVisibility(0);
            return;
        }
        this.ticketsAndPassesButton.setVisibility(8);
        this.ticketsAndPassesSeparator.setVisibility(8);
        this.ticketsAndPassesHeader.setVisibility(8);
        this.ticketsAndPassesText.setVisibility(8);
    }

    protected void updatePricePaymentSummaryUi(PurchaseConfirmation purchaseConfirmation) {
        getCCInfo().updateCCInfo((PaymentUsed) purchaseConfirmation.getPaymentUsed().h(), purchaseConfirmation.isGuestOnMonthlyPlan() ? purchaseConfirmation.getMonthlyAmount() : purchaseConfirmation.getAmountPaid(), purchaseConfirmation.getOrderStatus(), ((BaseConfirmationManagerFragment) this).appVersionUtils.b((String) ((BaseConfirmationManagerFragment) this).remoteConfiguration.getAsType("minAppVersionForDisneyVisaComplianceArtUpdate", String.class), false));
    }
}
