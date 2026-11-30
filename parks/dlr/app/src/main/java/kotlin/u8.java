package kotlin;

import a0.v2;
import androidx.compose.foundation.h1;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.g1;
import f0.j;
import f0.l;
import f0.m;
import f0.o;
import h2.e;
import j2.f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p008n1.b2;
import p008n1.b3;
import p008n1.i0;
import p008n1.i4;
import p008n1.j4;
import p008n1.q4;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import x2.d0;
import x3.d;
import x3.h;
import x3.n;
import x3.t;
import z2.g;
import zm0.i;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000e\u001aW\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001aA\u0010\u0013\u001a\u00020\u0003*\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\t\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a+\u0010\u001a\u001a\u00020\u0003*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\"\u001a\u0010!\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u001a\u0010$\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b#\u0010 \"\u001a\u0010'\u001a\u00020\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b&\u0010 \"\u0014\u0010)\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001e\"\u0014\u0010+\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010\u001e\"\u0014\u0010-\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010\u001e\"\u0014\u0010/\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001e\"\u0014\u00101\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010\u001e\"\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u0010028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00103\"\u0014\u00106\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u001e\"\u0014\u00108\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u001e\"\u0014\u0010:\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u001e¨\u0006@²\u0006\u000e\u0010;\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002²\u0006\u001a\u0010<\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u00020\u00008\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010>\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010?\u001a\u00020\u00168\nX\u008a\u0084\u0002"}, d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/e;", "modifier", "enabled", "Lf0/m;", "interactionSource", "Lc1/j8;", "colors", "i", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;ZLf0/m;Lc1/j8;Ln1/m;II)V", "Landroidx/compose/foundation/layout/v;", "Lkotlin/Function0;", "", "thumbValue", "Lf0/k;", "s", "(Landroidx/compose/foundation/layout/v;ZZLc1/j8;Lkotlin/jvm/functions/Function0;Lf0/k;Ln1/m;I)V", "Lj2/f;", "Landroidx/compose/ui/graphics/i0;", "trackColor", "trackWidth", "strokeWidth", "D", "(Lj2/f;JFF)V", "Lx3/h;", "a", "F", "getTrackWidth", "()F", "TrackWidth", "b", "getTrackStrokeWidth", "TrackStrokeWidth", "c", "getThumbDiameter", "ThumbDiameter", "d", "ThumbRippleRadius", "e", "DefaultSwitchPadding", "f", "SwitchWidth", "g", "SwitchHeight", "h", "ThumbPathLength", "La0/v2;", "La0/v2;", "AnimationSpec", "j", "ThumbDefaultElevation", "k", "ThumbPressedElevation", "l", "SwitchVelocityThreshold", "forceAnimationCheck", "currentOnCheckedChange", "currentChecked", "thumbColor", "resolvedThumbColor", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material/SwitchKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 16 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,422:1\n1282#2,6:423\n1282#2,6:431\n1282#2,6:438\n1282#2,6:444\n1282#2,6:450\n1282#2,6:494\n1282#2,6:504\n1282#2,6:510\n1282#2,6:516\n1282#2,6:525\n75#3:429\n75#3:437\n75#3:456\n75#3:522\n75#3:523\n1#4:430\n70#5:457\n67#5,9:458\n77#5:503\n79#6,6:467\n86#6,3:482\n89#6,2:491\n93#6:502\n347#7,9:473\n356#7:493\n357#7,2:500\n4206#8,6:485\n49#9:524\n52#9:560\n69#10:531\n69#10:538\n70#11:532\n53#11,3:535\n70#11:539\n53#11,3:542\n80#11:554\n22#12:533\n22#12:540\n30#13:534\n30#13:541\n85#14:545\n117#14,2:546\n85#14:548\n85#14:549\n85#14:550\n85#14:551\n85#14:552\n32#15:553\n113#16:555\n113#16:556\n113#16:557\n113#16:558\n113#16:559\n113#16:561\n113#16:562\n113#16:563\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material/SwitchKt\n*L\n102#1:423,6\n109#1:431,6\n112#1:438,6\n127#1:444,6\n136#1:450,6\n182#1:494,6\n221#1:504,6\n223#1:510,6\n244#1:516,6\n260#1:525,6\n104#1:429\n110#1:437\n141#1:456\n248#1:522\n249#1:523\n156#1:457\n156#1:458,9\n156#1:503\n156#1:467,6\n156#1:482,3\n156#1:491,2\n156#1:502\n156#1:473,9\n156#1:493\n156#1:500,2\n156#1:485,6\n249#1:524\n291#1:560\n275#1:531\n276#1:538\n275#1:532\n275#1:535,3\n276#1:539\n276#1:542,3\n260#1:554\n275#1:533\n276#1:540\n275#1:534\n276#1:541\n109#1:545\n109#1:546,2\n125#1:548\n126#1:549\n243#1:550\n247#1:551\n251#1:552\n260#1:553\n282#1:555\n283#1:556\n284#1:557\n286#1:558\n288#1:559\n295#1:561\n296#1:562\n421#1:563\n*E\n"})
public final class u8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f9901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f9902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f9903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f9904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f9905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f9906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f9907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f9908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final v2<Float> f9909i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f9910j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f9911k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f9912l;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.SwitchKt$Switch$1$1", f = "Switch.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f9913o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p<Boolean> f9914p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ v4<Boolean> f9915q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ v4<Function1<Boolean, Unit>> f9916r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ b2<Boolean> f9917s;

        /* JADX INFO: renamed from: c1.u8$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "newValue", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material.SwitchKt$Switch$1$1$2", f = "Switch.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C0128a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f9918o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            /* synthetic */ boolean f9919p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ v4<Boolean> f9920q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ v4<Function1<Boolean, Unit>> f9921r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ b2<Boolean> f9922s;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0128a(v4<Boolean> v4Var, v4<? extends Function1<? super Boolean, Unit>> v4Var2, b2<Boolean> b2Var, Continuation<? super C0128a> continuation) {
                super(2, continuation);
                this.f9920q = v4Var;
                this.f9921r = v4Var2;
                this.f9922s = b2Var;
            }

            public final Object a(boolean z5, Continuation<? super Unit> continuation) {
                return create(Boolean.valueOf(z5), continuation).invokeSuspend(Unit.INSTANCE);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0128a c0128a = new C0128a(this.f9920q, this.f9921r, this.f9922s, continuation);
                c0128a.f9919p = ((Boolean) obj).booleanValue();
                return c0128a;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f9918o != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                boolean z5 = this.f9919p;
                if (u8.k(this.f9920q) != z5) {
                    Function1 function1J = u8.j(this.f9921r);
                    if (function1J != null) {
                        function1J.invoke(Boxing.boxBoolean(z5));
                    }
                    b2<Boolean> b2Var = this.f9922s;
                    u8.o(b2Var, !u8.n(b2Var));
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(p<Boolean> pVar, v4<Boolean> v4Var, v4<? extends Function1<? super Boolean, Unit>> v4Var2, b2<Boolean> b2Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f9914p = pVar;
            this.f9915q = v4Var;
            this.f9916r = v4Var2;
            this.f9917s = b2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean c(p pVar) {
            return ((Boolean) pVar.v()).booleanValue();
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f9914p, this.f9915q, this.f9916r, this.f9917s, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9913o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                final p<Boolean> pVar = this.f9914p;
                i iVarP = j4.p(new Function0() { // from class: c1.t8
                    public final Object invoke() {
                        return Boolean.valueOf(u8.a.c(pVar));
                    }
                });
                C0128a c0128a = new C0128a(this.f9915q, this.f9916r, this.f9917s, null);
                this.f9913o = 1;
                if (k.l(iVarP, c0128a, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.SwitchKt$Switch$2$1", f = "Switch.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f9923o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ boolean f9924p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p<Boolean> f9925q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(boolean z5, p<Boolean> pVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9924p = z5;
            this.f9925q = pVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f9924p, this.f9925q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9923o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f9924p != this.f9925q.v().booleanValue()) {
                    p<Boolean> pVar = this.f9925q;
                    Boolean boolBoxBoolean = Boxing.boxBoolean(this.f9924p);
                    this.f9923o = 1;
                    if (androidx.compose.material.a.g(pVar, boolBoxBoolean, 0.0f, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material.SwitchKt$SwitchImpl$1$1", f = "Switch.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f9926o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ f0.k f9927p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f9928q;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f9929a;

            a(SnapshotStateList<j> snapshotStateList) {
                this.f9929a = snapshotStateList;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof o.b) {
                    this.f9929a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f9929a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f9929a.remove(((o.a) jVar).getPress());
                } else if (jVar instanceof f0.b) {
                    this.f9929a.add(jVar);
                } else if (jVar instanceof f0.c) {
                    this.f9929a.remove(((f0.c) jVar).getStart());
                } else if (jVar instanceof f0.a) {
                    this.f9929a.remove(((f0.a) jVar).getStart());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(f0.k kVar, SnapshotStateList<j> snapshotStateList, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9927p = kVar;
            this.f9928q = snapshotStateList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f9927p, this.f9928q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f9926o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i<j> iVarC = this.f9927p.c();
                a aVar = new a(this.f9928q);
                this.f9926o = 1;
                if (iVarC.collect(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        float fH = h.h(34);
        f9901a = fH;
        f9902b = h.h(14);
        float fH2 = h.h(20);
        f9903c = fH2;
        f9904d = h.h(24);
        f9905e = h.h(2);
        f9906f = fH;
        f9907g = fH2;
        f9908h = h.h(fH - fH2);
        f9909i = new v2<>(100, 0, null, 6, null);
        f9910j = h.h(1);
        f9911k = h.h(6);
        f9912l = h.h(125);
    }

    private static final void D(f fVar, long j6, float f6, float f7) {
        float f8 = f7 / 2;
        f.g2(fVar, j6, e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f8) << 32)), e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f6 - f8) << 32)), f7, z1.INSTANCE.b(), null, 0.0f, null, 0, 480, null);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0156  */
    /* JADX WARN: Code duplicated, block: B:102:0x0168  */
    /* JADX WARN: Code duplicated, block: B:104:0x0176  */
    /* JADX WARN: Code duplicated, block: B:107:0x019d  */
    /* JADX WARN: Code duplicated, block: B:110:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:112:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:115:0x0227  */
    /* JADX WARN: Code duplicated, block: B:117:0x022d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0258  */
    /* JADX WARN: Code duplicated, block: B:123:0x025b  */
    /* JADX WARN: Code duplicated, block: B:126:0x0268  */
    /* JADX WARN: Code duplicated, block: B:130:0x0271  */
    /* JADX WARN: Code duplicated, block: B:133:0x028b  */
    /* JADX WARN: Code duplicated, block: B:134:0x028e  */
    /* JADX WARN: Code duplicated, block: B:136:0x0292  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:139:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:140:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:143:0x02d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:149:0x0323  */
    /* JADX WARN: Code duplicated, block: B:152:0x032f  */
    /* JADX WARN: Code duplicated, block: B:153:0x0333  */
    /* JADX WARN: Code duplicated, block: B:156:0x0354  */
    /* JADX WARN: Code duplicated, block: B:158:0x0362  */
    /* JADX WARN: Code duplicated, block: B:161:0x038e  */
    /* JADX WARN: Code duplicated, block: B:163:0x0394  */
    /* JADX WARN: Code duplicated, block: B:166:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:168:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:171:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:47:0x0078  */
    /* JADX WARN: Code duplicated, block: B:49:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0081  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:58:0x0094  */
    /* JADX WARN: Code duplicated, block: B:60:0x0098  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ee A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:94:0x0105  */
    /* JADX WARN: Code duplicated, block: B:95:0x0140  */
    /* JADX WARN: Code duplicated, block: B:98:0x014e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean, int] */
    public static final void i(final boolean z5, @Nullable final Function1<? super Boolean, Unit> function1, @Nullable androidx.compose.ui.e eVar, boolean z6, @Nullable m mVar, @Nullable j8 j8Var, @Nullable p008n1.m mVar2, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        boolean z7;
        int i10;
        int i11;
        m mVar3;
        int i12;
        j8 j8Var2;
        int i13;
        boolean z8;
        p008n1.m mVar4;
        final androidx.compose.ui.e eVar3;
        final boolean z9;
        final m mVar5;
        final j8 j8Var3;
        w3 w3VarC;
        i4 i4Var;
        androidx.compose.ui.e eVar4;
        boolean z10;
        m mVar6;
        int i14;
        m mVar7;
        final float fT1;
        Object objN;
        p008n1.m.Companion companion;
        b2 b2Var;
        final float fT2;
        boolean zU;
        Object objN2;
        p pVar;
        v4 v4VarO;
        int i15;
        v4 v4VarO2;
        boolean zChanged;
        Object objN3;
        p pVar2;
        boolean z11;
        boolean zChanged2;
        Object objN4;
        Object obj;
        boolean z12;
        m mVar8;
        ?? r10;
        int i16;
        androidx.compose.ui.e eVarA;
        androidx.compose.ui.e eVarE;
        boolean z13;
        final p pVar3;
        int iA;
        Function0<g> function0A;
        p008n1.m mVarA;
        Function2<g, Integer, Unit> function2B;
        boolean zChanged3;
        Object objN5;
        Object objN6;
        p008n1.m mVarA2 = mVar2.A(25866825);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.t(z5) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA2.P(function1) ? 32 : 16;
        }
        int i17 = i7 & 4;
        if (i17 == 0) {
            if ((i6 & 384) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    z7 = z6;
                    if (mVarA2.t(z7)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        mVar3 = mVar;
                        if (mVarA2.changed(mVar3)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    if ((196608 & i6) == 0) {
                        if ((i7 & 32) == 0) {
                            j8Var2 = j8Var;
                            int i18 = mVarA2.changed(j8Var2) ? 131072 : 65536;
                            i8 |= i18;
                        } else {
                            j8Var2 = j8Var;
                        }
                        i8 |= i18;
                    } else {
                        j8Var2 = j8Var;
                    }
                    i13 = i8;
                    if ((74899 & i8) != 74898) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (mVarA2.e(z8, i13 & 1)) {
                        mVarA2.Q();
                        i4Var = null;
                        if ((i6 & 1) != 0 || mVarA2.p()) {
                            if (i17 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i9 != 0) {
                                z10 = true;
                            } else {
                                z10 = z7;
                            }
                            if (i11 != 0) {
                                mVar6 = null;
                            } else {
                                mVar6 = mVar3;
                            }
                            if ((i7 & 32) != 0) {
                                i4Var = null;
                                j8 j8VarA = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                                mVarA2 = mVarA2;
                                i14 = i13 & (-458753);
                                z7 = z10;
                                j8Var2 = j8VarA;
                                eVar2 = eVar4;
                            } else {
                                eVar2 = eVar4;
                                z7 = z10;
                                i14 = i13;
                            }
                        } else {
                            mVarA2.n();
                            if ((i7 & 32) != 0) {
                                i14 = i13 & (-458753);
                                mVar6 = mVar3;
                                j8Var2 = j8Var2;
                                i4Var = null;
                            } else {
                                mVar6 = mVar3;
                                i14 = i13;
                            }
                        }
                        mVarA2.H();
                        if (w.P()) {
                            w.Y(25866825, i14, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                        }
                        if (mVar6 == null) {
                            mVarA2.s(1799821714);
                            objN6 = mVarA2.N();
                            if (objN6 == p008n1.m.INSTANCE.a()) {
                                objN6 = l.a();
                                mVarA2.G(objN6);
                            }
                            mVarA2.q();
                            mVar7 = (m) objN6;
                        } else {
                            mVarA2.s(-911773211);
                            mVarA2.q();
                            mVar7 = mVar6;
                        }
                        fT1 = ((d) mVarA2.l(g1.f())).T1(f9908h);
                        objN = mVarA2.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = q4.d(Boolean.FALSE, i4Var, 2, i4Var);
                            mVarA2.G(objN);
                        }
                        b2Var = (b2) objN;
                        fT2 = ((d) mVarA2.l(g1.f())).T1(f9912l);
                        zU = mVarA2.u(fT1) | mVarA2.u(fT2);
                        objN2 = mVarA2.N();
                        if (zU || objN2 == companion.a()) {
                            final float f6 = 0.0f;
                            objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                                public final Object invoke(Object obj2) {
                                    return u8.p(f6, fT1, (j1) obj2);
                                }
                            }), new Function1() { // from class: c1.m8
                                public final Object invoke(Object obj2) {
                                    return Float.valueOf(u8.q(((Float) obj2).floatValue()));
                                }
                            }, new Function0() { // from class: c1.n8
                                public final Object invoke() {
                                    return Float.valueOf(u8.r(fT2));
                                }
                            }, f9909i, null, 32, null);
                            mVarA2.G(objN2);
                        }
                        pVar = (p) objN2;
                        int i19 = i14 >> 3;
                        v4VarO = j4.o(function1, mVarA2, i19 & 14);
                        i15 = i14 & 14;
                        v4VarO2 = j4.o(Boolean.valueOf(z5), mVarA2, i15);
                        zChanged = mVarA2.changed(pVar) | mVarA2.changed(v4VarO2) | mVarA2.changed(v4VarO);
                        objN3 = mVarA2.N();
                        if (!zChanged || objN3 == companion.a()) {
                            a aVar = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                            pVar2 = pVar;
                            mVarA2.G(aVar);
                            objN3 = aVar;
                        } else {
                            pVar2 = pVar;
                        }
                        p008n1.Function0.g(pVar2, (Function2) objN3, mVarA2, 0);
                        Boolean boolValueOf = Boolean.valueOf(z5);
                        Boolean boolValueOf2 = Boolean.valueOf(n(b2Var));
                        if (i15 == 4) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zChanged2 = z11 | mVarA2.changed(pVar2);
                        objN4 = mVarA2.N();
                        if (!zChanged2 || objN4 == companion.a()) {
                            obj = null;
                            objN4 = new b(z5, pVar2, null);
                            mVarA2.G(objN4);
                        } else {
                            obj = null;
                        }
                        p008n1.Function0.f(boolValueOf, boolValueOf2, (Function2) objN4, mVarA2, i15);
                        if (mVarA2.l(g1.l()) == t.Rtl) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (function1 != null) {
                            z9 = z7;
                            mVar8 = mVar7;
                            r10 = 0;
                            i16 = 2;
                            eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.INSTANCE, z5, mVar8, null, z9, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                        } else {
                            z9 = z7;
                            mVar8 = mVar7;
                            r10 = 0;
                            i16 = 2;
                            eVarA = androidx.compose.ui.e.INSTANCE;
                        }
                        if (function1 != null) {
                            eVarE = w3.e(androidx.compose.ui.e.INSTANCE);
                        } else {
                            eVarE = androidx.compose.ui.e.INSTANCE;
                        }
                        androidx.compose.ui.e eVarThen = eVar2.then(eVarE).then(eVarA);
                        j1 j1Var = j1.Horizontal;
                        if (z9 || function1 == null) {
                            z13 = r10;
                        } else {
                            z13 = 1;
                        }
                        int i20 = i16;
                        Object obj2 = obj;
                        androidx.compose.ui.e eVarD = androidx.compose.material.a.d(eVarThen, pVar2, j1Var, z13, z12, mVar8, false);
                        pVar3 = pVar2;
                        b2.e.Companion companion2 = b2.e.INSTANCE;
                        androidx.compose.ui.e eVarN = i3.n(p2.n(i3.C(eVarD, companion2.e(), r10, i20, obj2), f9905e), f9906f, f9907g);
                        d0 d0VarI = q.i(companion2.o(), r10);
                        iA = p008n1.h.a(mVarA2, r10);
                        i0 i0VarF = mVarA2.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarN);
                        g.Companion companion3 = g.INSTANCE;
                        function0A = companion3.a();
                        if (mVarA2.B() == null) {
                            p008n1.h.d();
                        }
                        mVarA2.k();
                        if (mVarA2.getInserting()) {
                            mVarA2.T(function0A);
                        } else {
                            mVarA2.g();
                        }
                        mVarA = z4.a(mVarA2);
                        m mVar9 = mVar8;
                        z4.b(mVarA, d0VarI, companion3.e());
                        z4.b(mVarA, i0VarF, companion3.g());
                        function2B = companion3.b();
                        if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE2, companion3.f());
                        androidx.compose.ui.e eVar5 = eVar2;
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                        boolean zBooleanValue = ((Boolean) pVar3.A()).booleanValue();
                        zChanged3 = mVarA2.changed(pVar3);
                        objN5 = mVarA2.N();
                        if (zChanged3 || objN5 == companion.a()) {
                            objN5 = new Function0() { // from class: c1.o8
                                public final Object invoke() {
                                    return Float.valueOf(u8.l(pVar3));
                                }
                            };
                            mVarA2.G(objN5);
                        }
                        s(wVar, zBooleanValue, z9, j8Var2, (Function0) objN5, mVar9, mVarA2, (i19 & 896) | 6 | ((i14 >> 6) & 7168));
                        mVar4 = mVarA2;
                        mVar4.i();
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar5;
                        j8Var3 = j8Var2;
                        mVar5 = mVar6;
                    } else {
                        mVar4 = mVarA2;
                        mVar4.n();
                        eVar3 = eVar2;
                        z9 = z7;
                        mVar5 = mVar3;
                        j8Var3 = j8Var2;
                    }
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: c1.p8
                            public final Object invoke(Object obj3, Object obj4) {
                                return u8.m(z5, function1, eVar3, z9, mVar5, j8Var3, i6, i7, (p008n1.m) obj3, ((Integer) obj4).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                mVar3 = mVar;
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j8Var2 = j8Var;
                        if (mVarA2.changed(j8Var2)) {
                        }
                        i8 |= i18;
                    } else {
                        j8Var2 = j8Var;
                    }
                    i8 |= i18;
                } else {
                    j8Var2 = j8Var;
                }
                i13 = i8;
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (mVarA2.e(z8, i13 & 1)) {
                    mVarA2.Q();
                    i4Var = null;
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 32) != 0) {
                            i4Var = null;
                            j8 j8VarA2 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVarA2 = mVarA2;
                            i14 = i13 & (-458753);
                            z7 = z10;
                            j8Var2 = j8VarA2;
                            eVar2 = eVar4;
                        } else {
                            eVar2 = eVar4;
                            z7 = z10;
                            i14 = i13;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 32) != 0) {
                            i4Var = null;
                            j8 j8VarA3 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVarA2 = mVarA2;
                            i14 = i13 & (-458753);
                            z7 = z10;
                            j8Var2 = j8VarA3;
                            eVar2 = eVar4;
                        } else {
                            eVar2 = eVar4;
                            z7 = z10;
                            i14 = i13;
                        }
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(25866825, i14, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                    }
                    if (mVar6 == null) {
                        mVarA2.s(1799821714);
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = l.a();
                            mVarA2.G(objN6);
                        }
                        mVarA2.q();
                        mVar7 = (m) objN6;
                    } else {
                        mVarA2.s(-911773211);
                        mVarA2.q();
                        mVar7 = mVar6;
                    }
                    fT1 = ((d) mVarA2.l(g1.f())).T1(f9908h);
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(Boolean.FALSE, i4Var, 2, i4Var);
                        mVarA2.G(objN);
                    }
                    b2Var = (b2) objN;
                    fT2 = ((d) mVarA2.l(g1.f())).T1(f9912l);
                    zU = mVarA2.u(fT1) | mVarA2.u(fT2);
                    objN2 = mVarA2.N();
                    if (zU) {
                        final float f7 = 0.0f;
                        objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                            public final Object invoke(Object obj3) {
                                return u8.p(f7, fT1, (j1) obj3);
                            }
                        }), new Function1() { // from class: c1.m8
                            public final Object invoke(Object obj3) {
                                return Float.valueOf(u8.q(((Float) obj3).floatValue()));
                            }
                        }, new Function0() { // from class: c1.n8
                            public final Object invoke() {
                                return Float.valueOf(u8.r(fT2));
                            }
                        }, f9909i, null, 32, null);
                        mVarA2.G(objN2);
                    } else {
                        final float f8 = 0.0f;
                        objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                            public final Object invoke(Object obj3) {
                                return u8.p(f8, fT1, (j1) obj3);
                            }
                        }), new Function1() { // from class: c1.m8
                            public final Object invoke(Object obj3) {
                                return Float.valueOf(u8.q(((Float) obj3).floatValue()));
                            }
                        }, new Function0() { // from class: c1.n8
                            public final Object invoke() {
                                return Float.valueOf(u8.r(fT2));
                            }
                        }, f9909i, null, 32, null);
                        mVarA2.G(objN2);
                    }
                    pVar = (p) objN2;
                    int i110 = i14 >> 3;
                    v4VarO = j4.o(function1, mVarA2, i110 & 14);
                    i15 = i14 & 14;
                    v4VarO2 = j4.o(Boolean.valueOf(z5), mVarA2, i15);
                    zChanged = mVarA2.changed(pVar) | mVarA2.changed(v4VarO2) | mVarA2.changed(v4VarO);
                    objN3 = mVarA2.N();
                    if (zChanged) {
                        a aVar2 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                        pVar2 = pVar;
                        mVarA2.G(aVar2);
                        objN3 = aVar2;
                    } else {
                        a aVar3 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                        pVar2 = pVar;
                        mVarA2.G(aVar3);
                        objN3 = aVar3;
                    }
                    p008n1.Function0.g(pVar2, (Function2) objN3, mVarA2, 0);
                    Boolean boolValueOf3 = Boolean.valueOf(z5);
                    Boolean boolValueOf4 = Boolean.valueOf(n(b2Var));
                    if (i15 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged2 = z11 | mVarA2.changed(pVar2);
                    objN4 = mVarA2.N();
                    if (zChanged2) {
                        obj = null;
                        objN4 = new b(z5, pVar2, null);
                        mVarA2.G(objN4);
                    } else {
                        obj = null;
                        objN4 = new b(z5, pVar2, null);
                        mVarA2.G(objN4);
                    }
                    p008n1.Function0.f(boolValueOf3, boolValueOf4, (Function2) objN4, mVarA2, i15);
                    if (mVarA2.l(g1.l()) == t.Rtl) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (function1 != null) {
                        z9 = z7;
                        mVar8 = mVar7;
                        r10 = 0;
                        i16 = 2;
                        eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.INSTANCE, z5, mVar8, null, z9, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                    } else {
                        z9 = z7;
                        mVar8 = mVar7;
                        r10 = 0;
                        i16 = 2;
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    if (function1 != null) {
                        eVarE = w3.e(androidx.compose.ui.e.INSTANCE);
                    } else {
                        eVarE = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarThen2 = eVar2.then(eVarE).then(eVarA);
                    j1 j1Var2 = j1.Horizontal;
                    if (z9) {
                        z13 = r10;
                    } else {
                        z13 = r10;
                    }
                    int i21 = i16;
                    Object obj3 = obj;
                    androidx.compose.ui.e eVarD2 = androidx.compose.material.a.d(eVarThen2, pVar2, j1Var2, z13, z12, mVar8, false);
                    pVar3 = pVar2;
                    b2.e.Companion companion4 = b2.e.INSTANCE;
                    androidx.compose.ui.e eVarN2 = i3.n(p2.n(i3.C(eVarD2, companion4.e(), r10, i21, obj3), f9905e), f9906f, f9907g);
                    d0 d0VarI2 = q.i(companion4.o(), r10);
                    iA = p008n1.h.a(mVarA2, r10);
                    i0 i0VarF2 = mVarA2.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarN2);
                    g.Companion companion5 = g.INSTANCE;
                    function0A = companion5.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    m mVar10 = mVar8;
                    z4.b(mVarA, d0VarI2, companion5.e());
                    z4.b(mVarA, i0VarF2, companion5.g());
                    function2B = companion5.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE3, companion5.f());
                    androidx.compose.ui.e eVar6 = eVar2;
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                    boolean zBooleanValue2 = ((Boolean) pVar3.A()).booleanValue();
                    zChanged3 = mVarA2.changed(pVar3);
                    objN5 = mVarA2.N();
                    if (zChanged3) {
                        objN5 = new Function0() { // from class: c1.o8
                            public final Object invoke() {
                                return Float.valueOf(u8.l(pVar3));
                            }
                        };
                        mVarA2.G(objN5);
                    } else {
                        objN5 = new Function0() { // from class: c1.o8
                            public final Object invoke() {
                                return Float.valueOf(u8.l(pVar3));
                            }
                        };
                        mVarA2.G(objN5);
                    }
                    s(wVar2, zBooleanValue2, z9, j8Var2, (Function0) objN5, mVar10, mVarA2, (i110 & 896) | 6 | ((i14 >> 6) & 7168));
                    mVar4 = mVarA2;
                    mVar4.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar6;
                    j8Var3 = j8Var2;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA2;
                    mVar4.n();
                    eVar3 = eVar2;
                    z9 = z7;
                    mVar5 = mVar3;
                    j8Var3 = j8Var2;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.p8
                        public final Object invoke(Object obj4, Object obj5) {
                            return u8.m(z5, function1, eVar3, z9, mVar5, j8Var3, i6, i7, (p008n1.m) obj4, ((Integer) obj5).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z7 = z6;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA2.changed(mVar3)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j8Var2 = j8Var;
                        if (mVarA2.changed(j8Var2)) {
                        }
                        i8 |= i18;
                    } else {
                        j8Var2 = j8Var;
                    }
                    i8 |= i18;
                } else {
                    j8Var2 = j8Var;
                }
                i13 = i8;
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (mVarA2.e(z8, i13 & 1)) {
                    mVarA2.Q();
                    i4Var = null;
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 32) != 0) {
                            i4Var = null;
                            j8 j8VarA4 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVarA2 = mVarA2;
                            i14 = i13 & (-458753);
                            z7 = z10;
                            j8Var2 = j8VarA4;
                            eVar2 = eVar4;
                        } else {
                            eVar2 = eVar4;
                            z7 = z10;
                            i14 = i13;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 32) != 0) {
                            i4Var = null;
                            j8 j8VarA5 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVarA2 = mVarA2;
                            i14 = i13 & (-458753);
                            z7 = z10;
                            j8Var2 = j8VarA5;
                            eVar2 = eVar4;
                        } else {
                            eVar2 = eVar4;
                            z7 = z10;
                            i14 = i13;
                        }
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(25866825, i14, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                    }
                    if (mVar6 == null) {
                        mVarA2.s(1799821714);
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = l.a();
                            mVarA2.G(objN6);
                        }
                        mVarA2.q();
                        mVar7 = (m) objN6;
                    } else {
                        mVarA2.s(-911773211);
                        mVarA2.q();
                        mVar7 = mVar6;
                    }
                    fT1 = ((d) mVarA2.l(g1.f())).T1(f9908h);
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(Boolean.FALSE, i4Var, 2, i4Var);
                        mVarA2.G(objN);
                    }
                    b2Var = (b2) objN;
                    fT2 = ((d) mVarA2.l(g1.f())).T1(f9912l);
                    zU = mVarA2.u(fT1) | mVarA2.u(fT2);
                    objN2 = mVarA2.N();
                    if (zU) {
                        final float f9 = 0.0f;
                        objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                            public final Object invoke(Object obj4) {
                                return u8.p(f9, fT1, (j1) obj4);
                            }
                        }), new Function1() { // from class: c1.m8
                            public final Object invoke(Object obj4) {
                                return Float.valueOf(u8.q(((Float) obj4).floatValue()));
                            }
                        }, new Function0() { // from class: c1.n8
                            public final Object invoke() {
                                return Float.valueOf(u8.r(fT2));
                            }
                        }, f9909i, null, 32, null);
                        mVarA2.G(objN2);
                    } else {
                        final float f10 = 0.0f;
                        objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                            public final Object invoke(Object obj4) {
                                return u8.p(f10, fT1, (j1) obj4);
                            }
                        }), new Function1() { // from class: c1.m8
                            public final Object invoke(Object obj4) {
                                return Float.valueOf(u8.q(((Float) obj4).floatValue()));
                            }
                        }, new Function0() { // from class: c1.n8
                            public final Object invoke() {
                                return Float.valueOf(u8.r(fT2));
                            }
                        }, f9909i, null, 32, null);
                        mVarA2.G(objN2);
                    }
                    pVar = (p) objN2;
                    int i111 = i14 >> 3;
                    v4VarO = j4.o(function1, mVarA2, i111 & 14);
                    i15 = i14 & 14;
                    v4VarO2 = j4.o(Boolean.valueOf(z5), mVarA2, i15);
                    zChanged = mVarA2.changed(pVar) | mVarA2.changed(v4VarO2) | mVarA2.changed(v4VarO);
                    objN3 = mVarA2.N();
                    if (zChanged) {
                        a aVar4 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                        pVar2 = pVar;
                        mVarA2.G(aVar4);
                        objN3 = aVar4;
                    } else {
                        a aVar5 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                        pVar2 = pVar;
                        mVarA2.G(aVar5);
                        objN3 = aVar5;
                    }
                    p008n1.Function0.g(pVar2, (Function2) objN3, mVarA2, 0);
                    Boolean boolValueOf5 = Boolean.valueOf(z5);
                    Boolean boolValueOf6 = Boolean.valueOf(n(b2Var));
                    if (i15 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged2 = z11 | mVarA2.changed(pVar2);
                    objN4 = mVarA2.N();
                    if (zChanged2) {
                        obj = null;
                        objN4 = new b(z5, pVar2, null);
                        mVarA2.G(objN4);
                    } else {
                        obj = null;
                        objN4 = new b(z5, pVar2, null);
                        mVarA2.G(objN4);
                    }
                    p008n1.Function0.f(boolValueOf5, boolValueOf6, (Function2) objN4, mVarA2, i15);
                    if (mVarA2.l(g1.l()) == t.Rtl) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (function1 != null) {
                        z9 = z7;
                        mVar8 = mVar7;
                        r10 = 0;
                        i16 = 2;
                        eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.INSTANCE, z5, mVar8, null, z9, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                    } else {
                        z9 = z7;
                        mVar8 = mVar7;
                        r10 = 0;
                        i16 = 2;
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    if (function1 != null) {
                        eVarE = w3.e(androidx.compose.ui.e.INSTANCE);
                    } else {
                        eVarE = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarThen3 = eVar2.then(eVarE).then(eVarA);
                    j1 j1Var3 = j1.Horizontal;
                    if (z9) {
                        z13 = r10;
                    } else {
                        z13 = r10;
                    }
                    int i22 = i16;
                    Object obj4 = obj;
                    androidx.compose.ui.e eVarD3 = androidx.compose.material.a.d(eVarThen3, pVar2, j1Var3, z13, z12, mVar8, false);
                    pVar3 = pVar2;
                    b2.e.Companion companion6 = b2.e.INSTANCE;
                    androidx.compose.ui.e eVarN3 = i3.n(p2.n(i3.C(eVarD3, companion6.e(), r10, i22, obj4), f9905e), f9906f, f9907g);
                    d0 d0VarI3 = q.i(companion6.o(), r10);
                    iA = p008n1.h.a(mVarA2, r10);
                    i0 i0VarF3 = mVarA2.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarN3);
                    g.Companion companion7 = g.INSTANCE;
                    function0A = companion7.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    m mVar11 = mVar8;
                    z4.b(mVarA, d0VarI3, companion7.e());
                    z4.b(mVarA, i0VarF3, companion7.g());
                    function2B = companion7.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE4, companion7.f());
                    androidx.compose.ui.e eVar7 = eVar2;
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
                    boolean zBooleanValue3 = ((Boolean) pVar3.A()).booleanValue();
                    zChanged3 = mVarA2.changed(pVar3);
                    objN5 = mVarA2.N();
                    if (zChanged3) {
                        objN5 = new Function0() { // from class: c1.o8
                            public final Object invoke() {
                                return Float.valueOf(u8.l(pVar3));
                            }
                        };
                        mVarA2.G(objN5);
                    } else {
                        objN5 = new Function0() { // from class: c1.o8
                            public final Object invoke() {
                                return Float.valueOf(u8.l(pVar3));
                            }
                        };
                        mVarA2.G(objN5);
                    }
                    s(wVar3, zBooleanValue3, z9, j8Var2, (Function0) objN5, mVar11, mVarA2, (i111 & 896) | 6 | ((i14 >> 6) & 7168));
                    mVar4 = mVarA2;
                    mVar4.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar7;
                    j8Var3 = j8Var2;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA2;
                    mVar4.n();
                    eVar3 = eVar2;
                    z9 = z7;
                    mVar5 = mVar3;
                    j8Var3 = j8Var2;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.p8
                        public final Object invoke(Object obj5, Object obj6) {
                            return u8.m(z5, function1, eVar3, z9, mVar5, j8Var3, i6, i7, (p008n1.m) obj5, ((Integer) obj6).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j8Var2 = j8Var;
                    if (mVarA2.changed(j8Var2)) {
                    }
                    i8 |= i18;
                } else {
                    j8Var2 = j8Var;
                }
                i8 |= i18;
            } else {
                j8Var2 = j8Var;
            }
            i13 = i8;
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (mVarA2.e(z8, i13 & 1)) {
                mVarA2.Q();
                i4Var = null;
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 32) != 0) {
                        i4Var = null;
                        j8 j8VarA6 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVarA2 = mVarA2;
                        i14 = i13 & (-458753);
                        z7 = z10;
                        j8Var2 = j8VarA6;
                        eVar2 = eVar4;
                    } else {
                        eVar2 = eVar4;
                        z7 = z10;
                        i14 = i13;
                    }
                } else {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 32) != 0) {
                        i4Var = null;
                        j8 j8VarA7 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVarA2 = mVarA2;
                        i14 = i13 & (-458753);
                        z7 = z10;
                        j8Var2 = j8VarA7;
                        eVar2 = eVar4;
                    } else {
                        eVar2 = eVar4;
                        z7 = z10;
                        i14 = i13;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(25866825, i14, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                }
                if (mVar6 == null) {
                    mVarA2.s(1799821714);
                    objN6 = mVarA2.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = l.a();
                        mVarA2.G(objN6);
                    }
                    mVarA2.q();
                    mVar7 = (m) objN6;
                } else {
                    mVarA2.s(-911773211);
                    mVarA2.q();
                    mVar7 = mVar6;
                }
                fT1 = ((d) mVarA2.l(g1.f())).T1(f9908h);
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(Boolean.FALSE, i4Var, 2, i4Var);
                    mVarA2.G(objN);
                }
                b2Var = (b2) objN;
                fT2 = ((d) mVarA2.l(g1.f())).T1(f9912l);
                zU = mVarA2.u(fT1) | mVarA2.u(fT2);
                objN2 = mVarA2.N();
                if (zU) {
                    final float f11 = 0.0f;
                    objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                        public final Object invoke(Object obj5) {
                            return u8.p(f11, fT1, (j1) obj5);
                        }
                    }), new Function1() { // from class: c1.m8
                        public final Object invoke(Object obj5) {
                            return Float.valueOf(u8.q(((Float) obj5).floatValue()));
                        }
                    }, new Function0() { // from class: c1.n8
                        public final Object invoke() {
                            return Float.valueOf(u8.r(fT2));
                        }
                    }, f9909i, null, 32, null);
                    mVarA2.G(objN2);
                } else {
                    final float f12 = 0.0f;
                    objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                        public final Object invoke(Object obj5) {
                            return u8.p(f12, fT1, (j1) obj5);
                        }
                    }), new Function1() { // from class: c1.m8
                        public final Object invoke(Object obj5) {
                            return Float.valueOf(u8.q(((Float) obj5).floatValue()));
                        }
                    }, new Function0() { // from class: c1.n8
                        public final Object invoke() {
                            return Float.valueOf(u8.r(fT2));
                        }
                    }, f9909i, null, 32, null);
                    mVarA2.G(objN2);
                }
                pVar = (p) objN2;
                int i112 = i14 >> 3;
                v4VarO = j4.o(function1, mVarA2, i112 & 14);
                i15 = i14 & 14;
                v4VarO2 = j4.o(Boolean.valueOf(z5), mVarA2, i15);
                zChanged = mVarA2.changed(pVar) | mVarA2.changed(v4VarO2) | mVarA2.changed(v4VarO);
                objN3 = mVarA2.N();
                if (zChanged) {
                    a aVar6 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                    pVar2 = pVar;
                    mVarA2.G(aVar6);
                    objN3 = aVar6;
                } else {
                    a aVar7 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                    pVar2 = pVar;
                    mVarA2.G(aVar7);
                    objN3 = aVar7;
                }
                p008n1.Function0.g(pVar2, (Function2) objN3, mVarA2, 0);
                Boolean boolValueOf7 = Boolean.valueOf(z5);
                Boolean boolValueOf8 = Boolean.valueOf(n(b2Var));
                if (i15 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged2 = z11 | mVarA2.changed(pVar2);
                objN4 = mVarA2.N();
                if (zChanged2) {
                    obj = null;
                    objN4 = new b(z5, pVar2, null);
                    mVarA2.G(objN4);
                } else {
                    obj = null;
                    objN4 = new b(z5, pVar2, null);
                    mVarA2.G(objN4);
                }
                p008n1.Function0.f(boolValueOf7, boolValueOf8, (Function2) objN4, mVarA2, i15);
                if (mVarA2.l(g1.l()) == t.Rtl) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (function1 != null) {
                    z9 = z7;
                    mVar8 = mVar7;
                    r10 = 0;
                    i16 = 2;
                    eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.INSTANCE, z5, mVar8, null, z9, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                } else {
                    z9 = z7;
                    mVar8 = mVar7;
                    r10 = 0;
                    i16 = 2;
                    eVarA = androidx.compose.ui.e.INSTANCE;
                }
                if (function1 != null) {
                    eVarE = w3.e(androidx.compose.ui.e.INSTANCE);
                } else {
                    eVarE = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarThen4 = eVar2.then(eVarE).then(eVarA);
                j1 j1Var4 = j1.Horizontal;
                if (z9) {
                    z13 = r10;
                } else {
                    z13 = r10;
                }
                int i23 = i16;
                Object obj5 = obj;
                androidx.compose.ui.e eVarD4 = androidx.compose.material.a.d(eVarThen4, pVar2, j1Var4, z13, z12, mVar8, false);
                pVar3 = pVar2;
                b2.e.Companion companion8 = b2.e.INSTANCE;
                androidx.compose.ui.e eVarN4 = i3.n(p2.n(i3.C(eVarD4, companion8.e(), r10, i23, obj5), f9905e), f9906f, f9907g);
                d0 d0VarI4 = q.i(companion8.o(), r10);
                iA = p008n1.h.a(mVarA2, r10);
                i0 i0VarF4 = mVarA2.f();
                androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, eVarN4);
                g.Companion companion9 = g.INSTANCE;
                function0A = companion9.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                m mVar12 = mVar8;
                z4.b(mVarA, d0VarI4, companion9.e());
                z4.b(mVarA, i0VarF4, companion9.g());
                function2B = companion9.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE5, companion9.f());
                androidx.compose.ui.e eVar8 = eVar2;
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3820a;
                boolean zBooleanValue4 = ((Boolean) pVar3.A()).booleanValue();
                zChanged3 = mVarA2.changed(pVar3);
                objN5 = mVarA2.N();
                if (zChanged3) {
                    objN5 = new Function0() { // from class: c1.o8
                        public final Object invoke() {
                            return Float.valueOf(u8.l(pVar3));
                        }
                    };
                    mVarA2.G(objN5);
                } else {
                    objN5 = new Function0() { // from class: c1.o8
                        public final Object invoke() {
                            return Float.valueOf(u8.l(pVar3));
                        }
                    };
                    mVarA2.G(objN5);
                }
                s(wVar4, zBooleanValue4, z9, j8Var2, (Function0) objN5, mVar12, mVarA2, (i112 & 896) | 6 | ((i14 >> 6) & 7168));
                mVar4 = mVarA2;
                mVar4.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar8;
                j8Var3 = j8Var2;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA2;
                mVar4.n();
                eVar3 = eVar2;
                z9 = z7;
                mVar5 = mVar3;
                j8Var3 = j8Var2;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.p8
                    public final Object invoke(Object obj6, Object obj7) {
                        return u8.m(z5, function1, eVar3, z9, mVar5, j8Var3, i6, i7, (p008n1.m) obj6, ((Integer) obj7).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        eVar2 = eVar;
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                z7 = z6;
                if (mVarA2.t(z7)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    mVar3 = mVar;
                    if (mVarA2.changed(mVar3)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((196608 & i6) == 0) {
                    if ((i7 & 32) == 0) {
                        j8Var2 = j8Var;
                        if (mVarA2.changed(j8Var2)) {
                        }
                        i8 |= i18;
                    } else {
                        j8Var2 = j8Var;
                    }
                    i8 |= i18;
                } else {
                    j8Var2 = j8Var;
                }
                i13 = i8;
                if ((74899 & i8) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (mVarA2.e(z8, i13 & 1)) {
                    mVarA2.Q();
                    i4Var = null;
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 32) != 0) {
                            i4Var = null;
                            j8 j8VarA8 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVarA2 = mVarA2;
                            i14 = i13 & (-458753);
                            z7 = z10;
                            j8Var2 = j8VarA8;
                            eVar2 = eVar4;
                        } else {
                            eVar2 = eVar4;
                            z7 = z10;
                            i14 = i13;
                        }
                    } else {
                        if (i17 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i9 != 0) {
                            z10 = true;
                        } else {
                            z10 = z7;
                        }
                        if (i11 != 0) {
                            mVar6 = null;
                        } else {
                            mVar6 = mVar3;
                        }
                        if ((i7 & 32) != 0) {
                            i4Var = null;
                            j8 j8VarA9 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVarA2 = mVarA2;
                            i14 = i13 & (-458753);
                            z7 = z10;
                            j8Var2 = j8VarA9;
                            eVar2 = eVar4;
                        } else {
                            eVar2 = eVar4;
                            z7 = z10;
                            i14 = i13;
                        }
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(25866825, i14, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                    }
                    if (mVar6 == null) {
                        mVarA2.s(1799821714);
                        objN6 = mVarA2.N();
                        if (objN6 == p008n1.m.INSTANCE.a()) {
                            objN6 = l.a();
                            mVarA2.G(objN6);
                        }
                        mVarA2.q();
                        mVar7 = (m) objN6;
                    } else {
                        mVarA2.s(-911773211);
                        mVarA2.q();
                        mVar7 = mVar6;
                    }
                    fT1 = ((d) mVarA2.l(g1.f())).T1(f9908h);
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = q4.d(Boolean.FALSE, i4Var, 2, i4Var);
                        mVarA2.G(objN);
                    }
                    b2Var = (b2) objN;
                    fT2 = ((d) mVarA2.l(g1.f())).T1(f9912l);
                    zU = mVarA2.u(fT1) | mVarA2.u(fT2);
                    objN2 = mVarA2.N();
                    if (zU) {
                        final float f13 = 0.0f;
                        objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                            public final Object invoke(Object obj6) {
                                return u8.p(f13, fT1, (j1) obj6);
                            }
                        }), new Function1() { // from class: c1.m8
                            public final Object invoke(Object obj6) {
                                return Float.valueOf(u8.q(((Float) obj6).floatValue()));
                            }
                        }, new Function0() { // from class: c1.n8
                            public final Object invoke() {
                                return Float.valueOf(u8.r(fT2));
                            }
                        }, f9909i, null, 32, null);
                        mVarA2.G(objN2);
                    } else {
                        final float f14 = 0.0f;
                        objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                            public final Object invoke(Object obj6) {
                                return u8.p(f14, fT1, (j1) obj6);
                            }
                        }), new Function1() { // from class: c1.m8
                            public final Object invoke(Object obj6) {
                                return Float.valueOf(u8.q(((Float) obj6).floatValue()));
                            }
                        }, new Function0() { // from class: c1.n8
                            public final Object invoke() {
                                return Float.valueOf(u8.r(fT2));
                            }
                        }, f9909i, null, 32, null);
                        mVarA2.G(objN2);
                    }
                    pVar = (p) objN2;
                    int i113 = i14 >> 3;
                    v4VarO = j4.o(function1, mVarA2, i113 & 14);
                    i15 = i14 & 14;
                    v4VarO2 = j4.o(Boolean.valueOf(z5), mVarA2, i15);
                    zChanged = mVarA2.changed(pVar) | mVarA2.changed(v4VarO2) | mVarA2.changed(v4VarO);
                    objN3 = mVarA2.N();
                    if (zChanged) {
                        a aVar8 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                        pVar2 = pVar;
                        mVarA2.G(aVar8);
                        objN3 = aVar8;
                    } else {
                        a aVar9 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                        pVar2 = pVar;
                        mVarA2.G(aVar9);
                        objN3 = aVar9;
                    }
                    p008n1.Function0.g(pVar2, (Function2) objN3, mVarA2, 0);
                    Boolean boolValueOf9 = Boolean.valueOf(z5);
                    Boolean boolValueOf10 = Boolean.valueOf(n(b2Var));
                    if (i15 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zChanged2 = z11 | mVarA2.changed(pVar2);
                    objN4 = mVarA2.N();
                    if (zChanged2) {
                        obj = null;
                        objN4 = new b(z5, pVar2, null);
                        mVarA2.G(objN4);
                    } else {
                        obj = null;
                        objN4 = new b(z5, pVar2, null);
                        mVarA2.G(objN4);
                    }
                    p008n1.Function0.f(boolValueOf9, boolValueOf10, (Function2) objN4, mVarA2, i15);
                    if (mVarA2.l(g1.l()) == t.Rtl) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (function1 != null) {
                        z9 = z7;
                        mVar8 = mVar7;
                        r10 = 0;
                        i16 = 2;
                        eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.INSTANCE, z5, mVar8, null, z9, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                    } else {
                        z9 = z7;
                        mVar8 = mVar7;
                        r10 = 0;
                        i16 = 2;
                        eVarA = androidx.compose.ui.e.INSTANCE;
                    }
                    if (function1 != null) {
                        eVarE = w3.e(androidx.compose.ui.e.INSTANCE);
                    } else {
                        eVarE = androidx.compose.ui.e.INSTANCE;
                    }
                    androidx.compose.ui.e eVarThen5 = eVar2.then(eVarE).then(eVarA);
                    j1 j1Var5 = j1.Horizontal;
                    if (z9) {
                        z13 = r10;
                    } else {
                        z13 = r10;
                    }
                    int i24 = i16;
                    Object obj6 = obj;
                    androidx.compose.ui.e eVarD5 = androidx.compose.material.a.d(eVarThen5, pVar2, j1Var5, z13, z12, mVar8, false);
                    pVar3 = pVar2;
                    b2.e.Companion companion10 = b2.e.INSTANCE;
                    androidx.compose.ui.e eVarN5 = i3.n(p2.n(i3.C(eVarD5, companion10.e(), r10, i24, obj6), f9905e), f9906f, f9907g);
                    d0 d0VarI5 = q.i(companion10.o(), r10);
                    iA = p008n1.h.a(mVarA2, r10);
                    i0 i0VarF5 = mVarA2.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, eVarN5);
                    g.Companion companion11 = g.INSTANCE;
                    function0A = companion11.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    m mVar13 = mVar8;
                    z4.b(mVarA, d0VarI5, companion11.e());
                    z4.b(mVarA, i0VarF5, companion11.g());
                    function2B = companion11.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE6, companion11.f());
                    androidx.compose.ui.e eVar9 = eVar2;
                    androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.f3820a;
                    boolean zBooleanValue5 = ((Boolean) pVar3.A()).booleanValue();
                    zChanged3 = mVarA2.changed(pVar3);
                    objN5 = mVarA2.N();
                    if (zChanged3) {
                        objN5 = new Function0() { // from class: c1.o8
                            public final Object invoke() {
                                return Float.valueOf(u8.l(pVar3));
                            }
                        };
                        mVarA2.G(objN5);
                    } else {
                        objN5 = new Function0() { // from class: c1.o8
                            public final Object invoke() {
                                return Float.valueOf(u8.l(pVar3));
                            }
                        };
                        mVarA2.G(objN5);
                    }
                    s(wVar5, zBooleanValue5, z9, j8Var2, (Function0) objN5, mVar13, mVarA2, (i113 & 896) | 6 | ((i14 >> 6) & 7168));
                    mVar4 = mVarA2;
                    mVar4.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar9;
                    j8Var3 = j8Var2;
                    mVar5 = mVar6;
                } else {
                    mVar4 = mVarA2;
                    mVar4.n();
                    eVar3 = eVar2;
                    z9 = z7;
                    mVar5 = mVar3;
                    j8Var3 = j8Var2;
                }
                w3VarC = mVar4.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: c1.p8
                        public final Object invoke(Object obj7, Object obj8) {
                            return u8.m(z5, function1, eVar3, z9, mVar5, j8Var3, i6, i7, (p008n1.m) obj7, ((Integer) obj8).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            mVar3 = mVar;
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j8Var2 = j8Var;
                    if (mVarA2.changed(j8Var2)) {
                    }
                    i8 |= i18;
                } else {
                    j8Var2 = j8Var;
                }
                i8 |= i18;
            } else {
                j8Var2 = j8Var;
            }
            i13 = i8;
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (mVarA2.e(z8, i13 & 1)) {
                mVarA2.Q();
                i4Var = null;
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 32) != 0) {
                        i4Var = null;
                        j8 j8VarA10 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVarA2 = mVarA2;
                        i14 = i13 & (-458753);
                        z7 = z10;
                        j8Var2 = j8VarA10;
                        eVar2 = eVar4;
                    } else {
                        eVar2 = eVar4;
                        z7 = z10;
                        i14 = i13;
                    }
                } else {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 32) != 0) {
                        i4Var = null;
                        j8 j8VarA11 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVarA2 = mVarA2;
                        i14 = i13 & (-458753);
                        z7 = z10;
                        j8Var2 = j8VarA11;
                        eVar2 = eVar4;
                    } else {
                        eVar2 = eVar4;
                        z7 = z10;
                        i14 = i13;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(25866825, i14, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                }
                if (mVar6 == null) {
                    mVarA2.s(1799821714);
                    objN6 = mVarA2.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = l.a();
                        mVarA2.G(objN6);
                    }
                    mVarA2.q();
                    mVar7 = (m) objN6;
                } else {
                    mVarA2.s(-911773211);
                    mVarA2.q();
                    mVar7 = mVar6;
                }
                fT1 = ((d) mVarA2.l(g1.f())).T1(f9908h);
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(Boolean.FALSE, i4Var, 2, i4Var);
                    mVarA2.G(objN);
                }
                b2Var = (b2) objN;
                fT2 = ((d) mVarA2.l(g1.f())).T1(f9912l);
                zU = mVarA2.u(fT1) | mVarA2.u(fT2);
                objN2 = mVarA2.N();
                if (zU) {
                    final float f15 = 0.0f;
                    objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                        public final Object invoke(Object obj7) {
                            return u8.p(f15, fT1, (j1) obj7);
                        }
                    }), new Function1() { // from class: c1.m8
                        public final Object invoke(Object obj7) {
                            return Float.valueOf(u8.q(((Float) obj7).floatValue()));
                        }
                    }, new Function0() { // from class: c1.n8
                        public final Object invoke() {
                            return Float.valueOf(u8.r(fT2));
                        }
                    }, f9909i, null, 32, null);
                    mVarA2.G(objN2);
                } else {
                    final float f16 = 0.0f;
                    objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                        public final Object invoke(Object obj7) {
                            return u8.p(f16, fT1, (j1) obj7);
                        }
                    }), new Function1() { // from class: c1.m8
                        public final Object invoke(Object obj7) {
                            return Float.valueOf(u8.q(((Float) obj7).floatValue()));
                        }
                    }, new Function0() { // from class: c1.n8
                        public final Object invoke() {
                            return Float.valueOf(u8.r(fT2));
                        }
                    }, f9909i, null, 32, null);
                    mVarA2.G(objN2);
                }
                pVar = (p) objN2;
                int i114 = i14 >> 3;
                v4VarO = j4.o(function1, mVarA2, i114 & 14);
                i15 = i14 & 14;
                v4VarO2 = j4.o(Boolean.valueOf(z5), mVarA2, i15);
                zChanged = mVarA2.changed(pVar) | mVarA2.changed(v4VarO2) | mVarA2.changed(v4VarO);
                objN3 = mVarA2.N();
                if (zChanged) {
                    a aVar10 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                    pVar2 = pVar;
                    mVarA2.G(aVar10);
                    objN3 = aVar10;
                } else {
                    a aVar11 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                    pVar2 = pVar;
                    mVarA2.G(aVar11);
                    objN3 = aVar11;
                }
                p008n1.Function0.g(pVar2, (Function2) objN3, mVarA2, 0);
                Boolean boolValueOf11 = Boolean.valueOf(z5);
                Boolean boolValueOf12 = Boolean.valueOf(n(b2Var));
                if (i15 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged2 = z11 | mVarA2.changed(pVar2);
                objN4 = mVarA2.N();
                if (zChanged2) {
                    obj = null;
                    objN4 = new b(z5, pVar2, null);
                    mVarA2.G(objN4);
                } else {
                    obj = null;
                    objN4 = new b(z5, pVar2, null);
                    mVarA2.G(objN4);
                }
                p008n1.Function0.f(boolValueOf11, boolValueOf12, (Function2) objN4, mVarA2, i15);
                if (mVarA2.l(g1.l()) == t.Rtl) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (function1 != null) {
                    z9 = z7;
                    mVar8 = mVar7;
                    r10 = 0;
                    i16 = 2;
                    eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.INSTANCE, z5, mVar8, null, z9, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                } else {
                    z9 = z7;
                    mVar8 = mVar7;
                    r10 = 0;
                    i16 = 2;
                    eVarA = androidx.compose.ui.e.INSTANCE;
                }
                if (function1 != null) {
                    eVarE = w3.e(androidx.compose.ui.e.INSTANCE);
                } else {
                    eVarE = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarThen6 = eVar2.then(eVarE).then(eVarA);
                j1 j1Var6 = j1.Horizontal;
                if (z9) {
                    z13 = r10;
                } else {
                    z13 = r10;
                }
                int i25 = i16;
                Object obj7 = obj;
                androidx.compose.ui.e eVarD6 = androidx.compose.material.a.d(eVarThen6, pVar2, j1Var6, z13, z12, mVar8, false);
                pVar3 = pVar2;
                b2.e.Companion companion12 = b2.e.INSTANCE;
                androidx.compose.ui.e eVarN6 = i3.n(p2.n(i3.C(eVarD6, companion12.e(), r10, i25, obj7), f9905e), f9906f, f9907g);
                d0 d0VarI6 = q.i(companion12.o(), r10);
                iA = p008n1.h.a(mVarA2, r10);
                i0 i0VarF6 = mVarA2.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, eVarN6);
                g.Companion companion13 = g.INSTANCE;
                function0A = companion13.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                m mVar14 = mVar8;
                z4.b(mVarA, d0VarI6, companion13.e());
                z4.b(mVarA, i0VarF6, companion13.g());
                function2B = companion13.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE7, companion13.f());
                androidx.compose.ui.e eVar10 = eVar2;
                androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.f3820a;
                boolean zBooleanValue6 = ((Boolean) pVar3.A()).booleanValue();
                zChanged3 = mVarA2.changed(pVar3);
                objN5 = mVarA2.N();
                if (zChanged3) {
                    objN5 = new Function0() { // from class: c1.o8
                        public final Object invoke() {
                            return Float.valueOf(u8.l(pVar3));
                        }
                    };
                    mVarA2.G(objN5);
                } else {
                    objN5 = new Function0() { // from class: c1.o8
                        public final Object invoke() {
                            return Float.valueOf(u8.l(pVar3));
                        }
                    };
                    mVarA2.G(objN5);
                }
                s(wVar6, zBooleanValue6, z9, j8Var2, (Function0) objN5, mVar14, mVarA2, (i114 & 896) | 6 | ((i14 >> 6) & 7168));
                mVar4 = mVarA2;
                mVar4.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar10;
                j8Var3 = j8Var2;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA2;
                mVar4.n();
                eVar3 = eVar2;
                z9 = z7;
                mVar5 = mVar3;
                j8Var3 = j8Var2;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.p8
                    public final Object invoke(Object obj8, Object obj9) {
                        return u8.m(z5, function1, eVar3, z9, mVar5, j8Var3, i6, i7, (p008n1.m) obj8, ((Integer) obj9).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z7 = z6;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                mVar3 = mVar;
                if (mVarA2.changed(mVar3)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    j8Var2 = j8Var;
                    if (mVarA2.changed(j8Var2)) {
                    }
                    i8 |= i18;
                } else {
                    j8Var2 = j8Var;
                }
                i8 |= i18;
            } else {
                j8Var2 = j8Var;
            }
            i13 = i8;
            if ((74899 & i8) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (mVarA2.e(z8, i13 & 1)) {
                mVarA2.Q();
                i4Var = null;
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 32) != 0) {
                        i4Var = null;
                        j8 j8VarA12 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVarA2 = mVarA2;
                        i14 = i13 & (-458753);
                        z7 = z10;
                        j8Var2 = j8VarA12;
                        eVar2 = eVar4;
                    } else {
                        eVar2 = eVar4;
                        z7 = z10;
                        i14 = i13;
                    }
                } else {
                    if (i17 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i9 != 0) {
                        z10 = true;
                    } else {
                        z10 = z7;
                    }
                    if (i11 != 0) {
                        mVar6 = null;
                    } else {
                        mVar6 = mVar3;
                    }
                    if ((i7 & 32) != 0) {
                        i4Var = null;
                        j8 j8VarA13 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVarA2 = mVarA2;
                        i14 = i13 & (-458753);
                        z7 = z10;
                        j8Var2 = j8VarA13;
                        eVar2 = eVar4;
                    } else {
                        eVar2 = eVar4;
                        z7 = z10;
                        i14 = i13;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(25866825, i14, -1, "androidx.compose.material.Switch (Switch.kt:99)");
                }
                if (mVar6 == null) {
                    mVarA2.s(1799821714);
                    objN6 = mVarA2.N();
                    if (objN6 == p008n1.m.INSTANCE.a()) {
                        objN6 = l.a();
                        mVarA2.G(objN6);
                    }
                    mVarA2.q();
                    mVar7 = (m) objN6;
                } else {
                    mVarA2.s(-911773211);
                    mVarA2.q();
                    mVar7 = mVar6;
                }
                fT1 = ((d) mVarA2.l(g1.f())).T1(f9908h);
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = q4.d(Boolean.FALSE, i4Var, 2, i4Var);
                    mVarA2.G(objN);
                }
                b2Var = (b2) objN;
                fT2 = ((d) mVarA2.l(g1.f())).T1(f9912l);
                zU = mVarA2.u(fT1) | mVarA2.u(fT2);
                objN2 = mVarA2.N();
                if (zU) {
                    final float f17 = 0.0f;
                    objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                        public final Object invoke(Object obj8) {
                            return u8.p(f17, fT1, (j1) obj8);
                        }
                    }), new Function1() { // from class: c1.m8
                        public final Object invoke(Object obj8) {
                            return Float.valueOf(u8.q(((Float) obj8).floatValue()));
                        }
                    }, new Function0() { // from class: c1.n8
                        public final Object invoke() {
                            return Float.valueOf(u8.r(fT2));
                        }
                    }, f9909i, null, 32, null);
                    mVarA2.G(objN2);
                } else {
                    final float f18 = 0.0f;
                    objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                        public final Object invoke(Object obj8) {
                            return u8.p(f18, fT1, (j1) obj8);
                        }
                    }), new Function1() { // from class: c1.m8
                        public final Object invoke(Object obj8) {
                            return Float.valueOf(u8.q(((Float) obj8).floatValue()));
                        }
                    }, new Function0() { // from class: c1.n8
                        public final Object invoke() {
                            return Float.valueOf(u8.r(fT2));
                        }
                    }, f9909i, null, 32, null);
                    mVarA2.G(objN2);
                }
                pVar = (p) objN2;
                int i115 = i14 >> 3;
                v4VarO = j4.o(function1, mVarA2, i115 & 14);
                i15 = i14 & 14;
                v4VarO2 = j4.o(Boolean.valueOf(z5), mVarA2, i15);
                zChanged = mVarA2.changed(pVar) | mVarA2.changed(v4VarO2) | mVarA2.changed(v4VarO);
                objN3 = mVarA2.N();
                if (zChanged) {
                    a aVar12 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                    pVar2 = pVar;
                    mVarA2.G(aVar12);
                    objN3 = aVar12;
                } else {
                    a aVar13 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                    pVar2 = pVar;
                    mVarA2.G(aVar13);
                    objN3 = aVar13;
                }
                p008n1.Function0.g(pVar2, (Function2) objN3, mVarA2, 0);
                Boolean boolValueOf13 = Boolean.valueOf(z5);
                Boolean boolValueOf14 = Boolean.valueOf(n(b2Var));
                if (i15 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zChanged2 = z11 | mVarA2.changed(pVar2);
                objN4 = mVarA2.N();
                if (zChanged2) {
                    obj = null;
                    objN4 = new b(z5, pVar2, null);
                    mVarA2.G(objN4);
                } else {
                    obj = null;
                    objN4 = new b(z5, pVar2, null);
                    mVarA2.G(objN4);
                }
                p008n1.Function0.f(boolValueOf13, boolValueOf14, (Function2) objN4, mVarA2, i15);
                if (mVarA2.l(g1.l()) == t.Rtl) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (function1 != null) {
                    z9 = z7;
                    mVar8 = mVar7;
                    r10 = 0;
                    i16 = 2;
                    eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.INSTANCE, z5, mVar8, null, z9, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
                } else {
                    z9 = z7;
                    mVar8 = mVar7;
                    r10 = 0;
                    i16 = 2;
                    eVarA = androidx.compose.ui.e.INSTANCE;
                }
                if (function1 != null) {
                    eVarE = w3.e(androidx.compose.ui.e.INSTANCE);
                } else {
                    eVarE = androidx.compose.ui.e.INSTANCE;
                }
                androidx.compose.ui.e eVarThen7 = eVar2.then(eVarE).then(eVarA);
                j1 j1Var7 = j1.Horizontal;
                if (z9) {
                    z13 = r10;
                } else {
                    z13 = r10;
                }
                int i26 = i16;
                Object obj8 = obj;
                androidx.compose.ui.e eVarD7 = androidx.compose.material.a.d(eVarThen7, pVar2, j1Var7, z13, z12, mVar8, false);
                pVar3 = pVar2;
                b2.e.Companion companion14 = b2.e.INSTANCE;
                androidx.compose.ui.e eVarN7 = i3.n(p2.n(i3.C(eVarD7, companion14.e(), r10, i26, obj8), f9905e), f9906f, f9907g);
                d0 d0VarI7 = q.i(companion14.o(), r10);
                iA = p008n1.h.a(mVarA2, r10);
                i0 i0VarF7 = mVarA2.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, eVarN7);
                g.Companion companion15 = g.INSTANCE;
                function0A = companion15.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                m mVar15 = mVar8;
                z4.b(mVarA, d0VarI7, companion15.e());
                z4.b(mVarA, i0VarF7, companion15.g());
                function2B = companion15.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE8, companion15.f());
                androidx.compose.ui.e eVar11 = eVar2;
                androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.f3820a;
                boolean zBooleanValue7 = ((Boolean) pVar3.A()).booleanValue();
                zChanged3 = mVarA2.changed(pVar3);
                objN5 = mVarA2.N();
                if (zChanged3) {
                    objN5 = new Function0() { // from class: c1.o8
                        public final Object invoke() {
                            return Float.valueOf(u8.l(pVar3));
                        }
                    };
                    mVarA2.G(objN5);
                } else {
                    objN5 = new Function0() { // from class: c1.o8
                        public final Object invoke() {
                            return Float.valueOf(u8.l(pVar3));
                        }
                    };
                    mVarA2.G(objN5);
                }
                s(wVar7, zBooleanValue7, z9, j8Var2, (Function0) objN5, mVar15, mVarA2, (i115 & 896) | 6 | ((i14 >> 6) & 7168));
                mVar4 = mVarA2;
                mVar4.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar11;
                j8Var3 = j8Var2;
                mVar5 = mVar6;
            } else {
                mVar4 = mVarA2;
                mVar4.n();
                eVar3 = eVar2;
                z9 = z7;
                mVar5 = mVar3;
                j8Var3 = j8Var2;
            }
            w3VarC = mVar4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: c1.p8
                    public final Object invoke(Object obj9, Object obj10) {
                        return u8.m(z5, function1, eVar3, z9, mVar5, j8Var3, i6, i7, (p008n1.m) obj9, ((Integer) obj10).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        mVar3 = mVar;
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                j8Var2 = j8Var;
                if (mVarA2.changed(j8Var2)) {
                }
                i8 |= i18;
            } else {
                j8Var2 = j8Var;
            }
            i8 |= i18;
        } else {
            j8Var2 = j8Var;
        }
        i13 = i8;
        if ((74899 & i8) != 74898) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (mVarA2.e(z8, i13 & 1)) {
            mVarA2.Q();
            i4Var = null;
            if ((i6 & 1) != 0) {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z10 = true;
                } else {
                    z10 = z7;
                }
                if (i11 != 0) {
                    mVar6 = null;
                } else {
                    mVar6 = mVar3;
                }
                if ((i7 & 32) != 0) {
                    i4Var = null;
                    j8 j8VarA14 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                    mVarA2 = mVarA2;
                    i14 = i13 & (-458753);
                    z7 = z10;
                    j8Var2 = j8VarA14;
                    eVar2 = eVar4;
                } else {
                    eVar2 = eVar4;
                    z7 = z10;
                    i14 = i13;
                }
            } else {
                if (i17 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    z10 = true;
                } else {
                    z10 = z7;
                }
                if (i11 != 0) {
                    mVar6 = null;
                } else {
                    mVar6 = mVar3;
                }
                if ((i7 & 32) != 0) {
                    i4Var = null;
                    j8 j8VarA15 = k8.f9309a.a(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                    mVarA2 = mVarA2;
                    i14 = i13 & (-458753);
                    z7 = z10;
                    j8Var2 = j8VarA15;
                    eVar2 = eVar4;
                } else {
                    eVar2 = eVar4;
                    z7 = z10;
                    i14 = i13;
                }
            }
            mVarA2.H();
            if (w.P()) {
                w.Y(25866825, i14, -1, "androidx.compose.material.Switch (Switch.kt:99)");
            }
            if (mVar6 == null) {
                mVarA2.s(1799821714);
                objN6 = mVarA2.N();
                if (objN6 == p008n1.m.INSTANCE.a()) {
                    objN6 = l.a();
                    mVarA2.G(objN6);
                }
                mVarA2.q();
                mVar7 = (m) objN6;
            } else {
                mVarA2.s(-911773211);
                mVarA2.q();
                mVar7 = mVar6;
            }
            fT1 = ((d) mVarA2.l(g1.f())).T1(f9908h);
            objN = mVarA2.N();
            companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = q4.d(Boolean.FALSE, i4Var, 2, i4Var);
                mVarA2.G(objN);
            }
            b2Var = (b2) objN;
            fT2 = ((d) mVarA2.l(g1.f())).T1(f9912l);
            zU = mVarA2.u(fT1) | mVarA2.u(fT2);
            objN2 = mVarA2.N();
            if (zU) {
                final float f19 = 0.0f;
                objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                    public final Object invoke(Object obj9) {
                        return u8.p(f19, fT1, (j1) obj9);
                    }
                }), new Function1() { // from class: c1.m8
                    public final Object invoke(Object obj9) {
                        return Float.valueOf(u8.q(((Float) obj9).floatValue()));
                    }
                }, new Function0() { // from class: c1.n8
                    public final Object invoke() {
                        return Float.valueOf(u8.r(fT2));
                    }
                }, f9909i, null, 32, null);
                mVarA2.G(objN2);
            } else {
                final float f110 = 0.0f;
                objN2 = new p(Boolean.valueOf(z5), androidx.compose.material.a.a(new Function1() { // from class: c1.l8
                    public final Object invoke(Object obj9) {
                        return u8.p(f110, fT1, (j1) obj9);
                    }
                }), new Function1() { // from class: c1.m8
                    public final Object invoke(Object obj9) {
                        return Float.valueOf(u8.q(((Float) obj9).floatValue()));
                    }
                }, new Function0() { // from class: c1.n8
                    public final Object invoke() {
                        return Float.valueOf(u8.r(fT2));
                    }
                }, f9909i, null, 32, null);
                mVarA2.G(objN2);
            }
            pVar = (p) objN2;
            int i116 = i14 >> 3;
            v4VarO = j4.o(function1, mVarA2, i116 & 14);
            i15 = i14 & 14;
            v4VarO2 = j4.o(Boolean.valueOf(z5), mVarA2, i15);
            zChanged = mVarA2.changed(pVar) | mVarA2.changed(v4VarO2) | mVarA2.changed(v4VarO);
            objN3 = mVarA2.N();
            if (zChanged) {
                a aVar14 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                pVar2 = pVar;
                mVarA2.G(aVar14);
                objN3 = aVar14;
            } else {
                a aVar15 = new a(pVar, v4VarO2, v4VarO, b2Var, null);
                pVar2 = pVar;
                mVarA2.G(aVar15);
                objN3 = aVar15;
            }
            p008n1.Function0.g(pVar2, (Function2) objN3, mVarA2, 0);
            Boolean boolValueOf15 = Boolean.valueOf(z5);
            Boolean boolValueOf16 = Boolean.valueOf(n(b2Var));
            if (i15 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            zChanged2 = z11 | mVarA2.changed(pVar2);
            objN4 = mVarA2.N();
            if (zChanged2) {
                obj = null;
                objN4 = new b(z5, pVar2, null);
                mVarA2.G(objN4);
            } else {
                obj = null;
                objN4 = new b(z5, pVar2, null);
                mVarA2.G(objN4);
            }
            p008n1.Function0.f(boolValueOf15, boolValueOf16, (Function2) objN4, mVarA2, i15);
            if (mVarA2.l(g1.l()) == t.Rtl) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (function1 != null) {
                z9 = z7;
                mVar8 = mVar7;
                r10 = 0;
                i16 = 2;
                eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.INSTANCE, z5, mVar8, null, z9, p002g3.j.j(p002g3.j.INSTANCE.g()), function1);
            } else {
                z9 = z7;
                mVar8 = mVar7;
                r10 = 0;
                i16 = 2;
                eVarA = androidx.compose.ui.e.INSTANCE;
            }
            if (function1 != null) {
                eVarE = w3.e(androidx.compose.ui.e.INSTANCE);
            } else {
                eVarE = androidx.compose.ui.e.INSTANCE;
            }
            androidx.compose.ui.e eVarThen8 = eVar2.then(eVarE).then(eVarA);
            j1 j1Var8 = j1.Horizontal;
            if (z9) {
                z13 = r10;
            } else {
                z13 = r10;
            }
            int i27 = i16;
            Object obj9 = obj;
            androidx.compose.ui.e eVarD8 = androidx.compose.material.a.d(eVarThen8, pVar2, j1Var8, z13, z12, mVar8, false);
            pVar3 = pVar2;
            b2.e.Companion companion16 = b2.e.INSTANCE;
            androidx.compose.ui.e eVarN8 = i3.n(p2.n(i3.C(eVarD8, companion16.e(), r10, i27, obj9), f9905e), f9906f, f9907g);
            d0 d0VarI8 = q.i(companion16.o(), r10);
            iA = p008n1.h.a(mVarA2, r10);
            i0 i0VarF8 = mVarA2.f();
            androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, eVarN8);
            g.Companion companion17 = g.INSTANCE;
            function0A = companion17.a();
            if (mVarA2.B() == null) {
                p008n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            m mVar16 = mVar8;
            z4.b(mVarA, d0VarI8, companion17.e());
            z4.b(mVarA, i0VarF8, companion17.g());
            function2B = companion17.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE9, companion17.f());
            androidx.compose.ui.e eVar12 = eVar2;
            androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.f3820a;
            boolean zBooleanValue8 = ((Boolean) pVar3.A()).booleanValue();
            zChanged3 = mVarA2.changed(pVar3);
            objN5 = mVarA2.N();
            if (zChanged3) {
                objN5 = new Function0() { // from class: c1.o8
                    public final Object invoke() {
                        return Float.valueOf(u8.l(pVar3));
                    }
                };
                mVarA2.G(objN5);
            } else {
                objN5 = new Function0() { // from class: c1.o8
                    public final Object invoke() {
                        return Float.valueOf(u8.l(pVar3));
                    }
                };
                mVarA2.G(objN5);
            }
            s(wVar8, zBooleanValue8, z9, j8Var2, (Function0) objN5, mVar16, mVarA2, (i116 & 896) | 6 | ((i14 >> 6) & 7168));
            mVar4 = mVarA2;
            mVar4.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar12;
            j8Var3 = j8Var2;
            mVar5 = mVar6;
        } else {
            mVar4 = mVarA2;
            mVar4.n();
            eVar3 = eVar2;
            z9 = z7;
            mVar5 = mVar3;
            j8Var3 = j8Var2;
        }
        w3VarC = mVar4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.p8
                public final Object invoke(Object obj10, Object obj11) {
                    return u8.m(z5, function1, eVar3, z9, mVar5, j8Var3, i6, i7, (p008n1.m) obj10, ((Integer) obj11).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Function1<Boolean, Unit> j(v4<? extends Function1<? super Boolean, Unit>> v4Var) {
        return v4Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean k(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float l(p pVar) {
        return pVar.E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(boolean z5, Function1 function1, androidx.compose.ui.e eVar, boolean z6, m mVar, j8 j8Var, int i6, int i7, p008n1.m mVar2, int i8) {
        i(z5, function1, eVar, z6, mVar, j8Var, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean n(b2<Boolean> b2Var) {
        return b2Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(b2<Boolean> b2Var, boolean z5) {
        b2Var.setValue(Boolean.valueOf(z5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(float f6, float f7, j1 j1Var) {
        j1Var.a(Boolean.FALSE, f6);
        j1Var.a(Boolean.TRUE, f7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float q(float f6) {
        return f6 * 0.7f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float r(float f6) {
        return f6;
    }

    private static final void s(final v vVar, final boolean z5, final boolean z6, final j8 j8Var, final Function0<Float> function0, final f0.k kVar, p008n1.m mVar, final int i6) {
        int i7;
        boolean z7;
        long jV;
        p008n1.m mVarA = mVar.A(70908914);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(vVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.t(z5) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.t(z6) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(j8Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(function0) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.changed(kVar) ? 131072 : 65536;
        }
        int i8 = i7;
        if (mVarA.e((74899 & i8) != 74898, i8 & 1)) {
            if (w.P()) {
                w.Y(70908914, i8, -1, "androidx.compose.material.SwitchImpl (Switch.kt:219)");
            }
            Object objN = mVarA.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = j4.f();
                mVarA.G(objN);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objN;
            boolean z8 = (458752 & i8) == 131072;
            Object objN2 = mVarA.N();
            if (z8 || objN2 == companion.a()) {
                objN2 = new c(kVar, snapshotStateList, null);
                mVarA.G(objN2);
            }
            p008n1.Function0.g(kVar, (Function2) objN2, mVarA, (i8 >> 15) & 14);
            float f6 = !snapshotStateList.isEmpty() ? f9911k : f9910j;
            int i9 = ((i8 >> 6) & 14) | (i8 & 112) | ((i8 >> 3) & 896);
            final v4<androidx.compose.ui.graphics.i0> v4VarTrackColor = j8Var.trackColor(z6, z5, mVarA, i9);
            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
            b2.e.Companion companion3 = b2.e.INSTANCE;
            androidx.compose.ui.e eVarF = i3.f(vVar.h(companion2, companion3.e()), 0.0f, 1, null);
            boolean zChanged = mVarA.changed(v4VarTrackColor);
            Object objN3 = mVarA.N();
            if (zChanged || objN3 == companion.a()) {
                objN3 = new Function1() { // from class: c1.q8
                    public final Object invoke(Object obj) {
                        return u8.u(v4VarTrackColor, (f) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.foundation.w.b(eVarF, (Function1) objN3, mVarA, 0);
            v4<androidx.compose.ui.graphics.i0> v4VarThumbColor = j8Var.thumbColor(z6, z5, mVarA, i9);
            k2 k2Var = (k2) mVarA.l(n2.h());
            float fH = h.h(((h) mVarA.l(n2.g())).getValue() + f6);
            if (!androidx.compose.ui.graphics.i0.s(v(v4VarThumbColor), z3.f10204a.a(mVarA, 6).n()) || k2Var == null) {
                z7 = true;
                mVarA.s(-674731226);
                mVarA.q();
                jV = v(v4VarThumbColor);
            } else {
                mVarA.s(-674820165);
                z7 = true;
                jV = k2Var.a(v(v4VarThumbColor), fH, mVarA, 0);
                mVarA.q();
            }
            v4<androidx.compose.ui.graphics.i0> v4VarB = p010z.t.b(jV, null, null, null, mVarA, 0, 14);
            mVarA = mVarA;
            androidx.compose.ui.e eVarH = vVar.h(companion2, companion3.h());
            boolean z9 = (i8 & 57344) == 16384 ? z7 : false;
            Object objN4 = mVarA.N();
            if (z9 || objN4 == companion.a()) {
                objN4 = new Function1() { // from class: c1.r8
                    public final Object invoke(Object obj) {
                        return u8.x(function0, (d) obj);
                    }
                };
                mVarA.G(objN4);
            }
            l3.a(androidx.compose.foundation.h.c(f2.m.b(i3.m(h1.d(f2.c(eVarH, (Function1) objN4), kVar, g6.h(false, f9904d, 0L, 4, null)), f9903c), f6, o0.h.g(), false, 0L, 0L, 24, null), w(v4VarB), o0.h.g()), mVarA, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.s8
                public final Object invoke(Object obj, Object obj2) {
                    return u8.y(vVar, z5, z6, j8Var, function0, kVar, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long t(v4<androidx.compose.ui.graphics.i0> v4Var) {
        return v4Var.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(v4 v4Var, f fVar) {
        D(fVar, t(v4Var), fVar.T1(f9901a), fVar.T1(f9902b));
        return Unit.INSTANCE;
    }

    private static final long v(v4<androidx.compose.ui.graphics.i0> v4Var) {
        return v4Var.getValue().getValue();
    }

    private static final long w(v4<androidx.compose.ui.graphics.i0> v4Var) {
        return v4Var.getValue().getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n x(Function0 function0, d dVar) {
        return n.c(n.d((((long) MathKt.roundToInt(((Number) function0.invoke()).floatValue())) << 32) | (((long) 0) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(v vVar, boolean z5, boolean z6, j8 j8Var, Function0 function0, f0.k kVar, int i6, p008n1.m mVar, int i7) {
        s(vVar, z5, z6, j8Var, function0, kVar, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
