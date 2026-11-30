package com.disney.wdpro.opp.dine.mvvm.home.presentation.map;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.facilityui.fragments.v2;
import com.disney.wdpro.facilityui.viewmodels.c2;
import com.disney.wdpro.fnb.commons.compose.ui.components.filters.q0;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.data.map.MobileOrderMapDataSource;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.MobileOrderHomeListFragment;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBarKt;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBarModel;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.map.di.MobileOrderHomeMapFragmentSubComponent;
import com.disney.wdpro.support.widget.Loader;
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
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 =2\u00020\u0001:\u0002>=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00162\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\fR\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R(\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001b\u0010.\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R(\u00100\u001a\b\u0012\u0004\u0012\u00020/0\"8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R\u001b\u00106\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b3\u0010+\u001a\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0018\u0010;\u001a\u0004\u0018\u00010:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<¨\u0006?"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent;", "event", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleHomeMapEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel$MobileOrderHomeMapEvent;)V", "Landroid/os/Bundle;", "savedInstanceState", "setupMap", "(Landroid/os/Bundle;)V", "onCreate", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResumeFromBackground", "outState", "onSaveInstanceState", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/di/MobileOrderHomeMapFragmentSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/di/MobileOrderHomeMapFragmentSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/facilityui/viewmodels/c2;", "viewModelFactoryGenericMap", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactoryGenericMap", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactoryGenericMap", "(Lcom/disney/wdpro/fnb/commons/k;)V", "genericMapViewModel$delegate", "Lkotlin/Lazy;", "getGenericMapViewModel", "()Lcom/disney/wdpro/facilityui/viewmodels/c2;", "genericMapViewModel", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel;", "viewModelFactory", "getViewModelFactory", "setViewModelFactory", "viewModel$delegate", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapViewModel;", "viewModel", "Lcom/disney/wdpro/facilityui/fragments/v2;", "mapFragment", "Lcom/disney/wdpro/facilityui/fragments/v2;", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment$Listener;", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderHomeMapFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderHomeMapFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$2\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,220:1\n65#2,2:221\n50#2:223\n67#2:224\n40#2,3:225\n43#2:229\n40#2,3:230\n43#2:234\n40#3:228\n40#3:233\n1282#4,6:235\n1282#4,6:241\n1282#4,6:247\n1282#4,6:253\n1282#4,6:259\n*S KotlinDebug\n*F\n+ 1 MobileOrderHomeMapFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment\n*L\n79#1:221,2\n79#1:223\n79#1:224\n41#1:225,3\n41#1:229\n46#1:230,3\n46#1:234\n41#1:228\n46#1:233\n100#1:235,6\n97#1:241,6\n105#1:247,6\n118#1:253,6\n138#1:259,6\n*E\n"})
public final class MobileOrderHomeMapFragment extends MobileOrderBaseFragment {

    @NotNull
    private static final String FRAGMENT_RESTORED = "wasRestored";

    @Nullable
    private MobileOrderHomeMapFragmentSubComponent component;

    @Nullable
    private Listener listener;

    @Nullable
    private v2 mapFragment;

    @Inject
    public com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel> viewModelFactory;

    @Inject
    public com.disney.wdpro.fnb.commons.k<c2> viewModelFactoryGenericMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: genericMapViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy genericMapViewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.j
        public final Object invoke() {
            return MobileOrderHomeMapFragment.genericMapViewModel_delegate$lambda$0(this.a);
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.k
        public final Object invoke() {
            return MobileOrderHomeMapFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "FRAGMENT_RESTORED", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new MobileOrderHomeMapFragment()).withAnimations(new com.disney.wdpro.support.anim.g()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/MobileOrderHomeMapFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getHomeMapFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/map/di/MobileOrderHomeMapFragmentSubComponent;", "navigateToList", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "navigateToMapFilters", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @Nullable
        MobileOrderHomeMapFragmentSubComponent getHomeMapFragmentSubComponent();

        void navigateToList();

        void navigateToMapFilters();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c2 genericMapViewModel_delegate$lambda$0(MobileOrderHomeMapFragment mobileOrderHomeMapFragment) {
        r rVarRequireActivity = mobileOrderHomeMapFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return v1.f(rVarRequireActivity, mobileOrderHomeMapFragment.getViewModelFactoryGenericMap()).a(c2.class);
    }

    private final c2 getGenericMapViewModel() {
        return (c2) this.genericMapViewModel.getValue();
    }

    private final MobileOrderHomeMapViewModel getViewModel() {
        return (MobileOrderHomeMapViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleHomeMapEvents(MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent event) {
        v2 v2Var;
        if (event instanceof MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent.LocationValidatorContent) {
            MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent.LocationValidatorContent locationValidatorContent = (MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent.LocationValidatorContent) event;
            final String strD = locationValidatorContent.getFilter().d();
            if (strD != null) {
                MobileOrderBaseFragment.handleNearbyFilterSelected$default(this, locationValidatorContent.getContent(), locationValidatorContent.getHeader(), new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.m
                    public final Object invoke() {
                        return MobileOrderHomeMapFragment.handleHomeMapEvents$lambda$0$0(this.a, strD);
                    }
                }, null, 8, null);
                return;
            }
            return;
        }
        if (event instanceof MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent.ReloadLocationsList) {
            Listener listener = this.listener;
            if (listener != null) {
                listener.navigateToList();
                return;
            }
            return;
        }
        if (!(event instanceof MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent.RecenterMap) || (v2Var = this.mapFragment) == null) {
            return;
        }
        v2Var.recenterToGuestLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleHomeMapEvents$lambda$0$0(final MobileOrderHomeMapFragment mobileOrderHomeMapFragment, String str) {
        mobileOrderHomeMapFragment.getViewModel().onToggleQuickFilter(str, new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.e
            public final Object invoke() {
                return MobileOrderHomeMapFragment.handleHomeMapEvents$lambda$0$0$0(this.a);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleHomeMapEvents$lambda$0$0$0(MobileOrderHomeMapFragment mobileOrderHomeMapFragment) {
        c2.w0(mobileOrderHomeMapFragment.getGenericMapViewModel(), (String) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(final MobileOrderHomeMapFragment mobileOrderHomeMapFragment, Loader loader, ComposeView composeView, ComposeView composeView2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1515247158, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment.onViewCreated.<anonymous> (MobileOrderHomeMapFragment.kt:85)");
            }
            MobileOrderHomeMapViewModel.MobileOrderHomeMapState mobileOrderHomeMapState = (MobileOrderHomeMapViewModel.MobileOrderHomeMapState) j4.a(mobileOrderHomeMapFragment.getViewModel().getMapScreenState(), (CoroutineContext) null, mVar, 0, 1).getValue();
            loader.setVisibility(mobileOrderHomeMapState.getLoading() ? 0 : 8);
            composeView.setVisibility((mobileOrderHomeMapState.getLoading() || mobileOrderHomeMapState.getErrorScreenModel() != null) ? 8 : 0);
            composeView2.setVisibility(mobileOrderHomeMapState.getErrorScreenModel() == null ? 8 : 0);
            String viewFiltersText = mobileOrderHomeMapState.getViewFiltersText();
            String hideFiltersText = mobileOrderHomeMapState.getHideFiltersText();
            String showListText = mobileOrderHomeMapState.getShowListText();
            String quickFiltersText = mobileOrderHomeMapState.getQuickFiltersText();
            List<com.disney.wdpro.fnb.commons.compose.ui.components.filters.n> quickFilterOptions = mobileOrderHomeMapState.getQuickFilterOptions();
            boolean zP = mVar.P(mobileOrderHomeMapFragment);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.n
                    public final Object invoke() {
                        return MobileOrderHomeMapFragment.onViewCreated$lambda$0$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            Function0 function0 = (Function0) objN;
            boolean zP2 = mVar.P(mobileOrderHomeMapFragment);
            Object objN2 = mVar.N();
            if (zP2 || objN2 == n1.m.a.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.b
                    public final Object invoke() {
                        return MobileOrderHomeMapFragment.onViewCreated$lambda$0$1$0(this.a);
                    }
                };
                mVar.G(objN2);
            }
            Function0 function1 = (Function0) objN2;
            boolean zP3 = mVar.P(mobileOrderHomeMapFragment);
            Object objN3 = mVar.N();
            if (zP3 || objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.c
                    public final Object invoke(Object obj) {
                        return MobileOrderHomeMapFragment.onViewCreated$lambda$0$2$0(this.a, (com.disney.wdpro.fnb.commons.compose.ui.components.filters.n) obj);
                    }
                };
                mVar.G(objN3);
            }
            Function1 function2 = (Function1) objN3;
            boolean zP4 = mVar.P(mobileOrderHomeMapFragment);
            Object objN4 = mVar.N();
            if (zP4 || objN4 == n1.m.a.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.d
                    public final Object invoke(Object obj) {
                        return MobileOrderHomeMapFragment.onViewCreated$lambda$0$3$0(this.a, ((Boolean) obj).booleanValue());
                    }
                };
                mVar.G(objN4);
            }
            q0.m(viewFiltersText, hideFiltersText, showListText, function0, quickFiltersText, (l2.d) null, function1, quickFilterOptions, function2, (Function1) objN4, (String) null, mVar, 0, 0, 1056);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$0$0(MobileOrderHomeMapFragment mobileOrderHomeMapFragment) {
        mobileOrderHomeMapFragment.getViewModel().trackActionShowList();
        Listener listener = mobileOrderHomeMapFragment.listener;
        if (listener != null) {
            listener.navigateToList();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$1$0(MobileOrderHomeMapFragment mobileOrderHomeMapFragment) {
        Listener listener = mobileOrderHomeMapFragment.listener;
        if (listener != null) {
            listener.navigateToMapFilters();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$2$0(final MobileOrderHomeMapFragment mobileOrderHomeMapFragment, com.disney.wdpro.fnb.commons.compose.ui.components.filters.n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "toggleFilterModel");
        if (mobileOrderHomeMapFragment.needToGoToLocationValidatorForNearbyFilter(nVar)) {
            mobileOrderHomeMapFragment.getViewModel().buildLocationValidatorContentOverride(nVar);
        } else {
            String strD = nVar.d();
            if (strD != null) {
                mobileOrderHomeMapFragment.getViewModel().onToggleQuickFilter(strD, new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.l
                    public final Object invoke() {
                        return MobileOrderHomeMapFragment.onViewCreated$lambda$0$2$0$0$0(this.a);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$2$0$0$0(MobileOrderHomeMapFragment mobileOrderHomeMapFragment) {
        c2.w0(mobileOrderHomeMapFragment.getGenericMapViewModel(), (String) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0$3$0(MobileOrderHomeMapFragment mobileOrderHomeMapFragment, boolean z) {
        mobileOrderHomeMapFragment.getViewModel().trackViewHideFilterAction(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$1(MobileOrderHomeMapFragment mobileOrderHomeMapFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1116106579, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment.onViewCreated.<anonymous> (MobileOrderHomeMapFragment.kt:124)");
            }
            hq.e errorScreenModel = ((MobileOrderHomeMapViewModel.MobileOrderHomeMapState) j4.a(mobileOrderHomeMapFragment.getViewModel().getMapScreenState(), (CoroutineContext) null, mVar, 0, 1).getValue()).getErrorScreenModel();
            if (errorScreenModel == null) {
                mVar.s(1705821593);
            } else {
                mVar.s(1705821594);
                hq.d.d((androidx.compose.ui.e) null, errorScreenModel, mVar, hq.e.$stable << 3, 1);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2$0(final MobileOrderHomeMapFragment mobileOrderHomeMapFragment, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1328509271, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment.onViewCreated.<anonymous>.<anonymous> (MobileOrderHomeMapFragment.kt:132)");
            }
            MobileOrderHomeMapViewModel.MobileOrderHomeMapState mobileOrderHomeMapState = (MobileOrderHomeMapViewModel.MobileOrderHomeMapState) j4.a(mobileOrderHomeMapFragment.getViewModel().getMapScreenState(), (CoroutineContext) null, mVar, 0, 1).getValue();
            String screenTitle = mobileOrderHomeMapState.getScreenTitle();
            int appBarNavigationIcon = mobileOrderHomeMapState.getAppBarNavigationIcon();
            String screenTitleContentDescription = mobileOrderHomeMapState.getScreenTitleContentDescription();
            String appBarIconContentDescription = mobileOrderHomeMapState.getAppBarIconContentDescription();
            boolean zP = mVar.P(mobileOrderHomeMapFragment);
            Object objN = mVar.N();
            if (zP || objN == n1.m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.i
                    public final Object invoke() {
                        return MobileOrderHomeMapFragment.onViewCreated$lambda$2$0$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            MobileOrderListAppBarKt.MobileOrderListAppBar(new MobileOrderListAppBarModel(appBarNavigationIcon, screenTitle, null, null, (Function0) objN, appBarIconContentDescription, screenTitleContentDescription, null, null, 396, null), mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2$0$0$0(MobileOrderHomeMapFragment mobileOrderHomeMapFragment) {
        Listener listener = mobileOrderHomeMapFragment.listener;
        if (listener != null) {
            listener.navigateToList();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$3(MobileOrderHomeMapFragment mobileOrderHomeMapFragment) {
        c2.w0(mobileOrderHomeMapFragment.getGenericMapViewModel(), (String) null, 1, (Object) null);
        return Unit.INSTANCE;
    }

    private final void setupMap(Bundle savedInstanceState) {
        if ((savedInstanceState != null ? savedInstanceState.getBoolean(FRAGMENT_RESTORED) : false) || isStateSaved()) {
            return;
        }
        v2 v2VarB = v2.a.b(v2.Companion, false, false, false, false, false, false, false, (String) null, (Float) null, 511, (Object) null);
        this.mapFragment = v2VarB;
        if (v2VarB != null) {
            getParentFragmentManager().r().w(R.id.restaurants_map_fragment_container, v2VarB, v2.class.getName()).k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderHomeMapViewModel viewModel_delegate$lambda$0(MobileOrderHomeMapFragment mobileOrderHomeMapFragment) {
        r rVarRequireActivity = mobileOrderHomeMapFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        return (MobileOrderHomeMapViewModel) v1.f(rVarRequireActivity, mobileOrderHomeMapFragment.getViewModelFactory()).a(MobileOrderHomeMapViewModel.class);
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel> getViewModelFactory() {
        com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    @NotNull
    public final com.disney.wdpro.fnb.commons.k<c2> getViewModelFactoryGenericMap() {
        com.disney.wdpro.fnb.commons.k<c2> kVar = this.viewModelFactoryGenericMap;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactoryGenericMap");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof MobileOrderHomeListFragment.Listener, "activity must implement " + Listener.class.getName(), new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderHomeMapFragmentSubComponent homeMapFragmentSubComponent = listener != null ? listener.getHomeMapFragmentSubComponent() : null;
        this.component = homeMapFragmentSubComponent;
        if (homeMapFragmentSubComponent != null) {
            homeMapFragmentSubComponent.inject(this);
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.opp_dine_restaurants_map_fragment, container, false);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onResumeFromBackground() {
        getViewModel().checkIfNeedToReloadList();
    }

    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean(FRAGMENT_RESTORED, true);
        super.onSaveInstanceState(outState);
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        hideHeaderNoAnimation();
        m0<MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent> homeMapEvents = getViewModel().getHomeMapEvents();
        ViewModelExtKt.a(this, homeMapEvents);
        homeMapEvents.observe(this, new MobileOrderHomeMapFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.MobileOrderHomeMapFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m180invoke((MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m180invoke(MobileOrderHomeMapViewModel.MobileOrderHomeMapEvent mobileOrderHomeMapEvent) {
                this.$receiver$inlined.handleHomeMapEvents(mobileOrderHomeMapEvent);
            }
        }));
        setupMap(savedInstanceState);
        ComposeView composeViewFindViewById = view.findViewById(R.id.map_app_bar);
        final ComposeView composeViewFindViewById2 = view.findViewById(R.id.compose_view_filters);
        final Loader loaderFindViewById = view.findViewById(R.id.opp_home_screen_loader);
        final ComposeView composeViewFindViewById3 = view.findViewById(R.id.error_screen_view);
        composeViewFindViewById2.setContent(v.c(1515247158, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.a
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderHomeMapFragment.onViewCreated$lambda$0(this.a, loaderFindViewById, composeViewFindViewById2, composeViewFindViewById3, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        composeViewFindViewById3.setContent(v.c(-1116106579, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.f
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderHomeMapFragment.onViewCreated$lambda$1(this.a, (n1.m) obj, ((Integer) obj2).intValue());
            }
        }));
        if (composeViewFindViewById != null) {
            composeViewFindViewById.setContent(v.c(-1328509271, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.g
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderHomeMapFragment.onViewCreated$lambda$2$0(this.a, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }));
        }
        getGenericMapViewModel().a1(MobileOrderMapDataSource.MAP_TYPE);
        getViewModel().loadData(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.map.h
            public final Object invoke() {
                return MobileOrderHomeMapFragment.onViewCreated$lambda$3(this.a);
            }
        });
    }

    public final void setViewModelFactory(@NotNull com.disney.wdpro.fnb.commons.k<MobileOrderHomeMapViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }

    public final void setViewModelFactoryGenericMap(@NotNull com.disney.wdpro.fnb.commons.k<c2> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactoryGenericMap = kVar;
    }
}
