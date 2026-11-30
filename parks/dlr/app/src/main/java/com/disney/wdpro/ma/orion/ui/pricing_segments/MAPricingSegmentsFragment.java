package com.disney.wdpro.ma.orion.ui.pricing_segments;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.r;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ma.orion.ui.R;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.common.ui.OrionFragment;
import com.disney.wdpro.ma.orion.ui.errors.OrionErrors;
import com.disney.wdpro.ma.orion.ui.navigation.purchase.genie_plus.OrionGeniePlusPurchaseNavigationScreenAction;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.MAPricingSegmentsAdapter;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.MAPricingSegmentsSectionDelegateAdapter;
import com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models.MAPricingSegmentsSectionData;
import com.disney.wdpro.ma.orion.ui.pricing_segments.analytics.MAPricingSegmentsAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.pricing_segments.di.MAPricingSegmentsFragmentModule;
import com.disney.wdpro.ma.orion.ui.pricing_segments.di.MAPricingSegmentsSubcomponentBuilderProvider;
import com.disney.wdpro.ma.orion.ui.pricing_segments.navigation.MAPricingSegmentsNavOutputs;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MADisplayMessageDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.delegates.MAHorzLineDelegateAdapter;
import com.disney.wdpro.ma.support.list_ui.adapter.factory.MADisplayMessageViewTypeFactory;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpec;
import com.disney.wdpro.ma.view_commons.dimension.MADimensionSpecTransformer;
import com.disney.wdpro.ma.view_commons.helpers.MAHeaderHelper;
import com.disney.wdpro.opp.dine.data.services.util.MooPath;
import com.disney.wdpro.support.anim.e;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 S2\u00020\u0001:\u0001SB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u00109\u001a\u0004\u0018\u00010:2\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u0014\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020E0DJ\u0012\u0010F\u001a\u00020B2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u001a\u0010G\u001a\u00020B2\u0006\u0010H\u001a\u00020:2\b\u0010?\u001a\u0004\u0018\u00010@H\u0016J\u0010\u0010I\u001a\u00020B2\u0006\u0010J\u001a\u00020KH\u0002J\u001e\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020O2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020R0QH\u0002R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R$\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001e\u0010$\u001a\u00020%8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020+8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u000e\u00100\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u001b\u00102\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b3\u00104R\u000e\u00107\u001a\u000208X\u0082.¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsFragment;", "Lcom/disney/wdpro/ma/orion/ui/common/ui/OrionFragment;", "<init>", "()V", "viewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel;", "getViewModelFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setViewModelFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "headerHelper", "Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "getHeaderHelper", "()Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;", "setHeaderHelper", "(Lcom/disney/wdpro/ma/view_commons/helpers/MAHeaderHelper;)V", "pixelDimensionTransformer", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpec$MADimensionInPx;", "getPixelDimensionTransformer", "()Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;", "setPixelDimensionTransformer", "(Lcom/disney/wdpro/ma/view_commons/dimension/MADimensionSpecTransformer;)V", "screenConfig", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsScreenConfig;", "getScreenConfig$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsScreenConfig;", "setScreenConfig$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsScreenConfig;)V", "displayMessageViewTypeFactory", "Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "getDisplayMessageViewTypeFactory$orion_ui_release", "()Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;", "setDisplayMessageViewTypeFactory$orion_ui_release", "(Lcom/disney/wdpro/ma/support/list_ui/adapter/factory/MADisplayMessageViewTypeFactory;)V", "pricingSegmentsNavOutputs", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/navigation/MAPricingSegmentsNavOutputs;", "getPricingSegmentsNavOutputs$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/navigation/MAPricingSegmentsNavOutputs;", "setPricingSegmentsNavOutputs$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/navigation/MAPricingSegmentsNavOutputs;)V", "analyticsHelper", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/MAPricingSegmentsAnalyticsHelper;", "getAnalyticsHelper$orion_ui_release", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/MAPricingSegmentsAnalyticsHelper;", "setAnalyticsHelper$orion_ui_release", "(Lcom/disney/wdpro/ma/orion/ui/pricing_segments/analytics/MAPricingSegmentsAnalyticsHelper;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "viewModel", "getViewModel", "()Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "adapter", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/MAPricingSegmentsAdapter;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "finishChangingSegmentedParty", "", MooPath.PATH_GUESTS, "", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionGuestModel;", "onCreate", "onViewCreated", "view", "onUIStateChange", "state", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsViewModel$UIState;", "findSegmentNumber", "", "action", "Lcom/disney/wdpro/ma/orion/ui/navigation/purchase/genie_plus/OrionGeniePlusPurchaseNavigationScreenAction$PricingSegmentSelectedAction;", "segments", "", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPricingSegmentsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPricingSegmentsFragment.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsFragment\n+ 2 BundleExtensions.kt\ncom/disney/wdpro/ma/support/core/extensions/BundleExtensionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 6 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,184:1\n9#2,4:185\n1#3:189\n360#4,7:190\n10#5,3:197\n13#5:201\n10#6:200\n*S KotlinDebug\n*F\n+ 1 MAPricingSegmentsFragment.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsFragment\n*L\n99#1:185,4\n158#1:190,7\n66#1:197,3\n66#1:201\n66#1:200\n*E\n"})
public final class MAPricingSegmentsFragment extends OrionFragment {

    @NotNull
    private static final String ARG_PRICING_SEGMENTS_CONFIG = "ARG_PRICING_SEGMENTS_CONFIG";
    private MAPricingSegmentsAdapter adapter;

    @Inject
    public MAPricingSegmentsAnalyticsHelper analyticsHelper;

    @Inject
    public MADisplayMessageViewTypeFactory displayMessageViewTypeFactory;

    @Inject
    public MAHeaderHelper headerHelper;

    @Inject
    public MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> pixelDimensionTransformer;

    @Inject
    public MAPricingSegmentsNavOutputs pricingSegmentsNavOutputs;
    private RecyclerView recyclerView;

    @Inject
    public MAPricingSegmentsScreenConfig screenConfig;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.ma.orion.ui.pricing_segments.b
        public final Object invoke() {
            return MAPricingSegmentsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public MAViewModelFactory<MAPricingSegmentsViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsFragment$Companion;", "", "<init>", "()V", MAPricingSegmentsFragment.ARG_PRICING_SEGMENTS_CONFIG, "", "newInstance", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsFragment;", "config", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/MAPricingSegmentsNavData;", "navigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry navigationEntry(@NotNull MAPricingSegmentsNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(newInstance(config)).withAnimations(new e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "let(...)");
            return fragmentNavigationEntryK;
        }

        @NotNull
        public final MAPricingSegmentsFragment newInstance(@NotNull MAPricingSegmentsNavData config) {
            Intrinsics.checkNotNullParameter(config, "config");
            MAPricingSegmentsFragment mAPricingSegmentsFragment = new MAPricingSegmentsFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable(MAPricingSegmentsFragment.ARG_PRICING_SEGMENTS_CONFIG, config);
            mAPricingSegmentsFragment.setArguments(bundle);
            return mAPricingSegmentsFragment;
        }

        private Companion() {
        }
    }

    private final int findSegmentNumber(OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction action, List<MAPricingSegmentsSectionData> segments) {
        Iterator<MAPricingSegmentsSectionData> it = segments.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getKey(), action.getData().getKey())) {
                return i + 1;
            }
            i++;
        }
        i = -1;
        return i + 1;
    }

    private final MAPricingSegmentsViewModel getViewModel() {
        return (MAPricingSegmentsViewModel) this.viewModel.getValue();
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry navigationEntry(@NotNull MAPricingSegmentsNavData mAPricingSegmentsNavData) {
        return INSTANCE.navigationEntry(mAPricingSegmentsNavData);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final void onUIStateChange(final MAPricingSegmentsViewModel.UIState state) throws NoWhenBranchMatchedException {
        r rVar = null;
        if (!(state instanceof MAPricingSegmentsViewModel.UIState.ScreenContentObtained)) {
            if (state instanceof MAPricingSegmentsViewModel.UIState.Error) {
                BannerFactory.showBannerForMessageType$default(getBannerFactory$orion_ui_release(), new OrionErrors.General(false, 1, null), ((MAPricingSegmentsViewModel.UIState.Error) state).getThrowable(), (Function1) null, 4, (Object) null);
                return;
            } else {
                if (!(state instanceof MAPricingSegmentsViewModel.UIState.Loading)) {
                    throw new NoWhenBranchMatchedException();
                }
                BannerFactory.showBannerForMessageType$default(getBannerFactory$orion_ui_release(), new OrionErrors.General(false, 1, null), (Function1) null, 2, (Object) null);
                return;
            }
        }
        MAPricingSegmentsViewModel.UIState.ScreenContentObtained screenContentObtained = (MAPricingSegmentsViewModel.UIState.ScreenContentObtained) state;
        getAnalyticsHelper$orion_ui_release().trackStateScreenLoad(screenContentObtained.isOnboarded(), screenContentObtained.getSegments());
        getHeaderHelper().setTitle(screenContentObtained.getScreenTitle());
        MAHeaderHelper.requestFocusOnHeader$default(getHeaderHelper(), (Function0) null, 1, (Object) null);
        this.adapter = new MAPricingSegmentsAdapter(MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(1001, new MAPricingSegmentsSectionDelegateAdapter(new RecyclerView.w(), getRendererFactory(), getScreenConfig$orion_ui_release(), screenContentObtained.getSegmentHeader(), screenContentObtained.getSegmentCTAText(), screenContentObtained.getSegmentCTAStyle(), screenContentObtained.getCompletionDeeplink(), screenContentObtained.getIneligibleGuests(), new Function1() { // from class: com.disney.wdpro.ma.orion.ui.pricing_segments.c
            public final Object invoke(Object obj) {
                return MAPricingSegmentsFragment.onUIStateChange$lambda$0(this.a, state, (OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction) obj);
            }
        })), TuplesKt.to(Integer.valueOf(MAHorzLineDelegateAdapter.Companion.getVIEW_TYPE()), new MAHorzLineDelegateAdapter()), TuplesKt.to(Integer.valueOf(MADisplayMessageDelegateAdapter.Companion.getVIEW_TYPE()), new MADisplayMessageDelegateAdapter((MADisplayMessageDelegateAdapter.Listener) null, 1, (DefaultConstructorMarker) null))}));
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        RecyclerView.h hVar = this.adapter;
        if (hVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            hVar = null;
        }
        recyclerView.setAdapter(hVar);
        r rVar2 = this.adapter;
        if (rVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            rVar = rVar2;
        }
        rVar.submitList(screenContentObtained.getViewTypes());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onUIStateChange$lambda$0(MAPricingSegmentsFragment mAPricingSegmentsFragment, MAPricingSegmentsViewModel.UIState uIState, OrionGeniePlusPurchaseNavigationScreenAction.PricingSegmentSelectedAction pricingSegmentSelectedAction) {
        Intrinsics.checkNotNullParameter(pricingSegmentSelectedAction, "it");
        MAPricingSegmentsViewModel.UIState.ScreenContentObtained screenContentObtained = (MAPricingSegmentsViewModel.UIState.ScreenContentObtained) uIState;
        mAPricingSegmentsFragment.getAnalyticsHelper$orion_ui_release().trackActionPurchaseButtonClicked(mAPricingSegmentsFragment.findSegmentNumber(pricingSegmentSelectedAction, screenContentObtained.getSegments()), screenContentObtained.getSegments());
        mAPricingSegmentsFragment.getPricingSegmentsNavOutputs$orion_ui_release().onPurchaseClicked(pricingSegmentSelectedAction);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onViewCreated$lambda$0(MAPricingSegmentsFragment mAPricingSegmentsFragment, MAPricingSegmentsViewModel.UIState uIState) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNull(uIState);
        mAPricingSegmentsFragment.onUIStateChange(uIState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MAPricingSegmentsViewModel viewModel_delegate$lambda$0(MAPricingSegmentsFragment mAPricingSegmentsFragment) {
        return (MAPricingSegmentsViewModel) v1.d(mAPricingSegmentsFragment, mAPricingSegmentsFragment.getViewModelFactory$orion_ui_release()).a(MAPricingSegmentsViewModel.class);
    }

    public final void finishChangingSegmentedParty(@NotNull Set<OrionGuestModel> guests) {
        Intrinsics.checkNotNullParameter(guests, MooPath.PATH_GUESTS);
        getViewModel().finishChangingSegmentedParty(CollectionsKt.toSet(guests));
    }

    @NotNull
    public final MAPricingSegmentsAnalyticsHelper getAnalyticsHelper$orion_ui_release() {
        MAPricingSegmentsAnalyticsHelper mAPricingSegmentsAnalyticsHelper = this.analyticsHelper;
        if (mAPricingSegmentsAnalyticsHelper != null) {
            return mAPricingSegmentsAnalyticsHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsHelper");
        return null;
    }

    @NotNull
    public final MADisplayMessageViewTypeFactory getDisplayMessageViewTypeFactory$orion_ui_release() {
        MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory = this.displayMessageViewTypeFactory;
        if (mADisplayMessageViewTypeFactory != null) {
            return mADisplayMessageViewTypeFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("displayMessageViewTypeFactory");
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
    public final MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> getPixelDimensionTransformer() {
        MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer = this.pixelDimensionTransformer;
        if (mADimensionSpecTransformer != null) {
            return mADimensionSpecTransformer;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pixelDimensionTransformer");
        return null;
    }

    @NotNull
    public final MAPricingSegmentsNavOutputs getPricingSegmentsNavOutputs$orion_ui_release() {
        MAPricingSegmentsNavOutputs mAPricingSegmentsNavOutputs = this.pricingSegmentsNavOutputs;
        if (mAPricingSegmentsNavOutputs != null) {
            return mAPricingSegmentsNavOutputs;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pricingSegmentsNavOutputs");
        return null;
    }

    @NotNull
    public final MAPricingSegmentsScreenConfig getScreenConfig$orion_ui_release() {
        MAPricingSegmentsScreenConfig mAPricingSegmentsScreenConfig = this.screenConfig;
        if (mAPricingSegmentsScreenConfig != null) {
            return mAPricingSegmentsScreenConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenConfig");
        return null;
    }

    @NotNull
    public final MAViewModelFactory<MAPricingSegmentsViewModel> getViewModelFactory$orion_ui_release() {
        MAViewModelFactory<MAPricingSegmentsViewModel> mAViewModelFactory = this.viewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MAPricingSegmentsSubcomponentBuilderProvider mAPricingSegmentsSubcomponentBuilderProviderRequireActivity = requireActivity();
        Intrinsics.checkNotNull(mAPricingSegmentsSubcomponentBuilderProviderRequireActivity, "null cannot be cast to non-null type com.disney.wdpro.ma.orion.ui.pricing_segments.di.MAPricingSegmentsSubcomponentBuilderProvider");
        mAPricingSegmentsSubcomponentBuilderProviderRequireActivity.mo616getPricingSegmentsSubcomponentBuilder().pricingSegmentsModule(new MAPricingSegmentsFragmentModule(this)).build().inject(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_orion_pricing_segments, container, false);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Parcelable parcelable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RecyclerView recyclerViewFindViewById = view.findViewById(R.id.ma_recycler_container);
        Intrinsics.checkNotNullExpressionValue(recyclerViewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = recyclerViewFindViewById;
        this.recyclerView = recyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        getViewModel().getStateChanges().observe(getViewLifecycleOwner(), new MAPricingSegmentsFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.pricing_segments.a
            public final Object invoke(Object obj) {
                return MAPricingSegmentsFragment.onViewCreated$lambda$0(this.a, (MAPricingSegmentsViewModel.UIState) obj);
            }
        }));
        Bundle arguments = getArguments();
        if (arguments != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                parcelable = (Parcelable) arguments.getParcelable(ARG_PRICING_SEGMENTS_CONFIG, MAPricingSegmentsNavData.class);
            } else {
                Parcelable parcelable2 = arguments.getParcelable(ARG_PRICING_SEGMENTS_CONFIG);
                parcelable = (MAPricingSegmentsNavData) (parcelable2 instanceof MAPricingSegmentsNavData ? parcelable2 : null);
            }
            MAPricingSegmentsNavData mAPricingSegmentsNavData = (MAPricingSegmentsNavData) parcelable;
            if (mAPricingSegmentsNavData != null) {
                getViewModel().initFlow(mAPricingSegmentsNavData);
            }
        }
    }

    public final void setAnalyticsHelper$orion_ui_release(@NotNull MAPricingSegmentsAnalyticsHelper mAPricingSegmentsAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(mAPricingSegmentsAnalyticsHelper, "<set-?>");
        this.analyticsHelper = mAPricingSegmentsAnalyticsHelper;
    }

    public final void setDisplayMessageViewTypeFactory$orion_ui_release(@NotNull MADisplayMessageViewTypeFactory mADisplayMessageViewTypeFactory) {
        Intrinsics.checkNotNullParameter(mADisplayMessageViewTypeFactory, "<set-?>");
        this.displayMessageViewTypeFactory = mADisplayMessageViewTypeFactory;
    }

    public final void setHeaderHelper(@NotNull MAHeaderHelper mAHeaderHelper) {
        Intrinsics.checkNotNullParameter(mAHeaderHelper, "<set-?>");
        this.headerHelper = mAHeaderHelper;
    }

    public final void setPixelDimensionTransformer(@NotNull MADimensionSpecTransformer<MADimensionSpec.MADimensionInPx> mADimensionSpecTransformer) {
        Intrinsics.checkNotNullParameter(mADimensionSpecTransformer, "<set-?>");
        this.pixelDimensionTransformer = mADimensionSpecTransformer;
    }

    public final void setPricingSegmentsNavOutputs$orion_ui_release(@NotNull MAPricingSegmentsNavOutputs mAPricingSegmentsNavOutputs) {
        Intrinsics.checkNotNullParameter(mAPricingSegmentsNavOutputs, "<set-?>");
        this.pricingSegmentsNavOutputs = mAPricingSegmentsNavOutputs;
    }

    public final void setScreenConfig$orion_ui_release(@NotNull MAPricingSegmentsScreenConfig mAPricingSegmentsScreenConfig) {
        Intrinsics.checkNotNullParameter(mAPricingSegmentsScreenConfig, "<set-?>");
        this.screenConfig = mAPricingSegmentsScreenConfig;
    }

    public final void setViewModelFactory$orion_ui_release(@NotNull MAViewModelFactory<MAPricingSegmentsViewModel> mAViewModelFactory) {
        Intrinsics.checkNotNullParameter(mAViewModelFactory, "<set-?>");
        this.viewModelFactory = mAViewModelFactory;
    }
}
