package w8;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.baidu.platform.comapi.map.MapBundleKey;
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

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a{\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00012F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001am\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001ao\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022B\u0010\u0013\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0010\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004¢\u0006\u0002\b\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u000f\"\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"T", "R", "Lln0/i;", "initial", "Lkotlin/Function3;", "Lkotlin/ParameterName;", MapBundleKey.OfflineMapKey.OFFLINE_CITYNAME, "accumulator", "value", "Lkotlin/coroutines/Continuation;", "", "operation", "c", "(Lln0/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lln0/i;", "b", "(Lln0/i;Lkotlin/jvm/functions/Function3;)Lln0/i;", "Lln0/j;", "", "Lkotlin/ExtensionFunctionType;", "transform", com.baidu.mapsdkplatform.comapi.d.a, "a", "Ljava/lang/Object;", "NULL", "paging-common_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class n {
    private static final Object a = new Object();

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lln0/j;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1", f = "FlowExt.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    static final class a<T> extends SuspendLambda implements Function2<ln0.j<? super T>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ ln0.i<T> l;
        final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> m;

        /* JADX INFO: renamed from: w8.n$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "T", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class C0282a<T> implements ln0.j {
            final /* synthetic */ Ref.ObjectRef<Object> a;
            final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> b;
            final /* synthetic */ ln0.j<T> c;

            /* JADX INFO: renamed from: w8.n$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1$1", f = "FlowExt.kt", i = {0}, l = {73, 76}, m = "emit", n = {"this"}, s = {"L$0"})
            static final class C0283a extends ContinuationImpl {
                Object j;
                Object k;
                /* synthetic */ Object l;
                final /* synthetic */ C0282a<T> m;
                int n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0283a(C0282a<? super T> c0282a, Continuation<? super C0283a> continuation) {
                    super(continuation);
                    this.m = c0282a;
                }

                public final Object invokeSuspend(Object obj) {
                    this.l = obj;
                    this.n |= LinearLayoutManager.INVALID_OFFSET;
                    return this.m.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0282a(Ref.ObjectRef<Object> objectRef, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, ln0.j<? super T> jVar) {
                this.a = objectRef;
                this.b = function3;
                this.c = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
            
                if (r8.emit(r7, r0) == r1) goto L26;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                C0283a c0283a;
                Ref.ObjectRef<Object> objectRef;
                C0282a<T> c0282a;
                Ref.ObjectRef<Object> objectRef2;
                if (continuation instanceof C0283a) {
                    c0283a = (C0283a) continuation;
                    int i = c0283a.n;
                    if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                        c0283a.n = i - LinearLayoutManager.INVALID_OFFSET;
                    } else {
                        c0283a = new C0283a(this, continuation);
                    }
                } else {
                    c0283a = new C0283a(this, continuation);
                }
                Object obj = c0283a.l;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0283a.n;
                if (i2 != 0) {
                    if (i2 == 1) {
                        objectRef2 = (Ref.ObjectRef) c0283a.k;
                        c0282a = (C0282a) c0283a.j;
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
                    ln0.j<T> jVar = this.c;
                    Object obj2 = this.a.element;
                    c0283a.j = null;
                    c0283a.k = null;
                    c0283a.n = 2;
                } else {
                    Function3<T, T, Continuation<? super T>, Object> function3 = this.b;
                    Object obj3 = this.a.element;
                    c0283a.j = this;
                    c0283a.k = objectRef;
                    c0283a.n = 1;
                    Object objInvoke = function3.invoke(obj3, t, c0283a);
                    if (objInvoke != coroutine_suspended) {
                        c0282a = this;
                        objectRef2 = objectRef;
                        obj = objInvoke;
                    }
                }
                return coroutine_suspended;
                Object obj4 = obj;
                objectRef = objectRef2;
                this = c0282a;
                t = (T) obj4;
                objectRef.element = t;
                ln0.j<T> jVar2 = this.c;
                Object obj5 = this.a.element;
                c0283a.j = null;
                c0283a.k = null;
                c0283a.n = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(ln0.i<? extends T> iVar, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, Continuation<? super a> continuation) {
            super(2, continuation);
            this.l = iVar;
            this.m = function3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.l, this.m, continuation);
            aVar.k = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.j jVar = (ln0.j) this.k;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = n.a;
                ln0.i<T> iVar = this.l;
                C0282a c0282a = new C0282a(objectRef, this.m, jVar);
                this.j = 1;
                if (iVar.collect(c0282a, this) == coroutine_suspended) {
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

        public final Object invoke(ln0.j<? super T> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lln0/j;", "", "<anonymous>", "(Lln0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleScan$1", f = "FlowExt.kt", i = {0, 0}, l = {54, 55}, m = "invokeSuspend", n = {"$this$flow", "accumulator"}, s = {"L$0", "L$1"})
    static final class b<R> extends SuspendLambda implements Function2<ln0.j<? super R>, Continuation<? super Unit>, Object> {
        Object j;
        int k;
        private /* synthetic */ Object l;
        final /* synthetic */ R m;
        final /* synthetic */ ln0.i<T> n;
        final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> o;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class a<T> implements ln0.j {
            final /* synthetic */ Ref.ObjectRef<R> a;
            final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> b;
            final /* synthetic */ ln0.j<R> c;

            /* JADX INFO: renamed from: w8.n$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleScan$1$1", f = "FlowExt.kt", i = {0}, l = {56, 57}, m = "emit", n = {"this"}, s = {"L$0"})
            static final class C0284a extends ContinuationImpl {
                Object j;
                Object k;
                /* synthetic */ Object l;
                final /* synthetic */ a<T> m;
                int n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0284a(a<? super T> aVar, Continuation<? super C0284a> continuation) {
                    super(continuation);
                    this.m = aVar;
                }

                public final Object invokeSuspend(Object obj) {
                    this.l = obj;
                    this.n |= LinearLayoutManager.INVALID_OFFSET;
                    return this.m.emit(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, ln0.j<? super R> jVar) {
                this.a = objectRef;
                this.b = function3;
                this.c = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object emit(T t, Continuation<? super Unit> continuation) {
                C0284a c0284a;
                a<T> aVar;
                Ref.ObjectRef<R> objectRef;
                if (continuation instanceof C0284a) {
                    c0284a = (C0284a) continuation;
                    int i = c0284a.n;
                    if ((i & LinearLayoutManager.INVALID_OFFSET) != 0) {
                        c0284a.n = i - LinearLayoutManager.INVALID_OFFSET;
                    } else {
                        c0284a = new C0284a(this, continuation);
                    }
                } else {
                    c0284a = new C0284a(this, continuation);
                }
                Object obj = c0284a.l;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0284a.n;
                if (i2 != 0) {
                    if (i2 == 1) {
                        objectRef = (Ref.ObjectRef) c0284a.k;
                        aVar = (a) c0284a.j;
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
                c0284a.j = this;
                c0284a.k = objectRef2;
                c0284a.n = 1;
                Object objInvoke = function3.invoke(obj2, t, c0284a);
                if (objInvoke != coroutine_suspended) {
                    aVar = this;
                    objectRef = objectRef2;
                    obj = objInvoke;
                }
                return coroutine_suspended;
                objectRef.element = obj;
                ln0.j<R> jVar = aVar.c;
                Object obj3 = aVar.a.element;
                c0284a.j = null;
                c0284a.k = null;
                c0284a.n = 2;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(R r, ln0.i<? extends T> iVar, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super b> continuation) {
            super(2, continuation);
            this.m = r;
            this.n = iVar;
            this.o = function3;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.m, this.n, this.o, continuation);
            bVar.l = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
        
            if (r7.collect(r4, r6) == r0) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef objectRef;
            ln0.j jVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.k;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.j;
                    jVar = (ln0.j) this.l;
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
            ln0.j jVar2 = (ln0.j) this.l;
            objectRef = new Ref.ObjectRef();
            R r = this.m;
            objectRef.element = r;
            this.l = jVar2;
            this.j = objectRef;
            this.k = 1;
            if (jVar2.emit(r, this) != coroutine_suspended) {
                jVar = jVar2;
            }
            return coroutine_suspended;
            ln0.i<T> iVar = this.n;
            a aVar = new a(objectRef, this.o, jVar);
            this.l = null;
            this.j = null;
            this.k = 2;
        }

        public final Object invoke(ln0.j<? super R> jVar, Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lw8/z0;", "", "<anonymous>", "(Lw8/z0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1", f = "FlowExt.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class c<R> extends SuspendLambda implements Function2<z0<R>, Continuation<? super Unit>, Object> {
        int j;
        private /* synthetic */ Object k;
        final /* synthetic */ ln0.i<T> l;
        final /* synthetic */ Function3<ln0.j<? super R>, T, Continuation<? super Unit>, Object> m;

        /* JADX INFO: Add missing generic type declarations: [T] */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", "", "T", "R", "value"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1$1", f = "FlowExt.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
        static final class a<T> extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {
            int j;
            /* synthetic */ Object k;
            final /* synthetic */ Function3<ln0.j<? super R>, T, Continuation<? super Unit>, Object> l;
            final /* synthetic */ g<R> m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function3<? super ln0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, g<R> gVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.l = function3;
                this.m = gVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(T t, Continuation<? super Unit> continuation) {
                return create(t, continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.l, this.m, continuation);
                aVar.k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.j;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Object obj2 = this.k;
                    Function3<ln0.j<? super R>, T, Continuation<? super Unit>, Object> function3 = this.l;
                    g<R> gVar = this.m;
                    this.j = 1;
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
        c(ln0.i<? extends T> iVar, Function3<? super ln0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
            super(2, continuation);
            this.l = iVar;
            this.m = function3;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(z0<R> z0Var, Continuation<? super Unit> continuation) {
            return create(z0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.l, this.m, continuation);
            cVar.k = obj;
            return cVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.j;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                z0 z0Var = (z0) this.k;
                ln0.i<T> iVar = this.l;
                a aVar = new a(this.m, new g(z0Var), null);
                this.j = 1;
                if (ln0.k.l(iVar, aVar, this) == coroutine_suspended) {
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

    public static final <T> ln0.i<T> b(ln0.i<? extends T> iVar, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function3, "operation");
        return ln0.k.J(new a(iVar, function3, null));
    }

    public static final <T, R> ln0.i<R> c(ln0.i<? extends T> iVar, R r, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function3, "operation");
        return ln0.k.J(new b(r, iVar, function3, null));
    }

    public static final <T, R> ln0.i<R> d(ln0.i<? extends T> iVar, Function3<? super ln0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function3, "transform");
        return y0.a(new c(iVar, function3, null));
    }
}
