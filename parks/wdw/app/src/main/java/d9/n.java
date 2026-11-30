package d9;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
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
@Metadata(d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a{\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0003\u001a\u00028\u00012F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\u001am\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022F\u0010\u000b\u001aB\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001ao\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022B\u0010\u0013\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0010\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0004¢\u0006\u0002\b\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u000f\"\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"T", "R", "Lpo0/i;", "initial", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "accumulator", "value", "Lkotlin/coroutines/Continuation;", ResidentOffersDataFactory.EMPTY_STRING, "operation", "c", "(Lpo0/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lpo0/i;", "b", "(Lpo0/i;Lkotlin/jvm/functions/Function3;)Lpo0/i;", "Lpo0/j;", ResidentOffersDataFactory.EMPTY_STRING, "Lkotlin/ExtensionFunctionType;", "transform", "d", "a", "Ljava/lang/Object;", "NULL", "paging-common_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class n {

    @NotNull
    private static final Object a = new Object();

    /* JADX INFO: Add missing generic type declarations: [T] */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lpo0/j;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleRunningReduce$1", f = "FlowExt.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
    static final class a<T> extends SuspendLambda implements Function2<po0.j<? super T>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ po0.i<T> q;
        final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> r;

        /* JADX INFO: renamed from: d9.n$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "T", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class C0165a<T> implements po0.j {
            final /* synthetic */ Ref.ObjectRef<Object> a;
            final /* synthetic */ Function3<T, T, Continuation<? super T>, Object> b;
            final /* synthetic */ po0.j<T> c;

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
            C0165a(Ref.ObjectRef<Object> objectRef, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, po0.j<? super T> jVar) {
                this.a = objectRef;
                this.b = function3;
                this.c = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
            
                if (r8.emit(r7, r0) == r1) goto L26;
             */
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof d9.n.a.C0165a.C0166a
                    if (r0 == 0) goto L13
                    r0 = r9
                    d9.n$a$a$a r0 = (d9.n.a.C0165a.C0166a) r0
                    int r1 = r0.s
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.s = r1
                    goto L18
                L13:
                    d9.n$a$a$a r0 = new d9.n$a$a$a
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.q
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.s
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L7f
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.p
                    kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
                    java.lang.Object r8 = r0.o
                    d9.n$a$a r8 = (d9.n.a.C0165a) r8
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L65
                L40:
                    kotlin.ResultKt.throwOnFailure(r9)
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r9 = r7.a
                    java.lang.Object r2 = r9.element
                    java.lang.Object r5 = d9.n.a()
                    if (r2 != r5) goto L4e
                    goto L69
                L4e:
                    kotlin.jvm.functions.Function3<T, T, kotlin.coroutines.Continuation<? super T>, java.lang.Object> r2 = r7.b
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r5 = r7.a
                    java.lang.Object r5 = r5.element
                    r0.o = r7
                    r0.p = r9
                    r0.s = r4
                    java.lang.Object r8 = r2.invoke(r5, r8, r0)
                    if (r8 != r1) goto L61
                    goto L7e
                L61:
                    r6 = r8
                    r8 = r7
                    r7 = r9
                    r9 = r6
                L65:
                    r6 = r9
                    r9 = r7
                    r7 = r8
                    r8 = r6
                L69:
                    r9.element = r8
                    po0.j<T> r8 = r7.c
                    kotlin.jvm.internal.Ref$ObjectRef<java.lang.Object> r7 = r7.a
                    java.lang.Object r7 = r7.element
                    r9 = 0
                    r0.o = r9
                    r0.p = r9
                    r0.s = r3
                    java.lang.Object r7 = r8.emit(r7, r0)
                    if (r7 != r1) goto L7f
                L7e:
                    return r1
                L7f:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: d9.n.a.C0165a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(po0.i<? extends T> iVar, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3, Continuation<? super a> continuation) {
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
                po0.j jVar = (po0.j) this.p;
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = n.a;
                po0.i<T> iVar = this.q;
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
        public final Object invoke(@NotNull po0.j<? super T> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lpo0/j;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Lpo0/j;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleScan$1", f = "FlowExt.kt", i = {0, 0}, l = {54, 55}, m = "invokeSuspend", n = {"$this$flow", "accumulator"}, s = {"L$0", "L$1"})
    static final class b<R> extends SuspendLambda implements Function2<po0.j<? super R>, Continuation<? super Unit>, Object> {
        Object o;
        int p;
        private /* synthetic */ Object q;
        final /* synthetic */ R r;
        final /* synthetic */ po0.i<T> s;
        final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> t;

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "T", "R", "value", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
        static final class a<T> implements po0.j {
            final /* synthetic */ Ref.ObjectRef<R> a;
            final /* synthetic */ Function3<R, T, Continuation<? super R>, Object> b;
            final /* synthetic */ po0.j<R> c;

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
            a(Ref.ObjectRef<R> objectRef, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, po0.j<? super R> jVar) {
                this.a = objectRef;
                this.b = function3;
                this.c = jVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
            
                if (r7.emit(r8, r0) == r1) goto L22;
             */
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(T r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
                /*
                    r7 = this;
                    boolean r0 = r9 instanceof d9.n.b.a.C0167a
                    if (r0 == 0) goto L13
                    r0 = r9
                    d9.n$b$a$a r0 = (d9.n.b.a.C0167a) r0
                    int r1 = r0.s
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.s = r1
                    goto L18
                L13:
                    d9.n$b$a$a r0 = new d9.n$b$a$a
                    r0.<init>(r7, r9)
                L18:
                    java.lang.Object r9 = r0.q
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r2 = r0.s
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L40
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L70
                L2c:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L34:
                    java.lang.Object r7 = r0.p
                    kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
                    java.lang.Object r8 = r0.o
                    d9.n$b$a r8 = (d9.n.b.a) r8
                    kotlin.ResultKt.throwOnFailure(r9)
                    goto L5a
                L40:
                    kotlin.ResultKt.throwOnFailure(r9)
                    kotlin.jvm.internal.Ref$ObjectRef<R> r9 = r7.a
                    kotlin.jvm.functions.Function3<R, T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r2 = r7.b
                    java.lang.Object r5 = r9.element
                    r0.o = r7
                    r0.p = r9
                    r0.s = r4
                    java.lang.Object r8 = r2.invoke(r5, r8, r0)
                    if (r8 != r1) goto L56
                    goto L6f
                L56:
                    r6 = r8
                    r8 = r7
                    r7 = r9
                    r9 = r6
                L5a:
                    r7.element = r9
                    po0.j<R> r7 = r8.c
                    kotlin.jvm.internal.Ref$ObjectRef<R> r8 = r8.a
                    java.lang.Object r8 = r8.element
                    r9 = 0
                    r0.o = r9
                    r0.p = r9
                    r0.s = r3
                    java.lang.Object r7 = r7.emit(r8, r0)
                    if (r7 != r1) goto L70
                L6f:
                    return r1
                L70:
                    kotlin.Unit r7 = kotlin.Unit.INSTANCE
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: d9.n.b.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(R r, po0.i<? extends T> iVar, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3, Continuation<? super b> continuation) {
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
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.p
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r7)
                goto L5b
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1a:
                java.lang.Object r1 = r6.o
                kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
                java.lang.Object r3 = r6.q
                po0.j r3 = (po0.j) r3
                kotlin.ResultKt.throwOnFailure(r7)
                goto L44
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.q
                po0.j r7 = (po0.j) r7
                kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
                r1.<init>()
                R r4 = r6.r
                r1.element = r4
                r6.q = r7
                r6.o = r1
                r6.p = r3
                java.lang.Object r3 = r7.emit(r4, r6)
                if (r3 != r0) goto L43
                goto L5a
            L43:
                r3 = r7
            L44:
                po0.i<T> r7 = r6.s
                d9.n$b$a r4 = new d9.n$b$a
                kotlin.jvm.functions.Function3<R, T, kotlin.coroutines.Continuation<? super R>, java.lang.Object> r5 = r6.t
                r4.<init>(r1, r5, r3)
                r1 = 0
                r6.q = r1
                r6.o = r1
                r6.p = r2
                java.lang.Object r6 = r7.collect(r4, r6)
                if (r6 != r0) goto L5b
            L5a:
                return r0
            L5b:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: d9.n.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Nullable
        public final Object invoke(@NotNull po0.j<? super R> jVar, @Nullable Continuation<? super Unit> continuation) {
            return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Ld9/z0;", ResidentOffersDataFactory.EMPTY_STRING, "<anonymous>", "(Ld9/z0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1", f = "FlowExt.kt", i = {}, l = {88}, m = "invokeSuspend", n = {}, s = {})
    static final class c<R> extends SuspendLambda implements Function2<z0<R>, Continuation<? super Unit>, Object> {
        int o;
        private /* synthetic */ Object p;
        final /* synthetic */ po0.i<T> q;
        final /* synthetic */ Function3<po0.j<? super R>, T, Continuation<? super Unit>, Object> r;

        /* JADX INFO: Add missing generic type declarations: [T] */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u008a@"}, d2 = {"<anonymous>", ResidentOffersDataFactory.EMPTY_STRING, "T", "R", "value"}, k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "androidx.paging.FlowExtKt$simpleTransformLatest$1$1", f = "FlowExt.kt", i = {}, l = {89}, m = "invokeSuspend", n = {}, s = {})
        static final class a<T> extends SuspendLambda implements Function2<T, Continuation<? super Unit>, Object> {
            int o;
            /* synthetic */ Object p;
            final /* synthetic */ Function3<po0.j<? super R>, T, Continuation<? super Unit>, Object> q;
            final /* synthetic */ g<R> r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function3<? super po0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, g<R> gVar, Continuation<? super a> continuation) {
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
                    Function3<po0.j<? super R>, T, Continuation<? super Unit>, Object> function3 = this.q;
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
        c(po0.i<? extends T> iVar, Function3<? super po0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super c> continuation) {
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
                po0.i<T> iVar = this.q;
                a aVar = new a(this.r, new g(z0Var), null);
                this.o = 1;
                if (po0.k.l(iVar, aVar, this) == coroutine_suspended) {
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
    public static final <T> po0.i<T> b(@NotNull po0.i<? extends T> iVar, @NotNull Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function3, "operation");
        return po0.k.K(new a(iVar, function3, null));
    }

    @NotNull
    public static final <T, R> po0.i<R> c(@NotNull po0.i<? extends T> iVar, R r, @NotNull Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function3, "operation");
        return po0.k.K(new b(r, iVar, function3, null));
    }

    @NotNull
    public static final <T, R> po0.i<R> d(@NotNull po0.i<? extends T> iVar, @NotNull Function3<? super po0.j<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> function3) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function3, "transform");
        return y0.a(new c(iVar, function3, null));
    }
}
