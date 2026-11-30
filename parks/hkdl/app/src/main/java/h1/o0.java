package h1;

import android.view.KeyEvent;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p005g1.oh;
import p008k1.d3;
import p008k1.n3;
import p008k1.q3;
import q2.PointerInputChange;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a[\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001aA\u0010 \u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0002¢\u0006\u0004\b \u0010!\u001a\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\"H\u0003¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/ui/window/q;", "positionProvider", "Lkotlin/Function0;", "", "tooltip", "Lg1/oh;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Landroidx/compose/ui/Modifier;", "modifier", "onDismissRequest", "", "focusable", "enableUserInput", "hasAction", "content", "i", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function2;Lg1/oh;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lk1/o1;", "forceKeyboardFocusable", "o", "(ZLg1/oh;Lk1/o1;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Lkotlinx/coroutines/p0;", "scope", "l", "(Landroidx/compose/ui/window/q;Lg1/oh;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/p0;ZLk1/o1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "enabled", "t", "(Landroidx/compose/ui/Modifier;ZLg1/oh;)Landroidx/compose/ui/Modifier;", "", "label", "q", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLg1/oh;Lkotlinx/coroutines/p0;)Landroidx/compose/ui/Modifier;", "u", "(Landroidx/compose/ui/Modifier;ZLg1/oh;Lkotlinx/coroutines/p0;ZLk1/o1;)Landroidx/compose/ui/Modifier;", "Lk1/n3;", "w", "(Landroidx/compose/runtime/Composer;I)Lk1/n3;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,462:1\n607#2:463\n604#2,6:464\n607#2:531\n604#2,6:532\n1282#3,3:470\n1285#3,3:474\n1282#3,6:477\n1282#3,6:525\n1282#3,3:538\n1285#3,3:542\n1282#3,6:586\n1282#3,6:592\n605#4:473\n605#4:541\n70#5:483\n66#5,10:484\n77#5:524\n70#5:545\n67#5,9:546\n77#5:585\n79#6,6:494\n86#6,3:509\n89#6,2:518\n93#6:523\n79#6,6:555\n86#6,3:570\n89#6,2:579\n93#6:584\n347#7,9:500\n356#7,3:520\n347#7,9:561\n356#7,3:581\n4206#8,6:512\n4206#8,6:573\n66#9,5:598\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n*L\n105#1:463\n105#1:464,6\n148#1:531\n148#1:532,6\n105#1:470,3\n105#1:474,3\n106#1:477,6\n136#1:525,6\n148#1:538,3\n148#1:542,3\n174#1:586,6\n347#1:592,6\n105#1:473\n148#1:541\n113#1:483\n113#1:484,10\n113#1:524\n150#1:545\n150#1:546,9\n150#1:585\n113#1:494,6\n113#1:509,3\n113#1:518,2\n113#1:523\n150#1:555,6\n150#1:570,3\n150#1:579,2\n150#1:584\n113#1:500,9\n113#1:520,3\n150#1:561,9\n150#1:581,3\n113#1:512,6\n150#1:573,6\n136#1:598,5\n*E\n"})
public final class o0 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"h1/o0$a", "Lk1/m0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n*L\n1#1,69:1\n136#2:70\n*E\n"})
    public static final class a implements p008k1.m0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oh f16268a;

        public a(oh ohVar) {
            this.f16268a = ohVar;
        }

        @Override // p008k1.m0
        public void dispose() {
            this.f16268a.onDispose();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$TooltipPopup$1$1$1", f = "BasicTooltip.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f16269j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ oh f16270k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(oh ohVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f16270k = ohVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f16270k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f16269j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f16270k.dismiss();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,462:1\n1282#2,6:463\n70#3:469\n67#3,9:470\n77#3:509\n79#4,6:479\n86#4,3:494\n89#4,2:503\n93#4:508\n347#5,9:485\n356#5,3:505\n4206#6,6:497\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n*L\n189#1:463,6\n187#1:469\n187#1:470,9\n187#1:509\n187#1:479,6\n187#1:494,3\n187#1:503,2\n187#1:508\n187#1:485,9\n187#1:505,3\n187#1:497,6\n*E\n"})
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f16271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<Composer, Integer, Unit> f16272b;

        /* JADX WARN: Multi-variable type inference failed */
        c(String str, Function2<? super Composer, ? super Integer, Unit> function2) {
            this.f16271a = str;
            this.f16272b = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, p004d3.f0 f0Var) {
            p004d3.d0.j0(f0Var, p004d3.g.INSTANCE.a());
            p004d3.d0.k0(f0Var, str);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1287705660, i6, -1, "androidx.compose.material3.internal.TooltipPopup.<anonymous> (BasicTooltip.kt:186)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zChanged = composer.changed(this.f16271a);
            final String str = this.f16271a;
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: h1.p0
                    public final Object invoke(Object obj) {
                        return o0.c.c(str, (p004d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierF = p004d3.u.f(companion, false, (Function1) objO, 1, null);
            Function2<Composer, Integer, Unit> function2 = this.f16272b;
            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
            int iA = p008k1.g.a(composer, 0);
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            function2.invoke(composer, 0);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$anchorSemantics$1$1$1", f = "BasicTooltip.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f16273j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ oh f16274k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(oh ohVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f16274k = ohVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f16274k, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f16273j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                oh ohVar = this.f16274k;
                this.f16273j = 1;
                if (oh.b(ohVar, null, this, 1, null) == coroutine_suspended) {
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

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oh f16275a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1", f = "BasicTooltip.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f16276j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f16277k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ q2.j0 f16278l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ oh f16279m;

            /* JADX INFO: renamed from: h1.o0$e$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lq2/c;", "", "<anonymous>", "(Lq2/c;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1", f = "BasicTooltip.kt", i = {0, 0, 0, 0, 1, 1, 1, 2}, l = {210, 216, 238}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "isLongPressedFlow", "pass", "longPressTimeout", "$this$awaitEachGesture", "isLongPressedFlow", "pass", "isLongPressedFlow"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$0"})
            static final class C0212a extends RestrictedSuspendLambda implements Function2<q2.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                Object f16280j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                Object f16281k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                long f16282l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                int f16283m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                private /* synthetic */ Object f16284n;

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.p0 f16285o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ oh f16286p;

                /* JADX INFO: renamed from: h1.o0$e$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lq2/c;", "Lq2/a0;", "<anonymous>", "(Lq2/c;)Lq2/a0;"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$1", f = "BasicTooltip.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {})
                static final class C0213a extends RestrictedSuspendLambda implements Function2<q2.c, Continuation<? super PointerInputChange>, Object> {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    int f16287j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    private /* synthetic */ Object f16288k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    final /* synthetic */ q2.q f16289l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0213a(q2.q qVar, Continuation<? super C0213a> continuation) {
                        super(2, continuation);
                        this.f16289l = qVar;
                    }

                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(q2.c cVar, Continuation<? super PointerInputChange> continuation) {
                        return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0213a c0213a = new C0213a(this.f16289l, continuation);
                        c0213a.f16288k = obj;
                        return c0213a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f16287j;
                        if (i6 != 0) {
                            if (i6 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        ResultKt.throwOnFailure(obj);
                        q2.c cVar = (q2.c) this.f16288k;
                        q2.q qVar = this.f16289l;
                        this.f16287j = 1;
                        Object objS = p002c0.d2.s(cVar, qVar, this);
                        return objS == coroutine_suspended ? coroutine_suspended : objS;
                    }
                }

                /* JADX INFO: renamed from: h1.o0$e$a$a$b */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3", f = "BasicTooltip.kt", i = {}, l = {224, 227, 227}, m = "invokeSuspend", n = {}, s = {})
                static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    Object f16290j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    int f16291k;

                    /* JADX INFO: renamed from: l, reason: collision with root package name */
                    final /* synthetic */ ln0.d0<Boolean> f16292l;

                    /* JADX INFO: renamed from: m, reason: collision with root package name */
                    final /* synthetic */ oh f16293m;

                    /* JADX INFO: renamed from: h1.o0$e$a$a$b$a, reason: collision with other inner class name */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isLongPressed", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
                    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3$1", f = "BasicTooltip.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C0214a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: j, reason: collision with root package name */
                        int f16294j;

                        /* JADX INFO: renamed from: k, reason: collision with root package name */
                        /* synthetic */ boolean f16295k;

                        /* JADX INFO: renamed from: l, reason: collision with root package name */
                        final /* synthetic */ oh f16296l;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C0214a(oh ohVar, Continuation<? super C0214a> continuation) {
                            super(2, continuation);
                            this.f16296l = ohVar;
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C0214a c0214a = new C0214a(this.f16296l, continuation);
                            c0214a.f16295k = ((Boolean) obj).booleanValue();
                            return c0214a;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
                        }

                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.f16294j != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            if (!this.f16295k) {
                                this.f16296l.dismiss();
                            }
                            return Unit.INSTANCE;
                        }

                        public final Object invoke(boolean z6, Continuation<? super Unit> continuation) {
                            return create(Boolean.valueOf(z6), continuation).invokeSuspend(Unit.INSTANCE);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(ln0.d0<Boolean> d0Var, oh ohVar, Continuation<? super b> continuation) {
                        super(2, continuation);
                        this.f16292l = d0Var;
                        this.f16293m = ohVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new b(this.f16292l, this.f16293m, continuation);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
                    
                        if (ln0.k.l(r7, r1, r6) == r0) goto L30;
                     */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Throwable th;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f16291k;
                        try {
                            if (i6 == 0) {
                                ResultKt.throwOnFailure(obj);
                                this.f16292l.h(Boxing.boxBoolean(true));
                                oh ohVar = this.f16293m;
                                androidx.compose.foundation.r1 r1Var = androidx.compose.foundation.r1.PreventUserInput;
                                this.f16291k = 1;
                                if (ohVar.c(r1Var, this) != coroutine_suspended) {
                                }
                                return coroutine_suspended;
                            }
                            if (i6 == 1) {
                                ResultKt.throwOnFailure(obj);
                            } else {
                                if (i6 != 2) {
                                    if (i6 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    th = (Throwable) this.f16290j;
                                    ResultKt.throwOnFailure(obj);
                                    throw th;
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            return Unit.INSTANCE;
                            if (this.f16293m.isVisible()) {
                                ln0.d0<Boolean> d0Var = this.f16292l;
                                C0214a c0214a = new C0214a(this.f16293m, null);
                                this.f16291k = 2;
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            if (!this.f16293m.isVisible()) {
                                throw th2;
                            }
                            ln0.d0<Boolean> d0Var2 = this.f16292l;
                            C0214a c0214a2 = new C0214a(this.f16293m, null);
                            this.f16290j = th2;
                            this.f16291k = 3;
                            if (ln0.k.l(d0Var2, c0214a2, this) != coroutine_suspended) {
                                th = th2;
                            }
                            return coroutine_suspended;
                        }
                    }

                    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
                        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0212a(kotlinx.coroutines.p0 p0Var, oh ohVar, Continuation<? super C0212a> continuation) {
                    super(2, continuation);
                    this.f16285o = p0Var;
                    this.f16286p = ohVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(q2.c cVar, Continuation<? super Unit> continuation) {
                    return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0212a c0212a = new C0212a(this.f16285o, this.f16286p, continuation);
                    c0212a.f16284n = obj;
                    return c0212a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:35:0x00e0, code lost:
                
                    if (r0 == r6) goto L36;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0 */
                /* JADX WARN: Type inference failed for: r1v1 */
                /* JADX WARN: Type inference failed for: r1v11 */
                /* JADX WARN: Type inference failed for: r1v14, types: [ln0.c0] */
                /* JADX WARN: Type inference failed for: r1v15 */
                /* JADX WARN: Type inference failed for: r1v2, types: [ln0.c0] */
                /* JADX WARN: Type inference failed for: r1v22 */
                /* JADX WARN: Type inference failed for: r1v23 */
                /* JADX WARN: Type inference failed for: r1v24 */
                /* JADX WARN: Type inference failed for: r1v25 */
                /* JADX WARN: Type inference failed for: r1v26 */
                /* JADX WARN: Type inference failed for: r1v8 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    long jF;
                    Object objF;
                    q2.c cVar;
                    q2.q qVar;
                    ln0.d0 d0Var;
                    ln0.d0 d0Var2;
                    ?? r6;
                    Object objS;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f16283m;
                    ?? r7 = 1;
                    try {
                        if (i6 == 0) {
                            ResultKt.throwOnFailure(obj);
                            q2.c cVar2 = (q2.c) this.f16284n;
                            ln0.d0 d0VarA = ln0.s0.a(Boxing.boxBoolean(false));
                            jF = cVar2.getViewConfiguration().f();
                            q2.q qVar2 = q2.q.Initial;
                            this.f16284n = cVar2;
                            this.f16280j = d0VarA;
                            this.f16281k = qVar2;
                            this.f16282l = jF;
                            this.f16283m = 1;
                            objF = p002c0.d2.f(cVar2, false, qVar2, this, 1, null);
                            if (objF != coroutine_suspended) {
                                cVar = cVar2;
                                qVar = qVar2;
                                d0Var = d0VarA;
                            }
                            return coroutine_suspended;
                        }
                        if (i6 == 1) {
                            long j6 = this.f16282l;
                            q2.q qVar3 = (q2.q) this.f16281k;
                            d0Var = (ln0.d0) this.f16280j;
                            q2.c cVar3 = (q2.c) this.f16284n;
                            ResultKt.throwOnFailure(obj);
                            jF = j6;
                            qVar = qVar3;
                            cVar = cVar3;
                            objF = obj;
                        } else if (i6 == 2) {
                            qVar = (q2.q) this.f16281k;
                            d0Var2 = (ln0.d0) this.f16280j;
                            cVar = (q2.c) this.f16284n;
                            try {
                                ResultKt.throwOnFailure(obj);
                                r6 = d0Var2;
                            } catch (q2.r unused) {
                                kotlinx.coroutines.i.d(this.f16285o, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new b(d0Var2, this.f16286p, null), 1, (Object) null);
                                this.f16284n = d0Var2;
                                this.f16280j = null;
                                this.f16281k = null;
                                this.f16283m = 3;
                                objS = p002c0.d2.s(cVar, qVar, this);
                                r7 = d0Var2;
                            }
                        } else {
                            if (i6 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ln0.d0 d0Var3 = (ln0.d0) this.f16284n;
                            ResultKt.throwOnFailure(obj);
                            objS = obj;
                            r7 = d0Var3;
                            PointerInputChange pointerInputChange = (PointerInputChange) objS;
                            r6 = r7;
                            if (pointerInputChange != null) {
                                pointerInputChange.a();
                                r6 = r7;
                            }
                        }
                        r6.h(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                        int type = ((PointerInputChange) objF).getType();
                        q2.o0.Companion companion = q2.o0.INSTANCE;
                        if (q2.o0.g(type, companion.d()) || q2.o0.g(type, companion.c())) {
                            try {
                                C0213a c0213a = new C0213a(qVar, null);
                                this.f16284n = cVar;
                                this.f16280j = d0Var;
                                this.f16281k = qVar;
                                this.f16283m = 2;
                                if (cVar.e0(jF, c0213a, this) != coroutine_suspended) {
                                    r6 = d0Var;
                                    r6.h(Boxing.boxBoolean(false));
                                }
                            } catch (q2.r unused2) {
                                d0Var2 = d0Var;
                                kotlinx.coroutines.i.d(this.f16285o, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new b(d0Var2, this.f16286p, null), 1, (Object) null);
                                this.f16284n = d0Var2;
                                this.f16280j = null;
                                this.f16281k = null;
                                this.f16283m = 3;
                                objS = p002c0.d2.s(cVar, qVar, this);
                                r7 = d0Var2;
                            } catch (Throwable th) {
                                th = th;
                                r7 = d0Var;
                                r7.h(Boxing.boxBoolean(false));
                                throw th;
                            }
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(q2.j0 j0Var, oh ohVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16278l = j0Var;
                this.f16279m = ohVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16278l, this.f16279m, continuation);
                aVar.f16277k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16276j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f16277k;
                    q2.j0 j0Var = this.f16278l;
                    C0212a c0212a = new C0212a(p0Var, this.f16279m, null);
                    this.f16276j = 1;
                    if (p002c0.y0.d(j0Var, c0212a, this) == coroutine_suspended) {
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

        e(oh ohVar) {
            this.f16275a = ohVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(q2.j0 j0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.q0.g(new a(j0Var, this.f16275a, null), continuation);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oh f16297a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1", f = "BasicTooltip.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f16298j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f16299k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ q2.j0 f16300l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ oh f16301m;

            /* JADX INFO: renamed from: h1.o0$f$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lq2/c;", "", "<anonymous>", "(Lq2/c;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1", f = "BasicTooltip.kt", i = {0, 0}, l = {253}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "pass"}, s = {"L$0", "L$1"})
            static final class C0215a extends RestrictedSuspendLambda implements Function2<q2.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                Object f16302j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                int f16303k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                private /* synthetic */ Object f16304l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.p0 f16305m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                final /* synthetic */ oh f16306n;

                /* JADX INFO: renamed from: h1.o0$f$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1$1", f = "BasicTooltip.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
                static final class C0216a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: j, reason: collision with root package name */
                    int f16307j;

                    /* JADX INFO: renamed from: k, reason: collision with root package name */
                    final /* synthetic */ oh f16308k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0216a(oh ohVar, Continuation<? super C0216a> continuation) {
                        super(2, continuation);
                        this.f16308k = ohVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0216a(this.f16308k, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f16307j;
                        if (i6 == 0) {
                            ResultKt.throwOnFailure(obj);
                            oh ohVar = this.f16308k;
                            androidx.compose.foundation.r1 r1Var = androidx.compose.foundation.r1.UserInput;
                            this.f16307j = 1;
                            if (ohVar.c(r1Var, this) == coroutine_suspended) {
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

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0215a(kotlinx.coroutines.p0 p0Var, oh ohVar, Continuation<? super C0215a> continuation) {
                    super(2, continuation);
                    this.f16305m = p0Var;
                    this.f16306n = ohVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(q2.c cVar, Continuation<? super Unit> continuation) {
                    return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0215a c0215a = new C0215a(this.f16305m, this.f16306n, continuation);
                    c0215a.f16304l = obj;
                    return c0215a;
                }

                /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:14:0x0053  */
                /* JADX WARN: Code duplicated, block: B:16:0x0063  */
                /* JADX WARN: Code duplicated, block: B:17:0x0075  */
                /* JADX WARN: Code duplicated, block: B:19:0x007f  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                public final java.lang.Object invokeSuspend(java.lang.Object r13) {
                    /*
                        r12 = this;
                        java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r1 = r12.f16303k
                        r2 = 1
                        if (r1 == 0) goto L1f
                        if (r1 != r2) goto L17
                        java.lang.Object r1 = r12.f16302j
                        q2.q r1 = (q2.q) r1
                        java.lang.Object r3 = r12.f16304l
                        q2.c r3 = (q2.c) r3
                        kotlin.ResultKt.throwOnFailure(r13)
                        goto L36
                    L17:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L1f:
                        kotlin.ResultKt.throwOnFailure(r13)
                        java.lang.Object r13 = r12.f16304l
                        q2.c r13 = (q2.c) r13
                        q2.q r1 = q2.q.Main
                        r3 = r13
                    L29:
                        r12.f16304l = r3
                        r12.f16302j = r1
                        r12.f16303k = r2
                        java.lang.Object r13 = r3.t0(r1, r12)
                        if (r13 != r0) goto L36
                        return r0
                    L36:
                        q2.o r13 = (q2.o) r13
                        java.util.List r4 = r13.c()
                        r5 = 0
                        java.lang.Object r4 = r4.get(r5)
                        q2.a0 r4 = (q2.PointerInputChange) r4
                        int r4 = r4.getType()
                        q2.o0$a r5 = q2.o0.INSTANCE
                        int r5 = r5.b()
                        boolean r4 = q2.o0.g(r4, r5)
                        if (r4 == 0) goto L29
                        int r13 = r13.getType()
                        q2.s$a r4 = q2.s.INSTANCE
                        int r5 = r4.a()
                        boolean r5 = q2.s.i(r13, r5)
                        if (r5 == 0) goto L75
                        kotlinx.coroutines.p0 r6 = r12.f16305m
                        h1.o0$f$a$a$a r9 = new h1.o0$f$a$a$a
                        g1.oh r13 = r12.f16306n
                        r4 = 0
                        r9.<init>(r13, r4)
                        r10 = 3
                        r11 = 0
                        r7 = 0
                        r8 = 0
                        kotlinx.coroutines.i.d(r6, r7, r8, r9, r10, r11)
                        goto L29
                    L75:
                        int r4 = r4.b()
                        boolean r13 = q2.s.i(r13, r4)
                        if (r13 == 0) goto L29
                        g1.oh r13 = r12.f16306n
                        r13.dismiss()
                        goto L29
                    */
                    throw new UnsupportedOperationException("Method not decompiled: h1.o0.f.a.C0215a.invokeSuspend(java.lang.Object):java.lang.Object");
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(q2.j0 j0Var, oh ohVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16300l = j0Var;
                this.f16301m = ohVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16300l, this.f16301m, continuation);
                aVar.f16299k = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16298j;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f16299k;
                    q2.j0 j0Var = this.f16300l;
                    C0215a c0215a = new C0215a(p0Var, this.f16301m, null);
                    this.f16298j = 1;
                    if (j0Var.X0(c0215a, this) == coroutine_suspended) {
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

        f(oh ohVar) {
            this.f16297a = ohVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(q2.j0 j0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.q0.g(new a(j0Var, this.f16297a, null), continuation);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$keyboardBehavior$1$1", f = "BasicTooltip.kt", i = {}, l = {301}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f16309j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ d2.q f16310k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ oh f16311l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(d2.q qVar, oh ohVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f16310k = qVar;
            this.f16311l = ohVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f16310k, this.f16311l, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f16309j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f16310k.isFocused()) {
                    oh ohVar = this.f16311l;
                    androidx.compose.foundation.r1 r1Var = androidx.compose.foundation.r1.PreventUserInput;
                    this.f16309j = 1;
                    if (ohVar.c(r1Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.f16311l.isVisible() && !this.f16310k.isFocused()) {
                this.f16311l.dismiss();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h implements Function1<o2.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ oh f16312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p008k1.o1<Boolean> f16313b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f16314c;

        h(oh ohVar, p008k1.o1<Boolean> o1Var, boolean z6) {
            this.f16312a = ohVar;
            this.f16313b = o1Var;
            this.f16314c = z6;
        }

        public final Boolean a(KeyEvent keyEvent) {
            if (!this.f16312a.isVisible()) {
                this.f16313b.setValue(Boolean.FALSE);
            }
            if (!this.f16314c || !o2.c.e(o2.d.b(keyEvent), o2.c.INSTANCE.a()) || !o2.a.q(o2.d.a(keyEvent), o2.a.INSTANCE.o()) || !this.f16312a.isVisible()) {
                return Boolean.FALSE;
            }
            p008k1.o1<Boolean> o1Var = this.f16313b;
            Boolean bool = Boolean.TRUE;
            o1Var.setValue(bool);
            return bool;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((o2.b) obj).getNativeKeyEvent());
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0126  */
    /* JADX WARN: Code duplicated, block: B:103:0x0129  */
    /* JADX WARN: Code duplicated, block: B:106:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0134  */
    /* JADX WARN: Code duplicated, block: B:108:0x0139  */
    /* JADX WARN: Code duplicated, block: B:111:0x013e  */
    /* JADX WARN: Code duplicated, block: B:112:0x0140  */
    /* JADX WARN: Code duplicated, block: B:114:0x0143  */
    /* JADX WARN: Code duplicated, block: B:116:0x0146  */
    /* JADX WARN: Code duplicated, block: B:117:0x0149  */
    /* JADX WARN: Code duplicated, block: B:119:0x014d  */
    /* JADX WARN: Code duplicated, block: B:120:0x014f  */
    /* JADX WARN: Code duplicated, block: B:123:0x0157  */
    /* JADX WARN: Code duplicated, block: B:126:0x016c  */
    /* JADX WARN: Code duplicated, block: B:129:0x0182  */
    /* JADX WARN: Code duplicated, block: B:132:0x0190  */
    /* JADX WARN: Code duplicated, block: B:137:0x01af  */
    /* JADX WARN: Code duplicated, block: B:140:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:143:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:147:0x0207  */
    /* JADX WARN: Code duplicated, block: B:149:0x0215  */
    /* JADX WARN: Code duplicated, block: B:152:0x0232  */
    /* JADX WARN: Code duplicated, block: B:154:0x023a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:157:0x0240  */
    /* JADX WARN: Code duplicated, block: B:159:0x026b  */
    /* JADX WARN: Code duplicated, block: B:162:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:170:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:172:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:175:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:178:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:181:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:27:0x004f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:91:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x0106  */
    /* JADX WARN: Code duplicated, block: B:95:0x010a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0112  */
    /* JADX WARN: Code duplicated, block: B:98:0x0115  */
    public static final void i(final androidx.compose.ui.window.q qVar, final Function2<? super Composer, ? super Integer, Unit> function2, oh ohVar, Modifier modifier, Function0<Unit> function0, boolean z6, boolean z7, boolean z8, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        Function2<? super Composer, ? super Integer, Unit> function4;
        boolean zR;
        int i9;
        int i10;
        Modifier modifier2;
        int i11;
        int i12;
        Function0<Unit> function1;
        int i13;
        int i14;
        int i15;
        boolean z9;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z10;
        boolean z11;
        final oh ohVar2;
        final boolean z12;
        final Modifier modifier3;
        final Function0<Unit> function5;
        final boolean z13;
        final boolean z14;
        d3 d3VarF;
        Modifier modifier4;
        Function0<Unit> function6;
        boolean z15;
        boolean z16;
        Object objO;
        Composer.Companion companion;
        kotlinx.coroutines.p0 p0Var;
        Object objO2;
        p008k1.o1 o1Var;
        boolean z17;
        int iA;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        p008k1.o1 o1Var2;
        Object objO3;
        boolean z18;
        Composer composerD = composer.D(-1221877520);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(qVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) == 0) {
            if ((i6 & 48) == 0) {
                function4 = function2;
                i8 |= composerD.R(function4) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if ((i6 & 512) == 0) {
                    zR = composerD.changed(ohVar);
                } else {
                    zR = composerD.R(ohVar);
                }
                if (zR) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            i10 = i7 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
                        i11 = 2048;
                    } else {
                        i11 = 1024;
                    }
                    i8 |= i11;
                }
                i12 = i7 & 16;
                if (i12 != 0) {
                    if ((i6 & 24576) == 0) {
                        function1 = function0;
                        if (composerD.R(function1)) {
                            i13 = 16384;
                        } else {
                            i13 = 8192;
                        }
                        i8 |= i13;
                    }
                    i14 = i7 & 32;
                    if (i14 != 0) {
                        i8 |= 196608;
                        i15 = 196608;
                        z9 = z6;
                    } else {
                        i15 = 196608;
                        z9 = z6;
                        if ((i6 & 196608) == 0) {
                            if (composerD.w(z9)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i8 |= i16;
                        }
                    }
                    i17 = i7 & 64;
                    if (i17 != 0) {
                        i8 |= 1572864;
                    } else if ((i6 & 1572864) == 0) {
                        if (composerD.w(z7)) {
                            i18 = 1048576;
                        } else {
                            i18 = 524288;
                        }
                        i8 |= i18;
                    }
                    i19 = i7 & 128;
                    if (i19 != 0) {
                        i8 |= 12582912;
                    } else if ((i6 & 12582912) == 0) {
                        if (composerD.w(z8)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((i7 & 256) != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (composerD.R(function3)) {
                                i21 = 67108864;
                            } else {
                                i21 = 33554432;
                            }
                            i8 |= i21;
                        }
                        z10 = true;
                        if ((i8 & 38347923) != 38347922) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (composerD.g(z11, i8 & 1)) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i12 != 0) {
                                function6 = null;
                            } else {
                                function6 = function1;
                            }
                            if (i14 != 0) {
                                z9 = false;
                            }
                            if (i17 != 0) {
                                z15 = true;
                            } else {
                                z15 = z7;
                            }
                            if (i19 != 0) {
                                z16 = false;
                            } else {
                                z16 = z8;
                            }
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                            }
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                                composerD.I(objO);
                            }
                            p0Var = (kotlinx.coroutines.p0) objO;
                            objO2 = composerD.O();
                            if (objO2 == companion.a()) {
                                objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                                composerD.I(objO2);
                            }
                            o1Var = (p008k1.o1) objO2;
                            if (z16 || !(w(composerD, 0).getValue().booleanValue() || ((Boolean) o1Var.getValue()).booleanValue())) {
                                z17 = false;
                            } else {
                                z17 = true;
                            }
                            Modifier.Companion companion2 = Modifier.INSTANCE;
                            u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                            iA = p008k1.g.a(composerD, 0);
                            p008k1.c0 c0VarI = composerD.i();
                            Modifier modifierE = androidx.compose.ui.c.e(composerD, companion2);
                            w2.g.Companion companion3 = w2.g.INSTANCE;
                            boolean z19 = z17;
                            function0A = companion3.a();
                            if (composerD.E() == null) {
                                p008k1.g.d();
                            }
                            composerD.n();
                            if (composerD.getInserting()) {
                                composerD.V(function0A);
                            } else {
                                composerD.j();
                            }
                            composerA = q3.a(composerD);
                            q3.b(composerA, d0VarI, companion3.e());
                            q3.b(composerA, c0VarI, companion3.g());
                            function2B = companion3.b();
                            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                                composerA.I(Integer.valueOf(iA));
                                composerA.e(Integer.valueOf(iA), function2B);
                            }
                            q3.b(composerA, modifierE, companion3.f());
                            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                            if (ohVar.isVisible()) {
                                composerD.v(-1891243071);
                                if (!z9 || z19) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                Function2<? super Composer, ? super Integer, Unit> function7 = function4;
                                o1Var2 = o1Var;
                                l(qVar, ohVar, function6, p0Var, z18, o1Var2, function7, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                                composerD = composerD;
                                composerD.t();
                            } else {
                                o1Var2 = o1Var;
                                composerD.v(-1890863476);
                                composerD.t();
                            }
                            int i22 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                            ohVar2 = ohVar;
                            boolean z20 = z15;
                            boolean z21 = z16;
                            modifier3 = modifier4;
                            o(z20, ohVar2, o1Var2, z21, modifier3, function3, composerD, i22, 0);
                            composerD.l();
                            if ((i8 & 896) != 256 && ((i8 & 512) == 0 || !composerD.R(ohVar2))) {
                                z10 = false;
                            }
                            objO3 = composerD.O();
                            if (z10 || objO3 == companion.a()) {
                                objO3 = new Function1() { // from class: h1.j0
                                    public final Object invoke(Object obj) {
                                        return o0.j(ohVar2, (p008k1.n0) obj);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            z12 = z20;
                            z13 = z21;
                            function5 = function6;
                        } else {
                            ohVar2 = ohVar;
                            composerD.r();
                            z12 = z7;
                            modifier3 = modifier2;
                            function5 = function1;
                            z13 = z8;
                        }
                        Composer composer2 = composerD;
                        z14 = z9;
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            final oh ohVar3 = ohVar2;
                            d3VarF.a(new Function2() { // from class: h1.k0
                                public final Object invoke(Object obj, Object obj2) {
                                    return o0.k(qVar, function2, ohVar3, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    z10 = true;
                    if ((i8 & 38347923) != 38347922) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (composerD.g(z11, i8 & 1)) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i14 != 0) {
                            z9 = false;
                        }
                        if (i17 != 0) {
                            z15 = true;
                        } else {
                            z15 = z7;
                        }
                        if (i19 != 0) {
                            z16 = false;
                        } else {
                            z16 = z8;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        p0Var = (kotlinx.coroutines.p0) objO;
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (p008k1.o1) objO2;
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                        iA = p008k1.g.a(composerD, 0);
                        p008k1.c0 c0VarI2 = composerD.i();
                        Modifier modifierE2 = androidx.compose.ui.c.e(composerD, companion4);
                        w2.g.Companion companion5 = w2.g.INSTANCE;
                        boolean z110 = z17;
                        function0A = companion5.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI2, companion5.e());
                        q3.b(composerA, c0VarI2, companion5.g());
                        function2B = companion5.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE2, companion5.f());
                        androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.f3649a;
                        if (ohVar.isVisible()) {
                            composerD.v(-1891243071);
                            if (z9) {
                                z18 = true;
                            } else {
                                z18 = true;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function8 = function4;
                            o1Var2 = o1Var;
                            l(qVar, ohVar, function6, p0Var, z18, o1Var2, function8, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                            composerD = composerD;
                            composerD.t();
                        } else {
                            o1Var2 = o1Var;
                            composerD.v(-1890863476);
                            composerD.t();
                        }
                        int i23 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                        ohVar2 = ohVar;
                        boolean z22 = z15;
                        boolean z23 = z16;
                        modifier3 = modifier4;
                        o(z22, ohVar2, o1Var2, z23, modifier3, function3, composerD, i23, 0);
                        composerD.l();
                        if ((i8 & 896) != 256) {
                            z10 = false;
                        }
                        objO3 = composerD.O();
                        if (z10) {
                            objO3 = new Function1() { // from class: h1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(ohVar2, (p008k1.n0) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: h1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(ohVar2, (p008k1.n0) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z12 = z22;
                        z13 = z23;
                        function5 = function6;
                    } else {
                        ohVar2 = ohVar;
                        composerD.r();
                        z12 = z7;
                        modifier3 = modifier2;
                        function5 = function1;
                        z13 = z8;
                    }
                    Composer composer3 = composerD;
                    z14 = z9;
                    d3VarF = composer3.F();
                    if (d3VarF != null) {
                        final oh ohVar4 = ohVar2;
                        d3VarF.a(new Function2() { // from class: h1.k0
                            public final Object invoke(Object obj, Object obj2) {
                                return o0.k(qVar, function2, ohVar4, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                function1 = function0;
                i14 = i7 & 32;
                if (i14 != 0) {
                    i8 |= 196608;
                    i15 = 196608;
                    z9 = z6;
                } else {
                    i15 = 196608;
                    z9 = z6;
                    if ((i6 & 196608) == 0) {
                        if (composerD.w(z9)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                }
                i17 = i7 & 64;
                if (i17 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.w(z7)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
                i19 = i7 & 128;
                if (i19 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.w(z8)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i8 |= i21;
                    }
                    z10 = true;
                    if ((i8 & 38347923) != 38347922) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (composerD.g(z11, i8 & 1)) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i14 != 0) {
                            z9 = false;
                        }
                        if (i17 != 0) {
                            z15 = true;
                        } else {
                            z15 = z7;
                        }
                        if (i19 != 0) {
                            z16 = false;
                        } else {
                            z16 = z8;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        p0Var = (kotlinx.coroutines.p0) objO;
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (p008k1.o1) objO2;
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Modifier.Companion companion6 = Modifier.INSTANCE;
                        u2.d0 d0VarI3 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                        iA = p008k1.g.a(composerD, 0);
                        p008k1.c0 c0VarI3 = composerD.i();
                        Modifier modifierE3 = androidx.compose.ui.c.e(composerD, companion6);
                        w2.g.Companion companion7 = w2.g.INSTANCE;
                        boolean z111 = z17;
                        function0A = companion7.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI3, companion7.e());
                        q3.b(composerA, c0VarI3, companion7.g());
                        function2B = companion7.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE3, companion7.f());
                        androidx.compose.foundation.layout.v vVar3 = androidx.compose.foundation.layout.v.f3649a;
                        if (ohVar.isVisible()) {
                            composerD.v(-1891243071);
                            if (z9) {
                                z18 = true;
                            } else {
                                z18 = true;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function9 = function4;
                            o1Var2 = o1Var;
                            l(qVar, ohVar, function6, p0Var, z18, o1Var2, function9, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                            composerD = composerD;
                            composerD.t();
                        } else {
                            o1Var2 = o1Var;
                            composerD.v(-1890863476);
                            composerD.t();
                        }
                        int i24 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                        ohVar2 = ohVar;
                        boolean z24 = z15;
                        boolean z25 = z16;
                        modifier3 = modifier4;
                        o(z24, ohVar2, o1Var2, z25, modifier3, function3, composerD, i24, 0);
                        composerD.l();
                        if ((i8 & 896) != 256) {
                            z10 = false;
                        }
                        objO3 = composerD.O();
                        if (z10) {
                            objO3 = new Function1() { // from class: h1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(ohVar2, (p008k1.n0) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: h1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(ohVar2, (p008k1.n0) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z12 = z24;
                        z13 = z25;
                        function5 = function6;
                    } else {
                        ohVar2 = ohVar;
                        composerD.r();
                        z12 = z7;
                        modifier3 = modifier2;
                        function5 = function1;
                        z13 = z8;
                    }
                    Composer composer4 = composerD;
                    z14 = z9;
                    d3VarF = composer4.F();
                    if (d3VarF != null) {
                        final oh ohVar5 = ohVar2;
                        d3VarF.a(new Function2() { // from class: h1.k0
                            public final Object invoke(Object obj, Object obj2) {
                                return o0.k(qVar, function2, ohVar5, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                z10 = true;
                if ((i8 & 38347923) != 38347922) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (composerD.g(z11, i8 & 1)) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z9 = false;
                    }
                    if (i17 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i19 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    p0Var = (kotlinx.coroutines.p0) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (p008k1.o1) objO2;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Modifier.Companion companion8 = Modifier.INSTANCE;
                    u2.d0 d0VarI4 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                    iA = p008k1.g.a(composerD, 0);
                    p008k1.c0 c0VarI4 = composerD.i();
                    Modifier modifierE4 = androidx.compose.ui.c.e(composerD, companion8);
                    w2.g.Companion companion9 = w2.g.INSTANCE;
                    boolean z112 = z17;
                    function0A = companion9.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI4, companion9.e());
                    q3.b(composerA, c0VarI4, companion9.g());
                    function2B = companion9.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE4, companion9.f());
                    androidx.compose.foundation.layout.v vVar4 = androidx.compose.foundation.layout.v.f3649a;
                    if (ohVar.isVisible()) {
                        composerD.v(-1891243071);
                        if (z9) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function10 = function4;
                        o1Var2 = o1Var;
                        l(qVar, ohVar, function6, p0Var, z18, o1Var2, function10, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        composerD = composerD;
                        composerD.t();
                    } else {
                        o1Var2 = o1Var;
                        composerD.v(-1890863476);
                        composerD.t();
                    }
                    int i25 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    ohVar2 = ohVar;
                    boolean z26 = z15;
                    boolean z27 = z16;
                    modifier3 = modifier4;
                    o(z26, ohVar2, o1Var2, z27, modifier3, function3, composerD, i25, 0);
                    composerD.l();
                    if ((i8 & 896) != 256) {
                        z10 = false;
                    }
                    objO3 = composerD.O();
                    if (z10) {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z12 = z26;
                    z13 = z27;
                    function5 = function6;
                } else {
                    ohVar2 = ohVar;
                    composerD.r();
                    z12 = z7;
                    modifier3 = modifier2;
                    function5 = function1;
                    z13 = z8;
                }
                Composer composer5 = composerD;
                z14 = z9;
                d3VarF = composer5.F();
                if (d3VarF != null) {
                    final oh ohVar6 = ohVar2;
                    d3VarF.a(new Function2() { // from class: h1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, ohVar6, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            modifier2 = modifier;
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    function1 = function0;
                    if (composerD.R(function1)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                i14 = i7 & 32;
                if (i14 != 0) {
                    i8 |= 196608;
                    i15 = 196608;
                    z9 = z6;
                } else {
                    i15 = 196608;
                    z9 = z6;
                    if ((i6 & 196608) == 0) {
                        if (composerD.w(z9)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                }
                i17 = i7 & 64;
                if (i17 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.w(z7)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
                i19 = i7 & 128;
                if (i19 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.w(z8)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i8 |= i21;
                    }
                    z10 = true;
                    if ((i8 & 38347923) != 38347922) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (composerD.g(z11, i8 & 1)) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i14 != 0) {
                            z9 = false;
                        }
                        if (i17 != 0) {
                            z15 = true;
                        } else {
                            z15 = z7;
                        }
                        if (i19 != 0) {
                            z16 = false;
                        } else {
                            z16 = z8;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        p0Var = (kotlinx.coroutines.p0) objO;
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (p008k1.o1) objO2;
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Modifier.Companion companion10 = Modifier.INSTANCE;
                        u2.d0 d0VarI5 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                        iA = p008k1.g.a(composerD, 0);
                        p008k1.c0 c0VarI5 = composerD.i();
                        Modifier modifierE5 = androidx.compose.ui.c.e(composerD, companion10);
                        w2.g.Companion companion11 = w2.g.INSTANCE;
                        boolean z113 = z17;
                        function0A = companion11.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI5, companion11.e());
                        q3.b(composerA, c0VarI5, companion11.g());
                        function2B = companion11.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE5, companion11.f());
                        androidx.compose.foundation.layout.v vVar5 = androidx.compose.foundation.layout.v.f3649a;
                        if (ohVar.isVisible()) {
                            composerD.v(-1891243071);
                            if (z9) {
                                z18 = true;
                            } else {
                                z18 = true;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function11 = function4;
                            o1Var2 = o1Var;
                            l(qVar, ohVar, function6, p0Var, z18, o1Var2, function11, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                            composerD = composerD;
                            composerD.t();
                        } else {
                            o1Var2 = o1Var;
                            composerD.v(-1890863476);
                            composerD.t();
                        }
                        int i26 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                        ohVar2 = ohVar;
                        boolean z28 = z15;
                        boolean z29 = z16;
                        modifier3 = modifier4;
                        o(z28, ohVar2, o1Var2, z29, modifier3, function3, composerD, i26, 0);
                        composerD.l();
                        if ((i8 & 896) != 256) {
                            z10 = false;
                        }
                        objO3 = composerD.O();
                        if (z10) {
                            objO3 = new Function1() { // from class: h1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(ohVar2, (p008k1.n0) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: h1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(ohVar2, (p008k1.n0) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z12 = z28;
                        z13 = z29;
                        function5 = function6;
                    } else {
                        ohVar2 = ohVar;
                        composerD.r();
                        z12 = z7;
                        modifier3 = modifier2;
                        function5 = function1;
                        z13 = z8;
                    }
                    Composer composer6 = composerD;
                    z14 = z9;
                    d3VarF = composer6.F();
                    if (d3VarF != null) {
                        final oh ohVar7 = ohVar2;
                        d3VarF.a(new Function2() { // from class: h1.k0
                            public final Object invoke(Object obj, Object obj2) {
                                return o0.k(qVar, function2, ohVar7, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                z10 = true;
                if ((i8 & 38347923) != 38347922) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (composerD.g(z11, i8 & 1)) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z9 = false;
                    }
                    if (i17 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i19 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    p0Var = (kotlinx.coroutines.p0) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (p008k1.o1) objO2;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Modifier.Companion companion12 = Modifier.INSTANCE;
                    u2.d0 d0VarI6 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                    iA = p008k1.g.a(composerD, 0);
                    p008k1.c0 c0VarI6 = composerD.i();
                    Modifier modifierE6 = androidx.compose.ui.c.e(composerD, companion12);
                    w2.g.Companion companion13 = w2.g.INSTANCE;
                    boolean z114 = z17;
                    function0A = companion13.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI6, companion13.e());
                    q3.b(composerA, c0VarI6, companion13.g());
                    function2B = companion13.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE6, companion13.f());
                    androidx.compose.foundation.layout.v vVar6 = androidx.compose.foundation.layout.v.f3649a;
                    if (ohVar.isVisible()) {
                        composerD.v(-1891243071);
                        if (z9) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function12 = function4;
                        o1Var2 = o1Var;
                        l(qVar, ohVar, function6, p0Var, z18, o1Var2, function12, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        composerD = composerD;
                        composerD.t();
                    } else {
                        o1Var2 = o1Var;
                        composerD.v(-1890863476);
                        composerD.t();
                    }
                    int i27 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    ohVar2 = ohVar;
                    boolean z210 = z15;
                    boolean z211 = z16;
                    modifier3 = modifier4;
                    o(z210, ohVar2, o1Var2, z211, modifier3, function3, composerD, i27, 0);
                    composerD.l();
                    if ((i8 & 896) != 256) {
                        z10 = false;
                    }
                    objO3 = composerD.O();
                    if (z10) {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z12 = z210;
                    z13 = z211;
                    function5 = function6;
                } else {
                    ohVar2 = ohVar;
                    composerD.r();
                    z12 = z7;
                    modifier3 = modifier2;
                    function5 = function1;
                    z13 = z8;
                }
                Composer composer7 = composerD;
                z14 = z9;
                d3VarF = composer7.F();
                if (d3VarF != null) {
                    final oh ohVar8 = ohVar2;
                    d3VarF.a(new Function2() { // from class: h1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, ohVar8, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function1 = function0;
            i14 = i7 & 32;
            if (i14 != 0) {
                i8 |= 196608;
                i15 = 196608;
                z9 = z6;
            } else {
                i15 = 196608;
                z9 = z6;
                if ((i6 & 196608) == 0) {
                    if (composerD.w(z9)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
            }
            i17 = i7 & 64;
            if (i17 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.w(z7)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i8 |= i18;
            }
            i19 = i7 & 128;
            if (i19 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.w(z8)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                z10 = true;
                if ((i8 & 38347923) != 38347922) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (composerD.g(z11, i8 & 1)) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z9 = false;
                    }
                    if (i17 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i19 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    p0Var = (kotlinx.coroutines.p0) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (p008k1.o1) objO2;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Modifier.Companion companion14 = Modifier.INSTANCE;
                    u2.d0 d0VarI7 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                    iA = p008k1.g.a(composerD, 0);
                    p008k1.c0 c0VarI7 = composerD.i();
                    Modifier modifierE7 = androidx.compose.ui.c.e(composerD, companion14);
                    w2.g.Companion companion15 = w2.g.INSTANCE;
                    boolean z115 = z17;
                    function0A = companion15.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI7, companion15.e());
                    q3.b(composerA, c0VarI7, companion15.g());
                    function2B = companion15.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE7, companion15.f());
                    androidx.compose.foundation.layout.v vVar7 = androidx.compose.foundation.layout.v.f3649a;
                    if (ohVar.isVisible()) {
                        composerD.v(-1891243071);
                        if (z9) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function13 = function4;
                        o1Var2 = o1Var;
                        l(qVar, ohVar, function6, p0Var, z18, o1Var2, function13, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        composerD = composerD;
                        composerD.t();
                    } else {
                        o1Var2 = o1Var;
                        composerD.v(-1890863476);
                        composerD.t();
                    }
                    int i28 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    ohVar2 = ohVar;
                    boolean z212 = z15;
                    boolean z213 = z16;
                    modifier3 = modifier4;
                    o(z212, ohVar2, o1Var2, z213, modifier3, function3, composerD, i28, 0);
                    composerD.l();
                    if ((i8 & 896) != 256) {
                        z10 = false;
                    }
                    objO3 = composerD.O();
                    if (z10) {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z12 = z212;
                    z13 = z213;
                    function5 = function6;
                } else {
                    ohVar2 = ohVar;
                    composerD.r();
                    z12 = z7;
                    modifier3 = modifier2;
                    function5 = function1;
                    z13 = z8;
                }
                Composer composer8 = composerD;
                z14 = z9;
                d3VarF = composer8.F();
                if (d3VarF != null) {
                    final oh ohVar9 = ohVar2;
                    d3VarF.a(new Function2() { // from class: h1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, ohVar9, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            z10 = true;
            if ((i8 & 38347923) != 38347922) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (composerD.g(z11, i8 & 1)) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i14 != 0) {
                    z9 = false;
                }
                if (i17 != 0) {
                    z15 = true;
                } else {
                    z15 = z7;
                }
                if (i19 != 0) {
                    z16 = false;
                } else {
                    z16 = z8;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                p0Var = (kotlinx.coroutines.p0) objO;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                    composerD.I(objO2);
                }
                o1Var = (p008k1.o1) objO2;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                Modifier.Companion companion16 = Modifier.INSTANCE;
                u2.d0 d0VarI8 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI8 = composerD.i();
                Modifier modifierE8 = androidx.compose.ui.c.e(composerD, companion16);
                w2.g.Companion companion17 = w2.g.INSTANCE;
                boolean z116 = z17;
                function0A = companion17.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI8, companion17.e());
                q3.b(composerA, c0VarI8, companion17.g());
                function2B = companion17.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE8, companion17.f());
                androidx.compose.foundation.layout.v vVar8 = androidx.compose.foundation.layout.v.f3649a;
                if (ohVar.isVisible()) {
                    composerD.v(-1891243071);
                    if (z9) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function14 = function4;
                    o1Var2 = o1Var;
                    l(qVar, ohVar, function6, p0Var, z18, o1Var2, function14, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                    composerD = composerD;
                    composerD.t();
                } else {
                    o1Var2 = o1Var;
                    composerD.v(-1890863476);
                    composerD.t();
                }
                int i29 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                ohVar2 = ohVar;
                boolean z214 = z15;
                boolean z215 = z16;
                modifier3 = modifier4;
                o(z214, ohVar2, o1Var2, z215, modifier3, function3, composerD, i29, 0);
                composerD.l();
                if ((i8 & 896) != 256) {
                    z10 = false;
                }
                objO3 = composerD.O();
                if (z10) {
                    objO3 = new Function1() { // from class: h1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(ohVar2, (p008k1.n0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: h1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(ohVar2, (p008k1.n0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z12 = z214;
                z13 = z215;
                function5 = function6;
            } else {
                ohVar2 = ohVar;
                composerD.r();
                z12 = z7;
                modifier3 = modifier2;
                function5 = function1;
                z13 = z8;
            }
            Composer composer9 = composerD;
            z14 = z9;
            d3VarF = composer9.F();
            if (d3VarF != null) {
                final oh ohVar10 = ohVar2;
                d3VarF.a(new Function2() { // from class: h1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.k(qVar, function2, ohVar10, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        function4 = function2;
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            if ((i6 & 512) == 0) {
                zR = composerD.changed(ohVar);
            } else {
                zR = composerD.R(ohVar);
            }
            if (zR) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        i10 = i7 & 8;
        if (i10 != 0) {
            if ((i6 & 3072) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
                    i11 = 2048;
                } else {
                    i11 = 1024;
                }
                i8 |= i11;
            }
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    function1 = function0;
                    if (composerD.R(function1)) {
                        i13 = 16384;
                    } else {
                        i13 = 8192;
                    }
                    i8 |= i13;
                }
                i14 = i7 & 32;
                if (i14 != 0) {
                    i8 |= 196608;
                    i15 = 196608;
                    z9 = z6;
                } else {
                    i15 = 196608;
                    z9 = z6;
                    if ((i6 & 196608) == 0) {
                        if (composerD.w(z9)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i8 |= i16;
                    }
                }
                i17 = i7 & 64;
                if (i17 != 0) {
                    i8 |= 1572864;
                } else if ((i6 & 1572864) == 0) {
                    if (composerD.w(z7)) {
                        i18 = 1048576;
                    } else {
                        i18 = 524288;
                    }
                    i8 |= i18;
                }
                i19 = i7 & 128;
                if (i19 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.w(z8)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.R(function3)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i8 |= i21;
                    }
                    z10 = true;
                    if ((i8 & 38347923) != 38347922) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (composerD.g(z11, i8 & 1)) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i12 != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i14 != 0) {
                            z9 = false;
                        }
                        if (i17 != 0) {
                            z15 = true;
                        } else {
                            z15 = z7;
                        }
                        if (i19 != 0) {
                            z16 = false;
                        } else {
                            z16 = z8;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                        }
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                            composerD.I(objO);
                        }
                        p0Var = (kotlinx.coroutines.p0) objO;
                        objO2 = composerD.O();
                        if (objO2 == companion.a()) {
                            objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                            composerD.I(objO2);
                        }
                        o1Var = (p008k1.o1) objO2;
                        if (z16) {
                            z17 = false;
                        } else {
                            z17 = false;
                        }
                        Modifier.Companion companion18 = Modifier.INSTANCE;
                        u2.d0 d0VarI9 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                        iA = p008k1.g.a(composerD, 0);
                        p008k1.c0 c0VarI9 = composerD.i();
                        Modifier modifierE9 = androidx.compose.ui.c.e(composerD, companion18);
                        w2.g.Companion companion19 = w2.g.INSTANCE;
                        boolean z117 = z17;
                        function0A = companion19.a();
                        if (composerD.E() == null) {
                            p008k1.g.d();
                        }
                        composerD.n();
                        if (composerD.getInserting()) {
                            composerD.V(function0A);
                        } else {
                            composerD.j();
                        }
                        composerA = q3.a(composerD);
                        q3.b(composerA, d0VarI9, companion19.e());
                        q3.b(composerA, c0VarI9, companion19.g());
                        function2B = companion19.b();
                        if (composerA.getInserting()) {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iA));
                            composerA.e(Integer.valueOf(iA), function2B);
                        }
                        q3.b(composerA, modifierE9, companion19.f());
                        androidx.compose.foundation.layout.v vVar9 = androidx.compose.foundation.layout.v.f3649a;
                        if (ohVar.isVisible()) {
                            composerD.v(-1891243071);
                            if (z9) {
                                z18 = true;
                            } else {
                                z18 = true;
                            }
                            Function2<? super Composer, ? super Integer, Unit> function15 = function4;
                            o1Var2 = o1Var;
                            l(qVar, ohVar, function6, p0Var, z18, o1Var2, function15, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                            composerD = composerD;
                            composerD.t();
                        } else {
                            o1Var2 = o1Var;
                            composerD.v(-1890863476);
                            composerD.t();
                        }
                        int i210 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                        ohVar2 = ohVar;
                        boolean z216 = z15;
                        boolean z217 = z16;
                        modifier3 = modifier4;
                        o(z216, ohVar2, o1Var2, z217, modifier3, function3, composerD, i210, 0);
                        composerD.l();
                        if ((i8 & 896) != 256) {
                            z10 = false;
                        }
                        objO3 = composerD.O();
                        if (z10) {
                            objO3 = new Function1() { // from class: h1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(ohVar2, (p008k1.n0) obj);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: h1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(ohVar2, (p008k1.n0) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z12 = z216;
                        z13 = z217;
                        function5 = function6;
                    } else {
                        ohVar2 = ohVar;
                        composerD.r();
                        z12 = z7;
                        modifier3 = modifier2;
                        function5 = function1;
                        z13 = z8;
                    }
                    Composer composer10 = composerD;
                    z14 = z9;
                    d3VarF = composer10.F();
                    if (d3VarF != null) {
                        final oh ohVar11 = ohVar2;
                        d3VarF.a(new Function2() { // from class: h1.k0
                            public final Object invoke(Object obj, Object obj2) {
                                return o0.k(qVar, function2, ohVar11, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                z10 = true;
                if ((i8 & 38347923) != 38347922) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (composerD.g(z11, i8 & 1)) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z9 = false;
                    }
                    if (i17 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i19 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    p0Var = (kotlinx.coroutines.p0) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (p008k1.o1) objO2;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Modifier.Companion companion110 = Modifier.INSTANCE;
                    u2.d0 d0VarI10 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                    iA = p008k1.g.a(composerD, 0);
                    p008k1.c0 c0VarI10 = composerD.i();
                    Modifier modifierE10 = androidx.compose.ui.c.e(composerD, companion110);
                    w2.g.Companion companion111 = w2.g.INSTANCE;
                    boolean z118 = z17;
                    function0A = companion111.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI10, companion111.e());
                    q3.b(composerA, c0VarI10, companion111.g());
                    function2B = companion111.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE10, companion111.f());
                    androidx.compose.foundation.layout.v vVar10 = androidx.compose.foundation.layout.v.f3649a;
                    if (ohVar.isVisible()) {
                        composerD.v(-1891243071);
                        if (z9) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function16 = function4;
                        o1Var2 = o1Var;
                        l(qVar, ohVar, function6, p0Var, z18, o1Var2, function16, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        composerD = composerD;
                        composerD.t();
                    } else {
                        o1Var2 = o1Var;
                        composerD.v(-1890863476);
                        composerD.t();
                    }
                    int i211 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    ohVar2 = ohVar;
                    boolean z218 = z15;
                    boolean z219 = z16;
                    modifier3 = modifier4;
                    o(z218, ohVar2, o1Var2, z219, modifier3, function3, composerD, i211, 0);
                    composerD.l();
                    if ((i8 & 896) != 256) {
                        z10 = false;
                    }
                    objO3 = composerD.O();
                    if (z10) {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z12 = z218;
                    z13 = z219;
                    function5 = function6;
                } else {
                    ohVar2 = ohVar;
                    composerD.r();
                    z12 = z7;
                    modifier3 = modifier2;
                    function5 = function1;
                    z13 = z8;
                }
                Composer composer11 = composerD;
                z14 = z9;
                d3VarF = composer11.F();
                if (d3VarF != null) {
                    final oh ohVar12 = ohVar2;
                    d3VarF.a(new Function2() { // from class: h1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, ohVar12, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            function1 = function0;
            i14 = i7 & 32;
            if (i14 != 0) {
                i8 |= 196608;
                i15 = 196608;
                z9 = z6;
            } else {
                i15 = 196608;
                z9 = z6;
                if ((i6 & 196608) == 0) {
                    if (composerD.w(z9)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
            }
            i17 = i7 & 64;
            if (i17 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.w(z7)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i8 |= i18;
            }
            i19 = i7 & 128;
            if (i19 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.w(z8)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                z10 = true;
                if ((i8 & 38347923) != 38347922) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (composerD.g(z11, i8 & 1)) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z9 = false;
                    }
                    if (i17 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i19 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    p0Var = (kotlinx.coroutines.p0) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (p008k1.o1) objO2;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Modifier.Companion companion112 = Modifier.INSTANCE;
                    u2.d0 d0VarI11 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                    iA = p008k1.g.a(composerD, 0);
                    p008k1.c0 c0VarI11 = composerD.i();
                    Modifier modifierE11 = androidx.compose.ui.c.e(composerD, companion112);
                    w2.g.Companion companion113 = w2.g.INSTANCE;
                    boolean z119 = z17;
                    function0A = companion113.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI11, companion113.e());
                    q3.b(composerA, c0VarI11, companion113.g());
                    function2B = companion113.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE11, companion113.f());
                    androidx.compose.foundation.layout.v vVar11 = androidx.compose.foundation.layout.v.f3649a;
                    if (ohVar.isVisible()) {
                        composerD.v(-1891243071);
                        if (z9) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function17 = function4;
                        o1Var2 = o1Var;
                        l(qVar, ohVar, function6, p0Var, z18, o1Var2, function17, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        composerD = composerD;
                        composerD.t();
                    } else {
                        o1Var2 = o1Var;
                        composerD.v(-1890863476);
                        composerD.t();
                    }
                    int i212 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    ohVar2 = ohVar;
                    boolean z2110 = z15;
                    boolean z2111 = z16;
                    modifier3 = modifier4;
                    o(z2110, ohVar2, o1Var2, z2111, modifier3, function3, composerD, i212, 0);
                    composerD.l();
                    if ((i8 & 896) != 256) {
                        z10 = false;
                    }
                    objO3 = composerD.O();
                    if (z10) {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z12 = z2110;
                    z13 = z2111;
                    function5 = function6;
                } else {
                    ohVar2 = ohVar;
                    composerD.r();
                    z12 = z7;
                    modifier3 = modifier2;
                    function5 = function1;
                    z13 = z8;
                }
                Composer composer12 = composerD;
                z14 = z9;
                d3VarF = composer12.F();
                if (d3VarF != null) {
                    final oh ohVar13 = ohVar2;
                    d3VarF.a(new Function2() { // from class: h1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, ohVar13, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            z10 = true;
            if ((i8 & 38347923) != 38347922) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (composerD.g(z11, i8 & 1)) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i14 != 0) {
                    z9 = false;
                }
                if (i17 != 0) {
                    z15 = true;
                } else {
                    z15 = z7;
                }
                if (i19 != 0) {
                    z16 = false;
                } else {
                    z16 = z8;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                p0Var = (kotlinx.coroutines.p0) objO;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                    composerD.I(objO2);
                }
                o1Var = (p008k1.o1) objO2;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                Modifier.Companion companion114 = Modifier.INSTANCE;
                u2.d0 d0VarI12 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI12 = composerD.i();
                Modifier modifierE12 = androidx.compose.ui.c.e(composerD, companion114);
                w2.g.Companion companion115 = w2.g.INSTANCE;
                boolean z1110 = z17;
                function0A = companion115.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI12, companion115.e());
                q3.b(composerA, c0VarI12, companion115.g());
                function2B = companion115.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE12, companion115.f());
                androidx.compose.foundation.layout.v vVar12 = androidx.compose.foundation.layout.v.f3649a;
                if (ohVar.isVisible()) {
                    composerD.v(-1891243071);
                    if (z9) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function18 = function4;
                    o1Var2 = o1Var;
                    l(qVar, ohVar, function6, p0Var, z18, o1Var2, function18, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                    composerD = composerD;
                    composerD.t();
                } else {
                    o1Var2 = o1Var;
                    composerD.v(-1890863476);
                    composerD.t();
                }
                int i213 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                ohVar2 = ohVar;
                boolean z2112 = z15;
                boolean z2113 = z16;
                modifier3 = modifier4;
                o(z2112, ohVar2, o1Var2, z2113, modifier3, function3, composerD, i213, 0);
                composerD.l();
                if ((i8 & 896) != 256) {
                    z10 = false;
                }
                objO3 = composerD.O();
                if (z10) {
                    objO3 = new Function1() { // from class: h1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(ohVar2, (p008k1.n0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: h1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(ohVar2, (p008k1.n0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z12 = z2112;
                z13 = z2113;
                function5 = function6;
            } else {
                ohVar2 = ohVar;
                composerD.r();
                z12 = z7;
                modifier3 = modifier2;
                function5 = function1;
                z13 = z8;
            }
            Composer composer13 = composerD;
            z14 = z9;
            d3VarF = composer13.F();
            if (d3VarF != null) {
                final oh ohVar14 = ohVar2;
                d3VarF.a(new Function2() { // from class: h1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.k(qVar, function2, ohVar14, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        modifier2 = modifier;
        i12 = i7 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                function1 = function0;
                if (composerD.R(function1)) {
                    i13 = 16384;
                } else {
                    i13 = 8192;
                }
                i8 |= i13;
            }
            i14 = i7 & 32;
            if (i14 != 0) {
                i8 |= 196608;
                i15 = 196608;
                z9 = z6;
            } else {
                i15 = 196608;
                z9 = z6;
                if ((i6 & 196608) == 0) {
                    if (composerD.w(z9)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i8 |= i16;
                }
            }
            i17 = i7 & 64;
            if (i17 != 0) {
                i8 |= 1572864;
            } else if ((i6 & 1572864) == 0) {
                if (composerD.w(z7)) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i8 |= i18;
            }
            i19 = i7 & 128;
            if (i19 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.w(z8)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.R(function3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                z10 = true;
                if ((i8 & 38347923) != 38347922) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (composerD.g(z11, i8 & 1)) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z9 = false;
                    }
                    if (i17 != 0) {
                        z15 = true;
                    } else {
                        z15 = z7;
                    }
                    if (i19 != 0) {
                        z16 = false;
                    } else {
                        z16 = z8;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    p0Var = (kotlinx.coroutines.p0) objO;
                    objO2 = composerD.O();
                    if (objO2 == companion.a()) {
                        objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                        composerD.I(objO2);
                    }
                    o1Var = (p008k1.o1) objO2;
                    if (z16) {
                        z17 = false;
                    } else {
                        z17 = false;
                    }
                    Modifier.Companion companion116 = Modifier.INSTANCE;
                    u2.d0 d0VarI13 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                    iA = p008k1.g.a(composerD, 0);
                    p008k1.c0 c0VarI13 = composerD.i();
                    Modifier modifierE13 = androidx.compose.ui.c.e(composerD, companion116);
                    w2.g.Companion companion117 = w2.g.INSTANCE;
                    boolean z1111 = z17;
                    function0A = companion117.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI13, companion117.e());
                    q3.b(composerA, c0VarI13, companion117.g());
                    function2B = companion117.b();
                    if (composerA.getInserting()) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE13, companion117.f());
                    androidx.compose.foundation.layout.v vVar13 = androidx.compose.foundation.layout.v.f3649a;
                    if (ohVar.isVisible()) {
                        composerD.v(-1891243071);
                        if (z9) {
                            z18 = true;
                        } else {
                            z18 = true;
                        }
                        Function2<? super Composer, ? super Integer, Unit> function19 = function4;
                        o1Var2 = o1Var;
                        l(qVar, ohVar, function6, p0Var, z18, o1Var2, function19, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        composerD = composerD;
                        composerD.t();
                    } else {
                        o1Var2 = o1Var;
                        composerD.v(-1890863476);
                        composerD.t();
                    }
                    int i214 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    ohVar2 = ohVar;
                    boolean z2114 = z15;
                    boolean z2115 = z16;
                    modifier3 = modifier4;
                    o(z2114, ohVar2, o1Var2, z2115, modifier3, function3, composerD, i214, 0);
                    composerD.l();
                    if ((i8 & 896) != 256) {
                        z10 = false;
                    }
                    objO3 = composerD.O();
                    if (z10) {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: h1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(ohVar2, (p008k1.n0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z12 = z2114;
                    z13 = z2115;
                    function5 = function6;
                } else {
                    ohVar2 = ohVar;
                    composerD.r();
                    z12 = z7;
                    modifier3 = modifier2;
                    function5 = function1;
                    z13 = z8;
                }
                Composer composer14 = composerD;
                z14 = z9;
                d3VarF = composer14.F();
                if (d3VarF != null) {
                    final oh ohVar15 = ohVar2;
                    d3VarF.a(new Function2() { // from class: h1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, ohVar15, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            z10 = true;
            if ((i8 & 38347923) != 38347922) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (composerD.g(z11, i8 & 1)) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i14 != 0) {
                    z9 = false;
                }
                if (i17 != 0) {
                    z15 = true;
                } else {
                    z15 = z7;
                }
                if (i19 != 0) {
                    z16 = false;
                } else {
                    z16 = z8;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                p0Var = (kotlinx.coroutines.p0) objO;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                    composerD.I(objO2);
                }
                o1Var = (p008k1.o1) objO2;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                Modifier.Companion companion118 = Modifier.INSTANCE;
                u2.d0 d0VarI14 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI14 = composerD.i();
                Modifier modifierE14 = androidx.compose.ui.c.e(composerD, companion118);
                w2.g.Companion companion119 = w2.g.INSTANCE;
                boolean z1112 = z17;
                function0A = companion119.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI14, companion119.e());
                q3.b(composerA, c0VarI14, companion119.g());
                function2B = companion119.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE14, companion119.f());
                androidx.compose.foundation.layout.v vVar14 = androidx.compose.foundation.layout.v.f3649a;
                if (ohVar.isVisible()) {
                    composerD.v(-1891243071);
                    if (z9) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function110 = function4;
                    o1Var2 = o1Var;
                    l(qVar, ohVar, function6, p0Var, z18, o1Var2, function110, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                    composerD = composerD;
                    composerD.t();
                } else {
                    o1Var2 = o1Var;
                    composerD.v(-1890863476);
                    composerD.t();
                }
                int i215 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                ohVar2 = ohVar;
                boolean z2116 = z15;
                boolean z2117 = z16;
                modifier3 = modifier4;
                o(z2116, ohVar2, o1Var2, z2117, modifier3, function3, composerD, i215, 0);
                composerD.l();
                if ((i8 & 896) != 256) {
                    z10 = false;
                }
                objO3 = composerD.O();
                if (z10) {
                    objO3 = new Function1() { // from class: h1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(ohVar2, (p008k1.n0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: h1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(ohVar2, (p008k1.n0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z12 = z2116;
                z13 = z2117;
                function5 = function6;
            } else {
                ohVar2 = ohVar;
                composerD.r();
                z12 = z7;
                modifier3 = modifier2;
                function5 = function1;
                z13 = z8;
            }
            Composer composer15 = composerD;
            z14 = z9;
            d3VarF = composer15.F();
            if (d3VarF != null) {
                final oh ohVar16 = ohVar2;
                d3VarF.a(new Function2() { // from class: h1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.k(qVar, function2, ohVar16, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        function1 = function0;
        i14 = i7 & 32;
        if (i14 != 0) {
            i8 |= 196608;
            i15 = 196608;
            z9 = z6;
        } else {
            i15 = 196608;
            z9 = z6;
            if ((i6 & 196608) == 0) {
                if (composerD.w(z9)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i8 |= i16;
            }
        }
        i17 = i7 & 64;
        if (i17 != 0) {
            i8 |= 1572864;
        } else if ((i6 & 1572864) == 0) {
            if (composerD.w(z7)) {
                i18 = 1048576;
            } else {
                i18 = 524288;
            }
            i8 |= i18;
        }
        i19 = i7 & 128;
        if (i19 != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerD.w(z8)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i8 |= i20;
        }
        if ((i7 & 256) != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerD.R(function3)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i8 |= i21;
            }
            z10 = true;
            if ((i8 & 38347923) != 38347922) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (composerD.g(z11, i8 & 1)) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (i12 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i14 != 0) {
                    z9 = false;
                }
                if (i17 != 0) {
                    z15 = true;
                } else {
                    z15 = z7;
                }
                if (i19 != 0) {
                    z16 = false;
                } else {
                    z16 = z8;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                }
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                p0Var = (kotlinx.coroutines.p0) objO;
                objO2 = composerD.O();
                if (objO2 == companion.a()) {
                    objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                    composerD.I(objO2);
                }
                o1Var = (p008k1.o1) objO2;
                if (z16) {
                    z17 = false;
                } else {
                    z17 = false;
                }
                Modifier.Companion companion1110 = Modifier.INSTANCE;
                u2.d0 d0VarI15 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI15 = composerD.i();
                Modifier modifierE15 = androidx.compose.ui.c.e(composerD, companion1110);
                w2.g.Companion companion1111 = w2.g.INSTANCE;
                boolean z1113 = z17;
                function0A = companion1111.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI15, companion1111.e());
                q3.b(composerA, c0VarI15, companion1111.g());
                function2B = companion1111.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE15, companion1111.f());
                androidx.compose.foundation.layout.v vVar15 = androidx.compose.foundation.layout.v.f3649a;
                if (ohVar.isVisible()) {
                    composerD.v(-1891243071);
                    if (z9) {
                        z18 = true;
                    } else {
                        z18 = true;
                    }
                    Function2<? super Composer, ? super Integer, Unit> function111 = function4;
                    o1Var2 = o1Var;
                    l(qVar, ohVar, function6, p0Var, z18, o1Var2, function111, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                    composerD = composerD;
                    composerD.t();
                } else {
                    o1Var2 = o1Var;
                    composerD.v(-1890863476);
                    composerD.t();
                }
                int i216 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                ohVar2 = ohVar;
                boolean z2118 = z15;
                boolean z2119 = z16;
                modifier3 = modifier4;
                o(z2118, ohVar2, o1Var2, z2119, modifier3, function3, composerD, i216, 0);
                composerD.l();
                if ((i8 & 896) != 256) {
                    z10 = false;
                }
                objO3 = composerD.O();
                if (z10) {
                    objO3 = new Function1() { // from class: h1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(ohVar2, (p008k1.n0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: h1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(ohVar2, (p008k1.n0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z12 = z2118;
                z13 = z2119;
                function5 = function6;
            } else {
                ohVar2 = ohVar;
                composerD.r();
                z12 = z7;
                modifier3 = modifier2;
                function5 = function1;
                z13 = z8;
            }
            Composer composer16 = composerD;
            z14 = z9;
            d3VarF = composer16.F();
            if (d3VarF != null) {
                final oh ohVar17 = ohVar2;
                d3VarF.a(new Function2() { // from class: h1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.k(qVar, function2, ohVar17, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        z10 = true;
        if ((i8 & 38347923) != 38347922) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (composerD.g(z11, i8 & 1)) {
            if (i10 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (i12 != 0) {
                function6 = null;
            } else {
                function6 = function1;
            }
            if (i14 != 0) {
                z9 = false;
            }
            if (i17 != 0) {
                z15 = true;
            } else {
                z15 = z7;
            }
            if (i19 != 0) {
                z16 = false;
            } else {
                z16 = z8;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
            }
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            p0Var = (kotlinx.coroutines.p0) objO;
            objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = androidx.compose.runtime.k0.d(Boolean.FALSE, null, 2, null);
                composerD.I(objO2);
            }
            o1Var = (p008k1.o1) objO2;
            if (z16) {
                z17 = false;
            } else {
                z17 = false;
            }
            Modifier.Companion companion1112 = Modifier.INSTANCE;
            u2.d0 d0VarI16 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
            iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI16 = composerD.i();
            Modifier modifierE16 = androidx.compose.ui.c.e(composerD, companion1112);
            w2.g.Companion companion1113 = w2.g.INSTANCE;
            boolean z1114 = z17;
            function0A = companion1113.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI16, companion1113.e());
            q3.b(composerA, c0VarI16, companion1113.g());
            function2B = companion1113.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE16, companion1113.f());
            androidx.compose.foundation.layout.v vVar16 = androidx.compose.foundation.layout.v.f3649a;
            if (ohVar.isVisible()) {
                composerD.v(-1891243071);
                if (z9) {
                    z18 = true;
                } else {
                    z18 = true;
                }
                Function2<? super Composer, ? super Integer, Unit> function112 = function4;
                o1Var2 = o1Var;
                l(qVar, ohVar, function6, p0Var, z18, o1Var2, function112, composerD, (i8 & 14) | i15 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                composerD = composerD;
                composerD.t();
            } else {
                o1Var2 = o1Var;
                composerD.v(-1890863476);
                composerD.t();
            }
            int i217 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
            ohVar2 = ohVar;
            boolean z21110 = z15;
            boolean z21111 = z16;
            modifier3 = modifier4;
            o(z21110, ohVar2, o1Var2, z21111, modifier3, function3, composerD, i217, 0);
            composerD.l();
            if ((i8 & 896) != 256) {
                z10 = false;
            }
            objO3 = composerD.O();
            if (z10) {
                objO3 = new Function1() { // from class: h1.j0
                    public final Object invoke(Object obj) {
                        return o0.j(ohVar2, (p008k1.n0) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: h1.j0
                    public final Object invoke(Object obj) {
                        return o0.j(ohVar2, (p008k1.n0) obj);
                    }
                };
                composerD.I(objO3);
            }
            p008k1.Function0.c(ohVar2, (Function1) objO3, composerD, (i8 >> 6) & 14);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z12 = z21110;
            z13 = z21111;
            function5 = function6;
        } else {
            ohVar2 = ohVar;
            composerD.r();
            z12 = z7;
            modifier3 = modifier2;
            function5 = function1;
            z13 = z8;
        }
        Composer composer17 = composerD;
        z14 = z9;
        d3VarF = composer17.F();
        if (d3VarF != null) {
            final oh ohVar18 = ohVar2;
            d3VarF.a(new Function2() { // from class: h1.k0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.k(qVar, function2, ohVar18, modifier3, function5, z14, z12, z13, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008k1.m0 j(oh ohVar, p008k1.n0 n0Var) {
        return new a(ohVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.window.q qVar, Function2 function2, oh ohVar, Modifier modifier, Function0 function0, boolean z6, boolean z7, boolean z8, Function2 function3, int i6, int i7, Composer composer, int i8) {
        i(qVar, function2, ohVar, modifier, function0, z6, z7, z8, function3, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void l(final androidx.compose.ui.window.q qVar, final oh ohVar, final Function0<Unit> function0, final kotlinx.coroutines.p0 p0Var, final boolean z6, final p008k1.o1<Boolean> o1Var, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-1413720282);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(qVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? composerD.changed(ohVar) : composerD.R(ohVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function0) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.R(p0Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.w(z6) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.changed(o1Var) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= composerD.R(function2) ? 1048576 : 524288;
        }
        if (composerD.g((599187 & i7) != 599186, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1413720282, i7, -1, "androidx.compose.material3.internal.TooltipPopup (BasicTooltip.kt:169)");
            }
            String strA = q0.f16382a.a(composerD, 6);
            boolean zR = ((i7 & 896) == 256) | ((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32 || ((i7 & 64) != 0 && composerD.R(ohVar))) | composerD.R(p0Var) | ((458752 & i7) == 131072);
            Object objO = composerD.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function0() { // from class: h1.l0
                    public final Object invoke() {
                        return o0.n(function0, ohVar, p0Var, o1Var);
                    }
                };
                composerD.I(objO);
            }
            androidx.compose.ui.window.b.a(qVar, (Function0) objO, new androidx.compose.ui.window.r(z6, false, false, false, 14, (DefaultConstructorMarker) null), s1.v.e(-1287705660, true, new c(strA, function2), composerD, 54), composerD, (i7 & 14) | 3072, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: h1.m0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.m(qVar, ohVar, function0, p0Var, z6, o1Var, function2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.window.q qVar, oh ohVar, Function0 function0, kotlinx.coroutines.p0 p0Var, boolean z6, p008k1.o1 o1Var, Function2 function2, int i6, Composer composer, int i7) {
        l(qVar, ohVar, function0, p0Var, z6, o1Var, function2, composer, p008k1.k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function0 function0, oh ohVar, kotlinx.coroutines.p0 p0Var, p008k1.o1 o1Var) {
        if (function0 != null) {
            function0.invoke();
        } else if (ohVar.isVisible()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(ohVar, null), 3, (Object) null);
            o1Var.setValue(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019b  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x007e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0083  */
    /* JADX WARN: Code duplicated, block: B:53:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x009e  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x0124  */
    /* JADX WARN: Code duplicated, block: B:88:0x0130  */
    /* JADX WARN: Code duplicated, block: B:89:0x0134  */
    /* JADX WARN: Code duplicated, block: B:92:0x0153  */
    /* JADX WARN: Code duplicated, block: B:94:0x0161  */
    /* JADX WARN: Code duplicated, block: B:97:0x018c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0191  */
    private static final void o(final boolean z6, final oh ohVar, final p008k1.o1<Boolean> o1Var, final boolean z7, Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        p008k1.o1<Boolean> o1Var2;
        boolean z8;
        int i9;
        Modifier modifier2;
        int i10;
        int i11;
        int i12;
        boolean z9;
        final Modifier modifier3;
        d3 d3VarF;
        Object objO;
        int iA;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        Composer composerD = composer.D(1873232064);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= (i6 & 64) == 0 ? composerD.changed(ohVar) : composerD.R(ohVar) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
            o1Var2 = o1Var;
        } else {
            o1Var2 = o1Var;
            if ((i6 & 384) == 0) {
                i8 |= composerD.changed(o1Var2) ? 256 : 128;
            }
        }
        if ((i7 & 8) == 0) {
            if ((i6 & 3072) == 0) {
                z8 = z7;
                i8 |= composerD.w(z8) ? 2048 : 1024;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.R(function2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i8 |= i11;
                }
                i12 = i8;
                if ((74899 & i12) != 74898) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                if (composerD.g(z9, i12 & 1)) {
                    if (i9 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1873232064, i12, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                        composerD.I(objO);
                    }
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objO;
                    Modifier modifierU = u(q(t(modifier2, z6, ohVar), q0.f16382a.b(composerD, 6), z6, ohVar, p0Var), z6, ohVar, p0Var, z8, o1Var2);
                    u2.d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                    iA = p008k1.g.a(composerD, 0);
                    p008k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierU);
                    w2.g.Companion companion = w2.g.INSTANCE;
                    function0A = companion.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarI, companion.e());
                    q3.b(composerA, c0VarI, companion.g());
                    function2B = companion.b();
                    if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE, companion.f());
                    androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                    function2.invoke(composerD, Integer.valueOf((i12 >> 15) & 14));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                } else {
                    composerD.r();
                }
                modifier3 = modifier2;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: h1.n0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.p(z6, ohVar, o1Var, z7, modifier3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            modifier2 = modifier;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.R(function2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i8 |= i11;
            }
            i12 = i8;
            if ((74899 & i12) != 74898) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (composerD.g(z9, i12 & 1)) {
                if (i9 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1873232064, i12, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) objO;
                Modifier modifierU2 = u(q(t(modifier2, z6, ohVar), q0.f16382a.b(composerD, 6), z6, ohVar, p0Var2), z6, ohVar, p0Var2, z8, o1Var2);
                u2.d0 d0VarI2 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierU2);
                w2.g.Companion companion2 = w2.g.INSTANCE;
                function0A = companion2.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI2, companion2.e());
                q3.b(composerA, c0VarI2, companion2.g());
                function2B = companion2.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE2, companion2.f());
                androidx.compose.foundation.layout.v vVar2 = androidx.compose.foundation.layout.v.f3649a;
                function2.invoke(composerD, Integer.valueOf((i12 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            modifier3 = modifier2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: h1.n0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.p(z6, ohVar, o1Var, z7, modifier3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z8 = z7;
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.R(function2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i8 |= i11;
            }
            i12 = i8;
            if ((74899 & i12) != 74898) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (composerD.g(z9, i12 & 1)) {
                if (i9 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1873232064, i12, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                    composerD.I(objO);
                }
                kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) objO;
                Modifier modifierU3 = u(q(t(modifier2, z6, ohVar), q0.f16382a.b(composerD, 6), z6, ohVar, p0Var3), z6, ohVar, p0Var3, z8, o1Var2);
                u2.d0 d0VarI3 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierU3);
                w2.g.Companion companion3 = w2.g.INSTANCE;
                function0A = companion3.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarI3, companion3.e());
                q3.b(composerA, c0VarI3, companion3.g());
                function2B = companion3.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE3, companion3.f());
                androidx.compose.foundation.layout.v vVar3 = androidx.compose.foundation.layout.v.f3649a;
                function2.invoke(composerD, Integer.valueOf((i12 >> 15) & 14));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
            }
            modifier3 = modifier2;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: h1.n0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.p(z6, ohVar, o1Var, z7, modifier3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        modifier2 = modifier;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (composerD.R(function2)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i8 |= i11;
        }
        i12 = i8;
        if ((74899 & i12) != 74898) {
            z9 = true;
        } else {
            z9 = false;
        }
        if (composerD.g(z9, i12 & 1)) {
            if (i9 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1873232064, i12, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)");
            }
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO);
            }
            kotlinx.coroutines.p0 p0Var4 = (kotlinx.coroutines.p0) objO;
            Modifier modifierU4 = u(q(t(modifier2, z6, ohVar), q0.f16382a.b(composerD, 6), z6, ohVar, p0Var4), z6, ohVar, p0Var4, z8, o1Var2);
            u2.d0 d0VarI4 = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.o(), false);
            iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierU4);
            w2.g.Companion companion4 = w2.g.INSTANCE;
            function0A = companion4.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarI4, companion4.e());
            q3.b(composerA, c0VarI4, companion4.g());
            function2B = companion4.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE4, companion4.f());
            androidx.compose.foundation.layout.v vVar4 = androidx.compose.foundation.layout.v.f3649a;
            function2.invoke(composerD, Integer.valueOf((i12 >> 15) & 14));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        modifier3 = modifier2;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: h1.n0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.p(z6, ohVar, o1Var, z7, modifier3, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(boolean z6, oh ohVar, p008k1.o1 o1Var, boolean z7, Modifier modifier, Function2 function2, int i6, int i7, Composer composer, int i8) {
        o(z6, ohVar, o1Var, z7, modifier, function2, composer, p008k1.k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final Modifier q(Modifier modifier, final String str, boolean z6, final oh ohVar, final kotlinx.coroutines.p0 p0Var) {
        return z6 ? y0.e(modifier, new Function1() { // from class: h1.h0
            public final Object invoke(Object obj) {
                return o0.r(str, p0Var, ohVar, (p004d3.f0) obj);
            }
        }) : modifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(String str, final kotlinx.coroutines.p0 p0Var, final oh ohVar, p004d3.f0 f0Var) {
        p004d3.d0.D(f0Var, str, new Function0() { // from class: h1.i0
            public final Object invoke() {
                return Boolean.valueOf(o0.s(p0Var, ohVar));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(kotlinx.coroutines.p0 p0Var, oh ohVar) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(ohVar, null), 3, (Object) null);
        return true;
    }

    private static final Modifier t(Modifier modifier, boolean z6, oh ohVar) {
        return z6 ? q2.t0.c(q2.t0.c(modifier, ohVar, new e(ohVar)), ohVar, new f(ohVar)) : modifier;
    }

    private static final Modifier u(Modifier modifier, boolean z6, final oh ohVar, final kotlinx.coroutines.p0 p0Var, boolean z7, p008k1.o1<Boolean> o1Var) {
        if (z6) {
            return androidx.compose.ui.input.key.a.b(androidx.compose.ui.focus.b.a(modifier, new Function1() { // from class: h1.g0
                public final Object invoke(Object obj) {
                    return o0.v(p0Var, ohVar, (d2.q) obj);
                }
            }), new h(ohVar, o1Var, z7));
        }
        o1Var.setValue(Boolean.FALSE);
        return modifier;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(kotlinx.coroutines.p0 p0Var, oh ohVar, d2.q qVar) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(qVar, ohVar, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private static final n3<Boolean> w(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1960751094, i6, -1, "androidx.compose.material3.internal.rememberTouchExplorationOrSwitchAccessServiceState (BasicTooltip.kt:456)");
        }
        n3<Boolean> n3VarN = h1.h.n(true, true, false, composer, 438, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return n3VarN;
    }
}
