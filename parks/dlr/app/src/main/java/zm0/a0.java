package zm0;

import com.disney.wdpro.commercecheckout.util.RecyclerViewConstants;
import com.disney.wdpro.dine.mvvm.common.adapter.DineAdapterConstants;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a)\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a)\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0006\u0010\u0004\u001aG\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\"\u0010\n\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a{\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000e\u001a\u00028\u00012H\b\u0001\u0010\u0014\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000f¢\u0006\u0004\b\u0015\u0010\u0016\u001a{\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000e\u001a\u00028\u00012H\b\u0001\u0010\u0014\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u000f¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"", "T", "Lzm0/i;", "a", "(Lzm0/i;)Lzm0/i;", "Lkotlin/collections/IndexedValue;", "e", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "action", "b", "(Lzm0/i;Lkotlin/jvm/functions/Function2;)Lzm0/i;", "R", "initial", "Lkotlin/Function3;", "Lkotlin/ParameterName;", com.disney.wdpro.dash.dao.f0.NAME_PROPERTY, "accumulator", "value", "operation", "d", "(Lzm0/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lzm0/i;", "c", "kotlinx-coroutines-core"}, k = RecyclerViewConstants.SELECTED_TICKET_PRICE_PER_COUNT, mv = {2, 1, 0}, xi = 48, xs = "kotlinx/coroutines/flow/FlowKt")
@SourceDebugExtension({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 3 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,167:1\n17#1:174\n19#1:178\n17#1:179\n19#1:183\n46#2:168\n51#2:170\n46#2:171\n51#2:173\n46#2:175\n51#2:177\n46#2:180\n51#2:182\n46#2:184\n51#2:186\n46#2:187\n51#2:189\n46#2:190\n51#2:192\n46#2:194\n51#2:196\n105#3:169\n105#3:172\n105#3:176\n105#3:181\n105#3:185\n105#3:188\n105#3:191\n105#3:193\n105#3:195\n105#3:197\n105#3:198\n105#3:200\n1#4:199\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n32#1:174\n32#1:178\n37#1:179\n37#1:183\n17#1:168\n17#1:170\n24#1:171\n24#1:173\n32#1:175\n32#1:177\n37#1:180\n37#1:182\n42#1:184\n42#1:186\n49#1:187\n49#1:189\n56#1:190\n56#1:192\n74#1:194\n74#1:196\n17#1:169\n24#1:172\n32#1:176\n37#1:181\n42#1:185\n49#1:188\n56#1:191\n64#1:193\n74#1:195\n101#1:197\n121#1:198\n152#1:200\n*E\n"})
final /* synthetic */ class a0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a<T> implements i<T> {
        final /* synthetic */ i a;

        /* JADX INFO: renamed from: zm0.a0$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n43#2,2:50\n*E\n"})
        public static final class C0163a<T> implements j {
            final /* synthetic */ j a;

            /* JADX INFO: renamed from: zm0.a0$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$filterNotNull$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {}, l = {50}, m = "emit", n = {}, s = {})
            public static final class C0164a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;

                public C0164a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return C0163a.this.emit(null, this);
                }
            }

            public C0163a(j jVar) {
                this.a = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // zm0.j
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                C0164a c0164a;
                if (continuation instanceof C0164a) {
                    c0164a = (C0164a) continuation;
                    int i = c0164a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0164a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0164a = new C0164a(continuation);
                    }
                } else {
                    c0164a = new C0164a(continuation);
                }
                Object obj = c0164a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0164a.p;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    j jVar = this.a;
                    if (t != null) {
                        c0164a.p = 1;
                        if (jVar.emit(t, c0164a) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public a(i iVar) {
            this.a = iVar;
        }

        @Override // zm0.i
        public Object collect(j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new C0163a(jVar), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class b<T> implements i<T> {
        final /* synthetic */ i a;
        final /* synthetic */ Function2 b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,49:1\n75#2,2:50\n*E\n"})
        public static final class a<T> implements j {
            final /* synthetic */ j a;
            final /* synthetic */ Function2 b;

            /* JADX INFO: renamed from: zm0.a0$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", i = {0, 0}, l = {50, 51}, m = "emit", n = {"value", "$this$onEach_u24lambda_u248"}, s = {"L$0", "L$1"})
            public static final class C0165a extends ContinuationImpl {
                /* synthetic */ Object o;
                int p;
                Object r;
                Object s;

                public C0165a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.o = obj;
                    this.p |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(j jVar, Function2 function2) {
                this.a = jVar;
                this.b = function2;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0066, code lost:
            
                if (r5.emit(r6, r0) == r1) goto L22;
             */
            @Override // zm0.j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                C0165a c0165a;
                j jVar;
                if (continuation instanceof C0165a) {
                    c0165a = (C0165a) continuation;
                    int i = c0165a.p;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0165a.p = i - Integer.MIN_VALUE;
                    } else {
                        c0165a = new C0165a(continuation);
                    }
                } else {
                    c0165a = new C0165a(continuation);
                }
                Object obj = c0165a.o;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0165a.p;
                if (i2 != 0) {
                    if (i2 == 1) {
                        jVar = (j) c0165a.s;
                        t = (T) c0165a.r;
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                j jVar2 = this.a;
                Function2 function2 = this.b;
                c0165a.r = t;
                c0165a.s = jVar2;
                c0165a.p = 1;
                InlineMarker.mark(6);
                Object objInvoke = function2.invoke(t, c0165a);
                InlineMarker.mark(7);
                if (objInvoke != coroutine_suspended) {
                    jVar = jVar2;
                }
                return coroutine_suspended;
                c0165a.r = null;
                c0165a.s = null;
                c0165a.p = 2;
            }
        }

        public b(i iVar, Function2 function2) {
            this.a = iVar;
            this.b = function2;
        }

        @Override // zm0.i
        public Object collect(j jVar, Continuation continuation) {
            Object objCollect = this.a.collect(new a(jVar, this.b), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"zm0/a0$c", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,108:1\n102#2,7:109\n*E\n"})
    public static final class c<R> implements i<R> {
        final /* synthetic */ Object a;
        final /* synthetic */ i b;
        final /* synthetic */ Function3 c;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", f = "Transform.kt", i = {0, 0, 0}, l = {110, DineAdapterConstants.DINE_LOCATION_SERVICES_VIEW_TYPE}, m = "collect", n = {"this", "$this$runningFold_u24lambda_u249", "accumulator"}, s = {"L$0", "L$1", "L$2"})
        public static final class a extends ContinuationImpl {
            /* synthetic */ Object o;
            int p;
            Object r;
            Object s;
            Object t;

            public a(Continuation continuation) {
                super(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.p |= Integer.MIN_VALUE;
                return c.this.collect(null, this);
            }
        }

        public c(Object obj, i iVar, Function3 function3) {
            this.a = obj;
            this.b = iVar;
            this.c = function3;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x0077, code lost:
        
            if (r2.collect(r4, r0) == r1) goto L21;
         */
        @Override // zm0.i
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object collect(j<? super R> jVar, Continuation<? super Unit> continuation) {
            a aVar;
            Ref.ObjectRef objectRef;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.p;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.p = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(continuation);
                }
            } else {
                aVar = new a(continuation);
            }
            Object obj = aVar.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.p;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                objectRef = new Ref.ObjectRef();
                kotlin.b bVar = (Object) this.a;
                objectRef.element = bVar;
                aVar.r = this;
                aVar.s = jVar;
                aVar.t = objectRef;
                aVar.p = 1;
                if (jVar.emit(bVar, aVar) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aVar.t;
                jVar = (j) aVar.s;
                c<R> cVar = (c) aVar.r;
                ResultKt.throwOnFailure(obj);
                objectRef = objectRef2;
                this = cVar;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            i iVar = this.b;
            d dVar = new d(objectRef, this.c, jVar);
            aVar.r = null;
            aVar.s = null;
            aVar.t = null;
            aVar.p = 2;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final class d<T> implements j {
        final /* synthetic */ Ref.ObjectRef<R> a;
        final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> b;
        final /* synthetic */ j<R> c;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", f = "Transform.kt", i = {0}, l = {105, 106}, m = "emit", n = {"this"}, s = {"L$0"})
        static final class a extends ContinuationImpl {
            Object o;
            Object p;
            /* synthetic */ Object q;
            final /* synthetic */ d<T> r;
            int s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(d<? super T> dVar, Continuation<? super a> continuation) {
                super(continuation);
                this.r = dVar;
            }

            public final Object invokeSuspend(Object obj) {
                this.q = obj;
                this.s |= Integer.MIN_VALUE;
                return this.r.emit(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        d(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, j<? super R> jVar) {
            this.a = objectRef;
            this.b = function3;
            this.c = jVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
        
            if (r7.emit((R) r8, (kotlin.coroutines.Continuation<? super kotlin.Unit>) r0) == r1) goto L22;
         */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // zm0.j
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            a aVar;
            d<T> dVar;
            Ref.ObjectRef objectRef;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.s;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.s = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            } else {
                aVar = new a(this, continuation);
            }
            Object obj = aVar.q;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.s;
            if (i2 != 0) {
                if (i2 == 1) {
                    objectRef = (Ref.ObjectRef) aVar.p;
                    dVar = (d) aVar.o;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            Ref.ObjectRef objectRef2 = this.a;
            Function3<R, T, Continuation<? super R>, Object> function3 = this.b;
            Object obj2 = objectRef2.element;
            aVar.o = this;
            aVar.p = objectRef2;
            aVar.s = 1;
            Object objInvoke = function3.invoke(obj2, t, aVar);
            if (objInvoke != coroutine_suspended) {
                dVar = this;
                objectRef = objectRef2;
                obj = objInvoke;
            }
            return coroutine_suspended;
            objectRef.element = obj;
            j<R> jVar = dVar.c;
            Object obj3 = dVar.a.element;
            aVar.o = null;
            aVar.p = null;
            aVar.s = 2;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"zm0/a0$e", "Lzm0/i;", "Lzm0/j;", "collector", "", "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n*L\n1#1,108:1\n65#2,5:109\n*E\n"})
    public static final class e<T> implements i<IndexedValue<? extends T>> {
        final /* synthetic */ i a;

        public e(i iVar) {
            this.a = iVar;
        }

        @Override // zm0.i
        public Object collect(j<? super IndexedValue<? extends T>> jVar, Continuation<? super Unit> continuation) {
            Object objCollect = this.a.collect(new f(jVar, new Ref.IntRef()), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTransform.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n+ 2 FlowExceptions.common.kt\nkotlinx/coroutines/flow/internal/FlowExceptions_commonKt\n*L\n1#1,167:1\n29#2,4:168\n*S KotlinDebug\n*F\n+ 1 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt$withIndex$1$1\n*L\n67#1:168,4\n*E\n"})
    static final class f<T> implements j {
        final /* synthetic */ j<IndexedValue<? extends T>> a;
        final /* synthetic */ Ref.IntRef b;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$1$1", f = "Transform.kt", i = {}, l = {67}, m = "emit", n = {}, s = {})
        static final class a extends ContinuationImpl {
            /* synthetic */ Object o;
            final /* synthetic */ f<T> p;
            int q;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(f<? super T> fVar, Continuation<? super a> continuation) {
                super(continuation);
                this.p = fVar;
            }

            public final Object invokeSuspend(Object obj) {
                this.o = obj;
                this.q |= Integer.MIN_VALUE;
                return this.p.emit(null, this);
            }
        }

        f(j<? super IndexedValue<? extends T>> jVar, Ref.IntRef intRef) {
            this.a = jVar;
            this.b = intRef;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // zm0.j
        public final Object emit(T t, Continuation<? super Unit> continuation) {
            a aVar;
            if (continuation instanceof a) {
                aVar = (a) continuation;
                int i = aVar.q;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.q = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, continuation);
                }
            } else {
                aVar = new a(this, continuation);
            }
            Object obj = aVar.o;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = aVar.q;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                j<IndexedValue<? extends T>> jVar = this.a;
                Ref.IntRef intRef = this.b;
                int i3 = intRef.element;
                intRef.element = i3 + 1;
                if (i3 < 0) {
                    throw new ArithmeticException("Index overflow has happened");
                }
                IndexedValue<? extends T> indexedValue = new IndexedValue<>(i3, t);
                aVar.q = 1;
                if (jVar.emit(indexedValue, aVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public static final <T> i<T> a(@NotNull i<? extends T> iVar) {
        return new a(iVar);
    }

    @NotNull
    public static final <T> i<T> b(@NotNull i<? extends T> iVar, @NotNull Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2) {
        return new b(iVar, function2);
    }

    @NotNull
    public static final <T, R> i<R> c(@NotNull i<? extends T> iVar, R r, @BuilderInference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return new c(r, iVar, function3);
    }

    @NotNull
    public static final <T, R> i<R> d(@NotNull i<? extends T> iVar, R r, @BuilderInference @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        return k.Z(iVar, r, function3);
    }

    @NotNull
    public static final <T> i<IndexedValue<T>> e(@NotNull i<? extends T> iVar) {
        return new e(iVar);
    }
}
