package com.go.disney.disneycruise.unity.api.onboard.assets;

import com.disney.ix.asset.AssetManager;
import com.disney.ix.asset.domain.model.AssetPathInfo;
import com.disney.ix.sdk.api.assets.handler.request.GetAssetFileRequestHandler;
import com.disney.ix.sdk.api.assets.model.GetAssetFileRequest;
import com.disney.ix.sdk.api.assets.model.GetAssetFileResponse;
import com.disney.ix.sdk.api.core.handler.HandlerContext;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.unity.api.core.DclHandlerContext;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OnBoardGetAssetFileRequestHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096@¢\u0006\u0002\u0010\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/go/disney/disneycruise/unity/api/onboard/assets/OnBoardGetAssetFileRequestHandler;", "Lcom/disney/ix/sdk/api/assets/handler/request/GetAssetFileRequestHandler;", "Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;", "assetManager", "Lcom/disney/ix/asset/AssetManager;", "<init>", "(Lcom/disney/ix/asset/AssetManager;)V", "handle", "Lcom/disney/ix/sdk/api/assets/model/GetAssetFileResponse;", "data", "Lcom/disney/ix/sdk/api/assets/model/GetAssetFileRequest;", "context", "(Lcom/disney/ix/sdk/api/assets/model/GetAssetFileRequest;Lcom/go/disney/disneycruise/unity/api/core/DclHandlerContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboard_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class OnBoardGetAssetFileRequestHandler extends GetAssetFileRequestHandler<DclHandlerContext> {
    private final AssetManager assetManager;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.unity.api.onboard.assets.OnBoardGetAssetFileRequestHandler$handle$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnBoardGetAssetFileRequestHandler.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.unity.api.onboard.assets.OnBoardGetAssetFileRequestHandler", f = "OnBoardGetAssetFileRequestHandler.kt", i = {}, l = {20}, m = "handle", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OnBoardGetAssetFileRequestHandler.this.handle((GetAssetFileRequest) null, (DclHandlerContext) null, (Continuation<? super GetAssetFileResponse>) this);
        }
    }

    public /* bridge */ /* synthetic */ Object handle(Object obj, HandlerContext handlerContext, Continuation continuation) {
        return handle((GetAssetFileRequest) obj, (DclHandlerContext) handlerContext, (Continuation<? super GetAssetFileResponse>) continuation);
    }

    @Inject
    public OnBoardGetAssetFileRequestHandler(AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        this.assetManager = assetManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object handle(GetAssetFileRequest getAssetFileRequest, DclHandlerContext dclHandlerContext, Continuation<? super GetAssetFileResponse> continuation) {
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
        Object assetByName = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(assetByName);
            AssetManager assetManager = this.assetManager;
            String experienceId = getAssetFileRequest.getExperienceId();
            String fileName = getAssetFileRequest.getFileName();
            anonymousClass1.label = 1;
            assetByName = assetManager.getAssetByName(experienceId, fileName, anonymousClass1);
            if (assetByName == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(assetByName);
        }
        String absolutePath = ((AssetPathInfo) assetByName).getPath().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        return new GetAssetFileResponse(absolutePath);
    }
}
