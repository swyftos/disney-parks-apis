package com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenComposableKt;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.OrionReviewDetailsScreenState;
import com.disney.wdpro.ma.orion.compose.ui.review.detail.ReviewDetailBannerState;
import com.disney.wdpro.ma.orion.payments.domain.OrionPaymentFacilityInfo;
import com.disney.wdpro.ma.orion.payments.ui.OrionPaymentsSheetActivity;
import com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import com.disney.wdpro.ma.orion.ui.payments_modal.OrionPaymentCancelledException;
import com.disney.wdpro.ma.orion.ui.payments_modal.v2.OrionV2PaymentsSheetContract;
import com.disney.wdpro.ma.orion.ui.payments_modal.v2.OrionV2UiPaymentsBottomSheetActivity;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseSharedViewModel;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider;
import com.disney.wdpro.ma.orion.ui.review.purchase.OrionPurchaseReviewScreenConfig;
import com.disney.wdpro.ma.orion.ui.review.purchase.di.OrionOneClickDomainModule;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di.OrionGeniePlusV2ReviewDetailModule;
import com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.di.OrionGeniePlusV2ReviewDetailSubcomponent;
import com.disney.wdpro.ma.support.core.result.Result;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0002IJB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010$\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001b\u0010<\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020=8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u00109\u001a\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006O²\u0006\u000e\u0010L\u001a\u0004\u0018\u00010K8\nX\u008a\u0084\u0002²\u0006\u000e\u0010N\u001a\u0004\u0018\u00010M8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment;", "Landroidx/fragment/app/Fragment;", "Lim/a;", "<init>", "()V", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent;", "event", "", "handleEvents", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent;)V", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent$ProceedToOneClickPayment;", "launchOneClickPaymentSheet", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent$ProceedToOneClickPayment;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "", "onBackPressed", "()Z", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/analytics/o;", "getCrashHelper$orion_ui_release", "()Lcom/disney/wdpro/analytics/o;", "setCrashHelper$orion_ui_release", "(Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "getScreenConfig", "()Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;", "setScreenConfig", "(Lcom/disney/wdpro/ma/orion/ui/review/purchase/OrionPurchaseReviewScreenConfig;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel;", "viewModel", "Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseSharedViewModel;", "sharedViewModel$delegate", "getSharedViewModel", "()Lcom/disney/wdpro/ma/orion/ui/purchase/genie_plus/v2/OrionGeniePlusV2PurchaseSharedViewModel;", "sharedViewModel", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment$OrionGeniePlusV2ReviewDetailNavData;", "config", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment$OrionGeniePlusV2ReviewDetailNavData;", "Lg/c;", "Lcom/disney/wdpro/ma/orion/ui/payments_modal/v2/OrionV2UiPaymentsBottomSheetActivity$OrionUiPaymentSheetDataV2;", "oneClickPaymentActivityLauncher", "Lg/c;", "Companion", "OrionGeniePlusV2ReviewDetailNavData", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/OrionReviewDetailsScreenState;", "uiStateFlow", "Lcom/disney/wdpro/ma/orion/compose/ui/review/detail/ReviewDetailBannerState;", "uiBannerStateFlow", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nGeniePlusV2ReviewDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeniePlusV2ReviewDetailFragment.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment\n+ 2 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,192:1\n10#2,3:193\n13#2:197\n10#3:196\n85#4:198\n85#4:199\n*S KotlinDebug\n*F\n+ 1 GeniePlusV2ReviewDetailFragment.kt\ncom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment\n*L\n56#1:193,3\n56#1:197\n56#1:196\n126#1:198\n130#1:199\n*E\n"})
public final class GeniePlusV2ReviewDetailFragment extends Fragment implements im.a, TraceFieldInterface {

    @NotNull
    private static final String REVIEW_PURCHASE_CONFIG_KEY = "reviewPurchaseConfigKey";
    public Trace _nr_trace;
    private OrionGeniePlusV2ReviewDetailNavData config;

    @Inject
    public com.disney.wdpro.analytics.o crashHelper;

    @Inject
    public MAHeaderHelper headerHelper;

    @NotNull
    private final g.c<OrionV2UiPaymentsBottomSheetActivity.OrionUiPaymentSheetDataV2> oneClickPaymentActivityLauncher;

    @Inject
    public OrionPurchaseReviewScreenConfig screenConfig;

    @Inject
    public MAViewModelFactory<GeniePlusV2ReviewDetailViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.a
        public final Object invoke() {
            return GeniePlusV2ReviewDetailFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: sharedViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy sharedViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.b
        public final Object invoke() {
            return GeniePlusV2ReviewDetailFragment.sharedViewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment$Companion;", "", "<init>", "()V", "REVIEW_PURCHASE_CONFIG_KEY", "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment$OrionGeniePlusV2ReviewDetailNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final GeniePlusV2ReviewDetailFragment newInstance(@NotNull OrionGeniePlusV2ReviewDetailNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment = new GeniePlusV2ReviewDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(GeniePlusV2ReviewDetailFragment.REVIEW_PURCHASE_CONFIG_KEY, config);
            geniePlusV2ReviewDetailFragment.setArguments(bundle);
            return geniePlusV2ReviewDetailFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailFragment$onCreateView$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailsTitleDisplayState;"}, k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailFragment$onCreateView$1", f = "GeniePlusV2ReviewDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<GeniePlusV2ReviewDetailViewModel.ReviewDetailsTitleDisplayState, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment) {
            geniePlusV2ReviewDetailFragment.getViewModel().onCloseIconClicked();
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = GeniePlusV2ReviewDetailFragment.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(GeniePlusV2ReviewDetailViewModel.ReviewDetailsTitleDisplayState reviewDetailsTitleDisplayState, Continuation<? super Unit> continuation) {
            return create(reviewDetailsTitleDisplayState, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            GeniePlusV2ReviewDetailViewModel.ReviewDetailsTitleDisplayState reviewDetailsTitleDisplayState = (GeniePlusV2ReviewDetailViewModel.ReviewDetailsTitleDisplayState) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GeniePlusV2ReviewDetailFragment.this.getHeaderHelper().setTitle(reviewDetailsTitleDisplayState.getTitle());
            MAHeaderHelper headerHelper = GeniePlusV2ReviewDetailFragment.this.getHeaderHelper();
            final GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment = GeniePlusV2ReviewDetailFragment.this;
            headerHelper.setNavigationCloseIcon(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.e
                public final Object invoke() {
                    return GeniePlusV2ReviewDetailFragment.AnonymousClass1.invokeSuspend$lambda$0(geniePlusV2ReviewDetailFragment);
                }
            });
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailFragment$onCreateView$2, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, GeniePlusV2ReviewDetailFragment.class, "handleEvents", "handleEvents(Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailViewModel$ReviewDetailEvent;)V", 4);
        }

        public final Object invoke(GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent reviewDetailEvent, Continuation<? super Unit> continuation) {
            return GeniePlusV2ReviewDetailFragment.onCreateView$handleEvents((GeniePlusV2ReviewDetailFragment) ((AdaptedFunctionReference) this).receiver, reviewDetailEvent, continuation);
        }
    }

    public GeniePlusV2ReviewDetailFragment() {
        g.c<OrionV2UiPaymentsBottomSheetActivity.OrionUiPaymentSheetDataV2> cVarRegisterForActivityResult = registerForActivityResult(new OrionV2PaymentsSheetContract(), new g.a() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.c
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void a(Object obj) throws NoWhenBranchMatchedException {
                GeniePlusV2ReviewDetailFragment.oneClickPaymentActivityLauncher$lambda$0(this.a, (Result) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVarRegisterForActivityResult, "registerForActivityResult(...)");
        this.oneClickPaymentActivityLauncher = cVarRegisterForActivityResult;
    }

    private final OrionGeniePlusV2PurchaseSharedViewModel getSharedViewModel() {
        return (OrionGeniePlusV2PurchaseSharedViewModel) this.sharedViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final GeniePlusV2ReviewDetailViewModel getViewModel() {
        return (GeniePlusV2ReviewDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleEvents(GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent event) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(event, GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent.CloseScreenEvent.INSTANCE)) {
            requireActivity().finish();
            return;
        }
        if (event instanceof GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent.ProceedToOneClickPayment) {
            launchOneClickPaymentSheet((GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent.ProceedToOneClickPayment) event);
        } else {
            if (!(event instanceof GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent.AddAnotherClickEvent)) {
                throw new NoWhenBranchMatchedException();
            }
            getSharedViewModel().setAddAnotherFlow(true);
            getSharedViewModel().removeCloseNavigationIcon();
        }
    }

    private final void launchOneClickPaymentSheet(GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent.ProceedToOneClickPayment event) {
        this.oneClickPaymentActivityLauncher.a(new OrionV2UiPaymentsBottomSheetActivity.OrionUiPaymentSheetDataV2(event.getReviewPassThroughData(), new OrionPaymentsSheetActivity.PaymentSheetConfiguration(OrionPaymentsSheetActivity.PaymentSheetConfiguration.OrderType.GENIE, event.getOrderInformation(), new OrionPaymentsSheetActivity.PaymentSheetConfiguration.ExternalNavigationData(event.getReturnDeeplink(), event.getCompletionDeepLink()), event.getReviewPassThroughData().getAnalyticsData(), (OrionPaymentFacilityInfo) null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ Object onCreateView$handleEvents(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment, GeniePlusV2ReviewDetailViewModel.ReviewDetailEvent reviewDetailEvent, Continuation continuation) throws NoWhenBranchMatchedException {
        geniePlusV2ReviewDetailFragment.handleEvents(reviewDetailEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-354495638, i, -1, "com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.GeniePlusV2ReviewDetailFragment.onCreateView.<anonymous> (GeniePlusV2ReviewDetailFragment.kt:125)");
            }
            OrionReviewDetailsScreenState orionReviewDetailsScreenStateOnCreateView$lambda$0$0 = onCreateView$lambda$0$0(j4.a(geniePlusV2ReviewDetailFragment.getViewModel().getUiStateFlow(), (CoroutineContext) null, mVar, 0, 1));
            if (orionReviewDetailsScreenStateOnCreateView$lambda$0$0 == null) {
                mVar.s(545128469);
            } else {
                mVar.s(545128470);
                OrionReviewDetailsScreenComposableKt.OrionReviewDetailsScreenComposable(orionReviewDetailsScreenStateOnCreateView$lambda$0$0, mVar, OrionReviewDetailsScreenState.$stable);
            }
            mVar.q();
            ReviewDetailBannerState reviewDetailBannerStateOnCreateView$lambda$0$2 = onCreateView$lambda$0$2(j4.a(geniePlusV2ReviewDetailFragment.getViewModel().getBannerStateFlow(), (CoroutineContext) null, mVar, 0, 1));
            if (reviewDetailBannerStateOnCreateView$lambda$0$2 == null) {
                mVar.s(545337006);
            } else {
                mVar.s(545337007);
                OrionReviewDetailsScreenComposableKt.OrionReviewBannerComposable(reviewDetailBannerStateOnCreateView$lambda$0$2, mVar, 0);
            }
            mVar.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final OrionReviewDetailsScreenState onCreateView$lambda$0$0(v4<OrionReviewDetailsScreenState> v4Var) {
        return (OrionReviewDetailsScreenState) v4Var.getValue();
    }

    private static final ReviewDetailBannerState onCreateView$lambda$0$2(v4<? extends ReviewDetailBannerState> v4Var) {
        return (ReviewDetailBannerState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void oneClickPaymentActivityLauncher$lambda$0(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment, Result result) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof Result.Success) {
            androidx.fragment.app.r activity = geniePlusV2ReviewDetailFragment.getActivity();
            if (activity != null) {
                activity.finish();
                return;
            }
            return;
        }
        if (!(result instanceof Result.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        Result.Failure failure = (Result.Failure) result;
        if (failure.getException() instanceof OrionPaymentCancelledException) {
            geniePlusV2ReviewDetailFragment.getViewModel().onOneClickPaymentCancelled();
        } else {
            geniePlusV2ReviewDetailFragment.getCrashHelper$orion_ui_release().recordHandledException(failure.getException());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionGeniePlusV2PurchaseSharedViewModel sharedViewModel_delegate$lambda$0(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment) {
        return (OrionGeniePlusV2PurchaseSharedViewModel) v1.e(geniePlusV2ReviewDetailFragment.requireActivity()).a(OrionGeniePlusV2PurchaseSharedViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GeniePlusV2ReviewDetailViewModel viewModel_delegate$lambda$0(GeniePlusV2ReviewDetailFragment geniePlusV2ReviewDetailFragment) {
        return (GeniePlusV2ReviewDetailViewModel) v1.d(geniePlusV2ReviewDetailFragment, geniePlusV2ReviewDetailFragment.getViewModelFactory$orion_ui_release()).a(GeniePlusV2ReviewDetailViewModel.class);
    }

    @NotNull
    public final com.disney.wdpro.analytics.o getCrashHelper$orion_ui_release() {
        com.disney.wdpro.analytics.o oVar = this.crashHelper;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("crashHelper");
        return null;
    }

    @NotNull
    public final MAHeaderHelper getHeaderHelper() {
        MAHeaderHelper mAHeaderHelper = this.headerHelper;
        if (mAHeaderHelper != null) {
            return mAHeaderHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerHelper");
        return null;
    }

    @NotNull
    public final OrionPurchaseReviewScreenConfig getScreenConfig() {
        OrionPurchaseReviewScreenConfig orionPurchaseReviewScreenConfig = this.screenConfig;
        if (orionPurchaseReviewScreenConfig != null) {
            return orionPurchaseReviewScreenConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<GeniePlusV2ReviewDetailViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<GeniePlusV2ReviewDetailViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public boolean onBackPressed() {
        return getViewModel().onBackPressed();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        TraceMachine.startTracing("GeniePlusV2ReviewDetailFragment");
        try {
            TraceMachine.enterMethod(this._nr_trace, "GeniePlusV2ReviewDetailFragment#onCreate", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "GeniePlusV2ReviewDetailFragment#onCreate", (ArrayList) null);
        }
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        OrionGeniePlusV2ReviewDetailNavData orionGeniePlusV2ReviewDetailNavData = arguments != null ? (OrionGeniePlusV2ReviewDetailNavData) arguments.getParcelable(REVIEW_PURCHASE_CONFIG_KEY) : null;
        if (orionGeniePlusV2ReviewDetailNavData != null) {
            this.config = orionGeniePlusV2ReviewDetailNavData;
            TraceMachine.exitMethod();
        } else {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Required value was null.");
            TraceMachine.exitMethod();
            throw illegalArgumentException;
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "GeniePlusV2ReviewDetailFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "GeniePlusV2ReviewDetailFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OrionGeniePlusV2PurchaseActivitySubcomponentProvider orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider");
        OrionGeniePlusV2ReviewDetailSubcomponent.Builder v2FlexReviewPurchaseSubComponentBuilder = orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity.getGeniePlusPurchaseActivitySubComponent().getV2FlexReviewPurchaseSubComponentBuilder();
        ScreenNavigationHelper screenNavigationHelperRequireActivity = requireActivity();
        Intrinsics.checkNotNull(screenNavigationHelperRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.common.ScreenNavigationHelper");
        OrionGeniePlusV2ReviewDetailSubcomponent.Builder builderReviewPurchaseModule = v2FlexReviewPurchaseSubComponentBuilder.reviewPurchaseModule(new OrionGeniePlusV2ReviewDetailModule(this, screenNavigationHelperRequireActivity.getNavigator()));
        androidx.fragment.app.r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        builderReviewPurchaseModule.oneClickDomainModule(new OrionOneClickDomainModule(rVarRequireActivity)).build().inject(this);
        GeniePlusV2ReviewDetailViewModel viewModel = getViewModel();
        OrionGeniePlusV2ReviewDetailNavData orionGeniePlusV2ReviewDetailNavData = this.config;
        if (orionGeniePlusV2ReviewDetailNavData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionGeniePlusV2ReviewDetailNavData = null;
        }
        String orderId = orionGeniePlusV2ReviewDetailNavData.getOrderId();
        OrionGeniePlusV2ReviewDetailNavData orionGeniePlusV2ReviewDetailNavData2 = this.config;
        if (orionGeniePlusV2ReviewDetailNavData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionGeniePlusV2ReviewDetailNavData2 = null;
        }
        Set<String> selectedGuests = orionGeniePlusV2ReviewDetailNavData2.getSelectedGuests();
        OrionGeniePlusV2ReviewDetailNavData orionGeniePlusV2ReviewDetailNavData3 = this.config;
        if (orionGeniePlusV2ReviewDetailNavData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionGeniePlusV2ReviewDetailNavData3 = null;
        }
        String completionDeepLink = orionGeniePlusV2ReviewDetailNavData3.getCompletionDeepLink();
        OrionGeniePlusV2ReviewDetailNavData orionGeniePlusV2ReviewDetailNavData4 = this.config;
        if (orionGeniePlusV2ReviewDetailNavData4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionGeniePlusV2ReviewDetailNavData4 = null;
        }
        LocalDate availDate = orionGeniePlusV2ReviewDetailNavData4.getAvailDate();
        boolean zIsOneClickPurchaseEnabled = getScreenConfig().isOneClickPurchaseEnabled();
        boolean zIsDayPrior = getSharedViewModel().isDayPrior();
        OrionGeniePlusV2ReviewDetailNavData orionGeniePlusV2ReviewDetailNavData5 = this.config;
        if (orionGeniePlusV2ReviewDetailNavData5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionGeniePlusV2ReviewDetailNavData5 = null;
        }
        Set<String> onboardedIds = orionGeniePlusV2ReviewDetailNavData5.getOnboardedIds();
        OrionGeniePlusV2ReviewDetailNavData orionGeniePlusV2ReviewDetailNavData6 = this.config;
        if (orionGeniePlusV2ReviewDetailNavData6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            orionGeniePlusV2ReviewDetailNavData6 = null;
        }
        viewModel.initFlow(orderId, selectedGuests, completionDeepLink, availDate, zIsOneClickPurchaseEnabled, zIsDayPrior, onboardedIds, orionGeniePlusV2ReviewDetailNavData6.getCameFromIntroScreen());
        zm0.k.P(zm0.k.U(getViewModel().getScreenTitleFlow(), new AnonymousClass1(null)), f0.a(this));
        zm0.i iVarU = zm0.k.U(getViewModel().getEventsFlow(), new AnonymousClass2(this));
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        zm0.k.P(iVarU, f0.a(viewLifecycleOwner));
        ComposeView content = MAFragmentComposeExtensionsKt.setContent(this, v.c(-354495638, true, new Function2() { // from class: com.disney.wdpro.ma.orion.ui.review.purchase.genie_plus.v2.d
            public final Object invoke(Object obj, Object obj2) {
                return GeniePlusV2ReviewDetailFragment.onCreateView$lambda$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        TraceMachine.exitMethod();
        return content;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setCrashHelper$orion_ui_release(@NotNull com.disney.wdpro.analytics.o oVar) {
        Intrinsics.checkNotNullParameter(oVar, "<set-?>");
        this.crashHelper = oVar;
    }

    public final void setHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.headerHelper = mAHeaderHelper;
    }

    public final void setScreenConfig(@NotNull OrionPurchaseReviewScreenConfig orionPurchaseReviewScreenConfig) {
        Intrinsics.checkNotNullParameter(orionPurchaseReviewScreenConfig, "<set-?>");
        this.screenConfig = orionPurchaseReviewScreenConfig;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<GeniePlusV2ReviewDetailViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JS\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0006\u0010\u001f\u001a\u00020 J\u0013\u0010!\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020 HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\u0016\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006+"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/review/purchase/genie_plus/v2/GeniePlusV2ReviewDetailFragment$OrionGeniePlusV2ReviewDetailNavData;", "Landroid/os/Parcelable;", OrionDeepLinkConstants.ORDER_ID_KEY, "", "selectedGuests", "", OrionDeepLinkConstants.COMPLETION_DEEP_LINK_KEY, "availDate", "Ljava/time/LocalDate;", "onboardedIds", "cameFromIntroScreen", "", "<init>", "(Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/time/LocalDate;Ljava/util/Set;Z)V", "getOrderId", "()Ljava/lang/String;", "getSelectedGuests", "()Ljava/util/Set;", "getCompletionDeepLink", "getAvailDate", "()Ljava/time/LocalDate;", "getOnboardedIds", "getCameFromIntroScreen", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionGeniePlusV2ReviewDetailNavData implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<OrionGeniePlusV2ReviewDetailNavData> CREATOR = new Creator();

        @NotNull
        private final LocalDate availDate;
        private final boolean cameFromIntroScreen;

        @Nullable
        private final String completionDeepLink;

        @NotNull
        private final Set<String> onboardedIds;

        @NotNull
        private final String orderId;

        @NotNull
        private final Set<String> selectedGuests;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<OrionGeniePlusV2ReviewDetailNavData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusV2ReviewDetailNavData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                int i = parcel.readInt();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i);
                for (int i2 = 0; i2 != i; i2++) {
                    linkedHashSet.add(parcel.readString());
                }
                String string2 = parcel.readString();
                LocalDate localDate = (LocalDate) parcel.readSerializable();
                int i3 = parcel.readInt();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    linkedHashSet2.add(parcel.readString());
                }
                return new OrionGeniePlusV2ReviewDetailNavData(string, linkedHashSet, string2, localDate, linkedHashSet2, parcel.readInt() != 0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final OrionGeniePlusV2ReviewDetailNavData[] newArray(int i) {
                return new OrionGeniePlusV2ReviewDetailNavData[i];
            }
        }

        public OrionGeniePlusV2ReviewDetailNavData(@NotNull String str, @NotNull Set<String> set, @Nullable String str2, @NotNull LocalDate localDate, @NotNull Set<String> set2, boolean z) {
            Intrinsics.checkNotNullParameter(str, OrionDeepLinkConstants.ORDER_ID_KEY);
            Intrinsics.checkNotNullParameter(set, "selectedGuests");
            Intrinsics.checkNotNullParameter(localDate, "availDate");
            Intrinsics.checkNotNullParameter(set2, "onboardedIds");
            this.orderId = str;
            this.selectedGuests = set;
            this.completionDeepLink = str2;
            this.availDate = localDate;
            this.onboardedIds = set2;
            this.cameFromIntroScreen = z;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OrionGeniePlusV2ReviewDetailNavData copy$default(OrionGeniePlusV2ReviewDetailNavData orionGeniePlusV2ReviewDetailNavData, String str, Set set, String str2, LocalDate localDate, Set set2, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                str = orionGeniePlusV2ReviewDetailNavData.orderId;
            }
            if ((i & 2) != 0) {
                set = orionGeniePlusV2ReviewDetailNavData.selectedGuests;
            }
            if ((i & 4) != 0) {
                str2 = orionGeniePlusV2ReviewDetailNavData.completionDeepLink;
            }
            if ((i & 8) != 0) {
                localDate = orionGeniePlusV2ReviewDetailNavData.availDate;
            }
            if ((i & 16) != 0) {
                set2 = orionGeniePlusV2ReviewDetailNavData.onboardedIds;
            }
            if ((i & 32) != 0) {
                z = orionGeniePlusV2ReviewDetailNavData.cameFromIntroScreen;
            }
            Set set3 = set2;
            boolean z2 = z;
            return orionGeniePlusV2ReviewDetailNavData.copy(str, set, str2, localDate, set3, z2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final Set<String> component2() {
            return this.selectedGuests;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final LocalDate getAvailDate() {
            return this.availDate;
        }

        @NotNull
        public final Set<String> component5() {
            return this.onboardedIds;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @NotNull
        public final OrionGeniePlusV2ReviewDetailNavData copy(@NotNull String orderId, @NotNull Set<String> selectedGuests, @Nullable String completionDeepLink, @NotNull LocalDate availDate, @NotNull Set<String> onboardedIds, boolean cameFromIntroScreen) {
            Intrinsics.checkNotNullParameter(orderId, OrionDeepLinkConstants.ORDER_ID_KEY);
            Intrinsics.checkNotNullParameter(selectedGuests, "selectedGuests");
            Intrinsics.checkNotNullParameter(availDate, "availDate");
            Intrinsics.checkNotNullParameter(onboardedIds, "onboardedIds");
            return new OrionGeniePlusV2ReviewDetailNavData(orderId, selectedGuests, completionDeepLink, availDate, onboardedIds, cameFromIntroScreen);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionGeniePlusV2ReviewDetailNavData)) {
                return false;
            }
            OrionGeniePlusV2ReviewDetailNavData orionGeniePlusV2ReviewDetailNavData = (OrionGeniePlusV2ReviewDetailNavData) other;
            return Intrinsics.areEqual(this.orderId, orionGeniePlusV2ReviewDetailNavData.orderId) && Intrinsics.areEqual(this.selectedGuests, orionGeniePlusV2ReviewDetailNavData.selectedGuests) && Intrinsics.areEqual(this.completionDeepLink, orionGeniePlusV2ReviewDetailNavData.completionDeepLink) && Intrinsics.areEqual(this.availDate, orionGeniePlusV2ReviewDetailNavData.availDate) && Intrinsics.areEqual(this.onboardedIds, orionGeniePlusV2ReviewDetailNavData.onboardedIds) && this.cameFromIntroScreen == orionGeniePlusV2ReviewDetailNavData.cameFromIntroScreen;
        }

        @NotNull
        public final LocalDate getAvailDate() {
            return this.availDate;
        }

        public final boolean getCameFromIntroScreen() {
            return this.cameFromIntroScreen;
        }

        @Nullable
        public final String getCompletionDeepLink() {
            return this.completionDeepLink;
        }

        @NotNull
        public final Set<String> getOnboardedIds() {
            return this.onboardedIds;
        }

        @NotNull
        public final String getOrderId() {
            return this.orderId;
        }

        @NotNull
        public final Set<String> getSelectedGuests() {
            return this.selectedGuests;
        }

        public int hashCode() {
            int iHashCode = ((this.orderId.hashCode() * 31) + this.selectedGuests.hashCode()) * 31;
            String str = this.completionDeepLink;
            return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.availDate.hashCode()) * 31) + this.onboardedIds.hashCode()) * 31) + Boolean.hashCode(this.cameFromIntroScreen);
        }

        @NotNull
        public String toString() {
            return "OrionGeniePlusV2ReviewDetailNavData(orderId=" + this.orderId + ", selectedGuests=" + this.selectedGuests + ", completionDeepLink=" + this.completionDeepLink + ", availDate=" + this.availDate + ", onboardedIds=" + this.onboardedIds + ", cameFromIntroScreen=" + this.cameFromIntroScreen + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.orderId);
            Set<String> set = this.selectedGuests;
            dest.writeInt(set.size());
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                dest.writeString(it.next());
            }
            dest.writeString(this.completionDeepLink);
            dest.writeSerializable(this.availDate);
            Set<String> set2 = this.onboardedIds;
            dest.writeInt(set2.size());
            Iterator<String> it2 = set2.iterator();
            while (it2.hasNext()) {
                dest.writeString(it2.next());
            }
            dest.writeInt(this.cameFromIntroScreen ? 1 : 0);
        }

        public /* synthetic */ OrionGeniePlusV2ReviewDetailNavData(String str, Set set, String str2, LocalDate localDate, Set set2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, set, (i & 4) != 0 ? null : str2, localDate, set2, z);
        }
    }
}
