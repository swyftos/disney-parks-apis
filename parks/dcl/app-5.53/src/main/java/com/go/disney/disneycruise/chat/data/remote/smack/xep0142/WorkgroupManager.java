package com.go.disney.disneycruise.chat.data.remote.smack.xep0142;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatConversation;
import com.go.disney.disneycruise.chat.data.database.entities.WorkgroupQueue;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.chat.utils.ChatUtils;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPConnection;
import org.jivesoftware.smack.XMPPException;
import org.jivesoftware.smackx.workgroup.WorkgroupInvitation;
import org.jxmpp.jid.EntityBareJid;
import org.jxmpp.jid.Jid;
import org.jxmpp.jid.impl.JidCreate;

/* JADX INFO: compiled from: WorkgroupManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 w2\u00020\u00012\u00020\u0002:\u0004wxyzB9\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0013¢\u0006\u0004\b\u001e\u0010\u0017J\u0017\u0010!\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010\u0017J\r\u0010$\u001a\u00020\u0013¢\u0006\u0004\b$\u0010\u0017J\u0015\u0010%\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b%\u0010&J\u0015\u0010'\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b'\u0010&J\u001f\u0010*\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b,\u0010\u0015J\u001f\u0010/\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b/\u00100J\u0017\u00101\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b1\u0010\u0015J\u0017\u00102\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b2\u0010\u0015J\u0019\u00103\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b3\u0010\u0015J\u0019\u00105\u001a\u00020\u00132\b\b\u0002\u00104\u001a\u00020\u0011H\u0002¢\u0006\u0004\b5\u0010\u0015J\u000f\u00106\u001a\u00020\u0019H\u0002¢\u0006\u0004\b6\u00107J)\u00109\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(2\b\b\u0002\u00108\u001a\u00020\u0019H\u0002¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b;\u0010\u0015J\u0019\u0010<\u001a\u0004\u0018\u00010(2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b<\u0010=J#\u0010?\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110>2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b?\u0010@J\u0017\u0010B\u001a\u00020A2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0013H\u0002¢\u0006\u0004\bD\u0010\u0017J\u000f\u0010E\u001a\u00020\u0013H\u0002¢\u0006\u0004\bE\u0010\u0017J\u0017\u0010F\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bF\u0010\u0015J\u001f\u0010G\u001a\u00020A2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\bG\u0010HJ\u0017\u0010I\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bI\u0010&J\u0017\u0010J\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bJ\u0010&J\u0017\u0010K\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bK\u0010&J\u0017\u0010L\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\bL\u0010&J+\u0010O\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010M\u001a\u00020\u00192\b\b\u0002\u0010N\u001a\u00020(H\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010Q\u001a\u00020\u0013H\u0002¢\u0006\u0004\bQ\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010RR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010SR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010TR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010UR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010VR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010WR\u0016\u0010 \u001a\u00020\u001f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010XR\u0016\u0010Z\u001a\u00020Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u001a\u0010`\u001a\b\u0012\u0004\u0012\u00020\\0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020\u00190_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010aR\u001c\u0010d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010aR\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020\\0\u00188\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001d\u0010i\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006¢\u0006\f\n\u0004\bi\u0010f\u001a\u0004\bj\u0010hR\u001f\u0010k\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010c0\u00188\u0006¢\u0006\f\n\u0004\bk\u0010f\u001a\u0004\bl\u0010hR$\u0010m\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bm\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010\u0015R\u0016\u0010s\u001a\u00020r8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010u\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006{"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager;", "", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusListener;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "smackConfigValues", "Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;", "workgroupQueueRepository", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusManager;", "workgroupStatusManager", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "contactRepository", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "chatAnalytics", "<init>", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusManager;Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;)V", "", "workgroupId", "", "requestToJoinQueue", "(Ljava/lang/String;)V", "departQueue", "()V", "Landroidx/lifecycle/LiveData;", "", "getChatStatusLiveDataByWorkgroupId", "(Ljava/lang/String;)Landroidx/lifecycle/LiveData;", "getChatIdByWorkGroupId", "(Ljava/lang/String;)Ljava/lang/String;", "resetValues", "Lorg/jivesoftware/smack/XMPPConnection;", "connection", "setXmppConnection", "(Lorg/jivesoftware/smack/XMPPConnection;)V", "shutdown", "rejoinWorkgroups", "isWorkGroupInQueue", "(Ljava/lang/String;)Z", "isWorkGroupRejoined", "", "position", "workgroupStatusUpdate", "(Ljava/lang/String;I)V", "workgroupDeparted", "Lorg/jivesoftware/smackx/workgroup/WorkgroupInvitation;", "invitation", "workgroupInvitationReceived", "(Ljava/lang/String;Lorg/jivesoftware/smackx/workgroup/WorkgroupInvitation;)V", "workgroupIsNotInQueue", "notifyInQueueState", "handleJoinQueueConnectivityError", "errorMessage", "handleDepartQueueError", "connectionIsInitialized", "()Z", "rejoined", "updateWorkgroupQueue", "(Ljava/lang/String;IZ)V", "deleteWorkgroupQueue", "getCurrentPosition", "(Ljava/lang/String;)Ljava/lang/Integer;", "", "buildJoinQueueMetadata", "(Lcom/go/disney/disneycruise/cache/GuestData;)Ljava/util/Map;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus$Status;", "getCurrentQueueStatus", "(Ljava/lang/String;)Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus$Status;", "initWorkgroupStatusManager", "initWorkgroupSessions", "requestToQueueStatus", "getQueueStatus", "(Ljava/lang/String;I)Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus$Status;", "isRejoinInProgress", "isDepartInProgress", "isGetStatusInProgress", "isWorkgroupWithAgentActive", "isRejoinProcess", "retries", "requestToJoinQueueWithRetries", "(Ljava/lang/String;ZI)V", "trackDisconnectedIfIsInAQueue", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupStatusManager;", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "Lorg/jivesoftware/smack/XMPPConnection;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$WorkgroupRequest;", "requestState", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$WorkgroupRequest;", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueError;", "currentErrorState", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueError;", "Landroidx/lifecycle/MutableLiveData;", "_joinQueueErrorLiveData", "Landroidx/lifecycle/MutableLiveData;", "_departedQueueLiveData", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus;", "_queueStatusLiveData", "joinQueueErrorLiveData", "Landroidx/lifecycle/LiveData;", "getJoinQueueErrorLiveData", "()Landroidx/lifecycle/LiveData;", "departedQueueLiveData", "getDepartedQueueLiveData", "queueStatusLiveData", "getQueueStatusLiveData", "currentWorkgroupId", "Ljava/lang/String;", "getCurrentWorkgroupId", "()Ljava/lang/String;", "setCurrentWorkgroupId", "Lorg/jxmpp/jid/Jid;", "userJid", "Lorg/jxmpp/jid/Jid;", "connected", "Z", "Companion", "QueueError", "WorkgroupRequest", "QueueStatus", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@Instrumented
@SourceDebugExtension({"SMAP\nWorkgroupManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkgroupManager.kt\ncom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"})
public final class WorkgroupManager implements WorkgroupStatusListener {
    private static final String DEBUG_TAG = "smack-" + WorkgroupManager.class.getSimpleName();
    private final MutableLiveData<Boolean> _departedQueueLiveData;
    private final MutableLiveData<QueueError> _joinQueueErrorLiveData;
    private final MutableLiveData<QueueStatus> _queueStatusLiveData;
    private final ChatMetricsAnalytics chatAnalytics;
    private boolean connected;
    private XMPPConnection connection;
    private final ContactRepository contactRepository;
    private QueueError currentErrorState;
    private String currentWorkgroupId;
    private final LiveData<Boolean> departedQueueLiveData;
    private final GuestData guestData;
    private final LiveData<QueueError> joinQueueErrorLiveData;
    private final LiveData<QueueStatus> queueStatusLiveData;
    private WorkgroupRequest requestState;
    private final SmackConfigValues smackConfigValues;
    private Jid userJid;
    private final WorkgroupQueueRepository workgroupQueueRepository;
    private final WorkgroupStatusManager workgroupStatusManager;

    /* JADX INFO: compiled from: WorkgroupManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueError;", "", "<init>", "(Ljava/lang/String;I)V", "JOIN_QUEUE_ERROR", "REJOIN_ERROR", "NONE_ERROR", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum QueueError {
        JOIN_QUEUE_ERROR,
        REJOIN_ERROR,
        NONE_ERROR;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    /* JADX INFO: compiled from: WorkgroupManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$WorkgroupRequest;", "", "<init>", "(Ljava/lang/String;I)V", "DEPART", "REJOIN", "GET_STATUS", "NONE", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public enum WorkgroupRequest {
        DEPART,
        REJOIN,
        GET_STATUS,
        NONE;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    }

    @Inject
    public WorkgroupManager(SmackConfigValues smackConfigValues, WorkgroupQueueRepository workgroupQueueRepository, WorkgroupStatusManager workgroupStatusManager, ContactRepository contactRepository, GuestData guestData, ChatMetricsAnalytics chatMetricsAnalytics) {
        Intrinsics.checkNotNullParameter(smackConfigValues, "smackConfigValues");
        Intrinsics.checkNotNullParameter(workgroupQueueRepository, "workgroupQueueRepository");
        Intrinsics.checkNotNullParameter(workgroupStatusManager, "workgroupStatusManager");
        Intrinsics.checkNotNullParameter(contactRepository, "contactRepository");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatAnalytics");
        this.smackConfigValues = smackConfigValues;
        this.workgroupQueueRepository = workgroupQueueRepository;
        this.workgroupStatusManager = workgroupStatusManager;
        this.contactRepository = contactRepository;
        this.guestData = guestData;
        this.chatAnalytics = chatMetricsAnalytics;
        this.requestState = WorkgroupRequest.NONE;
        this.currentErrorState = QueueError.NONE_ERROR;
        MutableLiveData<QueueError> mutableLiveData = new MutableLiveData<>();
        this._joinQueueErrorLiveData = mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this._departedQueueLiveData = mutableLiveData2;
        MutableLiveData<QueueStatus> mutableLiveData3 = new MutableLiveData<>();
        this._queueStatusLiveData = mutableLiveData3;
        this.joinQueueErrorLiveData = mutableLiveData;
        this.departedQueueLiveData = mutableLiveData2;
        this.queueStatusLiveData = mutableLiveData3;
    }

    public final LiveData<QueueError> getJoinQueueErrorLiveData() {
        return this.joinQueueErrorLiveData;
    }

    public final LiveData<Boolean> getDepartedQueueLiveData() {
        return this.departedQueueLiveData;
    }

    public final LiveData<QueueStatus> getQueueStatusLiveData() {
        return this.queueStatusLiveData;
    }

    public final String getCurrentWorkgroupId() {
        return this.currentWorkgroupId;
    }

    public final void setCurrentWorkgroupId(String str) {
        this.currentWorkgroupId = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException */
    public final void requestToJoinQueue(String workgroupId) throws InterruptedException {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        MutableLiveData<QueueError> mutableLiveData = this._joinQueueErrorLiveData;
        QueueError queueError = QueueError.NONE_ERROR;
        mutableLiveData.postValue(queueError);
        if (connectionIsInitialized()) {
            try {
                if (isWorkGroupInQueue(workgroupId) && this.currentErrorState == queueError) {
                    Integer currentPosition = getCurrentPosition(workgroupId);
                    LogInstrumentation.d(DEBUG_TAG, "The user is already in queue in position " + currentPosition);
                    if (currentPosition != null) {
                        int iIntValue = currentPosition.intValue();
                        this.currentErrorState = queueError;
                        this._queueStatusLiveData.postValue(new QueueStatus(getCurrentQueueStatus(workgroupId), iIntValue));
                        return;
                    }
                    QueueError queueError2 = QueueError.JOIN_QUEUE_ERROR;
                    this.currentErrorState = queueError2;
                    this._joinQueueErrorLiveData.postValue(queueError2);
                    return;
                }
                LogInstrumentation.e(DEBUG_TAG, "joinQueue executing " + workgroupId);
                EntityBareJid entityBareJidFrom = JidCreate.from(workgroupId);
                Map<String, String> mapBuildJoinQueueMetadata = buildJoinQueueMetadata(this.guestData);
                WorkgroupStatusManager workgroupStatusManager = this.workgroupStatusManager;
                Jid jid = this.userJid;
                if (jid == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userJid");
                    jid = null;
                }
                Intrinsics.checkNotNull(entityBareJidFrom, "null cannot be cast to non-null type org.jxmpp.jid.EntityBareJid");
                workgroupStatusManager.requestJoinQueue(jid, entityBareJidFrom, mapBuildJoinQueueMetadata);
                return;
            } catch (XMPPException e) {
                LogInstrumentation.e(DEBUG_TAG, "There was an exception joining chat queue. " + e.getMessage());
                handleJoinQueueConnectivityError(this.currentWorkgroupId);
                return;
            } catch (SmackException e2) {
                LogInstrumentation.e(DEBUG_TAG, "There was an exception joining chat queue. " + e2.getMessage());
                handleJoinQueueConnectivityError(this.currentWorkgroupId);
                return;
            }
        }
        LogInstrumentation.e(DEBUG_TAG, "Connection is not Initialized can't joining chat queue.");
        handleJoinQueueConnectivityError(this.currentWorkgroupId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    public final void departQueue() throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        this._joinQueueErrorLiveData.postValue(QueueError.NONE_ERROR);
        if (connectionIsInitialized()) {
            try {
                String str = this.currentWorkgroupId;
                if (str != null) {
                    if (isWorkGroupInQueue(str)) {
                        this.requestState = WorkgroupRequest.DEPART;
                        LogInstrumentation.e(DEBUG_TAG, "departQueue executing " + str);
                        EntityBareJid entityBareJidFrom = JidCreate.from(str);
                        WorkgroupStatusManager workgroupStatusManager = this.workgroupStatusManager;
                        Intrinsics.checkNotNull(entityBareJidFrom, "null cannot be cast to non-null type org.jxmpp.jid.EntityBareJid");
                        workgroupStatusManager.departQueue(entityBareJidFrom);
                    } else {
                        QueueError queueError = QueueError.JOIN_QUEUE_ERROR;
                        this.currentErrorState = queueError;
                        this._joinQueueErrorLiveData.postValue(queueError);
                    }
                    Unit unit = Unit.INSTANCE;
                    return;
                }
                return;
            } catch (SmackException e) {
                LogInstrumentation.e(DEBUG_TAG, "There was an exception leaving chat queue. " + e.getMessage());
                handleDepartQueueError$default(this, null, 1, null);
                Unit unit2 = Unit.INSTANCE;
                return;
            } catch (XMPPException e2) {
                LogInstrumentation.e(DEBUG_TAG, "There was an exception leaving chat queue. " + e2.getMessage());
                handleDepartQueueError(String.valueOf(e2.getMessage()));
                Unit unit3 = Unit.INSTANCE;
                return;
            }
        }
        LogInstrumentation.e(DEBUG_TAG, "Connection is not Initialized can't leaving chat queue.");
        if (this.currentWorkgroupId != null) {
            this.currentErrorState = QueueError.JOIN_QUEUE_ERROR;
        }
        this._joinQueueErrorLiveData.postValue(QueueError.JOIN_QUEUE_ERROR);
    }

    public final LiveData<Boolean> getChatStatusLiveDataByWorkgroupId(String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        LiveData<Boolean> chatConversationStatusLiveDataByWorkgroupId = this.contactRepository.getChatConversationStatusLiveDataByWorkgroupId(workgroupId);
        Intrinsics.checkNotNullExpressionValue(chatConversationStatusLiveDataByWorkgroupId, "getChatConversationStatu…iveDataByWorkgroupId(...)");
        return chatConversationStatusLiveDataByWorkgroupId;
    }

    public final String getChatIdByWorkGroupId(String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        String chatId = this.contactRepository.getConversationByWorkgroupId(workgroupId).getChatId();
        Intrinsics.checkNotNullExpressionValue(chatId, "getChatId(...)");
        return chatId;
    }

    private final void notifyInQueueState(String workgroupId) {
        Integer currentPosition = getCurrentPosition(workgroupId);
        if (currentPosition != null) {
            int iIntValue = currentPosition.intValue();
            LogInstrumentation.d(DEBUG_TAG, "Connectivity Error - The user is already in queue in position " + currentPosition);
            this._queueStatusLiveData.postValue(new QueueStatus(getCurrentQueueStatus(workgroupId), iIntValue));
        }
    }

    private final void handleJoinQueueConnectivityError(String workgroupId) {
        if (workgroupId != null) {
            if (isWorkGroupInQueue(workgroupId) && this.currentErrorState == QueueError.NONE_ERROR) {
                notifyInQueueState(workgroupId);
                return;
            }
            QueueError queueError = QueueError.JOIN_QUEUE_ERROR;
            this.currentErrorState = queueError;
            this._joinQueueErrorLiveData.postValue(queueError);
        }
    }

    static /* synthetic */ void handleDepartQueueError$default(WorkgroupManager workgroupManager, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        workgroupManager.handleDepartQueueError(str);
    }

    private final void handleDepartQueueError(String errorMessage) {
        String str = this.currentWorkgroupId;
        if (str != null) {
            if (StringsKt.contains$default(errorMessage, "XMPPError: item-not-found - cancel", false, 2, (Object) null)) {
                deleteWorkgroupQueue(str);
                this.currentErrorState = QueueError.NONE_ERROR;
                this._departedQueueLiveData.postValue(Boolean.TRUE);
                return;
            } else {
                QueueError queueError = QueueError.JOIN_QUEUE_ERROR;
                this.currentErrorState = queueError;
                this._joinQueueErrorLiveData.postValue(queueError);
                return;
            }
        }
        this._joinQueueErrorLiveData.postValue(QueueError.JOIN_QUEUE_ERROR);
    }

    private final boolean connectionIsInitialized() {
        XMPPConnection xMPPConnection = this.connection;
        if (xMPPConnection == null) {
            return false;
        }
        if (xMPPConnection == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connection");
            xMPPConnection = null;
        }
        return xMPPConnection.isAuthenticated();
    }

    public final void resetValues() {
        LogInstrumentation.d(DEBUG_TAG, "reset values");
        this.currentWorkgroupId = null;
        this.requestState = WorkgroupRequest.NONE;
        QueueError queueError = QueueError.NONE_ERROR;
        this.currentErrorState = queueError;
        this._joinQueueErrorLiveData.setValue(queueError);
        this._queueStatusLiveData.postValue((Object) null);
        this._departedQueueLiveData.postValue(Boolean.FALSE);
    }

    public void setXmppConnection(XMPPConnection connection) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        this.connection = connection;
        LogInstrumentation.d(DEBUG_TAG, "setXmppConnection.");
        initWorkgroupStatusManager();
        this.userJid = JidCreate.from(this.smackConfigValues.getUserJid());
        this.connected = true;
    }

    public void shutdown() {
        this.workgroupStatusManager.removeSyncStanzaListener();
        if (this.connected) {
            trackDisconnectedIfIsInAQueue();
            this.connected = false;
        }
    }

    public final void rejoinWorkgroups() {
        initWorkgroupSessions();
    }

    private final void updateWorkgroupQueue(String workgroupId, int position, boolean rejoined) {
        this.workgroupQueueRepository.saveWorkgroupQueue(new WorkgroupQueue(workgroupId, position, rejoined));
    }

    private final void deleteWorkgroupQueue(String workgroupId) {
        this.workgroupQueueRepository.deleteWorkgroupQueue(workgroupId);
    }

    public final boolean isWorkGroupInQueue(String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        return this.workgroupQueueRepository.isWorkGroupInQueue(workgroupId);
    }

    public final boolean isWorkGroupRejoined(String workgroupId) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        return this.workgroupQueueRepository.isWorkGroupRejoined(workgroupId);
    }

    private final Integer getCurrentPosition(String workgroupId) {
        return this.workgroupQueueRepository.getCurrentPosition(workgroupId);
    }

    private final Map<String, String> buildJoinQueueMetadata(GuestData guestData) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("first", guestData.getFirstName()), TuplesKt.to("last", guestData.getLastName()), TuplesKt.to("stateroom", String.valueOf(guestData.getStateroom()))});
    }

    private final QueueStatus.Status getCurrentQueueStatus(String workgroupId) {
        if (isRejoinInProgress(workgroupId)) {
            return QueueStatus.Status.RE_ADDED_QUEUE;
        }
        return isWorkGroupRejoined(workgroupId) ? QueueStatus.Status.RE_ADDED_UPDATED_QUEUE : QueueStatus.Status.KEPT_QUEUE;
    }

    /* JADX INFO: compiled from: WorkgroupManager.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\fB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus;", "", "status", "Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus$Status;", "position", "", "<init>", "(Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus$Status;I)V", "getStatus", "()Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus$Status;", "getPosition", "()I", "Status", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class QueueStatus {
        private final int position;
        private final Status status;

        /* JADX INFO: compiled from: WorkgroupManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$QueueStatus$Status;", "", "<init>", "(Ljava/lang/String;I)V", "JOINED_QUEUE", "UPDATED_QUEUE", "KEPT_QUEUE", "RE_ADDED_QUEUE", "RE_ADDED_UPDATED_QUEUE", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
        public enum Status {
            JOINED_QUEUE,
            UPDATED_QUEUE,
            KEPT_QUEUE,
            RE_ADDED_QUEUE,
            RE_ADDED_UPDATED_QUEUE;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        }

        public QueueStatus(Status status, int i) {
            Intrinsics.checkNotNullParameter(status, "status");
            this.status = status;
            this.position = i;
        }

        public final int getPosition() {
            return this.position;
        }

        public final Status getStatus() {
            return this.status;
        }
    }

    private final void initWorkgroupStatusManager() {
        WorkgroupStatusManager workgroupStatusManager = this.workgroupStatusManager;
        XMPPConnection xMPPConnection = this.connection;
        if (xMPPConnection == null) {
            Intrinsics.throwUninitializedPropertyAccessException("connection");
            xMPPConnection = null;
        }
        workgroupStatusManager.setConnection(xMPPConnection);
        this.workgroupStatusManager.setListener(this);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager$initWorkgroupSessions$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkgroupManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager$initWorkgroupSessions$1", f = "WorkgroupManager.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    @SourceDebugExtension({"SMAP\nWorkgroupManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkgroupManager.kt\ncom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$initWorkgroupSessions$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,416:1\n1#2:417\n1863#3,2:418\n*S KotlinDebug\n*F\n+ 1 WorkgroupManager.kt\ncom/go/disney/disneycruise/chat/data/remote/smack/xep0142/WorkgroupManager$initWorkgroupSessions$1\n*L\n278#1:418,2\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkgroupManager.this.new AnonymousClass1(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
        /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
        public final Object invokeSuspend(Object obj) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WorkgroupQueueRepository workgroupQueueRepository = WorkgroupManager.this.workgroupQueueRepository;
                this.label = 1;
                obj = workgroupQueueRepository.getWorkgroupQueueList(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.util.ArrayList<com.go.disney.disneycruise.chat.data.database.entities.WorkgroupQueue>");
            ArrayList arrayList = (ArrayList) obj;
            LogInstrumentation.d(WorkgroupManager.DEBUG_TAG, "Init WS. Workgroup List " + arrayList.size());
            String currentWorkgroupId = WorkgroupManager.this.getCurrentWorkgroupId();
            if (currentWorkgroupId != null) {
                Object obj2 = null;
                if (!WorkgroupManager.this.isWorkGroupInQueue(currentWorkgroupId)) {
                    currentWorkgroupId = null;
                }
                if (currentWorkgroupId != null) {
                    WorkgroupManager workgroupManager = WorkgroupManager.this;
                    for (Object obj3 : arrayList) {
                        if (Intrinsics.areEqual(((WorkgroupQueue) obj3).getWorkgroupId(), currentWorkgroupId)) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    WorkgroupQueue workgroupQueue = (WorkgroupQueue) obj2;
                    if (workgroupQueue != null) {
                        Boxing.boxBoolean(arrayList.remove(workgroupQueue));
                    }
                    if (workgroupManager.requestState == WorkgroupRequest.DEPART) {
                        LogInstrumentation.d(WorkgroupManager.DEBUG_TAG, "Depart " + workgroupManager.getCurrentWorkgroupId());
                        workgroupManager.departQueue();
                    } else {
                        LogInstrumentation.d(WorkgroupManager.DEBUG_TAG, "RequestStatus " + workgroupManager.getCurrentWorkgroupId());
                        workgroupManager.requestState = WorkgroupRequest.GET_STATUS;
                        workgroupManager.requestToQueueStatus(currentWorkgroupId);
                    }
                }
            }
            LogInstrumentation.d(WorkgroupManager.DEBUG_TAG, "get status InQueue Workgroup List " + arrayList.size());
            WorkgroupManager workgroupManager2 = WorkgroupManager.this;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                workgroupManager2.requestToQueueStatus(((WorkgroupQueue) it.next()).getWorkgroupId());
            }
            return Unit.INSTANCE;
        }
    }

    private final void initWorkgroupSessions() {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestToQueueStatus(String workgroupId) {
        LogInstrumentation.d(DEBUG_TAG, "executing requestToQueueStatus " + workgroupId);
        EntityBareJid entityBareJidFrom = JidCreate.from(workgroupId);
        WorkgroupStatusManager workgroupStatusManager = this.workgroupStatusManager;
        Intrinsics.checkNotNull(entityBareJidFrom, "null cannot be cast to non-null type org.jxmpp.jid.EntityBareJid");
        workgroupStatusManager.requestWorkgroupStatus(entityBareJidFrom);
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupStatusListener
    public void workgroupStatusUpdate(String workgroupId, int position) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        LogInstrumentation.d(DEBUG_TAG, "workgroupStatusUpdate: Update " + workgroupId + ", position " + position);
        String deskName = ChatUtils.getDeskName(workgroupId);
        Long queuePositionTimestamp = this.chatAnalytics.getQueuePositionTimestamp(deskName);
        if (queuePositionTimestamp == null || queuePositionTimestamp.longValue() != 0) {
            ChatMetricsAnalytics chatMetricsAnalytics = this.chatAnalytics;
            long time = OnBoardDateUtils.getCurrentDate().getTime();
            Long queuePositionTimestamp2 = this.chatAnalytics.getQueuePositionTimestamp(deskName);
            Intrinsics.checkNotNullExpressionValue(queuePositionTimestamp2, "getQueuePositionTimestamp(...)");
            chatMetricsAnalytics.updateQueuePositionTimestamp(deskName, time - queuePositionTimestamp2.longValue());
        }
        ChatMetricsAnalytics chatMetricsAnalytics2 = this.chatAnalytics;
        chatMetricsAnalytics2.trackQueuePositionEvent(position, (int) (chatMetricsAnalytics2.getQueuePositionTimestamp(deskName).longValue() / ((long) 1000)), deskName);
        this.chatAnalytics.updateQueuePositionTimestamp(deskName, OnBoardDateUtils.getCurrentDate().getTime());
        QueueStatus.Status queueStatus = getQueueStatus(workgroupId, position);
        String str = this.currentWorkgroupId;
        if (str != null) {
            if (!Intrinsics.areEqual(str, workgroupId)) {
                str = null;
            }
            if (str != null) {
                this.currentErrorState = QueueError.NONE_ERROR;
                this._queueStatusLiveData.postValue(new QueueStatus(queueStatus, position));
            }
        }
        updateWorkgroupQueue(workgroupId, position, queueStatus == QueueStatus.Status.RE_ADDED_QUEUE || queueStatus == QueueStatus.Status.RE_ADDED_UPDATED_QUEUE);
    }

    private final QueueStatus.Status getQueueStatus(String workgroupId, int position) {
        Integer currentPosition = getCurrentPosition(workgroupId);
        if (isRejoinInProgress(workgroupId) || isWorkGroupRejoined(workgroupId)) {
            this.requestState = WorkgroupRequest.NONE;
            if (isRejoinInProgress(workgroupId)) {
                return QueueStatus.Status.RE_ADDED_QUEUE;
            }
            return isWorkGroupRejoined(workgroupId) ? QueueStatus.Status.RE_ADDED_UPDATED_QUEUE : QueueStatus.Status.RE_ADDED_QUEUE;
        }
        if (currentPosition != null && isWorkGroupInQueue(workgroupId)) {
            if (currentPosition.intValue() == position) {
                return QueueStatus.Status.KEPT_QUEUE;
            }
            return currentPosition.intValue() > position ? QueueStatus.Status.UPDATED_QUEUE : QueueStatus.Status.JOINED_QUEUE;
        }
        return QueueStatus.Status.JOINED_QUEUE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException */
    @Override // com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupStatusListener
    public void workgroupDeparted(String workgroupId) throws SmackException, InterruptedException {
        WorkgroupManager workgroupManager;
        String str;
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        this.chatAnalytics.updateQueuePositionTimestamp(ChatUtils.getDeskName(workgroupId), 0L);
        if (isDepartInProgress(workgroupId) && isWorkGroupInQueue(workgroupId)) {
            LogInstrumentation.d(DEBUG_TAG, "User has departed queue. " + workgroupId);
            this.chatAnalytics.trackGuestRemoveFromQueueEvent();
            String str2 = this.currentWorkgroupId;
            if (str2 != null) {
                if (!Intrinsics.areEqual(str2, workgroupId)) {
                    str2 = null;
                }
                if (str2 != null) {
                    this.currentErrorState = QueueError.NONE_ERROR;
                    this._departedQueueLiveData.postValue(Boolean.TRUE);
                }
            }
            deleteWorkgroupQueue(workgroupId);
            workgroupManager = this;
            str = workgroupId;
        } else {
            this.requestState = WorkgroupRequest.REJOIN;
            workgroupManager = this;
            str = workgroupId;
            requestToJoinQueueWithRetries$default(workgroupManager, str, false, 0, 6, null);
        }
        if (workgroupManager.isDepartInProgress(str)) {
            workgroupManager.requestState = WorkgroupRequest.NONE;
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupStatusListener
    public void workgroupInvitationReceived(String workgroupId, WorkgroupInvitation invitation) {
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        Intrinsics.checkNotNullParameter(invitation, "invitation");
        LogInstrumentation.d(DEBUG_TAG, "The user has received an invite. WorkgroupId: " + workgroupId);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException */
    @Override // com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupStatusListener
    public void workgroupIsNotInQueue(String workgroupId) throws SmackException, InterruptedException {
        WorkgroupManager workgroupManager;
        String str;
        Intrinsics.checkNotNullParameter(workgroupId, "workgroupId");
        boolean zIsDepartInProgress = isDepartInProgress(workgroupId);
        String str2 = DEBUG_TAG;
        LogInstrumentation.d(str2, "Workgroup " + workgroupId + " requestState: " + this.requestState + "--isDepartInProgress = " + zIsDepartInProgress);
        if (zIsDepartInProgress || !isWorkGroupInQueue(workgroupId) || isWorkgroupWithAgentActive(workgroupId)) {
            workgroupManager = this;
            str = workgroupId;
        } else {
            LogInstrumentation.d(str2, "Workgroup " + workgroupId + " is not in Room");
            if (isGetStatusInProgress(workgroupId)) {
                this.requestState = WorkgroupRequest.REJOIN;
            }
            workgroupManager = this;
            str = workgroupId;
            requestToJoinQueueWithRetries$default(workgroupManager, str, false, 0, 6, null);
        }
        if (zIsDepartInProgress || workgroupManager.isGetStatusInProgress(str)) {
            workgroupManager.requestState = WorkgroupRequest.NONE;
        }
    }

    private final boolean isRejoinInProgress(String workgroupId) {
        return Intrinsics.areEqual(this.currentWorkgroupId, workgroupId) && this.requestState == WorkgroupRequest.REJOIN;
    }

    private final boolean isDepartInProgress(String workgroupId) {
        return Intrinsics.areEqual(this.currentWorkgroupId, workgroupId) && this.requestState == WorkgroupRequest.DEPART;
    }

    private final boolean isGetStatusInProgress(String workgroupId) {
        return Intrinsics.areEqual(this.currentWorkgroupId, workgroupId) && this.requestState == WorkgroupRequest.GET_STATUS;
    }

    private final boolean isWorkgroupWithAgentActive(String workgroupId) {
        ChatConversation conversationByWorkgroupId = this.contactRepository.getConversationByWorkgroupId(workgroupId);
        if (conversationByWorkgroupId != null) {
            return conversationByWorkgroupId.getStatus();
        }
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException */
    static /* synthetic */ void requestToJoinQueueWithRetries$default(WorkgroupManager workgroupManager, String str, boolean z, int i, int i2, Object obj) throws SmackException, InterruptedException {
        if ((i2 & 2) != 0) {
            z = workgroupManager.isRejoinInProgress(str);
        }
        if ((i2 & 4) != 0) {
            i = 2;
        }
        workgroupManager.requestToJoinQueueWithRetries(str, z, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException */
    private final void requestToJoinQueueWithRetries(String workgroupId, boolean isRejoinProcess, int retries) throws SmackException, InterruptedException {
        try {
            Map<String, String> mapBuildJoinQueueMetadata = buildJoinQueueMetadata(this.guestData);
            EntityBareJid entityBareJidFrom = JidCreate.from(workgroupId);
            WorkgroupStatusManager workgroupStatusManager = this.workgroupStatusManager;
            Jid jid = this.userJid;
            if (jid == null) {
                Intrinsics.throwUninitializedPropertyAccessException("userJid");
                jid = null;
            }
            Intrinsics.checkNotNull(entityBareJidFrom, "null cannot be cast to non-null type org.jxmpp.jid.EntityBareJid");
            workgroupStatusManager.requestJoinQueue(jid, entityBareJidFrom, mapBuildJoinQueueMetadata);
        } catch (XMPPException e) {
            LogInstrumentation.e(DEBUG_TAG, "There was an exception rejoining chat queue. " + e.getMessage());
            if (retries > 0) {
                requestToJoinQueueWithRetries(workgroupId, isRejoinProcess, retries - 1);
                return;
            }
            if (isRejoinProcess && Intrinsics.areEqual(this.currentWorkgroupId, workgroupId)) {
                this.requestState = WorkgroupRequest.NONE;
                QueueError queueError = QueueError.REJOIN_ERROR;
                this.currentErrorState = queueError;
                this._joinQueueErrorLiveData.postValue(queueError);
            }
            deleteWorkgroupQueue(workgroupId);
        }
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager$trackDisconnectedIfIsInAQueue$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WorkgroupManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.data.remote.smack.xep0142.WorkgroupManager$trackDisconnectedIfIsInAQueue$1", f = "WorkgroupManager.kt", i = {}, l = {409}, m = "invokeSuspend", n = {}, s = {})
    static final class C05281 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C05281(Continuation<? super C05281> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkgroupManager.this.new C05281(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WorkgroupQueueRepository workgroupQueueRepository = WorkgroupManager.this.workgroupQueueRepository;
                this.label = 1;
                obj = workgroupQueueRepository.getWorkgroupQueueList(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (!((Collection) obj).isEmpty()) {
                WorkgroupManager.this.chatAnalytics.trackDisconnectedFromOpenFireOnQueue();
            }
            return Unit.INSTANCE;
        }
    }

    private final void trackDisconnectedIfIsInAQueue() {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), (CoroutineStart) null, new C05281(null), 2, (Object) null);
    }
}
