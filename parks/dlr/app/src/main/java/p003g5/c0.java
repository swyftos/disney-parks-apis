package p003g5;

import gn0.g;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zm0.i;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\u001c\u0010\n\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007H\u0096@¢\u0006\u0004\b\u000b\u0010\fJ:\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00062\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0014\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001bR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b\u0017\u0010 ¨\u0006\""}, d2 = {"Lg5/c0;", "Lg5/t;", "", "filePath", "<init>", "(Ljava/lang/String;)V", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "block", "a", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "d", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "Ljava/lang/String;", "Lgn0/a;", "b", "Lgn0/a;", "mutex", "Lg5/b;", "Lg5/b;", "version", "Lzm0/i;", "", "Lzm0/i;", "()Lzm0/i;", "updateNotifications", "datastore-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSingleProcessCoordinator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SingleProcessCoordinator.kt\nandroidx/datastore/core/SingleProcessCoordinator\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 MutexUtils.kt\nandroidx/datastore/core/MutexUtilsKt\n*L\n1#1,60:1\n120#2,10:61\n32#3,10:71\n*S KotlinDebug\n*F\n+ 1 SingleProcessCoordinator.kt\nandroidx/datastore/core/SingleProcessCoordinator\n*L\n40#1:61,10\n49#1:71,10\n*E\n"})
public final class c0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String filePath;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final gn0.a mutex;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p003g5.b version;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final i<Unit> updateNotifications;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", i = {0, 0, 1}, l = {66, 41}, m = "lock", n = {"block", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class a<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11760o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        Object f11761p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11762q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11764s;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11762q = obj;
            this.f11764s |= androidx.customview.widget.a.INVALID_ID;
            return c0.this.a(null, this);
        }
    }

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessCoordinator", f = "SingleProcessCoordinator.kt", i = {0, 0}, l = {50}, m = "tryLock", n = {"$this$withTryLock_u24default$iv", "locked$iv"}, s = {"L$0", "Z$0"})
    static final class b<T> extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f11765o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f11766p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f11767q;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        int f11769s;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11767q = obj;
            this.f11769s |= androidx.customview.widget.a.INVALID_ID;
            return c0.this.c(null, this);
        }
    }

    /* JADX INFO: renamed from: g5.c0$c, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lzm0/j;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.datastore.core.SingleProcessCoordinator$updateNotifications$1", f = "SingleProcessCoordinator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class j extends SuspendLambda implements Function2<zm0.j<? super Unit>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f11770o;

        j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new j(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f11770o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull zm0.j<? super Unit> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c0(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.filePath = str;
        this.mutex = g.b(false, 1, (Object) null);
        this.version = new p003g5.b(0);
        this.updateNotifications = k.K(new j(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r8 == r1) goto L25;
     */
    @Override // p003g5.t
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public <T> Object a(@NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i6 = aVar.f11764s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                aVar.f11764s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objInvoke = aVar.f11762q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = aVar.f11764s;
        try {
            if (i7 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                this = this.mutex;
                aVar.f11760o = function1;
                aVar.f11761p = this;
                aVar.f11764s = 1;
                if (this.q((Object) null, aVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i7 == 1) {
                this = (gn0.a) aVar.f11761p;
                function1 = (Function1) aVar.f11760o;
                ResultKt.throwOnFailure(objInvoke);
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (gn0.a) aVar.f11760o;
                ResultKt.throwOnFailure(objInvoke);
            }
            this.u((Object) null);
            return objInvoke;
            aVar.f11760o = this;
            aVar.f11761p = null;
            aVar.f11764s = 2;
            objInvoke = function1.invoke(aVar);
        } catch (Throwable th) {
            this.u((Object) null);
            throw th;
        }
    }

    @Override // p003g5.t
    @NotNull
    public i<Unit> b() {
        return this.updateNotifications;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p003g5.t
    @Nullable
    public <T> Object c(@NotNull Function2<? super Boolean, ? super Continuation<? super T>, ? extends Object> function2, @NotNull Continuation<? super T> continuation) throws Throwable {
        b bVar;
        gn0.a aVar;
        boolean z5;
        Throwable th;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i6 = bVar.f11769s;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                bVar.f11769s = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f11767q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = bVar.f11769s;
        if (i7 != 0) {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z5 = bVar.f11766p;
            aVar = (gn0.a) bVar.f11765o;
            try {
                ResultKt.throwOnFailure(obj);
                if (z5) {
                    aVar.u((Object) null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z5) {
                    aVar.u((Object) null);
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        gn0.a aVar2 = this.mutex;
        boolean zB = aVar2.b((Object) null);
        try {
            Boolean boolBoxBoolean = Boxing.boxBoolean(zB);
            bVar.f11765o = aVar2;
            bVar.f11766p = zB;
            bVar.f11769s = 1;
            Object objInvoke = function2.invoke(boolBoxBoolean, bVar);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            aVar = aVar2;
            z5 = zB;
            obj = objInvoke;
            if (z5) {
                aVar.u((Object) null);
            }
            return obj;
        } catch (Throwable th3) {
            aVar = aVar2;
            z5 = zB;
            th = th3;
            if (z5) {
                aVar.u((Object) null);
            }
            throw th;
        }
    }

    @Override // p003g5.t
    @Nullable
    public Object d(@NotNull Continuation<? super Integer> continuation) {
        return Boxing.boxInt(this.version.b());
    }

    @Override // p003g5.t
    @Nullable
    public Object e(@NotNull Continuation<? super Integer> continuation) {
        return Boxing.boxInt(this.version.d());
    }
}
