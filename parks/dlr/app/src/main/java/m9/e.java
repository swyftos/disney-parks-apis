package m9;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.coroutines.a1;
import androidx.coroutines.f0;
import androidx.coroutines.g0;
import androidx.coroutines.w0;
import androidx.coroutines.z0;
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
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Metadata(d1 = {"\u0000`\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001aB\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0087@¢\u0006\u0004\b\t\u0010\n\u001aA\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00028\u00000\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a<\u0010\u000f\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u001c\u0010\b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0006H\u0087@¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0012\u001a\u00020\u0011*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0003H\u0080@¢\u0006\u0004\b\u0012\u0010\u0013\u001a1\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"R", "Landroidx/room/f0;", "db", "", "isReadOnly", "inTransaction", "Lkotlin/Function1;", "Lq9/b;", "block", "e", "(Landroidx/room/f0;ZZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "(Landroidx/room/f0;ZZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Lkotlin/coroutines/Continuation;", "", "d", "(Landroidx/room/f0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "b", "(Landroidx/room/f0;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lr9/f;", "sqLiteQuery", "maybeCopy", "Landroid/os/CancellationSignal;", "signal", "Landroid/database/Cursor;", "f", "(Landroidx/room/f0;Lr9/f;ZLandroid/os/CancellationSignal;)Landroid/database/Cursor;", "Lr9/c;", "", "a", "(Lr9/c;)V", "Ljava/io/File;", "databaseFile", "", "g", "(Ljava/io/File;)I", "room-runtime"}, k = 5, mv = {2, 1, 0}, xi = 48, xs = "androidx/room/util/DBUtil")
@SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n115#1,2:260\n118#1:264\n115#1,2:265\n118#1:269\n48#2:262\n67#2:263\n48#2:267\n67#2:268\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n53#1:260,2\n53#1:264\n101#1:265,2\n101#1:269\n54#1:262\n54#1:263\n102#1:267\n102#1:268\n*E\n"})
final /* synthetic */ class e {

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", f = "DBUtil.android.kt", i = {}, l = {72}, m = "invokeSuspend", n = {}, s = {})
    static final class a<R> extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
        int o;
        final /* synthetic */ CoroutineContext p;
        final /* synthetic */ f0 q;
        final /* synthetic */ boolean r;
        final /* synthetic */ boolean s;
        final /* synthetic */ Function1<q9.b, R> t;

        /* JADX INFO: renamed from: m9.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1", f = "DBUtil.android.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n48#2:260\n67#2:261\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n*L\n77#1:260\n77#1:261\n*E\n"})
        static final class C0257a extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
            int o;
            final /* synthetic */ f0 p;
            final /* synthetic */ boolean q;
            final /* synthetic */ boolean r;
            final /* synthetic */ Function1<q9.b, R> s;

            /* JADX INFO: renamed from: m9.e$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Landroidx/room/a1;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, 59, 60}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
            @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n*L\n1#1,171:1\n78#2,2:172\n*E\n"})
            public static final class C0258a extends SuspendLambda implements Function2<a1, Continuation<? super R>, Object> {
                Object o;
                int p;
                /* synthetic */ Object q;
                final /* synthetic */ boolean r;
                final /* synthetic */ boolean s;
                final /* synthetic */ f0 t;
                final /* synthetic */ Function1 u;

                /* JADX INFO: renamed from: m9.e$a$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Landroidx/room/z0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1$1$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performBlocking$1$1\n*L\n1#1,59:1\n78#2,2:60\n*E\n"})
                public static final class C0259a extends SuspendLambda implements Function2<z0<R>, Continuation<? super R>, Object> {
                    int o;
                    private /* synthetic */ Object p;
                    final /* synthetic */ Function1 q;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0259a(Continuation continuation, Function1 function1) {
                        super(2, continuation);
                        this.q = function1;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(z0<R> z0Var, Continuation<? super R> continuation) {
                        return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0259a c0259a = new C0259a(continuation, this.q);
                        c0259a.p = obj;
                        return c0259a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.o != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        z0 z0Var = (z0) this.p;
                        Intrinsics.checkNotNull(z0Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                        return this.q.invoke(((h9.q) z0Var).getDelegate());
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0258a(boolean z, boolean z2, f0 f0Var, Continuation continuation, Function1 function1) {
                    super(2, continuation);
                    this.r = z;
                    this.s = z2;
                    this.t = f0Var;
                    this.u = function1;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(a1 a1Var, Continuation<? super R> continuation) {
                    return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0258a c0258a = new C0258a(this.r, this.s, this.t, continuation, this.u);
                    c0258a.q = obj;
                    return c0258a;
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
                    int i = this.p;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        a1 a1Var4 = (a1) this.q;
                        if (!this.r) {
                            Intrinsics.checkNotNull(a1Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                            return this.u.invoke(((h9.q) a1Var4).getDelegate());
                        }
                        boolean z = this.s;
                        aVar = z ? a1.a.DEFERRED : a1.a.IMMEDIATE;
                        if (z) {
                            a1Var = a1Var4;
                            C0259a c0259a = new C0259a(null, this.u);
                            this.q = a1Var;
                            this.o = null;
                            this.p = 3;
                            obj = a1Var.c(aVar, c0259a, this);
                            if (obj != coroutine_suspended) {
                                if (this.s) {
                                    return obj;
                                }
                                this.q = obj;
                                this.p = 4;
                                objD = a1Var.d(this);
                                if (objD != coroutine_suspended) {
                                    obj2 = obj;
                                    obj = objD;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.t.getInvalidationTracker().z();
                                    }
                                    return obj2;
                                }
                            }
                        } else {
                            this.q = a1Var4;
                            this.o = aVar;
                            this.p = 1;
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
                        aVar2 = (a1.a) this.o;
                        a1Var2 = (a1) this.q;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i == 2) {
                            aVar2 = (a1.a) this.o;
                            a1Var3 = (a1) this.q;
                            ResultKt.throwOnFailure(obj);
                            aVar = aVar2;
                            a1Var = a1Var3;
                            C0259a c0259a2 = new C0259a(null, this.u);
                            this.q = a1Var;
                            this.o = null;
                            this.p = 3;
                            obj = a1Var.c(aVar, c0259a2, this);
                            if (obj != coroutine_suspended) {
                                if (this.s) {
                                    return obj;
                                }
                                this.q = obj;
                                this.p = 4;
                                objD = a1Var.d(this);
                                if (objD != coroutine_suspended) {
                                    obj2 = obj;
                                    obj = objD;
                                }
                            }
                            return coroutine_suspended;
                        }
                        if (i == 3) {
                            a1Var = (a1) this.q;
                            ResultKt.throwOnFailure(obj);
                            if (this.s) {
                                return obj;
                            }
                            this.q = obj;
                            this.p = 4;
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
                        obj2 = this.q;
                        ResultKt.throwOnFailure(obj);
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        this.t.getInvalidationTracker().z();
                    }
                    return obj2;
                    if (((Boolean) obj).booleanValue()) {
                        aVar = aVar2;
                        a1Var = a1Var2;
                        C0259a c0259a3 = new C0259a(null, this.u);
                        this.q = a1Var;
                        this.o = null;
                        this.p = 3;
                        obj = a1Var.c(aVar, c0259a3, this);
                        if (obj != coroutine_suspended) {
                            if (this.s) {
                                return obj;
                            }
                            this.q = obj;
                            this.p = 4;
                            objD = a1Var.d(this);
                            if (objD != coroutine_suspended) {
                                obj2 = obj;
                                obj = objD;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.t.getInvalidationTracker().z();
                                }
                                return obj2;
                            }
                        }
                    } else {
                        androidx.coroutines.r invalidationTracker = this.t.getInvalidationTracker();
                        this.q = a1Var2;
                        this.o = aVar2;
                        this.p = 2;
                        if (invalidationTracker.F(this) != coroutine_suspended) {
                            a1Var3 = a1Var2;
                            aVar = aVar2;
                            a1Var = a1Var3;
                            C0259a c0259a4 = new C0259a(null, this.u);
                            this.q = a1Var;
                            this.o = null;
                            this.p = 3;
                            obj = a1Var.c(aVar, c0259a4, this);
                            if (obj != coroutine_suspended) {
                                if (this.s) {
                                    return obj;
                                }
                                this.q = obj;
                                this.p = 4;
                                objD = a1Var.d(this);
                                if (objD != coroutine_suspended) {
                                    obj2 = obj;
                                    obj = objD;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.t.getInvalidationTracker().z();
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
            C0257a(f0 f0Var, boolean z, boolean z2, Function1<? super q9.b, ? extends R> function1, Continuation<? super C0257a> continuation) {
                super(2, continuation);
                this.p = f0Var;
                this.q = z;
                this.r = z2;
                this.s = function1;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0257a(this.p, this.q, this.r, this.s, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                boolean z = !(this.p.inCompatibilityMode() && this.p.inTransaction()) && this.q;
                f0 f0Var = this.p;
                boolean z2 = this.r;
                C0258a c0258a = new C0258a(z, z2, f0Var, null, this.s);
                this.o = 1;
                Object objUseConnection = f0Var.useConnection(z2, c0258a, this);
                return objUseConnection == coroutine_suspended ? coroutine_suspended : objUseConnection;
            }

            public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(CoroutineContext coroutineContext, f0 f0Var, boolean z, boolean z2, Function1<? super q9.b, ? extends R> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = coroutineContext;
            this.q = f0Var;
            this.r = z;
            this.s = z2;
            this.t = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, this.q, this.r, this.s, this.t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineContext coroutineContext = this.p;
            C0257a c0257a = new C0257a(this.q, this.r, this.s, this.t, null);
            this.o = 1;
            Object objG = kotlinx.coroutines.i.g(coroutineContext, c0257a, this);
            return objG == coroutine_suspended ? coroutine_suspended : objG;
        }

        public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$compatCoroutineExecute$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 3 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n102#2:260\n48#3:261\n67#3:262\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n102#1:261\n102#1:262\n*E\n"})
    public static final class b<R> extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
        int o;
        final /* synthetic */ f0 p;
        final /* synthetic */ Function1 q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Continuation continuation, f0 f0Var, Function1 function1) {
            super(2, continuation);
            this.p = f0Var;
            this.q = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(continuation, this.p, this.q);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            f0 f0Var = this.p;
            C0261e c0261e = new C0261e(true, false, f0Var, null, this.q);
            this.o = 1;
            Object objUseConnection = f0Var.useConnection(false, c0261e, this);
            return objUseConnection == coroutine_suspended ? coroutine_suspended : objUseConnection;
        }

        public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", i = {2, 2}, l = {97, 262, 264, 264}, m = "performInTransactionSuspending", n = {"db", "block"}, s = {"L$0", "L$1"})
    static final class c<R> extends ContinuationImpl {
        Object o;
        Object p;
        /* synthetic */ Object q;
        int r;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.q = obj;
            this.r |= Integer.MIN_VALUE;
            return m9.c.f(null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n"}, d2 = {"<anonymous>", "R"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2", f = "DBUtil.android.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n+ 2 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n48#2:260\n67#2:261\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n*L\n98#1:260\n98#1:261\n*E\n"})
    static final class d<R> extends SuspendLambda implements Function1<Continuation<? super R>, Object> {
        int o;
        final /* synthetic */ f0 p;
        final /* synthetic */ Function1<Continuation<? super R>, Object> q;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Landroidx/room/a1;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, 59, 60, 172}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
        @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n*L\n1#1,171:1\n98#2:172\n*E\n"})
        public static final class a extends SuspendLambda implements Function2<a1, Continuation<? super R>, Object> {
            Object o;
            int p;
            /* synthetic */ Object q;
            final /* synthetic */ boolean r;
            final /* synthetic */ boolean s;
            final /* synthetic */ f0 t;
            final /* synthetic */ Function1 u;

            /* JADX INFO: renamed from: m9.e$d$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Landroidx/room/z0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$2$invokeSuspend$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$performInTransactionSuspending$2\n*L\n1#1,59:1\n98#2:60\n*E\n"})
            public static final class C0260a extends SuspendLambda implements Function2<z0<R>, Continuation<? super R>, Object> {
                int o;
                private /* synthetic */ Object p;
                final /* synthetic */ Function1 q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0260a(Continuation continuation, Function1 function1) {
                    super(2, continuation);
                    this.q = function1;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(z0<R> z0Var, Continuation<? super R> continuation) {
                    return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0260a c0260a = new C0260a(continuation, this.q);
                    c0260a.p = obj;
                    return c0260a;
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.o;
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    Function1 function1 = this.q;
                    this.o = 1;
                    InlineMarker.mark(6);
                    Object objInvoke = function1.invoke(this);
                    InlineMarker.mark(7);
                    return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, f0 f0Var, Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.r = z;
                this.s = z2;
                this.t = f0Var;
                this.u = function1;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(a1 a1Var, Continuation<? super R> continuation) {
                return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.r, this.s, this.t, continuation, this.u);
                aVar.q = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[PHI: r1 r9
  0x00a8: PHI (r1v11 androidx.room.a1) = (r1v8 androidx.room.a1), (r1v18 androidx.room.a1) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
            /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
            /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
            /* JADX WARN: Code duplicated, block: B:48:0x00cb A[RETURN] */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
            
                if (r9.F(r8) == r0) goto L51;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                a1.a aVar;
                a1 a1Var;
                a1 a1Var2;
                a1.a aVar2;
                Object objD;
                Object obj2;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.p;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    a1 a1Var3 = (a1) this.q;
                    if (this.r) {
                        boolean z = this.s;
                        aVar = z ? a1.a.DEFERRED : a1.a.IMMEDIATE;
                        if (z) {
                            a1Var = a1Var3;
                            C0260a c0260a = new C0260a(null, this.u);
                            this.q = a1Var;
                            this.o = null;
                            this.p = 3;
                            obj = a1Var.c(aVar, c0260a, this);
                            if (obj != coroutine_suspended) {
                                if (!this.s) {
                                    return obj;
                                }
                                this.q = obj;
                                this.p = 4;
                                objD = a1Var.d(this);
                                if (objD != coroutine_suspended) {
                                    obj2 = obj;
                                    obj = objD;
                                    if (!((Boolean) obj).booleanValue()) {
                                        this.t.getInvalidationTracker().z();
                                    }
                                    return obj2;
                                }
                            }
                        } else {
                            this.q = a1Var3;
                            this.o = aVar;
                            this.p = 1;
                            Object objD2 = a1Var3.d(this);
                            if (objD2 != coroutine_suspended) {
                                a1.a aVar3 = aVar;
                                a1Var2 = a1Var3;
                                obj = objD2;
                                aVar2 = aVar3;
                            }
                        }
                    } else {
                        Function1 function1 = this.u;
                        this.p = 5;
                        InlineMarker.mark(6);
                        Object objInvoke = function1.invoke(this);
                        InlineMarker.mark(7);
                        if (objInvoke != coroutine_suspended) {
                            return objInvoke;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    aVar2 = (a1.a) this.o;
                    a1Var2 = (a1) this.q;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i == 2) {
                        aVar2 = (a1.a) this.o;
                        a1Var2 = (a1) this.q;
                        ResultKt.throwOnFailure(obj);
                        a1 a1Var4 = a1Var2;
                        aVar = aVar2;
                        a1Var = a1Var4;
                        C0260a c0260a2 = new C0260a(null, this.u);
                        this.q = a1Var;
                        this.o = null;
                        this.p = 3;
                        obj = a1Var.c(aVar, c0260a2, this);
                        if (obj != coroutine_suspended) {
                            if (!this.s) {
                                return obj;
                            }
                            this.q = obj;
                            this.p = 4;
                            objD = a1Var.d(this);
                            if (objD != coroutine_suspended) {
                                obj2 = obj;
                                obj = objD;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i == 3) {
                        a1Var = (a1) this.q;
                        ResultKt.throwOnFailure(obj);
                        if (!this.s) {
                            return obj;
                        }
                        this.q = obj;
                        this.p = 4;
                        objD = a1Var.d(this);
                        if (objD != coroutine_suspended) {
                            obj2 = obj;
                            obj = objD;
                        }
                        return coroutine_suspended;
                    }
                    if (i != 4) {
                        if (i != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    obj2 = this.q;
                    ResultKt.throwOnFailure(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    this.t.getInvalidationTracker().z();
                }
                return obj2;
                if (!((Boolean) obj).booleanValue()) {
                    androidx.coroutines.r invalidationTracker = this.t.getInvalidationTracker();
                    this.q = a1Var2;
                    this.o = aVar2;
                    this.p = 2;
                }
                a1 a1Var5 = a1Var2;
                aVar = aVar2;
                a1Var = a1Var5;
                C0260a c0260a3 = new C0260a(null, this.u);
                this.q = a1Var;
                this.o = null;
                this.p = 3;
                obj = a1Var.c(aVar, c0260a3, this);
                if (obj != coroutine_suspended) {
                    if (!this.s) {
                        return obj;
                    }
                    this.q = obj;
                    this.p = 4;
                    objD = a1Var.d(this);
                    if (objD != coroutine_suspended) {
                        obj2 = obj;
                        obj = objD;
                        if (!((Boolean) obj).booleanValue()) {
                            this.t.getInvalidationTracker().z();
                        }
                        return obj2;
                    }
                }
                return coroutine_suspended;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(f0 f0Var, Function1<? super Continuation<? super R>, ? extends Object> function1, Continuation<? super d> continuation) {
            super(1, continuation);
            this.p = f0Var;
            this.q = function1;
        }

        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new d(this.p, this.q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            f0 f0Var = this.p;
            a aVar = new a(true, false, f0Var, null, this.q);
            this.o = 1;
            Object objUseConnection = f0Var.useConnection(false, aVar, this);
            return objUseConnection == coroutine_suspended ? coroutine_suspended : objUseConnection;
        }

        public final Object invoke(Continuation<? super R> continuation) {
            return create(continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: m9.e$e, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Landroidx/room/a1;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, 59, 60, 172}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,171:1\n102#2:172\n*E\n"})
    public static final class C0261e<R> extends SuspendLambda implements Function2<a1, Continuation<? super R>, Object> {
        Object o;
        int p;
        /* synthetic */ Object q;
        final /* synthetic */ boolean r;
        final /* synthetic */ boolean s;
        final /* synthetic */ f0 t;
        final /* synthetic */ Function1 u;

        /* JADX INFO: renamed from: m9.e$e$a */
        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Landroidx/room/z0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performInTransactionSuspending$lambda$3$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,59:1\n102#2:60\n*E\n"})
        public static final class a extends SuspendLambda implements Function2<z0<R>, Continuation<? super R>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ Function1 q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.q = function1;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(z0<R> z0Var, Continuation<? super R> continuation) {
                return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation, this.q);
                aVar.p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                Function1 function1 = this.q;
                this.o = 1;
                InlineMarker.mark(6);
                Object objInvoke = function1.invoke(this);
                InlineMarker.mark(7);
                return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0261e(boolean z, boolean z2, f0 f0Var, Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.r = z;
            this.s = z2;
            this.t = f0Var;
            this.u = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(a1 a1Var, Continuation<? super R> continuation) {
            return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0261e c0261e = new C0261e(this.r, this.s, this.t, continuation, this.u);
            c0261e.q = obj;
            return c0261e;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00a8 A[PHI: r1 r9
  0x00a8: PHI (r1v11 androidx.room.a1) = (r1v8 androidx.room.a1), (r1v18 androidx.room.a1) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x00a8: PHI (r9v14 java.lang.Object) = (r9v13 java.lang.Object), (r9v0 java.lang.Object) binds: [B:36:0x00a5, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:40:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:43:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:46:0x00c1  */
        /* JADX WARN: Code duplicated, block: B:48:0x00cb A[RETURN] */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
        
            if (r9.F(r8) == r0) goto L51;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            a1.a aVar;
            a1 a1Var;
            a1 a1Var2;
            a1.a aVar2;
            Object objD;
            Object obj2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a1 a1Var3 = (a1) this.q;
                if (this.r) {
                    boolean z = this.s;
                    aVar = z ? a1.a.DEFERRED : a1.a.IMMEDIATE;
                    if (z) {
                        a1Var = a1Var3;
                        a aVar3 = new a(null, this.u);
                        this.q = a1Var;
                        this.o = null;
                        this.p = 3;
                        obj = a1Var.c(aVar, aVar3, this);
                        if (obj != coroutine_suspended) {
                            if (!this.s) {
                                return obj;
                            }
                            this.q = obj;
                            this.p = 4;
                            objD = a1Var.d(this);
                            if (objD != coroutine_suspended) {
                                obj2 = obj;
                                obj = objD;
                                if (!((Boolean) obj).booleanValue()) {
                                    this.t.getInvalidationTracker().z();
                                }
                                return obj2;
                            }
                        }
                    } else {
                        this.q = a1Var3;
                        this.o = aVar;
                        this.p = 1;
                        Object objD2 = a1Var3.d(this);
                        if (objD2 != coroutine_suspended) {
                            a1.a aVar4 = aVar;
                            a1Var2 = a1Var3;
                            obj = objD2;
                            aVar2 = aVar4;
                        }
                    }
                } else {
                    Function1 function1 = this.u;
                    this.p = 5;
                    InlineMarker.mark(6);
                    Object objInvoke = function1.invoke(this);
                    InlineMarker.mark(7);
                    if (objInvoke != coroutine_suspended) {
                        return objInvoke;
                    }
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                aVar2 = (a1.a) this.o;
                a1Var2 = (a1) this.q;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    aVar2 = (a1.a) this.o;
                    a1Var2 = (a1) this.q;
                    ResultKt.throwOnFailure(obj);
                    a1 a1Var4 = a1Var2;
                    aVar = aVar2;
                    a1Var = a1Var4;
                    a aVar5 = new a(null, this.u);
                    this.q = a1Var;
                    this.o = null;
                    this.p = 3;
                    obj = a1Var.c(aVar, aVar5, this);
                    if (obj != coroutine_suspended) {
                        if (!this.s) {
                            return obj;
                        }
                        this.q = obj;
                        this.p = 4;
                        objD = a1Var.d(this);
                        if (objD != coroutine_suspended) {
                            obj2 = obj;
                            obj = objD;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    a1Var = (a1) this.q;
                    ResultKt.throwOnFailure(obj);
                    if (!this.s) {
                        return obj;
                    }
                    this.q = obj;
                    this.p = 4;
                    objD = a1Var.d(this);
                    if (objD != coroutine_suspended) {
                        obj2 = obj;
                        obj = objD;
                    }
                    return coroutine_suspended;
                }
                if (i != 4) {
                    if (i != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                obj2 = this.q;
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.t.getInvalidationTracker().z();
            }
            return obj2;
            if (!((Boolean) obj).booleanValue()) {
                androidx.coroutines.r invalidationTracker = this.t.getInvalidationTracker();
                this.q = a1Var2;
                this.o = aVar2;
                this.p = 2;
            }
            a1 a1Var5 = a1Var2;
            aVar = aVar2;
            a1Var = a1Var5;
            a aVar6 = new a(null, this.u);
            this.q = a1Var;
            this.o = null;
            this.p = 3;
            obj = a1Var.c(aVar, aVar6, this);
            if (obj != coroutine_suspended) {
                if (!this.s) {
                    return obj;
                }
                this.q = obj;
                this.p = 4;
                objD = a1Var.d(this);
                if (objD != coroutine_suspended) {
                    obj2 = obj;
                    obj = objD;
                    if (!((Boolean) obj).booleanValue()) {
                        this.t.getInvalidationTracker().z();
                    }
                    return obj2;
                }
            }
            return coroutine_suspended;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n"}, d2 = {"R", "Lkotlinx/coroutines/p0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1", f = "DBUtil.android.kt", i = {}, l = {261}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nDBUtil.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt$compatCoroutineExecute$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n+ 3 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt\n*L\n1#1,259:1\n54#2:260\n57#2:263\n48#3:261\n67#3:262\n*S KotlinDebug\n*F\n+ 1 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n54#1:261\n54#1:262\n*E\n"})
    public static final class f<R> extends SuspendLambda implements Function2<p0, Continuation<? super R>, Object> {
        int o;
        final /* synthetic */ f0 p;
        final /* synthetic */ boolean q;
        final /* synthetic */ boolean r;
        final /* synthetic */ Function1 s;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Continuation continuation, f0 f0Var, boolean z, boolean z2, Function1 function1) {
            super(2, continuation);
            this.p = f0Var;
            this.q = z;
            this.r = z2;
            this.s = function1;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(continuation, this.p, this.q, this.r, this.s);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            f0 f0Var = this.p;
            boolean z = this.q;
            h hVar = new h(this.r, z, f0Var, null, this.s);
            this.o = 1;
            Object objUseConnection = f0Var.useConnection(z, hVar, this);
            return objUseConnection == coroutine_suspended ? coroutine_suspended : objUseConnection;
        }

        public final Object invoke(p0 p0Var, Continuation<? super R> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", i = {1, 1, 1, 1}, l = {262, 264, 264}, m = "performSuspending", n = {"db", "block", "isReadOnly", "inTransaction"}, s = {"L$0", "L$1", "Z$0", "Z$1"})
    static final class g<R> extends ContinuationImpl {
        Object o;
        Object p;
        boolean q;
        boolean r;
        /* synthetic */ Object s;
        int t;

        g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.s = obj;
            this.t |= Integer.MIN_VALUE;
            return m9.c.g(null, false, false, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"R", "Landroidx/room/a1;", "transactor", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", f = "DBUtil.android.kt", i = {0, 0, 1, 1, 2, 3}, l = {56, 57, 59, 60}, m = "invokeSuspend", n = {"transactor", "type", "transactor", "type", "transactor", "result"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,171:1\n55#2,2:172\n*E\n"})
    public static final class h<R> extends SuspendLambda implements Function2<a1, Continuation<? super R>, Object> {
        Object o;
        int p;
        /* synthetic */ Object q;
        final /* synthetic */ boolean r;
        final /* synthetic */ boolean s;
        final /* synthetic */ f0 t;
        final /* synthetic */ Function1 u;

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n"}, d2 = {"R", "Landroidx/room/z0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1", f = "DBUtil.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2$result$1\n+ 2 DBUtil.android.kt\nandroidx/room/util/DBUtil__DBUtil_androidKt\n*L\n1#1,59:1\n55#2,2:60\n*E\n"})
        public static final class a extends SuspendLambda implements Function2<z0<R>, Continuation<? super R>, Object> {
            int o;
            private /* synthetic */ Object p;
            final /* synthetic */ Function1 q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Continuation continuation, Function1 function1) {
                super(2, continuation);
                this.q = function1;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(z0<R> z0Var, Continuation<? super R> continuation) {
                return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(continuation, this.q);
                aVar.p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                z0 z0Var = (z0) this.p;
                Intrinsics.checkNotNull(z0Var, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                return this.q.invoke(((h9.q) z0Var).getDelegate());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z, boolean z2, f0 f0Var, Continuation continuation, Function1 function1) {
            super(2, continuation);
            this.r = z;
            this.s = z2;
            this.t = f0Var;
            this.u = function1;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(a1 a1Var, Continuation<? super R> continuation) {
            return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.r, this.s, this.t, continuation, this.u);
            hVar.q = obj;
            return hVar;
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
            int i = this.p;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                a1 a1Var4 = (a1) this.q;
                if (!this.r) {
                    Intrinsics.checkNotNull(a1Var4, "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor");
                    return this.u.invoke(((h9.q) a1Var4).getDelegate());
                }
                boolean z = this.s;
                aVar = z ? a1.a.DEFERRED : a1.a.IMMEDIATE;
                if (z) {
                    a1Var = a1Var4;
                    a aVar3 = new a(null, this.u);
                    this.q = a1Var;
                    this.o = null;
                    this.p = 3;
                    obj = a1Var.c(aVar, aVar3, this);
                    if (obj != coroutine_suspended) {
                        if (this.s) {
                            return obj;
                        }
                        this.q = obj;
                        this.p = 4;
                        objD = a1Var.d(this);
                        if (objD != coroutine_suspended) {
                            obj2 = obj;
                            obj = objD;
                            if (!((Boolean) obj).booleanValue()) {
                                this.t.getInvalidationTracker().z();
                            }
                            return obj2;
                        }
                    }
                } else {
                    this.q = a1Var4;
                    this.o = aVar;
                    this.p = 1;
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
                aVar2 = (a1.a) this.o;
                a1Var2 = (a1) this.q;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i == 2) {
                    aVar2 = (a1.a) this.o;
                    a1Var3 = (a1) this.q;
                    ResultKt.throwOnFailure(obj);
                    aVar = aVar2;
                    a1Var = a1Var3;
                    a aVar4 = new a(null, this.u);
                    this.q = a1Var;
                    this.o = null;
                    this.p = 3;
                    obj = a1Var.c(aVar, aVar4, this);
                    if (obj != coroutine_suspended) {
                        if (this.s) {
                            return obj;
                        }
                        this.q = obj;
                        this.p = 4;
                        objD = a1Var.d(this);
                        if (objD != coroutine_suspended) {
                            obj2 = obj;
                            obj = objD;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i == 3) {
                    a1Var = (a1) this.q;
                    ResultKt.throwOnFailure(obj);
                    if (this.s) {
                        return obj;
                    }
                    this.q = obj;
                    this.p = 4;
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
                obj2 = this.q;
                ResultKt.throwOnFailure(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.t.getInvalidationTracker().z();
            }
            return obj2;
            if (((Boolean) obj).booleanValue()) {
                aVar = aVar2;
                a1Var = a1Var2;
                a aVar5 = new a(null, this.u);
                this.q = a1Var;
                this.o = null;
                this.p = 3;
                obj = a1Var.c(aVar, aVar5, this);
                if (obj != coroutine_suspended) {
                    if (this.s) {
                        return obj;
                    }
                    this.q = obj;
                    this.p = 4;
                    objD = a1Var.d(this);
                    if (objD != coroutine_suspended) {
                        obj2 = obj;
                        obj = objD;
                        if (!((Boolean) obj).booleanValue()) {
                            this.t.getInvalidationTracker().z();
                        }
                        return obj2;
                    }
                }
            } else {
                androidx.coroutines.r invalidationTracker = this.t.getInvalidationTracker();
                this.q = a1Var2;
                this.o = aVar2;
                this.p = 2;
                if (invalidationTracker.F(this) != coroutine_suspended) {
                    a1Var3 = a1Var2;
                    aVar = aVar2;
                    a1Var = a1Var3;
                    a aVar6 = new a(null, this.u);
                    this.q = a1Var;
                    this.o = null;
                    this.p = 3;
                    obj = a1Var.c(aVar, aVar6, this);
                    if (obj != coroutine_suspended) {
                        if (this.s) {
                            return obj;
                        }
                        this.q = obj;
                        this.p = 4;
                        objD = a1Var.d(this);
                        if (objD != coroutine_suspended) {
                            obj2 = obj;
                            obj = objD;
                            if (!((Boolean) obj).booleanValue()) {
                                this.t.getInvalidationTracker().z();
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
    public static final void a(@NotNull r9.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "db");
        m9.c.a(new t9.a(cVar));
    }

    @Nullable
    public static final Object b(@NotNull f0 f0Var, boolean z, @NotNull Continuation<? super CoroutineContext> continuation) {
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

    public static final <R> R c(@NotNull f0 f0Var, boolean z, boolean z2, @NotNull Function1<? super q9.b, ? extends R> function1) {
        Intrinsics.checkNotNullParameter(f0Var, "db");
        Intrinsics.checkNotNullParameter(function1, "block");
        f0Var.assertNotMainThread();
        f0Var.assertNotSuspendingTransaction();
        EmptyCoroutineContext emptyCoroutineContext = (CoroutineContext) f0Var.getSuspendingTransactionContext().get();
        if (emptyCoroutineContext == null) {
            emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return (R) h9.r.a(new a(emptyCoroutineContext, f0Var, z2, z, function1, null));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Nullable
    public static final <R> Object d(@NotNull f0 f0Var, @NotNull Function1<? super Continuation<? super R>, ? extends Object> function1, @NotNull Continuation<? super R> continuation) {
        c cVar;
        f0 f0Var2;
        Function1<? super Continuation<? super R>, ? extends Object> function2;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.r;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.r = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        c cVar2 = cVar;
        Object objD = cVar2.q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = cVar2.r;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            if (f0Var.inCompatibilityMode()) {
                d dVar = new d(f0Var, function1, null);
                cVar2.r = 1;
                Object objF = g0.f(f0Var, dVar, cVar2);
                if (objF != coroutine_suspended) {
                    return objF;
                }
            } else if (f0Var.inCompatibilityMode() && f0Var.isOpenInternal$room_runtime() && f0Var.inTransaction()) {
                C0261e c0261e = new C0261e(true, false, f0Var, null, function1);
                cVar2.r = 2;
                Object objUseConnection = f0Var.useConnection(false, c0261e, cVar2);
                if (objUseConnection != coroutine_suspended) {
                    return objUseConnection;
                }
            } else {
                cVar2.o = f0Var;
                cVar2.p = function1;
                cVar2.r = 3;
                objD = m9.c.d(f0Var, true, cVar2);
                if (objD != coroutine_suspended) {
                    f0Var2 = f0Var;
                    function2 = function1;
                }
            }
        }
        if (i2 == 1) {
            ResultKt.throwOnFailure(objD);
            return objD;
        }
        if (i2 == 2) {
            ResultKt.throwOnFailure(objD);
            return objD;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objD);
            return objD;
        }
        function2 = (Function1) cVar2.p;
        f0Var2 = (f0) cVar2.o;
        ResultKt.throwOnFailure(objD);
        b bVar = new b(null, f0Var2, function2);
        cVar2.o = null;
        cVar2.p = null;
        cVar2.r = 4;
        Object objG = kotlinx.coroutines.i.g((CoroutineContext) objD, bVar, cVar2);
        return objG == coroutine_suspended ? coroutine_suspended : objG;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Nullable
    public static final <R> Object e(@NotNull f0 f0Var, boolean z, boolean z2, @NotNull Function1<? super q9.b, ? extends R> function1, @NotNull Continuation<? super R> continuation) {
        g gVar;
        f0 f0Var2;
        boolean z3;
        Function1<? super q9.b, ? extends R> function2;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i = gVar.t;
            if ((i & Integer.MIN_VALUE) != 0) {
                gVar.t = i - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        g gVar2 = gVar;
        Object obj = gVar2.s;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = gVar2.t;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (f0Var.inCompatibilityMode() && f0Var.isOpenInternal$room_runtime() && f0Var.inTransaction()) {
                h hVar = new h(z2, z, f0Var, null, function1);
                gVar2.t = 1;
                Object objUseConnection = f0Var.useConnection(z, hVar, gVar2);
                if (objUseConnection != coroutine_suspended) {
                    return objUseConnection;
                }
            } else {
                gVar2.o = f0Var;
                gVar2.p = function1;
                gVar2.q = z;
                gVar2.r = z2;
                gVar2.t = 2;
                Object objD = m9.c.d(f0Var, z2, gVar2);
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
        boolean z4 = gVar2.r;
        z = gVar2.q;
        Function1<? super q9.b, ? extends R> function3 = (Function1) gVar2.p;
        f0 f0Var3 = (f0) gVar2.o;
        ResultKt.throwOnFailure(obj);
        z3 = z4;
        function2 = function3;
        f0Var2 = f0Var3;
        f fVar = new f(null, f0Var2, z, z3, function2);
        gVar2.o = null;
        gVar2.p = null;
        gVar2.t = 3;
        Object objG = kotlinx.coroutines.i.g((CoroutineContext) obj, fVar, gVar2);
        return objG == coroutine_suspended ? coroutine_suspended : objG;
    }

    @NotNull
    public static final Cursor f(@NotNull f0 f0Var, @NotNull r9.f fVar, boolean z, @Nullable CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(f0Var, "db");
        Intrinsics.checkNotNullParameter(fVar, "sqLiteQuery");
        Cursor cursorQuery = f0Var.query(fVar, cancellationSignal);
        if (!z || !(cursorQuery instanceof AbstractWindowedCursor)) {
            return cursorQuery;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorQuery;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? m9.b.a(cursorQuery) : cursorQuery;
    }

    public static final int g(@NotNull File file) throws IOException {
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
