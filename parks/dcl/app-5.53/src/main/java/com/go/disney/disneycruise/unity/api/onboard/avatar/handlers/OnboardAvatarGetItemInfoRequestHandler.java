package com.go.disney.disneycruise.unity.api.onboard.avatar.handlers;

import com.disney.ix.sdk.api.avatar.handler.AvatarGetItemInfoRequestHandler;
import com.disney.ix.sdk.api.avatar.model.request.AvatarGetItemInfoRequest;
import com.disney.ix.sdk.api.avatar.model.response.AvatarGetItemInfoResponse;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.unity.api.core.DclHandlerContext;
import com.go.disney.disneycruise.unity.api.onboard.avatar.domain.usecase.GetInventoryItemUseCase;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnboardAvatarGetItemInfoRequestHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/avatar/handlers/OnboardAvatarGetItemInfoRequestHandler;", "Lcom/disney/ix/sdk/api/avatar/handler/AvatarGetItemInfoRequestHandler;", "Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;", "useCase", "Lcom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/GetInventoryItemUseCase;", "<init>", "(Lcom/go/disney/disneycruise/unity/api/onboard/avatar/domain/usecase/GetInventoryItemUseCase;)V", "handle", "Lcom/disney/ix/sdk/api/avatar/model/response/AvatarGetItemInfoResponse;", "data", "Lcom/disney/ix/sdk/api/avatar/model/request/AvatarGetItemInfoRequest;", "context", "(Lcom/disney/ix/sdk/api/avatar/model/request/AvatarGetItemInfoRequest;Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OnboardAvatarGetItemInfoRequestHandler extends AvatarGetItemInfoRequestHandler<DclHandlerContext> {
    private final GetInventoryItemUseCase useCase;

    public /* bridge */ /* synthetic */ Object handle(Object obj, HandlerContext handlerContext, Continuation continuation) {
        return handle((AvatarGetItemInfoRequest) obj, (DclHandlerContext) handlerContext, (Continuation<? super AvatarGetItemInfoResponse>) continuation);
    }

    @Inject
    public OnboardAvatarGetItemInfoRequestHandler(GetInventoryItemUseCase getInventoryItemUseCase) {
        Intrinsics.checkNotNullParameter(getInventoryItemUseCase, "useCase");
        this.useCase = getInventoryItemUseCase;
    }

    public Object handle(AvatarGetItemInfoRequest avatarGetItemInfoRequest, DclHandlerContext dclHandlerContext, Continuation<? super AvatarGetItemInfoResponse> continuation) {
        return this.useCase.invoke(avatarGetItemInfoRequest.getId());
    }
}
