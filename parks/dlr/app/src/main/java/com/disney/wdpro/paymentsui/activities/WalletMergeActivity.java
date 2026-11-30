package com.disney.wdpro.paymentsui.activities;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.webkit.WebView;
import androidx.lifecycle.v1;
import com.disney.wdpro.payments.models.PaymentsEnvironment;
import com.disney.wdpro.paymentsui.constants.PaymentDisplayType;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.disney.wdpro.paymentsui.di.PaymentsComponentProvider;
import com.disney.wdpro.paymentsui.service.DpayAnalyticsService;
import com.disney.wdpro.paymentsui.utils.CardValidator;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModel;
import com.disney.wdpro.paymentsui.viewmodel.PaymentViewModelFactory;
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
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rm.e0;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u009f\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\b\u0005*\u0001q\u0018\u0000 t2\u00020\u0001:\u0001tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u001f\u0010\r\u001a\u00020\u00062\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0003J\u0019\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J7\u0010$\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010%J7\u0010&\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0004\b&\u0010%J\u0017\u0010(\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u001fH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u001fH\u0016¢\u0006\u0004\b+\u0010)J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\u001a\u0010/J'\u00102\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u00101\u001a\u0002002\u0006\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0004\b4\u0010/J'\u00106\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u00105\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0004\b6\u00107J'\u00109\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u00108\u001a\u0002002\u0006\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0004\b9\u00103J7\u0010=\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u0010:\u001a\u0002002\u0006\u0010;\u001a\u0002002\u0006\u0010<\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0004\b=\u0010>J/\u0010@\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\u0006\u0010?\u001a\u0002002\u0006\u0010<\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001fH\u0016¢\u0006\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010E\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u0016\u0010H\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010IR\"\u0010L\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010S\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010Z\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u0016\u0010a\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010d\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0016\u0010f\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010IR\u0016\u0010g\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010FR\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010hR$\u0010i\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\u0018\u0010o\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0014\u0010r\u001a\u00020q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010s¨\u0006u"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/WalletMergeActivity;", "Lcom/wdpr/ee/wallet/ui/activities/WalletHybridActivity;", "<init>", "()V", "", "agreedToConsent", "", "finishWithMergedCards", "(Z)V", "clearHybridListeners", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "analyticsService", "startAnalyticsService", "(Ljava/lang/Class;)V", "", "Lcom/wdpr/ee/ra/rahybrid/model/PluginConfig;", "listToUpdate", "", "updatePluginList", "(Ljava/util/List;)Ljava/util/List;", "setupWalletConfigurations", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "setupHybridCoordinator", "onBackPressed", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", "", "stateTitle", "", "", "contextDataMap", "onReceivedTrackActionData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackStateData", "commandParameters", "didReceiveClose", "(Ljava/lang/String;)V", "webErrorMessage", "didReceiveError", "Landroid/webkit/WebView;", "webView", "url", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", "errorCode", "description", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "Lrm/e0;", "binding", "Lrm/e0;", "reloadAttempted", "Z", "loadedSuccessfully", "TAG", "Ljava/lang/String;", "mWalletUiEntryPointId", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "env", "Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "getEnv", "()Lcom/disney/wdpro/payments/models/PaymentsEnvironment;", "setEnv", "(Lcom/disney/wdpro/payments/models/PaymentsEnvironment;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "viewModelFactory", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "getViewModelFactory", "()Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModelFactory;)V", "Llm/a;", "decryptionHandler", "Llm/a;", "getDecryptionHandler", "()Llm/a;", "setDecryptionHandler", "(Llm/a;)V", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "viewModel", "Lcom/disney/wdpro/paymentsui/viewmodel/PaymentViewModel;", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "walletJwt", PaymentsConstants.PROVIDED_CONSENT, "Ljava/lang/Class;", "aService", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "getAService$dpay_ui_release", "()Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "setAService$dpay_ui_release", "(Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;)V", "mBound", "Ljava/lang/Boolean;", "com/disney/wdpro/paymentsui/activities/WalletMergeActivity$dpayAnalyticsConnection$1", "dpayAnalyticsConnection", "Lcom/disney/wdpro/paymentsui/activities/WalletMergeActivity$dpayAnalyticsConnection$1;", "Companion", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nWalletMergeActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalletMergeActivity.kt\ncom/disney/wdpro/paymentsui/activities/WalletMergeActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,396:1\n1#2:397\n*E\n"})
public final class WalletMergeActivity extends WalletHybridActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private DpayAnalyticsService aService;

    @Nullable
    private Class<DpayAnalyticsService> analyticsService;
    private e0 binding;

    @Inject
    public lm.a decryptionHandler;

    @Inject
    public PaymentsEnvironment env;
    private boolean loadedSuccessfully;

    @Nullable
    private String mWalletUiEntryPointId;
    private boolean providedConsent;
    private boolean reloadAttempted;
    private PaymentViewModel viewModel;

    @Inject
    public PaymentViewModelFactory viewModelFactory;

    @NotNull
    private String TAG = "WalletMergeActivity";

    @NotNull
    private PaymentDisplayType displayStyle = PaymentDisplayType.HYPERION;

    @NotNull
    private String walletJwt = "";

    @Nullable
    private Boolean mBound = Boolean.FALSE;

    @NotNull
    private final WalletMergeActivity$dpayAnalyticsConnection$1 dpayAnalyticsConnection = new ServiceConnection() { // from class: com.disney.wdpro.paymentsui.activities.WalletMergeActivity$dpayAnalyticsConnection$1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            Intrinsics.checkNotNullParameter(className, "className");
            Intrinsics.checkNotNullParameter(service, "service");
            this.this$0.setAService$dpay_ui_release(((DpayAnalyticsService.DpayAnalyticsBinder) service).getThis$0());
            this.this$0.mBound = Boolean.TRUE;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName arg0) {
            Intrinsics.checkNotNullParameter(arg0, "arg0");
            this.this$0.mBound = Boolean.FALSE;
        }
    };

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/paymentsui/activities/WalletMergeActivity$Companion;", "", "<init>", "()V", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "jwt", "", PaymentsConstants.ACTION_WALLET_CONSENT_AGREE, "", "displayStyle", "Lcom/disney/wdpro/paymentsui/constants/PaymentDisplayType;", "analyticsService", "Ljava/lang/Class;", "Lcom/disney/wdpro/paymentsui/service/DpayAnalyticsService;", "dpay-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent newInstance(@NotNull Context context, @NotNull String jwt, boolean hasProvidedConsent, @NotNull PaymentDisplayType displayStyle, @Nullable Class<DpayAnalyticsService> analyticsService) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(jwt, "jwt");
            Intrinsics.checkNotNullParameter(displayStyle, "displayStyle");
            Intent intent = new Intent(context, (Class<?>) WalletMergeActivity.class);
            intent.putExtra(PaymentsConstants.WALLET_JWT, jwt);
            intent.putExtra(PaymentsConstants.PROVIDED_CONSENT, hasProvidedConsent);
            intent.putExtra(PaymentsConstants.DISPLAY_STYLE, displayStyle);
            intent.putExtra(PaymentsConstants.CLIENT_INTERFACE, analyticsService);
            intent.setFlags(67108864);
            return intent;
        }

        private Companion() {
        }
    }

    private final void clearHybridListeners() {
        PageEventsPlugin plugin = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("PageEventsPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin");
        plugin.setPageEventsPluginListener((PageEventsPlugin.PageEventsPluginListener) null);
        WebViewLifecyclePlugin plugin2 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("WebViewLifecyclePlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin");
        plugin2.setWebViewLifecyclePluginListener((WebViewLifecyclePluginListener) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void finishWithMergedCards(boolean agreedToConsent) {
        clearHybridListeners();
        CardValidator cardValidator = CardValidator.INSTANCE;
        cardValidator.setWalletLookupError(false);
        cardValidator.setWalletMergeFlowCompleted(true);
        Intent intent = new Intent();
        intent.putExtra(PaymentsConstants.ACTION_WALLET_CONSENT_AGREE, agreedToConsent);
        setResult(PaymentsConstants.ACTION_WALLET_REFRESH, intent);
        finish();
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent newInstance(@NotNull Context context, @NotNull String str, boolean z, @NotNull PaymentDisplayType paymentDisplayType, @Nullable Class<DpayAnalyticsService> cls) {
        return INSTANCE.newInstance(context, str, z, paymentDisplayType, cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$2(WalletMergeActivity walletMergeActivity, Boolean bool) {
        e0 e0Var = walletMergeActivity.binding;
        if (e0Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e0Var = null;
        }
        e0Var.loadingWalletSpinner.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    private final void setupWalletConfigurations() {
        String str = PaymentsConstants.WALLET_CONFIG_FILE_PREFIX + getEnv().getPaymentServiceEnvironment().getName() + "-" + this.providedConsent;
        this.mWalletUiEntryPointId = str;
        ((WalletHybridActivity) this).mHybridCoordinator.load(str, MapsKt.emptyMap());
        updateAuthToken(CardValidator.INSTANCE.getAuthzToken());
        ((WalletHybridActivity) this).mWalletTokenUpdateNotifyPlugin.a(this.walletJwt);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startAnalyticsService(Class<DpayAnalyticsService> analyticsService) {
        bindService(new Intent((Context) this, (Class<?>) analyticsService), this.dpayAnalyticsConnection, 1);
    }

    private final List<PluginConfig> updatePluginList(List<PluginConfig> listToUpdate) {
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
    public void didReceiveClose(@NotNull String commandParameters) {
        Intrinsics.checkNotNullParameter(commandParameters, "commandParameters");
        if (StringsKt.contains$default(commandParameters, "wallet-consent-no", false, 2, (Object) null)) {
            finishWithMergedCards(false);
            return;
        }
        if (StringsKt.contains$default(commandParameters, "wallet-consent-yes", false, 2, (Object) null)) {
            finishWithMergedCards(true);
            return;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getWalletLookupError()) {
            finishWithMergedCards(false);
            return;
        }
        clearHybridListeners();
        cardValidator.setShouldShowWalletMerge(true);
        finish();
    }

    public void didReceiveError(@NotNull String webErrorMessage) {
        Intrinsics.checkNotNullParameter(webErrorMessage, "webErrorMessage");
        LogInstrumentation.e(this.TAG, "WebViewLifecyclePluginListener.didReceiveError(): webErrorMessage is " + webErrorMessage);
        PaymentViewModel paymentViewModel = this.viewModel;
        if (paymentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            paymentViewModel = null;
        }
        paymentViewModel.isLoading().postValue(Boolean.FALSE);
        if (!this.reloadAttempted && (StringsKt.contains$default(webErrorMessage, "auth_cookie_expired", false, 2, (Object) null) || StringsKt.contains$default(webErrorMessage, "WALLET_JWT_EXPIRED", false, 2, (Object) null))) {
            this.reloadAttempted = true;
            ((WalletHybridActivity) this).mWalletTokenUpdateNotifyPlugin.a(this.walletJwt);
            ((WalletHybridActivity) this).mSSOTokenUpdateNotifyPlugin.a(CardValidator.INSTANCE.getAuthzToken());
            return;
        }
        CardValidator cardValidator = CardValidator.INSTANCE;
        cardValidator.setWalletLookupError(true);
        if (StringsKt.contains$default(webErrorMessage, "auth_cookie_expired", false, 2, (Object) null) || StringsKt.contains$default(webErrorMessage, "WALLET_JWT_EXPIRED", false, 2, (Object) null)) {
            cardValidator.setAuthTimeout(true);
            cardValidator.setAuthTimeoutMessage(webErrorMessage);
            finishWithMergedCards(false);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getAService$dpay_ui_release, reason: from getter */
    public final DpayAnalyticsService getAService() {
        return this.aService;
    }

    @NotNull
    public final lm.a getDecryptionHandler() {
        lm.a aVar = this.decryptionHandler;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("decryptionHandler");
        return null;
    }

    @NotNull
    public final PaymentsEnvironment getEnv() {
        PaymentsEnvironment paymentsEnvironment = this.env;
        if (paymentsEnvironment != null) {
            return paymentsEnvironment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("env");
        return null;
    }

    @NotNull
    public final PaymentViewModelFactory getViewModelFactory() {
        PaymentViewModelFactory paymentViewModelFactory = this.viewModelFactory;
        if (paymentViewModelFactory != null) {
            return paymentViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onBackPressed() {
        CardValidator cardValidator = CardValidator.INSTANCE;
        if (cardValidator.getWalletLookupError()) {
            finishWithMergedCards(false);
        } else {
            cardValidator.setShouldShowWalletMerge(true);
            super/*androidx.activity.s*/.onBackPressed();
        }
    }

    public void onCancel(@NotNull WebView webView, int cancelType, @NotNull String url) {
        String str;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        if (cancelType != 3001) {
            str = cancelType != 3002 ? "" : "Blocked";
        } else {
            str = "Navigation";
        }
        LogInstrumentation.e(this.TAG, "WebViewLifecyclePluginListener.onCancel(): Cancelled because of " + str + ", URL is " + url);
        finishWithMergedCards(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        getWindow().setFlags(8192, 8192);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.paymentsui.di.PaymentsComponentProvider");
        ((PaymentsComponentProvider) application).getPaymentsComponent().inject(this);
        this.viewModel = (PaymentViewModel) v1.f(this, getViewModelFactory()).a(PaymentViewModel.class);
        super.onCreate(savedInstanceState);
        e0 e0VarC = e0.c(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(e0VarC, "inflate(...)");
        this.binding = e0VarC;
        PaymentViewModel paymentViewModel = null;
        if (e0VarC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            e0VarC = null;
        }
        setContentView(e0VarC.b());
        String stringExtra = getIntent().getStringExtra(PaymentsConstants.WALLET_JWT);
        if (stringExtra != null) {
            this.walletJwt = stringExtra;
        }
        this.providedConsent = getIntent().getBooleanExtra(PaymentsConstants.PROVIDED_CONSENT, false);
        Serializable serializableExtra = getIntent().getSerializableExtra(PaymentsConstants.DISPLAY_STYLE);
        PaymentDisplayType paymentDisplayType = serializableExtra instanceof PaymentDisplayType ? (PaymentDisplayType) serializableExtra : null;
        if (paymentDisplayType == null) {
            paymentDisplayType = PaymentDisplayType.HYPERION;
        }
        this.displayStyle = paymentDisplayType;
        if (getIntent().hasExtra(PaymentsConstants.CLIENT_INTERFACE)) {
            Serializable serializableExtra2 = getIntent().getSerializableExtra(PaymentsConstants.CLIENT_INTERFACE);
            Class<DpayAnalyticsService> cls = serializableExtra2 instanceof Class ? (Class) serializableExtra2 : null;
            if (cls != null) {
                this.analyticsService = cls;
                startAnalyticsService(cls);
            }
        }
        PaymentViewModel paymentViewModel2 = this.viewModel;
        if (paymentViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            paymentViewModel = paymentViewModel2;
        }
        paymentViewModel.isLoading().observe(this, new WalletMergeActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.paymentsui.activities.h
            public final Object invoke(Object obj) {
                return WalletMergeActivity.onCreate$lambda$2(this.a, (Boolean) obj);
            }
        }));
    }

    public void onError(@NotNull WebView webView, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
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
        CardValidator.INSTANCE.setWalletLookupError(true);
    }

    public void onFinish(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        LogInstrumentation.d(this.TAG, "WebViewLifecyclePluginListener.onFinish(): URL is " + url);
    }

    public void onLoading(@NotNull WebView webView, int progressValue, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        if (progressValue >= 100) {
            PaymentViewModel paymentViewModel = this.viewModel;
            if (paymentViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                paymentViewModel = null;
            }
            paymentViewModel.isLoading().postValue(Boolean.FALSE);
        }
        LogInstrumentation.d(this.TAG, "WebViewLifecyclePluginListener.onLoading(): Progress is " + progressValue + ", URL : " + url);
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        if (Intrinsics.areEqual(jsonResponse, "\"walletApplicationReady\"") && !this.loadedSuccessfully) {
            this.loadedSuccessfully = true;
            ((WalletHybridActivity) this).mWalletTokenUpdateNotifyPlugin.a(this.walletJwt);
            updateAuthToken(CardValidator.INSTANCE.getAuthzToken());
        }
        LogInstrumentation.d(this.TAG, "WebViewLifecyclePluginListener.onReady(): JSON Response: is " + jsonResponse + ", URL is " + url);
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            dpayAnalyticsService.trackAction(stateTitle, (Map<String, ? extends Object>) contextDataMap);
        }
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        DpayAnalyticsService dpayAnalyticsService = this.aService;
        if (dpayAnalyticsService != null) {
            dpayAnalyticsService.trackState(stateTitle);
        }
    }

    protected void onStart() {
        super.onStart();
        setupWalletConfigurations();
    }

    public void onTimeout(@NotNull WebView webView, int timeoutType, @NotNull String description, @NotNull String url) {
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
        CardValidator.INSTANCE.setWalletLookupError(true);
    }

    public final void setAService$dpay_ui_release(@Nullable DpayAnalyticsService dpayAnalyticsService) {
        this.aService = dpayAnalyticsService;
    }

    public final void setDecryptionHandler(@NotNull lm.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<set-?>");
        this.decryptionHandler = aVar;
    }

    public final void setEnv(@NotNull PaymentsEnvironment paymentsEnvironment) {
        Intrinsics.checkNotNullParameter(paymentsEnvironment, "<set-?>");
        this.env = paymentsEnvironment;
    }

    public final void setViewModelFactory(@NotNull PaymentViewModelFactory paymentViewModelFactory) {
        Intrinsics.checkNotNullParameter(paymentViewModelFactory, "<set-?>");
        this.viewModelFactory = paymentViewModelFactory;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setupHybridCoordinator() {
        byte[] bytes = getDecryptionHandler().decryptAssetFile("dpay_wallet_merge_config.bin").getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        pk0.a aVar = (pk0.a) GsonInstrumentation.fromJson(new Gson(), new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bytes))), pk0.a.class);
        List plugins = aVar.e.getPlugins();
        Intrinsics.checkNotNullExpressionValue(plugins, "getPlugins(...)");
        aVar.e.setPlugins(updatePluginList(plugins));
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, aVar.e, CollectionsKt.listOf(new Class[]{SSOTokenUpdateNotifyPlugin.class, WalletTokenUpdateNotifyPlugin.class, WalletModalSendMessagePlugin.class, WalletModalTriggerPlugin.class, WalletHybridSendMessagePlugin.class, WalletHybridTriggerPlugin.class, WebViewLifecyclePlugin.class}), CollectionsKt.emptyList());
        ((WalletHybridActivity) this).mHybridCoordinator = hybridCoordinatorMakeCoordinator;
        SSOTokenUpdateNotifyPlugin plugin = hybridCoordinatorMakeCoordinator.getPlugin("SSOTokenUpdateNotifyPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.wdpr.ee.wallet.ui.plugins.SSOTokenUpdateNotifyPlugin");
        ((WalletHybridActivity) this).mSSOTokenUpdateNotifyPlugin = plugin;
        WalletTokenUpdateNotifyPlugin plugin2 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("WalletTokenUpdateNotifyPlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.wdpr.ee.wallet.ui.plugins.WalletTokenUpdateNotifyPlugin");
        ((WalletHybridActivity) this).mWalletTokenUpdateNotifyPlugin = plugin2;
        setupNativeModal(((WalletHybridActivity) this).mHybridCoordinator);
        PageEventsPlugin plugin3 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("PageEventsPlugin");
        Intrinsics.checkNotNull(plugin3, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin");
        plugin3.setPageEventsPluginListener(this);
        WebViewLifecyclePlugin plugin4 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("WebViewLifecyclePlugin");
        Intrinsics.checkNotNull(plugin4, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePlugin");
        plugin4.setWebViewLifecyclePluginListener(this);
        getSupportFragmentManager().r().v(com.disney.wdpro.f.activity_wallet_ui_frame_layout, ((WalletHybridActivity) this).mHybridCoordinator.getHybridFragment()).k();
        SSOTokenUpdateNotifyPlugin plugin5 = ((WalletHybridActivity) this).mHybridCoordinator.getPlugin("SSOTokenUpdateNotifyPlugin");
        Intrinsics.checkNotNull(plugin5, "null cannot be cast to non-null type com.wdpr.ee.wallet.ui.plugins.SSOTokenUpdateNotifyPlugin");
        ((WalletHybridActivity) this).mSSOTokenUpdateNotifyPlugin = plugin5;
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        LogInstrumentation.d(this.TAG, "WebViewLifecyclePluginListener.onStart(): url is " + url);
    }
}
