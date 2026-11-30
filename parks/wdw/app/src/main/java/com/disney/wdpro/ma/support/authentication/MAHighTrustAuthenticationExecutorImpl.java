package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JS\u0010\u0011\u001a\u00020\u00102\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/MAHighTrustAuthenticationExecutorImpl;", "Lcom/disney/wdpro/ma/support/authentication/MAHighTrustAuthenticationExecutor;", "Lkotlin/coroutines/CoroutineContext;", "dispatcherIO", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onHighTrust", "onHighTrustError", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "loginNavigator", "Lkotlinx/coroutines/f2;", "executeInHighTrust", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;)Lkotlinx/coroutines/f2;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAHighTrustAuthenticationExecutorImpl implements MAHighTrustAuthenticationExecutor {

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final CoroutineContext dispatcherIO;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1", f = "MAHighTrustAuthenticationExecutor.kt", i = {1, 2, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR, 4, 4}, l = {38, 40, 42, 44, 46}, m = "invokeSuspend", n = {"isHighTrust", "isHighTrust", "loginResult", "isHighTrust", "loginResult", "isHighTrust"}, s = {"Z$0", "Z$0", "L$0", "Z$0", "L$0", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ MALoginNavigator $loginNavigator;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $onHighTrust;
        final /* synthetic */ Function1<Continuation<? super Unit>, Object> $onHighTrustError;
        Object L$0;
        boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, MALoginNavigator mALoginNavigator, Function1<? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onHighTrust = function1;
            this.$loginNavigator = mALoginNavigator;
            this.$onHighTrustError = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MAHighTrustAuthenticationExecutorImpl.this.new AnonymousClass1(this.$onHighTrust, this.$loginNavigator, this.$onHighTrustError, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x007a  */
        /* JADX WARN: Code duplicated, block: B:32:0x008d  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
        
            if (r10.invoke(r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
        
            if (r2.invoke(r9) == r0) goto L34;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x009d, code lost:
        
            if (r3.invoke(r9) == r0) goto L34;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 5
                r3 = 4
                r4 = 3
                r5 = 2
                r6 = 1
                if (r1 == 0) goto L34
                if (r1 == r6) goto L30
                if (r1 == r5) goto L2b
                if (r1 == r4) goto L25
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                goto L20
            L18:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L20:
                java.lang.Object r9 = r9.L$0
                com.disney.wdpro.ma.support.authentication.MALoginNavigator$LoginResult r9 = (com.disney.wdpro.ma.support.authentication.MALoginNavigator.LoginResult) r9
                goto L2b
            L25:
                boolean r1 = r9.Z$0
                kotlin.ResultKt.throwOnFailure(r10)
                goto L74
            L2b:
                kotlin.ResultKt.throwOnFailure(r10)
                goto La0
            L30:
                kotlin.ResultKt.throwOnFailure(r10)
                goto L4e
            L34:
                kotlin.ResultKt.throwOnFailure(r10)
                com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl r10 = com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl.this
                kotlin.coroutines.CoroutineContext r10 = com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl.access$getDispatcherIO$p(r10)
                com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1 r1 = new com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1
                com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl r7 = com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl.this
                r8 = 0
                r1.<init>(r7, r8)
                r9.label = r6
                java.lang.Object r10 = kotlinx.coroutines.i.g(r10, r1, r9)
                if (r10 != r0) goto L4e
                goto L9f
            L4e:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r1 = r10.booleanValue()
                if (r1 == 0) goto L63
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r10 = r9.$onHighTrust
                r9.Z$0 = r1
                r9.label = r5
                java.lang.Object r9 = r10.invoke(r9)
                if (r9 != r0) goto La0
                goto L9f
            L63:
                com.disney.wdpro.ma.support.authentication.MALoginNavigator r10 = r9.$loginNavigator
                po0.i r10 = r10.requestReAuthentication()
                r9.Z$0 = r1
                r9.label = r4
                java.lang.Object r10 = po0.k.B(r10, r9)
                if (r10 != r0) goto L74
                goto L9f
            L74:
                com.disney.wdpro.ma.support.authentication.MALoginNavigator$LoginResult r10 = (com.disney.wdpro.ma.support.authentication.MALoginNavigator.LoginResult) r10
                com.disney.wdpro.ma.support.authentication.MALoginNavigator$LoginResult r4 = com.disney.wdpro.ma.support.authentication.MALoginNavigator.LoginResult.SUCCESS
                if (r10 != r4) goto L8d
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r2 = r9.$onHighTrust
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r9.L$0 = r10
                r9.Z$0 = r1
                r9.label = r3
                java.lang.Object r9 = r2.invoke(r9)
                if (r9 != r0) goto La0
                goto L9f
            L8d:
                kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r3 = r9.$onHighTrustError
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r9.L$0 = r10
                r9.Z$0 = r1
                r9.label = r2
                java.lang.Object r9 = r3.invoke(r9)
                if (r9 != r0) goto La0
            L9f:
                return r0
            La0:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutorImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MAHighTrustAuthenticationExecutorImpl(@NotNull CoroutineContext coroutineContext, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(coroutineContext, "dispatcherIO");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.dispatcherIO = coroutineContext;
        this.authenticationManager = authenticationManager;
    }

    @Override // com.disney.wdpro.ma.support.authentication.MAHighTrustAuthenticationExecutor
    @NotNull
    public f2 executeInHighTrust(@NotNull Function1<? super Continuation<? super Unit>, ? extends Object> onHighTrust, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> onHighTrustError, @NotNull MALoginNavigator loginNavigator) {
        Intrinsics.checkNotNullParameter(onHighTrust, "onHighTrust");
        Intrinsics.checkNotNullParameter(onHighTrustError, "onHighTrustError");
        Intrinsics.checkNotNullParameter(loginNavigator, "loginNavigator");
        return i.d(q0.b(), (CoroutineContext) null, (r0) null, new AnonymousClass1(onHighTrust, loginNavigator, onHighTrustError, null), 3, (Object) null);
    }
}
