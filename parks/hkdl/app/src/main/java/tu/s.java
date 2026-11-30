package tu;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.q0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.focus.k;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import b1.y5;
import c2.l;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.park.actionsheet.anim.ActionSheetAnimator;
import cv.b;
import d3.f0;
import d3.u;
import e0.m;
import g3.z2;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.y;
import k3.z;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import o0.r0;
import r3.j;
import r3.q;
import u2.d0;
import u3.h;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lhz/u;", "model", "", "g", "(Lhz/u;Landroidx/compose/runtime/Composer;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderListAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderListAppBar.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,138:1\n1282#2,6:139\n1282#2,6:224\n1282#2,6:230\n1282#2,6:269\n1282#2,6:275\n1282#2,6:281\n1282#2,6:299\n1282#2,6:305\n1282#2,6:311\n1282#2,6:317\n1282#2,6:323\n113#3:145\n113#3:146\n113#3:147\n113#3:185\n113#3:186\n70#4:148\n67#4,9:149\n77#4:298\n80#5,6:158\n87#5,3:173\n90#5,2:182\n80#5,6:197\n87#5,3:212\n90#5,2:221\n80#5,6:242\n87#5,3:257\n90#5,2:266\n94#5:289\n94#5:293\n94#5:297\n391#6,9:164\n400#6:184\n391#6,9:203\n400#6:223\n391#6,9:248\n400#6:268\n401#6,2:287\n401#6,2:291\n401#6,2:295\n4360#7,6:176\n4360#7,6:215\n4360#7,6:260\n99#8:187\n96#8,9:188\n106#8:294\n87#9,6:236\n94#9:290\n*S KotlinDebug\n*F\n+ 1 MobileOrderListAppBar.kt\ncom/disney/wdpro/opp/dine/mvvm/home/presentation/list/components/MobileOrderListAppBarKt\n*L\n52#1:139,6\n71#1:224,6\n78#1:230,6\n89#1:269,6\n98#1:275,6\n97#1:281,6\n108#1:299,6\n120#1:305,6\n121#1:311,6\n133#1:317,6\n134#1:323,6\n57#1:145\n58#1:146\n59#1:147\n64#1:185\n66#1:186\n54#1:148\n54#1:149,9\n54#1:298\n54#1:158,6\n54#1:173,3\n54#1:182,2\n61#1:197,6\n61#1:212,3\n61#1:221,2\n80#1:242,6\n80#1:257,3\n80#1:266,2\n80#1:289\n61#1:293\n54#1:297\n54#1:164,9\n54#1:184\n61#1:203,9\n61#1:223\n80#1:248,9\n80#1:268\n80#1:287,2\n61#1:291,2\n54#1:295,2\n54#1:176,6\n61#1:215,6\n80#1:260,6\n61#1:187\n61#1:188,9\n61#1:294\n80#1:236,6\n80#1:290\n*E\n"})
public final class s {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = ActionSheetAnimator.MOVE_UP_TO_ITEM_PROPORTION, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBarKt$MobileOrderListAppBar$2$1", f = "MobileOrderListAppBar.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ k $focusRequester;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(k kVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$focusRequester = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$focusRequester, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            k.g(this.$focusRequester, 0, 1, (Object) null);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void g(final MobileOrderListAppBarModel mobileOrderListAppBarModel, Composer composer, final int i) {
        int i2;
        Continuation continuation;
        Intrinsics.checkNotNullParameter(mobileOrderListAppBarModel, "model");
        Composer composerD = composer.D(493075538);
        if ((i & 6) == 0) {
            i2 = i | (composerD.changed(mobileOrderListAppBarModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composerD.g((i2 & 3) != 2, i2 & 1)) {
            if (d.P()) {
                d.Y(493075538, i2, -1, "com.disney.wdpro.opp.dine.mvvm.home.presentation.list.components.MobileOrderListAppBar (MobileOrderListAppBar.kt:50)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new k();
                composerD.I(objO);
            }
            k kVar = (k) objO;
            Modifier.a aVar2 = Modifier.a;
            float f = 52;
            Modifier modifierR = o2.r(g3.i(l.b(g3.h(aVar2, 0.0f, 1, (Object) null), h.h(1), (x1) null, false, 0L, 0L, 30, (Object) null), h.h(f)), 0.0f, 0.0f, 0.0f, h.h(2), 7, (Object) null);
            e.a aVar3 = e.a;
            d0 d0VarI = p.i(aVar3.o(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierR);
            w2.g.a aVar4 = w2.g.y0;
            Function0 function0A = aVar4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar4.e());
            q3.b(composerA, c0VarI, aVar4.g());
            Function2 function2B = aVar4.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar4.f());
            v vVar = v.a;
            float f2 = 16;
            Modifier modifierR2 = o2.r(androidx.compose.foundation.h.d(g3.i(g3.h(aVar2, 0.0f, 1, (Object) null), h.h(f)), i0.b.j(), (x1) null, 2, (Object) null), h.h(f2), 0.0f, h.h(f2), 0.0f, 10, (Object) null);
            e.c cVarI = aVar3.i();
            i iVar = i.a;
            d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierR2);
            Function0 function0A2 = aVar4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB, aVar4.e());
            q3.b(composerA2, c0VarI2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar4.f());
            f3 f3Var = f3.a;
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objO2 = composerD.O();
            if (z || objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: hz.m
                    public final Object invoke(Object obj) {
                        return s.h(mobileOrderListAppBarModel, (f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierB = q0.b(androidx.compose.ui.focus.l.a(u.c(aVar2, (Function1) objO2), kVar), false, (m) null, 3, (Object) null);
            int navigationIcon = mobileOrderListAppBarModel.getNavigationIcon();
            if (navigationIcon < 0 || navigationIcon > 65535) {
                throw new IllegalArgumentException("Invalid Char code: " + navigationIcon);
            }
            g3.e eVar = new g3.e(String.valueOf((char) navigationIcon), (List) null, 2, (DefaultConstructorMarker) null);
            z2 z2VarC = z2.c(b.a(), i0.p(cv.a.c(), 0.85f, 0.0f, 0.0f, 0.0f, 14, (Object) null), w.f(17), (k3.d0) null, (y) null, (z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777212, (Object) null);
            boolean z2 = i3 == 4;
            Object objO3 = composerD.O();
            if (z2 || objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: hz.n
                    public final Object invoke(Object obj) {
                        return s.i(mobileOrderListAppBarModel, ((Integer) obj).intValue());
                    }
                };
                composerD.I(objO3);
            }
            boolean z3 = true;
            r0.d(eVar, modifierB, z2VarC, false, 0, 0, (Function1) null, (Function1) objO3, composerD, 0, 120);
            Modifier modifierC = e3.c(f3Var, aVar2, 1.0f, false, 2, (Object) null);
            d0 d0VarA = b0.a(iVar.e(), aVar3.g(), composerD, 54);
            int iHashCode3 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = c.e(composerD, modifierC);
            Function0 function0A3 = aVar4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA, aVar4.e());
            q3.b(composerA3, c0VarI3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar4.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            String title = mobileOrderListAppBarModel.getTitle();
            k3.l lVarC = cv.c.c();
            long jF = w.f(20);
            boolean z4 = i3 == 4;
            Object objO4 = composerD.O();
            if (z4 || objO4 == aVar.a()) {
                objO4 = new Function1() { // from class: hz.o
                    public final Object invoke(Object obj) {
                        return s.j(mobileOrderListAppBarModel, (f0) obj);
                    }
                };
                composerD.I(objO4);
            }
            y5.l(title, u.c(aVar2, (Function1) objO4), 0L, jF, (y) null, (k3.d0) null, lVarC, 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 3072, 0, 130996);
            composerD = composerD;
            String subtitle = mobileOrderListAppBarModel.getSubtitle();
            if (subtitle == null) {
                composerD.v(-931839257);
                composerD.t();
                continuation = null;
            } else {
                composerD.v(-931839256);
                continuation = null;
                g3.e eVar2 = new g3.e(subtitle, (List) null, 2, (DefaultConstructorMarker) null);
                z2 z2VarD = b.d();
                boolean z5 = i3 == 4;
                Object objO5 = composerD.O();
                if (z5 || objO5 == aVar.a()) {
                    objO5 = new Function1() { // from class: hz.p
                        public final Object invoke(Object obj) {
                            return s.k(mobileOrderListAppBarModel, (f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Modifier modifierC2 = u.c(aVar2, (Function1) objO5);
                if (i3 != 4) {
                    z3 = false;
                }
                Object objO6 = composerD.O();
                if (z3 || objO6 == aVar.a()) {
                    objO6 = new Function1() { // from class: hz.q
                        public final Object invoke(Object obj) {
                            return s.l(mobileOrderListAppBarModel, ((Integer) obj).intValue());
                        }
                    };
                    composerD.I(objO6);
                }
                r0.d(eVar2, modifierC2, z2VarD, false, 0, 0, (Function1) null, (Function1) objO6, composerD, 0, 120);
                Unit unit = Unit.INSTANCE;
                composerD.t();
            }
            composerD.l();
            mobileOrderListAppBarModel.g().invoke(composerD, 0);
            composerD.l();
            composerD.l();
            Unit unit2 = Unit.INSTANCE;
            Object objO7 = composerD.O();
            if (objO7 == aVar.a()) {
                objO7 = new a(kVar, continuation);
                composerD.I(objO7);
            }
            k1.q0.g(unit2, (Function2) objO7, composerD, 6);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: hz.r
                public final Object invoke(Object obj, Object obj2) {
                    return s.m(mobileOrderListAppBarModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(MobileOrderListAppBarModel mobileOrderListAppBarModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        d3.d0.d0(f0Var, mobileOrderListAppBarModel.getNavigationIconContentDescription());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(MobileOrderListAppBarModel mobileOrderListAppBarModel, int i) {
        mobileOrderListAppBarModel.e().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(MobileOrderListAppBarModel mobileOrderListAppBarModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        d3.d0.d0(f0Var, mobileOrderListAppBarModel.getTitleContentDescription());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(MobileOrderListAppBarModel mobileOrderListAppBarModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        d3.d0.d0(f0Var, mobileOrderListAppBarModel.getSubtitleContentDescription());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(MobileOrderListAppBarModel mobileOrderListAppBarModel, int i) {
        mobileOrderListAppBarModel.f().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(MobileOrderListAppBarModel mobileOrderListAppBarModel, int i, Composer composer, int i2) {
        g(mobileOrderListAppBarModel, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
