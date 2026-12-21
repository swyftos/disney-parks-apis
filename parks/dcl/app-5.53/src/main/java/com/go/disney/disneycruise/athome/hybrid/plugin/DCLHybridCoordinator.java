package com.go.disney.disneycruise.athome.hybrid.plugin;

import android.content.Context;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.go.disney.disneycruise.R$raw;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.utils.AtHomeAnalytics;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.util.ApiHeaderProvider;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.cookie.CookiePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class DCLHybridCoordinator {
    private ApiHeaderProvider apiHeaderProvider;
    private AtHomeAnalytics atHomeAnalytics;
    private final AtHomeConfigPreference atHomeConfigPreference;
    private AuthenticationManager authenticationManager;
    private Context context;
    private HybridCoordinator coordinator;
    private InputStream raw;
    private Settings settings;

    public DCLHybridCoordinator(Context context, Settings settings, AuthenticationManager authenticationManager, ApiHeaderProvider apiHeaderProvider, AtHomeAnalytics atHomeAnalytics, AtHomeConfigPreference atHomeConfigPreference) {
        this.context = context;
        this.authenticationManager = authenticationManager;
        this.apiHeaderProvider = apiHeaderProvider;
        this.settings = settings;
        this.atHomeAnalytics = atHomeAnalytics;
        this.atHomeConfigPreference = atHomeConfigPreference;
    }

    public HybridCoordinator getHybridCoordinator() {
        if (this.coordinator == null) {
            this.coordinator = HybridFactory.makeCoordinator(this.context, getHybridWebConfig(), getPluginClasses(), setCookies());
        }
        return this.coordinator;
    }

    private List<HttpCookie> setCookies() {
        CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: com.go.disney.disneycruise.athome.hybrid.plugin.DCLHybridCoordinator$$ExternalSyntheticLambda0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                CookieManager.getInstance().flush();
            }
        });
        CookieManager.getInstance().flush();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpCookie(WebConstants.SWID, this.authenticationManager.getUserSwid()));
        arrayList.add(new HttpCookie(WebConstants.CONVERSATION_ID_KEY, this.apiHeaderProvider.getConversationId()));
        arrayList.add(new HttpCookie(WebConstants.CORRELATION_ID_KEY, this.apiHeaderProvider.getCorrelationId()));
        return arrayList;
    }

    private List<Class<? extends Plugin>> getPluginClasses() {
        return Arrays.asList(PageEventsPlugin.class, CookiePlugin.class, DCLAtHomeHybridPlugin.class, CustomPluginBuildABand.class);
    }

    private HybridWebConfig getHybridWebConfig() {
        HybridWebConfig hybridWebConfigProd;
        this.raw = this.context.getApplicationContext().getResources().openRawResource(R$raw.hybridconfig);
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.raw));
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = bufferedReader.read();
                if (i == -1) {
                    break;
                }
                sb.append((char) i);
            }
            DclHybridWebConfigEnvironments dclHybridWebConfigEnvironments = (DclHybridWebConfigEnvironments) GsonInstrumentation.fromJson(new Gson(), sb.toString(), DclHybridWebConfigEnvironments.class);
            if (this.settings.getEnvironmentName() == null || this.settings.getEnvironmentName().isEmpty()) {
                hybridWebConfigProd = null;
            } else if (this.settings.getEnvironmentName().equalsIgnoreCase(this.context.getResources().getString(R$string.environment_latest_title))) {
                hybridWebConfigProd = dclHybridWebConfigEnvironments.getHybridWebConfigLatest();
            } else if (this.settings.getEnvironmentName().equalsIgnoreCase(this.context.getResources().getString(R$string.environment_stage_title))) {
                hybridWebConfigProd = dclHybridWebConfigEnvironments.getHybridWebConfigStage();
            } else {
                hybridWebConfigProd = dclHybridWebConfigEnvironments.getHybridWebConfigProd();
            }
            setUrlFromSetting(hybridWebConfigProd);
            return hybridWebConfigProd;
        } catch (Exception e) {
            this.atHomeAnalytics.recordHandledException(e);
            e.printStackTrace();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0085 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0020 A[SYNTHETIC] */
    private void setUrlFromSetting(HybridWebConfig hybridWebConfig) {
        if (this.atHomeConfigPreference.getDiningWaitlistHybridUrl() == null && this.atHomeConfigPreference.getPrepaidGratuitiesHybridUrl() == null && this.atHomeConfigPreference.getSpecialRequestHybridUrl() == null) {
            return;
        }
        for (EntryPointsConfig entryPointsConfig : hybridWebConfig.getEntryPoints()) {
            String id = entryPointsConfig.getId();
            id.getClass();
            switch (id) {
                case "prepaid_gratuity":
                    if (this.atHomeConfigPreference.getPrepaidGratuitiesHybridUrl() != null) {
                        entryPointsConfig.setStartUrl(this.atHomeConfigPreference.getPrepaidGratuitiesHybridUrl());
                        break;
                    } else {
                        if (this.atHomeConfigPreference.getSpecialRequestHybridUrl() == null) {
                            entryPointsConfig.setStartUrl(this.atHomeConfigPreference.getSpecialRequestHybridUrl());
                        }
                        break;
                    }
                    break;
                case "dining":
                case "dining_legacy":
                    if (this.atHomeConfigPreference.getDiningWaitlistHybridUrl() != null) {
                        entryPointsConfig.setStartUrl(this.atHomeConfigPreference.getDiningWaitlistHybridUrl());
                        break;
                    } else {
                        if (this.atHomeConfigPreference.getPrepaidGratuitiesHybridUrl() != null) {
                            entryPointsConfig.setStartUrl(this.atHomeConfigPreference.getPrepaidGratuitiesHybridUrl());
                        } else if (this.atHomeConfigPreference.getSpecialRequestHybridUrl() == null) {
                            entryPointsConfig.setStartUrl(this.atHomeConfigPreference.getSpecialRequestHybridUrl());
                        }
                        break;
                    }
                    break;
                case "special_request":
                    if (this.atHomeConfigPreference.getSpecialRequestHybridUrl() == null) {
                        break;
                    } else {
                        entryPointsConfig.setStartUrl(this.atHomeConfigPreference.getSpecialRequestHybridUrl());
                        break;
                    }
                    break;
            }
        }
    }

    public String getCookieByName(String type) {
        HybridCoordinator hybridCoordinator = this.coordinator;
        String value = "";
        if (hybridCoordinator != null && hybridCoordinator.getCookiePlugin().getCookies() != null) {
            for (HttpCookie httpCookie : this.coordinator.getCookiePlugin().getCookies()) {
                if (httpCookie.getName().equals(type)) {
                    value = httpCookie.getValue();
                }
            }
        }
        return value;
    }
}
