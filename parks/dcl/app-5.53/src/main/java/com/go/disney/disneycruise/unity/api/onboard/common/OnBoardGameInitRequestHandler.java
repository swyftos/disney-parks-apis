package com.go.disney.disneycruise.unity.api.onboard.common;

import com.disney.ix.sdk.api.common.handler.request.GameInitRequestHandler;
import com.disney.ix.sdk.api.common.model.request.GameInitRequest;
import com.disney.ix.sdk.api.common.model.response.GameInitResponse;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.unity.api.core.DclHandlerContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: OnBoardGameInitRequestHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/common/OnBoardGameInitRequestHandler;", "Lcom/disney/ix/sdk/api/common/handler/request/GameInitRequestHandler;", "Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;", "<init>", "()V", "handle", "Lcom/disney/ix/sdk/api/common/model/response/GameInitResponse;", "data", "Lcom/disney/ix/sdk/api/common/model/request/GameInitRequest;", "context", "(Lcom/disney/ix/sdk/api/common/model/request/GameInitRequest;Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OnBoardGameInitRequestHandler extends GameInitRequestHandler<DclHandlerContext> {
    public /* bridge */ /* synthetic */ Object handle(Object obj, HandlerContext handlerContext, Continuation continuation) {
        return handle((GameInitRequest) obj, (DclHandlerContext) handlerContext, (Continuation<? super GameInitResponse>) continuation);
    }

    @Inject
    public OnBoardGameInitRequestHandler() {
    }

    public Object handle(GameInitRequest gameInitRequest, DclHandlerContext dclHandlerContext, Continuation<? super GameInitResponse> continuation) {
        return new GameInitResponse();
    }
}
