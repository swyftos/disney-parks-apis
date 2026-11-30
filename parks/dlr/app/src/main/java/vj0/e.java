package vj0;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import bk0.PreChatBranding;
import com.salesforce.android.smi.network.data.domain.prechat.FormField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatLabels;
import g3.g0;
import i1.i1;
import i1.j1;
import i1.jg;
import i1.p1;
import i1.z7;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;", "formField", "Landroidx/compose/ui/e;", "modifier", "", "displayValidationErrors", "readOnly", "isEditable", "", "e", "(Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;Landroidx/compose/ui/e;ZZZLn1/m;II)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "checkboxState", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormCheckbox.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/FormCheckboxKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,124:1\n1282#2,6:125\n1282#2,6:131\n1282#2,6:137\n1282#2,6:218\n1282#2,6:224\n87#3:143\n84#3,9:144\n94#3:237\n80#4,6:153\n87#4,3:168\n90#4,2:177\n80#4,6:191\n87#4,3:206\n90#4,2:215\n94#4:232\n94#4:236\n391#5,9:159\n400#5:179\n391#5,9:197\n400#5:217\n401#5,2:230\n401#5,2:234\n4360#6,6:171\n4360#6,6:209\n99#7:180\n95#7,10:181\n106#7:233\n85#8:238\n117#8,2:239\n85#8:241\n117#8,2:242\n*S KotlinDebug\n*F\n+ 1 FormCheckbox.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/FormCheckboxKt\n*L\n45#1:125,6\n48#1:131,6\n66#1:137,6\n79#1:218,6\n96#1:224,6\n62#1:143\n62#1:144,9\n62#1:237\n62#1:153,6\n62#1:168,3\n62#1:177,2\n70#1:191,6\n70#1:206,3\n70#1:215,2\n70#1:232\n62#1:236\n62#1:159,9\n62#1:179\n70#1:197,9\n70#1:217\n70#1:230,2\n62#1:234,2\n62#1:171,6\n70#1:209,6\n70#1:180\n70#1:181,10\n70#1:233\n45#1:238\n45#1:239,2\n48#1:241\n48#1:242,2\n*E\n"})
public final class e {
    /* JADX WARN: Code duplicated, block: B:101:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:105:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:107:0x01da  */
    /* JADX WARN: Code duplicated, block: B:110:0x021a  */
    /* JADX WARN: Code duplicated, block: B:113:0x0226  */
    /* JADX WARN: Code duplicated, block: B:114:0x022a  */
    /* JADX WARN: Code duplicated, block: B:117:0x0249  */
    /* JADX WARN: Code duplicated, block: B:119:0x0257  */
    /* JADX WARN: Code duplicated, block: B:122:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:123:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:126:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:127:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:130:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:132:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:137:0x0340  */
    /* JADX WARN: Code duplicated, block: B:139:0x0346  */
    /* JADX WARN: Code duplicated, block: B:142:0x038d  */
    /* JADX WARN: Code duplicated, block: B:143:0x0391  */
    /* JADX WARN: Code duplicated, block: B:145:0x0394  */
    /* JADX WARN: Code duplicated, block: B:151:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:154:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:156:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:159:0x03de  */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:88:0x0106  */
    /* JADX WARN: Code duplicated, block: B:91:0x0129  */
    /* JADX WARN: Code duplicated, block: B:92:0x0132  */
    /* JADX WARN: Code duplicated, block: B:95:0x0159  */
    /* JADX WARN: Code duplicated, block: B:98:0x019b  */
    public static final void e(@NotNull FormField formField, @Nullable androidx.compose.ui.e eVar, boolean z, boolean z2, boolean z3, @Nullable n1.m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        int i4;
        boolean z4;
        int i5;
        int i6;
        boolean z5;
        int i7;
        int i8;
        boolean z6;
        int i9;
        boolean z7;
        final androidx.compose.ui.e eVar3;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        boolean z14;
        int i11;
        Object objI;
        b2 b2Var;
        Object objN;
        n1.m.a aVar;
        final b2 b2Var2;
        String strA;
        final String strB;
        Object objN2;
        int i12;
        boolean z15;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        final boolean z16;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        boolean z17;
        boolean z18;
        boolean zChanged;
        final b2 b2Var3;
        Object obj;
        final boolean z19;
        PreChatField preChatField;
        boolean z20;
        boolean z21;
        PreChatField preChatField2;
        boolean zChanged2;
        Object objN3;
        PreChatField preChatField3;
        String strA2;
        PreChatLabels labels;
        final FormField formField2 = formField;
        Intrinsics.checkNotNullParameter(formField2, "formField");
        n1.m mVarA3 = mVar.A(-370587970);
        if ((i & 6) == 0) {
            i3 = (mVarA3.P(formField2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA3.changed(eVar2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & KyberEngine.KyberPolyBytes) == 0) {
                    z4 = z;
                    if (mVarA3.t(z4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        z5 = z2;
                        if (mVarA3.t(z5)) {
                            i7 = NewHope.SENDB_BYTES;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            z6 = z3;
                            if (mVarA3.t(z6)) {
                                i9 = 16384;
                            } else {
                                i9 = 8192;
                            }
                            i3 |= i9;
                        }
                        if ((i3 & 9363) != 9362) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (mVarA3.e(z7, i3 & 1)) {
                            if (i13 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i4 != 0) {
                                z11 = false;
                            } else {
                                z11 = z4;
                            }
                            if (i6 != 0) {
                                z12 = false;
                            } else {
                                z12 = z5;
                            }
                            if (i8 != 0) {
                                z13 = true;
                            } else {
                                z13 = z6;
                            }
                            if (n1.w.P()) {
                                n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                            }
                            z7 z7Var = z7.a;
                            int i14 = z7.b;
                            PreChatBranding preChat = zj0.k.j(z7Var, mVarA3, i14).getPreChat();
                            i10 = i3 & 896;
                            if (i10 == 256) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            Object objN4 = mVarA3.N();
                            if (!z14 || objN4 == n1.m.a.a()) {
                                i11 = 2;
                                objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                                mVarA3.G(objI);
                            } else {
                                objI = objN4;
                                i11 = 2;
                            }
                            b2Var = (b2) objI;
                            objN = mVarA3.N();
                            aVar = n1.m.a;
                            if (objN == aVar.a()) {
                                objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                                mVarA3.G(objN);
                            }
                            b2Var2 = (b2) objN;
                            if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                                strA = String.valueOf(h(b2Var2));
                            } else {
                                strA = l2.k.a(StringCompanionObject.INSTANCE);
                            }
                            formField2.setUserInput(strA);
                            int i15 = i3 & 14;
                            String strD = xj0.a.d(formField2, mVarA3, i15);
                            strB = xj0.a.b(formField2, mVarA3, i15);
                            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                            androidx.compose.ui.e eVarH = i3.h(aVar2, 0.0f, 1, (Object) null);
                            objN2 = mVarA3.N();
                            if (objN2 == aVar.a()) {
                                objN2 = new Function1() { // from class: vj0.a
                                    public final Object invoke(Object obj2) {
                                        return e.j((g0) obj2);
                                    }
                                };
                                mVarA3.G(objN2);
                            }
                            androidx.compose.ui.e eVarE = g3.u.e(eVarH, true, (Function1) objN2);
                            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                            b2.e.a aVar3 = b2.e.a;
                            i12 = i3;
                            z15 = z11;
                            d0 d0VarA = c0.a(mVarK, aVar3.k(), mVarA3, 0);
                            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                            i0 i0VarF = mVarA3.f();
                            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA3, eVarE);
                            z2.g.a aVar4 = z2.g.k0;
                            function0A = aVar4.a();
                            if (mVarA3.B() == null) {
                                n1.h.d();
                            }
                            mVarA3.k();
                            if (mVarA3.z()) {
                                mVarA3.T(function0A);
                            } else {
                                mVarA3.g();
                            }
                            mVarA = z4.a(mVarA3);
                            z16 = z13;
                            z4.b(mVarA, d0VarA, aVar4.e());
                            z4.b(mVarA, i0VarF, aVar4.g());
                            function2B = aVar4.b();
                            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                                mVarA.G(Integer.valueOf(iHashCode));
                                mVarA.c(Integer.valueOf(iHashCode), function2B);
                            }
                            z4.b(mVarA, eVarE2, aVar4.f());
                            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                            d0 d0VarB = c3.b(jVar.j(), aVar3.i(), mVarA3, 48);
                            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                            i0 i0VarF2 = mVarA3.f();
                            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA3, aVar2);
                            function0A2 = aVar4.a();
                            if (mVarA3.B() == null) {
                                n1.h.d();
                            }
                            mVarA3.k();
                            if (mVarA3.z()) {
                                mVarA3.T(function0A2);
                            } else {
                                mVarA3.g();
                            }
                            mVarA2 = z4.a(mVarA3);
                            z4.b(mVarA2, d0VarB, aVar4.e());
                            z4.b(mVarA2, i0VarF2, aVar4.g());
                            function2B2 = aVar4.b();
                            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                                mVarA2.G(Integer.valueOf(iHashCode2));
                                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                            }
                            z4.b(mVarA2, eVarE3, aVar4.f());
                            g3 g3Var = g3.a;
                            boolean zH = h(b2Var2);
                            i1 i1VarB = j1.a.b(preChat.getPrechatTextActive(), preChat.getPrechatBorder(), 0L, preChat.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                            int i16 = i12 >> 3;
                            androidx.compose.ui.e eVarC = l2.r.c(eVar4, mVarA3, i16 & 14);
                            boolean z22 = !z12;
                            if ((i12 & 57344) == 16384) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            boolean zP = mVarA3.P(formField2) | z17;
                            if (i10 == 256) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zChanged = zP | z18 | mVarA3.changed(b2Var);
                            Object objN5 = mVarA3.N();
                            if (!zChanged || objN5 == aVar.a()) {
                                b2Var3 = b2Var;
                                z19 = z15;
                                preChatField = null;
                                z20 = false;
                                obj = new Function1() { // from class: vj0.b
                                    public final Object invoke(Object obj2) {
                                        return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                z21 = z16;
                                formField2 = formField2;
                                mVarA3.G(obj);
                            } else {
                                b2Var3 = b2Var;
                                obj = objN5;
                                z19 = z15;
                                preChatField = null;
                                z20 = false;
                                z21 = z16;
                            }
                            preChatField2 = preChatField;
                            boolean z23 = z21;
                            boolean z24 = z19;
                            boolean z25 = z20;
                            p1.f(zH, (Function1) obj, eVarC, z22, i1VarB, (f0.m) null, mVarA3, 0, 32);
                            long prechatText = zj0.k.j(z7Var, mVarA3, i14).getPreChat().getPrechatText();
                            zChanged2 = mVarA3.changed(strB);
                            objN3 = mVarA3.N();
                            if (zChanged2 || objN3 == aVar.a()) {
                                objN3 = new Function1() { // from class: vj0.c
                                    public final Object invoke(Object obj2) {
                                        return e.l(strB, (g0) obj2);
                                    }
                                };
                                mVarA3.G(objN3);
                            }
                            jg.j(strD, g3.u.f(aVar2, z25, (Function1) objN3, 1, preChatField2), prechatText, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                            mVarA3.i();
                            PreChatErrorType preChatErrorTypeF = f(b2Var3);
                            if (formField2 instanceof PreChatField) {
                                preChatField3 = (PreChatField) formField2;
                            } else {
                                preChatField3 = preChatField2;
                            }
                            if (preChatField3 != null || (labels = preChatField3.getLabels()) == null || (strA2 = labels.getDisplay()) == null) {
                                strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                            }
                            w.c(null, z24, preChatErrorTypeF, strA2, 0L, 0L, mVarA3, i16 & 112, 49);
                            z8 = z24;
                            mVarA3 = mVarA3;
                            mVarA3.i();
                            if (n1.w.P()) {
                                n1.w.X();
                            }
                            z10 = z23;
                            z9 = z12;
                            eVar3 = eVar4;
                        } else {
                            mVarA3.n();
                            eVar3 = eVar2;
                            z8 = z4;
                            z9 = z5;
                            z10 = z6;
                        }
                        w3VarC = mVarA3.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: vj0.d
                                public final Object invoke(Object obj2, Object obj3) {
                                    return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                                }
                            });
                        }
                    }
                    i3 |= 24576;
                    z6 = z3;
                    if ((i3 & 9363) != 9362) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA3.e(z7, i3 & 1)) {
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i6 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i8 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                        }
                        z7 z7Var2 = z7.a;
                        int i17 = z7.b;
                        PreChatBranding preChat2 = zj0.k.j(z7Var2, mVarA3, i17).getPreChat();
                        i10 = i3 & 896;
                        if (i10 == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        Object objN6 = mVarA3.N();
                        if (z14) {
                            i11 = 2;
                            objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                            mVarA3.G(objI);
                        } else {
                            i11 = 2;
                            objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                            mVarA3.G(objI);
                        }
                        b2Var = (b2) objI;
                        objN = mVarA3.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                            mVarA3.G(objN);
                        }
                        b2Var2 = (b2) objN;
                        if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                            strA = String.valueOf(h(b2Var2));
                        } else {
                            strA = l2.k.a(StringCompanionObject.INSTANCE);
                        }
                        formField2.setUserInput(strA);
                        int i18 = i3 & 14;
                        String strD2 = xj0.a.d(formField2, mVarA3, i18);
                        strB = xj0.a.b(formField2, mVarA3, i18);
                        androidx.compose.ui.e.a aVar5 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarH2 = i3.h(aVar5, 0.0f, 1, (Object) null);
                        objN2 = mVarA3.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function1() { // from class: vj0.a
                                public final Object invoke(Object obj2) {
                                    return e.j((g0) obj2);
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        androidx.compose.ui.e eVarE4 = g3.u.e(eVarH2, true, (Function1) objN2);
                        androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
                        androidx.compose.foundation.layout.j.m mVarK2 = jVar2.k();
                        b2.e.a aVar6 = b2.e.a;
                        i12 = i3;
                        z15 = z11;
                        d0 d0VarA2 = c0.a(mVarK2, aVar6.k(), mVarA3, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF3 = mVarA3.f();
                        androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA3, eVarE4);
                        z2.g.a aVar7 = z2.g.k0;
                        function0A = aVar7.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z16 = z13;
                        z4.b(mVarA, d0VarA2, aVar7.e());
                        z4.b(mVarA, i0VarF3, aVar7.g());
                        function2B = aVar7.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE5, aVar7.f());
                        androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                        d0 d0VarB2 = c3.b(jVar2.j(), aVar6.i(), mVarA3, 48);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF4 = mVarA3.f();
                        androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVarA3, aVar5);
                        function0A2 = aVar7.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarB2, aVar7.e());
                        z4.b(mVarA2, i0VarF4, aVar7.g());
                        function2B2 = aVar7.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE6, aVar7.f());
                        g3 g3Var2 = g3.a;
                        boolean zH2 = h(b2Var2);
                        i1 i1VarB2 = j1.a.b(preChat2.getPrechatTextActive(), preChat2.getPrechatBorder(), 0L, preChat2.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                        int i19 = i12 >> 3;
                        androidx.compose.ui.e eVarC2 = l2.r.c(eVar4, mVarA3, i19 & 14);
                        boolean z26 = !z12;
                        if ((i12 & 57344) == 16384) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zP2 = mVarA3.P(formField2) | z17;
                        if (i10 == 256) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zChanged = zP2 | z18 | mVarA3.changed(b2Var);
                        Object objN7 = mVarA3.N();
                        if (zChanged) {
                            b2Var3 = b2Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: vj0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            mVarA3.G(obj);
                        } else {
                            b2Var3 = b2Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: vj0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            mVarA3.G(obj);
                        }
                        preChatField2 = preChatField;
                        boolean z27 = z21;
                        boolean z28 = z19;
                        boolean z29 = z20;
                        p1.f(zH2, (Function1) obj, eVarC2, z26, i1VarB2, (f0.m) null, mVarA3, 0, 32);
                        long prechatText2 = zj0.k.j(z7Var2, mVarA3, i17).getPreChat().getPrechatText();
                        zChanged2 = mVarA3.changed(strB);
                        objN3 = mVarA3.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: vj0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (g0) obj2);
                                }
                            };
                            mVarA3.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: vj0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (g0) obj2);
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        jg.j(strD2, g3.u.f(aVar5, z29, (Function1) objN3, 1, preChatField2), prechatText2, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                        mVarA3.i();
                        PreChatErrorType preChatErrorTypeF2 = f(b2Var3);
                        if (formField2 instanceof PreChatField) {
                            preChatField3 = (PreChatField) formField2;
                        } else {
                            preChatField3 = preChatField2;
                        }
                        if (preChatField3 != null) {
                            strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                        } else {
                            strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                        }
                        w.c(null, z28, preChatErrorTypeF2, strA2, 0L, 0L, mVarA3, i19 & 112, 49);
                        z8 = z28;
                        mVarA3 = mVarA3;
                        mVarA3.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        z10 = z27;
                        z9 = z12;
                        eVar3 = eVar4;
                    } else {
                        mVarA3.n();
                        eVar3 = eVar2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    }
                    w3VarC = mVarA3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: vj0.d
                            public final Object invoke(Object obj2, Object obj3) {
                                return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i3 |= 3072;
                z5 = z2;
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z6 = z3;
                        if (mVarA3.t(z6)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA3.e(z7, i3 & 1)) {
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i6 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i8 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                        }
                        z7 z7Var3 = z7.a;
                        int i110 = z7.b;
                        PreChatBranding preChat3 = zj0.k.j(z7Var3, mVarA3, i110).getPreChat();
                        i10 = i3 & 896;
                        if (i10 == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        Object objN8 = mVarA3.N();
                        if (z14) {
                            i11 = 2;
                            objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                            mVarA3.G(objI);
                        } else {
                            i11 = 2;
                            objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                            mVarA3.G(objI);
                        }
                        b2Var = (b2) objI;
                        objN = mVarA3.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                            mVarA3.G(objN);
                        }
                        b2Var2 = (b2) objN;
                        if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                            strA = String.valueOf(h(b2Var2));
                        } else {
                            strA = l2.k.a(StringCompanionObject.INSTANCE);
                        }
                        formField2.setUserInput(strA);
                        int i111 = i3 & 14;
                        String strD3 = xj0.a.d(formField2, mVarA3, i111);
                        strB = xj0.a.b(formField2, mVarA3, i111);
                        androidx.compose.ui.e.a aVar8 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarH3 = i3.h(aVar8, 0.0f, 1, (Object) null);
                        objN2 = mVarA3.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function1() { // from class: vj0.a
                                public final Object invoke(Object obj2) {
                                    return e.j((g0) obj2);
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        androidx.compose.ui.e eVarE7 = g3.u.e(eVarH3, true, (Function1) objN2);
                        androidx.compose.foundation.layout.j jVar3 = androidx.compose.foundation.layout.j.a;
                        androidx.compose.foundation.layout.j.m mVarK3 = jVar3.k();
                        b2.e.a aVar9 = b2.e.a;
                        i12 = i3;
                        z15 = z11;
                        d0 d0VarA3 = c0.a(mVarK3, aVar9.k(), mVarA3, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF5 = mVarA3.f();
                        androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA3, eVarE7);
                        z2.g.a aVar10 = z2.g.k0;
                        function0A = aVar10.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z16 = z13;
                        z4.b(mVarA, d0VarA3, aVar10.e());
                        z4.b(mVarA, i0VarF5, aVar10.g());
                        function2B = aVar10.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE8, aVar10.f());
                        androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                        d0 d0VarB3 = c3.b(jVar3.j(), aVar9.i(), mVarA3, 48);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF6 = mVarA3.f();
                        androidx.compose.ui.e eVarE9 = androidx.compose.ui.c.e(mVarA3, aVar8);
                        function0A2 = aVar10.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarB3, aVar10.e());
                        z4.b(mVarA2, i0VarF6, aVar10.g());
                        function2B2 = aVar10.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE9, aVar10.f());
                        g3 g3Var3 = g3.a;
                        boolean zH3 = h(b2Var2);
                        i1 i1VarB3 = j1.a.b(preChat3.getPrechatTextActive(), preChat3.getPrechatBorder(), 0L, preChat3.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                        int i112 = i12 >> 3;
                        androidx.compose.ui.e eVarC3 = l2.r.c(eVar4, mVarA3, i112 & 14);
                        boolean z210 = !z12;
                        if ((i12 & 57344) == 16384) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zP3 = mVarA3.P(formField2) | z17;
                        if (i10 == 256) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zChanged = zP3 | z18 | mVarA3.changed(b2Var);
                        Object objN9 = mVarA3.N();
                        if (zChanged) {
                            b2Var3 = b2Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: vj0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            mVarA3.G(obj);
                        } else {
                            b2Var3 = b2Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: vj0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            mVarA3.G(obj);
                        }
                        preChatField2 = preChatField;
                        boolean z211 = z21;
                        boolean z212 = z19;
                        boolean z213 = z20;
                        p1.f(zH3, (Function1) obj, eVarC3, z210, i1VarB3, (f0.m) null, mVarA3, 0, 32);
                        long prechatText3 = zj0.k.j(z7Var3, mVarA3, i110).getPreChat().getPrechatText();
                        zChanged2 = mVarA3.changed(strB);
                        objN3 = mVarA3.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: vj0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (g0) obj2);
                                }
                            };
                            mVarA3.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: vj0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (g0) obj2);
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        jg.j(strD3, g3.u.f(aVar8, z213, (Function1) objN3, 1, preChatField2), prechatText3, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                        mVarA3.i();
                        PreChatErrorType preChatErrorTypeF3 = f(b2Var3);
                        if (formField2 instanceof PreChatField) {
                            preChatField3 = (PreChatField) formField2;
                        } else {
                            preChatField3 = preChatField2;
                        }
                        if (preChatField3 != null) {
                            strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                        } else {
                            strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                        }
                        w.c(null, z212, preChatErrorTypeF3, strA2, 0L, 0L, mVarA3, i112 & 112, 49);
                        z8 = z212;
                        mVarA3 = mVarA3;
                        mVarA3.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        z10 = z211;
                        z9 = z12;
                        eVar3 = eVar4;
                    } else {
                        mVarA3.n();
                        eVar3 = eVar2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    }
                    w3VarC = mVarA3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: vj0.d
                            public final Object invoke(Object obj2, Object obj3) {
                                return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z6 = z3;
                if ((i3 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA3.e(z7, i3 & 1)) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i6 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i8 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    z7 z7Var4 = z7.a;
                    int i113 = z7.b;
                    PreChatBranding preChat4 = zj0.k.j(z7Var4, mVarA3, i113).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objN10 = mVarA3.N();
                    if (z14) {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    } else {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    }
                    b2Var = (b2) objI;
                    objN = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                        mVarA3.G(objN);
                    }
                    b2Var2 = (b2) objN;
                    if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                        strA = String.valueOf(h(b2Var2));
                    } else {
                        strA = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i114 = i3 & 14;
                    String strD4 = xj0.a.d(formField2, mVarA3, i114);
                    strB = xj0.a.b(formField2, mVarA3, i114);
                    androidx.compose.ui.e.a aVar11 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH4 = i3.h(aVar11, 0.0f, 1, (Object) null);
                    objN2 = mVarA3.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: vj0.a
                            public final Object invoke(Object obj2) {
                                return e.j((g0) obj2);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    androidx.compose.ui.e eVarE10 = g3.u.e(eVarH4, true, (Function1) objN2);
                    androidx.compose.foundation.layout.j jVar4 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK4 = jVar4.k();
                    b2.e.a aVar12 = b2.e.a;
                    i12 = i3;
                    z15 = z11;
                    d0 d0VarA4 = c0.a(mVarK4, aVar12.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF7 = mVarA3.f();
                    androidx.compose.ui.e eVarE11 = androidx.compose.ui.c.e(mVarA3, eVarE10);
                    z2.g.a aVar13 = z2.g.k0;
                    function0A = aVar13.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z16 = z13;
                    z4.b(mVarA, d0VarA4, aVar13.e());
                    z4.b(mVarA, i0VarF7, aVar13.g());
                    function2B = aVar13.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE11, aVar13.f());
                    androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
                    d0 d0VarB4 = c3.b(jVar4.j(), aVar12.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF8 = mVarA3.f();
                    androidx.compose.ui.e eVarE12 = androidx.compose.ui.c.e(mVarA3, aVar11);
                    function0A2 = aVar13.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB4, aVar13.e());
                    z4.b(mVarA2, i0VarF8, aVar13.g());
                    function2B2 = aVar13.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE12, aVar13.f());
                    g3 g3Var4 = g3.a;
                    boolean zH4 = h(b2Var2);
                    i1 i1VarB4 = j1.a.b(preChat4.getPrechatTextActive(), preChat4.getPrechatBorder(), 0L, preChat4.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                    int i115 = i12 >> 3;
                    androidx.compose.ui.e eVarC4 = l2.r.c(eVar4, mVarA3, i115 & 14);
                    boolean z214 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zP4 = mVarA3.P(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zP4 | z18 | mVarA3.changed(b2Var);
                    Object objN11 = mVarA3.N();
                    if (zChanged) {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    } else {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z215 = z21;
                    boolean z216 = z19;
                    boolean z217 = z20;
                    p1.f(zH4, (Function1) obj, eVarC4, z214, i1VarB4, (f0.m) null, mVarA3, 0, 32);
                    long prechatText4 = zj0.k.j(z7Var4, mVarA3, i113).getPreChat().getPrechatText();
                    zChanged2 = mVarA3.changed(strB);
                    objN3 = mVarA3.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    jg.j(strD4, g3.u.f(aVar11, z217, (Function1) objN3, 1, preChatField2), prechatText4, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    mVarA3.i();
                    PreChatErrorType preChatErrorTypeF4 = f(b2Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z216, preChatErrorTypeF4, strA2, 0L, 0L, mVarA3, i115 & 112, 49);
                    z8 = z216;
                    mVarA3 = mVarA3;
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z10 = z215;
                    z9 = z12;
                    eVar3 = eVar4;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: vj0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= KyberEngine.KyberPolyBytes;
            z4 = z;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z5 = z2;
                    if (mVarA3.t(z5)) {
                        i7 = NewHope.SENDB_BYTES;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z6 = z3;
                        if (mVarA3.t(z6)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA3.e(z7, i3 & 1)) {
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i6 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i8 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                        }
                        z7 z7Var5 = z7.a;
                        int i116 = z7.b;
                        PreChatBranding preChat5 = zj0.k.j(z7Var5, mVarA3, i116).getPreChat();
                        i10 = i3 & 896;
                        if (i10 == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        Object objN12 = mVarA3.N();
                        if (z14) {
                            i11 = 2;
                            objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                            mVarA3.G(objI);
                        } else {
                            i11 = 2;
                            objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                            mVarA3.G(objI);
                        }
                        b2Var = (b2) objI;
                        objN = mVarA3.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                            mVarA3.G(objN);
                        }
                        b2Var2 = (b2) objN;
                        if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                            strA = String.valueOf(h(b2Var2));
                        } else {
                            strA = l2.k.a(StringCompanionObject.INSTANCE);
                        }
                        formField2.setUserInput(strA);
                        int i117 = i3 & 14;
                        String strD5 = xj0.a.d(formField2, mVarA3, i117);
                        strB = xj0.a.b(formField2, mVarA3, i117);
                        androidx.compose.ui.e.a aVar14 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarH5 = i3.h(aVar14, 0.0f, 1, (Object) null);
                        objN2 = mVarA3.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function1() { // from class: vj0.a
                                public final Object invoke(Object obj2) {
                                    return e.j((g0) obj2);
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        androidx.compose.ui.e eVarE13 = g3.u.e(eVarH5, true, (Function1) objN2);
                        androidx.compose.foundation.layout.j jVar5 = androidx.compose.foundation.layout.j.a;
                        androidx.compose.foundation.layout.j.m mVarK5 = jVar5.k();
                        b2.e.a aVar15 = b2.e.a;
                        i12 = i3;
                        z15 = z11;
                        d0 d0VarA5 = c0.a(mVarK5, aVar15.k(), mVarA3, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF9 = mVarA3.f();
                        androidx.compose.ui.e eVarE14 = androidx.compose.ui.c.e(mVarA3, eVarE13);
                        z2.g.a aVar16 = z2.g.k0;
                        function0A = aVar16.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z16 = z13;
                        z4.b(mVarA, d0VarA5, aVar16.e());
                        z4.b(mVarA, i0VarF9, aVar16.g());
                        function2B = aVar16.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE14, aVar16.f());
                        androidx.compose.foundation.layout.g0 g0Var5 = androidx.compose.foundation.layout.g0.a;
                        d0 d0VarB5 = c3.b(jVar5.j(), aVar15.i(), mVarA3, 48);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF10 = mVarA3.f();
                        androidx.compose.ui.e eVarE15 = androidx.compose.ui.c.e(mVarA3, aVar14);
                        function0A2 = aVar16.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarB5, aVar16.e());
                        z4.b(mVarA2, i0VarF10, aVar16.g());
                        function2B2 = aVar16.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE15, aVar16.f());
                        g3 g3Var5 = g3.a;
                        boolean zH5 = h(b2Var2);
                        i1 i1VarB5 = j1.a.b(preChat5.getPrechatTextActive(), preChat5.getPrechatBorder(), 0L, preChat5.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                        int i118 = i12 >> 3;
                        androidx.compose.ui.e eVarC5 = l2.r.c(eVar4, mVarA3, i118 & 14);
                        boolean z218 = !z12;
                        if ((i12 & 57344) == 16384) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zP5 = mVarA3.P(formField2) | z17;
                        if (i10 == 256) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zChanged = zP5 | z18 | mVarA3.changed(b2Var);
                        Object objN13 = mVarA3.N();
                        if (zChanged) {
                            b2Var3 = b2Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: vj0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            mVarA3.G(obj);
                        } else {
                            b2Var3 = b2Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: vj0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            mVarA3.G(obj);
                        }
                        preChatField2 = preChatField;
                        boolean z219 = z21;
                        boolean z2110 = z19;
                        boolean z2111 = z20;
                        p1.f(zH5, (Function1) obj, eVarC5, z218, i1VarB5, (f0.m) null, mVarA3, 0, 32);
                        long prechatText5 = zj0.k.j(z7Var5, mVarA3, i116).getPreChat().getPrechatText();
                        zChanged2 = mVarA3.changed(strB);
                        objN3 = mVarA3.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: vj0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (g0) obj2);
                                }
                            };
                            mVarA3.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: vj0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (g0) obj2);
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        jg.j(strD5, g3.u.f(aVar14, z2111, (Function1) objN3, 1, preChatField2), prechatText5, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                        mVarA3.i();
                        PreChatErrorType preChatErrorTypeF5 = f(b2Var3);
                        if (formField2 instanceof PreChatField) {
                            preChatField3 = (PreChatField) formField2;
                        } else {
                            preChatField3 = preChatField2;
                        }
                        if (preChatField3 != null) {
                            strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                        } else {
                            strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                        }
                        w.c(null, z2110, preChatErrorTypeF5, strA2, 0L, 0L, mVarA3, i118 & 112, 49);
                        z8 = z2110;
                        mVarA3 = mVarA3;
                        mVarA3.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        z10 = z219;
                        z9 = z12;
                        eVar3 = eVar4;
                    } else {
                        mVarA3.n();
                        eVar3 = eVar2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    }
                    w3VarC = mVarA3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: vj0.d
                            public final Object invoke(Object obj2, Object obj3) {
                                return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z6 = z3;
                if ((i3 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA3.e(z7, i3 & 1)) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i6 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i8 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    z7 z7Var6 = z7.a;
                    int i119 = z7.b;
                    PreChatBranding preChat6 = zj0.k.j(z7Var6, mVarA3, i119).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objN14 = mVarA3.N();
                    if (z14) {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    } else {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    }
                    b2Var = (b2) objI;
                    objN = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                        mVarA3.G(objN);
                    }
                    b2Var2 = (b2) objN;
                    if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                        strA = String.valueOf(h(b2Var2));
                    } else {
                        strA = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i1110 = i3 & 14;
                    String strD6 = xj0.a.d(formField2, mVarA3, i1110);
                    strB = xj0.a.b(formField2, mVarA3, i1110);
                    androidx.compose.ui.e.a aVar17 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH6 = i3.h(aVar17, 0.0f, 1, (Object) null);
                    objN2 = mVarA3.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: vj0.a
                            public final Object invoke(Object obj2) {
                                return e.j((g0) obj2);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    androidx.compose.ui.e eVarE16 = g3.u.e(eVarH6, true, (Function1) objN2);
                    androidx.compose.foundation.layout.j jVar6 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK6 = jVar6.k();
                    b2.e.a aVar18 = b2.e.a;
                    i12 = i3;
                    z15 = z11;
                    d0 d0VarA6 = c0.a(mVarK6, aVar18.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF11 = mVarA3.f();
                    androidx.compose.ui.e eVarE17 = androidx.compose.ui.c.e(mVarA3, eVarE16);
                    z2.g.a aVar19 = z2.g.k0;
                    function0A = aVar19.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z16 = z13;
                    z4.b(mVarA, d0VarA6, aVar19.e());
                    z4.b(mVarA, i0VarF11, aVar19.g());
                    function2B = aVar19.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE17, aVar19.f());
                    androidx.compose.foundation.layout.g0 g0Var6 = androidx.compose.foundation.layout.g0.a;
                    d0 d0VarB6 = c3.b(jVar6.j(), aVar18.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF12 = mVarA3.f();
                    androidx.compose.ui.e eVarE18 = androidx.compose.ui.c.e(mVarA3, aVar17);
                    function0A2 = aVar19.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB6, aVar19.e());
                    z4.b(mVarA2, i0VarF12, aVar19.g());
                    function2B2 = aVar19.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE18, aVar19.f());
                    g3 g3Var6 = g3.a;
                    boolean zH6 = h(b2Var2);
                    i1 i1VarB6 = j1.a.b(preChat6.getPrechatTextActive(), preChat6.getPrechatBorder(), 0L, preChat6.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                    int i1111 = i12 >> 3;
                    androidx.compose.ui.e eVarC6 = l2.r.c(eVar4, mVarA3, i1111 & 14);
                    boolean z2112 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zP6 = mVarA3.P(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zP6 | z18 | mVarA3.changed(b2Var);
                    Object objN15 = mVarA3.N();
                    if (zChanged) {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    } else {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z2113 = z21;
                    boolean z2114 = z19;
                    boolean z2115 = z20;
                    p1.f(zH6, (Function1) obj, eVarC6, z2112, i1VarB6, (f0.m) null, mVarA3, 0, 32);
                    long prechatText6 = zj0.k.j(z7Var6, mVarA3, i119).getPreChat().getPrechatText();
                    zChanged2 = mVarA3.changed(strB);
                    objN3 = mVarA3.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    jg.j(strD6, g3.u.f(aVar17, z2115, (Function1) objN3, 1, preChatField2), prechatText6, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    mVarA3.i();
                    PreChatErrorType preChatErrorTypeF6 = f(b2Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z2114, preChatErrorTypeF6, strA2, 0L, 0L, mVarA3, i1111 & 112, 49);
                    z8 = z2114;
                    mVarA3 = mVarA3;
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z10 = z2113;
                    z9 = z12;
                    eVar3 = eVar4;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: vj0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z5 = z2;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z6 = z3;
                    if (mVarA3.t(z6)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA3.e(z7, i3 & 1)) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i6 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i8 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    z7 z7Var7 = z7.a;
                    int i1112 = z7.b;
                    PreChatBranding preChat7 = zj0.k.j(z7Var7, mVarA3, i1112).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objN16 = mVarA3.N();
                    if (z14) {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    } else {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    }
                    b2Var = (b2) objI;
                    objN = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                        mVarA3.G(objN);
                    }
                    b2Var2 = (b2) objN;
                    if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                        strA = String.valueOf(h(b2Var2));
                    } else {
                        strA = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i1113 = i3 & 14;
                    String strD7 = xj0.a.d(formField2, mVarA3, i1113);
                    strB = xj0.a.b(formField2, mVarA3, i1113);
                    androidx.compose.ui.e.a aVar110 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH7 = i3.h(aVar110, 0.0f, 1, (Object) null);
                    objN2 = mVarA3.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: vj0.a
                            public final Object invoke(Object obj2) {
                                return e.j((g0) obj2);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    androidx.compose.ui.e eVarE19 = g3.u.e(eVarH7, true, (Function1) objN2);
                    androidx.compose.foundation.layout.j jVar7 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK7 = jVar7.k();
                    b2.e.a aVar111 = b2.e.a;
                    i12 = i3;
                    z15 = z11;
                    d0 d0VarA7 = c0.a(mVarK7, aVar111.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF13 = mVarA3.f();
                    androidx.compose.ui.e eVarE110 = androidx.compose.ui.c.e(mVarA3, eVarE19);
                    z2.g.a aVar112 = z2.g.k0;
                    function0A = aVar112.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z16 = z13;
                    z4.b(mVarA, d0VarA7, aVar112.e());
                    z4.b(mVarA, i0VarF13, aVar112.g());
                    function2B = aVar112.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE110, aVar112.f());
                    androidx.compose.foundation.layout.g0 g0Var7 = androidx.compose.foundation.layout.g0.a;
                    d0 d0VarB7 = c3.b(jVar7.j(), aVar111.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF14 = mVarA3.f();
                    androidx.compose.ui.e eVarE111 = androidx.compose.ui.c.e(mVarA3, aVar110);
                    function0A2 = aVar112.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB7, aVar112.e());
                    z4.b(mVarA2, i0VarF14, aVar112.g());
                    function2B2 = aVar112.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE111, aVar112.f());
                    g3 g3Var7 = g3.a;
                    boolean zH7 = h(b2Var2);
                    i1 i1VarB7 = j1.a.b(preChat7.getPrechatTextActive(), preChat7.getPrechatBorder(), 0L, preChat7.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                    int i1114 = i12 >> 3;
                    androidx.compose.ui.e eVarC7 = l2.r.c(eVar4, mVarA3, i1114 & 14);
                    boolean z2116 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zP7 = mVarA3.P(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zP7 | z18 | mVarA3.changed(b2Var);
                    Object objN17 = mVarA3.N();
                    if (zChanged) {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    } else {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z2117 = z21;
                    boolean z2118 = z19;
                    boolean z2119 = z20;
                    p1.f(zH7, (Function1) obj, eVarC7, z2116, i1VarB7, (f0.m) null, mVarA3, 0, 32);
                    long prechatText7 = zj0.k.j(z7Var7, mVarA3, i1112).getPreChat().getPrechatText();
                    zChanged2 = mVarA3.changed(strB);
                    objN3 = mVarA3.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    jg.j(strD7, g3.u.f(aVar110, z2119, (Function1) objN3, 1, preChatField2), prechatText7, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    mVarA3.i();
                    PreChatErrorType preChatErrorTypeF7 = f(b2Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z2118, preChatErrorTypeF7, strA2, 0L, 0L, mVarA3, i1114 & 112, 49);
                    z8 = z2118;
                    mVarA3 = mVarA3;
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z10 = z2117;
                    z9 = z12;
                    eVar3 = eVar4;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: vj0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z6 = z3;
            if ((i3 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA3.e(z7, i3 & 1)) {
                if (i13 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                if (i6 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i8 != 0) {
                    z13 = true;
                } else {
                    z13 = z6;
                }
                if (n1.w.P()) {
                    n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                }
                z7 z7Var8 = z7.a;
                int i1115 = z7.b;
                PreChatBranding preChat8 = zj0.k.j(z7Var8, mVarA3, i1115).getPreChat();
                i10 = i3 & 896;
                if (i10 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                Object objN18 = mVarA3.N();
                if (z14) {
                    i11 = 2;
                    objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA3.G(objI);
                } else {
                    i11 = 2;
                    objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA3.G(objI);
                }
                b2Var = (b2) objI;
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                    mVarA3.G(objN);
                }
                b2Var2 = (b2) objN;
                if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                    strA = String.valueOf(h(b2Var2));
                } else {
                    strA = l2.k.a(StringCompanionObject.INSTANCE);
                }
                formField2.setUserInput(strA);
                int i1116 = i3 & 14;
                String strD8 = xj0.a.d(formField2, mVarA3, i1116);
                strB = xj0.a.b(formField2, mVarA3, i1116);
                androidx.compose.ui.e.a aVar113 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH8 = i3.h(aVar113, 0.0f, 1, (Object) null);
                objN2 = mVarA3.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: vj0.a
                        public final Object invoke(Object obj2) {
                            return e.j((g0) obj2);
                        }
                    };
                    mVarA3.G(objN2);
                }
                androidx.compose.ui.e eVarE112 = g3.u.e(eVarH8, true, (Function1) objN2);
                androidx.compose.foundation.layout.j jVar8 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK8 = jVar8.k();
                b2.e.a aVar114 = b2.e.a;
                i12 = i3;
                z15 = z11;
                d0 d0VarA8 = c0.a(mVarK8, aVar114.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF15 = mVarA3.f();
                androidx.compose.ui.e eVarE113 = androidx.compose.ui.c.e(mVarA3, eVarE112);
                z2.g.a aVar115 = z2.g.k0;
                function0A = aVar115.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z16 = z13;
                z4.b(mVarA, d0VarA8, aVar115.e());
                z4.b(mVarA, i0VarF15, aVar115.g());
                function2B = aVar115.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE113, aVar115.f());
                androidx.compose.foundation.layout.g0 g0Var8 = androidx.compose.foundation.layout.g0.a;
                d0 d0VarB8 = c3.b(jVar8.j(), aVar114.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF16 = mVarA3.f();
                androidx.compose.ui.e eVarE114 = androidx.compose.ui.c.e(mVarA3, aVar113);
                function0A2 = aVar115.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB8, aVar115.e());
                z4.b(mVarA2, i0VarF16, aVar115.g());
                function2B2 = aVar115.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE114, aVar115.f());
                g3 g3Var8 = g3.a;
                boolean zH8 = h(b2Var2);
                i1 i1VarB8 = j1.a.b(preChat8.getPrechatTextActive(), preChat8.getPrechatBorder(), 0L, preChat8.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                int i1117 = i12 >> 3;
                androidx.compose.ui.e eVarC8 = l2.r.c(eVar4, mVarA3, i1117 & 14);
                boolean z21110 = !z12;
                if ((i12 & 57344) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zP8 = mVarA3.P(formField2) | z17;
                if (i10 == 256) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zChanged = zP8 | z18 | mVarA3.changed(b2Var);
                Object objN19 = mVarA3.N();
                if (zChanged) {
                    b2Var3 = b2Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: vj0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    mVarA3.G(obj);
                } else {
                    b2Var3 = b2Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: vj0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    mVarA3.G(obj);
                }
                preChatField2 = preChatField;
                boolean z21111 = z21;
                boolean z21112 = z19;
                boolean z21113 = z20;
                p1.f(zH8, (Function1) obj, eVarC8, z21110, i1VarB8, (f0.m) null, mVarA3, 0, 32);
                long prechatText8 = zj0.k.j(z7Var8, mVarA3, i1115).getPreChat().getPrechatText();
                zChanged2 = mVarA3.changed(strB);
                objN3 = mVarA3.N();
                if (zChanged2) {
                    objN3 = new Function1() { // from class: vj0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (g0) obj2);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: vj0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (g0) obj2);
                        }
                    };
                    mVarA3.G(objN3);
                }
                jg.j(strD8, g3.u.f(aVar113, z21113, (Function1) objN3, 1, preChatField2), prechatText8, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                mVarA3.i();
                PreChatErrorType preChatErrorTypeF8 = f(b2Var3);
                if (formField2 instanceof PreChatField) {
                    preChatField3 = (PreChatField) formField2;
                } else {
                    preChatField3 = preChatField2;
                }
                if (preChatField3 != null) {
                    strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                } else {
                    strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                }
                w.c(null, z21112, preChatErrorTypeF8, strA2, 0L, 0L, mVarA3, i1117 & 112, 49);
                z8 = z21112;
                mVarA3 = mVarA3;
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                z10 = z21111;
                z9 = z12;
                eVar3 = eVar4;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: vj0.d
                    public final Object invoke(Object obj2, Object obj3) {
                        return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                z4 = z;
                if (mVarA3.t(z4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z5 = z2;
                    if (mVarA3.t(z5)) {
                        i7 = NewHope.SENDB_BYTES;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z6 = z3;
                        if (mVarA3.t(z6)) {
                            i9 = 16384;
                        } else {
                            i9 = 8192;
                        }
                        i3 |= i9;
                    }
                    if ((i3 & 9363) != 9362) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA3.e(z7, i3 & 1)) {
                        if (i13 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i4 != 0) {
                            z11 = false;
                        } else {
                            z11 = z4;
                        }
                        if (i6 != 0) {
                            z12 = false;
                        } else {
                            z12 = z5;
                        }
                        if (i8 != 0) {
                            z13 = true;
                        } else {
                            z13 = z6;
                        }
                        if (n1.w.P()) {
                            n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                        }
                        z7 z7Var9 = z7.a;
                        int i1118 = z7.b;
                        PreChatBranding preChat9 = zj0.k.j(z7Var9, mVarA3, i1118).getPreChat();
                        i10 = i3 & 896;
                        if (i10 == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        Object objN110 = mVarA3.N();
                        if (z14) {
                            i11 = 2;
                            objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                            mVarA3.G(objI);
                        } else {
                            i11 = 2;
                            objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                            mVarA3.G(objI);
                        }
                        b2Var = (b2) objI;
                        objN = mVarA3.N();
                        aVar = n1.m.a;
                        if (objN == aVar.a()) {
                            objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                            mVarA3.G(objN);
                        }
                        b2Var2 = (b2) objN;
                        if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                            strA = String.valueOf(h(b2Var2));
                        } else {
                            strA = l2.k.a(StringCompanionObject.INSTANCE);
                        }
                        formField2.setUserInput(strA);
                        int i1119 = i3 & 14;
                        String strD9 = xj0.a.d(formField2, mVarA3, i1119);
                        strB = xj0.a.b(formField2, mVarA3, i1119);
                        androidx.compose.ui.e.a aVar116 = androidx.compose.ui.e.a;
                        androidx.compose.ui.e eVarH9 = i3.h(aVar116, 0.0f, 1, (Object) null);
                        objN2 = mVarA3.N();
                        if (objN2 == aVar.a()) {
                            objN2 = new Function1() { // from class: vj0.a
                                public final Object invoke(Object obj2) {
                                    return e.j((g0) obj2);
                                }
                            };
                            mVarA3.G(objN2);
                        }
                        androidx.compose.ui.e eVarE115 = g3.u.e(eVarH9, true, (Function1) objN2);
                        androidx.compose.foundation.layout.j jVar9 = androidx.compose.foundation.layout.j.a;
                        androidx.compose.foundation.layout.j.m mVarK9 = jVar9.k();
                        b2.e.a aVar117 = b2.e.a;
                        i12 = i3;
                        z15 = z11;
                        d0 d0VarA9 = c0.a(mVarK9, aVar117.k(), mVarA3, 0);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF17 = mVarA3.f();
                        androidx.compose.ui.e eVarE116 = androidx.compose.ui.c.e(mVarA3, eVarE115);
                        z2.g.a aVar118 = z2.g.k0;
                        function0A = aVar118.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z16 = z13;
                        z4.b(mVarA, d0VarA9, aVar118.e());
                        z4.b(mVarA, i0VarF17, aVar118.g());
                        function2B = aVar118.b();
                        if (mVarA.z()) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        } else {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE116, aVar118.f());
                        androidx.compose.foundation.layout.g0 g0Var9 = androidx.compose.foundation.layout.g0.a;
                        d0 d0VarB9 = c3.b(jVar9.j(), aVar117.i(), mVarA3, 48);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF18 = mVarA3.f();
                        androidx.compose.ui.e eVarE117 = androidx.compose.ui.c.e(mVarA3, aVar116);
                        function0A2 = aVar118.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarB9, aVar118.e());
                        z4.b(mVarA2, i0VarF18, aVar118.g());
                        function2B2 = aVar118.b();
                        if (mVarA2.z()) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE117, aVar118.f());
                        g3 g3Var9 = g3.a;
                        boolean zH9 = h(b2Var2);
                        i1 i1VarB9 = j1.a.b(preChat9.getPrechatTextActive(), preChat9.getPrechatBorder(), 0L, preChat9.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                        int i11110 = i12 >> 3;
                        androidx.compose.ui.e eVarC9 = l2.r.c(eVar4, mVarA3, i11110 & 14);
                        boolean z21114 = !z12;
                        if ((i12 & 57344) == 16384) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zP9 = mVarA3.P(formField2) | z17;
                        if (i10 == 256) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zChanged = zP9 | z18 | mVarA3.changed(b2Var);
                        Object objN111 = mVarA3.N();
                        if (zChanged) {
                            b2Var3 = b2Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: vj0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            mVarA3.G(obj);
                        } else {
                            b2Var3 = b2Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: vj0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            mVarA3.G(obj);
                        }
                        preChatField2 = preChatField;
                        boolean z21115 = z21;
                        boolean z21116 = z19;
                        boolean z21117 = z20;
                        p1.f(zH9, (Function1) obj, eVarC9, z21114, i1VarB9, (f0.m) null, mVarA3, 0, 32);
                        long prechatText9 = zj0.k.j(z7Var9, mVarA3, i1118).getPreChat().getPrechatText();
                        zChanged2 = mVarA3.changed(strB);
                        objN3 = mVarA3.N();
                        if (zChanged2) {
                            objN3 = new Function1() { // from class: vj0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (g0) obj2);
                                }
                            };
                            mVarA3.G(objN3);
                        } else {
                            objN3 = new Function1() { // from class: vj0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (g0) obj2);
                                }
                            };
                            mVarA3.G(objN3);
                        }
                        jg.j(strD9, g3.u.f(aVar116, z21117, (Function1) objN3, 1, preChatField2), prechatText9, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                        mVarA3.i();
                        PreChatErrorType preChatErrorTypeF9 = f(b2Var3);
                        if (formField2 instanceof PreChatField) {
                            preChatField3 = (PreChatField) formField2;
                        } else {
                            preChatField3 = preChatField2;
                        }
                        if (preChatField3 != null) {
                            strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                        } else {
                            strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                        }
                        w.c(null, z21116, preChatErrorTypeF9, strA2, 0L, 0L, mVarA3, i11110 & 112, 49);
                        z8 = z21116;
                        mVarA3 = mVarA3;
                        mVarA3.i();
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        z10 = z21115;
                        z9 = z12;
                        eVar3 = eVar4;
                    } else {
                        mVarA3.n();
                        eVar3 = eVar2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    }
                    w3VarC = mVarA3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: vj0.d
                            public final Object invoke(Object obj2, Object obj3) {
                                return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                z6 = z3;
                if ((i3 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA3.e(z7, i3 & 1)) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i6 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i8 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    z7 z7Var10 = z7.a;
                    int i11111 = z7.b;
                    PreChatBranding preChat10 = zj0.k.j(z7Var10, mVarA3, i11111).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objN112 = mVarA3.N();
                    if (z14) {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    } else {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    }
                    b2Var = (b2) objI;
                    objN = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                        mVarA3.G(objN);
                    }
                    b2Var2 = (b2) objN;
                    if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                        strA = String.valueOf(h(b2Var2));
                    } else {
                        strA = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i11112 = i3 & 14;
                    String strD10 = xj0.a.d(formField2, mVarA3, i11112);
                    strB = xj0.a.b(formField2, mVarA3, i11112);
                    androidx.compose.ui.e.a aVar119 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH10 = i3.h(aVar119, 0.0f, 1, (Object) null);
                    objN2 = mVarA3.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: vj0.a
                            public final Object invoke(Object obj2) {
                                return e.j((g0) obj2);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    androidx.compose.ui.e eVarE118 = g3.u.e(eVarH10, true, (Function1) objN2);
                    androidx.compose.foundation.layout.j jVar10 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK10 = jVar10.k();
                    b2.e.a aVar1110 = b2.e.a;
                    i12 = i3;
                    z15 = z11;
                    d0 d0VarA10 = c0.a(mVarK10, aVar1110.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF19 = mVarA3.f();
                    androidx.compose.ui.e eVarE119 = androidx.compose.ui.c.e(mVarA3, eVarE118);
                    z2.g.a aVar1111 = z2.g.k0;
                    function0A = aVar1111.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z16 = z13;
                    z4.b(mVarA, d0VarA10, aVar1111.e());
                    z4.b(mVarA, i0VarF19, aVar1111.g());
                    function2B = aVar1111.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE119, aVar1111.f());
                    androidx.compose.foundation.layout.g0 g0Var10 = androidx.compose.foundation.layout.g0.a;
                    d0 d0VarB10 = c3.b(jVar10.j(), aVar1110.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF110 = mVarA3.f();
                    androidx.compose.ui.e eVarE1110 = androidx.compose.ui.c.e(mVarA3, aVar119);
                    function0A2 = aVar1111.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB10, aVar1111.e());
                    z4.b(mVarA2, i0VarF110, aVar1111.g());
                    function2B2 = aVar1111.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE1110, aVar1111.f());
                    g3 g3Var10 = g3.a;
                    boolean zH10 = h(b2Var2);
                    i1 i1VarB10 = j1.a.b(preChat10.getPrechatTextActive(), preChat10.getPrechatBorder(), 0L, preChat10.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                    int i11113 = i12 >> 3;
                    androidx.compose.ui.e eVarC10 = l2.r.c(eVar4, mVarA3, i11113 & 14);
                    boolean z21118 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zP10 = mVarA3.P(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zP10 | z18 | mVarA3.changed(b2Var);
                    Object objN113 = mVarA3.N();
                    if (zChanged) {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    } else {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z21119 = z21;
                    boolean z211110 = z19;
                    boolean z211111 = z20;
                    p1.f(zH10, (Function1) obj, eVarC10, z21118, i1VarB10, (f0.m) null, mVarA3, 0, 32);
                    long prechatText10 = zj0.k.j(z7Var10, mVarA3, i11111).getPreChat().getPrechatText();
                    zChanged2 = mVarA3.changed(strB);
                    objN3 = mVarA3.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    jg.j(strD10, g3.u.f(aVar119, z211111, (Function1) objN3, 1, preChatField2), prechatText10, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    mVarA3.i();
                    PreChatErrorType preChatErrorTypeF10 = f(b2Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z211110, preChatErrorTypeF10, strA2, 0L, 0L, mVarA3, i11113 & 112, 49);
                    z8 = z211110;
                    mVarA3 = mVarA3;
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z10 = z21119;
                    z9 = z12;
                    eVar3 = eVar4;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: vj0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z5 = z2;
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z6 = z3;
                    if (mVarA3.t(z6)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA3.e(z7, i3 & 1)) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i6 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i8 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    z7 z7Var11 = z7.a;
                    int i11114 = z7.b;
                    PreChatBranding preChat11 = zj0.k.j(z7Var11, mVarA3, i11114).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objN114 = mVarA3.N();
                    if (z14) {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    } else {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    }
                    b2Var = (b2) objI;
                    objN = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                        mVarA3.G(objN);
                    }
                    b2Var2 = (b2) objN;
                    if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                        strA = String.valueOf(h(b2Var2));
                    } else {
                        strA = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i11115 = i3 & 14;
                    String strD11 = xj0.a.d(formField2, mVarA3, i11115);
                    strB = xj0.a.b(formField2, mVarA3, i11115);
                    androidx.compose.ui.e.a aVar1112 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH11 = i3.h(aVar1112, 0.0f, 1, (Object) null);
                    objN2 = mVarA3.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: vj0.a
                            public final Object invoke(Object obj2) {
                                return e.j((g0) obj2);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    androidx.compose.ui.e eVarE1111 = g3.u.e(eVarH11, true, (Function1) objN2);
                    androidx.compose.foundation.layout.j jVar11 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK11 = jVar11.k();
                    b2.e.a aVar1113 = b2.e.a;
                    i12 = i3;
                    z15 = z11;
                    d0 d0VarA11 = c0.a(mVarK11, aVar1113.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF111 = mVarA3.f();
                    androidx.compose.ui.e eVarE1112 = androidx.compose.ui.c.e(mVarA3, eVarE1111);
                    z2.g.a aVar1114 = z2.g.k0;
                    function0A = aVar1114.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z16 = z13;
                    z4.b(mVarA, d0VarA11, aVar1114.e());
                    z4.b(mVarA, i0VarF111, aVar1114.g());
                    function2B = aVar1114.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE1112, aVar1114.f());
                    androidx.compose.foundation.layout.g0 g0Var11 = androidx.compose.foundation.layout.g0.a;
                    d0 d0VarB11 = c3.b(jVar11.j(), aVar1113.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF112 = mVarA3.f();
                    androidx.compose.ui.e eVarE1113 = androidx.compose.ui.c.e(mVarA3, aVar1112);
                    function0A2 = aVar1114.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB11, aVar1114.e());
                    z4.b(mVarA2, i0VarF112, aVar1114.g());
                    function2B2 = aVar1114.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE1113, aVar1114.f());
                    g3 g3Var11 = g3.a;
                    boolean zH11 = h(b2Var2);
                    i1 i1VarB11 = j1.a.b(preChat11.getPrechatTextActive(), preChat11.getPrechatBorder(), 0L, preChat11.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                    int i11116 = i12 >> 3;
                    androidx.compose.ui.e eVarC11 = l2.r.c(eVar4, mVarA3, i11116 & 14);
                    boolean z211112 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zP11 = mVarA3.P(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zP11 | z18 | mVarA3.changed(b2Var);
                    Object objN115 = mVarA3.N();
                    if (zChanged) {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    } else {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z211113 = z21;
                    boolean z211114 = z19;
                    boolean z211115 = z20;
                    p1.f(zH11, (Function1) obj, eVarC11, z211112, i1VarB11, (f0.m) null, mVarA3, 0, 32);
                    long prechatText11 = zj0.k.j(z7Var11, mVarA3, i11114).getPreChat().getPrechatText();
                    zChanged2 = mVarA3.changed(strB);
                    objN3 = mVarA3.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    jg.j(strD11, g3.u.f(aVar1112, z211115, (Function1) objN3, 1, preChatField2), prechatText11, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    mVarA3.i();
                    PreChatErrorType preChatErrorTypeF11 = f(b2Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z211114, preChatErrorTypeF11, strA2, 0L, 0L, mVarA3, i11116 & 112, 49);
                    z8 = z211114;
                    mVarA3 = mVarA3;
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z10 = z211113;
                    z9 = z12;
                    eVar3 = eVar4;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: vj0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z6 = z3;
            if ((i3 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA3.e(z7, i3 & 1)) {
                if (i13 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                if (i6 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i8 != 0) {
                    z13 = true;
                } else {
                    z13 = z6;
                }
                if (n1.w.P()) {
                    n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                }
                z7 z7Var12 = z7.a;
                int i11117 = z7.b;
                PreChatBranding preChat12 = zj0.k.j(z7Var12, mVarA3, i11117).getPreChat();
                i10 = i3 & 896;
                if (i10 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                Object objN116 = mVarA3.N();
                if (z14) {
                    i11 = 2;
                    objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA3.G(objI);
                } else {
                    i11 = 2;
                    objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA3.G(objI);
                }
                b2Var = (b2) objI;
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                    mVarA3.G(objN);
                }
                b2Var2 = (b2) objN;
                if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                    strA = String.valueOf(h(b2Var2));
                } else {
                    strA = l2.k.a(StringCompanionObject.INSTANCE);
                }
                formField2.setUserInput(strA);
                int i11118 = i3 & 14;
                String strD12 = xj0.a.d(formField2, mVarA3, i11118);
                strB = xj0.a.b(formField2, mVarA3, i11118);
                androidx.compose.ui.e.a aVar1115 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH12 = i3.h(aVar1115, 0.0f, 1, (Object) null);
                objN2 = mVarA3.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: vj0.a
                        public final Object invoke(Object obj2) {
                            return e.j((g0) obj2);
                        }
                    };
                    mVarA3.G(objN2);
                }
                androidx.compose.ui.e eVarE1114 = g3.u.e(eVarH12, true, (Function1) objN2);
                androidx.compose.foundation.layout.j jVar12 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK12 = jVar12.k();
                b2.e.a aVar1116 = b2.e.a;
                i12 = i3;
                z15 = z11;
                d0 d0VarA12 = c0.a(mVarK12, aVar1116.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF113 = mVarA3.f();
                androidx.compose.ui.e eVarE1115 = androidx.compose.ui.c.e(mVarA3, eVarE1114);
                z2.g.a aVar1117 = z2.g.k0;
                function0A = aVar1117.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z16 = z13;
                z4.b(mVarA, d0VarA12, aVar1117.e());
                z4.b(mVarA, i0VarF113, aVar1117.g());
                function2B = aVar1117.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE1115, aVar1117.f());
                androidx.compose.foundation.layout.g0 g0Var12 = androidx.compose.foundation.layout.g0.a;
                d0 d0VarB12 = c3.b(jVar12.j(), aVar1116.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF114 = mVarA3.f();
                androidx.compose.ui.e eVarE1116 = androidx.compose.ui.c.e(mVarA3, aVar1115);
                function0A2 = aVar1117.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB12, aVar1117.e());
                z4.b(mVarA2, i0VarF114, aVar1117.g());
                function2B2 = aVar1117.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE1116, aVar1117.f());
                g3 g3Var12 = g3.a;
                boolean zH12 = h(b2Var2);
                i1 i1VarB12 = j1.a.b(preChat12.getPrechatTextActive(), preChat12.getPrechatBorder(), 0L, preChat12.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                int i11119 = i12 >> 3;
                androidx.compose.ui.e eVarC12 = l2.r.c(eVar4, mVarA3, i11119 & 14);
                boolean z211116 = !z12;
                if ((i12 & 57344) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zP12 = mVarA3.P(formField2) | z17;
                if (i10 == 256) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zChanged = zP12 | z18 | mVarA3.changed(b2Var);
                Object objN117 = mVarA3.N();
                if (zChanged) {
                    b2Var3 = b2Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: vj0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    mVarA3.G(obj);
                } else {
                    b2Var3 = b2Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: vj0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    mVarA3.G(obj);
                }
                preChatField2 = preChatField;
                boolean z211117 = z21;
                boolean z211118 = z19;
                boolean z211119 = z20;
                p1.f(zH12, (Function1) obj, eVarC12, z211116, i1VarB12, (f0.m) null, mVarA3, 0, 32);
                long prechatText12 = zj0.k.j(z7Var12, mVarA3, i11117).getPreChat().getPrechatText();
                zChanged2 = mVarA3.changed(strB);
                objN3 = mVarA3.N();
                if (zChanged2) {
                    objN3 = new Function1() { // from class: vj0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (g0) obj2);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: vj0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (g0) obj2);
                        }
                    };
                    mVarA3.G(objN3);
                }
                jg.j(strD12, g3.u.f(aVar1115, z211119, (Function1) objN3, 1, preChatField2), prechatText12, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                mVarA3.i();
                PreChatErrorType preChatErrorTypeF12 = f(b2Var3);
                if (formField2 instanceof PreChatField) {
                    preChatField3 = (PreChatField) formField2;
                } else {
                    preChatField3 = preChatField2;
                }
                if (preChatField3 != null) {
                    strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                } else {
                    strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                }
                w.c(null, z211118, preChatErrorTypeF12, strA2, 0L, 0L, mVarA3, i11119 & 112, 49);
                z8 = z211118;
                mVarA3 = mVarA3;
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                z10 = z211117;
                z9 = z12;
                eVar3 = eVar4;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: vj0.d
                    public final Object invoke(Object obj2, Object obj3) {
                        return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        z4 = z;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                z5 = z2;
                if (mVarA3.t(z5)) {
                    i7 = NewHope.SENDB_BYTES;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z6 = z3;
                    if (mVarA3.t(z6)) {
                        i9 = 16384;
                    } else {
                        i9 = 8192;
                    }
                    i3 |= i9;
                }
                if ((i3 & 9363) != 9362) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA3.e(z7, i3 & 1)) {
                    if (i13 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i4 != 0) {
                        z11 = false;
                    } else {
                        z11 = z4;
                    }
                    if (i6 != 0) {
                        z12 = false;
                    } else {
                        z12 = z5;
                    }
                    if (i8 != 0) {
                        z13 = true;
                    } else {
                        z13 = z6;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    z7 z7Var13 = z7.a;
                    int i111110 = z7.b;
                    PreChatBranding preChat13 = zj0.k.j(z7Var13, mVarA3, i111110).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objN118 = mVarA3.N();
                    if (z14) {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    } else {
                        i11 = 2;
                        objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA3.G(objI);
                    }
                    b2Var = (b2) objI;
                    objN = mVarA3.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                        mVarA3.G(objN);
                    }
                    b2Var2 = (b2) objN;
                    if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                        strA = String.valueOf(h(b2Var2));
                    } else {
                        strA = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i111111 = i3 & 14;
                    String strD13 = xj0.a.d(formField2, mVarA3, i111111);
                    strB = xj0.a.b(formField2, mVarA3, i111111);
                    androidx.compose.ui.e.a aVar1118 = androidx.compose.ui.e.a;
                    androidx.compose.ui.e eVarH13 = i3.h(aVar1118, 0.0f, 1, (Object) null);
                    objN2 = mVarA3.N();
                    if (objN2 == aVar.a()) {
                        objN2 = new Function1() { // from class: vj0.a
                            public final Object invoke(Object obj2) {
                                return e.j((g0) obj2);
                            }
                        };
                        mVarA3.G(objN2);
                    }
                    androidx.compose.ui.e eVarE1117 = g3.u.e(eVarH13, true, (Function1) objN2);
                    androidx.compose.foundation.layout.j jVar13 = androidx.compose.foundation.layout.j.a;
                    androidx.compose.foundation.layout.j.m mVarK13 = jVar13.k();
                    b2.e.a aVar1119 = b2.e.a;
                    i12 = i3;
                    z15 = z11;
                    d0 d0VarA13 = c0.a(mVarK13, aVar1119.k(), mVarA3, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF115 = mVarA3.f();
                    androidx.compose.ui.e eVarE1118 = androidx.compose.ui.c.e(mVarA3, eVarE1117);
                    z2.g.a aVar11110 = z2.g.k0;
                    function0A = aVar11110.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z16 = z13;
                    z4.b(mVarA, d0VarA13, aVar11110.e());
                    z4.b(mVarA, i0VarF115, aVar11110.g());
                    function2B = aVar11110.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE1118, aVar11110.f());
                    androidx.compose.foundation.layout.g0 g0Var13 = androidx.compose.foundation.layout.g0.a;
                    d0 d0VarB13 = c3.b(jVar13.j(), aVar1119.i(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF116 = mVarA3.f();
                    androidx.compose.ui.e eVarE1119 = androidx.compose.ui.c.e(mVarA3, aVar1118);
                    function0A2 = aVar11110.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarB13, aVar11110.e());
                    z4.b(mVarA2, i0VarF116, aVar11110.g());
                    function2B2 = aVar11110.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE1119, aVar11110.f());
                    g3 g3Var13 = g3.a;
                    boolean zH13 = h(b2Var2);
                    i1 i1VarB13 = j1.a.b(preChat13.getPrechatTextActive(), preChat13.getPrechatBorder(), 0L, preChat13.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                    int i111112 = i12 >> 3;
                    androidx.compose.ui.e eVarC13 = l2.r.c(eVar4, mVarA3, i111112 & 14);
                    boolean z2111110 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zP13 = mVarA3.P(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zP13 | z18 | mVarA3.changed(b2Var);
                    Object objN119 = mVarA3.N();
                    if (zChanged) {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    } else {
                        b2Var3 = b2Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: vj0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        mVarA3.G(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z2111111 = z21;
                    boolean z2111112 = z19;
                    boolean z2111113 = z20;
                    p1.f(zH13, (Function1) obj, eVarC13, z2111110, i1VarB13, (f0.m) null, mVarA3, 0, 32);
                    long prechatText13 = zj0.k.j(z7Var13, mVarA3, i111110).getPreChat().getPrechatText();
                    zChanged2 = mVarA3.changed(strB);
                    objN3 = mVarA3.N();
                    if (zChanged2) {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    } else {
                        objN3 = new Function1() { // from class: vj0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (g0) obj2);
                            }
                        };
                        mVarA3.G(objN3);
                    }
                    jg.j(strD13, g3.u.f(aVar1118, z2111113, (Function1) objN3, 1, preChatField2), prechatText13, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                    mVarA3.i();
                    PreChatErrorType preChatErrorTypeF13 = f(b2Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z2111112, preChatErrorTypeF13, strA2, 0L, 0L, mVarA3, i111112 & 112, 49);
                    z8 = z2111112;
                    mVarA3 = mVarA3;
                    mVarA3.i();
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z10 = z2111111;
                    z9 = z12;
                    eVar3 = eVar4;
                } else {
                    mVarA3.n();
                    eVar3 = eVar2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                w3VarC = mVarA3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: vj0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            z6 = z3;
            if ((i3 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA3.e(z7, i3 & 1)) {
                if (i13 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                if (i6 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i8 != 0) {
                    z13 = true;
                } else {
                    z13 = z6;
                }
                if (n1.w.P()) {
                    n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                }
                z7 z7Var14 = z7.a;
                int i111113 = z7.b;
                PreChatBranding preChat14 = zj0.k.j(z7Var14, mVarA3, i111113).getPreChat();
                i10 = i3 & 896;
                if (i10 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                Object objN1110 = mVarA3.N();
                if (z14) {
                    i11 = 2;
                    objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA3.G(objI);
                } else {
                    i11 = 2;
                    objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA3.G(objI);
                }
                b2Var = (b2) objI;
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                    mVarA3.G(objN);
                }
                b2Var2 = (b2) objN;
                if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                    strA = String.valueOf(h(b2Var2));
                } else {
                    strA = l2.k.a(StringCompanionObject.INSTANCE);
                }
                formField2.setUserInput(strA);
                int i111114 = i3 & 14;
                String strD14 = xj0.a.d(formField2, mVarA3, i111114);
                strB = xj0.a.b(formField2, mVarA3, i111114);
                androidx.compose.ui.e.a aVar11111 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH14 = i3.h(aVar11111, 0.0f, 1, (Object) null);
                objN2 = mVarA3.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: vj0.a
                        public final Object invoke(Object obj2) {
                            return e.j((g0) obj2);
                        }
                    };
                    mVarA3.G(objN2);
                }
                androidx.compose.ui.e eVarE11110 = g3.u.e(eVarH14, true, (Function1) objN2);
                androidx.compose.foundation.layout.j jVar14 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK14 = jVar14.k();
                b2.e.a aVar11112 = b2.e.a;
                i12 = i3;
                z15 = z11;
                d0 d0VarA14 = c0.a(mVarK14, aVar11112.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF117 = mVarA3.f();
                androidx.compose.ui.e eVarE11111 = androidx.compose.ui.c.e(mVarA3, eVarE11110);
                z2.g.a aVar11113 = z2.g.k0;
                function0A = aVar11113.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z16 = z13;
                z4.b(mVarA, d0VarA14, aVar11113.e());
                z4.b(mVarA, i0VarF117, aVar11113.g());
                function2B = aVar11113.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE11111, aVar11113.f());
                androidx.compose.foundation.layout.g0 g0Var14 = androidx.compose.foundation.layout.g0.a;
                d0 d0VarB14 = c3.b(jVar14.j(), aVar11112.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF118 = mVarA3.f();
                androidx.compose.ui.e eVarE11112 = androidx.compose.ui.c.e(mVarA3, aVar11111);
                function0A2 = aVar11113.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB14, aVar11113.e());
                z4.b(mVarA2, i0VarF118, aVar11113.g());
                function2B2 = aVar11113.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE11112, aVar11113.f());
                g3 g3Var14 = g3.a;
                boolean zH14 = h(b2Var2);
                i1 i1VarB14 = j1.a.b(preChat14.getPrechatTextActive(), preChat14.getPrechatBorder(), 0L, preChat14.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                int i111115 = i12 >> 3;
                androidx.compose.ui.e eVarC14 = l2.r.c(eVar4, mVarA3, i111115 & 14);
                boolean z2111114 = !z12;
                if ((i12 & 57344) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zP14 = mVarA3.P(formField2) | z17;
                if (i10 == 256) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zChanged = zP14 | z18 | mVarA3.changed(b2Var);
                Object objN1111 = mVarA3.N();
                if (zChanged) {
                    b2Var3 = b2Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: vj0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    mVarA3.G(obj);
                } else {
                    b2Var3 = b2Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: vj0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    mVarA3.G(obj);
                }
                preChatField2 = preChatField;
                boolean z2111115 = z21;
                boolean z2111116 = z19;
                boolean z2111117 = z20;
                p1.f(zH14, (Function1) obj, eVarC14, z2111114, i1VarB14, (f0.m) null, mVarA3, 0, 32);
                long prechatText14 = zj0.k.j(z7Var14, mVarA3, i111113).getPreChat().getPrechatText();
                zChanged2 = mVarA3.changed(strB);
                objN3 = mVarA3.N();
                if (zChanged2) {
                    objN3 = new Function1() { // from class: vj0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (g0) obj2);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: vj0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (g0) obj2);
                        }
                    };
                    mVarA3.G(objN3);
                }
                jg.j(strD14, g3.u.f(aVar11111, z2111117, (Function1) objN3, 1, preChatField2), prechatText14, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                mVarA3.i();
                PreChatErrorType preChatErrorTypeF14 = f(b2Var3);
                if (formField2 instanceof PreChatField) {
                    preChatField3 = (PreChatField) formField2;
                } else {
                    preChatField3 = preChatField2;
                }
                if (preChatField3 != null) {
                    strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                } else {
                    strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                }
                w.c(null, z2111116, preChatErrorTypeF14, strA2, 0L, 0L, mVarA3, i111115 & 112, 49);
                z8 = z2111116;
                mVarA3 = mVarA3;
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                z10 = z2111115;
                z9 = z12;
                eVar3 = eVar4;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: vj0.d
                    public final Object invoke(Object obj2, Object obj3) {
                        return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z5 = z2;
        i8 = i2 & 16;
        if (i8 != 0) {
            if ((i & 24576) == 0) {
                z6 = z3;
                if (mVarA3.t(z6)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i3 |= i9;
            }
            if ((i3 & 9363) != 9362) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA3.e(z7, i3 & 1)) {
                if (i13 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i4 != 0) {
                    z11 = false;
                } else {
                    z11 = z4;
                }
                if (i6 != 0) {
                    z12 = false;
                } else {
                    z12 = z5;
                }
                if (i8 != 0) {
                    z13 = true;
                } else {
                    z13 = z6;
                }
                if (n1.w.P()) {
                    n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                }
                z7 z7Var15 = z7.a;
                int i111116 = z7.b;
                PreChatBranding preChat15 = zj0.k.j(z7Var15, mVarA3, i111116).getPreChat();
                i10 = i3 & 896;
                if (i10 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                Object objN1112 = mVarA3.N();
                if (z14) {
                    i11 = 2;
                    objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA3.G(objI);
                } else {
                    i11 = 2;
                    objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA3.G(objI);
                }
                b2Var = (b2) objI;
                objN = mVarA3.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                    mVarA3.G(objN);
                }
                b2Var2 = (b2) objN;
                if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                    strA = String.valueOf(h(b2Var2));
                } else {
                    strA = l2.k.a(StringCompanionObject.INSTANCE);
                }
                formField2.setUserInput(strA);
                int i111117 = i3 & 14;
                String strD15 = xj0.a.d(formField2, mVarA3, i111117);
                strB = xj0.a.b(formField2, mVarA3, i111117);
                androidx.compose.ui.e.a aVar11114 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH15 = i3.h(aVar11114, 0.0f, 1, (Object) null);
                objN2 = mVarA3.N();
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: vj0.a
                        public final Object invoke(Object obj2) {
                            return e.j((g0) obj2);
                        }
                    };
                    mVarA3.G(objN2);
                }
                androidx.compose.ui.e eVarE11113 = g3.u.e(eVarH15, true, (Function1) objN2);
                androidx.compose.foundation.layout.j jVar15 = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK15 = jVar15.k();
                b2.e.a aVar11115 = b2.e.a;
                i12 = i3;
                z15 = z11;
                d0 d0VarA15 = c0.a(mVarK15, aVar11115.k(), mVarA3, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF119 = mVarA3.f();
                androidx.compose.ui.e eVarE11114 = androidx.compose.ui.c.e(mVarA3, eVarE11113);
                z2.g.a aVar11116 = z2.g.k0;
                function0A = aVar11116.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z16 = z13;
                z4.b(mVarA, d0VarA15, aVar11116.e());
                z4.b(mVarA, i0VarF119, aVar11116.g());
                function2B = aVar11116.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE11114, aVar11116.f());
                androidx.compose.foundation.layout.g0 g0Var15 = androidx.compose.foundation.layout.g0.a;
                d0 d0VarB15 = c3.b(jVar15.j(), aVar11115.i(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF1110 = mVarA3.f();
                androidx.compose.ui.e eVarE11115 = androidx.compose.ui.c.e(mVarA3, aVar11114);
                function0A2 = aVar11116.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarB15, aVar11116.e());
                z4.b(mVarA2, i0VarF1110, aVar11116.g());
                function2B2 = aVar11116.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE11115, aVar11116.f());
                g3 g3Var15 = g3.a;
                boolean zH15 = h(b2Var2);
                i1 i1VarB15 = j1.a.b(preChat15.getPrechatTextActive(), preChat15.getPrechatBorder(), 0L, preChat15.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
                int i111118 = i12 >> 3;
                androidx.compose.ui.e eVarC15 = l2.r.c(eVar4, mVarA3, i111118 & 14);
                boolean z2111118 = !z12;
                if ((i12 & 57344) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zP15 = mVarA3.P(formField2) | z17;
                if (i10 == 256) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zChanged = zP15 | z18 | mVarA3.changed(b2Var);
                Object objN1113 = mVarA3.N();
                if (zChanged) {
                    b2Var3 = b2Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: vj0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    mVarA3.G(obj);
                } else {
                    b2Var3 = b2Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: vj0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    mVarA3.G(obj);
                }
                preChatField2 = preChatField;
                boolean z2111119 = z21;
                boolean z21111110 = z19;
                boolean z21111111 = z20;
                p1.f(zH15, (Function1) obj, eVarC15, z2111118, i1VarB15, (f0.m) null, mVarA3, 0, 32);
                long prechatText15 = zj0.k.j(z7Var15, mVarA3, i111116).getPreChat().getPrechatText();
                zChanged2 = mVarA3.changed(strB);
                objN3 = mVarA3.N();
                if (zChanged2) {
                    objN3 = new Function1() { // from class: vj0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (g0) obj2);
                        }
                    };
                    mVarA3.G(objN3);
                } else {
                    objN3 = new Function1() { // from class: vj0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (g0) obj2);
                        }
                    };
                    mVarA3.G(objN3);
                }
                jg.j(strD15, g3.u.f(aVar11114, z21111111, (Function1) objN3, 1, preChatField2), prechatText15, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
                mVarA3.i();
                PreChatErrorType preChatErrorTypeF15 = f(b2Var3);
                if (formField2 instanceof PreChatField) {
                    preChatField3 = (PreChatField) formField2;
                } else {
                    preChatField3 = preChatField2;
                }
                if (preChatField3 != null) {
                    strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                } else {
                    strA2 = l2.k.a(StringCompanionObject.INSTANCE);
                }
                w.c(null, z21111110, preChatErrorTypeF15, strA2, 0L, 0L, mVarA3, i111118 & 112, 49);
                z8 = z21111110;
                mVarA3 = mVarA3;
                mVarA3.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                z10 = z2111119;
                z9 = z12;
                eVar3 = eVar4;
            } else {
                mVarA3.n();
                eVar3 = eVar2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            }
            w3VarC = mVarA3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: vj0.d
                    public final Object invoke(Object obj2, Object obj3) {
                        return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        z6 = z3;
        if ((i3 & 9363) != 9362) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA3.e(z7, i3 & 1)) {
            if (i13 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i4 != 0) {
                z11 = false;
            } else {
                z11 = z4;
            }
            if (i6 != 0) {
                z12 = false;
            } else {
                z12 = z5;
            }
            if (i8 != 0) {
                z13 = true;
            } else {
                z13 = z6;
            }
            if (n1.w.P()) {
                n1.w.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
            }
            z7 z7Var16 = z7.a;
            int i111119 = z7.b;
            PreChatBranding preChat16 = zj0.k.j(z7Var16, mVarA3, i111119).getPreChat();
            i10 = i3 & 896;
            if (i10 == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            Object objN1114 = mVarA3.N();
            if (z14) {
                i11 = 2;
                objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                mVarA3.G(objI);
            } else {
                i11 = 2;
                objI = j4.i(formField2.getErrorType(), (i4) null, 2, (Object) null);
                mVarA3.G(objI);
            }
            b2Var = (b2) objI;
            objN = mVarA3.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.valueOf(xj0.a.a(formField2)), (i4) null, i11, (Object) null);
                mVarA3.G(objN);
            }
            b2Var2 = (b2) objN;
            if (Intrinsics.areEqual(String.valueOf(h(b2Var2)), "true")) {
                strA = String.valueOf(h(b2Var2));
            } else {
                strA = l2.k.a(StringCompanionObject.INSTANCE);
            }
            formField2.setUserInput(strA);
            int i1111110 = i3 & 14;
            String strD16 = xj0.a.d(formField2, mVarA3, i1111110);
            strB = xj0.a.b(formField2, mVarA3, i1111110);
            androidx.compose.ui.e.a aVar11117 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH16 = i3.h(aVar11117, 0.0f, 1, (Object) null);
            objN2 = mVarA3.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: vj0.a
                    public final Object invoke(Object obj2) {
                        return e.j((g0) obj2);
                    }
                };
                mVarA3.G(objN2);
            }
            androidx.compose.ui.e eVarE11116 = g3.u.e(eVarH16, true, (Function1) objN2);
            androidx.compose.foundation.layout.j jVar16 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK16 = jVar16.k();
            b2.e.a aVar11118 = b2.e.a;
            i12 = i3;
            z15 = z11;
            d0 d0VarA16 = c0.a(mVarK16, aVar11118.k(), mVarA3, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            i0 i0VarF1111 = mVarA3.f();
            androidx.compose.ui.e eVarE11117 = androidx.compose.ui.c.e(mVarA3, eVarE11116);
            z2.g.a aVar11119 = z2.g.k0;
            function0A = aVar11119.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z16 = z13;
            z4.b(mVarA, d0VarA16, aVar11119.e());
            z4.b(mVarA, i0VarF1111, aVar11119.g());
            function2B = aVar11119.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE11117, aVar11119.f());
            androidx.compose.foundation.layout.g0 g0Var16 = androidx.compose.foundation.layout.g0.a;
            d0 d0VarB16 = c3.b(jVar16.j(), aVar11118.i(), mVarA3, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            i0 i0VarF1112 = mVarA3.f();
            androidx.compose.ui.e eVarE11118 = androidx.compose.ui.c.e(mVarA3, aVar11117);
            function0A2 = aVar11119.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = z4.a(mVarA3);
            z4.b(mVarA2, d0VarB16, aVar11119.e());
            z4.b(mVarA2, i0VarF1112, aVar11119.g());
            function2B2 = aVar11119.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE11118, aVar11119.f());
            g3 g3Var16 = g3.a;
            boolean zH16 = h(b2Var2);
            i1 i1VarB16 = j1.a.b(preChat16.getPrechatTextActive(), preChat16.getPrechatBorder(), 0L, preChat16.getPrechatDisabled(), 0L, 0L, mVarA3, j1.c << 18, 52);
            int i1111111 = i12 >> 3;
            androidx.compose.ui.e eVarC16 = l2.r.c(eVar4, mVarA3, i1111111 & 14);
            boolean z21111112 = !z12;
            if ((i12 & 57344) == 16384) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean zP16 = mVarA3.P(formField2) | z17;
            if (i10 == 256) {
                z18 = true;
            } else {
                z18 = false;
            }
            zChanged = zP16 | z18 | mVarA3.changed(b2Var);
            Object objN1115 = mVarA3.N();
            if (zChanged) {
                b2Var3 = b2Var;
                z19 = z15;
                preChatField = null;
                z20 = false;
                obj = new Function1() { // from class: vj0.b
                    public final Object invoke(Object obj2) {
                        return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                    }
                };
                z21 = z16;
                formField2 = formField2;
                mVarA3.G(obj);
            } else {
                b2Var3 = b2Var;
                z19 = z15;
                preChatField = null;
                z20 = false;
                obj = new Function1() { // from class: vj0.b
                    public final Object invoke(Object obj2) {
                        return e.k(z16, formField2, z19, b2Var2, b2Var3, ((Boolean) obj2).booleanValue());
                    }
                };
                z21 = z16;
                formField2 = formField2;
                mVarA3.G(obj);
            }
            preChatField2 = preChatField;
            boolean z21111113 = z21;
            boolean z21111114 = z19;
            boolean z21111115 = z20;
            p1.f(zH16, (Function1) obj, eVarC16, z21111112, i1VarB16, (f0.m) null, mVarA3, 0, 32);
            long prechatText16 = zj0.k.j(z7Var16, mVarA3, i111119).getPreChat().getPrechatText();
            zChanged2 = mVarA3.changed(strB);
            objN3 = mVarA3.N();
            if (zChanged2) {
                objN3 = new Function1() { // from class: vj0.c
                    public final Object invoke(Object obj2) {
                        return e.l(strB, (g0) obj2);
                    }
                };
                mVarA3.G(objN3);
            } else {
                objN3 = new Function1() { // from class: vj0.c
                    public final Object invoke(Object obj2) {
                        return e.l(strB, (g0) obj2);
                    }
                };
                mVarA3.G(objN3);
            }
            jg.j(strD16, g3.u.f(aVar11117, z21111115, (Function1) objN3, 1, preChatField2), prechatText16, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (j3.g3) null, mVarA3, 0, 0, 262136);
            mVarA3.i();
            PreChatErrorType preChatErrorTypeF16 = f(b2Var3);
            if (formField2 instanceof PreChatField) {
                preChatField3 = (PreChatField) formField2;
            } else {
                preChatField3 = preChatField2;
            }
            if (preChatField3 != null) {
                strA2 = l2.k.a(StringCompanionObject.INSTANCE);
            } else {
                strA2 = l2.k.a(StringCompanionObject.INSTANCE);
            }
            w.c(null, z21111114, preChatErrorTypeF16, strA2, 0L, 0L, mVarA3, i1111111 & 112, 49);
            z8 = z21111114;
            mVarA3 = mVarA3;
            mVarA3.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            z10 = z21111113;
            z9 = z12;
            eVar3 = eVar4;
        } else {
            mVarA3.n();
            eVar3 = eVar2;
            z8 = z4;
            z9 = z5;
            z10 = z6;
        }
        w3VarC = mVarA3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: vj0.d
                public final Object invoke(Object obj2, Object obj3) {
                    return e.m(formField2, eVar3, z8, z9, z10, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final PreChatErrorType f(b2<PreChatErrorType> b2Var) {
        return (PreChatErrorType) b2Var.getValue();
    }

    private static final void g(b2<PreChatErrorType> b2Var, PreChatErrorType preChatErrorType) {
        b2Var.setValue(preChatErrorType);
    }

    private static final boolean h(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void i(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.l0(g0Var, g3.g.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(boolean z, FormField formField, boolean z2, b2 b2Var, b2 b2Var2, boolean z3) {
        if (z) {
            i(b2Var, z3);
            formField.setUserInput(String.valueOf(z3));
        }
        if (z2) {
            formField.setErrorType(formField.validate());
            g(b2Var2, formField.getErrorType());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(FormField formField, androidx.compose.ui.e eVar, boolean z, boolean z2, boolean z3, int i, int i2, n1.m mVar, int i3) {
        e(formField, eVar, z, z2, z3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
