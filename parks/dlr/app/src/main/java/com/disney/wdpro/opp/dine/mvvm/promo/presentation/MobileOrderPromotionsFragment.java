package com.disney.wdpro.opp.dine.mvvm.promo.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails;
import com.disney.wdpro.opp.dine.databinding.OppDinePromotionsFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.promo.di.MobileOrderPromotionsSubComponent;
import com.disney.wdpro.opp.dine.mvvm.promo.presentation.adapter.MobileOrderPromotionViewDA;
import com.disney.wdpro.opp.dine.mvvm.promo.presentation.adapter.MobileOrderPromotionsAdapter;
import com.disney.wdpro.opp.dine.ui.arrival_window.adapter.ArrivalWindowErrorStateDA;
import com.disney.wdpro.opp.dine.ui.model.PromotionsViewModel;
import com.disney.wdpro.opp.dine.ui.util.ViewExtensionKt;
import com.disney.wdpro.support.anim.e;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0002VUB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b'\u0010(J-\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b.\u0010/J!\u00101\u001a\u00020\u00052\u0006\u00100\u001a\u00020-2\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0005H\u0016¢\u0006\u0004\b3\u0010\u0004J\u000f\u00104\u001a\u00020\u0005H\u0016¢\u0006\u0004\b4\u0010\u0004J\u0019\u00105\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b5\u0010(J\u0017\u00106\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b6\u0010\u001aJ\u0017\u00107\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b7\u0010\u001aJ\u000f\u00108\u001a\u00020\u0005H\u0016¢\u0006\u0004\b8\u0010\u0004R\u0018\u0010:\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010=\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010@\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010C\u001a\u00020B8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010F\u001a\u00020E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR(\u0010J\u001a\b\u0012\u0004\u0012\u00020I0H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001b\u0010T\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S¨\u0006W"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionViewDA$ActionsListener;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initObservers", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState;", "state", "handleScreenStates", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsState;)V", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent;", "event", "handleScreenEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel$MobileOrderPromotionsEvent;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "title", "setHeader", "(Ljava/lang/String;)V", "Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModel;", "promotionsViewModel", "displayCurrentPromotions", "(Lcom/disney/wdpro/opp/dine/ui/model/PromotionsViewModel;)V", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "promoDetails", "navigatePromotionDetails", "(Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;)V", "navigateBack", "showLoader", "Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;", "errorStateModel", "displayErrorView", "(Lcom/disney/wdpro/opp/dine/ui/arrival_window/adapter/ArrivalWindowErrorStateDA$ArrivalWindowErrorStateModel;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onStop", "onActivityCreated", "onPromoSelected", "onViewPromoDetailsClicked", "onBackPressed", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionsAdapter;", "mobileOrderPromotionsAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/adapter/MobileOrderPromotionsAdapter;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsFragment$Listener;", "Lcom/disney/wdpro/opp/dine/databinding/OppDinePromotionsFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDinePromotionsFragmentBinding;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/di/MobileOrderPromotionsSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/promo/di/MobileOrderPromotionsSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsViewModel;", "viewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderPromotionsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderPromotionsFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n*L\n1#1,182:1\n65#2,2:183\n50#2:185\n67#2:186\n65#2,2:187\n50#2:189\n67#2:190\n34#2,3:191\n37#2:195\n34#3:194\n*S KotlinDebug\n*F\n+ 1 MobileOrderPromotionsFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsFragment\n*L\n68#1:183,2\n68#1:185\n68#1:186\n69#1:187,2\n69#1:189\n69#1:190\n47#1:191,3\n47#1:195\n47#1:194\n*E\n"})
public final class MobileOrderPromotionsFragment extends MobileOrderBaseFragment implements MobileOrderPromotionViewDA.ActionsListener {

    @NotNull
    private static final String BANNER_TAG = "CurrentPromotionsErrorBannerTag";
    private OppDinePromotionsFragmentBinding binding;
    private MobileOrderPromotionsSubComponent component;
    private Listener listener;

    @Nullable
    private MobileOrderPromotionsAdapter mobileOrderPromotionsAdapter;

    @Nullable
    private RecyclerView recyclerView;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.promo.presentation.a
        public final Object invoke() {
            return MobileOrderPromotionsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderPromotionsViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "BANNER_TAG", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "createFragmentNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry createFragmentNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(new MobileOrderPromotionsFragment()).withAnimations(new e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/promo/presentation/MobileOrderPromotionsFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "mobileOrderPromotionsSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/promo/di/MobileOrderPromotionsSubComponent;", "getMobileOrderPromotionsSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/promo/di/MobileOrderPromotionsSubComponent;", "navigateOneStepBack", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "navigateToPromotionDetails", "promoDetails", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @NotNull
        MobileOrderPromotionsSubComponent getMobileOrderPromotionsSubComponent();

        void navigateOneStepBack();

        void navigateToPromotionDetails(@NotNull PromoDetails promoDetails);
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry createFragmentNavigationEntry() {
        return INSTANCE.createFragmentNavigationEntry();
    }

    private final void displayCurrentPromotions(PromotionsViewModel promotionsViewModel) {
        MobileOrderPromotionsAdapter mobileOrderPromotionsAdapter = this.mobileOrderPromotionsAdapter;
        if (mobileOrderPromotionsAdapter != null) {
            mobileOrderPromotionsAdapter.setPromotionsDetails(promotionsViewModel);
        }
    }

    private final void displayErrorView(ArrivalWindowErrorStateDA.ArrivalWindowErrorStateModel errorStateModel) {
        MobileOrderPromotionsAdapter mobileOrderPromotionsAdapter = this.mobileOrderPromotionsAdapter;
        if (mobileOrderPromotionsAdapter != null) {
            mobileOrderPromotionsAdapter.showErrorScreen(errorStateModel);
        }
    }

    private final MobileOrderPromotionsViewModel getViewModel() {
        return (MobileOrderPromotionsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderPromotionsViewModel.MobileOrderPromotionsEvent event) {
        if (event instanceof MobileOrderPromotionsViewModel.MobileOrderPromotionsEvent.DisplayLoader) {
            showLoader();
        } else if (event instanceof MobileOrderPromotionsViewModel.MobileOrderPromotionsEvent.NavigateBack) {
            navigateBack();
        } else if (event instanceof MobileOrderPromotionsViewModel.MobileOrderPromotionsEvent.NavigateToPromotionDetails) {
            navigatePromotionDetails(((MobileOrderPromotionsViewModel.MobileOrderPromotionsEvent.NavigateToPromotionDetails) event).getPromoDetails());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenStates(MobileOrderPromotionsViewModel.MobileOrderPromotionsState state) {
        if (state instanceof MobileOrderPromotionsViewModel.MobileOrderPromotionsState.Init) {
            setHeader(((MobileOrderPromotionsViewModel.MobileOrderPromotionsState.Init) state).getHeader());
        } else if (state instanceof MobileOrderPromotionsViewModel.MobileOrderPromotionsState.ShowCurrentPromotions) {
            displayCurrentPromotions(((MobileOrderPromotionsViewModel.MobileOrderPromotionsState.ShowCurrentPromotions) state).getPromotions());
        } else if (state instanceof MobileOrderPromotionsViewModel.MobileOrderPromotionsState.ShowError) {
            displayErrorView(((MobileOrderPromotionsViewModel.MobileOrderPromotionsState.ShowError) state).getErrorStateModel());
        }
    }

    private final void initObservers() {
        m0<MobileOrderPromotionsViewModel.MobileOrderPromotionsState> promotionsState = getViewModel().getPromotionsState();
        ViewModelExtKt.a(this, promotionsState);
        promotionsState.observe(this, new MobileOrderPromotionsFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderPromotionsViewModel.MobileOrderPromotionsState, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsFragment$initObservers$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m290invoke((MobileOrderPromotionsViewModel.MobileOrderPromotionsState) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m290invoke(MobileOrderPromotionsViewModel.MobileOrderPromotionsState mobileOrderPromotionsState) {
                this.$receiver$inlined.handleScreenStates(mobileOrderPromotionsState);
            }
        }));
        m0<MobileOrderPromotionsViewModel.MobileOrderPromotionsEvent> promotionsEvent = getViewModel().getPromotionsEvent();
        ViewModelExtKt.a(this, promotionsEvent);
        promotionsEvent.observe(this, new MobileOrderPromotionsFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderPromotionsViewModel.MobileOrderPromotionsEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.promo.presentation.MobileOrderPromotionsFragment$initObservers$$inlined$reObserve$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m291invoke((MobileOrderPromotionsViewModel.MobileOrderPromotionsEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m291invoke(MobileOrderPromotionsViewModel.MobileOrderPromotionsEvent mobileOrderPromotionsEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderPromotionsEvent);
            }
        }));
    }

    private final void navigateBack() {
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        listener.navigateOneStepBack();
    }

    private final void navigatePromotionDetails(PromoDetails promoDetails) {
        Listener listener = this.listener;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        listener.navigateToPromotionDetails(promoDetails);
    }

    private final void setHeader(String title) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(title);
        }
    }

    private final void showLoader() {
        MobileOrderPromotionsAdapter mobileOrderPromotionsAdapter = this.mobileOrderPromotionsAdapter;
        if (mobileOrderPromotionsAdapter != null) {
            mobileOrderPromotionsAdapter.showLoader();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderPromotionsViewModel viewModel_delegate$lambda$0(MobileOrderPromotionsFragment mobileOrderPromotionsFragment) {
        return (MobileOrderPromotionsViewModel) v1.d(mobileOrderPromotionsFragment, mobileOrderPromotionsFragment.getViewModelFactory()).a(MobileOrderPromotionsViewModel.class);
    }

    @NotNull
    public final k<MobileOrderPromotionsViewModel> getViewModelFactory() {
        k<MobileOrderPromotionsViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        getViewModel().init();
        getViewModel().fetchPromotions();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement MobileOrderPromotionsFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onBackPressed() {
        getViewModel().onBackPressed();
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderPromotionsSubComponent mobileOrderPromotionsSubComponent = null;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        MobileOrderPromotionsSubComponent mobileOrderPromotionsSubComponent2 = listener.getMobileOrderPromotionsSubComponent();
        this.component = mobileOrderPromotionsSubComponent2;
        if (mobileOrderPromotionsSubComponent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("component");
        } else {
            mobileOrderPromotionsSubComponent = mobileOrderPromotionsSubComponent2;
        }
        mobileOrderPromotionsSubComponent.inject(this);
        this.mobileOrderPromotionsAdapter = new MobileOrderPromotionsAdapter(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OppDinePromotionsFragmentBinding oppDinePromotionsFragmentBindingInflate = OppDinePromotionsFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(oppDinePromotionsFragmentBindingInflate, "inflate(...)");
        this.binding = oppDinePromotionsFragmentBindingInflate;
        if (oppDinePromotionsFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDinePromotionsFragmentBindingInflate = null;
        }
        return oppDinePromotionsFragmentBindingInflate.getRoot();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.promo.presentation.adapter.MobileOrderPromotionViewDA.ActionsListener
    public void onPromoSelected(@NotNull PromoDetails promoDetails) {
        Intrinsics.checkNotNullParameter(promoDetails, "promoDetails");
        getViewModel().onApplyPromoClicked(promoDetails);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onStart() {
        super.onStart();
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.mobileOrderPromotionsAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onStop() {
        super.onStop();
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            ViewExtensionKt.clear(recyclerView);
        }
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initObservers();
        OppDinePromotionsFragmentBinding oppDinePromotionsFragmentBinding = this.binding;
        if (oppDinePromotionsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDinePromotionsFragmentBinding = null;
        }
        this.recyclerView = oppDinePromotionsFragmentBinding.promosRecyclerView;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.promo.presentation.adapter.MobileOrderPromotionViewDA.ActionsListener
    public void onViewPromoDetailsClicked(@NotNull PromoDetails promoDetails) {
        Intrinsics.checkNotNullParameter(promoDetails, "promoDetails");
        getViewModel().onViewPromoDetailsClicked(promoDetails);
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderPromotionsViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
