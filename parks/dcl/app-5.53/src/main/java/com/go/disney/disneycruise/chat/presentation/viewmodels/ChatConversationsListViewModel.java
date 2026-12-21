package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.ChatContactType;
import com.go.disney.disneycruise.chat.analytics.ChatMetricsAnalytics;
import com.go.disney.disneycruise.chat.data.database.entities.WorkgroupQueue;
import com.go.disney.disneycruise.chat.data.repository.ChatInboxRepository;
import com.go.disney.disneycruise.chat.data.repository.ContactRepository;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import com.go.disney.disneycruise.chat.presentation.fragments.ChatType;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionProcessViewState;
import com.go.disney.disneycruise.onboard.data.acceptance.AcceptanceServiceManager;
import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: ChatConversationsListViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J)\u0010'\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\"2\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020%0$¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\u0016¢\u0006\u0004\b)\u0010\u0018J\r\u0010+\u001a\u00020*¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00102R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00103R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00104R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00105R*\u00108\u001a\u0002062\u0006\u00107\u001a\u0002068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=Rp\u0010A\u001a^\u0012(\u0012&\u0012\f\u0012\n ?*\u0004\u0018\u00010\u001b0\u001b ?*\u0012\u0012\f\u0012\n ?*\u0004\u0018\u00010\u001b0\u001b\u0018\u00010@0\u001a ?*.\u0012(\u0012&\u0012\f\u0012\n ?*\u0004\u0018\u00010\u001b0\u001b ?*\u0012\u0012\f\u0012\n ?*\u0004\u0018\u00010\u001b0\u001b\u0018\u00010@0\u001a\u0018\u00010>0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR \u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020C0@0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010BR#\u0010F\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0@0E8\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\"\u0010J\u001a\u00020*8F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bJ\u0010,\"\u0004\bL\u0010M¨\u0006N"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatConversationsListViewModel;", "Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatBaseViewModel;", "Lcom/go/disney/disneycruise/chat/data/repository/ChatInboxRepository;", "chatInboxRepository", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "shipConnectivityLiveData", "Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;", "workgroupQueueRepository", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "deskSelectionRepository", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "chatMetricsAnalytics", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "acceptanceServiceManager", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "childPermissionManager", "Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;", "minorPermissionsSettings", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "contactRepository", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/ChatInboxRepository;Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;)V", "", "initChatInboxContactLiveData", "()V", "removeSourcesChatInboxContactLiveData", "", "Lcom/go/disney/disneycruise/chat/model/ChatInboxContact;", "updateChatInboxContactLiveData", "()Ljava/util/List;", "", "workgroupIdInQueue", "createChatInboxContactInQueue", "(Ljava/lang/String;)Lcom/go/disney/disneycruise/chat/model/ChatInboxContact;", "Ljava/lang/StringIndexOutOfBoundsException;", "exception", "", "", "attributes", "recordGetEllipsizeTextException", "(Ljava/lang/StringIndexOutOfBoundsException;Ljava/util/Map;)V", "getAcceptance", "", "isFeatureMinorEnabled", "()Z", "Lcom/go/disney/disneycruise/chat/data/repository/ChatInboxRepository;", "Lcom/go/disney/disneycruise/util/ShipConnectivityLiveData;", "Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "Lcom/go/disney/disneycruise/chat/analytics/ChatMetricsAnalytics;", "Lcom/go/disney/disneycruise/onboard/data/acceptance/AcceptanceServiceManager;", "Lcom/go/disney/disneycruise/onboard/data/childpermission/ChildPermissionManager;", "Lcom/go/disney/disneycruise/onboard/settings/MinorPermissionsSettings;", "Lcom/go/disney/disneycruise/chat/data/repository/ContactRepository;", "Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatType;", "value", "chatType", "Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatType;", "getChatType", "()Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatType;", "setChatType", "(Lcom/go/disney/disneycruise/chat/presentation/fragments/ChatType;)V", "Landroidx/lifecycle/LiveData;", "kotlin.jvm.PlatformType", "", "messageChatInboxContactLiveData", "Landroidx/lifecycle/LiveData;", "Lcom/go/disney/disneycruise/chat/data/database/entities/WorkgroupQueue;", "workgroupQueueLiveData", "Landroidx/lifecycle/MediatorLiveData;", "chatInboxContactLiveData", "Landroidx/lifecycle/MediatorLiveData;", "getChatInboxContactLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "isShipConnectivityEnabled", "Z", "setShipConnectivityEnabled", "(Z)V", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChatConversationsListViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatConversationsListViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/ChatConversationsListViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n774#2:124\n865#2,2:125\n1863#2,2:128\n1#3:127\n*S KotlinDebug\n*F\n+ 1 ChatConversationsListViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/ChatConversationsListViewModel\n*L\n82#1:124\n82#1:125,2\n85#1:128,2\n*E\n"})
public final class ChatConversationsListViewModel extends ChatBaseViewModel {
    private final AcceptanceServiceManager acceptanceServiceManager;
    private final MediatorLiveData<List<ChatInboxContact>> chatInboxContactLiveData;
    private final ChatInboxRepository chatInboxRepository;
    private final ChatMetricsAnalytics chatMetricsAnalytics;
    private ChatType chatType;
    private final ChildPermissionManager childPermissionManager;
    private final ContactRepository contactRepository;
    private final DeskSelectionRepository deskSelectionRepository;
    private final LiveData<List<ChatInboxContact>> messageChatInboxContactLiveData;
    private final MinorPermissionsSettings minorPermissionsSettings;
    private final ShipConnectivityLiveData shipConnectivityLiveData;
    private final LiveData<List<WorkgroupQueue>> workgroupQueueLiveData;
    private final WorkgroupQueueRepository workgroupQueueRepository;

    public ChatConversationsListViewModel(ChatInboxRepository chatInboxRepository, ShipConnectivityLiveData shipConnectivityLiveData, WorkgroupQueueRepository workgroupQueueRepository, DeskSelectionRepository deskSelectionRepository, ChatMetricsAnalytics chatMetricsAnalytics, AcceptanceServiceManager acceptanceServiceManager, ChildPermissionManager childPermissionManager, MinorPermissionsSettings minorPermissionsSettings, ContactRepository contactRepository) {
        Intrinsics.checkNotNullParameter(chatInboxRepository, "chatInboxRepository");
        Intrinsics.checkNotNullParameter(shipConnectivityLiveData, "shipConnectivityLiveData");
        Intrinsics.checkNotNullParameter(workgroupQueueRepository, "workgroupQueueRepository");
        Intrinsics.checkNotNullParameter(deskSelectionRepository, "deskSelectionRepository");
        Intrinsics.checkNotNullParameter(chatMetricsAnalytics, "chatMetricsAnalytics");
        Intrinsics.checkNotNullParameter(acceptanceServiceManager, "acceptanceServiceManager");
        Intrinsics.checkNotNullParameter(childPermissionManager, "childPermissionManager");
        Intrinsics.checkNotNullParameter(minorPermissionsSettings, "minorPermissionsSettings");
        Intrinsics.checkNotNullParameter(contactRepository, "contactRepository");
        this.chatInboxRepository = chatInboxRepository;
        this.shipConnectivityLiveData = shipConnectivityLiveData;
        this.workgroupQueueRepository = workgroupQueueRepository;
        this.deskSelectionRepository = deskSelectionRepository;
        this.chatMetricsAnalytics = chatMetricsAnalytics;
        this.acceptanceServiceManager = acceptanceServiceManager;
        this.childPermissionManager = childPermissionManager;
        this.minorPermissionsSettings = minorPermissionsSettings;
        this.contactRepository = contactRepository;
        setBaseContactRepository(contactRepository);
        getMinorContactList();
        this.chatType = ChatType.MESSAGES;
        this.messageChatInboxContactLiveData = chatInboxRepository.getMessageChatInboxContactLiveData();
        this.workgroupQueueLiveData = workgroupQueueRepository.getWorkgroupQueueLiveData();
        this.chatInboxContactLiveData = new MediatorLiveData<>();
    }

    public final void setChatType(ChatType chatType) {
        Intrinsics.checkNotNullParameter(chatType, "value");
        this.chatType = chatType;
        initChatInboxContactLiveData();
    }

    public final boolean isShipConnectivityEnabled() {
        return this.shipConnectivityLiveData.isConnected();
    }

    public final void recordGetEllipsizeTextException(StringIndexOutOfBoundsException exception, Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        this.chatMetricsAnalytics.recordHandledException(exception, attributes);
    }

    public final MediatorLiveData<List<ChatInboxContact>> getChatInboxContactLiveData() {
        return this.chatInboxContactLiveData;
    }

    private final void initChatInboxContactLiveData() {
        removeSourcesChatInboxContactLiveData();
        if (ChatType.MESSAGES == this.chatType) {
            this.chatInboxContactLiveData.addSource(this.messageChatInboxContactLiveData, new ChatConversationsListViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatConversationsListViewModel$$ExternalSyntheticLambda0
                public final Object invoke(Object obj) {
                    return ChatConversationsListViewModel.initChatInboxContactLiveData$lambda$0(this.f$0, (List) obj);
                }
            }));
            this.chatInboxContactLiveData.addSource(this.workgroupQueueLiveData, new ChatConversationsListViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatConversationsListViewModel$$ExternalSyntheticLambda1
                public final Object invoke(Object obj) {
                    return ChatConversationsListViewModel.initChatInboxContactLiveData$lambda$1(this.f$0, (List) obj);
                }
            }));
        } else {
            this.chatInboxContactLiveData.addSource(this.chatInboxRepository.getNotificationChatInboxContactLiveData(), new ChatConversationsListViewModel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatConversationsListViewModel$$ExternalSyntheticLambda2
                public final Object invoke(Object obj) {
                    return ChatConversationsListViewModel.initChatInboxContactLiveData$lambda$2(this.f$0, (List) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initChatInboxContactLiveData$lambda$0(ChatConversationsListViewModel chatConversationsListViewModel, List list) {
        chatConversationsListViewModel.chatInboxContactLiveData.setValue(chatConversationsListViewModel.updateChatInboxContactLiveData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initChatInboxContactLiveData$lambda$1(ChatConversationsListViewModel chatConversationsListViewModel, List list) {
        chatConversationsListViewModel.chatInboxContactLiveData.setValue(chatConversationsListViewModel.updateChatInboxContactLiveData());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initChatInboxContactLiveData$lambda$2(ChatConversationsListViewModel chatConversationsListViewModel, List list) {
        chatConversationsListViewModel.chatInboxContactLiveData.setValue(list);
        return Unit.INSTANCE;
    }

    private final void removeSourcesChatInboxContactLiveData() {
        this.chatInboxContactLiveData.removeSource(this.messageChatInboxContactLiveData);
        this.chatInboxContactLiveData.removeSource(this.workgroupQueueLiveData);
        this.chatInboxContactLiveData.removeSource(this.chatInboxRepository.getNotificationChatInboxContactLiveData());
    }

    private final List<ChatInboxContact> updateChatInboxContactLiveData() {
        ArrayList arrayList;
        ChatInboxContact chatInboxContact;
        Object next;
        List<ChatInboxContact> list = (List) this.messageChatInboxContactLiveData.getValue();
        if (list != null) {
            arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((ChatInboxContact) obj).getWorkgroupState(), "IN_QUEUE")) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            if (arrayList.isEmpty()) {
                arrayList = null;
            }
            if (arrayList != null) {
                list.removeAll(arrayList);
            }
        }
        List<WorkgroupQueue> list2 = (List) this.workgroupQueueLiveData.getValue();
        if (list2 != null) {
            for (WorkgroupQueue workgroupQueue : list2) {
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((ChatInboxContact) next).getWorkgroupId(), workgroupQueue.getWorkgroupId()));
                    chatInboxContact = (ChatInboxContact) next;
                } else {
                    chatInboxContact = null;
                }
                if (chatInboxContact != null) {
                    chatInboxContact.setWorkgroupState("IN_QUEUE");
                    if (list != null) {
                        list.remove(chatInboxContact);
                        list.add(0, chatInboxContact);
                    }
                } else {
                    BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new ChatConversationsListViewModel$updateChatInboxContactLiveData$3$2$2(list, this, workgroupQueue, null), 3, (Object) null);
                }
            }
        }
        return list == null ? new ArrayList() : list;
    }

    public final void getAcceptance() {
        MediatorLiveData<ChildPermissionProcessViewState> childPermissionViewStateLiveData = getChildPermissionViewStateLiveData();
        if (childPermissionViewStateLiveData != null) {
            childPermissionViewStateLiveData.setValue(ChildPermissionProcessViewState.Loading.INSTANCE);
        }
        getUserAcceptance(this.acceptanceServiceManager, this.childPermissionManager);
    }

    public final boolean isFeatureMinorEnabled() {
        return this.minorPermissionsSettings.isMinorPermissionFeatureEnabled();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChatInboxContact createChatInboxContactInQueue(String workgroupIdInQueue) {
        List listListOf = CollectionsKt.listOf(this.deskSelectionRepository.getWorkGroupName(workgroupIdInQueue));
        String type = ChatContactType.HELP_DESK.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return new ChatInboxContact(workgroupIdInQueue, null, listListOf, false, false, type, null, null, null, null, false, null, false, false, workgroupIdInQueue, "IN_QUEUE", 16346, null);
    }
}
