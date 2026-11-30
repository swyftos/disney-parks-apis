package gk0;

import android.content.Context;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.k7;
import g1.r0;
import g1.s0;
import g1.t0;
import g1.u7;
import g1.z0;
import g3.z2;
import i2.C0108v;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import u2.d0;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\u000b\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aS\u0010\u000e\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "optionItems", "selectedOptionItem", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "Li2/d;", "icon", "Lkotlin/Function1;", "", "onItemSelected", "f", "(Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Li2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "selectedOptionItems", "g", "(Ljava/util/List;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Li2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "", "isSelected", "Landroidx/compose/ui/graphics/i0;", "m", "(ZLandroidx/compose/runtime/Composer;I)J", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormOptionPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormOptionPicker.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormOptionPickerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,122:1\n1#2:123\n87#3:124\n85#3,8:125\n94#3:222\n87#3:223\n84#3,9:224\n94#3:263\n87#3,6:264\n94#3:300\n80#4,6:133\n87#4,3:148\n90#4,2:157\n80#4,6:174\n87#4,3:189\n90#4,2:198\n94#4:215\n94#4:221\n80#4,6:233\n87#4,3:248\n90#4,2:257\n94#4:262\n80#4,6:270\n87#4,3:285\n90#4,2:294\n94#4:299\n391#5,9:139\n400#5:159\n391#5,9:180\n400#5:200\n401#5,2:213\n401#5,2:219\n391#5,9:239\n400#5,3:259\n391#5,9:276\n400#5,3:296\n4360#6,6:151\n4360#6,6:192\n4360#6,6:251\n4360#6,6:288\n32#7:160\n33#7:217\n1761#8,3:161\n99#9:164\n96#9,9:165\n106#9:216\n1282#10,6:201\n1282#10,6:207\n75#11:218\n*S KotlinDebug\n*F\n+ 1 FormOptionPicker.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormOptionPickerKt\n*L\n63#1:124\n63#1:125,8\n63#1:222\n78#1:223\n78#1:224,9\n78#1:263\n88#1:264,6\n88#1:300\n63#1:133,6\n63#1:148,3\n63#1:157,2\n66#1:174,6\n66#1:189,3\n66#1:198,2\n66#1:215\n63#1:221\n78#1:233,6\n78#1:248,3\n78#1:257,2\n78#1:262\n88#1:270,6\n88#1:285,3\n88#1:294,2\n88#1:299\n63#1:139,9\n63#1:159\n66#1:180,9\n66#1:200\n66#1:213,2\n63#1:219,2\n78#1:239,9\n78#1:259,3\n88#1:276,9\n88#1:296,3\n63#1:151,6\n66#1:192,6\n78#1:251,6\n88#1:288,6\n64#1:160\n64#1:217\n65#1:161,3\n66#1:164\n66#1:165,9\n66#1:216\n72#1:201,6\n73#1:207,6\n111#1:218\n*E\n"})
public final class n {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void f(final List<OptionItem.TypedOptionItem.TitleOptionItem> list, final OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, final Input.ValidationError validationError, i2.d dVar, final Function1<? super OptionItem.TypedOptionItem.TitleOptionItem, Unit> function1, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        i2.d dVarI;
        final i2.d dVar2;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(function1, "onItemSelected");
        Composer composerD = composer.D(1087993904);
        if ((i & 6) == 0) {
            i3 = (composerD.R(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(titleOptionItem) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(validationError) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                dVarI = dVar;
                int i4 = composerD.R(dVar) ? 2048 : 1024;
                i3 |= i4;
            } else {
                dVarI = dVar;
            }
            i3 |= i4;
        } else {
            dVarI = dVar;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(function1) ? 16384 : 8192;
        }
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                dVarI = pk0.k.k(u7.a, composerD, u7.b).i(composerD, 0);
                i3 &= -7169;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1087993904, i3, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormOptionPicker (FormOptionPicker.kt:44)");
            }
            if (titleOptionItem == null || (listEmptyList = CollectionsKt.listOf(titleOptionItem)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            i2.d dVar3 = dVarI;
            g(list, listEmptyList, validationError, dVar3, function1, composerD, i3 & 65422, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            dVar2 = dVar3;
        } else {
            composerD.r();
            dVar2 = dVarI;
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gk0.i
                public final Object invoke(Object obj, Object obj2) {
                    return n.h(list, titleOptionItem, validationError, dVar2, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(final List<OptionItem.TypedOptionItem.TitleOptionItem> list, final List<OptionItem.TypedOptionItem.TitleOptionItem> list2, final Input.ValidationError validationError, i2.d dVar, final Function1<? super OptionItem.TypedOptionItem.TitleOptionItem, Unit> function1, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        i2.d dVarI;
        Composer composer2;
        final i2.d dVar2;
        String strA;
        final boolean z;
        List<OptionItem.TypedOptionItem.TitleOptionItem> list3 = list2;
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(list3, "selectedOptionItems");
        Intrinsics.checkNotNullParameter(function1, "onItemSelected");
        Composer composerD = composer.D(-2044973884);
        if ((i & 6) == 0) {
            i3 = (composerD.R(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.R(list3) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerD.R(validationError) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                dVarI = dVar;
                int i4 = composerD.R(dVarI) ? 2048 : 1024;
                i3 |= i4;
            } else {
                dVarI = dVar;
            }
            i3 |= i4;
        } else {
            dVarI = dVar;
        }
        if ((i & 24576) == 0) {
            i3 |= composerD.R(function1) ? 16384 : 8192;
        }
        int i5 = 1;
        if (composerD.g((i3 & 9363) != 9362, i3 & 1)) {
            composerD.S();
            if ((i & 1) != 0 && !composerD.s()) {
                composerD.r();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                dVarI = pk0.k.k(u7.a, composerD, u7.b).i(composerD, 0);
                i3 &= -7169;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-2044973884, i3, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormOptionPicker (FormOptionPicker.kt:61)");
            }
            Modifier modifierB = m0.b.b(Modifier.a);
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.r(pk0.a.c.a.e()), y1.e.a.k(), composerD, 6);
            int iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierB);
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
            composerD.v(-1610048946);
            Iterator<OptionItem.TypedOptionItem.TitleOptionItem> it = list.iterator();
            while (it.hasNext()) {
                final OptionItem.TypedOptionItem.TitleOptionItem next = it.next();
                List<OptionItem.TypedOptionItem.TitleOptionItem> list4 = list3;
                if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                    Iterator<T> it2 = list4.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z = 0;
                            break;
                        } else if (Intrinsics.areEqual(((OptionItem.TypedOptionItem.TitleOptionItem) it2.next()).getOptionId(), next.getOptionId())) {
                            z = i5;
                            break;
                        }
                    }
                } else {
                    z = 0;
                    break;
                }
                Modifier.a aVar2 = Modifier.a;
                Modifier modifierH = g3.h(aVar2, 0.0f, i5, (Object) null);
                d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.a.j(), y1.e.a.l(), composerD, 0);
                int iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierH);
                w2.g.a aVar3 = w2.g.y0;
                Iterator<OptionItem.TypedOptionItem.TitleOptionItem> it3 = it;
                Function0 function0A2 = aVar3.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                f3 f3Var = f3.a;
                Modifier modifierN = o2.n(g3.h(aVar2, 0.0f, 1, (Object) null), pk0.a.a.a());
                boolean zW = composerD.w(z);
                Object objO = composerD.O();
                if (zW || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: gk0.j
                        public final Object invoke(Object obj) {
                            return n.i(z, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = d3.u.f(modifierN, false, (Function1) objO, 1, (Object) null);
                n0.g gVarD = n0.h.d(pk0.a.d.a.b());
                androidx.compose.foundation.t tVarA = androidx.compose.foundation.u.a(pk0.a.f.a.a(), m(z, composerD, 0));
                int i6 = i3;
                final boolean z2 = z;
                final i2.d dVar3 = dVarI;
                Composer composer3 = composerD;
                r0 r0VarU = s0.a.u(pk0.k.j(u7.a, composerD, u7.b).getForm().getFormOptionButtonBackground(), 0L, 0L, 0L, composer3, s0.r << 12, 14);
                boolean zR = composer3.R(next) | ((i6 & 57344) == 16384);
                Object objO2 = composer3.O();
                if (zR || objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: gk0.k
                        public final Object invoke() {
                            return n.j(function1, next);
                        }
                    };
                    composer3.I(objO2);
                }
                z0.k((Function0) objO2, modifierF, false, gVarD, r0VarU, (t0) null, tVarA, (r2) null, (e0.m) null, s1.v.e(1374812879, true, new Function3() { // from class: gk0.l
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return n.k(next, z2, dVar3, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54), composer3, 805306368, 420);
                composer3.l();
                list3 = list2;
                dVarI = dVar3;
                composerD = composer3;
                it = it3;
                i3 = i6;
                i5 = 1;
            }
            Composer composer4 = composerD;
            dVar2 = dVarI;
            composer4.t();
            if (validationError == null) {
                composer4.v(1630361938);
                composer4.t();
                strA = null;
            } else {
                composer4.v(-1609975665);
                strA = hk0.a.a(validationError, (Context) composer4.p(AndroidCompositionLocals_androidKt.g()));
                composer4.t();
            }
            if (strA == null) {
                composer4.v(1630411011);
                composer4.t();
                composer2 = composer4;
            } else {
                composer4.v(1630411012);
                composer2 = composer4;
                af.g(strA, (Modifier) null, pk0.k.j(u7.a, composer4, u7.b).getForm().getFormOptionTextError(), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer2, 0, 0, 262138);
                Unit unit = Unit.INSTANCE;
                composer2.t();
            }
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
            dVar2 = dVarI;
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: gk0.m
                public final Object invoke(Object obj, Object obj2) {
                    return n.l(list, list2, validationError, dVar2, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(List list, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, Input.ValidationError validationError, i2.d dVar, Function1 function1, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        f(list, titleOptionItem, validationError, dVar, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(boolean z, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.n0(f0Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function1 function1, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
        function1.invoke(titleOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, boolean z, i2.d dVar, e3 e3Var, Composer composer, int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(e3Var, "$this$OutlinedButton");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(e3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1374812879, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormOptionPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormOptionPicker.kt:77)");
            }
            Modifier.a aVar = Modifier.a;
            Modifier modifierN = o2.n(aVar, pk0.a.c.a.b());
            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
            y1.e.a aVar2 = y1.e.a;
            d0 d0VarA = b0.a(mVarK, aVar2.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierN);
            w2.g.a aVar3 = w2.g.y0;
            Function0 function0A = aVar3.a();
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
            q3.b(composerA, d0VarA, aVar3.e());
            q3.b(composerA, c0VarI, aVar3.g());
            Function2 function2B = aVar3.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar3.f());
            f0 f0Var = f0.a;
            int iF = r3.j.b.f();
            String title = titleOptionItem.getTitleItem().getTitle();
            u7 u7Var = u7.a;
            int i3 = u7.b;
            af.g(title, (Modifier) null, pk0.k.j(u7Var, composer, i3).getForm().getFormOptionButtonText(), (i3) null, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iF), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 261114);
            composer.l();
            j3.a(e3.c(e3Var, aVar, 1.0f, false, 2, (Object) null), composer, 0);
            Modifier modifierH = g3.h(g3.d(aVar, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            d0 d0VarA2 = b0.a(iVar.k(), aVar2.j(), composer, 54);
            int iHashCode2 = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI2 = composer.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composer, modifierH);
            Function0 function0A2 = aVar3.a();
            if (composer.E() == null) {
                k1.g.d();
            }
            composer.n();
            if (composer.C()) {
                composer.V(function0A2);
            } else {
                composer.j();
            }
            Composer composerA2 = q3.a(composer);
            q3.b(composerA2, d0VarA2, aVar3.e());
            q3.b(composerA2, c0VarI2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar3.f());
            if (z) {
                composer.v(-647390643);
                String strA = b3.h.a(kj0.h.m, composer, 0);
                long jB = C0108v.b(pk0.k.j(u7Var, composer, i3).getForm().getFormOptionButtonIcon(), dVar);
                pk0.a.b bVar = pk0.a.b.a;
                composer2 = composer;
                k7.d(dVar, strA, g3.i(g3.w(aVar, bVar.b()), bVar.b()), jB, composer2, 384, 0);
            } else {
                composer2 = composer;
                composer2.v(-652062746);
            }
            composer2.t();
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit l(List list, List list2, Input.ValidationError validationError, i2.d dVar, Function1 function1, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        g(list, list2, validationError, dVar, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final long m(boolean z, Composer composer, int i) throws NoWhenBranchMatchedException {
        long formOptionButtonBorder;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(432403856, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.getSelectionColor (FormOptionPicker.kt:117)");
        }
        if (z) {
            composer.v(-1071718450);
            formOptionButtonBorder = pk0.k.j(u7.a, composer, u7.b).getForm().getFormOptionButtonBorderSelected();
            composer.t();
        } else {
            if (z) {
                composer.v(-1071720360);
                composer.t();
                throw new NoWhenBranchMatchedException();
            }
            composer.v(-1071716026);
            formOptionButtonBorder = pk0.k.j(u7.a, composer, u7.b).getForm().getFormOptionButtonBorder();
            composer.t();
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return formOptionButtonBorder;
    }
}
