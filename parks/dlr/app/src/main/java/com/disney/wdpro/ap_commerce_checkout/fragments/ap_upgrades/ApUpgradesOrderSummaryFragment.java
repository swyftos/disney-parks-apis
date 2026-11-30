package com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager;
import com.disney.wdpro.ap_commerce_checkout.ApUtils;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.APRenewalOrderSummaryFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.base.BaseResidencyValidationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager;
import com.disney.wdpro.base_sales_ui_lib.utils.TicketSalesAnalyticsUtil;
import com.disney.wdpro.base_sales_ui_lib.views.PassHolderViewItem;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.ticket_sales_base_lib.FetchFPTicketEvent;
import com.disney.wdpro.ticket_sales_base_lib.business.Price;
import com.disney.wdpro.ticket_sales_base_lib.business.Pricing;
import com.disney.wdpro.ticket_sales_base_lib.business.TotalDepositDue;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.SupportedPaymentType;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.TicketItem;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.tiers.MonthlyPaymentAmount;
import com.disney.wdpro.ticket_sales_base_lib.utils.SerializablePair;
import com.disney.wdpro.ticket_sales_managers.CreateTicketOrderEvent;
import com.disney.wdpro.ticket_sales_managers.PurchaseTicketOrderEvent;
import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import com.squareup.otto.Subscribe;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class ApUpgradesOrderSummaryFragment extends BaseResidencyValidationFragment {
    private static final int ADULT_AGE = 18;
    private static final String LOG_TAG = "ApUpgradesOrderSummaryFragment";
    private ApUpgradesOrderSummaryFragmentActions actionListener;
    private View priceOpacityLayer;
    private final View.OnClickListener showAddDemographicInfoScreen = new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.ApUpgradesOrderSummaryFragment.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDataContainer userDataContainer = (UserDataContainer) view.getTag();
            ApUpgradesOrderSummaryFragment.this.actionListener.showDemographicInfoScreen(userDataContainer.getassignedEntitlementId(), ApUpgradesOrderSummaryFragment.this.getTicketOrderForm().getFormId(), ApUpgradesOrderSummaryFragment.this.getWebStoreId(), userDataContainer);
            ApUpgradesOrderSummaryFragment.this.trackViewPassholderDetailsAnalytics(userDataContainer.getUserDataFromContainer().isUserDemographicDataAvailable() ? "EditPassholderDetails" : "AddGuestInfo");
        }
    };

    public interface ApUpgradesOrderSummaryFragmentActions extends APRenewalOrderSummaryFragment.APRenewalOrderSummaryActions {
        void showDemographicInfoScreen(String str, long j, WebStoreId webStoreId, UserDataContainer userDataContainer);
    }

    private TicketItem getActualTicketItem(UserDataContainer userDataContainer) {
        for (TicketItem ticketItem : this.ticketItems) {
            if (ticketItem.getEntitlementId().equals(userDataContainer.getassignedEntitlementId())) {
                return ticketItem;
            }
        }
        throw new IllegalStateException("Age Group for the actual entitlement is missed.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View getEditGuestInfoTextView(UserDataContainer userDataContainer) {
        View viewInflate = View.inflate(getContext(), R.layout.ap_commerce_edit_passholder_details, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.editPassholderDetailTextView);
        textView.setTag(userDataContainer);
        textView.setOnClickListener(this.showAddDemographicInfoScreen);
        return viewInflate;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.ApUpgradesOrderSummaryFragment] */
    public static ApUpgradesOrderSummaryFragment newInstance(ArrayList<TicketItem> arrayList, SelectedTicketProducts selectedTicketProducts, HashMap<SupportedPaymentType, Class<?>> map, boolean z, String str) {
        ?? apUpgradesOrderSummaryFragment = new ApUpgradesOrderSummaryFragment();
        apUpgradesOrderSummaryFragment.setArguments(((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) ((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) ((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) ((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder.createNewInstance().withPaymentPlan(z).withAnalyticsProductString(str).withTicketItems(arrayList).withSelectedTicket(selectedTicketProducts)).withViewLocation(Integer.MIN_VALUE)).withSellableOnDate((Calendar) selectedTicketProducts.getSellableOnDate().h())).withSupportedPaymentTypes(map)).build());
        return apUpgradesOrderSummaryFragment;
    }

    private void populateFullDLR(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper, Pricing pricing) {
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_dlr_price_label, (Price) pricing.getBaseTotalValue().c());
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_ticket_value_label, (Price) pricing.getTotalTicketValue().c());
        priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_total_payment_due, pricing.getTotal());
        priceInfoHelper.addPriceSummaryFooter(false, pricing.getTotal());
    }

    private void populateFullWDW(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper, Pricing pricing) {
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_price_label, (Price) pricing.getBaseTotalValue().c());
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_ticket_value_label, (Price) pricing.getTotalTicketValue().c());
        priceInfoHelper.addPriceItemIfExist(R.string.base_sales_subtotal_text, (Price) pricing.getSubtotal().c());
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_tax_label, (Price) pricing.getTax().c());
        priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_total_payment_due, pricing.getTotal());
        priceInfoHelper.addPriceSummaryFooter(false, pricing.getTotal());
    }

    private void populateMonthlyDLR(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper, Pricing pricing) {
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_dlr_price_label, (Price) pricing.getBaseTotalValue().c());
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_ticket_value_label, (Price) pricing.getTotalTicketValue().c());
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_total_payment_due, pricing.getTotal());
        priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_due_now_label, ((TotalDepositDue) this.apCommerceCheckoutManager.getTotalDepositDueAmount(Long.valueOf(getTicketOrderForm().getFormId())).c()).getTotal());
        Price price = ((MonthlyPaymentAmount) this.apCommerceCheckoutManager.getMonthlyPaymentAmount(Long.valueOf(getTicketOrderForm().getFormId())).c()).getPrice();
        priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_due_monthly, price);
        priceInfoHelper.addPriceSummaryFooter(true, price);
    }

    private void populateMonthlyWDW(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper, Pricing pricing) {
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_price_label, (Price) pricing.getBaseTotalValue().c());
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_ticket_value_label, (Price) pricing.getTotalTicketValue().c());
        priceInfoHelper.addPriceItemIfExist(R.string.base_sales_subtotal_text, (Price) pricing.getSubtotal().c());
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_tax_label, (Price) pricing.getTax().c());
        priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_total_order_price_label, pricing.getTotal());
        priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_due_now_label, ((TotalDepositDue) this.apCommerceCheckoutManager.getTotalDepositDueAmount(Long.valueOf(getTicketOrderForm().getFormId())).c()).getTotal());
        Price price = ((MonthlyPaymentAmount) this.apCommerceCheckoutManager.getMonthlyPaymentAmount(Long.valueOf(getTicketOrderForm().getFormId())).c()).getPrice();
        priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_due_monthly, price);
        priceInfoHelper.addPriceSummaryFooter(true, price);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackViewPassholderDetailsAnalytics(String str) {
        Map<String, String> mapR = ((f) this).analyticsHelper.r();
        mapR.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(((BaseOrderSummaryFragment) this).selectedTicketProducts));
        ((f) this).analyticsHelper.b(str, mapR);
    }

    protected void assignTicketToPurchaser(SelectedTicketProducts selectedTicketProducts) {
    }

    public int getAge(Calendar calendar) {
        Calendar calendar2 = Calendar.getInstance();
        int i = calendar2.get(1) - calendar.get(1);
        return calendar2.get(6) < calendar.get(6) ? i - 1 : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.actionListener = (ApUpgradesOrderSummaryFragmentActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.getClass().getName() + " must implement " + ApUpgradesOrderSummaryFragmentActions.class.getSimpleName());
        }
    }

    @Subscribe
    public void onCreateTicketOrderEvent(CreateTicketOrderEvent createTicketOrderEvent) {
        if (createTicketOrderEvent.isSuccess()) {
            this.passHolderDemographicDataManager.setPassholderItemList(this.apCommerceCheckoutManager.getPassHolderItems(getTicketOrderForm(), this.ticketItems, ((SalesBaseFragment) this).productCategoryDetails.getProductCategoryType()), getTicketOrderForm().getPurchaserSwid(), getWebStoreId(), this.apCommerceCheckoutManager.getTitleToGenderMap(getTicketOrderForm().getFormId()), p.e(this.ticketItemEntitlementIdToNameMap));
        }
        super.onCreateTicketOrderEvent(createTicketOrderEvent);
    }

    @Subscribe
    public void onFetchFPTicketAndOrderForm(FetchFPTicketEvent fetchFPTicketEvent) {
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onFetchFPTicketAndOrderForm(fetchFPTicketEvent);
    }

    @Subscribe
    public void onFetchUserIdentificationProfileAndPayment(ProfileManager.UserIdProfileAndPaymentEvent userIdProfileAndPaymentEvent) {
        if (userIdProfileAndPaymentEvent.isSuccess()) {
            this.passHolderDemographicDataManager.setProfile(userIdProfileAndPaymentEvent.getProfile());
        }
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onFetchUserIdentificationProfileAndPayment(userIdProfileAndPaymentEvent);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.base.BaseResidencyValidationFragment
    @Subscribe
    public void onNeedValidateResidenceResponse(APCommerceCheckoutManager.ResidencyVerificationEvent residencyVerificationEvent) {
        super.onNeedValidateResidenceResponse(residencyVerificationEvent);
    }

    @Subscribe
    public void onPurchaseTicketOrderEvent(PurchaseTicketOrderEvent purchaseTicketOrderEvent) {
        super.onPurchaseTicketOrderEvent(purchaseTicketOrderEvent);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void populateFullPaymentView(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper) {
        Pricing pricing = this.apCommerceCheckoutManager.getPricing(Long.valueOf(getTicketOrderForm().getFormId()));
        if (WebStoreId.isWDW(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId())) {
            populateFullWDW(priceInfoHelper, pricing);
        } else {
            populateFullDLR(priceInfoHelper, pricing);
        }
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void populateMonthlyPaymentView(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper) {
        Pricing pricing = this.apCommerceCheckoutManager.getPricing(Long.valueOf(getTicketOrderForm().getFormId()));
        if (WebStoreId.isWDW(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId())) {
            populateMonthlyWDW(priceInfoHelper, pricing);
        } else {
            populateMonthlyDLR(priceInfoHelper, pricing);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment, com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.ApUpgradesOrderSummaryFragment, com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment, com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.ApUpgradesOrderSummaryFragment] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment] */
    /* JADX WARN: Type inference failed for: r2v6 */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void renderPassHolderItems() {
        ?? r2;
        this.passholderDetailsViewGroup.removeAllViews();
        ArrayList<SerializablePair<UserDataContainer, p<String>>> passholderItemList = this.passHolderDemographicDataManager.getPassholderItemList();
        for (int i = 0; i < passholderItemList.size(); i++) {
            SerializablePair<UserDataContainer, p<String>> serializablePair = passholderItemList.get(i);
            View passHolderViewItem = new PassHolderViewItem(getContext());
            String string = getString(R.string.ap_commerce_passholder_name, ApUtils.buildStringName(((UserDataContainer) serializablePair.first).getPersonName()), o.a(getTicketOrderForm().getPurchaserSwid(), ((UserDataContainer) serializablePair.first).getSwid()) ? getString(R.string.ap_commerce_suffix_me) : "");
            CharSequence charSequence = (CharSequence) ((p) serializablePair.second).g(getString(R.string.empty_string));
            passHolderViewItem.setPassholderName(string);
            passHolderViewItem.setAnnualPassName(charSequence);
            passHolderViewItem.setGuestInformationContentDescription(string, charSequence);
            String string2 = getString(R.string.ap_commerce_passholder_norgie_title);
            Address address = (Address) ((UserDataContainer) serializablePair.first).getAddresses().get(0);
            Phone phone = (Phone) ((UserDataContainer) serializablePair.first).getPhones().get(0);
            StringBuilder sb = new StringBuilder();
            sb.append(y.e(ApUtils.buildStringBirthDate(((UserDataContainer) serializablePair.first).getBirthDate())));
            sb.append(getString(address != null ? R.string.two_empty_lines : R.string.empty_string));
            sb.append(y.e(ApUtils.buildStringAddress(address)));
            if (((UserDataContainer) serializablePair.first).getBirthDate().d() && getAge((Calendar) ((UserDataContainer) serializablePair.first).getBirthDate().c()) >= 18) {
                sb.append(getString(phone != null ? R.string.two_empty_lines : R.string.empty_string));
                sb.append(y.e(ApUtils.buildStringPhone(phone, getContext())));
                sb.append(getString(!y.b(((UserDataContainer) serializablePair.first).getEmail()) ? R.string.two_empty_lines : R.string.empty_string));
                sb.append(y.e(((UserDataContainer) serializablePair.first).getEmail()));
            }
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
            dVar.f(y.e(ApUtils.buildStringBirthDate(((UserDataContainer) serializablePair.first).getBirthDate())));
            dVar.m(y.e(y.e(ApUtils.buildStringAddressContentDescription(address, getString(R.string.ticket_sales_non_breaking_space)))));
            dVar.m(y.e(ApUtils.buildStringPhone(phone, getContext())));
            dVar.m(y.e(((UserDataContainer) serializablePair.first).getEmail()));
            String string3 = WebStoreId.isWDW(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId()) ? getString(R.string.ap_commerce_passholder_details2_wdw) : getString(R.string.ap_commerce_passholder_details2, ((SalesBaseFragment) this).ticketSalesUIComponent.getHostContext().getAPRenewalsHelpDeskPhoneNumber());
            passHolderViewItem.setPassholderDetails(string2, sb, string3);
            passHolderViewItem.setPassholderDetailsContentDescription(string2, dVar.toString(), string3);
            passHolderViewItem.setAvatar(((UserDataContainer) serializablePair.first).getAvatar().getImageAvatar(), R.drawable.default_avatar);
            passHolderViewItem.setPassholderNameAppearance(R.style.TWDCFont_Heavy_B1_D);
            passHolderViewItem.setAnnualPassNameAppearance(R.style.TWDCFont_Light_B2_D);
            passHolderViewItem.getPassholderDetails().setOnClickListener(this.detailsClickListener);
            passHolderViewItem.getAddGuestInfoButton().setTag(serializablePair.first);
            passHolderViewItem.getAddGuestInfoButton().setOnClickListener(this.showAddDemographicInfoScreen);
            if (((UserDataContainer) serializablePair.first).getUserDataFromContainer().isUserDemographicDataAvailable()) {
                passHolderViewItem.getPassholderDetails().attachCustomView(getEditGuestInfoTextView((UserDataContainer) serializablePair.first));
                passHolderViewItem.showPassHolderDetailsView();
            } else {
                passHolderViewItem.showAddPassHolderView();
                passHolderViewItem.getAddGuestInfoButton().setText(R.string.ap_commerce_add_passholder_info_button);
                passHolderViewItem.getAddGuestInfoButton().setContentDescription(getString(R.string.ap_commerce_add_passholder_info_button));
            }
            this.passholderDetailsViewGroup.addView(passHolderViewItem);
            getTicketOrderForm().assignTicket(i, (UserDataContainer) serializablePair.first);
        }
        if (this.passHolderDemographicDataManager.hasDuplicateDemographicBasicInfo()) {
            ?? r3 = this;
            r3.displayErrors(getResources().getString(R.string.error_dialog_title), getResources().getString(R.string.ap_commerce_assign_multi_pass_to_same_user_message), BaseOrderSummaryFragment.FragmentStateOnError.KEEP_OPEN, false, false, getString(R.string.common_ok), (String) null);
            r2 = r3;
        } else {
            r2 = this;
        }
        r2.setUiStateDelegate();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected boolean setUiStateDelegate() {
        return this.passHolderDemographicDataManager.hasDemographicDataForAllGuests();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void trackNorgieAnalyticsAction() {
        Map<String, String> mapR = ((f) this).analyticsHelper.r();
        mapR.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(((BaseOrderSummaryFragment) this).selectedTicketProducts));
        ((f) this).analyticsHelper.b("ViewPassholderDetails", mapR);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void verifyProductType() {
        s.e(((BaseOrderSummaryFragment) this).selectedTicketProducts.getProductCategoryType() == ProductCategoryType.ANNUAL_PASS_UPGRADE, "ApUpgradesOrderSummaryFragmentActions can only be launched with ProductCategoryType: ANNUAL_PASS_UPGRADE ");
    }
}
