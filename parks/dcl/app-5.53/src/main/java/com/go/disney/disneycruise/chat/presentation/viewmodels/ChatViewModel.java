package com.go.disney.disneycruise.chat.presentation.viewmodels;

import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import androidx.lifecycle.ViewModel;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.Contact;
import com.go.disney.disneycruise.chat.data.remote.UserDataValues;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMarkerManager;
import com.go.disney.disneycruise.chat.data.remote.smack.ChatMessagesStateManager;
import com.go.disney.disneycruise.chat.data.remote.smack.OutGoingMessageManager;
import com.go.disney.disneycruise.chat.data.remote.smack.RosterManager;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.GroupChatManager;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.domain.ConversationState;
import com.go.disney.disneycruise.chat.domain.ConversationUseCasesImpl;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.chat.model.ChatThreadInfo;
import com.go.disney.disneycruise.chat.model.ConversationContactState;
import com.go.disney.disneycruise.chat.presentation.ui.notifications.ChatNotificationsManager;
import com.go.disney.disneycruise.chat.presentation.ui.vo.ChatUnreadMessage;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.google.common.base.Strings;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.packet.Message;
import org.jivesoftware.smackx.chatstates.ChatState;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Instrumented
public class ChatViewModel extends ViewModel {
    private static final String DEBUG_TAG = "smack - " + ChatViewModel.class.getSimpleName();
    private final MediatorLiveData<String> activeChatId;
    private final MediatorLiveData<Boolean> chatConversationStateLiveData;
    private final LiveData<String> chatIdLiveData;
    private final ChatMarkerManager chatMarkerManager;
    private final ChatMessageRepository chatMessageRepository;
    private LiveData<List<ChatItemMessage>> chatMessagesLiveData;
    private final MediatorLiveData<List<ChatItemMessage>> chatMessagesMediator;
    private final ChatMessagesStateManager chatMessagesStateManager;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ChatNotificationsManager chatNotificationsManager;
    private final MediatorLiveData<ChatThreadInfo> chatThreadInfoMediatorLiveData;
    private volatile boolean composing;
    private final MediatorLiveData<Pair<String, ChatState>> composingLiveData;
    private final Handler composingTimeOutHandler;
    private final ContactRepository contactRepository;
    private final LiveData<ConversationContactState> conversationContactStateLiveData;
    private final LiveData<String> conversationTypeLiveData;
    private final ConversationUseCasesImpl conversationUseCases;
    private final GroupChatManager groupChatManager;
    private final LiveData<Boolean> hasGroupChatContactsBlocked;
    private final LiveData<Boolean> hasOneToOneChatContactsBlocked;
    private final Runnable informComposingTimeOutRunnable;
    private final MutableLiveData<Boolean> lookupFinishedLiveData;
    private final OutGoingMessageManager outGoingMessageManager;
    private final RemoteConfig remoteConfig;
    private final Runnable removeComposingDotsTimeOutRunnable;
    private final RosterManager rosterManager;
    private final LiveData<List<Contact>> selectedContactsLiveData;
    private final UserDataValues userDataValues;
    private boolean isWorkgroupchat = false;
    private boolean chatErrorAlreadyTracked = false;

    ChatViewModel(ChatMessageRepository chatMessageRepository, final ContactRepository contactRepository, OutGoingMessageManager outGoingMessageManager, GroupChatManager groupChatManager, RosterManager rosterManager, ChatMarkerManager chatMarkerManager, RemoteConfig remoteConfig, ChatMessagesStateManager chatMessagesStateManager, ChatNotificationsManager chatNotificationsManager, ConversationUseCasesImpl conversationUseCases, ChatMetricsAnalytics chatMetricsAnalytics, UserDataValues userDataValues) {
        this.chatMessageRepository = chatMessageRepository;
        this.contactRepository = contactRepository;
        this.outGoingMessageManager = outGoingMessageManager;
        this.groupChatManager = groupChatManager;
        this.rosterManager = rosterManager;
        this.chatMarkerManager = chatMarkerManager;
        this.remoteConfig = remoteConfig;
        this.chatMessagesStateManager = chatMessagesStateManager;
        this.chatNotificationsManager = chatNotificationsManager;
        this.conversationUseCases = conversationUseCases;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.userDataValues = userDataValues;
        MediatorLiveData<ChatThreadInfo> mediatorLiveData = new MediatorLiveData<>();
        this.chatThreadInfoMediatorLiveData = mediatorLiveData;
        this.lookupFinishedLiveData = new MutableLiveData<>();
        this.composingTimeOutHandler = new Handler();
        this.informComposingTimeOutRunnable = new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.informPausedState();
            }
        };
        this.removeComposingDotsTimeOutRunnable = new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.updateComposingState();
            }
        };
        this.composing = false;
        this.composingLiveData = new MediatorLiveData<>();
        this.chatMessagesMediator = new MediatorLiveData<>();
        this.activeChatId = new MediatorLiveData<>();
        MediatorLiveData<Boolean> mediatorLiveData2 = new MediatorLiveData<>();
        this.chatConversationStateLiveData = mediatorLiveData2;
        clearConversationUseCasesValues();
        this.selectedContactsLiveData = conversationUseCases.getSelectedContacts();
        LiveData<String> conversationId = conversationUseCases.getConversationId();
        this.chatIdLiveData = conversationId;
        LiveData<String> conversationType = conversationUseCases.getConversationType();
        this.conversationTypeLiveData = conversationType;
        mediatorLiveData.addSource(conversationType, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda3
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$0((String) obj);
            }
        });
        mediatorLiveData2.addSource(mediatorLiveData, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda4
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$2(contactRepository, (ChatThreadInfo) obj);
            }
        });
        this.hasGroupChatContactsBlocked = Transformations.switchMap(conversationId, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda5
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$3((String) obj);
            }
        });
        this.hasOneToOneChatContactsBlocked = Transformations.switchMap(conversationId, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda6
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$4((String) obj);
            }
        });
        Objects.requireNonNull(contactRepository);
        this.conversationContactStateLiveData = Transformations.switchMap(conversationId, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda7
            public final Object invoke(Object obj) {
                return contactRepository.getConversationContactState((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(String str) {
        if (str == null) {
            return;
        }
        this.chatThreadInfoMediatorLiveData.setValue(new ChatThreadInfo(str, Message.Type.headline.toString().equals(str) ? this.remoteConfig.getShipMessageStatus() : ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(final ContactRepository contactRepository, ChatThreadInfo chatThreadInfo) {
        this.chatConversationStateLiveData.removeSource(this.chatThreadInfoMediatorLiveData);
        this.chatConversationStateLiveData.addSource(this.chatIdLiveData, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda9
            public final void onChanged(Object obj) {
                this.f$0.lambda$new$1(contactRepository, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(ContactRepository contactRepository, String str) {
        MediatorLiveData<Boolean> mediatorLiveData = this.chatConversationStateLiveData;
        LiveData<Boolean> chatConversationStateLiveData = contactRepository.getChatConversationStateLiveData(str);
        final MediatorLiveData<Boolean> mediatorLiveData2 = this.chatConversationStateLiveData;
        Objects.requireNonNull(mediatorLiveData2);
        mediatorLiveData.addSource(chatConversationStateLiveData, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda14
            public final void onChanged(Object obj) {
                mediatorLiveData2.setValue((Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LiveData lambda$new$3(String str) {
        return this.contactRepository.hasBlockedContactsByChatIdAndChatType(str, Message.Type.groupchat.name());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LiveData lambda$new$4(String str) {
        return this.contactRepository.hasBlockedContactsByChatIdAndChatType(str, Message.Type.chat.name());
    }

    private void clearConversationUseCasesValues() {
        this.conversationUseCases.setConversationType(null);
        this.conversationUseCases.setConversationId("");
    }

    private void setUpChatMessagesMediator() {
        this.chatMessagesMediator.addSource(this.chatIdLiveData, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda13
            public final void onChanged(Object obj) {
                this.f$0.lambda$setUpChatMessagesMediator$7((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpChatMessagesMediator$7(final String str) {
        LiveData<List<ChatItemMessage>> liveData = this.chatMessagesLiveData;
        if (liveData != null) {
            this.chatMessagesMediator.removeSource(liveData);
        }
        if (TextUtils.isEmpty(str)) {
            this.conversationUseCases.setConversationState(ConversationState.BACKGROUNDED);
        } else {
            final LiveData<Boolean> liveDataUpdateToDisplayedMessages = this.chatMarkerManager.updateToDisplayedMessages(str);
            this.chatMessagesMediator.addSource(liveDataUpdateToDisplayedMessages, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda16
                public final void onChanged(Object obj) {
                    this.f$0.lambda$setUpChatMessagesMediator$6(liveDataUpdateToDisplayedMessages, str, (Boolean) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpChatMessagesMediator$6(LiveData liveData, String str, Boolean bool) {
        this.chatMessagesMediator.removeSource(liveData);
        removeNotifications();
        LiveData<List<ChatItemMessage>> chatMessages = this.chatMessageRepository.getChatMessages(str);
        this.chatMessagesLiveData = chatMessages;
        this.chatMessagesMediator.addSource(chatMessages, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda18
            public final void onChanged(Object obj) {
                this.f$0.lambda$setUpChatMessagesMediator$5((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setUpChatMessagesMediator$5(List list) {
        if (list != null) {
            LogInstrumentation.d(DEBUG_TAG, "number of messages: " + list.size() + "");
        }
        this.chatMessagesMediator.setValue(list);
        this.composingLiveData.removeSource(this.chatMessagesStateManager.getComposingLiveData());
        this.composingLiveData.addSource(this.chatMessagesStateManager.getComposingLiveData(), new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda19
            public final void onChanged(Object obj) {
                this.f$0.onChatMessagesStateChanged((Pair) obj);
            }
        });
    }

    private void removeNotifications() {
        if (TextUtils.isEmpty((CharSequence) this.chatIdLiveData.getValue())) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$removeNotifications$8();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$removeNotifications$8() {
        this.chatNotificationsManager.removeUnreadConversation((String) this.chatIdLiveData.getValue());
    }

    public void setChatId(final String chatId) {
        if (!chatId.isEmpty()) {
            setLookupFinishedLiveData();
            setIsWorkgroupChat(chatId);
        }
        this.conversationUseCases.setConversationId(chatId);
    }

    public void trackPushNotification(long chatNumber, final String messageId, String status) {
        try {
            ChatUnreadMessage chatUnreadMessage = (ChatUnreadMessage) Executors.newSingleThreadExecutor().submit(new Callable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f$0.lambda$trackPushNotification$9(messageId);
                }
            }).get();
            chatUnreadMessage.setReceiverChatId(Long.toString(chatNumber));
            if (chatUnreadMessage.isPushReceived()) {
                this.chatMessageRepository.trackPushNotification(chatUnreadMessage, status);
            }
        } catch (Exception e) {
            LogInstrumentation.d(DEBUG_TAG, "Exception " + e.getMessage());
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ ChatUnreadMessage lambda$trackPushNotification$9(String str) throws Exception {
        return this.chatMessageRepository.getUnreadMessage(str);
    }

    public void setLookupFinishedLiveData() {
        this.lookupFinishedLiveData.setValue(Boolean.TRUE);
        this.conversationUseCases.setConversationState(ConversationState.ACTIVE);
    }

    public void sendMessage(final String message) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda15
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.lambda$sendMessage$10(message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendMessage$10(String str) throws Throwable {
        sendMessage(str, false);
    }

    public void retrySendMessage(final ChatItemMessage message) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                this.f$0.lambda$retrySendMessage$11(message);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$retrySendMessage$11(ChatItemMessage chatItemMessage) throws Throwable {
        this.chatMessageRepository.deleteMessage(chatItemMessage.getStanzaId(), chatItemMessage.getThreadId());
        sendMessage(chatItemMessage.getMessage(), true);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    private void sendMessage(final String message, boolean isRetry) throws Throwable {
        String str = (String) this.chatIdLiveData.getValue();
        if (TextUtils.isEmpty(str)) {
            LogInstrumentation.e(DEBUG_TAG, "something went wrong: chatId NULL when trying to send a message.");
            throw new IllegalStateException("something went wrong: chatId NULL when trying to send a message.");
        }
        if (isOneOnOneMessage()) {
            addReceiverToRosterIfNeeded(str);
            this.outGoingMessageManager.executeSendMessageProcess(message, str, Message.Type.chat);
        } else if (isGroupChatMessage()) {
            if (this.contactRepository.isGroupCreated((String) this.chatIdLiveData.getValue()) && !isRetry) {
                this.groupChatManager.sendGroupChatMessage(str, message);
            } else {
                this.groupChatManager.startGroupCreationProcess(buildIdListFromContactList(getSelectedContactList()), str, message);
            }
        }
    }

    private boolean isOneOnOneMessage() {
        return (getSelectedContactList().size() == 0 && Message.Type.chat.name().equals(this.conversationTypeLiveData.getValue())) || (getSelectedContactList().size() == 1 && !Message.Type.groupchat.name().equals(this.conversationTypeLiveData.getValue()));
    }

    private boolean isGroupChatMessage() {
        return Message.Type.groupchat.name().equals(this.conversationTypeLiveData.getValue());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    private void addReceiverToRosterIfNeeded(final String receiver) throws SmackException.NotConnectedException {
        if (!CollectionsUtils.isNullOrEmpty((Collection) this.chatMessagesMediator.getValue()) || this.contactRepository.getContact(receiver).isAddedToRoster()) {
            return;
        }
        this.rosterManager.addUserToRoster(receiver);
    }

    public void selectContact(final Contact contact) {
        this.contactRepository.saveContact(contact);
        this.conversationUseCases.selectContact(contact);
    }

    public void deselectContact(final Contact contact) {
        this.conversationUseCases.deselectContact(contact);
    }

    private List<Contact> getSelectedContactList() {
        List<Contact> list = (List) this.selectedContactsLiveData.getValue();
        return list == null ? new ArrayList() : list;
    }

    private List<String> buildIdListFromContactList(List<Contact> contacts) {
        ArrayList arrayList = new ArrayList();
        Iterator<Contact> it = contacts.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getId());
        }
        return arrayList;
    }

    public void userStoppedTyping() {
        this.composingTimeOutHandler.removeCallbacks(this.informComposingTimeOutRunnable);
        this.composingTimeOutHandler.postDelayed(this.informComposingTimeOutRunnable, 1500L);
    }

    public void informComposingState() {
        if (Message.Type.chat.name().equals(this.conversationTypeLiveData.getValue()) || this.isWorkgroupchat) {
            this.composing = true;
            informChatState(ChatState.composing);
        }
    }

    public void informPausedState() {
        if (this.composing) {
            if (Message.Type.chat.name().equals(this.conversationTypeLiveData.getValue()) || this.isWorkgroupchat) {
                informChatState(ChatState.paused);
                this.composing = false;
            }
        }
    }

    private void informChatState(final ChatState chatState) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda8
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
            /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
            @Override // java.lang.Runnable
            public final void run() throws SmackException.NotConnectedException, SmackException.NotLoggedInException {
                this.f$0.lambda$informChatState$12(chatState);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotLoggedInException */
    public /* synthetic */ void lambda$informChatState$12(ChatState chatState) throws SmackException.NotConnectedException, SmackException.NotLoggedInException {
        String str = (String) this.chatIdLiveData.getValue();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.chatMessagesStateManager.sendChatState(str, chatState, Boolean.valueOf(this.isWorkgroupchat));
        } catch (Exception e) {
            trackExceptionErrors(e);
        }
    }

    public void trackExceptionErrors(Exception e) {
        this.chatMetricsAnalytics.recordHandledException(e);
        if (!this.chatErrorAlreadyTracked) {
            setChatErrorAlreadyTracked(true);
            this.chatMetricsAnalytics.trackUserNotConnectedToOF(this.userDataValues, e.getMessage(), "openFireConnectionError");
        }
        e.printStackTrace();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onChatMessagesStateChanged(final Pair<String, ChatState> pair) {
        if (pair == null) {
            this.composingLiveData.setValue((Object) null);
            return;
        }
        ChatState chatState = ChatState.composing;
        Object obj = pair.second;
        if (chatState == obj) {
            this.composingLiveData.setValue(pair);
            return;
        }
        if (ChatState.paused == obj) {
            this.composingTimeOutHandler.removeCallbacks(this.removeComposingDotsTimeOutRunnable);
            this.composingTimeOutHandler.postDelayed(this.removeComposingDotsTimeOutRunnable, 1500L);
        } else if (ChatState.active == obj) {
            this.composingTimeOutHandler.removeCallbacks(this.removeComposingDotsTimeOutRunnable);
            this.composingLiveData.setValue(pair);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateComposingState() {
        this.composingLiveData.setValue((Pair) this.chatMessagesStateManager.getComposingLiveData().getValue());
    }

    public void setActiveChatId(final String chatId) {
        if (TextUtils.isEmpty(chatId)) {
            this.conversationUseCases.setConversationState(ConversationState.BACKGROUNDED);
            return;
        }
        this.conversationUseCases.setConversationState(ConversationState.ACTIVE);
        final LiveData<Boolean> liveDataUpdateToDisplayedMessages = this.chatMarkerManager.updateToDisplayedMessages(chatId);
        this.activeChatId.addSource(liveDataUpdateToDisplayedMessages, new Observer() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda11
            public final void onChanged(Object obj) {
                this.f$0.lambda$setActiveChatId$13(liveDataUpdateToDisplayedMessages, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setActiveChatId$13(LiveData liveData, Boolean bool) {
        this.activeChatId.removeSource(liveData);
        removeNotifications();
    }

    public void recordGetEllipsizeTextException(StringIndexOutOfBoundsException exception, Map<String, Object> attributes) {
        this.chatMetricsAnalytics.recordHandledException(exception, attributes);
    }

    private void setIsWorkgroupChat(final String chatId) {
        Executors.newSingleThreadExecutor().submit(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatViewModel$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setIsWorkgroupChat$14(chatId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setIsWorkgroupChat$14(String str) {
        this.isWorkgroupchat = !Strings.isNullOrEmpty(this.contactRepository.getWorkgroupId(str));
    }

    public LiveData<String> getActiveChatIdLiveData() {
        return this.activeChatId;
    }

    public LiveData<Pair<String, ChatState>> getComposingLiveData() {
        return this.composingLiveData;
    }

    public List<Contact> getContactsSearchResult(String input) {
        return this.contactRepository.getContactsSearchResult(input, buildIdListFromContactList(getSelectedContactList()));
    }

    public LiveData<List<ChatItemMessage>> getChatMessages() {
        return this.chatMessagesMediator;
    }

    public LiveData<String> getChatIdLiveData() {
        return this.chatIdLiveData;
    }

    public LiveData<String> getConversationTypeLiveData() {
        return this.conversationTypeLiveData;
    }

    public LiveData<ChatThreadInfo> getChatThreadInfoLiveData() {
        return this.chatThreadInfoMediatorLiveData;
    }

    public LiveData<Boolean> getHasOneToOneChatContactsBlocked() {
        return this.hasOneToOneChatContactsBlocked;
    }

    public LiveData<Boolean> getHasGroupChatContactsBlocked() {
        return this.hasGroupChatContactsBlocked;
    }

    public LiveData<ConversationContactState> getConversationContactStateLiveData() {
        return this.conversationContactStateLiveData;
    }

    public LiveData<Boolean> getChatConversationStatusLiveData() {
        return this.chatConversationStateLiveData;
    }

    public LiveData<List<Contact>> getSelectedContactsLiveData() {
        return this.selectedContactsLiveData;
    }

    public LiveData<List<String>> getSelectedContactsNicknameLiveData() {
        return this.conversationUseCases.getSelectedContactsNickname();
    }

    public LiveData<Boolean> getLookupFinishedLiveData() {
        return this.lookupFinishedLiveData;
    }

    public void fetchData() {
        setUpChatMessagesMediator();
    }

    public void setChatErrorAlreadyTracked(boolean chatErrorAlreadyTracked) {
        this.chatErrorAlreadyTracked = chatErrorAlreadyTracked;
    }
}
