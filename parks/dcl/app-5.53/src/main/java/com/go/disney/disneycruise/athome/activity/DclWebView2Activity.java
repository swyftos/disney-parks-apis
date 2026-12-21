package com.go.disney.disneycruise.athome.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.support.anim.SlidingUpAnimation;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.model.hybrid.HybridResponse;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ResAsset;
import com.go.disney.disneycruise.athome.model.reservation.ResShip;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointDetails;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class DclWebView2Activity extends WebViewBaseActivity {
    public static final String ACTIVITY_TYPE = "ACTIVITY_TYPE";
    public static final String CARD_ITEM = "CARD_ITEM";
    public static final String CONFIRMATION_NO = "CONFIRMATION_NO";
    public static final String DATE = "DATE";
    public static final String ENTRY_POINT = "ENTRY_POINT";
    public static final String PORT_CODE = "PORT_CODE";
    public static final String SHIP_CODE = "SHIP_CODE";
    public static final String URL = "URL";
    private long end;
    private EntryPointDetails entryPointDetails;
    private String entryPoints = "";
    private String error;
    private Item item;
    private long loadTimeWeb;
    private long start;

    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity
    @Deprecated
    public /* bridge */ /* synthetic */ void onReceivedData(WebAnalyticsPlugin webAnalyticsPlugin, String str) {
        super.onReceivedData(webAnalyticsPlugin, str);
    }

    public static Intent createIntent(Context context, Item item, String entryPoint) {
        Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
        intent.setFlags(67108864);
        intent.putExtra("CARD_ITEM", item);
        intent.putExtra("ENTRY_POINT", entryPoint);
        return intent;
    }

    public static Intent createIntent(Context context, String confirmationNo, String activityType, String date, String shipCode, String portCode, String entryPoint) {
        Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
        intent.setFlags(67108864);
        intent.putExtra("CONFIRMATION_NO", confirmationNo);
        intent.putExtra("ACTIVITY_TYPE", activityType);
        intent.putExtra("DATE", date);
        intent.putExtra("SHIP_CODE", shipCode);
        intent.putExtra("PORT_CODE", portCode);
        intent.putExtra("ENTRY_POINT", entryPoint);
        return intent;
    }

    public static Intent createIntent(Context context, String confirmationNo, String activityType, String entryPoint) {
        Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
        intent.setFlags(67108864);
        intent.putExtra("CONFIRMATION_NO", confirmationNo);
        intent.putExtra("ACTIVITY_TYPE", activityType);
        intent.putExtra("ENTRY_POINT", entryPoint);
        return intent;
    }

    public static Intent createIntent(Context context, String entryPoint) {
        Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
        intent.setFlags(67108864);
        intent.putExtra("ENTRY_POINT", entryPoint);
        return intent;
    }

    public static Intent createIntent(Context context, String entryPoint, String url) {
        Intent intent = new Intent(context, (Class<?>) DclWebViewActivity.class);
        intent.setFlags(67108864);
        intent.putExtra("URL", url);
        intent.putExtra("ENTRY_POINT", entryPoint);
        return intent;
    }

    public static IntentNavigationEntry getHybridBookableNavigationEntry(Context context, String confirmationNo, String activityType, String entryPoint) {
        return new IntentNavigationEntry.Builder(createIntent(context, confirmationNo, activityType, entryPoint)).withAnimations(new SlidingUpAnimation()).withRequestCode(WebConstants.WEB_REQUEST).build();
    }

    public static IntentNavigationEntry getAnyHybridNavigationEntry(Context context, String entryPoint, String url) {
        return new IntentNavigationEntry.Builder(createIntent(context, entryPoint, url)).withAnimations(new SlidingUpAnimation()).build();
    }

    public static IntentNavigationEntry getBabHybridNavigationEntry(Context context, String entryPoint, String xBandRequestId) {
        Intent intentCreateIntent = createIntent(context, entryPoint);
        intentCreateIntent.putExtra(WebConstants.X_BAND_REQUEST_ID, xBandRequestId);
        return new IntentNavigationEntry.Builder(intentCreateIntent).withAnimations(new SlidingUpAnimation()).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_webview_base);
        if (Build.VERSION.SDK_INT >= 36) {
            applyWhiteStatusBar();
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), new OnApplyWindowInsetsListener() { // from class: com.go.disney.disneycruise.athome.activity.DclWebView2Activity$$ExternalSyntheticLambda0
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    return DclWebView2Activity.$r8$lambda$nYeOacfjpBFI6We2OCc5dI8lASg(view, windowInsetsCompat);
                }
            });
        }
        this.entryPoints = getIntent().getExtras().getString("ENTRY_POINT");
        getEntryPointDetails();
        setPageTitle(this.entryPoints);
        if (this.coordinator != null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, this.coordinator.getHybridFragment()).commit();
        }
        this.atHomeStackBaseActivityViewModel.isInHighTrust().observe(this, new Observer() { // from class: com.go.disney.disneycruise.athome.activity.DclWebView2Activity$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$1((Boolean) obj);
            }
        });
    }

    public static /* synthetic */ WindowInsetsCompat $r8$lambda$nYeOacfjpBFI6We2OCc5dI8lASg(View view, WindowInsetsCompat windowInsetsCompat) {
        view.setPadding(0, windowInsetsCompat.getInsets(WindowInsetsCompat.Type.statusBars()).top, 0, windowInsetsCompat.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom);
        return windowInsetsCompat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(Boolean bool) {
        if (bool.booleanValue()) {
            loadWebFlow();
        }
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onStart() {
        super.onStart();
        this.start = System.currentTimeMillis();
        if (this.authenticationManager.isUserAuthenticated()) {
            this.atHomeStackBaseActivityViewModel.performHighTrustCheck();
        }
    }

    private void loadWebFlow() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator != null) {
            hybridCoordinator.load(this.entryPoints, this.entryPointDetails.getUrlTokens());
        }
    }

    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationSuccess() {
        loadWebFlow();
        return super.onAuthenticationSuccess();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationError(boolean creatingAccount) {
        if (!this.authenticationManager.isUserAuthenticated() || this.atHomeStackBaseActivityViewModel.isLowTrust()) {
            return super.onAuthenticationError(creatingAccount);
        }
        setErrorResult(getString(R$string.banner_general_service_error_title), getString(R$string.banner_general_service_error_message));
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:50:0x00c7  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: switch over string: strings are not added: [[DUMMY]] */
    public EntryPointDetails getEntryPointDetails() {
        this.item = (Item) getIntent().getSerializableExtra("CARD_ITEM");
        this.entryPointDetails = new EntryPointDetails();
        HashMap map = new HashMap();
        switch (this.entryPoints) {
            case "dining":
            case "dining_legacy":
            case "ground_transfer":
            case "special_request":
            case "air_view_details":
            case "make_payment":
            case "modify_insurance":
            case "prepaid_gratuity":
                map.put(WebConstants.CONFIRMATION_NO, this.item.getConfirmationNumber());
                break;
            case "deck_plan":
                map.put(WebConstants.SHIP_NAME, shipName(this.item));
                map.put(WebConstants.STATEROOM_NO, this.item.getItemStateroom().getNumber().equalsIgnoreCase(Constants.GUARANTEE_STATEROOM) ? "" : this.item.getItemStateroom().getNumber());
                break;
            case "modify_stateroom":
                map.put(WebConstants.CONFIRMATION_NO, this.item.getConfirmationNumber());
                map.put(WebConstants.SAILING_ID, this.item.getSailingId());
                break;
            case "add_activities":
                map.put(WebConstants.CONFIRMATION_NO, getIntent().getExtras().getString("CONFIRMATION_NO"));
                map.put("activity-type", getIntent().getExtras().getString("ACTIVITY_TYPE"));
                map.put(WebConstants.DATE, getIntent().getExtras().getString("DATE"));
                map.put(WebConstants.SHIP_CODE, getIntent().getExtras().getString("SHIP_CODE"));
                map.put(WebConstants.PORT_CODE, getIntent().getExtras().getString("PORT_CODE"));
                break;
            case "explore_activities":
                map.put(WebConstants.RESERVATION_ID, getIntent().getExtras().getString("CONFIRMATION_NO"));
                map.put("activity-type", getIntent().getExtras().getString("ACTIVITY_TYPE"));
                break;
            case "open_hybrid":
                map.put(WebConstants.ANY_URL, getIntent().getExtras().getString("URL"));
                break;
            case "build_a_band":
                map.put(WebConstants.X_BAND_REQUEST_ID, getIntent().getExtras().getString(WebConstants.X_BAND_REQUEST_ID));
                break;
        }
        if (!map.isEmpty()) {
            this.entryPointDetails.setUrlTokens(map);
        }
        this.entryPointDetails.setEntryPointId(this.entryPoints);
        return this.entryPointDetails;
    }

    private String shipName(Item item) {
        ResAsset sailingAsset;
        ResShip resShip;
        String name;
        if (item != null && (sailingAsset = item.getSailingAsset()) != null && (resShip = sailingAsset.getResShip()) != null && (name = resShip.getName()) != null && name.length() > 0 && !Constants.GUARANTEE_STATEROOM.equalsIgnoreCase(name)) {
            return name.substring(name.indexOf(" ") + 1).toLowerCase();
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void showProgressDialog(boolean show) {
        Bundle extras = getIntent().getExtras();
        Objects.requireNonNull(extras);
        String str = extras.getString("ACTIVITY_TYPE") != null ? String.format("%s.%s", this.entryPoints, getIntent().getExtras().getString("ACTIVITY_TYPE")) : this.entryPoints;
        if (!show) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.end = jCurrentTimeMillis;
            long j = jCurrentTimeMillis - this.start;
            this.loadTimeWeb = j;
            this.atHomeAnalytics.recordPageLoadingWebFlows(str, j, this.error);
        }
        setPageTitle(str);
        super.showProgressDialog(show);
    }

    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void handleErrorFlow(String correlationId, String description, Integer errorCode, String url) {
        this.error = description;
        super.handleErrorFlow(correlationId, description, errorCode, url);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.WebViewBaseActivity, com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void showConfirmation(Object data) {
        HybridResponse hybridResponse = (HybridResponse) GsonInstrumentation.fromJson(new Gson(), data.toString(), HybridResponse.class);
        Intent intentCreateIntent = ConfirmationActivity.createIntent(getApplicationContext(), hybridResponse.getSuccess().getMessage(), hybridResponse.getSuccess().getType());
        intentCreateIntent.putExtra(WebConstants.CARD_TYPE_ID, getIntent().getIntExtra(WebConstants.CARD_TYPE_ID, -1));
        intentCreateIntent.putExtra(WebConstants.CARD_BUTTON_ACTION_ID, getIntent().getStringExtra(WebConstants.CARD_BUTTON_ACTION_ID));
        intentCreateIntent.putExtra(WebConstants.CARD_TEXT_ACTION_ID, getIntent().getStringExtra(WebConstants.CARD_TEXT_ACTION_ID));
        this.navigator.to(intentCreateIntent).addFlags(33554432).navigate();
        finish();
    }
}
