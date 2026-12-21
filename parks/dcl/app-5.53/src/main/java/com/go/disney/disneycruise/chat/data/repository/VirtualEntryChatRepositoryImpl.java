package com.go.disney.disneycruise.chat.data.repository;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.chat.data.repository.Sources.VirtualGuestServicesLocalDataSource;
import com.go.disney.disneycruise.onboard.model.VirtualGuestServicesInfo;
import javax.inject.Inject;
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
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: VirtualEntryChatRepository.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0096@¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/go/disney/disneycruise/chat/data/repository/VirtualEntryChatRepositoryImpl;", "Lcom/go/disney/disneycruise/chat/data/repository/VirtualEntryChatRepository;", "localDataSource", "Lcom/go/disney/disneycruise/chat/data/repository/Sources/VirtualGuestServicesLocalDataSource;", "<init>", "(Lcom/go/disney/disneycruise/chat/data/repository/Sources/VirtualGuestServicesLocalDataSource;)V", "getEntryChatInfo", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo$ChatEntryInfo;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-onboard-chat_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class VirtualEntryChatRepositoryImpl implements VirtualEntryChatRepository {
    private final VirtualGuestServicesLocalDataSource localDataSource;

    @Inject
    public VirtualEntryChatRepositoryImpl(VirtualGuestServicesLocalDataSource virtualGuestServicesLocalDataSource) {
        Intrinsics.checkNotNullParameter(virtualGuestServicesLocalDataSource, "localDataSource");
        this.localDataSource = virtualGuestServicesLocalDataSource;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepositoryImpl$getEntryChatInfo$2, reason: invalid class name */
    /* JADX INFO: compiled from: VirtualEntryChatRepository.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/go/disney/disneycruise/onboard/model/VirtualGuestServicesInfo$ChatEntryInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepositoryImpl$getEntryChatInfo$2", f = "VirtualEntryChatRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VirtualGuestServicesInfo.ChatEntryInfo>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VirtualEntryChatRepositoryImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VirtualGuestServicesInfo.ChatEntryInfo> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VirtualGuestServicesInfo virtualGuestServicesInfo = VirtualEntryChatRepositoryImpl.this.localDataSource.getVirtualGuestServicesInfo();
                if (virtualGuestServicesInfo != null) {
                    return virtualGuestServicesInfo.getChatEntryInfo();
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.go.disney.disneycruise.chat.data.repository.VirtualEntryChatRepository
    public Object getEntryChatInfo(Continuation<? super VirtualGuestServicesInfo.ChatEntryInfo> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }
}
