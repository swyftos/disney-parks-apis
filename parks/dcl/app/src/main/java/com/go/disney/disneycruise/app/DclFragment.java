package com.go.disney.disneycruise.app;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.navigation.NavigationExecutor;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.app.navigation.BackPressHandler;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.app.navigation.DclFoundationBaseActivity;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.app.navigation.viewmodels.ShipNetworkViewModel;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.common.model.ToastModel;
import com.go.disney.disneycruise.data.model.ReportPrefs;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.navigation.CommonDclRouter;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.go.disney.disneycruise.widget.ErrorBanner;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class DclFragment extends Fragment implements ErrorBanner.OnInteractionListener, NavigationExecutor, BackPressHandler, TraceFieldInterface {
    public static final long REQUEST_ACCESSIBILITY_FOCUS_DELAY_MILLIS = 250;
    public static final String SHIP_CONNECTIVITY_ACTION = "com.go.disney.disneycruise.app.CONNECTIVITY_CHANGE";
    public static final long STEP_TO_THE_RIGHT_ANIMATION_DELAY_MILLIS = 550;
    public Trace _nr_trace;

    @Inject
    protected AppMetricsHelper appMetricsHelper;

    @Inject
    protected BannerHelper bannerHelper;
    protected Navigator childNavigator;
    private BroadcastReceiver connectToShipNetworkReceiver;
    private BroadcastReceiver connectivityReceiver;
    private ContentLoadingDialog contentLoadingDialog;
    private DclCommonsComponent dclCommonsComponent;
    protected CommonDclRouter dclRouter;
    protected DclFoundationActivityType foundationListener;

    @Inject
    GuestData guestData;
    protected boolean isFragmentViewCreated;

    @Inject
    protected Navigator.NavigationListener navigationListener;
    private NetworkConnectionHelper networkConnectionHelper;
    protected NetworkPreferences networkPreferences;
    private BroadcastReceiver refreshManagerReceiver;
    protected ShipNetworkViewModel shipNetworkViewModel;
    protected DclStackActivityType stackListener;
    private ViewLifecycleOwner viewLifecycleOwner;

    @Inject
    VoyageShipData voyageShipData;
    private int toastPosition = 0;
    private boolean wasPreviouslyConnected = true;
    private boolean firstTimeReceiver = true;

    protected boolean enableConnectedToShipNetworkFeature() {
        return true;
    }

    protected boolean enableRefreshManagerFeature() {
        return true;
    }

    protected boolean enableShipNetworkMessageFeature() {
        return true;
    }

    protected boolean isInAtHomeFlow() {
        return false;
    }

    protected void onDataRefresh() {
    }

    protected void onDataRefreshFailure() {
    }

    protected void onDataRefreshStarted() {
    }

    @Override // com.go.disney.disneycruise.widget.ErrorBanner.OnInteractionListener
    public void onErrorBannerDismiss() {
    }

    public void onErrorBannerRetry() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        TraceMachine.startTracing("DclFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "DclFragment#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "DclFragment#onCreate", null);
        }
        super.onCreate(bundle);
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) getActivity().getApplication()).getDclCommonsComponent();
        this.dclCommonsComponent = dclCommonsComponent;
        dclCommonsComponent.inject(this);
        this.childNavigator = new Navigator(this, bundle, R$id.fragment_container, this.navigationListener);
        this.networkConnectionHelper = this.dclCommonsComponent.provideNetworkConnectionHelper();
        this.networkPreferences = this.dclCommonsComponent.provideNetworkPreferences();
        this.shipNetworkViewModel = ShipNetworkViewModel.INSTANCE.getInstance(requireActivity());
        this.guestData = this.dclCommonsComponent.provideGuestData();
        if (enableConnectedToShipNetworkFeature()) {
            initConnectToShipNetworkReceiver();
        }
        if (enableShipNetworkMessageFeature()) {
            initConnectivityReceiver();
        }
        if (enableRefreshManagerFeature()) {
            initRefreshManagerReceiver();
        }
        this.shipNetworkViewModel.isConnectedToShipNetwork().observe(this, new Observer() { // from class: com.go.disney.disneycruise.app.DclFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((Boolean) obj);
            }
        });
        if (enableConnectedToShipNetworkFeature()) {
            this.firstTimeReceiver = true;
            if (Build.VERSION.SDK_INT >= 33) {
                requireContext().registerReceiver(this.connectToShipNetworkReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"), 4);
            } else {
                requireContext().registerReceiver(this.connectToShipNetworkReceiver, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            }
        }
        this.dclRouter = this.dclCommonsComponent.provideCommonDclRouter();
        TraceMachine.exitMethod();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(Boolean bool) {
        sendConnectedToShipNetworkBroadcast();
    }

    private void initRefreshManagerReceiver() {
        this.refreshManagerReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.app.DclFragment.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                int intExtra = intent.getIntExtra("executionStatus", -1);
                if (intExtra == 0) {
                    DclFragment.this.onDataRefreshStarted();
                } else if (intExtra == 1) {
                    DclFragment.this.onDataRefresh();
                } else {
                    if (intExtra != 2) {
                        return;
                    }
                    DclFragment.this.onDataRefreshFailure();
                }
            }
        };
    }

    private void initConnectivityReceiver() {
        this.connectivityReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.app.DclFragment.2
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (DclFragment.this.isConnectedToShipNetwork()) {
                    if (DclFragment.this.wasPreviouslyConnected && isInitialStickyBroadcast()) {
                        return;
                    }
                    DclFragment.this.onNetworkConnectivityReestablished();
                    return;
                }
                DclFragment.this.onNetworkConnectivityLost();
            }
        };
    }

    private void initConnectToShipNetworkReceiver() {
        this.connectToShipNetworkReceiver = new BroadcastReceiver() { // from class: com.go.disney.disneycruise.app.DclFragment.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                ConnectivityManager connectivityManager = (ConnectivityManager) DclFragment.this.requireActivity().getApplication().getSystemService(AnalyticsConstants.CONNECTIVITY);
                if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                    DclFragment.this.sendConnectedToShipNetworkBroadcast();
                    return;
                }
                if (DclFragment.this.isInAtHomeFlow() && DclFragment.this.firstTimeReceiver) {
                    DclFragment.this.firstTimeReceiver = false;
                    DclFragment.this.sendConnectedToShipNetworkBroadcast();
                    return;
                }
                Network activeNetwork = connectivityManager.getActiveNetwork();
                if (activeNetwork == null) {
                    DclFragment.this.shipNetworkViewModel.setNotConnectedToShipNetwork();
                    DclFragment.this.sendConnectedToShipNetworkBroadcast();
                    return;
                }
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
                if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                    if (!DclFragment.this.networkConnectionHelper.isConnectedToShipNetwork() && !DclFragment.this.shipNetworkViewModel.isFetchingVoyage()) {
                        DclFragment.this.shipNetworkViewModel.fetchVoyageStatus();
                        return;
                    } else {
                        DclFragment.this.sendConnectedToShipNetworkBroadcast();
                        return;
                    }
                }
                if (networkCapabilities != null && networkCapabilities.hasTransport(4) && DclFragment.this.networkConnectionHelper.isWiFiEnabled()) {
                    if (!DclFragment.this.networkConnectionHelper.isConnectedToShipNetwork() && !DclFragment.this.shipNetworkViewModel.isFetchingVoyage()) {
                        DclFragment.this.shipNetworkViewModel.fetchVoyageStatus();
                        return;
                    } else {
                        DclFragment.this.sendConnectedToShipNetworkBroadcast();
                        return;
                    }
                }
                DclFragment.this.shipNetworkViewModel.setNotConnectedToShipNetwork();
                DclFragment.this.sendConnectedToShipNetworkBroadcast();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendConnectedToShipNetworkBroadcast() {
        Intent intent = new Intent(SHIP_CONNECTIVITY_ACTION);
        if (getActivity() != null) {
            LocalBroadcastManager.getInstance(getActivity()).sendBroadcast(intent);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.contentLoadingDialog = new ContentLoadingDialog(getContext());
        ViewLifecycleOwner viewLifecycleOwner = new ViewLifecycleOwner();
        this.viewLifecycleOwner = viewLifecycleOwner;
        viewLifecycleOwner.getLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        ViewLifecycleOwner viewLifecycleOwner = this.viewLifecycleOwner;
        if (viewLifecycleOwner != null) {
            viewLifecycleOwner.getLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_START);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof DclStackActivityType) {
            this.stackListener = (DclStackActivityType) context;
        } else {
            if (context instanceof DclFoundationBaseActivity) {
                this.foundationListener = (DclFoundationBaseActivity) context;
                return;
            }
            throw new RuntimeException(context.toString() + "Activity must implement either DclStackActivityType or DclFoundationBaseActivity");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        ViewLifecycleOwner viewLifecycleOwner = this.viewLifecycleOwner;
        if (viewLifecycleOwner != null) {
            viewLifecycleOwner.getLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
        if (enableShipNetworkMessageFeature()) {
            LocalBroadcastManager.getInstance(requireContext()).registerReceiver(this.connectivityReceiver, new IntentFilter(SHIP_CONNECTIVITY_ACTION));
        }
        if (enableRefreshManagerFeature()) {
            LocalBroadcastManager.getInstance(requireContext()).registerReceiver(this.refreshManagerReceiver, new IntentFilter("dcl.intent.action.DATA_REFRESH_EXECUTED"));
        }
        sendConnectedToShipNetworkBroadcast();
        if (this.shipNetworkViewModel.hasVoyageStatusServiceFailed() && !this.shipNetworkViewModel.isFetchingVoyage() && isWifiEnabled()) {
            this.shipNetworkViewModel.fetchVoyageStatus();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        ViewLifecycleOwner viewLifecycleOwner = this.viewLifecycleOwner;
        if (viewLifecycleOwner != null) {
            viewLifecycleOwner.getLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
        if (enableShipNetworkMessageFeature()) {
            LocalBroadcastManager.getInstance(requireContext()).unregisterReceiver(this.connectivityReceiver);
        }
        if (enableRefreshManagerFeature()) {
            LocalBroadcastManager.getInstance(requireContext()).unregisterReceiver(this.refreshManagerReceiver);
        }
        this.wasPreviouslyConnected = isConnectedToShipNetwork();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        ViewLifecycleOwner viewLifecycleOwner = this.viewLifecycleOwner;
        if (viewLifecycleOwner != null) {
            viewLifecycleOwner.getLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        }
        super.onStop();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ViewLifecycleOwner viewLifecycleOwner = this.viewLifecycleOwner;
        if (viewLifecycleOwner != null) {
            viewLifecycleOwner.getLifecycle().handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            this.viewLifecycleOwner = null;
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        hideServiceErrorBanner();
        try {
            if (enableConnectedToShipNetworkFeature() && this.connectToShipNetworkReceiver != null) {
                requireContext().unregisterReceiver(this.connectToShipNetworkReceiver);
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.appMetricsHelper.recordHandledException(e);
        }
        super.onDestroy();
    }

    private boolean isWifiEnabled() {
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) requireActivity().getApplication().getSystemService(AnalyticsConstants.CONNECTIVITY);
        Network activeNetwork = connectivityManager.getActiveNetwork();
        return (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null || !networkCapabilities.hasTransport(1)) ? false : true;
    }

    protected void showServiceErrorBanner(int i) {
        BannerHelper bannerHelper = this.bannerHelper;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Integer numValueOf = Integer.valueOf(i);
        Boolean bool = Boolean.FALSE;
        bannerHelper.showServiceErrorBanner((Activity) fragmentActivityRequireActivity, numValueOf, (Integer) null, bool, bool, (ErrorBanner.OnInteractionListener) this, Boolean.TRUE, (Map<String, ? extends Object>) null, (Exception) null, (Fragment) this, true);
    }

    protected void showServiceErrorBanner(int i, boolean z, boolean z2, ErrorBanner.OnInteractionListener onInteractionListener) {
        this.bannerHelper.showServiceErrorBanner(requireActivity(), getText(i), "", Boolean.valueOf(z), Boolean.valueOf(z2), onInteractionListener, Boolean.TRUE, null, null, this);
    }

    protected void showServiceErrorBanner(CharSequence charSequence, CharSequence charSequence2) {
        BannerHelper bannerHelper = this.bannerHelper;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Boolean bool = Boolean.FALSE;
        bannerHelper.showServiceErrorBanner(fragmentActivityRequireActivity, charSequence, charSequence2, bool, bool, this, Boolean.TRUE, null, null, this);
    }

    protected void showServiceErrorBanner(CharSequence charSequence, CharSequence charSequence2, boolean z, ReportPrefs reportPrefs) {
        this.bannerHelper.showServiceErrorBanner(requireActivity(), charSequence, charSequence2, Boolean.valueOf(z), Boolean.FALSE, this, Boolean.TRUE, null, null, this, reportPrefs, true, null);
    }

    protected void showGeneralServiceErrorBanner() {
        showGeneralServiceErrorBanner(false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showGeneralServiceErrorBanner(boolean z) {
        showGeneralServiceErrorBanner(null, z, true);
    }

    protected void showGeneralServiceErrorBanner(Exception exc, boolean z, boolean z2) {
        this.bannerHelper.showGeneralServiceErrorBanner(requireActivity(), Boolean.valueOf(z), this, null, exc, this, z2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showGeneralServiceErrorBanner(boolean z, ReportPrefs reportPrefs) {
        showServiceErrorBanner(getText(R$string.banner_general_service_error_message), getText(R$string.banner_general_service_error_title), z, reportPrefs);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showGeneralErrorBanner(Exception exc, ReportPrefs reportPrefs, boolean z) {
        BannerHelper bannerHelper = this.bannerHelper;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        CharSequence text = getText(R$string.banner_general_service_error_message);
        CharSequence text2 = getText(R$string.banner_general_service_error_title);
        Boolean bool = Boolean.FALSE;
        bannerHelper.showServiceErrorBanner(fragmentActivityRequireActivity, text, text2, bool, bool, this, Boolean.TRUE, null, exc, this, null, z, null);
    }

    protected void showServiceErrorBanner(int i, int i2, ErrorBanner.OnInteractionListener onInteractionListener) {
        BannerHelper bannerHelper = this.bannerHelper;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        CharSequence text = getText(i);
        CharSequence text2 = getText(i2);
        Boolean bool = Boolean.TRUE;
        bannerHelper.showServiceErrorBanner(fragmentActivityRequireActivity, text, text2, bool, Boolean.FALSE, onInteractionListener, bool, null, null, this);
    }

    protected void showNetworkErrorBanner() {
        this.bannerHelper.showNetworkErrorBanner(requireActivity(), getString(R$string.banner_ship_network_error_message), String.format(getString(R$string.banner_ship_specific_network_error_title), this.voyageShipData.getShipName()), (ErrorBanner.OnInteractionListener) null, (Map<String, ? extends Object>) null, (Exception) null, this, buildFragmentAnalyticsData());
    }

    private Map<String, String> buildFragmentAnalyticsData() {
        HashMap map = new HashMap();
        if (!getClass().getSimpleName().equals("MyPlansFragment")) {
            return map;
        }
        map.put(com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.PAGE_VARIANT, "Offline");
        map.put("link.category=", com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants.DASHBOARD_MY_PLANS_VIEW_ACTION);
        map.put("trackAction", "OfflineViewHalfstack");
        map.putAll(getContextData());
        return map;
    }

    protected Map<String, String> getContextData() {
        return new HashMap();
    }

    protected void hideNetworkErrorBanner() {
        this.bannerHelper.hideNetworkErrorBanner();
    }

    protected void hideServiceErrorBanner() {
        this.bannerHelper.hideServiceErrorBanner();
    }

    protected void hideCurrentErrorBanner() {
        this.bannerHelper.hideCurrentErrorBanner();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void showContentLoadingDialog(int i) {
        showContentLoadingDialog(getText(i));
    }

    protected void showContentLoadingDialog(CharSequence charSequence) {
        hideServiceErrorBanner();
        this.contentLoadingDialog.setMessage(charSequence);
        this.contentLoadingDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void hideContentLoadingDialog() {
        this.contentLoadingDialog.dismiss();
    }

    protected boolean isNetworkErrorBannerShowing() {
        return this.bannerHelper.getIsNetworkErrorBannerShowing();
    }

    public void startSecondLevelActivity(Intent intent) {
        startSecondLevelActivityForResult(intent, -1);
    }

    public void startSecondLevelActivityForResult(Intent intent, int i) {
        intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
        startActivityForResult(intent, i);
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivity(Intent intent) {
        startActivityForResult(intent, -1);
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivityForResult(Intent intent, int i) {
        super.startActivityForResult(intent, i);
        if (intent.getBooleanExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, false)) {
            requireActivity().overridePendingTransition(R$anim.pull_up_from_bottom, R$anim.do_nothing);
        }
    }

    public void onBackPressed() {
        hideServiceErrorBanner();
    }

    static class ViewLifecycleOwner implements LifecycleOwner {
        private final LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);

        ViewLifecycleOwner() {
        }

        @Override // androidx.lifecycle.LifecycleOwner
        public LifecycleRegistry getLifecycle() {
            return this.lifecycleRegistry;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public LifecycleOwner getViewLifecycleOwner() {
        return this.viewLifecycleOwner;
    }

    protected DclCommonsComponent getDclCommonsComponent() {
        return this.dclCommonsComponent;
    }

    protected void focusOnViewForAccessibility(final View view, Long l) {
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.go.disney.disneycruise.app.DclFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    view.sendAccessibilityEvent(8);
                }
            }, l.longValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public Animation onCreateAnimation(int i, boolean z, int i2) {
        if (FragmentUtils.INSTANCE.getDisableFragmentAnimations()) {
            Animation animation = new Animation() { // from class: com.go.disney.disneycruise.app.DclFragment.4
            };
            animation.setDuration(0L);
            return animation;
        }
        return super.onCreateAnimation(i, z, i2);
    }

    public void onNetworkConnectivityReestablished() {
        hideNetworkErrorBanner();
    }

    public void onNetworkConnectivityLost() {
        if (shouldShowShipNetworkErrorScreen()) {
            showNetworkErrorScreen();
        } else {
            showNetworkErrorBanner();
        }
    }

    private void showNetworkErrorScreen() {
        Intent intent = new Intent(requireActivity(), (Class<?>) ShipNetworkErrorActivity.class);
        intent.putExtra("com.go.disney.disneycruise.ship_network_error.alert_title", getString(R$string.ship_specific_network_error_screen_title));
        intent.putExtra("com.go.disney.disneycruise.ship_network_error.alert_message", getString(R$string.ship_specific_network_error_screen_message));
        intent.putExtra("com.go.disney.disneycruise.ship_network_error.connected_ship_name", this.shipNetworkViewModel.getCurrentShipName());
        startActivity(intent);
        if (Build.VERSION.SDK_INT < 34) {
            requireActivity().overridePendingTransition(R$anim.slide_in, R$anim.do_nothing);
        }
    }

    private boolean shouldShowShipNetworkErrorScreen() {
        return this.networkPreferences.getIsShipSpecificWiFiEnabled() && this.guestData.isLoggedIn() && this.networkConnectionHelper.getIsConnectedToWrongShip() && !shouldDismissShipNetworkErrorScreen();
    }

    protected boolean shouldDismissShipNetworkErrorScreen() {
        return isConnectedToCorrectShip().booleanValue() || isVoyageStatusFailure().booleanValue() || !isConnectedToAnyNetwork().booleanValue();
    }

    protected boolean isConnectedToShipNetwork() {
        return this.networkConnectionHelper.isConnectedToShipNetwork();
    }

    private Boolean isConnectedToAnyNetwork() {
        return Boolean.valueOf(this.networkConnectionHelper.isConnectedToAnyNetwork());
    }

    private Boolean isConnectedToCorrectShip() {
        return Boolean.valueOf(!this.networkConnectionHelper.getIsConnectedToWrongShip());
    }

    private Boolean isVoyageStatusFailure() {
        return Boolean.valueOf(this.shipNetworkViewModel.hasVoyageStatusServiceFailed());
    }

    protected void showNetworkErrorBannerIfNecessary() {
        if (isConnectedToShipNetwork() || isNetworkErrorBannerShowing()) {
            return;
        }
        this.bannerHelper.showNetworkErrorBanner(requireActivity(), null, null, null, this, null);
    }

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public void navigate(String str, NavigationEntry navigationEntry) {
        this.childNavigator.navigateTo((NavigationEntry<?>) navigationEntry);
    }

    public void showToast(ToastModel toastModel) {
        requireContext();
        throw null;
    }

    public void setToastPosition(int i) {
        this.toastPosition = i;
    }

    public static NavigationEntry.CustomAnimations getStepToRightCustomAnimations() {
        return new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right);
    }

    public static NavigationEntry.CustomAnimations getStackCustomAnimations() {
        return new NavigationEntry.CustomAnimations(R$anim.pull_up_from_bottom, R$anim.do_nothing);
    }
}
