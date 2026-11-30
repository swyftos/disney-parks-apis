package d9;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a{\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00012F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001am\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001ao\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022B\u0010\u0013\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0010\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004¢\u0006\u0002\b\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u000f\"\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"T", "R", "Lzm0/i;", "initial", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "accumulator", "value", "Lkotlin/coroutines/Continuation;", "", "operation", "c", "(Lzm0/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lzm0/i;", "b", "(Lzm0/i;Lkotlin/jvm/functions/Function3;)Lzm0/i;", "Lzm0/j;", "", "Lkotlin/ExtensionFunctionType;", "transform", "d", "a", "Ljava/lang/Object;", "NULL", "paging-common_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class n {

    @NotNull
    private static final Object a = new Object();

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lzm0/j;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1", f = "FlowExt.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    static final class a<T> extends SuspendLambda implements Function2<zm0.j<? super T>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ zm0.i<T> q;
        final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> r;

        /* JADX INFO: renamed from: d9.n$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class C0165a<T> implements zm0.j {
            final /* synthetic */ Ref.ObjectRef<Object> a;
            final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> b;
            final /* synthetic */ zm0.j<T> c;

            /* JADX INFO: renamed from: d9.n$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$1", f = "FlowExt.kt", i = {0}, l = {73, 76}, m = "emit", n = {"this"}, s = {"L$0"})
            static final class C0166a extends ContinuationImpl {
                Object o;
                Object p;
                /* synthetic */ Object q;
                final /* synthetic */ C0165a<T> r;
                int s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0166a(C0165a<? super T> c0165a, Continuation<? super C0166a> continuation) {
                    super(continuation);
                    this.r = c0165a;
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.q = obj;
                    this.s |= Integer.MIN_VALUE;
                    return this.r.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0165a(Ref.ObjectRef<Object> objectRef, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, zm0.j<? super T> jVar) {
                this.a = objectRef;
                this.b = function3;
                this.c = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
            
                if (r8.emit(r7, r0) == r1) goto L26;
             */
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t, @NotNull Continuation<? super Unit> continuation) {
                C0166a c0166a;
                Ref.ObjectRef<Object> objectRef;
                C0165a<T> c0165a;
                Ref.ObjectRef<Object> objectRef2;
                if (continuation instanceof C0166a) {
                    c0166a = (C0166a) continuation;
                    int i = c0166a.s;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0166a.s = i - Integer.MIN_VALUE;
                    } else {
                        c0166a = new C0166a(this, continuation);
                    }
                } else {
                    c0166a = new C0166a(this, continuation);
                }
                Object obj = c0166a.q;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0166a.s;
                if (i2 != 0) {
                    if (i2 == 1) {
                        objectRef2 = (Ref.ObjectRef) c0166a.p;
                        c0165a = (C0165a) c0166a.o;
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
                objectRef = this.a;
                if (objectRef.element == n.a) {
                    objectRef.element = t;
                    zm0.j<T> jVar = this.c;
                    Object obj2 = this.a.element;
                    c0166a.o = null;
                    c0166a.p = null;
                    c0166a.s = 2;
                } else {
                    Function3<T, T, Continuation<? super T>, Object> function3 = this.b;
                    Object obj3 = this.a.element;
                    c0166a.o = this;
                    c0166a.p = objectRef;
                    c0166a.s = 1;
                    Object objInvoke = function3.invoke(obj3, t, c0166a);
                    if (objInvoke != coroutine_suspended) {
                        c0165a = this;
                        objectRef2 = objectRef;
                        obj = objInvoke;
                    }
                }
                return coroutine_suspended;
                Object obj4 = obj;
                objectRef = objectRef2;
                this = c0165a;
                t = (T) obj4;
                objectRef.element = t;
                zm0.j<T> jVar2 = this.c;
                Object obj5 = this.a.element;
                c0166a.o = null;
                c0166a.p = null;
                c0166a.s = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(zm0.i<? extends T> iVar, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.q = iVar;
            this.r = function3;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            a aVar = new a(this.q, this.r, continuation);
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
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = n.a;
                zm0.i<T> iVar = this.q;
                C0165a c0165a = new C0165a(objectRef, this.r, jVar);
                this.o = 1;
                if (iVar.collect(c0165a, this) == coroutine_suspended) {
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
        public final Object invoke(@NotNull zm0.j<? super T> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lzm0/j;", "", "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleScan$1", f = "FlowExt.kt", i = {0, 0}, l = {54, 55}, m = "invokeSuspend", n = {"$this$flow", "accumulator"}, s = {"L$0", "L$1"})
    static final class b<R> extends SuspendLambda implements Function2<zm0.j<? super R>, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        private /* synthetic */ Object q;
        final /* synthetic */ R r;
        final /* synthetic */ zm0.i<T> s;
        final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> t;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class a<T> implements zm0.j {
            final /* synthetic */ Ref.ObjectRef<R> a;
            final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> b;
            final /* synthetic */ zm0.j<R> c;

            /* JADX INFO: renamed from: d9.n$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleScan$1$1", f = "FlowExt.kt", i = {0}, l = {56, 57}, m = "emit", n = {"this"}, s = {"L$0"})
            static final class C0167a extends ContinuationImpl {
                Object o;
                Object p;
                /* synthetic */ Object q;
                final /* synthetic */ a<T> r;
                int s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0167a(a<? super T> aVar, Continuation<? super C0167a> continuation) {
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

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, zm0.j<? super R> jVar) {
                this.a = objectRef;
                this.b = function3;
                this.c = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t, @NotNull Continuation<? super Unit> continuation) {
                C0167a c0167a;
                a<T> aVar;
                Ref.ObjectRef<R> objectRef;
                if (continuation instanceof C0167a) {
                    c0167a = (C0167a) continuation;
                    int i = c0167a.s;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0167a.s = i - Integer.MIN_VALUE;
                    } else {
                        c0167a = new C0167a(this, continuation);
                    }
                } else {
                    c0167a = new C0167a(this, continuation);
                }
                Object obj = c0167a.q;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0167a.s;
                if (i2 != 0) {
                    if (i2 == 1) {
                        objectRef = (Ref.ObjectRef) c0167a.p;
                        aVar = (a) c0167a.o;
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
                Ref.ObjectRef<R> objectRef2 = this.a;
                Function3<R, T, Continuation<? super R>, Object> function3 = this.b;
                Object obj2 = objectRef2.element;
                c0167a.o = this;
                c0167a.p = objectRef2;
                c0167a.s = 1;
                Object objInvoke = function3.invoke(obj2, t, c0167a);
                if (objInvoke != coroutine_suspended) {
                    aVar = this;
                    objectRef = objectRef2;
                    obj = objInvoke;
                }
                return coroutine_suspended;
                objectRef.element = obj;
                zm0.j<R> jVar = aVar.c;
                Object obj3 = aVar.a.element;
                c0167a.o = null;
                c0167a.p = null;
                c0167a.s = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(R r, zm0.i<? extends T> iVar, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.r = r;
            this.s = iVar;
            this.t = function3;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.r, this.s, this.t, continuation);
            bVar.q = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
        
            if (r7.collect(r4, r6) == r0) goto L16;
         */
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            Ref.ObjectRef objectRef;
            zm0.j jVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.p;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.o;
                    jVar = (zm0.j) this.q;
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            zm0.j jVar2 = (zm0.j) this.q;
            objectRef = new Ref.ObjectRef();
            R r = this.r;
            objectRef.element = r;
            this.q = jVar2;
            this.o = objectRef;
            this.p = 1;
            if (jVar2.emit(r, this) != coroutine_suspended) {
                jVar = jVar2;
            }
            return coroutine_suspended;
            zm0.i<T> iVar = this.s;
            a aVar = new a(objectRef, this.t, jVar);
            this.q = null;
            this.o = null;
            this.p = 2;
        }

        @Nullable
        public final Object invoke(@NotNull zm0.j<? super R> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Ld9/z0;", "", "<anonymous>", "(Ld9/z0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1", f = "FlowExt.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class c<R> extends SuspendLambda implements Function2<z0<R>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ zm0.i<T> q;
        final /* synthetic */ Function3<zm0.j<? super R>, T, Continuation<? super Unit>, Object> r;

        /* JADX INFO: Add missing generic type declarations: [T] */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "R", "value"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1$1", f = "FlowExt.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
        static final class a<T> extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {
            int o;
            /* synthetic */ Object p;
            final /* synthetic */ Function3<zm0.j<? super R>, T, Continuation<? super Unit>, Object> q;
            final /* synthetic */ g<R> r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function3<? super zm0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, g<R> gVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.q = function3;
                this.r = gVar;
            }

            @Nullable
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t, @Nullable Continuation<? super Unit> continuation) {
                return create(t, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.q, this.r, continuation);
                aVar.p = obj;
                return aVar;
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.o;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = this.p;
                    Function3<zm0.j<? super R>, T, Continuation<? super Unit>, Object> function3 = this.q;
                    g<R> gVar = this.r;
                    this.o = 1;
                    if (function3.invoke(gVar, obj2, this) == coroutine_suspended) {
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
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(zm0.i<? extends T> iVar, Function3<? super zm0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.q = iVar;
            this.r = function3;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull z0<R> z0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            c cVar = new c(this.q, this.r, continuation);
            cVar.p = obj;
            return cVar;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.o;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = (z0) this.p;
                zm0.i<T> iVar = this.q;
                a aVar = new a(this.r, new g(z0Var), null);
                this.o = 1;
                if (zm0.k.l(iVar, aVar, this) == coroutine_suspended) {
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
    }

    @NotNull
    public static final <T> zm0.i<T> b(@NotNull zm0.i<? extends T> iVar, @NotNull Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function3, "operation");
        return zm0.k.K(new a(iVar, function3, null));
    }

    @NotNull
    public static final <T, R> zm0.i<R> c(@NotNull zm0.i<? extends T> iVar, R r, @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function3, "operation");
        return zm0.k.K(new b(r, iVar, function3, null));
    }

    @NotNull
    public static final <T, R> zm0.i<R> d(@NotNull zm0.i<? extends T> iVar, @NotNull Function3<? super zm0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function3, "transform");
        return y0.a(new c(iVar, function3, null));
    }
}
