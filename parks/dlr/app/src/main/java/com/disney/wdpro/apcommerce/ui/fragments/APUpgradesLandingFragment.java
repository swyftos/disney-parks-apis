package com.disney.wdpro.apcommerce.ui.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackStates;
import com.disney.wdpro.apcommerce.analytics.managers.LandingAnalyticsManager;
import com.disney.wdpro.apcommerce.analytics.managers.SelectPassAnalyticsManager;
import com.disney.wdpro.apcommerce.exceptions.UpgradableEntitlementMissingException;
import com.disney.wdpro.apcommerce.ui.activities.base.APCommerceBaseActivity;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter;
import com.disney.wdpro.apcommerce.ui.adapters.changepass.ChoosePassAdapter;
import com.disney.wdpro.apcommerce.ui.managers.accessors.ApUpgradesLandingFragmentDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.FetchDataAccessor;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPassWithFetchDataAccessor;
import com.disney.wdpro.apcommerce.ui.model.AnnualPassItem;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.apcommerce.util.EntitlementErrorHelper;
import com.disney.wdpro.apcommerce.util.string.provider.StringUtils;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.google.common.base.s;
import com.google.common.base.y;
import com.squareup.otto.Subscribe;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public class APUpgradesLandingFragment extends SelectPassLandingBaseFragment implements BaseChangePassAdapter.BaseChangePassAdapterListener, ChoosePassAdapter.ChangeAffiliationListener {
    public static final String KEY_VISUAL_ID = "entitlementId";
    public static final String TAG = "APUpgradesLandingFragment";
    private APUpgradesLandingFragmentNavigationListener apUpgradesLandingFragmentNavigationListener;
    private ApUpgradesLandingFragmentDataAccessor dataAccessor;
    private LandingAnalyticsManager landingAnalyticsManager;
    private SelectPassAnalyticsManager selectPassAnalyticsManager;
    private String visualIdToLoadDataFor;

    /* JADX INFO: renamed from: com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark;

        static {
            int[] iArr = new int[DisneyThemePark.values().length];
            $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark = iArr;
            try {
                iArr[DisneyThemePark.DLR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[DisneyThemePark.WDW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface APUpgradesLandingFragmentNavigationListener extends ChangePassFragment.ChangePassFragmentNavigationListener {
        void navigateToAvailCalendar(String str);

        void onChangeAffiliation(String str);

        void onEntitlementNoLongerUpgradable();

        void onEntitlementToUpgradeMissing();
    }

    public static APUpgradesLandingFragment newInstance(String str) {
        s.e(!y.b(str), "visualIdToLoadUpgradeDataFor cannot be passed null");
        APUpgradesLandingFragment aPUpgradesLandingFragment = new APUpgradesLandingFragment();
        Bundle bundle = new Bundle();
        bundle.putString(KEY_VISUAL_ID, str);
        aPUpgradesLandingFragment.setArguments(bundle);
        return aPUpgradesLandingFragment;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    public void fetchData() {
        this.adapter.showLoaderScreen(getHeaderTitle(), getHeaderDescription());
        this.dataAccessor.setVisualIdForAssociation(this.visualIdToLoadDataFor);
        this.dataAccessor.fetchData(FetchDataAccessor.FetchConfig.INCLUDE_UPGRADE_INFO);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void fetchDataErrorHandling(SelectPassWithFetchDataAccessor.SelectPassResponseEvent selectPassResponseEvent) {
        if (selectPassResponseEvent.getThrowable() instanceof IllegalArgumentException) {
            this.adapter.showEmptyScreen(this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.EMPTY_STATE_DESCRIPTION));
            this.apUpgradesLandingFragmentNavigationListener.onEntitlementToUpgradeMissing();
        } else if (selectPassResponseEvent.getThrowable() instanceof UpgradableEntitlementMissingException) {
            this.adapter.showEmptyScreen(this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.EMPTY_STATE_DESCRIPTION));
            this.apUpgradesLandingFragmentNavigationListener.onEntitlementNoLongerUpgradable();
        } else {
            this.adapter.showEmptyScreen(this.passesResourceManager.getRenewalsLanding(PassesResourceConstants.RenewalsLandingConstants.EMPTY_STATE_DESCRIPTION));
            com.disney.wdpro.support.dialog.c.b builderFromException = new EntitlementErrorHelper(this.apCommerceConfiguration.getAPCommerceHelpDeskPhoneNumber(), TAG, getActivity(), this.passesResourceManager).getBuilderFromException(selectPassResponseEvent.getThrowable());
            builderFromException.c(new ErrorBannerFragment.d() { // from class: com.disney.wdpro.apcommerce.ui.fragments.APUpgradesLandingFragment.1
                public void onErrorBannerDismiss(String str) {
                }

                public void onErrorBannerRetry(String str) {
                    APUpgradesLandingFragment.this.fetchData();
                }
            });
            builderFromException.y();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected String getHeaderDescription() {
        return Html.fromHtml(StringUtils.addBaseUrlToLinksRegex(this.passesResourceManager.getUpgradesLanding("description"), this.commonsEnvironment.getWebBaseUrl()), 63).toString();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected String getHeaderTitle() {
        return Html.fromHtml(StringUtils.addBaseUrlToLinksRegex(this.passesResourceManager.getUpgradesLanding("title"), this.commonsEnvironment.getWebBaseUrl()), 63).toString();
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected int getLayoutId() {
        return R.layout.fragment_ap_upgrades_change_pass;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected int getSectionTitleResId() {
        return AnonymousClass2.$SwitchMap$com$disney$wdpro$ticketsandpasses$service$DisneyThemePark[this.apCommerceConfiguration.getThemePark().ordinal()] != 1 ? R.string.ap_upgrades_wdw_landing_header : R.string.ap_upgrades_dlr_landing_header;
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void initAnalyticManagers() {
        k kVar = this.analyticsHelper;
        String str = TAG;
        this.selectPassAnalyticsManager = new SelectPassAnalyticsManager(kVar, TrackStates.UPGRADES_LANDING_STEM, str, AnalyticsContextDataConstants.LINK_CATEGORY_AP_UPGRADE, this.apCommerceConfiguration);
        this.landingAnalyticsManager = new LandingAnalyticsManager(this.analyticsHelper, TrackStates.UPGRADES_LANDING_STEM, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void initNavigationListener(Context context) {
        try {
            this.apUpgradesLandingFragmentNavigationListener = (APUpgradesLandingFragmentNavigationListener) context;
        } catch (ClassCastException unused) {
            throw new ClassCastException(context.toString() + " must implement APUpgradesLandingFragmentNavigationListener");
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment, com.disney.wdpro.apcommerce.ui.fragments.APCommerceBaseFragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        if (getActivity() != null) {
            getActivity().hideHeaderNoAnimation();
        }
        try {
            this.dataAccessor = (ApUpgradesLandingFragmentDataAccessor) this.apCommerceDataManagerProvider.provideAPCommerceDataManager();
        } catch (ClassCastException e) {
            e.getMessage();
            throw new UnsupportedOperationException("A Fragment tried to cast a DataManager to the wrong accessor", e.getCause());
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.ChoosePassAdapter.ChangeAffiliationListener
    public void onAvailCalendarLinkClicked(String str, String str2) {
        this.selectPassAnalyticsManager.trackViewCalendarAction(str, str2);
        this.apUpgradesLandingFragmentNavigationListener.navigateToAvailCalendar(str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onBlockoutCalendarClicked(String str) {
        this.apUpgradesLandingFragmentNavigationListener.onBlockoutCalendar(TAG, str);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment, com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onCardFlipped(boolean z, AnnualPassItem annualPassItem) {
        annualPassItem.setFlipped(!z);
        this.selectPassAnalyticsManager.trackActionCardFlipped(!z);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.ChoosePassAdapter.ChangeAffiliationListener
    public void onChangeAffiliationClicked() {
        this.selectPassAnalyticsManager.trackActionChangeAffiliationButton();
        this.apUpgradesLandingFragmentNavigationListener.onChangeAffiliation(TAG);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onComparePassesClicked() {
        this.apUpgradesLandingFragmentNavigationListener.onComparePasses(TAG);
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.visualIdToLoadDataFor = arguments.getString(KEY_VISUAL_ID);
        }
        s.e(!y.b(this.visualIdToLoadDataFor), "User APUpgradesLandingFragment#newInstance() method to launch fragment");
    }

    @Subscribe
    public void onFetchUpgradesPassData(SelectPassWithFetchDataAccessor.SelectPassResponseEvent selectPassResponseEvent) {
        ((com.disney.wdpro.commons.f) this).crashHelper.trackTimedActionEnd(APCommerceConstants.ANALYTICS_LOAD_TIME_COMMERCE_EVENT, APCommerceConstants.ANALYTICS_FETCH_ENTITLEMENTS);
        if (!selectPassResponseEvent.isSuccess() || selectPassResponseEvent.getPayload() == null || !selectPassResponseEvent.getPayload().getAnnualPassItems().isEmpty()) {
            super.onFetchSelectPassData(selectPassResponseEvent, true);
        } else if (getActivity() instanceof APCommerceBaseActivity) {
            getActivity().showErrorBannerMessage();
        }
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onLinkClicked(Uri uri) {
        this.apUpgradesLandingFragmentNavigationListener.goToBrowserAP(uri);
    }

    @Override // com.disney.wdpro.apcommerce.ui.adapters.changepass.BaseChangePassAdapter.BaseChangePassAdapterListener
    public void onPassItemSelected(AnnualPassItem annualPassItem) {
        if (annualPassItem.isSoldOut()) {
            return;
        }
        this.dataAccessor.setProductIdForAssociation(annualPassItem.getProductInstanceId());
        this.selectPassAnalyticsManager.trackActionPassSelected(annualPassItem);
        this.apUpgradesLandingFragmentNavigationListener.onPassSelect(TAG, annualPassItem);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void trackAnalyticsCardFlipped(boolean z) {
        this.selectPassAnalyticsManager.trackActionCardFlipped(!z);
    }

    @Override // com.disney.wdpro.apcommerce.ui.fragments.SelectPassLandingBaseFragment
    protected void trackPassesLoadedAnalytics(List<AnnualPassItem> list, String str) {
        this.landingAnalyticsManager.trackStateSelectPass(list, str, false);
    }
}
