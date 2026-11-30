package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.filters.n;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.MobileOrderFilterSheetKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ResetFiltersButtonKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.di.MobileOrderHomeFiltersFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBarModel;
import com.google.common.base.s;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 /2\u00020\u0001:\u00020/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0003R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R(\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010.\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00061"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent;", "event", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleHomeFiltersEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel$MobileOrderHomeFiltersEvent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResumeFromBackground", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/di/MobileOrderHomeFiltersFragmentSubComponent;", "mobileOrderHomeFiltersFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/di/MobileOrderHomeFiltersFragmentSubComponent;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment$Listener;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersViewModel;", "viewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeFiltersFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeFiltersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,144:1\n65#2,2:145\n50#2:147\n67#2:148\n40#2,3:149\n43#2:153\n40#3:152\n1282#4,6:154\n1282#4,6:160\n1282#4,6:166\n1282#4,6:172\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeFiltersFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment\n*L\n69#1:145,2\n69#1:147\n69#1:148\n39#1:149,3\n39#1:153\n39#1:152\n79#1:154,6\n94#1:160,6\n98#1:166,6\n86#1:172,6\n*E\n"})
public final class MobileOrderHomeFiltersFragment extends MobileOrderBaseFragment {

    @Nullable
    private Listener listener;

    @Nullable
    private MobileOrderHomeFiltersFragmentSubComponent mobileOrderHomeFiltersFragmentSubComponent;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.a
        public final Object invoke() {
            return MobileOrderHomeFiltersFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderHomeFiltersViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new MobileOrderHomeFiltersFragment()).withAnimations(new com.disney.wdpro.support.anim.g()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/MobileOrderHomeFiltersFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getHomeFiltersFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/di/MobileOrderHomeFiltersFragmentSubComponent;", "navigateToListFromFilterSheet", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "navigateToPreviousScreenFromFilterSheet", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderHomeFiltersFragmentSubComponent getHomeFiltersFragmentSubComponent();

        void navigateToListFromFilterSheet();

        void navigateToPreviousScreenFromFilterSheet();
    }

    private final MobileOrderHomeFiltersViewModel getViewModel() {
        return (MobileOrderHomeFiltersViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleHomeFiltersEvents(final MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent event) {
        Listener listener;
        if (event instanceof MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent.LocationValidatorContent) {
            MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent.LocationValidatorContent locationValidatorContent = (MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent.LocationValidatorContent) event;
            MobileOrderBaseFragment.handleNearbyFilterSelected$default(this, locationValidatorContent.getContent(), locationValidatorContent.getHeader(), new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.b
                public final Object invoke() {
                    return MobileOrderHomeFiltersFragment.handleHomeFiltersEvents$lambda$0(this.a, event);
                }
            }, null, 8, null);
        } else {
            if (!(event instanceof MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent.ReloadLocationsList) || (listener = this.listener) == null) {
                return;
            }
            listener.navigateToListFromFilterSheet();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleHomeFiltersEvents$lambda$0(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment, MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent mobileOrderHomeFiltersEvent) {
        mobileOrderHomeFiltersFragment.getViewModel().onToggleFilter(((MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent.LocationValidatorContent) mobileOrderHomeFiltersEvent).getFilter());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(final MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1134671575, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersFragment.onViewCreated.<anonymous> (MobileOrderHomeFiltersFragment.kt:71)");
            }
            v4 v4VarB = j4.b(mobileOrderHomeFiltersFragment.getViewModel().getFilterScreenState(), new MobileOrderHomeFiltersViewModel.MobileOrderFiltersState(null, null, null, null, 15, null), (CoroutineContext) null, mVar, 0, 2);
            List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.m> filterGroups = ((MobileOrderHomeFiltersViewModel.MobileOrderFiltersState) v4VarB.getValue()).getFilterGroups();
            String titleFiltersApplied = ((MobileOrderHomeFiltersViewModel.MobileOrderFiltersState) v4VarB.getValue()).getTitleFiltersApplied();
            String titleFiltersAppliedContentDescription = ((MobileOrderHomeFiltersViewModel.MobileOrderFiltersState) v4VarB.getValue()).getTitleFiltersAppliedContentDescription();
            String closeButtonContentDescription = ((MobileOrderHomeFiltersViewModel.MobileOrderFiltersState) v4VarB.getValue()).getCloseButtonContentDescription();
            boolean zP = mVar.P(mobileOrderHomeFiltersFragment);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.c
                    public final Object invoke() {
                        return MobileOrderHomeFiltersFragment.onViewCreated$lambda$0$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            MobileOrderListAppBarModel mobileOrderListAppBarModel = new MobileOrderListAppBarModel(0, titleFiltersApplied, null, null, (Function0) objN, closeButtonContentDescription, titleFiltersAppliedContentDescription, null, v.e(-1961119869, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.d
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderHomeFiltersFragment.onViewCreated$lambda$0$1(this.a, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), 141, null);
            String applyFilterCtaText = mobileOrderHomeFiltersFragment.getViewModel().getApplyFilterCtaText();
            boolean zP2 = mVar.P(mobileOrderHomeFiltersFragment);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.e
                    public final Object invoke() {
                        return MobileOrderHomeFiltersFragment.onViewCreated$lambda$0$2$0(this.a);
                    }
                };
                mVar.G(objN2);
            }
            Function0 function0 = (Function0) objN2;
            boolean zP3 = mVar.P(mobileOrderHomeFiltersFragment);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == m.a.a()) {
                objN3 = new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.f
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileOrderHomeFiltersFragment.onViewCreated$lambda$0$3$0(this.a, (com.disney.wdpro.fnb.commons.compose.ui.components.filters.m) obj, (n) obj2);
                    }
                };
                mVar.G(objN3);
            }
            MobileOrderFilterSheetKt.MobileOrderFilterSheet(mobileOrderListAppBarModel, null, filterGroups, applyFilterCtaText, function0, (Function2) objN3, mVar, 0, 2);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0$0(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment) {
        mobileOrderHomeFiltersFragment.getViewModel().trackActionFilterClose();
        Listener listener = mobileOrderHomeFiltersFragment.listener;
        if (listener != null) {
            listener.navigateToPreviousScreenFromFilterSheet();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$1(final MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1961119869, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersFragment.onViewCreated.<anonymous>.<anonymous> (MobileOrderHomeFiltersFragment.kt:83)");
            }
            String resetFiltersCtaText = mobileOrderHomeFiltersFragment.getViewModel().getResetFiltersCtaText();
            boolean zP = mVar.P(mobileOrderHomeFiltersFragment);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.h
                    public final Object invoke() {
                        return MobileOrderHomeFiltersFragment.onViewCreated$lambda$0$1$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            ResetFiltersButtonKt.ResetFilterButton(null, resetFiltersCtaText, (Function0) objN, mVar, 0, 1);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$1$0$0(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment) {
        mobileOrderHomeFiltersFragment.getViewModel().resetFilters();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$2$0(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment) {
        mobileOrderHomeFiltersFragment.getViewModel().applyFilters();
        com.disney.wdpro.aligator.c navigator = mobileOrderHomeFiltersFragment.getNavigator();
        if (navigator != null) {
            navigator.j();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$3$0(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment, com.disney.wdpro.fnb.commons.compose.ui.components.filters.m mVar, n nVar) {
        Intrinsics.checkNotNullParameter(mVar, "<unused var>");
        Intrinsics.checkNotNullParameter(nVar, "filterToggle");
        if (mobileOrderHomeFiltersFragment.needToGoToLocationValidatorForNearbyFilter(nVar)) {
            mobileOrderHomeFiltersFragment.getViewModel().buildLocationValidatorContentOverride(nVar);
        } else {
            mobileOrderHomeFiltersFragment.getViewModel().onToggleFilter(nVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderHomeFiltersViewModel viewModel_delegate$lambda$0(MobileOrderHomeFiltersFragment mobileOrderHomeFiltersFragment) {
        r rVarRequireActivity = mobileOrderHomeFiltersFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (MobileOrderHomeFiltersViewModel) v1.f(rVarRequireActivity, mobileOrderHomeFiltersFragment.getViewModelFactory()).a(MobileOrderHomeFiltersViewModel.class);
    }

    @NotNull
    public final k<MobileOrderHomeFiltersViewModel> getViewModelFactory() {
        k<MobileOrderHomeFiltersViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        Listener listener = this.listener;
        MobileOrderHomeFiltersFragmentSubComponent homeFiltersFragmentSubComponent = listener != null ? listener.getHomeFiltersFragmentSubComponent() : null;
        this.mobileOrderHomeFiltersFragmentSubComponent = homeFiltersFragmentSubComponent;
        if (homeFiltersFragmentSubComponent != null) {
            homeFiltersFragmentSubComponent.inject(this);
        }
        super.onCreate(savedInstanceState);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.opp_fragment_home_filters, container, false);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onResumeFromBackground() {
        getViewModel().checkIfNeedToReloadList();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        m0<MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent> homeFiltersEvents = getViewModel().getHomeFiltersEvents();
        ViewModelExtKt.a(this, homeFiltersEvents);
        homeFiltersEvents.observe(this, new MobileOrderHomeFiltersFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.MobileOrderHomeFiltersFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m166invoke((MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m166invoke(MobileOrderHomeFiltersViewModel.MobileOrderHomeFiltersEvent mobileOrderHomeFiltersEvent) {
                this.$receiver$inlined.handleHomeFiltersEvents(mobileOrderHomeFiltersEvent);
            }
        }));
        view.findViewById(R.id.compose_filter_sheet).setContent(v.c(1134671575, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.g
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderHomeFiltersFragment.onViewCreated$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
        getViewModel().fetchFilters();
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderHomeFiltersViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
