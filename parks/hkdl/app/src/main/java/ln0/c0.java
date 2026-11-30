package ln0;

import com.baidu.location.BDLocation;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rn0.g;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b\u0017\u0010 ¨\u0006\""}, d2 = {"Lc5/c0;", "Lc5/t;", "", "filePath", "<init>", "(Ljava/lang/String;)V", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Ljava/lang/String;", "Lrn0/a;", "b", "Lrn0/a;", "mutex", "Lc5/b;", "Lc5/b;", "version", "Lln0/i;", "", "Lln0/i;", "()Lln0/i;", "updateNotifications", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleProcessCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleProcessCoordinator.kt\nandroidx/datastore/core/SingleProcessCoordinator\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 MutexUtils.kt\nandroidx/datastore/core/MutexUtilsKt\n*L\n1#1,60:1\n120#2,10:61\n32#3,10:71\n*S KotlinDebug\n*F\n+ 1 SingleProcessCoordinator.kt\nandroidx/datastore/core/SingleProcessCoordinator\n*L\n40#1:61,10\n49#1:71,10\n*E\n"})
public final class c0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final String filePath;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final rn0.a mutex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final ln0.b version;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final i<Unit> updateNotifications;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", i = {0, 0, 1}, l = {BDLocation.TypeOffLineLocation, 41}, m = "lock", n = {"block", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10601j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        Object f10602k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f10603l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f10605n;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f10603l = obj;
            this.f10605n |= Integer.MIN_VALUE;
            return c0.this.a(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", i = {0, 0}, l = {50}, m = "tryLock", n = {"$this$withTryLock_u24default$iv", "locked$iv"}, s = {"L$0", "Z$0"})
    static final class b<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f10606j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f10607k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f10608l;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        int f10610n;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f10608l = obj;
            this.f10610n |= Integer.MIN_VALUE;
            return c0.this.c(null, this);
        }
    }

    /* JADX INFO: renamed from: c5.c0$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lln0/j;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", f = "SingleProcessCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<ln0.j<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f10611j;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f10611j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        public final Object invoke(ln0.j<? super Unit> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c0(String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.filePath = str;
        this.mutex = g.b(false, 1, (Object) null);
        this.version = new ln0.b(0);
        this.updateNotifications = k.J(new j(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r8 == r1) goto L25;
     */
    @Override // ln0.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> Object a(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f10605n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                aVar.f10605n = i6 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objInvoke = aVar.f10603l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f10605n;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                this = this.mutex;
                aVar.f10601j = function1;
                aVar.f10602k = this;
                aVar.f10605n = 1;
                if (this.i((Object) null, aVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i7 == 1) {
                this = (rn0.a) aVar.f10602k;
                function1 = (Function1) aVar.f10601j;
                ResultKt.throwOnFailure(objInvoke);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (rn0.a) aVar.f10601j;
                ResultKt.throwOnFailure(objInvoke);
            }
            this.k((Object) null);
            return objInvoke;
            aVar.f10601j = this;
            aVar.f10602k = null;
            aVar.f10605n = 2;
            objInvoke = function1.invoke(aVar);
        } catch (Throwable th) {
            this.k((Object) null);
            throw th;
        }
    }

    @Override // ln0.t
    public i<Unit> b() {
        return this.updateNotifications;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ln0.t
    public <T> Object c(Function2<? super Boolean, ? super Continuation<? super T>, ? extends Object> function2, Continuation<? super T> continuation) throws Throwable {
        b bVar;
        rn0.a aVar;
        boolean z6;
        Throwable th;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f10610n;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                bVar.f10610n = i6 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f10608l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f10610n;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z6 = bVar.f10607k;
            aVar = (rn0.a) bVar.f10606j;
            try {
                ResultKt.throwOnFailure(obj);
                if (z6) {
                    aVar.k((Object) null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z6) {
                    aVar.k((Object) null);
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        rn0.a aVar2 = this.mutex;
        boolean zB = aVar2.b((Object) null);
        try {
            Boolean boolBoxBoolean = Boxing.boxBoolean(zB);
            bVar.f10606j = aVar2;
            bVar.f10607k = zB;
            bVar.f10610n = 1;
            Object objInvoke = function2.invoke(boolBoxBoolean, bVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
            z6 = zB;
            obj = objInvoke;
            if (z6) {
                aVar.k((Object) null);
            }
            return obj;
        } catch (Throwable th3) {
            aVar = aVar2;
            z6 = zB;
            th = th3;
            if (z6) {
                aVar.k((Object) null);
            }
            throw th;
        }
    }

    @Override // ln0.t
    public Object d(Continuation<? super Integer> continuation) {
        return Boxing.boxInt(this.version.b());
    }

    @Override // ln0.t
    public Object e(Continuation<? super Integer> continuation) {
        return Boxing.boxInt(this.version.d());
    }
}
