package com.disney.wdpro.base_sales_ui_lib.activities;

import android.annotation.SuppressLint;
import android.content.Intent;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.base_sales_ui_lib.PurchaseFlowType;
import com.disney.wdpro.base_sales_ui_lib.R;
import com.disney.wdpro.base_sales_ui_lib.SalesLauncher;
import com.disney.wdpro.base_sales_ui_lib.fragments.BasePartyMixFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.Parties;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesAboutFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesDownFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesPartyMixFragment;
import com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesSpannableAboutFragment;
import com.disney.wdpro.base_sales_ui_lib.manager.ResidentOfferManager;
import com.disney.wdpro.base_sales_ui_lib.product.manager.TicketSalesConfigManager;
import com.disney.wdpro.base_sales_ui_lib.ui.models.SpannableAboutElement;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.models.AboutElement;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AddOnOption;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AgeGroup;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductParameters;
import com.disney.wdpro.ticket_sales_base_lib.business.product.TicketProductType;
import com.google.common.collect.n1;
import com.google.common.collect.v0;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public abstract class TicketSalesActivity extends SalesActivity implements TicketSalesActions {

    /* JADX INFO: renamed from: com.disney.wdpro.base_sales_ui_lib.activities.TicketSalesActivity$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup;

        static {
            int[] iArr = new int[AgeGroup.values().length];
            $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup = iArr;
            try {
                iArr[AgeGroup.ADULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.CHILD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.SENIOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[AgeGroup.ALL_AGES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    protected final v0<TicketProductParameters> getDatedTicketWithNoAddOns(Parties parties, TicketProductType ticketProductType, Calendar calendar) {
        v0.a aVar = new v0.a();
        aVar.i(TicketProductParameters.builder().setTicketProductType(ticketProductType).setNumAdultTickets(parties.getNumberOfTickets(AgeGroup.ADULT)).setNumChildTickets(parties.getNumberOfTickets(AgeGroup.CHILD)).setNumSeniorTickets(parties.getNumberOfTickets(AgeGroup.SENIOR)).setDiscountGroupType(this.ticketSalesParams.getDiscountGroupType()).setSelectedDate(calendar).build());
        return aVar.m();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions
    public BasePartyMixFragment getPartyMixFragment(WebStoreId webStoreId, ResidentOfferManager residentOfferManager) {
        return TicketSalesPartyMixFragment.newInstance(webStoreId);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions
    @SuppressLint({"StringFormatMatches"})
    public CharSequence getPartyMixTextByAgeGroup(AgeGroup ageGroup, TicketSalesConfigManager ticketSalesConfigManager) {
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[ageGroup.ordinal()];
        if (i == 1) {
            return getString(R.string.ticket_sales_adult_ticket_age, Integer.valueOf(ticketSalesConfigManager.getLowerBoundForAdultAge()));
        }
        if (i == 2) {
            return getString(R.string.ticket_sales_child_ticket_age, Integer.valueOf(ticketSalesConfigManager.getLowerBoundForChildAge()), Integer.valueOf(ticketSalesConfigManager.getUpperBoundForChildAge()));
        }
        if (i == 3) {
            return getString(R.string.ticket_sales_senior_ticket_age, Integer.valueOf(ticketSalesConfigManager.getLowerBoundForSeniorAge()));
        }
        if (i == 4) {
            return getString(R.string.ticket_sales_all_ages_ticket_age, Integer.valueOf(ticketSalesConfigManager.getLowerBoundForAllAges()));
        }
        throw new UnsupportedOperationException("Unsupported ageGroup.");
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions
    public v0<AgeGroup> getSupportedAgeGroups(boolean z) {
        return z ? v0.B(AgeGroup.ADULT, AgeGroup.CHILD, AgeGroup.ALL_AGES) : v0.A(AgeGroup.ADULT, AgeGroup.CHILD);
    }

    protected final TicketProductParameters getTicketParams(int i, Parties parties, TicketProductType ticketProductType, String str, Set<AddOnOption> set) {
        TicketProductParameters.Builder builder = TicketProductParameters.builder();
        builder.setTicketProductType(ticketProductType);
        builder.setNumberOfDays(i);
        builder.setNumAdultTickets(parties.getNumberOfTickets(AgeGroup.ADULT));
        builder.setNumChildTickets(parties.getNumberOfTickets(AgeGroup.CHILD));
        builder.setNumSeniorTickets(parties.getNumberOfTickets(AgeGroup.SENIOR));
        builder.setNumAllAgesTickets(parties.getNumberOfTickets(AgeGroup.ALL_AGES));
        builder.setDiscountGroupType(this.ticketSalesParams.getDiscountGroupType());
        builder.setTier(str);
        Iterator<AddOnOption> it = set.iterator();
        while (it.hasNext()) {
            builder.addAddOnOption(it.next());
        }
        return builder.build();
    }

    protected abstract SalesLauncher getTicketSalesLauncher();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions
    public String getTicketTextByAgeGroup(AgeGroup ageGroup, TicketSalesConfigManager ticketSalesConfigManager) {
        String string;
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$ticket_sales_base_lib$business$product$AgeGroup[ageGroup.ordinal()];
        if (i == 1) {
            string = getString(R.string.ticket_sales_adult_ticket_age, String.valueOf(ticketSalesConfigManager.getLowerBoundForAdultAge()));
        } else if (i == 2) {
            string = getString(R.string.ticket_sales_child_ticket_age, String.valueOf(ticketSalesConfigManager.getLowerBoundForChildAge()), String.valueOf(ticketSalesConfigManager.getUpperBoundForChildAge()));
        } else if (i == 3) {
            string = getString(R.string.ticket_sales_senior_ticket_age, String.valueOf(ticketSalesConfigManager.getLowerBoundForSeniorAge()));
        } else {
            if (i != 4) {
                throw new UnsupportedOperationException("Unsupported ageGroup.");
            }
            string = getString(R.string.ticket_sales_all_ages_ticket_age, String.valueOf(ticketSalesConfigManager.getLowerBoundForAllAges()));
        }
        return getString(R.string.ticket_sales_ages, string);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions
    public final void resetFlow() {
        cleanupData();
        if (this.purchaseFlowType == PurchaseFlowType.PURCHASE_STANDALONE_FP && this.ticketUpgradeEntitlementManager.hasAllEntitlementsUpgraded()) {
            finish();
        } else {
            ((d) this).navigator.d();
            getNavigationBuilderForFirstFragment(this.beginWithOrderSummary, this.sessionId, this.ticketSalesParams).navigate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void setActivityResult() {
        if (this.purchaseFlowType == PurchaseFlowType.PURCHASE_STANDALONE_FP) {
            ArrayList arrayListJ = n1.j(this.ticketUpgradeEntitlementManager.getAllEntitlements());
            setResult(-1, new Intent().putExtra(SalesLauncher.MAX_PASS_UPGRADED_ENTITLEMENTS, arrayListJ));
            if (getExitNavigation() != null) {
                ((Intent) getExitNavigation().getTarget()).putExtra(SalesLauncher.MAX_PASS_UPGRADED_ENTITLEMENTS, arrayListJ);
            }
        }
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions
    public void showAboutFragment(List<AboutElement> list, String str) {
        showAboutFragment(list, str, false);
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.CommonFragmentActions
    public void showSalesDownScreen(SalesBaseFragment.DownScreenReasons downScreenReasons, PurchaseFlowType purchaseFlowType) {
        navigateOneStepBack();
        ((d) this).navigator.v(TicketSalesDownFragment.newInstance(downScreenReasons, this.ticketSalesParams.getWebStoreId(), this.ticketSalesParams.getProductCategoryDetails())).m().navigate();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions
    public void showSpannableAboutFragment(List<SpannableAboutElement> list, String str, String str2, String str3, WebStoreId webStoreId) {
        TicketSalesSpannableAboutFragment ticketSalesSpannableAboutFragmentNewInstance = TicketSalesSpannableAboutFragment.newInstance(str, str2, str3, webStoreId);
        ticketSalesSpannableAboutFragmentNewInstance.setAboutElementList(list);
        FragmentNavigationEntry.b bVarV = ((d) this).navigator.v(ticketSalesSpannableAboutFragmentNewInstance);
        int i = R.anim.ts_slide_in_right;
        int i2 = R.anim.ts_slide_out_left;
        bVarV.withAnimations(new NavigationEntry.b(i, i2, i, i2)).navigate();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions
    public void showAboutFragment(List<AboutElement> list, String str, boolean z) {
        FragmentNavigationEntry.b bVarV = ((d) this).navigator.v(TicketSalesAboutFragment.newInstance(list, str, z));
        int i = R.anim.ts_slide_in_right;
        int i2 = R.anim.ts_slide_out_left;
        bVarV.withAnimations(new NavigationEntry.b(i, i2, i, i2)).navigate();
    }

    @Override // com.disney.wdpro.base_sales_ui_lib.fragments.TicketSalesActions
    public void showAboutFragment(List<AboutElement> list, String str, String str2, WebStoreId webStoreId) {
        FragmentNavigationEntry.b bVarV = ((d) this).navigator.v(TicketSalesAboutFragment.newInstance(list, str, str2, webStoreId));
        int i = R.anim.ts_slide_in_right;
        int i2 = R.anim.ts_slide_out_left;
        bVarV.withAnimations(new NavigationEntry.b(i, i2, i, i2)).navigate();
    }
}
