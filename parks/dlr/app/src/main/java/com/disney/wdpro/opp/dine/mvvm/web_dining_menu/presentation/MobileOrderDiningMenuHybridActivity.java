package com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.n0;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.common.OppFoundationStackActivity;
import com.disney.wdpro.opp.dine.di.OppDineComponentProvider;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.web_dining_menu.di.MobileOrderDiningMenuHybridActivitySubcomponent;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.support.util.x;
import com.wdpr.ee.ra.rahybrid.coordinator.HybridCoordinator;
import com.wdpr.ee.ra.rahybrid.hybridFactory.HybridFactory;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPlugin;
import com.wdpr.ee.ra.rahybrid.plugin.analytics.WebAnalyticsPluginListener;
import com.wdpr.ee.ra.rahybrid.plugin.webviewlifecycle.WebViewLifecyclePluginListener;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rp.e;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001UB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010$\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010%J7\u0010&\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0004\b&\u0010%J\u001f\u0010*\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b*\u0010+J'\u0010-\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b-\u0010.J\u001f\u0010/\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b/\u0010+J'\u00101\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u00100\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b1\u00102J'\u00104\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u00103\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b4\u0010.J7\u00108\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u00105\u001a\u00020\u001a2\u0006\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b8\u00109J/\u0010;\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\u0006\u0010:\u001a\u00020\u001a2\u0006\u00107\u001a\u00020\u001f2\u0006\u0010)\u001a\u00020\u001fH\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010\u0005R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R(\u0010C\u001a\b\u0012\u0004\u0012\u00020B0A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u001b\u0010M\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u0018\u0010O\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010T¨\u0006V"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridActivity;", "Lcom/disney/wdpro/opp/dine/common/OppFoundationStackActivity;", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPluginListener;", "Lcom/wdpr/ee/ra/rahybrid/plugin/webviewlifecycle/WebViewLifecyclePluginListener;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents;", "event", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleDiningMenuEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents;)V", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents$ShowWebDiningMenu;", "startWebDiningMenu", "(Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel$MobileOrderDiningMenuEvents$ShowWebDiningMenu;)V", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "coordinator", "setPluginListeners", "(Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;)V", "Lrp/e;", "model", "showErrorScreen", "(Lrp/e;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getLayoutResourceId", "()I", "Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;", "webAnalyticsPlugin", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "stateTitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "contextDataMap", "onReceivedTrackStateData", "(Lcom/wdpr/ee/ra/rahybrid/plugin/analytics/WebAnalyticsPlugin;Ljava/lang/String;Ljava/util/Map;)V", "onReceivedTrackActionData", "Landroid/webkit/WebView;", "webView", "url", "onStart", "(Landroid/webkit/WebView;Ljava/lang/String;)V", "progressValue", "onLoading", "(Landroid/webkit/WebView;ILjava/lang/String;)V", "onFinish", "jsonResponse", "onReady", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;)V", "cancelType", "onCancel", "errorType", "errorCode", "description", "onError", "(Landroid/webkit/WebView;IILjava/lang/String;Ljava/lang/String;)V", "timeoutType", "onTimeout", "(Landroid/webkit/WebView;ILjava/lang/String;Ljava/lang/String;)V", "onDisabled", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/di/MobileOrderDiningMenuHybridActivitySubcomponent;", "activitySubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/di/MobileOrderDiningMenuHybridActivitySubcomponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridViewModel;", "viewModel", "Landroid/widget/RelativeLayout;", "hybridLoaderContainer", "Landroid/widget/RelativeLayout;", "Landroidx/compose/ui/platform/ComposeView;", "composeViewError", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/wdpr/ee/ra/rahybrid/coordinator/HybridCoordinator;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderDiningMenuHybridActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderDiningMenuHybridActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n*L\n1#1,197:1\n65#2,2:198\n50#2:200\n67#2:201\n40#2,3:202\n43#2:206\n40#3:205\n*S KotlinDebug\n*F\n+ 1 MobileOrderDiningMenuHybridActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridActivity\n*L\n70#1:198,2\n70#1:200\n70#1:201\n43#1:202,3\n43#1:206\n43#1:205\n*E\n"})
public final class MobileOrderDiningMenuHybridActivity extends OppFoundationStackActivity implements WebAnalyticsPluginListener, WebViewLifecyclePluginListener {

    @Nullable
    private MobileOrderDiningMenuHybridActivitySubcomponent activitySubComponent;

    @Nullable
    private ComposeView composeViewError;
    private HybridCoordinator coordinator;

    @Nullable
    private RelativeLayout hybridLoaderContainer;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.b
        public final Object invoke() {
            return MobileOrderDiningMenuHybridActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderDiningMenuHybridViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/web_dining_menu/presentation/MobileOrderDiningMenuHybridActivity$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "newInstance", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "facilityId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityName", "showHeader", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent newInstance$default(Companion companion, Context context, String str, String str2, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.newInstance(context, str, str2, z);
        }

        @JvmStatic
        @NotNull
        public final Intent newInstance(@NotNull Context context, @NotNull String facilityId, @Nullable String facilityName, boolean showHeader) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(facilityId, "facilityId");
            Intent intent = new Intent(context, (Class<?>) MobileOrderDiningMenuHybridActivity.class);
            intent.putExtra("facility_id", facilityId);
            intent.putExtra("facility_name", facilityName);
            intent.putExtra("header_flag", showHeader);
            return intent;
        }

        private Companion() {
        }
    }

    private final MobileOrderDiningMenuHybridViewModel getViewModel() {
        return (MobileOrderDiningMenuHybridViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleDiningMenuEvents(MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents event) {
        if (event instanceof MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents.ShowWebDiningMenu) {
            startWebDiningMenu((MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents.ShowWebDiningMenu) event);
        } else if (event instanceof MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents.LoadUrlError) {
            showErrorScreen(((MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents.LoadUrlError) event).getModel());
        }
    }

    @JvmStatic
    @NotNull
    public static final Intent newInstance(@NotNull Context context, @NotNull String str, @Nullable String str2, boolean z) {
        return INSTANCE.newInstance(context, str, str2, z);
    }

    private final void setPluginListeners(HybridCoordinator coordinator) {
        coordinator.getWebAnalyticsPlugin().setWebAnalyticsPluginListener(this);
        coordinator.getWebViewLifecyclePlugin().setWebViewLifecyclePluginListener(new x(this, Reflection.getOrCreateKotlinClass(MobileOrderDiningMenuHybridActivity.class).toString(), this));
    }

    private final void showErrorScreen(final e model) {
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        ViewExtensionKt.setAsGone(hybridCoordinator.getHybridFragment().getView());
        ViewExtensionKt.setAsGone(this.hybridLoaderContainer);
        ComposeView composeView = this.composeViewError;
        if (composeView != null) {
            ViewExtensionKt.setAsVisible(composeView);
            composeView.setContent(v.c(436538649, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.c
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderDiningMenuHybridActivity.showErrorScreen$lambda$0$0(model, (m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showErrorScreen$lambda$0$0(e eVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(436538649, i, -1, "com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.MobileOrderDiningMenuHybridActivity.showErrorScreen.<anonymous>.<anonymous> (MobileOrderDiningMenuHybridActivity.kt:136)");
            }
            rp.d.d((androidx.compose.ui.e) null, eVar, mVar, e.$stable << 3, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void startWebDiningMenu(final MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents.ShowWebDiningMenu event) {
        getStackComponent().c(event.getHeading());
        HybridCoordinator hybridCoordinatorMakeCoordinator = HybridFactory.makeCoordinator(this, event.getConfig(), event.getPlugins(), CollectionsKt.emptyList());
        Intrinsics.checkNotNullExpressionValue(hybridCoordinatorMakeCoordinator, "makeCoordinator(...)");
        this.coordinator = hybridCoordinatorMakeCoordinator;
        HybridCoordinator hybridCoordinator = null;
        if (hybridCoordinatorMakeCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinatorMakeCoordinator = null;
        }
        setPluginListeners(hybridCoordinatorMakeCoordinator);
        n0 n0VarR = getSupportFragmentManager().r();
        Intrinsics.checkNotNullExpressionValue(n0VarR, "beginTransaction(...)");
        int i = R.id.fragment_container;
        HybridCoordinator hybridCoordinator2 = this.coordinator;
        if (hybridCoordinator2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
        } else {
            hybridCoordinator = hybridCoordinator2;
        }
        n0VarR.v(i, hybridCoordinator.getHybridFragment());
        n0VarR.x(new Runnable() { // from class: com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.a
            @Override // java.lang.Runnable
            public final void run() {
                MobileOrderDiningMenuHybridActivity.startWebDiningMenu$lambda$0(this.a, event);
            }
        }).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startWebDiningMenu$lambda$0(MobileOrderDiningMenuHybridActivity mobileOrderDiningMenuHybridActivity, MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents.ShowWebDiningMenu showWebDiningMenu) {
        HybridCoordinator hybridCoordinator = mobileOrderDiningMenuHybridActivity.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        hybridCoordinator.load(showWebDiningMenu.getStartEntryPoint(), MapsKt.emptyMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderDiningMenuHybridViewModel viewModel_delegate$lambda$0(MobileOrderDiningMenuHybridActivity mobileOrderDiningMenuHybridActivity) {
        return (MobileOrderDiningMenuHybridViewModel) v1.f(mobileOrderDiningMenuHybridActivity, mobileOrderDiningMenuHybridActivity.getViewModelFactory()).a(MobileOrderDiningMenuHybridViewModel.class);
    }

    public int getLayoutResourceId() {
        return R.layout.mobile_order_dining_menu_hybrid_activity;
    }

    @NotNull
    public final k<MobileOrderDiningMenuHybridViewModel> getViewModelFactory() {
        k<MobileOrderDiningMenuHybridViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCancel(@NotNull WebView webView, int cancelType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        ViewExtensionKt.setAsGone(this.hybridLoaderContainer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        OppDineComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        this.activitySubComponent = application.getOppDineComponent().mobileOrderDiningMenuHybridActivitySubComponent().build();
        dagger.android.a.a(this);
        super.onCreate(savedInstanceState);
        m0<MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents> diningMenuEvents = getViewModel().getDiningMenuEvents();
        ViewModelExtKt.a(this, diningMenuEvents);
        diningMenuEvents.observe(this, new MobileOrderDiningMenuHybridActivity$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.web_dining_menu.presentation.MobileOrderDiningMenuHybridActivity$onCreate$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m356invoke((MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m356invoke(MobileOrderDiningMenuHybridViewModel.MobileOrderDiningMenuEvents mobileOrderDiningMenuEvents) {
                this.$receiver$inlined.handleDiningMenuEvents(mobileOrderDiningMenuEvents);
            }
        }));
        String stringExtra = getIntent().getStringExtra("facility_id");
        if (stringExtra == null) {
            stringExtra = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        this.hybridLoaderContainer = (RelativeLayout) findViewById(R.id.hybridLoaderContainer);
        this.composeViewError = findViewById(R.id.composeViewError);
        getViewModel().initWebDiningScreen(stringExtra);
        getStackComponent().setNavigationIcon(R.drawable.mobile_order_back_arrow);
    }

    public void onDisabled() {
        ViewExtensionKt.setAsGone(this.hybridLoaderContainer);
    }

    public void onError(@NotNull WebView webView, int errorType, int errorCode, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        getViewModel().onLoadUrlError();
    }

    public void onFinish(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        ViewExtensionKt.setAsGone(this.hybridLoaderContainer);
    }

    public void onLoading(@NotNull WebView webView, int progressValue, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        ViewExtensionKt.setAsVisible(this.hybridLoaderContainer);
    }

    public void onReady(@NotNull WebView webView, @NotNull String jsonResponse, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(jsonResponse, "jsonResponse");
        Intrinsics.checkNotNullParameter(url, "url");
        ViewExtensionKt.setAsGone(this.hybridLoaderContainer);
    }

    public void onReceivedTrackActionData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
    }

    public void onReceivedTrackStateData(@NotNull WebAnalyticsPlugin webAnalyticsPlugin, @Nullable String stateTitle, @Nullable Map<String, Object> contextDataMap) {
        Intrinsics.checkNotNullParameter(webAnalyticsPlugin, "webAnalyticsPlugin");
    }

    public void onStart(@NotNull WebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        ComposeView composeView = this.composeViewError;
        if (composeView != null) {
            ViewExtensionKt.setAsGone(composeView);
        }
        HybridCoordinator hybridCoordinator = this.coordinator;
        if (hybridCoordinator == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coordinator");
            hybridCoordinator = null;
        }
        ViewExtensionKt.setAsVisible(hybridCoordinator.getHybridFragment().getView());
    }

    public void onTimeout(@NotNull WebView webView, int timeoutType, @NotNull String description, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        ViewExtensionKt.setAsGone(this.hybridLoaderContainer);
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderDiningMenuHybridViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
