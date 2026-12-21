package com.go.disney.disneycruise.onboard.repositories;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.braze.DclPushNotificationData;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.data.remote.megalodon.ChatClient;
import com.go.disney.disneycruise.chat.presentation.ui.vo.ChatUnreadMessage;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardComponentScope;
import com.go.disney.disneycruise.onboard.feature.di.DclOnBoardModule;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.onboard.remote.MessageStatus;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import javax.inject.Inject;
import javax.inject.Named;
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
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: OnBoardPNRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardComponentScope
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/go/disney/disneycruise/onboard/repositories/OnBoardPNRepository;", "", "chatClient", "Lcom/go/disney/disneycruise/chat/data/remote/megalodon/ChatClient;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/remote/megalodon/ChatClient;Lcom/go/disney/disneycruise/cache/GuestData;Lkotlinx/coroutines/CoroutineDispatcher;)V", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "trackNotificationReceived", "", "pushNotificationData", "Lcom/go/disney/disneycruise/braze/DclPushNotificationData;", "trackNotificationTapped", "trackNotificationStatus", "status", "", "parseChatMessage", "Lcom/go/disney/disneycruise/chat/presentation/ui/vo/ChatUnreadMessage;", "Companion", "dcl-onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OnBoardPNRepository {
    private static final String NOT_AVAILABLE = "NotAvailable";
    private static final String VALUE_NOT_AVAILABLE = "N/A";
    private final ChatClient chatClient;
    private final CoroutineScope coroutineScope;
    private final CoroutineDispatcher defaultDispatcher;
    private final GuestData guestData;

    @Inject
    public OnBoardPNRepository(ChatClient chatClient, GuestData guestData, @Named(DclOnBoardModule.IO_DISPATCHER) CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(chatClient, "chatClient");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        this.chatClient = chatClient;
        this.guestData = guestData;
        this.defaultDispatcher = coroutineDispatcher;
        this.coroutineScope = CoroutineScopeKt.CoroutineScope(coroutineDispatcher);
    }

    public final void trackNotificationReceived(DclPushNotificationData pushNotificationData) {
        Intrinsics.checkNotNullParameter(pushNotificationData, "pushNotificationData");
        trackNotificationStatus(pushNotificationData, MessageStatus.PN_RECEIVED);
    }

    public final void trackNotificationTapped(DclPushNotificationData pushNotificationData) {
        Intrinsics.checkNotNullParameter(pushNotificationData, "pushNotificationData");
        trackNotificationStatus(pushNotificationData, MessageStatus.PN_TAPPED);
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.onboard.repositories.OnBoardPNRepository$trackNotificationStatus$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnBoardPNRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.onboard.repositories.OnBoardPNRepository$trackNotificationStatus$1", f = "OnBoardPNRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ DclPushNotificationData $pushNotificationData;
        final /* synthetic */ String $status;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(DclPushNotificationData dclPushNotificationData, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$pushNotificationData = dclPushNotificationData;
            this.$status = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnBoardPNRepository.this.new AnonymousClass1(this.$pushNotificationData, this.$status, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                OnBoardPNRepository.this.chatClient.updateMessagesStatus(OnBoardPNRepository.this.parseChatMessage(this.$pushNotificationData), this.$status, new MegalodonCallback<Void>() { // from class: com.go.disney.disneycruise.onboard.repositories.OnBoardPNRepository.trackNotificationStatus.1.1
                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onFailure(Exception e) {
                    }

                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onResponseError(int errorCode) {
                    }

                    @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
                    public void onResponseSuccess(Void t, boolean fromCache) {
                    }
                });
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void trackNotificationStatus(DclPushNotificationData pushNotificationData, String status) {
        BuildersKt.launch$default(this.coroutineScope, this.defaultDispatcher, (CoroutineStart) null, new AnonymousClass1(pushNotificationData, status, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ChatUnreadMessage parseChatMessage(DclPushNotificationData pushNotificationData) {
        ChatUnreadMessage chatUnreadMessage = new ChatUnreadMessage();
        chatUnreadMessage.setId(NOT_AVAILABLE);
        chatUnreadMessage.setChatId("N/A");
        chatUnreadMessage.setSender("N/A");
        chatUnreadMessage.setReceiverChatId(String.valueOf(this.guestData.getChatNumber()));
        String body = pushNotificationData.getBody();
        if (body == null) {
            body = "";
        }
        chatUnreadMessage.setText(body);
        chatUnreadMessage.setTimestamp(OnBoardDateUtils.getCurrentDate().getTime());
        return chatUnreadMessage;
    }
}
