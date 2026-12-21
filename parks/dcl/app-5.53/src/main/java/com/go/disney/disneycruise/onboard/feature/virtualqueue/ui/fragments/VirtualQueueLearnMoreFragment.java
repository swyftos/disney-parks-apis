package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$dimen;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.CommonCtaDA;
import com.go.disney.disneycruise.common.adapter.CommonDescriptionViewDA;
import com.go.disney.disneycruise.common.adapter.CommonLoaderViewDA;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.CommonPleaseNoteDA;
import com.go.disney.disneycruise.common.adapter.MoreInfoViewDA;
import com.go.disney.disneycruise.common.ext.KotlinExtensionsKt;
import com.go.disney.disneycruise.common.model.PartySelectStepperResult;
import com.go.disney.disneycruise.common.model.RoundedButtonActionModel;
import com.go.disney.disneycruise.common.view.PartySelectView;
import com.go.disney.disneycruise.halfstack.HalfStackDialogFragment;
import com.go.disney.disneycruise.halfstack.HalfStackDto;
import com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponent;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponentProvider;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.model.VirtualQueueErrorModel;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.adapters.VirtualQueueLearnMoreAdapter;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueLearnMoreViewModel;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueLearnMoreViewModelFactory;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.util.Utils;
import com.go.disney.disneycruise.onboard.model.PartySelectRequestBody;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import com.go.disney.disneycruise.util.AccessibilityUtils;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VirtualQueueLearnMoreFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 :2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0012\u0010$\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010%\u001a\u00020\u001bH\u0002J\b\u0010&\u001a\u00020\u001bH\u0002J\b\u0010'\u001a\u00020\u001bH\u0002J\b\u0010(\u001a\u00020\u001bH\u0002J\b\u0010)\u001a\u00020\u001bH\u0016J\u0010\u00102\u001a\u00020\u001b2\u0006\u00103\u001a\u00020.H\u0002J\u0010\u00104\u001a\u00020\u001b2\u0006\u00103\u001a\u00020.H\u0002J\b\u00105\u001a\u00020\u001bH\u0016J\b\u00106\u001a\u00020\u001bH\u0016J\u0012\u00107\u001a\u00020\u001b2\b\u00108\u001a\u0004\u0018\u000109H\u0016R\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010.0+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u0002000+X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u00101\u001a\b\u0012\u0004\u0012\u00020.0+X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueLearnMoreFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$CloseButtonListener;", "Lcom/go/disney/disneycruise/halfstack/adapter/delegates/HalfStackListener;", "<init>", "()V", "virtualQueueLearnMoreViewModelFactory", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueLearnMoreViewModelFactory;", "getVirtualQueueLearnMoreViewModelFactory", "()Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueLearnMoreViewModelFactory;", "setVirtualQueueLearnMoreViewModelFactory", "(Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueLearnMoreViewModelFactory;)V", "learnMoreAdapter", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/adapters/VirtualQueueLearnMoreAdapter;", "viewModel", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueLearnMoreViewModel;", "getViewModel", "()Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueLearnMoreViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "halfStackDialogFragment", "Lcom/go/disney/disneycruise/halfstack/HalfStackDialogFragment;", "partySelectStepperResult", "Lcom/go/disney/disneycruise/common/model/PartySelectStepperResult;", "alertDialog", "Landroidx/appcompat/app/AlertDialog;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onActivityCreated", "initRecyclerViewItemListener", "initLearnMoreAdapter", "setStatusBarColor", "initRecyclerView", "onCloseButtonClicked", "virtualQueueErrorModelObserver", "Landroidx/lifecycle/Observer;", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/model/VirtualQueueErrorModel;", "virtualQueueJoinSuccessObserver", "Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "partySelectTriggerObserver", "", "leaveQueueListenerObserver", "showPartySelectView", "virtualQueue", "showLeavingQueueAlert", "onDismissHalfStack", "onSaveInstanceStateHalfStack", "onItemClicked", "item", "", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nVirtualQueueLearnMoreFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueLearnMoreFragment.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueLearnMoreFragment\n+ 2 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt\n+ 3 ViewModelExtensions.kt\ncom/go/disney/disneycruise/common/ext/ViewModelExtensionsKt$getViewModel$1\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,262:1\n11#2,3:263\n14#2:267\n11#3:266\n1#4:268\n*S KotlinDebug\n*F\n+ 1 VirtualQueueLearnMoreFragment.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueLearnMoreFragment\n*L\n62#1:263,3\n62#1:267\n62#1:266\n*E\n"})
public final class VirtualQueueLearnMoreFragment extends DclFragment implements CommonLottieViewDA.CloseButtonListener, HalfStackListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final int PARTY_SELECT_DONE_BUTTON_POSITION = 1;
    private static final String PARTY_SELECT_HALF_STACK_TAG = "PARTY_SELECT_HALF_STACK_TAG";
    private static final String QUEUE_NAME = "queue_name";
    private AlertDialog alertDialog;
    private HalfStackDialogFragment halfStackDialogFragment;
    private VirtualQueueLearnMoreAdapter learnMoreAdapter;

    @Inject
    public VirtualQueueLearnMoreViewModelFactory virtualQueueLearnMoreViewModelFactory;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment$$ExternalSyntheticLambda2
        public final Object invoke() {
            return VirtualQueueLearnMoreFragment.viewModel_delegate$lambda$0(this.f$0);
        }
    });
    private PartySelectStepperResult partySelectStepperResult = new PartySelectStepperResult(1, null, 2, null);
    private final Observer<VirtualQueueErrorModel> virtualQueueErrorModelObserver = new Observer() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment$$ExternalSyntheticLambda3
        public final void onChanged(Object obj) {
            VirtualQueueLearnMoreFragment.virtualQueueErrorModelObserver$lambda$5(this.f$0, (VirtualQueueErrorModel) obj);
        }
    };
    private final Observer<VirtualQueue> virtualQueueJoinSuccessObserver = new Observer() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment$$ExternalSyntheticLambda4
        public final void onChanged(Object obj) {
            VirtualQueueLearnMoreFragment.virtualQueueJoinSuccessObserver$lambda$7(this.f$0, (VirtualQueue) obj);
        }
    };
    private final Observer<Boolean> partySelectTriggerObserver = new Observer() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment$$ExternalSyntheticLambda5
        public final void onChanged(Object obj) {
            VirtualQueueLearnMoreFragment.partySelectTriggerObserver$lambda$9(this.f$0, ((Boolean) obj).booleanValue());
        }
    };
    private final Observer<VirtualQueue> leaveQueueListenerObserver = new Observer() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment$$ExternalSyntheticLambda6
        public final void onChanged(Object obj) {
            VirtualQueueLearnMoreFragment.leaveQueueListenerObserver$lambda$11(this.f$0, (VirtualQueue) obj);
        }
    };

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onSaveInstanceStateHalfStack() {
    }

    /* JADX INFO: compiled from: VirtualQueueLearnMoreFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueLearnMoreFragment$Companion;", "", "<init>", "()V", VirtualQueueLearnMoreFragment.PARTY_SELECT_HALF_STACK_TAG, "", "PARTY_SELECT_DONE_BUTTON_POSITION", "", "QUEUE_NAME", "newInstance", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueLearnMoreFragment;", "queueName", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final VirtualQueueLearnMoreFragment newInstance(String queueName) {
            VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment = new VirtualQueueLearnMoreFragment();
            Bundle bundle = new Bundle();
            bundle.putString(VirtualQueueLearnMoreFragment.QUEUE_NAME, queueName);
            virtualQueueLearnMoreFragment.setArguments(bundle);
            return virtualQueueLearnMoreFragment;
        }
    }

    public final VirtualQueueLearnMoreViewModelFactory getVirtualQueueLearnMoreViewModelFactory() {
        VirtualQueueLearnMoreViewModelFactory virtualQueueLearnMoreViewModelFactory = this.virtualQueueLearnMoreViewModelFactory;
        if (virtualQueueLearnMoreViewModelFactory != null) {
            return virtualQueueLearnMoreViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("virtualQueueLearnMoreViewModelFactory");
        return null;
    }

    public final void setVirtualQueueLearnMoreViewModelFactory(VirtualQueueLearnMoreViewModelFactory virtualQueueLearnMoreViewModelFactory) {
        Intrinsics.checkNotNullParameter(virtualQueueLearnMoreViewModelFactory, "<set-?>");
        this.virtualQueueLearnMoreViewModelFactory = virtualQueueLearnMoreViewModelFactory;
    }

    private final VirtualQueueLearnMoreViewModel getViewModel() {
        return (VirtualQueueLearnMoreViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final VirtualQueueLearnMoreViewModel viewModel_delegate$lambda$0(VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment) {
        return (VirtualQueueLearnMoreViewModel) ViewModelProviders.of(virtualQueueLearnMoreFragment, virtualQueueLearnMoreFragment.getVirtualQueueLearnMoreViewModelFactory()).get(VirtualQueueLearnMoreViewModel.class);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        DclOnBoardVirtualQueueComponent dclOnBoardVirtualQueueComponent;
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        Application application = activity != null ? activity.getApplication() : null;
        DclOnBoardVirtualQueueComponentProvider dclOnBoardVirtualQueueComponentProvider = application instanceof DclOnBoardVirtualQueueComponentProvider ? (DclOnBoardVirtualQueueComponentProvider) application : null;
        if (dclOnBoardVirtualQueueComponentProvider != null && (dclOnBoardVirtualQueueComponent = dclOnBoardVirtualQueueComponentProvider.getDclOnBoardVirtualQueueComponent()) != null) {
            dclOnBoardVirtualQueueComponent.inject(this);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            getViewModel().setQueueName(arguments.getString(QUEUE_NAME));
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.virtual_queue_learn_more_fragment, container, false);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setStatusBarColor();
        initLearnMoreAdapter();
        initRecyclerView();
        initRecyclerViewItemListener();
        getViewModel().getServiceErrorListener().observe(getViewLifecycleOwner(), this.virtualQueueErrorModelObserver);
        getViewModel().getOnQueueJoinedListener().observe(getViewLifecycleOwner(), this.virtualQueueJoinSuccessObserver);
        getViewModel().getTriggerPartySelect().observe(getViewLifecycleOwner(), this.partySelectTriggerObserver);
        getViewModel().getLeaveQueueListener().observe(getViewLifecycleOwner(), this.leaveQueueListenerObserver);
        getViewModel().trackState();
    }

    private final void initRecyclerViewItemListener() {
        getViewModel().getLearnMoreRMs().observe(getViewLifecycleOwner(), new Observer() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment$$ExternalSyntheticLambda1
            public final void onChanged(Object obj) {
                VirtualQueueLearnMoreFragment.initRecyclerViewItemListener$lambda$3(this.f$0, (List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initRecyclerViewItemListener$lambda$3(VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment, List list) {
        if (list != null) {
            VirtualQueueLearnMoreAdapter virtualQueueLearnMoreAdapter = virtualQueueLearnMoreFragment.learnMoreAdapter;
            if (virtualQueueLearnMoreAdapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("learnMoreAdapter");
                virtualQueueLearnMoreAdapter = null;
            }
            virtualQueueLearnMoreAdapter.setItemsAndNotify(list);
        }
    }

    private final void initLearnMoreAdapter() {
        HashMap map = new HashMap();
        map.put(106, new CommonLottieViewDA(this));
        map.put(118, new BlankSpaceDelegate());
        map.put(126, new MoreInfoViewDA());
        map.put(121, new CommonPleaseNoteDA());
        map.put(109, new CommonDescriptionViewDA());
        map.put(120, new CommonCtaDA());
        map.put(110, new CommonLoaderViewDA());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.learnMoreAdapter = new VirtualQueueLearnMoreAdapter(map, contextRequireContext);
    }

    private final void setStatusBarColor() {
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        if (window != null) {
            window.setStatusBarColor(ContextCompat.getColor(requireContext(), R$color.accent));
        }
    }

    private final void initRecyclerView() {
        RecyclerView recyclerViewFindViewById;
        View view = getView();
        if (view == null || (recyclerViewFindViewById = view.findViewById(R.id.learnMoreRecycleView)) == null) {
            return;
        }
        RecyclerView.Adapter adapter = this.learnMoreAdapter;
        if (adapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("learnMoreAdapter");
            adapter = null;
        }
        recyclerViewFindViewById.setAdapter(adapter);
        recyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(recyclerViewFindViewById.getContext()));
    }

    @Override // com.go.disney.disneycruise.common.adapter.CommonLottieViewDA.CloseButtonListener
    public void onCloseButtonClicked() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void virtualQueueErrorModelObserver$lambda$5(VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment, VirtualQueueErrorModel virtualQueueErrorModel) {
        if (virtualQueueErrorModel != null && !virtualQueueErrorModel.getWithRetry() && virtualQueueErrorModel.getMessageId() != 0) {
            virtualQueueLearnMoreFragment.showServiceErrorBanner(virtualQueueErrorModel.getMessageId());
        }
        virtualQueueLearnMoreFragment.getViewModel().resetErrorListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void virtualQueueJoinSuccessObserver$lambda$7(VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment, VirtualQueue virtualQueue) {
        if (virtualQueue != null) {
            virtualQueueLearnMoreFragment.getViewModel().trackDebarkationQueueJoined(virtualQueue);
        }
        virtualQueueLearnMoreFragment.getViewModel().resetOnQueueJoinedListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void partySelectTriggerObserver$lambda$9(VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment, boolean z) {
        if (z) {
            VirtualQueue virtualQueue = (VirtualQueue) virtualQueueLearnMoreFragment.getViewModel().getVirtualQueueLiveData().getValue();
            if (virtualQueue != null) {
                virtualQueueLearnMoreFragment.showPartySelectView(virtualQueue);
                return;
            }
            return;
        }
        HalfStackDialogFragment halfStackDialogFragment = virtualQueueLearnMoreFragment.halfStackDialogFragment;
        if (halfStackDialogFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("halfStackDialogFragment");
            halfStackDialogFragment = null;
        }
        halfStackDialogFragment.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void leaveQueueListenerObserver$lambda$11(VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment, VirtualQueue virtualQueue) {
        Intrinsics.checkNotNullParameter(virtualQueue, "it");
        if (virtualQueue.getLeaveQueueAlertMessage() != null) {
            virtualQueueLearnMoreFragment.showLeavingQueueAlert(virtualQueue);
        } else {
            virtualQueueLearnMoreFragment.getViewModel().leaveQueue(virtualQueue.getQueueName());
        }
    }

    private final void showPartySelectView(VirtualQueue virtualQueue) {
        DialogFragment dialogFragmentNewInstance = HalfStackDialogFragment.INSTANCE.newInstance(new HalfStackDto(getViewModel().getPartySelectorHeaderRMs(), getViewModel().getPartySelectContentsRMs(virtualQueue), getViewModel().getPartySelectFooterRMs(virtualQueue)), R$style.DefaultHalfStackDialogTheme, true, false, Integer.valueOf(R$dimen.padding0));
        this.halfStackDialogFragment = dialogFragmentNewInstance;
        if (dialogFragmentNewInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("halfStackDialogFragment");
            dialogFragmentNewInstance = null;
        }
        dialogFragmentNewInstance.show(getChildFragmentManager(), PARTY_SELECT_HALF_STACK_TAG);
    }

    private final void showLeavingQueueAlert(final VirtualQueue virtualQueue) {
        this.alertDialog = KotlinExtensionsKt.showAlertMessage(this, Utils.INSTANCE.getAlertMessageModel(virtualQueue.getLeaveQueueAlertMessage()), new Function1() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueLearnMoreFragment$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return VirtualQueueLearnMoreFragment.showLeavingQueueAlert$lambda$13$lambda$12(this.f$0, virtualQueue, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showLeavingQueueAlert$lambda$13$lambda$12(VirtualQueueLearnMoreFragment virtualQueueLearnMoreFragment, VirtualQueue virtualQueue, int i) {
        if (i == -2) {
            AlertDialog alertDialog = virtualQueueLearnMoreFragment.alertDialog;
            if (alertDialog != null) {
                alertDialog.dismiss();
            }
        } else if (i == -1) {
            virtualQueueLearnMoreFragment.getViewModel().leaveQueue(virtualQueue.getQueueName());
        }
        return Unit.INSTANCE;
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onDismissHalfStack() {
        this.partySelectStepperResult = new PartySelectStepperResult(1, null, 2, null);
    }

    @Override // com.go.disney.disneycruise.halfstack.adapter.delegates.HalfStackListener
    public void onItemClicked(Object item) {
        if (item != null) {
            if (item instanceof RoundedButtonActionModel) {
                RoundedButtonActionModel roundedButtonActionModel = (RoundedButtonActionModel) item;
                if (roundedButtonActionModel.getActionData() instanceof VirtualQueue) {
                    Object actionData = roundedButtonActionModel.getActionData();
                    Intrinsics.checkNotNull(actionData, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.model.VirtualQueue");
                    VirtualQueue virtualQueue = (VirtualQueue) actionData;
                    if (roundedButtonActionModel.getActionButtonPosition() == 1) {
                        getViewModel().trackActionGuestSelection(virtualQueue.getQueueName());
                        getViewModel().joinQueue(virtualQueue.getQueueName(), new PartySelectRequestBody(this.partySelectStepperResult.getStepperValue()));
                    } else {
                        getViewModel().trackActionCancelPartySelector();
                    }
                }
                HalfStackDialogFragment halfStackDialogFragment = this.halfStackDialogFragment;
                if (halfStackDialogFragment == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("halfStackDialogFragment");
                    halfStackDialogFragment = null;
                }
                halfStackDialogFragment.dismiss();
                return;
            }
            if (item instanceof PartySelectStepperResult) {
                PartySelectStepperResult partySelectStepperResult = (PartySelectStepperResult) item;
                if (partySelectStepperResult.getStepperValue() != this.partySelectStepperResult.getStepperValue()) {
                    this.partySelectStepperResult = partySelectStepperResult;
                    PartySelectView view = partySelectStepperResult.getView();
                    if (view != null) {
                        view.setStepDownContentDescription(getResources().getString(R$string.accessibility_party_select_step_down, Integer.valueOf(this.partySelectStepperResult.getStepperValue())));
                        view.setStepUpContentDescription(getResources().getString(R$string.accessibility_party_select_step_up, Integer.valueOf(this.partySelectStepperResult.getStepperValue())));
                    }
                    Context context = getContext();
                    if (context != null) {
                        AccessibilityUtils accessibilityUtils = AccessibilityUtils.INSTANCE;
                        String string = getResources().getString(R$string.accessibility_party_select_selected_guests, Integer.valueOf(this.partySelectStepperResult.getStepperValue()));
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        accessibilityUtils.sendAnnouncementEvent(context, string);
                    }
                }
            }
        }
    }
}
