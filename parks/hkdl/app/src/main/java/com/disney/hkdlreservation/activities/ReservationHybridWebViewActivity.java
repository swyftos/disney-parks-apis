package com.disney.hkdlreservation.activities;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.View;
import android.webkit.WebResourceRequest;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.u1;
import com.disney.hkdlcore.views.scanner.ScannerTicketActivity;
import com.disney.hkdlprofile.HKDLProfileConfiguration;
import com.disney.hkdlprofile.HKDLProfileServiceProvider;
import com.disney.hkdlprofile.apiHelper.HybridLoginResultListener;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdlprofile.data.datasource.LocalLoginTokenDataSource;
import com.disney.hkdlprofile.login.views.SignInActivity;
import com.disney.hkdlprofile.model.HKDLProfileEnvironment;
import com.disney.hkdlprofile.rahybrid.HKDLLoginPlugin;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import com.disney.hkdlprofile.webview.HKDLProfileWebServices;
import com.disney.hkdlreservation.HKDLReservationComponentProvider;
import com.disney.hkdlreservation.R;
import com.disney.hkdlreservation.common.HKDLBaseViewModel;
import com.disney.hkdlreservation.helper.ReservationWebViewAPIInterface;
import com.disney.hkdlreservation.plugin.ReservationHybridPlugin;
import com.disney.hkdlreservation.util.HKDLReservationCommonUtils;
import com.disney.hkdlreservation.util.HybridWebViewURLUtils;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.support.widget.Loader;
import com.google.android.material.appbar.AppBarLayout;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.ra.rahybrid.util.RAHybridLog;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Instrumented
public class ReservationHybridWebViewActivity extends com.disney.wdpro.support.activities.d implements WebViewLifecyclePluginListener, WebAnalyticsPluginListener, HKDLLoginPlugin.HKDLLoginPluginWebMessageListener, HybridLoginResultListener {
    private static String EntryPt = null;
    private static final String PDF_FILE_EXTENSION = ".pdf";
    private static String POI = null;
    private static final String TAG = "ReservationHybridWebViewActivity";
    static Toolbar toolbar;
    private String baseURL;
    private String cancelUrl;
    ImageView closeImageView;
    private HybridCoordinator coordinator;

    @Inject
    HKDLProfileConfiguration hkdlProfileConfiguration;

    @Inject
    HKDLProfileEnvironment hkdlProfileEnvironment;
    HKDLProfileServiceProvider hkdlProfileServicesProvider;
    Activity myActivity;
    FrameLayout myBottomNavigationBarFrame;
    Loader progressLoader;
    private String returnUrl;
    TextView textView;
    private HKDLBaseViewModel viewModel;
    private ReservationHybridPlugin webDataPlugin;
    private String webURL;
    private HKDLLoginPlugin hkdlLoginPlugin = null;
    private boolean hasCreated = false;
    Map<String, Object> scannerData = null;
    private final g.b<Intent> scannerTicketActivityResult = registerForActivityResult(new h.i(), new g.a() { // from class: com.disney.hkdlreservation.activities.d
        public final void a(Object obj) {
            this.a.lambda$new$0((ActivityResult) obj);
        }
    });

    /* JADX INFO: renamed from: com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity$1, reason: invalid class name */
    class AnonymousClass1 implements ReservationWebViewAPIInterface {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailure$1() {
            ReservationHybridWebViewActivity.this.progressLoader.setVisibility(8);
            ReservationHybridWebViewActivity.this.finish();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess$0(String str, String str2) {
            str.getClass();
            if (!str.equals("DEVICE_BROWSER")) {
                if (str.equals("WEBVIEW")) {
                    ReservationHybridWebViewActivity.this.handleWebViewType(str2);
                }
            } else {
                ReservationHybridWebViewActivity reservationHybridWebViewActivity = ReservationHybridWebViewActivity.this;
                reservationHybridWebViewActivity.webURL = reservationHybridWebViewActivity.getHybridWebURL(str2, Boolean.FALSE);
                ReservationHybridWebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(ReservationHybridWebViewActivity.this.webURL)));
                ReservationHybridWebViewActivity.this.finish();
            }
        }

        @Override // com.disney.hkdlreservation.helper.ReservationWebViewAPIInterface
        public void onFailure(String str) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.disney.hkdlreservation.activities.l
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onFailure$1();
                }
            });
        }

        @Override // com.disney.hkdlreservation.helper.ReservationWebViewAPIInterface
        public void onSuccess(final String str, final String str2) {
            ReservationHybridWebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.disney.hkdlreservation.activities.k
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onSuccess$0(str, str2);
                }
            });
        }
    }

    public enum EntryPointID {
        WEBVIEW_URL(HKDLProfileWebServices.ENTRY_POINT_WEB_VIEW);

        String value;

        EntryPointID(String str) {
            this.value = str;
        }

        String getValue() {
            return this.value;
        }
    }

    public static /* synthetic */ String c2(Map.Entry entry) {
        return (String) entry.getValue();
    }

    private void checkConnection() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.myActivity.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnectedOrConnecting()) {
            new HKDLReservationCommonUtils().showWeakConnectionDialog(this.myActivity);
        }
    }

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) ReservationHybridWebViewActivity.class);
    }

    public static NavigationEntry<Intent> createNavigationEntry(Context context, String str) {
        EntryPt = str;
        return new IntentNavigationEntry.b(getIntent(context)).build();
    }

    public static Intent createUrlIntent(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) ReservationHybridWebViewActivity.class);
        intent.putExtra("webURL", str);
        return intent;
    }

    private String genQRCodeMessage(String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("qrcode", str);
            return JSONObjectInstrumentation.toString(jSONObject);
        } catch (Exception unused) {
            return "";
        }
    }

    private Map<String, Object> getDataMapFromWebMessage(String str) {
        if (str != null && !str.trim().isEmpty()) {
            try {
                Map map = (Map) GsonInstrumentation.fromJson(new Gson(), str, new TypeToken<Map<String, Object>>() { // from class: com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity.4
                }.getType());
                if (map == null) {
                    return null;
                }
                Object obj = map.get("data");
                if (obj instanceof Map) {
                    return (Map) obj;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getHybridWebURL(String str, Boolean bool) {
        if (str == null) {
            return "";
        }
        String str2 = this.baseURL + str;
        if (bool.booleanValue()) {
            String locale = HKDLProfileUtils.getLocale();
            if (locale.startsWith("zh")) {
                str2 = this.baseURL + "/" + locale + str;
            } else if (locale.startsWith("ja")) {
                str2 = this.baseURL + str;
            } else if (locale.startsWith("ko")) {
                str2 = this.baseURL + str;
            } else {
                str2 = this.baseURL + str;
            }
        }
        LogInstrumentation.d(TAG, "getHybridWebURL: " + str2);
        return str2;
    }

    public static Intent getIntent(Context context) {
        return new Intent(context, (Class<?>) ReservationHybridWebViewActivity.class);
    }

    private String getWebMessageDataString(Map<String, Object> map, String str, Pair<String, Object> pair) {
        try {
            Object obj = map.get(str);
            Map map2 = obj instanceof Map ? (Map) obj : null;
            Object map3 = map2 != null ? map2.get(HKDLProfileWebServices.WEB_MESSAGE_PARAM_CALLBACK_DATA) : null;
            HashMap map4 = new HashMap();
            if (map3 == null) {
                map3 = new HashMap();
            }
            map4.put(HKDLProfileWebServices.WEB_MESSAGE_PARAM_CALLBACK_DATA, map3);
            if (pair != null) {
                map4.put((String) pair.first, pair.second);
            }
            return JSONObjectInstrumentation.toString(new JSONObject(Collections.singletonMap("data", map4)));
        } catch (Exception e) {
            e.getMessage();
            return e.getMessage() != null ? e.getMessage() : "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void handleWebViewType(String str) {
        this.webURL = getHybridWebURL(str, Boolean.FALSE);
        if (!str.endsWith(PDF_FILE_EXTENSION)) {
            this.progressLoader.setVisibility(8);
            loadWebView(this.webURL);
        } else {
            try {
                startActivity(new Intent("android.intent.action.VIEW", Uri.parse(this.webURL)));
                finish();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ActivityResult activityResult) {
        Map<String, Object> map = this.scannerData;
        if (map == null) {
            return;
        }
        switch (activityResult.b()) {
            case 10001:
                sendWebMessage(HKDLProfileWebServices.WEB_MESSAGE_PARAM_CLOSE_BTN_CLICKED, getWebMessageDataString(map, HKDLProfileWebServices.WEB_MESSAGE_PARAM_CLOSE_BTN_CLICKED, null));
                break;
            case 10002:
                try {
                    String[] stringArray = (activityResult.a() == null || activityResult.a().getExtras() == null) ? null : activityResult.a().getExtras().getStringArray("BUNDLE_KEY_QR_CODE");
                    List listAsList = stringArray != null ? Arrays.asList(stringArray) : null;
                    if (listAsList != null && !listAsList.isEmpty()) {
                        sendWebMessage(HKDLProfileWebServices.WEB_MESSAGE_PARAM_SCANNED, getWebMessageDataString(map, HKDLProfileWebServices.WEB_MESSAGE_PARAM_SCANNED, new Pair<>(HKDLProfileWebServices.WEB_MESSAGE_PARAM_SCANNED_VALUE, listAsList)));
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
            case 10003:
                sendWebMessage(HKDLProfileWebServices.WEB_MESSAGE_PARAM_MANUAL_INPUT_BTN_CLICKED, getWebMessageDataString(map, HKDLProfileWebServices.WEB_MESSAGE_PARAM_MANUAL_INPUT_BTN_CLICKED, null));
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onActivityResult$5() {
        loadCustomURLForWebViewLifeCycle(this.returnUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$onActivityResult$6() {
        String str = this.cancelUrl;
        if (str != null && !str.isEmpty()) {
            loadCustomURLForWebViewLifeCycle(this.cancelUrl);
            return;
        }
        HKDLLoginPlugin hKDLLoginPlugin = this.hkdlLoginPlugin;
        if (hKDLLoginPlugin != null) {
            hKDLLoginPlugin.webMessageListener = null;
        }
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHybridLoginResult$7() {
        this.coordinator.getCookiePlugin().setCookies(setCookies());
        loadCustomURLForWebViewLifeCycle(this.returnUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onHybridLoginResult$8() {
        loadCustomURLForWebViewLifeCycle(this.cancelUrl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupView$2(DialogInterface dialogInterface, int i) {
        if (this.myActivity.isDestroyed()) {
            return;
        }
        this.myActivity.onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ void lambda$setupView$4(View view) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.TWDCAlertDialogTheme);
        builder.setTitle(this.viewModel.localize("pop_up_exit_session_title")).setMessage(this.viewModel.localize("pop_up_exit_session_content")).setPositiveButton(this.viewModel.localize("pop_up_exit_session_quit_button"), new DialogInterface.OnClickListener() { // from class: com.disney.hkdlreservation.activities.g
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.a.lambda$setupView$2(dialogInterface, i);
            }
        }).setNegativeButton(this.viewModel.localize("generic_cancel"), new DialogInterface.OnClickListener() { // from class: com.disney.hkdlreservation.activities.h
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        builder.show();
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000f  */
    /* JADX WARN: Multi-variable type inference failed */
    private void onTriggerScanner(Map<String, Object> map) {
        String str;
        if (map != null) {
            Object obj = map.get(HKDLProfileWebServices.WEB_MESSAGE_PARAM_REGEX);
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = "";
            }
        } else {
            str = "";
        }
        Intent intent = new Intent(getBaseContext(), (Class<?>) ScannerTicketActivity.class);
        intent.putExtra("BUNDLE_KEY_REGEX", str);
        this.scannerTicketActivityResult.a(intent);
    }

    private void sendWebMessage(String str, String str2) {
        try {
            Plugin plugin = this.coordinator.getPlugin(HKDLLoginPlugin.ID);
            if (plugin instanceof HKDLLoginPlugin) {
                ((HKDLLoginPlugin) plugin).sendMessage(str, str2);
            }
        } catch (Exception unused) {
        }
    }

    private void setAutomatedTestingTags() {
        findViewById(R.id.toolbar_title).setContentDescription("res_title");
        findViewById(R.id.toolbar_close).setContentDescription("res_close");
    }

    private List<HttpCookie> setCookies() {
        ArrayList arrayList = new ArrayList();
        String portalToken = HKDLProfileUtils.getPortalToken(this.myActivity);
        arrayList.add(new HttpCookie("__p", portalToken));
        if (portalToken != null && !portalToken.isEmpty()) {
            arrayList.add(new HttpCookie("I_AM_IN", HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR));
        }
        return arrayList;
    }

    @SuppressLint({"SetTextI18n"})
    private void setupToolbar() {
        AppBarLayout appBarLayoutFindViewById = findViewById(R.id.header_container);
        Toolbar toolbarFindViewById = findViewById(R.id.toolbar);
        toolbar = toolbarFindViewById;
        toolbarFindViewById.setBackgroundColor(-1);
        this.textView = (TextView) findViewById(R.id.toolbar_title);
        this.closeImageView = (ImageView) findViewById(R.id.toolbar_close);
        appBarLayoutFindViewById.setVisibility(0);
        toolbar.setNavigationContentDescription(getResources().getString(R.string.close_button));
    }

    private void setupView() {
        setupToolbar();
        this.closeImageView.setOnClickListener(new View.OnClickListener() { // from class: com.disney.hkdlreservation.activities.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setupView$4(view);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setupWebViewLifeCycle() {
        HybridWebConfig hybridWebConfig = (HybridWebConfig) GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(getResources().openRawResource(R.raw.reservation_hybrid))), HybridWebConfig.class);
        Boolean boolIsLoggedIn = HKDLProfileUtils.isLoggedIn(this);
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, hybridWebConfig, Arrays.asList(ReservationHybridPlugin.class, HKDLLoginPlugin.class), boolIsLoggedIn.booleanValue() ? setCookies() : Collections.EMPTY_LIST, boolIsLoggedIn.booleanValue() ? new HKDLProfileUtils().getDeviceDataForLoginParamHashMap(getBaseContext()) : null);
        this.coordinator = hybridCoordinatorMakeCoordinator;
        ReservationHybridPlugin reservationHybridPlugin = (ReservationHybridPlugin) hybridCoordinatorMakeCoordinator.getPlugin(ReservationHybridPlugin.ID);
        this.webDataPlugin = reservationHybridPlugin;
        reservationHybridPlugin.myActivity = this;
        HKDLLoginPlugin hKDLLoginPlugin = (HKDLLoginPlugin) this.coordinator.getPlugin(HKDLLoginPlugin.ID);
        this.hkdlLoginPlugin = hKDLLoginPlugin;
        hKDLLoginPlugin.myActivity = this;
        hKDLLoginPlugin.webMessageListener = this;
        if (this.coordinator != null) {
            getSupportFragmentManager().r().v(R.id.tabContainer, this.coordinator.getHybridFragment()).k();
            this.coordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(this);
            this.coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        }
    }

    protected void loadCustomURLForWebViewLifeCycle(String str) {
        if (this.coordinator != null) {
            String hybridWebURL = getHybridWebURL(str, Boolean.FALSE);
            LogInstrumentation.d(TAG, "loadCustomURLForWebViewLifeCycle: " + hybridWebURL);
            HashMap map = new HashMap();
            map.put("webviewURL", hybridWebURL);
            this.coordinator.getCurrentEntryPointConfig().setStartUrl(hybridWebURL);
            this.coordinator.load(EntryPointID.WEBVIEW_URL.value, map);
        }
    }

    protected void loadWebView(String str) {
        if (this.coordinator != null) {
            sendA2sAccessTokenToWebView();
            HashMap map = new HashMap();
            map.put("webviewURL", str);
            this.coordinator.load(EntryPointID.WEBVIEW_URL.value, map);
            this.coordinator.getHybridFragment().webView.setWebViewClient(new WebViewClient() { // from class: com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity.2
                @Override // android.webkit.WebViewClient
                public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                    Uri url = webResourceRequest.getUrl();
                    String path = url.getPath();
                    if (path != null && path.endsWith(ReservationHybridWebViewActivity.PDF_FILE_EXTENSION)) {
                        try {
                            ReservationHybridWebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", url));
                            ReservationHybridWebViewActivity.this.finish();
                        } catch (Exception unused) {
                        }
                    }
                    return super.shouldOverrideUrlLoading(webView, webResourceRequest);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onActivityResult(int i, int i2, Intent intent) {
        super/*com.disney.wdpro.commons.d*/.onActivityResult(i, i2, intent);
        if (i != 1) {
            if (i != 2) {
                return;
            }
            this.coordinator.getCookiePlugin().setCookies(setCookies());
            sendA2sAccessTokenToWebView();
            if (i2 == -1) {
                runOnUiThread(new Runnable() { // from class: com.disney.hkdlreservation.activities.i
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onActivityResult$5();
                    }
                });
                return;
            } else {
                runOnUiThread(new Runnable() { // from class: com.disney.hkdlreservation.activities.j
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onActivityResult$6();
                    }
                });
                return;
            }
        }
        if (i2 != -1) {
            if (i2 == 0) {
                this.webDataPlugin.sendMessage("cancelCamera", "");
            }
        } else if (intent.getBooleanExtra("isEnteredManually", false)) {
            this.webDataPlugin.sendMessage("manualEnterTicket", "");
        } else {
            this.webDataPlugin.sendMessage("updateMediaDevices", genQRCodeMessage(intent.getStringExtra("qrcode")));
        }
    }

    public void onBackPressed() {
        super/*androidx.activity.s*/.onBackPressed();
    }

    public void onCancel(WebView webView, int i, String str) {
        String str2;
        if (i != 3001) {
            str2 = i != 3002 ? "" : "Blocked";
        } else {
            str2 = "Navigation";
        }
        RAHybridLog.d(TAG, "onCancel() Cancelled because of : " + str2 + ", URL : " + str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        WebStorage.getInstance().deleteAllData();
        this.myActivity = this;
        Intent intent = getIntent();
        EntryPt = intent.getStringExtra("EntryPt");
        POI = intent.getStringExtra("poi");
        String stringExtra = intent.getStringExtra("webURL");
        if (stringExtra != null) {
            this.webURL = stringExtra;
        }
        this.viewModel = new u1(this).a(HKDLBaseViewModel.class);
        ((HKDLReservationComponentProvider) getApplication()).getHKDLReservationComponent().inject(this);
        this.hkdlProfileServicesProvider = this.hkdlProfileConfiguration.getHkdllProfileServiceProvider();
        this.baseURL = this.hkdlProfileEnvironment.getHKDLProfileWebViewBaseUrl();
        setContentView(R.layout.reservation_hybrid_activity);
        this.myBottomNavigationBarFrame = (FrameLayout) findViewById(R.id.tabContainer);
        Loader loaderFindViewById = findViewById(R.id.native_loader);
        this.progressLoader = loaderFindViewById;
        loaderFindViewById.setMessage(this.myActivity.getString(R.string.loader_loading_message));
        this.progressLoader.setVisibility(0);
        setupView();
        setupWebViewLifeCycle();
        checkConnection();
        setAutomatedTestingTags();
        EdgeToEdge.b(this);
        bp.k.c(this);
    }

    public void onDisabled() {
    }

    public void onError(WebView webView, int i, int i2, String str, String str2) {
        String str3;
        if (i != 4001) {
            str3 = i != 4002 ? "" : "Status Code";
        } else {
            str3 = "System";
        }
        RAHybridLog.e(TAG, "onError() Type: " + str3 + ", Error Code: " + i2 + ", Description: " + str + ", URL : " + str2);
    }

    public void onFinish(WebView webView, String str) {
        RAHybridLog.d(TAG, "onFinish() URL : " + str);
        this.progressLoader.setVisibility(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlprofile.apiHelper.HybridLoginResultListener
    public void onHybridLoginResult(Boolean bool) {
        if (bool.booleanValue()) {
            runOnUiThread(new Runnable() { // from class: com.disney.hkdlreservation.activities.b
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onHybridLoginResult$7();
                }
            });
        } else {
            runOnUiThread(new Runnable() { // from class: com.disney.hkdlreservation.activities.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onHybridLoginResult$8();
                }
            });
        }
    }

    public void onLoading(WebView webView, int i, String str) {
        RAHybridLog.d(TAG, "onLoading() progress : " + i + ", URL : " + str);
    }

    public void onReady(WebView webView, String str, String str2) {
        RAHybridLog.d(TAG, "onReady() JSON Response: " + str + ", URL : " + str2);
    }

    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        String str2;
        String str3 = "";
        if (map != null) {
            str2 = "";
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                str2 = (String) entry.getValue();
                str3 = key;
            }
        } else {
            str2 = "";
        }
        this.viewModel.trackAction(str3, str2);
    }

    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String str, Map<String, Object> map) {
        Map<String, String> map2 = new HashMap<>();
        if (map != null) {
            map2 = (Map) map.entrySet().stream().collect(Collectors.toMap(new Function() { // from class: com.disney.hkdlreservation.activities.e
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return (String) ((Map.Entry) obj).getKey();
                }
            }, new Function() { // from class: com.disney.hkdlreservation.activities.f
                @Override // java.util.function.Function
                public final Object apply(Object obj) {
                    return ReservationHybridWebViewActivity.c2((Map.Entry) obj);
                }
            }));
        }
        this.viewModel.trackPage(str, map2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onResume() {
        String str;
        super/*com.disney.wdpro.commons.d*/.onResume();
        if (this.hasCreated) {
            return;
        }
        this.hasCreated = true;
        if (getIntent().getStringExtra("webURL") == null || (str = this.webURL) == null) {
            HybridWebViewURLUtils.getWebViewURL(getApplicationContext().getHKDLCoreComponent().manager(), getApplicationContext(), EntryPt, POI, new AnonymousClass1());
        } else {
            handleWebViewType(str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onStart() {
        super/*com.disney.wdpro.commons.d*/.onStart();
    }

    public void onTimeout(WebView webView, int i, String str, String str2) {
        String str3;
        if (i != 2002) {
            str3 = i != 5001 ? "" : "Page Ready Timed-out";
        } else {
            str3 = "WebView Finish Timed-out";
        }
        RAHybridLog.e(TAG, "onTimeout() time : " + str3 + ", Description : " + str + ", URL : " + str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.hkdlprofile.rahybrid.HKDLLoginPlugin.HKDLLoginPluginWebMessageListener
    public void onWebMessage(String str, String str2) {
        String string;
        LogInstrumentation.d(TAG, "commandName:" + str);
        try {
            JSONObject jSONObject = new JSONObject(str2);
            this.returnUrl = jSONObject.getString("returnUrl");
            this.cancelUrl = jSONObject.getString("cancelUrl");
            string = jSONObject.getString("channel");
        } catch (JSONException e) {
            LogInstrumentation.d("Error", e.toString());
            string = null;
        }
        if (str.equals("HKDLLoginPlugin.onTriggerScanner")) {
            Map<String, Object> dataMapFromWebMessage = getDataMapFromWebMessage(str2);
            this.scannerData = dataMapFromWebMessage;
            onTriggerScanner(dataMapFromWebMessage);
        }
        if (str.equals("HKDLLoginPlugin.loginAndRedirect")) {
            Intent intent = new Intent((Context) this, (Class<?>) SignInActivity.class);
            intent.putExtra("KEY_LOGIN_CHANNEL", string);
            startActivityForResult(intent, 2);
        } else if (str.equals("HKDLLoginPlugin.createAccountAndRedirect")) {
            this.navigator.o(HKDLProfileWebServices.createNavigationEntry(this, "REGISTRATION", null, this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void sendA2sAccessTokenToWebView() {
        WebView webView;
        try {
            String profileA2SAccessToken = LocalLoginTokenDataSource.INSTANCE.getProfileA2SAccessToken(this);
            if (profileA2SAccessToken == null || com.disney.hkdlprofile.j.a(profileA2SAccessToken) || (webView = this.coordinator.getHybridFragment().webView) == null) {
                return;
            }
            webView.getSettings().setJavaScriptEnabled(true);
            webView.getSettings().setDomStorageEnabled(true);
            webView.evaluateJavascript("window.localStorage.setItem('a2sAccessToken','" + profileA2SAccessToken + "')", null);
        } catch (Exception e) {
            e.getLocalizedMessage();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPageTitle(final String str) {
        runOnUiThread(new Runnable() { // from class: com.disney.hkdlreservation.activities.ReservationHybridWebViewActivity.3
            @Override // java.lang.Runnable
            public void run() {
                ReservationHybridWebViewActivity.this.textView.setText(str);
            }
        });
    }

    public static Intent createIntent(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) ReservationHybridWebViewActivity.class);
        intent.putExtra("EntryPt", str);
        return intent;
    }

    public void onStart(WebView webView, String str) {
        RAHybridLog.d(TAG, "onStart() URL : " + str);
    }

    public static Intent createIntent(Context context, String str, Map<String, String> map) {
        Intent intent = new Intent(context, (Class<?>) ReservationHybridWebViewActivity.class);
        intent.putExtra("EntryPt", str);
        intent.putExtra("poi", map.get("poi"));
        return intent;
    }
}
