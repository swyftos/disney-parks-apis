package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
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
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JS\u0010\u0011\u001a\u00020\u00102\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u001c\u0010\r\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/MAHighTrustAuthenticationExecutorImpl;", "Lcom/disney/wdpro/ma/support/authentication/MAHighTrustAuthenticationExecutor;", "Lkotlin/coroutines/CoroutineContext;", "dispatcherIO", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/disney/wdpro/httpclient/authentication/f;)V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onHighTrust", "onHighTrustError", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "loginNavigator", "Lkotlinx/coroutines/f2;", "executeInHighTrust", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;)Lkotlinx/coroutines/f2;", "Lkotlin/coroutines/CoroutineContext;", "Lcom/disney/wdpro/httpclient/authentication/f;", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MAHighTrustAuthenticationExecutorImpl implements MAHighTrustAuthenticationExecutor {

    @NotNull
    private final f authenticationManager;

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
        */
        public final Object invokeSuspend(Object obj) {
            boolean zBooleanValue;
            MALoginNavigator.LoginResult loginResult;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineContext coroutineContext = MAHighTrustAuthenticationExecutorImpl.this.dispatcherIO;
                MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1 mAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1 = new MAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1(MAHighTrustAuthenticationExecutorImpl.this, null);
                this.label = 1;
                obj = i.g(coroutineContext, mAHighTrustAuthenticationExecutorImpl$executeInHighTrust$1$isHighTrust$1, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        zBooleanValue = this.Z$0;
                        ResultKt.throwOnFailure(obj);
                        loginResult = (MALoginNavigator.LoginResult) obj;
                        if (loginResult == MALoginNavigator.LoginResult.SUCCESS) {
                            Function1<Continuation<? super Unit>, Object> function1 = this.$onHighTrust;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(loginResult);
                            this.Z$0 = zBooleanValue;
                            this.label = 4;
                        } else {
                            Function1<Continuation<? super Unit>, Object> function2 = this.$onHighTrustError;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(loginResult);
                            this.Z$0 = zBooleanValue;
                            this.label = 5;
                        }
                    } else {
                        if (i != 4 && i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            zBooleanValue = ((Boolean) obj).booleanValue();
            if (zBooleanValue) {
                Function1<Continuation<? super Unit>, Object> function3 = this.$onHighTrust;
                this.Z$0 = zBooleanValue;
                this.label = 2;
            } else {
                zm0.i<MALoginNavigator.LoginResult> iVarRequestReAuthentication = this.$loginNavigator.requestReAuthentication();
                this.Z$0 = zBooleanValue;
                this.label = 3;
                obj = k.B(iVarRequestReAuthentication, this);
                if (obj != coroutine_suspended) {
                    loginResult = (MALoginNavigator.LoginResult) obj;
                    if (loginResult == MALoginNavigator.LoginResult.SUCCESS) {
                        Function1<Continuation<? super Unit>, Object> function4 = this.$onHighTrust;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(loginResult);
                        this.Z$0 = zBooleanValue;
                        this.label = 4;
                    } else {
                        Function1<Continuation<? super Unit>, Object> function5 = this.$onHighTrustError;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(loginResult);
                        this.Z$0 = zBooleanValue;
                        this.label = 5;
                    }
                }
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MAHighTrustAuthenticationExecutorImpl(@NotNull CoroutineContext coroutineContext, @NotNull f fVar) {
        Intrinsics.checkNotNullParameter(coroutineContext, "dispatcherIO");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        this.dispatcherIO = coroutineContext;
        this.authenticationManager = fVar;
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
