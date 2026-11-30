package com.disney.wdpro.ma.orion.ui.dead_end.v2;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionDeadEndBinding;
import com.disney.wdpro.ma.orion.ui.dead_end.v2.di.OrionDeadEndModuleV2;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider;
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
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\u0012\u0010*\u001a\u00020+2\b\u0010(\u001a\u0004\u0018\u00010)H\u0017J\u0010\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020.H\u0002J\u0014\u0010/\u001a\u00020+*\u0002002\u0006\u00101\u001a\u000202H\u0002R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0018\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u00064"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndFragmentV2;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "pixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "getPixelDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setPixelDimensionTransformer", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2;", "viewModel$delegate", "Lkotlin/Lazy;", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionDeadEndBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionDeadEndBinding;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "", "onUIStateChange", "state", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndViewModelV2$UIState;", "applyIconConfig", "Lcom/disney/wdpro/ma/support/assets/view/MAAssetView;", "iconConfig", "Lcom/disney/wdpro/ma/view_commons/MAAssetTypeConfig;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDeadEndFragmentV2.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDeadEndFragmentV2.kt\ncom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndFragmentV2\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,125:1\n9#2,4:126\n1#3:130\n10#4,3:131\n13#4:135\n10#5:134\n*S KotlinDebug\n*F\n+ 1 OrionDeadEndFragmentV2.kt\ncom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndFragmentV2\n*L\n69#1:126,4\n43#1:131,3\n43#1:135\n43#1:134\n*E\n"})
public final class OrionDeadEndFragmentV2 extends OrionFragment {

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
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.dead_end.v2.b
        public final Object invoke() {
            return OrionDeadEndFragmentV2.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<OrionDeadEndViewModelV2> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndFragmentV2$Companion;", "", "<init>", "()V", OrionDeadEndFragmentV2.ARG_DEAD_END_CONFIG, "", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndFragmentV2;", "config", "Lcom/disney/wdpro/ma/orion/ui/dead_end/v2/OrionDeadEndNavDataV2;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionDeadEndFragmentV2 createNewInstance(@NotNull OrionDeadEndNavDataV2 config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionDeadEndFragmentV2 orionDeadEndFragmentV2 = new OrionDeadEndFragmentV2();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionDeadEndFragmentV2.ARG_DEAD_END_CONFIG, config);
            orionDeadEndFragmentV2.setArguments(bundle);
            return orionDeadEndFragmentV2;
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

    private final OrionDeadEndViewModelV2 getViewModel() {
        return (OrionDeadEndViewModelV2) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onActivityCreated$lambda$0(OrionDeadEndFragmentV2 orionDeadEndFragmentV2, OrionDeadEndViewModelV2.UIState uIState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(uIState);
        orionDeadEndFragmentV2.onUIStateChange(uIState);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUIStateChange(OrionDeadEndViewModelV2.UIState state) throws NoWhenBranchMatchedException {
        if (!(state instanceof OrionDeadEndViewModelV2.UIState.ScreenContentObtained)) {
            if (!(state instanceof OrionDeadEndViewModelV2.UIState.GeneralError)) {
                throw new NoWhenBranchMatchedException();
            }
            BannerFactory.showBannerForMessageType$default(getBannerFactory$orion_ui_release(), new OrionErrors.General(false, 1, null), ((OrionDeadEndViewModelV2.UIState.GeneralError) state).getThrowable(), (Function1) null, 4, (Object) null);
            return;
        }
        OrionDeadEndViewModelV2.UIState.ScreenContentObtained screenContentObtained = (OrionDeadEndViewModelV2.UIState.ScreenContentObtained) state;
        getHeaderHelper().setTitle(screenContentObtained.getGateData().getTitle());
        MAAssetView mAAssetView = getBinding().orionDeadEndIcon;
        Intrinsics.checkNotNullExpressionValue(mAAssetView, "orionDeadEndIcon");
        applyIconConfig(mAAssetView, new MAAssetTypeConfig(getRendererFactory(), getPixelDimensionTransformer(), new MASize(new MADimensionSpec.MADimensionInPx(getResources().getDimensionPixelSize(R.dimen.orion_dead_end_icon_width)), new MADimensionSpec.MADimensionInPx(getResources().getDimensionPixelSize(R.dimen.orion_dead_end_icon_height))), screenContentObtained.getGateData().getAssetType()));
        TextView textView = getBinding().orionDeadEndMessage;
        Intrinsics.checkNotNullExpressionValue(textView, "orionDeadEndMessage");
        MATextStyleConfigKt.applyTextConfig(textView, new MATextStyleConfig(screenContentObtained.getGateData().getDescription(), (Integer) null, (MATextStyleConfig.PaddingConfig) null, 6, (DefaultConstructorMarker) null));
        MAHeaderHelper.requestFocusOnHeader$default(getHeaderHelper(), (Function0) null, 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionDeadEndViewModelV2 viewModel_delegate$lambda$0(OrionDeadEndFragmentV2 orionDeadEndFragmentV2) {
        return (OrionDeadEndViewModelV2) v1.d(orionDeadEndFragmentV2, orionDeadEndFragmentV2.getViewModelFactory$orion_ui_release()).a(OrionDeadEndViewModelV2.class);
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
    public final MAViewModelFactory<OrionDeadEndViewModelV2> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<OrionDeadEndViewModelV2> mAViewModelFactory = this.viewModelFactory;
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
        OrionGeniePlusV2PurchaseActivitySubcomponentProvider orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivitySubcomponentProvider");
        orionGeniePlusV2PurchaseActivitySubcomponentProviderRequireActivity.getGeniePlusPurchaseActivitySubComponent().getDeadEndSubcomponentBuilder().deadEndModule(new OrionDeadEndModuleV2(this)).build().inject(this);
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.dead_end.v2.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionDeadEndFragmentV2.onActivityCreated$lambda$0(this.a, (OrionDeadEndViewModelV2.UIState) obj);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_DEAD_END_CONFIG, OrionDeadEndNavDataV2.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_DEAD_END_CONFIG);
                if (!(parcelable2 instanceof OrionDeadEndNavDataV2)) {
                    parcelable2 = null;
                }
                parcelable = (OrionDeadEndNavDataV2) parcelable2;
            }
            OrionDeadEndNavDataV2 orionDeadEndNavDataV2 = (OrionDeadEndNavDataV2) parcelable;
            if (orionDeadEndNavDataV2 != null) {
                getViewModel().initFlow(orionDeadEndNavDataV2);
            }
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionDeadEndBinding.inflate(inflater, container, false);
        return getBinding().getRoot();
    }

    public final void setHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.headerHelper = mAHeaderHelper;
    }

    public final void setPixelDimensionTransformer(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "<set-?>");
        this.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<OrionDeadEndViewModelV2> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
