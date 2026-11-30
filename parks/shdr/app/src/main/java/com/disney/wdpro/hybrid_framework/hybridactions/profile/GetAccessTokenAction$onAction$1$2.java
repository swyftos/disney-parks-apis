package com.disney.wdpro.hybrid_framework.hybridactions.profile;

import com.disney.wdpro.hybrid_framework.bridge.CallBackFunction;
import com.disney.wdpro.hybrid_framework.model.GetAccessTokenModel;
import com.disney.wdpro.hybrid_framework.model.response.GetPrivateTokenResponse;
import com.disney.wdpro.hybrid_framework.ui.HybridListener;
import com.disney.wdpro.hybrid_framework.ui.manager.HybridLoginManager;
import com.google.gson.Gson;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hybrid_framework.hybridactions.profile.GetAccessTokenAction$onAction$1$2", f = "GetAccessTokenAction.kt", l = {56}, m = "invokeSuspend")
final class GetAccessTokenAction$onAction$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ CallBackFunction $function;
    final /* synthetic */ GetAccessTokenModel $getAccessTokenModel;
    final /* synthetic */ HybridListener $listener;
    int label;
    final /* synthetic */ GetAccessTokenAction this$0;

    /* JADX INFO: renamed from: com.disney.wdpro.hybrid_framework.hybridactions.profile.GetAccessTokenAction$onAction$1$2$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hybrid_framework.hybridactions.profile.GetAccessTokenAction$onAction$1$2$1", f = "GetAccessTokenAction.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ CallBackFunction $function;
        final /* synthetic */ GetAccessTokenModel $getAccessTokenModel;
        final /* synthetic */ String $guestToken;
        final /* synthetic */ HybridListener $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, GetAccessTokenModel getAccessTokenModel, HybridListener hybridListener, CallBackFunction callBackFunction, Continuation continuation) {
            super(2, continuation);
            this.$guestToken = str;
            this.$getAccessTokenModel = getAccessTokenModel;
            this.$listener = hybridListener;
            this.$function = callBackFunction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$guestToken, this.$getAccessTokenModel, this.$listener, this.$function, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$guestToken;
            if (str != null && str.length() != 0) {
                GetPrivateTokenResponse getPrivateTokenResponse = new GetPrivateTokenResponse(this.$guestToken);
                getPrivateTokenResponse.setResultCode(0);
                CallBackFunction callBackFunction = this.$function;
                if (callBackFunction != null) {
                    callBackFunction.onCallBack(new Gson().toJson(getPrivateTokenResponse));
                }
            } else if (!Intrinsics.areEqual(Boxing.boxBoolean(true), this.$getAccessTokenModel.getGoLoginPage()) && this.$getAccessTokenModel.getGoLoginPage() != null) {
                GetPrivateTokenResponse getPrivateTokenResponse2 = new GetPrivateTokenResponse("");
                getPrivateTokenResponse2.setResultCode(1001);
                CallBackFunction callBackFunction2 = this.$function;
                if (callBackFunction2 != null) {
                    callBackFunction2.onCallBack(new Gson().toJson(getPrivateTokenResponse2));
                }
            } else if (!HybridLoginManager.INSTANCE.isLogoutReminderShow()) {
                this.$listener.navigateToLoginPageWithBusinessCode("", this.$getAccessTokenModel.getBusinessCode());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetAccessTokenAction$onAction$1$2(GetAccessTokenAction getAccessTokenAction, GetAccessTokenModel getAccessTokenModel, HybridListener hybridListener, CallBackFunction callBackFunction, Continuation continuation) {
        super(2, continuation);
        this.this$0 = getAccessTokenAction;
        this.$getAccessTokenModel = getAccessTokenModel;
        this.$listener = hybridListener;
        this.$function = callBackFunction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GetAccessTokenAction$onAction$1$2(this.this$0, this.$getAccessTokenModel, this.$listener, this.$function, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GetAccessTokenAction$onAction$1$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            String guestToken = this.this$0.getHybridWebViewManager().getGuestToken(this.this$0.getAuthenticationManager().getUserSwid());
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(guestToken, this.$getAccessTokenModel, this.$listener, this.$function, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
