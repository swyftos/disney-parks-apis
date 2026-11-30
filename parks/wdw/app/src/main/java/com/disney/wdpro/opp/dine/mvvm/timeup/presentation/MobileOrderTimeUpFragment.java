package com.disney.wdpro.opp.dine.mvvm.timeup.presentation;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.m0;
import androidx.lifecycle.v1;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.k;
import com.disney.wdpro.fnb.commons.util.ViewModelExtKt;
import com.disney.wdpro.fnb.commons.util.t;
import com.disney.wdpro.opp.dine.common.FacilityListNavigationListener;
import com.disney.wdpro.opp.dine.common.OppActionsActivity;
import com.disney.wdpro.opp.dine.databinding.MobileOrderAtwTimeUpFragmentBinding;
import com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment;
import com.disney.wdpro.opp.dine.mvvm.timeup.di.MobileOrderTimeUpFragmentSubComponent;
import com.disney.wdpro.opp.dine.mvvm.timeup.presentation.components.MobileOrderTimeUpScreenKt;
import com.disney.wdpro.opp.dine.mvvm.timeup.presentation.components.MobileOrderTimeUpScreenModel;
import com.disney.wdpro.support.anim.g;
import com.google.common.base.s;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.j4;
import n1.m;
import n1.w;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 62\u00020\u0001:\u000276B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J-\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u0014R\u0016\u0010!\u001a\u00020 8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010$\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010'\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b'\u0010(R(\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00105\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpFragment;", "Lcom/disney/wdpro/opp/dine/mvvm/core/fragment/MobileOrderBaseFragment;", "<init>", "()V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "handleScreenStates", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent;", "event", "handleScreenEvents", "(Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent;)V", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent$SetUI;", "setUI", "(Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel$MobileOrderTimeUpEvent$SetUI;)V", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onActivityCreated", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpFragment$Listener;", "listener", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpFragment$Listener;", "Lcom/disney/wdpro/opp/dine/databinding/MobileOrderAtwTimeUpFragmentBinding;", "binding", "Lcom/disney/wdpro/opp/dine/databinding/MobileOrderAtwTimeUpFragmentBinding;", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/di/MobileOrderTimeUpFragmentSubComponent;", "component", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/di/MobileOrderTimeUpFragmentSubComponent;", "Lcom/disney/wdpro/fnb/commons/k;", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel;", "viewModelFactory", "Lcom/disney/wdpro/fnb/commons/k;", "getViewModelFactory", "()Lcom/disney/wdpro/fnb/commons/k;", "setViewModelFactory", "(Lcom/disney/wdpro/fnb/commons/k;)V", "viewModel$delegate", "Lkotlin/Lazy;", "getViewModel", "()Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpViewModel;", "viewModel", "Companion", "Listener", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderTimeUpFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderTimeUpFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpFragment\n+ 2 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt\n+ 3 ViewModelExt.kt\ncom/disney/wdpro/fnb/commons/util/ViewModelExtKt$getViewModel$1\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,136:1\n65#2,2:137\n50#2:139\n67#2:140\n34#2,3:141\n37#2:145\n34#3:144\n1282#4,6:146\n*S KotlinDebug\n*F\n+ 1 MobileOrderTimeUpFragment.kt\ncom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpFragment\n*L\n70#1:137,2\n70#1:139\n70#1:140\n39#1:141,3\n39#1:145\n39#1:144\n86#1:146,6\n*E\n"})
public final class MobileOrderTimeUpFragment extends MobileOrderBaseFragment {

    @NotNull
    private static final String EXTRA_ANALYTICS_FACILITY_NAME = "EXTRA_SCREEN_FACILITY_NAME";

    @NotNull
    private static final String EXTRA_SCREEN_BODY_TEXT = "EXTRA_SCREEN_BODY_TEXT";
    private MobileOrderAtwTimeUpFragmentBinding binding;
    private MobileOrderTimeUpFragmentSubComponent component;
    private Listener listener;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewModel = t.a(new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.timeup.presentation.b
        public final Object invoke() {
            return MobileOrderTimeUpFragment.viewModel_delegate$lambda$0(this.a);
        }
    });

    @Inject
    public k<MobileOrderTimeUpViewModel> viewModelFactory;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpFragment$Companion;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "()V", MobileOrderTimeUpFragment.EXTRA_SCREEN_BODY_TEXT, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "EXTRA_ANALYTICS_FACILITY_NAME", "newInstance", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "bodyTextError", "facilityName", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final FragmentNavigationEntry newInstance(@NotNull String bodyTextError, @Nullable String facilityName) {
            Intrinsics.checkNotNullParameter(bodyTextError, "bodyTextError");
            Bundle bundle = new Bundle();
            bundle.putString(MobileOrderTimeUpFragment.EXTRA_SCREEN_BODY_TEXT, bodyTextError);
            bundle.putString(MobileOrderTimeUpFragment.EXTRA_ANALYTICS_FACILITY_NAME, facilityName);
            MobileOrderTimeUpFragment mobileOrderTimeUpFragment = new MobileOrderTimeUpFragment();
            mobileOrderTimeUpFragment.setArguments(bundle);
            FragmentNavigationEntry fragmentNavigationEntryK = new FragmentNavigationEntry.b(mobileOrderTimeUpFragment).withAnimations(new g()).m().k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/timeup/presentation/MobileOrderTimeUpFragment$Listener;", "Lcom/disney/wdpro/opp/dine/common/FacilityListNavigationListener;", "createTimeUpFragmentSubComponent", "Lcom/disney/wdpro/opp/dine/mvvm/timeup/di/MobileOrderTimeUpFragmentSubComponent;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Listener extends FacilityListNavigationListener {
        @NotNull
        MobileOrderTimeUpFragmentSubComponent createTimeUpFragmentSubComponent();
    }

    private final MobileOrderTimeUpViewModel getViewModel() {
        return (MobileOrderTimeUpViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleScreenEvents(MobileOrderTimeUpViewModel.MobileOrderTimeUpEvent event) {
        if (!(event instanceof MobileOrderTimeUpViewModel.MobileOrderTimeUpEvent.NavigateToRestaurantList)) {
            if (event instanceof MobileOrderTimeUpViewModel.MobileOrderTimeUpEvent.SetUI) {
                setUI((MobileOrderTimeUpViewModel.MobileOrderTimeUpEvent.SetUI) event);
            }
        } else {
            Listener listener = this.listener;
            if (listener == null) {
                Intrinsics.throwUninitializedPropertyAccessException("listener");
                listener = null;
            }
            listener.navigateToFacilitiesScreenAndCloseCurrent();
        }
    }

    private final void handleScreenStates() {
        MobileOrderAtwTimeUpFragmentBinding mobileOrderAtwTimeUpFragmentBinding = this.binding;
        if (mobileOrderAtwTimeUpFragmentBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mobileOrderAtwTimeUpFragmentBinding = null;
        }
        mobileOrderAtwTimeUpFragmentBinding.composeTimeUpWindow.setContent(v.c(1834289450, true, new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.timeup.presentation.c
            public final Object invoke(Object obj, Object obj2) {
                return MobileOrderTimeUpFragment.handleScreenStates$lambda$0(this.a, (m) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleScreenStates$lambda$0(final MobileOrderTimeUpFragment mobileOrderTimeUpFragment, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1834289450, i, -1, "com.disney.wdpro.opp.dine.mvvm.timeup.presentation.MobileOrderTimeUpFragment.handleScreenStates.<anonymous> (MobileOrderTimeUpFragment.kt:82)");
            }
            MobileOrderTimeUpScreenModel timeUpModel = ((MobileOrderTimeUpViewModel.MobileOrderTimeUpState) j4.a(mobileOrderTimeUpFragment.getViewModel().getTimeUpState(), (CoroutineContext) null, mVar, 0, 1).getValue()).getTimeUpModel();
            boolean zP = mVar.P(mobileOrderTimeUpFragment);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.timeup.presentation.a
                    public final Object invoke() {
                        return MobileOrderTimeUpFragment.handleScreenStates$lambda$0$0$0$0(this.a);
                    }
                };
                mVar.G(objN);
            }
            MobileOrderTimeUpScreenKt.MobileOrderTimeUpScreen(timeUpModel, (Function0) objN, mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleScreenStates$lambda$0$0$0$0(MobileOrderTimeUpFragment mobileOrderTimeUpFragment) {
        mobileOrderTimeUpFragment.getViewModel().handleStartNewOrderClick();
        return Unit.INSTANCE;
    }

    @JvmStatic
    @NotNull
    public static final FragmentNavigationEntry newInstance(@NotNull String str, @Nullable String str2) {
        return INSTANCE.newInstance(str, str2);
    }

    private final void setUI(MobileOrderTimeUpViewModel.MobileOrderTimeUpEvent.SetUI event) {
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.setHeaderTitle(event.getHeaderText());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MobileOrderTimeUpViewModel viewModel_delegate$lambda$0(MobileOrderTimeUpFragment mobileOrderTimeUpFragment) {
        return (MobileOrderTimeUpViewModel) v1.d(mobileOrderTimeUpFragment, mobileOrderTimeUpFragment.getViewModelFactory()).a(MobileOrderTimeUpViewModel.class);
    }

    @NotNull
    public final k<MobileOrderTimeUpViewModel> getViewModelFactory() {
        k<MobileOrderTimeUpViewModel> kVar = this.viewModelFactory;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        OppActionsActivity oppActions = getOppActions();
        if (oppActions != null) {
            oppActions.removeAllHeaderRightViews();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.opp.dine.mvvm.core.fragment.MobileOrderBaseFragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        s.F(context instanceof Listener, "Activity must implement " + Listener.class.getName(), new Object[0]);
        s.u(getArguments(), "You must use newInstance to create this fragment.", new Object[0]);
        this.listener = (Listener) context;
    }

    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Listener listener = this.listener;
        MobileOrderTimeUpFragmentSubComponent mobileOrderTimeUpFragmentSubComponent = null;
        if (listener == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listener");
            listener = null;
        }
        MobileOrderTimeUpFragmentSubComponent mobileOrderTimeUpFragmentSubComponentCreateTimeUpFragmentSubComponent = listener.createTimeUpFragmentSubComponent();
        this.component = mobileOrderTimeUpFragmentSubComponentCreateTimeUpFragmentSubComponent;
        if (mobileOrderTimeUpFragmentSubComponentCreateTimeUpFragmentSubComponent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("component");
        } else {
            mobileOrderTimeUpFragmentSubComponent = mobileOrderTimeUpFragmentSubComponentCreateTimeUpFragmentSubComponent;
        }
        mobileOrderTimeUpFragmentSubComponent.inject(this);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MobileOrderAtwTimeUpFragmentBinding mobileOrderAtwTimeUpFragmentBindingInflate = MobileOrderAtwTimeUpFragmentBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(mobileOrderAtwTimeUpFragmentBindingInflate, "inflate(...)");
        this.binding = mobileOrderAtwTimeUpFragmentBindingInflate;
        if (mobileOrderAtwTimeUpFragmentBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            mobileOrderAtwTimeUpFragmentBindingInflate = null;
        }
        return mobileOrderAtwTimeUpFragmentBindingInflate.getRoot();
    }

    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        handleScreenStates();
        m0<MobileOrderTimeUpViewModel.MobileOrderTimeUpEvent> timeUpEvents = getViewModel().getTimeUpEvents();
        ViewModelExtKt.a(this, timeUpEvents);
        timeUpEvents.observe(this, new MobileOrderTimeUpFragment$inlined$sam$i$androidx_lifecycle_Observer$0(new Function1<MobileOrderTimeUpViewModel.MobileOrderTimeUpEvent, Unit>() { // from class: com.disney.wdpro.opp.dine.mvvm.timeup.presentation.MobileOrderTimeUpFragment$onViewCreated$$inlined$reObserve$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m322invoke((MobileOrderTimeUpViewModel.MobileOrderTimeUpEvent) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m322invoke(MobileOrderTimeUpViewModel.MobileOrderTimeUpEvent mobileOrderTimeUpEvent) {
                this.$receiver$inlined.handleScreenEvents(mobileOrderTimeUpEvent);
            }
        }));
        getViewModel().trackTimesUpScreen(requireArguments().getString(EXTRA_ANALYTICS_FACILITY_NAME));
        getViewModel().init(requireArguments().getString(EXTRA_SCREEN_BODY_TEXT, null));
    }

    public final void setViewModelFactory(@NotNull k<MobileOrderTimeUpViewModel> kVar) {
        Intrinsics.checkNotNullParameter(kVar, "<set-?>");
        this.viewModelFactory = kVar;
    }
}
