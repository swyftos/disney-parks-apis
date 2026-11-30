package com.disney.wdpro.mmdp.partyselection;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import androidx.lifecycle.m0;
import androidx.lifecycle.s0;
import androidx.lifecycle.v1;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import be.b0;
import be.j;
import be.v;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.ma.support.banner.BannerFactory;
import com.disney.wdpro.ma.support.core.data.MAConsumeOnceEvent;
import com.disney.wdpro.ma.support.list_ui.adapter.model.MADiffUtilAdapterItem;
import com.disney.wdpro.mmdp.R;
import com.disney.wdpro.mmdp.allset.MmdpAllSetFragment;
import com.disney.wdpro.mmdp.changetheme.MmdpChangeThemeActivity;
import com.disney.wdpro.mmdp.common.MmdpBaseFragment;
import com.disney.wdpro.mmdp.common.adapter.GPaySaveCtaDA;
import com.disney.wdpro.mmdp.common.analytics.model.MmdpAnalyticsPass;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.common.ext.KotlinExtKt;
import com.disney.wdpro.mmdp.common.ext.NavigationExtensionsKt;
import com.disney.wdpro.mmdp.common.model.FlowType;
import com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener;
import com.disney.wdpro.mmdp.common.navigation.ScreenNavigationHelper;
import com.disney.wdpro.mmdp.common.viewmodel.HeaderActions;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelExtensionsKt;
import com.disney.wdpro.mmdp.common.viewmodel.ViewModelFactory;
import com.disney.wdpro.mmdp.data.model.guests.MmdpGuest;
import com.disney.wdpro.mmdp.databinding.MmdpFragmentPartySelectionBinding;
import com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider;
import com.disney.wdpro.mmdp.errors.banner.MmdpErrorBannerMessagesDataSource;
import com.disney.wdpro.mmdp.errors.banner.MmdpUiErrors;
import com.disney.wdpro.mmdp.nfc.model.MmdpNfcDisabledDialogConfig;
import com.disney.wdpro.mmdp.nfc.ui.MmdpNfcDisabledDialog;
import com.disney.wdpro.mmdp.partyselection.adapter.MmdpPartySelectionAdapter;
import com.disney.wdpro.mmdp.partyselection.di.MmdpPartySelectionFragmentModule;
import com.disney.wdpro.mmdp.partyselection.di.MmdpPartySelectionFragmentSubComponent;
import com.disney.wdpro.mmdp.partyselection.di.MmdpPartySelectionNfcDialogModule;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 b2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001bB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J&\u00104\u001a\u0004\u0018\u0001052\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010<\u001a\u00020=H\u0014J\u0012\u0010@\u001a\u0002032\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\b\u0010A\u001a\u000203H\u0002J\u0018\u0010B\u001a\u0002032\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010DH\u0002J\u0010\u0010F\u001a\u0002032\u0006\u0010G\u001a\u00020HH\u0002J\b\u0010I\u001a\u000203H\u0002J\u0012\u0010J\u001a\u0002032\b\u0010K\u001a\u0004\u0018\u00010LH\u0002J\u0016\u0010M\u001a\u0002032\f\u0010N\u001a\b\u0012\u0004\u0012\u00020O01H\u0002J\b\u0010P\u001a\u000203H\u0014J\b\u0010Q\u001a\u000203H\u0016J\"\u0010R\u001a\u0002032\u0006\u0010S\u001a\u00020=2\u0006\u0010T\u001a\u00020=2\b\u0010U\u001a\u0004\u0018\u00010VH\u0016J\u0018\u0010W\u001a\u0002032\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020[H\u0002J\b\u0010\\\u001a\u000203H\u0016J\u0010\u0010]\u001a\u00020H2\u0006\u0010^\u001a\u00020_H\u0016J\b\u0010`\u001a\u000203H\u0016J\b\u0010a\u001a\u000203H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R$\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R.\u0010\u0019\u001a\u0012\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u001c0\u001aj\u0002`\u001d8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010*\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010,R \u0010/\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020201\u0012\u0004\u0012\u00020300X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082.¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionFragment;", "Lcom/disney/wdpro/mmdp/common/MmdpBaseFragment;", "Lcom/disney/wdpro/mmdp/common/adapter/GPaySaveCtaDA$ActionListener;", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener;", "<init>", "()V", "headerActions", "Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;", "getHeaderActions$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;", "setHeaderActions$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/HeaderActions;)V", "screenNavigationHelper", "Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "getScreenNavigationHelper$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;", "setScreenNavigationHelper$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/navigation/ScreenNavigationHelper;)V", "mmdpPartySelectionViewModelFactory", "Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel;", "getMmdpPartySelectionViewModelFactory$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;", "setMmdpPartySelectionViewModelFactory$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/common/viewmodel/ViewModelFactory;)V", "bannerFactory", "Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpUiErrors;", "Lcom/disney/wdpro/mmdp/errors/banner/MmdpErrorBannerMessagesDataSource;", "Lcom/disney/wdpro/mmdp/common/typealisases/MmdpErrorBannerFactory;", "getBannerFactory$mmdp_lib_release", "()Lcom/disney/wdpro/ma/support/banner/BannerFactory;", "setBannerFactory$mmdp_lib_release", "(Lcom/disney/wdpro/ma/support/banner/BannerFactory;)V", "partySelectionAdapter", "Lcom/disney/wdpro/mmdp/partyselection/adapter/MmdpPartySelectionAdapter;", "getPartySelectionAdapter$mmdp_lib_release", "()Lcom/disney/wdpro/mmdp/partyselection/adapter/MmdpPartySelectionAdapter;", "setPartySelectionAdapter$mmdp_lib_release", "(Lcom/disney/wdpro/mmdp/partyselection/adapter/MmdpPartySelectionAdapter;)V", "binding", "Lcom/disney/wdpro/mmdp/databinding/MmdpFragmentPartySelectionBinding;", "partySelectionViewModel", "getPartySelectionViewModel", "()Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel;", "partySelectionViewModel$delegate", "Lkotlin/Lazy;", "allSetNavigation", "Lkotlin/Function1;", "", "Lcom/disney/wdpro/mmdp/common/analytics/model/MmdpAnalyticsPass;", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "layoutId", "", "flowType", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "onActivityCreated", "initViewModel", "handleNfcDisableEvent", "nfcDisabledEvent", "Lcom/disney/wdpro/ma/support/core/data/MAConsumeOnceEvent;", "Lcom/disney/wdpro/mmdp/nfc/model/MmdpNfcDisabledDialogConfig;", "initHeader", "shouldDisplayClose", "", "initGuestList", "onGuestStateChanged", "state", "Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionViewModel$PartySelectionStates;", "presentPassList", "models", "Lcom/disney/wdpro/ma/support/list_ui/adapter/model/MADiffUtilAdapterItem;", "initDependencyInjection", "onResume", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "popChangeDesign", "currentDesignId", "", "currentGuest", "Lcom/disney/wdpro/mmdp/data/model/guests/MmdpGuest;", "onClickSaveCta", "onNavigationEvent", "event", "Lcom/disney/wdpro/mmdp/common/navigation/MmdpNavigationEventListener$NavigationEvent;", "onDestroyView", "onDestroy", "Companion", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nMmdpPartySelectionFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MmdpPartySelectionFragment.kt\ncom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt\n+ 4 ViewModelExtensions.kt\ncom/disney/wdpro/mmdp/common/viewmodel/ViewModelExtensionsKt$getViewModel$1\n*L\n1#1,265:1\n1#2:266\n41#3,2:267\n29#3:269\n43#3:270\n41#3,2:271\n29#3:273\n43#3:274\n13#3,3:275\n16#3:279\n13#4:278\n*S KotlinDebug\n*F\n+ 1 MmdpPartySelectionFragment.kt\ncom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionFragment\n*L\n106#1:267,2\n106#1:269\n106#1:270\n108#1:271,2\n108#1:273\n108#1:274\n75#1:275,3\n75#1:279\n75#1:278\n*E\n"})
public final class MmdpPartySelectionFragment extends MmdpBaseFragment implements GPaySaveCtaDA.ActionListener, MmdpNavigationEventListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int LAUNCH_GOOGLE_PAY_REQUEST_CODE = 2000;

    @NotNull
    private static final String SHOULD_DISPLAY_BACK_AS_CLOSE_KEY = "SHOULD_DISPLAY_BACK_AS_CLOSE";

    @NotNull
    private static final String TAG = "TAG_PARTY_SELECTION_FRAGMENT";

    @Inject
    public BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory;

    @Nullable
    private MmdpFragmentPartySelectionBinding binding;
    private FlowType flowType;

    @Inject
    public HeaderActions headerActions;

    @Inject
    public ViewModelFactory<MmdpPartySelectionViewModel> mmdpPartySelectionViewModelFactory;

    @Inject
    public MmdpPartySelectionAdapter partySelectionAdapter;

    @Inject
    public ScreenNavigationHelper screenNavigationHelper;

    /* JADX INFO: renamed from: partySelectionViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy partySelectionViewModel = KotlinExtKt.lazySingleThread(new Function0() { // from class: com.disney.wdpro.mmdp.partyselection.c
        public final Object invoke() {
            return MmdpPartySelectionFragment.partySelectionViewModel_delegate$lambda$0(this.a);
        }
    });

    @NotNull
    private final Function1<List<MmdpAnalyticsPass>, Unit> allSetNavigation = new Function1() { // from class: com.disney.wdpro.mmdp.partyselection.d
        public final Object invoke(Object obj) {
            return MmdpPartySelectionFragment.allSetNavigation$lambda$0(this.a, (List) obj);
        }
    };

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/mmdp/partyselection/MmdpPartySelectionFragment$Companion;", "", "<init>", "()V", "LAUNCH_GOOGLE_PAY_REQUEST_CODE", "", "SHOULD_DISPLAY_BACK_AS_CLOSE_KEY", "", "TAG", "createNavigationEntry", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "presentAsPush", "", "flowType", "Lcom/disney/wdpro/mmdp/common/model/FlowType;", "mmdp-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ FragmentNavigationEntry createNavigationEntry$default(Companion companion, boolean z, FlowType flowType, int i, Object obj) {
            if ((i & 2) != 0) {
                flowType = FlowType.ENROLLMENT;
            }
            return companion.createNavigationEntry(z, flowType);
        }

        @NotNull
        public final FragmentNavigationEntry createNavigationEntry(boolean presentAsPush, @NotNull FlowType flowType) {
            Intrinsics.checkNotNullParameter(flowType, "flowType");
            MmdpPartySelectionFragment mmdpPartySelectionFragment = new MmdpPartySelectionFragment();
            Bundle bundle = new Bundle();
            bundle.putBoolean(MmdpPartySelectionFragment.SHOULD_DISPLAY_BACK_AS_CLOSE_KEY, presentAsPush);
            bundle.putInt(MmdpChangeThemeActivity.FLOW_TYPE_KEY, flowType.ordinal());
            mmdpPartySelectionFragment.setArguments(bundle);
            FragmentNavigationEntry.b bVarP = new FragmentNavigationEntry.b(mmdpPartySelectionFragment).p(MmdpPartySelectionFragment.TAG);
            if (presentAsPush) {
                bVarP.m();
            } else {
                bVarP.withAnimations(new com.disney.wdpro.support.anim.e());
            }
            FragmentNavigationEntry fragmentNavigationEntryK = bVarP.k();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryK, "build(...)");
            return fragmentNavigationEntryK;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit allSetNavigation$lambda$0(MmdpPartySelectionFragment mmdpPartySelectionFragment, List list) {
        Intrinsics.checkNotNullParameter(list, "it");
        com.disney.wdpro.aligator.c navigator = mmdpPartySelectionFragment.getScreenNavigationHelper$mmdp_lib_release().getNavigator();
        if (navigator != null) {
            navigator.o(MmdpAllSetFragment.INSTANCE.createNavigationEntry(list));
        }
        return Unit.INSTANCE;
    }

    private final MmdpPartySelectionViewModel getPartySelectionViewModel() {
        return (MmdpPartySelectionViewModel) this.partySelectionViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleNfcDisableEvent(MAConsumeOnceEvent<MmdpNfcDisabledDialogConfig> nfcDisabledEvent) {
        MmdpNfcDisabledDialogConfig mmdpNfcDisabledDialogConfig;
        if (nfcDisabledEvent == null || (mmdpNfcDisabledDialogConfig = (MmdpNfcDisabledDialogConfig) nfcDisabledEvent.getPayloadIfNotHandled()) == null) {
            return;
        }
        r rVarRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(rVarRequireActivity, "requireActivity(...)");
        new MmdpNfcDisabledDialog(rVarRequireActivity).showDialog(mmdpNfcDisabledDialogConfig);
    }

    private final void initGuestList() {
        RecyclerView recyclerView;
        MmdpFragmentPartySelectionBinding mmdpFragmentPartySelectionBinding = this.binding;
        if (mmdpFragmentPartySelectionBinding == null || (recyclerView = mmdpFragmentPartySelectionBinding.guestListRecycler) == null) {
            return;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView.setAdapter(getPartySelectionAdapter$mmdp_lib_release());
    }

    private final void initHeader(boolean shouldDisplayClose) {
        getHeaderActions$mmdp_lib_release().showTitle(true);
        if (shouldDisplayClose) {
            getHeaderActions$mmdp_lib_release().showCloseNavigationIcon(true);
        }
    }

    private final void initViewModel() {
        MmdpPartySelectionViewModel partySelectionViewModel = getPartySelectionViewModel();
        FlowType flowType = this.flowType;
        if (flowType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
            flowType = null;
        }
        partySelectionViewModel.initView(flowType);
        m0<MmdpPartySelectionViewModel.PartySelectionStates> partySelectionStateModel = getPartySelectionViewModel().getPartySelectionStateModel();
        ViewModelExtensionsKt.unObserve(this, partySelectionStateModel);
        partySelectionStateModel.observe(this, new s0() { // from class: com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionFragment$initViewModel$$inlined$reObserve$1
            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX WARN: Multi-variable type inference failed */
            public final void onChanged(T t) throws NoWhenBranchMatchedException {
                this.$receiver$inlined.onGuestStateChanged((MmdpPartySelectionViewModel.PartySelectionStates) t);
            }
        });
        m0<MAConsumeOnceEvent<MmdpNfcDisabledDialogConfig>> nfcDisabledEventLiveData = getPartySelectionViewModel().getNfcDisabledEventLiveData();
        if (nfcDisabledEventLiveData != null) {
            ViewModelExtensionsKt.unObserve(this, nfcDisabledEventLiveData);
            nfcDisabledEventLiveData.observe(this, new s0() { // from class: com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionFragment$initViewModel$lambda$0$$inlined$reObserve$1
                public final void onChanged(T t) {
                    this.$receiver$inlined.handleNfcDisableEvent((MAConsumeOnceEvent) t);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void onGuestStateChanged(MmdpPartySelectionViewModel.PartySelectionStates state) throws NoWhenBranchMatchedException {
        final MmdpFragmentPartySelectionBinding mmdpFragmentPartySelectionBinding = this.binding;
        if (mmdpFragmentPartySelectionBinding != null) {
            mmdpFragmentPartySelectionBinding.allScreenLoader.setVisibility(8);
            if (state != null) {
                if (state instanceof MmdpPartySelectionViewModel.PartySelectionStates.ScreenContentRetrieved) {
                    mmdpFragmentPartySelectionBinding.allScreenLoader.setVisibility(0);
                    MmdpPartySelectionViewModel.PartySelectionStates.ScreenContentRetrieved screenContentRetrieved = (MmdpPartySelectionViewModel.PartySelectionStates.ScreenContentRetrieved) state;
                    getHeaderActions$mmdp_lib_release().updateTitle(screenContentRetrieved.getHeaderTitle());
                    getHeaderActions$mmdp_lib_release().updateTitleContentDescription(screenContentRetrieved.getHeaderTitleAccessibility());
                    return;
                }
                if (state instanceof MmdpPartySelectionViewModel.PartySelectionStates.PresentPassList) {
                    presentPassList(((MmdpPartySelectionViewModel.PartySelectionStates.PresentPassList) state).getViewList());
                    return;
                }
                if (state instanceof MmdpPartySelectionViewModel.PartySelectionStates.SomePassesWithErrorsState) {
                    MmdpPartySelectionViewModel.PartySelectionStates.SomePassesWithErrorsState somePassesWithErrorsState = (MmdpPartySelectionViewModel.PartySelectionStates.SomePassesWithErrorsState) state;
                    presentPassList(somePassesWithErrorsState.getViewList());
                    getBannerFactory$mmdp_lib_release().showBannerForMessageType(somePassesWithErrorsState.getErrorType(), (Throwable) null, (Function1) null);
                    return;
                }
                if (state instanceof MmdpPartySelectionViewModel.PartySelectionStates.PresentEaster) {
                    mmdpFragmentPartySelectionBinding.easterLottie.setVisibility(0);
                    mmdpFragmentPartySelectionBinding.guestListRecycler.setVisibility(0);
                    MmdpPartySelectionViewModel.PartySelectionStates.PresentEaster presentEaster = (MmdpPartySelectionViewModel.PartySelectionStates.PresentEaster) state;
                    getPartySelectionAdapter$mmdp_lib_release().submitList(presentEaster.getGuestList());
                    mmdpFragmentPartySelectionBinding.easterLottie.i(new AnimatorListenerAdapter() { // from class: com.disney.wdpro.mmdp.partyselection.MmdpPartySelectionFragment$onGuestStateChanged$1$1$1
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            mmdpFragmentPartySelectionBinding.easterLottie.setVisibility(8);
                        }
                    });
                    v.J(getContext(), presentEaster.getEasterEggLottieUrl()).c(new b0() { // from class: com.disney.wdpro.mmdp.partyselection.a
                        public final void onResult(Object obj) {
                            MmdpPartySelectionFragment.onGuestStateChanged$lambda$0$0$0((Throwable) obj);
                        }
                    }).d(new b0() { // from class: com.disney.wdpro.mmdp.partyselection.b
                        public final void onResult(Object obj) {
                            MmdpPartySelectionFragment.onGuestStateChanged$lambda$0$0$1(mmdpFragmentPartySelectionBinding, (j) obj);
                        }
                    });
                    return;
                }
                if (state instanceof MmdpPartySelectionViewModel.PartySelectionStates.WaitForThemeChangeState) {
                    MmdpPartySelectionViewModel.PartySelectionStates.WaitForThemeChangeState waitForThemeChangeState = (MmdpPartySelectionViewModel.PartySelectionStates.WaitForThemeChangeState) state;
                    popChangeDesign(waitForThemeChangeState.getCurrentDesignId(), waitForThemeChangeState.getCurrentGuest());
                    return;
                }
                if (state instanceof MmdpPartySelectionViewModel.PartySelectionStates.ReadyForGoogleState) {
                    dismissFullScreenLoader();
                    return;
                }
                if (state instanceof MmdpPartySelectionViewModel.PartySelectionStates.LoadingState) {
                    showFullScreenLoader();
                } else {
                    if (!(state instanceof MmdpPartySelectionViewModel.PartySelectionStates.ErrorState)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    dismissFullScreenLoader();
                    MmdpPartySelectionViewModel.PartySelectionStates.ErrorState errorState = (MmdpPartySelectionViewModel.PartySelectionStates.ErrorState) state;
                    getBannerFactory$mmdp_lib_release().showBannerForMessageType(errorState.getErrorType(), errorState.getBannerActionListener());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGuestStateChanged$lambda$0$0$0(Throwable th) {
        String message;
        if (th == null || (message = th.getMessage()) == null) {
            message = "No exception message";
        }
        LogInstrumentation.d("Lottie", message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onGuestStateChanged$lambda$0$0$1(MmdpFragmentPartySelectionBinding mmdpFragmentPartySelectionBinding, j jVar) {
        LogInstrumentation.d("Lottie", jVar.q().toString());
        jVar.x(true);
        mmdpFragmentPartySelectionBinding.easterLottie.setComposition(jVar);
        mmdpFragmentPartySelectionBinding.easterLottie.u();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MmdpPartySelectionViewModel partySelectionViewModel_delegate$lambda$0(MmdpPartySelectionFragment mmdpPartySelectionFragment) {
        return (MmdpPartySelectionViewModel) v1.d(mmdpPartySelectionFragment, mmdpPartySelectionFragment.getMmdpPartySelectionViewModelFactory$mmdp_lib_release()).a(MmdpPartySelectionViewModel.class);
    }

    private final void popChangeDesign(String currentDesignId, MmdpGuest currentGuest) {
        com.disney.wdpro.aligator.c navigator;
        Context context = getContext();
        if (context == null || (navigator = getScreenNavigationHelper$mmdp_lib_release().getNavigator()) == null) {
            return;
        }
        NavigationExtensionsKt.navigateToChangeDesignFromFragment$default(navigator, context, this, currentDesignId, currentGuest, FlowType.ENROLLMENT, null, 32, null);
    }

    private final void presentPassList(List<? extends MADiffUtilAdapterItem> models) {
        RecyclerView recyclerView;
        MmdpFragmentPartySelectionBinding mmdpFragmentPartySelectionBinding = this.binding;
        if (mmdpFragmentPartySelectionBinding != null && (recyclerView = mmdpFragmentPartySelectionBinding.guestListRecycler) != null) {
            recyclerView.setVisibility(0);
        }
        getPartySelectionAdapter$mmdp_lib_release().submitList(models);
    }

    @NotNull
    public final BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> getBannerFactory$mmdp_lib_release() {
        BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory = this.bannerFactory;
        if (bannerFactory != null) {
            return bannerFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bannerFactory");
        return null;
    }

    @NotNull
    public final HeaderActions getHeaderActions$mmdp_lib_release() {
        HeaderActions headerActions = this.headerActions;
        if (headerActions != null) {
            return headerActions;
        }
        Intrinsics.throwUninitializedPropertyAccessException("headerActions");
        return null;
    }

    @NotNull
    public final ViewModelFactory<MmdpPartySelectionViewModel> getMmdpPartySelectionViewModelFactory$mmdp_lib_release() {
        ViewModelFactory<MmdpPartySelectionViewModel> viewModelFactory = this.mmdpPartySelectionViewModelFactory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mmdpPartySelectionViewModelFactory");
        return null;
    }

    @NotNull
    public final MmdpPartySelectionAdapter getPartySelectionAdapter$mmdp_lib_release() {
        MmdpPartySelectionAdapter mmdpPartySelectionAdapter = this.partySelectionAdapter;
        if (mmdpPartySelectionAdapter != null) {
            return mmdpPartySelectionAdapter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("partySelectionAdapter");
        return null;
    }

    @NotNull
    public final ScreenNavigationHelper getScreenNavigationHelper$mmdp_lib_release() {
        ScreenNavigationHelper screenNavigationHelper = this.screenNavigationHelper;
        if (screenNavigationHelper != null) {
            return screenNavigationHelper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("screenNavigationHelper");
        return null;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected void initDependencyInjection() {
        MmdpActivityComponentProvider activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.mmdp.di.header.MmdpActivityComponentProvider");
        MmdpPartySelectionFragmentSubComponent.Builder builderPartySelectionFragmentComponent = activity.getActivitySubComponent().partySelectionFragmentComponent();
        FlowType flowType = this.flowType;
        FlowType flowType2 = null;
        if (flowType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
            flowType = null;
        }
        MmdpPartySelectionFragmentSubComponent.Builder builderPartySelectionModule = builderPartySelectionFragmentComponent.partySelectionModule(new MmdpPartySelectionFragmentModule(this, flowType));
        FlowType flowType3 = this.flowType;
        if (flowType3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flowType");
        } else {
            flowType2 = flowType3;
        }
        builderPartySelectionModule.nfcDisabledDialogModule(new MmdpPartySelectionNfcDialogModule(flowType2)).build().inject(this);
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    protected int layoutId() {
        return R.layout.mmdp_fragment_party_selection;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        Bundle arguments = getArguments();
        if (arguments != null) {
            FlowType flowType = FlowType.values()[arguments.getInt(MmdpChangeThemeActivity.FLOW_TYPE_KEY)];
            if (flowType != null) {
                this.flowType = flowType;
                super.onActivityCreated(savedInstanceState);
                Bundle arguments2 = getArguments();
                initHeader(arguments2 != null ? arguments2.getBoolean(SHOULD_DISPLAY_BACK_AS_CLOSE_KEY) : false);
                initGuestList();
                initViewModel();
                return;
            }
        }
        throw new IllegalStateException("Flow type must be specified");
    }

    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        if (requestCode == 500 && resultCode == -1) {
            getPartySelectionViewModel().newThemeSelected(data != null ? data.getStringExtra(MmdpChangeThemeActivity.DESIGN_ID_SELECTED_KEY) : null);
        } else if (requestCode == LAUNCH_GOOGLE_PAY_REQUEST_CODE && resultCode == -1) {
            getPartySelectionViewModel().navigateToNextStepIfNeeded(this.allSetNavigation);
        }
    }

    @Override // com.disney.wdpro.mmdp.common.adapter.GPaySaveCtaDA.ActionListener
    public void onClickSaveCta() {
        getPartySelectionViewModel().onSaveCtaClicked();
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MmdpFragmentPartySelectionBinding mmdpFragmentPartySelectionBindingInflate = MmdpFragmentPartySelectionBinding.inflate(inflater, container, false);
        this.binding = mmdpFragmentPartySelectionBindingInflate;
        if (mmdpFragmentPartySelectionBindingInflate != null) {
            return mmdpFragmentPartySelectionBindingInflate.getRoot();
        }
        return null;
    }

    public void onDestroy() {
        LogInstrumentation.d("***", "App did pass through on destroy");
        super.onDestroy();
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // com.disney.wdpro.mmdp.common.navigation.MmdpNavigationEventListener
    public boolean onNavigationEvent(@NotNull MmdpNavigationEventListener.NavigationEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        getPartySelectionViewModel().onBackPressed(event);
        return false;
    }

    @Override // com.disney.wdpro.mmdp.common.MmdpBaseFragment
    public void onResume() {
        super.onResume();
        getPartySelectionViewModel().navigateToNextStepIfNeeded(this.allSetNavigation);
    }

    public final void setBannerFactory$mmdp_lib_release(@NotNull BannerFactory<MmdpUiErrors, MmdpErrorBannerMessagesDataSource> bannerFactory) {
        Intrinsics.checkNotNullParameter(bannerFactory, "<set-?>");
        this.bannerFactory = bannerFactory;
    }

    public final void setHeaderActions$mmdp_lib_release(@NotNull HeaderActions headerActions) {
        Intrinsics.checkNotNullParameter(headerActions, "<set-?>");
        this.headerActions = headerActions;
    }

    public final void setMmdpPartySelectionViewModelFactory$mmdp_lib_release(@NotNull ViewModelFactory<MmdpPartySelectionViewModel> viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.mmdpPartySelectionViewModelFactory = viewModelFactory;
    }

    public final void setPartySelectionAdapter$mmdp_lib_release(@NotNull MmdpPartySelectionAdapter mmdpPartySelectionAdapter) {
        Intrinsics.checkNotNullParameter(mmdpPartySelectionAdapter, "<set-?>");
        this.partySelectionAdapter = mmdpPartySelectionAdapter;
    }

    public final void setScreenNavigationHelper$mmdp_lib_release(@NotNull ScreenNavigationHelper screenNavigationHelper) {
        Intrinsics.checkNotNullParameter(screenNavigationHelper, "<set-?>");
        this.screenNavigationHelper = screenNavigationHelper;
    }
}
