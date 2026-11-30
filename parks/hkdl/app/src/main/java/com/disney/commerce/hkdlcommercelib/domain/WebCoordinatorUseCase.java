package com.disney.commerce.hkdlcommercelib.domain;

import android.content.Context;
import android.webkit.WebView;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.domain.entity.WebCoordinatorConfig;
import com.disney.commerce.hkdlcommercelib.domain.entity.WebCoordinatorEntryPoint;
import com.disney.commerce.hkdlcommercelib.domain.entity.WebCoordinatorPlugin;
import com.disney.hkdlcore.constants.NetworkConstant;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlprofile.data.datasource.LocalLoginTokenDataSource;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import java.net.HttpCookie;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0003H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/domain/WebCoordinatorUseCase;", C4Constants.LogDomain.DEFAULT, "applicationContext", "Landroid/content/Context;", "profileSessionUseCase", "Lcom/disney/commerce/hkdlcommercelib/domain/ProfileSessionUseCase;", "<init>", "(Landroid/content/Context;Lcom/disney/commerce/hkdlcommercelib/domain/ProfileSessionUseCase;)V", "getMACardHybridWebConfig", "Lcom/wdpr/ee/ra/rahybrid/model/HybridWebConfig;", "context", "getCookie", C4Constants.LogDomain.DEFAULT, "Ljava/net/HttpCookie;", "setLocalStorageWithA2SAccessToken", C4Constants.LogDomain.DEFAULT, "webView", "Landroid/webkit/WebView;", "getProfileBaseUrl", C4Constants.LogDomain.DEFAULT, "getMaCardUrl", "getMACardConfig", "Lcom/disney/commerce/hkdlcommercelib/domain/entity/WebCoordinatorConfig;", "startUrl", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
public final class WebCoordinatorUseCase {
    public static final String KEY_LOCAL_STORAGE_A2S_ACCESS_TOKEN = "a2sAccessToken";
    private final Context applicationContext;
    private final ProfileSessionUseCase profileSessionUseCase;
    public static final int $stable = 8;

    @Inject
    public WebCoordinatorUseCase(Context context, ProfileSessionUseCase profileSessionUseCase) {
        Intrinsics.checkNotNullParameter(context, "applicationContext");
        Intrinsics.checkNotNullParameter(profileSessionUseCase, "profileSessionUseCase");
        this.applicationContext = context;
        this.profileSessionUseCase = profileSessionUseCase;
    }

    private final WebCoordinatorConfig getMACardConfig(String startUrl) {
        return new WebCoordinatorConfig("manage-ma-card-webview", CollectionsKt.listOf(new WebCoordinatorPlugin("HKDLLoginPlugin")), CollectionsKt.listOf(new WebCoordinatorEntryPoint("Checkout", startUrl, 20, 25)));
    }

    private final String getMaCardUrl(Context context) {
        return getProfileBaseUrl() + ViewKt.localize(context, "ma.link.change_ma.url");
    }

    private final String getProfileBaseUrl() {
        return this.profileSessionUseCase.getProfileBaseWebUrl();
    }

    public final List<HttpCookie> getCookie() {
        ArrayList arrayList = new ArrayList();
        if (this.profileSessionUseCase.getSessionToken() != null) {
            HttpCookie httpCookie = new HttpCookie(NetworkConstant.COOKIES_KEY__P, this.profileSessionUseCase.getSessionToken());
            httpCookie.setHttpOnly(true);
            httpCookie.setSecure(true);
            arrayList.add(httpCookie);
        }
        HttpCookie httpCookie2 = new HttpCookie("use_hybrid_navigation_bar", "0");
        httpCookie2.setHttpOnly(true);
        httpCookie2.setSecure(true);
        arrayList.add(httpCookie2);
        return CollectionsKt.toList(arrayList);
    }

    public final HybridWebConfig getMACardHybridWebConfig(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Gson gson = new Gson();
        Object objFromJson = GsonInstrumentation.fromJson(gson, GsonInstrumentation.toJson(gson, getMACardConfig(getMaCardUrl(context))), HybridWebConfig.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (HybridWebConfig) objFromJson;
    }

    public final void setLocalStorageWithA2SAccessToken(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        String profileA2SAccessToken = LocalLoginTokenDataSource.Companion.getProfileA2SAccessToken(this.applicationContext);
        if (profileA2SAccessToken == null || !(!StringsKt.isBlank(profileA2SAccessToken))) {
            return;
        }
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.evaluateJavascript("window.localStorage.setItem('a2sAccessToken','" + profileA2SAccessToken + "')", null);
    }
}
