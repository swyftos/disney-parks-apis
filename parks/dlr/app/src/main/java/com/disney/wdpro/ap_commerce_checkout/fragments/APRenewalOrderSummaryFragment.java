package com.disney.wdpro.ap_commerce_checkout.fragments;

import android.view.View;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.ap_commerce_checkout.ApUtils;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.ui.StringLegalCopyConfig;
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
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.TicketOrderForm;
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
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class APRenewalOrderSummaryFragment extends APBaseOrderSummaryFragment {

    public interface APRenewalOrderSummaryActions extends BaseOrderSummaryFragment.BaseOrderSummaryActions {
        void showLegalCopyScreen(StringLegalCopyConfig stringLegalCopyConfig);

        void showMonthlyPaymentAgreement(Fragment fragment, TicketOrderForm ticketOrderForm);

        void showOrderConfirmationScreen(SelectedTicketProducts selectedTicketProducts, Long l, ArrayList<SerializablePair<UserDataContainer, p<String>>> arrayList);
    }

    private String constructPhoneNumber(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(y.e(str));
        if (!y.b(str)) {
            sb.append(" ");
        }
        sb.append(y.e(str2));
        return sb.toString();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.APRenewalOrderSummaryFragment] */
    public static APRenewalOrderSummaryFragment newInstance(ArrayList<TicketItem> arrayList, SelectedTicketProducts selectedTicketProducts, HashMap<SupportedPaymentType, Class<?>> map, boolean z, String str) {
        ?? aPRenewalOrderSummaryFragment = new APRenewalOrderSummaryFragment();
        aPRenewalOrderSummaryFragment.setArguments(((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) ((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) ((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) ((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder.createNewInstance().withPaymentPlan(z).withAnalyticsProductString(str).withTicketItems(arrayList).withSelectedTicket(selectedTicketProducts)).withViewLocation(Integer.MIN_VALUE)).withSellableOnDate((Calendar) selectedTicketProducts.getSellableOnDate().h())).withSupportedPaymentTypes(map)).build());
        return aPRenewalOrderSummaryFragment;
    }

    protected void assignTicketToPurchaser(SelectedTicketProducts selectedTicketProducts) {
        TicketOrderForm ticketOrderForm = getTicketOrderForm();
        s.z(ticketOrderForm.getTicketCount() > 0, "No tickets found in ticket order.");
        if (selectedTicketProducts.getNumberOfAdultTickets() <= 0 || ticketOrderForm.getUserDataContainerForTicketIndex(0) != null) {
            return;
        }
        ticketOrderForm.assignTicket(0, (UserDataContainer) ticketOrderForm.getPurchaser().c());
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
        super/*com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment*/.onFetchUserIdentificationProfileAndPayment(userIdProfileAndPaymentEvent);
    }

    @Subscribe
    public void onPurchaseTicketOrderEvent(PurchaseTicketOrderEvent purchaseTicketOrderEvent) {
        super.onPurchaseTicketOrderEvent(purchaseTicketOrderEvent);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void populateFullPaymentView(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper) {
        Pricing pricing = this.apCommerceCheckoutManager.getPricing(Long.valueOf(getTicketOrderForm().getFormId()));
        priceInfoHelper.addPriceItemIfExist(WebStoreId.isWDW(getWebStoreId()) ? R.string.ap_commerce_wdw_price_label : R.string.ap_commerce_dlr_price_label, (Price) pricing.getSubtotal().c());
        if (pricing.getTax().d() && ((Price) pricing.getTax().c()).getValue().compareTo(BigDecimal.ZERO) != 0) {
            priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_tax_label, (Price) pricing.getTax().c());
        }
        priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_total_payment_due, pricing.getTotal());
        priceInfoHelper.addPriceSummaryFooter(false, pricing.getTotal());
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void populateMonthlyPaymentView(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper) {
        Pricing pricing = this.apCommerceCheckoutManager.getPricing(Long.valueOf(getTicketOrderForm().getFormId()));
        priceInfoHelper.addPriceItemIfExist(WebStoreId.isWDW(getWebStoreId()) ? R.string.ap_commerce_wdw_price_label : R.string.ap_commerce_dlr_price_label, (Price) pricing.getSubtotal().c());
        if (pricing.getTax().d() && ((Price) pricing.getTax().c()).getValue().compareTo(BigDecimal.ZERO) != 0) {
            priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_tax_label, (Price) pricing.getTax().c());
            priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_total_order_price_label, pricing.getTotal());
        }
        p<TotalDepositDue> totalDepositDueAmount = this.apCommerceCheckoutManager.getTotalDepositDueAmount(Long.valueOf(getTicketOrderForm().getFormId()));
        p<MonthlyPaymentAmount> monthlyPaymentAmount = this.apCommerceCheckoutManager.getMonthlyPaymentAmount(Long.valueOf(getTicketOrderForm().getFormId()));
        if (!totalDepositDueAmount.d() || !monthlyPaymentAmount.d()) {
            throw new IllegalStateException(" We are in payment plan but the required data is not present.");
        }
        priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_due_now_label, ((TotalDepositDue) totalDepositDueAmount.c()).getTotal());
        priceInfoHelper.addTotalPriceItemIfExist(WebStoreId.isWDW(getWebStoreId()) ? R.string.ap_commerce_wdw_due_monthly : R.string.ap_commerce_dlr_due_monthly, ((MonthlyPaymentAmount) monthlyPaymentAmount.c()).getPrice());
        priceInfoHelper.addPriceSummaryFooter(true, ((MonthlyPaymentAmount) monthlyPaymentAmount.c()).getPrice());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void renderPassHolderItems() {
        this.passholderDetailsViewGroup.removeAllViews();
        ArrayList<SerializablePair<UserDataContainer, p<String>>> passholderItemList = this.passHolderDemographicDataManager.getPassholderItemList();
        for (int i = 0; i < passholderItemList.size(); i++) {
            SerializablePair<UserDataContainer, p<String>> serializablePair = passholderItemList.get(i);
            View passHolderViewItem = new PassHolderViewItem(getContext());
            passHolderViewItem.showPassHolderDetailsView();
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
            sb.append(getString(phone != null ? R.string.two_empty_lines : R.string.empty_string));
            sb.append(constructPhoneNumber(getCountryDialCode(), ApUtils.buildStringPhone(phone, getContext())));
            sb.append(getString(!y.b(((UserDataContainer) serializablePair.first).getEmail()) ? R.string.two_empty_lines : R.string.empty_string));
            sb.append(y.e(((UserDataContainer) serializablePair.first).getEmail()));
            com.disney.wdpro.support.accessibility.d dVar = new com.disney.wdpro.support.accessibility.d(getContext());
            dVar.f(y.e(ApUtils.buildStringBirthDate(((UserDataContainer) serializablePair.first).getBirthDate())));
            dVar.m(y.e(y.e(ApUtils.buildStringAddressContentDescription(address, getString(R.string.ticket_sales_non_breaking_space)))));
            dVar.m(y.e(ApUtils.buildStringPhone(phone, getContext())));
            dVar.m(y.e(((UserDataContainer) serializablePair.first).getEmail()));
            String string3 = getString(R.string.ap_commerce_passholder_details2, constructPhoneNumber(getString(R.string.us_dial_code), ((SalesBaseFragment) this).ticketSalesUIComponent.getHostContext().getAPRenewalsHelpDeskPhoneNumber()));
            passHolderViewItem.setPassholderDetails(string2, sb, string3);
            passHolderViewItem.setPassholderDetailsContentDescription(string2, dVar.toString(), string3);
            if (WebStoreId.isWDW(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId())) {
                passHolderViewItem.setAvatar(((UserDataContainer) serializablePair.first).getAvatar().getImageAvatar(), R.drawable.default_avatar);
            } else {
                passHolderViewItem.hideAvatar();
            }
            passHolderViewItem.setPassholderNameAppearance(R.style.TWDCFont_Heavy_B1_D);
            passHolderViewItem.setAnnualPassNameAppearance(R.style.TWDCFont_Light_B2_D);
            passHolderViewItem.getPassholderDetails().setOnClickListener(this.detailsClickListener);
            this.passholderDetailsViewGroup.addView(passHolderViewItem);
            getTicketOrderForm().assignTicket(i, (UserDataContainer) serializablePair.first);
        }
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected boolean setUiStateDelegate() {
        return true;
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void trackNorgieAnalyticsAction() {
        Map<String, String> mapR = ((f) this).analyticsHelper.r();
        mapR.put("link.category", TicketSalesAnalyticsUtil.getAnalyticsLinkCategory(((BaseOrderSummaryFragment) this).selectedTicketProducts));
        ((f) this).analyticsHelper.b("ViewGuestDetails", mapR);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void verifyProductType() {
        s.e(((BaseOrderSummaryFragment) this).selectedTicketProducts.getProductCategoryType() == ProductCategoryType.ANNUAL_PASS_RENEWALS, APRenewalOrderSummaryFragment.class.getSimpleName() + " can only be launched with ProductCategoryType: ANNUAL_PASS_RENEWALS.");
    }
}
