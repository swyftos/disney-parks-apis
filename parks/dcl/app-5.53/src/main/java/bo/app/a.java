package bo.app;

import com.braze.support.BrazeLogger;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.sync.Semaphore;
import kotlinx.coroutines.sync.SemaphoreKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public abstract class a {
    private final Semaphore a = SemaphoreKt.Semaphore$default(1, 0, 2, (Object) null);

    /* JADX INFO: renamed from: bo.app.a$a, reason: collision with other inner class name */
    static final class C0008a extends Lambda implements Function0 {
        final /* synthetic */ Object b;
        final /* synthetic */ boolean c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0008a(Object obj, boolean z) {
            super(0);
            this.b = obj;
            this.c = z;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Tried to confirm outboundObject [" + this.b + "] with success [" + this.c + "], but the cache wasn't locked, so not doing anything.";
        }
    }

    static final class b extends Lambda implements Function0 {
        b() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Notifying confirmAndUnlock listeners for cache: " + a.this;
        }
    }

    static final class c extends Lambda implements Function0 {
        c() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Cache locked successfully for export: " + a.this;
        }
    }

    static final class d extends Lambda implements Function0 {
        public static final d b = new d();

        d() {
            super(0);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return "Received call to export dirty object, but the cache was already locked.";
        }
    }

    static final class e extends SuspendLambda implements Function2 {
        Object b;
        int c;

        e(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation create(Object obj, Continuation continuation) {
            return a.this.new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Semaphore semaphore;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.c;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Semaphore semaphore2 = a.this.a;
                this.b = semaphore2;
                this.c = 1;
                if (semaphore2.acquire(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                semaphore = semaphore2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                semaphore = (Semaphore) this.b;
                ResultKt.throwOnFailure(obj);
            }
            try {
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                semaphore.release();
            }
        }
    }

    public abstract void b(Object obj, boolean z);

    public final boolean b() {
        return this.a.getAvailablePermits() == 0;
    }

    public final void c() {
        BuildersKt.runBlocking$default((CoroutineContext) null, new e(null), 1, (Object) null);
    }

    public abstract Object d();

    public final synchronized Object a() throws Throwable {
        a aVar;
        a aVar2;
        Object objD;
        try {
            try {
                if (this.a.tryAcquire()) {
                    aVar2 = this;
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, aVar2, (BrazeLogger.Priority) null, (Throwable) null, new c(), 3, (Object) null);
                    objD = aVar2.d();
                } else {
                    aVar2 = this;
                    try {
                        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, aVar2, (BrazeLogger.Priority) null, (Throwable) null, d.b, 3, (Object) null);
                        objD = null;
                    } catch (Throwable th) {
                        th = th;
                        aVar = aVar2;
                        Throwable th2 = th;
                        throw th2;
                    }
                }
                return objD;
            } catch (Throwable th3) {
                th = th3;
                aVar = this;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public final synchronized boolean a(Object obj, boolean z) {
        if (this.a.getAvailablePermits() != 0) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.W, (Throwable) null, new C0008a(obj, z), 2, (Object) null);
            return false;
        }
        b(obj, z);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this, BrazeLogger.Priority.V, (Throwable) null, new b(), 2, (Object) null);
        this.a.release();
        return true;
    }
}
