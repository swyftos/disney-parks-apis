package com.disney.id.android.ui.viewmodel;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.bridge.FlowResult;
import com.disney.id.android.core.logging.Stumper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.z0;
import wo0.a;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.id.android.ui.viewmodel.IdentityViewModel$launchTimeoutJob$1", f = "IdentityViewModel.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {67, 221, 71, 72}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-IdentityViewModel$launchTimeoutJob$1$1", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-IdentityViewModel$launchTimeoutJob$1$1"}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nIdentityViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityViewModel.kt\ncom/disney/id/android/ui/viewmodel/IdentityViewModel$launchTimeoutJob$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,215:1\n116#2,11:216\n*S KotlinDebug\n*F\n+ 1 IdentityViewModel.kt\ncom/disney/id/android/ui/viewmodel/IdentityViewModel$launchTimeoutJob$1\n*L\n68#1:216,11\n*E\n"})
final class IdentityViewModel$launchTimeoutJob$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ IdentityViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityViewModel$launchTimeoutJob$1(IdentityViewModel identityViewModel, Continuation<? super IdentityViewModel$launchTimeoutJob$1> continuation) {
        super(2, continuation);
        this.this$0 = identityViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IdentityViewModel$launchTimeoutJob$1 identityViewModel$launchTimeoutJob$1 = new IdentityViewModel$launchTimeoutJob$1(this.this$0, continuation);
        identityViewModel$launchTimeoutJob$1.L$0 = obj;
        return identityViewModel$launchTimeoutJob$1;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0095 A[Catch: all -> 0x00d9, TryCatch #2 {all -> 0x00d9, blocks: (B:35:0x00c2, B:29:0x008f, B:31:0x0095), top: B:50:0x008f }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d6, code lost:
    
        if (r6.complete(r19) == r2) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar;
        IdentityViewModel identityViewModel;
        int i;
        Identity.Companion companion;
        FlowResult.Timeout timeout;
        IdentityViewModel identityViewModel2;
        a aVar2;
        p0 p0Var = (p0) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        int i3 = 0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            long j = IdentityViewModel.LAUNCH_TIMEOUT;
            this.L$0 = p0Var;
            this.label = 1;
            if (z0.c(j, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 == 2) {
                int i4 = this.I$0;
                IdentityViewModel identityViewModel3 = (IdentityViewModel) this.L$2;
                a aVar3 = (a) this.L$1;
                ResultKt.throwOnFailure(obj);
                i = i4;
                aVar = aVar3;
                identityViewModel = identityViewModel3;
                try {
                    if (q0.i(p0Var)) {
                        Stumper.e$default(identityViewModel.getStumper$IdentitySDK_release(), "IdentityViewModel", "Page Ready Not Received", null, null, 12, null);
                        companion = Identity.INSTANCE;
                        timeout = FlowResult.Timeout.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        this.L$1 = aVar;
                        this.L$2 = identityViewModel;
                        this.I$0 = i;
                        this.I$1 = 0;
                        this.label = 3;
                        if (companion.setFlowResult$IdentitySDK_release(timeout, this) == coroutine_suspended) {
                            identityViewModel2 = identityViewModel;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            this.L$1 = aVar;
                            this.L$2 = null;
                            this.I$0 = i;
                            this.I$1 = i3;
                            this.label = 4;
                        }
                        return coroutine_suspended;
                    }
                    aVar2 = aVar;
                    Unit unit = Unit.INSTANCE;
                    aVar2.E((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    aVar2 = aVar;
                    aVar2.E((Object) null);
                    throw th;
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (a) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit2 = Unit.INSTANCE;
                    aVar2.E((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2.E((Object) null);
                    throw th;
                }
            }
            i3 = this.I$1;
            int i5 = this.I$0;
            identityViewModel2 = (IdentityViewModel) this.L$2;
            a aVar4 = (a) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                i = i5;
                aVar = aVar4;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = aVar;
                this.L$2 = null;
                this.I$0 = i;
                this.I$1 = i3;
                this.label = 4;
            } catch (Throwable th3) {
                th = th3;
                aVar2 = aVar4;
                aVar2.E((Object) null);
                throw th;
            }
        }
        aVar = this.this$0.cancelLock;
        identityViewModel = this.this$0;
        this.L$0 = p0Var;
        this.L$1 = aVar;
        this.L$2 = identityViewModel;
        this.I$0 = 0;
        this.label = 2;
        if (aVar.q((Object) null, this) != coroutine_suspended) {
            i = 0;
            if (q0.i(p0Var)) {
                Stumper.e$default(identityViewModel.getStumper$IdentitySDK_release(), "IdentityViewModel", "Page Ready Not Received", null, null, 12, null);
                companion = Identity.INSTANCE;
                timeout = FlowResult.Timeout.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.L$1 = aVar;
                this.L$2 = identityViewModel;
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 3;
                if (companion.setFlowResult$IdentitySDK_release(timeout, this) == coroutine_suspended) {
                    identityViewModel2 = identityViewModel;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = aVar;
                    this.L$2 = null;
                    this.I$0 = i;
                    this.I$1 = i3;
                    this.label = 4;
                }
            }
            aVar2 = aVar;
            Unit unit3 = Unit.INSTANCE;
            aVar2.E((Object) null);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
