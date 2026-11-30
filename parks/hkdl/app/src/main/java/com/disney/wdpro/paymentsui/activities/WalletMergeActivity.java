package com.disney.wdpro.paymentsui.activities;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.webkit.WebView;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.payments.models.k;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.model.PluginConfig;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import com.wdpr.ee.wallet.ui.activities.WalletHybridActivity;
import com.wdpr.ee.wallet.ui.plugins.SSOTokenUpdateNotifyPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletHybridSendMessagePlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletHybridTriggerPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletModalSendMessagePlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletModalTriggerPlugin;
import com.wdpr.ee.wallet.ui.plugins.WalletTokenUpdateNotifyPlugin;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import pm.f;
import t30.e;
import v30.c;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u008b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t*\u0001Y\u0018\u0000 c2\u00020\u0001:\u0001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J%\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u0019\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J7\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J7\u0010!\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0014\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001cH\u0016¢\u0006\u0004\b!\u0010 J\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020\u001aH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u001aH\u0016¢\u0006\u0004\b&\u0010$J\u001f\u0010\u0015\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u0015\u0010*J'\u0010-\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010,\u001a\u00020+2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b/\u0010*J'\u00101\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u00100\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b1\u00102J'\u00104\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u00103\u001a\u00020+2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b4\u0010.J7\u00108\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u00020+2\u0006\u00106\u001a\u00020+2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b8\u00109J/\u0010;\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'2\u0006\u0010:\u001a\u00020+2\u0006\u00107\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001aH\u0016¢\u0006\u0004\b;\u0010<R\u0016\u0010=\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010?\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010>R\u0016\u0010@\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010C\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010M\u001a\u00020L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0016\u0010O\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010AR$\u0010Q\u001a\u0004\u0018\u00010P8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u0018\u0010W\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\"\u0010]\u001a\u00020\\8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`\"\u0004\ba\u0010b¨\u0006e"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/WalletMergeActivity;", "Lcom/wdpr/ee/wallet/ui/activities/WalletHybridActivity;", "<init>", "()V", "", "agreedToConsent", "", "g2", "(Z)V", "f2", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "listToUpdate", "", "o2", "(Ljava/util/List;)Ljava/util/List;", "n2", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "S1", "onBackPressed", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "", "stateTitle", "", "", "contextDataMap", "onReceivedTrackActionData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackStateData", "commandParameters", "didReceiveClose", "(Ljava/lang/String;)V", "webErrorMessage", "didReceiveError", "Landroid/webkit/WebView;", "webView", "url", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", "errorCode", "description", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "reloadAttempted", "Z", "loadedSuccessfully", "TAG", "Ljava/lang/String;", "Lap/a;", "decryptionHandler", "Lap/a;", "i2", "()Lap/a;", "setDecryptionHandler", "(Lap/a;)V", "Lv30/c;", "viewModel", "Lv30/c;", "Ln30/a;", "displayStyle", "Ln30/a;", "walletJwt", "Ls30/a;", "aService", "Ls30/a;", "getAService$dpay_ui_release", "()Ls30/a;", "l2", "(Ls30/a;)V", "mBound", "Ljava/lang/Boolean;", "com/disney/wdpro/paymentsui/activities/WalletMergeActivity$b", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/activities/WalletMergeActivity$b;", "Lcom/disney/wdpro/payments/models/k;", "env", "Lcom/disney/wdpro/payments/models/k;", "j2", "()Lcom/disney/wdpro/payments/models/k;", "setEnv", "(Lcom/disney/wdpro/payments/models/k;)V", "Companion", "a", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nWalletMergeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletMergeActivity.kt\ncom/disney/wdpro/paymentsui/activities/WalletMergeActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n1#2:397\n*E\n"})
public final class WalletMergeActivity extends WalletHybridActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private s30.a aService;

    @Inject
    public ap.a decryptionHandler;
    private boolean loadedSuccessfully;
    private boolean reloadAttempted;
    private c viewModel;
    private String TAG = "WalletMergeActivity";
    private n30.a displayStyle = n30.a.HYPERION;
    private String walletJwt = "";
    private Boolean mBound = Boolean.FALSE;
    private final b dpayAnalyticsConnection = new b();

    /* JADX INFO: renamed from: com.disney.wdpro.paymentsui.activities.WalletMergeActivity$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J?\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/WalletMergeActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "jwt", "", "hasProvidedConsent", "Ln30/a;", "displayStyle", "Ljava/lang/Class;", "Ls30/a;", "analyticsService", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;ZLn30/a;Ljava/lang/Class;)Landroid/content/Intent;", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        public final Intent a(Context context, String jwt, boolean hasProvidedConsent, n30.a displayStyle, Class<s30.a> analyticsService) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(jwt, "jwt");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intent intent = new Intent(context, (Class<?>) WalletMergeActivity.class);
            intent.putExtra("WALLET_JWT", jwt);
            intent.putExtra("providedConsent", hasProvidedConsent);
            intent.putExtra("displayStlye", displayStyle);
            intent.putExtra("clientInterface", analyticsService);
            intent.setFlags(67108864);
            return intent;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"com/disney/wdpro/paymentsui/activities/WalletMergeActivity$b", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "className", "Landroid/os/IBinder;", "service", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "arg0", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "dpay-ui_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class b implements ServiceConnection {
        b() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            WalletMergeActivity.this.l2(((s30.a.BinderC0072a) service).getThis$0());
            WalletMergeActivity.this.mBound = Boolean.TRUE;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName arg0) {
            Intrinsics.checkNotNullParameter(arg0, "arg0");
            WalletMergeActivity.this.mBound = Boolean.FALSE;
        }
    }

    private final void f2() {
        PageEventsPlugin plugin = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("PageEventsPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin");
        plugin.setPageEventsPluginListener((PageEventsPlugin.PageEventsPluginListener) null);
        WebViewLifecyclePlugin plugin2 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("WebViewLifecyclePlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin");
        plugin2.setWebViewLifecyclePluginListener((WebViewLifecyclePluginListener) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void g2(boolean agreedToConsent) {
        f2();
        e eVar = e.INSTANCE;
        eVar.l0(false);
        eVar.m0(true);
        Intent intent = new Intent();
        intent.putExtra("hasProvidedConsent", agreedToConsent);
        setResult(828, intent);
        finish();
    }

    private final void n2() {
        j2();
        throw null;
    }

    private final List<PluginConfig> o2(List<PluginConfig> listToUpdate) {
        PluginConfig pluginConfig = new PluginConfig();
        PluginConfig pluginConfig2 = new PluginConfig();
        PluginConfig pluginConfig3 = new PluginConfig();
        PluginConfig pluginConfig4 = new PluginConfig();
        pluginConfig.setId("WalletModalSendMessagePlugin");
        pluginConfig2.setId("WalletModalTriggerPlugin");
        pluginConfig3.setId("WalletHybridSendMessagePlugin");
        pluginConfig4.setId("WalletHybridTriggerPlugin");
        listToUpdate.add(pluginConfig);
        listToUpdate.add(pluginConfig2);
        listToUpdate.add(pluginConfig3);
        listToUpdate.add(pluginConfig4);
        return listToUpdate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void S1() {
        byte[] bytes = i2().b("dpay_wallet_merge_config.bin").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        yk0.a aVar = (yk0.a) GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bytes))), yk0.a.class);
        List plugins = aVar.e.getPlugins();
        Intrinsics.checkNotNullExpressionValue(plugins, "getPlugins(...)");
        aVar.e.setPlugins(o2(plugins));
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, aVar.e, CollectionsKt.listOf(new Class[]{SSOTokenUpdateNotifyPlugin.class, WalletTokenUpdateNotifyPlugin.class, WalletModalSendMessagePlugin.class, WalletModalTriggerPlugin.class, WalletHybridSendMessagePlugin.class, WalletHybridTriggerPlugin.class, WebViewLifecyclePlugin.class}), CollectionsKt.emptyList());
        ((WalletHybridActivity) this).mHybridCoordinator = hybridCoordinatorMakeCoordinator;
        SSOTokenUpdateNotifyPlugin plugin = hybridCoordinatorMakeCoordinator.getPlugin("SSOTokenUpdateNotifyPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.wdpr.ee.wallet.ui.plugins.SSOTokenUpdateNotifyPlugin");
        ((WalletHybridActivity) this).mSSOTokenUpdateNotifyPlugin = plugin;
        WalletTokenUpdateNotifyPlugin plugin2 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("WalletTokenUpdateNotifyPlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.wdpr.ee.wallet.ui.plugins.WalletTokenUpdateNotifyPlugin");
        ((WalletHybridActivity) this).mWalletTokenUpdateNotifyPlugin = plugin2;
        T1(((WalletHybridActivity) this).mHybridCoordinator);
        PageEventsPlugin plugin3 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("PageEventsPlugin");
        Intrinsics.checkNotNull(plugin3, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin");
        plugin3.setPageEventsPluginListener(this);
        WebViewLifecyclePlugin plugin4 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("WebViewLifecyclePlugin");
        Intrinsics.checkNotNull(plugin4, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin");
        plugin4.setWebViewLifecyclePluginListener(this);
        getSupportFragmentManager().r().v(f.activity_wallet_ui_frame_layout, ((WalletHybridActivity) this).mHybridCoordinator.getHybridFragment()).k();
        SSOTokenUpdateNotifyPlugin plugin5 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("SSOTokenUpdateNotifyPlugin");
        Intrinsics.checkNotNull(plugin5, "null cannot be cast to non-null type com.wdpr.ee.wallet.ui.plugins.SSOTokenUpdateNotifyPlugin");
        ((WalletHybridActivity) this).mSSOTokenUpdateNotifyPlugin = plugin5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void didReceiveClose(String commandParameters) {
        Intrinsics.checkNotNullParameter(commandParameters, "commandParameters");
        if (StringsKt.contains$default(commandParameters, "wallet-consent-no", false, 2, (Object) null)) {
            g2(false);
            return;
        }
        if (StringsKt.contains$default(commandParameters, "wallet-consent-yes", false, 2, (Object) null)) {
            g2(true);
            return;
        }
        e eVar = e.INSTANCE;
        if (eVar.L()) {
            g2(false);
            return;
        }
        f2();
        eVar.j0(true);
        finish();
    }

    public void didReceiveError(String webErrorMessage) {
        Intrinsics.checkNotNullParameter(webErrorMessage, "webErrorMessage");
        LogInstrumentation.e(this.TAG, "WebViewLifecyclePluginListener.didReceiveError(): webErrorMessage is " + webErrorMessage);
        c cVar = this.viewModel;
        if (cVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            cVar = null;
        }
        cVar.T0().postValue(Boolean.FALSE);
        if (!this.reloadAttempted && (StringsKt.contains$default(webErrorMessage, "auth_cookie_expired", false, 2, (Object) null) || StringsKt.contains$default(webErrorMessage, "WALLET_JWT_EXPIRED", false, 2, (Object) null))) {
            this.reloadAttempted = true;
            ((WalletHybridActivity) this).mWalletTokenUpdateNotifyPlugin.a(this.walletJwt);
            ((WalletHybridActivity) this).mSSOTokenUpdateNotifyPlugin.a(e.INSTANCE.k());
            return;
        }
        e eVar = e.INSTANCE;
        eVar.l0(true);
        if (StringsKt.contains$default(webErrorMessage, "auth_cookie_expired", false, 2, (Object) null) || StringsKt.contains$default(webErrorMessage, "WALLET_JWT_EXPIRED", false, 2, (Object) null)) {
            eVar.d0(true);
            eVar.e0(webErrorMessage);
            g2(false);
        }
    }

    public final ap.a i2() {
        ap.a aVar = this.decryptionHandler;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("decryptionHandler");
        return null;
    }

    public final k j2() {
        Intrinsics.throwUninitializedPropertyAccessException("env");
        return null;
    }

    public final void l2(s30.a aVar) {
        this.aService = aVar;
    }

    public void onBackPressed() {
        e eVar = e.INSTANCE;
        if (eVar.L()) {
            g2(false);
        } else {
            eVar.j0(true);
            super/*androidx.activity.s*/.onBackPressed();
        }
    }

    public void onCancel(WebView webView, int cancelType, String url) {
        String str;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        if (cancelType != 3001) {
            str = cancelType != 3002 ? "" : "Blocked";
        } else {
            str = "Navigation";
        }
        LogInstrumentation.e(this.TAG, "WebViewLifecyclePluginListener.onCancel(): Cancelled because of " + str + ", URL is " + url);
        g2(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        getWindow().setFlags(8192, 8192);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((o30.b) application).a();
        throw null;
    }

    public void onError(WebView webView, int errorType, int errorCode, String description, String url) {
        String str;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        if (errorType != 4001) {
            str = errorType != 4002 ? "" : "Status Code";
        } else {
            str = "System";
        }
        LogInstrumentation.e(this.TAG, "WebViewLifecyclePluginListener.onError() Type: " + str + ", Error Code: " + errorCode + ", Description: " + description + ", URL : " + url);
        e.INSTANCE.l0(true);
    }

    public void onFinish(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        LogInstrumentation.d(this.TAG, "WebViewLifecyclePluginListener.onFinish(): URL is " + url);
    }

    public void onLoading(WebView webView, int progressValue, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        if (progressValue >= 100) {
            c cVar = this.viewModel;
            if (cVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                cVar = null;
            }
            cVar.T0().postValue(Boolean.FALSE);
        }
        LogInstrumentation.d(this.TAG, "WebViewLifecyclePluginListener.onLoading(): Progress is " + progressValue + ", URL : " + url);
    }

    public void onReady(WebView webView, String jsonResponse, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(jsonResponse, "\"walletApplicationReady\"") && !this.loadedSuccessfully) {
            this.loadedSuccessfully = true;
            ((WalletHybridActivity) this).mWalletTokenUpdateNotifyPlugin.a(this.walletJwt);
            Z1(e.INSTANCE.k());
        }
        LogInstrumentation.d(this.TAG, "WebViewLifecyclePluginListener.onReady(): JSON Response: is " + jsonResponse + ", URL is " + url);
    }

    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        s30.a aVar = this.aService;
        if (aVar != null) {
            aVar.a(stateTitle, contextDataMap);
        }
    }

    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        s30.a aVar = this.aService;
        if (aVar != null) {
            aVar.c(stateTitle);
        }
    }

    protected void onStart() {
        super.onStart();
        n2();
    }

    public void onTimeout(WebView webView, int timeoutType, String description, String url) {
        String str;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        if (timeoutType != 2002) {
            str = timeoutType != 5001 ? "" : "Page Ready Timed-out";
        } else {
            str = "WebView Finish Timed-out";
        }
        LogInstrumentation.e(this.TAG, "WebViewLifecyclePluginListener.onTimeout() Time : " + str + ", Description : " + description + ", URL : " + url);
        e.INSTANCE.l0(true);
    }

    public void onStart(WebView webView, String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        LogInstrumentation.d(this.TAG, "WebViewLifecyclePluginListener.onStart(): url is " + url);
    }
}
