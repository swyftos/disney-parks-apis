package d9;

import androidx.preference.Preference;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.f2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Ld9/d;", ResidentOffersDataFactory.EMPTY_STRING, "T", "Lpo0/i;", "Ld9/a0;", "src", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lpo0/i;Lkotlinx/coroutines/p0;)V", ResidentOffersDataFactory.EMPTY_STRING, "e", "()V", "Ld9/a0$b;", "f", "()Ld9/a0$b;", "Ld9/l;", "a", "Ld9/l;", "pageController", "Lpo0/c0;", "Lkotlin/collections/IndexedValue;", "b", "Lpo0/c0;", "mutableSharedSrc", "Lpo0/h0;", "c", "Lpo0/h0;", "sharedForDownstream", "Lkotlinx/coroutines/f2;", "d", "Lkotlinx/coroutines/f2;", "job", "Lpo0/i;", "g", "()Lpo0/i;", "downstreamFlow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final l<T> pageController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final po0.c0<IndexedValue<a0<T>>> mutableSharedSrc;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final po0.h0<IndexedValue<a0<T>>> sharedForDownstream;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final f2 job;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final po0.i<a0<T>> downstreamFlow;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Lpo0/j;", "Ld9/a0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", f = "CachedPageEventFlow.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<po0.j<? super a0<T>>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ d<T> q;

        /* JADX INFO: renamed from: d9.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Lkotlin/collections/IndexedValue;", "Ld9/a0;", "it", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlin/collections/IndexedValue;)Z"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$1", f = "CachedPageEventFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C0152a extends SuspendLambda implements Function2<IndexedValue<? extends a0<T>>, Continuation<? super Boolean>, Object> {
            int o;
            /* synthetic */ Object p;

            C0152a(Continuation<? super C0152a> continuation) {
                super(2, continuation);
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@Nullable IndexedValue<? extends a0<T>> indexedValue, @Nullable Continuation<? super Boolean> continuation) {
                return create(indexedValue, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                C0152a c0152a = new C0152a(continuation);
                c0152a.p = obj;
                return c0152a;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((IndexedValue) this.p) != null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Lkotlin/collections/IndexedValue;", "Ld9/a0;", "indexedValue", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class b<T> implements po0.j {
            final /* synthetic */ Ref.IntRef a;
            final /* synthetic */ po0.j<a0<T>> b;

            /* JADX INFO: renamed from: d9.d$a$b$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$2", f = "CachedPageEventFlow.kt", i = {0, 0}, l = {105}, m = "emit", n = {"this", "indexedValue"}, s = {"L$0", "L$1"})
            static final class C0153a extends ContinuationImpl {
                Object o;
                Object p;
                /* synthetic */ Object q;
                final /* synthetic */ b<T> r;
                int s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0153a(b<? super T> bVar, Continuation<? super C0153a> continuation) {
                    super(continuation);
                    this.r = bVar;
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.q = obj;
                    this.s |= Integer.MIN_VALUE;
                    return this.r.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            b(Ref.IntRef intRef, po0.j<? super a0<T>> jVar) {
                this.a = intRef;
                this.b = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(@Nullable IndexedValue<? extends a0<T>> indexedValue, @NotNull Continuation<? super Unit> continuation) {
                C0153a c0153a;
                if (continuation instanceof C0153a) {
                    c0153a = (C0153a) continuation;
                    int i = c0153a.s;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0153a.s = i - Integer.MIN_VALUE;
                    } else {
                        c0153a = new C0153a(this, continuation);
                    }
                } else {
                    c0153a = new C0153a(this, continuation);
                }
                Object obj = c0153a.q;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0153a.s;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Intrinsics.checkNotNull(indexedValue);
                    if (indexedValue.getIndex() > this.a.element) {
                        po0.j<a0<T>> jVar = this.b;
                        Object value = indexedValue.getValue();
                        c0153a.o = this;
                        c0153a.p = indexedValue;
                        c0153a.s = 1;
                        if (jVar.emit(value, c0153a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                indexedValue = (IndexedValue) c0153a.p;
                this = (b) c0153a.o;
                ResultKt.throwOnFailure(obj);
                this.a.element = indexedValue.getIndex();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d<T> dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = dVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.q, continuation);
            aVar.p = obj;
            return aVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.j jVar = (po0.j) this.p;
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = Integer.MIN_VALUE;
                po0.i iVarG0 = po0.k.g0(((d) this.q).sharedForDownstream, new C0152a(null));
                b bVar = new b(intRef, jVar);
                this.o = 1;
                if (iVarG0.collect(bVar, this) == coroutine_suspended) {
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

        @Nullable
        public final Object invoke(@NotNull po0.j<? super a0<T>> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Lkotlinx/coroutines/p0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$job$1", f = "CachedPageEventFlow.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ po0.i<a0<T>> p;
        final /* synthetic */ d<T> q;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Lkotlin/collections/IndexedValue;", "Ld9/a0;", "it", ResidentOffersDataFactory.EMPTY_STRING, "a", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a<T> implements po0.j {
            final /* synthetic */ d<T> a;

            /* JADX INFO: renamed from: d9.d$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$job$1$1", f = "CachedPageEventFlow.kt", i = {0, 0}, l = {77, 78}, m = "emit", n = {"this", "it"}, s = {"L$0", "L$1"})
            static final class C0154a extends ContinuationImpl {
                Object o;
                Object p;
                /* synthetic */ Object q;
                final /* synthetic */ a<T> r;
                int s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0154a(a<? super T> aVar, Continuation<? super C0154a> continuation) {
                    super(continuation);
                    this.r = aVar;
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.q = obj;
                    this.s |= Integer.MIN_VALUE;
                    return this.r.emit(null, this);
                }
            }

            a(d<T> dVar) {
                this.a = dVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
            
                if (r5.c(r6, r0) == r1) goto L21;
             */
            @org.jetbrains.annotations.Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(@org.jetbrains.annotations.NotNull kotlin.collections.IndexedValue<? extends d9.a0<T>> r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof d9.d.b.a.C0154a
                    if (r0 == 0) goto L13
                    r0 = r7
                    d9.d$b$a$a r0 = (d9.d.b.a.C0154a) r0
                    int r1 = r0.s
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.s = r1
                    goto L18
                L13:
                    d9.d$b$a$a r0 = new d9.d$b$a$a
                    r0.<init>(r5, r7)
                L18:
                    java.lang.Object r7 = r0.q
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.s
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L41
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L6b
                L2c:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L34:
                    java.lang.Object r5 = r0.p
                    r6 = r5
                    kotlin.collections.IndexedValue r6 = (kotlin.collections.IndexedValue) r6
                    java.lang.Object r5 = r0.o
                    d9.d$b$a r5 = (d9.d.b.a) r5
                    kotlin.ResultKt.throwOnFailure(r7)
                    goto L57
                L41:
                    kotlin.ResultKt.throwOnFailure(r7)
                    d9.d<T> r7 = r5.a
                    po0.c0 r7 = d9.d.b(r7)
                    r0.o = r5
                    r0.p = r6
                    r0.s = r4
                    java.lang.Object r7 = r7.emit(r6, r0)
                    if (r7 != r1) goto L57
                    goto L6a
                L57:
                    d9.d<T> r5 = r5.a
                    d9.l r5 = d9.d.c(r5)
                    r7 = 0
                    r0.o = r7
                    r0.p = r7
                    r0.s = r3
                    java.lang.Object r5 = r5.c(r6, r0)
                    if (r5 != r1) goto L6b
                L6a:
                    return r1
                L6b:
                    kotlin.Unit r5 = kotlin.Unit.INSTANCE
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: d9.d.b.a.emit(kotlin.collections.IndexedValue, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(po0.i<? extends a0<T>> iVar, d<T> dVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.p = iVar;
            this.q = dVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.p, this.q, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                po0.i iVarI0 = po0.k.i0(this.p);
                a aVar = new a(this.q);
                this.o = 1;
                if (iVarI0.collect(aVar, this) == coroutine_suspended) {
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

        @Nullable
        public final Object invoke(@NotNull kotlinx.coroutines.p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "T", ResidentOffersDataFactory.EMPTY_STRING, "it", ResidentOffersDataFactory.EMPTY_STRING, "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class c extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ d<T> l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(d<T> dVar) {
            super(1);
            this.l = dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(@Nullable Throwable th2) {
            ((d) this.l).mutableSharedSrc.h((Object) null);
        }
    }

    /* JADX INFO: renamed from: d9.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00030\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {ResidentOffersDataFactory.EMPTY_STRING, "T", "Lpo0/j;", "Lkotlin/collections/IndexedValue;", "Ld9/a0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", f = "CachedPageEventFlow.kt", i = {0, 1}, l = {62, 67}, m = "invokeSuspend", n = {"$this$onSubscription", "$this$onSubscription"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nCachedPageEventFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/CachedPageEventFlow$sharedForDownstream$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1855#2,2:282\n*S KotlinDebug\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/CachedPageEventFlow$sharedForDownstream$1\n*L\n66#1:282,2\n*E\n"})
    static final class C0155d extends SuspendLambda implements Function2<po0.j<? super IndexedValue<? extends a0<T>>>, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        private /* synthetic */ Object q;
        final /* synthetic */ d<T> r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0155d(d<T> dVar, Continuation<? super C0155d> continuation) {
            super(2, continuation);
            this.r = dVar;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C0155d c0155d = new C0155d(this.r, continuation);
            c0155d.q = obj;
            return c0155d;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005c  */
        /* JADX WARN: Code duplicated, block: B:21:0x006e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x0056->B:24:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
        
            if (r5 == r0) goto L18;
         */
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r4.p
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r1 = r4.o
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r4.q
                po0.j r3 = (po0.j) r3
                kotlin.ResultKt.throwOnFailure(r5)
                goto L56
            L1a:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L22:
                java.lang.Object r1 = r4.q
                po0.j r1 = (po0.j) r1
                kotlin.ResultKt.throwOnFailure(r5)
                goto L43
            L2a:
                kotlin.ResultKt.throwOnFailure(r5)
                java.lang.Object r5 = r4.q
                r1 = r5
                po0.j r1 = (po0.j) r1
                d9.d<T> r5 = r4.r
                d9.l r5 = d9.d.c(r5)
                r4.q = r1
                r4.p = r3
                java.lang.Object r5 = r5.b(r4)
                if (r5 != r0) goto L43
                goto L6e
            L43:
                java.util.List r5 = (java.util.List) r5
                d9.d<T> r3 = r4.r
                kotlinx.coroutines.f2 r3 = d9.d.a(r3)
                r3.start()
                java.lang.Iterable r5 = (java.lang.Iterable) r5
                java.util.Iterator r5 = r5.iterator()
                r3 = r1
                r1 = r5
            L56:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L6f
                java.lang.Object r5 = r1.next()
                kotlin.collections.IndexedValue r5 = (kotlin.collections.IndexedValue) r5
                r4.q = r3
                r4.o = r1
                r4.p = r2
                java.lang.Object r5 = r3.emit(r5, r4)
                if (r5 != r0) goto L56
            L6e:
                return r0
            L6f:
                kotlin.Unit r4 = kotlin.Unit.INSTANCE
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: d9.d.C0155d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull po0.j<? super IndexedValue<? extends a0<T>>> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public d(@NotNull po0.i<? extends a0<T>> iVar, @NotNull kotlinx.coroutines.p0 p0Var) {
        Intrinsics.checkNotNullParameter(iVar, "src");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.pageController = new l<>();
        po0.c0<IndexedValue<a0<T>>> c0VarA = po0.j0.a(1, Preference.DEFAULT_ORDER, oo0.a.SUSPEND);
        this.mutableSharedSrc = c0VarA;
        this.sharedForDownstream = po0.k.W(c0VarA, new C0155d(this, null));
        f2 f2VarD = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.LAZY, new b(iVar, this, null), 1, (Object) null);
        f2VarD.invokeOnCompletion(new c(this));
        this.job = f2VarD;
        this.downstreamFlow = po0.k.K(new a(this, null));
    }

    public final void e() {
        f2.a.b(this.job, (CancellationException) null, 1, (Object) null);
    }

    @Nullable
    public final a0.b<T> f() {
        return this.pageController.a();
    }

    @NotNull
    public final po0.i<a0<T>> g() {
        return this.downstreamFlow;
    }
}
