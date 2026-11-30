package f9;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.coroutines.a1;
import androidx.coroutines.f0;
import androidx.coroutines.w0;
import androidx.coroutines.z0;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001aB\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0087@¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001c\u0010\u000e\u001a\u00020\r*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001a1\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00032\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"R", "Landroidx/room/f0;", "db", "", "isReadOnly", "inTransaction", "Lkotlin/Function1;", "Lj9/b;", "block", com.baidu.mapsdkplatform.comapi.d.a, "(Landroidx/room/f0;ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Landroidx/room/f0;ZZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "b", "(Landroidx/room/f0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lk9/f;", "sqLiteQuery", "maybeCopy", "Landroid/os/CancellationSignal;", "signal", "Landroid/database/Cursor;", "e", "(Landroidx/room/f0;Lk9/f;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;", "Lk9/c;", "", "a", "(Lk9/c;)V", "Ljava/io/File;", "databaseFile", "", "f", "(Ljava/io/File;)I", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/DBUtil")
@SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n115#1,2:260\n118#1:264\n115#1,2:265\n118#1:269\n48#2:262\n67#2:263\n48#2:267\n67#2:268\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n53#1:260,2\n53#1:264\n101#1:265,2\n101#1:269\n54#1:262\n54#1:263\n102#1:267\n102#1:268\n*E\n"})
final /* synthetic */ class e {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", f = "DBUtil.android.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class a<R> extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
        int j;
        final /* synthetic */ CoroutineContext k;
        final /* synthetic */ f0 l;
        final /* synthetic */ boolean m;
        final /* synthetic */ boolean n;
        final /* synthetic */ Function1<j9.b, R> o;

        /* JADX INFO: renamed from: f9.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1", f = "DBUtil.android.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n48#2:260\n67#2:261\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n*L\n77#1:260\n77#1:261\n*E\n"})
        static final class C0167a extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
            int j;
            final /* synthetic */ f0 k;
            final /* synthetic */ boolean l;
            final /* synthetic */ boolean m;
            final /* synthetic */ Function1<j9.b, R> n;

            /* JADX INFO: renamed from: f9.e$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Landroidx/room/a1;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, 59, 60}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
            @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n*L\n1#1,171:1\n78#2,2:172\n*E\n"})
            public static final class C0168a extends SuspendLambda implements Function2<a1, Continuation<? super R>, Object> {
                Object j;
                int k;
                /* synthetic */ Object l;
                final /* synthetic */ boolean m;
                final /* synthetic */ boolean n;
                final /* synthetic */ f0 o;
                final /* synthetic */ Function1 p;

                /* JADX INFO: renamed from: f9.e$a$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Landroidx/room/z0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n*L\n1#1,59:1\n78#2,2:60\n*E\n"})
                public static final class C0169a extends SuspendLambda implements Function2<z0<R>, Continuation<? super R>, Object> {
                    int j;
                    private /* synthetic */ Object k;
                    final /* synthetic */ Function1 l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0169a(Continuation continuation, Function1 function1) {
                        super(2, continuation);
                        this.l = function1;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(z0<R> z0Var, Continuation<? super R> continuation) {
                        return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0169a c0169a = new C0169a(continuation, this.l);
                        c0169a.k = obj;
                        return c0169a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.j != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        z0 z0Var = (z0) this.k;
                        Intrinsics.checkNotNull(z0Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                        return this.l.invoke(((a9.q) z0Var).getDelegate());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0168a(boolean z, boolean z2, f0 f0Var, Continuation continuation, Function1 function1) {
                    super(2, continuation);
                    this.m = z;
                    this.n = z2;
                    this.o = f0Var;
                    this.p = function1;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(a1 a1Var, Continuation<? super R> continuation) {
                    return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0168a c0168a = new C0168a(this.m, this.n, this.o, continuation, this.p);
                    c0168a.l = obj;
                    return c0168a;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[PHI: r1 r8
  0x00a2: PHI (r1v11 androidx.room.a1) = (r1v8 androidx.room.a1), (r1v18 androidx.room.a1) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r8v14 java.lang.Object) = (r8v13 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
                /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
                /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
                /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[RETURN] */
                public final Object invokeSuspend(Object obj) {
                    a1.a aVar;
                    a1 a1Var;
                    a1 a1Var2;
                    a1.a aVar2;
                    a1 a1Var3;
                    Object objD;
                    Object obj2;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.k;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        a1 a1Var4 = (a1) this.l;
                        if (!this.m) {
                            Intrinsics.checkNotNull(a1Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                            return this.p.invoke(((a9.q) a1Var4).getDelegate());
                        }
                        boolean z = this.n;
                        aVar = z ? a1.a.DEFERRED : a1.a.IMMEDIATE;
                        if (z) {
                            a1Var = a1Var4;
                            C0169a c0169a = new C0169a(null, this.p);
                            this.l = a1Var;
                            this.j = null;
                            this.k = 3;
                            obj = a1Var.c(aVar, c0169a, this);
                            if (obj != coroutine_suspended) {
                                if (this.n) {
                                    return obj;
                                }
                                this.l = obj;
                                this.k = 4;
                                objD = a1Var.d(this);
                                if (objD != coroutine_suspended) {
                                    obj2 = obj;
                                    obj = objD;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.o.getInvalidationTracker().z();
                                    }
                                    return obj2;
                                }
                            }
                        } else {
                            this.l = a1Var4;
                            this.j = aVar;
                            this.k = 1;
                            Object objD2 = a1Var4.d(this);
                            if (objD2 != coroutine_suspended) {
                                a1Var2 = a1Var4;
                                obj = objD2;
                                aVar2 = aVar;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i == 1) {
                        aVar2 = (a1.a) this.j;
                        a1Var2 = (a1) this.l;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i == 2) {
                            aVar2 = (a1.a) this.j;
                            a1Var3 = (a1) this.l;
                            ResultKt.throwOnFailure(obj);
                            aVar = aVar2;
                            a1Var = a1Var3;
                            C0169a c0169a2 = new C0169a(null, this.p);
                            this.l = a1Var;
                            this.j = null;
                            this.k = 3;
                            obj = a1Var.c(aVar, c0169a2, this);
                            if (obj != coroutine_suspended) {
                                if (this.n) {
                                    return obj;
                                }
                                this.l = obj;
                                this.k = 4;
                                objD = a1Var.d(this);
                                if (objD != coroutine_suspended) {
                                    obj2 = obj;
                                    obj = objD;
                                }
                            }
                            return coroutine_suspended;
                        }
                        if (i == 3) {
                            a1Var = (a1) this.l;
                            ResultKt.throwOnFailure(obj);
                            if (this.n) {
                                return obj;
                            }
                            this.l = obj;
                            this.k = 4;
                            objD = a1Var.d(this);
                            if (objD != coroutine_suspended) {
                                obj2 = obj;
                                obj = objD;
                            }
                            return coroutine_suspended;
                        }
                        if (i != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        obj2 = this.l;
                        ResultKt.throwOnFailure(obj);
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        this.o.getInvalidationTracker().z();
                    }
                    return obj2;
                    if (((Boolean) obj).booleanValue()) {
                        aVar = aVar2;
                        a1Var = a1Var2;
                        C0169a c0169a3 = new C0169a(null, this.p);
                        this.l = a1Var;
                        this.j = null;
                        this.k = 3;
                        obj = a1Var.c(aVar, c0169a3, this);
                        if (obj != coroutine_suspended) {
                            if (this.n) {
                                return obj;
                            }
                            this.l = obj;
                            this.k = 4;
                            objD = a1Var.d(this);
                            if (objD != coroutine_suspended) {
                                obj2 = obj;
                                obj = objD;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.o.getInvalidationTracker().z();
                                }
                                return obj2;
                            }
                        }
                    } else {
                        androidx.coroutines.r invalidationTracker = this.o.getInvalidationTracker();
                        this.l = a1Var2;
                        this.j = aVar2;
                        this.k = 2;
                        if (invalidationTracker.F(this) != coroutine_suspended) {
                            a1Var3 = a1Var2;
                            aVar = aVar2;
                            a1Var = a1Var3;
                            C0169a c0169a4 = new C0169a(null, this.p);
                            this.l = a1Var;
                            this.j = null;
                            this.k = 3;
                            obj = a1Var.c(aVar, c0169a4, this);
                            if (obj != coroutine_suspended) {
                                if (this.n) {
                                    return obj;
                                }
                                this.l = obj;
                                this.k = 4;
                                objD = a1Var.d(this);
                                if (objD != coroutine_suspended) {
                                    obj2 = obj;
                                    obj = objD;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.o.getInvalidationTracker().z();
                                    }
                                    return obj2;
                                }
                            }
                        }
                    }
                    return coroutine_suspended;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0167a(f0 f0Var, boolean z, boolean z2, Function1<? super j9.b, ? extends R> function1, Continuation<? super C0167a> continuation) {
                super(2, continuation);
                this.k = f0Var;
                this.l = z;
                this.m = z2;
                this.n = function1;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0167a(this.k, this.l, this.m, this.n, continuation);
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
                boolean z = !(this.k.inCompatibilityMode() && this.k.inTransaction()) && this.l;
                f0 f0Var = this.k;
                boolean z2 = this.m;
                C0168a c0168a = new C0168a(z, z2, f0Var, null, this.n);
                this.j = 1;
                Object objUseConnection = f0Var.useConnection(z2, c0168a, this);
                return objUseConnection == coroutine_suspended ? coroutine_suspended : objUseConnection;
            }

            public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(CoroutineContext coroutineContext, f0 f0Var, boolean z, boolean z2, Function1<? super j9.b, ? extends R> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.k = coroutineContext;
            this.l = f0Var;
            this.m = z;
            this.n = z2;
            this.o = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.k, this.l, this.m, this.n, this.o, continuation);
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
            CoroutineContext coroutineContext = this.k;
            C0167a c0167a = new C0167a(this.l, this.m, this.n, this.o, null);
            this.j = 1;
            Object objG = kotlinx.coroutines.i.g(coroutineContext, c0167a, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$compatCoroutineExecute$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 3 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n54#2:260\n57#2:263\n48#3:261\n67#3:262\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n54#1:261\n54#1:262\n*E\n"})
    public static final class b<R> extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
        int j;
        final /* synthetic */ f0 k;
        final /* synthetic */ boolean l;
        final /* synthetic */ boolean m;
        final /* synthetic */ Function1 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, f0 f0Var, boolean z, boolean z2, Function1 function1) {
            super(2, continuation);
            this.k = f0Var;
            this.l = z;
            this.m = z2;
            this.n = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(continuation, this.k, this.l, this.m, this.n);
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
            f0 f0Var = this.k;
            boolean z = this.l;
            d dVar = new d(this.m, z, f0Var, null, this.n);
            this.j = 1;
            Object objUseConnection = f0Var.useConnection(z, dVar, this);
            return objUseConnection == coroutine_suspended ? coroutine_suspended : objUseConnection;
        }

        public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", i = {1, 1, 1, 1}, l = {262, 264, 264}, m = "performSuspending", n = {"db", "block", "isReadOnly", "inTransaction"}, s = {"L$0", "L$1", "Z$0", "Z$1"})
    static final class c<R> extends ContinuationImpl {
        Object j;
        Object k;
        boolean l;
        boolean m;
        /* synthetic */ Object n;
        int o;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.n = obj;
            this.o |= LinearLayoutManager.INVALID_OFFSET;
            return f9.c.f(null, false, false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Landroidx/room/a1;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, 59, 60}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,171:1\n55#2,2:172\n*E\n"})
    public static final class d<R> extends SuspendLambda implements Function2<a1, Continuation<? super R>, Object> {
        Object j;
        int k;
        /* synthetic */ Object l;
        final /* synthetic */ boolean m;
        final /* synthetic */ boolean n;
        final /* synthetic */ f0 o;
        final /* synthetic */ Function1 p;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Landroidx/room/z0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,59:1\n55#2,2:60\n*E\n"})
        public static final class a extends SuspendLambda implements Function2<z0<R>, Continuation<? super R>, Object> {
            int j;
            private /* synthetic */ Object k;
            final /* synthetic */ Function1 l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.l = function1;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(z0<R> z0Var, Continuation<? super R> continuation) {
                return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation, this.l);
                aVar.k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                z0 z0Var = (z0) this.k;
                Intrinsics.checkNotNull(z0Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.l.invoke(((a9.q) z0Var).getDelegate());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z, boolean z2, f0 f0Var, Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.m = z;
            this.n = z2;
            this.o = f0Var;
            this.p = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(a1 a1Var, Continuation<? super R> continuation) {
            return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.m, this.n, this.o, continuation, this.p);
            dVar.l = obj;
            return dVar;
        }

        /* JADX WARN: Code duplicated, block: B:37:0x00a2 A[PHI: r1 r8
  0x00a2: PHI (r1v11 androidx.room.a1) = (r1v8 androidx.room.a1), (r1v18 androidx.room.a1) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x00a2: PHI (r8v14 java.lang.Object) = (r8v13 java.lang.Object), (r8v0 java.lang.Object) binds: [B:35:0x009f, B:11:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:42:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:47:0x00c5 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            a1.a aVar;
            a1 a1Var;
            a1 a1Var2;
            a1.a aVar2;
            a1 a1Var3;
            Object objD;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a1 a1Var4 = (a1) this.l;
                if (!this.m) {
                    Intrinsics.checkNotNull(a1Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.p.invoke(((a9.q) a1Var4).getDelegate());
                }
                boolean z = this.n;
                aVar = z ? a1.a.DEFERRED : a1.a.IMMEDIATE;
                if (z) {
                    a1Var = a1Var4;
                    a aVar3 = new a(null, this.p);
                    this.l = a1Var;
                    this.j = null;
                    this.k = 3;
                    obj = a1Var.c(aVar, aVar3, this);
                    if (obj != coroutine_suspended) {
                        if (this.n) {
                            return obj;
                        }
                        this.l = obj;
                        this.k = 4;
                        objD = a1Var.d(this);
                        if (objD != coroutine_suspended) {
                            obj2 = obj;
                            obj = objD;
                            if (!((Boolean) obj).booleanValue()) {
                                this.o.getInvalidationTracker().z();
                            }
                            return obj2;
                        }
                    }
                } else {
                    this.l = a1Var4;
                    this.j = aVar;
                    this.k = 1;
                    Object objD2 = a1Var4.d(this);
                    if (objD2 != coroutine_suspended) {
                        a1Var2 = a1Var4;
                        obj = objD2;
                        aVar2 = aVar;
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                aVar2 = (a1.a) this.j;
                a1Var2 = (a1) this.l;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    aVar2 = (a1.a) this.j;
                    a1Var3 = (a1) this.l;
                    ResultKt.throwOnFailure(obj);
                    aVar = aVar2;
                    a1Var = a1Var3;
                    a aVar4 = new a(null, this.p);
                    this.l = a1Var;
                    this.j = null;
                    this.k = 3;
                    obj = a1Var.c(aVar, aVar4, this);
                    if (obj != coroutine_suspended) {
                        if (this.n) {
                            return obj;
                        }
                        this.l = obj;
                        this.k = 4;
                        objD = a1Var.d(this);
                        if (objD != coroutine_suspended) {
                            obj2 = obj;
                            obj = objD;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    a1Var = (a1) this.l;
                    ResultKt.throwOnFailure(obj);
                    if (this.n) {
                        return obj;
                    }
                    this.l = obj;
                    this.k = 4;
                    objD = a1Var.d(this);
                    if (objD != coroutine_suspended) {
                        obj2 = obj;
                        obj = objD;
                    }
                    return coroutine_suspended;
                }
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.l;
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.o.getInvalidationTracker().z();
            }
            return obj2;
            if (((Boolean) obj).booleanValue()) {
                aVar = aVar2;
                a1Var = a1Var2;
                a aVar5 = new a(null, this.p);
                this.l = a1Var;
                this.j = null;
                this.k = 3;
                obj = a1Var.c(aVar, aVar5, this);
                if (obj != coroutine_suspended) {
                    if (this.n) {
                        return obj;
                    }
                    this.l = obj;
                    this.k = 4;
                    objD = a1Var.d(this);
                    if (objD != coroutine_suspended) {
                        obj2 = obj;
                        obj = objD;
                        if (!((Boolean) obj).booleanValue()) {
                            this.o.getInvalidationTracker().z();
                        }
                        return obj2;
                    }
                }
            } else {
                androidx.coroutines.r invalidationTracker = this.o.getInvalidationTracker();
                this.l = a1Var2;
                this.j = aVar2;
                this.k = 2;
                if (invalidationTracker.F(this) != coroutine_suspended) {
                    a1Var3 = a1Var2;
                    aVar = aVar2;
                    a1Var = a1Var3;
                    a aVar6 = new a(null, this.p);
                    this.l = a1Var;
                    this.j = null;
                    this.k = 3;
                    obj = a1Var.c(aVar, aVar6, this);
                    if (obj != coroutine_suspended) {
                        if (this.n) {
                            return obj;
                        }
                        this.l = obj;
                        this.k = 4;
                        objD = a1Var.d(this);
                        if (objD != coroutine_suspended) {
                            obj2 = obj;
                            obj = objD;
                            if (!((Boolean) obj).booleanValue()) {
                                this.o.getInvalidationTracker().z();
                            }
                            return obj2;
                        }
                    }
                }
            }
            return coroutine_suspended;
        }
    }

    @Deprecated(message = "Replaced by dropFtsSyncTriggers(connection: SQLiteConnection)")
    public static final void a(k9.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "db");
        f9.c.a(new m9.a(cVar));
    }

    public static final Object b(f0 f0Var, boolean z, Continuation<? super CoroutineContext> continuation) {
        w0 w0Var = (w0) continuation.getContext().get(w0.INSTANCE);
        ContinuationInterceptor transactionDispatcher = w0Var != null ? w0Var.getTransactionDispatcher() : null;
        if (f0Var.inCompatibilityMode()) {
            if (transactionDispatcher != null) {
                return f0Var.getQueryContext().plus(transactionDispatcher);
            }
            return z ? f0Var.getTransactionContext$room_runtime() : f0Var.getQueryContext();
        }
        CoroutineContext queryContext = f0Var.getQueryContext();
        if (transactionDispatcher == null) {
            transactionDispatcher = EmptyCoroutineContext.INSTANCE;
        }
        return queryContext.plus(transactionDispatcher);
    }

    public static final <R> R c(f0 f0Var, boolean z, boolean z2, Function1<? super j9.b, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(f0Var, "db");
        Intrinsics.checkNotNullParameter(function1, "block");
        f0Var.assertNotMainThread();
        f0Var.assertNotSuspendingTransaction();
        EmptyCoroutineContext emptyCoroutineContext = (CoroutineContext) f0Var.getSuspendingTransactionContext().get();
        if (emptyCoroutineContext == null) {
            emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return (R) a9.r.a(new a(emptyCoroutineContext, f0Var, z2, z, function1, null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final <R> Object d(f0 f0Var, boolean z, boolean z2, Function1<? super j9.b, ? extends R> function1, Continuation<? super R> continuation) {
        c cVar;
        f0 f0Var2;
        boolean z3;
        Function1<? super j9.b, ? extends R> function2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.o;
            if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                cVar.o = i - LinearLayoutManager.INVALID_OFFSET;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object obj = cVar2.n;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar2.o;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (f0Var.inCompatibilityMode() && f0Var.isOpenInternal$room_runtime() && f0Var.inTransaction()) {
                d dVar = new d(z2, z, f0Var, null, function1);
                cVar2.o = 1;
                Object objUseConnection = f0Var.useConnection(z, dVar, cVar2);
                if (objUseConnection != coroutine_suspended) {
                    return objUseConnection;
                }
            } else {
                cVar2.j = f0Var;
                cVar2.k = function1;
                cVar2.l = z;
                cVar2.m = z2;
                cVar2.o = 2;
                Object objD = f9.c.d(f0Var, z2, cVar2);
                if (objD != coroutine_suspended) {
                    f0Var2 = f0Var;
                    obj = objD;
                    z3 = z2;
                    function2 = function1;
                }
            }
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        boolean z4 = cVar2.m;
        z = cVar2.l;
        Function1<? super j9.b, ? extends R> function3 = (Function1) cVar2.k;
        f0 f0Var3 = (f0) cVar2.j;
        ResultKt.throwOnFailure(obj);
        z3 = z4;
        function2 = function3;
        f0Var2 = f0Var3;
        b bVar = new b(null, f0Var2, z, z3, function2);
        cVar2.j = null;
        cVar2.k = null;
        cVar2.o = 3;
        Object objG = kotlinx.coroutines.i.g((CoroutineContext) obj, bVar, cVar2);
        return objG == coroutine_suspended ? coroutine_suspended : objG;
    }

    public static final Cursor e(f0 f0Var, k9.f fVar, boolean z, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(f0Var, "db");
        Intrinsics.checkNotNullParameter(fVar, "sqLiteQuery");
        Cursor cursorQuery = f0Var.query(fVar, cancellationSignal);
        if (!z || !(cursorQuery instanceof AbstractWindowedCursor)) {
            return cursorQuery;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? f9.b.a(cursorQuery) : cursorQuery;
    }

    public static final int f(File file) throws IOException {
        Intrinsics.checkNotNullParameter(file, "databaseFile");
        FileChannel channel = new FileInputStream(file).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i = byteBufferAllocate.getInt();
            CloseableKt.closeFinally(channel, (Throwable) null);
            return i;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(channel, th2);
                throw th3;
            }
        }
    }
}
