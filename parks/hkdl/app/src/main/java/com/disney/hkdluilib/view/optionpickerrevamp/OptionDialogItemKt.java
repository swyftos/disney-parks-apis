package com.disney.hkdluilib.view.optionpickerrevamp;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.k1;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import b3.a;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogItemKt;
import com.disney.wdpro.flutter.park.activities.NotificationCenterActivity;
import com.google.android.gms.vision.barcode.Barcode;
import d3.f0;
import d3.j;
import d3.u;
import e0.l;
import e0.m;
import g1.af;
import g1.wa;
import g3.z2;
import j70.c;
import j70.f;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.k;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n0.h;
import o0.i3;
import u2.d0;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052!\u0010\u0006\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"OptionDialogItem", "", "modifier", "Landroidx/compose/ui/Modifier;", "displayModel", "Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemDisplayModel;", "onClickOption", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", NotificationCenterActivity.NOTIFICATION_ID, "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemDisplayModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "OptionDialogItemP", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOptionDialogItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OptionDialogItem.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,122:1\n113#2:123\n113#2:179\n113#2:180\n113#2:181\n1282#3,6:124\n1282#3,6:130\n1282#3,6:136\n1282#3,6:182\n1282#3,6:188\n1282#3,6:198\n99#4:142\n96#4,9:143\n106#4:197\n80#5,6:152\n87#5,3:167\n90#5,2:176\n94#5:196\n391#6,9:158\n400#6:178\n401#6,2:194\n4360#7,6:170\n*S KotlinDebug\n*F\n+ 1 OptionDialogItem.kt\ncom/disney/hkdluilib/view/optionpickerrevamp/OptionDialogItemKt\n*L\n44#1:123\n65#1:179\n66#1:180\n69#1:181\n46#1:124,6\n50#1:130,6\n53#1:136,6\n74#1:182,6\n91#1:188,6\n119#1:198,6\n40#1:142\n40#1:143,9\n40#1:197\n40#1:152,6\n40#1:167,3\n40#1:176,2\n40#1:196\n40#1:158,9\n40#1:178\n40#1:194,2\n40#1:170,6\n*E\n"})
public final class OptionDialogItemKt {
    public static final void OptionDialogItem(final Modifier modifier, final OptionDialogItemDisplayModel optionDialogItemDisplayModel, final Function1<? super String, Unit> function1, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(optionDialogItemDisplayModel, "displayModel");
        Intrinsics.checkNotNullParameter(function1, "onClickOption");
        Composer composerD = composer.D(1473157531);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.changed(optionDialogItemDisplayModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.R(function1) ? 256 : Barcode.ITF;
        }
        if (composerD.g((i2 & 147) != 146, i2 & 1)) {
            if (d.P()) {
                d.Y(1473157531, i2, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogItem (OptionDialogItem.kt:38)");
            }
            e.a aVar = e.a;
            e.c cVarI = aVar.i();
            Modifier modifierA = c2.e.a(g3.h(modifier, 0.0f, 1, (Object) null), h.d(u3.h.h(16)));
            Object objO = composerD.O();
            Composer.a aVar2 = Composer.a;
            if (objO == aVar2.a()) {
                objO = l.a();
                composerD.I(objO);
            }
            m mVar = (m) objO;
            k1 k1VarE = wa.e(false, 0.0f, a.a(c.dark_blue_icon_tapped, composerD, 0), 3, (Object) null);
            int i3 = i2 & 112;
            boolean z = (i3 == 32) | ((i2 & 896) == 256);
            Object objO2 = composerD.O();
            if (z || objO2 == aVar2.a()) {
                objO2 = new Function0() { // from class: dm.l
                    public final Object invoke() {
                        return OptionDialogItemKt.OptionDialogItem$lambda$1$0(function1, optionDialogItemDisplayModel);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF = z.f(modifierA, mVar, k1VarE, false, (String) null, (j) null, (Function0) objO2, 28, (Object) null);
            boolean z2 = i3 == 32;
            Object objO3 = composerD.O();
            if (z2 || objO3 == aVar2.a()) {
                objO3 = new Function1() { // from class: dm.m
                    public final Object invoke(Object obj) {
                        return OptionDialogItemKt.OptionDialogItem$lambda$2$0(optionDialogItemDisplayModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF2 = u.f(modifierF, false, (Function1) objO3, 1, (Object) null);
            d0 d0VarB = b3.b(i.a.j(), cVarI, composerD, 48);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF2);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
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
            q3.b(composerA, d0VarB, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            f3 f3Var = f3.a;
            i2.d dVarC = b3.d.c(optionDialogItemDisplayModel.isSelected() ? R.drawable.icon_selected : R.drawable.icon_unselect, composerD, 0);
            OptionDialogItemAccessibility accessibility = optionDialogItemDisplayModel.getAccessibility();
            String imageContentDescription = accessibility != null ? accessibility.getImageContentDescription() : null;
            Modifier.a aVar4 = Modifier.a;
            d1.c(dVarC, imageContentDescription, c2.e.a(g3.r(aVar4, u3.h.h(24)), h.d(u3.h.h(12))), (e) null, (u2.h) null, 0.0f, (j0) null, composerD, 0, 120);
            j3.a(g3.w(aVar4, u3.h.h(15)), composerD, 6);
            boolean z3 = i3 == 32;
            Object objO4 = composerD.O();
            if (z3 || objO4 == aVar2.a()) {
                objO4 = new Function1() { // from class: dm.n
                    public final Object invoke(Object obj) {
                        return OptionDialogItemKt.OptionDialogItem$lambda$3$0$0(optionDialogItemDisplayModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO4);
            }
            Modifier modifierF3 = u.f(aVar4, false, (Function1) objO4, 1, (Object) null);
            String label = optionDialogItemDisplayModel.getLabel();
            long jA = a.a(c.hyperion_slate_900, composerD, 0);
            k3.l lVarB = k3.m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jF = w.f(16);
            long jF2 = w.f(24);
            k3.d0.a aVar5 = k3.d0.b;
            af.g(label, modifierF3, jA, (i3) null, jF, (y) null, aVar5.f(), lVarB, 0L, (r3.k) null, (r3.j) null, jF2, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 259880);
            if (optionDialogItemDisplayModel.getRemark() == null) {
                composerD.v(773646101);
                composerD.t();
                composer2 = composerD;
            } else {
                composerD.v(773646102);
                Modifier modifierE2 = g3.E(e3.c(f3Var, aVar4, 1.0f, false, 2, (Object) null), aVar.j(), false, 2, (Object) null);
                boolean z4 = i3 == 32;
                Object objO5 = composerD.O();
                if (z4 || objO5 == aVar2.a()) {
                    objO5 = new Function1() { // from class: dm.o
                        public final Object invoke(Object obj) {
                            return OptionDialogItemKt.OptionDialogItem$lambda$3$1$0$0(optionDialogItemDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                composer2 = composerD;
                af.g(optionDialogItemDisplayModel.getRemark(), u.f(modifierE2, false, (Function1) objO5, 1, (Object) null), a.a(c.hyperion_cool_gray_700, composerD, 0), (i3) null, w.f(14), (y) null, aVar5.f(), k3.m.b(new k[]{s.b(f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1597440, 0, 261928);
                Unit unit = Unit.INSTANCE;
                composer2.t();
            }
            composer2.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.p
                public final Object invoke(Object obj, Object obj2) {
                    return OptionDialogItemKt.OptionDialogItem$lambda$4(modifier, optionDialogItemDisplayModel, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialogItem$lambda$1$0(Function1 function1, OptionDialogItemDisplayModel optionDialogItemDisplayModel) {
        function1.invoke(optionDialogItemDisplayModel.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialogItem$lambda$2$0(OptionDialogItemDisplayModel optionDialogItemDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionDialogItemAccessibility accessibility = optionDialogItemDisplayModel.getAccessibility();
        String containerContentDescription = accessibility != null ? accessibility.getContainerContentDescription() : null;
        if (containerContentDescription == null) {
            containerContentDescription = "";
        }
        d3.d0.d0(f0Var, containerContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialogItem$lambda$3$0$0(OptionDialogItemDisplayModel optionDialogItemDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionDialogItemAccessibility accessibility = optionDialogItemDisplayModel.getAccessibility();
        String optionContentDescription = accessibility != null ? accessibility.getOptionContentDescription() : null;
        if (optionContentDescription == null) {
            optionContentDescription = "";
        }
        d3.d0.d0(f0Var, optionContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialogItem$lambda$3$1$0$0(OptionDialogItemDisplayModel optionDialogItemDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        OptionDialogItemAccessibility accessibility = optionDialogItemDisplayModel.getAccessibility();
        String remarkContentDescriptions = accessibility != null ? accessibility.getRemarkContentDescriptions() : null;
        if (remarkContentDescriptions == null) {
            remarkContentDescriptions = "";
        }
        d3.d0.d0(f0Var, remarkContentDescriptions);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialogItem$lambda$4(Modifier modifier, OptionDialogItemDisplayModel optionDialogItemDisplayModel, Function1 function1, int i, Composer composer, int i2) {
        OptionDialogItem(modifier, optionDialogItemDisplayModel, function1, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void OptionDialogItemP(Composer composer, final int i) {
        Composer composerD = composer.D(-1497468428);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-1497468428, i, -1, "com.disney.hkdluilib.view.optionpickerrevamp.OptionDialogItemP (OptionDialogItem.kt:107)");
            }
            Modifier modifierD = androidx.compose.foundation.h.d(g3.h(Modifier.a, 0.0f, 1, (Object) null), i0.b.j(), (x1) null, 2, (Object) null);
            OptionDialogItemDisplayModel optionDialogItemDisplayModel = new OptionDialogItemDisplayModel("123", "option 1", "testse +6", false, null, 16, null);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: dm.q
                    public final Object invoke(Object obj) {
                        return OptionDialogItemKt.OptionDialogItemP$lambda$0$0((String) obj);
                    }
                };
                composerD.I(objO);
            }
            OptionDialogItem(modifierD, optionDialogItemDisplayModel, (Function1) objO, composerD, 390);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: dm.r
                public final Object invoke(Object obj, Object obj2) {
                    return OptionDialogItemKt.OptionDialogItemP$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialogItemP$lambda$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionDialogItemP$lambda$1(int i, Composer composer, int i2) {
        OptionDialogItemP(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
