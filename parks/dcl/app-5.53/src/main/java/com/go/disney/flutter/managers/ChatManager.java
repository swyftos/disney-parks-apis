package com.go.disney.flutter.managers;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.repository.ChatMessageRepository;
import com.go.disney.disneycruise.util.RefreshSchedulerLiveData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ChatManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\fJ\u0013\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR(\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/go/disney/flutter/managers/ChatManager;", "", "Lcom/go/disney/disneycruise/chat/data/repository/ChatMessageRepository;", "chatMessageRepository", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;", "refreshSchedulerLiveData", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/ChatMessageRepository;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;)V", "", "setUpChat", "()V", "setupUnreadMessagesCountLiveData", "Landroidx/lifecycle/LiveData;", "", "getChatNotificationCounterLiveData", "()Landroidx/lifecycle/LiveData;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/go/disney/disneycruise/chat/data/repository/ChatMessageRepository;", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lcom/go/disney/disneycruise/util/RefreshSchedulerLiveData;", "Landroidx/lifecycle/MediatorLiveData;", "unreadMessagesCountLiveData", "Landroidx/lifecycle/MediatorLiveData;", "getUnreadMessagesCountLiveData", "()Landroidx/lifecycle/MediatorLiveData;", "setUnreadMessagesCountLiveData", "(Landroidx/lifecycle/MediatorLiveData;)V", "unreadMessagesCountRepoResultLiveData", "Landroidx/lifecycle/LiveData;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nChatManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChatManager.kt\ncom/go/disney/flutter/managers/ChatManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n1#2:46\n*E\n"})
public final /* data */ class ChatManager {
    private final ChatMessageRepository chatMessageRepository;
    private final GuestData guestData;
    private final RefreshSchedulerLiveData refreshSchedulerLiveData;
    private MediatorLiveData<Integer> unreadMessagesCountLiveData;
    private LiveData<Integer> unreadMessagesCountRepoResultLiveData;

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatManager)) {
            return false;
        }
        ChatManager chatManager = (ChatManager) other;
        return Intrinsics.areEqual(this.chatMessageRepository, chatManager.chatMessageRepository) && Intrinsics.areEqual(this.guestData, chatManager.guestData) && Intrinsics.areEqual(this.refreshSchedulerLiveData, chatManager.refreshSchedulerLiveData);
    }

    public int hashCode() {
        return (((this.chatMessageRepository.hashCode() * 31) + this.guestData.hashCode()) * 31) + this.refreshSchedulerLiveData.hashCode();
    }

    public String toString() {
        return "ChatManager(chatMessageRepository=" + this.chatMessageRepository + ", guestData=" + this.guestData + ", refreshSchedulerLiveData=" + this.refreshSchedulerLiveData + ")";
    }

    @Inject
    public ChatManager(ChatMessageRepository chatMessageRepository, GuestData guestData, RefreshSchedulerLiveData refreshSchedulerLiveData) {
        Intrinsics.checkNotNullParameter(chatMessageRepository, "chatMessageRepository");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(refreshSchedulerLiveData, "refreshSchedulerLiveData");
        this.chatMessageRepository = chatMessageRepository;
        this.guestData = guestData;
        this.refreshSchedulerLiveData = refreshSchedulerLiveData;
        this.unreadMessagesCountLiveData = new MediatorLiveData<>();
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(0);
        this.unreadMessagesCountRepoResultLiveData = mutableLiveData;
    }

    public final void setUpChat() {
        this.unreadMessagesCountLiveData.removeSource(this.refreshSchedulerLiveData);
        this.unreadMessagesCountLiveData.addSource(this.refreshSchedulerLiveData, new ChatManager$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.flutter.managers.ChatManager$$ExternalSyntheticLambda0
            public final Object invoke(Object obj) {
                return ChatManager.setUpChat$lambda$1(this.f$0, (Boolean) obj);
            }
        }));
        this.unreadMessagesCountLiveData.removeSource(this.guestData.isDeactivatedLiveData());
        this.unreadMessagesCountLiveData.addSource(this.guestData.isDeactivatedLiveData(), new ChatManager$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.flutter.managers.ChatManager$$ExternalSyntheticLambda1
            public final Object invoke(Object obj) {
                return ChatManager.setUpChat$lambda$2(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpChat$lambda$1(ChatManager chatManager, Boolean bool) {
        chatManager.setupUnreadMessagesCountLiveData();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setUpChat$lambda$2(ChatManager chatManager, Boolean bool) {
        if (bool != null && bool.booleanValue()) {
            chatManager.unreadMessagesCountLiveData.setValue(0);
        }
        return Unit.INSTANCE;
    }

    public final void setupUnreadMessagesCountLiveData() {
        this.unreadMessagesCountLiveData.removeSource(this.unreadMessagesCountRepoResultLiveData);
        LiveData<Integer> unreadMessagesCountLiveData = this.chatMessageRepository.getUnreadMessagesCountLiveData(String.valueOf(this.guestData.getChatNumber()));
        this.unreadMessagesCountRepoResultLiveData = unreadMessagesCountLiveData;
        this.unreadMessagesCountLiveData.addSource(unreadMessagesCountLiveData, new ChatManager$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.flutter.managers.ChatManager$$ExternalSyntheticLambda2
            public final Object invoke(Object obj) {
                return ChatManager.setupUnreadMessagesCountLiveData$lambda$3(this.f$0, (Integer) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupUnreadMessagesCountLiveData$lambda$3(ChatManager chatManager, Integer num) {
        MediatorLiveData<Integer> mediatorLiveData = chatManager.unreadMessagesCountLiveData;
        if (!chatManager.guestData.isAuthenticated()) {
            num = 0;
        }
        mediatorLiveData.setValue(num);
        return Unit.INSTANCE;
    }

    public final LiveData<Integer> getChatNotificationCounterLiveData() {
        return this.unreadMessagesCountLiveData;
    }
}
