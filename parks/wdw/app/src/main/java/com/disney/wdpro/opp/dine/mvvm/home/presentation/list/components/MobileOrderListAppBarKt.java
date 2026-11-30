package com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "MobileOrderListAppBar", "(Lcom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarModel;Ln1/m;I)V", "PreviewMobileOrderListAppBar", "(Ln1/m;I)V", "PreviewMobileOrderListAppBarWithoutRightIcon", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderListAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderListAppBar.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,138:1\n1282#2,6:139\n1282#2,6:224\n1282#2,6:230\n1282#2,6:269\n1282#2,6:275\n1282#2,6:281\n1282#2,6:299\n1282#2,6:305\n1282#2,6:311\n1282#2,6:317\n1282#2,6:323\n113#3:145\n113#3:146\n113#3:147\n113#3:185\n113#3:186\n70#4:148\n67#4,9:149\n77#4:298\n80#5,6:158\n87#5,3:173\n90#5,2:182\n80#5,6:197\n87#5,3:212\n90#5,2:221\n80#5,6:242\n87#5,3:257\n90#5,2:266\n94#5:289\n94#5:293\n94#5:297\n391#6,9:164\n400#6:184\n391#6,9:203\n400#6:223\n391#6,9:248\n400#6:268\n401#6,2:287\n401#6,2:291\n401#6,2:295\n4360#7,6:176\n4360#7,6:215\n4360#7,6:260\n99#8:187\n96#8,9:188\n106#8:294\n87#9,6:236\n94#9:290\n*S KotlinDebug\n*F\n+ 1 MobileOrderListAppBar.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarKt\n*L\n52#1:139,6\n71#1:224,6\n78#1:230,6\n89#1:269,6\n98#1:275,6\n97#1:281,6\n108#1:299,6\n120#1:305,6\n121#1:311,6\n133#1:317,6\n134#1:323,6\n57#1:145\n58#1:146\n59#1:147\n64#1:185\n66#1:186\n54#1:148\n54#1:149,9\n54#1:298\n54#1:158,6\n54#1:173,3\n54#1:182,2\n61#1:197,6\n61#1:212,3\n61#1:221,2\n80#1:242,6\n80#1:257,3\n80#1:266,2\n80#1:289\n61#1:293\n54#1:297\n54#1:164,9\n54#1:184\n61#1:203,9\n61#1:223\n80#1:248,9\n80#1:268\n80#1:287,2\n61#1:291,2\n54#1:295,2\n54#1:176,6\n61#1:215,6\n80#1:260,6\n61#1:187\n61#1:188,9\n61#1:294\n80#1:236,6\n80#1:290\n*E\n"})
public final class MobileOrderListAppBarKt {
    public static final void MobileOrderListAppBar(@NotNull final MobileOrderListAppBarModel mobileOrderListAppBarModel, @Nullable n1.m mVar, final int i) {
        int i2;
        Continuation continuation;
        Intrinsics.checkNotNullParameter(mobileOrderListAppBarModel, "model");
        n1.m mVarA = mVar.A(493075538);
        if ((i & 6) == 0) {
            i2 = i | (mVarA.changed(mobileOrderListAppBarModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(493075538, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBar (MobileOrderListAppBar.kt:50)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new androidx.compose.ui.focus.k();
                mVarA.G(objN);
            }
            androidx.compose.ui.focus.k kVar = (androidx.compose.ui.focus.k) objN;
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            float f = 52;
            androidx.compose.ui.e eVarR = p2.r(i3.i(f2.m.b(i3.h(aVar2, 0.0f, 1, (Object) null), x3.h.h(1), (x1) null, false, 0L, 0L, 30, (Object) null), x3.h.h(f)), 0.0f, 0.0f, 0.0f, x3.h.h(2), 7, (Object) null);
            b2.e.a aVar3 = b2.e.a;
            x2.d0 d0VarI = androidx.compose.foundation.layout.q.i(aVar3.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarR);
            z2.g.a aVar4 = z2.g.k0;
            Function0 function0A = aVar4.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar4.e());
            z4.b(mVarA2, i0VarF, aVar4.g());
            Function2 function2B = aVar4.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar4.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            float f2 = 16;
            androidx.compose.ui.e eVarR2 = p2.r(androidx.compose.foundation.h.d(i3.i(i3.h(aVar2, 0.0f, 1, (Object) null), x3.h.h(f)), androidx.compose.ui.graphics.i0.b.k(), (x1) null, 2, (Object) null), x3.h.h(f2), 0.0f, x3.h.h(f2), 0.0f, 10, (Object) null);
            b2.e.c cVarI = aVar3.i();
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            x2.d0 d0VarB = c3.b(jVar.j(), cVarI, mVarA, 48);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarR2);
            Function0 function0A2 = aVar4.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            n1.m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar4.e());
            z4.b(mVarA3, i0VarF2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar4.f());
            g3 g3Var = g3.a;
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.c0
                    public final Object invoke(Object obj) {
                        return MobileOrderListAppBarKt.MobileOrderListAppBar$lambda$1$0$0$0(mobileOrderListAppBarModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarB = androidx.compose.foundation.q0.b(androidx.compose.ui.focus.l.a(g3.u.c(aVar2, (Function1) objN2), kVar), false, (f0.m) null, 3, (Object) null);
            int navigationIcon = mobileOrderListAppBarModel.getNavigationIcon();
            if (navigationIcon < 0 || navigationIcon > 65535) {
                throw new IllegalArgumentException("Invalid Char code: " + navigationIcon);
            }
            j3.e eVar = new j3.e(String.valueOf((char) navigationIcon), (List) null, 2, (DefaultConstructorMarker) null);
            j3.g3 g3VarC = j3.g3.c(nq.b.a(), androidx.compose.ui.graphics.i0.q(nq.a.d(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), x3.w.i(17), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null);
            boolean z2 = i3 == 4;
            Object objN3 = mVarA.N();
            if (z2 || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.d0
                    public final Object invoke(Object obj) {
                        return MobileOrderListAppBarKt.MobileOrderListAppBar$lambda$1$0$1$0(mobileOrderListAppBarModel, ((Integer) obj).intValue());
                    }
                };
                mVarA.G(objN3);
            }
            boolean z3 = true;
            p0.r0.d(eVar, eVarB, g3VarC, false, 0, 0, (Function1) null, (Function1) objN3, mVarA, 0, 120);
            androidx.compose.ui.e eVarD = f3.d(g3Var, aVar2, 1.0f, false, 2, (Object) null);
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(jVar.e(), aVar3.g(), mVarA, 54);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarD);
            Function0 function0A3 = aVar4.a();
            if (mVarA.B() == null) {
                n1.h.d();
            }
            mVarA.k();
            if (mVarA.z()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            n1.m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarA, aVar4.e());
            z4.b(mVarA4, i0VarF3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar4.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            String title = mobileOrderListAppBarModel.getTitle();
            n3.m mVarC = nq.c.c();
            long jI = x3.w.i(20);
            boolean z4 = i3 == 4;
            Object objN4 = mVarA.N();
            if (z4 || objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.e0
                    public final Object invoke(Object obj) {
                        return MobileOrderListAppBarKt.MobileOrderListAppBar$lambda$1$0$2$0$0(mobileOrderListAppBarModel, (g3.g0) obj);
                    }
                };
                mVarA.G(objN4);
            }
            oa.l(title, g3.u.c(aVar2, (Function1) objN4), 0L, jI, (n3.z) null, (n3.e0) null, mVarC, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA, 3072, 0, 130996);
            mVarA = mVarA;
            String subtitle = mobileOrderListAppBarModel.getSubtitle();
            if (subtitle == null) {
                mVarA.s(-931839257);
                mVarA.q();
                continuation = null;
            } else {
                mVarA.s(-931839256);
                continuation = null;
                j3.e eVar2 = new j3.e(subtitle, (List) null, 2, (DefaultConstructorMarker) null);
                j3.g3 g3VarK = nq.b.k();
                boolean z5 = i3 == 4;
                Object objN5 = mVarA.N();
                if (z5 || objN5 == aVar.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.f0
                        public final Object invoke(Object obj) {
                            return MobileOrderListAppBarKt.MobileOrderListAppBar$lambda$1$0$2$1$0$0(mobileOrderListAppBarModel, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN5);
                }
                androidx.compose.ui.e eVarC = g3.u.c(aVar2, (Function1) objN5);
                if (i3 != 4) {
                    z3 = false;
                }
                Object objN6 = mVarA.N();
                if (z3 || objN6 == aVar.a()) {
                    objN6 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.v
                        public final Object invoke(Object obj) {
                            return MobileOrderListAppBarKt.MobileOrderListAppBar$lambda$1$0$2$1$1$0(mobileOrderListAppBarModel, ((Integer) obj).intValue());
                        }
                    };
                    mVarA.G(objN6);
                }
                p0.r0.d(eVar2, eVarC, g3VarK, false, 0, 0, (Function1) null, (Function1) objN6, mVarA, 0, 120);
                Unit unit = Unit.INSTANCE;
                mVarA.q();
            }
            mVarA.i();
            mobileOrderListAppBarModel.getRightIcon().invoke(mVarA, 0);
            mVarA.i();
            mVarA.i();
            Unit unit2 = Unit.INSTANCE;
            Object objN7 = mVarA.N();
            if (objN7 == aVar.a()) {
                objN7 = new MobileOrderListAppBarKt$MobileOrderListAppBar$2$1(kVar, continuation);
                mVarA.G(objN7);
            }
            n1.z0.g(unit2, (Function2) objN7, mVarA, 6);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.w
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderListAppBarKt.MobileOrderListAppBar$lambda$3(mobileOrderListAppBarModel, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListAppBar$lambda$1$0$0$0(MobileOrderListAppBarModel mobileOrderListAppBarModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, mobileOrderListAppBarModel.getNavigationIconContentDescription());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListAppBar$lambda$1$0$1$0(MobileOrderListAppBarModel mobileOrderListAppBarModel, int i) {
        mobileOrderListAppBarModel.getOnNavigationIconClicked().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListAppBar$lambda$1$0$2$0$0(MobileOrderListAppBarModel mobileOrderListAppBarModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, mobileOrderListAppBarModel.getTitleContentDescription());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListAppBar$lambda$1$0$2$1$0$0(MobileOrderListAppBarModel mobileOrderListAppBarModel, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, mobileOrderListAppBarModel.getSubtitleContentDescription());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListAppBar$lambda$1$0$2$1$1$0(MobileOrderListAppBarModel mobileOrderListAppBarModel, int i) {
        mobileOrderListAppBarModel.getOnSubtitleClicked().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileOrderListAppBar$lambda$3(MobileOrderListAppBarModel mobileOrderListAppBarModel, int i, n1.m mVar, int i2) {
        MobileOrderListAppBar(mobileOrderListAppBarModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewMobileOrderListAppBar(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(-149874607);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-149874607, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.PreviewMobileOrderListAppBar (MobileOrderListAppBar.kt:114)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.u
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.x
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN2);
            }
            MobileOrderListAppBar(new MobileOrderListAppBarModel(0, "Order Food", "View my Orders", function0, (Function0) objN2, null, null, null, ComposableSingletons$MobileOrderListAppBarKt.INSTANCE.getLambda$192220832$opp_dine_ui_release(), 225, null), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.y
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderListAppBarKt.PreviewMobileOrderListAppBar$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewMobileOrderListAppBar$lambda$2(int i, n1.m mVar, int i2) {
        PreviewMobileOrderListAppBar(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewMobileOrderListAppBarWithoutRightIcon(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1950640644);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1950640644, i, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.PreviewMobileOrderListAppBarWithoutRightIcon (MobileOrderListAppBar.kt:128)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.z
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            Function0 function0 = (Function0) objN;
            Object objN2 = mVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.a0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN2);
            }
            MobileOrderListAppBar(new MobileOrderListAppBarModel(0, "Order Food", null, function0, (Function0) objN2, null, null, null, ComposableSingletons$MobileOrderListAppBarKt.INSTANCE.m173getLambda$2107121069$opp_dine_ui_release(), 229, null), mVarA, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.b0
                public final Object invoke(Object obj, Object obj2) {
                    return MobileOrderListAppBarKt.PreviewMobileOrderListAppBarWithoutRightIcon$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewMobileOrderListAppBarWithoutRightIcon$lambda$2(int i, n1.m mVar, int i2) {
        PreviewMobileOrderListAppBarWithoutRightIcon(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
