package com.disney.wdpro.ma.das.ui.detail.ui;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.u;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.das.ui.cancel.DasCancelActivity;
import com.disney.wdpro.ma.das.ui.common.ui.DasFragment;
import com.disney.wdpro.ma.das.ui.detail.compose.DasDetailEvent;
import com.disney.wdpro.ma.das.ui.detail.compose.DasDetailScreenKt;
import com.disney.wdpro.ma.das.ui.detail.compose.DasDetailUiState;
import com.disney.wdpro.ma.das.ui.detail.navigation.DasDetailNavData;
import com.disney.wdpro.ma.das.ui.errors.DasErrorBannerMsgsDataSource;
import com.disney.wdpro.ma.das.ui.errors.DasErrors;
import com.disney.wdpro.ma.jetpack.compose.core.MAFragmentComposeExtensionsKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.disney.wdpro.ma.support.banner.BannerAction;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.m;
import n1.v4;
import n1.w;
import org.bouncycastle.asn1.BERTags;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import zm0.i;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 92\u00020\u0001:\u00019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J$\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\"\u0010+\u001a\u00020\"2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020-2\b\u0010/\u001a\u0004\u0018\u000100H\u0017J\u0010\u00101\u001a\u00020\"2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020\"2\u0006\u00105\u001a\u000206H\u0002J\u0010\u00107\u001a\u00020\"2\u0006\u00108\u001a\u00020\u0011H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005X\u0094D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u0010j\u0002`\u00138\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001c\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006:²\u0006\n\u00105\u001a\u000206X\u008a\u0084\u0002"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/ui/DasDetailFragment;", "Lcom/disney/wdpro/ma/das/ui/common/ui/DasFragment;", "<init>", "()V", "screenLoaderTag", "", "getScreenLoaderTag", "()Ljava/lang/String;", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/das/ui/detail/ui/DasDetailViewModel;", "getViewModelFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrors;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerMsgsDataSource;", "Lcom/disney/wdpro/ma/das/ui/errors/DasErrorBannerFactory;", "getBannerFactory$ma_das_ui_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$ma_das_ui_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "navData", "Lcom/disney/wdpro/ma/das/ui/detail/navigation/DasDetailNavData;", "isInitialLoad", "", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/das/ui/detail/ui/DasDetailViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "handleEvent", "event", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailEvent;", "onUiStateChange", "uiState", "Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;", "showErrorBanner", "error", "Companion", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDasDetailFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DasDetailFragment.kt\ncom/disney/wdpro/ma/das/ui/detail/ui/DasDetailFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,159:1\n9#2,4:160\n10#3,3:164\n13#3:168\n10#4:167\n85#5:169\n1282#6,6:170\n1282#6,6:176\n*S KotlinDebug\n*F\n+ 1 DasDetailFragment.kt\ncom/disney/wdpro/ma/das/ui/detail/ui/DasDetailFragment\n*L\n54#1:160,4\n49#1:164,3\n49#1:168\n49#1:167\n78#1:169\n82#1:170,6\n83#1:176,6\n*E\n"})
public final class DasDetailFragment extends DasFragment {

    @NotNull
    private static final String ARG_DAS_DETAIL_NAV_DATA = "DAS_DETAIL_NAV_DATA";

    @Inject
    public BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory;
    private DasDetailNavData navData;

    @Inject
    public MAViewModelFactory<DasDetailViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private final String screenLoaderTag = "DasDetailLoader";
    private boolean isInitialLoad = true;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.das.ui.detail.ui.b
        public final Object invoke() {
            return DasDetailFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/das/ui/detail/ui/DasDetailFragment$Companion;", "", "<init>", "()V", "ARG_DAS_DETAIL_NAV_DATA", "", "newInstance", "Lcom/disney/wdpro/ma/das/ui/detail/ui/DasDetailFragment;", "navData", "Lcom/disney/wdpro/ma/das/ui/detail/navigation/DasDetailNavData;", "ma-das-ui_release"}, k = BERTags.BOOLEAN, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final DasDetailFragment newInstance(@NotNull DasDetailNavData navData) {
            Intrinsics.checkNotNullParameter(navData, "navData");
            DasDetailFragment dasDetailFragment = new DasDetailFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(DasDetailFragment.ARG_DAS_DETAIL_NAV_DATA, navData);
            dasDetailFragment.setArguments(bundle);
            return dasDetailFragment;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.detail.ui.DasDetailFragment$onCreateView$1, reason: invalid class name */
    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass1 extends AdaptedFunctionReference implements Function2<DasDetailUiState, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass1(Object obj) {
            super(2, obj, DasDetailFragment.class, "onUiStateChange", "onUiStateChange(Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailUiState;)V", 4);
        }

        public final Object invoke(DasDetailUiState dasDetailUiState, Continuation<? super Unit> continuation) {
            return DasDetailFragment.onCreateView$onUiStateChange((DasDetailFragment) ((AdaptedFunctionReference) this).receiver, dasDetailUiState, continuation);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.ma.das.ui.detail.ui.DasDetailFragment$onCreateView$2, reason: invalid class name */
    @Metadata(k = BERTags.BIT_STRING, mv = {BERTags.INTEGER, BERTags.INTEGER, 0}, xi = 48)
    static final /* synthetic */ class AnonymousClass2 extends AdaptedFunctionReference implements Function2<DasDetailEvent, Continuation<? super Unit>, Object>, SuspendFunction {
        AnonymousClass2(Object obj) {
            super(2, obj, DasDetailFragment.class, "handleEvent", "handleEvent(Lcom/disney/wdpro/ma/das/ui/detail/compose/DasDetailEvent;)V", 4);
        }

        public final Object invoke(DasDetailEvent dasDetailEvent, Continuation<? super Unit> continuation) {
            return DasDetailFragment.onCreateView$handleEvent((DasDetailFragment) ((AdaptedFunctionReference) this).receiver, dasDetailEvent, continuation);
        }
    }

    private final DasDetailViewModel getViewModel() {
        return (DasDetailViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void handleEvent(DasDetailEvent event) throws NoWhenBranchMatchedException {
        if (Intrinsics.areEqual(event, DasDetailEvent.CancelRequested.INSTANCE)) {
            DasCancelActivity.Companion companion = DasCancelActivity.INSTANCE;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            DasDetailNavData dasDetailNavData = this.navData;
            if (dasDetailNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                dasDetailNavData = null;
            }
            startActivityForResult(DasCancelActivity.Companion.createIntent$default(companion, contextRequireContext, dasDetailNavData.getEntitlementId(), null, 4, null), DasCancelActivity.STANDARD_MA_DETAIL_REFRESH_REQUEST_CODE);
            return;
        }
        if (!Intrinsics.areEqual(event, DasDetailEvent.CloseScreen.INSTANCE)) {
            if (!(event instanceof DasDetailEvent.MapRequested)) {
                throw new NoWhenBranchMatchedException();
            }
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((DasDetailEvent.MapRequested) event).getDeeplink())));
        } else {
            r activity = getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final DasDetailFragment newInstance(@NotNull DasDetailNavData dasDetailNavData) {
        return INSTANCE.newInstance(dasDetailNavData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ Object onCreateView$handleEvent(DasDetailFragment dasDetailFragment, DasDetailEvent dasDetailEvent, Continuation continuation) throws NoWhenBranchMatchedException {
        dasDetailFragment.handleEvent(dasDetailEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0(final DasDetailFragment dasDetailFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-890106708, i, -1, "com.disney.wdpro.ma.das.ui.detail.ui.DasDetailFragment.onCreateView.<anonymous> (DasDetailFragment.kt:77)");
            }
            final v4 v4VarA = w5.a.a(dasDetailFragment.getViewModel().getUiState(), (e0) null, (u.b) null, (CoroutineContext) null, mVar, 0, 7);
            MAHyperionThemeKt.MAHyperionTheme(null, null, null, v.e(898039777, true, new Function2() { // from class: com.disney.wdpro.ma.das.ui.detail.ui.a
                public final Object invoke(Object obj, Object obj2) {
                    return DasDetailFragment.onCreateView$lambda$0$1(this.a, v4VarA, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 3072, 7);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    private static final DasDetailUiState onCreateView$lambda$0$0(v4<? extends DasDetailUiState> v4Var) {
        return (DasDetailUiState) v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1(final DasDetailFragment dasDetailFragment, v4 v4Var, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(898039777, i, -1, "com.disney.wdpro.ma.das.ui.detail.ui.DasDetailFragment.onCreateView.<anonymous>.<anonymous> (DasDetailFragment.kt:79)");
            }
            DasDetailUiState dasDetailUiStateOnCreateView$lambda$0$0 = onCreateView$lambda$0$0(v4Var);
            boolean zP = mVar.P(dasDetailFragment);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.ma.das.ui.detail.ui.d
                    public final Object invoke() {
                        return DasDetailFragment.onCreateView$lambda$0$1$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            boolean zP2 = mVar.P(dasDetailFragment);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.das.ui.detail.ui.e
                    public final Object invoke(Object obj) {
                        return DasDetailFragment.onCreateView$lambda$0$1$1$0(this.a, (String) obj);
                    }
                };
                mVar.G(objN2);
            }
            DasDetailScreenKt.DasDetailScreen(dasDetailUiStateOnCreateView$lambda$0$0, function0, (Function1) objN2, null, mVar, 0, 8);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$0$0(DasDetailFragment dasDetailFragment) {
        dasDetailFragment.getViewModel().onCancelClicked();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreateView$lambda$0$1$1$0(DasDetailFragment dasDetailFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "deeplink");
        dasDetailFragment.getViewModel().onMapClicked(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final /* synthetic */ Object onCreateView$onUiStateChange(DasDetailFragment dasDetailFragment, DasDetailUiState dasDetailUiState, Continuation continuation) throws NoWhenBranchMatchedException {
        dasDetailFragment.onUiStateChange(dasDetailUiState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUiStateChange(DasDetailUiState uiState) throws NoWhenBranchMatchedException {
        if (uiState instanceof DasDetailUiState.Content) {
            com.disney.wdpro.support.dialog.c.e();
            getSnowballHeaderHelper().setTitle(new TextWithAccessibility(((DasDetailUiState.Content) uiState).getScreenTitle(), (String) null, 2, (DefaultConstructorMarker) null));
        } else if (uiState instanceof DasDetailUiState.Error) {
            showErrorBanner(((DasDetailUiState.Error) uiState).getError());
        } else {
            if (!Intrinsics.areEqual(uiState, DasDetailUiState.Loading.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            com.disney.wdpro.support.dialog.c.e();
        }
    }

    private final void showErrorBanner(DasErrors error) {
        getBannerFactory$ma_das_ui_release().showBannerForMessageType(error, new Function1() { // from class: com.disney.wdpro.ma.das.ui.detail.ui.f
            public final Object invoke(Object obj) {
                return DasDetailFragment.showErrorBanner$lambda$0(this.a, (BannerAction) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit showErrorBanner$lambda$0(DasDetailFragment dasDetailFragment, BannerAction bannerAction) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(bannerAction, "bannerAction");
        if (bannerAction instanceof BannerAction.Retry) {
            dasDetailFragment.getViewModel().retry();
        } else {
            if (!(bannerAction instanceof BannerAction.Dismiss)) {
                throw new NoWhenBranchMatchedException();
            }
            dasDetailFragment.getViewModel().onCloseClicked();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DasDetailViewModel viewModel_delegate$lambda$0(DasDetailFragment dasDetailFragment) {
        return (DasDetailViewModel) v1.d(dasDetailFragment, dasDetailFragment.getViewModelFactory$ma_das_ui_release()).a(DasDetailViewModel.class);
    }

    @NotNull
    public final BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> getBannerFactory$ma_das_ui_release() {
        BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @Override // com.disney.wdpro.ma.das.ui.common.ui.DasFragment
    @NotNull
    protected String getScreenLoaderTag() {
        return this.screenLoaderTag;
    }

    @NotNull
    public final MAViewModelFactory<DasDetailViewModel> getViewModelFactory$ma_das_ui_release() {
        MAViewModelFactory<DasDetailViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super/*androidx.fragment.app.Fragment*/.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1002 && resultCode == 1003) {
            r activity = getActivity();
            if (activity != null) {
                activity.setResult(-1);
            }
            r activity2 = getActivity();
            if (activity2 != null) {
                activity2.finish();
            }
        }
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super/*androidx.fragment.app.Fragment*/.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        DasDetailNavData dasDetailNavData = null;
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_DAS_DETAIL_NAV_DATA, DasDetailNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_DAS_DETAIL_NAV_DATA);
                parcelable = (DasDetailNavData) (parcelable2 instanceof DasDetailNavData ? parcelable2 : null);
            }
            dasDetailNavData = (DasDetailNavData) parcelable;
        }
        if (dasDetailNavData == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.navData = dasDetailNavData;
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getSnowballHeaderHelper().setTitle(TextWithAccessibility.Companion.empty());
        i iVarU = k.U(getViewModel().getUiState(), new AnonymousClass1(this));
        e0 viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        k.P(iVarU, f0.a(viewLifecycleOwner));
        i iVarU2 = k.U(getViewModel().getEvents(), new AnonymousClass2(this));
        e0 viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        k.P(iVarU2, f0.a(viewLifecycleOwner2));
        if (this.isInitialLoad) {
            this.isInitialLoad = false;
            DasDetailViewModel viewModel = getViewModel();
            DasDetailNavData dasDetailNavData = this.navData;
            if (dasDetailNavData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navData");
                dasDetailNavData = null;
            }
            viewModel.initFlow(dasDetailNavData.getEntitlementId());
        }
        return MAFragmentComposeExtensionsKt.setContent(this, v.c(-890106708, true, new Function2() { // from class: com.disney.wdpro.ma.das.ui.detail.ui.c
            public final Object invoke(Object obj, Object obj2) {
                return DasDetailFragment.onCreateView$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    public final void setBannerFactory$ma_das_ui_release(@NotNull BannerFactory<DasErrors, DasErrorBannerMsgsDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setViewModelFactory$ma_das_ui_release(@NotNull MAViewModelFactory<DasDetailViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
