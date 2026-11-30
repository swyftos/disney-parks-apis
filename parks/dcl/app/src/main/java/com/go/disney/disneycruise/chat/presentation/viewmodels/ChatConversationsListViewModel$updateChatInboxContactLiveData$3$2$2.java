package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.data.database.entities.WorkgroupQueue;
import com.go.disney.disneycruise.chat.model.ChatInboxContact;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatConversationsListViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.ChatConversationsListViewModel$updateChatInboxContactLiveData$3$2$2", f = "ChatConversationsListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class ChatConversationsListViewModel$updateChatInboxContactLiveData$3$2$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<ChatInboxContact> $chatInboxContactList;
    final /* synthetic */ WorkgroupQueue $workgroupQueue;
    int label;
    final /* synthetic */ ChatConversationsListViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatConversationsListViewModel$updateChatInboxContactLiveData$3$2$2(List<ChatInboxContact> list, ChatConversationsListViewModel chatConversationsListViewModel, WorkgroupQueue workgroupQueue, Continuation<? super ChatConversationsListViewModel$updateChatInboxContactLiveData$3$2$2> continuation) {
        super(2, continuation);
        this.$chatInboxContactList = list;
        this.this$0 = chatConversationsListViewModel;
        this.$workgroupQueue = workgroupQueue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatConversationsListViewModel$updateChatInboxContactLiveData$3$2$2(this.$chatInboxContactList, this.this$0, this.$workgroupQueue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChatConversationsListViewModel$updateChatInboxContactLiveData$3$2$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        List<ChatInboxContact> list = this.$chatInboxContactList;
        if (list != null) {
            list.add(0, this.this$0.createChatInboxContactInQueue(this.$workgroupQueue.getWorkgroupId()));
        }
        return Unit.INSTANCE;
    }
}
