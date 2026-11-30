package p004i1;

import androidx.compose.foundation.r1;
import androidx.compose.foundation.t1;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.q0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p001d0.p0;
import p001d0.v0;
import p008n1.b2;
import p008n1.e4;
import p008n1.q4;
import p008n1.r2;
import p008n1.y1;
import p008n1.z1;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 Q2\u00020\u0001:\u0001,B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0014JA\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00172'\u0010\u001e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u0019¢\u0006\u0002\b\u001dH\u0096@¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0004H\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0000¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R+\u0010?\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010#R0\u0010G\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0007\u0018\u00010@8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\"\u0010K\u001a\u00020H8G@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010J\u001a\u0004\bK\u0010L\"\u0004\bM\u0010NR\u001a\u0010S\u001a\u00020O8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010P\u001a\u0004\bQ\u0010RR+\u0010X\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010T\u001a\u0004\bU\u0010/\"\u0004\bV\u0010WR+\u0010\\\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bY\u0010T\u001a\u0004\bZ\u0010/\"\u0004\b[\u0010WR\"\u0010`\u001a\u00020H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b]\u0010J\u001a\u0004\b^\u0010L\"\u0004\b_\u0010NR+\u0010d\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010T\u001a\u0004\bb\u0010/\"\u0004\bc\u0010WR+\u0010g\u001a\u00020\u00042\u0006\u00109\u001a\u00020\u00048@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010T\u001a\u0004\be\u0010/\"\u0004\bf\u0010WR\"\u0010n\u001a\u00020h8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b1\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010q\u001a\u00020H8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bj\u0010J\u001a\u0004\bo\u0010L\"\u0004\bp\u0010NR+\u0010v\u001a\u00020H2\u0006\u00109\u001a\u00020H8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010L\"\u0004\bu\u0010NR \u0010x\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bw\u00100\u001a\u0004\ba\u00102R+\u0010z\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bo\u0010;\u001a\u0004\bw\u0010=\"\u0004\by\u0010#R+\u0010{\u001a\u00020\u00022\u0006\u00109\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010;\u001a\u0004\br\u0010=\"\u0004\b-\u0010#R\u0014\u0010}\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020~8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010\u007fR&\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00028F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\b\u0081\u0001\u0010=\"\u0005\b\u0082\u0001\u0010#R\u0012\u0010\u0083\u0001\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b]\u0010=¨\u0006\u0084\u0001"}, d2 = {"Li1/he;", "Ld0/v0;", "", "value", "", "steps", "Lkotlin/Function0;", "", "onValueChangeFinished", "Lkotlin/ranges/ClosedFloatingPointRange;", "valueRange", "<init>", "(FILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V", "newVal", "g", "(F)F", "minPx", "maxPx", "offset", "E", "(FFF)F", "userValue", "D", "Landroidx/compose/foundation/r1;", "dragPriority", "Lkotlin/Function2;", "Ld0/p0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "b", "(Landroidx/compose/foundation/r1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "h", "(F)V", "newTotalWidth", "newTotalHeight", "R", "(II)V", "Lh2/e;", "pos", "C", "(J)V", "a", "I", "r", "()I", "Lkotlin/jvm/functions/Function0;", "m", "()Lkotlin/jvm/functions/Function0;", "H", "(Lkotlin/jvm/functions/Function0;)V", "c", "Lkotlin/ranges/ClosedFloatingPointRange;", "y", "()Lkotlin/ranges/ClosedFloatingPointRange;", "<set-?>", "d", "Ln1/y1;", "z", "()F", "Q", "valueState", "Lkotlin/Function1;", "e", "Lkotlin/jvm/functions/Function1;", "l", "()Lkotlin/jvm/functions/Function1;", "G", "(Lkotlin/jvm/functions/Function1;)V", "onValueChange", "", "f", "Z", "shouldAutoSnap", "()Z", "setShouldAutoSnap", "(Z)V", "", "[F", "u", "()[F", "tickFractions", "Ln1/z1;", "w", "O", "(I)V", "totalWidth", "i", "v", "N", "totalHeight", "j", "B", "K", "isRtl", "k", "t", "M", "thumbWidth", "s", "L", "thumbHeight", "Ld0/j1;", "Ld0/j1;", "n", "()Ld0/j1;", "setOrientation$material3", "(Ld0/j1;)V", "orientation", "q", "setReverseVerticalDirection$material3", "reverseVerticalDirection", "o", "Ln1/b2;", "A", "F", "isDragging", "p", "gestureEndAction", "J", "rawOffset", "pressOffset", "Ld0/p0;", "dragScope", "Landroidx/compose/foundation/t1;", "Landroidx/compose/foundation/t1;", "scrollMutex", "x", "P", "coercedValueAsFraction", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderState\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 6 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,3223:1\n81#2:3224\n114#2,2:3225\n81#2:3249\n114#2,2:3250\n81#2:3252\n114#2,2:3253\n1#3:3227\n78#4:3228\n111#4,2:3229\n78#4:3231\n111#4,2:3232\n78#4:3234\n111#4,2:3235\n78#4:3237\n111#4,2:3238\n85#5:3240\n117#5,2:3241\n69#6:3243\n65#6:3246\n70#7:3244\n60#7:3247\n22#8:3245\n22#8:3248\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderState\n*L\n2737#1:3224\n2737#1:3225,2\n2842#1:3249\n2842#1:3250,2\n2843#1:3252\n2843#1:3253,2\n2800#1:3228\n2800#1:3229,2\n2801#1:3231\n2801#1:3232,2\n2803#1:3234\n2803#1:3235,2\n2804#1:3237\n2804#1:3238,2\n2817#1:3240\n2817#1:3241,2\n2835#1:3243\n2837#1:3246\n2835#1:3244\n2837#1:3247\n2835#1:3245\n2837#1:3248\n*E\n"})
public final class he implements v0 {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f13606v = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final int steps;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function0<Unit> onValueChangeFinished;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ClosedFloatingPointRange<Float> valueRange;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 valueState;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function1<? super Float, Unit> onValueChange;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean shouldAutoSnap;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final float[] tickFractions;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 totalWidth;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 totalHeight;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isRtl;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 thumbWidth;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final z1 thumbHeight;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j1 orientation;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private boolean reverseVerticalDirection;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final b2 isDragging;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<Unit> gestureEndAction;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 rawOffset;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final y1 pressOffset;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p0 dragScope;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final t1 scrollMutex;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SliderState$drag$2", f = "Slider.kt", i = {}, l = {2766}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f13627o;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ r1 f13629q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ Function2<p0, Continuation<? super Unit>, Object> f13630r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(r1 r1Var, Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13629q = r1Var;
            this.f13630r = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return he.this.new b(this.f13629q, this.f13630r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13627o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                he.this.F(true);
                t1 t1Var = he.this.scrollMutex;
                p0 p0Var = he.this.dragScope;
                r1 r1Var = this.f13629q;
                Function2<p0, Continuation<? super Unit>, Object> function2 = this.f13630r;
                this.f13627o = 1;
                if (t1Var.f(p0Var, r1Var, function2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            he.this.F(false);
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"i1/he$c", "Ld0/p0;", "", "pixels", "", "a", "(F)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements p0 {
        c() {
        }

        @Override // p001d0.p0
        public void a(float pixels) {
            he.this.h(pixels);
        }
    }

    public he() {
        this(0.0f, 0, null, null, 15, null);
    }

    private final float D(float minPx, float maxPx, float userValue) {
        return de.y(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), userValue, minPx, maxPx);
    }

    private final float E(float minPx, float maxPx, float offset) {
        return de.y(minPx, maxPx, offset, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void F(boolean z5) {
        this.isDragging.setValue(Boolean.valueOf(z5));
    }

    private final void I(float f6) {
        this.pressOffset.n(f6);
    }

    private final void J(float f6) {
        this.rawOffset.n(f6);
    }

    private final void N(int i6) {
        this.totalHeight.f(i6);
    }

    private final void O(int i6) {
        this.totalWidth.f(i6);
    }

    private final void Q(float f6) {
        this.valueState.n(f6);
    }

    private final float g(float newVal) {
        return de.E(RangesKt.coerceIn(newVal, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()), this.tickFractions, ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(he heVar) {
        Function0<Unit> function0;
        if (!heVar.A() && (function0 = heVar.onValueChangeFinished) != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    private final float o() {
        return this.pressOffset.a();
    }

    private final float p() {
        return this.rawOffset.a();
    }

    private final int v() {
        return this.totalHeight.c();
    }

    private final int w() {
        return this.totalWidth.c();
    }

    private final float z() {
        return this.valueState.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A() {
        return ((Boolean) this.isDragging.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public final boolean getIsRtl() {
        return this.isRtl;
    }

    public final void C(long pos) {
        float fIntBitsToFloat;
        float fW;
        float fIntBitsToFloat2;
        if (this.orientation == j1.Vertical) {
            if (this.reverseVerticalDirection) {
                fW = v();
                fIntBitsToFloat2 = Float.intBitsToFloat((int) (pos & 4294967295L));
                fIntBitsToFloat = fW - fIntBitsToFloat2;
            } else {
                fIntBitsToFloat = Float.intBitsToFloat((int) (pos & 4294967295L));
            }
        } else if (this.isRtl) {
            fW = w();
            fIntBitsToFloat2 = Float.intBitsToFloat((int) (pos >> 32));
            fIntBitsToFloat = fW - fIntBitsToFloat2;
        } else {
            fIntBitsToFloat = Float.intBitsToFloat((int) (pos >> 32));
        }
        I(fIntBitsToFloat - p());
    }

    public final void G(@Nullable Function1<? super Float, Unit> function1) {
        this.onValueChange = function1;
    }

    public final void H(@Nullable Function0<Unit> function0) {
        this.onValueChangeFinished = function0;
    }

    public final void K(boolean z5) {
        this.isRtl = z5;
    }

    public final void L(int i6) {
        this.thumbHeight.f(i6);
    }

    public final void M(int i6) {
        this.thumbWidth.f(i6);
    }

    public final void P(float f6) {
        if (this.shouldAutoSnap) {
            f6 = g(f6);
        }
        Q(f6);
    }

    public final void R(int newTotalWidth, int newTotalHeight) {
        O(newTotalWidth);
        N(newTotalHeight);
    }

    @Override // p001d0.v0
    @Nullable
    public Object b(@NotNull r1 r1Var, @NotNull Function2<? super p0, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        Object objG = q0.g(new b(r1Var, function2, null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    public void h(float delta) {
        float fMax;
        float fMin;
        if (this.orientation == j1.Vertical) {
            fMax = Math.max(v() - (s() / 2.0f), 0.0f);
            fMin = Math.min(s() / 2.0f, fMax);
        } else {
            fMax = Math.max(w() - (t() / 2.0f), 0.0f);
            fMin = Math.min(t() / 2.0f, fMax);
        }
        J(p() + delta + o());
        I(0.0f);
        float fE = E(fMin, fMax, de.E(p(), this.tickFractions, fMin, fMax));
        if (fE == x()) {
            return;
        }
        Function1<? super Float, Unit> function1 = this.onValueChange;
        if (function1 == null) {
            P(fE);
        } else if (function1 != null) {
            function1.invoke(Float.valueOf(fE));
        }
    }

    public final float j() {
        return de.u(((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue(), RangesKt.coerceIn(x(), ((Number) this.valueRange.getStart()).floatValue(), ((Number) this.valueRange.getEndInclusive()).floatValue()));
    }

    @NotNull
    public final Function0<Unit> k() {
        return this.gestureEndAction;
    }

    @Nullable
    public final Function1<Float, Unit> l() {
        return this.onValueChange;
    }

    @Nullable
    public final Function0<Unit> m() {
        return this.onValueChangeFinished;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final j1 getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final boolean getReverseVerticalDirection() {
        return this.reverseVerticalDirection;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getSteps() {
        return this.steps;
    }

    public final int s() {
        return this.thumbHeight.c();
    }

    public final int t() {
        return this.thumbWidth.c();
    }

    @NotNull
    /* JADX INFO: renamed from: u, reason: from getter */
    public final float[] getTickFractions() {
        return this.tickFractions;
    }

    public final float x() {
        return z();
    }

    @NotNull
    public final ClosedFloatingPointRange<Float> y() {
        return this.valueRange;
    }

    public he(float f6, int i6, @Nullable Function0<Unit> function0, @NotNull ClosedFloatingPointRange<Float> closedFloatingPointRange) {
        this.steps = i6;
        this.onValueChangeFinished = function0;
        this.valueRange = closedFloatingPointRange;
        this.valueState = r2.a(f6);
        this.shouldAutoSnap = true;
        this.tickFractions = de.F(i6);
        this.totalWidth = e4.a(0);
        this.totalHeight = e4.a(0);
        this.thumbWidth = e4.a(0);
        this.thumbHeight = e4.a(0);
        this.orientation = j1.Horizontal;
        this.isDragging = q4.d(Boolean.FALSE, null, 2, null);
        this.gestureEndAction = new Function0() { // from class: i1.ge
            public final Object invoke() {
                return he.i(this.f13489a);
            }
        };
        this.rawOffset = r2.a(D(0.0f, 0.0f, f6));
        this.pressOffset = r2.a(0.0f);
        this.dragScope = new c();
        this.scrollMutex = new t1();
    }

    public /* synthetic */ he(float f6, int i6, Function0 function0, ClosedFloatingPointRange closedFloatingPointRange, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? 0.0f : f6, (i7 & 2) != 0 ? 0 : i6, (i7 & 4) != 0 ? null : function0, (i7 & 8) != 0 ? RangesKt.rangeTo(0.0f, 1.0f) : closedFloatingPointRange);
    }
}
