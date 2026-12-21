package apptentive.com.android.feedback.message;

import android.app.Activity;
import android.webkit.MimeTypeMap;
import apptentive.com.android.concurrent.Executor;
import apptentive.com.android.core.BehaviorSubject;
import apptentive.com.android.core.DependencyProvider;
import apptentive.com.android.core.MissingProviderException;
import apptentive.com.android.core.Observable;
import apptentive.com.android.core.Provider;
import apptentive.com.android.feedback.Apptentive;
import apptentive.com.android.feedback.backend.MessageCenterService;
import apptentive.com.android.feedback.conversation.ConversationCredentialProvider;
import apptentive.com.android.feedback.engagement.EngagementContext;
import apptentive.com.android.feedback.engagement.EngagementContextFactory;
import apptentive.com.android.feedback.lifecycle.LifecycleListener;
import apptentive.com.android.feedback.model.Configuration;
import apptentive.com.android.feedback.model.Conversation;
import apptentive.com.android.feedback.model.Message;
import apptentive.com.android.feedback.model.MessageList;
import apptentive.com.android.feedback.model.Person;
import apptentive.com.android.feedback.model.Sender;
import apptentive.com.android.feedback.payload.PayloadData;
import apptentive.com.android.feedback.utils.FileStorageUtil;
import apptentive.com.android.feedback.utils.FileUtil;
import apptentive.com.android.feedback.utils.StreamSearcher;
import apptentive.com.android.util.Log;
import apptentive.com.android.util.LogTags;
import apptentive.com.android.util.Result;
import apptentive.com.android.util.UUIDUtils;
import com.adobe.marketing.mobile.services.ui.alert.views.AlertTestTags;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MessageManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0014\u00108\u001a\u0002072\f\u00109\u001a\b\u0012\u0004\u0012\u00020706J\b\u0010:\u001a\u000207H\u0002J\u001e\u0010;\u001a\u0002072\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\"2\u0006\u0010?\u001a\u00020@J\u0006\u0010A\u001a\u000207J\u0018\u0010B\u001a\u0002072\u0006\u0010C\u001a\u00020\r2\u0006\u0010D\u001a\u00020\rH\u0002J\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\"0!J\u0006\u0010F\u001a\u00020\u0017J\u0006\u0010G\u001a\u000207J\u0006\u0010H\u001a\u000207J \u0010I\u001a\u00020\r2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\"0!2\b\u0010K\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010L\u001a\u000207H\u0016J\b\u0010M\u001a\u000207H\u0016J\u0010\u0010N\u001a\u0002072\u0006\u0010O\u001a\u00020PH\u0016J\u000e\u0010Q\u001a\u0002072\u0006\u0010R\u001a\u00020\rJ\u0006\u0010S\u001a\u000207J\u001f\u0010T\u001a\u0002072\u0006\u0010U\u001a\u00020\u00152\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010WJ\u0016\u0010X\u001a\u0002072\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u0015J\u000e\u0010\\\u001a\u0002072\u0006\u0010>\u001a\u00020\"J/\u0010\\\u001a\u0002072\u0006\u0010]\u001a\u00020\u00152\u000e\b\u0002\u0010^\u001a\b\u0012\u0004\u0012\u00020@0!2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010_J\u001c\u0010`\u001a\u0002072\u0014\u0010a\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019J\u0012\u0010b\u001a\u0002072\b\b\u0002\u0010c\u001a\u00020\rH\u0002J\b\u0010d\u001a\u000207H\u0002J\u0018\u0010e\u001a\u0002072\u0006\u0010f\u001a\u00020\r2\u0006\u0010g\u001a\u00020hH\u0007J\u0014\u0010i\u001a\u0002072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\"0!J\u001a\u0010j\u001a\u0002072\b\u0010k\u001a\u0004\u0018\u00010\u00152\b\u0010l\u001a\u0004\u0018\u00010\u0015R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0 8F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\"0!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0!0'X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010(\u001a\u00020)8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010 8F¢\u0006\u0006\u001a\u0004\b2\u0010$R\u0016\u00103\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001010'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000201X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00105\u001a\n\u0012\u0004\u0012\u000207\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lapptentive/com/android/feedback/message/MessageManager;", "Lapptentive/com/android/feedback/lifecycle/LifecycleListener;", "Lapptentive/com/android/feedback/message/ConversationListener;", "messageCenterService", "Lapptentive/com/android/feedback/backend/MessageCenterService;", "serialExecutor", "Lapptentive/com/android/concurrent/Executor;", "messageRepository", "Lapptentive/com/android/feedback/message/MessageRepository;", "(Lapptentive/com/android/feedback/backend/MessageCenterService;Lapptentive/com/android/concurrent/Executor;Lapptentive/com/android/feedback/message/MessageRepository;)V", "configuration", "Lapptentive/com/android/feedback/model/Configuration;", "fetchingInProgress", "", "hasSentMessage", "isLoggedOut", "()Z", "setLoggedOut", "(Z)V", "isMessageCenterInForeground", "lastDownloadedMessageID", "", "lastUnreadMessageCount", "", "messageCustomData", "", "", "getMessageCustomData", "()Ljava/util/Map;", "setMessageCustomData", "(Ljava/util/Map;)V", "messages", "Lapptentive/com/android/core/Observable;", "", "Lapptentive/com/android/feedback/model/Message;", "getMessages", "()Lapptentive/com/android/core/Observable;", "messagesFromStorage", "messagesSubject", "Lapptentive/com/android/core/BehaviorSubject;", "pollingScheduler", "Lapptentive/com/android/feedback/message/PollingScheduler;", "getPollingScheduler$annotations", "()V", "getPollingScheduler", "()Lapptentive/com/android/feedback/message/PollingScheduler;", "pollingScheduler$delegate", "Lkotlin/Lazy;", "profile", "Lapptentive/com/android/feedback/model/Person;", "getProfile", "profileSubject", "senderProfile", "unreadMessageCountUpdate", "Lkotlin/Function0;", "", "addUnreadMessageListener", "callback", "clearCustomData", "downloadAttachment", "activity", "Landroid/app/Activity;", "message", "attachment", "Lapptentive/com/android/feedback/model/Message$Attachment;", "fetchMessages", "fetchMoreIfNeeded", "hasMore", "receivedNonEmptyMessage", "getAllMessages", "getUnreadMessageCount", "login", "logout", "mergeMessages", "newMessages", "endsWith", "onAppBackground", "onAppForeground", "onConversationChanged", "conversation", "Lapptentive/com/android/feedback/model/Conversation;", "onMessageCenterLaunchStatusChanged", "isActive", "resetForAnonymousToLogin", "sendAttachment", "uri", "isHidden", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "sendHiddenAttachmentFromInputStream", "inputStream", "Ljava/io/InputStream;", "mimeType", "sendMessage", AlertTestTags.MESSAGE_TEXT, "attachments", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)V", "setCustomData", "customData", "startPolling", "resetPolling", "stopPolling", "updateMessageStatus", "isSuccess", "payloadData", "Lapptentive/com/android/feedback/payload/PayloadData;", "updateMessages", "updateProfile", "name", "email", "apptentive-feedback_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MessageManager implements LifecycleListener, ConversationListener {
    private Configuration configuration;
    private boolean fetchingInProgress;
    private boolean hasSentMessage;
    private boolean isLoggedOut;
    private boolean isMessageCenterInForeground;
    private String lastDownloadedMessageID;
    private int lastUnreadMessageCount;
    private final MessageCenterService messageCenterService;
    private Map<String, ? extends Object> messageCustomData;
    private final MessageRepository messageRepository;
    private List<Message> messagesFromStorage;
    private final BehaviorSubject<List<Message>> messagesSubject;

    /* JADX INFO: renamed from: pollingScheduler$delegate, reason: from kotlin metadata */
    private final Lazy pollingScheduler;
    private final BehaviorSubject<Person> profileSubject;
    private Person senderProfile;
    private final Executor serialExecutor;
    private Function0<Unit> unreadMessageCountUpdate;

    public static /* synthetic */ void getPollingScheduler$annotations() {
    }

    public MessageManager(MessageCenterService messageCenterService, Executor executor, MessageRepository messageRepository) {
        Intrinsics.checkNotNullParameter(messageCenterService, "messageCenterService");
        Intrinsics.checkNotNullParameter(executor, "serialExecutor");
        Intrinsics.checkNotNullParameter(messageRepository, "messageRepository");
        this.messageCenterService = messageCenterService;
        this.serialExecutor = executor;
        this.messageRepository = messageRepository;
        List<Message> allMessages = messageRepository.getAllMessages();
        this.messagesFromStorage = allMessages;
        this.hasSentMessage = !allMessages.isEmpty();
        this.lastDownloadedMessageID = messageRepository.getLastReceivedMessageIDFromEntries();
        this.pollingScheduler = LazyKt.lazy(new Function0<MessagePollingScheduler>() { // from class: apptentive.com.android.feedback.message.MessageManager$pollingScheduler$2
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final MessagePollingScheduler m98invoke() {
                return new MessagePollingScheduler(this.this$0.serialExecutor);
            }
        });
        this.messagesSubject = new BehaviorSubject<>(this.messagesFromStorage);
        this.profileSubject = new BehaviorSubject<>((Object) null);
        this.configuration = new Configuration(0.0d, null, 3, null);
    }

    public final Map<String, Object> getMessageCustomData() {
        return this.messageCustomData;
    }

    public final void setMessageCustomData(Map<String, ? extends Object> map) {
        this.messageCustomData = map;
    }

    /* JADX INFO: renamed from: isLoggedOut, reason: from getter */
    public final boolean getIsLoggedOut() {
        return this.isLoggedOut;
    }

    public final void setLoggedOut(boolean z) {
        this.isLoggedOut = z;
    }

    public final PollingScheduler getPollingScheduler() {
        return (PollingScheduler) this.pollingScheduler.getValue();
    }

    public final Observable<List<Message>> getMessages() {
        return this.messagesSubject;
    }

    public final Observable<Person> getProfile() {
        return this.profileSubject;
    }

    @Override // apptentive.com.android.feedback.lifecycle.LifecycleListener
    public void onAppBackground() {
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "App is in the background, stop polling");
        stopPolling();
        this.messageRepository.saveMessages();
    }

    @Override // apptentive.com.android.feedback.lifecycle.LifecycleListener
    public void onAppForeground() {
        if (!this.hasSentMessage || this.isLoggedOut) {
            return;
        }
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "App is in the foreground & hasSentMessage is true, start polling");
        startPolling$default(this, false, 1, null);
    }

    @Override // apptentive.com.android.feedback.message.ConversationListener
    public void onConversationChanged(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.configuration = conversation.getConfiguration();
        Person person = conversation.getPerson();
        this.senderProfile = person;
        BehaviorSubject<Person> behaviorSubject = this.profileSubject;
        if (person == null) {
            Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
            person = null;
        }
        behaviorSubject.setValue(person);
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

    public final void resetForAnonymousToLogin() {
        FileStorageUtil.INSTANCE.deleteMessageFile();
        this.lastDownloadedMessageID = "";
    }

    public final void login() {
        List<Message> allMessages = this.messageRepository.getAllMessages();
        this.messagesFromStorage = allMessages;
        this.hasSentMessage = !allMessages.isEmpty();
        this.lastDownloadedMessageID = this.messageRepository.getLastReceivedMessageIDFromEntries();
        this.messagesSubject.setValue(this.messagesFromStorage);
        this.isLoggedOut = false;
    }

    public final void setCustomData(Map<String, ? extends Object> customData) {
        Intrinsics.checkNotNullParameter(customData, "customData");
        this.messageCustomData = customData;
    }

    private final void clearCustomData() {
        this.messageCustomData = null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void fetchMessages() throws MissingProviderException {
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(ConversationCredentialProvider.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + ConversationCredentialProvider.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.conversation.ConversationCredentialProvider");
        }
        ConversationCredentialProvider conversationCredentialProvider = (ConversationCredentialProvider) obj;
        String conversationToken = conversationCredentialProvider.getConversationToken();
        String conversationId = conversationCredentialProvider.getConversationId();
        if (this.fetchingInProgress || conversationId == null || conversationId.length() == 0 || conversationToken == null || conversationToken.length() == 0) {
            return;
        }
        this.fetchingInProgress = true;
        this.messageCenterService.getMessages(conversationToken, conversationId, this.lastDownloadedMessageID, new Function1<Result<? extends MessageList>, Unit>() { // from class: apptentive.com.android.feedback.message.MessageManager.fetchMessages.1
            {
                super(1);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) throws MissingProviderException {
                invoke((Result<MessageList>) obj2);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public final void invoke(Result<MessageList> result) throws MissingProviderException {
                Intrinsics.checkNotNullParameter(result, "it");
                if (result instanceof Result.Success) {
                    Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Fetch finished successfully");
                    MessageManager messageManager = MessageManager.this;
                    Result.Success success = (Result.Success) result;
                    List<Message> messages = ((MessageList) success.getData()).getMessages();
                    if (messages == null) {
                        messages = CollectionsKt.emptyList();
                    }
                    boolean zMergeMessages = messageManager.mergeMessages(messages, ((MessageList) success.getData()).getEndsWith());
                    MessageManager messageManager2 = MessageManager.this;
                    Boolean hasMore = ((MessageList) success.getData()).getHasMore();
                    messageManager2.fetchMoreIfNeeded(hasMore != null ? hasMore.booleanValue() : false, zMergeMessages);
                } else {
                    Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Cannot fetch messages, conversationId/conversationToken is null or empty!");
                }
                MessageManager.this.fetchingInProgress = false;
            }
        });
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void fetchMoreIfNeeded(boolean hasMore, boolean receivedNonEmptyMessage) throws MissingProviderException {
        if (hasMore && receivedNonEmptyMessage) {
            Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Fetch messages after lastDownloadedMessageID " + this.lastDownloadedMessageID);
            fetchMessages();
            return;
        }
        getPollingScheduler().onFetchFinish();
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "All messages fetched");
        int unreadMessageCount = getUnreadMessageCount();
        if (this.lastUnreadMessageCount != unreadMessageCount) {
            this.lastUnreadMessageCount = unreadMessageCount;
            Function0<Unit> function0 = this.unreadMessageCountUpdate;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void sendMessage$default(MessageManager messageManager, String str, List list, Boolean bool, int i, Object obj) throws MissingProviderException {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 4) != 0) {
            bool = null;
        }
        messageManager.sendMessage(str, list, bool);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void sendMessage(String messageText, List<Message.Attachment> attachments, Boolean isHidden) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(messageText, AlertTestTags.MESSAGE_TEXT);
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
        }
        EngagementContext engagementContext = ((EngagementContextFactory) obj).engagementContext();
        String str = attachments.isEmpty() ? Message.MESSAGE_TYPE_TEXT : Message.MESSAGE_TYPE_COMPOUND;
        Person person = this.senderProfile;
        if (person == null) {
            Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
            person = null;
        }
        String id = person.getId();
        Person person2 = this.senderProfile;
        if (person2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
            person2 = null;
        }
        Message message = new Message(null, null, str, new Sender(id, person2.getName(), null), messageText, attachments, Message.Status.Sending, true, isHidden, null, null, 0.0d, null, this.messageCustomData, 7683, null);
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

    public final void updateProfile(String name, String email) {
        if (name != null) {
            Apptentive.setPersonName(name);
        }
        if (email != null) {
            Apptentive.setPersonEmail(email);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void sendMessage(Message message) throws MissingProviderException {
        Intrinsics.checkNotNullParameter(message, "message");
        Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
        if (provider == null) {
            throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
        }
        Object obj = provider.get();
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
        }
        EngagementContext engagementContext = ((EngagementContextFactory) obj).engagementContext();
        this.messageRepository.addOrUpdateMessages(CollectionsKt.listOf(message));
        this.messagesSubject.setValue(this.messageRepository.getAllMessages());
        engagementContext.enqueuePayload(message.toMessagePayload());
        if (this.hasSentMessage) {
            return;
        }
        this.hasSentMessage = true;
        startPolling$default(this, false, 1, null);
    }

    public final void updateMessages(List<Message> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        this.messageRepository.addOrUpdateMessages(messages);
    }

    public static /* synthetic */ void sendAttachment$default(MessageManager messageManager, String str, Boolean bool, int i, Object obj) throws Throwable {
        if ((i & 2) != 0) {
            bool = null;
        }
        messageManager.sendAttachment(str, bool);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void sendAttachment(String uri, Boolean isHidden) throws Throwable {
        Unit unit;
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Person person = this.senderProfile;
            if (person == null) {
                Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
                person = null;
            }
            String id = person.getId();
            Person person2 = this.senderProfile;
            if (person2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
                person2 = null;
            }
            Message message = new Message(null, null, Message.MESSAGE_TYPE_COMPOUND, new Sender(id, person2.getName(), null), null, null, Message.Status.Sending, true, isHidden, null, null, 0.0d, null, null, 15907, null);
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
            }
            Message.Attachment attachmentCreateLocalStoredAttachment = FileUtil.INSTANCE.createLocalStoredAttachment(((EngagementContextFactory) obj).engagementContext().getAppActivity(), uri, message.getNonce());
            if (attachmentCreateLocalStoredAttachment != null) {
                attachmentCreateLocalStoredAttachment.setId(message.getNonce());
                message.setAttachments(CollectionsKt.listOf(attachmentCreateLocalStoredAttachment));
                sendMessage(message);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Issue with creating attachment file. Cannot send. Check logs.");
            }
        } catch (Exception e) {
            Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Failed to send an attachment message", e);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void sendHiddenAttachmentFromInputStream(InputStream inputStream, String mimeType) throws Throwable {
        Unit unit;
        Intrinsics.checkNotNullParameter(inputStream, "inputStream");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        try {
            Person person = this.senderProfile;
            if (person == null) {
                Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
                person = null;
            }
            String id = person.getId();
            Person person2 = this.senderProfile;
            if (person2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("senderProfile");
                person2 = null;
            }
            Message message = new Message(null, null, Message.MESSAGE_TYPE_COMPOUND, new Sender(id, person2.getName(), null), null, null, Message.Status.Sending, true, Boolean.TRUE, null, null, 0.0d, null, null, 15907, null);
            Provider provider = (Provider) DependencyProvider.INSTANCE.getLookup().get(EngagementContextFactory.class);
            if (provider == null) {
                throw new MissingProviderException("Provider is not registered: " + EngagementContextFactory.class, (Throwable) null, 2, (DefaultConstructorMarker) null);
            }
            Object obj = provider.get();
            if (obj == null) {
                throw new NullPointerException("null cannot be cast to non-null type apptentive.com.android.feedback.engagement.EngagementContextFactory");
            }
            Activity appActivity = ((EngagementContextFactory) obj).engagementContext().getAppActivity();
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
                Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Issue with creating attachment file. Cannot send. Check logs.");
            }
        } catch (Exception unused) {
            Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Failed to send a hidden attachment");
        }
    }

    public final void downloadAttachment(final Activity activity, final Message message, final Message.Attachment attachment) {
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
        messageCenterService.getAttachment(url, new Function1<Result<? extends byte[]>, Unit>() { // from class: apptentive.com.android.feedback.message.MessageManager.downloadAttachment.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) throws IOException {
                invoke((Result<byte[]>) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Result<byte[]> result) throws IOException {
                Message messageCopy;
                Intrinsics.checkNotNullParameter(result, "result");
                List<Message.Attachment> list3 = null;
                if (result instanceof Result.Success) {
                    Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Image fetched successfully");
                    FileUtil fileUtil = FileUtil.INSTANCE;
                    Activity activity2 = activity;
                    String id = attachment.getId();
                    if (id == null) {
                        id = UUIDUtils.generateUUID();
                    }
                    String strGenerateCacheFilePathFromNonceOrPrefix = fileUtil.generateCacheFilePathFromNonceOrPrefix(activity2, id, null);
                    fileUtil.writeFileData(strGenerateCacheFilePathFromNonceOrPrefix, (byte[]) ((Result.Success) result).getData());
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
                    Log.e(LogTags.INSTANCE.getMESSAGE_CENTER(), "Error retrieving image", ((Result.Error) result).getError());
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
    public final void onMessageCenterLaunchStatusChanged(boolean isActive) throws MissingProviderException {
        if (isActive) {
            this.messagesSubject.setValue(this.messageRepository.getAllMessages());
            fetchMessages();
        } else {
            this.messageRepository.saveMessages();
        }
        this.isMessageCenterInForeground = isActive;
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Message center foreground status " + isActive);
        if (this.hasSentMessage) {
            startPolling(true);
        }
    }

    public final List<Message> getAllMessages() {
        return (List) getMessages().getValue();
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

    public final void addUnreadMessageListener(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.unreadMessageCountUpdate = callback;
    }

    public final void updateMessageStatus(boolean isSuccess, PayloadData payloadData) {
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

    static /* synthetic */ void startPolling$default(MessageManager messageManager, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        messageManager.startPolling(z);
    }

    private final void startPolling(boolean resetPolling) {
        double fgPoll = this.isMessageCenterInForeground ? this.configuration.getMessageCenter().getFgPoll() : this.configuration.getMessageCenter().getBgPoll();
        Log.d(LogTags.INSTANCE.getMESSAGE_CENTER(), "Polling interval is set to " + fgPoll);
        getPollingScheduler().startPolling(fgPoll, resetPolling, new Function0<Unit>() { // from class: apptentive.com.android.feedback.message.MessageManager.startPolling.1
            {
                super(0);
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            public /* bridge */ /* synthetic */ Object invoke() throws MissingProviderException {
                m99invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: apptentive.com.android.core.MissingProviderException */
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m99invoke() throws MissingProviderException {
                MessageManager.this.fetchMessages();
            }
        });
    }

    private final void stopPolling() {
        getPollingScheduler().stopPolling();
    }
}
