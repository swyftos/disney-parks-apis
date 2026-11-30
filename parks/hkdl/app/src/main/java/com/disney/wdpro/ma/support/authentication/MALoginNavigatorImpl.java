package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.profile_ui.identity.IdentityManager;
import com.disney.wdpro.profile_ui.identity.events.CloseEvent;
import com.disney.wdpro.profile_ui.identity.events.IdentityEvent;
import com.disney.wdpro.profile_ui.identity.events.IdentityFlowEvent;
import com.disney.wdpro.profile_ui.identity.events.ReauthEvent;
import com.disney.wdpro.profile_ui.identity.model.IdentityException;
import com.disney.wdpro.profile_ui.utils.NewRelicLogger;
import java.util.Objects;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ln0.i;
import ln0.j;
import ln0.k;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/MALoginNavigatorImpl;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "identityManager", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager;)V", "Lln0/i;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator$LoginResult;", "requestReAuthentication", "()Lln0/i;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "ma-authentication_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final class MALoginNavigatorImpl implements MALoginNavigator {
    private final IdentityManager identityManager;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl$requestReAuthentication$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lln0/j;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator$LoginResult;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE})
    @DebugMetadata(c = "com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl$requestReAuthentication$1", f = "MALoginNavigator.kt", i = {o0.UNKNOWN_PREFIX_VALUE, 1, 1, 2, 2, 3, 3, 4, 4}, l = {38, 41, 46, 51, 56}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "event", "$this$flow", "event", "$this$flow", "event", "$this$flow", "e"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<j<? super MALoginNavigator.LoginResult>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = MALoginNavigatorImpl.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code restructure failed: missing block: B:36:0x009b, code lost:
        
            if (r0.emit(r2, r8) == r1) goto L40;
         */
        /* JADX WARN: Code restructure failed: missing block: B:39:0x00b2, code lost:
        
            if (r0.emit(r2, r8) == r1) goto L40;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            j jVar = (j) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    IdentityManager identityManager = MALoginNavigatorImpl.this.identityManager;
                    this.L$0 = jVar;
                    this.label = 1;
                    obj = IdentityManager.launchSecondarySignIn$default(identityManager, (NewRelicLogger.EventData) null, this, 1, (Object) null);
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2 || i == 3 || i == 4) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                IdentityEvent identityEvent = (IdentityEvent) obj;
                if (!(identityEvent instanceof ReauthEvent) && !(identityEvent instanceof IdentityFlowEvent)) {
                    if (identityEvent instanceof CloseEvent) {
                        MALoginNavigator.LoginResult loginResult = MALoginNavigator.LoginResult.FAILED;
                        this.L$0 = jVar;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(identityEvent);
                        this.label = 3;
                        if (jVar.emit(loginResult, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                    Objects.toString(identityEvent);
                    MALoginNavigator.LoginResult loginResult2 = MALoginNavigator.LoginResult.FAILED;
                    this.L$0 = jVar;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(identityEvent);
                    this.label = 4;
                    if (jVar.emit(loginResult2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                Objects.toString(identityEvent);
                MALoginNavigator.LoginResult loginResult3 = MALoginNavigator.LoginResult.SUCCESS;
                this.L$0 = jVar;
                this.L$1 = SpillingKt.nullOutSpilledVariable(identityEvent);
                this.label = 2;
            } catch (IdentityException e) {
                MALoginNavigator.LoginResult loginResult4 = MALoginNavigator.LoginResult.FAILED;
                this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(e);
                this.label = 5;
            }
        }

        public final Object invoke(j<? super MALoginNavigator.LoginResult> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MALoginNavigatorImpl(IdentityManager identityManager) {
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        this.identityManager = identityManager;
    }

    @Override // com.disney.wdpro.ma.support.authentication.MALoginNavigator
    public i<MALoginNavigator.LoginResult> requestReAuthentication() {
        return k.J(new AnonymousClass1(null));
    }
}
