package f00;

import android.content.Context;
import android.content.res.Configuration;
import android.util.DisplayMetrics;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b1.y5;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q0;
import k1.q3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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
import kotlin.text.StringsKt;
import kotlinx.coroutines.p0;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ac\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u000226\u0010\r\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00040\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lf00/k;", "pickupUiState", "Lkotlin/Function1;", "", "", "onQrSlotSizePx", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "screenWidthDp", "", "milPerPoint", "onScreenMetrics", "d", "(Lf00/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "", "text", "f", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/ui/graphics/i0;", "InstructionTextColor", "J", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFoodPodOrderDetailInlineQrCompose.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FoodPodOrderDetailInlineQrCompose.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/FoodPodOrderDetailInlineQrComposeKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,79:1\n75#2:80\n75#2:81\n123#3:82\n113#3:89\n113#3:131\n113#3:132\n1282#4,6:83\n87#5:90\n84#5,9:91\n94#5:130\n80#6,6:100\n87#6,3:115\n90#6,2:124\n94#6:129\n391#7,9:106\n400#7,3:126\n4360#8,6:118\n*S KotlinDebug\n*F\n+ 1 FoodPodOrderDetailInlineQrCompose.kt\ncom/disney/wdpro/opp/dine/mvvm/wasabi/presentation/FoodPodOrderDetailInlineQrComposeKt\n*L\n33#1:80\n34#1:81\n36#1:82\n48#1:89\n75#1:131\n76#1:132\n38#1:83,6\n45#1:90\n45#1:91,9\n45#1:130\n45#1:100,6\n45#1:115,3\n45#1:124,2\n45#1:129\n45#1:106,9\n45#1:126,3\n45#1:118,6\n*E\n"})
public final class g {
    private static final long InstructionTextColor = i0.p(i0.b.j(), 0.8f, 0.0f, 0.0f, 0.0f, 14, (Object) null);

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.FoodPodOrderDetailInlineQrComposeKt$FoodPodOrderDetailInlineQrPanel$1$1", f = "FoodPodOrderDetailInlineQrCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ DisplayMetrics $displayMetrics;
        final /* synthetic */ Function2<Float, Double, Unit> $onScreenMetrics;
        final /* synthetic */ float $screenWidthDp;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Float, ? super Double, Unit> function2, float f, DisplayMetrics displayMetrics, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$onScreenMetrics = function2;
            this.$screenWidthDp = f;
            this.$displayMetrics = displayMetrics;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$onScreenMetrics, this.$screenWidthDp, this.$displayMetrics, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Function2<Float, Double, Unit> function2 = this.$onScreenMetrics;
            Float fBoxFloat = Boxing.boxFloat(this.$screenWidthDp);
            e00.a aVar = e00.a.INSTANCE;
            DisplayMetrics displayMetrics = this.$displayMetrics;
            Intrinsics.checkNotNull(displayMetrics);
            function2.invoke(fBoxFloat, Boxing.boxDouble(aVar.a(displayMetrics)));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void d(VendedOrderDetailsUiState vendedOrderDetailsUiState, Function1<? super Integer, Unit> function1, final Function2<? super Float, ? super Double, Unit> function2, Composer composer, final int i) {
        int i2;
        final VendedOrderDetailsUiState vendedOrderDetailsUiState2;
        final Function1<? super Integer, Unit> function3;
        Intrinsics.checkNotNullParameter(vendedOrderDetailsUiState, "pickupUiState");
        Intrinsics.checkNotNullParameter(function1, "onQrSlotSizePx");
        Intrinsics.checkNotNullParameter(function2, "onScreenMetrics");
        Composer composerD = composer.D(1134292427);
        if ((i & 6) == 0) {
            i2 = (composerD.R(vendedOrderDetailsUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.R(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function2) ? 256 : 128;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1134292427, i2, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.FoodPodOrderDetailInlineQrPanel (FoodPodOrderDetailInlineQrCompose.kt:31)");
            }
            Configuration configuration = (Configuration) composerD.p(AndroidCompositionLocals_androidKt.f());
            DisplayMetrics displayMetrics = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources().getDisplayMetrics();
            float f = configuration.screenWidthDp;
            float fH = u3.h.h(((float) vendedOrderDetailsUiState.getBarcodeWidthRatio()) * f);
            Float fValueOf = Float.valueOf(f);
            boolean zX = ((i2 & 896) == 256) | composerD.x(f) | composerD.R(displayMetrics);
            Object objO = composerD.O();
            if (zX || objO == Composer.a.a()) {
                objO = new a(function2, f, displayMetrics, null);
                composerD.I(objO);
            }
            q0.g(fValueOf, (Function2) objO, composerD, 0);
            float f2 = 24;
            Modifier modifierO = o2.o(g3.h(Modifier.a, 0.0f, 1, (Object) null), u3.h.h(f2), u3.h.h(f2));
            d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.g(), composerD, 48);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierO);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f0 f0Var = f0.a;
            f(vendedOrderDetailsUiState.getInstruction(), composerD, 0);
            vendedOrderDetailsUiState2 = vendedOrderDetailsUiState;
            function3 = function1;
            a0.f(vendedOrderDetailsUiState2, fH, function3, null, composerD, (i2 & 14) | ((i2 << 3) & 896), 8);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            vendedOrderDetailsUiState2 = vendedOrderDetailsUiState;
            function3 = function1;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: f00.d
                public final Object invoke(Object obj, Object obj2) {
                    return g.e(vendedOrderDetailsUiState2, function3, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(VendedOrderDetailsUiState vendedOrderDetailsUiState, Function1 function1, Function2 function2, int i, Composer composer, int i2) {
        d(vendedOrderDetailsUiState, function1, function2, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void f(String str, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final String str2 = str;
        Composer composerD = composer.D(1817785588);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(str2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1817785588, i2, -1, "com.disney.wdpro.opp.dine.mvvm.wasabi.presentation.FoodPodQrInstruction (FoodPodOrderDetailInlineQrCompose.kt:61)");
            }
            if (StringsKt.isBlank(str2)) {
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                d3 d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: f00.e
                        public final Object invoke(Object obj, Object obj2) {
                            return g.g(str2, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            composer2 = composerD;
            str2 = str;
            y5.l(str2, o2.r(g3.y(Modifier.a, 0.0f, u3.h.h(319), 1, (Object) null), 0.0f, 0.0f, 0.0f, u3.h.h(30), 7, (Object) null), InstructionTextColor, u3.w.f(16), (k3.y) null, (k3.d0) null, cv.c.e(), u3.w.d(0.25d), (r3.k) null, r3.j.h(r3.j.b.a()), u3.w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composer2, (i2 & 14) | 12586416, 6, 129328);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF2 = composer2.F();
        if (d3VarF2 != null) {
            d3VarF2.a(new Function2() { // from class: f00.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.h(str2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(String str, int i, Composer composer, int i2) {
        f(str, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, int i, Composer composer, int i2) {
        f(str, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
