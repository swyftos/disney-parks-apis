package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.analytics.managers.LandingAnalyticsManager;
import com.disney.wdpro.apcommerce.analytics.managers.SelectPassAnalyticsManager;
import com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.ChoosePassAdapter;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.EntitlementErrorHelper;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.squareup.otto.Subscribe;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APSalesLandingFragment extends SelectPassLandingBaseFragment implements BaseChangePassAdapter.BaseChangePassAdapterListener, ChoosePassAdapter.ChangeAffiliationListener {
    public static final String TAG = "APSalesLandingFragment";
    private APSalesFragmentNavigationListener apSalesNavigationListener;
    private LandingAnalyticsManager landingAnalyticsManager;
    private Error salesChatErrorInformation;
    private SelectPassAnalyticsManager selectPassAnalyticsManager;

    public interface APSalesFragmentNavigationListener extends ChangePassFragment.ChangePassFragmentNavigationListener {
        void hideHeaderNoAnimation();

        void navigateToAvailCalendar(String str);

        void navigateToSalesChatScreen();

        void onChangeAffiliation(String str);
    }

    public static APSalesLandingFragment newInstance() {
        return new APSalesLandingFragment();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void fetchData() {
        this.adapter.showLoaderScreen(getHeaderTitle(), getHeaderDescription());
        this.selectPassWithFetchDataAccessor.fetchData(null);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void fetchDataErrorHandling(SelectPassWithFetchDataAccessor.SelectPassResponseEvent selectPassResponseEvent) {
        this.adapter.showEmptyScreen(this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.EMPTY_STATE_DESCRIPTION));
        com.disney.wdpro.support.dialog.c.b builderFromException = new EntitlementErrorHelper(this.apCommerceConfiguration.getAPCommerceHelpDeskPhoneNumber(), TAG, getActivity(), this.passesResourceManager).getBuilderFromException(selectPassResponseEvent.getThrowable());
        builderFromException.c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.apcommerce.ui.fragments.APSalesLandingFragment.1
            public void onErrorBannerDismiss(String str) {
            }

            public void onErrorBannerRetry(String str) {
                APSalesLandingFragment.this.fetchData();
            }
        });
        builderFromException.y();
        this.salesChatErrorInformation = new Error(builderFromException.m().toString());
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getAnalyticsPageDetailName() {
        return AnalyticsContextDataConstants.SALES_LANDING_PAGE_DETAIL_NAME;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected String getHeaderDescription() {
        return "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected String getHeaderTitle() {
        return "";
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_ap_commerce_sales;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public String getPageStem() {
        return this.landingAnalyticsManager.getPageStem();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public Error getSalesChatErrorInformation() {
        return this.salesChatErrorInformation;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected int getSectionTitleResId() {
        return this.apCommerceResourceProvider.providePassesPurchaseTitleResId();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void initAnalyticManagers() {
        k kVar = this.analyticsHelper;
        String str = TAG;
        this.selectPassAnalyticsManager = new SelectPassAnalyticsManager(kVar, TrackStates.SALES_LANDING_STEM, str, AnalyticsContextDataConstants.LINK_CATEGORY_AP_SALES, this.apCommerceConfiguration);
        this.landingAnalyticsManager = new LandingAnalyticsManager(this.analyticsHelper, TrackStates.SALES_LANDING_STEM, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void initNavigationListener(Context context) {
        try {
            this.apSalesNavigationListener = (APSalesFragmentNavigationListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement APSalesNavigationListener");
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment, com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            getActivity().hideHeaderNoAnimation();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.ChoosePassAdapter.ChangeAffiliationListener
    public void onAvailCalendarLinkClicked(String str, String str2) {
        this.selectPassAnalyticsManager.trackViewCalendarAction(str, str2);
        this.apSalesNavigationListener.navigateToAvailCalendar(str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onBlockoutCalendarClicked(String str) {
        if (Boolean.TRUE.equals(this.remoteConfiguration.getAsType("enableAdmissionCalendar", Boolean.class)) || this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAPHybridBlockoutCalendar", String.class), false)) {
            this.isReloadNeeded = false;
        }
        this.selectPassAnalyticsManager.trackActionBlockoutCalendar();
        this.apSalesNavigationListener.onBlockoutCalendar(TAG, str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.ChoosePassAdapter.ChangeAffiliationListener
    public void onChangeAffiliationClicked() {
        this.selectPassAnalyticsManager.trackActionChangeAffiliationButton();
        this.apSalesNavigationListener.onChangeAffiliation(TAG);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onComparePassesClicked() {
        this.selectPassAnalyticsManager.trackActionComparePasses();
        this.apSalesNavigationListener.onComparePasses(TAG);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Subscribe
    public void onFetchSalesPassData(SelectPassWithFetchDataAccessor.SelectPassResponseEvent selectPassResponseEvent) {
        ((com.disney.wdpro.commons.f) this).crashHelper.trackTimedActionEnd(APCommerceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, APCommerceConstants.ANALYTICS_PRODUCT_TYPES);
        super.onFetchSelectPassData(selectPassResponseEvent, false);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onLinkClicked(Uri uri) {
        this.apSalesNavigationListener.goToBrowserAP(uri);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onPassItemSelected(AnnualPassItem annualPassItem) {
        if (annualPassItem.isSoldOut()) {
            return;
        }
        this.selectPassAnalyticsManager.trackActionPassSelected(annualPassItem);
        this.selectPassWithFetchDataAccessor.setProductIdForAssociation(annualPassItem.getProductTypeId());
        this.apSalesNavigationListener.onPassSelect(TAG, annualPassItem);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void showSellableDataErrorBanner() {
        this.adapter.showEmptyScreen(this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.EMPTY_STATE_DESCRIPTION));
        if (getActivity() instanceof APCommerceBaseActivity) {
            getActivity().showErrorBannerMessage();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void trackAnalyticsCardFlipped(boolean z) {
        this.selectPassAnalyticsManager.trackActionCardFlipped(!z);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void trackPassesLoadedAnalytics(List<AnnualPassItem> list, String str) {
        this.landingAnalyticsManager.trackStateSelectPass(list, str, this.appVersionUtils.b((String) this.remoteConfiguration.getAsType("minAppVersionForAPSalesMobileSalesChat", String.class), false));
    }
}
