package com.disney.hkdluilib.view.selectorrow;

import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.t;
import androidx.compose.foundation.u;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import b3.a;
import c0.w0;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdluilib.view.selectorrow.SelectorRowKt;
import com.google.android.gms.vision.barcode.Barcode;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import d3.d0;
import d3.f0;
import d3.j;
import e0.l;
import e0.m;
import g1.af;
import g1.pd;
import g3.z2;
import j70.c;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n0.g;
import n0.h;
import o0.i3;
import r3.k;
import s1.v;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a7\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u000b2\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\f\u001a\r\u0010\r\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"OptionCircleButton", "", "modifier", "Landroidx/compose/ui/Modifier;", "displayModel", "Lcom/disney/hkdluilib/view/selectorrow/OptionCircleButtonDisplayModel;", "onClick", "Lkotlin/Function1;", "", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/selectorrow/OptionCircleButtonDisplayModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "OptionSelectorRow", "Lcom/disney/hkdluilib/view/selectorrow/CircleOptionSelectorRowComposeDisplayModel;", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/selectorrow/CircleOptionSelectorRowComposeDisplayModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewOptionSelectorRow", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nSelectorRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectorRow.kt\ncom/disney/hkdluilib/view/selectorrow/SelectorRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,145:1\n113#2:146\n113#2:159\n113#2:166\n113#2:167\n113#2:168\n113#2:254\n1282#3,6:147\n1282#3,6:153\n1282#3,6:160\n1282#3,6:206\n1282#3,6:255\n99#4:169\n97#4,8:170\n106#4:216\n80#5,6:178\n87#5,3:193\n90#5,2:202\n94#5:215\n80#5,6:227\n87#5,3:242\n90#5,2:251\n94#5:263\n80#5,6:274\n87#5,3:289\n90#5,2:298\n94#5:303\n391#6,9:184\n400#6:204\n401#6,2:213\n391#6,9:233\n400#6:253\n401#6,2:261\n391#6,9:280\n400#6,3:300\n4360#7,6:196\n4360#7,6:245\n4360#7,6:292\n1869#8:205\n1870#8:212\n87#9:217\n84#9,9:218\n94#9:264\n70#10:265\n68#10,8:266\n77#10:304\n*S KotlinDebug\n*F\n+ 1 SelectorRow.kt\ncom/disney/hkdluilib/view/selectorrow/SelectorRowKt\n*L\n53#1:146\n64#1:159\n74#1:166\n97#1:167\n98#1:168\n135#1:254\n57#1:147,6\n58#1:153,6\n69#1:160,6\n104#1:206,6\n139#1:255,6\n93#1:169\n93#1:170,8\n93#1:216\n93#1:178,6\n93#1:193,3\n93#1:202,2\n93#1:215\n132#1:227,6\n132#1:242,3\n132#1:251,2\n132#1:263\n76#1:274,6\n76#1:289,3\n76#1:298,2\n76#1:303\n93#1:184,9\n93#1:204\n93#1:213,2\n132#1:233,9\n132#1:253\n132#1:261,2\n76#1:280,9\n76#1:300,3\n93#1:196,6\n132#1:245,6\n76#1:292,6\n100#1:205\n100#1:212\n132#1:217\n132#1:218,9\n132#1:264\n76#1:265\n76#1:266,8\n76#1:304\n*E\n"})
public final class SelectorRowKt {
    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:60:0x012f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0141  */
    /* JADX WARN: Code duplicated, block: B:65:0x0149  */
    /* JADX WARN: Code duplicated, block: B:68:0x0173  */
    /* JADX WARN: Code duplicated, block: B:70:0x0178  */
    /* JADX WARN: Code duplicated, block: B:73:0x0182  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void OptionCircleButton(final Modifier modifier, final OptionCircleButtonDisplayModel optionCircleButtonDisplayModel, Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Function1<? super String, Unit> function2;
        boolean z;
        final Function1<? super String, Unit> function3;
        d3 d3VarF;
        final Function1<? super String, Unit> function4;
        final String id;
        final boolean isSelected;
        final CircleOptionPickerAccessibility accessibility;
        long j;
        Object objO;
        Composer.a aVar;
        boolean z2;
        boolean zChanged;
        Object objO2;
        boolean zChanged2;
        Object objO3;
        float f;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(optionCircleButtonDisplayModel, "displayModel");
        Composer composerD = composer.D(-2072455835);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(optionCircleButtonDisplayModel) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                function2 = function1;
                i3 |= composerD.R(function2) ? 256 : Barcode.ITF;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i4 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(-2072455835, i3, -1, "com.disney.hkdluilib.view.selectorrow.OptionCircleButton (SelectorRow.kt:45)");
                }
                id = optionCircleButtonDisplayModel.getId();
                isSelected = optionCircleButtonDisplayModel.getIsSelected();
                final String value = optionCircleButtonDisplayModel.getValue();
                accessibility = optionCircleButtonDisplayModel.getAccessibility();
                g gVarG = h.g();
                if (isSelected) {
                    composerD.v(1234776877);
                    j = a.a(c.hyperion_blue_900, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(1234778506);
                    composerD.t();
                    j = i0.b.j();
                }
                Modifier modifierR = g3.r(modifier, u3.h.h(40));
                boolean z3 = !isSelected;
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = l.a();
                    composerD.I(objO);
                }
                m mVar = (m) objO;
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerD.changed(id);
                objO2 = composerD.O();
                if (zChanged || objO2 == aVar.a()) {
                    objO2 = new Function0() { // from class: em.e
                        public final Object invoke() {
                            return SelectorRowKt.OptionCircleButton$lambda$1$0(function4, id);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierG = androidx.compose.foundation.m.g(z.f(modifierR, mVar, (e1) null, z3, (String) null, (j) null, (Function0) objO2, 24, (Object) null), u.a(u3.h.h(1), a.a(c.hyperion_blue_700, composerD, 0)), h.g());
                zChanged2 = composerD.changed(accessibility);
                objO3 = composerD.O();
                if (zChanged2 || objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: em.f
                        public final Object invoke(Object obj) {
                            return SelectorRowKt.OptionCircleButton$lambda$2$0(accessibility, (f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierF = d3.u.f(modifierG, false, (Function1) objO3, 1, (Object) null);
                if (isSelected) {
                    f = 4;
                } else {
                    f = 0;
                }
                float fH = u3.h.h(f);
                Function1<? super String, Unit> function5 = function4;
                pd.c(modifierF, gVarG, j, 0L, 0.0f, fH, (t) null, v.e(-2049408576, true, new Function2() { // from class: em.g
                    public final Object invoke(Object obj, Object obj2) {
                        return SelectorRowKt.OptionCircleButton$lambda$3(isSelected, value, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54), composerD, 12582912, 88);
                if (d.P()) {
                    d.X();
                }
                function3 = function5;
            } else {
                composerD.r();
                function3 = function2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: em.h
                    public final Object invoke(Object obj, Object obj2) {
                        return SelectorRowKt.OptionCircleButton$lambda$4(modifier, optionCircleButtonDisplayModel, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function1;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i4 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (d.P()) {
                d.Y(-2072455835, i3, -1, "com.disney.hkdluilib.view.selectorrow.OptionCircleButton (SelectorRow.kt:45)");
            }
            id = optionCircleButtonDisplayModel.getId();
            isSelected = optionCircleButtonDisplayModel.getIsSelected();
            final String value2 = optionCircleButtonDisplayModel.getValue();
            accessibility = optionCircleButtonDisplayModel.getAccessibility();
            g gVarG2 = h.g();
            if (isSelected) {
                composerD.v(1234776877);
                j = a.a(c.hyperion_blue_900, composerD, 0);
                composerD.t();
            } else {
                composerD.v(1234778506);
                composerD.t();
                j = i0.b.j();
            }
            Modifier modifierR2 = g3.r(modifier, u3.h.h(40));
            boolean z4 = !isSelected;
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = l.a();
                composerD.I(objO);
            }
            m mVar2 = (m) objO;
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            zChanged = z2 | composerD.changed(id);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = new Function0() { // from class: em.e
                    public final Object invoke() {
                        return SelectorRowKt.OptionCircleButton$lambda$1$0(function4, id);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function0() { // from class: em.e
                    public final Object invoke() {
                        return SelectorRowKt.OptionCircleButton$lambda$1$0(function4, id);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierG2 = androidx.compose.foundation.m.g(z.f(modifierR2, mVar2, (e1) null, z4, (String) null, (j) null, (Function0) objO2, 24, (Object) null), u.a(u3.h.h(1), a.a(c.hyperion_blue_700, composerD, 0)), h.g());
            zChanged2 = composerD.changed(accessibility);
            objO3 = composerD.O();
            if (zChanged2) {
                objO3 = new Function1() { // from class: em.f
                    public final Object invoke(Object obj) {
                        return SelectorRowKt.OptionCircleButton$lambda$2$0(accessibility, (f0) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: em.f
                    public final Object invoke(Object obj) {
                        return SelectorRowKt.OptionCircleButton$lambda$2$0(accessibility, (f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF2 = d3.u.f(modifierG2, false, (Function1) objO3, 1, (Object) null);
            if (isSelected) {
                f = 4;
            } else {
                f = 0;
            }
            float fH2 = u3.h.h(f);
            Function1<? super String, Unit> function6 = function4;
            pd.c(modifierF2, gVarG2, j, 0L, 0.0f, fH2, (t) null, v.e(-2049408576, true, new Function2() { // from class: em.g
                public final Object invoke(Object obj, Object obj2) {
                    return SelectorRowKt.OptionCircleButton$lambda$3(isSelected, value2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54), composerD, 12582912, 88);
            if (d.P()) {
                d.X();
            }
            function3 = function6;
        } else {
            composerD.r();
            function3 = function2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: em.h
                public final Object invoke(Object obj, Object obj2) {
                    return SelectorRowKt.OptionCircleButton$lambda$4(modifier, optionCircleButtonDisplayModel, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionCircleButton$lambda$1$0(Function1 function1, String str) {
        if (function1 != null) {
            function1.invoke(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionCircleButton$lambda$2$0(CircleOptionPickerAccessibility circleOptionPickerAccessibility, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (circleOptionPickerAccessibility != null) {
            String itemContentDescription = circleOptionPickerAccessibility.getItemContentDescription();
            if (itemContentDescription == null) {
                itemContentDescription = "";
            }
            d0.d0(f0Var, itemContentDescription);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionCircleButton$lambda$3(boolean z, String str, Composer composer, int i) {
        long jA;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (d.P()) {
                d.Y(-2049408576, i, -1, "com.disney.hkdluilib.view.selectorrow.OptionCircleButton.<anonymous> (SelectorRow.kt:75)");
            }
            e eVarE = e.a.e();
            Modifier modifierF = g3.f(Modifier.a, 0.0f, 1, (Object) null);
            u2.d0 d0VarI = p.i(eVarE, false);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierF);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.a;
            if (z) {
                composer.v(-1948846465);
                composer.t();
                jA = i0.b.j();
            } else {
                composer.v(-1948846078);
                jA = a.a(c.hyperion_blue_700, composer, 0);
                composer.t();
            }
            af.g(str, (Modifier) null, jA, (i3) null, w.f(20), (y) null, k3.d0.b.f(), (k3.l) null, 0L, (k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 1597440, 0, 262058);
            composer.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionCircleButton$lambda$4(Modifier modifier, OptionCircleButtonDisplayModel optionCircleButtonDisplayModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        OptionCircleButton(modifier, optionCircleButtonDisplayModel, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:59:0x0125  */
    /* JADX WARN: Code duplicated, block: B:63:0x0152  */
    /* JADX WARN: Code duplicated, block: B:65:0x015f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0161  */
    /* JADX WARN: Code duplicated, block: B:71:0x0175  */
    /* JADX WARN: Code duplicated, block: B:75:0x0191  */
    /* JADX WARN: Code duplicated, block: B:77:0x0196  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static final void OptionSelectorRow(Modifier modifier, final CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorRowComposeDisplayModel, Function1<? super String, Unit> function1, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Function1<? super String, Unit> function2;
        int i4;
        boolean z;
        final Modifier modifier3;
        final Function1<? super String, Unit> function3;
        d3 d3VarF;
        Modifier modifier4;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        boolean z2;
        boolean zChanged;
        Object objO;
        Intrinsics.checkNotNullParameter(circleOptionSelectorRowComposeDisplayModel, "displayModel");
        Composer composerD = composer.D(-1124681395);
        int i5 = i2 & 1;
        if (i5 != 0) {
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
            i3 |= composerD.R(circleOptionSelectorRowComposeDisplayModel) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                function2 = function1;
                i3 |= composerD.R(function2) ? 256 : Barcode.ITF;
            }
            i4 = i3;
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i4 & 1)) {
                if (i5 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i6 != 0) {
                    function3 = null;
                } else {
                    function3 = function2;
                }
                if (d.P()) {
                    d.Y(-1124681395, i4, -1, "com.disney.hkdluilib.view.selectorrow.OptionSelectorRow (SelectorRow.kt:91)");
                }
                float f = 16;
                Modifier modifierR = o2.r(g3.h(androidx.compose.foundation.k2.c(modifier4, androidx.compose.foundation.k2.d(0, composerD, 0, 1), false, (w0) null, false, 14, (Object) null), 0.0f, 1, (Object) null), 0.0f, u3.h.h(f), 0.0f, u3.h.h(f), 5, (Object) null);
                u2.d0 d0VarB = b3.b(i.a.r(u3.h.h(f)), e.a.l(), composerD, 6);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierR);
                w2.g.a aVar = w2.g.y0;
                function0A = aVar.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB, aVar.e());
                q3.b(composerA, c0VarI, aVar.g());
                function2B = aVar.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar.f());
                f3 f3Var = f3.a;
                composerD.v(-1114105020);
                for (final OptionCircleButtonDisplayModel optionCircleButtonDisplayModel : circleOptionSelectorRowComposeDisplayModel.getListOfOptionItem()) {
                    Modifier.a aVar2 = Modifier.a;
                    if ((i4 & 896) == 256) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | composerD.changed(optionCircleButtonDisplayModel);
                    objO = composerD.O();
                    if (zChanged || objO == Composer.a.a()) {
                        objO = new Function1() { // from class: em.c
                            public final Object invoke(Object obj) {
                                return SelectorRowKt.OptionSelectorRow$lambda$0$0$0$0(function3, optionCircleButtonDisplayModel, (String) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    OptionCircleButton(aVar2, optionCircleButtonDisplayModel, (Function1) objO, composerD, 6, 0);
                }
                composerD.t();
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function3 = function2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: em.d
                    public final Object invoke(Object obj, Object obj2) {
                        return SelectorRowKt.OptionSelectorRow$lambda$1(modifier3, circleOptionSelectorRowComposeDisplayModel, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function1;
        i4 = i3;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i4 & 1)) {
            if (i5 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i6 != 0) {
                function3 = null;
            } else {
                function3 = function2;
            }
            if (d.P()) {
                d.Y(-1124681395, i4, -1, "com.disney.hkdluilib.view.selectorrow.OptionSelectorRow (SelectorRow.kt:91)");
            }
            float f2 = 16;
            Modifier modifierR2 = o2.r(g3.h(androidx.compose.foundation.k2.c(modifier4, androidx.compose.foundation.k2.d(0, composerD, 0, 1), false, (w0) null, false, 14, (Object) null), 0.0f, 1, (Object) null), 0.0f, u3.h.h(f2), 0.0f, u3.h.h(f2), 5, (Object) null);
            u2.d0 d0VarB2 = b3.b(i.a.r(u3.h.h(f2)), e.a.l(), composerD, 6);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierR2);
            w2.g.a aVar3 = w2.g.y0;
            function0A = aVar3.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB2, aVar3.e());
            q3.b(composerA, c0VarI2, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE2, aVar3.f());
            f3 f3Var2 = f3.a;
            composerD.v(-1114105020);
            while (r0.hasNext()) {
                Modifier.a aVar4 = Modifier.a;
                if ((i4 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | composerD.changed(optionCircleButtonDisplayModel);
                objO = composerD.O();
                if (zChanged) {
                    objO = new Function1() { // from class: em.c
                        public final Object invoke(Object obj) {
                            return SelectorRowKt.OptionSelectorRow$lambda$0$0$0$0(function3, optionCircleButtonDisplayModel, (String) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: em.c
                        public final Object invoke(Object obj) {
                            return SelectorRowKt.OptionSelectorRow$lambda$0$0$0$0(function3, optionCircleButtonDisplayModel, (String) obj);
                        }
                    };
                    composerD.I(objO);
                }
                OptionCircleButton(aVar4, optionCircleButtonDisplayModel, (Function1) objO, composerD, 6, 0);
            }
            composerD.t();
            composerD.l();
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
            function3 = function2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: em.d
                public final Object invoke(Object obj, Object obj2) {
                    return SelectorRowKt.OptionSelectorRow$lambda$1(modifier3, circleOptionSelectorRowComposeDisplayModel, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionSelectorRow$lambda$0$0$0$0(Function1 function1, OptionCircleButtonDisplayModel optionCircleButtonDisplayModel, String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        if (function1 != null) {
            function1.invoke(optionCircleButtonDisplayModel.getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OptionSelectorRow$lambda$1(Modifier modifier, CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorRowComposeDisplayModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        OptionSelectorRow(modifier, circleOptionSelectorRowComposeDisplayModel, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewOptionSelectorRow(Composer composer, final int i) {
        Composer composerD = composer.D(1983375750);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(1983375750, i, -1, "com.disney.hkdluilib.view.selectorrow.PreviewOptionSelectorRow (SelectorRow.kt:113)");
            }
            CircleOptionSelectorRowComposeDisplayModel circleOptionSelectorRowComposeDisplayModel = new CircleOptionSelectorRowComposeDisplayModel("123", null, CollectionsKt.listOf(new OptionCircleButtonDisplayModel[]{new OptionCircleButtonDisplayModel(HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR, false, HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR, null, 8, null), new OptionCircleButtonDisplayModel("2", false, "2", null, 8, null), new OptionCircleButtonDisplayModel("3", true, "3", null, 8, null), new OptionCircleButtonDisplayModel("A", false, "A", null, 8, null), new OptionCircleButtonDisplayModel("B", false, "B", null, 8, null), new OptionCircleButtonDisplayModel("C", false, "C", null, 8, null), new OptionCircleButtonDisplayModel("4", false, "4", null, 8, null), new OptionCircleButtonDisplayModel("5", false, "5", null, 8, null), new OptionCircleButtonDisplayModel("6", false, "6", null, 8, null), new OptionCircleButtonDisplayModel("D", false, "D", null, 8, null), new OptionCircleButtonDisplayModel("E", false, "E", null, 8, null), new OptionCircleButtonDisplayModel("F", false, "F", null, 8, null)}), 2, null);
            Modifier.a aVar = Modifier.a;
            Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
            u2.d0 d0VarA = b0.a(i.a.k(), e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            j3.a(g3.r(aVar, u3.h.h(100)), composerD, 6);
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: em.a
                    public final Object invoke(Object obj) {
                        return SelectorRowKt.PreviewOptionSelectorRow$lambda$0$0$0((String) obj);
                    }
                };
                composerD.I(objO);
            }
            OptionSelectorRow(aVar, circleOptionSelectorRowComposeDisplayModel, (Function1) objO, composerD, 390, 0);
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: em.b
                public final Object invoke(Object obj, Object obj2) {
                    return SelectorRowKt.PreviewOptionSelectorRow$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOptionSelectorRow$lambda$0$0$0(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        LogInstrumentation.d("OptionCircleButton", "OptionSelectorRow: clicked id " + str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOptionSelectorRow$lambda$1(int i, Composer composer, int i2) {
        PreviewOptionSelectorRow(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
