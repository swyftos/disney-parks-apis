package z;

import androidx.compose.runtime.Composer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aY\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\n2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aO\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\u0001\u001a\u00020\r2\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u007f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\n\"\u0004\b\u0000\u0010\u0010\"\b\b\u0001\u0010\u0012*\u00020\u00112\u0006\u0010\u0001\u001a\u00028\u00002\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00132\u000e\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00000\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019\"\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u0019\"\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0019\"\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019\"\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0019\"\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020&0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0019\"\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020)0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u0019¨\u0006.²\u0006 \u0010,\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\"\u0004\b\u0000\u0010\u00108\nX\u008a\u0084\u0002²\u0006\u0018\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00108\nX\u008a\u0084\u0002"}, d2 = {"", "targetValue", "Lz/k;", "animationSpec", "visibilityThreshold", "", "label", "Lkotlin/Function1;", "", "finishedListener", "Lk1/n3;", "e", "(FLz/k;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "Lu3/h;", "d", "(FLz/k;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "T", "Lz/s;", "V", "Lz/v2;", "typeConverter", "f", "(Ljava/lang/Object;Lz/v2;Lz/k;Ljava/lang/Object;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)Lk1/n3;", "Lz/n1;", "a", "Lz/n1;", "defaultAnimation", "b", "dpDefaultSpring", "Le2/k;", "c", "sizeDefaultSpring", "Le2/e;", "offsetDefaultSpring", "Le2/g;", "rectDefaultSpring", "", "intDefaultSpring", "Lu3/n;", "g", "intOffsetDefaultSpring", "Lu3/r;", "h", "intSizeDefaultSpring", "listener", "animSpec", "animation-core"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnimateAsState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimateAsState.kt\nandroidx/compose/animation/core/AnimateAsStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,600:1\n1282#2,6:601\n1282#2,6:607\n1282#2,6:613\n1282#2,6:619\n1282#2,6:625\n1282#2,6:631\n1282#2,6:637\n1282#2,6:643\n85#3:649\n85#3:650\n*S KotlinDebug\n*F\n+ 1 AnimateAsState.kt\nandroidx/compose/animation/core/AnimateAsStateKt\n*L\n71#1:601,6\n392#1:607,6\n398#1:613,6\n399#1:619,6\n415#1:625,6\n416#1:631,6\n417#1:637,6\n588#1:643,6\n400#1:649\n402#1:650\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n1<Float> f24124a = l.j(0.0f, 0.0f, null, 7, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n1<u3.h> f24125b = l.j(0.0f, 0.0f, u3.h.e(d4.a(u3.h.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n1<e2.k> f24126c = l.j(0.0f, 0.0f, e2.k.c(d4.d(e2.k.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final n1<e2.e> f24127d = l.j(0.0f, 0.0f, e2.e.d(d4.c(e2.e.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final n1<e2.g> f24128e = l.j(0.0f, 0.0f, d4.g(e2.g.INSTANCE), 3, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final n1<Integer> f24129f = l.j(0.0f, 0.0f, Integer.valueOf(d4.b(IntCompanionObject.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final n1<u3.n> f24130g = l.j(0.0f, 0.0f, u3.n.c(d4.e(u3.n.INSTANCE)), 3, null);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final n1<u3.r> f24131h = l.j(0.0f, 0.0f, u3.r.b(d4.f(u3.r.INSTANCE)), 3, null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1", f = "AnimateAsState.kt", i = {0}, l = {418}, m = "invokeSuspend", n = {"$this$LaunchedEffect"}, s = {"L$0"})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f24132j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        int f24133k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private /* synthetic */ Object f24134l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ kn0.g<T> f24135m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ b<T, V> f24136n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ p008k1.n3<k<T>> f24137o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p008k1.n3<Function1<T, Unit>> f24138p;

        /* JADX INFO: renamed from: z.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.animation.core.AnimateAsStateKt$animateValueAsState$3$1$1", f = "AnimateAsState.kt", i = {}, l = {427}, m = "invokeSuspend", n = {}, s = {})
        static final class C0315a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f24139j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ T f24140k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ b<T, V> f24141l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ p008k1.n3<k<T>> f24142m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ p008k1.n3<Function1<T, Unit>> f24143n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0315a(T t6, b<T, V> bVar, p008k1.n3<? extends k<T>> n3Var, p008k1.n3<? extends Function1<? super T, Unit>> n3Var2, Continuation<? super C0315a> continuation) {
                super(2, continuation);
                this.f24140k = t6;
                this.f24141l = bVar;
                this.f24142m = n3Var;
                this.f24143n = n3Var2;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0315a(this.f24140k, this.f24141l, this.f24142m, this.f24143n, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                C0315a c0315a;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f24139j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!Intrinsics.areEqual(this.f24140k, this.f24141l.k())) {
                        b<T, V> bVar = this.f24141l;
                        T t6 = this.f24140k;
                        k kVarH = e.h(this.f24142m);
                        this.f24139j = 1;
                        c0315a = this;
                        if (b.f(bVar, t6, kVarH, null, null, c0315a, 12, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                c0315a = this;
                Function1 function1G = e.g(c0315a.f24143n);
                if (function1G != null) {
                    function1G.invoke(c0315a.f24141l.m());
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kn0.g<T> gVar, b<T, V> bVar, p008k1.n3<? extends k<T>> n3Var, p008k1.n3<? extends Function1<? super T, Unit>> n3Var2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f24135m = gVar;
            this.f24136n = bVar;
            this.f24137o = n3Var;
            this.f24138p = n3Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f24135m, this.f24136n, this.f24137o, this.f24138p, continuation);
            aVar.f24134l = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0039 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:14:0x0042  */
        /* JADX WARN: Code duplicated, block: B:16:0x0052  */
        /* JADX WARN: Code duplicated, block: B:17:0x0054  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0037 -> B:12:0x003a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0039
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r11.f24133k
                r2 = 1
                if (r1 == 0) goto L1f
                if (r1 != r2) goto L17
                java.lang.Object r1 = r11.f24132j
                kn0.i r1 = (kn0.i) r1
                java.lang.Object r3 = r11.f24134l
                kotlinx.coroutines.p0 r3 = (kotlinx.coroutines.p0) r3
                kotlin.ResultKt.throwOnFailure(r12)
                goto L3a
            L17:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1f:
                kotlin.ResultKt.throwOnFailure(r12)
                java.lang.Object r12 = r11.f24134l
                kotlinx.coroutines.p0 r12 = (kotlinx.coroutines.p0) r12
                kn0.g<T> r1 = r11.f24135m
                kn0.i r1 = r1.iterator()
                r3 = r12
            L2d:
                r11.f24134l = r3
                r11.f24132j = r1
                r11.f24133k = r2
                java.lang.Object r12 = r1.a(r11)
                if (r12 != r0) goto L3a
                return r0
            L3a:
                java.lang.Boolean r12 = (java.lang.Boolean) r12
                boolean r12 = r12.booleanValue()
                if (r12 == 0) goto L6a
                java.lang.Object r12 = r1.next()
                kn0.g<T> r4 = r11.f24135m
                java.lang.Object r4 = r4.g()
                java.lang.Object r4 = kn0.k.f(r4)
                if (r4 != 0) goto L54
                r6 = r12
                goto L55
            L54:
                r6 = r4
            L55:
                z.e$a$a r5 = new z.e$a$a
                z.b<T, V> r7 = r11.f24136n
                k1.n3<z.k<T>> r8 = r11.f24137o
                k1.n3<kotlin.jvm.functions.Function1<T, kotlin.Unit>> r9 = r11.f24138p
                r10 = 0
                r5.<init>(r6, r7, r8, r9, r10)
                r7 = 3
                r8 = 0
                r4 = 0
                r6 = r5
                r5 = 0
                kotlinx.coroutines.i.d(r3, r4, r5, r6, r7, r8)
                goto L2d
            L6a:
                kotlin.Unit r11 = kotlin.Unit.INSTANCE
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: z.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final p008k1.n3<u3.h> d(float f6, k<u3.h> kVar, String str, Function1<? super u3.h, Unit> function1, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            kVar = f24125b;
        }
        k<u3.h> kVar2 = kVar;
        if ((i7 & 4) != 0) {
            str = "DpAnimation";
        }
        String str2 = str;
        if ((i7 & 8) != 0) {
            function1 = null;
        }
        Function1<? super u3.h, Unit> function2 = function1;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1407150062, i6, -1, "androidx.compose.animation.core.animateDpAsState (AnimateAsState.kt:111)");
        }
        int i8 = i6 << 6;
        p008k1.n3<u3.h> n3VarF = f(u3.h.e(f6), p3.Q(u3.h.INSTANCE), kVar2, null, str2, function2, composer, (i6 & 14) | ((i6 << 3) & 896) | (57344 & i8) | (i8 & 458752), 8);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarF;
    }

    public static final p008k1.n3<Float> e(float f6, k<Float> kVar, float f7, String str, Function1<? super Float, Unit> function1, Composer composer, int i6, int i7) {
        if ((i7 & 2) != 0) {
            kVar = f24124a;
        }
        if ((i7 & 4) != 0) {
            f7 = 0.01f;
        }
        if ((i7 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        Function1<? super Float, Unit> function2 = (i7 & 16) != 0 ? null : function1;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(668842840, i6, -1, "androidx.compose.animation.core.animateFloatAsState (AnimateAsState.kt:67)");
        }
        if (kVar == f24124a) {
            composer.v(1144108831);
            boolean z6 = (((i6 & 896) ^ 384) > 256 && composer.x(f7)) || (i6 & 384) == 256;
            Object objO = composer.O();
            if (z6 || objO == Composer.INSTANCE.a()) {
                objO = l.j(0.0f, 0.0f, Float.valueOf(f7), 3, null);
                composer.I(objO);
            }
            kVar = (n1) objO;
            composer.t();
        } else {
            composer.v(1144218757);
            composer.t();
        }
        k<Float> kVar2 = kVar;
        Float fValueOf = Float.valueOf(f6);
        v2<Float, o> v2VarO = p3.O(FloatCompanionObject.INSTANCE);
        Float fValueOf2 = Float.valueOf(f7);
        int i8 = i6 << 3;
        p008k1.n3<Float> n3VarF = f(fValueOf, v2VarO, kVar2, fValueOf2, str2, function2, composer, (i6 & 14) | (i8 & 7168) | (57344 & i8) | (i8 & 458752), 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarF;
    }

    public static final <T, V extends s> p008k1.n3<T> f(final T t6, v2<T, V> v2Var, k<T> kVar, T t7, String str, Function1<? super T, Unit> function1, Composer composer, int i6, int i7) {
        k<T> kVarI;
        kn0.g gVar;
        if ((i7 & 4) != 0) {
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = l.j(0.0f, 0.0f, null, 7, null);
                composer.I(objO);
            }
            kVarI = (n1) objO;
        } else {
            kVarI = kVar;
        }
        T t8 = (i7 & 8) != 0 ? null : t7;
        String str2 = (i7 & 16) != 0 ? "ValueAnimation" : str;
        Function1<? super T, Unit> function2 = (i7 & 32) != 0 ? null : function1;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1994373980, i6, -1, "androidx.compose.animation.core.animateValueAsState (AnimateAsState.kt:395)");
        }
        Object objO2 = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO2 == companion.a()) {
            objO2 = androidx.compose.runtime.k0.d(null, null, 2, null);
            composer.I(objO2);
        }
        p008k1.o1 o1Var = (p008k1.o1) objO2;
        Object objO3 = composer.O();
        if (objO3 == companion.a()) {
            objO3 = new b(t6, v2Var, t8, str2);
            composer.I(objO3);
        }
        b bVar = (b) objO3;
        p008k1.n3 n3VarO = androidx.compose.runtime.d0.o(function2, composer, (i6 >> 15) & 14);
        if (t8 != null && (kVarI instanceof n1)) {
            n1 n1Var = (n1) kVarI;
            if (!Intrinsics.areEqual(n1Var.h(), t8)) {
                kVarI = l.i(n1Var.getDampingRatio(), n1Var.getStiffness(), t8);
            }
        }
        p008k1.n3 n3VarO2 = androidx.compose.runtime.d0.o(kVarI, composer, 0);
        Object objO4 = composer.O();
        if (objO4 == companion.a()) {
            objO4 = kn0.j.b(-1, (kn0.a) null, (Function1) null, 6, (Object) null);
            composer.I(objO4);
        }
        final kn0.g gVar2 = (kn0.g) objO4;
        boolean zR = ((((i6 & 14) ^ 6) > 4 && composer.R(t6)) || (i6 & 6) == 4) | composer.R(gVar2);
        Object objO5 = composer.O();
        if (zR || objO5 == companion.a()) {
            objO5 = new Function0() { // from class: z.d
                public final Object invoke() {
                    return e.i(gVar2, t6);
                }
            };
            composer.I(objO5);
        }
        p008k1.Function0.i((Function0) objO5, composer, 0);
        boolean zR2 = composer.R(gVar2) | composer.R(bVar) | composer.changed(n3VarO2) | composer.changed(n3VarO);
        Object objO6 = composer.O();
        if (zR2 || objO6 == companion.a()) {
            gVar = gVar2;
            Object aVar = new a(gVar, bVar, n3VarO2, n3VarO, null);
            composer.I(aVar);
            objO6 = aVar;
        } else {
            gVar = gVar2;
        }
        p008k1.Function0.g(gVar, (Function2) objO6, composer, 0);
        p008k1.n3<T> n3VarG = (p008k1.n3) o1Var.getValue();
        if (n3VarG == null) {
            n3VarG = bVar.g();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> Function1<T, Unit> g(p008k1.n3<? extends Function1<? super T, Unit>> n3Var) {
        return n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> k<T> h(p008k1.n3<? extends k<T>> n3Var) {
        return n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(kn0.g gVar, Object obj) {
        gVar.d(obj);
        return Unit.INSTANCE;
    }
}
