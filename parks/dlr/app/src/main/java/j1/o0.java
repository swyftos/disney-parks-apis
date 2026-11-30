package j1;

import android.view.KeyEvent;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p004i1.wi;
import p008n1.b3;
import p008n1.q4;
import p008n1.v4;
import p008n1.w3;
import p008n1.z4;
import t2.PointerInputChange;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0013\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\u0006\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a[\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a#\u0010\u001a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a3\u0010\u001e\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001aA\u0010 \u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\r\u001a\u00020\n2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0011H\u0002¢\u0006\u0004\b \u0010!\u001a\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\"H\u0003¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"Landroidx/compose/ui/window/q;", "positionProvider", "Lkotlin/Function0;", "", "tooltip", "Li1/wi;", "state", "Landroidx/compose/ui/e;", "modifier", "onDismissRequest", "", "focusable", "enableUserInput", "hasAction", "content", "i", "(Landroidx/compose/ui/window/q;Lkotlin/jvm/functions/Function2;Li1/wi;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;ZZZLkotlin/jvm/functions/Function2;Ln1/m;II)V", "Ln1/b2;", "forceKeyboardFocusable", "o", "(ZLi1/wi;Ln1/b2;ZLandroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Lkotlinx/coroutines/p0;", "scope", "l", "(Landroidx/compose/ui/window/q;Li1/wi;Lkotlin/jvm/functions/Function0;Lkotlinx/coroutines/p0;ZLn1/b2;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", "enabled", "t", "(Landroidx/compose/ui/e;ZLi1/wi;)Landroidx/compose/ui/e;", "", "label", "q", "(Landroidx/compose/ui/e;Ljava/lang/String;ZLi1/wi;Lkotlinx/coroutines/p0;)Landroidx/compose/ui/e;", "u", "(Landroidx/compose/ui/e;ZLi1/wi;Lkotlinx/coroutines/p0;ZLn1/b2;)Landroidx/compose/ui/e;", "Ln1/v4;", "w", "(Ln1/m;I)Ln1/v4;", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,462:1\n607#2:463\n604#2,6:464\n607#2:531\n604#2,6:532\n1282#3,3:470\n1285#3,3:474\n1282#3,6:477\n1282#3,6:525\n1282#3,3:538\n1285#3,3:542\n1282#3,6:586\n1282#3,6:592\n605#4:473\n605#4:541\n70#5:483\n66#5,10:484\n77#5:524\n70#5:545\n67#5,9:546\n77#5:585\n79#6,6:494\n86#6,3:509\n89#6,2:518\n93#6:523\n79#6,6:555\n86#6,3:570\n89#6,2:579\n93#6:584\n347#7,9:500\n356#7,3:520\n347#7,9:561\n356#7,3:581\n4206#8,6:512\n4206#8,6:573\n66#9,5:598\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n*L\n105#1:463\n105#1:464,6\n148#1:531\n148#1:532,6\n105#1:470,3\n105#1:474,3\n106#1:477,6\n136#1:525,6\n148#1:538,3\n148#1:542,3\n174#1:586,6\n347#1:592,6\n105#1:473\n148#1:541\n113#1:483\n113#1:484,10\n113#1:524\n150#1:545\n150#1:546,9\n150#1:585\n113#1:494,6\n113#1:509,3\n113#1:518,2\n113#1:523\n150#1:555,6\n150#1:570,3\n150#1:579,2\n150#1:584\n113#1:500,9\n113#1:520,3\n150#1:561,9\n150#1:581,3\n113#1:512,6\n150#1:573,6\n136#1:598,5\n*E\n"})
public final class o0 {

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"j1/o0$a", "Ln1/v0;", "", "dispose", "()V", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nEffects.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope$onDispose$1\n+ 2 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt\n*L\n1#1,69:1\n136#2:70\n*E\n"})
    public static final class a implements p008n1.v0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ wi f16629a;

        public a(wi wiVar) {
            this.f16629a = wiVar;
        }

        @Override // p008n1.v0
        public void dispose() {
            this.f16629a.onDispose();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$TooltipPopup$1$1$1", f = "BasicTooltip.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f16630o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ wi f16631p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(wi wiVar, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f16631p = wiVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f16631p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f16630o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.f16631p.dismiss();
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBasicTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,462:1\n1282#2,6:463\n70#3:469\n67#3,9:470\n77#3:509\n79#4,6:479\n86#4,3:494\n89#4,2:503\n93#4:508\n347#5,9:485\n356#5,3:505\n4206#6,6:497\n*S KotlinDebug\n*F\n+ 1 BasicTooltip.kt\nandroidx/compose/material3/internal/BasicTooltipKt$TooltipPopup$2\n*L\n189#1:463,6\n187#1:469\n187#1:470,9\n187#1:509\n187#1:479,6\n187#1:494,3\n187#1:503,2\n187#1:508\n187#1:485,9\n187#1:505,3\n187#1:497,6\n*E\n"})
    static final class c implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f16632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<p008n1.m, Integer, Unit> f16633b;

        /* JADX WARN: Multi-variable type inference failed */
        c(String str, Function2<? super p008n1.m, ? super Integer, Unit> function2) {
            this.f16632a = str;
            this.f16633b = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, p002g3.g0 g0Var) {
            p002g3.d0.l0(g0Var, p002g3.g.INSTANCE.a());
            p002g3.d0.m0(g0Var, str);
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1287705660, i6, -1, "androidx.compose.material3.internal.TooltipPopup.<anonymous> (BasicTooltip.kt:186)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            boolean zChanged = mVar.changed(this.f16632a);
            final String str = this.f16632a;
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: j1.p0
                    public final Object invoke(Object obj) {
                        return o0.c.c(str, (p002g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarF = p002g3.u.f(companion, false, (Function1) objN, 1, null);
            Function2<p008n1.m, Integer, Unit> function2 = this.f16633b;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
            int iA = p008n1.h.a(mVar, 0);
            p008n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarF);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVar, 0);
            mVar.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$anchorSemantics$1$1$1", f = "BasicTooltip.kt", i = {}, l = {282}, m = "invokeSuspend", n = {}, s = {})
    static final class d extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f16634o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ wi f16635p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(wi wiVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f16635p = wiVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f16635p, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f16634o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                wi wiVar = this.f16635p;
                this.f16634o = 1;
                if (wi.b(wiVar, null, this, 1, null) == coroutine_suspended) {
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
        final /* synthetic */ wi f16636a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1", f = "BasicTooltip.kt", i = {}, l = {203}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f16637o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f16638p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ t2.j0 f16639q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ wi f16640r;

            /* JADX INFO: renamed from: j1.o0$e$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1", f = "BasicTooltip.kt", i = {0, 0, 0, 0, 1, 1, 1, 2}, l = {210, 216, 238}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "isLongPressedFlow", "pass", "longPressTimeout", "$this$awaitEachGesture", "isLongPressedFlow", "pass", "isLongPressedFlow"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "L$1", "L$2", "L$0"})
            static final class C0200a extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                Object f16641o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                Object f16642p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                long f16643q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                int f16644r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                private /* synthetic */ Object f16645s;

                /* JADX INFO: renamed from: t, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.p0 f16646t;

                /* JADX INFO: renamed from: u, reason: collision with root package name */
                final /* synthetic */ wi f16647u;

                /* JADX INFO: renamed from: j1.o0$e$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "Lt2/a0;", "<anonymous>", "(Lt2/c;)Lt2/a0;"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$1", f = "BasicTooltip.kt", i = {}, l = {217}, m = "invokeSuspend", n = {}, s = {})
                static final class C0201a extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super PointerInputChange>, Object> {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    int f16648o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    private /* synthetic */ Object f16649p;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    final /* synthetic */ t2.q f16650q;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0201a(t2.q qVar, Continuation<? super C0201a> continuation) {
                        super(2, continuation);
                        this.f16650q = qVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0201a c0201a = new C0201a(this.f16650q, continuation);
                        c0201a.f16649p = obj;
                        return c0201a;
                    }

                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f16648o;
                        if (i6 != 0) {
                            if (i6 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            return obj;
                        }
                        ResultKt.throwOnFailure(obj);
                        t2.c cVar = (t2.c) this.f16649p;
                        t2.q qVar = this.f16650q;
                        this.f16648o = 1;
                        Object objS = p001d0.e2.s(cVar, qVar, this);
                        return objS == coroutine_suspended ? coroutine_suspended : objS;
                    }

                    public final Object invoke(t2.c cVar, Continuation<? super PointerInputChange> continuation) {
                        return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
                    }
                }

                /* JADX INFO: renamed from: j1.o0$e$a$a$b */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3", f = "BasicTooltip.kt", i = {}, l = {224, 227, 227}, m = "invokeSuspend", n = {}, s = {})
                static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    Object f16651o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    int f16652p;

                    /* JADX INFO: renamed from: q, reason: collision with root package name */
                    final /* synthetic */ zm0.d0<Boolean> f16653q;

                    /* JADX INFO: renamed from: r, reason: collision with root package name */
                    final /* synthetic */ wi f16654r;

                    /* JADX INFO: renamed from: j1.o0$e$a$a$b$a, reason: collision with other inner class name */
                    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "isLongPressed", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
                    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$1$1$1$3$1", f = "BasicTooltip.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                    static final class C0202a extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {

                        /* JADX INFO: renamed from: o, reason: collision with root package name */
                        int f16655o;

                        /* JADX INFO: renamed from: p, reason: collision with root package name */
                        /* synthetic */ boolean f16656p;

                        /* JADX INFO: renamed from: q, reason: collision with root package name */
                        final /* synthetic */ wi f16657q;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        C0202a(wi wiVar, Continuation<? super C0202a> continuation) {
                            super(2, continuation);
                            this.f16657q = wiVar;
                        }

                        public final Object a(boolean z5, Continuation<? super Unit> continuation) {
                            return create(Boolean.valueOf(z5), continuation).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                            C0202a c0202a = new C0202a(this.f16657q, continuation);
                            c0202a.f16656p = ((Boolean) obj).booleanValue();
                            return c0202a;
                        }

                        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                            return a(((Boolean) obj).booleanValue(), (Continuation) obj2);
                        }

                        public final Object invokeSuspend(Object obj) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            if (this.f16655o != 0) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                            if (!this.f16656p) {
                                this.f16657q.dismiss();
                            }
                            return Unit.INSTANCE;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    b(zm0.d0<Boolean> d0Var, wi wiVar, Continuation<? super b> continuation) {
                        super(2, continuation);
                        this.f16653q = d0Var;
                        this.f16654r = wiVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new b(this.f16653q, this.f16654r, continuation);
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
                    
                        if (zm0.k.l(r7, r1, r6) == r0) goto L30;
                     */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        Throwable th;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f16652p;
                        try {
                            if (i6 == 0) {
                                ResultKt.throwOnFailure(obj);
                                this.f16653q.h(Boxing.boxBoolean(true));
                                wi wiVar = this.f16654r;
                                androidx.compose.foundation.r1 r1Var = androidx.compose.foundation.r1.PreventUserInput;
                                this.f16652p = 1;
                                if (wiVar.c(r1Var, this) != coroutine_suspended) {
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
                                    th = (Throwable) this.f16651o;
                                    ResultKt.throwOnFailure(obj);
                                    throw th;
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            return Unit.INSTANCE;
                            if (this.f16654r.isVisible()) {
                                zm0.d0<Boolean> d0Var = this.f16653q;
                                C0202a c0202a = new C0202a(this.f16654r, null);
                                this.f16652p = 2;
                            }
                            return Unit.INSTANCE;
                        } catch (Throwable th2) {
                            if (!this.f16654r.isVisible()) {
                                throw th2;
                            }
                            zm0.d0<Boolean> d0Var2 = this.f16653q;
                            C0202a c0202a2 = new C0202a(this.f16654r, null);
                            this.f16651o = th2;
                            this.f16652p = 3;
                            if (zm0.k.l(d0Var2, c0202a2, this) != coroutine_suspended) {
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
                C0200a(kotlinx.coroutines.p0 p0Var, wi wiVar, Continuation<? super C0200a> continuation) {
                    super(2, continuation);
                    this.f16646t = p0Var;
                    this.f16647u = wiVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0200a c0200a = new C0200a(this.f16646t, this.f16647u, continuation);
                    c0200a.f16645s = obj;
                    return c0200a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:35:0x00e0, code lost:
                
                    if (r0 == r6) goto L36;
                 */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v0 */
                /* JADX WARN: Type inference failed for: r1v7 */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) throws Throwable {
                    long jF;
                    Object objF;
                    t2.c cVar;
                    t2.q qVar;
                    zm0.d0 d0Var;
                    zm0.d0 d0Var2;
                    Object objS;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f16644r;
                    zm0.c0 c0Var = 1;
                    try {
                        if (i6 == 0) {
                            ResultKt.throwOnFailure(obj);
                            t2.c cVar2 = (t2.c) this.f16645s;
                            zm0.d0 d0VarA = zm0.s0.a(Boxing.boxBoolean(false));
                            jF = cVar2.getViewConfiguration().f();
                            t2.q qVar2 = t2.q.Initial;
                            this.f16645s = cVar2;
                            this.f16641o = d0VarA;
                            this.f16642p = qVar2;
                            this.f16643q = jF;
                            this.f16644r = 1;
                            objF = p001d0.e2.f(cVar2, false, qVar2, this, 1, null);
                            if (objF != coroutine_suspended) {
                                cVar = cVar2;
                                qVar = qVar2;
                                d0Var = d0VarA;
                            }
                            return coroutine_suspended;
                        }
                        if (i6 == 1) {
                            long j6 = this.f16643q;
                            t2.q qVar3 = (t2.q) this.f16642p;
                            d0Var = (zm0.d0) this.f16641o;
                            t2.c cVar3 = (t2.c) this.f16645s;
                            ResultKt.throwOnFailure(obj);
                            jF = j6;
                            qVar = qVar3;
                            cVar = cVar3;
                            objF = obj;
                        } else if (i6 == 2) {
                            qVar = (t2.q) this.f16642p;
                            d0Var2 = (zm0.d0) this.f16641o;
                            cVar = (t2.c) this.f16645s;
                            try {
                                ResultKt.throwOnFailure(obj);
                            } catch (t2.r unused) {
                                kotlinx.coroutines.i.d(this.f16646t, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new b(d0Var2, this.f16647u, null), 1, (Object) null);
                                this.f16645s = d0Var2;
                                this.f16641o = null;
                                this.f16642p = null;
                                this.f16644r = 3;
                                objS = p001d0.e2.s(cVar, qVar, this);
                            }
                        } else {
                            if (i6 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            d0Var2 = (zm0.d0) this.f16645s;
                            ResultKt.throwOnFailure(obj);
                            objS = obj;
                            PointerInputChange pointerInputChange = (PointerInputChange) objS;
                            if (pointerInputChange != null) {
                                pointerInputChange.a();
                            }
                        }
                        d0Var2.h(Boxing.boxBoolean(false));
                        return Unit.INSTANCE;
                        int type = ((PointerInputChange) objF).getType();
                        t2.o0.Companion companion = t2.o0.INSTANCE;
                        if (t2.o0.g(type, companion.d()) || t2.o0.g(type, companion.c())) {
                            try {
                                C0201a c0201a = new C0201a(qVar, null);
                                this.f16645s = cVar;
                                this.f16641o = d0Var;
                                this.f16642p = qVar;
                                this.f16644r = 2;
                                if (cVar.f0(jF, c0201a, this) != coroutine_suspended) {
                                    d0Var2 = d0Var;
                                    d0Var2.h(Boxing.boxBoolean(false));
                                }
                            } catch (t2.r unused2) {
                                d0Var2 = d0Var;
                                kotlinx.coroutines.i.d(this.f16646t, (CoroutineContext) null, kotlinx.coroutines.r0.UNDISPATCHED, new b(d0Var2, this.f16647u, null), 1, (Object) null);
                                this.f16645s = d0Var2;
                                this.f16641o = null;
                                this.f16642p = null;
                                this.f16644r = 3;
                                objS = p001d0.e2.s(cVar, qVar, this);
                            } catch (Throwable th) {
                                th = th;
                                c0Var = d0Var;
                                c0Var.h(Boxing.boxBoolean(false));
                                throw th;
                            }
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }

                public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
                    return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t2.j0 j0Var, wi wiVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16639q = j0Var;
                this.f16640r = wiVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16639q, this.f16640r, continuation);
                aVar.f16638p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16637o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f16638p;
                    t2.j0 j0Var = this.f16639q;
                    C0200a c0200a = new C0200a(p0Var, this.f16640r, null);
                    this.f16637o = 1;
                    if (p001d0.y0.d(j0Var, c0200a, this) == coroutine_suspended) {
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

        e(wi wiVar) {
            this.f16636a = wiVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.q0.g(new a(j0Var, this.f16636a, null), continuation);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements PointerInputEventHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ wi f16658a;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1", f = "BasicTooltip.kt", i = {}, l = {249}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f16659o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            private /* synthetic */ Object f16660p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ t2.j0 f16661q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ wi f16662r;

            /* JADX INFO: renamed from: j1.o0$f$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lt2/c;", "", "<anonymous>", "(Lt2/c;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1", f = "BasicTooltip.kt", i = {0, 0}, l = {253}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "pass"}, s = {"L$0", "L$1"})
            static final class C0203a extends RestrictedSuspendLambda implements Function2<t2.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                Object f16663o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                int f16664p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                private /* synthetic */ Object f16665q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ kotlinx.coroutines.p0 f16666r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ wi f16667s;

                /* JADX INFO: renamed from: j1.o0$f$a$a$a, reason: collision with other inner class name */
                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
                @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$handleGestures$2$1$1$1", f = "BasicTooltip.kt", i = {}, l = {258}, m = "invokeSuspend", n = {}, s = {})
                static final class C0204a extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: o, reason: collision with root package name */
                    int f16668o;

                    /* JADX INFO: renamed from: p, reason: collision with root package name */
                    final /* synthetic */ wi f16669p;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0204a(wi wiVar, Continuation<? super C0204a> continuation) {
                        super(2, continuation);
                        this.f16669p = wiVar;
                    }

                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C0204a(this.f16669p, continuation);
                    }

                    public final Object invokeSuspend(Object obj) {
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i6 = this.f16668o;
                        if (i6 == 0) {
                            ResultKt.throwOnFailure(obj);
                            wi wiVar = this.f16669p;
                            androidx.compose.foundation.r1 r1Var = androidx.compose.foundation.r1.UserInput;
                            this.f16668o = 1;
                            if (wiVar.c(r1Var, this) == coroutine_suspended) {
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
                C0203a(kotlinx.coroutines.p0 p0Var, wi wiVar, Continuation<? super C0203a> continuation) {
                    super(2, continuation);
                    this.f16666r = p0Var;
                    this.f16667s = wiVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0203a c0203a = new C0203a(this.f16666r, this.f16667s, continuation);
                    c0203a.f16665q = obj;
                    return c0203a;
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
                        int r1 = r12.f16664p
                        r2 = 1
                        if (r1 == 0) goto L1f
                        if (r1 != r2) goto L17
                        java.lang.Object r1 = r12.f16663o
                        t2.q r1 = (t2.q) r1
                        java.lang.Object r3 = r12.f16665q
                        t2.c r3 = (t2.c) r3
                        kotlin.ResultKt.throwOnFailure(r13)
                        goto L36
                    L17:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L1f:
                        kotlin.ResultKt.throwOnFailure(r13)
                        java.lang.Object r13 = r12.f16665q
                        t2.c r13 = (t2.c) r13
                        t2.q r1 = t2.q.Main
                        r3 = r13
                    L29:
                        r12.f16665q = r3
                        r12.f16663o = r1
                        r12.f16664p = r2
                        java.lang.Object r13 = r3.W1(r1, r12)
                        if (r13 != r0) goto L36
                        return r0
                    L36:
                        t2.o r13 = (t2.o) r13
                        java.util.List r4 = r13.c()
                        r5 = 0
                        java.lang.Object r4 = r4.get(r5)
                        t2.a0 r4 = (t2.PointerInputChange) r4
                        int r4 = r4.getType()
                        t2.o0$a r5 = t2.o0.INSTANCE
                        int r5 = r5.b()
                        boolean r4 = t2.o0.g(r4, r5)
                        if (r4 == 0) goto L29
                        int r13 = r13.getType()
                        t2.s$a r4 = t2.s.INSTANCE
                        int r5 = r4.a()
                        boolean r5 = t2.s.i(r13, r5)
                        if (r5 == 0) goto L75
                        kotlinx.coroutines.p0 r6 = r12.f16666r
                        j1.o0$f$a$a$a r9 = new j1.o0$f$a$a$a
                        i1.wi r13 = r12.f16667s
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
                        boolean r13 = t2.s.i(r13, r4)
                        if (r13 == 0) goto L29
                        i1.wi r13 = r12.f16667s
                        r13.dismiss()
                        goto L29
                    */
                    throw new UnsupportedOperationException("Method not decompiled: j1.o0.f.a.C0203a.invokeSuspend(java.lang.Object):java.lang.Object");
                }

                public final Object invoke(t2.c cVar, Continuation<? super Unit> continuation) {
                    return create(cVar, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(t2.j0 j0Var, wi wiVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f16661q = j0Var;
                this.f16662r = wiVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f16661q, this.f16662r, continuation);
                aVar.f16660p = obj;
                return aVar;
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f16659o;
                if (i6 == 0) {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) this.f16660p;
                    t2.j0 j0Var = this.f16661q;
                    C0203a c0203a = new C0203a(p0Var, this.f16662r, null);
                    this.f16659o = 1;
                    if (j0Var.c1(c0203a, this) == coroutine_suspended) {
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

        f(wi wiVar) {
            this.f16658a = wiVar;
        }

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(t2.j0 j0Var, Continuation<? super Unit> continuation) {
            Object objG = kotlinx.coroutines.q0.g(new a(j0Var, this.f16658a, null), continuation);
            return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.internal.BasicTooltipKt$keyboardBehavior$1$1", f = "BasicTooltip.kt", i = {}, l = {301}, m = "invokeSuspend", n = {}, s = {})
    static final class g extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f16670o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ g2.q f16671p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ wi f16672q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(g2.q qVar, wi wiVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f16671p = qVar;
            this.f16672q = wiVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f16671p, this.f16672q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f16670o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f16671p.isFocused()) {
                    wi wiVar = this.f16672q;
                    androidx.compose.foundation.r1 r1Var = androidx.compose.foundation.r1.PreventUserInput;
                    this.f16670o = 1;
                    if (wiVar.c(r1Var, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (this.f16672q.isVisible() && !this.f16671p.isFocused()) {
                this.f16672q.dismiss();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class h implements Function1<r2.b, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ wi f16673a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p008n1.b2<Boolean> f16674b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f16675c;

        h(wi wiVar, p008n1.b2<Boolean> b2Var, boolean z5) {
            this.f16673a = wiVar;
            this.f16674b = b2Var;
            this.f16675c = z5;
        }

        public final Boolean a(KeyEvent keyEvent) {
            if (!this.f16673a.isVisible()) {
                this.f16674b.setValue(Boolean.FALSE);
            }
            if (!this.f16675c || !r2.c.e(r2.d.b(keyEvent), r2.c.INSTANCE.a()) || !r2.a.s(r2.d.a(keyEvent), r2.a.INSTANCE.q()) || !this.f16673a.isVisible()) {
                return Boolean.FALSE;
            }
            p008n1.b2<Boolean> b2Var = this.f16674b;
            Boolean bool = Boolean.TRUE;
            b2Var.setValue(bool);
            return bool;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return a(((r2.b) obj).getNativeKeyEvent());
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
    public static final void i(@NotNull final androidx.compose.ui.window.q qVar, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function2, @NotNull wi wiVar, @Nullable androidx.compose.ui.e eVar, @Nullable Function0<Unit> function0, boolean z5, boolean z6, boolean z7, @NotNull final Function2<? super p008n1.m, ? super Integer, Unit> function3, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        Function2<? super p008n1.m, ? super Integer, Unit> function4;
        boolean zP;
        int i9;
        int i10;
        androidx.compose.ui.e eVar2;
        int i11;
        int i12;
        Function0<Unit> function1;
        int i13;
        int i14;
        int i15;
        boolean z8;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        boolean z9;
        boolean z10;
        final wi wiVar2;
        final boolean z11;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function5;
        final boolean z12;
        final boolean z13;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        Function0<Unit> function6;
        boolean z14;
        boolean z15;
        Object objN;
        p008n1.m.Companion companion;
        kotlinx.coroutines.p0 p0Var;
        Object objN2;
        p008n1.b2 b2Var;
        boolean z16;
        int iA;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        p008n1.b2 b2Var2;
        Object objN3;
        boolean z17;
        p008n1.m mVarA2 = mVar.A(-1221877520);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.changed(qVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) == 0) {
            if ((i6 & 48) == 0) {
                function4 = function2;
                i8 |= mVarA2.P(function4) ? 32 : 16;
            }
            if ((i7 & 4) != 0) {
                i8 |= 384;
            } else if ((i6 & 384) == 0) {
                if ((i6 & 512) == 0) {
                    zP = mVarA2.changed(wiVar);
                } else {
                    zP = mVarA2.P(wiVar);
                }
                if (zP) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i8 |= i9;
            }
            i10 = i7 & 8;
            if (i10 != 0) {
                if ((i6 & 3072) == 0) {
                    eVar2 = eVar;
                    if (mVarA2.changed(eVar2)) {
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
                        if (mVarA2.P(function1)) {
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
                        z8 = z5;
                    } else {
                        i15 = 196608;
                        z8 = z5;
                        if ((i6 & 196608) == 0) {
                            if (mVarA2.t(z8)) {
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
                        if (mVarA2.t(z6)) {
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
                        if (mVarA2.t(z7)) {
                            i20 = 8388608;
                        } else {
                            i20 = 4194304;
                        }
                        i8 |= i20;
                    }
                    if ((i7 & 256) != 0) {
                        if ((i6 & 100663296) == 0) {
                            if (mVarA2.P(function3)) {
                                i21 = 67108864;
                            } else {
                                i21 = 33554432;
                            }
                            i8 |= i21;
                        }
                        z9 = true;
                        if ((i8 & 38347923) != 38347922) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (mVarA2.e(z10, i8 & 1)) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i12 != 0) {
                                function6 = null;
                            } else {
                                function6 = function1;
                            }
                            if (i14 != 0) {
                                z8 = false;
                            }
                            if (i17 != 0) {
                                z14 = true;
                            } else {
                                z14 = z6;
                            }
                            if (i19 != 0) {
                                z15 = false;
                            } else {
                                z15 = z7;
                            }
                            if (p008n1.w.P()) {
                                p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                            }
                            objN = mVarA2.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                                mVarA2.G(objN);
                            }
                            p0Var = (kotlinx.coroutines.p0) objN;
                            objN2 = mVarA2.N();
                            if (objN2 == companion.a()) {
                                objN2 = q4.d(Boolean.FALSE, null, 2, null);
                                mVarA2.G(objN2);
                            }
                            b2Var = (p008n1.b2) objN2;
                            if (z15 || !(w(mVarA2, 0).getValue().booleanValue() || ((Boolean) b2Var.getValue()).booleanValue())) {
                                z16 = false;
                            } else {
                                z16 = true;
                            }
                            androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
                            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                            iA = p008n1.h.a(mVarA2, 0);
                            p008n1.i0 i0VarF = mVarA2.f();
                            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, companion2);
                            z2.g.Companion companion3 = z2.g.INSTANCE;
                            boolean z18 = z16;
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
                            z4.b(mVarA, d0VarI, companion3.e());
                            z4.b(mVarA, i0VarF, companion3.g());
                            function2B = companion3.b();
                            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                                mVarA.G(Integer.valueOf(iA));
                                mVarA.c(Integer.valueOf(iA), function2B);
                            }
                            z4.b(mVarA, eVarE, companion3.f());
                            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                            if (wiVar.isVisible()) {
                                mVarA2.s(-1891243071);
                                if (!z8 || z18) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                Function2<? super p008n1.m, ? super Integer, Unit> function7 = function4;
                                b2Var2 = b2Var;
                                l(qVar, wiVar, function6, p0Var, z17, b2Var2, function7, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                                mVarA2 = mVarA2;
                                mVarA2.q();
                            } else {
                                b2Var2 = b2Var;
                                mVarA2.s(-1890863476);
                                mVarA2.q();
                            }
                            int i22 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                            wiVar2 = wiVar;
                            boolean z19 = z14;
                            boolean z20 = z15;
                            eVar3 = eVar4;
                            o(z19, wiVar2, b2Var2, z20, eVar3, function3, mVarA2, i22, 0);
                            mVarA2.i();
                            if ((i8 & 896) != 256 && ((i8 & 512) == 0 || !mVarA2.P(wiVar2))) {
                                z9 = false;
                            }
                            objN3 = mVarA2.N();
                            if (z9 || objN3 == companion.a()) {
                                objN3 = new Function1() { // from class: j1.j0
                                    public final Object invoke(Object obj) {
                                        return o0.j(wiVar2, (p008n1.w0) obj);
                                    }
                                };
                                mVarA2.G(objN3);
                            }
                            p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                            if (p008n1.w.P()) {
                                p008n1.w.X();
                            }
                            z11 = z19;
                            z12 = z20;
                            function5 = function6;
                        } else {
                            wiVar2 = wiVar;
                            mVarA2.n();
                            z11 = z6;
                            eVar3 = eVar2;
                            function5 = function1;
                            z12 = z7;
                        }
                        p008n1.m mVar2 = mVarA2;
                        z13 = z8;
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            final wi wiVar3 = wiVar2;
                            w3VarC.a(new Function2() { // from class: j1.k0
                                public final Object invoke(Object obj, Object obj2) {
                                    return o0.k(qVar, function2, wiVar3, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i8 |= 100663296;
                    z9 = true;
                    if ((i8 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mVarA2.e(z10, i8 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i14 != 0) {
                            z8 = false;
                        }
                        if (i17 != 0) {
                            z14 = true;
                        } else {
                            z14 = z6;
                        }
                        if (i19 != 0) {
                            z15 = false;
                        } else {
                            z15 = z7;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                        }
                        objN = mVarA2.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                            mVarA2.G(objN);
                        }
                        p0Var = (kotlinx.coroutines.p0) objN;
                        objN2 = mVarA2.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(Boolean.FALSE, null, 2, null);
                            mVarA2.G(objN2);
                        }
                        b2Var = (p008n1.b2) objN2;
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        androidx.compose.ui.e.Companion companion4 = androidx.compose.ui.e.INSTANCE;
                        x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                        iA = p008n1.h.a(mVarA2, 0);
                        p008n1.i0 i0VarF2 = mVarA2.f();
                        androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, companion4);
                        z2.g.Companion companion5 = z2.g.INSTANCE;
                        boolean z110 = z16;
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
                        z4.b(mVarA, eVarE2, companion5.f());
                        androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                        if (wiVar.isVisible()) {
                            mVarA2.s(-1891243071);
                            if (z8) {
                                z17 = true;
                            } else {
                                z17 = true;
                            }
                            Function2<? super p008n1.m, ? super Integer, Unit> function8 = function4;
                            b2Var2 = b2Var;
                            l(qVar, wiVar, function6, p0Var, z17, b2Var2, function8, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                            mVarA2 = mVarA2;
                            mVarA2.q();
                        } else {
                            b2Var2 = b2Var;
                            mVarA2.s(-1890863476);
                            mVarA2.q();
                        }
                        int i23 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                        wiVar2 = wiVar;
                        boolean z111 = z14;
                        boolean z21 = z15;
                        eVar3 = eVar4;
                        o(z111, wiVar2, b2Var2, z21, eVar3, function3, mVarA2, i23, 0);
                        mVarA2.i();
                        if ((i8 & 896) != 256) {
                            z9 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z9) {
                            objN3 = new Function1() { // from class: j1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(wiVar2, (p008n1.w0) obj);
                                }
                            };
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: j1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(wiVar2, (p008n1.w0) obj);
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        z11 = z111;
                        z12 = z21;
                        function5 = function6;
                    } else {
                        wiVar2 = wiVar;
                        mVarA2.n();
                        z11 = z6;
                        eVar3 = eVar2;
                        function5 = function1;
                        z12 = z7;
                    }
                    p008n1.m mVar3 = mVarA2;
                    z13 = z8;
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        final wi wiVar4 = wiVar2;
                        w3VarC.a(new Function2() { // from class: j1.k0
                            public final Object invoke(Object obj, Object obj2) {
                                return o0.k(qVar, function2, wiVar4, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                    z8 = z5;
                } else {
                    i15 = 196608;
                    z8 = z5;
                    if ((i6 & 196608) == 0) {
                        if (mVarA2.t(z8)) {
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
                    if (mVarA2.t(z6)) {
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
                    if (mVarA2.t(z7)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA2.P(function3)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i8 |= i21;
                    }
                    z9 = true;
                    if ((i8 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mVarA2.e(z10, i8 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i14 != 0) {
                            z8 = false;
                        }
                        if (i17 != 0) {
                            z14 = true;
                        } else {
                            z14 = z6;
                        }
                        if (i19 != 0) {
                            z15 = false;
                        } else {
                            z15 = z7;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                        }
                        objN = mVarA2.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                            mVarA2.G(objN);
                        }
                        p0Var = (kotlinx.coroutines.p0) objN;
                        objN2 = mVarA2.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(Boolean.FALSE, null, 2, null);
                            mVarA2.G(objN2);
                        }
                        b2Var = (p008n1.b2) objN2;
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        androidx.compose.ui.e.Companion companion6 = androidx.compose.ui.e.INSTANCE;
                        x2.d0 d0VarI3 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                        iA = p008n1.h.a(mVarA2, 0);
                        p008n1.i0 i0VarF3 = mVarA2.f();
                        androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, companion6);
                        z2.g.Companion companion7 = z2.g.INSTANCE;
                        boolean z112 = z16;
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
                        z4.b(mVarA, eVarE3, companion7.f());
                        androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
                        if (wiVar.isVisible()) {
                            mVarA2.s(-1891243071);
                            if (z8) {
                                z17 = true;
                            } else {
                                z17 = true;
                            }
                            Function2<? super p008n1.m, ? super Integer, Unit> function9 = function4;
                            b2Var2 = b2Var;
                            l(qVar, wiVar, function6, p0Var, z17, b2Var2, function9, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                            mVarA2 = mVarA2;
                            mVarA2.q();
                        } else {
                            b2Var2 = b2Var;
                            mVarA2.s(-1890863476);
                            mVarA2.q();
                        }
                        int i24 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                        wiVar2 = wiVar;
                        boolean z113 = z14;
                        boolean z22 = z15;
                        eVar3 = eVar4;
                        o(z113, wiVar2, b2Var2, z22, eVar3, function3, mVarA2, i24, 0);
                        mVarA2.i();
                        if ((i8 & 896) != 256) {
                            z9 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z9) {
                            objN3 = new Function1() { // from class: j1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(wiVar2, (p008n1.w0) obj);
                                }
                            };
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: j1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(wiVar2, (p008n1.w0) obj);
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        z11 = z113;
                        z12 = z22;
                        function5 = function6;
                    } else {
                        wiVar2 = wiVar;
                        mVarA2.n();
                        z11 = z6;
                        eVar3 = eVar2;
                        function5 = function1;
                        z12 = z7;
                    }
                    p008n1.m mVar4 = mVarA2;
                    z13 = z8;
                    w3VarC = mVar4.C();
                    if (w3VarC != null) {
                        final wi wiVar5 = wiVar2;
                        w3VarC.a(new Function2() { // from class: j1.k0
                            public final Object invoke(Object obj, Object obj2) {
                                return o0.k(qVar, function2, wiVar5, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                z9 = true;
                if ((i8 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mVarA2.e(z10, i8 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z8 = false;
                    }
                    if (i17 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i19 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                        mVarA2.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    objN2 = mVarA2.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(Boolean.FALSE, null, 2, null);
                        mVarA2.G(objN2);
                    }
                    b2Var = (p008n1.b2) objN2;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.e.Companion companion8 = androidx.compose.ui.e.INSTANCE;
                    x2.d0 d0VarI4 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF4 = mVarA2.f();
                    androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, companion8);
                    z2.g.Companion companion9 = z2.g.INSTANCE;
                    boolean z114 = z16;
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
                    z4.b(mVarA, eVarE4, companion9.f());
                    androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3820a;
                    if (wiVar.isVisible()) {
                        mVarA2.s(-1891243071);
                        if (z8) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        Function2<? super p008n1.m, ? super Integer, Unit> function10 = function4;
                        b2Var2 = b2Var;
                        l(qVar, wiVar, function6, p0Var, z17, b2Var2, function10, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    } else {
                        b2Var2 = b2Var;
                        mVarA2.s(-1890863476);
                        mVarA2.q();
                    }
                    int i25 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    wiVar2 = wiVar;
                    boolean z115 = z14;
                    boolean z23 = z15;
                    eVar3 = eVar4;
                    o(z115, wiVar2, b2Var2, z23, eVar3, function3, mVarA2, i25, 0);
                    mVarA2.i();
                    if ((i8 & 896) != 256) {
                        z9 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z9) {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    z11 = z115;
                    z12 = z23;
                    function5 = function6;
                } else {
                    wiVar2 = wiVar;
                    mVarA2.n();
                    z11 = z6;
                    eVar3 = eVar2;
                    function5 = function1;
                    z12 = z7;
                }
                p008n1.m mVar5 = mVarA2;
                z13 = z8;
                w3VarC = mVar5.C();
                if (w3VarC != null) {
                    final wi wiVar6 = wiVar2;
                    w3VarC.a(new Function2() { // from class: j1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, wiVar6, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            eVar2 = eVar;
            i12 = i7 & 16;
            if (i12 != 0) {
                if ((i6 & 24576) == 0) {
                    function1 = function0;
                    if (mVarA2.P(function1)) {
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
                    z8 = z5;
                } else {
                    i15 = 196608;
                    z8 = z5;
                    if ((i6 & 196608) == 0) {
                        if (mVarA2.t(z8)) {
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
                    if (mVarA2.t(z6)) {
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
                    if (mVarA2.t(z7)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA2.P(function3)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i8 |= i21;
                    }
                    z9 = true;
                    if ((i8 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mVarA2.e(z10, i8 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i14 != 0) {
                            z8 = false;
                        }
                        if (i17 != 0) {
                            z14 = true;
                        } else {
                            z14 = z6;
                        }
                        if (i19 != 0) {
                            z15 = false;
                        } else {
                            z15 = z7;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                        }
                        objN = mVarA2.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                            mVarA2.G(objN);
                        }
                        p0Var = (kotlinx.coroutines.p0) objN;
                        objN2 = mVarA2.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(Boolean.FALSE, null, 2, null);
                            mVarA2.G(objN2);
                        }
                        b2Var = (p008n1.b2) objN2;
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        androidx.compose.ui.e.Companion companion10 = androidx.compose.ui.e.INSTANCE;
                        x2.d0 d0VarI5 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                        iA = p008n1.h.a(mVarA2, 0);
                        p008n1.i0 i0VarF5 = mVarA2.f();
                        androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA2, companion10);
                        z2.g.Companion companion11 = z2.g.INSTANCE;
                        boolean z116 = z16;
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
                        z4.b(mVarA, eVarE5, companion11.f());
                        androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.f3820a;
                        if (wiVar.isVisible()) {
                            mVarA2.s(-1891243071);
                            if (z8) {
                                z17 = true;
                            } else {
                                z17 = true;
                            }
                            Function2<? super p008n1.m, ? super Integer, Unit> function11 = function4;
                            b2Var2 = b2Var;
                            l(qVar, wiVar, function6, p0Var, z17, b2Var2, function11, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                            mVarA2 = mVarA2;
                            mVarA2.q();
                        } else {
                            b2Var2 = b2Var;
                            mVarA2.s(-1890863476);
                            mVarA2.q();
                        }
                        int i26 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                        wiVar2 = wiVar;
                        boolean z117 = z14;
                        boolean z24 = z15;
                        eVar3 = eVar4;
                        o(z117, wiVar2, b2Var2, z24, eVar3, function3, mVarA2, i26, 0);
                        mVarA2.i();
                        if ((i8 & 896) != 256) {
                            z9 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z9) {
                            objN3 = new Function1() { // from class: j1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(wiVar2, (p008n1.w0) obj);
                                }
                            };
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: j1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(wiVar2, (p008n1.w0) obj);
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        z11 = z117;
                        z12 = z24;
                        function5 = function6;
                    } else {
                        wiVar2 = wiVar;
                        mVarA2.n();
                        z11 = z6;
                        eVar3 = eVar2;
                        function5 = function1;
                        z12 = z7;
                    }
                    p008n1.m mVar6 = mVarA2;
                    z13 = z8;
                    w3VarC = mVar6.C();
                    if (w3VarC != null) {
                        final wi wiVar7 = wiVar2;
                        w3VarC.a(new Function2() { // from class: j1.k0
                            public final Object invoke(Object obj, Object obj2) {
                                return o0.k(qVar, function2, wiVar7, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                z9 = true;
                if ((i8 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mVarA2.e(z10, i8 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z8 = false;
                    }
                    if (i17 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i19 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                        mVarA2.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    objN2 = mVarA2.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(Boolean.FALSE, null, 2, null);
                        mVarA2.G(objN2);
                    }
                    b2Var = (p008n1.b2) objN2;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.e.Companion companion12 = androidx.compose.ui.e.INSTANCE;
                    x2.d0 d0VarI6 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF6 = mVarA2.f();
                    androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA2, companion12);
                    z2.g.Companion companion13 = z2.g.INSTANCE;
                    boolean z118 = z16;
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
                    z4.b(mVarA, eVarE6, companion13.f());
                    androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.f3820a;
                    if (wiVar.isVisible()) {
                        mVarA2.s(-1891243071);
                        if (z8) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        Function2<? super p008n1.m, ? super Integer, Unit> function12 = function4;
                        b2Var2 = b2Var;
                        l(qVar, wiVar, function6, p0Var, z17, b2Var2, function12, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    } else {
                        b2Var2 = b2Var;
                        mVarA2.s(-1890863476);
                        mVarA2.q();
                    }
                    int i27 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    wiVar2 = wiVar;
                    boolean z119 = z14;
                    boolean z25 = z15;
                    eVar3 = eVar4;
                    o(z119, wiVar2, b2Var2, z25, eVar3, function3, mVarA2, i27, 0);
                    mVarA2.i();
                    if ((i8 & 896) != 256) {
                        z9 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z9) {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    z11 = z119;
                    z12 = z25;
                    function5 = function6;
                } else {
                    wiVar2 = wiVar;
                    mVarA2.n();
                    z11 = z6;
                    eVar3 = eVar2;
                    function5 = function1;
                    z12 = z7;
                }
                p008n1.m mVar7 = mVarA2;
                z13 = z8;
                w3VarC = mVar7.C();
                if (w3VarC != null) {
                    final wi wiVar8 = wiVar2;
                    w3VarC.a(new Function2() { // from class: j1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, wiVar8, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                z8 = z5;
            } else {
                i15 = 196608;
                z8 = z5;
                if ((i6 & 196608) == 0) {
                    if (mVarA2.t(z8)) {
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
                if (mVarA2.t(z6)) {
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
                if (mVarA2.t(z7)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA2.P(function3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                z9 = true;
                if ((i8 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mVarA2.e(z10, i8 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z8 = false;
                    }
                    if (i17 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i19 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                        mVarA2.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    objN2 = mVarA2.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(Boolean.FALSE, null, 2, null);
                        mVarA2.G(objN2);
                    }
                    b2Var = (p008n1.b2) objN2;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.e.Companion companion14 = androidx.compose.ui.e.INSTANCE;
                    x2.d0 d0VarI7 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF7 = mVarA2.f();
                    androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA2, companion14);
                    z2.g.Companion companion15 = z2.g.INSTANCE;
                    boolean z1110 = z16;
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
                    z4.b(mVarA, eVarE7, companion15.f());
                    androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.f3820a;
                    if (wiVar.isVisible()) {
                        mVarA2.s(-1891243071);
                        if (z8) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        Function2<? super p008n1.m, ? super Integer, Unit> function13 = function4;
                        b2Var2 = b2Var;
                        l(qVar, wiVar, function6, p0Var, z17, b2Var2, function13, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    } else {
                        b2Var2 = b2Var;
                        mVarA2.s(-1890863476);
                        mVarA2.q();
                    }
                    int i28 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    wiVar2 = wiVar;
                    boolean z1111 = z14;
                    boolean z26 = z15;
                    eVar3 = eVar4;
                    o(z1111, wiVar2, b2Var2, z26, eVar3, function3, mVarA2, i28, 0);
                    mVarA2.i();
                    if ((i8 & 896) != 256) {
                        z9 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z9) {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    z11 = z1111;
                    z12 = z26;
                    function5 = function6;
                } else {
                    wiVar2 = wiVar;
                    mVarA2.n();
                    z11 = z6;
                    eVar3 = eVar2;
                    function5 = function1;
                    z12 = z7;
                }
                p008n1.m mVar8 = mVarA2;
                z13 = z8;
                w3VarC = mVar8.C();
                if (w3VarC != null) {
                    final wi wiVar9 = wiVar2;
                    w3VarC.a(new Function2() { // from class: j1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, wiVar9, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            z9 = true;
            if ((i8 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (mVarA2.e(z10, i8 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i12 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i14 != 0) {
                    z8 = false;
                }
                if (i17 != 0) {
                    z14 = true;
                } else {
                    z14 = z6;
                }
                if (i19 != 0) {
                    z15 = false;
                } else {
                    z15 = z7;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                }
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                    mVarA2.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                objN2 = mVarA2.N();
                if (objN2 == companion.a()) {
                    objN2 = q4.d(Boolean.FALSE, null, 2, null);
                    mVarA2.G(objN2);
                }
                b2Var = (p008n1.b2) objN2;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.e.Companion companion16 = androidx.compose.ui.e.INSTANCE;
                x2.d0 d0VarI8 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF8 = mVarA2.f();
                androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA2, companion16);
                z2.g.Companion companion17 = z2.g.INSTANCE;
                boolean z1112 = z16;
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
                z4.b(mVarA, eVarE8, companion17.f());
                androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.f3820a;
                if (wiVar.isVisible()) {
                    mVarA2.s(-1891243071);
                    if (z8) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    Function2<? super p008n1.m, ? super Integer, Unit> function14 = function4;
                    b2Var2 = b2Var;
                    l(qVar, wiVar, function6, p0Var, z17, b2Var2, function14, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                    mVarA2 = mVarA2;
                    mVarA2.q();
                } else {
                    b2Var2 = b2Var;
                    mVarA2.s(-1890863476);
                    mVarA2.q();
                }
                int i29 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                wiVar2 = wiVar;
                boolean z1113 = z14;
                boolean z27 = z15;
                eVar3 = eVar4;
                o(z1113, wiVar2, b2Var2, z27, eVar3, function3, mVarA2, i29, 0);
                mVarA2.i();
                if ((i8 & 896) != 256) {
                    z9 = false;
                }
                objN3 = mVarA2.N();
                if (z9) {
                    objN3 = new Function1() { // from class: j1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(wiVar2, (p008n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: j1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(wiVar2, (p008n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                }
                p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                z11 = z1113;
                z12 = z27;
                function5 = function6;
            } else {
                wiVar2 = wiVar;
                mVarA2.n();
                z11 = z6;
                eVar3 = eVar2;
                function5 = function1;
                z12 = z7;
            }
            p008n1.m mVar9 = mVarA2;
            z13 = z8;
            w3VarC = mVar9.C();
            if (w3VarC != null) {
                final wi wiVar10 = wiVar2;
                w3VarC.a(new Function2() { // from class: j1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.k(qVar, function2, wiVar10, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                zP = mVarA2.changed(wiVar);
            } else {
                zP = mVarA2.P(wiVar);
            }
            if (zP) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i8 |= i9;
        }
        i10 = i7 & 8;
        if (i10 != 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                if (mVarA2.changed(eVar2)) {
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
                    if (mVarA2.P(function1)) {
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
                    z8 = z5;
                } else {
                    i15 = 196608;
                    z8 = z5;
                    if ((i6 & 196608) == 0) {
                        if (mVarA2.t(z8)) {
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
                    if (mVarA2.t(z6)) {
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
                    if (mVarA2.t(z7)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i8 |= i20;
                }
                if ((i7 & 256) != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA2.P(function3)) {
                            i21 = 67108864;
                        } else {
                            i21 = 33554432;
                        }
                        i8 |= i21;
                    }
                    z9 = true;
                    if ((i8 & 38347923) != 38347922) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (mVarA2.e(z10, i8 & 1)) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i12 != 0) {
                            function6 = null;
                        } else {
                            function6 = function1;
                        }
                        if (i14 != 0) {
                            z8 = false;
                        }
                        if (i17 != 0) {
                            z14 = true;
                        } else {
                            z14 = z6;
                        }
                        if (i19 != 0) {
                            z15 = false;
                        } else {
                            z15 = z7;
                        }
                        if (p008n1.w.P()) {
                            p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                        }
                        objN = mVarA2.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                            mVarA2.G(objN);
                        }
                        p0Var = (kotlinx.coroutines.p0) objN;
                        objN2 = mVarA2.N();
                        if (objN2 == companion.a()) {
                            objN2 = q4.d(Boolean.FALSE, null, 2, null);
                            mVarA2.G(objN2);
                        }
                        b2Var = (p008n1.b2) objN2;
                        if (z15) {
                            z16 = false;
                        } else {
                            z16 = false;
                        }
                        androidx.compose.ui.e.Companion companion18 = androidx.compose.ui.e.INSTANCE;
                        x2.d0 d0VarI9 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                        iA = p008n1.h.a(mVarA2, 0);
                        p008n1.i0 i0VarF9 = mVarA2.f();
                        androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA2, companion18);
                        z2.g.Companion companion19 = z2.g.INSTANCE;
                        boolean z1114 = z16;
                        function0A = companion19.a();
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
                        z4.b(mVarA, d0VarI9, companion19.e());
                        z4.b(mVarA, i0VarF9, companion19.g());
                        function2B = companion19.b();
                        if (mVarA.getInserting()) {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iA));
                            mVarA.c(Integer.valueOf(iA), function2B);
                        }
                        z4.b(mVarA, eVarE9, companion19.f());
                        androidx.compose.foundation.layout.w wVar9 = androidx.compose.foundation.layout.w.f3820a;
                        if (wiVar.isVisible()) {
                            mVarA2.s(-1891243071);
                            if (z8) {
                                z17 = true;
                            } else {
                                z17 = true;
                            }
                            Function2<? super p008n1.m, ? super Integer, Unit> function15 = function4;
                            b2Var2 = b2Var;
                            l(qVar, wiVar, function6, p0Var, z17, b2Var2, function15, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                            mVarA2 = mVarA2;
                            mVarA2.q();
                        } else {
                            b2Var2 = b2Var;
                            mVarA2.s(-1890863476);
                            mVarA2.q();
                        }
                        int i210 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                        wiVar2 = wiVar;
                        boolean z1115 = z14;
                        boolean z28 = z15;
                        eVar3 = eVar4;
                        o(z1115, wiVar2, b2Var2, z28, eVar3, function3, mVarA2, i210, 0);
                        mVarA2.i();
                        if ((i8 & 896) != 256) {
                            z9 = false;
                        }
                        objN3 = mVarA2.N();
                        if (z9) {
                            objN3 = new Function1() { // from class: j1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(wiVar2, (p008n1.w0) obj);
                                }
                            };
                            mVarA2.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: j1.j0
                                public final Object invoke(Object obj) {
                                    return o0.j(wiVar2, (p008n1.w0) obj);
                                }
                            };
                            mVarA2.G(objN3);
                        }
                        p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                        if (p008n1.w.P()) {
                            p008n1.w.X();
                        }
                        z11 = z1115;
                        z12 = z28;
                        function5 = function6;
                    } else {
                        wiVar2 = wiVar;
                        mVarA2.n();
                        z11 = z6;
                        eVar3 = eVar2;
                        function5 = function1;
                        z12 = z7;
                    }
                    p008n1.m mVar10 = mVarA2;
                    z13 = z8;
                    w3VarC = mVar10.C();
                    if (w3VarC != null) {
                        final wi wiVar11 = wiVar2;
                        w3VarC.a(new Function2() { // from class: j1.k0
                            public final Object invoke(Object obj, Object obj2) {
                                return o0.k(qVar, function2, wiVar11, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 100663296;
                z9 = true;
                if ((i8 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mVarA2.e(z10, i8 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z8 = false;
                    }
                    if (i17 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i19 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                        mVarA2.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    objN2 = mVarA2.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(Boolean.FALSE, null, 2, null);
                        mVarA2.G(objN2);
                    }
                    b2Var = (p008n1.b2) objN2;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.e.Companion companion110 = androidx.compose.ui.e.INSTANCE;
                    x2.d0 d0VarI10 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF10 = mVarA2.f();
                    androidx.compose.ui.e eVarE10 = androidx.compose.ui.c.e(mVarA2, companion110);
                    z2.g.Companion companion111 = z2.g.INSTANCE;
                    boolean z1116 = z16;
                    function0A = companion111.a();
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
                    z4.b(mVarA, d0VarI10, companion111.e());
                    z4.b(mVarA, i0VarF10, companion111.g());
                    function2B = companion111.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE10, companion111.f());
                    androidx.compose.foundation.layout.w wVar10 = androidx.compose.foundation.layout.w.f3820a;
                    if (wiVar.isVisible()) {
                        mVarA2.s(-1891243071);
                        if (z8) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        Function2<? super p008n1.m, ? super Integer, Unit> function16 = function4;
                        b2Var2 = b2Var;
                        l(qVar, wiVar, function6, p0Var, z17, b2Var2, function16, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    } else {
                        b2Var2 = b2Var;
                        mVarA2.s(-1890863476);
                        mVarA2.q();
                    }
                    int i211 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    wiVar2 = wiVar;
                    boolean z1117 = z14;
                    boolean z29 = z15;
                    eVar3 = eVar4;
                    o(z1117, wiVar2, b2Var2, z29, eVar3, function3, mVarA2, i211, 0);
                    mVarA2.i();
                    if ((i8 & 896) != 256) {
                        z9 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z9) {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    z11 = z1117;
                    z12 = z29;
                    function5 = function6;
                } else {
                    wiVar2 = wiVar;
                    mVarA2.n();
                    z11 = z6;
                    eVar3 = eVar2;
                    function5 = function1;
                    z12 = z7;
                }
                p008n1.m mVar11 = mVarA2;
                z13 = z8;
                w3VarC = mVar11.C();
                if (w3VarC != null) {
                    final wi wiVar12 = wiVar2;
                    w3VarC.a(new Function2() { // from class: j1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, wiVar12, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
                z8 = z5;
            } else {
                i15 = 196608;
                z8 = z5;
                if ((i6 & 196608) == 0) {
                    if (mVarA2.t(z8)) {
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
                if (mVarA2.t(z6)) {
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
                if (mVarA2.t(z7)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA2.P(function3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                z9 = true;
                if ((i8 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mVarA2.e(z10, i8 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z8 = false;
                    }
                    if (i17 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i19 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                        mVarA2.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    objN2 = mVarA2.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(Boolean.FALSE, null, 2, null);
                        mVarA2.G(objN2);
                    }
                    b2Var = (p008n1.b2) objN2;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.e.Companion companion112 = androidx.compose.ui.e.INSTANCE;
                    x2.d0 d0VarI11 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF11 = mVarA2.f();
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA2, companion112);
                    z2.g.Companion companion113 = z2.g.INSTANCE;
                    boolean z1118 = z16;
                    function0A = companion113.a();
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
                    z4.b(mVarA, d0VarI11, companion113.e());
                    z4.b(mVarA, i0VarF11, companion113.g());
                    function2B = companion113.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE11, companion113.f());
                    androidx.compose.foundation.layout.w wVar11 = androidx.compose.foundation.layout.w.f3820a;
                    if (wiVar.isVisible()) {
                        mVarA2.s(-1891243071);
                        if (z8) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        Function2<? super p008n1.m, ? super Integer, Unit> function17 = function4;
                        b2Var2 = b2Var;
                        l(qVar, wiVar, function6, p0Var, z17, b2Var2, function17, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    } else {
                        b2Var2 = b2Var;
                        mVarA2.s(-1890863476);
                        mVarA2.q();
                    }
                    int i212 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    wiVar2 = wiVar;
                    boolean z1119 = z14;
                    boolean z210 = z15;
                    eVar3 = eVar4;
                    o(z1119, wiVar2, b2Var2, z210, eVar3, function3, mVarA2, i212, 0);
                    mVarA2.i();
                    if ((i8 & 896) != 256) {
                        z9 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z9) {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    z11 = z1119;
                    z12 = z210;
                    function5 = function6;
                } else {
                    wiVar2 = wiVar;
                    mVarA2.n();
                    z11 = z6;
                    eVar3 = eVar2;
                    function5 = function1;
                    z12 = z7;
                }
                p008n1.m mVar12 = mVarA2;
                z13 = z8;
                w3VarC = mVar12.C();
                if (w3VarC != null) {
                    final wi wiVar13 = wiVar2;
                    w3VarC.a(new Function2() { // from class: j1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, wiVar13, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            z9 = true;
            if ((i8 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (mVarA2.e(z10, i8 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i12 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i14 != 0) {
                    z8 = false;
                }
                if (i17 != 0) {
                    z14 = true;
                } else {
                    z14 = z6;
                }
                if (i19 != 0) {
                    z15 = false;
                } else {
                    z15 = z7;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                }
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                    mVarA2.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                objN2 = mVarA2.N();
                if (objN2 == companion.a()) {
                    objN2 = q4.d(Boolean.FALSE, null, 2, null);
                    mVarA2.G(objN2);
                }
                b2Var = (p008n1.b2) objN2;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.e.Companion companion114 = androidx.compose.ui.e.INSTANCE;
                x2.d0 d0VarI12 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF12 = mVarA2.f();
                androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA2, companion114);
                z2.g.Companion companion115 = z2.g.INSTANCE;
                boolean z11110 = z16;
                function0A = companion115.a();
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
                z4.b(mVarA, d0VarI12, companion115.e());
                z4.b(mVarA, i0VarF12, companion115.g());
                function2B = companion115.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE12, companion115.f());
                androidx.compose.foundation.layout.w wVar12 = androidx.compose.foundation.layout.w.f3820a;
                if (wiVar.isVisible()) {
                    mVarA2.s(-1891243071);
                    if (z8) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    Function2<? super p008n1.m, ? super Integer, Unit> function18 = function4;
                    b2Var2 = b2Var;
                    l(qVar, wiVar, function6, p0Var, z17, b2Var2, function18, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                    mVarA2 = mVarA2;
                    mVarA2.q();
                } else {
                    b2Var2 = b2Var;
                    mVarA2.s(-1890863476);
                    mVarA2.q();
                }
                int i213 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                wiVar2 = wiVar;
                boolean z11111 = z14;
                boolean z211 = z15;
                eVar3 = eVar4;
                o(z11111, wiVar2, b2Var2, z211, eVar3, function3, mVarA2, i213, 0);
                mVarA2.i();
                if ((i8 & 896) != 256) {
                    z9 = false;
                }
                objN3 = mVarA2.N();
                if (z9) {
                    objN3 = new Function1() { // from class: j1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(wiVar2, (p008n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: j1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(wiVar2, (p008n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                }
                p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                z11 = z11111;
                z12 = z211;
                function5 = function6;
            } else {
                wiVar2 = wiVar;
                mVarA2.n();
                z11 = z6;
                eVar3 = eVar2;
                function5 = function1;
                z12 = z7;
            }
            p008n1.m mVar13 = mVarA2;
            z13 = z8;
            w3VarC = mVar13.C();
            if (w3VarC != null) {
                final wi wiVar14 = wiVar2;
                w3VarC.a(new Function2() { // from class: j1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.k(qVar, function2, wiVar14, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
        i12 = i7 & 16;
        if (i12 != 0) {
            if ((i6 & 24576) == 0) {
                function1 = function0;
                if (mVarA2.P(function1)) {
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
                z8 = z5;
            } else {
                i15 = 196608;
                z8 = z5;
                if ((i6 & 196608) == 0) {
                    if (mVarA2.t(z8)) {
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
                if (mVarA2.t(z6)) {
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
                if (mVarA2.t(z7)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i8 |= i20;
            }
            if ((i7 & 256) != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA2.P(function3)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i8 |= i21;
                }
                z9 = true;
                if ((i8 & 38347923) != 38347922) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (mVarA2.e(z10, i8 & 1)) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i12 != 0) {
                        function6 = null;
                    } else {
                        function6 = function1;
                    }
                    if (i14 != 0) {
                        z8 = false;
                    }
                    if (i17 != 0) {
                        z14 = true;
                    } else {
                        z14 = z6;
                    }
                    if (i19 != 0) {
                        z15 = false;
                    } else {
                        z15 = z7;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                    }
                    objN = mVarA2.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                        mVarA2.G(objN);
                    }
                    p0Var = (kotlinx.coroutines.p0) objN;
                    objN2 = mVarA2.N();
                    if (objN2 == companion.a()) {
                        objN2 = q4.d(Boolean.FALSE, null, 2, null);
                        mVarA2.G(objN2);
                    }
                    b2Var = (p008n1.b2) objN2;
                    if (z15) {
                        z16 = false;
                    } else {
                        z16 = false;
                    }
                    androidx.compose.ui.e.Companion companion116 = androidx.compose.ui.e.INSTANCE;
                    x2.d0 d0VarI13 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF13 = mVarA2.f();
                    androidx.compose.ui.e eVarE13 = androidx.compose.ui.c.e(mVarA2, companion116);
                    z2.g.Companion companion117 = z2.g.INSTANCE;
                    boolean z11112 = z16;
                    function0A = companion117.a();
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
                    z4.b(mVarA, d0VarI13, companion117.e());
                    z4.b(mVarA, i0VarF13, companion117.g());
                    function2B = companion117.b();
                    if (mVarA.getInserting()) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE13, companion117.f());
                    androidx.compose.foundation.layout.w wVar13 = androidx.compose.foundation.layout.w.f3820a;
                    if (wiVar.isVisible()) {
                        mVarA2.s(-1891243071);
                        if (z8) {
                            z17 = true;
                        } else {
                            z17 = true;
                        }
                        Function2<? super p008n1.m, ? super Integer, Unit> function19 = function4;
                        b2Var2 = b2Var;
                        l(qVar, wiVar, function6, p0Var, z17, b2Var2, function19, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                        mVarA2 = mVarA2;
                        mVarA2.q();
                    } else {
                        b2Var2 = b2Var;
                        mVarA2.s(-1890863476);
                        mVarA2.q();
                    }
                    int i214 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                    wiVar2 = wiVar;
                    boolean z11113 = z14;
                    boolean z212 = z15;
                    eVar3 = eVar4;
                    o(z11113, wiVar2, b2Var2, z212, eVar3, function3, mVarA2, i214, 0);
                    mVarA2.i();
                    if ((i8 & 896) != 256) {
                        z9 = false;
                    }
                    objN3 = mVarA2.N();
                    if (z9) {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: j1.j0
                            public final Object invoke(Object obj) {
                                return o0.j(wiVar2, (p008n1.w0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                    z11 = z11113;
                    z12 = z212;
                    function5 = function6;
                } else {
                    wiVar2 = wiVar;
                    mVarA2.n();
                    z11 = z6;
                    eVar3 = eVar2;
                    function5 = function1;
                    z12 = z7;
                }
                p008n1.m mVar14 = mVarA2;
                z13 = z8;
                w3VarC = mVar14.C();
                if (w3VarC != null) {
                    final wi wiVar15 = wiVar2;
                    w3VarC.a(new Function2() { // from class: j1.k0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.k(qVar, function2, wiVar15, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 100663296;
            z9 = true;
            if ((i8 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (mVarA2.e(z10, i8 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i12 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i14 != 0) {
                    z8 = false;
                }
                if (i17 != 0) {
                    z14 = true;
                } else {
                    z14 = z6;
                }
                if (i19 != 0) {
                    z15 = false;
                } else {
                    z15 = z7;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                }
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                    mVarA2.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                objN2 = mVarA2.N();
                if (objN2 == companion.a()) {
                    objN2 = q4.d(Boolean.FALSE, null, 2, null);
                    mVarA2.G(objN2);
                }
                b2Var = (p008n1.b2) objN2;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.e.Companion companion118 = androidx.compose.ui.e.INSTANCE;
                x2.d0 d0VarI14 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF14 = mVarA2.f();
                androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA2, companion118);
                z2.g.Companion companion119 = z2.g.INSTANCE;
                boolean z11114 = z16;
                function0A = companion119.a();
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
                z4.b(mVarA, d0VarI14, companion119.e());
                z4.b(mVarA, i0VarF14, companion119.g());
                function2B = companion119.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE14, companion119.f());
                androidx.compose.foundation.layout.w wVar14 = androidx.compose.foundation.layout.w.f3820a;
                if (wiVar.isVisible()) {
                    mVarA2.s(-1891243071);
                    if (z8) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    Function2<? super p008n1.m, ? super Integer, Unit> function110 = function4;
                    b2Var2 = b2Var;
                    l(qVar, wiVar, function6, p0Var, z17, b2Var2, function110, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                    mVarA2 = mVarA2;
                    mVarA2.q();
                } else {
                    b2Var2 = b2Var;
                    mVarA2.s(-1890863476);
                    mVarA2.q();
                }
                int i215 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                wiVar2 = wiVar;
                boolean z11115 = z14;
                boolean z213 = z15;
                eVar3 = eVar4;
                o(z11115, wiVar2, b2Var2, z213, eVar3, function3, mVarA2, i215, 0);
                mVarA2.i();
                if ((i8 & 896) != 256) {
                    z9 = false;
                }
                objN3 = mVarA2.N();
                if (z9) {
                    objN3 = new Function1() { // from class: j1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(wiVar2, (p008n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: j1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(wiVar2, (p008n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                }
                p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                z11 = z11115;
                z12 = z213;
                function5 = function6;
            } else {
                wiVar2 = wiVar;
                mVarA2.n();
                z11 = z6;
                eVar3 = eVar2;
                function5 = function1;
                z12 = z7;
            }
            p008n1.m mVar15 = mVarA2;
            z13 = z8;
            w3VarC = mVar15.C();
            if (w3VarC != null) {
                final wi wiVar16 = wiVar2;
                w3VarC.a(new Function2() { // from class: j1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.k(qVar, function2, wiVar16, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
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
            z8 = z5;
        } else {
            i15 = 196608;
            z8 = z5;
            if ((i6 & 196608) == 0) {
                if (mVarA2.t(z8)) {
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
            if (mVarA2.t(z6)) {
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
            if (mVarA2.t(z7)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i8 |= i20;
        }
        if ((i7 & 256) != 0) {
            if ((i6 & 100663296) == 0) {
                if (mVarA2.P(function3)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i8 |= i21;
            }
            z9 = true;
            if ((i8 & 38347923) != 38347922) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (mVarA2.e(z10, i8 & 1)) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if (i12 != 0) {
                    function6 = null;
                } else {
                    function6 = function1;
                }
                if (i14 != 0) {
                    z8 = false;
                }
                if (i17 != 0) {
                    z14 = true;
                } else {
                    z14 = z6;
                }
                if (i19 != 0) {
                    z15 = false;
                } else {
                    z15 = z7;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
                }
                objN = mVarA2.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                    mVarA2.G(objN);
                }
                p0Var = (kotlinx.coroutines.p0) objN;
                objN2 = mVarA2.N();
                if (objN2 == companion.a()) {
                    objN2 = q4.d(Boolean.FALSE, null, 2, null);
                    mVarA2.G(objN2);
                }
                b2Var = (p008n1.b2) objN2;
                if (z15) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                androidx.compose.ui.e.Companion companion1110 = androidx.compose.ui.e.INSTANCE;
                x2.d0 d0VarI15 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF15 = mVarA2.f();
                androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA2, companion1110);
                z2.g.Companion companion1111 = z2.g.INSTANCE;
                boolean z11116 = z16;
                function0A = companion1111.a();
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
                z4.b(mVarA, d0VarI15, companion1111.e());
                z4.b(mVarA, i0VarF15, companion1111.g());
                function2B = companion1111.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE15, companion1111.f());
                androidx.compose.foundation.layout.w wVar15 = androidx.compose.foundation.layout.w.f3820a;
                if (wiVar.isVisible()) {
                    mVarA2.s(-1891243071);
                    if (z8) {
                        z17 = true;
                    } else {
                        z17 = true;
                    }
                    Function2<? super p008n1.m, ? super Integer, Unit> function111 = function4;
                    b2Var2 = b2Var;
                    l(qVar, wiVar, function6, p0Var, z17, b2Var2, function111, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                    mVarA2 = mVarA2;
                    mVarA2.q();
                } else {
                    b2Var2 = b2Var;
                    mVarA2.s(-1890863476);
                    mVarA2.q();
                }
                int i216 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
                wiVar2 = wiVar;
                boolean z11117 = z14;
                boolean z214 = z15;
                eVar3 = eVar4;
                o(z11117, wiVar2, b2Var2, z214, eVar3, function3, mVarA2, i216, 0);
                mVarA2.i();
                if ((i8 & 896) != 256) {
                    z9 = false;
                }
                objN3 = mVarA2.N();
                if (z9) {
                    objN3 = new Function1() { // from class: j1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(wiVar2, (p008n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: j1.j0
                        public final Object invoke(Object obj) {
                            return o0.j(wiVar2, (p008n1.w0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                }
                p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
                z11 = z11117;
                z12 = z214;
                function5 = function6;
            } else {
                wiVar2 = wiVar;
                mVarA2.n();
                z11 = z6;
                eVar3 = eVar2;
                function5 = function1;
                z12 = z7;
            }
            p008n1.m mVar16 = mVarA2;
            z13 = z8;
            w3VarC = mVar16.C();
            if (w3VarC != null) {
                final wi wiVar17 = wiVar2;
                w3VarC.a(new Function2() { // from class: j1.k0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.k(qVar, function2, wiVar17, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 100663296;
        z9 = true;
        if ((i8 & 38347923) != 38347922) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (mVarA2.e(z10, i8 & 1)) {
            if (i10 != 0) {
                eVar4 = androidx.compose.ui.e.INSTANCE;
            } else {
                eVar4 = eVar2;
            }
            if (i12 != 0) {
                function6 = null;
            } else {
                function6 = function1;
            }
            if (i14 != 0) {
                z8 = false;
            }
            if (i17 != 0) {
                z14 = true;
            } else {
                z14 = z6;
            }
            if (i19 != 0) {
                z15 = false;
            } else {
                z15 = z7;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(-1221877520, i8, -1, "androidx.compose.material3.internal.BasicTooltipBox (BasicTooltip.kt:103)");
            }
            objN = mVarA2.N();
            companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                mVarA2.G(objN);
            }
            p0Var = (kotlinx.coroutines.p0) objN;
            objN2 = mVarA2.N();
            if (objN2 == companion.a()) {
                objN2 = q4.d(Boolean.FALSE, null, 2, null);
                mVarA2.G(objN2);
            }
            b2Var = (p008n1.b2) objN2;
            if (z15) {
                z16 = false;
            } else {
                z16 = false;
            }
            androidx.compose.ui.e.Companion companion1112 = androidx.compose.ui.e.INSTANCE;
            x2.d0 d0VarI16 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
            iA = p008n1.h.a(mVarA2, 0);
            p008n1.i0 i0VarF16 = mVarA2.f();
            androidx.compose.ui.e eVarE16 = androidx.compose.ui.c.e(mVarA2, companion1112);
            z2.g.Companion companion1113 = z2.g.INSTANCE;
            boolean z11118 = z16;
            function0A = companion1113.a();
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
            z4.b(mVarA, d0VarI16, companion1113.e());
            z4.b(mVarA, i0VarF16, companion1113.g());
            function2B = companion1113.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE16, companion1113.f());
            androidx.compose.foundation.layout.w wVar16 = androidx.compose.foundation.layout.w.f3820a;
            if (wiVar.isVisible()) {
                mVarA2.s(-1891243071);
                if (z8) {
                    z17 = true;
                } else {
                    z17 = true;
                }
                Function2<? super p008n1.m, ? super Integer, Unit> function112 = function4;
                b2Var2 = b2Var;
                l(qVar, wiVar, function6, p0Var, z17, b2Var2, function112, mVarA2, (i8 & 14) | i15 | ((i8 >> 3) & 112) | ((i8 >> 6) & 896) | ((i8 << 15) & 3670016));
                mVarA2 = mVarA2;
                mVarA2.q();
            } else {
                b2Var2 = b2Var;
                mVarA2.s(-1890863476);
                mVarA2.q();
            }
            int i217 = ((i8 >> 18) & 14) | 384 | ((i8 >> 3) & 112) | ((i8 >> 12) & 7168) | (57344 & (i8 << 3)) | ((i8 >> 9) & 458752);
            wiVar2 = wiVar;
            boolean z11119 = z14;
            boolean z215 = z15;
            eVar3 = eVar4;
            o(z11119, wiVar2, b2Var2, z215, eVar3, function3, mVarA2, i217, 0);
            mVarA2.i();
            if ((i8 & 896) != 256) {
                z9 = false;
            }
            objN3 = mVarA2.N();
            if (z9) {
                objN3 = new Function1() { // from class: j1.j0
                    public final Object invoke(Object obj) {
                        return o0.j(wiVar2, (p008n1.w0) obj);
                    }
                };
                mVarA2.G(objN3);
            } else {
                objN3 = new Function1() { // from class: j1.j0
                    public final Object invoke(Object obj) {
                        return o0.j(wiVar2, (p008n1.w0) obj);
                    }
                };
                mVarA2.G(objN3);
            }
            p008n1.Function0.c(wiVar2, (Function1) objN3, mVarA2, (i8 >> 6) & 14);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
            z11 = z11119;
            z12 = z215;
            function5 = function6;
        } else {
            wiVar2 = wiVar;
            mVarA2.n();
            z11 = z6;
            eVar3 = eVar2;
            function5 = function1;
            z12 = z7;
        }
        p008n1.m mVar17 = mVarA2;
        z13 = z8;
        w3VarC = mVar17.C();
        if (w3VarC != null) {
            final wi wiVar18 = wiVar2;
            w3VarC.a(new Function2() { // from class: j1.k0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.k(qVar, function2, wiVar18, eVar3, function5, z13, z11, z12, function3, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p008n1.v0 j(wi wiVar, p008n1.w0 w0Var) {
        return new a(wiVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.window.q qVar, Function2 function2, wi wiVar, androidx.compose.ui.e eVar, Function0 function0, boolean z5, boolean z6, boolean z7, Function2 function3, int i6, int i7, p008n1.m mVar, int i8) {
        i(qVar, function2, wiVar, eVar, function0, z5, z6, z7, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void l(final androidx.compose.ui.window.q qVar, final wi wiVar, final Function0<Unit> function0, final kotlinx.coroutines.p0 p0Var, final boolean z5, final p008n1.b2<Boolean> b2Var, final Function2<? super p008n1.m, ? super Integer, Unit> function2, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-1413720282);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(qVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? mVarA.changed(wiVar) : mVarA.P(wiVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.P(p0Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.t(z5) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.changed(b2Var) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.P(function2) ? 1048576 : 524288;
        }
        if (mVarA.e((599187 & i7) != 599186, i7 & 1)) {
            if (p008n1.w.P()) {
                p008n1.w.Y(-1413720282, i7, -1, "androidx.compose.material3.internal.TooltipPopup (BasicTooltip.kt:169)");
            }
            String strA = q0.f16743a.a(mVarA, 6);
            boolean zP = ((i7 & 896) == 256) | ((i7 & 112) == 32 || ((i7 & 64) != 0 && mVarA.P(wiVar))) | mVarA.P(p0Var) | ((458752 & i7) == 131072);
            Object objN = mVarA.N();
            if (zP || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function0() { // from class: j1.l0
                    public final Object invoke() {
                        return o0.n(function0, wiVar, p0Var, b2Var);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.window.b.a(qVar, (Function0) objN, new androidx.compose.ui.window.r(z5, false, false, false, 14, (DefaultConstructorMarker) null), v1.v.e(-1287705660, true, new c(strA, function2), mVarA, 54), mVarA, (i7 & 14) | 3072, 0);
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j1.m0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.m(qVar, wiVar, function0, p0Var, z5, b2Var, function2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.window.q qVar, wi wiVar, Function0 function0, kotlinx.coroutines.p0 p0Var, boolean z5, p008n1.b2 b2Var, Function2 function2, int i6, p008n1.m mVar, int i7) {
        l(qVar, wiVar, function0, p0Var, z5, b2Var, function2, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(Function0 function0, wi wiVar, kotlinx.coroutines.p0 p0Var, p008n1.b2 b2Var) {
        if (function0 != null) {
            function0.invoke();
        } else if (wiVar.isVisible()) {
            kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new b(wiVar, null), 3, (Object) null);
            b2Var.setValue(Boolean.FALSE);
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
    private static final void o(final boolean z5, final wi wiVar, final p008n1.b2<Boolean> b2Var, final boolean z6, androidx.compose.ui.e eVar, final Function2<? super p008n1.m, ? super Integer, Unit> function2, p008n1.m mVar, final int i6, final int i7) {
        int i8;
        p008n1.b2<Boolean> b2Var2;
        boolean z7;
        int i9;
        androidx.compose.ui.e eVar2;
        int i10;
        int i11;
        int i12;
        boolean z8;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        Object objN;
        int iA;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        p008n1.m mVarA2 = mVar.A(1873232064);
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
            i8 |= (i6 & 64) == 0 ? mVarA2.changed(wiVar) : mVarA2.P(wiVar) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
            b2Var2 = b2Var;
        } else {
            b2Var2 = b2Var;
            if ((i6 & 384) == 0) {
                i8 |= mVarA2.changed(b2Var2) ? 256 : 128;
            }
        }
        if ((i7 & 8) == 0) {
            if ((i6 & 3072) == 0) {
                z7 = z6;
                i8 |= mVarA2.t(z7) ? 2048 : 1024;
            }
            i9 = i7 & 16;
            if (i9 != 0) {
                if ((i6 & 24576) == 0) {
                    eVar2 = eVar;
                    if (mVarA2.changed(eVar2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i8 |= i10;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA2.P(function2)) {
                        i11 = 131072;
                    } else {
                        i11 = 65536;
                    }
                    i8 |= i11;
                }
                i12 = i8;
                if ((74899 & i12) != 74898) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (mVarA2.e(z8, i12 & 1)) {
                    if (i9 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (p008n1.w.P()) {
                        p008n1.w.Y(1873232064, i12, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)");
                    }
                    objN = mVarA2.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                        mVarA2.G(objN);
                    }
                    kotlinx.coroutines.p0 p0Var = (kotlinx.coroutines.p0) objN;
                    androidx.compose.ui.e eVarU = u(q(t(eVar2, z5, wiVar), q0.f16743a.b(mVarA2, 6), z5, wiVar, p0Var), z5, wiVar, p0Var, z7, b2Var2);
                    x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                    iA = p008n1.h.a(mVarA2, 0);
                    p008n1.i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarU);
                    z2.g.Companion companion = z2.g.INSTANCE;
                    function0A = companion.a();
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
                    z4.b(mVarA, d0VarI, companion.e());
                    z4.b(mVarA, i0VarF, companion.g());
                    function2B = companion.b();
                    if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE, companion.f());
                    androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                    function2.invoke(mVarA2, Integer.valueOf((i12 >> 15) & 14));
                    mVarA2.i();
                    if (p008n1.w.P()) {
                        p008n1.w.X();
                    }
                } else {
                    mVarA2.n();
                }
                eVar3 = eVar2;
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: j1.n0
                        public final Object invoke(Object obj, Object obj2) {
                            return o0.p(z5, wiVar, b2Var, z6, eVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            eVar2 = eVar;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA2.P(function2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i8 |= i11;
            }
            i12 = i8;
            if ((74899 & i12) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (mVarA2.e(z8, i12 & 1)) {
                if (i9 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1873232064, i12, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)");
                }
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                    mVarA2.G(objN);
                }
                kotlinx.coroutines.p0 p0Var2 = (kotlinx.coroutines.p0) objN;
                androidx.compose.ui.e eVarU2 = u(q(t(eVar2, z5, wiVar), q0.f16743a.b(mVarA2, 6), z5, wiVar, p0Var2), z5, wiVar, p0Var2, z7, b2Var2);
                x2.d0 d0VarI2 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarU2);
                z2.g.Companion companion2 = z2.g.INSTANCE;
                function0A = companion2.a();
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
                z4.b(mVarA, d0VarI2, companion2.e());
                z4.b(mVarA, i0VarF2, companion2.g());
                function2B = companion2.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE2, companion2.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                function2.invoke(mVarA2, Integer.valueOf((i12 >> 15) & 14));
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA2.n();
            }
            eVar3 = eVar2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: j1.n0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.p(z5, wiVar, b2Var, z6, eVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z7 = z6;
        i9 = i7 & 16;
        if (i9 != 0) {
            if ((i6 & 24576) == 0) {
                eVar2 = eVar;
                if (mVarA2.changed(eVar2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i8 |= i10;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA2.P(function2)) {
                    i11 = 131072;
                } else {
                    i11 = 65536;
                }
                i8 |= i11;
            }
            i12 = i8;
            if ((74899 & i12) != 74898) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (mVarA2.e(z8, i12 & 1)) {
                if (i9 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (p008n1.w.P()) {
                    p008n1.w.Y(1873232064, i12, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)");
                }
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                    mVarA2.G(objN);
                }
                kotlinx.coroutines.p0 p0Var3 = (kotlinx.coroutines.p0) objN;
                androidx.compose.ui.e eVarU3 = u(q(t(eVar2, z5, wiVar), q0.f16743a.b(mVarA2, 6), z5, wiVar, p0Var3), z5, wiVar, p0Var3, z7, b2Var2);
                x2.d0 d0VarI3 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
                iA = p008n1.h.a(mVarA2, 0);
                p008n1.i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarU3);
                z2.g.Companion companion3 = z2.g.INSTANCE;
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
                z4.b(mVarA, d0VarI3, companion3.e());
                z4.b(mVarA, i0VarF3, companion3.g());
                function2B = companion3.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE3, companion3.f());
                androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
                function2.invoke(mVarA2, Integer.valueOf((i12 >> 15) & 14));
                mVarA2.i();
                if (p008n1.w.P()) {
                    p008n1.w.X();
                }
            } else {
                mVarA2.n();
            }
            eVar3 = eVar2;
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: j1.n0
                    public final Object invoke(Object obj, Object obj2) {
                        return o0.p(z5, wiVar, b2Var, z6, eVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        eVar2 = eVar;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA2.P(function2)) {
                i11 = 131072;
            } else {
                i11 = 65536;
            }
            i8 |= i11;
        }
        i12 = i8;
        if ((74899 & i12) != 74898) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (mVarA2.e(z8, i12 & 1)) {
            if (i9 != 0) {
                eVar2 = androidx.compose.ui.e.INSTANCE;
            }
            if (p008n1.w.P()) {
                p008n1.w.Y(1873232064, i12, -1, "androidx.compose.material3.internal.WrappedAnchor (BasicTooltip.kt:146)");
            }
            objN = mVarA2.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA2);
                mVarA2.G(objN);
            }
            kotlinx.coroutines.p0 p0Var4 = (kotlinx.coroutines.p0) objN;
            androidx.compose.ui.e eVarU4 = u(q(t(eVar2, z5, wiVar), q0.f16743a.b(mVarA2, 6), z5, wiVar, p0Var4), z5, wiVar, p0Var4, z7, b2Var2);
            x2.d0 d0VarI4 = androidx.compose.foundation.layout.q.i(b2.e.INSTANCE.o(), false);
            iA = p008n1.h.a(mVarA2, 0);
            p008n1.i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarU4);
            z2.g.Companion companion4 = z2.g.INSTANCE;
            function0A = companion4.a();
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
            z4.b(mVarA, d0VarI4, companion4.e());
            z4.b(mVarA, i0VarF4, companion4.g());
            function2B = companion4.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE4, companion4.f());
            androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVarA2, Integer.valueOf((i12 >> 15) & 14));
            mVarA2.i();
            if (p008n1.w.P()) {
                p008n1.w.X();
            }
        } else {
            mVarA2.n();
        }
        eVar3 = eVar2;
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j1.n0
                public final Object invoke(Object obj, Object obj2) {
                    return o0.p(z5, wiVar, b2Var, z6, eVar3, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(boolean z5, wi wiVar, p008n1.b2 b2Var, boolean z6, androidx.compose.ui.e eVar, Function2 function2, int i6, int i7, p008n1.m mVar, int i8) {
        o(z5, wiVar, b2Var, z6, eVar, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final androidx.compose.ui.e q(androidx.compose.ui.e eVar, final String str, boolean z5, final wi wiVar, final kotlinx.coroutines.p0 p0Var) {
        return z5 ? y0.e(eVar, new Function1() { // from class: j1.h0
            public final Object invoke(Object obj) {
                return o0.r(str, p0Var, wiVar, (p002g3.g0) obj);
            }
        }) : eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(String str, final kotlinx.coroutines.p0 p0Var, final wi wiVar, p002g3.g0 g0Var) {
        p002g3.d0.F(g0Var, str, new Function0() { // from class: j1.i0
            public final Object invoke() {
                return Boolean.valueOf(o0.s(p0Var, wiVar));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean s(kotlinx.coroutines.p0 p0Var, wi wiVar) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new d(wiVar, null), 3, (Object) null);
        return true;
    }

    private static final androidx.compose.ui.e t(androidx.compose.ui.e eVar, boolean z5, wi wiVar) {
        return z5 ? t2.t0.c(t2.t0.c(eVar, wiVar, new e(wiVar)), wiVar, new f(wiVar)) : eVar;
    }

    private static final androidx.compose.ui.e u(androidx.compose.ui.e eVar, boolean z5, final wi wiVar, final kotlinx.coroutines.p0 p0Var, boolean z6, p008n1.b2<Boolean> b2Var) {
        if (z5) {
            return androidx.compose.ui.input.key.a.b(androidx.compose.ui.focus.b.a(eVar, new Function1() { // from class: j1.g0
                public final Object invoke(Object obj) {
                    return o0.v(p0Var, wiVar, (g2.q) obj);
                }
            }), new h(wiVar, b2Var, z6));
        }
        b2Var.setValue(Boolean.FALSE);
        return eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(kotlinx.coroutines.p0 p0Var, wi wiVar, g2.q qVar) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (kotlinx.coroutines.r0) null, new g(qVar, wiVar, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    private static final v4<Boolean> w(p008n1.m mVar, int i6) {
        if (p008n1.w.P()) {
            p008n1.w.Y(1960751094, i6, -1, "androidx.compose.material3.internal.rememberTouchExplorationOrSwitchAccessServiceState (BasicTooltip.kt:456)");
        }
        v4<Boolean> v4VarN = j1.h.n(true, true, false, mVar, 438, 0);
        if (p008n1.w.P()) {
            p008n1.w.X();
        }
        return v4VarN;
    }
}
