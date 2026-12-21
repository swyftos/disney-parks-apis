package com.go.disney.disneycruise.chat.presentation.fragments;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.app.navigation.DclStackActivityType;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.R$id;
import com.go.disney.disneycruise.chat.R$layout;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager;
import com.go.disney.disneycruise.chat.di.ChatComponentProvider;
import com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel;
import com.go.disney.disneycruise.chat.presentation.views.VirtualGuestQueueLoader;
import com.go.disney.disneycruise.chat.utils.VirtualGuestChatAnimationUtilsKt;
import com.go.disney.disneycruise.widget.HeaderView;
import com.go.disney.disneycruise.widget.PositionInLineTicker;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: InterstitialQueueFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 >2\u00020\u0001:\u0001>B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J&\u0010\u001c\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010#\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010$\u001a\u00020\u0019H\u0016J\u0010\u0010%\u001a\u00020\u00192\u0006\u0010&\u001a\u00020\u0017H\u0002J\u0010\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u0010*\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0014H\u0002J\u0010\u0010,\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0014H\u0002J\u0010\u0010-\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0014H\u0002J\b\u0010.\u001a\u00020\u0019H\u0002J\b\u0010/\u001a\u00020\u0019H\u0002J\b\u00100\u001a\u00020\u0019H\u0002J\u0010\u00101\u001a\u00020\u00192\u0006\u0010+\u001a\u00020\u0014H\u0002J\u0010\u00102\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u0014H\u0002J\u0010\u00104\u001a\u00020\u00192\u0006\u00103\u001a\u00020\u0014H\u0002J\b\u00105\u001a\u00020\u0019H\u0002J\b\u00106\u001a\u00020\u0019H\u0002J\b\u00107\u001a\u00020\u0019H\u0002J\b\u00108\u001a\u00020\u0019H\u0002J\u0010\u00109\u001a\u00020\u00192\u0006\u0010:\u001a\u00020;H\u0002J\b\u0010<\u001a\u00020\u0019H\u0002J\b\u0010=\u001a\u00020\u0017H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/fragments/InterstitialQueueFragment;", "Lcom/go/disney/disneycruise/app/DclFragment;", "<init>", "()V", "viewModel", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/InterstitialQueueViewModel;", "loader", "Lcom/go/disney/disneycruise/chat/presentation/views/VirtualGuestQueueLoader;", "queueContainerView", "Landroid/view/View;", "returnInboxButton", "Landroid/widget/TextView;", "leavingQueueText", "queueTitle", "leavingQueueContainerView", "rejoinButton", "removeMeCta", "positionInLine", "Lcom/go/disney/disneycruise/widget/PositionInLineTicker;", "isPreviousRejoinEnabled", "", "isPreviousRemoveEnabled", "workgroupTitle", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "onActivityCreated", "onResume", "navigateToChatRoom", "chatRoomId", "updateQueuePosition", "position", "", "toggleInterstitialQueueContentAnimationState", "show", "toggleLeavingQueueContentAnimationState", "toggleJoiningQueueAnimationStatus", "queueLoadingViewAnimationEnded", "nextQueueJoiningAction", "nextQueueLeavingAction", "toggleLeavingQueueAnimationStatus", "setupInterstitialQueueCta", "enabled", "setupLeavingQueueCta", "showLeavingQueueAlertDialog", "addObservers", "removeObservers", "initComponents", "trackQueue", "status", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus$Status;", "updateQueTitle", "getQueueTitle", "Companion", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
public final class InterstitialQueueFragment extends DclFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private boolean isPreviousRejoinEnabled;
    private boolean isPreviousRemoveEnabled;
    private View leavingQueueContainerView;
    private TextView leavingQueueText;
    private VirtualGuestQueueLoader loader;
    private PositionInLineTicker positionInLine;
    private View queueContainerView;
    private TextView queueTitle;
    private TextView rejoinButton;
    private TextView removeMeCta;
    private TextView returnInboxButton;
    private InterstitialQueueViewModel viewModel;
    private String workgroupTitle = "";

    /* JADX INFO: compiled from: InterstitialQueueFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WorkgroupManager.QueueStatus.Status.values().length];
            try {
                iArr[WorkgroupManager.QueueStatus.Status.JOINED_QUEUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkgroupManager.QueueStatus.Status.RE_ADDED_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @JvmStatic
    public static final FragmentNavigationEntry getNavigationIntent(Uri uri) {
        return INSTANCE.getNavigationIntent(uri);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        initComponents();
        Bundle arguments = getArguments();
        if (arguments != null) {
            InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
            if (interstitialQueueViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                interstitialQueueViewModel = null;
            }
            String string = arguments.getString("ARG_WORK_GROUP_ID");
            if (string == null) {
                string = "";
            }
            interstitialQueueViewModel.setWorkGroupId(string);
        }
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R$layout.fragment_interstitial_queue, container, false);
        this.loader = viewInflate != null ? (VirtualGuestQueueLoader) viewInflate.findViewById(R$id.queue_loader_view) : null;
        this.queueContainerView = viewInflate != null ? viewInflate.findViewById(R$id.queue_container_view) : null;
        this.removeMeCta = (TextView) viewInflate.findViewById(R$id.remove_me_cta);
        this.leavingQueueContainerView = viewInflate.findViewById(R$id.leaving_queue_container_view);
        this.rejoinButton = (TextView) viewInflate.findViewById(R$id.rejoinButton);
        this.queueTitle = (TextView) viewInflate.findViewById(R$id.queue_title);
        this.returnInboxButton = (TextView) viewInflate.findViewById(R$id.queue_return_inbox_cta);
        this.positionInLine = (PositionInLineTicker) viewInflate.findViewById(R$id.position_in_line_ticker);
        this.leavingQueueText = (TextView) viewInflate.findViewById(R$id.leavingQueueTextView);
        return viewInflate;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        updateQueTitle();
        ((HeaderView) view.findViewById(R$id.hvInterstitialQueue)).setUpNavigationButtonEnabled(false);
        TextView textView = this.removeMeCta;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("removeMeCta");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                InterstitialQueueFragment.onViewCreated$lambda$1(this.f$0, view2);
            }
        });
        TextView textView3 = this.rejoinButton;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rejoinButton");
        } else {
            textView2 = textView3;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                InterstitialQueueFragment.onViewCreated$lambda$2(this.f$0, view2);
            }
        });
        TextView textView4 = this.returnInboxButton;
        if (textView4 != null) {
            textView4.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    InterstitialQueueFragment.onViewCreated$lambda$3(this.f$0, view2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$1(InterstitialQueueFragment interstitialQueueFragment, View view) {
        InterstitialQueueViewModel interstitialQueueViewModel = interstitialQueueFragment.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.leaveQueueButtonClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$2(InterstitialQueueFragment interstitialQueueFragment, View view) {
        InterstitialQueueViewModel interstitialQueueViewModel = interstitialQueueFragment.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.joinButtonClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$3(InterstitialQueueFragment interstitialQueueFragment, View view) {
        InterstitialQueueViewModel interstitialQueueViewModel = interstitialQueueFragment.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.trackQueueReturnInboxAction();
        FragmentActivity activity = interstitialQueueFragment.getActivity();
        if (activity != null) {
            activity.onBackPressed();
        }
    }

    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        addObservers();
        InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.startQueueJoining();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onResume() {
        HeaderView headerView;
        super.onResume();
        View view = getView();
        focusOnViewForAccessibility((view == null || (headerView = (HeaderView) view.findViewById(R$id.hvInterstitialQueue)) == null) ? null : headerView.getTitleTextView(), 550L);
    }

    private final void navigateToChatRoom(String chatRoomId) {
        DclStackActivityType dclStackActivityType = this.stackListener;
        ChatFragment chatFragmentNewInstance = ChatFragment.newInstance(chatRoomId, this.workgroupTitle);
        Intrinsics.checkNotNullExpressionValue(chatFragmentNewInstance, "newInstance(...)");
        dclStackActivityType.stepToTheRight(chatFragmentNewInstance);
    }

    private final void updateQueuePosition(int position) {
        int i = position >= 0 ? position : 0;
        PositionInLineTicker positionInLineTicker = this.positionInLine;
        if (positionInLineTicker == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positionInLine");
            positionInLineTicker = null;
        }
        positionInLineTicker.setAnimatedPosition(i);
        PositionInLineTicker positionInLineTicker2 = this.positionInLine;
        if (positionInLineTicker2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("positionInLine");
            positionInLineTicker2 = null;
        }
        Context context = getContext();
        positionInLineTicker2.setContentDescription(context != null ? context.getString(R$string.accessibility_queue_position_title, Integer.valueOf(position)) : null);
    }

    private final void toggleInterstitialQueueContentAnimationState(boolean show) {
        LogInstrumentation.d("InterstitialViewModel", " toggleInterstitialQueueContentAnimationState  " + show);
        if (show) {
            VirtualGuestChatAnimationUtilsKt.setFadeInTranslateYAnimation(this.queueContainerView, 300L, 32.0f);
        } else {
            VirtualGuestChatAnimationUtilsKt.setFadeOutTranslateYAnimation(this.queueContainerView, 300L, 32.0f);
        }
        InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.resetQueueFlowRequest();
    }

    private final void toggleLeavingQueueContentAnimationState(boolean show) {
        LogInstrumentation.d("InterstitialViewModel", " toggleLeavingQueueContentAnimationState  " + show);
        InterstitialQueueViewModel interstitialQueueViewModel = null;
        if (show) {
            View view = this.leavingQueueContainerView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leavingQueueContainerView");
                view = null;
            }
            VirtualGuestChatAnimationUtilsKt.setFadeInTranslateYAnimation(view, 300L, 32.0f);
        } else {
            View view2 = this.leavingQueueContainerView;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("leavingQueueContainerView");
                view2 = null;
            }
            VirtualGuestChatAnimationUtilsKt.setFadeOutTranslateYAnimation(view2, 300L, 32.0f);
        }
        InterstitialQueueViewModel interstitialQueueViewModel2 = this.viewModel;
        if (interstitialQueueViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            interstitialQueueViewModel = interstitialQueueViewModel2;
        }
        interstitialQueueViewModel.resetQueueFlowRequest();
    }

    private final void toggleJoiningQueueAnimationStatus(boolean show) {
        LogInstrumentation.d("InterstitialViewModel", "toggleJoiningQueueAnimationStatus " + show);
        if (show) {
            InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
            if (interstitialQueueViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                interstitialQueueViewModel = null;
            }
            interstitialQueueViewModel.trackChatEnterQueueLoadingState();
            VirtualGuestQueueLoader virtualGuestQueueLoader = this.loader;
            if (virtualGuestQueueLoader != null) {
                String string = getString(R$string.queue_entering_queue_state_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                virtualGuestQueueLoader.setAnimationStatus(string, 500L, new AnonymousClass1(this));
            }
            focusOnViewForAccessibility(this.loader, 1000L);
            return;
        }
        VirtualGuestQueueLoader virtualGuestQueueLoader2 = this.loader;
        if (virtualGuestQueueLoader2 != null) {
            virtualGuestQueueLoader2.removeAnimationStatus(300L, new AnonymousClass2(this));
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$toggleJoiningQueueAnimationStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: InterstitialQueueFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass1(Object obj) {
            super(0, obj, InterstitialQueueFragment.class, "nextQueueJoiningAction", "nextQueueJoiningAction()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m786invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m786invoke() {
            ((InterstitialQueueFragment) ((CallableReference) this).receiver).nextQueueJoiningAction();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$toggleJoiningQueueAnimationStatus$2, reason: invalid class name */
    /* JADX INFO: compiled from: InterstitialQueueFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Unit> {
        AnonymousClass2(Object obj) {
            super(0, obj, InterstitialQueueFragment.class, "queueLoadingViewAnimationEnded", "queueLoadingViewAnimationEnded()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m787invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m787invoke() {
            ((InterstitialQueueFragment) ((CallableReference) this).receiver).queueLoadingViewAnimationEnded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queueLoadingViewAnimationEnded() {
        InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.queueLoadingViewAnimationEnded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nextQueueJoiningAction() {
        InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.requestQueueJoining();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nextQueueLeavingAction() {
        InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.requestQueueLeaving();
    }

    private final void toggleLeavingQueueAnimationStatus(boolean show) {
        LogInstrumentation.d("InterstitialViewModel", "toggleLeavingQueueAnimationStatus " + show);
        if (show) {
            InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
            if (interstitialQueueViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                interstitialQueueViewModel = null;
            }
            interstitialQueueViewModel.trackChatLeaveQueueLoadingState();
            VirtualGuestQueueLoader virtualGuestQueueLoader = this.loader;
            if (virtualGuestQueueLoader != null) {
                String string = getString(R$string.queue_leaving_chat_state_text);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                virtualGuestQueueLoader.setAnimationStatus(string, 500L, new C05301(this));
            }
            focusOnViewForAccessibility(this.loader, 1000L);
            return;
        }
        VirtualGuestQueueLoader virtualGuestQueueLoader2 = this.loader;
        if (virtualGuestQueueLoader2 != null) {
            virtualGuestQueueLoader2.removeAnimationStatus(300L, new C05312(this));
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$toggleLeavingQueueAnimationStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InterstitialQueueFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class C05301 extends FunctionReferenceImpl implements Function0<Unit> {
        C05301(Object obj) {
            super(0, obj, InterstitialQueueFragment.class, "nextQueueLeavingAction", "nextQueueLeavingAction()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m788invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m788invoke() {
            ((InterstitialQueueFragment) ((CallableReference) this).receiver).nextQueueLeavingAction();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$toggleLeavingQueueAnimationStatus$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InterstitialQueueFragment.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    /* synthetic */ class C05312 extends FunctionReferenceImpl implements Function0<Unit> {
        C05312(Object obj) {
            super(0, obj, InterstitialQueueFragment.class, "queueLoadingViewAnimationEnded", "queueLoadingViewAnimationEnded()V", 0);
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            m789invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m789invoke() {
            ((InterstitialQueueFragment) ((CallableReference) this).receiver).queueLoadingViewAnimationEnded();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002c  */
    private final void setupInterstitialQueueCta(boolean enabled) {
        boolean z;
        this.isPreviousRejoinEnabled = !enabled;
        this.isPreviousRemoveEnabled = enabled;
        TextView textView = this.removeMeCta;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("removeMeCta");
            textView = null;
        }
        if (this.isPreviousRemoveEnabled) {
            InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
            if (interstitialQueueViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                interstitialQueueViewModel = null;
            }
            if (interstitialQueueViewModel.getShipConnectivityLiveData().isConnected()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        textView.setEnabled(z);
        TextView textView3 = this.rejoinButton;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rejoinButton");
        } else {
            textView2 = textView3;
        }
        textView2.setEnabled(this.isPreviousRejoinEnabled);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    private final void setupLeavingQueueCta(boolean enabled) {
        boolean z;
        this.isPreviousRejoinEnabled = enabled;
        this.isPreviousRemoveEnabled = !enabled;
        TextView textView = this.removeMeCta;
        InterstitialQueueViewModel interstitialQueueViewModel = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("removeMeCta");
            textView = null;
        }
        textView.setEnabled(this.isPreviousRemoveEnabled);
        TextView textView2 = this.rejoinButton;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rejoinButton");
            textView2 = null;
        }
        if (this.isPreviousRejoinEnabled) {
            InterstitialQueueViewModel interstitialQueueViewModel2 = this.viewModel;
            if (interstitialQueueViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                interstitialQueueViewModel = interstitialQueueViewModel2;
            }
            z = interstitialQueueViewModel.getShipConnectivityLiveData().isConnected();
        }
        textView2.setEnabled(z);
    }

    private final void showLeavingQueueAlertDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle(R$string.leaving_queue_title_question);
        builder.setMessage(R$string.leaving_queue_message_question);
        builder.setNegativeButton(com.go.disney.disneycruise.R$string.no, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda14
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InterstitialQueueFragment.showLeavingQueueAlertDialog$lambda$4(this.f$0, dialogInterface, i);
            }
        });
        builder.setPositiveButton(com.go.disney.disneycruise.R$string.yes, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda15
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                InterstitialQueueFragment.showLeavingQueueAlertDialog$lambda$5(this.f$0, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLeavingQueueAlertDialog$lambda$4(InterstitialQueueFragment interstitialQueueFragment, DialogInterface dialogInterface, int i) {
        InterstitialQueueViewModel interstitialQueueViewModel = interstitialQueueFragment.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.trackQueueRemoveMeDeclineAction();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showLeavingQueueAlertDialog$lambda$5(InterstitialQueueFragment interstitialQueueFragment, DialogInterface dialogInterface, int i) {
        InterstitialQueueViewModel interstitialQueueViewModel = interstitialQueueFragment.viewModel;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.positiveLeavingQueueQuestionResponse();
    }

    private final void addObservers() {
        InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
        InterstitialQueueViewModel interstitialQueueViewModel2 = null;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.getShowQueueJoiningLoadingView().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$6(this.f$0, (Boolean) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel3 = this.viewModel;
        if (interstitialQueueViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel3 = null;
        }
        interstitialQueueViewModel3.getShowLeavingQueueLoadingView().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda5
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$7(this.f$0, (Boolean) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel4 = this.viewModel;
        if (interstitialQueueViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel4 = null;
        }
        interstitialQueueViewModel4.getShowInterstitialQueueContent().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda6
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$8(this.f$0, (Boolean) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel5 = this.viewModel;
        if (interstitialQueueViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel5 = null;
        }
        interstitialQueueViewModel5.getShowLeavingQueueContent().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda7
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$9(this.f$0, (Boolean) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel6 = this.viewModel;
        if (interstitialQueueViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel6 = null;
        }
        interstitialQueueViewModel6.getShowLeavingQueuePrompt().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda8
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$10(this.f$0, (Boolean) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel7 = this.viewModel;
        if (interstitialQueueViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel7 = null;
        }
        interstitialQueueViewModel7.getQueueStatusLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda9
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$12(this.f$0, (WorkgroupManager.QueueStatus) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel8 = this.viewModel;
        if (interstitialQueueViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel8 = null;
        }
        interstitialQueueViewModel8.getChatRoomIdLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda10
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$14(this.f$0, (String) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel9 = this.viewModel;
        if (interstitialQueueViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel9 = null;
        }
        interstitialQueueViewModel9.getRejoinQueueCopyEnabledLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda11
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$15(this.f$0, (Boolean) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel10 = this.viewModel;
        if (interstitialQueueViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel10 = null;
        }
        interstitialQueueViewModel10.getLeavingQueueErrorCopyLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda12
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$16(this.f$0, (Boolean) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel11 = this.viewModel;
        if (interstitialQueueViewModel11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel11 = null;
        }
        interstitialQueueViewModel11.getShipConnectivityLiveData().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda13
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$17(this.f$0, (Boolean) obj);
            }
        });
        InterstitialQueueViewModel interstitialQueueViewModel12 = this.viewModel;
        if (interstitialQueueViewModel12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel12 = null;
        }
        interstitialQueueViewModel12.observerChatStatus();
        InterstitialQueueViewModel interstitialQueueViewModel13 = this.viewModel;
        if (interstitialQueueViewModel13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            interstitialQueueViewModel2 = interstitialQueueViewModel13;
        }
        interstitialQueueViewModel2.getWorkgroupTitle().observe(this, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.fragments.InterstitialQueueFragment$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                InterstitialQueueFragment.addObservers$lambda$18(this.f$0, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$6(InterstitialQueueFragment interstitialQueueFragment, Boolean bool) {
        LogInstrumentation.d("InterstitialViewModel", "showQueueJoiningLoadingView " + bool);
        Intrinsics.checkNotNull(bool);
        interstitialQueueFragment.toggleJoiningQueueAnimationStatus(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$7(InterstitialQueueFragment interstitialQueueFragment, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        interstitialQueueFragment.toggleLeavingQueueAnimationStatus(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$8(InterstitialQueueFragment interstitialQueueFragment, Boolean bool) {
        LogInstrumentation.d("InterstitialViewModel", " showInterstitialQueueContent  " + bool);
        if (bool.booleanValue()) {
            InterstitialQueueViewModel interstitialQueueViewModel = interstitialQueueFragment.viewModel;
            if (interstitialQueueViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                interstitialQueueViewModel = null;
            }
            interstitialQueueViewModel.trackChatQueueState();
        }
        Intrinsics.checkNotNull(bool);
        interstitialQueueFragment.setupInterstitialQueueCta(bool.booleanValue());
        interstitialQueueFragment.toggleInterstitialQueueContentAnimationState(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$9(InterstitialQueueFragment interstitialQueueFragment, Boolean bool) {
        LogInstrumentation.d("InterstitialViewModel", " showLeavingQueueContent  " + bool);
        Intrinsics.checkNotNull(bool);
        interstitialQueueFragment.setupLeavingQueueCta(bool.booleanValue());
        interstitialQueueFragment.toggleLeavingQueueContentAnimationState(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$10(InterstitialQueueFragment interstitialQueueFragment, Boolean bool) {
        if (bool.booleanValue()) {
            interstitialQueueFragment.showLeavingQueueAlertDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$12(InterstitialQueueFragment interstitialQueueFragment, WorkgroupManager.QueueStatus queueStatus) {
        if (queueStatus != null) {
            interstitialQueueFragment.trackQueue(queueStatus.getStatus());
            interstitialQueueFragment.updateQueuePosition(queueStatus.getPosition());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$14(InterstitialQueueFragment interstitialQueueFragment, String str) {
        if (str != null) {
            interstitialQueueFragment.removeObservers();
            interstitialQueueFragment.navigateToChatRoom(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$15(InterstitialQueueFragment interstitialQueueFragment, Boolean bool) {
        String queueTitle;
        TextView textView = interstitialQueueFragment.queueTitle;
        if (textView != null) {
            if (bool.booleanValue()) {
                InterstitialQueueViewModel interstitialQueueViewModel = interstitialQueueFragment.viewModel;
                InterstitialQueueViewModel interstitialQueueViewModel2 = null;
                if (interstitialQueueViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    interstitialQueueViewModel = null;
                }
                interstitialQueueViewModel.trackGuestServicesContactsListEvent();
                InterstitialQueueViewModel interstitialQueueViewModel3 = interstitialQueueFragment.viewModel;
                if (interstitialQueueViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    interstitialQueueViewModel2 = interstitialQueueViewModel3;
                }
                interstitialQueueViewModel2.trackGuestRejoinedQueueEvent();
                queueTitle = interstitialQueueFragment.getString(R$string.join_queue_error_message);
            } else {
                queueTitle = interstitialQueueFragment.getQueueTitle();
            }
            textView.setText(queueTitle);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$16(InterstitialQueueFragment interstitialQueueFragment, Boolean bool) {
        String string;
        TextView textView = interstitialQueueFragment.leavingQueueText;
        if (textView != null) {
            if (bool.booleanValue()) {
                InterstitialQueueViewModel interstitialQueueViewModel = interstitialQueueFragment.viewModel;
                if (interstitialQueueViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    interstitialQueueViewModel = null;
                }
                interstitialQueueViewModel.trackGuestServicesContactsListEvent();
                string = interstitialQueueFragment.getString(R$string.queue_error_message);
            } else {
                string = interstitialQueueFragment.getString(R$string.guest_have_left_queue_chat_service);
            }
            textView.setText(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$17(InterstitialQueueFragment interstitialQueueFragment, Boolean bool) {
        TextView textView = null;
        if (interstitialQueueFragment.isPreviousRemoveEnabled) {
            TextView textView2 = interstitialQueueFragment.removeMeCta;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("removeMeCta");
                textView2 = null;
            }
            textView2.setEnabled(bool.booleanValue());
        }
        if (interstitialQueueFragment.isPreviousRejoinEnabled) {
            TextView textView3 = interstitialQueueFragment.rejoinButton;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rejoinButton");
            } else {
                textView = textView3;
            }
            textView.setEnabled(bool.booleanValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObservers$lambda$18(InterstitialQueueFragment interstitialQueueFragment, String str) {
        interstitialQueueFragment.workgroupTitle = str;
        interstitialQueueFragment.updateQueTitle();
    }

    private final void removeObservers() {
        InterstitialQueueViewModel interstitialQueueViewModel = this.viewModel;
        InterstitialQueueViewModel interstitialQueueViewModel2 = null;
        if (interstitialQueueViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel = null;
        }
        interstitialQueueViewModel.getShowQueueJoiningLoadingView().removeObservers(this);
        InterstitialQueueViewModel interstitialQueueViewModel3 = this.viewModel;
        if (interstitialQueueViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel3 = null;
        }
        interstitialQueueViewModel3.getShowLeavingQueueLoadingView().removeObservers(this);
        InterstitialQueueViewModel interstitialQueueViewModel4 = this.viewModel;
        if (interstitialQueueViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel4 = null;
        }
        interstitialQueueViewModel4.getShowInterstitialQueueContent().removeObservers(this);
        InterstitialQueueViewModel interstitialQueueViewModel5 = this.viewModel;
        if (interstitialQueueViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel5 = null;
        }
        interstitialQueueViewModel5.getShowLeavingQueueContent().removeObservers(this);
        InterstitialQueueViewModel interstitialQueueViewModel6 = this.viewModel;
        if (interstitialQueueViewModel6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel6 = null;
        }
        interstitialQueueViewModel6.getShowLeavingQueuePrompt().removeObservers(this);
        InterstitialQueueViewModel interstitialQueueViewModel7 = this.viewModel;
        if (interstitialQueueViewModel7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel7 = null;
        }
        interstitialQueueViewModel7.getQueueStatusLiveData().removeObservers(this);
        InterstitialQueueViewModel interstitialQueueViewModel8 = this.viewModel;
        if (interstitialQueueViewModel8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel8 = null;
        }
        interstitialQueueViewModel8.getChatRoomIdLiveData().removeObservers(this);
        InterstitialQueueViewModel interstitialQueueViewModel9 = this.viewModel;
        if (interstitialQueueViewModel9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel9 = null;
        }
        interstitialQueueViewModel9.getRejoinQueueCopyEnabledLiveData().removeObservers(this);
        InterstitialQueueViewModel interstitialQueueViewModel10 = this.viewModel;
        if (interstitialQueueViewModel10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            interstitialQueueViewModel2 = interstitialQueueViewModel10;
        }
        interstitialQueueViewModel2.getLeavingQueueErrorCopyLiveData().removeObservers(this);
    }

    /* JADX INFO: compiled from: InterstitialQueueFragment.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\tH\u0007J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/fragments/InterstitialQueueFragment$Companion;", "", "<init>", "()V", "ACCESSIBILITY_LOADER_DELAY_MILLIS", "", "newInstance", "Lcom/go/disney/disneycruise/chat/presentation/fragments/InterstitialQueueFragment;", "workgroupId", "", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "Landroidx/fragment/app/Fragment;", "getNavigationIntent", "Lcom/disney/wdpro/aligator/FragmentNavigationEntry;", "input", "Landroid/net/Uri;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final InterstitialQueueFragment newInstance(String workgroupId) {
            Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
            InterstitialQueueFragment interstitialQueueFragment = new InterstitialQueueFragment();
            Bundle bundle = new Bundle();
            bundle.putString("ARG_WORK_GROUP_ID", workgroupId);
            interstitialQueueFragment.setArguments(bundle);
            return interstitialQueueFragment;
        }

        @JvmStatic
        public final NavigationEntry<Fragment> getNavigationEntry(String workgroupId) {
            Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(newInstance(workgroupId)).withContainerId(com.go.disney.disneycruise.R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R.anim.slide_in_from_right, R.anim.slide_out_to_left, R.anim.slide_in_from_left, R.anim.slide_out_to_right)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }

        @JvmStatic
        public final FragmentNavigationEntry getNavigationIntent(Uri input) {
            Intrinsics.checkNotNullParameter(input, "input");
            String queryParameter = input.getQueryParameter("workgroupId");
            if (queryParameter == null) {
                queryParameter = "";
            }
            return new FragmentNavigationEntry.Builder(newInstance(queryParameter)).withAnimations(new NavigationEntry.CustomAnimations(R.anim.slide_in_from_right, R.anim.slide_out_to_left, R.anim.slide_in_from_left, R.anim.slide_out_to_right)).build();
        }
    }

    private final void initComponents() {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.chat.di.ChatComponentProvider");
        this.viewModel = (InterstitialQueueViewModel) ViewModelProviders.of(this, ((ChatComponentProvider) application).getChatComponent().provideInterstitialQueueViewModelFactory()).get(InterstitialQueueViewModel.class);
    }

    private final void trackQueue(WorkgroupManager.QueueStatus.Status status) {
        int i = WhenMappings.$EnumSwitchMapping$0[status.ordinal()];
        InterstitialQueueViewModel interstitialQueueViewModel = null;
        if (i == 1) {
            InterstitialQueueViewModel interstitialQueueViewModel2 = this.viewModel;
            if (interstitialQueueViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                interstitialQueueViewModel2 = null;
            }
            interstitialQueueViewModel2.trackChatQueueJoinAction();
            InterstitialQueueViewModel interstitialQueueViewModel3 = this.viewModel;
            if (interstitialQueueViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                interstitialQueueViewModel = interstitialQueueViewModel3;
            }
            interstitialQueueViewModel.trackJoinQueueEvent();
            return;
        }
        if (i != 2) {
            return;
        }
        InterstitialQueueViewModel interstitialQueueViewModel4 = this.viewModel;
        if (interstitialQueueViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            interstitialQueueViewModel4 = null;
        }
        interstitialQueueViewModel4.trackChatQueueReAddedAutomaticallyAction();
        InterstitialQueueViewModel interstitialQueueViewModel5 = this.viewModel;
        if (interstitialQueueViewModel5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            interstitialQueueViewModel = interstitialQueueViewModel5;
        }
        interstitialQueueViewModel.trackChatQueueReAddedAction();
    }

    private final void updateQueTitle() {
        TextView textView = this.queueTitle;
        if (textView != null) {
            textView.setText(getQueueTitle());
        }
    }

    private final String getQueueTitle() {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(R$string.queue_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{this.workgroupTitle}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
