package com.disney.id.android.ui.viewmodel;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: IdentityViewModel.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.id.android.ui.viewmodel.IdentityViewModel$launchTimeoutJob$1", f = "IdentityViewModel.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3}, l = {62, 188, 66, 67}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-IdentityViewModel$launchTimeoutJob$1$1", "$this$launch", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-IdentityViewModel$launchTimeoutJob$1$1"}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "I$0", "I$1"})
final class IdentityViewModel$launchTimeoutJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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
        Continuation<Unit> identityViewModel$launchTimeoutJob$1 = new IdentityViewModel$launchTimeoutJob$1(this.this$0, continuation);
        identityViewModel$launchTimeoutJob$1.L$0 = obj;
        return identityViewModel$launchTimeoutJob$1;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009b A[Catch: all -> 0x00ea, TryCatch #2 {all -> 0x00ea, blocks: (B:35:0x00ca, B:29:0x0095, B:31:0x009b), top: B:50:0x0095 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c9  */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00de, code lost:
    
        if (r6.complete(r19) == r2) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        IdentityViewModel identityViewModel;
        int i;
        Identity.Companion companion;
        FlowResult.Timeout timeout;
        IdentityViewModel identityViewModel2;
        Mutex mutex2;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        int i3 = 0;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay-VtjQ1oo(IdentityViewModel.LAUNCH_TIMEOUT, (Continuation) this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 == 2) {
                int i4 = this.I$0;
                IdentityViewModel identityViewModel3 = (IdentityViewModel) this.L$2;
                Mutex mutex3 = (Mutex) this.L$1;
                ResultKt.throwOnFailure(obj);
                i = i4;
                mutex = mutex3;
                identityViewModel = identityViewModel3;
                try {
                    if (CoroutineScopeKt.isActive(coroutineScope)) {
                        Stumper.e$default(identityViewModel.getStumper$IdentitySDK_release(), "IdentityViewModel", "Page Ready Not Received", null, null, 12, null);
                        companion = Identity.INSTANCE;
                        timeout = FlowResult.Timeout.INSTANCE;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = mutex;
                        this.L$2 = identityViewModel;
                        this.I$0 = i;
                        this.I$1 = 0;
                        this.label = 3;
                        if (companion.setFlowResult$IdentitySDK_release(timeout, this) == coroutine_suspended) {
                            identityViewModel2 = identityViewModel;
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = mutex;
                            this.L$2 = null;
                            this.I$0 = i;
                            this.I$1 = i3;
                            this.label = 4;
                        }
                        return coroutine_suspended;
                    }
                    mutex2 = mutex;
                    Unit unit = Unit.INSTANCE;
                    mutex2.unlock((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    th = th;
                    mutex2 = mutex;
                    mutex2.unlock((Object) null);
                    throw th;
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex2 = (Mutex) this.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                    Unit unit2 = Unit.INSTANCE;
                    mutex2.unlock((Object) null);
                    return Unit.INSTANCE;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.unlock((Object) null);
                    throw th;
                }
            }
            i3 = this.I$1;
            int i5 = this.I$0;
            identityViewModel2 = (IdentityViewModel) this.L$2;
            Mutex mutex4 = (Mutex) this.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                i = i5;
                mutex = mutex4;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = mutex;
                this.L$2 = null;
                this.I$0 = i;
                this.I$1 = i3;
                this.label = 4;
            } catch (Throwable th3) {
                th = th3;
                mutex2 = mutex4;
                mutex2.unlock((Object) null);
                throw th;
            }
        }
        mutex = this.this$0.cancelLock;
        identityViewModel = this.this$0;
        this.L$0 = coroutineScope;
        this.L$1 = mutex;
        this.L$2 = identityViewModel;
        this.I$0 = 0;
        this.label = 2;
        if (mutex.lock((Object) null, (Continuation) this) != coroutine_suspended) {
            i = 0;
            if (CoroutineScopeKt.isActive(coroutineScope)) {
                Stumper.e$default(identityViewModel.getStumper$IdentitySDK_release(), "IdentityViewModel", "Page Ready Not Received", null, null, 12, null);
                companion = Identity.INSTANCE;
                timeout = FlowResult.Timeout.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = mutex;
                this.L$2 = identityViewModel;
                this.I$0 = i;
                this.I$1 = 0;
                this.label = 3;
                if (companion.setFlowResult$IdentitySDK_release(timeout, this) == coroutine_suspended) {
                    identityViewModel2 = identityViewModel;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = mutex;
                    this.L$2 = null;
                    this.I$0 = i;
                    this.I$1 = i3;
                    this.label = 4;
                }
            }
            mutex2 = mutex;
            Unit unit3 = Unit.INSTANCE;
            mutex2.unlock((Object) null);
            return Unit.INSTANCE;
        }
        return coroutine_suspended;
    }
}
