package com.go.disney.disneycruise.chat.presentation.viewmodels;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.cache.DclDataStorage;
import com.go.disney.disneycruise.chat.analytics.ChatAnalytics;
import com.go.disney.disneycruise.chat.data.repository.ChatInboxRepository;
import com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import com.go.disney.disneycruise.onboard.settings.VirtualGuestServicesChatSettings;
import com.go.disney.disneycruise.util.EntryPointPreferences;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatInboxViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\"J\u0012\u0010F\u001a\u00020\u0016*\b\u0012\u0004\u0012\u0002000/H\u0002J\u0010\u0010G\u001a\u00020\u00162\u0006\u0010H\u001a\u000200H\u0002J\u000e\u0010!\u001a\u00020D2\u0006\u0010E\u001a\u00020\"J\u0006\u0010I\u001a\u00020DJ\u0006\u0010J\u001a\u00020DJ\u0006\u0010K\u001a\u00020DJ\u0006\u0010L\u001a\u00020\u0016J\u0006\u0010M\u001a\u00020\u0016J\u0006\u0010N\u001a\u00020DJ\u0006\u0010O\u001a\u00020DJ\u0006\u0010P\u001a\u00020DJ\u000e\u0010Q\u001a\u00020D2\u0006\u0010E\u001a\u00020\"R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0018R\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0018R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00160\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00158F¢\u0006\u0006\u001a\u0004\b#\u0010\u0018R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\"0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00158F¢\u0006\u0006\u001a\u0004\b'\u0010\u0018R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00160)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00160)¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R \u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0018R \u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000/0\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u0010\u0018R$\u00105\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00168F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0014\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00160\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0018R\u0014\u0010=\u001a\b\u0012\u0004\u0012\u00020&0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010>\u001a\b\u0012\u0004\u0012\u00020&0\u0015¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\u0018R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020&0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020&0\u0015¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\u0018¨\u0006R"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxViewModel;", "Landroidx/lifecycle/ViewModel;", "chatInboxRepository", "Lcom/go/disney/disneycruise/chat/data/repository/ChatInboxRepository;", "workgroupQueueRepository", "Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;", "virtualEntryChatRepository", "Lcom/go/disney/disneycruise/chat/data/repository/VirtualEntryChatRepository;", "virtualGuestServicesChatSettings", "Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesChatSettings;", "entryPointPreferences", "Lcom/go/disney/disneycruise/util/EntryPointPreferences;", "chatAnalytics", "Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;", "dclDataStorage", "Lcom/go/disney/disneycruise/cache/DclDataStorage;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/ChatInboxRepository;Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;Lcom/go/disney/disneycruise/chat/data/repository/VirtualEntryChatRepository;Lcom/go/disney/disneycruise/onboard/settings/VirtualGuestServicesChatSettings;Lcom/go/disney/disneycruise/util/EntryPointPreferences;Lcom/go/disney/disneycruise/chat/analytics/ChatAnalytics;Lcom/go/disney/disneycruise/cache/DclDataStorage;)V", "lastTimeExecution", "", "showMessagesAtTop", "Landroidx/lifecycle/LiveData;", "", "getShowMessagesAtTop", "()Landroidx/lifecycle/LiveData;", "_showMessagesAtTop", "Landroidx/lifecycle/MutableLiveData;", "scrollMessagesToTop", "getScrollMessagesToTop", "_scrollMessagesToTop", "scrollNotificationsToTop", "getScrollNotificationsToTop", "_scrollNotificationsToTop", "tabSelected", "", "getTabSelected", "_tabSelected", "chatIdLiveData", "", "getChatIdLiveData", "areAllMessagesRead", "Landroidx/lifecycle/MediatorLiveData;", "getAreAllMessagesRead", "()Landroidx/lifecycle/MediatorLiveData;", "areAllNotificationsRead", "getAreAllNotificationsRead", "messagesChatInboxContactLiveData", "", "Lcom/go/disney/disneycruise/chat/model/ChatInboxContact;", "getMessagesChatInboxContactLiveData", "notificationsChatInboxContactLiveData", "getNotificationsChatInboxContactLiveData", "value", "entryPointStatus", "getEntryPointStatus", "()Z", "setEntryPointStatus", "(Z)V", "_virtualGuestServicesChatEnabled", "virtualGuestServicesChatEnabled", "getVirtualGuestServicesChatEnabled", "_virtualGuestServicesEntryPointTitle", "virtualGuestServicesEntryPointTitle", "getVirtualGuestServicesEntryPointTitle", "_virtualGuestServicesEntryPointSubtitle", "virtualGuestServicesEntryPointSubtitle", "getVirtualGuestServicesEntryPointSubtitle", "tabClicked", "", "position", "isAllRead", "isMessageUnread", "chatInboxContact", "screenResumed", "validateVirtualGuestServicesEntryChatEnabled", "getVirtualGuestServicesEntryPointInfo", "isFirstTimeChatInboxOpen", "isLegalCopyDismissed", "legalCopyDismissed", "firstTimeChatInboxOpen", "trackMessageTabState", "trackTabState", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nChatInboxViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatInboxViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
public final class ChatInboxViewModel extends ViewModel {
    private final MutableLiveData<Boolean> _scrollMessagesToTop;
    private final MutableLiveData<Boolean> _scrollNotificationsToTop;
    private final MutableLiveData<Boolean> _showMessagesAtTop;
    private final MutableLiveData<Integer> _tabSelected;
    private final MutableLiveData<Boolean> _virtualGuestServicesChatEnabled;
    private final MutableLiveData<String> _virtualGuestServicesEntryPointSubtitle;
    private final MutableLiveData<String> _virtualGuestServicesEntryPointTitle;
    private final MediatorLiveData<Boolean> areAllMessagesRead;
    private final MediatorLiveData<Boolean> areAllNotificationsRead;
    private final ChatAnalytics chatAnalytics;
    private final ChatInboxRepository chatInboxRepository;
    private final DclDataStorage dclDataStorage;
    private final EntryPointPreferences entryPointPreferences;
    private long lastTimeExecution;
    private final VirtualEntryChatRepository virtualEntryChatRepository;
    private final LiveData<Boolean> virtualGuestServicesChatEnabled;
    private final VirtualGuestServicesChatSettings virtualGuestServicesChatSettings;
    private final LiveData<String> virtualGuestServicesEntryPointSubtitle;
    private final LiveData<String> virtualGuestServicesEntryPointTitle;
    private final WorkgroupQueueRepository workgroupQueueRepository;

    public ChatInboxViewModel(ChatInboxRepository chatInboxRepository, WorkgroupQueueRepository workgroupQueueRepository, VirtualEntryChatRepository virtualEntryChatRepository, VirtualGuestServicesChatSettings virtualGuestServicesChatSettings, EntryPointPreferences entryPointPreferences, ChatAnalytics chatAnalytics, DclDataStorage dclDataStorage) {
        Intrinsics.checkNotNullParameter(chatInboxRepository, "chatInboxRepository");
        Intrinsics.checkNotNullParameter(workgroupQueueRepository, "workgroupQueueRepository");
        Intrinsics.checkNotNullParameter(virtualEntryChatRepository, "virtualEntryChatRepository");
        Intrinsics.checkNotNullParameter(virtualGuestServicesChatSettings, "virtualGuestServicesChatSettings");
        Intrinsics.checkNotNullParameter(entryPointPreferences, "entryPointPreferences");
        Intrinsics.checkNotNullParameter(chatAnalytics, "chatAnalytics");
        Intrinsics.checkNotNullParameter(dclDataStorage, "dclDataStorage");
        this.chatInboxRepository = chatInboxRepository;
        this.workgroupQueueRepository = workgroupQueueRepository;
        this.virtualEntryChatRepository = virtualEntryChatRepository;
        this.virtualGuestServicesChatSettings = virtualGuestServicesChatSettings;
        this.entryPointPreferences = entryPointPreferences;
        this.chatAnalytics = chatAnalytics;
        this.dclDataStorage = dclDataStorage;
        this._showMessagesAtTop = new MutableLiveData<>();
        this._scrollMessagesToTop = new MutableLiveData<>();
        this._scrollNotificationsToTop = new MutableLiveData<>();
        this._tabSelected = new MutableLiveData<>();
        MediatorLiveData<Boolean> mediatorLiveData = new MediatorLiveData<>();
        this.areAllMessagesRead = mediatorLiveData;
        MediatorLiveData<Boolean> mediatorLiveData2 = new MediatorLiveData<>();
        this.areAllNotificationsRead = mediatorLiveData2;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this._virtualGuestServicesChatEnabled = mutableLiveData;
        this.virtualGuestServicesChatEnabled = mutableLiveData;
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>();
        this._virtualGuestServicesEntryPointTitle = mutableLiveData2;
        this.virtualGuestServicesEntryPointTitle = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this._virtualGuestServicesEntryPointSubtitle = mutableLiveData3;
        this.virtualGuestServicesEntryPointSubtitle = mutableLiveData3;
        mediatorLiveData.addSource(getMessagesChatInboxContactLiveData(), new ChatInboxViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatInboxViewModel._init_$lambda$0(this.f$0, (List) obj);
            }
        }));
        mediatorLiveData2.addSource(getNotificationsChatInboxContactLiveData(), new ChatInboxViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatInboxViewModel._init_$lambda$1(this.f$0, (List) obj);
            }
        }));
    }

    public final LiveData<Boolean> getShowMessagesAtTop() {
        return this._showMessagesAtTop;
    }

    public final LiveData<Boolean> getScrollMessagesToTop() {
        return this._scrollMessagesToTop;
    }

    public final LiveData<Boolean> getScrollNotificationsToTop() {
        return this._scrollNotificationsToTop;
    }

    public final LiveData<Integer> getTabSelected() {
        return this._tabSelected;
    }

    public final LiveData<String> getChatIdLiveData() {
        LiveData<String> guestChatNumber = this.chatInboxRepository.getGuestChatNumber();
        Intrinsics.checkNotNullExpressionValue(guestChatNumber, "getGuestChatNumber(...)");
        return guestChatNumber;
    }

    public final MediatorLiveData<Boolean> getAreAllMessagesRead() {
        return this.areAllMessagesRead;
    }

    public final MediatorLiveData<Boolean> getAreAllNotificationsRead() {
        return this.areAllNotificationsRead;
    }

    private final LiveData<List<ChatInboxContact>> getMessagesChatInboxContactLiveData() {
        LiveData<List<ChatInboxContact>> messageChatInboxContactLiveData = this.chatInboxRepository.getMessageChatInboxContactLiveData();
        Intrinsics.checkNotNullExpressionValue(messageChatInboxContactLiveData, "getMessageChatInboxContactLiveData(...)");
        return messageChatInboxContactLiveData;
    }

    private final LiveData<List<ChatInboxContact>> getNotificationsChatInboxContactLiveData() {
        LiveData<List<ChatInboxContact>> notificationChatInboxContactLiveData = this.chatInboxRepository.getNotificationChatInboxContactLiveData();
        Intrinsics.checkNotNullExpressionValue(notificationChatInboxContactLiveData, "getNotificationChatInboxContactLiveData(...)");
        return notificationChatInboxContactLiveData;
    }

    public final boolean getEntryPointStatus() {
        return this.entryPointPreferences.getEntryPointStatus();
    }

    public final void setEntryPointStatus(boolean z) {
        this.entryPointPreferences.setEntryPointStatus(z);
    }

    public final LiveData<Boolean> getVirtualGuestServicesChatEnabled() {
        return this.virtualGuestServicesChatEnabled;
    }

    public final LiveData<String> getVirtualGuestServicesEntryPointTitle() {
        return this.virtualGuestServicesEntryPointTitle;
    }

    public final LiveData<String> getVirtualGuestServicesEntryPointSubtitle() {
        return this.virtualGuestServicesEntryPointSubtitle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(ChatInboxViewModel chatInboxViewModel, List list) {
        MediatorLiveData<Boolean> mediatorLiveData = chatInboxViewModel.areAllMessagesRead;
        Intrinsics.checkNotNull(list);
        mediatorLiveData.setValue(Boolean.valueOf(chatInboxViewModel.isAllRead(list)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$1(ChatInboxViewModel chatInboxViewModel, List list) {
        MediatorLiveData<Boolean> mediatorLiveData = chatInboxViewModel.areAllNotificationsRead;
        Intrinsics.checkNotNull(list);
        mediatorLiveData.setValue(Boolean.valueOf(chatInboxViewModel.isAllRead(list)));
        return Unit.INSTANCE;
    }

    public final void tabClicked(int position) {
        if (position == 0) {
            this._scrollMessagesToTop.setValue(Boolean.TRUE);
            this._scrollMessagesToTop.setValue(Boolean.FALSE);
        } else if (1 == position) {
            this._scrollNotificationsToTop.setValue(Boolean.TRUE);
            this._scrollNotificationsToTop.setValue(Boolean.FALSE);
        }
    }

    private final boolean isAllRead(List<ChatInboxContact> list) {
        Object next;
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!isMessageUnread((ChatInboxContact) next));
        return ((ChatInboxContact) next) == null;
    }

    private final boolean isMessageUnread(ChatInboxContact chatInboxContact) {
        return (TextUtils.isEmpty(chatInboxContact.getMessageBody()) || chatInboxContact.getOwnMessage() || StringsKt.equals("Read", chatInboxContact.getMessageStatus(), true)) ? false : true;
    }

    public final void tabSelected(int position) {
        this._tabSelected.setValue(Integer.valueOf(position));
    }

    public final void screenResumed() {
        this._showMessagesAtTop.setValue(Boolean.TRUE);
        this._showMessagesAtTop.setValue(Boolean.FALSE);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel$validateVirtualGuestServicesEntryChatEnabled$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatInboxViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel$validateVirtualGuestServicesEntryChatEnabled$1", f = "ChatInboxViewModel.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nChatInboxViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatInboxViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxViewModel$validateVirtualGuestServicesEntryChatEnabled$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
    static final class C13331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C13331(Continuation<? super C13331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatInboxViewModel.this.new C13331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualEntryChatRepository virtualEntryChatRepository = ChatInboxViewModel.this.virtualEntryChatRepository;
                this.label = 1;
                obj = virtualEntryChatRepository.getEntryChatInfo(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ChatInboxViewModel.this._virtualGuestServicesChatEnabled.setValue(Boxing.boxBoolean(ChatInboxViewModel.this.virtualGuestServicesChatSettings.isFeatureEnabled() && ((VirtualGuestServicesInfo.ChatEntryInfo) obj) != null));
            return Unit.INSTANCE;
        }
    }

    public final void validateVirtualGuestServicesEntryChatEnabled() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C13331(null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel$getVirtualGuestServicesEntryPointInfo$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatInboxViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel$getVirtualGuestServicesEntryPointInfo$1", f = "ChatInboxViewModel.kt", i = {}, l = {136, 137}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nChatInboxViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatInboxViewModel.kt\ncom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxViewModel$getVirtualGuestServicesEntryPointInfo$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,171:1\n1#2:172\n*E\n"})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatInboxViewModel.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0077  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutableLiveData mutableLiveData;
            MutableLiveData mutableLiveData2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableLiveData = ChatInboxViewModel.this._virtualGuestServicesEntryPointTitle;
                VirtualEntryChatRepository virtualEntryChatRepository = ChatInboxViewModel.this.virtualEntryChatRepository;
                this.L$0 = mutableLiveData;
                this.label = 1;
                obj = virtualEntryChatRepository.getEntryChatInfo(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                mutableLiveData = (MutableLiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutableLiveData2 = (MutableLiveData) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            VirtualGuestServicesInfo.ChatEntryInfo chatEntryInfo = (VirtualGuestServicesInfo.ChatEntryInfo) obj;
            mutableLiveData2.setValue(chatEntryInfo != null ? chatEntryInfo.getSections().get(0).getSubtitle() : null);
            return Unit.INSTANCE;
            VirtualGuestServicesInfo.ChatEntryInfo chatEntryInfo2 = (VirtualGuestServicesInfo.ChatEntryInfo) obj;
            mutableLiveData.setValue(chatEntryInfo2 != null ? chatEntryInfo2.getSections().get(0).getTitle() : null);
            MutableLiveData mutableLiveData3 = ChatInboxViewModel.this._virtualGuestServicesEntryPointSubtitle;
            VirtualEntryChatRepository virtualEntryChatRepository2 = ChatInboxViewModel.this.virtualEntryChatRepository;
            this.L$0 = mutableLiveData3;
            this.label = 2;
            Object entryChatInfo = virtualEntryChatRepository2.getEntryChatInfo(this);
            if (entryChatInfo != coroutine_suspended) {
                obj = entryChatInfo;
                mutableLiveData2 = mutableLiveData3;
                VirtualGuestServicesInfo.ChatEntryInfo chatEntryInfo3 = (VirtualGuestServicesInfo.ChatEntryInfo) obj;
                mutableLiveData2.setValue(chatEntryInfo3 != null ? chatEntryInfo3.getSections().get(0).getSubtitle() : null);
                return Unit.INSTANCE;
            }
            return coroutine_suspended;
        }
    }

    public final void getVirtualGuestServicesEntryPointInfo() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    public final boolean isFirstTimeChatInboxOpen() {
        return this.dclDataStorage.isFirstTimeChatInboxOpen();
    }

    public final boolean isLegalCopyDismissed() {
        return this.dclDataStorage.isLegalCopyDismissed();
    }

    public final void legalCopyDismissed() {
        this.dclDataStorage.legalCopyDismissed();
    }

    public final void firstTimeChatInboxOpen() {
        this.dclDataStorage.firstTimeChatInboxOpen();
    }

    public final void trackMessageTabState() {
        trackTabState(0);
    }

    public final void trackTabState(int position) {
        if (SystemClock.elapsedRealtime() - this.lastTimeExecution < 1000) {
            return;
        }
        this.lastTimeExecution = SystemClock.elapsedRealtime();
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C13321(position, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel$trackTabState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ChatInboxViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel$trackTabState$1", f = "ChatInboxViewModel.kt", i = {0}, l = {157}, m = "invokeSuspend", n = {"state"}, s = {"L$0"})
    static final class C13321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $position;
        Object L$0;
        int label;
        final /* synthetic */ ChatInboxViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C13321(int i, ChatInboxViewModel chatInboxViewModel, Continuation<? super C13321> continuation) {
            super(2, continuation);
            this.$position = i;
            this.this$0 = chatInboxViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C13321(this.$position, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C13321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str2 = this.$position == 0 ? AnalyticsConstants.MESSAGES_CHAT_TAB_STATE : AnalyticsConstants.NOTIFICATIONS_CHAT_TAB_STATE;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                ChatInboxViewModel$trackTabState$1$count$1 chatInboxViewModel$trackTabState$1$count$1 = new ChatInboxViewModel$trackTabState$1$count$1(str2, this.this$0, null);
                this.L$0 = str2;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(io2, chatInboxViewModel$trackTabState$1$count$1, this);
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                str = str2;
                obj = objWithContext;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            this.this$0.chatAnalytics.trackChatMessagesTabState(str, String.valueOf(((Number) obj).intValue()));
            return Unit.INSTANCE;
        }
    }
}
