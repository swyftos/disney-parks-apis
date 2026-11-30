package com.disney.wdpro.ap_commerce_checkout.fragments.ap_sales;

import android.app.Activity;
import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.ap_commerce_checkout.APCommerceCheckoutManager;
import com.disney.wdpro.ap_commerce_checkout.ApUtils;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.ApUpgradesOrderSummaryFragment;
import com.disney.wdpro.ap_commerce_checkout.fragments.base.BaseResidencyValidationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.manager.ProfileManager;
import com.disney.wdpro.base_sales_ui_lib.views.PassHolderViewItem;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.support.accessibility.d;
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

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class ApSalesOrderSummaryFragment extends BaseResidencyValidationFragment {
    private ApUpgradesOrderSummaryFragment.ApUpgradesOrderSummaryFragmentActions actionListener;
    private final View.OnClickListener showAddDemographicInfoScreen = new View.OnClickListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ap_sales.ApSalesOrderSummaryFragment.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            UserDataContainer userDataContainer = (UserDataContainer) view.getTag();
            ApSalesOrderSummaryFragment.this.actionListener.showDemographicInfoScreen(userDataContainer.getassignedEntitlementId(), ApSalesOrderSummaryFragment.this.getTicketOrderForm().getFormId(), ApSalesOrderSummaryFragment.this.getWebStoreId(), userDataContainer);
        }
    };

    private void addSubtotalIfNeeded(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper, Pricing pricing) {
        if (WebStoreId.isWDW(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId())) {
            priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_wdw_price_label, (Price) pricing.getSubtotal().h());
            priceInfoHelper.addPriceItemIfExist(R.string.ap_commerce_tax_label, (Price) pricing.getTax().h());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View getEditGuestInfoTextView(UserDataContainer userDataContainer) {
        View viewInflate = View.inflate(getContext(), R.layout.ap_commerce_edit_passholder_details, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.editPassholderDetailTextView);
        textView.setTag(userDataContainer);
        textView.setOnClickListener(this.showAddDemographicInfoScreen);
        return viewInflate;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.ap_sales.ApSalesOrderSummaryFragment] */
    public static ApSalesOrderSummaryFragment newInstance(ArrayList<TicketItem> arrayList, SelectedTicketProducts selectedTicketProducts, HashMap<SupportedPaymentType, Class<?>> map, boolean z, String str) {
        ?? apSalesOrderSummaryFragment = new ApSalesOrderSummaryFragment();
        apSalesOrderSummaryFragment.setArguments(((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) ((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) ((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) ((APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder) APBaseOrderSummaryFragment.ApBaseOrderSummaryArgumentBuilder.createNewInstance().withPaymentPlan(z).withAnalyticsProductString(str).withTicketItems(arrayList).withSelectedTicket(selectedTicketProducts)).withViewLocation(Integer.MIN_VALUE)).withSellableOnDate((Calendar) selectedTicketProducts.getSellableOnDate().h())).withSupportedPaymentTypes(map)).build());
        return apSalesOrderSummaryFragment;
    }

    protected void assignTicketToPurchaser(SelectedTicketProducts selectedTicketProducts) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.actionListener = (ApUpgradesOrderSummaryFragment.ApUpgradesOrderSummaryFragmentActions) activity;
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.getClass().getName() + " must implement " + ApUpgradesOrderSummaryFragment.ApUpgradesOrderSummaryFragmentActions.class.getSimpleName());
        }
    }

    @Subscribe
    public void onCreateTicketOrderEvent(CreateTicketOrderEvent createTicketOrderEvent) {
        if (createTicketOrderEvent.isSuccess()) {
            this.passHolderDemographicDataManager.setPassholderItemList(this.apCommerceCheckoutManager.getPassHolderItems(getTicketOrderForm(), this.ticketItems, ((SalesBaseFragment) this).productCategoryDetails.getProductCategoryType()), getTicketOrderForm().getPurchaserSwid(), getWebStoreId(), this.apCommerceCheckoutManager.getTitleToGenderMap(getTicketOrderForm().getFormId()), p.a());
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
        addSubtotalIfNeeded(priceInfoHelper, pricing);
        priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_total_payment_due, pricing.getTotal());
        priceInfoHelper.addPriceSummaryFooter(false, pricing.getTotal());
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void populateMonthlyPaymentView(APBaseOrderSummaryFragment.PriceInfoHelper priceInfoHelper) {
        long formId = getTicketOrderForm().getFormId();
        Pricing pricing = this.apCommerceCheckoutManager.getPricing(Long.valueOf(formId));
        addSubtotalIfNeeded(priceInfoHelper, pricing);
        priceInfoHelper.addPriceItemIfExist(WebStoreId.isWDW(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId()) ? R.string.ap_commerce_total_order_price_label : R.string.ap_commerce_dlr_price_label, pricing.getTotal());
        p<TotalDepositDue> totalDepositDueAmount = this.apCommerceCheckoutManager.getTotalDepositDueAmount(Long.valueOf(formId));
        if (totalDepositDueAmount.d()) {
            priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_due_now_label, ((TotalDepositDue) totalDepositDueAmount.c()).getTotal());
        }
        p<MonthlyPaymentAmount> monthlyPaymentAmount = this.apCommerceCheckoutManager.getMonthlyPaymentAmount(Long.valueOf(formId));
        if (monthlyPaymentAmount.d()) {
            priceInfoHelper.addTotalPriceItemIfExist(R.string.ap_commerce_due_monthly, ((MonthlyPaymentAmount) monthlyPaymentAmount.c()).getPrice());
            priceInfoHelper.addPriceSummaryFooter(true, ((MonthlyPaymentAmount) monthlyPaymentAmount.c()).getPrice());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment, com.disney.wdpro.ap_commerce_checkout.fragments.ap_sales.ApSalesOrderSummaryFragment, com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment, com.disney.wdpro.ap_commerce_checkout.fragments.ap_sales.ApSalesOrderSummaryFragment] */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.disney.wdpro.base_sales_ui_lib.fragments.BaseOrderSummaryFragment] */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void renderPassHolderItems() {
        ?? r3;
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
            Address address = !((UserDataContainer) serializablePair.first).getAddresses().isEmpty() ? (Address) ((UserDataContainer) serializablePair.first).getAddresses().get(0) : null;
            Phone phone = ((UserDataContainer) serializablePair.first).getPhones().isEmpty() ? null : (Phone) ((UserDataContainer) serializablePair.first).getPhones().get(0);
            StringBuilder sb = new StringBuilder();
            sb.append(y.e(ApUtils.buildStringBirthDate(((UserDataContainer) serializablePair.first).getBirthDate())));
            sb.append(getString(address != null ? R.string.two_empty_lines : R.string.empty_string));
            sb.append(y.e(ApUtils.buildStringAddress(address)));
            sb.append(getString(phone != null ? R.string.two_empty_lines : R.string.empty_string));
            sb.append(y.e(ApUtils.buildStringPhone(phone, getContext())));
            sb.append(getString(!y.b(((UserDataContainer) serializablePair.first).getEmail()) ? R.string.two_empty_lines : R.string.empty_string));
            sb.append(y.e(((UserDataContainer) serializablePair.first).getEmail()));
            d dVar = new d(getContext());
            dVar.f(y.e(ApUtils.buildStringBirthDate(((UserDataContainer) serializablePair.first).getBirthDate())));
            dVar.m(y.e(y.e(ApUtils.buildStringAddressContentDescription(address, getString(R.string.ticket_sales_non_breaking_space)))));
            dVar.m(y.e(ApUtils.buildStringPhone(phone, getContext())));
            dVar.m(y.e(((UserDataContainer) serializablePair.first).getEmail()));
            passHolderViewItem.setPassholderDetails(string2, sb, getString(R.string.empty_string));
            passHolderViewItem.setPassholderDetailsContentDescription(string2, dVar.toString(), getString(R.string.empty_string));
            if (WebStoreId.isWDW(((BaseOrderSummaryFragment) this).selectedTicketProducts.getWebStoreId())) {
                passHolderViewItem.setAvatar(((UserDataContainer) serializablePair.first).getAvatar().getImageAvatar(), R.drawable.default_avatar);
            }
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
            }
            this.passholderDetailsViewGroup.addView(passHolderViewItem);
            getTicketOrderForm().assignTicketWithTicketItemLocalId(i, (UserDataContainer) serializablePair.first);
        }
        if (this.passHolderDemographicDataManager.hasDuplicateDemographicBasicInfo()) {
            ?? r4 = this;
            r4.displayErrors(getResources().getString(R.string.error_dialog_title), getResources().getString(R.string.ap_commerce_assign_multi_pass_to_same_user_message), BaseOrderSummaryFragment.FragmentStateOnError.KEEP_OPEN, false, false, getString(R.string.common_ok), (String) null);
            r3 = r4;
        } else {
            r3 = this;
        }
        r3.passholderErrorMessage.setVisibility(r3.passHolderDemographicDataManager.hasDemographicDataForAllGuests() ? 8 : 0);
        r3.setUiStateDelegate();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected boolean setUiStateDelegate() {
        return this.passHolderDemographicDataManager.hasDemographicDataForAllGuests();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void trackNorgieAnalyticsAction() {
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.APBaseOrderSummaryFragment
    protected void verifyProductType() {
        s.e(((BaseOrderSummaryFragment) this).selectedTicketProducts.getProductCategoryType() == ProductCategoryType.ANNUAL_PASS_SALES, "ApSalesOrderSummaryFragment can only be launched with ProductCategoryType: ANNUAL_PASS_SALES.");
    }
}
