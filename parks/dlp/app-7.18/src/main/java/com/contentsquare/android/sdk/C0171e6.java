package com.contentsquare.android.sdk;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.e6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@SourceDebugExtension({"SMAP\nSnapshotPausingController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotPausingController.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/SnapshotPausingController\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,68:1\n120#2,10:69\n*S KotlinDebug\n*F\n+ 1 SnapshotPausingController.kt\ncom/contentsquare/android/analytics/internal/features/clientmode/ui/overlay/captureusecase/SnapshotPausingController\n*L\n65#1:69,10\n*E\n"})
public final class C0171e6 {

    @NotNull
    public final Mutex a = MutexKt.Mutex(false);

    /* JADX INFO: renamed from: com.contentsquare.android.sdk.e6$a */
    @DebugMetadata(c = "com.contentsquare.android.analytics.internal.features.clientmode.ui.overlay.captureusecase.SnapshotPausingController", f = "SnapshotPausingController.kt", i = {0}, l = {74}, m = "waitIfPaused", n = {"$this$withLock_u24default$iv"}, s = {"L$0"})
    public static final class a extends ContinuationImpl {
        public Mutex a;
        public /* synthetic */ Object b;
        public int d;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return C0171e6.this.a(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object a(@NotNull Function0<Unit> function0, @NotNull Continuation<? super Unit> continuation) {
        a aVar;
        Mutex mutex;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.a.isLocked()) {
                return Unit.INSTANCE;
            }
            function0.invoke();
            mutex = this.a;
            aVar.a = mutex;
            aVar.d = 1;
            if (mutex.lock((Object) null, aVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = aVar.a;
            ResultKt.throwOnFailure(obj);
        }
        try {
            return Unit.INSTANCE;
        } finally {
            mutex.unlock((Object) null);
        }
    }
}
