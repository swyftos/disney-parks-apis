package com.disney.wdpro.opp.dine.mvvm.offers.presentation;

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
import com.disney.wdpro.opp.dine.databinding.OppDineOfferDetailsFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.offers.di.MobileOrderOfferDetailsSubComponent;
import com.disney.wdpro.opp.dine.mvvm.offers.presentation.adapter.MobileOrderOfferDetailsViewAdapter;
import com.disney.wdpro.opp.dine.ui.model.OfferDetailsViewModel;
import com.disney.wdpro.opp.dine.util.PromotionsExtKt;
import com.disney.wdpro.support.anim.e;
import java.io.Serializable;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 @2\u00020\u0001:\u0002A@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#R\u0018\u0010%\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020'8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010+\u001a\u00020*8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R(\u00105\u001a\b\u0012\u0004\u0012\u000204038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001b\u0010?\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006B"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initObservers", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState;", "state", "handleScreenStates", "(Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel$MobileOrderOfferDetailsState;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "header", "setHeader", "(Ljava/lang/String;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsViewModel;", "detailsViewModel", "displayOfferDetails", "(Lcom/disney/wdpro/opp/dine/ui/model/OfferDetailsViewModel;)V", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/adapter/MobileOrderOfferDetailsViewAdapter;", "mobileOrderOfferDetailsAdapter", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/adapter/MobileOrderOfferDetailsViewAdapter;", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsFragment$Listener;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "promoDetails", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "Lcom/disney/wdpro/opp/dine/databinding/OppDineOfferDetailsFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/OppDineOfferDetailsFragmentBinding;", "Lcom/disney/wdpro/opp/dine/mvvm/offers/di/MobileOrderOfferDetailsSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/offers/di/MobileOrderOfferDetailsSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsViewModel;", "viewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderOfferDetailsFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderOfferDetailsFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 4 FragmentUtils.kt\ncom/disney/wdpro/paymentsui/utils/FragmentUtilsKt\n*L\n1#1,129:1\n1#2:130\n65#3,2:131\n50#3:133\n67#3:134\n52#4:135\n*S KotlinDebug\n*F\n+ 1 MobileOrderOfferDetailsFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsFragment\n*L\n85#1:131,2\n85#1:133\n85#1:134\n42#1:135\n*E\n"})
public class MobileOrderOfferDetailsFragment extends MobileOrderBaseFragment {

    @NotNull
    private static final String ARG_OPP_PROMO_DETAILS = "ARG_PROMO_DETAILS";
    private OppDineOfferDetailsFragmentBinding binding;
    private MobileOrderOfferDetailsSubComponent component;
    private Listener listener;

    @Nullable
    private MobileOrderOfferDetailsViewAdapter mobileOrderOfferDetailsAdapter;
    private PromoDetails promoDetails;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.offers.presentation.a
        public final Object invoke() {
            return MobileOrderOfferDetailsFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderOfferDetailsViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", "ARG_OPP_PROMO_DETAILS", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "promoDetails", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/promos/PromoDetails;", "newInstance", "Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsFragment;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final MobileOrderOfferDetailsFragment newInstance(PromoDetails promoDetails) {
            Bundle bundle = new Bundle();
            bundle.putSerializable(MobileOrderOfferDetailsFragment.ARG_OPP_PROMO_DETAILS, promoDetails);
            MobileOrderOfferDetailsFragment mobileOrderOfferDetailsFragment = new MobileOrderOfferDetailsFragment();
            mobileOrderOfferDetailsFragment.setArguments(bundle);
            return mobileOrderOfferDetailsFragment;
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(@NotNull PromoDetails promoDetails) {
            Intrinsics.checkNotNullParameter(promoDetails, "promoDetails");
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(newInstance(promoDetails)).withAnimations(new e()).k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/offers/presentation/MobileOrderOfferDetailsFragment$Listener;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "mobileOrderOfferDetailsSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/offers/di/MobileOrderOfferDetailsSubComponent;", "getMobileOrderOfferDetailsSubComponent", "()Lcom/disney/wdpro/opp/dine/mvvm/offers/di/MobileOrderOfferDetailsSubComponent;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener {
        @NotNull
        MobileOrderOfferDetailsSubComponent getMobileOrderOfferDetailsSubComponent();
    }

    private final MobileOrderOfferDetailsViewModel getViewModel() {
        return (MobileOrderOfferDetailsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenStates(MobileOrderOfferDetailsViewModel.MobileOrderOfferDetailsState state) {
        if (state instanceof MobileOrderOfferDetailsViewModel.MobileOrderOfferDetailsState.Init) {
            setHeader(((MobileOrderOfferDetailsViewModel.MobileOrderOfferDetailsState.Init) state).getHeader());
        } else if (state instanceof MobileOrderOfferDetailsViewModel.MobileOrderOfferDetailsState.ShowOfferDetails) {
            displayOfferDetails(((MobileOrderOfferDetailsViewModel.MobileOrderOfferDetailsState.ShowOfferDetails) state).getOfferDetails());
        }
    }

    private final void initObservers() {
        m0<MobileOrderOfferDetailsViewModel.MobileOrderOfferDetailsState> offerDetailsState = getViewModel().getOfferDetailsState();
        ViewModelExtKt.a(this, offerDetailsState);
        offerDetailsState.observe(this, new MobileOrderOfferDetailsFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderOfferDetailsViewModel.MobileOrderOfferDetailsState, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.offers.presentation.MobileOrderOfferDetailsFragment$initObservers$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m256invoke((MobileOrderOfferDetailsViewModel.MobileOrderOfferDetailsState) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m256invoke(MobileOrderOfferDetailsViewModel.MobileOrderOfferDetailsState mobileOrderOfferDetailsState) {
                this.$receiver$inlined.handleScreenStates(mobileOrderOfferDetailsState);
            }
        }));
    }

    private final void setHeader(String header) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(header);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderOfferDetailsViewModel viewModel_delegate$lambda$0(MobileOrderOfferDetailsFragment mobileOrderOfferDetailsFragment) {
        return (MobileOrderOfferDetailsViewModel) v1.f(mobileOrderOfferDetailsFragment.requireActivity(), mobileOrderOfferDetailsFragment.getViewModelFactory()).a(MobileOrderOfferDetailsViewModel.class);
    }

    public final void displayOfferDetails(@NotNull OfferDetailsViewModel detailsViewModel) {
        Intrinsics.checkNotNullParameter(detailsViewModel, "detailsViewModel");
        MobileOrderOfferDetailsViewModel viewModel = getViewModel();
        PromoDetails promoDetails = this.promoDetails;
        if (promoDetails == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promoDetails");
            promoDetails = null;
        }
        viewModel.trackStateOfferDetailsAnalytics(PromotionsExtKt.promoCodeOrName(promoDetails));
        MobileOrderOfferDetailsViewAdapter mobileOrderOfferDetailsViewAdapter = this.mobileOrderOfferDetailsAdapter;
        if (mobileOrderOfferDetailsViewAdapter != null) {
            mobileOrderOfferDetailsViewAdapter.setOfferDetails(detailsViewModel);
        }
    }

    @NotNull
    public final k<MobileOrderOfferDetailsViewModel> getViewModelFactory() {
        k<MobileOrderOfferDetailsViewModel> kVar = this.viewModelFactory;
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
        if (!(context instanceof Listener)) {
            throw new IllegalStateException("Activity must implement MobileOrderOfferDetailsFragment.Listener");
        }
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderOfferDetailsSubComponent mobileOrderOfferDetailsSubComponent = null;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        MobileOrderOfferDetailsSubComponent mobileOrderOfferDetailsSubComponent2 = listener.getMobileOrderOfferDetailsSubComponent();
        this.component = mobileOrderOfferDetailsSubComponent2;
        if (mobileOrderOfferDetailsSubComponent2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("component");
        } else {
            mobileOrderOfferDetailsSubComponent = mobileOrderOfferDetailsSubComponent2;
        }
        mobileOrderOfferDetailsSubComponent.inject(this);
        this.mobileOrderOfferDetailsAdapter = new MobileOrderOfferDetailsViewAdapter();
        if (getArguments() == null) {
            throw new IllegalArgumentException("Arguments cannot be null. Use one of the provided factory methods");
        }
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        OppDineOfferDetailsFragmentBinding oppDineOfferDetailsFragmentBindingInflate = OppDineOfferDetailsFragmentBinding.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(oppDineOfferDetailsFragmentBindingInflate, "inflate(...)");
        this.binding = oppDineOfferDetailsFragmentBindingInflate;
        if (oppDineOfferDetailsFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineOfferDetailsFragmentBindingInflate = null;
        }
        return oppDineOfferDetailsFragmentBindingInflate.getRoot();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initObservers();
        OppDineOfferDetailsFragmentBinding oppDineOfferDetailsFragmentBinding = this.binding;
        PromoDetails promoDetails = null;
        if (oppDineOfferDetailsFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            oppDineOfferDetailsFragmentBinding = null;
        }
        RecyclerView recyclerView = oppDineOfferDetailsFragmentBinding.oppOfferDetailsRecyclerView;
        recyclerView.setAdapter(this.mobileOrderOfferDetailsAdapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable(ARG_OPP_PROMO_DETAILS) : null;
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.data.services.order.moo.model.promos.PromoDetails");
        this.promoDetails = (PromoDetails) serializable;
        MobileOrderOfferDetailsViewModel viewModel = getViewModel();
        PromoDetails promoDetails2 = this.promoDetails;
        if (promoDetails2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promoDetails");
        } else {
            promoDetails = promoDetails2;
        }
        viewModel.setOfferDetails(promoDetails);
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderOfferDetailsViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
