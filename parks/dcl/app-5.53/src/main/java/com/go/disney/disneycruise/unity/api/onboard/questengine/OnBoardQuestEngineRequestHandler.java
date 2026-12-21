package com.go.disney.disneycruise.unity.api.onboard.questengine;

import com.disney.ix.sdk.api.core.handler.HandlerContext;
import com.disney.ix.sdk.api.quest.handler.request.QuestEngineRequestHandler;
import com.disney.ix.sdk.api.quest.model.request.QuestContextRequest;
import com.disney.ix.sdk.api.quest.model.response.QuestResponse;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.unity.api.core.DclHandlerContext;
import com.go.disney.disneycruise.unity.api.onboard.questengine.remote.DCLQuestAPIClient;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: OnBoardQuestEngineRequestHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/questengine/OnBoardQuestEngineRequestHandler;", "Lcom/disney/ix/sdk/api/quest/handler/request/QuestEngineRequestHandler;", "Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;", "dclQuestAPIClient", "Lcom/go/disney/disneycruise/unity/api/onboard/questengine/remote/DCLQuestAPIClient;", "<init>", "(Lcom/go/disney/disneycruise/unity/api/onboard/questengine/remote/DCLQuestAPIClient;)V", "handle", "Lcom/disney/ix/sdk/api/quest/model/response/QuestResponse;", "data", "Lcom/disney/ix/sdk/api/quest/model/request/QuestContextRequest;", "context", "(Lcom/disney/ix/sdk/api/quest/model/request/QuestContextRequest;Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nOnBoardQuestEngineRequestHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnBoardQuestEngineRequestHandler.kt\ncom/go/disney/disneycruise/unity/api/onboard/questengine/OnBoardQuestEngineRequestHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1#2:27\n*E\n"})
public final class OnBoardQuestEngineRequestHandler extends QuestEngineRequestHandler<DclHandlerContext> {
    private final DCLQuestAPIClient dclQuestAPIClient;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.unity.api.onboard.questengine.OnBoardQuestEngineRequestHandler$handle$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnBoardQuestEngineRequestHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.questengine.OnBoardQuestEngineRequestHandler", f = "OnBoardQuestEngineRequestHandler.kt", i = {}, l = {20}, m = "handle", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnBoardQuestEngineRequestHandler.this.handle((QuestContextRequest) null, (DclHandlerContext) null, (Continuation<? super QuestResponse>) this);
        }
    }

    public /* bridge */ /* synthetic */ Object handle(Object obj, HandlerContext handlerContext, Continuation continuation) {
        return handle((QuestContextRequest) obj, (DclHandlerContext) handlerContext, (Continuation<? super QuestResponse>) continuation);
    }

    @Inject
    public OnBoardQuestEngineRequestHandler(DCLQuestAPIClient dCLQuestAPIClient) {
        Intrinsics.checkNotNullParameter(dCLQuestAPIClient, "dclQuestAPIClient");
        this.dclQuestAPIClient = dCLQuestAPIClient;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object handle(QuestContextRequest questContextRequest, DclHandlerContext dclHandlerContext, Continuation<? super QuestResponse> continuation) {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objProcessQuest$default = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objProcessQuest$default);
            DCLQuestAPIClient dCLQuestAPIClient = this.dclQuestAPIClient;
            String eventId = questContextRequest.getEventId();
            Map payload = questContextRequest.getPayload();
            anonymousClass2.label = 1;
            objProcessQuest$default = DCLQuestAPIClient.processQuest$default(dCLQuestAPIClient, eventId, "1", payload, null, anonymousClass2, 8, null);
            if (objProcessQuest$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objProcessQuest$default);
        }
        Map map = (Map) objProcessQuest$default;
        if (map == null) {
            return null;
        }
        QuestResponse questResponse = new QuestResponse();
        questResponse.putAll(map);
        return questResponse;
    }
}
