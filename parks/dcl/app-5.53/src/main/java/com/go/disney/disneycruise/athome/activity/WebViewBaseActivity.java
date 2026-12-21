package com.go.disney.disneycruise.athome.activity;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.hybrid.plugin.BabEventHandler;
import com.go.disney.disneycruise.athome.hybrid.plugin.CustomPluginBuildABand;
import com.go.disney.disneycruise.athome.hybrid.plugin.DCLAtHomeHybridPlugin;
import com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler;
import com.go.disney.disneycruise.athome.hybrid.plugin.DCLHybridCoordinator;
import com.go.disney.disneycruise.athome.hybrid.plugin.PageEventsPluginHandler;
import com.go.disney.disneycruise.athome.hybrid.plugin.WebViewLifecycleHandler;
import com.go.disney.disneycruise.athome.manager.AlertDialogListener;
import com.go.disney.disneycruise.athome.model.hybrid.HybridResponse;
import com.go.disney.disneycruise.athome.profile.settings.Settings;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.ContentLoadingDialogBuilder;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.athome.viewmodel.EXCEPTION_ERROR;
import com.go.disney.disneycruise.athome.viewmodel.SERVICE_ERROR;
import com.go.disney.disneycruise.athome.viewmodel.UNAUTHORIZED_ERROR;
import com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewModel;
import com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewModelFactory;
import com.go.disney.disneycruise.athome.viewmodel.WebViewBaseViewState;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.model.EntryPointsConfig;
import com.wdpr.ee.ra.rahybrid.plugin.Plugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.sso.SSOPlugin;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.util.HashMap;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: WebViewBaseActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\b\u0017\u0018\u0000 r2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0007:\u0001rB\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0014J\b\u0010;\u001a\u000208H\u0014J\b\u0010<\u001a\u000208H\u0014J\b\u0010=\u001a\u000208H\u0016J\b\u0010>\u001a\u000208H\u0014J\b\u0010?\u001a\u000208H\u0014J\u0010\u0010@\u001a\u0002082\u0006\u0010A\u001a\u00020BH\u0016J\b\u0010F\u001a\u000208H\u0002J\b\u0010G\u001a\u00020DH\u0016J\u0012\u0010H\u001a\u0002082\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\n\u0010I\u001a\u0004\u0018\u00010\u000bH\u0002J\b\u0010J\u001a\u000208H\u0002J\u0010\u0010K\u001a\u0002082\u0006\u0010L\u001a\u00020DH\u0016J\u0010\u0010M\u001a\u0002082\u0006\u0010N\u001a\u00020OH\u0016J\u0010\u0010P\u001a\u0002082\u0006\u0010Q\u001a\u00020\u0019H\u0016J0\u0010R\u001a\u0002082\u0006\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010\u00192\u0014\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020O\u0018\u00010WH\u0016J0\u0010X\u001a\u0002082\u0006\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010\u00192\u0014\u0010V\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020O\u0018\u00010WH\u0016J(\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00190Z2\u0012\u0010[\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020O0WH\u0002J\u0010\u0010\\\u001a\u0002082\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0012\u0010_\u001a\u0002082\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002J\u0012\u0010`\u001a\u0002082\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J/\u0010a\u001a\u0002082\u0006\u0010b\u001a\u00020\u00192\u0006\u0010c\u001a\u00020\u00192\b\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010Q\u001a\u00020\u0019H\u0016¢\u0006\u0002\u0010fJ\u0018\u0010g\u001a\u0002082\u0006\u0010h\u001a\u00020\u00192\u0006\u0010i\u001a\u00020\u0019H\u0004J\u001c\u0010j\u001a\u0002082\b\u0010c\u001a\u0004\u0018\u00010\u00192\b\u0010Q\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010k\u001a\u000208H\u0016J\b\u0010l\u001a\u00020DH\u0016J\u0010\u0010m\u001a\u0002082\u0006\u0010L\u001a\u00020DH\u0002J\u0012\u0010n\u001a\u0002082\b\u0010Q\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010o\u001a\u000208H\u0016J\b\u0010p\u001a\u000208H\u0002J\u0012\u0010q\u001a\u0002082\b\u0010Q\u001a\u0004\u0018\u00010\u0019H\u0016R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u0004\u0018\u00010\"8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u0004\u0018\u00010$8\u0004@\u0004X\u0085\u000e¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0084.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001c\u00101\u001a\u0004\u0018\u000102X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0014\u0010C\u001a\u00020D8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010ER\u000e\u0010]\u001a\u00020^X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006s"}, d2 = {"Lcom/go/disney/disneycruise/athome/activity/WebViewBaseActivity;", "Lcom/go/disney/disneycruise/athome/activity/AtHomeStackBaseActivity;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenForSSOListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Landroid/view/View$OnClickListener;", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/DCLEventHandler;", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/BabEventHandler;", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenForSSOListener;", "<init>", "()V", "hybridFragment", "Lcom/wdpr/ee/ra/rahybrid/ui/hybrid/HybridFragment;", "loadingDialog", "Lcom/go/disney/disneycruise/widget/ContentLoadingDialog;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "requestTokenReadyForSSOListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$RequestTokenReadyForSSOListener;", "getOneIDAccessTokenReadyForSSOListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$GetOneIDAccessTokenReadyForSSOListener;", "webViewLifecycleHandler", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/WebViewLifecycleHandler;", "pageEventsPluginHandler", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/PageEventsPluginHandler;", "pageTitle", "", "getPageTitle", "()Ljava/lang/String;", "setPageTitle", "(Ljava/lang/String;)V", "lastUrl", "ssoPlugin", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin;", "dclHybridCoordinator", "Lcom/go/disney/disneycruise/athome/hybrid/plugin/DCLHybridCoordinator;", "coordinator", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "webViewBaseViewModelFactory", "Lcom/go/disney/disneycruise/athome/viewmodel/WebViewBaseViewModelFactory;", "getWebViewBaseViewModelFactory", "()Lcom/go/disney/disneycruise/athome/viewmodel/WebViewBaseViewModelFactory;", "setWebViewBaseViewModelFactory", "(Lcom/go/disney/disneycruise/athome/viewmodel/WebViewBaseViewModelFactory;)V", "webViewBaseViewModel", "Lcom/go/disney/disneycruise/athome/viewmodel/WebViewBaseViewModel;", "getWebViewBaseViewModel", "()Lcom/go/disney/disneycruise/athome/viewmodel/WebViewBaseViewModel;", "setWebViewBaseViewModel", "(Lcom/go/disney/disneycruise/athome/viewmodel/WebViewBaseViewModel;)V", "container", "Landroid/widget/FrameLayout;", "getContainer", "()Landroid/widget/FrameLayout;", "setContainer", "(Landroid/widget/FrameLayout;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onDestroy", "finish", "finishImmediately", "applyCloseTransition", "onClick", "v", "Landroid/view/View;", "isUserLoggedIn", "", "()Z", "initCoordinator", "onAuthenticationSuccess", "loadHybridFragment", "getHybridFragment", "setupCoordinatorPlugins", "showProgressDialog", "show", "showConfirmation", "data", "", "showExternalBrowserLink", "url", "onReceivedTrackStateData", "webAnalyticsPlugin", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "stateTitle", "contextDataMap", "", "onReceivedTrackActionData", "buildAnalyticsHashMap", "Ljava/util/HashMap;", "hashMap", "requestTokenForSSO", "ssoTokenUpdateListener", "Lcom/wdpr/ee/ra/rahybrid/plugin/sso/SSOPlugin$SSOTokenUpdateListener;", "refreshToken", "getOneIDAccessTokenForSSO", "handleErrorFlow", "correlationId", "description", AnalyticsConstants.WEB_FLOW_ERROR_CODE, "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "setErrorResult", "title", "message", "handleTimeout", "safeFinish", "isOnBoardModule", "onProgressDialog", "openInBrowserDialog", "onCompletedMBTransactionMessage", "observeSaveResponseDataState", "setUrl", "Companion", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nWebViewBaseActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewBaseActivity.kt\ncom/go/disney/disneycruise/athome/activity/WebViewBaseActivity\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,338:1\n216#2,2:339\n*S KotlinDebug\n*F\n+ 1 WebViewBaseActivity.kt\ncom/go/disney/disneycruise/athome/activity/WebViewBaseActivity\n*L\n196#1:339,2\n*E\n"})
public class WebViewBaseActivity extends AtHomeStackBaseActivity implements SSOPlugin.RequestTokenForSSOListener, WebAnalyticsPluginListener, View.OnClickListener, DCLEventHandler, BabEventHandler, SSOPlugin.GetOneIDAccessTokenForSSOListener {
    private static final String ANALYTICS_MODIFICATION_TYPE_KEY = "modificationType";
    private static final String ANALYTICS_PAGE_ID_KEY = "pageId";
    private static final String CANCEL_CONFIRMATION_PAGE_ID = "cancelconfirmation";
    private static final String CANCEL_MODIFICATION_TYPE = "Cancel";
    protected static final int LOGIN_CODE = 100;
    private FrameLayout container;

    @JvmField
    protected HybridCoordinator coordinator;

    @JvmField
    protected DCLHybridCoordinator dclHybridCoordinator;
    private AlertDialog dialog;
    private SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener;
    private HybridFragment hybridFragment;
    private ContentLoadingDialog loadingDialog;
    private PageEventsPluginHandler pageEventsPluginHandler;
    private String pageTitle;
    private SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener;
    private SSOPlugin ssoPlugin;
    protected WebViewBaseViewModel webViewBaseViewModel;

    @Inject
    public WebViewBaseViewModelFactory webViewBaseViewModelFactory;
    private WebViewLifecycleHandler webViewLifecycleHandler;
    public static final int $stable = 8;
    private String lastUrl = "";
    private final SSOPlugin.SSOTokenUpdateListener ssoTokenUpdateListener = new SSOPlugin.SSOTokenUpdateListener() { // from class: com.go.disney.disneycruise.athome.activity.WebViewBaseActivity$ssoTokenUpdateListener$1
        public void onTokenUpdateReady(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        }

        public void onTokenUpdateSuccess(SSOPlugin ssoPlugin, EntryPointsConfig entryPointsConfig) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(entryPointsConfig, "entryPointsConfig");
        }

        /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context, com.go.disney.disneycruise.athome.activity.WebViewBaseActivity] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public void onTokenUpdateFailure(SSOPlugin ssoPlugin, String error) {
            Intrinsics.checkNotNullParameter(ssoPlugin, "ssoPlugin");
            Intrinsics.checkNotNullParameter(error, AnalyticsConstants.WEB_FLOW_ERROR);
            ?? r3 = this.this$0;
            String string = r3.getString(R$string.banner_general_service_error_title);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = this.this$0.getString(R$string.banner_general_service_error_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            r3.setErrorResult(string, string2);
        }
    };

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public boolean isOnBoardModule() {
        return false;
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Deprecated
    public /* bridge */ /* synthetic */ void onReceivedData(WebAnalyticsPlugin webAnalyticsPlugin, String str) {
        super.onReceivedData(webAnalyticsPlugin, str);
    }

    public String getPageTitle() {
        return this.pageTitle;
    }

    public void setPageTitle(String str) {
        this.pageTitle = str;
    }

    public final WebViewBaseViewModelFactory getWebViewBaseViewModelFactory() {
        WebViewBaseViewModelFactory webViewBaseViewModelFactory = this.webViewBaseViewModelFactory;
        if (webViewBaseViewModelFactory != null) {
            return webViewBaseViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webViewBaseViewModelFactory");
        return null;
    }

    public final void setWebViewBaseViewModelFactory(WebViewBaseViewModelFactory webViewBaseViewModelFactory) {
        Intrinsics.checkNotNullParameter(webViewBaseViewModelFactory, "<set-?>");
        this.webViewBaseViewModelFactory = webViewBaseViewModelFactory;
    }

    protected final WebViewBaseViewModel getWebViewBaseViewModel() {
        WebViewBaseViewModel webViewBaseViewModel = this.webViewBaseViewModel;
        if (webViewBaseViewModel != null) {
            return webViewBaseViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webViewBaseViewModel");
        return null;
    }

    protected final void setWebViewBaseViewModel(WebViewBaseViewModel webViewBaseViewModel) {
        Intrinsics.checkNotNullParameter(webViewBaseViewModel, "<set-?>");
        this.webViewBaseViewModel = webViewBaseViewModel;
    }

    protected final FrameLayout getContainer() {
        return this.container;
    }

    protected final void setContainer(FrameLayout frameLayout) {
        this.container = frameLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        ((AtHomeComponentProvider) application).getAtHomeComponent().inject(this);
        setWebViewBaseViewModel((WebViewBaseViewModel) ViewModelProviders.of(this, getWebViewBaseViewModelFactory()).get(WebViewBaseViewModel.class));
        initCoordinator();
        observeSaveResponseDataState();
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onResume() {
        super.onResume();
        if (isUserLoggedIn() && getHybridFragment() == null) {
            loadHybridFragment(this.hybridFragment);
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        this.loadingDialog = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity
    public void finish() {
        super.finish();
        int i = R.anim.do_nothing;
        overridePendingTransition(i, i);
    }

    protected void finishImmediately() {
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity
    protected void applyCloseTransition() {
        overrideActivityTransition(1, R.anim.do_nothing, R.anim.pull_down_to_bottom);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        showProgressDialog(false);
        finish();
    }

    private final boolean isUserLoggedIn() {
        return getAuthenticationManager().isUserAuthenticated() && !getAtHomeConfigPreference().isInLowTrustMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initCoordinator() {
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.AtHomeComponentProvider");
        Settings settingsProvideAtHomeSettings = ((AtHomeComponentProvider) application).getAtHomeComponent().provideAtHomeSettings();
        this.webViewLifecycleHandler = new WebViewLifecycleHandler(this);
        this.pageEventsPluginHandler = new PageEventsPluginHandler(this);
        DCLHybridCoordinator dCLHybridCoordinator = new DCLHybridCoordinator(this, settingsProvideAtHomeSettings, getAuthenticationManager(), getApiHeaderProvider(), getAtHomeAnalytics(), getAtHomeConfigPreference());
        this.dclHybridCoordinator = dCLHybridCoordinator;
        Intrinsics.checkNotNull(dCLHybridCoordinator);
        this.coordinator = dCLHybridCoordinator.getHybridCoordinator();
        setupCoordinatorPlugins();
    }

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.athome.viewmodel.AuthenticationViewModel.AuthenticationCallback
    public boolean onAuthenticationSuccess() {
        refreshToken(this.requestTokenReadyForSSOListener);
        return super.onAuthenticationSuccess();
    }

    private final void loadHybridFragment(HybridFragment hybridFragment) {
        if (hybridFragment == null) {
            HybridCoordinator hybridCoordinator = this.coordinator;
            Intrinsics.checkNotNull(hybridCoordinator);
            hybridFragment = hybridCoordinator.getHybridFragment();
        }
        FrameLayout frameLayout = this.container;
        if (frameLayout != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            int id = frameLayout.getId();
            Intrinsics.checkNotNull(hybridFragment);
            fragmentTransactionBeginTransaction.replace(id, hybridFragment).commit();
        }
    }

    private final HybridFragment getHybridFragment() {
        return getSupportFragmentManager().findFragmentById(com.go.disney.disneycruise.athome.R.id.fragment_container);
    }

    private final void setupCoordinatorPlugins() {
        HybridCoordinator hybridCoordinator = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator);
        hybridCoordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(this.webViewLifecycleHandler);
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator2);
        hybridCoordinator2.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        HybridCoordinator hybridCoordinator3 = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator3);
        PageEventsPlugin plugin = hybridCoordinator3.getPlugin("PageEventsPlugin");
        Intrinsics.checkNotNull(plugin, "null cannot be cast to non-null type com.wdpr.ee.ra.rahybrid.plugin.pageEvents.PageEventsPlugin");
        plugin.setPageEventsPluginListener(this.pageEventsPluginHandler);
        HybridCoordinator hybridCoordinator4 = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator4);
        SSOPlugin sSOPlugin = hybridCoordinator4.getSSOPlugin();
        this.ssoPlugin = sSOPlugin;
        if (sSOPlugin != null) {
            sSOPlugin.setRequestTokenForSSOListener(this);
        }
        SSOPlugin sSOPlugin2 = this.ssoPlugin;
        if (sSOPlugin2 != null) {
            sSOPlugin2.setGetOneIdAccessTokenForSSOListener(this);
        }
        SSOPlugin sSOPlugin3 = this.ssoPlugin;
        if (sSOPlugin3 != null) {
            sSOPlugin3.addSSOTokenUpdateListener(this.ssoTokenUpdateListener);
        }
        HybridCoordinator hybridCoordinator5 = this.coordinator;
        Intrinsics.checkNotNull(hybridCoordinator5);
        Plugin plugin2 = hybridCoordinator5.getPlugin("DCLAtHomeHybridPlugin");
        Intrinsics.checkNotNull(plugin2, "null cannot be cast to non-null type com.go.disney.disneycruise.athome.hybrid.plugin.DCLAtHomeHybridPlugin");
        ((DCLAtHomeHybridPlugin) plugin2).handler = this;
        HybridCoordinator hybridCoordinator6 = this.coordinator;
        Plugin plugin3 = hybridCoordinator6 != null ? hybridCoordinator6.getPlugin(CustomPluginBuildABand.ID) : null;
        CustomPluginBuildABand customPluginBuildABand = plugin3 instanceof CustomPluginBuildABand ? (CustomPluginBuildABand) plugin3 : null;
        if (customPluginBuildABand != null) {
            customPluginBuildABand.setHandler(this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showProgressDialog(final boolean show) {
        if (isFinishing()) {
            return;
        }
        runOnUiThread(new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.WebViewBaseActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.onProgressDialog(show);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void showConfirmation(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HybridResponse hybridResponse = (HybridResponse) GsonInstrumentation.fromJson(new Gson(), data.toString(), HybridResponse.class);
        getNavigator().to(ConfirmationActivity.createIntent(getApplicationContext(), hybridResponse.getSuccess().getMessage(), hybridResponse.getSuccess().getType())).addFlags(33554432).navigate();
        finish();
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void showExternalBrowserLink(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        onProgressDialog(false);
        openInBrowserDialog(url);
    }

    public void onReceivedTrackStateData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, ? extends Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || contextDataMap.isEmpty()) {
            return;
        }
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = getAtHomeAnalytics().createSingleReservationAnalytics().addContextData(buildAnalyticsHashMap(contextDataMap));
        Intrinsics.checkNotNull(stateTitle);
        analyticsBuilderAddContextData.trackState(stateTitle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onReceivedTrackActionData(WebAnalyticsPlugin webAnalyticsPlugin, String stateTitle, Map<String, ? extends Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
        if (contextDataMap == null || contextDataMap.isEmpty()) {
            return;
        }
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderAddContextData = getAtHomeAnalytics().createSingleReservationAnalytics().addContextData(buildAnalyticsHashMap(contextDataMap));
        Intrinsics.checkNotNull(stateTitle);
        analyticsBuilderAddContextData.trackAction(stateTitle);
        Object obj = contextDataMap.get(ANALYTICS_PAGE_ID_KEY);
        String string = obj != null ? obj.toString() : null;
        if (string == null) {
            string = "";
        }
        Object obj2 = contextDataMap.get(ANALYTICS_MODIFICATION_TYPE_KEY);
        String string2 = obj2 != null ? obj2.toString() : null;
        String str = string2 != null ? string2 : "";
        if (Intrinsics.areEqual(string, CANCEL_CONFIRMATION_PAGE_ID) && StringsKt.contains$default(str, "Cancel", false, 2, (Object) null)) {
            setResult(-4, getIntent());
        }
    }

    private final HashMap<String, String> buildAnalyticsHashMap(Map<String, ? extends Object> hashMap) {
        HashMap<String, String> map = new HashMap<>();
        for (Map.Entry<String, ? extends Object> entry : hashMap.entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        return map;
    }

    public void requestTokenForSSO(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        Intrinsics.checkNotNullParameter(requestTokenReadyForSSOListener, "requestTokenReadyForSSOListener");
        this.requestTokenReadyForSSOListener = requestTokenReadyForSSOListener;
        if (isUserLoggedIn()) {
            getWebViewBaseViewModel().refreshJwtTokenForCookie(requestTokenReadyForSSOListener);
        }
    }

    private final void refreshToken(SSOPlugin.RequestTokenReadyForSSOListener requestTokenReadyForSSOListener) {
        getWebViewBaseViewModel().refreshJwtTokenForCookie(requestTokenReadyForSSOListener);
    }

    public void getOneIDAccessTokenForSSO(SSOPlugin.GetOneIDAccessTokenReadyForSSOListener getOneIDAccessTokenReadyForSSOListener) {
        this.getOneIDAccessTokenReadyForSSOListener = getOneIDAccessTokenReadyForSSOListener;
        if (isUserLoggedIn()) {
            getWebViewBaseViewModel().refreshOneIdJwtToken(getOneIDAccessTokenReadyForSSOListener);
        } else if (getOneIDAccessTokenReadyForSSOListener != null) {
            getOneIDAccessTokenReadyForSSOListener.onOneIDAccessTokenReadyForSSO((String) null, (String) null);
        }
    }

    public void handleErrorFlow(String correlationId, String description, Integer errorCode, String url) {
        String cookieByName;
        Intrinsics.checkNotNullParameter(correlationId, "correlationId");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        showProgressDialog(false);
        DCLHybridCoordinator dCLHybridCoordinator = this.dclHybridCoordinator;
        if (dCLHybridCoordinator == null || (cookieByName = dCLHybridCoordinator.getCookieByName(WebConstants.CORRELATION_ID_KEY)) == null) {
            cookieByName = "";
        }
        WebViewBaseViewModel webViewBaseViewModel = getWebViewBaseViewModel();
        String str = this.lastUrl;
        if (str != null) {
            url = str;
        }
        webViewBaseViewModel.savedErrorResponseDataViewState(description, errorCode, url, cookieByName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void setErrorResult(String title, String message) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intent intent = new Intent();
        intent.putExtra("errorTitle", title);
        intent.putExtra("errorMessage", message);
        intent.putExtra(WebConstants.SCREEN_DETAILED_NAME, getPageTitle());
        intent.putExtra(WebConstants.ENTRY_POINT_URL, this.lastUrl);
        setResult(0, intent);
        finishImmediately();
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void handleTimeout(String description, String url) {
        showProgressDialog(false);
        String string = getResources().getString(com.go.disney.disneycruise.athome.R.string.error_title_reservation_list);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getResources().getString(com.go.disney.disneycruise.athome.R.string.error_body_reservation_list);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        setErrorResult(string, string2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void safeFinish() {
        runOnUiThread(new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.WebViewBaseActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.finish();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void onProgressDialog(boolean show) {
        if (this.loadingDialog == null) {
            this.loadingDialog = new ContentLoadingDialogBuilder(this).setTextColor(R$color.snowball_blue_native).setSpinnerColor(com.go.disney.disneycruise.athome.R.color.lux_lite_blue).setBackgroundColor(R.color.white).showHeader(true).setHeaderBackgroundColor(R.color.white).setHeaderTitle(R$string.loading_ellipsis).setTitleTextAppearance(R$style.TextAvenir_S_4_N).setUpNavigatorButtonColor(ContextCompat.getColorStateList(this, R$color.luxlite_button_up_navigation_icon_color)).setupNavigatorButtonlistener(this).create();
        }
        getWebViewBaseViewModel().showProgressDialog(show);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void openInBrowserDialog(final String url) {
        runOnUiThread(new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.WebViewBaseActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                WebViewBaseActivity.openInBrowserDialog$lambda$5(this.f$0, url);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void openInBrowserDialog$lambda$5(final WebViewBaseActivity webViewBaseActivity, final String str) {
        AlertDialog alertDialog = Utils.getAlertDialog(webViewBaseActivity, com.go.disney.disneycruise.athome.R.string.open_in_browser, new int[]{R.string.dialog_button_ok, R$string.dcl_dialog_cancel}, new AlertDialogListener() { // from class: com.go.disney.disneycruise.athome.activity.WebViewBaseActivity$$ExternalSyntheticLambda4
            @Override // com.go.disney.disneycruise.athome.manager.AlertDialogListener
            public final void onPositiveButtonClick() {
                WebViewBaseActivity.openInBrowserDialog$lambda$5$lambda$4(this.f$0, str);
            }
        });
        webViewBaseActivity.dialog = alertDialog;
        if (alertDialog != null) {
            alertDialog.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void openInBrowserDialog$lambda$5$lambda$4(WebViewBaseActivity webViewBaseActivity, String str) {
        AlertDialog alertDialog = webViewBaseActivity.dialog;
        Intrinsics.checkNotNull(alertDialog);
        alertDialog.dismiss();
        if (str != null) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent.resolveActivity(webViewBaseActivity.getPackageManager()) != null) {
                webViewBaseActivity.startActivity(intent);
            }
        }
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.BabEventHandler
    public void onCompletedMBTransactionMessage() {
        finish();
    }

    private final void observeSaveResponseDataState() {
        getWebViewBaseViewModel().getGetSavedErrorResponseDataViewState().observe(this, new WebViewBaseActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.athome.activity.WebViewBaseActivity$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return WebViewBaseActivity.observeSaveResponseDataState$lambda$7(this.f$0, (Pair) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit observeSaveResponseDataState$lambda$7(WebViewBaseActivity webViewBaseActivity, Pair pair) throws NoWhenBranchMatchedException {
        if (pair != null) {
            WebViewBaseViewState webViewBaseViewState = (WebViewBaseViewState) pair.getFirst();
            if (Intrinsics.areEqual(webViewBaseViewState, SERVICE_ERROR.INSTANCE)) {
                webViewBaseActivity.setErrorResult((String) ((Pair) pair.getSecond()).getFirst(), (String) ((Pair) pair.getSecond()).getSecond());
            } else if (Intrinsics.areEqual(webViewBaseViewState, UNAUTHORIZED_ERROR.INSTANCE)) {
                String string = webViewBaseActivity.getResources().getString(R$string.banner_general_service_error_title);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = webViewBaseActivity.getResources().getString(R$string.banner_general_service_error_message);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                webViewBaseActivity.setErrorResult(string, string2);
            } else {
                if (!Intrinsics.areEqual(webViewBaseViewState, EXCEPTION_ERROR.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                String string3 = webViewBaseActivity.getResources().getString(com.go.disney.disneycruise.athome.R.string.try_again_string);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                String string4 = webViewBaseActivity.getResources().getString(com.go.disney.disneycruise.athome.R.string.something_went_wrong);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                webViewBaseActivity.setErrorResult(string3, string4);
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.athome.hybrid.plugin.DCLEventHandler
    public void setUrl(String url) {
        this.lastUrl = url;
    }
}
