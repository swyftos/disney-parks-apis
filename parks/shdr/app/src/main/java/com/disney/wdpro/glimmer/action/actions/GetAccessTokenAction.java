package com.disney.wdpro.glimmer.action.actions;

import com.disney.wdpro.glimmer.action.GlimmerAction;
import com.disney.wdpro.glimmer.action.listener.GlimmerListener;
import com.disney.wdpro.glimmer.action.model.GetAccessTokenModel;
import com.disney.wdpro.glimmer.manager.LoginTokenManager;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.google.gson.Gson;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
public final class GetAccessTokenAction implements GlimmerAction {
    private AuthenticationManager authenticationManager;
    private final CoroutineScope scope;

    /* JADX INFO: renamed from: com.disney.wdpro.glimmer.action.actions.GetAccessTokenAction$onAction$2, reason: invalid class name */
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ GetAccessTokenModel $getAccessTokenModel;
        final /* synthetic */ GlimmerListener $listener;
        int label;
        final /* synthetic */ GetAccessTokenAction this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.glimmer.action.actions.GetAccessTokenAction$onAction$2$1, reason: invalid class name */
        static final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ GetAccessTokenModel $getAccessTokenModel;
            final /* synthetic */ String $guestToken;
            final /* synthetic */ GlimmerListener $listener;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(String str, GetAccessTokenModel getAccessTokenModel, GlimmerListener glimmerListener, Continuation continuation) {
                super(2, continuation);
                this.$guestToken = str;
                this.$getAccessTokenModel = getAccessTokenModel;
                this.$listener = glimmerListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.$guestToken, this.$getAccessTokenModel, this.$listener, continuation);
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
                    this.$listener.accessTokenCallback(this.$guestToken);
                } else if (Intrinsics.areEqual(Boxing.boxBoolean(true), this.$getAccessTokenModel.getGoLoginPage()) || this.$getAccessTokenModel.getGoLoginPage() == null) {
                    this.$listener.navigateToLoginPageWithBusinessCode(this.$getAccessTokenModel.getBusinessCode(), true);
                } else {
                    this.$listener.accessTokenCallback(null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(GlimmerListener glimmerListener, GetAccessTokenAction getAccessTokenAction, GetAccessTokenModel getAccessTokenModel, Continuation continuation) {
            super(2, continuation);
            this.$listener = glimmerListener;
            this.this$0 = getAccessTokenAction;
            this.$getAccessTokenModel = getAccessTokenModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$listener, this.this$0, this.$getAccessTokenModel, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String guestToken = LoginTokenManager.Companion.getInstance().getGuestToken(this.$listener.getGlimmerActivity(), this.this$0.authenticationManager);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(guestToken, this.$getAccessTokenModel, this.$listener, null);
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

    public GetAccessTokenAction(AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.authenticationManager = authenticationManager;
        this.scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault());
    }

    @Override // com.disney.wdpro.glimmer.action.GlimmerAction
    public void onAction(String str, GlimmerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        GetAccessTokenModel getAccessTokenModel = (GetAccessTokenModel) new Gson().fromJson(str, GetAccessTokenModel.class);
        if (this.authenticationManager.isUserAuthenticated()) {
            BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass2(listener, this, getAccessTokenModel, null), 3, null);
            return;
        }
        Boolean goLoginPage = getAccessTokenModel.getGoLoginPage();
        if (goLoginPage != null) {
            if (goLoginPage.booleanValue()) {
                listener.navigateToLoginPageWithBusinessCode(getAccessTokenModel.getBusinessCode(), true);
            } else {
                listener.accessTokenCallback(null);
            }
        }
    }
}
