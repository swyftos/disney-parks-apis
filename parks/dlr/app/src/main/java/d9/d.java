package d9;

import androidx.preference.Preference;
import java.util.Iterator;
import java.util.List;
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
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Ld9/d;", "", "T", "Lzm0/i;", "Ld9/a0;", "src", "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lzm0/i;Lkotlinx/coroutines/p0;)V", "", "e", "()V", "Ld9/a0$b;", "f", "()Ld9/a0$b;", "Ld9/l;", "a", "Ld9/l;", "pageController", "Lzm0/c0;", "Lkotlin/collections/IndexedValue;", "b", "Lzm0/c0;", "mutableSharedSrc", "Lzm0/h0;", "c", "Lzm0/h0;", "sharedForDownstream", "Lkotlinx/coroutines/f2;", "d", "Lkotlinx/coroutines/f2;", "job", "Lzm0/i;", "g", "()Lzm0/i;", "downstreamFlow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final l<T> pageController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final zm0.c0<IndexedValue<a0<T>>> mutableSharedSrc;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final zm0.h0<IndexedValue<a0<T>>> sharedForDownstream;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final f2 job;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final zm0.i<a0<T>> downstreamFlow;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lzm0/j;", "Ld9/a0;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", f = "CachedPageEventFlow.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<zm0.j<? super a0<T>>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ d<T> q;

        /* JADX INFO: renamed from: d9.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Ld9/a0;", "it", "", "<anonymous>", "(Lkotlin/collections/IndexedValue;)Z"}, k = 3, mv = {1, 8, 0})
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

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Ld9/a0;", "indexedValue", "", "a", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class b<T> implements zm0.j {
            final /* synthetic */ Ref.IntRef a;
            final /* synthetic */ zm0.j<a0<T>> b;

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
            b(Ref.IntRef intRef, zm0.j<? super a0<T>> jVar) {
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
                        zm0.j<a0<T>> jVar = this.b;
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
                zm0.j jVar = (zm0.j) this.p;
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = Integer.MIN_VALUE;
                zm0.i iVarG0 = zm0.k.g0(((d) this.q).sharedForDownstream, new C0152a(null));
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
        public final Object invoke(@NotNull zm0.j<? super a0<T>> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$job$1", f = "CachedPageEventFlow.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int o;
        final /* synthetic */ zm0.i<a0<T>> p;
        final /* synthetic */ d<T> q;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Ld9/a0;", "it", "", "a", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a<T> implements zm0.j {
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
            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(@NotNull IndexedValue<? extends a0<T>> indexedValue, @NotNull Continuation<? super Unit> continuation) {
                C0154a c0154a;
                if (continuation instanceof C0154a) {
                    c0154a = (C0154a) continuation;
                    int i = c0154a.s;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0154a.s = i - Integer.MIN_VALUE;
                    } else {
                        c0154a = new C0154a(this, continuation);
                    }
                } else {
                    c0154a = new C0154a(this, continuation);
                }
                Object obj = c0154a.q;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0154a.s;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    zm0.c0 c0Var = ((d) this.a).mutableSharedSrc;
                    c0154a.o = this;
                    c0154a.p = indexedValue;
                    c0154a.s = 1;
                    if (c0Var.emit(indexedValue, c0154a) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    indexedValue = (IndexedValue) c0154a.p;
                    this = (a) c0154a.o;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                l lVar = ((d) this.a).pageController;
                c0154a.o = null;
                c0154a.p = null;
                c0154a.s = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(zm0.i<? extends a0<T>> iVar, d<T> dVar, Continuation<? super b> continuation) {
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
                zm0.i iVarI0 = zm0.k.i0(this.p);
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

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "T", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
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
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00030\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lzm0/j;", "Lkotlin/collections/IndexedValue;", "Ld9/a0;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", f = "CachedPageEventFlow.kt", i = {0, 1}, l = {62, 67}, m = "invokeSuspend", n = {"$this$onSubscription", "$this$onSubscription"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nCachedPageEventFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/CachedPageEventFlow$sharedForDownstream$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1855#2,2:282\n*S KotlinDebug\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/CachedPageEventFlow$sharedForDownstream$1\n*L\n66#1:282,2\n*E\n"})
    static final class C0155d extends SuspendLambda implements Function2<zm0.j<? super IndexedValue<? extends a0<T>>>, Continuation<? super Unit>, Object> {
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
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            zm0.j jVar;
            zm0.j jVar2;
            Iterator<T> it;
            IndexedValue indexedValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i != 0) {
                if (i == 1) {
                    jVar = (zm0.j) this.q;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.o;
                    jVar2 = (zm0.j) this.q;
                    ResultKt.throwOnFailure(obj);
                }
                while (it.hasNext()) {
                    indexedValue = (IndexedValue) it.next();
                    this.q = jVar2;
                    this.o = it;
                    this.p = 2;
                    if (jVar2.emit(indexedValue, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            jVar = (zm0.j) this.q;
            l lVar = ((d) this.r).pageController;
            this.q = jVar;
            this.p = 1;
            obj = lVar.b(this);
            ((d) this.r).job.start();
            jVar2 = jVar;
            it = ((List) obj).iterator();
            while (it.hasNext()) {
                indexedValue = (IndexedValue) it.next();
                this.q = jVar2;
                this.o = it;
                this.p = 2;
                if (jVar2.emit(indexedValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull zm0.j<? super IndexedValue<? extends a0<T>>> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public d(@NotNull zm0.i<? extends a0<T>> iVar, @NotNull kotlinx.coroutines.p0 p0Var) {
        Intrinsics.checkNotNullParameter(iVar, "src");
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.pageController = new l<>();
        zm0.c0<IndexedValue<a0<T>>> c0VarA = zm0.j0.a(1, Preference.DEFAULT_ORDER, ym0.a.SUSPEND);
        this.mutableSharedSrc = c0VarA;
        this.sharedForDownstream = zm0.k.W(c0VarA, new C0155d(this, null));
        f2 f2VarD = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.LAZY, new b(iVar, this, null), 1, (Object) null);
        f2VarD.invokeOnCompletion(new c(this));
        this.job = f2VarD;
        this.downstreamFlow = zm0.k.K(new a(this, null));
    }

    public final void e() {
        f2.a.b(this.job, (CancellationException) null, 1, (Object) null);
    }

    @Nullable
    public final a0.b<T> f() {
        return this.pageController.a();
    }

    @NotNull
    public final zm0.i<a0<T>> g() {
        return this.downstreamFlow;
    }
}
