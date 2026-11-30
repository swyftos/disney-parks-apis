package a9;

import android.database.SQLException;
import androidx.coroutines.a1;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ExceptionsKt;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B)\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JB\u0010\u001c\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00162\u0006\u0010\u0012\u001a\u00020\u00112\"\u0010\u001b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0017H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010'\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010$R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R$\u00100\u001a\u0012\u0012\u0004\u0012\u00020\f0,j\b\u0012\u0004\u0012\u00020\f`-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00105\u001a\u000601j\u0002`28\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010D\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0014\u0010E\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"La9/h;", "La9/c;", "Lj9/c;", "driver", "", "fileName", "<init>", "(Lj9/c;Ljava/lang/String;)V", "", "maxNumOfReaders", "maxNumOfWriters", "(Lj9/c;Ljava/lang/String;II)V", "La9/p;", "connection", "Lkotlin/coroutines/CoroutineContext;", "s", "(La9/p;)Lkotlin/coroutines/CoroutineContext;", "", "isReadOnly", "", "y", "(Z)V", "R", "Lkotlin/Function2;", "Landroidx/room/a1;", "Lkotlin/coroutines/Continuation;", "", "block", "O0", "(ZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "()V", "a", "Lj9/c;", "La9/o;", "b", "La9/o;", "readers", "c", "writers", "La9/b;", com.baidu.mapsdkplatform.comapi.d.a, "La9/b;", "connectionElementKey", "Ljava/lang/ThreadLocal;", "Landroidx/room/concurrent/ThreadLocal;", "e", "Ljava/lang/ThreadLocal;", "connectionThreadLocal", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "f", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isClosed", "Lkotlin/time/Duration;", "g", "J", "getTimeout-UwyO8pc$room_runtime", "()J", "setTimeout-LRDsOJo$room_runtime", "(J)V", "timeout", "h", "I", "getOnTimeout$room_runtime", "()I", "setOnTimeout$room_runtime", "(I)V", "onTimeout", "isClosed", "()Z", "room-runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConnectionPoolImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionPoolImpl.kt\nandroidx/room/coroutines/ConnectionPoolImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,552:1\n1#2:553\n*E\n"})
public final class h implements a9.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final j9.c driver;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final o readers;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final o writers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final a9.b connectionElementKey;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ThreadLocal<p> connectionThreadLocal;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AtomicBoolean _isClosed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private long timeout;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private int onTimeout;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.coroutines.ConnectionPoolImpl", f = "ConnectionPoolImpl.kt", i = {2, 2, 2, 2, 2, 3, 3}, l = {120, 124, 143, 148}, m = "useConnection", n = {"block", "pool", "connection", "currentContext", "isReadOnly", "pool", "connection"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1"})
    static final class a<R> extends ContinuationImpl {
        boolean j;
        Object k;
        Object l;
        Object m;
        Object n;
        Object o;
        Object p;
        /* synthetic */ Object q;
        int s;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.q = obj;
            this.s |= LinearLayoutManager.INVALID_OFFSET;
            return h.this.O0(false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$2", f = "ConnectionPoolImpl.kt", i = {}, l = {121}, m = "invokeSuspend", n = {}, s = {})
    static final class b<R> extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
        int j;
        final /* synthetic */ Function2<a1, Continuation<? super R>, Object> k;
        final /* synthetic */ p l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super a1, ? super Continuation<? super R>, ? extends Object> function2, p pVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = function2;
            this.l = pVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function2<a1, Continuation<? super R>, Object> function2 = this.k;
            p pVar = this.l;
            this.j = 1;
            Object objInvoke = function2.invoke(pVar, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.coroutines.ConnectionPoolImpl$useConnection$4", f = "ConnectionPoolImpl.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
    static final class c<R> extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
        int j;
        final /* synthetic */ Function2<a1, Continuation<? super R>, Object> k;
        final /* synthetic */ Ref.ObjectRef<p> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(Function2<? super a1, ? super Continuation<? super R>, ? extends Object> function2, Ref.ObjectRef<p> objectRef, Continuation<? super c> continuation) {
            super(2, continuation);
            this.k = function2;
            this.l = objectRef;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Function2<a1, Continuation<? super R>, Object> function2 = this.k;
            Object obj2 = this.l.element;
            this.j = 1;
            Object objInvoke = function2.invoke(obj2, this);
            return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
        }

        public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public h(final j9.c cVar, final String str) {
        Intrinsics.checkNotNullParameter(cVar, "driver");
        Intrinsics.checkNotNullParameter(str, "fileName");
        this.connectionElementKey = new a9.b();
        this.connectionThreadLocal = new ThreadLocal<>();
        this._isClosed = new AtomicBoolean(false);
        Duration.Companion companion = Duration.Companion;
        this.timeout = DurationKt.toDuration(30, DurationUnit.SECONDS);
        this.onTimeout = 2;
        this.driver = cVar;
        o oVar = new o(1, new Function0() { // from class: a9.f
            public final Object invoke() {
                return h.k(cVar, str);
            }
        });
        this.readers = oVar;
        this.writers = oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public static final Unit A(h hVar, boolean z) throws KotlinNothingValueException {
        hVar.y(z);
        return Unit.INSTANCE;
    }

    private final boolean isClosed() {
        return this._isClosed.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j9.b k(j9.c cVar, String str) {
        return cVar.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j9.b l(j9.c cVar, String str) {
        j9.b bVarA = cVar.a(str);
        j9.a.a(bVarA, "PRAGMA query_only = 1");
        return bVarA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j9.b q(j9.c cVar, String str) {
        return cVar.a(str);
    }

    private final CoroutineContext s(p connection) {
        return new a9.a(this.connectionElementKey, connection).plus(z8.d.a(this.connectionThreadLocal, connection));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    private final void y(boolean isReadOnly) throws KotlinNothingValueException {
        String str = isReadOnly ? "reader" : "writer";
        StringBuilder sb = new StringBuilder();
        sb.append("Timed out attempting to acquire a " + str + " connection.");
        sb.append('\n');
        sb.append('\n');
        sb.append("Writer pool:");
        sb.append('\n');
        this.writers.d(sb);
        sb.append("Reader pool:");
        sb.append('\n');
        this.readers.d(sb);
        try {
            j9.a.b(5, sb.toString());
            throw new KotlinNothingValueException();
        } catch (SQLException e) {
            int i = this.onTimeout;
            if (i == 1) {
                throw e;
            }
            if (i != 2) {
                return;
            }
            e.printStackTrace();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    /* JADX WARN: Code duplicated, block: B:68:0x0132  */
    /* JADX WARN: Code duplicated, block: B:71:0x013e A[Catch: all -> 0x0178, TRY_LEAVE, TryCatch #3 {all -> 0x0178, blocks: (B:64:0x0123, B:69:0x0133, B:71:0x013e, B:81:0x017c, B:82:0x0183), top: B:103:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x015e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0166  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x017c A[Catch: all -> 0x0178, TRY_ENTER, TryCatch #3 {all -> 0x0178, blocks: (B:64:0x0123, B:69:0x0133, B:71:0x013e, B:81:0x017c, B:82:0x0183), top: B:103:0x0123 }] */
    @Override // a9.c
    public <R> Object O0(boolean z, Function2<? super a1, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super R> continuation) throws KotlinNothingValueException {
        a aVar;
        Ref.ObjectRef objectRef;
        Throwable th2;
        o oVar;
        CoroutineContext context;
        Function2<? super a1, ? super Continuation<? super R>, ? extends Object> function3;
        a9.b bVar;
        o oVar2;
        Ref.ObjectRef objectRef2;
        Object obj;
        Ref.ObjectRef objectRef3;
        p pVar;
        final boolean z2 = z;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.s;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                aVar.s = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objG = aVar.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.s;
        boolean z3 = true;
        if (i2 != 0) {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objG);
                return objG;
            }
            if (i2 == 2) {
                ResultKt.throwOnFailure(objG);
                return objG;
            }
            if (i2 == 3) {
                z2 = aVar.j;
                bVar = (a9.b) aVar.p;
                Ref.ObjectRef objectRef4 = (Ref.ObjectRef) aVar.o;
                CoroutineContext coroutineContext = (CoroutineContext) aVar.n;
                Ref.ObjectRef objectRef5 = (Ref.ObjectRef) aVar.m;
                oVar2 = (o) aVar.l;
                function3 = (Function2) aVar.k;
                try {
                    ResultKt.throwOnFailure(objG);
                    objectRef2 = objectRef4;
                    objectRef = objectRef5;
                    context = coroutineContext;
                    try {
                        j jVarL = ((j) objG).l(context);
                        if (this.readers != this.writers || !z2) {
                            z3 = false;
                        }
                        objectRef2.element = new p(bVar, jVarL, z3);
                        obj = objectRef.element;
                        if (obj != null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        CoroutineContext coroutineContextS = s((p) obj);
                        c cVar = new c(function3, objectRef, null);
                        aVar.k = oVar2;
                        aVar.l = objectRef;
                        aVar.m = null;
                        aVar.n = null;
                        aVar.o = null;
                        aVar.p = null;
                        aVar.s = 4;
                        objG = kotlinx.coroutines.i.g(coroutineContextS, cVar, aVar);
                        if (objG != coroutine_suspended) {
                            objectRef3 = objectRef;
                            oVar = oVar2;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th3) {
                        th2 = th3;
                        oVar = oVar2;
                        throw th2;
                    }
                } catch (Throwable th4) {
                    th2 = th4;
                    objectRef = objectRef5;
                    oVar = oVar2;
                    throw th2;
                }
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef3 = (Ref.ObjectRef) aVar.l;
            oVar = (o) aVar.k;
            try {
                ResultKt.throwOnFailure(objG);
            } catch (Throwable th5) {
                objectRef = objectRef3;
                th2 = th5;
            }
            pVar = (p) objectRef3.element;
            if (pVar != null) {
                pVar.o();
                pVar.getDelegate().q();
                oVar.e(pVar.getDelegate());
            }
            return objG;
        }
        ResultKt.throwOnFailure(objG);
        if (isClosed()) {
            j9.a.b(21, "Connection pool is closed");
            throw new KotlinNothingValueException();
        }
        p connectionWrapper = this.connectionThreadLocal.get();
        if (connectionWrapper == null) {
            a9.a aVar2 = (a9.a) aVar.getContext().get(this.connectionElementKey);
            connectionWrapper = aVar2 != null ? aVar2.getConnectionWrapper() : null;
        }
        if (connectionWrapper == null) {
            o oVar3 = z2 ? this.readers : this.writers;
            objectRef = new Ref.ObjectRef();
            try {
                context = aVar.getContext();
                a9.b bVar2 = this.connectionElementKey;
                long j = this.timeout;
                Function0<Unit> function0 = new Function0() { // from class: a9.g
                    public final Object invoke() {
                        return h.A(this.a, z2);
                    }
                };
                aVar.k = function2;
                aVar.l = oVar3;
                aVar.m = objectRef;
                aVar.n = context;
                aVar.o = objectRef;
                aVar.p = bVar2;
                aVar.j = z2;
                aVar.s = 3;
                Object objB = oVar3.b(j, function0, aVar);
                if (objB != coroutine_suspended) {
                    function3 = function2;
                    bVar = bVar2;
                    oVar2 = oVar3;
                    objG = objB;
                    objectRef2 = objectRef;
                    j jVarL2 = ((j) objG).l(context);
                    if (this.readers != this.writers) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    objectRef2.element = new p(bVar, jVarL2, z3);
                    obj = objectRef.element;
                    if (obj != null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    CoroutineContext coroutineContextS2 = s((p) obj);
                    c cVar2 = new c(function3, objectRef, null);
                    aVar.k = oVar2;
                    aVar.l = objectRef;
                    aVar.m = null;
                    aVar.n = null;
                    aVar.o = null;
                    aVar.p = null;
                    aVar.s = 4;
                    objG = kotlinx.coroutines.i.g(coroutineContextS2, cVar2, aVar);
                    if (objG != coroutine_suspended) {
                        objectRef3 = objectRef;
                        oVar = oVar2;
                        pVar = (p) objectRef3.element;
                        if (pVar != null) {
                            pVar.o();
                            pVar.getDelegate().q();
                            oVar.e(pVar.getDelegate());
                        }
                        return objG;
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                oVar = oVar3;
            }
        } else {
            if (!z2 && connectionWrapper.getIsReadOnly()) {
                j9.a.b(1, "Cannot upgrade connection from reader to writer");
                throw new KotlinNothingValueException();
            }
            if (aVar.getContext().get(this.connectionElementKey) == null) {
                CoroutineContext coroutineContextS3 = s(connectionWrapper);
                b bVar3 = new b(function2, connectionWrapper, null);
                aVar.s = 1;
                Object objG2 = kotlinx.coroutines.i.g(coroutineContextS3, bVar3, aVar);
                if (objG2 != coroutine_suspended) {
                    return objG2;
                }
            } else {
                aVar.s = 2;
                Object objInvoke = function2.invoke(connectionWrapper, aVar);
                if (objInvoke != coroutine_suspended) {
                    return objInvoke;
                }
            }
        }
        return coroutine_suspended;
        try {
            throw th2;
        } catch (Throwable th7) {
            try {
                p pVar2 = (p) objectRef.element;
                if (pVar2 == null) {
                    throw th7;
                }
                pVar2.o();
                pVar2.getDelegate().q();
                oVar.e(pVar2.getDelegate());
                throw th7;
            } catch (Throwable th8) {
                ExceptionsKt.addSuppressed(th2, th8);
                throw th7;
            }
        }
    }

    @Override // a9.c, java.lang.AutoCloseable
    public void close() {
        if (this._isClosed.compareAndSet(false, true)) {
            this.readers.c();
            this.writers.c();
        }
    }

    public h(final j9.c cVar, final String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(cVar, "driver");
        Intrinsics.checkNotNullParameter(str, "fileName");
        this.connectionElementKey = new a9.b();
        this.connectionThreadLocal = new ThreadLocal<>();
        this._isClosed = new AtomicBoolean(false);
        Duration.Companion companion = Duration.Companion;
        this.timeout = DurationKt.toDuration(30, DurationUnit.SECONDS);
        this.onTimeout = 2;
        if (i <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if (i2 > 0) {
            this.driver = cVar;
            this.readers = new o(i, new Function0() { // from class: a9.d
                public final Object invoke() {
                    return h.l(cVar, str);
                }
            });
            this.writers = new o(i2, new Function0() { // from class: a9.e
                public final Object invoke() {
                    return h.q(cVar, str);
                }
            });
            return;
        }
        throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
    }
}
