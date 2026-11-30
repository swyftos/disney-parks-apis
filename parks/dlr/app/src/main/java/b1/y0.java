package b1;

import a0.q3;
import a0.w2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p008n1.j4;
import p008n1.v4;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aJ\u0010\t\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"&\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001d\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\" \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%²\u0006\f\u0010\u0007\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "Lkotlin/Function0;", "Lh2/e;", "magnifierCenter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animatedCenter", "platformMagnifier", "g", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/e;", "targetCalculation", "Ln1/v4;", "i", "(Lkotlin/jvm/functions/Function0;Ln1/m;I)Ln1/v4;", "La0/p;", "a", "La0/p;", "UnspecifiedAnimationVector2D", "La0/w2;", "b", "La0/w2;", "getUnspecifiedSafeOffsetVectorConverter", "()La0/w2;", "UnspecifiedSafeOffsetVectorConverter", "c", "J", "getOffsetDisplacementThreshold", "()J", "OffsetDisplacementThreshold", "La0/o1;", "d", "La0/o1;", "h", "()La0/o1;", "MagnifierSpringSpec", "targetValue", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,104:1\n1282#2,6:105\n1282#2,6:111\n1282#2,6:117\n273#3:123\n30#3:129\n30#3:134\n65#4:124\n69#4:127\n60#5:125\n70#5:128\n53#5,3:130\n53#5,3:135\n22#6:126\n85#7:133\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n*L\n75#1:105,6\n76#1:111,6\n80#1:117,6\n43#1:123\n49#1:129\n53#1:134\n44#1:124\n44#1:127\n44#1:125\n44#1:128\n49#1:130,3\n53#1:135,3\n44#1:126\n75#1:133\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final a0.p f8324a = new a0.p(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final w2<h2.e, a0.p> f8325b = q3.K(new Function1() { // from class: b1.v0
        public final Object invoke(Object obj) {
            return y0.c((h2.e) obj);
        }
    }, new Function1() { // from class: b1.w0
        public final Object invoke(Object obj) {
            return y0.d((a0.p) obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f8326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final a0.o1<h2.e> f8327d;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$animatedSelectionMagnifier$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,104:1\n1282#2,6:105\n85#3:111\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$animatedSelectionMagnifier$1\n*L\n66#1:105,6\n65#1:111\n*E\n"})
    static final class a implements Function3<androidx.compose.ui.e, p008n1.m, Integer, androidx.compose.ui.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<h2.e> f8328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Function0<h2.e>, androidx.compose.ui.e> f8329b;

        a(Function0<h2.e> function0, Function1<? super Function0<h2.e>, ? extends androidx.compose.ui.e> function1) {
            this.f8328a = function0;
            this.f8329b = function1;
        }

        private static final long c(v4<h2.e> v4Var) {
            return v4Var.getValue().getPackedValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h2.e d(v4 v4Var) {
            return h2.e.d(c(v4Var));
        }

        public final androidx.compose.ui.e b(androidx.compose.ui.e eVar, p008n1.m mVar, int i6) {
            mVar.s(759876635);
            if (p008n1.w.P()) {
                p008n1.w.Y(759876635, i6, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:64)");
            }
            final v4 v4VarI = y0.i(this.f8328a, mVar, 0);
            Function1<Function0<h2.e>, androidx.compose.ui.e> function1 = this.f8329b;
            boolean zChanged = mVar.changed(v4VarI);
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function0() { // from class: b1.x0
                    public final Object invoke() {
                        return y0.a.d(v4VarI);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVar2 = (androidx.compose.ui.e) function1.invoke((Function0) objN);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            mVar.q();
            return eVar2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((androidx.compose.ui.e) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", f = "SelectionMagnifier.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f8330o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private /* synthetic */ Object f8331p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ v4<h2.e> f8332q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ a0.b<h2.e, a0.p> f8333r;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,104:1\n273#2:105\n273#2:106\n69#3:107\n70#4:108\n22#5:109\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2\n*L\n88#1:105\n89#1:106\n90#1:107\n90#1:108\n90#1:109\n*E\n"})
        static final class a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a0.b<h2.e, a0.p> f8334a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.p0 f8335b;

            /* JADX INFO: renamed from: b1.y0$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", f = "SelectionMagnifier.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
            static final class C0108a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f8336o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ a0.b<h2.e, a0.p> f8337p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ long f8338q;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0108a(a0.b<h2.e, a0.p> bVar, long j6, Continuation<? super C0108a> continuation) {
                    super(2, continuation);
                    this.f8337p = bVar;
                    this.f8338q = j6;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0108a(this.f8337p, this.f8338q, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f8336o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        a0.b<h2.e, a0.p> bVar = this.f8337p;
                        h2.e eVarD = h2.e.d(this.f8338q);
                        a0.o1<h2.e> o1VarH = y0.h();
                        this.f8336o = 1;
                        if (a0.b.g(bVar, eVarD, o1VarH, null, null, this, 12, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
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

            a(a0.b<h2.e, a0.p> bVar, kotlinx.coroutines.p0 p0Var) {
                this.f8334a = bVar;
                this.f8335b = p0Var;
            }

            public final Object a(long j6, Continuation<? super Unit> continuation) {
                if ((this.f8334a.n().getPackedValue() & 9223372034707292159L) == 9205357640488583168L || (j6 & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (this.f8334a.n().getPackedValue() & 4294967295L)) == Float.intBitsToFloat((int) (j6 & 4294967295L))) {
                    Object objU = this.f8334a.u(h2.e.d(j6), continuation);
                    return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
                }
                kotlinx.coroutines.i.d(this.f8335b, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0108a(this.f8334a, j6, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((h2.e) obj).getPackedValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(v4<h2.e> v4Var, a0.b<h2.e, a0.p> bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f8332q = v4Var;
            this.f8333r = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final h2.e c(v4 v4Var) {
            return h2.e.d(y0.j(v4Var));
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f8332q, this.f8333r, continuation);
            bVar.f8331p = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f8330o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f8331p;
                final v4<h2.e> v4Var = this.f8332q;
                zm0.i iVarP = j4.p(new Function0() { // from class: b1.z0
                    public final Object invoke() {
                        return y0.b.c(v4Var);
                    }
                });
                a aVar = new a(this.f8333r, p0Var);
                this.f8330o = 1;
                if (iVarP.collect(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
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

    static {
        long jE = h2.e.e((((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L));
        f8326c = jE;
        f8327d = new a0.o1<>(0.0f, 0.0f, h2.e.d(jE), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a0.p c(h2.e eVar) {
        return (eVar.getPackedValue() & 9223372034707292159L) != 9205357640488583168L ? new a0.p(Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)), Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L))) : f8324a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h2.e d(a0.p pVar) {
        float v5 = pVar.getV1();
        float v6 = pVar.getV2();
        return h2.e.d(h2.e.e((((long) Float.floatToRawIntBits(v5)) << 32) | (((long) Float.floatToRawIntBits(v6)) & 4294967295L)));
    }

    @NotNull
    public static final androidx.compose.ui.e g(@NotNull androidx.compose.ui.e eVar, @NotNull Function0<h2.e> function0, @NotNull Function1<? super Function0<h2.e>, ? extends androidx.compose.ui.e> function1) {
        return androidx.compose.ui.c.c(eVar, null, new a(function0, function1), 1, null);
    }

    @NotNull
    public static final a0.o1<h2.e> h() {
        return f8327d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v4<h2.e> i(Function0<h2.e> function0, p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(-1589795249, i6, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:73)");
        }
        Object objN = mVar.N();
        p008n1.m.Companion companion = p008n1.m.INSTANCE;
        if (objN == companion.a()) {
            objN = j4.d(function0);
            mVar.G(objN);
        }
        v4 v4Var = (v4) objN;
        Object objN2 = mVar.N();
        if (objN2 == companion.a()) {
            Object bVar = new a0.b(h2.e.d(j(v4Var)), f8325b, h2.e.d(f8326c), null, 8, null);
            mVar.G(bVar);
            objN2 = bVar;
        }
        a0.b bVar2 = (a0.b) objN2;
        Unit unit = Unit.INSTANCE;
        boolean zP = mVar.P(bVar2);
        Object objN3 = mVar.N();
        if (zP || objN3 == companion.a()) {
            objN3 = new b(v4Var, bVar2, null);
            mVar.G(objN3);
        }
        p008n1.Function0.g(unit, (Function2) objN3, mVar, 6);
        v4<h2.e> v4VarH = bVar2.h();
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return v4VarH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(v4<h2.e> v4Var) {
        return v4Var.getValue().getPackedValue();
    }
}
