package com.go.disney.disneycruise.onboard.eservices.ui;

import android.content.Intent;
import android.os.Bundle;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.eservices.R;
import com.go.disney.disneycruise.onboard.eservices.analytics.EservicesMetricsAnalytics;
import com.go.disney.disneycruise.onboard.eservices.di.DclOnboardEServicesComponentProvider;
import com.go.disney.disneycruise.onboard.eservices.hybrid.RoomServiceEventHandler;
import com.go.disney.disneycruise.onboard.eservices.hybrid.RoomServiceWebViewEventsPluginHandler;
import com.go.disney.disneycruise.onboard.eservices.hybrid.RoomServiceWebViewLifeCycleHandler;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class RoomServiceActivity extends DclOnBoardActivity implements RoomServiceEventHandler {
    public static final String ENTRY_POINT_ID = "entry_point";
    public static final String GUEST_TOKEN = "guest_token";
    public static final String ORDER_HISTORY = "order_history";
    public static final String ORDER_PRODUCT = "menu_list";
    public static final int WEB_VIEW_ERROR = 2;
    private HybridCoordinator coordinator;
    private EservicesMetricsAnalytics eservicesMetricsAnalytics;
    private GuestData guestData;
    private RoomServiceWebViewEventsPluginHandler roomServiceWebViewEventsPluginHandler;
    private RoomServiceWebViewLifeCycleHandler roomServiceWebViewLifeCycleHandler;
    private VoyageShipData voyageShipData;

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setLightStatusBarMode();
        this.guestData = ((DclOnBoardCommonsComponentProvider) getApplication()).getDclOnBoardCommonsComponent().provideGuestData();
        this.eservicesMetricsAnalytics = ((DclOnboardEServicesComponentProvider) getApplication()).getDclOnboardEServicesComponent().provideEservicesMetricsAnalytics();
        this.voyageShipData = ((DclOnBoardCommonsComponentProvider) getApplication()).getDclOnBoardCommonsComponent().provideVoyageShipData();
        this.roomServiceWebViewEventsPluginHandler = new RoomServiceWebViewEventsPluginHandler(this);
        this.roomServiceWebViewLifeCycleHandler = new RoomServiceWebViewLifeCycleHandler(this);
        getHybridCoordinator();
        setupCoordinatorEventsHandler();
        loadFragment();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void getHybridCoordinator() {
        if (this.coordinator == null) {
            this.coordinator = HybridFactory.makeCoordinator(this, getHybridWebConfig(), getPluginClasses(), setCookies(), setHeaders());
        }
    }

    private List<Class<? extends Plugin>> getPluginClasses() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(PageEventsPlugin.class);
        arrayList.add(CookiePlugin.class);
        return arrayList;
    }

    private List<HttpCookie> setCookies() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpCookie(GUEST_TOKEN, this.guestData.getToken() + ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR + this.guestData.getPersonId()));
        return arrayList;
    }

    private Map<String, String> setHeaders() {
        HashMap map = new HashMap();
        map.put("X-Disney-Internal-VoyageNumber", this.voyageShipData.getVoyageNumber().isEmpty() ? "N/A" : this.voyageShipData.getVoyageNumber());
        return map;
    }

    private HybridWebConfig getHybridWebConfig() {
        try {
            return (HybridWebConfig) GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(getResources().openRawResource(R.raw.hybridconfigcovecafe))), HybridWebConfig.class);
        } catch (Exception e) {
            this.eservicesMetricsAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    private void loadFragment() {
        getSupportFragmentManager().beginTransaction().replace(R$id.fragment_container, this.coordinator.getHybridFragment()).commit();
    }

    private void setupCoordinatorEventsHandler() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            hybridCoordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(this.roomServiceWebViewLifeCycleHandler);
            this.coordinator.getPlugin("PageEventsPlugin").setPageEventsPluginListener(this.roomServiceWebViewEventsPluginHandler);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onStart() {
        super.onStart();
        this.coordinator.load(getIntent().getStringExtra(ENTRY_POINT_ID), Collections.EMPTY_MAP);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.eservices.hybrid.RoomServiceEventHandler
    public void showErrorBanner() {
        Intent intent = new Intent();
        intent.putExtra(AnalyticsConstants.WEB_FLOW_ERROR, AnalyticsConstants.WEB_FLOW_ERROR);
        setResult(2, intent);
        finish();
    }
}
