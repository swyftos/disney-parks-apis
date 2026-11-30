package com.disney.wdpro.ma.orion.ui.intro;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.databinding.FragmentOrionSelectionIntroBinding;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionIntroLandingImageDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionIntroLegalDisclaimerDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionLandingBulletPointDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.intro.adapters.OrionLandingIntroAdapter;
import com.disney.wdpro.ma.orion.ui.intro.config.OrionSelectionIntroNavData;
import com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider;
import com.disney.wdpro.ma.support.assets.view.factory.MAAssetTypeRendererFactory;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.images.MADefaultImageLoader;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapperKt;
import com.disney.wdpro.ma.view_commons.ViewExtensionsKt;
import com.disney.wdpro.support.views.HyperionButton;
import com.disney.wdpro.support.widget.SnowballHeader;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000104H\u0016J\b\u00105\u001a\u000206H\u0016J\u0012\u00107\u001a\u0002062\b\u00103\u001a\u0004\u0018\u000104H\u0017J\b\u00108\u001a\u000209H\u0002R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\u00020\u001eX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010%\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001b\u0010(\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010*¨\u0006;"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel;", "getViewModelFactory", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "imageLoader", "Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "getImageLoader", "()Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;", "setImageLoader", "(Lcom/disney/wdpro/ma/support/images/MADefaultImageLoader;)V", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "getPeptasiaIconMapper", "()Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "setPeptasiaIconMapper", "(Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;)V", "rendererFactory", "Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "getRendererFactory", "()Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;", "setRendererFactory", "(Lcom/disney/wdpro/ma/support/assets/view/factory/MAAssetTypeRendererFactory;)V", "snowballHeader", "Lcom/disney/wdpro/support/widget/SnowballHeader;", "getSnowballHeader", "()Lcom/disney/wdpro/support/widget/SnowballHeader;", "setSnowballHeader", "(Lcom/disney/wdpro/support/widget/SnowballHeader;)V", "_binding", "Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionSelectionIntroBinding;", "binding", "getBinding", "()Lcom/disney/wdpro/ma/orion/ui/databinding/FragmentOrionSelectionIntroBinding;", "introViewModel", "getIntroViewModel", "()Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroViewModel;", "introViewModel$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "onActivityCreated", "createLandingIntroAdapter", "Lcom/disney/wdpro/ma/orion/ui/intro/adapters/OrionLandingIntroAdapter;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nOrionSelectionIntroFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionSelectionIntroFragment.kt\ncom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,128:1\n9#2,4:129\n1#3:133\n10#4,3:134\n13#4:138\n10#5:137\n*S KotlinDebug\n*F\n+ 1 OrionSelectionIntroFragment.kt\ncom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroFragment\n*L\n93#1:129,4\n53#1:134,3\n53#1:138\n53#1:137\n*E\n"})
public final class OrionSelectionIntroFragment extends Fragment implements TraceFieldInterface {

    @NotNull
    private static final String ARG_SELECTION_CONFIG = "ARG_SELECTION_CONFIG";

    @Nullable
    private FragmentOrionSelectionIntroBinding _binding;
    public Trace _nr_trace;

    @Inject
    public MADefaultImageLoader imageLoader;

    /* JADX INFO: renamed from: introViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy introViewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.intro.c
        public final Object invoke() {
            return OrionSelectionIntroFragment.introViewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;

    @Inject
    public MAAssetTypeRendererFactory rendererFactory;
    public SnowballHeader snowballHeader;

    @Inject
    public MAViewModelFactory<OrionSelectionIntroViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroFragment$Companion;", "", "<init>", "()V", OrionSelectionIntroFragment.ARG_SELECTION_CONFIG, "", "createNewInstance", "Lcom/disney/wdpro/ma/orion/ui/intro/OrionSelectionIntroFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/intro/config/OrionSelectionIntroNavData;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final OrionSelectionIntroFragment createNewInstance(@NotNull OrionSelectionIntroNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            OrionSelectionIntroFragment orionSelectionIntroFragment = new OrionSelectionIntroFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(OrionSelectionIntroFragment.ARG_SELECTION_CONFIG, config);
            orionSelectionIntroFragment.setArguments(bundle);
            return orionSelectionIntroFragment;
        }

        private Companion() {
        }
    }

    private final OrionLandingIntroAdapter createLandingIntroAdapter() {
        Context context = getContext();
        if (context != null) {
            return new OrionLandingIntroAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(811, new OrionIntroLandingImageDelegateAdapter(getImageLoader(), MAImageAssetType.MAPeptasiaIcon.copy$default(MAPeptasiaHexToPeptasiaIconMapperKt.transform(getPeptasiaIconMapper(), context, R.string.orion_peptasia_placeholder), (String) null, 0.0f, new MAColorType.MAResourceColor(R.color.hyperion_color_cool_grey_700), 3, (Object) null), getRendererFactory())), TuplesKt.to(812, new OrionLandingBulletPointDelegateAdapter(getRendererFactory())), TuplesKt.to(813, new OrionIntroLegalDisclaimerDelegateAdapter())}));
        }
        throw new IllegalStateException("Fragment context was null");
    }

    private final FragmentOrionSelectionIntroBinding getBinding() {
        FragmentOrionSelectionIntroBinding fragmentOrionSelectionIntroBinding = this._binding;
        Intrinsics.checkNotNull(fragmentOrionSelectionIntroBinding);
        return fragmentOrionSelectionIntroBinding;
    }

    private final OrionSelectionIntroViewModel getIntroViewModel() {
        return (OrionSelectionIntroViewModel) this.introViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final OrionSelectionIntroViewModel introViewModel_delegate$lambda$0(OrionSelectionIntroFragment orionSelectionIntroFragment) {
        return (OrionSelectionIntroViewModel) v1.d(orionSelectionIntroFragment, orionSelectionIntroFragment.getViewModelFactory()).a(OrionSelectionIntroViewModel.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void onActivityCreated$lambda$0(OrionSelectionIntroFragment orionSelectionIntroFragment, OrionLandingIntroAdapter orionLandingIntroAdapter, OrionSelectionIntroViewModel.UiState uiState) throws NoWhenBranchMatchedException {
        if (!(uiState instanceof OrionSelectionIntroViewModel.UiState.ScreenContentRetrieved)) {
            if (!(uiState instanceof OrionSelectionIntroViewModel.UiState.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        orionSelectionIntroFragment.getSnowballHeader();
        OrionSelectionIntroViewModel.UiState.ScreenContentRetrieved screenContentRetrieved = (OrionSelectionIntroViewModel.UiState.ScreenContentRetrieved) uiState;
        orionSelectionIntroFragment.getSnowballHeader().setHeaderTitle(screenContentRetrieved.getScreenTitle().getText());
        orionLandingIntroAdapter.submitList(screenContentRetrieved.getItems());
        orionSelectionIntroFragment.getBinding().btnContinue.setText(screenContentRetrieved.getCtaButton().getText());
        orionSelectionIntroFragment.getBinding().btnContinue.setContentDescription(screenContentRetrieved.getCtaButton().getAccessibilityText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onActivityCreated$lambda$2(OrionSelectionIntroFragment orionSelectionIntroFragment) {
        orionSelectionIntroFragment.getIntroViewModel().onContinuePressed();
        return Unit.INSTANCE;
    }

    @NotNull
    public final MADefaultImageLoader getImageLoader() {
        MADefaultImageLoader mADefaultImageLoader = this.imageLoader;
        if (mADefaultImageLoader != null) {
            return mADefaultImageLoader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("imageLoader");
        return null;
    }

    @NotNull
    public final MAPeptasiaHexToPeptasiaIconMapper getPeptasiaIconMapper() {
        MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper = this.peptasiaIconMapper;
        if (mAPeptasiaHexToPeptasiaIconMapper != null) {
            return mAPeptasiaHexToPeptasiaIconMapper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("peptasiaIconMapper");
        return null;
    }

    @NotNull
    public final MAAssetTypeRendererFactory getRendererFactory() {
        MAAssetTypeRendererFactory mAAssetTypeRendererFactory = this.rendererFactory;
        if (mAAssetTypeRendererFactory != null) {
            return mAAssetTypeRendererFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rendererFactory");
        return null;
    }

    @NotNull
    public final SnowballHeader getSnowballHeader() {
        SnowballHeader snowballHeader = this.snowballHeader;
        if (snowballHeader != null) {
            return snowballHeader;
        }
        Intrinsics.throwUninitializedPropertyAccessException("snowballHeader");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<OrionSelectionIntroViewModel> getViewModelFactory() {
        MAViewModelFactory<OrionSelectionIntroViewModel> mAViewModelFactory = this.viewModelFactory;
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
        OrionSelectionActivitySubComponentProvider orionSelectionActivitySubComponentProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(orionSelectionActivitySubComponentProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.purchase.individual.di.OrionSelectionActivitySubComponentProvider");
        orionSelectionActivitySubComponentProviderRequireActivity.getSelectionActivitySubComponent().getLandingSubComponentBuilder().build().inject(this);
        View viewFindViewById = requireActivity().findViewById(R.id.toolbar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        setSnowballHeader((SnowballHeader) viewFindViewById);
        getBinding().landingRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        final OrionLandingIntroAdapter orionLandingIntroAdapterCreateLandingIntroAdapter = createLandingIntroAdapter();
        getBinding().landingRecyclerView.setAdapter(orionLandingIntroAdapterCreateLandingIntroAdapter);
        getIntroViewModel().getState().observe(getViewLifecycleOwner(), new s0() { // from class: com.disney.wdpro.ma.orion.ui.intro.a
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void onChanged(Object obj) throws NoWhenBranchMatchedException {
                OrionSelectionIntroFragment.onActivityCreated$lambda$0(this.a, orionLandingIntroAdapterCreateLandingIntroAdapter, (OrionSelectionIntroViewModel.UiState) obj);
            }
        });
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_SELECTION_CONFIG, OrionSelectionIntroNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_SELECTION_CONFIG);
                if (!(parcelable2 instanceof OrionSelectionIntroNavData)) {
                    parcelable2 = null;
                }
                parcelable = (OrionSelectionIntroNavData) parcelable2;
            }
            OrionSelectionIntroNavData orionSelectionIntroNavData = (OrionSelectionIntroNavData) parcelable;
            if (orionSelectionIntroNavData != null) {
                getIntroViewModel().initFlow(orionSelectionIntroNavData);
            }
        }
        HyperionButton hyperionButton = getBinding().btnContinue;
        Intrinsics.checkNotNullExpressionValue(hyperionButton, "btnContinue");
        ViewExtensionsKt.setOnDebouncedClickListener$default(hyperionButton, 0, new Function0() { // from class: com.disney.wdpro.ma.orion.ui.intro.b
            public final Object invoke() {
                return OrionSelectionIntroFragment.onActivityCreated$lambda$2(this.a);
            }
        }, 1, (Object) null);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "OrionSelectionIntroFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "OrionSelectionIntroFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = FragmentOrionSelectionIntroBinding.inflate(inflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        TraceMachine.exitMethod();
        return root;
    }

    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final void setImageLoader(@NotNull MADefaultImageLoader mADefaultImageLoader) {
        Intrinsics.checkNotNullParameter(mADefaultImageLoader, "<set-?>");
        this.imageLoader = mADefaultImageLoader;
    }

    public final void setPeptasiaIconMapper(@NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper) {
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "<set-?>");
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
    }

    public final void setRendererFactory(@NotNull MAAssetTypeRendererFactory mAAssetTypeRendererFactory) {
        Intrinsics.checkNotNullParameter(mAAssetTypeRendererFactory, "<set-?>");
        this.rendererFactory = mAAssetTypeRendererFactory;
    }

    public final void setSnowballHeader(@NotNull SnowballHeader snowballHeader) {
        Intrinsics.checkNotNullParameter(snowballHeader, "<set-?>");
        this.snowballHeader = snowballHeader;
    }

    public final void setViewModelFactory(@NotNull MAViewModelFactory<OrionSelectionIntroViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
