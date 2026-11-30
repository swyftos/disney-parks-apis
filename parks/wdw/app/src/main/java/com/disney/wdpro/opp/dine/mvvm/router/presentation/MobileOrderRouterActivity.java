package com.disney.wdpro.opp.dine.mvvm.router.presentation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.e;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.c;
import com.disney.wdpro.commons.d;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.common.MyOrdersActivity;
import com.disney.wdpro.opp.dine.common.OppStackActivity;
import com.disney.wdpro.opp.dine.di.OppDineComponentProvider;
import com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.MobileOrderHomeActivity;
import com.disney.wdpro.opp.dine.mvvm.router.presentation.di.MobileOrderRouterActivitySubcomponent;
import d.n;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\u00020\u00012\u00020\u0002:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R(\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001b\u0010%\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0018\u0010'\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterActivity;", "Lcom/disney/wdpro/opp/dine/common/OppStackActivity;", "Lcom/disney/wdpro/opp/dine/mvvm/core/navigation/NavigationProvider;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents;", "event", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleRouterEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel$MobileOrderRouterEvents;)V", "navigateToOrdersList", "navigateToLocationsList", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/disney/wdpro/aligator/c;", "getNavigator", "()Lcom/disney/wdpro/aligator/c;", "pauseVNManager", "resumeVNManager", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isDeepLink", "Z", "isQrCode", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterViewModel;", "viewModel", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/di/MobileOrderRouterActivitySubcomponent;", "activitySubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/di/MobileOrderRouterActivitySubcomponent;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderRouterActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderRouterActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterActivity\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n*L\n1#1,133:1\n65#2,2:134\n50#2:136\n67#2:137\n40#2,3:138\n43#2:142\n40#3:141\n*S KotlinDebug\n*F\n+ 1 MobileOrderRouterActivity.kt\ncom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterActivity\n*L\n52#1:134,2\n52#1:136\n52#1:137\n38#1:138,3\n38#1:142\n38#1:141\n*E\n"})
public final class MobileOrderRouterActivity extends OppStackActivity implements NavigationProvider {

    @NotNull
    private static final String MO_ROUTER_ACTIVITY_DEEPLINK_PARAM = "MO_ROUTER_ACTIVITY_DEEPLINK_PARAM";

    @NotNull
    private static final String MO_ROUTER_ACTIVITY_DEEPLINK_QR = "MO_ROUTER_ACTIVITY_DEEPLINK_QR";

    @Nullable
    private MobileOrderRouterActivitySubcomponent activitySubComponent;
    private boolean isDeepLink;
    private boolean isQrCode;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.router.presentation.b
        public final Object invoke() {
            return MobileOrderRouterActivity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderRouterViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/router/presentation/MobileOrderRouterActivity$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", MobileOrderRouterActivity.MO_ROUTER_ACTIVITY_DEEPLINK_PARAM, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, MobileOrderRouterActivity.MO_ROUTER_ACTIVITY_DEEPLINK_QR, "createIntentNavigation", "Lcom/disney/wdpro/aligator/IntentNavigationEntry;", "context", "Landroid/content/Context;", "isDeepLink", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isQrCode", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final IntentNavigationEntry createIntentNavigation(@NotNull Context context, boolean isDeepLink, boolean isQrCode) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) MobileOrderRouterActivity.class);
            intent.setFlags(67108864);
            intent.putExtra(MobileOrderRouterActivity.MO_ROUTER_ACTIVITY_DEEPLINK_PARAM, isDeepLink);
            intent.putExtra(MobileOrderRouterActivity.MO_ROUTER_ACTIVITY_DEEPLINK_QR, isQrCode);
            IntentNavigationEntry intentNavigationEntryM = new IntentNavigationEntry.b(intent).withLoginCheck().m();
            Intrinsics.checkNotNullExpressionValue(intentNavigationEntryM, "build(...)");
            return intentNavigationEntryM;
        }

        private Companion() {
        }
    }

    private final MobileOrderRouterViewModel getViewModel() {
        return (MobileOrderRouterViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRouterEvents(MobileOrderRouterViewModel.MobileOrderRouterEvents event) {
        if (Intrinsics.areEqual(event, MobileOrderRouterViewModel.MobileOrderRouterEvents.NavigateToLocationsList.INSTANCE)) {
            navigateToLocationsList();
        } else if (Intrinsics.areEqual(event, MobileOrderRouterViewModel.MobileOrderRouterEvents.NavigateToOrdersList.INSTANCE)) {
            navigateToOrdersList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToLocationsList() {
        ((d) this).navigator.o(new IntentNavigationEntry.b(MobileOrderHomeActivity.INSTANCE.createIntentNavigation(this, this.isDeepLink, this.isQrCode)).m());
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void navigateToOrdersList() {
        ((d) this).navigator.o(new IntentNavigationEntry.b(MyOrdersActivity.createIntentToMyOrders(this, (Class) null, MyOrdersActivity.MyOrdersNavigationEntry.DEEP_LINK)).withLoginCheck().m());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderRouterViewModel viewModel_delegate$lambda$0(MobileOrderRouterActivity mobileOrderRouterActivity) {
        return (MobileOrderRouterViewModel) v1.f(mobileOrderRouterActivity, mobileOrderRouterActivity.getViewModelFactory()).a(MobileOrderRouterViewModel.class);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.navigation.NavigationProvider
    @Nullable
    public c getNavigator() {
        return ((d) this).navigator;
    }

    @NotNull
    public final k<MobileOrderRouterViewModel> getViewModelFactory() {
        k<MobileOrderRouterViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCancelled() {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCancelled();
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeCommitted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeCommitted(fragment, z);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeProgressed(e eVar) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeProgressed(eVar);
    }

    public /* bridge */ /* synthetic */ void onBackStackChangeStarted(Fragment fragment, boolean z) {
        super/*androidx.fragment.app.FragmentManager.o*/.onBackStackChangeStarted(fragment, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OppDineComponentProvider application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.di.OppDineComponentProvider");
        this.activitySubComponent = application.getOppDineComponent().mobileOrderRouterActivitySubcomponent().navigationProvider(this).build();
        dagger.android.a.a(this);
        m0<MobileOrderRouterViewModel.MobileOrderRouterEvents> routerEvents = getViewModel().getRouterEvents();
        ViewModelExtKt.a(this, routerEvents);
        routerEvents.observe(this, new MobileOrderRouterActivity$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderRouterViewModel.MobileOrderRouterEvents, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.router.presentation.MobileOrderRouterActivity$onCreate$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m317invoke((MobileOrderRouterViewModel.MobileOrderRouterEvents) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m317invoke(MobileOrderRouterViewModel.MobileOrderRouterEvents mobileOrderRouterEvents) {
                this.$receiver$inlined.handleRouterEvents(mobileOrderRouterEvents);
            }
        }));
        n.b(this, (y) null, ComposableSingletons$MobileOrderRouterActivityKt.INSTANCE.m316getLambda$1462529529$opp_dine_ui_release(), 1, (Object) null);
        this.isDeepLink = getIntent().getBooleanExtra(MO_ROUTER_ACTIVITY_DEEPLINK_PARAM, false);
        this.isQrCode = getIntent().getBooleanExtra(MO_ROUTER_ACTIVITY_DEEPLINK_QR, false);
        hideHeaderNoAnimation();
        getViewModel().init();
    }

    public void pauseVNManager() {
    }

    public void resumeVNManager() {
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderRouterViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
