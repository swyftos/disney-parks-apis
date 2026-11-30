package com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c1.e0;
import c1.g0;
import c1.j0;
import c1.oa;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import j3.g3;
import j3.o0;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.m;
import n1.w;
import n1.w3;
import n3.a0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import u3.q;
import u3.s;
import u3.u;
import v1.v;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/e;", "modifier", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "text", "Lkotlin/Function0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "onReset", "ResetFilterButton", "(Landroidx/compose/ui/e;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;II)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nResetFiltersButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResetFiltersButton.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/ResetFiltersButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,42:1\n1282#2,6:43\n1282#2,6:52\n113#3:49\n113#3:50\n113#3:51\n113#3:58\n113#3:59\n*S KotlinDebug\n*F\n+ 1 ResetFiltersButton.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/filters/components/ResetFiltersButtonKt\n*L\n25#1:43,6\n30#1:52,6\n28#1:49\n29#1:50\n33#1:51\n36#1:58\n37#1:59\n*E\n"})
public final class ResetFiltersButtonKt {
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
    public static final void ResetFilterButton(@Nullable androidx.compose.ui.e eVar, @NotNull final String str, @Nullable Function0<Unit> function0, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        Function0<Unit> function1;
        boolean z;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function2;
        w3 w3VarC;
        boolean z2;
        Object objN;
        Object objN2;
        Intrinsics.checkNotNullParameter(str, "text");
        m mVarA = mVar.A(-6546837);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.changed(str) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= mVarA.P(function1) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i5 != 0) {
                    objN2 = mVarA.N();
                    if (objN2 == m.a.a()) {
                        objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.g
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function2 = (Function0) objN2;
                } else {
                    function2 = function1;
                }
                if (w.P()) {
                    w.Y(-6546837, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ResetFilterButton (ResetFiltersButton.kt:25)");
                }
                float f = 0;
                float f2 = 1;
                androidx.compose.ui.e eVarA = i3.a(p2.n(eVar3, x3.h.h(f)), x3.h.h(f2), x3.h.h(f2));
                s2 s2VarE = p2.e(x3.h.h(f));
                z2 = (i3 & 896) == 256;
                objN = mVarA.N();
                if (z2 || objN == m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.h
                        public final Object invoke() {
                            return ResetFiltersButtonKt.ResetFilterButton$lambda$1$0(function2);
                        }
                    };
                    mVarA.G(objN);
                }
                j0.h((Function0) objN, eVarA, false, (f0.m) null, (g0) null, (x1) null, (t) null, (e0) null, s2VarE, v.e(252650600, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.i
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return ResetFiltersButtonKt.ResetFilterButton$lambda$2(str, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, 905969664, 252);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                eVar3 = eVar2;
                function2 = function1;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.j
                    public final Object invoke(Object obj, Object obj2) {
                        return ResetFiltersButtonKt.ResetFilterButton$lambda$3(eVar3, str, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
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
        if (mVarA.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar3 = androidx.compose.ui.e.a;
            } else {
                eVar3 = eVar2;
            }
            if (i5 != 0) {
                objN2 = mVarA.N();
                if (objN2 == m.a.a()) {
                    objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.g
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN2);
                }
                function2 = (Function0) objN2;
            } else {
                function2 = function1;
            }
            if (w.P()) {
                w.Y(-6546837, i3, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ResetFilterButton (ResetFiltersButton.kt:25)");
            }
            float f3 = 0;
            float f4 = 1;
            androidx.compose.ui.e eVarA2 = i3.a(p2.n(eVar3, x3.h.h(f3)), x3.h.h(f4), x3.h.h(f4));
            s2 s2VarE2 = p2.e(x3.h.h(f3));
            if ((i3 & 896) == 256) {
            }
            objN = mVarA.N();
            if (z2) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.h
                    public final Object invoke() {
                        return ResetFiltersButtonKt.ResetFilterButton$lambda$1$0(function2);
                    }
                };
                mVarA.G(objN);
            } else {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.h
                    public final Object invoke() {
                        return ResetFiltersButtonKt.ResetFilterButton$lambda$1$0(function2);
                    }
                };
                mVarA.G(objN);
            }
            j0.h((Function0) objN, eVarA2, false, (f0.m) null, (g0) null, (x1) null, (t) null, (e0) null, s2VarE2, v.e(252650600, true, new Function3() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.i
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ResetFiltersButtonKt.ResetFilterButton$lambda$2(str, (f3) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, 905969664, 252);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            eVar3 = eVar2;
            function2 = function1;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.j
                public final Object invoke(Object obj, Object obj2) {
                    return ResetFiltersButtonKt.ResetFilterButton$lambda$3(eVar3, str, function2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResetFilterButton$lambda$1$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResetFilterButton$lambda$2(String str, f3 f3Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$TextButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(252650600, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.filters.components.ResetFilterButton.<anonymous> (ResetFiltersButton.kt:34)");
            }
            float f = 1;
            oa.m(new j3.e(str, (List) null, 2, (DefaultConstructorMarker) null), i3.a(p2.n(androidx.compose.ui.e.a, x3.h.h(0)), x3.h.h(f), x3.h.h(f)), 0L, 0L, (z) null, (n3.e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, g3.c(xp.b.k(), 0L, x3.w.i(14), (n3.e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u) null, 16777213, (Object) null), mVar, 0, 0, 131068);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ResetFilterButton$lambda$3(androidx.compose.ui.e eVar, String str, Function0 function0, int i, int i2, m mVar, int i3) {
        ResetFilterButton(eVar, str, function0, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
