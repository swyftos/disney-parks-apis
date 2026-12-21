package com.go.disney.disneycruise.chat.presentation.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.data.remote.smack.groupchat.SmackGroupChatHelper;
import com.go.disney.disneycruise.chat.data.repository.DeskSelectionRepository;
import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.chat.model.ChatInboxViewState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: ChatInboxNavigationViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/go/disney/disneycruise/chat/presentation/viewmodels/ChatInboxNavigationViewModel;", "Landroidx/lifecycle/ViewModel;", "deskSelectionRepository", "Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;", "workgroupQueueRepository", "Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;", "smackGroupChatHelper", "Lcom/go/disney/disneycruise/chat/data/remote/smack/groupchat/SmackGroupChatHelper;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/DeskSelectionRepository;Lcom/go/disney/disneycruise/chat/data/repository/WorkgroupQueueRepository;Lcom/go/disney/disneycruise/chat/data/remote/smack/groupchat/SmackGroupChatHelper;)V", "_chatInboxViewStateLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/go/disney/disneycruise/chat/model/ChatInboxViewState;", "chatInboxViewStateLiveData", "Landroidx/lifecycle/LiveData;", "getChatInboxViewStateLiveData", "()Landroidx/lifecycle/LiveData;", "validateViewStatesByChatId", "", "chatId", "", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class ChatInboxNavigationViewModel extends ViewModel {
    private final MutableLiveData<ChatInboxViewState> _chatInboxViewStateLiveData;
    private final LiveData<ChatInboxViewState> chatInboxViewStateLiveData;
    private final DeskSelectionRepository deskSelectionRepository;
    private final SmackGroupChatHelper smackGroupChatHelper;
    private final WorkgroupQueueRepository workgroupQueueRepository;

    public ChatInboxNavigationViewModel(DeskSelectionRepository deskSelectionRepository, WorkgroupQueueRepository workgroupQueueRepository, SmackGroupChatHelper smackGroupChatHelper) {
        Intrinsics.checkNotNullParameter(deskSelectionRepository, "deskSelectionRepository");
        Intrinsics.checkNotNullParameter(workgroupQueueRepository, "workgroupQueueRepository");
        Intrinsics.checkNotNullParameter(smackGroupChatHelper, "smackGroupChatHelper");
        this.deskSelectionRepository = deskSelectionRepository;
        this.workgroupQueueRepository = workgroupQueueRepository;
        this.smackGroupChatHelper = smackGroupChatHelper;
        MutableLiveData<ChatInboxViewState> mutableLiveData = new MutableLiveData<>();
        this._chatInboxViewStateLiveData = mutableLiveData;
        this.chatInboxViewStateLiveData = mutableLiveData;
    }

    public final LiveData<ChatInboxViewState> getChatInboxViewStateLiveData() {
        return this.chatInboxViewStateLiveData;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxNavigationViewModel$validateViewStatesByChatId$1, reason: invalid class name */
    /* JADX INFO: compiled from: ChatInboxNavigationViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxNavigationViewModel$validateViewStatesByChatId$1", f = "ChatInboxNavigationViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $chatId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$chatId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChatInboxNavigationViewModel.this.new AnonymousClass1(this.$chatId, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object workgroupInChat;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DeskSelectionRepository deskSelectionRepository = ChatInboxNavigationViewModel.this.deskSelectionRepository;
                String workgroupFromChatId = ChatInboxNavigationViewModel.this.smackGroupChatHelper.getWorkgroupFromChatId(this.$chatId);
                Intrinsics.checkNotNullExpressionValue(workgroupFromChatId, "getWorkgroupFromChatId(...)");
                if (deskSelectionRepository.isWorkgroup(workgroupFromChatId)) {
                    String workGroupId = ChatInboxNavigationViewModel.this.deskSelectionRepository.getWorkGroupId(this.$chatId);
                    String workGroupName = ChatInboxNavigationViewModel.this.deskSelectionRepository.getWorkGroupName(workGroupId);
                    if (ChatInboxNavigationViewModel.this.workgroupQueueRepository.isWorkGroupInQueue(workGroupId)) {
                        workgroupInChat = new ChatInboxViewState.WorkgroupInQueue(workGroupName, workGroupId);
                    } else {
                        workgroupInChat = new ChatInboxViewState.WorkgroupInChat(workGroupName, this.$chatId);
                    }
                    ChatInboxNavigationViewModel.this._chatInboxViewStateLiveData.postValue(workgroupInChat);
                } else {
                    ChatInboxNavigationViewModel.this._chatInboxViewStateLiveData.postValue(new ChatInboxViewState.Chat(this.$chatId));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void validateViewStatesByChatId(String chatId) {
        Intrinsics.checkNotNullParameter(chatId, "chatId");
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), (CoroutineStart) null, new AnonymousClass1(chatId, null), 2, (Object) null);
    }
}
