package com.disney.wdpro.general_ticket_sales_ui.activities;

import android.view.View;
import android.widget.TextView;
import com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity;
import com.disney.wdpro.base_sales_ui_lib.fragments.BaseConfirmationFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.Parties;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.general_ticket_sales_ui.R;
import com.disney.wdpro.general_ticket_sales_ui.fragment.GeneralTicketSalesOrderSummaryFragment;
import com.disney.wdpro.general_ticket_sales_ui.fragment.TicketSalesOrderConfirmationFragment;
import com.disney.wdpro.general_ticket_sales_ui.fragment.WDWTicketSalesOrderConfirmationFragment;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.AboutElement;
import com.disney.wdpro.ticket_sales_base_lib.business.host_app.GuestGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AddOnOption;
import com.disney.wdpro.ticket_sales_base_lib.business.product.ProductCategoryType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.SelectedTicketProducts;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductType;
import com.google.common.collect.n1;
import com.google.common.collect.t2;
import com.google.common.collect.v0;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
public class WDWTicketSalesActivity extends GeneralTicketSalesActivity {
    /* JADX WARN: Multi-variable type inference failed */
    public List<AboutElement> getAboutTierTicketsContent(String str) {
        return n1.l(new AboutElement[]{new AboutElement((String) null, getString(R.string.wdw_ticket_sales_about_header)), new AboutElement(getString(R.string.ticket_sales_for_peak_title), getString(R.string.wdw_ticket_sales_for_peak_content)), new AboutElement(getString(R.string.ticket_sales_for_regular_title), getString(R.string.wdw_ticket_sales_for_regular_content)), new AboutElement(getString(R.string.ticket_sales_for_value_title), getString(R.string.wdw_ticket_sales_for_value_content)), new AboutElement((String) null, getString(R.string.wdw_ticket_sales_about_sub_footer, str)), new AboutElement(getString(R.string.ticket_sales_about_multi_day_title), getString(R.string.wdw_ticket_sales_about_multi_day_content))});
    }

    public int getDaySelectorPricePerDayContentDescriptionStringId() {
        return R.string.ticket_sales_cd_per_day;
    }

    public int getDaySelectorPricePerDayStringId() {
        return R.string.wdw_ticket_sales_per_day;
    }

    public int getDaySelectorPricePerDayStringIdForChild() {
        return R.string.wdw_ticket_sales_per_day_child;
    }

    protected GuestGroup getGuestGroup() {
        return GuestGroup.WDW;
    }

    public int getLegendPricePerDayStringId() {
        return R.string.wdw_ticket_sales_price_per_ticket_note;
    }

    public int getOneDayVaryNoteStringId() {
        return R.string.wdw_ticket_sales_one_day_note;
    }

    public BaseConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l) {
        return WDWTicketSalesOrderConfirmationFragment.newInstance(selectedTicketProducts, l);
    }

    protected Set<TicketProductType.ProductId> getProductIds(ProductCategoryType productCategoryType) {
        HashSet hashSetG = t2.g();
        if (productCategoryType == ProductCategoryType.THEME_PARK_GENERAL_ADMISSIONS) {
            hashSetG.add(TicketProductType.ProductId.WDW_MAGIC_KINGDOM_SINGLE_DAY);
            hashSetG.add(TicketProductType.ProductId.WDW_MAGIC_KINGDOM_SINGLE_DAY_VALUE);
            hashSetG.add(TicketProductType.ProductId.WDW_MAGIC_KINGDOM_SINGLE_DAY_REGULAR);
            hashSetG.add(TicketProductType.ProductId.WDW_MAGIC_KINGDOM_SINGLE_DAY_PEAK);
            hashSetG.add(TicketProductType.ProductId.WDW_NON_MAGIC_KINGDOM_SINGLE_DAY);
            hashSetG.add(TicketProductType.ProductId.WDW_NON_MAGIC_KINGDOM_SINGLE_DAY_VALUE);
            hashSetG.add(TicketProductType.ProductId.WDW_NON_MAGIC_KINGDOM_SINGLE_DAY_REGULAR);
            hashSetG.add(TicketProductType.ProductId.WDW_NON_MAGIC_KINGDOM_SINGLE_DAY_PEAK);
            hashSetG.add(TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY);
            hashSetG.add(TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY_VALUE);
            hashSetG.add(TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY_REGULAR);
            hashSetG.add(TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY_PEAK);
        }
        return hashSetG;
    }

    public TicketProductParameters getTicketProductParameterForPricePerDay(int i, String str, String str2) {
        return TicketProductParameters.builder().setTicketProductType(i == 1 ? new TicketProductType(TicketProductType.ProductId.WDW_NON_MAGIC_KINGDOM_SINGLE_DAY_VALUE.getId()) : new TicketProductType(TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY.getId())).setNumberOfDays(i).setTier(str).setDiscountGroupType(((SalesActivity) this).ticketSalesParams.getDiscountGroupType()).build();
    }

    public v0<TicketProductParameters> getTicketProducts(int i, Parties parties, String str, ResidentOfferManager residentOfferManager, Set<String> set) {
        int i2 = 0;
        TicketProductType.ProductId[] productIdArr = i == 1 ? new TicketProductType.ProductId[]{TicketProductType.ProductId.WDW_MAGIC_KINGDOM_SINGLE_DAY, TicketProductType.ProductId.WDW_MAGIC_KINGDOM_SINGLE_DAY_VALUE, TicketProductType.ProductId.WDW_MAGIC_KINGDOM_SINGLE_DAY_REGULAR, TicketProductType.ProductId.WDW_MAGIC_KINGDOM_SINGLE_DAY_PEAK, TicketProductType.ProductId.WDW_NON_MAGIC_KINGDOM_SINGLE_DAY, TicketProductType.ProductId.WDW_NON_MAGIC_KINGDOM_SINGLE_DAY_VALUE, TicketProductType.ProductId.WDW_NON_MAGIC_KINGDOM_SINGLE_DAY_REGULAR, TicketProductType.ProductId.WDW_NON_MAGIC_KINGDOM_SINGLE_DAY_PEAK} : new TicketProductType.ProductId[]{TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY, TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY_VALUE, TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY_REGULAR, TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY_PEAK};
        v0.a aVarM = v0.m();
        for (TicketProductType.ProductId productId : productIdArr) {
            aVarM.i(getTicketParams(i, parties, new TicketProductType(productId.getId()), str, new HashSet()));
        }
        TicketProductType.ProductId[] productIdArr2 = {TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY, TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY_VALUE, TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY_REGULAR, TicketProductType.ProductId.WDW_ALL_THEME_PARKS_MULTI_DAY_PEAK};
        HashSet hashSet = new HashSet();
        hashSet.add(AddOnOption.PARK_HOPPER);
        HashSet hashSet2 = new HashSet();
        hashSet2.add(AddOnOption.PARK_HOPPER_PLUS);
        while (i2 < 4) {
            TicketProductType.ProductId productId2 = productIdArr2[i2];
            HashSet hashSet3 = hashSet;
            aVarM.i(getTicketParams(i, parties, new TicketProductType(productId2.getId()), str, hashSet));
            HashSet hashSet4 = hashSet2;
            aVarM.i(getTicketParams(i, parties, new TicketProductType(productId2.getId()), str, hashSet4));
            i2++;
            hashSet2 = hashSet4;
            hashSet = hashSet3;
        }
        return aVarM.m();
    }

    protected final boolean isInOrderSummaryScreen() {
        return getSupportFragmentManager().o0(GeneralTicketSalesOrderSummaryFragment.class.getSimpleName()) != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setTitle(CharSequence charSequence, View view) {
        TextView textView = (TextView) view.findViewById(R.id.txt_screen_name);
        if (getActionBar() == null) {
            super/*com.disney.wdpro.base_sales_ui_lib.activities.SalesActivity*/.setTitle(charSequence, view);
            return;
        }
        setTitle(charSequence);
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    protected boolean shouldBackPressResultInResetFlow() {
        return getSupportFragmentManager().o0(WDWTicketSalesOrderConfirmationFragment.class.getSimpleName()) != null;
    }

    public void showFastPassAvailabilityList() {
    }

    @Override // com.disney.wdpro.general_ticket_sales_ui.activities.GeneralTicketSalesActivity
    public TicketSalesOrderConfirmationFragment getOrderConfirmationFragment(SelectedTicketProducts selectedTicketProducts, Long l, boolean z, String str) {
        throw new UnsupportedOperationException("Functionality not supported.");
    }
}
