package com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebView;
import androidx.fragment.app.r;
import bp.b0;
import com.disney.id.android.OneIDSCALPController;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.custom_views.SnowballHeader;
import com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.c;
import com.disney.wdpro.commons.f;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.profile_ui.ProfileNavEntriesBuilderProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationResponse;
import com.disney.wdpro.support.radial_spinner.VistaRadialLoader;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.squareup.otto.Subscribe;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.model.HybridWebConfig;
import com.wdpr.ee.ra.rahybrid.plugin.print.PrintPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Calendar;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import zm.d;
import zm.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u0096\u00012\u00020\u00012\u00020\u0002:\u0002\u0097\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\n\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\u0004J-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J)\u0010%\u001a\u00020\u00052\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\r\u0010*\u001a\u00020)¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0005¢\u0006\u0004\b,\u0010\u0004J\r\u0010-\u001a\u00020)¢\u0006\u0004\b-\u0010+J\r\u0010.\u001a\u00020\u0005¢\u0006\u0004\b.\u0010\u0004J\u000f\u0010/\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u0010\u0004J\u0017\u00102\u001a\u00020\u00052\u0006\u00101\u001a\u000200H\u0007¢\u0006\u0004\b2\u00103J\u0015\u00105\u001a\u00020\u00052\u0006\u00104\u001a\u00020)¢\u0006\u0004\b5\u00106J1\u0010;\u001a\u00020\u00052\b\u00107\u001a\u0004\u0018\u00010\u001c2\u0006\u00108\u001a\u00020)2\u0006\u00109\u001a\u00020 2\u0006\u0010:\u001a\u00020)H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0005H\u0016¢\u0006\u0004\b=\u0010\u0004J\u000f\u0010>\u001a\u00020\u0005H\u0016¢\u0006\u0004\b>\u0010\u0004J\u000f\u0010?\u001a\u00020\u0005H\u0016¢\u0006\u0004\b?\u0010\u0004J\u0017\u0010B\u001a\u00020\u00052\u0006\u0010A\u001a\u00020@H\u0007¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020\u0005¢\u0006\u0004\bD\u0010\u0004J\r\u0010E\u001a\u00020\u0005¢\u0006\u0004\bE\u0010\u0004J\u0017\u0010G\u001a\u00020\u00052\u0006\u0010A\u001a\u00020FH\u0007¢\u0006\u0004\bG\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010L\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0018\u0010T\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010JR\u0018\u0010V\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010[\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u0018\u0010^\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR\u0018\u0010e\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010JR\u0018\u0010g\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR \u0010k\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010j\u0018\u00010i8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010m\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010dR\"\u0010o\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\u0018\u0010v\u001a\u0004\u0018\u00010u8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010wR\u0018\u0010y\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0014\u0010|\u001a\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b{\u0010+R&\u0010~\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u0085\u0001\u001a\u00030\u0084\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0086\u0001\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001\"\u0006\b\u0089\u0001\u0010\u008a\u0001R*\u0010\u008c\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0013\u0010\u0093\u0001\u001a\u00020)8F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010+R\u0013\u0010\u0095\u0001\u001a\u00020)8F¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010+¨\u0006\u0098\u0001"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutFragment;", "Lcom/disney/wdpro/commons/f;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f$c;", "<init>", "()V", "", "C2", "p2", "z2", "A2", "r2", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onActivityCreated", "(Landroid/os/Bundle;)V", "onCreate", "Landroid/content/Context;", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "onAttach", "(Landroid/content/Context;)V", "onDetach", "", "getAnalyticsPageName", "()Ljava/lang/String;", OneIDSCALPController.USE_VERSION_2, "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onResume", "onPause", "", "q2", "()Z", "F2", "E2", "sendBackButtonEvent", "onDestroy", "Lgo/a$c;", "responseEvent", "handleUserAffiliationsResponse", "(Lgo/a$c;)V", "isLoggedIn", "B2", "(Z)V", "url", "showLoader", "progressValue", "onFinishedCalled", "k2", "(Ljava/lang/String;ZIZ)V", "finish", "onBackPressed", "K", "Lgo/a$a;", "event", "onFetchJwtToken", "(Lgo/a$a;)V", "dismiss", "D2", "Lcom/disney/wdpro/commons/monitor/v$c;", "onNetworkReachabilityEvent", "(Lcom/disney/wdpro/commons/monitor/v$c;)V", "startUrl", "Ljava/lang/String;", "Landroid/webkit/WebView;", "webView", "Landroid/webkit/WebView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "universalCheckoutHelper", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/utils/f;", "ucConfiguration", "Ljava/util/Calendar;", "systemTime", "Ljava/util/Calendar;", "Lbo/a;", "analyticsConfiguration", "Lbo/a;", "loaderContainer", "Landroid/view/View;", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "loader", "Lcom/disney/wdpro/support/radial_spinner/VistaRadialLoader;", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/custom_views/SnowballHeader;", "parkHeader", "Lcom/disney/wdpro/commerce_hybrid_ui/universal_checkout/custom_views/SnowballHeader;", "loadCheckoutAfterResidencyCheck", "Z", "customHelpPhoneNumberType", "Lho/b;", "ticketOrder", "Lho/b;", "", "", "items", "Ljava/util/List;", "isFirstLoad", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/commons/monitor/v;", "getReachabilityMonitor", "()Lcom/disney/wdpro/commons/monitor/v;", "setReachabilityMonitor", "(Lcom/disney/wdpro/commons/monitor/v;)V", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "profileNavEntriesBuilderProvider", "Lcom/disney/wdpro/profile_ui/ProfileNavEntriesBuilderProvider;", "Lbo/b;", "universalCheckoutAnalyticsManager", "Lbo/b;", "y2", "isOrionFlow", "Lgo/a;", "universalCheckoutDataManager", "Lgo/a;", "u2", "()Lgo/a;", "setUniversalCheckoutDataManager", "(Lgo/a;)V", "Lin/c;", "commerceHybridConfiguration", "Lin/c;", "s2", "()Lin/c;", "setCommerceHybridConfiguration", "(Lin/c;)V", "Lkn/a;", "globalResourceManager", "Lkn/a;", "t2", "()Lkn/a;", "setGlobalResourceManager", "(Lkn/a;)V", "w2", "isConfirmationLoaded", "x2", "isModalOpened", "Companion", "a", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class UniversalCheckoutFragment extends f implements com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c {
    private bo.a analyticsConfiguration;
    private HybridCoordinator coordinator;
    private String customHelpPhoneNumberType;
    private boolean isFirstLoad = true;
    private List<Object> items;
    private boolean loadCheckoutAfterResidencyCheck;
    private VistaRadialLoader loader;
    private View loaderContainer;
    private SnowballHeader parkHeader;
    private ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider;

    @Inject
    public v reachabilityMonitor;
    private String startUrl;
    private Calendar systemTime;
    private ho.b ticketOrder;
    private String ucConfiguration;
    private bo.b universalCheckoutAnalyticsManager;
    private com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f universalCheckoutHelper;
    private WebView webView;

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"com/disney/wdpro/commerce_hybrid_ui/universal_checkout/fragments/UniversalCheckoutFragment$b", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "", "onSuccess", "()Z", "onError", "onCancel", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements LightBoxCallbacks {
        b() {
        }

        public boolean onCancel() {
            UniversalCheckoutFragment.this.finish();
            return true;
        }

        public boolean onError() {
            return false;
        }

        public boolean onSuccess() {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    private final void A2() {
        LightBoxNavigationEntry lightBoxNavigationEntryBuild;
        LightBoxNavigationEntry.Builder builderWithCallbacks;
        ProfileNavEntriesBuilderProvider profileNavEntriesBuilderProvider = this.profileNavEntriesBuilderProvider;
        if (profileNavEntriesBuilderProvider != null) {
            r rVarRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
            LightBoxNavigationEntry.Builder navigationEntryForSecondarySignIn = profileNavEntriesBuilderProvider.getNavigationEntryForSecondarySignIn(rVarRequireActivity);
            if (navigationEntryForSecondarySignIn == null || (builderWithCallbacks = navigationEntryForSecondarySignIn.withCallbacks(new b())) == null) {
                lightBoxNavigationEntryBuild = null;
            } else {
                lightBoxNavigationEntryBuild = builderWithCallbacks.build();
            }
        } else {
            lightBoxNavigationEntryBuild = null;
        }
        navigate(null, lightBoxNavigationEntryBuild);
    }

    private final void C2() {
        try {
            r2();
            if (this.ticketOrder != null) {
                Gson gson = new Gson();
                JsonObject asJsonObject = gson.toJsonTree(this.ticketOrder).getAsJsonObject();
                this.items = (List) GsonInstrumentation.fromJson(gson, asJsonObject.getAsJsonArray("items"), new TypeToken<List<Object>>() { // from class: com.disney.wdpro.commerce_hybrid_ui.universal_checkout.fragments.UniversalCheckoutFragment$removeItemsElement$1
                }.getType());
                asJsonObject.remove("items");
                String strEncode = URLEncoder.encode(GsonInstrumentation.toJson(gson, asJsonObject), "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                this.ucConfiguration = StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    private final void p2() {
        try {
            r2();
            if (this.ticketOrder != null) {
                Gson gson = new Gson();
                JsonObject asJsonObject = gson.toJsonTree(this.ticketOrder).getAsJsonObject();
                asJsonObject.addProperty("requestType", "native-items");
                String strEncode = URLEncoder.encode(GsonInstrumentation.toJson(gson, asJsonObject), "UTF-8");
                Intrinsics.checkNotNullExpressionValue(strEncode, "encode(...)");
                this.ucConfiguration = StringsKt.replace$default(strEncode, "+", "%20", false, 4, (Object) null);
                this.ticketOrder = null;
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    private final void r2() {
        if (com.google.common.base.v.b(this.ucConfiguration)) {
            return;
        }
        try {
            String str = this.ucConfiguration;
            Intrinsics.checkNotNull(str);
            this.ticketOrder = (ho.b) GsonInstrumentation.fromJson(new Gson(), URLDecoder.decode(StringsKt.replace$default(str, "%20", "+", false, 4, (Object) null), "UTF-8"), ho.b.class);
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
    }

    private final boolean y2() {
        r2();
        ho.b bVar = this.ticketOrder;
        if (bVar == null) {
            return false;
        }
        Intrinsics.checkNotNull(bVar);
        bVar.a();
        return false;
    }

    private final void z2() {
        if (this.webView == null) {
            if (this.loadCheckoutAfterResidencyCheck) {
                if (y2()) {
                    C2();
                    p2();
                }
                v2();
            }
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            this.webView = hybridCoordinator.getHybridFragment().webView;
            if (b0.INSTANCE.a()) {
                if (!this.authenticationManager.isUserAuthenticated() || (!this.authenticationManager.getTrustLevel().isHigh() && !y2())) {
                    A2();
                    return;
                }
                com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
                Intrinsics.checkNotNull(fVar);
                fVar.s();
                return;
            }
            com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar2 = this.universalCheckoutHelper;
            if (fVar2 != null) {
                Intrinsics.checkNotNull(fVar2);
                fVar2.f(null, false);
                com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar3 = this.universalCheckoutHelper;
                Intrinsics.checkNotNull(fVar3);
                fVar3.m();
            }
        }
    }

    public final void B2(boolean isLoggedIn) {
        if (isLoggedIn) {
            u2();
            throw null;
        }
        VistaRadialLoader vistaRadialLoader = this.loader;
        if (vistaRadialLoader != null) {
            vistaRadialLoader.stop();
        }
        View view = this.loaderContainer;
        if (view != null) {
            view.setVisibility(8);
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.k0(true);
        }
    }

    public final void D2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.c0();
        }
    }

    public final boolean E2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        return fVar != null && fVar.getShouldShowDismissModal();
    }

    public final void F2() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.goBack();
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void K() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar;
        if (this.items == null || (fVar = this.universalCheckoutHelper) == null) {
            return;
        }
        fVar.d0(GsonInstrumentation.toJson(new Gson(), this.items));
    }

    public final void dismiss() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        if (fVar != null) {
            fVar.dismiss();
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar2 = this.universalCheckoutHelper;
        if (fVar2 != null) {
            fVar2.e0(false);
        }
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void finish() {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    public final v getReachabilityMonitor() {
        v vVar = this.reachabilityMonitor;
        if (vVar != null) {
            return vVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("reachabilityMonitor");
        return null;
    }

    @Subscribe
    public final void handleUserAffiliationsResponse(go.a.c responseEvent) {
        Intrinsics.checkNotNullParameter(responseEvent, "responseEvent");
        throw null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void k2(String url, boolean showLoader, int progressValue, boolean onFinishedCalled) {
        if (showLoader) {
            VistaRadialLoader vistaRadialLoader = this.loader;
            if (vistaRadialLoader != null) {
                vistaRadialLoader.B();
            }
            View view = this.loaderContainer;
            if (view != null) {
                view.setVisibility(0);
            }
            SnowballHeader snowballHeader = this.parkHeader;
            if (snowballHeader != null) {
                snowballHeader.setVisibility(0);
                return;
            }
            return;
        }
        VistaRadialLoader vistaRadialLoader2 = this.loader;
        if (vistaRadialLoader2 != null) {
            vistaRadialLoader2.stop();
        }
        View view2 = this.loaderContainer;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        SnowballHeader snowballHeader2 = this.parkHeader;
        if (snowballHeader2 != null) {
            snowballHeader2.setVisibility(8);
        }
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        t2();
        throw null;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1822) {
            if (resultCode != -1 || data == null || !data.hasExtra("ResidencyVerificationResponse")) {
                onBackPressed();
                return;
            }
            ResidencyVerificationResponse serializableExtra = data.getSerializableExtra("ResidencyVerificationResponse");
            bo.b bVar = this.universalCheckoutAnalyticsManager;
            Intrinsics.checkNotNull(bVar);
            Intrinsics.checkNotNull(serializableExtra);
            bVar.a(serializableExtra.getStatus());
            this.loadCheckoutAfterResidencyCheck = true;
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        super.onAttach(context);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.common.di.CommerceHybridComponentProvider");
        ((jn.b) application).a();
        throw null;
    }

    @Override // com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f.c
    public void onBackPressed() {
        r activity = getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            this.ucConfiguration = arguments != null ? arguments.getString("ARG_UC_CONFIGURATION") : null;
            Bundle arguments2 = getArguments();
            this.systemTime = (Calendar) (arguments2 != null ? arguments2.getSerializable("ARG_UC_SYSTEM_TIME") : null);
            Bundle arguments3 = getArguments();
            this.analyticsConfiguration = (bo.a) (arguments3 != null ? arguments3.getSerializable("ARG_UC_ANALYTICS_CONFIGURATION") : null);
            Bundle arguments4 = getArguments();
            this.customHelpPhoneNumberType = arguments4 != null ? arguments4.getString("ARG_UC_CUSTOM_HELP_PHONE_NUMBER_TYPE") : null;
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(e.universal_checkout_fragment, container, false);
        this.loaderContainer = viewInflate.findViewById(d.commerce_hybrid_loader_container);
        this.loader = viewInflate.findViewById(d.commerce_hybrid_loader);
        this.parkHeader = (SnowballHeader) viewInflate.findViewById(d.park_header);
        s2();
        throw null;
    }

    public void onDestroy() {
        if (b0.INSTANCE.a()) {
            c cVar = c.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            cVar.b(cookieManager);
        }
        super.onDestroy();
        WebView webView = this.webView;
        if (webView != null) {
            webView.stopLoading();
        }
    }

    public void onDetach() {
        super.onDetach();
    }

    @Subscribe
    public final void onFetchJwtToken(go.a.C0078a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        u2();
        throw null;
    }

    @Subscribe
    public final void onNetworkReachabilityEvent(v.c event) {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.b() || (fVar = this.universalCheckoutHelper) == null) {
            return;
        }
        fVar.j0();
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
        getReachabilityMonitor().A();
    }

    @Override // com.disney.wdpro.commons.f
    public void onResume() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar;
        super.onResume();
        if (this.coordinator != null && (fVar = this.universalCheckoutHelper) != null) {
            fVar.l0();
        }
        if (this.loadCheckoutAfterResidencyCheck) {
            z2();
            this.loadCheckoutAfterResidencyCheck = false;
        }
    }

    public final boolean q2() {
        String url;
        WebView webView;
        WebView webView2 = this.webView;
        if (webView2 != null && (url = webView2.getUrl()) != null) {
            String str = this.startUrl;
            Intrinsics.checkNotNull(str);
            if (!StringsKt.contains$default(url, str, false, 2, (Object) null) && (webView = this.webView) != null && webView.canGoBack()) {
                return true;
            }
        }
        return false;
    }

    public final in.c s2() {
        Intrinsics.throwUninitializedPropertyAccessException("commerceHybridConfiguration");
        return null;
    }

    public final void sendBackButtonEvent() {
        HybridFragment hybridFragment;
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null || (hybridFragment = hybridCoordinator.getHybridFragment()) == null) {
            return;
        }
        hybridFragment.sendBackButtonEvent();
    }

    public final kn.a t2() {
        Intrinsics.throwUninitializedPropertyAccessException("globalResourceManager");
        return null;
    }

    public final go.a u2() {
        Intrinsics.throwUninitializedPropertyAccessException("universalCheckoutDataManager");
        return null;
    }

    public void v2() {
        List entryPoints;
        EntryPointsConfig entryPointsConfig;
        if (b0.INSTANCE.a()) {
            c cVar = c.INSTANCE;
            CookieManager cookieManager = CookieManager.getInstance();
            Intrinsics.checkNotNullExpressionValue(cookieManager, "getInstance(...)");
            cVar.b(cookieManager);
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar);
        fVar.A(this.ucConfiguration, this.systemTime);
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar2 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar2);
        fVar2.h0(this);
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar3 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar3);
        HybridCoordinator hybridCoordinatorU = fVar3.getCoordinator();
        this.coordinator = hybridCoordinatorU;
        Intrinsics.checkNotNull(hybridCoordinatorU);
        PrintPlugin plugin = hybridCoordinatorU.getPlugin("PrintPlugin");
        if (plugin != null) {
            UniversalCheckoutActivity universalCheckoutActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNull(universalCheckoutActivityRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.commerce_hybrid_ui.universal_checkout.activities.UniversalCheckoutActivity");
            plugin.setPrintContext(universalCheckoutActivityRequireActivity.getOriginalContext());
        }
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar4 = this.universalCheckoutHelper;
        Intrinsics.checkNotNull(fVar4);
        HybridWebConfig hybridWebConfigT = fVar4.getConfig();
        this.startUrl = (hybridWebConfigT == null || (entryPoints = hybridWebConfigT.getEntryPoints()) == null || (entryPointsConfig = (EntryPointsConfig) entryPoints.get(0)) == null) ? null : entryPointsConfig.getStartUrl();
        com.disney.wdpro.aligator.c cVar2 = this.childNavigator;
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        cVar2.v(hybridCoordinator.getHybridFragment()).o(d.hybridfragment).m().navigate();
    }

    public final boolean w2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        return fVar != null && fVar.getIsConfirmationLoaded();
    }

    public final boolean x2() {
        com.disney.wdpro.commerce_hybrid_ui.universal_checkout.utils.f fVar = this.universalCheckoutHelper;
        return fVar != null && fVar.getIsModalOpened();
    }
}
