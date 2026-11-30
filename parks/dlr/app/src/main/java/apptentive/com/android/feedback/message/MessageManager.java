package apptentive.com.android.feedback.message;

import ab.e;
import android.app.Activity;
import android.webkit.MimeTypeMap;
import apptentive.com.android.core.i;
import apptentive.com.android.core.p;
import apptentive.com.android.core.q;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.backend.MessageCenterService;
import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.lifecycle.LifecycleListener;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.feedback.model.MessageList;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.SDKStatus;
import apptentive.com.android.feedback.model.Sender;
import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.feedback.platform.ApptentiveKitSDKState;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.StreamSearcher;
import fb.d;
import fb.g;
import fb.l;
import fb.n;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\rJ\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\rJ\r\u0010%\u001a\u00020\u000b¢\u0006\u0004\b%\u0010\rJ\r\u0010&\u001a\u00020\u000b¢\u0006\u0004\b&\u0010\rJ#\u0010*\u001a\u00020\u000b2\u0014\u0010)\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010(0'¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u000b¢\u0006\u0004\b,\u0010\rJ1\u00101\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u00112\u000e\b\u0002\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u000e2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b1\u00102J!\u00105\u001a\u00020\u000b2\b\u00103\u001a\u0004\u0018\u00010\u00112\b\u00104\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b5\u00106J\u0015\u00101\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000f¢\u0006\u0004\b1\u00108J\u001b\u0010:\u001a\u00020\u000b2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u00112\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b=\u0010>J\u001d\u0010B\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020\u0011¢\u0006\u0004\bB\u0010CJ%\u0010G\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020D2\u0006\u00107\u001a\u00020\u000f2\u0006\u0010F\u001a\u00020.¢\u0006\u0004\bG\u0010HJ\u0015\u0010J\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u0013¢\u0006\u0004\bJ\u0010\u001cJ\u0013\u0010K\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\bK\u0010LJ\r\u0010N\u001a\u00020M¢\u0006\u0004\bN\u0010OJ\u001b\u0010R\u001a\u00020\u000b2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u000b0P¢\u0006\u0004\bR\u0010SJ\u001f\u0010W\u001a\u00020\u000b2\u0006\u0010T\u001a\u00020\u00132\u0006\u0010V\u001a\u00020UH\u0007¢\u0006\u0004\bW\u0010XR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010YR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010ZR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010[R\u001c\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010]R\u0016\u0010^\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0016\u0010`\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b`\u0010_R\u0016\u0010a\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR2\u0010c\u001a\u0012\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010(\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010+R\"\u0010h\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bh\u0010_\u001a\u0004\bh\u0010i\"\u0004\bj\u0010\u001cR!\u0010q\u001a\u00020k8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bl\u0010m\u0012\u0004\bp\u0010\r\u001a\u0004\bn\u0010oR \u0010s\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010u\u001a\u00020M8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u001e\u0010w\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u001c\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010y0r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010tR\u0016\u0010|\u001a\u00020{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0016\u0010~\u001a\u00020y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0018\u0010\u0080\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010_R \u00109\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u0081\u00018F¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001d\u0010\u0085\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010y0\u0081\u00018F¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0083\u0001¨\u0006\u0086\u0001"}, d2 = {"Lapptentive/com/android/feedback/message/MessageManager;", "Lapptentive/com/android/feedback/lifecycle/LifecycleListener;", "Lapptentive/com/android/feedback/message/ConversationListener;", "Lapptentive/com/android/feedback/backend/MessageCenterService;", "messageCenterService", "Lab/e;", "serialExecutor", "Lapptentive/com/android/feedback/message/MessageRepository;", "messageRepository", "<init>", "(Lapptentive/com/android/feedback/backend/MessageCenterService;Lab/e;Lapptentive/com/android/feedback/message/MessageRepository;)V", "", "clearCustomData", "()V", "", "Lapptentive/com/android/feedback/model/Message;", "newMessages", "", "endsWith", "", "mergeMessages", "(Ljava/util/List;Ljava/lang/String;)Z", "hasMore", "receivedNonEmptyMessage", "fetchMoreIfNeeded", "(ZZ)V", "resetPolling", "startPolling", "(Z)V", "stopPolling", "onAppBackground", "onAppForeground", "Lapptentive/com/android/feedback/model/Conversation;", "conversation", "onConversationChanged", "(Lapptentive/com/android/feedback/model/Conversation;)V", "logout", "resetForAnonymousToLogin", "login", "", "", "customData", "setCustomData", "(Ljava/util/Map;)V", "fetchMessages", "messageText", "Lapptentive/com/android/feedback/model/Message$Attachment;", "attachments", "isHidden", "sendMessage", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)V", "name", "email", "updateProfile", "(Ljava/lang/String;Ljava/lang/String;)V", "message", "(Lapptentive/com/android/feedback/model/Message;)V", "messages", "updateMessages", "(Ljava/util/List;)V", "uri", "sendAttachment", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "Ljava/io/InputStream;", "inputStream", "mimeType", "sendHiddenAttachmentFromInputStream", "(Ljava/io/InputStream;Ljava/lang/String;)V", "Landroid/app/Activity;", "activity", "attachment", "downloadAttachment", "(Landroid/app/Activity;Lapptentive/com/android/feedback/model/Message;Lapptentive/com/android/feedback/model/Message$Attachment;)V", "isActive", "onMessageCenterLaunchStatusChanged", "getAllMessages", "()Ljava/util/List;", "", "getUnreadMessageCount", "()I", "Lkotlin/Function0;", "callback", "addUnreadMessageListener", "(Lkotlin/jvm/functions/Function0;)V", "isSuccess", "Lapptentive/com/android/feedback/payload/PayloadData;", "payloadData", "updateMessageStatus", "(ZLapptentive/com/android/feedback/payload/PayloadData;)V", "Lapptentive/com/android/feedback/backend/MessageCenterService;", "Lab/e;", "Lapptentive/com/android/feedback/message/MessageRepository;", "messagesFromStorage", "Ljava/util/List;", "hasSentMessage", "Z", "isMessageCenterInForeground", "lastDownloadedMessageID", "Ljava/lang/String;", "messageCustomData", "Ljava/util/Map;", "getMessageCustomData", "()Ljava/util/Map;", "setMessageCustomData", "isLoggedOut", "()Z", "setLoggedOut", "Lapptentive/com/android/feedback/message/PollingScheduler;", "pollingScheduler$delegate", "Lkotlin/Lazy;", "getPollingScheduler", "()Lapptentive/com/android/feedback/message/PollingScheduler;", "getPollingScheduler$annotations", "pollingScheduler", "Lapptentive/com/android/core/i;", "messagesSubject", "Lapptentive/com/android/core/i;", "lastUnreadMessageCount", "I", "unreadMessageCountUpdate", "Lkotlin/jvm/functions/Function0;", "Lapptentive/com/android/feedback/model/Person;", "profileSubject", "Lapptentive/com/android/feedback/model/SDKStatus;", "configuration", "Lapptentive/com/android/feedback/model/SDKStatus;", "senderProfile", "Lapptentive/com/android/feedback/model/Person;", "fetchingInProgress", "Lapptentive/com/android/core/q;", "getMessages", "()Lapptentive/com/android/core/q;", "getProfile", "profile", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageManager implements LifecycleListener, ConversationListener {

    @NotNull
    private SDKStatus configuration;
    private boolean fetchingInProgress;
    private boolean hasSentMessage;
    private boolean isLoggedOut;
    private boolean isMessageCenterInForeground;

    @NotNull
    private String lastDownloadedMessageID;
    private int lastUnreadMessageCount;

    @NotNull
    private final MessageCenterService messageCenterService;

    @Nullable
    private Map<String, ? extends Object> messageCustomData;

    @NotNull
    private final MessageRepository messageRepository;

    @NotNull
    private List<Message> messagesFromStorage;

    @NotNull
    private final i<List<Message>> messagesSubject;

    /* JADX INFO: renamed from: pollingScheduler$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pollingScheduler;

    @NotNull
    private final i<Person> profileSubject;
    private Person senderProfile;

    @NotNull
    private final e serialExecutor;

    @Nullable
    private Function0<Unit> unreadMessageCountUpdate;

    public MessageManager(@NotNull MessageCenterService messageCenterService, @NotNull e eVar, @NotNull MessageRepository messageRepository) {
        Intrinsics.checkNotNullParameter(messageCenterService, "messageCenterService");
        Intrinsics.checkNotNullParameter(eVar, "serialExecutor");
        Intrinsics.checkNotNullParameter(messageRepository, "messageRepository");
        this.messageCenterService = messageCenterService;
        this.serialExecutor = eVar;
        this.messageRepository = messageRepository;
        List<Message> allMessages = messageRepository.getAllMessages();
        this.messagesFromStorage = allMessages;
        this.hasSentMessage = !allMessages.isEmpty();
        this.lastDownloadedMessageID = messageRepository.getLastReceivedMessageIDFromEntries();
        this.pollingScheduler = LazyKt.lazy(new Function0<MessagePollingScheduler>() { // from class: apptentive.com.android.feedback.message.MessageManager$pollingScheduler$2
            {
                super(0);
            }

            @NotNull
            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final MessagePollingScheduler m102invoke() {
                return new MessagePollingScheduler(this.this$0.serialExecutor);
            }
        });
        this.messagesSubject = new i<>(this.messagesFromStorage);
        this.profileSubject = new i<>((Object) null);
        this.configuration = new SDKStatus(0.0d, null, 0.0d, false, null, 31, null);
    }

    private final void clearCustomData() {
        this.messageCustomData = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void fetchMoreIfNeeded(boolean hasMore, boolean receivedNonEmptyMessage) throws p {
        if (hasMore && receivedNonEmptyMessage) {
            d.b(g.a.p(), "Fetch messages after lastDownloadedMessageID " + this.lastDownloadedMessageID);
            fetchMessages();
            return;
        }
        getPollingScheduler().onFetchFinish();
        d.b(g.a.p(), "All messages fetched");
        int unreadMessageCount = getUnreadMessageCount();
        if (this.lastUnreadMessageCount != unreadMessageCount) {
            this.lastUnreadMessageCount = unreadMessageCount;
            Function0<Unit> function0 = this.unreadMessageCountUpdate;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public static /* synthetic */ void getPollingScheduler$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean mergeMessages(List<Message> newMessages, String endsWith) {
        if (newMessages.isEmpty()) {
            return false;
        }
        if (endsWith == null) {
            endsWith = this.messageRepository.getLastReceivedMessageIDFromEntries();
        }
        this.lastDownloadedMessageID = endsWith;
        MessageRepository messageRepository = this.messageRepository;
        List<Message> list = newMessages;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (Message message : list) {
            message.setMessageStatus(Message.Status.Saved);
            arrayList.add(message);
        }
        messageRepository.addOrUpdateMessages(arrayList);
        this.messagesSubject.setValue(this.messageRepository.getAllMessages());
        return true;
    }

    public static /* synthetic */ void sendAttachment$default(MessageManager messageManager, String str, Boolean bool, int i, Object obj) throws Throwable {
        if ((i & 2) != 0) {
            bool = null;
        }
        messageManager.sendAttachment(str, bool);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendMessage$default(MessageManager messageManager, String str, List list, Boolean bool, int i, Object obj) throws p {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        messageManager.sendMessage(str, list, bool);
    }

    private final void startPolling(boolean resetPolling) {
        double fgPoll = this.isMessageCenterInForeground ? this.configuration.getMessageCenter().getFgPoll() : this.configuration.getMessageCenter().getBgPoll();
        d.b(g.a.p(), "Polling interval is set to " + fgPoll);
        getPollingScheduler().startPolling(fgPoll, resetPolling, new Function0<Unit>() { // from class: apptentive.com.android.feedback.message.MessageManager.startPolling.1
            {
                super(0);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke() throws p {
                m103invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m103invoke() throws p {
                MessageManager.this.fetchMessages();
            }
        });
    }

    static /* synthetic */ void startPolling$default(MessageManager messageManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        messageManager.startPolling(z);
    }

    private final void stopPolling() {
        getPollingScheduler().stopPolling();
    }

    public final void addUnreadMessageListener(@NotNull Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.unreadMessageCountUpdate = callback;
    }

    public final void downloadAttachment(@NotNull final Activity activity, @NotNull final Message message, @NotNull final Message.Attachment attachment) {
        List<Message.Attachment> list;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        List<Message.Attachment> attachments = message.getAttachments();
        if (attachments != null) {
            List<Message.Attachment> list2 = attachments;
            for (Message.Attachment attachment2 : list2) {
                if (Intrinsics.areEqual(attachment2.getId(), attachment.getId())) {
                    attachment2.setLoading(true);
                }
            }
            list = list2;
        } else {
            list = null;
        }
        this.messageRepository.addOrUpdateMessages(CollectionsKt.listOf(message.copy((16351 & 1) != 0 ? message.id : null, (16351 & 2) != 0 ? message.nonce : null, (16351 & 4) != 0 ? message.type : null, (16351 & 8) != 0 ? message.sender : null, (16351 & 16) != 0 ? message.body : null, (16351 & 32) != 0 ? message.attachments : list, (16351 & 64) != 0 ? message.messageStatus : null, (16351 & 128) != 0 ? message.inbound : false, (16351 & 256) != 0 ? message.hidden : null, (16351 & 512) != 0 ? message.automated : null, (16351 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? message.read : null, (16351 & 2048) != 0 ? message.createdAt : 0.0d, (16351 & 4096) != 0 ? message.groupTimestamp : null, (16351 & 8192) != 0 ? message.customData : null)));
        this.messagesSubject.setValue(this.messageRepository.getAllMessages());
        MessageCenterService messageCenterService = this.messageCenterService;
        String url = attachment.getUrl();
        if (url == null) {
            url = "";
        }
        messageCenterService.getAttachment(url, new Function1<l<? extends byte[]>, Unit>() { // from class: apptentive.com.android.feedback.message.MessageManager.downloadAttachment.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
                invoke((l<byte[]>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(@NotNull l<byte[]> lVar) throws IOException {
                Message messageCopy;
                Intrinsics.checkNotNullParameter(lVar, "result");
                List<Message.Attachment> list3 = null;
                if (lVar instanceof l.Success) {
                    d.b(g.a.p(), "Image fetched successfully");
                    FileUtil fileUtil = FileUtil.INSTANCE;
                    Activity activity2 = activity;
                    String id2 = attachment.getId();
                    if (id2 == null) {
                        id2 = n.a();
                    }
                    String strGenerateCacheFilePathFromNonceOrPrefix = fileUtil.generateCacheFilePathFromNonceOrPrefix(activity2, id2, null);
                    fileUtil.writeFileData(strGenerateCacheFilePathFromNonceOrPrefix, (byte[]) ((l.Success) lVar).a());
                    Message message2 = message;
                    List<Message.Attachment> attachments2 = message2.getAttachments();
                    if (attachments2 != null) {
                        List<Message.Attachment> list4 = attachments2;
                        Message.Attachment attachment3 = attachment;
                        for (Message.Attachment attachment4 : list4) {
                            if (Intrinsics.areEqual(attachment4.getId(), attachment3.getId())) {
                                attachment4.setLocalFilePath(strGenerateCacheFilePathFromNonceOrPrefix);
                                attachment4.setLoading(false);
                            }
                        }
                        list3 = list4;
                    }
                    messageCopy = message2.copy((16351 & 1) != 0 ? message2.id : null, (16351 & 2) != 0 ? message2.nonce : null, (16351 & 4) != 0 ? message2.type : null, (16351 & 8) != 0 ? message2.sender : null, (16351 & 16) != 0 ? message2.body : null, (16351 & 32) != 0 ? message2.attachments : list3, (16351 & 64) != 0 ? message2.messageStatus : null, (16351 & 128) != 0 ? message2.inbound : false, (16351 & 256) != 0 ? message2.hidden : null, (16351 & 512) != 0 ? message2.automated : null, (16351 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? message2.read : null, (16351 & 2048) != 0 ? message2.createdAt : 0.0d, (16351 & 4096) != 0 ? message2.groupTimestamp : null, (16351 & 8192) != 0 ? message2.customData : null);
                } else {
                    d.e(g.a.p(), "Error retrieving image", ((l.Error) lVar).getError());
                    Message message3 = message;
                    List<Message.Attachment> attachments3 = message3.getAttachments();
                    if (attachments3 != null) {
                        List<Message.Attachment> list5 = attachments3;
                        Message.Attachment attachment5 = attachment;
                        for (Message.Attachment attachment6 : list5) {
                            if (Intrinsics.areEqual(attachment6.getId(), attachment5.getId())) {
                                attachment6.setLoading(false);
                            }
                        }
                        list3 = list5;
                    }
                    messageCopy = message3.copy((16351 & 1) != 0 ? message3.id : null, (16351 & 2) != 0 ? message3.nonce : null, (16351 & 4) != 0 ? message3.type : null, (16351 & 8) != 0 ? message3.sender : null, (16351 & 16) != 0 ? message3.body : null, (16351 & 32) != 0 ? message3.attachments : list3, (16351 & 64) != 0 ? message3.messageStatus : null, (16351 & 128) != 0 ? message3.inbound : false, (16351 & 256) != 0 ? message3.hidden : null, (16351 & 512) != 0 ? message3.automated : null, (16351 & StreamSearcher.MAX_PATTERN_LENGTH) != 0 ? message3.read : null, (16351 & 2048) != 0 ? message3.createdAt : 0.0d, (16351 & 4096) != 0 ? message3.groupTimestamp : null, (16351 & 8192) != 0 ? message3.customData : null);
                }
                this.messageRepository.addOrUpdateMessages(CollectionsKt.listOf(messageCopy));
                this.messagesSubject.setValue(this.messageRepository.getAllMessages());
            }
        });
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void fetchMessages() throws p {
        ConversationCredentialProvider conversationCredentialProvider = ApptentiveKitSDKState.INSTANCE.getConversationCredentialProvider();
        String conversationToken = conversationCredentialProvider.getConversationToken();
        String conversationId = conversationCredentialProvider.getConversationId();
        if (this.fetchingInProgress || conversationId == null || conversationId.length() == 0 || conversationToken == null || conversationToken.length() == 0) {
            return;
        }
        this.fetchingInProgress = true;
        this.messageCenterService.getMessages(conversationToken, conversationId, this.lastDownloadedMessageID, new Function1<l<? extends MessageList>, Unit>() { // from class: apptentive.com.android.feedback.message.MessageManager.fetchMessages.1
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws p {
                invoke((l<MessageList>) obj);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
            public final void invoke(@NotNull l<MessageList> lVar) throws p {
                Intrinsics.checkNotNullParameter(lVar, "it");
                if (lVar instanceof l.Success) {
                    d.b(g.a.p(), "Fetch finished successfully");
                    MessageManager messageManager = MessageManager.this;
                    l.Success success = (l.Success) lVar;
                    List<Message> messages = ((MessageList) success.a()).getMessages();
                    if (messages == null) {
                        messages = CollectionsKt.emptyList();
                    }
                    boolean zMergeMessages = messageManager.mergeMessages(messages, ((MessageList) success.a()).getEndsWith());
                    MessageManager messageManager2 = MessageManager.this;
                    Boolean hasMore = ((MessageList) success.a()).getHasMore();
                    messageManager2.fetchMoreIfNeeded(hasMore != null ? hasMore.booleanValue() : false, zMergeMessages);
                } else {
                    d.b(g.a.p(), "Cannot fetch messages, conversationId/conversationToken is null or empty!");
                }
                MessageManager.this.fetchingInProgress = false;
            }
        });
    }

    @NotNull
    public final List<Message> getAllMessages() {
        return (List) getMessages().getValue();
    }

    @Nullable
    public final Map<String, Object> getMessageCustomData() {
        return this.messageCustomData;
    }

    @NotNull
    public final q<List<Message>> getMessages() {
        return this.messagesSubject;
    }

    @NotNull
    public final PollingScheduler getPollingScheduler() {
        return (PollingScheduler) this.pollingScheduler.getValue();
    }

    @NotNull
    public final q<Person> getProfile() {
        return this.profileSubject;
    }

    public final int getUnreadMessageCount() {
        List<Message> allMessages = getAllMessages();
        ArrayList arrayList = new ArrayList();
        for (Object obj : allMessages) {
            Message message = (Message) obj;
            if (!Intrinsics.areEqual(message.getRead(), Boolean.TRUE) && !message.getInbound()) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    /* JADX INFO: renamed from: isLoggedOut, reason: from getter */
    public final boolean getIsLoggedOut() {
        return this.isLoggedOut;
    }

    public final void login() {
        List<Message> allMessages = this.messageRepository.getAllMessages();
        this.messagesFromStorage = allMessages;
        this.hasSentMessage = !allMessages.isEmpty();
        this.lastDownloadedMessageID = this.messageRepository.getLastReceivedMessageIDFromEntries();
        this.messagesSubject.setValue(this.messagesFromStorage);
        this.isLoggedOut = false;
        if (this.hasSentMessage) {
            d.b(g.a.p(), "App is in the foreground & hasSentMessage is true, start polling");
            startPolling$default(this, false, 1, null);
        }
    }

    public final void logout() {
        getPollingScheduler().stopPolling();
        this.messageRepository.logout();
        this.messagesFromStorage = CollectionsKt.emptyList();
        this.messagesSubject.setValue(CollectionsKt.emptyList());
        this.hasSentMessage = false;
        this.isMessageCenterInForeground = false;
        this.lastDownloadedMessageID = "";
        this.messageCustomData = null;
        this.isLoggedOut = true;
        this.unreadMessageCountUpdate = null;
    }

    @Override // apptentive.com.android.feedback.lifecycle.LifecycleListener
    public void onAppBackground() {
        d.b(g.a.p(), "App is in the background, stop polling");
        stopPolling();
        this.messageRepository.saveMessages();
    }

    @Override // apptentive.com.android.feedback.lifecycle.LifecycleListener
    public void onAppForeground() {
        if (!this.hasSentMessage || this.isLoggedOut) {
            return;
        }
        d.b(g.a.p(), "App is in the foreground & hasSentMessage is true, start polling");
        startPolling$default(this, false, 1, null);
    }

    @Override // apptentive.com.android.feedback.message.ConversationListener
    public void onConversationChanged(@NotNull Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.configuration = conversation.getSdkStatus();
        Person person = conversation.getPerson();
        this.senderProfile = person;
        i<Person> iVar = this.profileSubject;
        if (person == null) {
            Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
            person = null;
        }
        iVar.setValue(person);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void onMessageCenterLaunchStatusChanged(boolean isActive) throws p {
        if (isActive) {
            this.messagesSubject.setValue(this.messageRepository.getAllMessages());
            fetchMessages();
        } else {
            this.messageRepository.saveMessages();
        }
        this.isMessageCenterInForeground = isActive;
        d.b(g.a.p(), "Message center foreground status " + isActive);
        if (this.hasSentMessage) {
            startPolling(true);
        }
    }

    public final void resetForAnonymousToLogin() {
        FileStorageUtil.INSTANCE.deleteMessageFile();
        this.lastDownloadedMessageID = "";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void sendAttachment(@NotNull String uri, @Nullable Boolean isHidden) throws Throwable {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Person person = this.senderProfile;
            if (person == null) {
                Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
                person = null;
            }
            String id2 = person.getId();
            Person person2 = this.senderProfile;
            if (person2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
                person2 = null;
            }
            Message message = new Message(null, null, Message.MESSAGE_TYPE_COMPOUND, new Sender(id2, person2.getName(), null), null, null, Message.Status.Sending, true, isHidden, null, null, 0.0d, null, null, 15907, null);
            Message.Attachment attachmentCreateLocalStoredAttachment = FileUtil.INSTANCE.createLocalStoredAttachment(ApptentiveKitSDKState.INSTANCE.getEngagementContext().getAppActivity(), uri, message.getNonce());
            if (attachmentCreateLocalStoredAttachment != null) {
                attachmentCreateLocalStoredAttachment.setId(message.getNonce());
                message.setAttachments(CollectionsKt.listOf(attachmentCreateLocalStoredAttachment));
                sendMessage(message);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                d.d(g.a.p(), "Issue with creating attachment file. Cannot send. Check logs.");
            }
        } catch (Exception e) {
            d.e(g.a.p(), "Failed to send an attachment message", e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void sendHiddenAttachmentFromInputStream(@NotNull InputStream inputStream, @NotNull String mimeType) throws Throwable {
        Unit unit;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        try {
            Person person = this.senderProfile;
            if (person == null) {
                Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
                person = null;
            }
            String id2 = person.getId();
            Person person2 = this.senderProfile;
            if (person2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
                person2 = null;
            }
            Message message = new Message(null, null, Message.MESSAGE_TYPE_COMPOUND, new Sender(id2, person2.getName(), null), null, null, Message.Status.Sending, true, Boolean.TRUE, null, null, 0.0d, null, null, 15907, null);
            Activity appActivity = ApptentiveKitSDKState.INSTANCE.getEngagementContext().getAppActivity();
            FileUtil fileUtil = FileUtil.INSTANCE;
            String strGenerateCacheFilePathFromNonceOrPrefix = fileUtil.generateCacheFilePathFromNonceOrPrefix(appActivity, message.getNonce(), null);
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType);
            if (extensionFromMimeType != null && extensionFromMimeType.length() != 0) {
                strGenerateCacheFilePathFromNonceOrPrefix = strGenerateCacheFilePathFromNonceOrPrefix + '.' + extensionFromMimeType;
            }
            Message.Attachment attachmentCreateLocalStoredAttachmentFile = fileUtil.createLocalStoredAttachmentFile(appActivity, inputStream, strGenerateCacheFilePathFromNonceOrPrefix, strGenerateCacheFilePathFromNonceOrPrefix, mimeType);
            if (attachmentCreateLocalStoredAttachmentFile != null) {
                attachmentCreateLocalStoredAttachmentFile.setId(message.getNonce());
                message.setAttachments(CollectionsKt.listOf(attachmentCreateLocalStoredAttachmentFile));
                sendMessage(message);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                d.d(g.a.p(), "Issue with creating attachment file. Cannot send. Check logs.");
            }
        } catch (Exception unused) {
            d.d(g.a.p(), "Failed to send a hidden attachment");
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void sendMessage(@NotNull String messageText, @NotNull List<Message.Attachment> attachments, @Nullable Boolean isHidden) throws p {
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        EngagementContext engagementContext = ApptentiveKitSDKState.INSTANCE.getEngagementContext();
        String str = attachments.isEmpty() ? Message.MESSAGE_TYPE_TEXT : Message.MESSAGE_TYPE_COMPOUND;
        Person person = this.senderProfile;
        if (person == null) {
            Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
            person = null;
        }
        String id2 = person.getId();
        Person person2 = this.senderProfile;
        if (person2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
            person2 = null;
        }
        Message message = new Message(null, null, str, new Sender(id2, person2.getName(), null), messageText, attachments, Message.Status.Sending, true, isHidden, null, null, 0.0d, null, this.messageCustomData, 7683, null);
        this.messageRepository.addOrUpdateMessages(CollectionsKt.listOf(message));
        this.messagesSubject.setValue(this.messageRepository.getAllMessages());
        engagementContext.enqueuePayload(message.toMessagePayload());
        clearCustomData();
        if (this.hasSentMessage) {
            return;
        }
        this.hasSentMessage = true;
        startPolling$default(this, false, 1, null);
    }

    public final void setCustomData(@NotNull Map<String, ? extends Object> customData) {
        Intrinsics.checkNotNullParameter(customData, "customData");
        this.messageCustomData = customData;
    }

    public final void setLoggedOut(boolean z) {
        this.isLoggedOut = z;
    }

    public final void setMessageCustomData(@Nullable Map<String, ? extends Object> map) {
        this.messageCustomData = map;
    }

    public final void updateMessageStatus(boolean isSuccess, @NotNull PayloadData payloadData) {
        Object next;
        Intrinsics.checkNotNullParameter(payloadData, "payloadData");
        Iterator<T> it = this.messageRepository.getAllMessages().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(((Message) next).getNonce(), payloadData.getNonce()));
        Message message = (Message) next;
        if (message != null) {
            message.setMessageStatus(isSuccess ? Message.Status.Sent : Message.Status.Failed);
            this.messageRepository.addOrUpdateMessages(CollectionsKt.listOf(message));
            this.messagesSubject.setValue(this.messageRepository.getAllMessages());
        }
    }

    public final void updateMessages(@NotNull List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.messageRepository.addOrUpdateMessages(messages);
    }

    public final void updateProfile(@Nullable String name, @Nullable String email) {
        if (name != null) {
            Apptentive.setPersonName(name);
        }
        if (email != null) {
            Apptentive.setPersonEmail(email);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.p */
    public final void sendMessage(@NotNull Message message) throws p {
        Intrinsics.checkNotNullParameter(message, "message");
        EngagementContext engagementContext = ApptentiveKitSDKState.INSTANCE.getEngagementContext();
        this.messageRepository.addOrUpdateMessages(CollectionsKt.listOf(message));
        this.messagesSubject.setValue(this.messageRepository.getAllMessages());
        engagementContext.enqueuePayload(message.toMessagePayload());
        if (this.hasSentMessage) {
            return;
        }
        this.hasSentMessage = true;
        startPolling$default(this, false, 1, null);
    }
}
