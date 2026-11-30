package com.disney.wdpro.opp.dine.mvvm.product.presentation.composables;

import androidx.compose.foundation.h;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.z;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import c1.h1;
import c1.v7;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.presentation.media_story.components.MediaStoryImageConstants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pp.r;
import x2.d0;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/composables/AddUpdateOrderButtonModel;", "model", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "AddUpdateOrderButton", "(Lcom/disney/wdpro/opp/dine/mvvm/product/presentation/composables/AddUpdateOrderButtonModel;Ln1/m;I)V", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddUpdateOrderButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddUpdateOrderButton.kt\ncom/disney/wdpro/opp/dine/mvvm/product/presentation/composables/AddUpdateOrderButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,99:1\n1282#2,6:100\n1282#2,6:106\n1282#2,6:228\n113#3:112\n113#3:150\n113#3:151\n113#3:227\n70#4:113\n67#4,9:114\n70#4:189\n66#4,10:190\n77#4:237\n77#4:245\n80#5,6:123\n87#5,3:138\n90#5,2:147\n80#5,6:162\n87#5,3:177\n90#5,2:186\n80#5,6:200\n87#5,3:215\n90#5,2:224\n94#5:236\n94#5:240\n94#5:244\n391#6,9:129\n400#6:149\n391#6,9:168\n400#6:188\n391#6,9:206\n400#6:226\n401#6,2:234\n401#6,2:238\n401#6,2:242\n4360#7,6:141\n4360#7,6:180\n4360#7,6:218\n99#8:152\n96#8,9:153\n106#8:241\n*S KotlinDebug\n*F\n+ 1 AddUpdateOrderButton.kt\ncom/disney/wdpro/opp/dine/mvvm/product/presentation/composables/AddUpdateOrderButtonKt\n*L\n54#1:100,6\n55#1:106,6\n91#1:228,6\n62#1:112\n67#1:150\n73#1:151\n78#1:227\n60#1:113\n60#1:114,9\n75#1:189\n75#1:190,10\n75#1:237\n60#1:245\n60#1:123,6\n60#1:138,3\n60#1:147,2\n70#1:162,6\n70#1:177,3\n70#1:186,2\n75#1:200,6\n75#1:215,3\n75#1:224,2\n75#1:236\n70#1:240\n60#1:244\n60#1:129,9\n60#1:149\n70#1:168,9\n70#1:188\n75#1:206,9\n75#1:226\n75#1:234,2\n70#1:238,2\n60#1:242,2\n60#1:141,6\n70#1:180,6\n75#1:218,6\n70#1:152\n70#1:153,9\n70#1:241\n*E\n"})
public final class AddUpdateOrderButtonKt {
    public static final void AddUpdateOrderButton(@NotNull final AddUpdateOrderButtonModel addUpdateOrderButtonModel, @Nullable m mVar, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(addUpdateOrderButtonModel, "model");
        m mVarA = mVar.A(-906746902);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(addUpdateOrderButtonModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (mVarA.e((i2 & 3) != 2, i2 & 1)) {
            if (w.P()) {
                w.Y(-906746902, i2, -1, "com.disney.wdpro.opp.dine.mvvm.product.presentation.composables.AddUpdateOrderButton (AddUpdateOrderButton.kt:52)");
            }
            Object objN = mVarA.N();
            m.a aVar = m.a;
            if (objN == aVar.a()) {
                objN = j4.i(FetchHomeLocationsUseCaseImpl.EMPTY_STRING, (i4) null, 2, (Object) null);
                mVarA.G(objN);
            }
            b2 b2Var = (b2) objN;
            String buttonText = addUpdateOrderButtonModel.getButtonText();
            int i3 = i2 & 14;
            boolean z = i3 == 4;
            Object objN2 = mVarA.N();
            if (z || objN2 == aVar.a()) {
                objN2 = new AddUpdateOrderButtonKt$AddUpdateOrderButton$1$1(addUpdateOrderButtonModel, b2Var, null);
                mVarA.G(objN2);
            }
            z0.g(buttonText, (Function2) objN2, mVarA, 0);
            e.a aVar2 = e.a;
            e eVarD = h.d(i3.i(aVar2, x3.h.h(72)), i0.b.k(), (x1) null, 2, (Object) null);
            b2.e.a aVar3 = b2.e.a;
            d0 d0VarI = q.i(aVar3.o(), false);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF = mVarA.f();
            e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
            g.a aVar4 = g.k0;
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
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, aVar4.e());
            z4.b(mVarA2, i0VarF, aVar4.g());
            Function2 function2B = aVar4.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar4.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
            h1.b(wVar.h(aVar2, aVar3.m()), xp.a.n(), x3.h.h(1), 0.0f, mVarA, 384, 8);
            e eVarP = p2.p(wVar.h(aVar2, aVar3.e()), x3.h.h(16), 0.0f, 2, (Object) null);
            d0 d0VarB = c3.b(j.a.j(), aVar3.l(), mVarA, 0);
            int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF2 = mVarA.f();
            e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarP);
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
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarB, aVar4.e());
            z4.b(mVarA3, i0VarF2, aVar4.g());
            Function2 function2B2 = aVar4.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                mVarA3.G(Integer.valueOf(iHashCode2));
                mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA3, eVarE2, aVar4.f());
            g3 g3Var = g3.a;
            d0 d0VarI2 = q.i(aVar3.o(), false);
            int iHashCode3 = Long.hashCode(n1.h.b(mVarA, 0));
            n1.i0 i0VarF3 = mVarA.f();
            e eVarE3 = androidx.compose.ui.c.e(mVarA, aVar2);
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
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarI2, aVar4.e());
            z4.b(mVarA4, i0VarF3, aVar4.g());
            Function2 function2B3 = aVar4.b();
            if (mVarA4.z() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iHashCode3))) {
                mVarA4.G(Integer.valueOf(iHashCode3));
                mVarA4.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA4, eVarE3, aVar4.f());
            e eVarI = i3.i(i3.h(aVar2, 0.0f, 1, (Object) null), x3.h.h(44));
            mVarA = mVarA;
            r.c(eVarI, (s2) null, (String) b2Var.getValue(), x3.w.i(16), addUpdateOrderButtonModel.getOnClick(), addUpdateOrderButtonModel.getEnabled(), true, (j3.g3) null, mVarA, 1575942, MediaStoryImageConstants.DRAG_TAP_MAX_TIME);
            if (addUpdateOrderButtonModel.getEnabled()) {
                mVarA.s(1307126056);
            } else {
                mVarA.s(1310455053);
                e eVarA = f2.a.a(eVarI, 0.0f);
                boolean z2 = i3 == 4;
                Object objN3 = mVarA.N();
                if (z2 || objN3 == aVar.a()) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.composables.a
                        public final Object invoke() {
                            return AddUpdateOrderButtonKt.AddUpdateOrderButton$lambda$2$0$0$0$0(addUpdateOrderButtonModel);
                        }
                    };
                    mVarA.G(objN3);
                }
                v7.c(z.j(eVarA, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null), (x1) null, 0L, 0L, (t) null, 0.0f, ComposableSingletons$AddUpdateOrderButtonKt.INSTANCE.m282getLambda$1138463421$opp_dine_ui_release(), mVarA, 1572864, 62);
            }
            mVarA.q();
            mVarA.i();
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.opp.dine.mvvm.product.presentation.composables.b
                public final Object invoke(Object obj, Object obj2) {
                    return AddUpdateOrderButtonKt.AddUpdateOrderButton$lambda$3(addUpdateOrderButtonModel, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddUpdateOrderButton$lambda$2$0$0$0$0(AddUpdateOrderButtonModel addUpdateOrderButtonModel) {
        addUpdateOrderButtonModel.getOnClick().invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AddUpdateOrderButton$lambda$3(AddUpdateOrderButtonModel addUpdateOrderButtonModel, int i, m mVar, int i2) {
        AddUpdateOrderButton(addUpdateOrderButtonModel, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
