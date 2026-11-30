package zm0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u001ag\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012B\u0010\f\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0002¢\u0006\u0002\b\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a|\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012W\u0010\u0013\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\b\u0012\u0006\u0012\u0004\u0018\u00010\n0\u000f¢\u0006\u0002\b\u000b¢\u0006\u0004\b\u0014\u0010\u0015\u001a0\u0010\u0017\u001a\u0004\u0018\u00010\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0080@¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001b\u001a\u00020\u0012*\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010\u001e\u001a\u00020\u0012*\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"T", "Lzm0/i;", "Lkotlin/Function3;", "Lzm0/j;", "", "Lkotlin/ParameterName;", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "cause", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "action", "a", "(Lzm0/i;Lkotlin/jvm/functions/Function3;)Lzm0/i;", "Lkotlin/Function4;", "", "attempt", "", "predicate", "e", "(Lzm0/i;Lkotlin/jvm/functions/Function4;)Lzm0/i;", "collector", "b", "(Lzm0/i;Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "c", "(Ljava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)Z", "other", "d", "(Ljava/lang/Throwable;Ljava/lang/Throwable;)Z", "kotlinx-coroutines-core"}, k = RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nErrors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n+ 2 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,220:1\n105#2:221\n105#2:223\n1#3:222\n159#4:224\n*S KotlinDebug\n*F\n+ 1 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n54#1:221\n128#1:223\n217#1:224\n*E\n"})
final /* synthetic */ class v {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"zm0/v$a", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n1#1,108:1\n55#2,3:109\n*E\n"})
    public static final class a<T> implements i<T> {
        final /* synthetic */ i a;
        final /* synthetic */ Function3 b;

        /* JADX INFO: renamed from: zm0.v$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0}, l = {109, 110}, m = "collect", n = {"this", "$this$catch_u24lambda_u240"}, s = {"L$0", "L$1"})
        public static final class C0177a extends ContinuationImpl {
            /* synthetic */ Object o;
            int p;
            Object r;
            Object s;

            public C0177a(Continuation continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.p |= Integer.MIN_VALUE;
                return a.this.collect(null, this);
            }
        }

        public a(i iVar, Function3 function3) {
            this.a = iVar;
            this.b = function3;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x006c, code lost:
        
            if (r5 == r1) goto L23;
         */
        @Override // zm0.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(j<? super T> jVar, Continuation<? super Unit> continuation) {
            C0177a c0177a;
            if (continuation instanceof C0177a) {
                c0177a = (C0177a) continuation;
                int i = c0177a.p;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c0177a.p = i - Integer.MIN_VALUE;
                } else {
                    c0177a = new C0177a(continuation);
                }
            } else {
                c0177a = new C0177a(continuation);
            }
            Object objI = c0177a.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = c0177a.p;
            if (i2 != 0) {
                if (i2 == 1) {
                    jVar = (j) c0177a.s;
                    this = (a) c0177a.r;
                    ResultKt.throwOnFailure(objI);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(objI);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(objI);
            i iVar = this.a;
            c0177a.r = this;
            c0177a.s = jVar;
            c0177a.p = 1;
            objI = k.i(iVar, jVar, c0177a);
            if (objI != coroutine_suspended) {
            }
            return coroutine_suspended;
            Throwable th = (Throwable) objI;
            if (th != null) {
                Function3 function3 = this.b;
                c0177a.r = null;
                c0177a.s = null;
                c0177a.p = 2;
                InlineMarker.mark(6);
                Object objInvoke = function3.invoke(jVar, th, c0177a);
                InlineMarker.mark(7);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", i = {0}, l = {152}, m = "catchImpl", n = {"fromDownstream"}, s = {"L$0"})
    static final class b<T> extends ContinuationImpl {
        Object o;
        /* synthetic */ Object p;
        int q;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.p = obj;
            this.q |= Integer.MIN_VALUE;
            return k.i(null, null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class c<T> implements j {
        final /* synthetic */ j<T> a;
        final /* synthetic */ Ref.ObjectRef<Throwable> b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", i = {0}, l = {154}, m = "emit", n = {"this"}, s = {"L$0"})
        static final class a extends ContinuationImpl {
            Object o;
            /* synthetic */ Object p;
            final /* synthetic */ c<T> q;
            int r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(c<? super T> cVar, Continuation<? super a> continuation) {
                super(continuation);
                this.q = cVar;
            }

            public final Object invokeSuspend(Object obj) {
                this.p = obj;
                this.r |= Integer.MIN_VALUE;
                return this.q.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(j<? super T> jVar, Ref.ObjectRef<Throwable> objectRef) {
            this.a = jVar;
            this.b = objectRef;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // zm0.j
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.r;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.r = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            } else {
                aVar = new a(this, continuation);
            }
            Object obj = aVar.p;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.r;
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    j<T> jVar = this.a;
                    aVar.o = this;
                    aVar.r = 1;
                    if (jVar.emit(t, aVar) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                this = Unit.INSTANCE;
                return this;
            } catch (Throwable th) {
                this.b.element = th;
                throw th;
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"zm0/v$d", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Errors.kt\nkotlinx/coroutines/flow/FlowKt__ErrorsKt\n*L\n1#1,108:1\n129#2,15:109\n*E\n"})
    public static final class d<T> implements i<T> {
        final /* synthetic */ i a;
        final /* synthetic */ Function4 b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$retryWhen$$inlined$unsafeFlow$1", f = "Errors.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {DineAdapterConstants.BOLD_TEXT_VIEW_TYPE, 115}, m = "collect", n = {"this", "$this$retryWhen_u24lambda_u242", "attempt", "shallRetry", "this", "$this$retryWhen_u24lambda_u242", "cause", "attempt"}, s = {"L$0", "L$1", "J$0", "I$0", "L$0", "L$1", "L$2", "J$0"})
        public static final class a extends ContinuationImpl {
            /* synthetic */ Object o;
            int p;
            Object r;
            Object s;
            Object t;
            long u;
            int v;

            public a(Continuation continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.p |= Integer.MIN_VALUE;
                return d.this.collect(null, this);
            }
        }

        public d(i iVar, Function4 function4) {
            this.a = iVar;
            this.b = function4;
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0075  */
        /* JADX WARN: Code duplicated, block: B:23:0x007d  */
        /* JADX WARN: Code duplicated, block: B:26:0x009c  */
        /* JADX WARN: Code duplicated, block: B:30:0x00ab A[PHI: r2 r5 r6 r12
  0x00ab: PHI (r2v7 int) = (r2v1 int), (r2v9 int) binds: [B:22:0x007b, B:29:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r5v4 zm0.j<? super T>) = (r5v1 zm0.j<? super T>), (r5v6 zm0.j<? super T>) binds: [B:22:0x007b, B:29:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r6v2 zm0.v$d<T>) = (r6v0 zm0.v$d<T>), (r6v3 zm0.v$d<T>) binds: [B:22:0x007b, B:29:0x00a7] A[DONT_GENERATE, DONT_INLINE]
  0x00ab: PHI (r12v4 long) = (r12v1 long), (r12v8 long) binds: [B:22:0x007b, B:29:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:33:0x00b3  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x007b -> B:30:0x00ab). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x009c -> B:27:0x009f). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // zm0.i
        public java.lang.Object collect(zm0.j<? super T> r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
            /*
                r12 = this;
                boolean r0 = r14 instanceof zm0.v.d.a
                if (r0 == 0) goto L13
                r0 = r14
                zm0.v$d$a r0 = (zm0.v.d.a) r0
                int r1 = r0.p
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.p = r1
                goto L18
            L13:
                zm0.v$d$a r0 = new zm0.v$d$a
                r0.<init>(r14)
            L18:
                java.lang.Object r14 = r0.o
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r0.p
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L59
                if (r2 == r4) goto L43
                if (r2 != r3) goto L3b
                long r12 = r0.u
                java.lang.Object r2 = r0.t
                java.lang.Throwable r2 = (java.lang.Throwable) r2
                java.lang.Object r5 = r0.s
                zm0.j r5 = (zm0.j) r5
                java.lang.Object r6 = r0.r
                zm0.v$d r6 = (zm0.v.d) r6
                kotlin.ResultKt.throwOnFailure(r14)
                goto L9f
            L3b:
                java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                r12.<init>(r13)
                throw r12
            L43:
                int r12 = r0.v
                long r5 = r0.u
                java.lang.Object r13 = r0.s
                zm0.j r13 = (zm0.j) r13
                java.lang.Object r2 = r0.r
                zm0.v$d r2 = (zm0.v.d) r2
                kotlin.ResultKt.throwOnFailure(r14)
                r9 = r2
                r2 = r12
                r10 = r5
                r5 = r13
                r6 = r9
                r12 = r10
                goto L79
            L59:
                kotlin.ResultKt.throwOnFailure(r14)
                r5 = 0
            L5e:
                zm0.i r14 = r12.a
                r0.r = r12
                r0.s = r13
                r2 = 0
                r0.t = r2
                r0.u = r5
                r2 = 0
                r0.v = r2
                r0.p = r4
                java.lang.Object r14 = zm0.k.i(r14, r13, r0)
                if (r14 != r1) goto L75
                goto L9b
            L75:
                r9 = r5
                r6 = r12
                r5 = r13
                r12 = r9
            L79:
                java.lang.Throwable r14 = (java.lang.Throwable) r14
                if (r14 == 0) goto Lab
                kotlin.jvm.functions.Function4 r2 = r6.b
                java.lang.Long r7 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r12)
                r0.r = r6
                r0.s = r5
                r0.t = r14
                r0.u = r12
                r0.p = r3
                r8 = 6
                kotlin.jvm.internal.InlineMarker.mark(r8)
                java.lang.Object r2 = r2.invoke(r5, r14, r7, r0)
                r7 = 7
                kotlin.jvm.internal.InlineMarker.mark(r7)
                if (r2 != r1) goto L9c
            L9b:
                return r1
            L9c:
                r9 = r2
                r2 = r14
                r14 = r9
            L9f:
                java.lang.Boolean r14 = (java.lang.Boolean) r14
                boolean r14 = r14.booleanValue()
                if (r14 == 0) goto Lb0
                r7 = 1
                long r12 = r12 + r7
                r2 = r4
            Lab:
                r9 = r12
                r13 = r5
                r12 = r6
                r5 = r9
                goto Lb1
            Lb0:
                throw r2
            Lb1:
                if (r2 != 0) goto L5e
                kotlin.Unit r12 = kotlin.Unit.INSTANCE
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: zm0.v.d.collect(zm0.j, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    @NotNull
    public static final <T> i<T> a(@NotNull i<? extends T> iVar, @NotNull Function3<? super j<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new a(iVar, function3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public static final <T> Object b(@NotNull i<? extends T> iVar, @NotNull j<? super T> jVar, @NotNull Continuation<? super Throwable> continuation) throws Throwable {
        b bVar;
        Ref.ObjectRef objectRef;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.q;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.q = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.p;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.q;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                c cVar = new c(jVar, objectRef2);
                bVar.o = objectRef2;
                bVar.q = 1;
                if (iVar.collect(cVar, bVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                objectRef = objectRef2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) bVar.o;
            try {
                ResultKt.throwOnFailure(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) objectRef.element;
        if (d(th, th3) || c(th, bVar.getContext())) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            ExceptionsKt.addSuppressed(th3, th);
            throw th3;
        }
        ExceptionsKt.addSuppressed(th, th3);
        throw th;
    }

    private static final boolean c(Throwable th, CoroutineContext coroutineContext) {
        f2 f2Var = (f2) coroutineContext.get(f2.INSTANCE);
        if (f2Var == null || !f2Var.isCancelled()) {
            return false;
        }
        return d(th, f2Var.getCancellationException());
    }

    private static final boolean d(Throwable th, Throwable th2) {
        return th2 != null && Intrinsics.areEqual(th2, th);
    }

    @NotNull
    public static final <T> i<T> e(@NotNull i<? extends T> iVar, @NotNull Function4<? super j<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function4) {
        return new d(iVar, function4);
    }
}
