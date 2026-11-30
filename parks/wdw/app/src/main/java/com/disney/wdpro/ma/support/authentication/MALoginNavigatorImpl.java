package com.disney.wdpro.ma.support.authentication;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.profile_ui.identity.IdentityManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po0.i;
import po0.j;
import po0.k;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/support/authentication/MALoginNavigatorImpl;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "identityManager", "<init>", "(Lcom/disney/wdpro/profile_ui/identity/IdentityManager;)V", "Lpo0/i;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator$LoginResult;", "requestReAuthentication", "()Lpo0/i;", "Lcom/disney/wdpro/profile_ui/identity/IdentityManager;", "ma-authentication_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MALoginNavigatorImpl implements MALoginNavigator {

    @NotNull
    private final IdentityManager identityManager;

    /* JADX INFO: renamed from: com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl$requestReAuthentication$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lpo0/j;", "Lcom/disney/wdpro/ma/support/authentication/MALoginNavigator$LoginResult;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl$requestReAuthentication$1", f = "MALoginNavigator.kt", i = {0, 1, 1, 2, 2, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR, 4, 4}, l = {38, 41, 46, 51, 56}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "event", "$this$flow", "event", "$this$flow", "event", "$this$flow", "e"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"}, v = 1)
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
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                r8 = this;
                java.lang.Object r0 = r8.L$0
                po0.j r0 = (po0.j) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r8.label
                r3 = 5
                r4 = 4
                r5 = 3
                r6 = 2
                r7 = 1
                if (r2 == 0) goto L3b
                if (r2 == r7) goto L37
                if (r2 == r6) goto L2c
                if (r2 == r5) goto L2c
                if (r2 == r4) goto L2c
                if (r2 != r3) goto L24
                java.lang.Object r8 = r8.L$1
                com.disney.wdpro.profile_ui.identity.model.IdentityException r8 = (com.disney.wdpro.profile_ui.identity.model.IdentityException) r8
                kotlin.ResultKt.throwOnFailure(r9)
                goto Lb5
            L24:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L2c:
                java.lang.Object r2 = r8.L$1
                com.disney.wdpro.profile_ui.identity.events.IdentityEvent r2 = (com.disney.wdpro.profile_ui.identity.events.IdentityEvent) r2
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                goto Lb5
            L35:
                r9 = move-exception
                goto L9e
            L37:
                kotlin.ResultKt.throwOnFailure(r9)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                goto L50
            L3b:
                kotlin.ResultKt.throwOnFailure(r9)
                com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl r9 = com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl.this     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                com.disney.wdpro.profile_ui.identity.IdentityManager r9 = com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl.access$getIdentityManager$p(r9)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.L$0 = r0     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.label = r7     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r2 = 0
                java.lang.Object r9 = com.disney.wdpro.profile_ui.identity.IdentityManager.launchSecondarySignIn$default(r9, r2, r8, r7, r2)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                if (r9 != r1) goto L50
                goto Lb4
            L50:
                com.disney.wdpro.profile_ui.identity.events.IdentityEvent r9 = (com.disney.wdpro.profile_ui.identity.events.IdentityEvent) r9     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                boolean r2 = r9 instanceof com.disney.wdpro.profile_ui.identity.events.ReauthEvent     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                if (r2 != 0) goto L88
                boolean r2 = r9 instanceof com.disney.wdpro.profile_ui.identity.events.IdentityFlowEvent     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                if (r2 == 0) goto L5b
                goto L88
            L5b:
                boolean r2 = r9 instanceof com.disney.wdpro.profile_ui.identity.events.CloseEvent     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                if (r2 == 0) goto L72
                com.disney.wdpro.ma.support.authentication.MALoginNavigator$LoginResult r2 = com.disney.wdpro.ma.support.authentication.MALoginNavigator.LoginResult.FAILED     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.L$0 = r0     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.L$1 = r9     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.label = r5     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                java.lang.Object r8 = r0.emit(r2, r8)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                if (r8 != r1) goto Lb5
                goto Lb4
            L72:
                java.util.Objects.toString(r9)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                com.disney.wdpro.ma.support.authentication.MALoginNavigator$LoginResult r2 = com.disney.wdpro.ma.support.authentication.MALoginNavigator.LoginResult.FAILED     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.L$0 = r0     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.L$1 = r9     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.label = r4     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                java.lang.Object r8 = r0.emit(r2, r8)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                if (r8 != r1) goto Lb5
                goto Lb4
            L88:
                java.util.Objects.toString(r9)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                com.disney.wdpro.ma.support.authentication.MALoginNavigator$LoginResult r2 = com.disney.wdpro.ma.support.authentication.MALoginNavigator.LoginResult.SUCCESS     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.L$0 = r0     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.L$1 = r9     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                r8.label = r6     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                java.lang.Object r8 = r0.emit(r2, r8)     // Catch: com.disney.wdpro.profile_ui.identity.model.IdentityException -> L35
                if (r8 != r1) goto Lb5
                goto Lb4
            L9e:
                com.disney.wdpro.ma.support.authentication.MALoginNavigator$LoginResult r2 = com.disney.wdpro.ma.support.authentication.MALoginNavigator.LoginResult.FAILED
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r8.L$0 = r4
                java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
                r8.L$1 = r9
                r8.label = r3
                java.lang.Object r8 = r0.emit(r2, r8)
                if (r8 != r1) goto Lb5
            Lb4:
                return r1
            Lb5:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.ma.support.authentication.MALoginNavigatorImpl.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(j<? super MALoginNavigator.LoginResult> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public MALoginNavigatorImpl(@NotNull IdentityManager identityManager) {
        Intrinsics.checkNotNullParameter(identityManager, "identityManager");
        this.identityManager = identityManager;
    }

    @Override // com.disney.wdpro.ma.support.authentication.MALoginNavigator
    @NotNull
    public i<MALoginNavigator.LoginResult> requestReAuthentication() {
        return k.K(new AnonymousClass1(null));
    }
}
