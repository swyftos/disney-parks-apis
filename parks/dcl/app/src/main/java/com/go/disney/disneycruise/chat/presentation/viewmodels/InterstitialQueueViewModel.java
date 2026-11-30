package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: InterstitialQueueViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001nB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u0017\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0010J\r\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0018\u0010\u0010J\r\u0010\u0019\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u0010J\r\u0010\u001a\u001a\u00020\u000e¢\u0006\u0004\b\u001a\u0010\u0010J\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u0010J\r\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u0010J\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0010J\r\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001e\u0010\u0010J\r\u0010\u001f\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u0010J\r\u0010 \u001a\u00020\u000e¢\u0006\u0004\b \u0010\u0010J\u000f\u0010!\u001a\u00020\u000eH\u0014¢\u0006\u0004\b!\u0010\u0010J\r\u0010\"\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010\u0010J\r\u0010#\u001a\u00020\u000e¢\u0006\u0004\b#\u0010\u0010J\r\u0010$\u001a\u00020\u000e¢\u0006\u0004\b$\u0010\u0010J\r\u0010%\u001a\u00020\u000e¢\u0006\u0004\b%\u0010\u0010J\r\u0010&\u001a\u00020\u000e¢\u0006\u0004\b&\u0010\u0010J\r\u0010'\u001a\u00020\u000e¢\u0006\u0004\b'\u0010\u0010J\r\u0010(\u001a\u00020\u000e¢\u0006\u0004\b(\u0010\u0010J\r\u0010)\u001a\u00020\u000e¢\u0006\u0004\b)\u0010\u0010J\r\u0010*\u001a\u00020\u000e¢\u0006\u0004\b*\u0010\u0010J\r\u0010+\u001a\u00020\u000e¢\u0006\u0004\b+\u0010\u0010J\r\u0010,\u001a\u00020\u000e¢\u0006\u0004\b,\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00101\u001a\u0004\b2\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R*\u00108\u001a\u0002062\u0006\u00107\u001a\u0002068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010?\u001a\u00020>2\u0006\u00107\u001a\u00020>8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001d\u0010H\u001a\b\u0012\u0004\u0012\u00020D0G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020D0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001d\u0010O\u001a\b\u0012\u0004\u0012\u00020D0G8\u0006¢\u0006\f\n\u0004\bO\u0010I\u001a\u0004\bP\u0010KR\u001a\u0010Q\u001a\b\u0012\u0004\u0012\u00020D0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010NR\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020D0G8\u0006¢\u0006\f\n\u0004\bR\u0010I\u001a\u0004\bS\u0010KR\u001a\u0010T\u001a\b\u0012\u0004\u0012\u00020D0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010NR\u001d\u0010U\u001a\b\u0012\u0004\u0012\u00020D0G8\u0006¢\u0006\f\n\u0004\bU\u0010I\u001a\u0004\bV\u0010KR\u001a\u0010W\u001a\b\u0012\u0004\u0012\u00020D0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010NR\u001d\u0010X\u001a\b\u0012\u0004\u0012\u00020D0G8\u0006¢\u0006\f\n\u0004\bX\u0010I\u001a\u0004\bY\u0010KR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020Z0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010NR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020Z0G8\u0006¢\u0006\f\n\u0004\b\\\u0010I\u001a\u0004\b]\u0010KR\u001a\u0010^\u001a\b\u0012\u0004\u0012\u00020D0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010NR\u001d\u0010_\u001a\b\u0012\u0004\u0012\u00020D0G8\u0006¢\u0006\f\n\u0004\b_\u0010I\u001a\u0004\b`\u0010KR\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020D0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010NR\u001d\u0010b\u001a\b\u0012\u0004\u0012\u00020D0G8\u0006¢\u0006\f\n\u0004\bb\u0010I\u001a\u0004\bc\u0010KR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00020d0L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010NR\u001c\u0010f\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010FR\u001f\u0010g\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001060G8\u0006¢\u0006\f\n\u0004\bg\u0010I\u001a\u0004\bh\u0010KR\u0016\u0010i\u001a\u00020D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u001a\u0010k\u001a\b\u0012\u0004\u0012\u0002060L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010NR\u001d\u0010l\u001a\b\u0012\u0004\u0012\u0002060G8\u0006¢\u0006\f\n\u0004\bl\u0010I\u001a\u0004\bm\u0010K¨\u0006o"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/InterstitialQueueViewModel;", "Landroidx/lifecycle/ViewModel;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager;", "workgroupManager", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "deskSelectionRepository", "Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "chatAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "chatNewRelicAnalytics", "<init>", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager;Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;)V", "", "updateWorkgroupTitle", "()V", "dismissJoiningQueueLoader", "dismissLeavingQueueLoader", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueError;", "error", "handleQueueErrorScreen", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueError;)V", "handleQueueContentScreen", "observerChatStatus", "startQueueJoining", "queueLoadingViewAnimationEnded", "joinButtonClicked", "leaveQueueButtonClicked", "positiveLeavingQueueQuestionResponse", "requestQueueJoining", "requestQueueLeaving", "resetQueueFlowRequest", "onCleared", "trackChatQueueJoinAction", "trackQueueReturnInboxAction", "trackChatEnterQueueLoadingState", "trackChatLeaveQueueLoadingState", "trackQueueRemoveMeDeclineAction", "trackChatQueueState", "trackChatQueueReAddedAction", "trackChatQueueReAddedAutomaticallyAction", "trackGuestServicesContactsListEvent", "trackGuestRejoinedQueueEvent", "trackJoinQueueEvent", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager;", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "getShipConnectivityLiveData", "()Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "getDeskSelectionRepository", "()Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "", "value", "workGroupId", "Ljava/lang/String;", "getWorkGroupId", "()Ljava/lang/String;", "setWorkGroupId", "(Ljava/lang/String;)V", "", "position", "I", "getPosition", "()I", "Landroidx/lifecycle/MediatorLiveData;", "", "_showQueueJoiningLoadingView", "Landroidx/lifecycle/MediatorLiveData;", "Landroidx/lifecycle/LiveData;", "showQueueJoiningLoadingView", "Landroidx/lifecycle/LiveData;", "getShowQueueJoiningLoadingView", "()Landroidx/lifecycle/LiveData;", "Landroidx/lifecycle/MutableLiveData;", "_showLeavingQueueLoadingView", "Landroidx/lifecycle/MutableLiveData;", "showLeavingQueueLoadingView", "getShowLeavingQueueLoadingView", "_showInterstitialQueueContent", "showInterstitialQueueContent", "getShowInterstitialQueueContent", "_showLeavingQueueContent", "showLeavingQueueContent", "getShowLeavingQueueContent", "_showLeavingQueuePrompt", "showLeavingQueuePrompt", "getShowLeavingQueuePrompt", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus;", "_queueStatusLiveData", "queueStatusLiveData", "getQueueStatusLiveData", "_rejoinQueueCopyEnabledLiveData", "rejoinQueueCopyEnabledLiveData", "getRejoinQueueCopyEnabledLiveData", "_leavingQueueErrorCopyLiveData", "leavingQueueErrorCopyLiveData", "getLeavingQueueErrorCopyLiveData", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/InterstitialQueueViewModel$Action;", "requestQueueAction", "_chatRoomIdLiveData", "chatRoomIdLiveData", "getChatRoomIdLiveData", "isRejoinButtonAction", "Z", "_workgroupTitle", "workgroupTitle", "getWorkgroupTitle", "Action", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nInterstitialQueueViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InterstitialQueueViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/InterstitialQueueViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,310:1\n1#2:311\n*E\n"})
public final class InterstitialQueueViewModel extends ViewModel {
    private final MediatorLiveData<String> _chatRoomIdLiveData;
    private final MutableLiveData<Boolean> _leavingQueueErrorCopyLiveData;
    private final MutableLiveData<WorkgroupManager.QueueStatus> _queueStatusLiveData;
    private final MutableLiveData<Boolean> _rejoinQueueCopyEnabledLiveData;
    private final MutableLiveData<Boolean> _showInterstitialQueueContent;
    private final MutableLiveData<Boolean> _showLeavingQueueContent;
    private final MutableLiveData<Boolean> _showLeavingQueueLoadingView;
    private final MutableLiveData<Boolean> _showLeavingQueuePrompt;
    private final MediatorLiveData<Boolean> _showQueueJoiningLoadingView;
    private final MutableLiveData<String> _workgroupTitle;
    private final ChatAnalytics chatAnalytics;
    private final ChatMetricsAnalytics chatNewRelicAnalytics;
    private final LiveData<String> chatRoomIdLiveData;
    private final DeskSelectionRepository deskSelectionRepository;
    private boolean isRejoinButtonAction;
    private final LiveData<Boolean> leavingQueueErrorCopyLiveData;
    private int position;
    private final LiveData<WorkgroupManager.QueueStatus> queueStatusLiveData;
    private final LiveData<Boolean> rejoinQueueCopyEnabledLiveData;
    private final MutableLiveData<Action> requestQueueAction;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final LiveData<Boolean> showInterstitialQueueContent;
    private final LiveData<Boolean> showLeavingQueueContent;
    private final LiveData<Boolean> showLeavingQueueLoadingView;
    private final LiveData<Boolean> showLeavingQueuePrompt;
    private final LiveData<Boolean> showQueueJoiningLoadingView;
    private String workGroupId;
    private final WorkgroupManager workgroupManager;
    private final LiveData<String> workgroupTitle;

    /* JADX INFO: compiled from: InterstitialQueueViewModel.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/InterstitialQueueViewModel$Action;", "", "<init>", "(Ljava/lang/String;I)V", "JOINING_QUEUE", "LEAVING_QUEUE", "NONE", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum Action {
        JOINING_QUEUE,
        LEAVING_QUEUE,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: InterstitialQueueViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[WorkgroupManager.QueueError.values().length];
            try {
                iArr[WorkgroupManager.QueueError.JOIN_QUEUE_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WorkgroupManager.QueueError.REJOIN_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Action.values().length];
            try {
                iArr2[Action.JOINING_QUEUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Action.LEAVING_QUEUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final ShipConnectivityLiveData getShipConnectivityLiveData() {
        return this.shipConnectivityLiveData;
    }

    public final DeskSelectionRepository getDeskSelectionRepository() {
        return this.deskSelectionRepository;
    }

    public InterstitialQueueViewModel(WorkgroupManager workgroupManager, ShipConnectivityLiveData shipConnectivityLiveData, DeskSelectionRepository deskSelectionRepository, ChatAnalytics chatAnalytics, ChatMetricsAnalytics chatNewRelicAnalytics) {
        Intrinsics.checkNotNullParameter(workgroupManager, "workgroupManager");
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "shipConnectivityLiveData");
        Intrinsics.checkNotNullParameter(deskSelectionRepository, "deskSelectionRepository");
        Intrinsics.checkNotNullParameter(chatAnalytics, "chatAnalytics");
        Intrinsics.checkNotNullParameter(chatNewRelicAnalytics, "chatNewRelicAnalytics");
        this.workgroupManager = workgroupManager;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.deskSelectionRepository = deskSelectionRepository;
        this.chatAnalytics = chatAnalytics;
        this.chatNewRelicAnalytics = chatNewRelicAnalytics;
        this.workGroupId = "";
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this._showQueueJoiningLoadingView = mediatorLiveData;
        this.showQueueJoiningLoadingView = mediatorLiveData;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._showLeavingQueueLoadingView = mutableLiveData;
        this.showLeavingQueueLoadingView = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this._showInterstitialQueueContent = mutableLiveData2;
        this.showInterstitialQueueContent = mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3 = new MutableLiveData<>();
        this._showLeavingQueueContent = mutableLiveData3;
        this.showLeavingQueueContent = mutableLiveData3;
        MutableLiveData<Boolean> mutableLiveData4 = new MutableLiveData<>();
        this._showLeavingQueuePrompt = mutableLiveData4;
        this.showLeavingQueuePrompt = mutableLiveData4;
        MutableLiveData<WorkgroupManager.QueueStatus> mutableLiveData5 = new MutableLiveData<>();
        this._queueStatusLiveData = mutableLiveData5;
        this.queueStatusLiveData = mutableLiveData5;
        MutableLiveData<Boolean> mutableLiveData6 = new MutableLiveData<>();
        this._rejoinQueueCopyEnabledLiveData = mutableLiveData6;
        this.rejoinQueueCopyEnabledLiveData = mutableLiveData6;
        MutableLiveData<Boolean> mutableLiveData7 = new MutableLiveData<>();
        this._leavingQueueErrorCopyLiveData = mutableLiveData7;
        this.leavingQueueErrorCopyLiveData = mutableLiveData7;
        MutableLiveData<Action> mutableLiveData8 = new MutableLiveData<>();
        this.requestQueueAction = mutableLiveData8;
        MediatorLiveData<String> mediatorLiveData2 = new MediatorLiveData<>();
        this._chatRoomIdLiveData = mediatorLiveData2;
        this.chatRoomIdLiveData = mediatorLiveData2;
        MutableLiveData<String> mutableLiveData9 = new MutableLiveData<>();
        this._workgroupTitle = mutableLiveData9;
        this.workgroupTitle = mutableLiveData9;
        mediatorLiveData.addSource(workgroupManager.getJoinQueueErrorLiveData(), new InterstitialQueueViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InterstitialQueueViewModel._init_$lambda$0(this.f$0, (WorkgroupManager.QueueError) obj);
            }
        }));
        mediatorLiveData.addSource(workgroupManager.getDepartedQueueLiveData(), new InterstitialQueueViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InterstitialQueueViewModel._init_$lambda$1(this.f$0, (Boolean) obj);
            }
        }));
        mediatorLiveData.addSource(workgroupManager.getQueueStatusLiveData(), new InterstitialQueueViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InterstitialQueueViewModel._init_$lambda$3(this.f$0, (WorkgroupManager.QueueStatus) obj);
            }
        }));
        mediatorLiveData.addSource(mutableLiveData8, new InterstitialQueueViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InterstitialQueueViewModel._init_$lambda$4(this.f$0, (InterstitialQueueViewModel.Action) obj);
            }
        }));
    }

    public final String getWorkGroupId() {
        return this.workGroupId;
    }

    public final void setWorkGroupId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.workGroupId = value;
        updateWorkgroupTitle();
        this.workgroupManager.setCurrentWorkgroupId(this.workGroupId);
    }

    public final LiveData<Boolean> getShowQueueJoiningLoadingView() {
        return this.showQueueJoiningLoadingView;
    }

    public final LiveData<Boolean> getShowLeavingQueueLoadingView() {
        return this.showLeavingQueueLoadingView;
    }

    public final LiveData<Boolean> getShowInterstitialQueueContent() {
        return this.showInterstitialQueueContent;
    }

    public final LiveData<Boolean> getShowLeavingQueueContent() {
        return this.showLeavingQueueContent;
    }

    public final LiveData<Boolean> getShowLeavingQueuePrompt() {
        return this.showLeavingQueuePrompt;
    }

    public final LiveData<WorkgroupManager.QueueStatus> getQueueStatusLiveData() {
        return this.queueStatusLiveData;
    }

    public final LiveData<Boolean> getRejoinQueueCopyEnabledLiveData() {
        return this.rejoinQueueCopyEnabledLiveData;
    }

    public final LiveData<Boolean> getLeavingQueueErrorCopyLiveData() {
        return this.leavingQueueErrorCopyLiveData;
    }

    public final LiveData<String> getChatRoomIdLiveData() {
        return this.chatRoomIdLiveData;
    }

    public final LiveData<String> getWorkgroupTitle() {
        return this.workgroupTitle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(InterstitialQueueViewModel interstitialQueueViewModel, WorkgroupManager.QueueError queueError) {
        int i = queueError == null ? -1 : WhenMappings.$EnumSwitchMapping$0[queueError.ordinal()];
        if (i == 1) {
            interstitialQueueViewModel.dismissJoiningQueueLoader();
        } else if (i == 2) {
            Intrinsics.checkNotNull(queueError);
            interstitialQueueViewModel.handleQueueErrorScreen(queueError);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(InterstitialQueueViewModel interstitialQueueViewModel, Boolean bool) {
        if (bool.booleanValue() && interstitialQueueViewModel.requestQueueAction.getValue() == Action.LEAVING_QUEUE) {
            interstitialQueueViewModel.dismissLeavingQueueLoader();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$3(InterstitialQueueViewModel interstitialQueueViewModel, WorkgroupManager.QueueStatus queueStatus) {
        if (queueStatus != null) {
            interstitialQueueViewModel.position = queueStatus.getPosition();
            interstitialQueueViewModel._queueStatusLiveData.setValue(queueStatus);
            interstitialQueueViewModel._rejoinQueueCopyEnabledLiveData.setValue(Boolean.valueOf(queueStatus.getStatus() == WorkgroupManager.QueueStatus.Status.RE_ADDED_QUEUE || queueStatus.getStatus() == WorkgroupManager.QueueStatus.Status.RE_ADDED_UPDATED_QUEUE));
            if (interstitialQueueViewModel.requestQueueAction.getValue() == Action.JOINING_QUEUE) {
                LogInstrumentation.d("InterstitialViewModel", "queueStatus -- JOINING_QUEUE");
                interstitialQueueViewModel.dismissJoiningQueueLoader();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$4(InterstitialQueueViewModel interstitialQueueViewModel, Action action) {
        int i = action == null ? -1 : WhenMappings.$EnumSwitchMapping$1[action.ordinal()];
        if (i == 1) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(interstitialQueueViewModel), Dispatchers.getIO(), null, new InterstitialQueueViewModel$4$1(interstitialQueueViewModel, null), 2, null);
        } else if (i == 2) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(interstitialQueueViewModel), Dispatchers.getIO(), null, new InterstitialQueueViewModel$4$2(interstitialQueueViewModel, null), 2, null);
        } else {
            Unit unit = Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$updateWorkgroupTitle$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: InterstitialQueueViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$updateWorkgroupTitle$1", f = "InterstitialQueueViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C13351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C13351(Continuation<? super C13351> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InterstitialQueueViewModel.this.new C13351(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                InterstitialQueueViewModel.this._workgroupTitle.postValue(InterstitialQueueViewModel.this.getDeskSelectionRepository().getWorkGroupName(InterstitialQueueViewModel.this.getWorkGroupId()));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void updateWorkgroupTitle() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C13351(null), 3, null);
    }

    public final void observerChatStatus() {
        this._chatRoomIdLiveData.addSource(this.workgroupManager.getChatStatusLiveDataByWorkgroupId(this.workGroupId), new InterstitialQueueViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return InterstitialQueueViewModel.observerChatStatus$lambda$7(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observerChatStatus$lambda$7(InterstitialQueueViewModel interstitialQueueViewModel, Boolean bool) {
        if (bool != null) {
            if (!bool.booleanValue()) {
                bool = null;
            }
            if (bool != null) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(interstitialQueueViewModel), Dispatchers.getIO(), null, new InterstitialQueueViewModel$observerChatStatus$1$2$1(interstitialQueueViewModel, null), 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    private final void dismissJoiningQueueLoader() {
        this._showQueueJoiningLoadingView.setValue(Boolean.FALSE);
    }

    private final void dismissLeavingQueueLoader() {
        this._showLeavingQueueLoadingView.setValue(Boolean.FALSE);
    }

    private final void handleQueueErrorScreen(WorkgroupManager.QueueError error) {
        LogInstrumentation.d("InterstitialViewModel", "handleQueueErrorScreen");
        int i = WhenMappings.$EnumSwitchMapping$0[error.ordinal()];
        if (i == 1) {
            LogInstrumentation.d("InterstitialViewModel", "JOIN_QUEUE_ERROR");
            MutableLiveData<Boolean> mutableLiveData = this._leavingQueueErrorCopyLiveData;
            Boolean bool = Boolean.TRUE;
            mutableLiveData.setValue(bool);
            this._showLeavingQueueContent.setValue(bool);
            this.chatAnalytics.trackChatQueueErrorState();
            return;
        }
        if (i != 2) {
            return;
        }
        LogInstrumentation.d("InterstitialViewModel", "REJOIN_ERROR");
        this._showInterstitialQueueContent.setValue(Boolean.FALSE);
        MutableLiveData<Boolean> mutableLiveData2 = this._leavingQueueErrorCopyLiveData;
        Boolean bool2 = Boolean.TRUE;
        mutableLiveData2.setValue(bool2);
        this._showLeavingQueueContent.setValue(bool2);
    }

    private final void handleQueueContentScreen() {
        LogInstrumentation.d("InterstitialViewModel", "handleQueueContentScreen");
        Action value = this.requestQueueAction.getValue();
        int i = value == null ? -1 : WhenMappings.$EnumSwitchMapping$1[value.ordinal()];
        if (i == 1) {
            LogInstrumentation.d("InterstitialViewModel", " JOINING_QUEUE");
            this._showInterstitialQueueContent.setValue(Boolean.TRUE);
        } else {
            if (i != 2) {
                return;
            }
            LogInstrumentation.d("InterstitialViewModel", " LEAVING_QUEUE");
            this._leavingQueueErrorCopyLiveData.setValue(Boolean.FALSE);
            this._showLeavingQueueContent.setValue(Boolean.TRUE);
            this.chatAnalytics.trackChatLeftQueueState();
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$startQueueJoining$1, reason: invalid class name */
    /* JADX INFO: compiled from: InterstitialQueueViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$startQueueJoining$1", f = "InterstitialQueueViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return InterstitialQueueViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (InterstitialQueueViewModel.this.workgroupManager.isWorkGroupInQueue(InterstitialQueueViewModel.this.getWorkGroupId())) {
                    InterstitialQueueViewModel.this.requestQueueAction.postValue(Action.JOINING_QUEUE);
                } else {
                    InterstitialQueueViewModel.this._showQueueJoiningLoadingView.postValue(Boxing.boxBoolean(true));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void startQueueJoining() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(null), 2, null);
    }

    public final void queueLoadingViewAnimationEnded() {
        LogInstrumentation.d("InterstitialViewModel", "queueLoadingViewAnimationEnded");
        WorkgroupManager.QueueError value = this.workgroupManager.getJoinQueueErrorLiveData().getValue();
        if (value != null) {
            if (value == WorkgroupManager.QueueError.NONE_ERROR) {
                value = null;
            }
            if (value != null) {
                handleQueueErrorScreen(value);
                return;
            }
        }
        handleQueueContentScreen();
    }

    public final void joinButtonClicked() {
        this._showLeavingQueueContent.setValue(Boolean.FALSE);
        this._showQueueJoiningLoadingView.setValue(Boolean.TRUE);
        this.chatAnalytics.trackRejoinChatAction();
        this.isRejoinButtonAction = true;
    }

    public final void leaveQueueButtonClicked() {
        this._showLeavingQueuePrompt.setValue(Boolean.TRUE);
        this._showLeavingQueuePrompt.setValue(Boolean.FALSE);
        this.chatAnalytics.trackQueueRemoveMeAction();
    }

    public final void positiveLeavingQueueQuestionResponse() {
        this._showInterstitialQueueContent.setValue(Boolean.FALSE);
        this._showLeavingQueueLoadingView.setValue(Boolean.TRUE);
        this.chatAnalytics.trackQueueRemoveMeConfirmationAction(String.valueOf(this.position));
    }

    public final void requestQueueJoining() {
        this.requestQueueAction.setValue(Action.JOINING_QUEUE);
    }

    public final void requestQueueLeaving() {
        this.requestQueueAction.setValue(Action.LEAVING_QUEUE);
    }

    public final void resetQueueFlowRequest() {
        this.requestQueueAction.setValue(Action.NONE);
    }

    @Override // androidx.lifecycle.ViewModel
    protected void onCleared() {
        super.onCleared();
        this.workgroupManager.resetValues();
    }

    public final void trackChatQueueJoinAction() {
        if (this.isRejoinButtonAction) {
            String value = this._workgroupTitle.getValue();
            if (value != null) {
                this.chatAnalytics.trackChatQueueReJoinedAction(StringsKt.replace$default(value, " ", "", false, 4, (Object) null), String.valueOf(this.position));
            }
            this.isRejoinButtonAction = false;
            return;
        }
        String value2 = this._workgroupTitle.getValue();
        if (value2 != null) {
            this.chatAnalytics.trackChatQueueJoinedAction(StringsKt.replace$default(value2, " ", "", false, 4, (Object) null), String.valueOf(this.position));
        }
    }

    public final void trackQueueReturnInboxAction() {
        this.chatAnalytics.trackQueueReturnInboxAction();
    }

    public final void trackChatEnterQueueLoadingState() {
        this.chatAnalytics.trackChatEnterQueueLoadingState();
    }

    public final void trackChatLeaveQueueLoadingState() {
        this.chatAnalytics.trackChatLeaveQueueLoadingState();
    }

    public final void trackQueueRemoveMeDeclineAction() {
        this.chatAnalytics.trackQueueRemoveMeDeclineAction();
    }

    public final void trackChatQueueState() {
        this.chatAnalytics.trackChatQueueState();
    }

    public final void trackChatQueueReAddedAction() {
        String value = this._workgroupTitle.getValue();
        if (value != null) {
            this.chatAnalytics.trackChatQueueReJoinedAction(StringsKt.replace$default(value, " ", "", false, 4, (Object) null), String.valueOf(this.position));
        }
    }

    public final void trackChatQueueReAddedAutomaticallyAction() {
        this.chatAnalytics.trackRejoinChatQueueAutomaticallyAction();
    }

    public final void trackGuestServicesContactsListEvent() {
        this.chatNewRelicAnalytics.trackGuestServicesContactsListEvent();
    }

    public final void trackGuestRejoinedQueueEvent() {
        this.chatNewRelicAnalytics.trackGuestRejoinedQueueEvent();
    }

    public final void trackJoinQueueEvent() {
        this.chatNewRelicAnalytics.trackJoinQueueEvent();
    }
}
