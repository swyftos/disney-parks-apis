package qj0;

import android.content.Context;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.form.input.Input;
import com.salesforce.android.smi.network.data.domain.conversationEntry.entryPayload.message.component.optionItem.OptionItem;
import i1.jg;
import i1.p7;
import i1.q0;
import i1.r0;
import i1.s0;
import i1.y0;
import i1.z7;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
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
import l2.C0120v;
import n1.b3;
import n1.i0;
import n1.w3;
import n1.z4;
import n3.e0;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aO\u0010\u000b\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aS\u0010\u000e\u001a\u00020\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;", "optionItems", "selectedOptionItem", "Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;", "validationError", "Ll2/d;", "icon", "Lkotlin/Function1;", "", "onItemSelected", "f", "(Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/optionItem/OptionItem$TypedOptionItem$TitleOptionItem;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Ll2/d;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "selectedOptionItems", "g", "(Ljava/util/List;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/conversationEntry/entryPayload/message/component/form/input/Input$ValidationError;Ll2/d;Lkotlin/jvm/functions/Function1;Ln1/m;II)V", "", "isSelected", "Landroidx/compose/ui/graphics/i0;", "m", "(ZLn1/m;I)J", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormOptionPicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormOptionPicker.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormOptionPickerKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 11 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,122:1\n1#2:123\n87#3:124\n85#3,8:125\n94#3:222\n87#3:223\n84#3,9:224\n94#3:263\n87#3,6:264\n94#3:300\n80#4,6:133\n87#4,3:148\n90#4,2:157\n80#4,6:174\n87#4,3:189\n90#4,2:198\n94#4:215\n94#4:221\n80#4,6:233\n87#4,3:248\n90#4,2:257\n94#4:262\n80#4,6:270\n87#4,3:285\n90#4,2:294\n94#4:299\n391#5,9:139\n400#5:159\n391#5,9:180\n400#5:200\n401#5,2:213\n401#5,2:219\n391#5,9:239\n400#5,3:259\n391#5,9:276\n400#5,3:296\n4360#6,6:151\n4360#6,6:192\n4360#6,6:251\n4360#6,6:288\n32#7:160\n33#7:217\n1761#8,3:161\n99#9:164\n96#9,9:165\n106#9:216\n1282#10,6:201\n1282#10,6:207\n75#11:218\n*S KotlinDebug\n*F\n+ 1 FormOptionPicker.kt\ncom/salesforce/android/smi/ui/internal/screens/form/components/inputs/FormOptionPickerKt\n*L\n63#1:124\n63#1:125,8\n63#1:222\n78#1:223\n78#1:224,9\n78#1:263\n88#1:264,6\n88#1:300\n63#1:133,6\n63#1:148,3\n63#1:157,2\n66#1:174,6\n66#1:189,3\n66#1:198,2\n66#1:215\n63#1:221\n78#1:233,6\n78#1:248,3\n78#1:257,2\n78#1:262\n88#1:270,6\n88#1:285,3\n88#1:294,2\n88#1:299\n63#1:139,9\n63#1:159\n66#1:180,9\n66#1:200\n66#1:213,2\n63#1:219,2\n78#1:239,9\n78#1:259,3\n88#1:276,9\n88#1:296,3\n63#1:151,6\n66#1:192,6\n78#1:251,6\n88#1:288,6\n64#1:160\n64#1:217\n65#1:161,3\n66#1:164\n66#1:165,9\n66#1:216\n72#1:201,6\n73#1:207,6\n111#1:218\n*E\n"})
public final class n {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void f(@NotNull final List<OptionItem.TypedOptionItem.TitleOptionItem> list, @Nullable final OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, @Nullable final Input.ValidationError validationError, @Nullable l2.d dVar, @NotNull final Function1<? super OptionItem.TypedOptionItem.TitleOptionItem, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        l2.d dVarI;
        final l2.d dVar2;
        List listEmptyList;
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(function1, "onItemSelected");
        n1.m mVarA = mVar.A(1087993904);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(titleOptionItem) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(validationError) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                dVarI = dVar;
                int i4 = mVarA.P(dVar) ? NewHope.SENDB_BYTES : 1024;
                i3 |= i4;
            } else {
                dVarI = dVar;
            }
            i3 |= i4;
        } else {
            dVarI = dVar;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function1) ? 16384 : 8192;
        }
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                dVarI = zj0.k.k(z7.a, mVarA, z7.b).i(mVarA, 0);
                i3 &= -7169;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(1087993904, i3, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormOptionPicker (FormOptionPicker.kt:44)");
            }
            if (titleOptionItem == null || (listEmptyList = CollectionsKt.listOf(titleOptionItem)) == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            l2.d dVar3 = dVarI;
            g(list, listEmptyList, validationError, dVar3, function1, mVarA, i3 & 65422, 0);
            if (n1.w.P()) {
                n1.w.X();
            }
            dVar2 = dVar3;
        } else {
            mVarA.n();
            dVar2 = dVarI;
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qj0.i
                public final Object invoke(Object obj, Object obj2) {
                    return n.h(list, titleOptionItem, validationError, dVar2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(@NotNull final List<OptionItem.TypedOptionItem.TitleOptionItem> list, @NotNull final List<OptionItem.TypedOptionItem.TitleOptionItem> list2, @Nullable final Input.ValidationError validationError, @Nullable l2.d dVar, @NotNull final Function1<? super OptionItem.TypedOptionItem.TitleOptionItem, Unit> function1, @Nullable n1.m mVar, final int i, final int i2) throws NoWhenBranchMatchedException {
        int i3;
        l2.d dVarI;
        n1.m mVar2;
        final l2.d dVar2;
        String strA;
        final boolean z;
        List<OptionItem.TypedOptionItem.TitleOptionItem> list3 = list2;
        Intrinsics.checkNotNullParameter(list, "optionItems");
        Intrinsics.checkNotNullParameter(list3, "selectedOptionItems");
        Intrinsics.checkNotNullParameter(function1, "onItemSelected");
        n1.m mVarA = mVar.A(-2044973884);
        if ((i & 6) == 0) {
            i3 = (mVarA.P(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(list3) ? 32 : 16;
        }
        if ((i & KyberEngine.KyberPolyBytes) == 0) {
            i3 |= mVarA.P(validationError) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                dVarI = dVar;
                int i4 = mVarA.P(dVarI) ? NewHope.SENDB_BYTES : 1024;
                i3 |= i4;
            } else {
                dVarI = dVar;
            }
            i3 |= i4;
        } else {
            dVarI = dVar;
        }
        if ((i & 24576) == 0) {
            i3 |= mVarA.P(function1) ? 16384 : 8192;
        }
        int i5 = 1;
        if (mVarA.e((i3 & 9363) != 9362, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0 && !mVarA.p()) {
                mVarA.n();
                if ((i2 & 8) != 0) {
                    i3 &= -7169;
                }
            } else if ((i2 & 8) != 0) {
                dVarI = zj0.k.k(z7.a, mVarA, z7.b).i(mVarA, 0);
                i3 &= -7169;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-2044973884, i3, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormOptionPicker (FormOptionPicker.kt:61)");
            }
            androidx.compose.ui.e eVarB = n0.b.b(androidx.compose.ui.e.a);
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.r(zj0.a.c.a.e()), b2.e.a.k(), mVarA, 6);
            int iHashCode = Long.hashCode(n1.h.b(mVarA, 0));
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarB);
            z2.g.a aVar = z2.g.k0;
            Function0 function0A = aVar.a();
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
            z4.b(mVarA2, d0VarA, aVar.e());
            z4.b(mVarA2, i0VarF, aVar.g());
            Function2 function2B = aVar.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode))) {
                mVarA2.G(Integer.valueOf(iHashCode));
                mVarA2.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA2, eVarE, aVar.f());
            g0 g0Var = g0.a;
            mVarA.s(-1610048946);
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
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH = i3.h(aVar2, 0.0f, i5, (Object) null);
                d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.l(), mVarA, 0);
                int iHashCode2 = Long.hashCode(n1.h.b(mVarA, 0));
                i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarH);
                z2.g.a aVar3 = z2.g.k0;
                Iterator<OptionItem.TypedOptionItem.TitleOptionItem> it3 = it;
                Function0 function0A2 = aVar3.a();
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
                z4.b(mVarA3, d0VarB, aVar3.e());
                z4.b(mVarA3, i0VarF2, aVar3.g());
                Function2 function2B2 = aVar3.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                    mVarA3.G(Integer.valueOf(iHashCode2));
                    mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA3, eVarE2, aVar3.f());
                g3 g3Var = g3.a;
                androidx.compose.ui.e eVarN = p2.n(i3.h(aVar2, 0.0f, 1, (Object) null), zj0.a.a.a());
                boolean zT = mVarA.t(z);
                Object objN = mVarA.N();
                if (zT || objN == n1.m.a.a()) {
                    objN = new Function1() { // from class: qj0.j
                        public final Object invoke(Object obj) {
                            return n.i(z, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN);
                }
                androidx.compose.ui.e eVarF = g3.u.f(eVarN, false, (Function1) objN, 1, (Object) null);
                o0.g gVarD = o0.h.d(zj0.a.d.a.b());
                androidx.compose.foundation.t tVarA = androidx.compose.foundation.u.a(zj0.a.f.a.a(), m(z, mVarA, 0));
                int i6 = i3;
                final boolean z2 = z;
                final l2.d dVar3 = dVarI;
                n1.m mVar3 = mVarA;
                q0 q0VarU = r0.a.u(zj0.k.j(z7.a, mVarA, z7.b).getForm().getFormOptionButtonBackground(), 0L, 0L, 0L, mVar3, r0.r << 12, 14);
                boolean zP = mVar3.P(next) | ((i6 & 57344) == 16384);
                Object objN2 = mVar3.N();
                if (zP || objN2 == n1.m.a.a()) {
                    objN2 = new Function0() { // from class: qj0.k
                        public final Object invoke() {
                            return n.j(function1, next);
                        }
                    };
                    mVar3.G(objN2);
                }
                y0.k((Function0) objN2, eVarF, false, gVarD, q0VarU, (s0) null, tVarA, (s2) null, (f0.m) null, v1.v.e(1374812879, true, new Function3() { // from class: qj0.l
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return n.k(next, z2, dVar3, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVar3, 54), mVar3, 805306368, 420);
                mVar3.i();
                list3 = list2;
                dVarI = dVar3;
                mVarA = mVar3;
                it = it3;
                i3 = i6;
                i5 = 1;
            }
            n1.m mVar4 = mVarA;
            dVar2 = dVarI;
            mVar4.q();
            if (validationError == null) {
                mVar4.s(1630361938);
                mVar4.q();
                strA = null;
            } else {
                mVar4.s(-1609975665);
                strA = rj0.a.a(validationError, (Context) mVar4.l(AndroidCompositionLocals_androidKt.g()));
                mVar4.q();
            }
            if (strA == null) {
                mVar4.s(1630411011);
                mVar4.q();
                mVar2 = mVar4;
            } else {
                mVar4.s(1630411012);
                mVar2 = mVar4;
                jg.j(strA, (androidx.compose.ui.e) null, zj0.k.j(z7.a, mVar4, z7.b).getForm().getFormOptionTextError(), (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar2, 0, 0, 262138);
                Unit unit = Unit.INSTANCE;
                mVar2.q();
            }
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
            dVar2 = dVarI;
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: qj0.m
                public final Object invoke(Object obj, Object obj2) {
                    return n.l(list, list2, validationError, dVar2, function1, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit h(List list, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, Input.ValidationError validationError, l2.d dVar, Function1 function1, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        f(list, titleOptionItem, validationError, dVar, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(boolean z, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.r0(g0Var, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function1 function1, OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem) {
        function1.invoke(titleOptionItem);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(OptionItem.TypedOptionItem.TitleOptionItem titleOptionItem, boolean z, l2.d dVar, f3 f3Var, n1.m mVar, int i) {
        int i2;
        n1.m mVar2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$OutlinedButton");
        if ((i & 6) == 0) {
            i2 = i | (mVar.changed(f3Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1374812879, i2, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.FormOptionPicker.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormOptionPicker.kt:77)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarN = p2.n(aVar, zj0.a.c.a.b());
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            d0 d0VarA = c0.a(mVarK, aVar2.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarN);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            g0 g0Var = g0.a;
            int iF = u3.j.b.f();
            String title = titleOptionItem.getTitleItem().getTitle();
            z7 z7Var = z7.a;
            int i3 = z7.b;
            jg.j(title, (androidx.compose.ui.e) null, zj0.k.j(z7Var, mVar, i3).getForm().getFormOptionButtonText(), (p0.i3) null, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iF), 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVar, 0, 0, 261114);
            mVar.i();
            l3.a(f3.d(f3Var, aVar, 1.0f, false, 2, (Object) null), mVar, 0);
            androidx.compose.ui.e eVarH = i3.h(i3.d(aVar, 0.0f, 1, (Object) null), 0.0f, 1, (Object) null);
            d0 d0VarA2 = c0.a(jVar.k(), aVar2.j(), mVar, 54);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF2 = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, eVarH);
            Function0 function0A2 = aVar3.a();
            if (mVar.B() == null) {
                n1.h.d();
            }
            mVar.k();
            if (mVar.z()) {
                mVar.T(function0A2);
            } else {
                mVar.g();
            }
            n1.m mVarA2 = z4.a(mVar);
            z4.b(mVarA2, d0VarA2, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            if (z) {
                mVar.s(-647390643);
                String strA = e3.h.a(ui0.h.m, mVar, 0);
                long jB = C0120v.b(zj0.k.j(z7Var, mVar, i3).getForm().getFormOptionButtonIcon(), dVar);
                zj0.a.b bVar = zj0.a.b.a;
                mVar2 = mVar;
                p7.d(dVar, strA, i3.i(i3.w(aVar, bVar.b()), bVar.b()), jB, mVar2, KyberEngine.KyberPolyBytes, 0);
            } else {
                mVar2 = mVar;
                mVar2.s(-652062746);
            }
            mVar2.q();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit l(List list, List list2, Input.ValidationError validationError, l2.d dVar, Function1 function1, int i, int i2, n1.m mVar, int i3) throws NoWhenBranchMatchedException {
        g(list, list2, validationError, dVar, function1, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final long m(boolean z, n1.m mVar, int i) throws NoWhenBranchMatchedException {
        long formOptionButtonBorder;
        if (n1.w.P()) {
            n1.w.Y(432403856, i, -1, "com.salesforce.android.smi.ui.internal.screens.form.components.inputs.getSelectionColor (FormOptionPicker.kt:117)");
        }
        if (z) {
            mVar.s(-1071718450);
            formOptionButtonBorder = zj0.k.j(z7.a, mVar, z7.b).getForm().getFormOptionButtonBorderSelected();
            mVar.q();
        } else {
            if (z) {
                mVar.s(-1071720360);
                mVar.q();
                throw new NoWhenBranchMatchedException();
            }
            mVar.s(-1071716026);
            formOptionButtonBorder = zj0.k.j(z7.a, mVar, z7.b).getForm().getFormOptionButtonBorder();
            mVar.q();
        }
        if (n1.w.P()) {
            n1.w.X();
        }
        return formOptionButtonBorder;
    }
}
