package a1;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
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
import p008k1.n3;
import z.p3;
import z.v2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aJ\u0010\t\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00000\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0003¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\"&\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001d\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\" \u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\u001e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006%²\u0006\f\u0010\u0007\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010$\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function0;", "Le2/e;", "magnifierCenter", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "animatedCenter", "platformMagnifier", "g", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "targetCalculation", "Lk1/n3;", "i", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)Lk1/n3;", "Lz/p;", "a", "Lz/p;", "UnspecifiedAnimationVector2D", "Lz/v2;", "b", "Lz/v2;", "getUnspecifiedSafeOffsetVectorConverter", "()Lz/v2;", "UnspecifiedSafeOffsetVectorConverter", "c", "J", "getOffsetDisplacementThreshold", "()J", "OffsetDisplacementThreshold", "Lz/n1;", "d", "Lz/n1;", "h", "()Lz/n1;", "MagnifierSpringSpec", "targetValue", "foundation_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,104:1\n1282#2,6:105\n1282#2,6:111\n1282#2,6:117\n273#3:123\n30#3:129\n30#3:134\n65#4:124\n69#4:127\n60#5:125\n70#5:128\n53#5,3:130\n53#5,3:135\n22#6:126\n85#7:133\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt\n*L\n75#1:105,6\n76#1:111,6\n80#1:117,6\n43#1:123\n49#1:129\n53#1:134\n44#1:124\n44#1:127\n44#1:125\n44#1:128\n49#1:130,3\n53#1:135,3\n44#1:126\n75#1:133\n*E\n"})
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final z.p f328a = new z.p(Float.NaN, Float.NaN);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final v2<e2.e, z.p> f329b = p3.K(new Function1() { // from class: a1.v0
        public final Object invoke(Object obj) {
            return y0.c((e2.e) obj);
        }
    }, new Function1() { // from class: a1.w0
        public final Object invoke(Object obj) {
            return y0.d((z.p) obj);
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final z.n1<e2.e> f331d;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$animatedSelectionMagnifier$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,104:1\n1282#2,6:105\n85#3:111\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$animatedSelectionMagnifier$1\n*L\n66#1:105,6\n65#1:111\n*E\n"})
    static final class a implements Function3<Modifier, Composer, Integer, Modifier> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<e2.e> f332a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<Function0<e2.e>, Modifier> f333b;

        a(Function0<e2.e> function0, Function1<? super Function0<e2.e>, ? extends Modifier> function1) {
            this.f332a = function0;
            this.f333b = function1;
        }

        private static final long c(n3<e2.e> n3Var) {
            return n3Var.getValue().getPackedValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e2.e d(n3 n3Var) {
            return e2.e.d(c(n3Var));
        }

        public final Modifier b(Modifier modifier, Composer composer, int i6) {
            composer.v(759876635);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(759876635, i6, -1, "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:64)");
            }
            final n3 n3VarI = y0.i(this.f332a, composer, 0);
            Function1<Function0<e2.e>, Modifier> function1 = this.f333b;
            boolean zChanged = composer.changed(n3VarI);
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: a1.x0
                    public final Object invoke() {
                        return y0.a.d(n3VarI);
                    }
                };
                composer.I(objO);
            }
            Modifier modifier2 = (Modifier) function1.invoke((Function0) objO);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer.t();
            return modifier2;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return b((Modifier) obj, (Composer) obj2, ((Number) obj3).intValue());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1", f = "SelectionMagnifier.kt", i = {}, l = {83}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f334j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private /* synthetic */ Object f335k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ n3<e2.e> f336l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ z.b<e2.e, z.p> f337m;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nSelectionMagnifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,104:1\n273#2:105\n273#2:106\n69#3:107\n70#4:108\n22#5:109\n*S KotlinDebug\n*F\n+ 1 SelectionMagnifier.kt\nandroidx/compose/foundation/text/selection/SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2\n*L\n88#1:105\n89#1:106\n90#1:107\n90#1:108\n90#1:109\n*E\n"})
        static final class a<T> implements ln0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ z.b<e2.e, z.p> f338a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlinx.coroutines.p0 f339b;

            /* JADX INFO: renamed from: a1.y0$b$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1$2$1", f = "SelectionMagnifier.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
            static final class C0002a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f340j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ z.b<e2.e, z.p> f341k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ long f342l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0002a(z.b<e2.e, z.p> bVar, long j6, Continuation<? super C0002a> continuation) {
                    super(2, continuation);
                    this.f341k = bVar;
                    this.f342l = j6;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0002a(this.f341k, this.f342l, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f340j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        z.b<e2.e, z.p> bVar = this.f341k;
                        e2.e eVarD = e2.e.d(this.f342l);
                        z.n1<e2.e> n1VarH = y0.h();
                        this.f340j = 1;
                        if (z.b.f(bVar, eVarD, n1VarH, null, null, this, 12, null) == coroutine_suspended) {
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

            a(z.b<e2.e, z.p> bVar, kotlinx.coroutines.p0 p0Var) {
                this.f338a = bVar;
                this.f339b = p0Var;
            }

            public final Object a(long j6, Continuation<? super Unit> continuation) {
                if ((this.f338a.m().getPackedValue() & 9223372034707292159L) == 9205357640488583168L || (j6 & 9223372034707292159L) == 9205357640488583168L || Float.intBitsToFloat((int) (this.f338a.m().getPackedValue() & 4294967295L)) == Float.intBitsToFloat((int) (j6 & 4294967295L))) {
                    Object objT = this.f338a.t(e2.e.d(j6), continuation);
                    return objT == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objT : Unit.INSTANCE;
                }
                kotlinx.coroutines.i.d(this.f339b, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new C0002a(this.f338a, j6, null), 3, (Object) null);
                return Unit.INSTANCE;
            }

            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return a(((e2.e) obj).getPackedValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(n3<e2.e> n3Var, z.b<e2.e, z.p> bVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f336l = n3Var;
            this.f337m = bVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final e2.e c(n3 n3Var) {
            return e2.e.d(y0.j(n3Var));
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f336l, this.f337m, continuation);
            bVar.f335k = obj;
            return bVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f334j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f335k;
                final n3<e2.e> n3Var = this.f336l;
                ln0.i iVarP = androidx.compose.runtime.d0.p(new Function0() { // from class: a1.z0
                    public final Object invoke() {
                        return y0.b.c(n3Var);
                    }
                });
                a aVar = new a(this.f337m, p0Var);
                this.f334j = 1;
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
        long jE = e2.e.e((((long) Float.floatToRawIntBits(0.01f)) << 32) | (((long) Float.floatToRawIntBits(0.01f)) & 4294967295L));
        f330c = jE;
        f331d = new z.n1<>(0.0f, 0.0f, e2.e.d(jE), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z.p c(e2.e eVar) {
        return (eVar.getPackedValue() & 9223372034707292159L) != 9205357640488583168L ? new z.p(Float.intBitsToFloat((int) (eVar.getPackedValue() >> 32)), Float.intBitsToFloat((int) (eVar.getPackedValue() & 4294967295L))) : f328a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e2.e d(z.p pVar) {
        float v6 = pVar.getV1();
        float v7 = pVar.getV2();
        return e2.e.d(e2.e.e((((long) Float.floatToRawIntBits(v6)) << 32) | (((long) Float.floatToRawIntBits(v7)) & 4294967295L)));
    }

    public static final Modifier g(Modifier modifier, Function0<e2.e> function0, Function1<? super Function0<e2.e>, ? extends Modifier> function1) {
        return androidx.compose.ui.c.c(modifier, null, new a(function0, function1), 1, null);
    }

    public static final z.n1<e2.e> h() {
        return f331d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n3<e2.e> i(Function0<e2.e> function0, Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1589795249, i6, -1, "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:73)");
        }
        Object objO = composer.O();
        Composer.Companion companion = Composer.INSTANCE;
        if (objO == companion.a()) {
            objO = androidx.compose.runtime.d0.e(function0);
            composer.I(objO);
        }
        n3 n3Var = (n3) objO;
        Object objO2 = composer.O();
        if (objO2 == companion.a()) {
            Object bVar = new z.b(e2.e.d(j(n3Var)), f329b, e2.e.d(f330c), null, 8, null);
            composer.I(bVar);
            objO2 = bVar;
        }
        z.b bVar2 = (z.b) objO2;
        Unit unit = Unit.INSTANCE;
        boolean zR = composer.R(bVar2);
        Object objO3 = composer.O();
        if (zR || objO3 == companion.a()) {
            objO3 = new b(n3Var, bVar2, null);
            composer.I(objO3);
        }
        p008k1.Function0.g(unit, (Function2) objO3, composer, 6);
        n3<e2.e> n3VarG = bVar2.g();
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long j(n3<e2.e> n3Var) {
        return n3Var.getValue().getPackedValue();
    }
}
