package com.disney.wdpro.ma.orion.ui.legal.v2;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.compose.ui.e;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MABannerConfig;
import com.disney.wdpro.ma.jetpack.compose.composable.error_banner.MAErrorBannerComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalPolicyUiModel;
import com.disney.wdpro.ma.orion.domain.repositories.planning.model.PlanningOrderProductDomainModel;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionAnalyticsProductType;
import com.disney.wdpro.ma.orion.ui.common.compose.helper.ExtensionsKt;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider;
import com.disney.wdpro.ma.orion.ui.legal.v2.di.OrionLegalDetailsModalV2Module;
import com.disney.wdpro.ma.support.core.common.DaggerOptionalBaseActivity;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import d.n;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import n1.m;
import n1.v4;
import n1.w;
import n1.y;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\b\u0010\u001a\u001a\u00020\u0016H\u0016R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001c²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2Activity;", "Lcom/disney/wdpro/ma/support/core/common/DaggerOptionalBaseActivity;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", OrionDeepLinkConstants.POLICY_TYPE_KEY, "", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onModalDismissed", OrionDeepLinkConstants.FINISH_KEY, "Companion", "orion-ui_release", "uiStateFlow", "Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2ViewModel$OrionLegalDetailsScreenState;"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionLegalDetailsModalV2Activity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLegalDetailsModalV2Activity.kt\ncom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2Activity\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$2\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,105:1\n16#2,3:106\n19#2:110\n16#3:109\n1282#4,6:111\n85#5:117\n*S KotlinDebug\n*F\n+ 1 OrionLegalDetailsModalV2Activity.kt\ncom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2Activity\n*L\n33#1:106,3\n33#1:110\n33#1:109\n64#1:111,6\n55#1:117\n*E\n"})
public final class OrionLegalDetailsModalV2Activity extends DaggerOptionalBaseActivity {

    @NotNull
    private static final String ARG_POLICY_TYPE = "ARG_POLICY_TYPE";

    @NotNull
    private static final String ARG_PRODUCT_NAME = "ARG_PRODUCT_NAME";

    @NotNull
    private static final String ARG_PRODUCT_TYPE = "ARG_PRODUCT_TYPE";

    @NotNull
    private static final String ARG_PURCHASED_PRODUCT_TYPE = "ARG_PURCHASED_PRODUCT_TYPE";
    private String policyType;

    @Nullable
    private String productName;
    private OrionAnalyticsProductType productType;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.legal.v2.b
        public final Object invoke() {
            return OrionLegalDetailsModalV2Activity.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionLegalDetailsModalV2ViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/legal/v2/OrionLegalDetailsModalV2Activity$Companion;", "", "<init>", "()V", OrionLegalDetailsModalV2Activity.ARG_PRODUCT_NAME, "", OrionLegalDetailsModalV2Activity.ARG_POLICY_TYPE, OrionLegalDetailsModalV2Activity.ARG_PRODUCT_TYPE, OrionLegalDetailsModalV2Activity.ARG_PURCHASED_PRODUCT_TYPE, "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", OppServicesCrashHelper.OPP_SERVICES_ERROR_PRODUCT_NAME, OrionDeepLinkConstants.POLICY_TYPE_KEY, ServicesConstants.PRODUCT_TYPE, "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionAnalyticsProductType;", "purchasedProductType", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Intent createIntent(@NotNull Context context, @Nullable String productName, @Nullable String policyType, @NotNull OrionAnalyticsProductType productType, @Nullable PlanningOrderProductDomainModel.ProductType purchasedProductType) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(productType, ServicesConstants.PRODUCT_TYPE);
            Intent intent = new Intent(context, (Class<?>) OrionLegalDetailsModalV2Activity.class);
            intent.putExtra(OrionLegalDetailsModalV2Activity.ARG_PRODUCT_NAME, productName);
            intent.putExtra(OrionLegalDetailsModalV2Activity.ARG_POLICY_TYPE, policyType);
            intent.putExtra(OrionLegalDetailsModalV2Activity.ARG_PURCHASED_PRODUCT_TYPE, purchasedProductType != null ? purchasedProductType.name() : null);
            intent.putExtra(OrionLegalDetailsModalV2Activity.ARG_PRODUCT_TYPE, productType.name());
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2Activity$onCreate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, OrionLegalDetailsModalV2Activity.class, "onModalDismissed", "onModalDismissed()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m465invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m465invoke() {
            ((OrionLegalDetailsModalV2Activity) ((CallableReference) this).receiver).onModalDismissed();
        }
    }

    private final OrionLegalDetailsModalV2ViewModel getViewModel() {
        return (OrionLegalDetailsModalV2ViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreate$lambda$0(OrionLegalDetailsModalV2Activity orionLegalDetailsModalV2Activity, m mVar, int i) throws NoWhenBranchMatchedException {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(89825137, i, -1, "com.disney.wdpro.ma.orion.ui.legal.v2.OrionLegalDetailsModalV2Activity.onCreate.<anonymous> (OrionLegalDetailsModalV2Activity.kt:54)");
            }
            OrionLegalDetailsModalV2ViewModel.OrionLegalDetailsScreenState orionLegalDetailsScreenStateOnCreate$lambda$0$0 = onCreate$lambda$0$0(ExtensionsKt.collectAsStateLifecycleAware(orionLegalDetailsModalV2Activity.getViewModel().getUiStateFlow(), null, mVar, 0, 1));
            if (orionLegalDetailsScreenStateOnCreate$lambda$0$0 instanceof OrionLegalDetailsModalV2ViewModel.OrionLegalDetailsScreenState.Error) {
                mVar.s(-893547574);
                MAErrorBannerComposableKt.MAErrorBannerComposable(((OrionLegalDetailsModalV2ViewModel.OrionLegalDetailsScreenState.Error) orionLegalDetailsScreenStateOnCreate$lambda$0$0).getBannerConfig(), (e) null, mVar, MABannerConfig.$stable, 2);
                mVar.q();
            } else if (orionLegalDetailsScreenStateOnCreate$lambda$0$0 instanceof OrionLegalDetailsModalV2ViewModel.OrionLegalDetailsScreenState.ContentRetrieved) {
                mVar.s(-721554809);
                OrionLegalPolicyUiModel screenContent = ((OrionLegalDetailsModalV2ViewModel.OrionLegalDetailsScreenState.ContentRetrieved) orionLegalDetailsScreenStateOnCreate$lambda$0$0).getScreenContent();
                boolean zP = mVar.P(orionLegalDetailsModalV2Activity);
                Object objN = mVar.N();
                if (zP || objN == m.a.a()) {
                    objN = new OrionLegalDetailsModalV2Activity$onCreate$2$1$1$1(orionLegalDetailsModalV2Activity);
                    mVar.G(objN);
                }
                OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable-ww6aTOc((e) null, screenContent, (KFunction) objN, 0L, mVar, OrionLegalPolicyUiModel.$stable << 3, 9);
                mVar.q();
            } else {
                if (!Intrinsics.areEqual(orionLegalDetailsScreenStateOnCreate$lambda$0$0, OrionLegalDetailsModalV2ViewModel.OrionLegalDetailsScreenState.Nothing.INSTANCE)) {
                    mVar.s(-721562811);
                    mVar.q();
                    throw new NoWhenBranchMatchedException();
                }
                mVar.s(-893118224);
                mVar.q();
            }
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final OrionLegalDetailsModalV2ViewModel.OrionLegalDetailsScreenState onCreate$lambda$0$0(v4<? extends OrionLegalDetailsModalV2ViewModel.OrionLegalDetailsScreenState> v4Var) {
        return (OrionLegalDetailsModalV2ViewModel.OrionLegalDetailsScreenState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onModalDismissed() {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionLegalDetailsModalV2ViewModel viewModel_delegate$lambda$0(OrionLegalDetailsModalV2Activity orionLegalDetailsModalV2Activity) {
        return (OrionLegalDetailsModalV2ViewModel) v1.f(orionLegalDetailsModalV2Activity, orionLegalDetailsModalV2Activity.getViewModelFactory$orion_ui_release()).a(OrionLegalDetailsModalV2ViewModel.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void finish() {
        super/*android.app.Activity*/.finish();
        int i = R.anim.do_nothing;
        overridePendingTransition(i, i);
    }

    @NotNull
    public final MAViewModelFactory<OrionLegalDetailsModalV2ViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionLegalDetailsModalV2ViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        super/*com.disney.wdpro.commons.d*/.onCreate(savedInstanceState);
        ComponentCallbacks2 application = getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.di.OrionUiSubComponentProvider");
        ((OrionUiSubComponentProvider) application).getOrionUiSubComponent().getActivitySubComponent().plus(new OrionLegalDetailsModalV2Module(this)).inject(this);
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra(ARG_PRODUCT_TYPE)) == null) {
            stringExtra = "";
        }
        this.productType = OrionAnalyticsProductType.valueOf(stringExtra);
        Intent intent2 = getIntent();
        if (intent2 == null || (stringExtra2 = intent2.getStringExtra(ARG_POLICY_TYPE)) == null) {
            stringExtra2 = "";
        }
        this.policyType = stringExtra2;
        Intent intent3 = getIntent();
        this.productName = intent3 != null ? intent3.getStringExtra(ARG_PRODUCT_NAME) : null;
        OrionLegalDetailsModalV2ViewModel viewModel = getViewModel();
        String str2 = this.policyType;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(OrionDeepLinkConstants.POLICY_TYPE_KEY);
            str2 = null;
        }
        OrionAnalyticsProductType orionAnalyticsProductType = this.productType;
        if (orionAnalyticsProductType == null) {
            Intrinsics.throwUninitializedPropertyAccessException(ServicesConstants.PRODUCT_TYPE);
            orionAnalyticsProductType = null;
        }
        Intent intent4 = getIntent();
        if (intent4 != null && (stringExtra3 = intent4.getStringExtra(ARG_PURCHASED_PRODUCT_TYPE)) != null) {
            str = stringExtra3;
        }
        viewModel.initialize(str2, orionAnalyticsProductType, str, new AnonymousClass1(this));
        n.b(this, (y) null, v.c(89825137, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.legal.v2.a
            public final Object invoke(Object obj, Object obj2) {
                return OrionLegalDetailsModalV2Activity.onCreate$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }), 1, (Object) null);
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionLegalDetailsModalV2ViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
