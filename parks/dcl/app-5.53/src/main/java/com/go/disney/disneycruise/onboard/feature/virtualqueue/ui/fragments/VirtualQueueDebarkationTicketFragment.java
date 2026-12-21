package com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.disney.wdpro.commons.adapter.DelegateAdapter;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.R$drawable;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.R$style;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.adapter.BlankSpaceDelegate;
import com.go.disney.disneycruise.common.adapter.CardTitleSubtitleViewDA;
import com.go.disney.disneycruise.common.adapter.CardTitleSubtitleViewRM;
import com.go.disney.disneycruise.common.adapter.CommonDescriptionViewDA;
import com.go.disney.disneycruise.common.adapter.CommonGroupedViewWithBackgroundDA;
import com.go.disney.disneycruise.common.adapter.CommonGroupedViewWithBackgroundRM;
import com.go.disney.disneycruise.common.adapter.CommonImageViewDA;
import com.go.disney.disneycruise.common.adapter.CommonImageViewRM;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewDA;
import com.go.disney.disneycruise.common.adapter.CommonLottieViewRM;
import com.go.disney.disneycruise.common.adapter.CommonPleaseNoteDA;
import com.go.disney.disneycruise.common.adapter.CommonPleaseNoteRM;
import com.go.disney.disneycruise.common.adapter.ListItemCtaDA;
import com.go.disney.disneycruise.common.adapter.ListItemWithOrdinalViewRM;
import com.go.disney.disneycruise.common.model.CardTitleSubtitleWithTextAppearance;
import com.go.disney.disneycruise.common.model.CommonPleaseNote;
import com.go.disney.disneycruise.common.model.ListItemOrdinalDescriptionWithTheme;
import com.go.disney.disneycruise.more.adapter.DclBaseAdapter;
import com.go.disney.disneycruise.onboard.feature.R;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponentProvider;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.adapters.VirtualQueueDebarkationTicketAdapter;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueDebarkationTicketViewModel;
import com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.viewmodel.VirtualQueueDebarkationTicketViewModelFactory;
import com.go.disney.disneycruise.onboard.model.Description;
import com.go.disney.disneycruise.onboard.model.FooterSection;
import com.go.disney.disneycruise.onboard.model.Hero;
import com.go.disney.disneycruise.onboard.model.QueueTicket;
import com.go.disney.disneycruise.onboard.model.VirtualQueue;
import com.go.disney.disneycruise.util.QRCodeGeneratorUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: VirtualQueueDebarkationTicketFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 42\u00020\u00012\u00020\u0002:\u00014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J&\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u001a\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010\u001d\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u001e\u001a\u00020\u0012H\u0016J\b\u0010\u001f\u001a\u00020\u0012H\u0016J\b\u0010 \u001a\u00020\u0012H\u0002J\b\u0010!\u001a\u00020\u0012H\u0002J\b\u0010\"\u001a\u00020\u0012H\u0002J\b\u0010#\u001a\u00020\u0012H\u0002J\u0010\u0010$\u001a\u00020\u00122\u0006\u0010%\u001a\u00020&H\u0002J\b\u0010'\u001a\u00020\u0012H\u0002J\u001c\u0010(\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030+0)H\u0002J\u001c\u0010,\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030+0)H\u0002J\u001c\u0010-\u001a\u0016\u0012\u0004\u0012\u00020*\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030+0)H\u0002J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010%\u001a\u00020&H\u0002J\u0016\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010%\u001a\u00020&H\u0002J\u0016\u00102\u001a\b\u0012\u0004\u0012\u0002000/2\u0006\u0010%\u001a\u00020&H\u0002J\b\u00103\u001a\u00020\u0012H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueDebarkationTicketFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "Lcom/go/disney/disneycruise/common/adapter/CommonLottieViewDA$CloseButtonListener;", "<init>", "()V", "factory", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueDebarkationTicketViewModelFactory;", "getFactory", "()Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueDebarkationTicketViewModelFactory;", "setFactory", "(Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueDebarkationTicketViewModelFactory;)V", "viewModel", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/viewmodel/VirtualQueueDebarkationTicketViewModel;", "debarkationTicketAdapter", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/adapters/VirtualQueueDebarkationTicketAdapter;", "debarkationTicketRecycleView", "Landroidx/recyclerview/widget/RecyclerView;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onActivityCreated", "onResume", "onPause", "initArgument", "initVirtualQueueLiveData", "setStatusBarColor", "initRecyclerView", "showTicket", "virtualQueue", "Lcom/go/disney/disneycruise/onboard/model/VirtualQueue;", "initDebarkationTicketAdapter", "initTitleAndTimeViews", "", "", "Lcom/disney/wdpro/commons/adapter/DelegateAdapter;", "initQrCodeView", "initDetailsViews", "initTitleAndTimeItems", "", "Lcom/disney/wdpro/commons/adapter/RecyclerViewType;", "initQrCodeItem", "initDetailsItems", "onCloseButtonClicked", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nVirtualQueueDebarkationTicketFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VirtualQueueDebarkationTicketFragment.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueDebarkationTicketFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,292:1\n1557#2:293\n1628#2,3:294\n*S KotlinDebug\n*F\n+ 1 VirtualQueueDebarkationTicketFragment.kt\ncom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueDebarkationTicketFragment\n*L\n266#1:293\n266#1:294,3\n*E\n"})
public final class VirtualQueueDebarkationTicketFragment extends DclFragment implements CommonLottieViewDA.CloseButtonListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int NO_BACKGROUND = 0;
    private static final int QR_CODE_SIZE = 800;
    private static final String QUEUE_NAME = "queue_name";
    private VirtualQueueDebarkationTicketAdapter debarkationTicketAdapter;
    private RecyclerView debarkationTicketRecycleView;

    @Inject
    public VirtualQueueDebarkationTicketViewModelFactory factory;
    private VirtualQueueDebarkationTicketViewModel viewModel;

    @JvmStatic
    public static final VirtualQueueDebarkationTicketFragment newInstance(String str) {
        return INSTANCE.newInstance(str);
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX INFO: compiled from: VirtualQueueDebarkationTicketFragment.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueDebarkationTicketFragment$Companion;", "", "<init>", "()V", "NO_BACKGROUND", "", "QR_CODE_SIZE", "QUEUE_NAME", "", "newInstance", "Lcom/go/disney/disneycruise/onboard/feature/virtualqueue/ui/fragments/VirtualQueueDebarkationTicketFragment;", "queueName", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final VirtualQueueDebarkationTicketFragment newInstance(String queueName) {
            VirtualQueueDebarkationTicketFragment virtualQueueDebarkationTicketFragment = new VirtualQueueDebarkationTicketFragment();
            Bundle bundle = new Bundle();
            bundle.putString(VirtualQueueDebarkationTicketFragment.QUEUE_NAME, queueName);
            virtualQueueDebarkationTicketFragment.setArguments(bundle);
            return virtualQueueDebarkationTicketFragment;
        }
    }

    public final VirtualQueueDebarkationTicketViewModelFactory getFactory() {
        VirtualQueueDebarkationTicketViewModelFactory virtualQueueDebarkationTicketViewModelFactory = this.factory;
        if (virtualQueueDebarkationTicketViewModelFactory != null) {
            return virtualQueueDebarkationTicketViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("factory");
        return null;
    }

    public final void setFactory(VirtualQueueDebarkationTicketViewModelFactory virtualQueueDebarkationTicketViewModelFactory) {
        Intrinsics.checkNotNullParameter(virtualQueueDebarkationTicketViewModelFactory, "<set-?>");
        this.factory = virtualQueueDebarkationTicketViewModelFactory;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ComponentCallbacks2 application = activity.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.feature.virtualqueue.di.DclOnBoardVirtualQueueComponentProvider");
            ((DclOnBoardVirtualQueueComponentProvider) application).getDclOnBoardVirtualQueueComponent().inject(this);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.viewModel = (VirtualQueueDebarkationTicketViewModel) ViewModelProviders.of(this, getFactory()).get(VirtualQueueDebarkationTicketViewModel.class);
        return inflater.inflate(R.layout.virtual_queue_debarkation_ticket_fragment, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.debarkationTicketRecycleView = view.findViewById(R.id.debarkationTicketRecycleView);
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        setStatusBarColor();
        initDebarkationTicketAdapter();
        initRecyclerView();
        initArgument();
        initVirtualQueueLiveData();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        super.onResume();
        VirtualQueueDebarkationTicketAdapter virtualQueueDebarkationTicketAdapter = this.debarkationTicketAdapter;
        if (virtualQueueDebarkationTicketAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debarkationTicketAdapter");
            virtualQueueDebarkationTicketAdapter = null;
        }
        virtualQueueDebarkationTicketAdapter.resumeAnimation();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onPause() {
        super.onPause();
        VirtualQueueDebarkationTicketAdapter virtualQueueDebarkationTicketAdapter = this.debarkationTicketAdapter;
        if (virtualQueueDebarkationTicketAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debarkationTicketAdapter");
            virtualQueueDebarkationTicketAdapter = null;
        }
        virtualQueueDebarkationTicketAdapter.pauseAnimation();
    }

    private final void initArgument() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            VirtualQueueDebarkationTicketViewModel virtualQueueDebarkationTicketViewModel = this.viewModel;
            if (virtualQueueDebarkationTicketViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                virtualQueueDebarkationTicketViewModel = null;
            }
            virtualQueueDebarkationTicketViewModel.setQueueName(arguments.getString(QUEUE_NAME));
        }
    }

    private final void initVirtualQueueLiveData() {
        Observer<VirtualQueue> observer = new Observer<VirtualQueue>() { // from class: com.go.disney.disneycruise.onboard.feature.virtualqueue.ui.fragments.VirtualQueueDebarkationTicketFragment$initVirtualQueueLiveData$observer$1
            public void onChanged(VirtualQueue virtualQueue) {
                Intrinsics.checkNotNullParameter(virtualQueue, "virtualQueue");
                this.this$0.showTicket(virtualQueue);
                VirtualQueueDebarkationTicketViewModel virtualQueueDebarkationTicketViewModel = this.this$0.viewModel;
                VirtualQueueDebarkationTicketViewModel virtualQueueDebarkationTicketViewModel2 = null;
                if (virtualQueueDebarkationTicketViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    virtualQueueDebarkationTicketViewModel = null;
                }
                virtualQueueDebarkationTicketViewModel.trackState(virtualQueue);
                VirtualQueueDebarkationTicketViewModel virtualQueueDebarkationTicketViewModel3 = this.this$0.viewModel;
                if (virtualQueueDebarkationTicketViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    virtualQueueDebarkationTicketViewModel2 = virtualQueueDebarkationTicketViewModel3;
                }
                LiveData<VirtualQueue> virtualQueueData = virtualQueueDebarkationTicketViewModel2.getVirtualQueueData();
                if (virtualQueueData != null) {
                    virtualQueueData.removeObserver(this);
                }
            }
        };
        VirtualQueueDebarkationTicketViewModel virtualQueueDebarkationTicketViewModel = this.viewModel;
        if (virtualQueueDebarkationTicketViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            virtualQueueDebarkationTicketViewModel = null;
        }
        LiveData<VirtualQueue> virtualQueueData = virtualQueueDebarkationTicketViewModel.getVirtualQueueData();
        if (virtualQueueData != null) {
            virtualQueueData.observe(getViewLifecycleOwner(), observer);
        }
    }

    private final void setStatusBarColor() {
        FragmentActivity activity = getActivity();
        Window window = activity != null ? activity.getWindow() : null;
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
        }
        if (window != null) {
            window.setStatusBarColor(ContextCompat.getColor(requireContext(), R.color.virtual_queue_debarkation_ticket_background_color));
        }
    }

    private final void initRecyclerView() {
        RecyclerView recyclerView = this.debarkationTicketRecycleView;
        if (recyclerView != null) {
            RecyclerView.Adapter adapter = this.debarkationTicketAdapter;
            if (adapter == null) {
                Intrinsics.throwUninitializedPropertyAccessException("debarkationTicketAdapter");
                adapter = null;
            }
            recyclerView.setAdapter(adapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showTicket(VirtualQueue virtualQueue) {
        Hero hero;
        Hero hero2;
        VirtualQueueDebarkationTicketAdapter virtualQueueDebarkationTicketAdapter = this.debarkationTicketAdapter;
        if (virtualQueueDebarkationTicketAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debarkationTicketAdapter");
            virtualQueueDebarkationTicketAdapter = null;
        }
        QueueTicket queueTicket = virtualQueue.getQueueTicket();
        String accessibilityDescription = (queueTicket == null || (hero2 = queueTicket.getHero()) == null) ? null : hero2.getAccessibilityDescription();
        QueueTicket queueTicket2 = virtualQueue.getQueueTicket();
        DclBaseAdapter.addItem$default(virtualQueueDebarkationTicketAdapter, new CommonLottieViewRM(null, accessibilityDescription, true, (queueTicket2 == null || (hero = queueTicket2.getHero()) == null) ? null : hero.getMediaPath(), R$drawable.place_holder_green_4_3, null, 33, null), null, 2, null);
        VirtualQueueDebarkationTicketAdapter virtualQueueDebarkationTicketAdapter2 = this.debarkationTicketAdapter;
        if (virtualQueueDebarkationTicketAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debarkationTicketAdapter");
            virtualQueueDebarkationTicketAdapter2 = null;
        }
        DclBaseAdapter.addItem$default(virtualQueueDebarkationTicketAdapter2, new CommonGroupedViewWithBackgroundRM(Integer.valueOf(R$drawable.ticket_top_view_background), initTitleAndTimeItems(virtualQueue), 122, null, null, 24, null), null, 2, null);
        VirtualQueueDebarkationTicketAdapter virtualQueueDebarkationTicketAdapter3 = this.debarkationTicketAdapter;
        if (virtualQueueDebarkationTicketAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debarkationTicketAdapter");
            virtualQueueDebarkationTicketAdapter3 = null;
        }
        DclBaseAdapter.addItem$default(virtualQueueDebarkationTicketAdapter3, new CommonGroupedViewWithBackgroundRM(Integer.valueOf(R$drawable.ticket_middle_view_background), initQrCodeItem(virtualQueue), 123, null, null, 24, null), null, 2, null);
        VirtualQueueDebarkationTicketAdapter virtualQueueDebarkationTicketAdapter4 = this.debarkationTicketAdapter;
        if (virtualQueueDebarkationTicketAdapter4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("debarkationTicketAdapter");
            virtualQueueDebarkationTicketAdapter4 = null;
        }
        DclBaseAdapter.addItem$default(virtualQueueDebarkationTicketAdapter4, new CommonGroupedViewWithBackgroundRM(Integer.valueOf(R$drawable.ticket_bottom_view_background), initDetailsItems(virtualQueue), 124, null, Integer.valueOf(R.dimen.virtual_queue_debarkation_ticket_bottom_margin)), null, 2, null);
    }

    private final void initDebarkationTicketAdapter() {
        HashMap map = new HashMap();
        map.put(106, new CommonLottieViewDA(this));
        map.put(122, new CommonGroupedViewWithBackgroundDA(initTitleAndTimeViews()));
        map.put(123, new CommonGroupedViewWithBackgroundDA(initQrCodeView()));
        map.put(124, new CommonGroupedViewWithBackgroundDA(initDetailsViews()));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.debarkationTicketAdapter = new VirtualQueueDebarkationTicketAdapter(map, contextRequireContext);
    }

    private final Map<Integer, DelegateAdapter<?, ?>> initTitleAndTimeViews() {
        HashMap map = new HashMap();
        map.put(118, new BlankSpaceDelegate());
        map.put(100, new ListItemCtaDA(null, null, 2, null));
        map.put(109, new CommonDescriptionViewDA());
        map.put(125, new CommonImageViewDA());
        map.put(117, new CardTitleSubtitleViewDA());
        return map;
    }

    private final Map<Integer, DelegateAdapter<?, ?>> initQrCodeView() {
        HashMap map = new HashMap();
        map.put(125, new CommonImageViewDA());
        return map;
    }

    private final Map<Integer, DelegateAdapter<?, ?>> initDetailsViews() {
        HashMap map = new HashMap();
        map.put(118, new BlankSpaceDelegate());
        map.put(117, new CardTitleSubtitleViewDA());
        map.put(121, new CommonPleaseNoteDA());
        return map;
    }

    private final List<RecyclerViewType> initTitleAndTimeItems(VirtualQueue virtualQueue) {
        String title;
        String subtitle;
        String subtitle2;
        String title2;
        QueueTicket queueTicket = virtualQueue.getQueueTicket();
        String str = "";
        String str2 = (queueTicket == null || (title2 = queueTicket.getTitle()) == null) ? "" : title2;
        int i = com.disney.wdpro.profile_ui.R.style.TWDCFont_Light_B;
        QueueTicket queueTicket2 = virtualQueue.getQueueTicket();
        String str3 = (queueTicket2 == null || (subtitle2 = queueTicket2.getSubtitle()) == null) ? "" : subtitle2;
        int i2 = R.style.Virtual_Queue_Debarkation_Ticket_Time;
        String string = getString(R$string.vq_ticket_icon);
        int dimensionPixelSize = getResources().getDimensionPixelSize(com.disney.wdpro.R.dimen.margin_xxlarge);
        Resources resources = getResources();
        int i3 = R$string.accessibility_ticket_heading;
        QueueTicket queueTicket3 = virtualQueue.getQueueTicket();
        if (queueTicket3 == null || (title = queueTicket3.getTitle()) == null) {
            title = "";
        }
        QueueTicket queueTicket4 = virtualQueue.getQueueTicket();
        if (queueTicket4 != null && (subtitle = queueTicket4.getSubtitle()) != null) {
            str = subtitle;
        }
        return CollectionsKt.listOf(new RecyclerViewType[]{new CardTitleSubtitleViewRM(new CardTitleSubtitleWithTextAppearance(str2, str3, null, Integer.valueOf(i), Integer.valueOf(i2), null, false, null, null, null, null, null, null, false, false, string, null, null, null, Integer.valueOf(dimensionPixelSize), null, resources.getString(i3, title, str), null, null, 14122980, null)), new CommonImageViewRM(Integer.valueOf(R.color.virtual_queue_debarkation_ticket_background_color), Integer.valueOf(R$drawable.ticket_top_divider_background), null, null, ImageView.ScaleType.FIT_XY, null, null, null, null, null, null, null, null, 8172, null)});
    }

    private final List<RecyclerViewType> initQrCodeItem(VirtualQueue virtualQueue) {
        String strValueOf;
        int i = R.dimen.qr_code_image_size;
        int i2 = com.disney.wdpro.R.dimen.margin_large;
        int i3 = com.disney.wdpro.R.dimen.margin_xxlarge;
        Context context = getContext();
        if (context != null) {
            QRCodeGeneratorUtil qRCodeGeneratorUtil = QRCodeGeneratorUtil.INSTANCE;
            String queueName = virtualQueue.getQueueName();
            QueueTicket queueTicket = virtualQueue.getQueueTicket();
            if (queueTicket == null || (strValueOf = queueTicket.getSubtitle()) == null) {
                strValueOf = String.valueOf(qRCodeGeneratorUtil.getRandom5DigitNumber());
            }
            List<RecyclerViewType> listListOf = CollectionsKt.listOf(new CommonImageViewRM(null, null, qRCodeGeneratorUtil.generate(queueName + strValueOf, 800, 800, Integer.valueOf(ContextCompat.getColor(context, R$color.polaris_active_dark_blue))), null, null, Integer.valueOf(i), Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(getResources().getDimensionPixelSize(R.dimen.qr_code_elevation_size)), null, null, getResources().getString(R$string.accessibility_debarkation_qr_code), 3099, null));
            if (listListOf != null) {
                return listListOf;
            }
        }
        return CollectionsKt.emptyList();
    }

    private final List<RecyclerViewType> initDetailsItems(VirtualQueue virtualQueue) {
        List listEmptyList;
        FooterSection footerSection;
        List<Description> descriptions;
        FooterSection footerSection2;
        String title;
        BlankSpaceDelegate.Dimension dimension = new BlankSpaceDelegate.Dimension(Integer.valueOf(com.disney.wdpro.R.dimen.margin_large), null, 2, null);
        QueueTicket queueTicket = virtualQueue.getQueueTicket();
        String description1 = queueTicket != null ? queueTicket.getDescription1() : null;
        QueueTicket queueTicket2 = virtualQueue.getQueueTicket();
        CardTitleSubtitleViewRM cardTitleSubtitleViewRM = new CardTitleSubtitleViewRM(new CardTitleSubtitleWithTextAppearance(description1, queueTicket2 != null ? queueTicket2.getDescription2() : null, null, Integer.valueOf(R$style.Polaris_TextAvenir_S_4_N), Integer.valueOf(R$style.Polaris_TextAvenir_B_3_N), null, false, Integer.valueOf(getResources().getDimensionPixelSize(com.disney.wdpro.R.dimen.margin_small)), null, null, null, null, null, true, true, null, null, null, null, null, null, null, null, null, 16752484, null));
        QueueTicket queueTicket3 = virtualQueue.getQueueTicket();
        String str = (queueTicket3 == null || (footerSection2 = queueTicket3.getFooterSection()) == null || (title = footerSection2.getTitle()) == null) ? "" : title;
        QueueTicket queueTicket4 = virtualQueue.getQueueTicket();
        if (queueTicket4 == null || (footerSection = queueTicket4.getFooterSection()) == null || (descriptions = footerSection.getDescriptions()) == null) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<Description> list = descriptions;
            listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (Description description : list) {
                String string = getString(R$string.dashboard_bullet_point);
                String text = description.getText();
                if (text == null) {
                    text = "";
                }
                listEmptyList.add(new ListItemWithOrdinalViewRM(new ListItemOrdinalDescriptionWithTheme(string, text, Integer.valueOf(R$style.Polaris_TextAvenir_B_1_N), null, Integer.valueOf(com.disney.wdpro.R.dimen.margin_small), Integer.valueOf(com.disney.wdpro.profile_ui.R.dimen.no_margin), null, null, null, 456, null)));
            }
        }
        return CollectionsKt.listOf(new RecyclerViewType[]{dimension, cardTitleSubtitleViewRM, new CommonPleaseNoteRM(new CommonPleaseNote(str, listEmptyList, null, 0, Boolean.FALSE, Boolean.TRUE, null, null, 192, null), true), new BlankSpaceDelegate.Dimension(Integer.valueOf(com.disney.wdpro.profile_ui.R.dimen.margin_normal), null, 2, null)});
    }

    @Override // com.go.disney.disneycruise.common.adapter.CommonLottieViewDA.CloseButtonListener
    public void onCloseButtonClicked() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
