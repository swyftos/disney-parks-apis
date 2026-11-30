package com.go.disney.disneycruise.chat.presentation.viewmodels;

import com.go.disney.disneycruise.chat.data.repository.WorkgroupQueueRepository;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatInboxViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.ChatInboxViewModel$trackTabState$1$count$1", f = "ChatInboxViewModel.kt", i = {}, l = {160}, m = "invokeSuspend", n = {}, s = {})
final class ChatInboxViewModel$trackTabState$1$count$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    final /* synthetic */ String $state;
    int label;
    final /* synthetic */ ChatInboxViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChatInboxViewModel$trackTabState$1$count$1(String str, ChatInboxViewModel chatInboxViewModel, Continuation<? super ChatInboxViewModel$trackTabState$1$count$1> continuation) {
        super(2, continuation);
        this.$state = str;
        this.this$0 = chatInboxViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChatInboxViewModel$trackTabState$1$count$1(this.$state, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((ChatInboxViewModel$trackTabState$1$count$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int size;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.$state, AnalyticsConstants.MESSAGES_CHAT_TAB_STATE)) {
                WorkgroupQueueRepository workgroupQueueRepository = this.this$0.workgroupQueueRepository;
                this.label = 1;
                obj = workgroupQueueRepository.getWorkgroupQueueList(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                size = this.this$0.chatInboxRepository.getNotificationChatInboxContacts().size();
            }
            return Boxing.boxInt(size);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        size = ((List) obj).size() + this.this$0.chatInboxRepository.getMessageChatInboxContacts().size();
        return Boxing.boxInt(size);
    }
}
