package j9;

import androidx.coroutines.a1;
import androidx.coroutines.f0;
import androidx.coroutines.q0;
import androidx.coroutines.r;
import androidx.coroutines.z0;
import com.assaabloy.mobilekeys.api.ble.filter.SignalFilter;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import d9.o0;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import po0.j;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 6*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u001bBU\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012.\u0010\r\u001a*\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ*\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J2\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0015\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J*\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00028\u00000\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0086@¢\u0006\u0004\b\u0018\u0010\u0014R\u001c\u0010\u0005\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR<\u0010\r\u001a*\b\u0001\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010,\u001a\u00060&j\u0002`'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0018\u00101\u001a\u00060-j\u0002`.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, d2 = {"Lj9/b;", ResidentOffersDataFactory.EMPTY_STRING, "Value", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tables", "Lj9/d;", "pagingSource", "Lkotlin/Function3;", "Landroidx/room/q0;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "convertRows", "<init>", "([Ljava/lang/String;Lj9/d;Lkotlin/jvm/functions/Function3;)V", "Ld9/o0$a;", "params", "Ld9/o0$b;", "k", "(Ld9/o0$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tempCount", "m", "(Ld9/o0$a;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "a", "[Ljava/lang/String;", "b", "Lj9/d;", "c", "Lkotlin/jvm/functions/Function3;", "Landroidx/room/f0;", "d", "Landroidx/room/f0;", "db", "e", "Landroidx/room/q0;", "sourceQuery", "Ljava/util/concurrent/atomic/AtomicInteger;", "Landroidx/room/concurrent/AtomicInt;", "f", "Ljava/util/concurrent/atomic/AtomicInteger;", "j", "()Ljava/util/concurrent/atomic/AtomicInteger;", "itemCount", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/room/concurrent/AtomicBoolean;", "g", "Ljava/util/concurrent/atomic/AtomicBoolean;", "refreshComplete", "Lkotlinx/coroutines/f2;", "h", "Lkotlinx/coroutines/f2;", "invalidationFlowJob", "i", "room-paging"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLimitOffsetPagingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LimitOffsetPagingSource.kt\nandroidx/room/paging/CommonLimitOffsetImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1#2:176\n*E\n"})
public final class b<Value> {

    @NotNull
    private static final o0.b.C0170b<Object, Object> j = new o0.b.C0170b<>();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final String[] tables;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final j9.d<Value> pagingSource;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Function3<q0, Integer, Continuation<? super List<? extends Value>>, Object> convertRows;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final f0 db;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final q0 sourceQuery;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final AtomicInteger itemCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean refreshComplete;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private f2 invalidationFlowJob;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$1", f = "LimitOffsetPagingSource.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ b<Value> p;

        /* JADX INFO: renamed from: j9.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class C0242a<T> implements j {
            final /* synthetic */ b<Value> a;

            C0242a(b<Value> bVar) {
                this.a = bVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(Set<String> set, Continuation<? super Unit> continuation) {
                if (((b) this.a).pagingSource.a()) {
                    throw new CancellationException("PagingSource is invalid");
                }
                if (((b) this.a).refreshComplete.get()) {
                    ((b) this.a).pagingSource.e();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<Value> bVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.p = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r invalidationTracker = ((b) this.p).db.getInvalidationTracker();
                String[] strArr = ((b) this.p).tables;
                i<Set<String>> iVarL = invalidationTracker.l((String[]) Arrays.copyOf(strArr, strArr.length), false);
                C0242a c0242a = new C0242a(this.p);
                this.o = 1;
                if (iVarL.collect(c0242a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Value", "Lkotlinx/coroutines/p0;", "Ld9/o0$b;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)Ld9/o0$b;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$initialLoad$2", f = "LimitOffsetPagingSource.kt", i = {}, l = {124}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super o0.b<Integer, Value>>, Object> {
        int o;
        final /* synthetic */ b<Value> p;
        final /* synthetic */ o0.a<Integer> q;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Value", "Landroidx/room/a1;", "connection", "Ld9/o0$b;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Landroidx/room/a1;)Ld9/o0$b;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$initialLoad$2$1", f = "LimitOffsetPagingSource.kt", i = {}, l = {126}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<a1, Continuation<? super o0.b<Integer, Value>>, Object> {
            int o;
            /* synthetic */ Object p;
            final /* synthetic */ b<Value> q;
            final /* synthetic */ o0.a<Integer> r;

            /* JADX INFO: renamed from: j9.b$c$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "Value", "Landroidx/room/z0;", "Ld9/o0$b;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Landroidx/room/z0;)Ld9/o0$b;"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$initialLoad$2$1$1", f = "LimitOffsetPagingSource.kt", i = {}, l = {SignalFilter.MAX_RSSI, 129}, m = "invokeSuspend", n = {}, s = {})
            static final class C0244a extends SuspendLambda implements Function2<z0<o0.b<Integer, Value>>, Continuation<? super o0.b<Integer, Value>>, Object> {
                int o;
                final /* synthetic */ b<Value> p;
                final /* synthetic */ o0.a<Integer> q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0244a(b<Value> bVar, o0.a<Integer> aVar, Continuation<? super C0244a> continuation) {
                    super(2, continuation);
                    this.p = bVar;
                    this.q = aVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(z0<o0.b<Integer, Value>> z0Var, Continuation<? super o0.b<Integer, Value>> continuation) {
                    return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0244a(this.p, this.q, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.o;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        q0 q0Var = ((b) this.p).sourceQuery;
                        f0 f0Var = ((b) this.p).db;
                        this.o = 1;
                        obj = k9.a.e(q0Var, f0Var, this);
                        if (obj != coroutine_suspended) {
                        }
                    }
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return obj;
                    }
                    ResultKt.throwOnFailure(obj);
                    int iIntValue = ((Number) obj).intValue();
                    this.p.getItemCount().set(iIntValue);
                    o0.a<Integer> aVar = this.q;
                    q0 q0Var2 = ((b) this.p).sourceQuery;
                    Function3 function3 = ((b) this.p).convertRows;
                    this.o = 2;
                    Object objD = k9.a.d(aVar, q0Var2, iIntValue, function3, this);
                    return objD == coroutine_suspended ? coroutine_suspended : objD;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(b<Value> bVar, o0.a<Integer> aVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = bVar;
                this.r = aVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(a1 a1Var, Continuation<? super o0.b<Integer, Value>> continuation) {
                return create(a1Var, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.q, this.r, continuation);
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
                a1 a1Var = (a1) this.p;
                a1.a aVar = a1.a.DEFERRED;
                C0244a c0244a = new C0244a(this.q, this.r, null);
                this.o = 1;
                Object objC = a1Var.c(aVar, c0244a, this);
                return objC == coroutine_suspended ? coroutine_suspended : objC;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(b<Value> bVar, o0.a<Integer> aVar, Continuation<? super c> continuation) {
            super(2, continuation);
            this.p = bVar;
            this.q = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.p, this.q, continuation);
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
            f0 f0Var = ((b) this.p).db;
            a aVar = new a(this.p, this.q, null);
            this.o = 1;
            Object objUseConnection = f0Var.useConnection(true, aVar, this);
            return objUseConnection == coroutine_suspended ? coroutine_suspended : objUseConnection;
        }

        public final Object invoke(p0 p0Var, Continuation<? super o0.b<Integer, Value>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl", f = "LimitOffsetPagingSource.kt", i = {}, l = {102, 104}, m = "load", n = {}, s = {})
    static final class d extends ContinuationImpl {
        /* synthetic */ Object o;
        final /* synthetic */ b<Value> p;
        int q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(b<Value> bVar, Continuation<? super d> continuation) {
            super(continuation);
            this.p = bVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.o = obj;
            this.q |= Integer.MIN_VALUE;
            return this.p.l(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl", f = "LimitOffsetPagingSource.kt", i = {1}, l = {145, 153}, m = "nonInitialLoad", n = {"loadResult"}, s = {"L$0"})
    static final class e extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        final /* synthetic */ b<Value> q;
        int r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b<Value> bVar, Continuation<? super e> continuation) {
            super(continuation);
            this.q = bVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.r |= Integer.MIN_VALUE;
            return this.q.m(null, 0, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.paging.CommonLimitOffsetImpl$nonInitialLoad$2", f = "LimitOffsetPagingSource.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ b<Value> p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(b<Value> bVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.p = bVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                r invalidationTracker = ((b) this.p).db.getInvalidationTracker();
                String[] strArr = ((b) this.p).tables;
                String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
                this.o = 1;
                obj = invalidationTracker.y(strArr2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                ((b) this.p).pagingSource.e();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull String[] strArr, @NotNull j9.d<Value> dVar, @NotNull Function3<? super q0, ? super Integer, ? super Continuation<? super List<? extends Value>>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(strArr, "tables");
        Intrinsics.checkNotNullParameter(dVar, "pagingSource");
        Intrinsics.checkNotNullParameter(function3, "convertRows");
        this.tables = strArr;
        this.pagingSource = dVar;
        this.convertRows = function3;
        f0 db = dVar.getDb();
        this.db = db;
        this.sourceQuery = dVar.getSourceQuery();
        this.itemCount = new AtomicInteger(-1);
        this.refreshComplete = new AtomicBoolean(false);
        this.invalidationFlowJob = kotlinx.coroutines.i.d(db.getCoroutineScope(), (CoroutineContext) null, (r0) null, new a(this, null), 3, (Object) null);
        dVar.g(new Function0() { // from class: j9.a
            public final Object invoke() {
                return b.b(this.a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b(b bVar) {
        f2 f2Var = bVar.invalidationFlowJob;
        if (f2Var != null) {
            f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
        }
        return Unit.INSTANCE;
    }

    private final Object k(o0.a<Integer> aVar, Continuation<? super o0.b<Integer, Value>> continuation) {
        return kotlinx.coroutines.i.g(this.db.getCoroutineScope().getCoroutineContext(), new c(this, aVar, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0067, code lost:
    
        if (kotlinx.coroutines.i.g(r7, r8, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(d9.o0.a<java.lang.Integer> r6, int r7, kotlin.coroutines.Continuation<? super d9.o0.b<java.lang.Integer, Value>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof j9.b.e
            if (r0 == 0) goto L13
            r0 = r8
            j9.b$e r0 = (j9.b.e) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.r = r1
            goto L18
        L13:
            j9.b$e r0 = new j9.b$e
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.p
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.r
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r6 = r0.o
            d9.o0$b r6 = (d9.o0.b) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L6a
        L30:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4c
        L3c:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.room.q0 r8 = r5.sourceQuery
            kotlin.jvm.functions.Function3<androidx.room.q0, java.lang.Integer, kotlin.coroutines.Continuation<? super java.util.List<? extends Value>>, java.lang.Object> r2 = r5.convertRows
            r0.r = r4
            java.lang.Object r8 = k9.a.d(r6, r8, r7, r2, r0)
            if (r8 != r1) goto L4c
            goto L69
        L4c:
            r6 = r8
            d9.o0$b r6 = (d9.o0.b) r6
            androidx.room.f0 r7 = r5.db
            kotlinx.coroutines.p0 r7 = r7.getCoroutineScope()
            kotlin.coroutines.CoroutineContext r7 = r7.getCoroutineContext()
            j9.b$f r8 = new j9.b$f
            r2 = 0
            r8.<init>(r5, r2)
            r0.o = r6
            r0.r = r3
            java.lang.Object r7 = kotlinx.coroutines.i.g(r7, r8, r0)
            if (r7 != r1) goto L6a
        L69:
            return r1
        L6a:
            j9.d<Value> r5 = r5.pagingSource
            boolean r5 = r5.a()
            if (r5 == 0) goto L7a
            d9.o0$b$b<java.lang.Object, java.lang.Object> r5 = j9.b.j
            java.lang.String r6 = "null cannot be cast to non-null type androidx.paging.PagingSource.LoadResult.Invalid<kotlin.Int, Value of androidx.room.paging.CommonLimitOffsetImpl>"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5, r6)
            return r5
        L7a:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j9.b.m(d9.o0$a, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final AtomicInteger getItemCount() {
        return this.itemCount;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        if (r7 == r1) goto L27;
     */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(@org.jetbrains.annotations.NotNull d9.o0.a<java.lang.Integer> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super d9.o0.b<java.lang.Integer, Value>> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof j9.b.d
            if (r0 == 0) goto L13
            r0 = r7
            j9.b$d r0 = (j9.b.d) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            j9.b$d r0 = new j9.b$d
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.o
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.q
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L65
            goto L62
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L65
            goto L4d
        L38:
            kotlin.ResultKt.throwOnFailure(r7)
            java.util.concurrent.atomic.AtomicInteger r7 = r5.itemCount
            int r7 = r7.get()
            r2 = -1
            if (r7 != r2) goto L59
            r0.q = r4     // Catch: java.lang.Exception -> L65
            java.lang.Object r7 = r5.k(r6, r0)     // Catch: java.lang.Exception -> L65
            if (r7 != r1) goto L4d
            goto L61
        L4d:
            r6 = r7
            d9.o0$b r6 = (d9.o0.b) r6     // Catch: java.lang.Exception -> L65
            java.util.concurrent.atomic.AtomicBoolean r5 = r5.refreshComplete     // Catch: java.lang.Exception -> L65
            r6 = 0
            r5.compareAndSet(r6, r4)     // Catch: java.lang.Exception -> L65
            d9.o0$b r7 = (d9.o0.b) r7     // Catch: java.lang.Exception -> L65
            return r7
        L59:
            r0.q = r3     // Catch: java.lang.Exception -> L65
            java.lang.Object r7 = r5.m(r6, r7, r0)     // Catch: java.lang.Exception -> L65
            if (r7 != r1) goto L62
        L61:
            return r1
        L62:
            d9.o0$b r7 = (d9.o0.b) r7     // Catch: java.lang.Exception -> L65
            return r7
        L65:
            r5 = move-exception
            d9.o0$b$a r6 = new d9.o0$b$a
            r6.<init>(r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j9.b.l(d9.o0$a, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
