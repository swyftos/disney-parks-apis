package co.ujet.android.twilio_chat;

import android.content.Context;
import co.ujet.android.modulemanager.common.chat.ChatAccessTokenFetcher;
import co.ujet.android.modulemanager.common.chat.ChatTransportUtil;
import co.ujet.android.modulemanager.common.chat.TaskVaMessageFetcher;
import co.ujet.android.modulemanager.entrypoints.chat.ChatMessage;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransport;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportListener;
import co.ujet.android.modulemanager.entrypoints.chat.ChatTransportState;
import co.ujet.android.modulemanager.entrypoints.chat.Constants;
import co.ujet.android.modulemanager.entrypoints.log.Logger;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.adobe.marketing.mobile.messaging.MessagingConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.twilio.conversations.Attributes;
import com.twilio.conversations.CallbackListener;
import com.twilio.conversations.Conversation;
import com.twilio.conversations.ConversationListener;
import com.twilio.conversations.ConversationsClient;
import com.twilio.conversations.ConversationsClientListener;
import com.twilio.conversations.Message;
import com.twilio.conversations.Participant;
import com.twilio.conversations.StatusListener;
import com.twilio.conversations.User;
import com.twilio.conversations.extensions.MessageBuilder;
import com.twilio.util.ErrorInfo;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.json.JSONObject;

/* JADX INFO: compiled from: TwilioChatTransport.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000Í\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\b\u0005*\u0001g\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u00042\u00020\u0005B;\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0002\u0010\u0012J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\tH\u0002J\b\u0010\"\u001a\u00020\u001dH\u0016J\u0010\u0010#\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010$\u001a\u00020\u001dH\u0002J\b\u0010%\u001a\u00020&H\u0016J\u0018\u0010'\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+H\u0002J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010,\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0018\u0010-\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)2\u0006\u0010.\u001a\u00020\tH\u0002J\u0010\u0010/\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)H\u0002J\u0010\u00100\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\tH\u0016J\u0010\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u000204H\u0016J\u0010\u00105\u001a\u00020\u001d2\u0006\u00106\u001a\u000207H\u0016J\u0010\u00108\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u00109\u001a\u00020\u001d2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010:\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010;\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010<\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010=\u001a\u00020>H\u0016J\u0010\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020AH\u0016J\u0010\u0010B\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)H\u0016J\u0010\u0010C\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)H\u0016J\u0018\u0010D\u001a\u00020\u001d2\u0006\u0010(\u001a\u00020)2\u0006\u0010E\u001a\u00020FH\u0016J \u0010G\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010H\u001a\u00020\t2\u0006\u0010I\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020AH\u0016J\b\u0010L\u001a\u00020\u001dH\u0016J\u0010\u0010M\u001a\u00020\u001d2\u0006\u0010N\u001a\u00020OH\u0016J\u0010\u0010P\u001a\u00020\u001d2\u0006\u0010N\u001a\u00020OH\u0016J\u0018\u0010Q\u001a\u00020\u001d2\u0006\u0010N\u001a\u00020O2\u0006\u0010=\u001a\u00020RH\u0016J\u0010\u0010S\u001a\u00020\u001d2\u0006\u00101\u001a\u00020\tH\u0016J\u0010\u0010T\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010U\u001a\u00020\u001dH\u0016J\b\u0010V\u001a\u00020\u001dH\u0016J\u0018\u0010W\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010N\u001a\u00020OH\u0016J\b\u0010X\u001a\u00020\u001dH\u0016J\u0018\u0010X\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010N\u001a\u00020OH\u0016J\b\u0010Y\u001a\u00020\u001dH\u0016J\u0010\u0010Z\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\\H\u0016J\u0010\u0010]\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\\H\u0016J\u0018\u0010^\u001a\u00020\u001d2\u0006\u0010[\u001a\u00020\\2\u0006\u0010E\u001a\u00020_H\u0016J\u0015\u0010`\u001a\u00020\u001d2\u0006\u0010a\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010bJ\u0010\u0010c\u001a\u00020\u001d2\u0006\u0010a\u001a\u00020\u0002H\u0016J\u0010\u0010d\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010e\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\tH\u0002J'\u0010f\u001a\b\u0012\u0004\u0012\u00028\u00000g*\u00020\u00112\u0006\u0010h\u001a\u00020\t2\u0006\u0010i\u001a\u00020\tH\u0002¢\u0006\u0002\u0010jR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lco/ujet/android/twilio_chat/TwilioChatTransport;", "T", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransport;", "Lcom/twilio/conversations/ConversationsClientListener;", "Lcom/twilio/conversations/ConversationListener;", "context", "Landroid/content/Context;", "channelSid", "", "chatTransportListener", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportListener;", "chatAccessTokenFetcher", "Lco/ujet/android/modulemanager/common/chat/ChatAccessTokenFetcher;", "taskVaMessageFetcher", "Lco/ujet/android/modulemanager/common/chat/TaskVaMessageFetcher;", "logger", "Lco/ujet/android/modulemanager/entrypoints/log/Logger;", "(Landroid/content/Context;Ljava/lang/String;Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportListener;Lco/ujet/android/modulemanager/common/chat/ChatAccessTokenFetcher;Lco/ujet/android/modulemanager/common/chat/TaskVaMessageFetcher;Lco/ujet/android/modulemanager/entrypoints/log/Logger;)V", "conversation", "Lcom/twilio/conversations/Conversation;", "conversationsClient", "Lcom/twilio/conversations/ConversationsClient;", "isFetchingAuthToken", "", "queuedMessagesToSend", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "shouldBeConnected", "cleanConversation", "", "cleanConversationsClient", "connect", "createConversationClient", "accessToken", "disconnect", "fetchLastMessages", "fetchTokenAndConnect", "getState", "Lco/ujet/android/modulemanager/entrypoints/chat/ChatTransportState;", "handleTaskVaMessage", "message", "Lcom/twilio/conversations/Message;", "messageId", "", "joinConversation", "notifyListener", MessagingConstants.ContentCard.UIKeys.CONTENT, "notifyMessageReceived", "onAddedToConversationNotification", "conversationSid", "onClientSynchronization", "synchronizationStatus", "Lcom/twilio/conversations/ConversationsClient$SynchronizationStatus;", "onConnectionStateChange", "connectionState", "Lcom/twilio/conversations/ConversationsClient$ConnectionState;", "onConversationAdded", "onConversationClientCreated", "onConversationDeleted", "onConversationSynchronizationChange", "onConversationUpdated", "reason", "Lcom/twilio/conversations/Conversation$UpdateReason;", "onError", "errorInfo", "Lcom/twilio/util/ErrorInfo;", "onMessageAdded", "onMessageDeleted", "onMessageUpdated", "updateReason", "Lcom/twilio/conversations/Message$UpdateReason;", "onNewMessageNotification", "messageSid", "messageIndex", "", "onNotificationFailed", "onNotificationSubscribed", "onParticipantAdded", "participant", "Lcom/twilio/conversations/Participant;", "onParticipantDeleted", "onParticipantUpdated", "Lcom/twilio/conversations/Participant$UpdateReason;", "onRemovedFromConversationNotification", "onSynchronizationChanged", "onTokenAboutToExpire", "onTokenExpired", "onTypingEnded", "onTypingStarted", "onTypingStopped", "onUserSubscribed", "user", "Lcom/twilio/conversations/User;", "onUserUnsubscribed", "onUserUpdated", "Lcom/twilio/conversations/User$UpdateReason;", "send", "chatMessage", "(Lco/ujet/android/modulemanager/entrypoints/chat/ChatMessage;)V", "sendMessagePreview", "setConversation", "updateAccessToken", "logStatus", "co/ujet/android/twilio_chat/TwilioChatTransport$logStatus$1", "success", AssuranceConstants.BlobKeys.RESPONSE_KEY_ERROR, "(Lco/ujet/android/modulemanager/entrypoints/log/Logger;Ljava/lang/String;Ljava/lang/String;)Lco/ujet/android/twilio_chat/TwilioChatTransport$logStatus$1;", "twilio_chat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nTwilioChatTransport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TwilioChatTransport.kt\nco/ujet/android/twilio_chat/TwilioChatTransport\n+ 2 ConversationsExtensions.kt\ncom/twilio/conversations/extensions/ConversationsExtensionsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,490:1\n415#2:491\n295#3,2:492\n*S KotlinDebug\n*F\n+ 1 TwilioChatTransport.kt\nco/ujet/android/twilio_chat/TwilioChatTransport\n*L\n134#1:491\n381#1:492,2\n*E\n"})
public final class TwilioChatTransport<T extends ChatMessage> implements ChatTransport<T>, ConversationsClientListener, ConversationListener {
    private final String channelSid;
    private final ChatAccessTokenFetcher chatAccessTokenFetcher;
    private final ChatTransportListener<T> chatTransportListener;
    private final Context context;
    private Conversation conversation;
    private ConversationsClient conversationsClient;
    private boolean isFetchingAuthToken;
    private final Logger logger;
    private final ConcurrentLinkedQueue<T> queuedMessagesToSend;
    private boolean shouldBeConnected;
    private final TaskVaMessageFetcher taskVaMessageFetcher;

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void onTypingStopped() {
    }

    public TwilioChatTransport(Context context, String str, ChatTransportListener<T> chatTransportListener, ChatAccessTokenFetcher chatAccessTokenFetcher, TaskVaMessageFetcher taskVaMessageFetcher, Logger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "channelSid");
        Intrinsics.checkNotNullParameter(chatTransportListener, "chatTransportListener");
        Intrinsics.checkNotNullParameter(chatAccessTokenFetcher, "chatAccessTokenFetcher");
        Intrinsics.checkNotNullParameter(taskVaMessageFetcher, "taskVaMessageFetcher");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.channelSid = str;
        this.chatTransportListener = chatTransportListener;
        this.chatAccessTokenFetcher = chatAccessTokenFetcher;
        this.taskVaMessageFetcher = taskVaMessageFetcher;
        this.logger = logger;
        this.queuedMessagesToSend = new ConcurrentLinkedQueue<>();
        ConversationsClient.setLogLevel(ConversationsClient.LogLevel.ERROR);
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void connect() {
        this.shouldBeConnected = true;
        fetchTokenAndConnect();
    }

    private final void fetchTokenAndConnect() {
        if (this.shouldBeConnected) {
            this.isFetchingAuthToken = true;
            this.chatTransportListener.onTransportStateChanged(getState());
            this.chatAccessTokenFetcher.fetch(Constants.TWILIO_CONVERSATIONS, new Function1<String, Unit>(this) { // from class: co.ujet.android.twilio_chat.TwilioChatTransport.fetchTokenAndConnect.1
                final /* synthetic */ TwilioChatTransport<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.this$0 = this;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(String str) {
                    Intrinsics.checkNotNullParameter(str, "accessToken");
                    ((TwilioChatTransport) this.this$0).isFetchingAuthToken = false;
                    if (!((TwilioChatTransport) this.this$0).shouldBeConnected) {
                        ((TwilioChatTransport) this.this$0).logger.i("Twilio chat token fetched, but transport should not be connected anymore", new Object[0]);
                    } else if (((TwilioChatTransport) this.this$0).conversationsClient != null) {
                        this.this$0.updateAccessToken(str);
                    } else {
                        this.this$0.createConversationClient(str);
                    }
                }
            }, new Function0<Unit>(this) { // from class: co.ujet.android.twilio_chat.TwilioChatTransport.fetchTokenAndConnect.2
                final /* synthetic */ TwilioChatTransport<T> this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.this$0 = this;
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m261invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m261invoke() {
                    ((TwilioChatTransport) this.this$0).isFetchingAuthToken = false;
                    ((TwilioChatTransport) this.this$0).logger.w("Failed to fetch Twilio chat access token", new Object[0]);
                    this.this$0.disconnect();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void createConversationClient(String accessToken) {
        ConversationsClient.create(this.context, accessToken, ConversationsClient.Properties.newBuilder().createProperties(), new CallbackListener() { // from class: co.ujet.android.twilio_chat.TwilioChatTransport$$ExternalSyntheticLambda2
            public final void onSuccess(Object obj) {
                TwilioChatTransport.createConversationClient$lambda$0(this.f$0, (ConversationsClient) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createConversationClient$lambda$0(TwilioChatTransport twilioChatTransport, ConversationsClient conversationsClient) {
        Intrinsics.checkNotNullParameter(twilioChatTransport, "this$0");
        Intrinsics.checkNotNullExpressionValue(conversationsClient, "it");
        twilioChatTransport.onConversationClientCreated(conversationsClient);
    }

    private final void onConversationClientCreated(ConversationsClient conversationsClient) {
        if (this.shouldBeConnected) {
            this.logger.i("Created Twilio ConversationsClient", new Object[0]);
            if (this.conversationsClient != null) {
                this.logger.d("Twilio ConversationsClient already exists so shutdown existing client", new Object[0]);
                ConversationsClient conversationsClient2 = this.conversationsClient;
                if (conversationsClient2 != null) {
                    conversationsClient2.removeListener(this);
                }
                ConversationsClient conversationsClient3 = this.conversationsClient;
                if (conversationsClient3 != null) {
                    conversationsClient3.shutdown();
                }
            }
            this.conversationsClient = conversationsClient;
            if (conversationsClient != null) {
                conversationsClient.addListener(this);
                return;
            }
            return;
        }
        this.logger.i("Created Twilio ConversationsClient while isNotFinished == false", new Object[0]);
        conversationsClient.shutdown();
    }

    public void onTokenAboutToExpire() {
        this.logger.w("Twilio conversations access token is about to expire", new Object[0]);
        fetchTokenAndConnect();
    }

    public void onTokenExpired() {
        this.logger.w("Twilio conversations access token expired", new Object[0]);
        fetchTokenAndConnect();
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void onTypingStarted() {
        Conversation conversation;
        if (!this.shouldBeConnected || (conversation = this.conversation) == null) {
            return;
        }
        conversation.typing();
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void send(final T chatMessage) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        if (this.shouldBeConnected) {
            if (this.conversation == null) {
                this.logger.w("Queued outbound message as the conversation is not initialized yet", new Object[0]);
                this.queuedMessagesToSend.offer(chatMessage);
                return;
            }
            ConversationsClient conversationsClient = this.conversationsClient;
            if ((conversationsClient != null ? conversationsClient.getConnectionState() : null) == ConversationsClient.ConnectionState.CONNECTED) {
                Conversation conversation = this.conversation;
                if ((conversation != null ? conversation.getSynchronizationStatus() : null) == Conversation.SynchronizationStatus.ALL) {
                    Conversation conversation2 = this.conversation;
                    if (conversation2 != null) {
                        Conversation.MessageBuilder messageBuilderPrepareMessage = conversation2.prepareMessage();
                        Intrinsics.checkNotNullExpressionValue(messageBuilderPrepareMessage, "prepareMessage(...)");
                        MessageBuilder messageBuilder = new MessageBuilder(messageBuilderPrepareMessage);
                        JSONObject json = chatMessage.toJson();
                        messageBuilder.setBody(json == null ? json.toString() : JSONObjectInstrumentation.toString(json));
                        Conversation.UnsentMessage unsentMessageBuild = messageBuilder.build();
                        if (unsentMessageBuild != null) {
                            unsentMessageBuild.send(new CallbackListener<Message>(this) { // from class: co.ujet.android.twilio_chat.TwilioChatTransport.send.2
                                final /* synthetic */ TwilioChatTransport<T> this$0;

                                {
                                    this.this$0 = this;
                                }

                                public void onSuccess(Message message) {
                                    Intrinsics.checkNotNullParameter(message, "message");
                                    ((TwilioChatTransport) this.this$0).logger.v("Message sent successfully: sid: %s, timestamp: %s", message.getSid(), message.getDateCreated());
                                    if (((TwilioChatTransport) this.this$0).shouldBeConnected) {
                                        ((TwilioChatTransport) this.this$0).chatTransportListener.onMessageSent(chatMessage);
                                    }
                                }

                                public void onError(ErrorInfo errorInfo) {
                                    Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                                    ((TwilioChatTransport) this.this$0).logger.w("Failed to send a message with error %d %s", Integer.valueOf(errorInfo.getCode()), errorInfo.getMessage());
                                    if (((TwilioChatTransport) this.this$0).shouldBeConnected) {
                                        ((TwilioChatTransport) this.this$0).chatTransportListener.onMessageSendFailed(chatMessage);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
            this.queuedMessagesToSend.offer(chatMessage);
            this.logger.d("Queued outbound message as the Conversation is not synchronized yet", new Object[0]);
        }
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public ChatTransportState getState() {
        ConversationsClient conversationsClient = this.conversationsClient;
        ConversationsClient.ConnectionState connectionState = conversationsClient != null ? conversationsClient.getConnectionState() : null;
        if (connectionState == ConversationsClient.ConnectionState.CONNECTED) {
            Conversation conversation = this.conversation;
            if ((conversation != null ? conversation.getSynchronizationStatus() : null) == Conversation.SynchronizationStatus.ALL) {
                Conversation conversation2 = this.conversation;
                if ((conversation2 != null ? conversation2.getStatus() : null) == Conversation.ConversationStatus.JOINED) {
                    return ChatTransportState.CONNECTED;
                }
            }
        }
        if (connectionState == ConversationsClient.ConnectionState.ERROR || ((connectionState == ConversationsClient.ConnectionState.DISCONNECTED && !this.isFetchingAuthToken) || connectionState == ConversationsClient.ConnectionState.DENIED || connectionState == ConversationsClient.ConnectionState.FATAL_ERROR || !this.shouldBeConnected)) {
            return ChatTransportState.DISCONNECTED;
        }
        return ChatTransportState.CONNECTING;
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void disconnect() {
        if (!this.shouldBeConnected) {
            this.logger.d("Can't disconnect an already disconnected Twilio ConversationClient", new Object[0]);
            return;
        }
        this.logger.d("Disconnecting Twilio Conversations Client", new Object[0]);
        cleanConversation();
        cleanConversationsClient();
        this.shouldBeConnected = false;
        this.chatTransportListener.onTransportStateChanged(getState());
    }

    @Override // co.ujet.android.modulemanager.entrypoints.chat.ChatTransport
    public void sendMessagePreview(ChatMessage chatMessage) {
        Conversation conversation;
        Participant participantByIdentity;
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Conversation conversation2 = this.conversation;
        if ((conversation2 != null ? conversation2.getSynchronizationStatus() : null) == Conversation.SynchronizationStatus.ALL && (conversation = this.conversation) != null) {
            ConversationsClient conversationsClient = this.conversationsClient;
            String myIdentity = conversationsClient != null ? conversationsClient.getMyIdentity() : null;
            if (myIdentity == null || (participantByIdentity = conversation.getParticipantByIdentity(myIdentity)) == null) {
                return;
            }
            participantByIdentity.setAttributes(new Attributes(chatMessage.toJson()), new StatusListener() { // from class: co.ujet.android.twilio_chat.TwilioChatTransport$$ExternalSyntheticLambda1
                public final void onSuccess() {
                    TwilioChatTransport.sendMessagePreview$lambda$2(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendMessagePreview$lambda$2(TwilioChatTransport twilioChatTransport) {
        Intrinsics.checkNotNullParameter(twilioChatTransport, "this$0");
        twilioChatTransport.logStatus(twilioChatTransport.logger, "Participant attributes were updated", "Failed to update participant attributes");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateAccessToken(String accessToken) {
        ConversationsClient conversationsClient;
        if (!this.shouldBeConnected || (conversationsClient = this.conversationsClient) == null) {
            return;
        }
        conversationsClient.updateToken(accessToken, logStatus(this.logger, "Updated Twilio conversations access token", "Failed to update Twilio conversations access token: "));
    }

    private final void cleanConversation() {
        this.queuedMessagesToSend.clear();
        Conversation conversation = this.conversation;
        if (conversation != null) {
            conversation.leave(logStatus(this.logger, "Successfully left Twilio conversation", "Failed to leave Twilio conversation: "));
            conversation.removeAllListeners();
        }
        this.conversation = null;
    }

    private final void cleanConversationsClient() {
        ConversationsClient conversationsClient = this.conversationsClient;
        if (conversationsClient != null) {
            conversationsClient.removeListener(this);
        }
        ConversationsClient conversationsClient2 = this.conversationsClient;
        if (conversationsClient2 != null) {
            conversationsClient2.shutdown();
        }
        this.conversationsClient = null;
    }

    public void onMessageAdded(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.shouldBeConnected) {
            this.logger.d("onMessageAdded with sid: %s, timestamp: %s", message.getSid(), message.getDateCreated());
            notifyMessageReceived(message);
        }
    }

    public void onMessageUpdated(Message message, Message.UpdateReason updateReason) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(updateReason, "updateReason");
        if (this.shouldBeConnected) {
            this.logger.d("onMessageUpdated with sid: %s by %s", message.getSid(), updateReason);
        }
    }

    public void onMessageDeleted(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (this.shouldBeConnected) {
            this.logger.d("onMessageDeleted %s", message.getSid());
        }
    }

    public void onConversationAdded(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.logger.v("onConversationAdded %s", conversation.getSid());
    }

    public void onConversationUpdated(Conversation conversation, Conversation.UpdateReason reason) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.logger.v("onConversationUpdated %s by %s", conversation.getSid(), reason);
    }

    public void onConversationDeleted(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.logger.v("onConversationDeleted %s", conversation.getSid());
    }

    public void onConversationSynchronizationChange(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (this.shouldBeConnected) {
            this.logger.d("Received onConversationSynchronizationChange callback " + conversation.getFriendlyName() + " : " + conversation.getSid() + " : " + conversation.getSynchronizationStatus(), new Object[0]);
            if (Intrinsics.areEqual(conversation.getSid(), this.channelSid) && conversation.getSynchronizationStatus() == Conversation.SynchronizationStatus.ALL) {
                while (this.queuedMessagesToSend.peek() != null) {
                    T tPoll = this.queuedMessagesToSend.poll();
                    if (tPoll != null) {
                        this.logger.d("Conversation is fully synchronized. Sending queued message: %s", tPoll);
                        send(tPoll);
                    }
                }
            }
        }
    }

    public void onParticipantAdded(Participant participant) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        if (this.shouldBeConnected) {
            this.logger.d("onParticipantAdded %s", participant.getIdentity());
            ChatTransportListener<T> chatTransportListener = this.chatTransportListener;
            String identity = participant.getIdentity();
            if (identity == null) {
                return;
            }
            chatTransportListener.onMemberJoined(identity);
        }
    }

    public void onParticipantUpdated(Participant participant, Participant.UpdateReason reason) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (this.shouldBeConnected) {
            this.logger.d("onParticipantUpdated %s by %s", participant.getIdentity(), reason);
        }
    }

    public void onParticipantDeleted(Participant participant) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        if (this.shouldBeConnected) {
            this.logger.d("onParticipantDeleted %s", participant.getIdentity());
            ChatTransportListener<T> chatTransportListener = this.chatTransportListener;
            String identity = participant.getIdentity();
            if (identity == null) {
                return;
            }
            chatTransportListener.onMemberLeft(identity);
        }
    }

    public void onTypingStarted(Conversation conversation, Participant participant) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(participant, "participant");
        if (this.shouldBeConnected) {
            ChatTransportListener<T> chatTransportListener = this.chatTransportListener;
            String identity = participant.getIdentity();
            if (identity == null) {
                return;
            }
            chatTransportListener.onTypingStarted(identity);
        }
    }

    public void onTypingEnded(Conversation conversation, Participant participant) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(participant, "participant");
        if (this.shouldBeConnected) {
            ChatTransportListener<T> chatTransportListener = this.chatTransportListener;
            String identity = participant.getIdentity();
            if (identity == null) {
                return;
            }
            chatTransportListener.onTypingEnded(identity);
        }
    }

    public void onSynchronizationChanged(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        this.logger.v("onSynchronizationChanged", new Object[0]);
    }

    public void onError(ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        this.logger.w("onError [%d] %s", Integer.valueOf(errorInfo.getCode()), errorInfo.getMessage());
    }

    public void onUserUpdated(User user, User.UpdateReason updateReason) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(updateReason, "updateReason");
        this.logger.v("onUserUpdated %s by %s", user.getIdentity(), updateReason);
    }

    public void onUserSubscribed(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.logger.v("onUserSubscribed %s", user.getIdentity());
    }

    public void onUserUnsubscribed(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.logger.v("onUserUnsubscribed %s", user.getIdentity());
    }

    public void onClientSynchronization(ConversationsClient.SynchronizationStatus synchronizationStatus) {
        Intrinsics.checkNotNullParameter(synchronizationStatus, "synchronizationStatus");
        if (this.shouldBeConnected) {
            this.logger.d("Received onClientSynchronization callback with status " + synchronizationStatus, new Object[0]);
            if (synchronizationStatus == ConversationsClient.SynchronizationStatus.COMPLETED) {
                joinConversation(this.channelSid);
            }
        }
    }

    public void onNewMessageNotification(String channelSid, String messageSid, long messageIndex) {
        Intrinsics.checkNotNullParameter(channelSid, "channelSid");
        Intrinsics.checkNotNullParameter(messageSid, "messageSid");
        this.logger.v("onNewMessageNotification channelSid: [%s] messageSid: [%s]", channelSid, messageSid);
    }

    public void onAddedToConversationNotification(String conversationSid) {
        Intrinsics.checkNotNullParameter(conversationSid, "conversationSid");
        this.logger.v("onAddedToConversationNotification channelSid: [%s]", this.channelSid);
    }

    public void onRemovedFromConversationNotification(String conversationSid) {
        Intrinsics.checkNotNullParameter(conversationSid, "conversationSid");
        this.logger.v("onRemovedFromConversationNotification channelSid: [%s]", this.channelSid);
    }

    private final void joinConversation(String channelSid) {
        List myConversations;
        ConversationsClient conversationsClient = this.conversationsClient;
        Conversation conversation = null;
        Object obj = null;
        conversation = null;
        if (conversationsClient != null && (myConversations = conversationsClient.getMyConversations()) != null) {
            for (Object obj2 : myConversations) {
                if (Intrinsics.areEqual(((Conversation) obj2).getSid(), channelSid)) {
                    obj = obj2;
                    break;
                }
            }
            conversation = (Conversation) obj;
        }
        if (conversation != null) {
            setConversation(conversation);
        } else {
            this.logger.w("Can't join Twilio conversation. Conversation not found: %s", channelSid);
        }
    }

    private final void setConversation(Conversation conversation) {
        if (this.shouldBeConnected) {
            this.conversation = conversation;
            try {
                conversation.addListener(this);
                if (conversation.getStatus() == Conversation.ConversationStatus.JOINED) {
                    this.chatTransportListener.onTransportStateChanged(getState());
                    fetchLastMessages(conversation);
                } else {
                    joinConversation(conversation);
                }
            } catch (IllegalStateException unused) {
                joinConversation(conversation);
            }
        }
    }

    private final void joinConversation(final Conversation conversation) {
        conversation.join(new StatusListener(this) { // from class: co.ujet.android.twilio_chat.TwilioChatTransport.joinConversation.1
            final /* synthetic */ TwilioChatTransport<T> this$0;

            {
                this.this$0 = this;
            }

            public void onSuccess() {
                ((TwilioChatTransport) this.this$0).chatTransportListener.onTransportStateChanged(this.this$0.getState());
                this.this$0.fetchLastMessages(conversation);
            }

            public void onError(ErrorInfo errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                ((TwilioChatTransport) this.this$0).logger.e("Failed to join conversation " + conversation.getSid() + ": " + errorInfo, new Object[0]);
                this.this$0.disconnect();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchLastMessages(Conversation conversation) {
        if (this.shouldBeConnected && conversation.getSynchronizationStatus() == Conversation.SynchronizationStatus.ALL) {
            conversation.getLastMessages(100, new CallbackListener() { // from class: co.ujet.android.twilio_chat.TwilioChatTransport$$ExternalSyntheticLambda0
                public final void onSuccess(Object obj) {
                    TwilioChatTransport.fetchLastMessages$lambda$6(this.f$0, (List) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchLastMessages$lambda$6(TwilioChatTransport twilioChatTransport, List list) {
        Intrinsics.checkNotNullParameter(twilioChatTransport, "this$0");
        Intrinsics.checkNotNullParameter(list, "messages");
        twilioChatTransport.logger.d("Last messages: %d", Integer.valueOf(list.size()));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            twilioChatTransport.notifyMessageReceived((Message) it.next());
        }
    }

    private final void notifyMessageReceived(Message message) {
        if (this.shouldBeConnected) {
            try {
                JSONObject jSONObject = new JSONObject(message.getBody());
                if (Intrinsics.areEqual(jSONObject.getString("type"), "server_message")) {
                    handleTaskVaMessage(message, jSONObject.getInt("message_id"));
                    return;
                }
                String body = message.getBody();
                Intrinsics.checkNotNullExpressionValue(body, "message.body");
                notifyListener(message, body);
            } catch (Exception e) {
                this.logger.w("Error processing message: " + e.getStackTrace(), new Object[0]);
            }
        }
    }

    private final void handleTaskVaMessage(final Message message, int messageId) {
        ChatTransportUtil.INSTANCE.handleTaskVaMessage(this.taskVaMessageFetcher, messageId, new Function1<String, Unit>(this) { // from class: co.ujet.android.twilio_chat.TwilioChatTransport.handleTaskVaMessage.1
            final /* synthetic */ TwilioChatTransport<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                Intrinsics.checkNotNullParameter(str, MessagingConstants.ContentCard.UIKeys.CONTENT);
                this.this$0.notifyListener(message, str);
            }
        }, new Function1<String, Unit>(this) { // from class: co.ujet.android.twilio_chat.TwilioChatTransport.handleTaskVaMessage.2
            final /* synthetic */ TwilioChatTransport<T> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.this$0 = this;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(String str) {
                ((TwilioChatTransport) this.this$0).logger.e("Error fetching task va message: " + str, new Object[0]);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyListener(Message message, String content) {
        ChatTransportListener<T> chatTransportListener = this.chatTransportListener;
        String sid = message.getSid();
        Intrinsics.checkNotNullExpressionValue(sid, "message.sid");
        String author = message.getAuthor();
        Intrinsics.checkNotNullExpressionValue(author, "message.author");
        Date dateCreatedAsDate = message.getDateCreatedAsDate();
        if (dateCreatedAsDate == null) {
            dateCreatedAsDate = new Date();
        }
        chatTransportListener.onMessageReceived(sid, content, author, dateCreatedAsDate, message.getMessageIndex());
    }

    public void onNotificationSubscribed() {
        this.logger.v("onNotificationSubscribed", new Object[0]);
    }

    public void onNotificationFailed(ErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        this.logger.v("onNotificationFailed [%d] %s", Integer.valueOf(errorInfo.getCode()), errorInfo.getMessage());
    }

    public void onConnectionStateChange(ConversationsClient.ConnectionState connectionState) {
        Intrinsics.checkNotNullParameter(connectionState, "connectionState");
        this.logger.d("onConnectionStateChange %s", connectionState.name());
        this.chatTransportListener.onTransportStateChanged(getState());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [co.ujet.android.twilio_chat.TwilioChatTransport$logStatus$1] */
    private final C01041 logStatus(final Logger logger, final String str, final String str2) {
        return new StatusListener() { // from class: co.ujet.android.twilio_chat.TwilioChatTransport.logStatus.1
            public void onSuccess() {
                logger.d(str, new Object[0]);
            }

            public void onError(ErrorInfo errorInfo) {
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                logger.w(str2 + errorInfo.getMessage(), new Object[0]);
            }
        };
    }
}
