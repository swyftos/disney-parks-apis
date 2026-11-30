package ez;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.t;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import b1.b0;
import b1.w;
import b1.y;
import b1.y5;
import g3.i0;
import g3.z2;
import java.util.List;
import java.util.Map;
import k1.d3;
import k1.k2;
import k3.d0;
import k3.z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.q;
import r3.s;
import r3.u;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "text", "Lkotlin/Function0;", "", "onReset", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResetFiltersButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResetFiltersButton.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/ResetFiltersButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,42:1\n1282#2,6:43\n1282#2,6:52\n113#3:49\n113#3:50\n113#3:51\n113#3:58\n113#3:59\n*S KotlinDebug\n*F\n+ 1 ResetFiltersButton.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/ResetFiltersButtonKt\n*L\n25#1:43,6\n30#1:52,6\n28#1:49\n29#1:50\n33#1:51\n36#1:58\n37#1:59\n*E\n"})
public final class m {
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:37:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x008e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:56:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:63:0x0107  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    public static final void e(Modifier modifier, final String str, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function0<Unit> function1;
        boolean z;
        final Modifier modifier3;
        final Function0<Unit> function2;
        d3 d3VarF;
        boolean z2;
        Object objO;
        Object objO2;
        Intrinsics.checkNotNullParameter(str, "text");
        Composer composerD = composer.D(-6546837);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerD.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(str) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= composerD.R(function1) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i5 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: ez.i
                            public final Object invoke() {
                                return m.f();
                            }
                        };
                        composerD.I(objO2);
                    }
                    function2 = (Function0) objO2;
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-6546837, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ResetFilterButton (ResetFiltersButton.kt:25)");
                }
                float f = 0;
                float f2 = 1;
                Modifier modifierA = g3.a(o2.n(modifier3, u3.h.h(f)), u3.h.h(f2), u3.h.h(f2));
                r2 r2VarE = o2.e(u3.h.h(f));
                z2 = (i3 & 896) == 256;
                objO = composerD.O();
                if (z2 || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: ez.j
                        public final Object invoke() {
                            return m.g(function2);
                        }
                    };
                    composerD.I(objO);
                }
                b0.h((Function0) objO, modifierA, false, (e0.m) null, (y) null, (x1) null, (t) null, (w) null, r2VarE, v.e(252650600, true, new Function3() { // from class: ez.k
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m.h(str, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 905969664, 252);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
                function2 = function1;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: ez.l
                    public final Object invoke(Object obj, Object obj2) {
                        return m.i(modifier3, str, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i5 != 0) {
                objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: ez.i
                        public final Object invoke() {
                            return m.f();
                        }
                    };
                    composerD.I(objO2);
                }
                function2 = (Function0) objO2;
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-6546837, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ResetFilterButton (ResetFiltersButton.kt:25)");
            }
            float f3 = 0;
            float f4 = 1;
            Modifier modifierA2 = g3.a(o2.n(modifier3, u3.h.h(f3)), u3.h.h(f4), u3.h.h(f4));
            r2 r2VarE2 = o2.e(u3.h.h(f3));
            if ((i3 & 896) == 256) {
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function0() { // from class: ez.j
                    public final Object invoke() {
                        return m.g(function2);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function0() { // from class: ez.j
                    public final Object invoke() {
                        return m.g(function2);
                    }
                };
                composerD.I(objO);
            }
            b0.h((Function0) objO, modifierA2, false, (e0.m) null, (y) null, (x1) null, (t) null, (w) null, r2VarE2, v.e(252650600, true, new Function3() { // from class: ez.k
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m.h(str, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 905969664, 252);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
            function2 = function1;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: ez.l
                public final Object invoke(Object obj, Object obj2) {
                    return m.i(modifier3, str, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f() {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(String str, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$TextButton");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(252650600, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ResetFilterButton.<anonymous> (ResetFiltersButton.kt:34)");
            }
            float f = 1;
            y5.m(new g3.e(str, (List) null, 2, (DefaultConstructorMarker) null), g3.a(o2.n(Modifier.a, u3.h.h(0)), u3.h.h(f), u3.h.h(f)), 0L, 0L, (k3.y) null, (d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, z2.c(cv.b.d(), 0L, u3.w.f(14), (d0) null, (k3.y) null, (z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (s) null, (i0) null, (r3.h) null, 0, 0, (u) null, 16777213, (Object) null), composer, 0, 0, 131068);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Modifier modifier, String str, Function0 function0, int i, int i2, Composer composer, int i3) {
        e(modifier, str, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
