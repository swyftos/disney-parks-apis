package w8;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.map.MapBundleKey;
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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B#\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\rH\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R(\u0010\u0018\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R(\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00150\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR#\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lw8/d;", "", "T", "Lln0/i;", "Lw8/a0;", MapBundleKey.MapObjKey.OBJ_SRC, "Lkotlinx/coroutines/p0;", "scope", "<init>", "(Lln0/i;Lkotlinx/coroutines/p0;)V", "", "e", "()V", "Lw8/a0$b;", "f", "()Lw8/a0$b;", "Lw8/l;", "a", "Lw8/l;", "pageController", "Lln0/c0;", "Lkotlin/collections/IndexedValue;", "b", "Lln0/c0;", "mutableSharedSrc", "Lln0/h0;", "c", "Lln0/h0;", "sharedForDownstream", "Lkotlinx/coroutines/f2;", com.baidu.mapsdkplatform.comapi.d.a, "Lkotlinx/coroutines/f2;", "job", "Lln0/i;", "g", "()Lln0/i;", "downstreamFlow", "paging-common_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final l<T> pageController;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ln0.c0<IndexedValue<a0<T>>> mutableSharedSrc;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ln0.h0<IndexedValue<a0<T>>> sharedForDownstream;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final f2 job;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ln0.i<a0<T>> downstreamFlow;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Lln0/j;", "Lw8/a0;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", f = "CachedPageEventFlow.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<ln0.j<? super a0<T>>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ d<T> l;

        /* JADX INFO: renamed from: w8.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Lw8/a0;", "it", "", "<anonymous>", "(Lkotlin/collections/IndexedValue;)Z"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$1", f = "CachedPageEventFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C0269a extends SuspendLambda implements Function2<IndexedValue<? extends a0<T>>, Continuation<? super Boolean>, Object> {
            int j;
            /* synthetic */ Object k;

            C0269a(Continuation<? super C0269a> continuation) {
                super(2, continuation);
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(IndexedValue<? extends a0<T>> indexedValue, Continuation<? super Boolean> continuation) {
                return create(indexedValue, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0269a c0269a = new C0269a(continuation);
                c0269a.k = obj;
                return c0269a;
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.j != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(((IndexedValue) this.k) != null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Lw8/a0;", "indexedValue", "", "a", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class b<T> implements ln0.j {
            final /* synthetic */ Ref.IntRef a;
            final /* synthetic */ ln0.j<a0<T>> b;

            /* JADX INFO: renamed from: w8.d$a$b$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$downstreamFlow$1$2", f = "CachedPageEventFlow.kt", i = {0, 0}, l = {105}, m = "emit", n = {"this", "indexedValue"}, s = {"L$0", "L$1"})
            static final class C0270a extends ContinuationImpl {
                Object j;
                Object k;
                /* synthetic */ Object l;
                final /* synthetic */ b<T> m;
                int n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0270a(b<? super T> bVar, Continuation<? super C0270a> continuation) {
                    super(continuation);
                    this.m = bVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.l = obj;
                    this.n |= LinearLayoutManager.INVALID_OFFSET;
                    return this.m.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            b(Ref.IntRef intRef, ln0.j<? super a0<T>> jVar) {
                this.a = intRef;
                this.b = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(IndexedValue<? extends a0<T>> indexedValue, Continuation<? super Unit> continuation) {
                C0270a c0270a;
                if (continuation instanceof C0270a) {
                    c0270a = (C0270a) continuation;
                    int i = c0270a.n;
                    if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                        c0270a.n = i - LinearLayoutManager.INVALID_OFFSET;
                    } else {
                        c0270a = new C0270a(this, continuation);
                    }
                } else {
                    c0270a = new C0270a(this, continuation);
                }
                Object obj = c0270a.l;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0270a.n;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Intrinsics.checkNotNull(indexedValue);
                    if (indexedValue.getIndex() > this.a.element) {
                        ln0.j<a0<T>> jVar = this.b;
                        Object value = indexedValue.getValue();
                        c0270a.j = this;
                        c0270a.k = indexedValue;
                        c0270a.n = 1;
                        if (jVar.emit(value, c0270a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                indexedValue = (IndexedValue) c0270a.k;
                this = (b) c0270a.j;
                ResultKt.throwOnFailure(obj);
                this.a.element = indexedValue.getIndex();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(d<T> dVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, continuation);
            aVar.k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.j jVar = (ln0.j) this.k;
                Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = LinearLayoutManager.INVALID_OFFSET;
                ln0.i iVarE0 = ln0.k.e0(((d) this.l).sharedForDownstream, new C0269a(null));
                b bVar = new b(intRef, jVar);
                this.j = 1;
                if (iVarE0.collect(bVar, this) == coroutine_suspended) {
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

        public final Object invoke(ln0.j<? super a0<T>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$job$1", f = "CachedPageEventFlow.kt", i = {}, l = {76}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
        int j;
        final /* synthetic */ ln0.i<a0<T>> k;
        final /* synthetic */ d<T> l;

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lkotlin/collections/IndexedValue;", "Lw8/a0;", "it", "", "a", "(Lkotlin/collections/IndexedValue;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0})
        static final class a<T> implements ln0.j {
            final /* synthetic */ d<T> a;

            /* JADX INFO: renamed from: w8.d$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$job$1$1", f = "CachedPageEventFlow.kt", i = {0, 0}, l = {77, 78}, m = "emit", n = {"this", "it"}, s = {"L$0", "L$1"})
            static final class C0271a extends ContinuationImpl {
                Object j;
                Object k;
                /* synthetic */ Object l;
                final /* synthetic */ a<T> m;
                int n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0271a(a<? super T> aVar, Continuation<? super C0271a> continuation) {
                    super(continuation);
                    this.m = aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.l = obj;
                    this.n |= LinearLayoutManager.INVALID_OFFSET;
                    return this.m.emit(null, this);
                }
            }

            a(d<T> dVar) {
                this.a = dVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
            
                if (r5.c(r6, r0) == r1) goto L21;
             */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(IndexedValue<? extends a0<T>> indexedValue, Continuation<? super Unit> continuation) {
                C0271a c0271a;
                if (continuation instanceof C0271a) {
                    c0271a = (C0271a) continuation;
                    int i = c0271a.n;
                    if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                        c0271a.n = i - LinearLayoutManager.INVALID_OFFSET;
                    } else {
                        c0271a = new C0271a(this, continuation);
                    }
                } else {
                    c0271a = new C0271a(this, continuation);
                }
                Object obj = c0271a.l;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0271a.n;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ln0.c0 c0Var = ((d) this.a).mutableSharedSrc;
                    c0271a.j = this;
                    c0271a.k = indexedValue;
                    c0271a.n = 1;
                    if (c0Var.emit(indexedValue, c0271a) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    indexedValue = (IndexedValue) c0271a.k;
                    this = (a) c0271a.j;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
                l lVar = ((d) this.a).pageController;
                c0271a.j = null;
                c0271a.k = null;
                c0271a.n = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(ln0.i<? extends a0<T>> iVar, d<T> dVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.k = iVar;
            this.l = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.k, this.l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVarG0 = ln0.k.g0(this.k);
                a aVar = new a(this.l);
                this.j = 1;
                if (iVarG0.collect(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "T", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class c extends Lambda implements Function1<Throwable, Unit> {
        final /* synthetic */ d<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(d<T> dVar) {
            super(1);
            this.a = dVar;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Throwable) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Throwable th2) {
            ((d) this.a).mutableSharedSrc.h((Object) null);
        }
    }

    /* JADX INFO: renamed from: w8.d$d, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u0016\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0018\u00010\u00030\u0002H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"", "T", "Lln0/j;", "Lkotlin/collections/IndexedValue;", "Lw8/a0;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.CachedPageEventFlow$sharedForDownstream$1", f = "CachedPageEventFlow.kt", i = {0, 1}, l = {62, 67}, m = "invokeSuspend", n = {"$this$onSubscription", "$this$onSubscription"}, s = {"L$0", "L$0"})
    @SourceDebugExtension({"SMAP\nCachedPageEventFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/CachedPageEventFlow$sharedForDownstream$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,281:1\n1855#2,2:282\n*S KotlinDebug\n*F\n+ 1 CachedPageEventFlow.kt\nandroidx/paging/CachedPageEventFlow$sharedForDownstream$1\n*L\n66#1:282,2\n*E\n"})
    static final class C0272d extends SuspendLambda implements Function2<ln0.j<? super IndexedValue<? extends a0<T>>>, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        private /* synthetic */ Object l;
        final /* synthetic */ d<T> m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0272d(d<T> dVar, Continuation<? super C0272d> continuation) {
            super(2, continuation);
            this.m = dVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C0272d c0272d = new C0272d(this.m, continuation);
            c0272d.l = obj;
            return c0272d;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x005c  */
        /* JADX WARN: Code duplicated, block: B:21:0x006e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:24:? A[LOOP:0: B:14:0x0056->B:24:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
        
            if (r5 == r0) goto L18;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ln0.j jVar;
            ln0.j jVar2;
            Iterator<T> it;
            IndexedValue indexedValue;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i != 0) {
                if (i == 1) {
                    jVar = (ln0.j) this.l;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = (Iterator) this.j;
                    jVar2 = (ln0.j) this.l;
                    ResultKt.throwOnFailure(obj);
                }
                while (it.hasNext()) {
                    indexedValue = (IndexedValue) it.next();
                    this.l = jVar2;
                    this.j = it;
                    this.k = 2;
                    if (jVar2.emit(indexedValue, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            jVar = (ln0.j) this.l;
            l lVar = ((d) this.m).pageController;
            this.l = jVar;
            this.k = 1;
            obj = lVar.b(this);
            ((d) this.m).job.start();
            jVar2 = jVar;
            it = ((List) obj).iterator();
            while (it.hasNext()) {
                indexedValue = (IndexedValue) it.next();
                this.l = jVar2;
                this.j = it;
                this.k = 2;
                if (jVar2.emit(indexedValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(ln0.j<? super IndexedValue<? extends a0<T>>> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public d(ln0.i<? extends a0<T>> iVar, kotlinx.coroutines.p0 p0Var) {
        Intrinsics.checkNotNullParameter(iVar, MapBundleKey.MapObjKey.OBJ_SRC);
        Intrinsics.checkNotNullParameter(p0Var, "scope");
        this.pageController = new l<>();
        ln0.c0<IndexedValue<a0<T>>> c0VarA = ln0.j0.a(1, Integer.MAX_VALUE, kn0.a.SUSPEND);
        this.mutableSharedSrc = c0VarA;
        this.sharedForDownstream = ln0.k.V(c0VarA, new C0272d(this, null));
        f2 f2VarD = kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, kotlinx.coroutines.r0.LAZY, new b(iVar, this, null), 1, (Object) null);
        f2VarD.invokeOnCompletion(new c(this));
        this.job = f2VarD;
        this.downstreamFlow = ln0.k.J(new a(this, null));
    }

    public final void e() {
        f2.a.b(this.job, (CancellationException) null, 1, (Object) null);
    }

    public final a0.b<T> f() {
        return this.pageController.a();
    }

    public final ln0.i<a0<T>> g() {
        return this.downstreamFlow;
    }
}
