package com.go.disney.disneycruise.chat.presentation.viewmodels;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import com.go.disney.disneycruise.chat.R$string;
import com.go.disney.disneycruise.chat.analytics.ChatGroupContactDetailsAnalytics;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.ChatConversation;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.GroupChatManager;
import com.go.disney.disneycruise.chat.data.repository.ChatConversationRepository;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.model.ChatContact;
import com.go.disney.disneycruise.chat.model.ChatGroupContactDetails;
import com.go.disney.disneycruise.chat.model.ChatItemMessage;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.vo.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public class ChatGroupDetailViewModel extends AndroidViewModel {
    private LiveData<ChatConversation> chatConversationLiveData;
    private final ChatConversationRepository chatConversationRepository;
    private final ChatGroupContactDetailsAnalytics chatGroupContactDetailsAnalytics;
    private final MutableLiveData<String> chatIdInput;
    private LiveData<List<ChatItemMessage>> chatMessagesLiveData;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private final ContactRepository contactRepository;
    private final LiveData<List<ChatGroupContactDetails>> fullGroupContactDetailListLiveData;
    private final GroupChatManager groupChatManager;
    private final LiveData<List<ChatGroupContactDetails>> groupContactDetailsLiveData;
    private LiveData<List<ChatContact>> groupMembersLiveData;
    private MutableLiveData<Resource<Object>> leaveGroupLiveData;
    private final ChatMessageRepository messageRepository;
    private MutableLiveData<Resource<Object>> rejoinGroupLiveData;
    private ShipConnectivityLiveData shipConnectivityLiveData;

    public ChatGroupDetailViewModel(final Application application, final ContactRepository contactRepository, ChatMessageRepository messageRepository, ChatConversationRepository chatConversationRepository, GroupChatManager groupChatManager, ShipConnectivityLiveData shipConnectivityLiveData, ChatMetricsAnalytics chatMetricsAnalytics, ChatGroupContactDetailsAnalytics chatGroupContactDetailsAnalytics) {
        super(application);
        this.contactRepository = contactRepository;
        this.messageRepository = messageRepository;
        this.chatConversationRepository = chatConversationRepository;
        this.groupChatManager = groupChatManager;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.chatIdInput = mutableLiveData;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.chatGroupContactDetailsAnalytics = chatGroupContactDetailsAnalytics;
        this.leaveGroupLiveData = new MutableLiveData<>();
        this.rejoinGroupLiveData = new MutableLiveData<>();
        Objects.requireNonNull(contactRepository);
        this.groupMembersLiveData = Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return contactRepository.getChatContactListByChatId((String) obj);
            }
        });
        Objects.requireNonNull(messageRepository);
        this.chatMessagesLiveData = Transformations.switchMap(mutableLiveData, new ChatContactDetailViewModel$$ExternalSyntheticLambda1(messageRepository));
        Objects.requireNonNull(contactRepository);
        this.chatConversationLiveData = Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return contactRepository.getChatConversationByChatId((String) obj);
            }
        });
        Objects.requireNonNull(contactRepository);
        LiveData<List<ChatGroupContactDetails>> liveDataSwitchMap = Transformations.switchMap(mutableLiveData, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return contactRepository.getGroupContactDetailsLiveData((String) obj);
            }
        });
        this.groupContactDetailsLiveData = liveDataSwitchMap;
        this.fullGroupContactDetailListLiveData = Transformations.map(Transformations.switchMap(liveDataSwitchMap, new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$0(contactRepository, (List) obj);
            }
        }), new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.lambda$new$1(application, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ LiveData lambda$new$0(ContactRepository contactRepository, List list) {
        return contactRepository.getUserGroupStatusLiveData(this.chatIdInput.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List lambda$new$1(Application application, Boolean bool) {
        ChatGroupContactDetails chatGroupContactDetails = new ChatGroupContactDetails();
        chatGroupContactDetails.setNickname(application.getString(R$string.chat_group_contact_details_me_nickname));
        chatGroupContactDetails.setJoinedGroupStatus(bool != null ? bool.booleanValue() : false);
        ArrayList arrayList = new ArrayList();
        arrayList.add(chatGroupContactDetails);
        arrayList.addAll(this.groupContactDetailsLiveData.getValue());
        return arrayList;
    }

    public void setChatId(String chatId) {
        this.chatIdInput.setValue(chatId);
    }

    public ShipConnectivityLiveData getShipConnectivityLiveData() {
        return this.shipConnectivityLiveData;
    }

    public LiveData<List<ChatItemMessage>> getChatMessagesLiveData() {
        return this.chatMessagesLiveData;
    }

    public LiveData<List<ChatGroupContactDetails>> getFullGroupContactDetailListLiveData() {
        return this.fullGroupContactDetailListLiveData;
    }

    public void clearMessages() {
        if (this.chatIdInput.getValue() == null) {
            return;
        }
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$clearMessages$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearMessages$2() {
        String value = this.chatIdInput.getValue();
        this.chatConversationRepository.updateMessagesFetchPoint(value, this.groupChatManager.getServerTime());
        this.messageRepository.deleteAllMessagesFromChat(value);
    }

    public void leaveGroup() {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$leaveGroup$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$leaveGroup$3() {
        try {
            this.groupChatManager.leaveGroupChat(this.chatIdInput.getValue());
            this.leaveGroupLiveData.postValue(Resource.success(null));
        } catch (Exception e) {
            this.leaveGroupLiveData.postValue(Resource.error(e.toString(), null));
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    public void rejoinGroup() {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatGroupDetailViewModel$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$rejoinGroup$4();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$rejoinGroup$4() {
        try {
            this.groupChatManager.rejoinGroupChat(this.chatIdInput.getValue());
            this.rejoinGroupLiveData.postValue(Resource.success(null));
        } catch (Exception e) {
            this.rejoinGroupLiveData.postValue(Resource.error(e.toString(), null));
            this.chatMetricsAnalytics.recordHandledException(e);
        }
    }

    public void trackState() {
        this.chatGroupContactDetailsAnalytics.trackState();
    }

    public void trackActionForLeaveGroup() {
        this.chatGroupContactDetailsAnalytics.trackActionForLeaveGroup();
    }

    public void trackActionForRejoinGroup() {
        this.chatGroupContactDetailsAnalytics.trackActionForRejoinGroup();
    }

    public void trackActionForConfirmLeaveGroup() {
        this.chatGroupContactDetailsAnalytics.trackActionForConfirmLeaveGroup();
    }

    public void trackActionForCancelLeaveGroup() {
        this.chatGroupContactDetailsAnalytics.trackActionForCancelLeaveGroup();
    }

    public void trackActionForClearMessage() {
        this.chatGroupContactDetailsAnalytics.trackActionForClearMessage();
    }

    public void trackActionForYesClearMessage() {
        this.chatGroupContactDetailsAnalytics.trackActionForYesClearMessage();
    }

    public void trackActionForNoClearMessage() {
        this.chatGroupContactDetailsAnalytics.trackActionForNoClearMessage();
    }
}
