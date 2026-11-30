package com.disney.wdpro.ma.orion.ui.dead_end;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionDeadEndBinding;
import com.disney.wdpro.ma.orion.ui.dead_end.di.OrionDeadEndModule;
import com.disney.wdpro.ma.orion.ui.dead_end.di.OrionDeadEndSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.support.assets.view.MAAssetView;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADrawable;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableFactoryProvider;
import com.disney.wdpro.ma.view_commons.MAAssetTypeConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfig;
import com.disney.wdpro.ma.view_commons.MATextStyleConfigKt;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.dimension.MASize;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020+H\u0016J\u0012\u0010,\u001a\u00020+2\b\u0010(\u001a\u0004\u0018\u00010)H\u0017J\u0010\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020/H\u0002J\u0014\u00100\u001a\u00020+*\u0002012\u0006\u00102\u001a\u000203H\u0002R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010\u001d\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndFragment;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "pixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "getPixelDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setPixelDimensionTransformer", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionDeadEndBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionDeadEndBinding;", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onActivityCreated", "onUIStateChange", "state", "Lcom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndViewModel$UIState;", "applyIconConfig", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "iconConfig", "Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDeadEndFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDeadEndFragment.kt\ncom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,129:1\n9#2,4:130\n1#3:134\n10#4,3:135\n13#4:139\n10#5:138\n*S KotlinDebug\n*F\n+ 1 OrionDeadEndFragment.kt\ncom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndFragment\n*L\n71#1:130,4\n46#1:135,3\n46#1:139\n46#1:138\n*E\n"})
public final class OrionDeadEndFragment extends OrionFragment {

    @NotNull
    private static final String ARG_DEAD_END_CONFIG = "ARG_DEAD_END_CONFIG";

    @Nullable
    private FragmentOrionDeadEndBinding _binding;

    @Inject
    public MAHeaderHelper headerHelper;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> pixelDimensionTransformer;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.dead_end.a
        public final Object invoke() {
            return OrionDeadEndFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionDeadEndViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndFragment$Companion;", "", "<init>", "()V", OrionDeadEndFragment.ARG_DEAD_END_CONFIG, "", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/dead_end/OrionDeadEndNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionDeadEndFragment createNewInstance(@NotNull OrionDeadEndNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionDeadEndFragment orionDeadEndFragment = new OrionDeadEndFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionDeadEndFragment.ARG_DEAD_END_CONFIG, config);
            orionDeadEndFragment.setArguments(bundle);
            return orionDeadEndFragment;
        }

        private Companion() {
        }
    }

    private final void applyIconConfig(MAAssetView mAAssetView, MAAssetTypeConfig mAAssetTypeConfig) {
        Context context = mAAssetView.getContext();
        MADimensionSpecTransformer dimensionSpecTransformer = mAAssetTypeConfig.getDimensionSpecTransformer();
        Intrinsics.checkNotNull(context);
        Pair pair = TuplesKt.to(dimensionSpecTransformer.transform(context, mAAssetTypeConfig.getSize().getWidth()), dimensionSpecTransformer.transform(context, mAAssetTypeConfig.getSize().getHeight()));
        MADimensionSpec.MADimensionInPx mADimensionInPx = (MADimensionSpec.MADimensionInPx) pair.component1();
        MADimensionSpec.MADimensionInPx mADimensionInPx2 = (MADimensionSpec.MADimensionInPx) pair.component2();
        mAAssetView.getLayoutParams().width = mADimensionInPx.getPx();
        mAAssetView.getLayoutParams().height = mADimensionInPx2.getPx();
        mAAssetView.configure(new MAAssetView.MAAssetViewConfig(mAAssetTypeConfig.getRendererFactory(), (MADrawable) null, (MADrawableFactoryProvider) null, 6, (DefaultConstructorMarker) null));
        mAAssetView.drawAsset(mAAssetTypeConfig.getAsset());
    }

    private final FragmentOrionDeadEndBinding getBinding() {
        FragmentOrionDeadEndBinding fragmentOrionDeadEndBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionDeadEndBinding);
        return fragmentOrionDeadEndBinding;
    }

    private final OrionDeadEndViewModel getViewModel() {
        return (OrionDeadEndViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onActivityCreated$lambda$0(OrionDeadEndFragment orionDeadEndFragment, OrionDeadEndViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(uIState);
        orionDeadEndFragment.onUIStateChange(uIState);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUIStateChange(OrionDeadEndViewModel.UIState state) throws NoWhenBranchMatchedException {
        if (!(state instanceof OrionDeadEndViewModel.UIState.ScreenContentObtained)) {
            if (!(state instanceof OrionDeadEndViewModel.UIState.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            BannerFactory.showBannerForMessageType$default(getBannerFactory$orion_ui_release(), new OrionErrors.General(false, 1, null), ((OrionDeadEndViewModel.UIState.Error) state).getThrowable(), (Function1) null, 4, (Object) null);
            return;
        }
        OrionDeadEndViewModel.UIState.ScreenContentObtained screenContentObtained = (OrionDeadEndViewModel.UIState.ScreenContentObtained) state;
        getHeaderHelper().setTitle(screenContentObtained.getGateData().getPageTitle());
        MAAssetView mAAssetView = getBinding().orionDeadEndIcon;
        Intrinsics.checkNotNullExpressionValue(mAAssetView, "orionDeadEndIcon");
        applyIconConfig(mAAssetView, new MAAssetTypeConfig(getRendererFactory(), getPixelDimensionTransformer(), new MASize(new MADimensionSpec.MADimensionInPx(getResources().getDimensionPixelSize(R.dimen.orion_dead_end_icon_width)), new MADimensionSpec.MADimensionInPx(getResources().getDimensionPixelSize(R.dimen.orion_dead_end_icon_height))), screenContentObtained.getGateData().getInformationMessage().getAssetType()));
        TextView textView = getBinding().orionDeadEndMessage;
        Intrinsics.checkNotNullExpressionValue(textView, "orionDeadEndMessage");
        MATextStyleConfigKt.applyTextConfig(textView, new MATextStyleConfig(screenContentObtained.getGateData().getInformationMessage().getText(), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null));
        MAHeaderHelper.requestFocusOnHeader$default(getHeaderHelper(), (Function0) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionDeadEndViewModel viewModel_delegate$lambda$0(OrionDeadEndFragment orionDeadEndFragment) {
        return (OrionDeadEndViewModel) v1.d(orionDeadEndFragment, orionDeadEndFragment.getViewModelFactory$orion_ui_release()).a(OrionDeadEndViewModel.class);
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
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getPixelDimensionTransformer() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.pixelDimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pixelDimensionTransformer");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionDeadEndViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionDeadEndViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        super.onActivityCreated(savedInstanceState);
        OrionDeadEndSubcomponentBuilderProvider orionDeadEndSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionDeadEndSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.dead_end.di.OrionDeadEndSubcomponentBuilderProvider");
        orionDeadEndSubcomponentBuilderProviderRequireActivity.getDeadEndSubcomponentBuilder().deadEndModule(new OrionDeadEndModule(this)).build().inject(this);
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.dead_end.b
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionDeadEndFragment.onActivityCreated$lambda$0(this.a, (OrionDeadEndViewModel.UIState) obj);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_DEAD_END_CONFIG, OrionDeadEndNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_DEAD_END_CONFIG);
                if (!(parcelable2 instanceof OrionDeadEndNavData)) {
                    parcelable2 = null;
                }
                parcelable = (OrionDeadEndNavData) parcelable2;
            }
            OrionDeadEndNavData orionDeadEndNavData = (OrionDeadEndNavData) parcelable;
            if (orionDeadEndNavData != null) {
                getViewModel().initFlow(orionDeadEndNavData);
            }
        }
    }

    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionDeadEndBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    public final void setHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.headerHelper = mAHeaderHelper;
    }

    public final void setPixelDimensionTransformer(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "<set-?>");
        this.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionDeadEndViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
