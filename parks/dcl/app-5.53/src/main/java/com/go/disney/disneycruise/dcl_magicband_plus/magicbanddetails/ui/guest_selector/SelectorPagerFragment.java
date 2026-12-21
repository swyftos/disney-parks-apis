package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager2.widget.ViewPager2;
import com.disney.wdpro.ma.support.core.primitive.MAInt;
import com.disney.wdpro.ma.support.core.vm.MAViewModelFactory;
import com.disney.wdpro.ma.view_commons.viewpager.MAPeekNeighborPagesPageTransformer;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.R$dimen;
import com.go.disney.disneycruise.dcl_magicband_plus.R$id;
import com.go.disney.disneycruise.dcl_magicband_plus.R$layout;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector.SelectorPagerComponentProvider;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.model.guestselector.HawkeyeHubGuest;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager.SelectorPagerAdapter;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.pager.TabConfigurationStrategy;
import com.google.android.material.tabs.TabLayoutMediator;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: SelectorPagerFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 >2\u00020\u0001:\u0002?>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J%\u0010\f\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J-\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!R\"\u0010#\u001a\u00020\"8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R(\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00105\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00109R\u0016\u0010<\u001a\u00020;8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "initViews", "initDependencyInjection", "", "defaultSelecteditemId", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "itemList", "initViewModel", "(Ljava/lang/String;Ljava/util/List;)V", "newSelectedGuest", "guestList", "handleNewGuestSelection", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;Ljava/util/List;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState;", "state", "handleStates", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel$GuestSelectorState;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/TabConfigurationStrategy;", "tabConfigurationStrategy", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/TabConfigurationStrategy;", "getTabConfigurationStrategy$dcl_magicband_plus_release", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/TabConfigurationStrategy;", "setTabConfigurationStrategy$dcl_magicband_plus_release", "(Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/TabConfigurationStrategy;)V", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel;", "pagerViewModelFactory", "Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "getPagerViewModelFactory$dcl_magicband_plus_release", "()Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;", "setPagerViewModelFactory$dcl_magicband_plus_release", "(Lcom/disney/wdpro/ma/support/core/vm/MAViewModelFactory;)V", "selectorPagerViewModel$delegate", "Lkotlin/Lazy;", "getSelectorPagerViewModel", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerViewModel;", "selectorPagerViewModel", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/HawkeyeSharedManageScreenViewModel;", "sharedManageScreenViewModel$delegate", "getSharedManageScreenViewModel", "()Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/HawkeyeSharedManageScreenViewModel;", "sharedManageScreenViewModel", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/SelectorPagerAdapter;", "selectorPagerAdapter", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/pager/SelectorPagerAdapter;", "Companion", "NavigationArgs", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nSelectorPagerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectorPagerFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt\n+ 4 ViewComponentExtensions.kt\ncom/disney/wdpro/ma/support/core/vm/ViewComponentExtensionsKt$getViewModel$1\n*L\n1#1,150:1\n1#2:151\n10#3,3:152\n13#3:156\n10#4:155\n*S KotlinDebug\n*F\n+ 1 SelectorPagerFragment.kt\ncom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerFragment\n*L\n37#1:152,3\n37#1:156\n37#1:155\n*E\n"})
public final class SelectorPagerFragment extends Fragment implements TraceFieldInterface {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public Trace _nr_trace;

    @Inject
    public MAViewModelFactory<SelectorPagerViewModel> pagerViewModelFactory;
    private SelectorPagerAdapter selectorPagerAdapter;

    /* JADX INFO: renamed from: selectorPagerViewModel$delegate, reason: from kotlin metadata */
    private final Lazy selectorPagerViewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerFragment$$ExternalSyntheticLambda0
        public final Object invoke() {
            return SelectorPagerFragment.selectorPagerViewModel_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: sharedManageScreenViewModel$delegate, reason: from kotlin metadata */
    private final Lazy sharedManageScreenViewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerFragment$$ExternalSyntheticLambda1
        public final Object invoke() {
            return SelectorPagerFragment.sharedManageScreenViewModel_delegate$lambda$1(this.f$0);
        }
    });

    @Inject
    public TabConfigurationStrategy tabConfigurationStrategy;

    protected void onStart() {
        super.onStart();
    }

    protected void onStop() {
        super.onStop();
    }

    public final TabConfigurationStrategy getTabConfigurationStrategy$dcl_magicband_plus_release() {
        TabConfigurationStrategy tabConfigurationStrategy = this.tabConfigurationStrategy;
        if (tabConfigurationStrategy != null) {
            return tabConfigurationStrategy;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tabConfigurationStrategy");
        return null;
    }

    public final MAViewModelFactory<SelectorPagerViewModel> getPagerViewModelFactory$dcl_magicband_plus_release() {
        MAViewModelFactory<SelectorPagerViewModel> mAViewModelFactory = this.pagerViewModelFactory;
        if (mAViewModelFactory != null) {
            return mAViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pagerViewModelFactory");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SelectorPagerViewModel getSelectorPagerViewModel() {
        return (SelectorPagerViewModel) this.selectorPagerViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectorPagerViewModel selectorPagerViewModel_delegate$lambda$0(SelectorPagerFragment selectorPagerFragment) {
        return (SelectorPagerViewModel) ViewModelProviders.of(selectorPagerFragment, selectorPagerFragment.getPagerViewModelFactory$dcl_magicband_plus_release()).get(SelectorPagerViewModel.class);
    }

    private final HawkeyeSharedManageScreenViewModel getSharedManageScreenViewModel() {
        return (HawkeyeSharedManageScreenViewModel) this.sharedManageScreenViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HawkeyeSharedManageScreenViewModel sharedManageScreenViewModel_delegate$lambda$1(SelectorPagerFragment selectorPagerFragment) {
        return (HawkeyeSharedManageScreenViewModel) ViewModelProviders.of(selectorPagerFragment.requireActivity()).get(HawkeyeSharedManageScreenViewModel.class);
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        try {
            TraceMachine.enterMethod(this._nr_trace, "SelectorPagerFragment#onCreateView", (ArrayList) null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod((Trace) null, "SelectorPagerFragment#onCreateView", (ArrayList) null);
        }
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_manage_selector_pager, container, false);
        TraceMachine.exitMethod();
        return viewInflate;
    }

    public void onViewCreated(View view, Bundle savedInstanceState) {
        NavigationArgs navigationArgs;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null || (navigationArgs = (NavigationArgs) arguments.getParcelable("navigation_args")) == null) {
            return;
        }
        initDependencyInjection();
        initViews();
        initViewModel(navigationArgs.getDefaultItemSelectedId(), navigationArgs.getItemList());
    }

    private final void initViews() {
        ViewPager2 viewPager2FindViewById;
        ViewPager2 viewPager2FindViewById2;
        ViewPager2 viewPager2FindViewById3;
        ViewPager2 viewPager2FindViewById4;
        ViewPager2 viewPager2FindViewById5;
        View view = getView();
        if (view != null && (viewPager2FindViewById5 = view.findViewById(R$id.itemListPager)) != null) {
            viewPager2FindViewById5.setClipChildren(false);
        }
        View view2 = getView();
        SelectorPagerAdapter selectorPagerAdapter = null;
        View childAt = (view2 == null || (viewPager2FindViewById4 = view2.findViewById(R$id.itemListPager)) == null) ? null : viewPager2FindViewById4.getChildAt(0);
        ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup != null) {
            viewGroup.setClipChildren(false);
        }
        this.selectorPagerAdapter = new SelectorPagerAdapter();
        View view3 = getView();
        if (view3 != null && (viewPager2FindViewById3 = view3.findViewById(R$id.itemListPager)) != null) {
            SelectorPagerAdapter selectorPagerAdapter2 = this.selectorPagerAdapter;
            if (selectorPagerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectorPagerAdapter");
            } else {
                selectorPagerAdapter = selectorPagerAdapter2;
            }
            viewPager2FindViewById3.setAdapter(selectorPagerAdapter);
        }
        View view4 = getView();
        if (view4 != null && (viewPager2FindViewById2 = view4.findViewById(R$id.itemListPager)) != null) {
            viewPager2FindViewById2.setOffscreenPageLimit(2);
        }
        MAInt.MANonNegativeInt mANonNegativeInt = new MAInt.MANonNegativeInt(MathKt.roundToInt(getResources().getDimension(R$dimen.hawkeye_translation_to_reveal_side_guests)));
        View view5 = getView();
        if (view5 != null && (viewPager2FindViewById = view5.findViewById(R$id.itemListPager)) != null) {
            viewPager2FindViewById.setPageTransformer(new MAPeekNeighborPagesPageTransformer(mANonNegativeInt));
        }
        new TabLayoutMediator(requireView().findViewById(R$id.selectorPagerTabs), requireView().findViewById(R$id.itemListPager), getTabConfigurationStrategy$dcl_magicband_plus_release()).attach();
    }

    private final void initDependencyInjection() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.di.guest_selector.SelectorPagerComponentProvider");
        ((SelectorPagerComponentProvider) application).getSelectorPagerComponent().inject(this);
    }

    private final void initViewModel(String defaultSelecteditemId, final List<HawkeyeHubGuest> itemList) {
        getSelectorPagerViewModel().getGuestSelectorState().observe(getViewLifecycleOwner(), new SelectorPagerFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerFragment$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return SelectorPagerFragment.initViewModel$lambda$2(this.f$0, (SelectorPagerViewModel.GuestSelectorState) obj);
            }
        }));
        getSelectorPagerViewModel().getGuestSelectionsLiveData().observe(getViewLifecycleOwner(), new SelectorPagerFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerFragment$$ExternalSyntheticLambda3
            public final Object invoke(Object obj) {
                return SelectorPagerFragment.initViewModel$lambda$3(this.f$0, itemList, (HawkeyeHubGuest) obj);
            }
        }));
        getSelectorPagerViewModel().initialize(defaultSelecteditemId, itemList);
        getSharedManageScreenViewModel().setNumberOfUsers(itemList.size());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    public static final Unit initViewModel$lambda$2(SelectorPagerFragment selectorPagerFragment, SelectorPagerViewModel.GuestSelectorState guestSelectorState) throws NoWhenBranchMatchedException, NotImplementedError {
        selectorPagerFragment.handleStates(guestSelectorState);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initViewModel$lambda$3(SelectorPagerFragment selectorPagerFragment, List list, HawkeyeHubGuest hawkeyeHubGuest) {
        selectorPagerFragment.handleNewGuestSelection(hawkeyeHubGuest, list);
        return Unit.INSTANCE;
    }

    private final void handleNewGuestSelection(HawkeyeHubGuest newSelectedGuest, List<HawkeyeHubGuest> guestList) {
        getSharedManageScreenViewModel().setPositionOfUser(CollectionsKt.indexOf(guestList, newSelectedGuest));
        if (newSelectedGuest != null) {
            getSharedManageScreenViewModel().newGuestSelected(newSelectedGuest);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    private final void handleStates(final SelectorPagerViewModel.GuestSelectorState state) throws NoWhenBranchMatchedException, NotImplementedError {
        ViewPager2 viewPager2FindViewById;
        if (state instanceof SelectorPagerViewModel.GuestSelectorState.Initialized) {
            SelectorPagerViewModel.GuestSelectorState.Initialized initialized = (SelectorPagerViewModel.GuestSelectorState.Initialized) state;
            getTabConfigurationStrategy$dcl_magicband_plus_release().setTabDataList(initialized.getGuestPagerItems());
            SelectorPagerAdapter selectorPagerAdapter = this.selectorPagerAdapter;
            if (selectorPagerAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("selectorPagerAdapter");
                selectorPagerAdapter = null;
            }
            selectorPagerAdapter.setItems(initialized.getGuestPagerItems());
            View view = getView();
            if (view == null || (viewPager2FindViewById = view.findViewById(R$id.itemListPager)) == null) {
                return;
            }
            viewPager2FindViewById.post(new Runnable() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerFragment$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    SelectorPagerFragment.handleStates$lambda$4(this.f$0, state);
                }
            });
            return;
        }
        if (Intrinsics.areEqual(state, SelectorPagerViewModel.GuestSelectorState.Error.INSTANCE)) {
            return;
        }
        if (state != null) {
            throw new NoWhenBranchMatchedException();
        }
        throw new NotImplementedError("An operation is not implemented: State was null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleStates$lambda$4(final SelectorPagerFragment selectorPagerFragment, SelectorPagerViewModel.GuestSelectorState guestSelectorState) {
        ViewPager2 viewPager2FindViewById;
        ViewPager2 viewPager2FindViewById2;
        View view = selectorPagerFragment.getView();
        if (view != null && (viewPager2FindViewById2 = view.findViewById(R$id.itemListPager)) != null) {
            viewPager2FindViewById2.setCurrentItem(((SelectorPagerViewModel.GuestSelectorState.Initialized) guestSelectorState).getStartingGuestPosition(), true);
        }
        View view2 = selectorPagerFragment.getView();
        if (view2 == null || (viewPager2FindViewById = view2.findViewById(R$id.itemListPager)) == null) {
            return;
        }
        viewPager2FindViewById.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.guest_selector.SelectorPagerFragment$handleStates$1$1
            public void onPageSelected(int position) {
                this.this$0.getSelectorPagerViewModel().newGuestSelected(position);
            }
        });
    }

    /* JADX INFO: compiled from: SelectorPagerFragment.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0011J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerFragment$NavigationArgs;", "Landroid/os/Parcelable;", "", "defaultItemSelectedId", "", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/model/guestselector/HawkeyeHubGuest;", "itemList", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getDefaultItemSelectedId", "Ljava/util/List;", "getItemList", "()Ljava/util/List;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final /* data */ class NavigationArgs implements Parcelable {
        public static final Parcelable.Creator<NavigationArgs> CREATOR = new Creator();
        private final String defaultItemSelectedId;
        private final List<HawkeyeHubGuest> itemList;

        /* JADX INFO: compiled from: SelectorPagerFragment.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public static final class Creator implements Parcelable.Creator<NavigationArgs> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NavigationArgs createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(HawkeyeHubGuest.CREATOR.createFromParcel(parcel));
                }
                return new NavigationArgs(string, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final NavigationArgs[] newArray(int i) {
                return new NavigationArgs[i];
            }
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NavigationArgs)) {
                return false;
            }
            NavigationArgs navigationArgs = (NavigationArgs) other;
            return Intrinsics.areEqual(this.defaultItemSelectedId, navigationArgs.defaultItemSelectedId) && Intrinsics.areEqual(this.itemList, navigationArgs.itemList);
        }

        public int hashCode() {
            return (this.defaultItemSelectedId.hashCode() * 31) + this.itemList.hashCode();
        }

        public String toString() {
            return "NavigationArgs(defaultItemSelectedId=" + this.defaultItemSelectedId + ", itemList=" + this.itemList + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.defaultItemSelectedId);
            List<HawkeyeHubGuest> list = this.itemList;
            dest.writeInt(list.size());
            Iterator<HawkeyeHubGuest> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }

        public NavigationArgs(String str, List<HawkeyeHubGuest> list) {
            Intrinsics.checkNotNullParameter(str, "defaultItemSelectedId");
            Intrinsics.checkNotNullParameter(list, "itemList");
            this.defaultItemSelectedId = str;
            this.itemList = list;
        }

        public final String getDefaultItemSelectedId() {
            return this.defaultItemSelectedId;
        }

        public final List<HawkeyeHubGuest> getItemList() {
            return this.itemList;
        }
    }

    /* JADX INFO: compiled from: SelectorPagerFragment.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerFragment$Companion;", "", "<init>", "()V", "GUEST_SELECTOR_TAG", "", "NAVIGATION_ARGS", "newInstance", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerFragment;", "navigationArgs", "Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/ui/guest_selector/SelectorPagerFragment$NavigationArgs;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SelectorPagerFragment newInstance(NavigationArgs navigationArgs) {
            Intrinsics.checkNotNullParameter(navigationArgs, "navigationArgs");
            SelectorPagerFragment selectorPagerFragment = new SelectorPagerFragment();
            Bundle bundle = new Bundle();
            bundle.putParcelable("navigation_args", navigationArgs);
            selectorPagerFragment.setArguments(bundle);
            return selectorPagerFragment;
        }
    }
}
