package com.disney.wdpro.eservices_ui.olci.ui.components;

import com.disney.wdpro.eservices_ui.commons.R;
import com.disney.wdpro.eservices_ui.key.ui.fragments.ResortKeyFragment;
import com.disney.wdpro.eservices_ui.olci.ui.theme.ThemeKt;
import com.disney.wdpro.eservices_ui.olci.ui.theme.TypeKt;
import i1.cj;
import i1.gf;
import i1.jg;
import i1.yi;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u000f\u0010\b\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"", "title", "Lkotlin/Function0;", "", "onClick", "CheckInTopBar", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ln1/m;I)V", "CheckInDetailTopBar", "CheckInTopBarPreview", "(Ln1/m;I)V", "CheckInFlowTopBarPreview", "resort-olci_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInTopBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInTopBar.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInTopBarKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,135:1\n87#2:136\n83#2,10:137\n94#2:179\n87#2:180\n83#2,10:181\n94#2:223\n80#3,6:147\n87#3,3:162\n90#3,2:171\n94#3:178\n80#3,6:191\n87#3,3:206\n90#3,2:215\n94#3:222\n391#4,9:153\n400#4:173\n401#4,2:176\n391#4,9:197\n400#4:217\n401#4,2:220\n4360#5,6:165\n4360#5,6:209\n113#6:174\n113#6:175\n113#6:218\n113#6:219\n*S KotlinDebug\n*F\n+ 1 CheckInTopBar.kt\ncom/disney/wdpro/eservices_ui/olci/ui/components/CheckInTopBarKt\n*L\n38#1:136\n38#1:137,10\n38#1:179\n75#1:180\n75#1:181,10\n75#1:223\n38#1:147,6\n38#1:162,3\n38#1:171,2\n38#1:178\n75#1:191,6\n75#1:206,3\n75#1:215,2\n75#1:222\n38#1:153,9\n38#1:173\n38#1:176,2\n75#1:197,9\n75#1:217\n75#1:220,2\n38#1:165,6\n75#1:209,6\n58#1:174\n62#1:175\n95#1:218\n97#1:219\n*E\n"})
public final class CheckInTopBarKt {
    public static final void CheckInDetailTopBar(@NotNull final String str, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(1521815696);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1521815696, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInDetailTopBar (CheckInTopBar.kt:72)");
            }
            gf.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(1006298133, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.d5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInDetailTopBar$lambda$0(str, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 12582912, 127);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.e5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInDetailTopBar$lambda$1(str, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInDetailTopBar$lambda$0(final String str, final Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1006298133, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInDetailTopBar.<anonymous> (CheckInTopBar.kt:74)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            i1.a0.l(v1.v.e(802768048, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.b5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInDetailTopBar$lambda$0$0$0(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), (androidx.compose.ui.e) null, v1.v.e(-870821838, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.c5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInDetailTopBar$lambda$0$0$1(function0, str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), (Function3) null, ResortKeyFragment.ALPHA_INVISIBLE, androidx.compose.foundation.layout.x3.d(x3.h.h(0), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), (yi) null, (cj) null, mVar, 390, 218);
            i1.f6.c((androidx.compose.ui.e) null, x3.h.h(1), e3.a.a(R.color.vista_info_surface, mVar, 0), mVar, 48, 1);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInDetailTopBar$lambda$0$0$0(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(802768048, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInDetailTopBar.<anonymous>.<anonymous>.<anonymous> (CheckInTopBar.kt:77)");
            }
            jg.j(str, androidx.compose.foundation.layout.i3.E(androidx.compose.ui.e.a, b2.e.a.g(), false, 2, (Object) null), e3.a.a(R.color.vista_on_surface, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().q(), mVar, 48, 0, 131064);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInDetailTopBar$lambda$0$0$1(Function0 function0, final String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-870821838, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInDetailTopBar.<anonymous>.<anonymous>.<anonymous> (CheckInTopBar.kt:86)");
            }
            i1.l7.c(function0, (androidx.compose.ui.e) null, false, (i1.h7) null, (f0.m) null, (androidx.compose.ui.graphics.x1) null, v1.v.e(-221123248, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.z4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInDetailTopBar$lambda$0$0$1$0(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 1572864, 62);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInDetailTopBar$lambda$0$0$1$0(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-221123248, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInDetailTopBar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInTopBar.kt:87)");
            }
            i1.p7.e(e3.i.b(m2.d.k, com.disney.wdpro.eservices_ui.olci.R.drawable.icon_back, mVar, 6), str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_primary, mVar, 0), mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInDetailTopBar$lambda$1(String str, Function0 function0, int i, n1.m mVar, int i2) {
        CheckInDetailTopBar(str, function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CheckInFlowTopBarPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-187160604);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-187160604, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInFlowTopBarPreview (CheckInTopBar.kt:120)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInTopBarKt.INSTANCE.getLambda$1588949997$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.a5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInFlowTopBarPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInFlowTopBarPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInFlowTopBarPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CheckInTopBar(@NotNull final String str, @NotNull final Function0<Unit> function0, @Nullable n1.m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(function0, "onClick");
        n1.m mVarA = mVar.A(1061613281);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.P(function0) ? 32 : 16;
        }
        if (mVarA.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1061613281, i2, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBar (CheckInTopBar.kt:35)");
            }
            gf.c((androidx.compose.ui.e) null, (androidx.compose.ui.graphics.x1) null, 0L, 0L, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, (androidx.compose.foundation.t) null, v1.v.e(809437734, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.w4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInTopBar$lambda$0(str, function0, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA, 54), mVarA, 12582912, 127);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.x4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInTopBar$lambda$1(str, function0, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTopBar$lambda$0(final String str, final Function0 function0, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(809437734, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBar.<anonymous> (CheckInTopBar.kt:37)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            n1.i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = n1.z4.a(mVar);
            n1.z4.b(mVarA, d0VarA, aVar2.e());
            n1.z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            n1.z4.b(mVarA, eVarE, aVar2.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            i1.a0.l(v1.v.e(2931457, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.v4
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInTopBar$lambda$0$0$0(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), (androidx.compose.ui.e) null, (Function2) null, v1.v.e(1175837228, true, new Function3() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.y4
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CheckInTopBarKt.CheckInTopBar$lambda$0$0$1(function0, str, (androidx.compose.foundation.layout.f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), ResortKeyFragment.ALPHA_INVISIBLE, androidx.compose.foundation.layout.x3.d(x3.h.h(0), ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, ResortKeyFragment.ALPHA_INVISIBLE, 14, (Object) null), (yi) null, (cj) null, mVar, 3078, 214);
            i1.f6.c((androidx.compose.ui.e) null, x3.h.h(1), e3.a.a(R.color.vista_info_surface, mVar, 0), mVar, 48, 1);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTopBar$lambda$0$0$0(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2931457, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBar.<anonymous>.<anonymous>.<anonymous> (CheckInTopBar.kt:40)");
            }
            jg.j(str, androidx.compose.foundation.layout.i3.E(androidx.compose.ui.e.a, b2.e.a.g(), false, 2, (Object) null), e3.a.a(R.color.vista_on_surface, mVar, 0), (p0.i3) null, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, TypeKt.getVistaTypography().q(), mVar, 48, 0, 131064);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTopBar$lambda$0$0$1(Function0 function0, final String str, androidx.compose.foundation.layout.f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$CenterAlignedTopAppBar");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1175837228, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBar.<anonymous>.<anonymous>.<anonymous> (CheckInTopBar.kt:49)");
            }
            i1.l7.c(function0, (androidx.compose.ui.e) null, false, (i1.h7) null, (f0.m) null, (androidx.compose.ui.graphics.x1) null, v1.v.e(-1071071154, true, new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.g5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInTopBar$lambda$0$0$1$0(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), mVar, 1572864, 62);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTopBar$lambda$0$0$1$0(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1071071154, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CheckInTopBar.kt:50)");
            }
            i1.p7.e(e3.i.b(m2.d.k, com.disney.wdpro.eservices_ui.olci.R.drawable.icon_close, mVar, 6), str, (androidx.compose.ui.e) null, e3.a.a(R.color.vista_primary, mVar, 0), mVar, 0, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTopBar$lambda$1(String str, Function0 function0, int i, n1.m mVar, int i2) {
        CheckInTopBar(str, function0, mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void CheckInTopBarPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(164087446);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(164087446, i, -1, "com.disney.wdpro.eservices_ui.olci.ui.components.CheckInTopBarPreview (CheckInTopBar.kt:103)");
            }
            ThemeKt.VistaTheme(ComposableSingletons$CheckInTopBarKt.INSTANCE.getLambda$842432287$resort_olci_release(), mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        n1.w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.eservices_ui.olci.ui.components.f5
                public final Object invoke(Object obj, Object obj2) {
                    return CheckInTopBarKt.CheckInTopBarPreview$lambda$0(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CheckInTopBarPreview$lambda$0(int i, n1.m mVar, int i2) {
        CheckInTopBarPreview(mVar, n1.b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
