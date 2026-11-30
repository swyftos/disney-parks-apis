package com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase;

import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.disney.ix.sdk.api.avatar.model.request.AvatarMarkInventoryItemAsSeenRequest;
import com.disney.ix.sdk.api.avatar.model.response.AvatarMarkInventoryItemAsSeenResponse;
import com.go.disney.disneycruise.unity.api.onboard.avatar.remote.AvatarApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: MarkItemAsSeenUseCase.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0086B¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/MarkItemAsSeenUseCase;", "", AssuranceConstants.AssuranceEventType.CLIENT, "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;", "<init>", "(Lcom/go/disney/disneycruise/unity/api/onboard/avatar/remote/AvatarApiClient;)V", "invoke", "Lcom/disney/ix/sdk/api/avatar/model/response/AvatarMarkInventoryItemAsSeenResponse;", "request", "Lcom/disney/ix/sdk/api/avatar/model/request/AvatarMarkInventoryItemAsSeenRequest;", "(Lcom/disney/ix/sdk/api/avatar/model/request/AvatarMarkInventoryItemAsSeenRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MarkItemAsSeenUseCase {
    private final AvatarApiClient client;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.MarkItemAsSeenUseCase$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: MarkItemAsSeenUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.MarkItemAsSeenUseCase", f = "MarkItemAsSeenUseCase.kt", i = {}, l = {15}, m = "invoke", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MarkItemAsSeenUseCase.this.invoke(null, this);
        }
    }

    @Inject
    public MarkItemAsSeenUseCase(AvatarApiClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.client = client;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.MarkItemAsSeenUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: MarkItemAsSeenUseCase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.MarkItemAsSeenUseCase$invoke$2", f = "MarkItemAsSeenUseCase.kt", i = {}, l = {16}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
        final /* synthetic */ AvatarMarkInventoryItemAsSeenRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(AvatarMarkInventoryItemAsSeenRequest avatarMarkInventoryItemAsSeenRequest, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$request = avatarMarkInventoryItemAsSeenRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MarkItemAsSeenUseCase.this.new AnonymousClass2(this.$request, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super Result<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM4725markItemAsSeengIAlus;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AvatarApiClient avatarApiClient = MarkItemAsSeenUseCase.this.client;
                String id = this.$request.getId();
                this.label = 1;
                objM4725markItemAsSeengIAlus = avatarApiClient.m4725markItemAsSeengIAlus(id, this);
                if (objM4725markItemAsSeengIAlus == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objM4725markItemAsSeengIAlus = ((Result) obj).getValue();
            }
            return Result.m7410boximpl(objM4725markItemAsSeengIAlus);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object invoke(AvatarMarkInventoryItemAsSeenRequest avatarMarkInventoryItemAsSeenRequest, Continuation<? super AvatarMarkInventoryItemAsSeenResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(avatarMarkInventoryItemAsSeenRequest, null);
            anonymousClass1.label = 1;
            if (CoroutineScopeKt.coroutineScope(anonymousClass2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return new AvatarMarkInventoryItemAsSeenResponse();
    }
}
