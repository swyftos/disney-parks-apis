package lk0;

import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import com.salesforce.android.smi.network.data.domain.prechat.FormField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatLabels;
import d3.f0;
import g1.af;
import g1.l1;
import g1.m1;
import g1.s1;
import g1.u7;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q3;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import o0.i3;
import rk0.PreChatBranding;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000e²\u0006\u000e\u0010\f\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\r\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;", "formField", "Landroidx/compose/ui/Modifier;", "modifier", "", "displayValidationErrors", "readOnly", "isEditable", "", "e", "(Lcom/salesforce/android/smi/network/data/domain/prechat/FormField;Landroidx/compose/ui/Modifier;ZZZLandroidx/compose/runtime/Composer;II)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "checkboxState", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void e(FormField formField, Modifier modifier, boolean z, boolean z2, boolean z3, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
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
        final Modifier modifier3;
        final boolean z8;
        final boolean z9;
        final boolean z10;
        d3 d3VarF;
        Modifier modifier4;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        boolean z14;
        int i11;
        Object objI;
        o1 o1Var;
        Object objO;
        Composer.a aVar;
        final o1 o1Var2;
        String strA;
        final String strB;
        Object objO2;
        int i12;
        boolean z15;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        final boolean z16;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        boolean z17;
        boolean z18;
        boolean zChanged;
        final o1 o1Var3;
        Object obj;
        final boolean z19;
        PreChatField preChatField;
        boolean z20;
        boolean z21;
        PreChatField preChatField2;
        boolean zChanged2;
        Object objO3;
        PreChatField preChatField3;
        String strA2;
        PreChatLabels labels;
        final FormField formField2 = formField;
        Intrinsics.checkNotNullParameter(formField2, "formField");
        Composer composerD = composer.D(-370587970);
        if ((i & 6) == 0) {
            i3 = (composerD.R(formField2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i13 = i2 & 2;
        if (i13 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerD.changed(modifier2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    z4 = z;
                    if (composerD.w(z4)) {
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
                        if (composerD.w(z5)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 16;
                    if (i8 != 0) {
                        if ((i & 24576) == 0) {
                            z6 = z3;
                            if (composerD.w(z6)) {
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
                        if (composerD.g(z7, i3 & 1)) {
                            if (i13 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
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
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                            }
                            u7 u7Var = u7.a;
                            int i14 = u7.b;
                            PreChatBranding preChat = pk0.k.j(u7Var, composerD, i14).getPreChat();
                            i10 = i3 & 896;
                            if (i10 == 256) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            Object objO4 = composerD.O();
                            if (!z14 || objO4 == Composer.a.a()) {
                                i11 = 2;
                                objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                                composerD.I(objI);
                            } else {
                                objI = objO4;
                                i11 = 2;
                            }
                            o1Var = (o1) objI;
                            objO = composerD.O();
                            aVar = Composer.a;
                            if (objO == aVar.a()) {
                                objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                                composerD.I(objO);
                            }
                            o1Var2 = (o1) objO;
                            if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                                strA = String.valueOf(h(o1Var2));
                            } else {
                                strA = i2.k.a(StringCompanionObject.INSTANCE);
                            }
                            formField2.setUserInput(strA);
                            int i15 = i3 & 14;
                            String strD = nk0.a.d(formField2, composerD, i15);
                            strB = nk0.a.b(formField2, composerD, i15);
                            Modifier.a aVar2 = Modifier.a;
                            Modifier modifierH = g3.h(aVar2, 0.0f, 1, (Object) null);
                            objO2 = composerD.O();
                            if (objO2 == aVar.a()) {
                                objO2 = new Function1() { // from class: lk0.a
                                    public final Object invoke(Object obj2) {
                                        return e.j((f0) obj2);
                                    }
                                };
                                composerD.I(objO2);
                            }
                            Modifier modifierE = d3.u.e(modifierH, true, (Function1) objO2);
                            androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                            androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                            y1.e.a aVar3 = y1.e.a;
                            i12 = i3;
                            z15 = z11;
                            u2.d0 d0VarA = b0.a(mVarK, aVar3.k(), composerD, 0);
                            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                            c0 c0VarI = composerD.i();
                            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierE);
                            w2.g.a aVar4 = w2.g.y0;
                            function0A = aVar4.a();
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
                            z16 = z13;
                            q3.b(composerA, d0VarA, aVar4.e());
                            q3.b(composerA, c0VarI, aVar4.g());
                            function2B = aVar4.b();
                            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                                composerA.I(Integer.valueOf(iHashCode));
                                composerA.e(Integer.valueOf(iHashCode), function2B);
                            }
                            q3.b(composerA, modifierE2, aVar4.f());
                            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                            u2.d0 d0VarB = b3.b(iVar.j(), aVar3.i(), composerD, 48);
                            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                            c0 c0VarI2 = composerD.i();
                            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, aVar2);
                            function0A2 = aVar4.a();
                            if (composerD.E() == null) {
                                k1.g.d();
                            }
                            composerD.n();
                            if (composerD.C()) {
                                composerD.V(function0A2);
                            } else {
                                composerD.j();
                            }
                            composerA2 = q3.a(composerD);
                            q3.b(composerA2, d0VarB, aVar4.e());
                            q3.b(composerA2, c0VarI2, aVar4.g());
                            function2B2 = aVar4.b();
                            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                                composerA2.I(Integer.valueOf(iHashCode2));
                                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                            }
                            q3.b(composerA2, modifierE3, aVar4.f());
                            f3 f3Var = f3.a;
                            boolean zH = h(o1Var2);
                            l1 l1VarB = m1.a.b(preChat.getPrechatTextActive(), preChat.getPrechatBorder(), 0L, preChat.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                            int i16 = i12 >> 3;
                            Modifier modifierC = i2.r.c(modifier4, composerD, i16 & 14);
                            boolean z22 = !z12;
                            if ((i12 & 57344) == 16384) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            boolean zR = composerD.R(formField2) | z17;
                            if (i10 == 256) {
                                z18 = true;
                            } else {
                                z18 = false;
                            }
                            zChanged = zR | z18 | composerD.changed(o1Var);
                            Object objO5 = composerD.O();
                            if (!zChanged || objO5 == aVar.a()) {
                                o1Var3 = o1Var;
                                z19 = z15;
                                preChatField = null;
                                z20 = false;
                                obj = new Function1() { // from class: lk0.b
                                    public final Object invoke(Object obj2) {
                                        return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                                    }
                                };
                                z21 = z16;
                                formField2 = formField2;
                                composerD.I(obj);
                            } else {
                                o1Var3 = o1Var;
                                obj = objO5;
                                z19 = z15;
                                preChatField = null;
                                z20 = false;
                                z21 = z16;
                            }
                            preChatField2 = preChatField;
                            boolean z23 = z21;
                            boolean z24 = z19;
                            boolean z25 = z20;
                            s1.f(zH, (Function1) obj, modifierC, z22, l1VarB, (e0.m) null, composerD, 0, 32);
                            long prechatText = pk0.k.j(u7Var, composerD, i14).getPreChat().getPrechatText();
                            zChanged2 = composerD.changed(strB);
                            objO3 = composerD.O();
                            if (zChanged2 || objO3 == aVar.a()) {
                                objO3 = new Function1() { // from class: lk0.c
                                    public final Object invoke(Object obj2) {
                                        return e.l(strB, (f0) obj2);
                                    }
                                };
                                composerD.I(objO3);
                            }
                            af.g(strD, d3.u.f(aVar2, z25, (Function1) objO3, 1, preChatField2), prechatText, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                            composerD.l();
                            PreChatErrorType preChatErrorTypeF = f(o1Var3);
                            if (formField2 instanceof PreChatField) {
                                preChatField3 = (PreChatField) formField2;
                            } else {
                                preChatField3 = preChatField2;
                            }
                            if (preChatField3 != null || (labels = preChatField3.getLabels()) == null || (strA2 = labels.getDisplay()) == null) {
                                strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                            }
                            w.c(null, z24, preChatErrorTypeF, strA2, 0L, 0L, composerD, i16 & 112, 49);
                            z8 = z24;
                            composerD = composerD;
                            composerD.l();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            z10 = z23;
                            z9 = z12;
                            modifier3 = modifier4;
                        } else {
                            composerD.r();
                            modifier3 = modifier2;
                            z8 = z4;
                            z9 = z5;
                            z10 = z6;
                        }
                        d3VarF = composerD.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: lk0.d
                                public final Object invoke(Object obj2, Object obj3) {
                                    return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
                    if (composerD.g(z7, i3 & 1)) {
                        if (i13 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                        }
                        u7 u7Var2 = u7.a;
                        int i17 = u7.b;
                        PreChatBranding preChat2 = pk0.k.j(u7Var2, composerD, i17).getPreChat();
                        i10 = i3 & 896;
                        if (i10 == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        Object objO6 = composerD.O();
                        if (z14) {
                            i11 = 2;
                            objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                            composerD.I(objI);
                        } else {
                            i11 = 2;
                            objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                            composerD.I(objI);
                        }
                        o1Var = (o1) objI;
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                            composerD.I(objO);
                        }
                        o1Var2 = (o1) objO;
                        if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                            strA = String.valueOf(h(o1Var2));
                        } else {
                            strA = i2.k.a(StringCompanionObject.INSTANCE);
                        }
                        formField2.setUserInput(strA);
                        int i18 = i3 & 14;
                        String strD2 = nk0.a.d(formField2, composerD, i18);
                        strB = nk0.a.b(formField2, composerD, i18);
                        Modifier.a aVar5 = Modifier.a;
                        Modifier modifierH2 = g3.h(aVar5, 0.0f, 1, (Object) null);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = new Function1() { // from class: lk0.a
                                public final Object invoke(Object obj2) {
                                    return e.j((f0) obj2);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierE4 = d3.u.e(modifierH2, true, (Function1) objO2);
                        androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
                        androidx.compose.foundation.layout.i.m mVarK2 = iVar2.k();
                        y1.e.a aVar6 = y1.e.a;
                        i12 = i3;
                        z15 = z11;
                        u2.d0 d0VarA2 = b0.a(mVarK2, aVar6.k(), composerD, 0);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI3 = composerD.i();
                        Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierE4);
                        w2.g.a aVar7 = w2.g.y0;
                        function0A = aVar7.a();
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
                        z16 = z13;
                        q3.b(composerA, d0VarA2, aVar7.e());
                        q3.b(composerA, c0VarI3, aVar7.g());
                        function2B = aVar7.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE5, aVar7.f());
                        androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                        u2.d0 d0VarB2 = b3.b(iVar2.j(), aVar6.i(), composerD, 48);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI4 = composerD.i();
                        Modifier modifierE6 = androidx.compose.ui.c.e(composerD, aVar5);
                        function0A2 = aVar7.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarB2, aVar7.e());
                        q3.b(composerA2, c0VarI4, aVar7.g());
                        function2B2 = aVar7.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE6, aVar7.f());
                        f3 f3Var2 = f3.a;
                        boolean zH2 = h(o1Var2);
                        l1 l1VarB2 = m1.a.b(preChat2.getPrechatTextActive(), preChat2.getPrechatBorder(), 0L, preChat2.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                        int i19 = i12 >> 3;
                        Modifier modifierC2 = i2.r.c(modifier4, composerD, i19 & 14);
                        boolean z26 = !z12;
                        if ((i12 & 57344) == 16384) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zR2 = composerD.R(formField2) | z17;
                        if (i10 == 256) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zChanged = zR2 | z18 | composerD.changed(o1Var);
                        Object objO7 = composerD.O();
                        if (zChanged) {
                            o1Var3 = o1Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: lk0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            composerD.I(obj);
                        } else {
                            o1Var3 = o1Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: lk0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            composerD.I(obj);
                        }
                        preChatField2 = preChatField;
                        boolean z27 = z21;
                        boolean z28 = z19;
                        boolean z29 = z20;
                        s1.f(zH2, (Function1) obj, modifierC2, z26, l1VarB2, (e0.m) null, composerD, 0, 32);
                        long prechatText2 = pk0.k.j(u7Var2, composerD, i17).getPreChat().getPrechatText();
                        zChanged2 = composerD.changed(strB);
                        objO3 = composerD.O();
                        if (zChanged2) {
                            objO3 = new Function1() { // from class: lk0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (f0) obj2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: lk0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (f0) obj2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        af.g(strD2, d3.u.f(aVar5, z29, (Function1) objO3, 1, preChatField2), prechatText2, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                        composerD.l();
                        PreChatErrorType preChatErrorTypeF2 = f(o1Var3);
                        if (formField2 instanceof PreChatField) {
                            preChatField3 = (PreChatField) formField2;
                        } else {
                            preChatField3 = preChatField2;
                        }
                        if (preChatField3 != null) {
                            strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                        } else {
                            strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                        }
                        w.c(null, z28, preChatErrorTypeF2, strA2, 0L, 0L, composerD, i19 & 112, 49);
                        z8 = z28;
                        composerD = composerD;
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z10 = z27;
                        z9 = z12;
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: lk0.d
                            public final Object invoke(Object obj2, Object obj3) {
                                return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
                        if (composerD.w(z6)) {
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
                    if (composerD.g(z7, i3 & 1)) {
                        if (i13 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                        }
                        u7 u7Var3 = u7.a;
                        int i110 = u7.b;
                        PreChatBranding preChat3 = pk0.k.j(u7Var3, composerD, i110).getPreChat();
                        i10 = i3 & 896;
                        if (i10 == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        Object objO8 = composerD.O();
                        if (z14) {
                            i11 = 2;
                            objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                            composerD.I(objI);
                        } else {
                            i11 = 2;
                            objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                            composerD.I(objI);
                        }
                        o1Var = (o1) objI;
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                            composerD.I(objO);
                        }
                        o1Var2 = (o1) objO;
                        if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                            strA = String.valueOf(h(o1Var2));
                        } else {
                            strA = i2.k.a(StringCompanionObject.INSTANCE);
                        }
                        formField2.setUserInput(strA);
                        int i111 = i3 & 14;
                        String strD3 = nk0.a.d(formField2, composerD, i111);
                        strB = nk0.a.b(formField2, composerD, i111);
                        Modifier.a aVar8 = Modifier.a;
                        Modifier modifierH3 = g3.h(aVar8, 0.0f, 1, (Object) null);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = new Function1() { // from class: lk0.a
                                public final Object invoke(Object obj2) {
                                    return e.j((f0) obj2);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierE7 = d3.u.e(modifierH3, true, (Function1) objO2);
                        androidx.compose.foundation.layout.i iVar3 = androidx.compose.foundation.layout.i.a;
                        androidx.compose.foundation.layout.i.m mVarK3 = iVar3.k();
                        y1.e.a aVar9 = y1.e.a;
                        i12 = i3;
                        z15 = z11;
                        u2.d0 d0VarA3 = b0.a(mVarK3, aVar9.k(), composerD, 0);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI5 = composerD.i();
                        Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierE7);
                        w2.g.a aVar10 = w2.g.y0;
                        function0A = aVar10.a();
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
                        z16 = z13;
                        q3.b(composerA, d0VarA3, aVar10.e());
                        q3.b(composerA, c0VarI5, aVar10.g());
                        function2B = aVar10.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE8, aVar10.f());
                        androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                        u2.d0 d0VarB3 = b3.b(iVar3.j(), aVar9.i(), composerD, 48);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI6 = composerD.i();
                        Modifier modifierE9 = androidx.compose.ui.c.e(composerD, aVar8);
                        function0A2 = aVar10.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarB3, aVar10.e());
                        q3.b(composerA2, c0VarI6, aVar10.g());
                        function2B2 = aVar10.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE9, aVar10.f());
                        f3 f3Var3 = f3.a;
                        boolean zH3 = h(o1Var2);
                        l1 l1VarB3 = m1.a.b(preChat3.getPrechatTextActive(), preChat3.getPrechatBorder(), 0L, preChat3.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                        int i112 = i12 >> 3;
                        Modifier modifierC3 = i2.r.c(modifier4, composerD, i112 & 14);
                        boolean z210 = !z12;
                        if ((i12 & 57344) == 16384) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zR3 = composerD.R(formField2) | z17;
                        if (i10 == 256) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zChanged = zR3 | z18 | composerD.changed(o1Var);
                        Object objO9 = composerD.O();
                        if (zChanged) {
                            o1Var3 = o1Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: lk0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            composerD.I(obj);
                        } else {
                            o1Var3 = o1Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: lk0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            composerD.I(obj);
                        }
                        preChatField2 = preChatField;
                        boolean z211 = z21;
                        boolean z212 = z19;
                        boolean z213 = z20;
                        s1.f(zH3, (Function1) obj, modifierC3, z210, l1VarB3, (e0.m) null, composerD, 0, 32);
                        long prechatText3 = pk0.k.j(u7Var3, composerD, i110).getPreChat().getPrechatText();
                        zChanged2 = composerD.changed(strB);
                        objO3 = composerD.O();
                        if (zChanged2) {
                            objO3 = new Function1() { // from class: lk0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (f0) obj2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: lk0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (f0) obj2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        af.g(strD3, d3.u.f(aVar8, z213, (Function1) objO3, 1, preChatField2), prechatText3, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                        composerD.l();
                        PreChatErrorType preChatErrorTypeF3 = f(o1Var3);
                        if (formField2 instanceof PreChatField) {
                            preChatField3 = (PreChatField) formField2;
                        } else {
                            preChatField3 = preChatField2;
                        }
                        if (preChatField3 != null) {
                            strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                        } else {
                            strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                        }
                        w.c(null, z212, preChatErrorTypeF3, strA2, 0L, 0L, composerD, i112 & 112, 49);
                        z8 = z212;
                        composerD = composerD;
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z10 = z211;
                        z9 = z12;
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: lk0.d
                            public final Object invoke(Object obj2, Object obj3) {
                                return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
                if (composerD.g(z7, i3 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    u7 u7Var4 = u7.a;
                    int i113 = u7.b;
                    PreChatBranding preChat4 = pk0.k.j(u7Var4, composerD, i113).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objO10 = composerD.O();
                    if (z14) {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    } else {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    }
                    o1Var = (o1) objI;
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var2 = (o1) objO;
                    if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                        strA = String.valueOf(h(o1Var2));
                    } else {
                        strA = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i114 = i3 & 14;
                    String strD4 = nk0.a.d(formField2, composerD, i114);
                    strB = nk0.a.b(formField2, composerD, i114);
                    Modifier.a aVar11 = Modifier.a;
                    Modifier modifierH4 = g3.h(aVar11, 0.0f, 1, (Object) null);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: lk0.a
                            public final Object invoke(Object obj2) {
                                return e.j((f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierE10 = d3.u.e(modifierH4, true, (Function1) objO2);
                    androidx.compose.foundation.layout.i iVar4 = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK4 = iVar4.k();
                    y1.e.a aVar12 = y1.e.a;
                    i12 = i3;
                    z15 = z11;
                    u2.d0 d0VarA4 = b0.a(mVarK4, aVar12.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI7 = composerD.i();
                    Modifier modifierE11 = androidx.compose.ui.c.e(composerD, modifierE10);
                    w2.g.a aVar13 = w2.g.y0;
                    function0A = aVar13.a();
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
                    z16 = z13;
                    q3.b(composerA, d0VarA4, aVar13.e());
                    q3.b(composerA, c0VarI7, aVar13.g());
                    function2B = aVar13.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE11, aVar13.f());
                    androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
                    u2.d0 d0VarB4 = b3.b(iVar4.j(), aVar12.i(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI8 = composerD.i();
                    Modifier modifierE12 = androidx.compose.ui.c.e(composerD, aVar11);
                    function0A2 = aVar13.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarB4, aVar13.e());
                    q3.b(composerA2, c0VarI8, aVar13.g());
                    function2B2 = aVar13.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE12, aVar13.f());
                    f3 f3Var4 = f3.a;
                    boolean zH4 = h(o1Var2);
                    l1 l1VarB4 = m1.a.b(preChat4.getPrechatTextActive(), preChat4.getPrechatBorder(), 0L, preChat4.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                    int i115 = i12 >> 3;
                    Modifier modifierC4 = i2.r.c(modifier4, composerD, i115 & 14);
                    boolean z214 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zR4 = composerD.R(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zR4 | z18 | composerD.changed(o1Var);
                    Object objO11 = composerD.O();
                    if (zChanged) {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    } else {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z215 = z21;
                    boolean z216 = z19;
                    boolean z217 = z20;
                    s1.f(zH4, (Function1) obj, modifierC4, z214, l1VarB4, (e0.m) null, composerD, 0, 32);
                    long prechatText4 = pk0.k.j(u7Var4, composerD, i113).getPreChat().getPrechatText();
                    zChanged2 = composerD.changed(strB);
                    objO3 = composerD.O();
                    if (zChanged2) {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    af.g(strD4, d3.u.f(aVar11, z217, (Function1) objO3, 1, preChatField2), prechatText4, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                    composerD.l();
                    PreChatErrorType preChatErrorTypeF4 = f(o1Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z216, preChatErrorTypeF4, strA2, 0L, 0L, composerD, i115 & 112, 49);
                    z8 = z216;
                    composerD = composerD;
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z10 = z215;
                    z9 = z12;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: lk0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            z4 = z;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z5 = z2;
                    if (composerD.w(z5)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z6 = z3;
                        if (composerD.w(z6)) {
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
                    if (composerD.g(z7, i3 & 1)) {
                        if (i13 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                        }
                        u7 u7Var5 = u7.a;
                        int i116 = u7.b;
                        PreChatBranding preChat5 = pk0.k.j(u7Var5, composerD, i116).getPreChat();
                        i10 = i3 & 896;
                        if (i10 == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        Object objO12 = composerD.O();
                        if (z14) {
                            i11 = 2;
                            objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                            composerD.I(objI);
                        } else {
                            i11 = 2;
                            objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                            composerD.I(objI);
                        }
                        o1Var = (o1) objI;
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                            composerD.I(objO);
                        }
                        o1Var2 = (o1) objO;
                        if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                            strA = String.valueOf(h(o1Var2));
                        } else {
                            strA = i2.k.a(StringCompanionObject.INSTANCE);
                        }
                        formField2.setUserInput(strA);
                        int i117 = i3 & 14;
                        String strD5 = nk0.a.d(formField2, composerD, i117);
                        strB = nk0.a.b(formField2, composerD, i117);
                        Modifier.a aVar14 = Modifier.a;
                        Modifier modifierH5 = g3.h(aVar14, 0.0f, 1, (Object) null);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = new Function1() { // from class: lk0.a
                                public final Object invoke(Object obj2) {
                                    return e.j((f0) obj2);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierE13 = d3.u.e(modifierH5, true, (Function1) objO2);
                        androidx.compose.foundation.layout.i iVar5 = androidx.compose.foundation.layout.i.a;
                        androidx.compose.foundation.layout.i.m mVarK5 = iVar5.k();
                        y1.e.a aVar15 = y1.e.a;
                        i12 = i3;
                        z15 = z11;
                        u2.d0 d0VarA5 = b0.a(mVarK5, aVar15.k(), composerD, 0);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI9 = composerD.i();
                        Modifier modifierE14 = androidx.compose.ui.c.e(composerD, modifierE13);
                        w2.g.a aVar16 = w2.g.y0;
                        function0A = aVar16.a();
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
                        z16 = z13;
                        q3.b(composerA, d0VarA5, aVar16.e());
                        q3.b(composerA, c0VarI9, aVar16.g());
                        function2B = aVar16.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE14, aVar16.f());
                        androidx.compose.foundation.layout.f0 f0Var5 = androidx.compose.foundation.layout.f0.a;
                        u2.d0 d0VarB5 = b3.b(iVar5.j(), aVar15.i(), composerD, 48);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI10 = composerD.i();
                        Modifier modifierE15 = androidx.compose.ui.c.e(composerD, aVar14);
                        function0A2 = aVar16.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarB5, aVar16.e());
                        q3.b(composerA2, c0VarI10, aVar16.g());
                        function2B2 = aVar16.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE15, aVar16.f());
                        f3 f3Var5 = f3.a;
                        boolean zH5 = h(o1Var2);
                        l1 l1VarB5 = m1.a.b(preChat5.getPrechatTextActive(), preChat5.getPrechatBorder(), 0L, preChat5.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                        int i118 = i12 >> 3;
                        Modifier modifierC5 = i2.r.c(modifier4, composerD, i118 & 14);
                        boolean z218 = !z12;
                        if ((i12 & 57344) == 16384) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zR5 = composerD.R(formField2) | z17;
                        if (i10 == 256) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zChanged = zR5 | z18 | composerD.changed(o1Var);
                        Object objO13 = composerD.O();
                        if (zChanged) {
                            o1Var3 = o1Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: lk0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            composerD.I(obj);
                        } else {
                            o1Var3 = o1Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: lk0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            composerD.I(obj);
                        }
                        preChatField2 = preChatField;
                        boolean z219 = z21;
                        boolean z2110 = z19;
                        boolean z2111 = z20;
                        s1.f(zH5, (Function1) obj, modifierC5, z218, l1VarB5, (e0.m) null, composerD, 0, 32);
                        long prechatText5 = pk0.k.j(u7Var5, composerD, i116).getPreChat().getPrechatText();
                        zChanged2 = composerD.changed(strB);
                        objO3 = composerD.O();
                        if (zChanged2) {
                            objO3 = new Function1() { // from class: lk0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (f0) obj2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: lk0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (f0) obj2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        af.g(strD5, d3.u.f(aVar14, z2111, (Function1) objO3, 1, preChatField2), prechatText5, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                        composerD.l();
                        PreChatErrorType preChatErrorTypeF5 = f(o1Var3);
                        if (formField2 instanceof PreChatField) {
                            preChatField3 = (PreChatField) formField2;
                        } else {
                            preChatField3 = preChatField2;
                        }
                        if (preChatField3 != null) {
                            strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                        } else {
                            strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                        }
                        w.c(null, z2110, preChatErrorTypeF5, strA2, 0L, 0L, composerD, i118 & 112, 49);
                        z8 = z2110;
                        composerD = composerD;
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z10 = z219;
                        z9 = z12;
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: lk0.d
                            public final Object invoke(Object obj2, Object obj3) {
                                return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
                if (composerD.g(z7, i3 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    u7 u7Var6 = u7.a;
                    int i119 = u7.b;
                    PreChatBranding preChat6 = pk0.k.j(u7Var6, composerD, i119).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objO14 = composerD.O();
                    if (z14) {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    } else {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    }
                    o1Var = (o1) objI;
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var2 = (o1) objO;
                    if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                        strA = String.valueOf(h(o1Var2));
                    } else {
                        strA = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i1110 = i3 & 14;
                    String strD6 = nk0.a.d(formField2, composerD, i1110);
                    strB = nk0.a.b(formField2, composerD, i1110);
                    Modifier.a aVar17 = Modifier.a;
                    Modifier modifierH6 = g3.h(aVar17, 0.0f, 1, (Object) null);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: lk0.a
                            public final Object invoke(Object obj2) {
                                return e.j((f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierE16 = d3.u.e(modifierH6, true, (Function1) objO2);
                    androidx.compose.foundation.layout.i iVar6 = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK6 = iVar6.k();
                    y1.e.a aVar18 = y1.e.a;
                    i12 = i3;
                    z15 = z11;
                    u2.d0 d0VarA6 = b0.a(mVarK6, aVar18.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI11 = composerD.i();
                    Modifier modifierE17 = androidx.compose.ui.c.e(composerD, modifierE16);
                    w2.g.a aVar19 = w2.g.y0;
                    function0A = aVar19.a();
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
                    z16 = z13;
                    q3.b(composerA, d0VarA6, aVar19.e());
                    q3.b(composerA, c0VarI11, aVar19.g());
                    function2B = aVar19.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE17, aVar19.f());
                    androidx.compose.foundation.layout.f0 f0Var6 = androidx.compose.foundation.layout.f0.a;
                    u2.d0 d0VarB6 = b3.b(iVar6.j(), aVar18.i(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI12 = composerD.i();
                    Modifier modifierE18 = androidx.compose.ui.c.e(composerD, aVar17);
                    function0A2 = aVar19.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarB6, aVar19.e());
                    q3.b(composerA2, c0VarI12, aVar19.g());
                    function2B2 = aVar19.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE18, aVar19.f());
                    f3 f3Var6 = f3.a;
                    boolean zH6 = h(o1Var2);
                    l1 l1VarB6 = m1.a.b(preChat6.getPrechatTextActive(), preChat6.getPrechatBorder(), 0L, preChat6.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                    int i1111 = i12 >> 3;
                    Modifier modifierC6 = i2.r.c(modifier4, composerD, i1111 & 14);
                    boolean z2112 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zR6 = composerD.R(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zR6 | z18 | composerD.changed(o1Var);
                    Object objO15 = composerD.O();
                    if (zChanged) {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    } else {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z2113 = z21;
                    boolean z2114 = z19;
                    boolean z2115 = z20;
                    s1.f(zH6, (Function1) obj, modifierC6, z2112, l1VarB6, (e0.m) null, composerD, 0, 32);
                    long prechatText6 = pk0.k.j(u7Var6, composerD, i119).getPreChat().getPrechatText();
                    zChanged2 = composerD.changed(strB);
                    objO3 = composerD.O();
                    if (zChanged2) {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    af.g(strD6, d3.u.f(aVar17, z2115, (Function1) objO3, 1, preChatField2), prechatText6, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                    composerD.l();
                    PreChatErrorType preChatErrorTypeF6 = f(o1Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z2114, preChatErrorTypeF6, strA2, 0L, 0L, composerD, i1111 & 112, 49);
                    z8 = z2114;
                    composerD = composerD;
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z10 = z2113;
                    z9 = z12;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: lk0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
                    if (composerD.w(z6)) {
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
                if (composerD.g(z7, i3 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    u7 u7Var7 = u7.a;
                    int i1112 = u7.b;
                    PreChatBranding preChat7 = pk0.k.j(u7Var7, composerD, i1112).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objO16 = composerD.O();
                    if (z14) {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    } else {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    }
                    o1Var = (o1) objI;
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var2 = (o1) objO;
                    if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                        strA = String.valueOf(h(o1Var2));
                    } else {
                        strA = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i1113 = i3 & 14;
                    String strD7 = nk0.a.d(formField2, composerD, i1113);
                    strB = nk0.a.b(formField2, composerD, i1113);
                    Modifier.a aVar110 = Modifier.a;
                    Modifier modifierH7 = g3.h(aVar110, 0.0f, 1, (Object) null);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: lk0.a
                            public final Object invoke(Object obj2) {
                                return e.j((f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierE19 = d3.u.e(modifierH7, true, (Function1) objO2);
                    androidx.compose.foundation.layout.i iVar7 = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK7 = iVar7.k();
                    y1.e.a aVar111 = y1.e.a;
                    i12 = i3;
                    z15 = z11;
                    u2.d0 d0VarA7 = b0.a(mVarK7, aVar111.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI13 = composerD.i();
                    Modifier modifierE110 = androidx.compose.ui.c.e(composerD, modifierE19);
                    w2.g.a aVar112 = w2.g.y0;
                    function0A = aVar112.a();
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
                    z16 = z13;
                    q3.b(composerA, d0VarA7, aVar112.e());
                    q3.b(composerA, c0VarI13, aVar112.g());
                    function2B = aVar112.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE110, aVar112.f());
                    androidx.compose.foundation.layout.f0 f0Var7 = androidx.compose.foundation.layout.f0.a;
                    u2.d0 d0VarB7 = b3.b(iVar7.j(), aVar111.i(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI14 = composerD.i();
                    Modifier modifierE111 = androidx.compose.ui.c.e(composerD, aVar110);
                    function0A2 = aVar112.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarB7, aVar112.e());
                    q3.b(composerA2, c0VarI14, aVar112.g());
                    function2B2 = aVar112.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE111, aVar112.f());
                    f3 f3Var7 = f3.a;
                    boolean zH7 = h(o1Var2);
                    l1 l1VarB7 = m1.a.b(preChat7.getPrechatTextActive(), preChat7.getPrechatBorder(), 0L, preChat7.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                    int i1114 = i12 >> 3;
                    Modifier modifierC7 = i2.r.c(modifier4, composerD, i1114 & 14);
                    boolean z2116 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zR7 = composerD.R(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zR7 | z18 | composerD.changed(o1Var);
                    Object objO17 = composerD.O();
                    if (zChanged) {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    } else {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z2117 = z21;
                    boolean z2118 = z19;
                    boolean z2119 = z20;
                    s1.f(zH7, (Function1) obj, modifierC7, z2116, l1VarB7, (e0.m) null, composerD, 0, 32);
                    long prechatText7 = pk0.k.j(u7Var7, composerD, i1112).getPreChat().getPrechatText();
                    zChanged2 = composerD.changed(strB);
                    objO3 = composerD.O();
                    if (zChanged2) {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    af.g(strD7, d3.u.f(aVar110, z2119, (Function1) objO3, 1, preChatField2), prechatText7, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                    composerD.l();
                    PreChatErrorType preChatErrorTypeF7 = f(o1Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z2118, preChatErrorTypeF7, strA2, 0L, 0L, composerD, i1114 & 112, 49);
                    z8 = z2118;
                    composerD = composerD;
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z10 = z2117;
                    z9 = z12;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: lk0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
            if (composerD.g(z7, i3 & 1)) {
                if (i13 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                }
                u7 u7Var8 = u7.a;
                int i1115 = u7.b;
                PreChatBranding preChat8 = pk0.k.j(u7Var8, composerD, i1115).getPreChat();
                i10 = i3 & 896;
                if (i10 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                Object objO18 = composerD.O();
                if (z14) {
                    i11 = 2;
                    objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objI);
                } else {
                    i11 = 2;
                    objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objI);
                }
                o1Var = (o1) objI;
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                    composerD.I(objO);
                }
                o1Var2 = (o1) objO;
                if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                    strA = String.valueOf(h(o1Var2));
                } else {
                    strA = i2.k.a(StringCompanionObject.INSTANCE);
                }
                formField2.setUserInput(strA);
                int i1116 = i3 & 14;
                String strD8 = nk0.a.d(formField2, composerD, i1116);
                strB = nk0.a.b(formField2, composerD, i1116);
                Modifier.a aVar113 = Modifier.a;
                Modifier modifierH8 = g3.h(aVar113, 0.0f, 1, (Object) null);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: lk0.a
                        public final Object invoke(Object obj2) {
                            return e.j((f0) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierE112 = d3.u.e(modifierH8, true, (Function1) objO2);
                androidx.compose.foundation.layout.i iVar8 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK8 = iVar8.k();
                y1.e.a aVar114 = y1.e.a;
                i12 = i3;
                z15 = z11;
                u2.d0 d0VarA8 = b0.a(mVarK8, aVar114.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI15 = composerD.i();
                Modifier modifierE113 = androidx.compose.ui.c.e(composerD, modifierE112);
                w2.g.a aVar115 = w2.g.y0;
                function0A = aVar115.a();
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
                z16 = z13;
                q3.b(composerA, d0VarA8, aVar115.e());
                q3.b(composerA, c0VarI15, aVar115.g());
                function2B = aVar115.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE113, aVar115.f());
                androidx.compose.foundation.layout.f0 f0Var8 = androidx.compose.foundation.layout.f0.a;
                u2.d0 d0VarB8 = b3.b(iVar8.j(), aVar114.i(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI16 = composerD.i();
                Modifier modifierE114 = androidx.compose.ui.c.e(composerD, aVar113);
                function0A2 = aVar115.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB8, aVar115.e());
                q3.b(composerA2, c0VarI16, aVar115.g());
                function2B2 = aVar115.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE114, aVar115.f());
                f3 f3Var8 = f3.a;
                boolean zH8 = h(o1Var2);
                l1 l1VarB8 = m1.a.b(preChat8.getPrechatTextActive(), preChat8.getPrechatBorder(), 0L, preChat8.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                int i1117 = i12 >> 3;
                Modifier modifierC8 = i2.r.c(modifier4, composerD, i1117 & 14);
                boolean z21110 = !z12;
                if ((i12 & 57344) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zR8 = composerD.R(formField2) | z17;
                if (i10 == 256) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zChanged = zR8 | z18 | composerD.changed(o1Var);
                Object objO19 = composerD.O();
                if (zChanged) {
                    o1Var3 = o1Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: lk0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    composerD.I(obj);
                } else {
                    o1Var3 = o1Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: lk0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    composerD.I(obj);
                }
                preChatField2 = preChatField;
                boolean z21111 = z21;
                boolean z21112 = z19;
                boolean z21113 = z20;
                s1.f(zH8, (Function1) obj, modifierC8, z21110, l1VarB8, (e0.m) null, composerD, 0, 32);
                long prechatText8 = pk0.k.j(u7Var8, composerD, i1115).getPreChat().getPrechatText();
                zChanged2 = composerD.changed(strB);
                objO3 = composerD.O();
                if (zChanged2) {
                    objO3 = new Function1() { // from class: lk0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: lk0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                af.g(strD8, d3.u.f(aVar113, z21113, (Function1) objO3, 1, preChatField2), prechatText8, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                composerD.l();
                PreChatErrorType preChatErrorTypeF8 = f(o1Var3);
                if (formField2 instanceof PreChatField) {
                    preChatField3 = (PreChatField) formField2;
                } else {
                    preChatField3 = preChatField2;
                }
                if (preChatField3 != null) {
                    strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                } else {
                    strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                }
                w.c(null, z21112, preChatErrorTypeF8, strA2, 0L, 0L, composerD, i1117 & 112, 49);
                z8 = z21112;
                composerD = composerD;
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z10 = z21111;
                z9 = z12;
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: lk0.d
                    public final Object invoke(Object obj2, Object obj3) {
                        return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                z4 = z;
                if (composerD.w(z4)) {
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
                    if (composerD.w(z5)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 16;
                if (i8 != 0) {
                    if ((i & 24576) == 0) {
                        z6 = z3;
                        if (composerD.w(z6)) {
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
                    if (composerD.g(z7, i3 & 1)) {
                        if (i13 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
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
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                        }
                        u7 u7Var9 = u7.a;
                        int i1118 = u7.b;
                        PreChatBranding preChat9 = pk0.k.j(u7Var9, composerD, i1118).getPreChat();
                        i10 = i3 & 896;
                        if (i10 == 256) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        Object objO110 = composerD.O();
                        if (z14) {
                            i11 = 2;
                            objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                            composerD.I(objI);
                        } else {
                            i11 = 2;
                            objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                            composerD.I(objI);
                        }
                        o1Var = (o1) objI;
                        objO = composerD.O();
                        aVar = Composer.a;
                        if (objO == aVar.a()) {
                            objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                            composerD.I(objO);
                        }
                        o1Var2 = (o1) objO;
                        if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                            strA = String.valueOf(h(o1Var2));
                        } else {
                            strA = i2.k.a(StringCompanionObject.INSTANCE);
                        }
                        formField2.setUserInput(strA);
                        int i1119 = i3 & 14;
                        String strD9 = nk0.a.d(formField2, composerD, i1119);
                        strB = nk0.a.b(formField2, composerD, i1119);
                        Modifier.a aVar116 = Modifier.a;
                        Modifier modifierH9 = g3.h(aVar116, 0.0f, 1, (Object) null);
                        objO2 = composerD.O();
                        if (objO2 == aVar.a()) {
                            objO2 = new Function1() { // from class: lk0.a
                                public final Object invoke(Object obj2) {
                                    return e.j((f0) obj2);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierE115 = d3.u.e(modifierH9, true, (Function1) objO2);
                        androidx.compose.foundation.layout.i iVar9 = androidx.compose.foundation.layout.i.a;
                        androidx.compose.foundation.layout.i.m mVarK9 = iVar9.k();
                        y1.e.a aVar117 = y1.e.a;
                        i12 = i3;
                        z15 = z11;
                        u2.d0 d0VarA9 = b0.a(mVarK9, aVar117.k(), composerD, 0);
                        iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI17 = composerD.i();
                        Modifier modifierE116 = androidx.compose.ui.c.e(composerD, modifierE115);
                        w2.g.a aVar118 = w2.g.y0;
                        function0A = aVar118.a();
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
                        z16 = z13;
                        q3.b(composerA, d0VarA9, aVar118.e());
                        q3.b(composerA, c0VarI17, aVar118.g());
                        function2B = aVar118.b();
                        if (composerA.C()) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        } else {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE116, aVar118.f());
                        androidx.compose.foundation.layout.f0 f0Var9 = androidx.compose.foundation.layout.f0.a;
                        u2.d0 d0VarB9 = b3.b(iVar9.j(), aVar117.i(), composerD, 48);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        c0 c0VarI18 = composerD.i();
                        Modifier modifierE117 = androidx.compose.ui.c.e(composerD, aVar116);
                        function0A2 = aVar118.a();
                        if (composerD.E() == null) {
                            k1.g.d();
                        }
                        composerD.n();
                        if (composerD.C()) {
                            composerD.V(function0A2);
                        } else {
                            composerD.j();
                        }
                        composerA2 = q3.a(composerD);
                        q3.b(composerA2, d0VarB9, aVar118.e());
                        q3.b(composerA2, c0VarI18, aVar118.g());
                        function2B2 = aVar118.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE117, aVar118.f());
                        f3 f3Var9 = f3.a;
                        boolean zH9 = h(o1Var2);
                        l1 l1VarB9 = m1.a.b(preChat9.getPrechatTextActive(), preChat9.getPrechatBorder(), 0L, preChat9.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                        int i11110 = i12 >> 3;
                        Modifier modifierC9 = i2.r.c(modifier4, composerD, i11110 & 14);
                        boolean z21114 = !z12;
                        if ((i12 & 57344) == 16384) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        boolean zR9 = composerD.R(formField2) | z17;
                        if (i10 == 256) {
                            z18 = true;
                        } else {
                            z18 = false;
                        }
                        zChanged = zR9 | z18 | composerD.changed(o1Var);
                        Object objO111 = composerD.O();
                        if (zChanged) {
                            o1Var3 = o1Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: lk0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            composerD.I(obj);
                        } else {
                            o1Var3 = o1Var;
                            z19 = z15;
                            preChatField = null;
                            z20 = false;
                            obj = new Function1() { // from class: lk0.b
                                public final Object invoke(Object obj2) {
                                    return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                                }
                            };
                            z21 = z16;
                            formField2 = formField2;
                            composerD.I(obj);
                        }
                        preChatField2 = preChatField;
                        boolean z21115 = z21;
                        boolean z21116 = z19;
                        boolean z21117 = z20;
                        s1.f(zH9, (Function1) obj, modifierC9, z21114, l1VarB9, (e0.m) null, composerD, 0, 32);
                        long prechatText9 = pk0.k.j(u7Var9, composerD, i1118).getPreChat().getPrechatText();
                        zChanged2 = composerD.changed(strB);
                        objO3 = composerD.O();
                        if (zChanged2) {
                            objO3 = new Function1() { // from class: lk0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (f0) obj2);
                                }
                            };
                            composerD.I(objO3);
                        } else {
                            objO3 = new Function1() { // from class: lk0.c
                                public final Object invoke(Object obj2) {
                                    return e.l(strB, (f0) obj2);
                                }
                            };
                            composerD.I(objO3);
                        }
                        af.g(strD9, d3.u.f(aVar116, z21117, (Function1) objO3, 1, preChatField2), prechatText9, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                        composerD.l();
                        PreChatErrorType preChatErrorTypeF9 = f(o1Var3);
                        if (formField2 instanceof PreChatField) {
                            preChatField3 = (PreChatField) formField2;
                        } else {
                            preChatField3 = preChatField2;
                        }
                        if (preChatField3 != null) {
                            strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                        } else {
                            strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                        }
                        w.c(null, z21116, preChatErrorTypeF9, strA2, 0L, 0L, composerD, i11110 & 112, 49);
                        z8 = z21116;
                        composerD = composerD;
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        z10 = z21115;
                        z9 = z12;
                        modifier3 = modifier4;
                    } else {
                        composerD.r();
                        modifier3 = modifier2;
                        z8 = z4;
                        z9 = z5;
                        z10 = z6;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: lk0.d
                            public final Object invoke(Object obj2, Object obj3) {
                                return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
                if (composerD.g(z7, i3 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    u7 u7Var10 = u7.a;
                    int i11111 = u7.b;
                    PreChatBranding preChat10 = pk0.k.j(u7Var10, composerD, i11111).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objO112 = composerD.O();
                    if (z14) {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    } else {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    }
                    o1Var = (o1) objI;
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var2 = (o1) objO;
                    if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                        strA = String.valueOf(h(o1Var2));
                    } else {
                        strA = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i11112 = i3 & 14;
                    String strD10 = nk0.a.d(formField2, composerD, i11112);
                    strB = nk0.a.b(formField2, composerD, i11112);
                    Modifier.a aVar119 = Modifier.a;
                    Modifier modifierH10 = g3.h(aVar119, 0.0f, 1, (Object) null);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: lk0.a
                            public final Object invoke(Object obj2) {
                                return e.j((f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierE118 = d3.u.e(modifierH10, true, (Function1) objO2);
                    androidx.compose.foundation.layout.i iVar10 = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK10 = iVar10.k();
                    y1.e.a aVar1110 = y1.e.a;
                    i12 = i3;
                    z15 = z11;
                    u2.d0 d0VarA10 = b0.a(mVarK10, aVar1110.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI19 = composerD.i();
                    Modifier modifierE119 = androidx.compose.ui.c.e(composerD, modifierE118);
                    w2.g.a aVar1111 = w2.g.y0;
                    function0A = aVar1111.a();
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
                    z16 = z13;
                    q3.b(composerA, d0VarA10, aVar1111.e());
                    q3.b(composerA, c0VarI19, aVar1111.g());
                    function2B = aVar1111.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE119, aVar1111.f());
                    androidx.compose.foundation.layout.f0 f0Var10 = androidx.compose.foundation.layout.f0.a;
                    u2.d0 d0VarB10 = b3.b(iVar10.j(), aVar1110.i(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI110 = composerD.i();
                    Modifier modifierE1110 = androidx.compose.ui.c.e(composerD, aVar119);
                    function0A2 = aVar1111.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarB10, aVar1111.e());
                    q3.b(composerA2, c0VarI110, aVar1111.g());
                    function2B2 = aVar1111.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE1110, aVar1111.f());
                    f3 f3Var10 = f3.a;
                    boolean zH10 = h(o1Var2);
                    l1 l1VarB10 = m1.a.b(preChat10.getPrechatTextActive(), preChat10.getPrechatBorder(), 0L, preChat10.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                    int i11113 = i12 >> 3;
                    Modifier modifierC10 = i2.r.c(modifier4, composerD, i11113 & 14);
                    boolean z21118 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zR10 = composerD.R(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zR10 | z18 | composerD.changed(o1Var);
                    Object objO113 = composerD.O();
                    if (zChanged) {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    } else {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z21119 = z21;
                    boolean z211110 = z19;
                    boolean z211111 = z20;
                    s1.f(zH10, (Function1) obj, modifierC10, z21118, l1VarB10, (e0.m) null, composerD, 0, 32);
                    long prechatText10 = pk0.k.j(u7Var10, composerD, i11111).getPreChat().getPrechatText();
                    zChanged2 = composerD.changed(strB);
                    objO3 = composerD.O();
                    if (zChanged2) {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    af.g(strD10, d3.u.f(aVar119, z211111, (Function1) objO3, 1, preChatField2), prechatText10, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                    composerD.l();
                    PreChatErrorType preChatErrorTypeF10 = f(o1Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z211110, preChatErrorTypeF10, strA2, 0L, 0L, composerD, i11113 & 112, 49);
                    z8 = z211110;
                    composerD = composerD;
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z10 = z21119;
                    z9 = z12;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: lk0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
                    if (composerD.w(z6)) {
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
                if (composerD.g(z7, i3 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    u7 u7Var11 = u7.a;
                    int i11114 = u7.b;
                    PreChatBranding preChat11 = pk0.k.j(u7Var11, composerD, i11114).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objO114 = composerD.O();
                    if (z14) {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    } else {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    }
                    o1Var = (o1) objI;
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var2 = (o1) objO;
                    if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                        strA = String.valueOf(h(o1Var2));
                    } else {
                        strA = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i11115 = i3 & 14;
                    String strD11 = nk0.a.d(formField2, composerD, i11115);
                    strB = nk0.a.b(formField2, composerD, i11115);
                    Modifier.a aVar1112 = Modifier.a;
                    Modifier modifierH11 = g3.h(aVar1112, 0.0f, 1, (Object) null);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: lk0.a
                            public final Object invoke(Object obj2) {
                                return e.j((f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierE1111 = d3.u.e(modifierH11, true, (Function1) objO2);
                    androidx.compose.foundation.layout.i iVar11 = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK11 = iVar11.k();
                    y1.e.a aVar1113 = y1.e.a;
                    i12 = i3;
                    z15 = z11;
                    u2.d0 d0VarA11 = b0.a(mVarK11, aVar1113.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI111 = composerD.i();
                    Modifier modifierE1112 = androidx.compose.ui.c.e(composerD, modifierE1111);
                    w2.g.a aVar1114 = w2.g.y0;
                    function0A = aVar1114.a();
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
                    z16 = z13;
                    q3.b(composerA, d0VarA11, aVar1114.e());
                    q3.b(composerA, c0VarI111, aVar1114.g());
                    function2B = aVar1114.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE1112, aVar1114.f());
                    androidx.compose.foundation.layout.f0 f0Var11 = androidx.compose.foundation.layout.f0.a;
                    u2.d0 d0VarB11 = b3.b(iVar11.j(), aVar1113.i(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI112 = composerD.i();
                    Modifier modifierE1113 = androidx.compose.ui.c.e(composerD, aVar1112);
                    function0A2 = aVar1114.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarB11, aVar1114.e());
                    q3.b(composerA2, c0VarI112, aVar1114.g());
                    function2B2 = aVar1114.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE1113, aVar1114.f());
                    f3 f3Var11 = f3.a;
                    boolean zH11 = h(o1Var2);
                    l1 l1VarB11 = m1.a.b(preChat11.getPrechatTextActive(), preChat11.getPrechatBorder(), 0L, preChat11.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                    int i11116 = i12 >> 3;
                    Modifier modifierC11 = i2.r.c(modifier4, composerD, i11116 & 14);
                    boolean z211112 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zR11 = composerD.R(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zR11 | z18 | composerD.changed(o1Var);
                    Object objO115 = composerD.O();
                    if (zChanged) {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    } else {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z211113 = z21;
                    boolean z211114 = z19;
                    boolean z211115 = z20;
                    s1.f(zH11, (Function1) obj, modifierC11, z211112, l1VarB11, (e0.m) null, composerD, 0, 32);
                    long prechatText11 = pk0.k.j(u7Var11, composerD, i11114).getPreChat().getPrechatText();
                    zChanged2 = composerD.changed(strB);
                    objO3 = composerD.O();
                    if (zChanged2) {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    af.g(strD11, d3.u.f(aVar1112, z211115, (Function1) objO3, 1, preChatField2), prechatText11, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                    composerD.l();
                    PreChatErrorType preChatErrorTypeF11 = f(o1Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z211114, preChatErrorTypeF11, strA2, 0L, 0L, composerD, i11116 & 112, 49);
                    z8 = z211114;
                    composerD = composerD;
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z10 = z211113;
                    z9 = z12;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: lk0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
            if (composerD.g(z7, i3 & 1)) {
                if (i13 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                }
                u7 u7Var12 = u7.a;
                int i11117 = u7.b;
                PreChatBranding preChat12 = pk0.k.j(u7Var12, composerD, i11117).getPreChat();
                i10 = i3 & 896;
                if (i10 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                Object objO116 = composerD.O();
                if (z14) {
                    i11 = 2;
                    objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objI);
                } else {
                    i11 = 2;
                    objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objI);
                }
                o1Var = (o1) objI;
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                    composerD.I(objO);
                }
                o1Var2 = (o1) objO;
                if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                    strA = String.valueOf(h(o1Var2));
                } else {
                    strA = i2.k.a(StringCompanionObject.INSTANCE);
                }
                formField2.setUserInput(strA);
                int i11118 = i3 & 14;
                String strD12 = nk0.a.d(formField2, composerD, i11118);
                strB = nk0.a.b(formField2, composerD, i11118);
                Modifier.a aVar1115 = Modifier.a;
                Modifier modifierH12 = g3.h(aVar1115, 0.0f, 1, (Object) null);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: lk0.a
                        public final Object invoke(Object obj2) {
                            return e.j((f0) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierE1114 = d3.u.e(modifierH12, true, (Function1) objO2);
                androidx.compose.foundation.layout.i iVar12 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK12 = iVar12.k();
                y1.e.a aVar1116 = y1.e.a;
                i12 = i3;
                z15 = z11;
                u2.d0 d0VarA12 = b0.a(mVarK12, aVar1116.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI113 = composerD.i();
                Modifier modifierE1115 = androidx.compose.ui.c.e(composerD, modifierE1114);
                w2.g.a aVar1117 = w2.g.y0;
                function0A = aVar1117.a();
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
                z16 = z13;
                q3.b(composerA, d0VarA12, aVar1117.e());
                q3.b(composerA, c0VarI113, aVar1117.g());
                function2B = aVar1117.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE1115, aVar1117.f());
                androidx.compose.foundation.layout.f0 f0Var12 = androidx.compose.foundation.layout.f0.a;
                u2.d0 d0VarB12 = b3.b(iVar12.j(), aVar1116.i(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI114 = composerD.i();
                Modifier modifierE1116 = androidx.compose.ui.c.e(composerD, aVar1115);
                function0A2 = aVar1117.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB12, aVar1117.e());
                q3.b(composerA2, c0VarI114, aVar1117.g());
                function2B2 = aVar1117.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE1116, aVar1117.f());
                f3 f3Var12 = f3.a;
                boolean zH12 = h(o1Var2);
                l1 l1VarB12 = m1.a.b(preChat12.getPrechatTextActive(), preChat12.getPrechatBorder(), 0L, preChat12.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                int i11119 = i12 >> 3;
                Modifier modifierC12 = i2.r.c(modifier4, composerD, i11119 & 14);
                boolean z211116 = !z12;
                if ((i12 & 57344) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zR12 = composerD.R(formField2) | z17;
                if (i10 == 256) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zChanged = zR12 | z18 | composerD.changed(o1Var);
                Object objO117 = composerD.O();
                if (zChanged) {
                    o1Var3 = o1Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: lk0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    composerD.I(obj);
                } else {
                    o1Var3 = o1Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: lk0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    composerD.I(obj);
                }
                preChatField2 = preChatField;
                boolean z211117 = z21;
                boolean z211118 = z19;
                boolean z211119 = z20;
                s1.f(zH12, (Function1) obj, modifierC12, z211116, l1VarB12, (e0.m) null, composerD, 0, 32);
                long prechatText12 = pk0.k.j(u7Var12, composerD, i11117).getPreChat().getPrechatText();
                zChanged2 = composerD.changed(strB);
                objO3 = composerD.O();
                if (zChanged2) {
                    objO3 = new Function1() { // from class: lk0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: lk0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                af.g(strD12, d3.u.f(aVar1115, z211119, (Function1) objO3, 1, preChatField2), prechatText12, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                composerD.l();
                PreChatErrorType preChatErrorTypeF12 = f(o1Var3);
                if (formField2 instanceof PreChatField) {
                    preChatField3 = (PreChatField) formField2;
                } else {
                    preChatField3 = preChatField2;
                }
                if (preChatField3 != null) {
                    strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                } else {
                    strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                }
                w.c(null, z211118, preChatErrorTypeF12, strA2, 0L, 0L, composerD, i11119 & 112, 49);
                z8 = z211118;
                composerD = composerD;
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z10 = z211117;
                z9 = z12;
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: lk0.d
                    public final Object invoke(Object obj2, Object obj3) {
                        return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z4 = z;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                z5 = z2;
                if (composerD.w(z5)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            i8 = i2 & 16;
            if (i8 != 0) {
                if ((i & 24576) == 0) {
                    z6 = z3;
                    if (composerD.w(z6)) {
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
                if (composerD.g(z7, i3 & 1)) {
                    if (i13 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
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
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                    }
                    u7 u7Var13 = u7.a;
                    int i111110 = u7.b;
                    PreChatBranding preChat13 = pk0.k.j(u7Var13, composerD, i111110).getPreChat();
                    i10 = i3 & 896;
                    if (i10 == 256) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    Object objO118 = composerD.O();
                    if (z14) {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    } else {
                        i11 = 2;
                        objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objI);
                    }
                    o1Var = (o1) objI;
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var2 = (o1) objO;
                    if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                        strA = String.valueOf(h(o1Var2));
                    } else {
                        strA = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    formField2.setUserInput(strA);
                    int i111111 = i3 & 14;
                    String strD13 = nk0.a.d(formField2, composerD, i111111);
                    strB = nk0.a.b(formField2, composerD, i111111);
                    Modifier.a aVar1118 = Modifier.a;
                    Modifier modifierH13 = g3.h(aVar1118, 0.0f, 1, (Object) null);
                    objO2 = composerD.O();
                    if (objO2 == aVar.a()) {
                        objO2 = new Function1() { // from class: lk0.a
                            public final Object invoke(Object obj2) {
                                return e.j((f0) obj2);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierE1117 = d3.u.e(modifierH13, true, (Function1) objO2);
                    androidx.compose.foundation.layout.i iVar13 = androidx.compose.foundation.layout.i.a;
                    androidx.compose.foundation.layout.i.m mVarK13 = iVar13.k();
                    y1.e.a aVar1119 = y1.e.a;
                    i12 = i3;
                    z15 = z11;
                    u2.d0 d0VarA13 = b0.a(mVarK13, aVar1119.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI115 = composerD.i();
                    Modifier modifierE1118 = androidx.compose.ui.c.e(composerD, modifierE1117);
                    w2.g.a aVar11110 = w2.g.y0;
                    function0A = aVar11110.a();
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
                    z16 = z13;
                    q3.b(composerA, d0VarA13, aVar11110.e());
                    q3.b(composerA, c0VarI115, aVar11110.g());
                    function2B = aVar11110.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE1118, aVar11110.f());
                    androidx.compose.foundation.layout.f0 f0Var13 = androidx.compose.foundation.layout.f0.a;
                    u2.d0 d0VarB13 = b3.b(iVar13.j(), aVar1119.i(), composerD, 48);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI116 = composerD.i();
                    Modifier modifierE1119 = androidx.compose.ui.c.e(composerD, aVar1118);
                    function0A2 = aVar11110.a();
                    if (composerD.E() == null) {
                        k1.g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A2);
                    } else {
                        composerD.j();
                    }
                    composerA2 = q3.a(composerD);
                    q3.b(composerA2, d0VarB13, aVar11110.e());
                    q3.b(composerA2, c0VarI116, aVar11110.g());
                    function2B2 = aVar11110.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE1119, aVar11110.f());
                    f3 f3Var13 = f3.a;
                    boolean zH13 = h(o1Var2);
                    l1 l1VarB13 = m1.a.b(preChat13.getPrechatTextActive(), preChat13.getPrechatBorder(), 0L, preChat13.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                    int i111112 = i12 >> 3;
                    Modifier modifierC13 = i2.r.c(modifier4, composerD, i111112 & 14);
                    boolean z2111110 = !z12;
                    if ((i12 & 57344) == 16384) {
                        z17 = true;
                    } else {
                        z17 = false;
                    }
                    boolean zR13 = composerD.R(formField2) | z17;
                    if (i10 == 256) {
                        z18 = true;
                    } else {
                        z18 = false;
                    }
                    zChanged = zR13 | z18 | composerD.changed(o1Var);
                    Object objO119 = composerD.O();
                    if (zChanged) {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    } else {
                        o1Var3 = o1Var;
                        z19 = z15;
                        preChatField = null;
                        z20 = false;
                        obj = new Function1() { // from class: lk0.b
                            public final Object invoke(Object obj2) {
                                return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                            }
                        };
                        z21 = z16;
                        formField2 = formField2;
                        composerD.I(obj);
                    }
                    preChatField2 = preChatField;
                    boolean z2111111 = z21;
                    boolean z2111112 = z19;
                    boolean z2111113 = z20;
                    s1.f(zH13, (Function1) obj, modifierC13, z2111110, l1VarB13, (e0.m) null, composerD, 0, 32);
                    long prechatText13 = pk0.k.j(u7Var13, composerD, i111110).getPreChat().getPrechatText();
                    zChanged2 = composerD.changed(strB);
                    objO3 = composerD.O();
                    if (zChanged2) {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: lk0.c
                            public final Object invoke(Object obj2) {
                                return e.l(strB, (f0) obj2);
                            }
                        };
                        composerD.I(objO3);
                    }
                    af.g(strD13, d3.u.f(aVar1118, z2111113, (Function1) objO3, 1, preChatField2), prechatText13, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                    composerD.l();
                    PreChatErrorType preChatErrorTypeF13 = f(o1Var3);
                    if (formField2 instanceof PreChatField) {
                        preChatField3 = (PreChatField) formField2;
                    } else {
                        preChatField3 = preChatField2;
                    }
                    if (preChatField3 != null) {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    } else {
                        strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                    }
                    w.c(null, z2111112, preChatErrorTypeF13, strA2, 0L, 0L, composerD, i111112 & 112, 49);
                    z8 = z2111112;
                    composerD = composerD;
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    z10 = z2111111;
                    z9 = z12;
                    modifier3 = modifier4;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    z8 = z4;
                    z9 = z5;
                    z10 = z6;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: lk0.d
                        public final Object invoke(Object obj2, Object obj3) {
                            return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
            if (composerD.g(z7, i3 & 1)) {
                if (i13 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                }
                u7 u7Var14 = u7.a;
                int i111113 = u7.b;
                PreChatBranding preChat14 = pk0.k.j(u7Var14, composerD, i111113).getPreChat();
                i10 = i3 & 896;
                if (i10 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                Object objO1110 = composerD.O();
                if (z14) {
                    i11 = 2;
                    objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objI);
                } else {
                    i11 = 2;
                    objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objI);
                }
                o1Var = (o1) objI;
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                    composerD.I(objO);
                }
                o1Var2 = (o1) objO;
                if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                    strA = String.valueOf(h(o1Var2));
                } else {
                    strA = i2.k.a(StringCompanionObject.INSTANCE);
                }
                formField2.setUserInput(strA);
                int i111114 = i3 & 14;
                String strD14 = nk0.a.d(formField2, composerD, i111114);
                strB = nk0.a.b(formField2, composerD, i111114);
                Modifier.a aVar11111 = Modifier.a;
                Modifier modifierH14 = g3.h(aVar11111, 0.0f, 1, (Object) null);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: lk0.a
                        public final Object invoke(Object obj2) {
                            return e.j((f0) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierE11110 = d3.u.e(modifierH14, true, (Function1) objO2);
                androidx.compose.foundation.layout.i iVar14 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK14 = iVar14.k();
                y1.e.a aVar11112 = y1.e.a;
                i12 = i3;
                z15 = z11;
                u2.d0 d0VarA14 = b0.a(mVarK14, aVar11112.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI117 = composerD.i();
                Modifier modifierE11111 = androidx.compose.ui.c.e(composerD, modifierE11110);
                w2.g.a aVar11113 = w2.g.y0;
                function0A = aVar11113.a();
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
                z16 = z13;
                q3.b(composerA, d0VarA14, aVar11113.e());
                q3.b(composerA, c0VarI117, aVar11113.g());
                function2B = aVar11113.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE11111, aVar11113.f());
                androidx.compose.foundation.layout.f0 f0Var14 = androidx.compose.foundation.layout.f0.a;
                u2.d0 d0VarB14 = b3.b(iVar14.j(), aVar11112.i(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI118 = composerD.i();
                Modifier modifierE11112 = androidx.compose.ui.c.e(composerD, aVar11111);
                function0A2 = aVar11113.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB14, aVar11113.e());
                q3.b(composerA2, c0VarI118, aVar11113.g());
                function2B2 = aVar11113.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE11112, aVar11113.f());
                f3 f3Var14 = f3.a;
                boolean zH14 = h(o1Var2);
                l1 l1VarB14 = m1.a.b(preChat14.getPrechatTextActive(), preChat14.getPrechatBorder(), 0L, preChat14.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                int i111115 = i12 >> 3;
                Modifier modifierC14 = i2.r.c(modifier4, composerD, i111115 & 14);
                boolean z2111114 = !z12;
                if ((i12 & 57344) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zR14 = composerD.R(formField2) | z17;
                if (i10 == 256) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zChanged = zR14 | z18 | composerD.changed(o1Var);
                Object objO1111 = composerD.O();
                if (zChanged) {
                    o1Var3 = o1Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: lk0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    composerD.I(obj);
                } else {
                    o1Var3 = o1Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: lk0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    composerD.I(obj);
                }
                preChatField2 = preChatField;
                boolean z2111115 = z21;
                boolean z2111116 = z19;
                boolean z2111117 = z20;
                s1.f(zH14, (Function1) obj, modifierC14, z2111114, l1VarB14, (e0.m) null, composerD, 0, 32);
                long prechatText14 = pk0.k.j(u7Var14, composerD, i111113).getPreChat().getPrechatText();
                zChanged2 = composerD.changed(strB);
                objO3 = composerD.O();
                if (zChanged2) {
                    objO3 = new Function1() { // from class: lk0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: lk0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                af.g(strD14, d3.u.f(aVar11111, z2111117, (Function1) objO3, 1, preChatField2), prechatText14, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                composerD.l();
                PreChatErrorType preChatErrorTypeF14 = f(o1Var3);
                if (formField2 instanceof PreChatField) {
                    preChatField3 = (PreChatField) formField2;
                } else {
                    preChatField3 = preChatField2;
                }
                if (preChatField3 != null) {
                    strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                } else {
                    strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                }
                w.c(null, z2111116, preChatErrorTypeF14, strA2, 0L, 0L, composerD, i111115 & 112, 49);
                z8 = z2111116;
                composerD = composerD;
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z10 = z2111115;
                z9 = z12;
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: lk0.d
                    public final Object invoke(Object obj2, Object obj3) {
                        return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
                if (composerD.w(z6)) {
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
            if (composerD.g(z7, i3 & 1)) {
                if (i13 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
                }
                u7 u7Var15 = u7.a;
                int i111116 = u7.b;
                PreChatBranding preChat15 = pk0.k.j(u7Var15, composerD, i111116).getPreChat();
                i10 = i3 & 896;
                if (i10 == 256) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                Object objO1112 = composerD.O();
                if (z14) {
                    i11 = 2;
                    objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objI);
                } else {
                    i11 = 2;
                    objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objI);
                }
                o1Var = (o1) objI;
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                    composerD.I(objO);
                }
                o1Var2 = (o1) objO;
                if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                    strA = String.valueOf(h(o1Var2));
                } else {
                    strA = i2.k.a(StringCompanionObject.INSTANCE);
                }
                formField2.setUserInput(strA);
                int i111117 = i3 & 14;
                String strD15 = nk0.a.d(formField2, composerD, i111117);
                strB = nk0.a.b(formField2, composerD, i111117);
                Modifier.a aVar11114 = Modifier.a;
                Modifier modifierH15 = g3.h(aVar11114, 0.0f, 1, (Object) null);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: lk0.a
                        public final Object invoke(Object obj2) {
                            return e.j((f0) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierE11113 = d3.u.e(modifierH15, true, (Function1) objO2);
                androidx.compose.foundation.layout.i iVar15 = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK15 = iVar15.k();
                y1.e.a aVar11115 = y1.e.a;
                i12 = i3;
                z15 = z11;
                u2.d0 d0VarA15 = b0.a(mVarK15, aVar11115.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI119 = composerD.i();
                Modifier modifierE11114 = androidx.compose.ui.c.e(composerD, modifierE11113);
                w2.g.a aVar11116 = w2.g.y0;
                function0A = aVar11116.a();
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
                z16 = z13;
                q3.b(composerA, d0VarA15, aVar11116.e());
                q3.b(composerA, c0VarI119, aVar11116.g());
                function2B = aVar11116.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE11114, aVar11116.f());
                androidx.compose.foundation.layout.f0 f0Var15 = androidx.compose.foundation.layout.f0.a;
                u2.d0 d0VarB15 = b3.b(iVar15.j(), aVar11115.i(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI1110 = composerD.i();
                Modifier modifierE11115 = androidx.compose.ui.c.e(composerD, aVar11114);
                function0A2 = aVar11116.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB15, aVar11116.e());
                q3.b(composerA2, c0VarI1110, aVar11116.g());
                function2B2 = aVar11116.b();
                if (composerA2.C()) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE11115, aVar11116.f());
                f3 f3Var15 = f3.a;
                boolean zH15 = h(o1Var2);
                l1 l1VarB15 = m1.a.b(preChat15.getPrechatTextActive(), preChat15.getPrechatBorder(), 0L, preChat15.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
                int i111118 = i12 >> 3;
                Modifier modifierC15 = i2.r.c(modifier4, composerD, i111118 & 14);
                boolean z2111118 = !z12;
                if ((i12 & 57344) == 16384) {
                    z17 = true;
                } else {
                    z17 = false;
                }
                boolean zR15 = composerD.R(formField2) | z17;
                if (i10 == 256) {
                    z18 = true;
                } else {
                    z18 = false;
                }
                zChanged = zR15 | z18 | composerD.changed(o1Var);
                Object objO1113 = composerD.O();
                if (zChanged) {
                    o1Var3 = o1Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: lk0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    composerD.I(obj);
                } else {
                    o1Var3 = o1Var;
                    z19 = z15;
                    preChatField = null;
                    z20 = false;
                    obj = new Function1() { // from class: lk0.b
                        public final Object invoke(Object obj2) {
                            return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    z21 = z16;
                    formField2 = formField2;
                    composerD.I(obj);
                }
                preChatField2 = preChatField;
                boolean z2111119 = z21;
                boolean z21111110 = z19;
                boolean z21111111 = z20;
                s1.f(zH15, (Function1) obj, modifierC15, z2111118, l1VarB15, (e0.m) null, composerD, 0, 32);
                long prechatText15 = pk0.k.j(u7Var15, composerD, i111116).getPreChat().getPrechatText();
                zChanged2 = composerD.changed(strB);
                objO3 = composerD.O();
                if (zChanged2) {
                    objO3 = new Function1() { // from class: lk0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: lk0.c
                        public final Object invoke(Object obj2) {
                            return e.l(strB, (f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                }
                af.g(strD15, d3.u.f(aVar11114, z21111111, (Function1) objO3, 1, preChatField2), prechatText15, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
                composerD.l();
                PreChatErrorType preChatErrorTypeF15 = f(o1Var3);
                if (formField2 instanceof PreChatField) {
                    preChatField3 = (PreChatField) formField2;
                } else {
                    preChatField3 = preChatField2;
                }
                if (preChatField3 != null) {
                    strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                } else {
                    strA2 = i2.k.a(StringCompanionObject.INSTANCE);
                }
                w.c(null, z21111110, preChatErrorTypeF15, strA2, 0L, 0L, composerD, i111118 & 112, 49);
                z8 = z21111110;
                composerD = composerD;
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                z10 = z2111119;
                z9 = z12;
                modifier3 = modifier4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                z8 = z4;
                z9 = z5;
                z10 = z6;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: lk0.d
                    public final Object invoke(Object obj2, Object obj3) {
                        return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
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
        if (composerD.g(z7, i3 & 1)) {
            if (i13 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-370587970, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormCheckbox (FormCheckbox.kt:42)");
            }
            u7 u7Var16 = u7.a;
            int i111119 = u7.b;
            PreChatBranding preChat16 = pk0.k.j(u7Var16, composerD, i111119).getPreChat();
            i10 = i3 & 896;
            if (i10 == 256) {
                z14 = true;
            } else {
                z14 = false;
            }
            Object objO1114 = composerD.O();
            if (z14) {
                i11 = 2;
                objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                composerD.I(objI);
            } else {
                i11 = 2;
                objI = d0.i(formField2.getErrorType(), (l3) null, 2, (Object) null);
                composerD.I(objI);
            }
            o1Var = (o1) objI;
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.valueOf(nk0.a.a(formField2)), (l3) null, i11, (Object) null);
                composerD.I(objO);
            }
            o1Var2 = (o1) objO;
            if (Intrinsics.areEqual(String.valueOf(h(o1Var2)), "true")) {
                strA = String.valueOf(h(o1Var2));
            } else {
                strA = i2.k.a(StringCompanionObject.INSTANCE);
            }
            formField2.setUserInput(strA);
            int i1111110 = i3 & 14;
            String strD16 = nk0.a.d(formField2, composerD, i1111110);
            strB = nk0.a.b(formField2, composerD, i1111110);
            Modifier.a aVar11117 = Modifier.a;
            Modifier modifierH16 = g3.h(aVar11117, 0.0f, 1, (Object) null);
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: lk0.a
                    public final Object invoke(Object obj2) {
                        return e.j((f0) obj2);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierE11116 = d3.u.e(modifierH16, true, (Function1) objO2);
            androidx.compose.foundation.layout.i iVar16 = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK16 = iVar16.k();
            y1.e.a aVar11118 = y1.e.a;
            i12 = i3;
            z15 = z11;
            u2.d0 d0VarA16 = b0.a(mVarK16, aVar11118.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI1111 = composerD.i();
            Modifier modifierE11117 = androidx.compose.ui.c.e(composerD, modifierE11116);
            w2.g.a aVar11119 = w2.g.y0;
            function0A = aVar11119.a();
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
            z16 = z13;
            q3.b(composerA, d0VarA16, aVar11119.e());
            q3.b(composerA, c0VarI1111, aVar11119.g());
            function2B = aVar11119.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE11117, aVar11119.f());
            androidx.compose.foundation.layout.f0 f0Var16 = androidx.compose.foundation.layout.f0.a;
            u2.d0 d0VarB16 = b3.b(iVar16.j(), aVar11118.i(), composerD, 48);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI1112 = composerD.i();
            Modifier modifierE11118 = androidx.compose.ui.c.e(composerD, aVar11117);
            function0A2 = aVar11119.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB16, aVar11119.e());
            q3.b(composerA2, c0VarI1112, aVar11119.g());
            function2B2 = aVar11119.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE11118, aVar11119.f());
            f3 f3Var16 = f3.a;
            boolean zH16 = h(o1Var2);
            l1 l1VarB16 = m1.a.b(preChat16.getPrechatTextActive(), preChat16.getPrechatBorder(), 0L, preChat16.getPrechatDisabled(), 0L, 0L, composerD, m1.c << 18, 52);
            int i1111111 = i12 >> 3;
            Modifier modifierC16 = i2.r.c(modifier4, composerD, i1111111 & 14);
            boolean z21111112 = !z12;
            if ((i12 & 57344) == 16384) {
                z17 = true;
            } else {
                z17 = false;
            }
            boolean zR16 = composerD.R(formField2) | z17;
            if (i10 == 256) {
                z18 = true;
            } else {
                z18 = false;
            }
            zChanged = zR16 | z18 | composerD.changed(o1Var);
            Object objO1115 = composerD.O();
            if (zChanged) {
                o1Var3 = o1Var;
                z19 = z15;
                preChatField = null;
                z20 = false;
                obj = new Function1() { // from class: lk0.b
                    public final Object invoke(Object obj2) {
                        return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                    }
                };
                z21 = z16;
                formField2 = formField2;
                composerD.I(obj);
            } else {
                o1Var3 = o1Var;
                z19 = z15;
                preChatField = null;
                z20 = false;
                obj = new Function1() { // from class: lk0.b
                    public final Object invoke(Object obj2) {
                        return e.k(z16, formField2, z19, o1Var2, o1Var3, ((Boolean) obj2).booleanValue());
                    }
                };
                z21 = z16;
                formField2 = formField2;
                composerD.I(obj);
            }
            preChatField2 = preChatField;
            boolean z21111113 = z21;
            boolean z21111114 = z19;
            boolean z21111115 = z20;
            s1.f(zH16, (Function1) obj, modifierC16, z21111112, l1VarB16, (e0.m) null, composerD, 0, 32);
            long prechatText16 = pk0.k.j(u7Var16, composerD, i111119).getPreChat().getPrechatText();
            zChanged2 = composerD.changed(strB);
            objO3 = composerD.O();
            if (zChanged2) {
                objO3 = new Function1() { // from class: lk0.c
                    public final Object invoke(Object obj2) {
                        return e.l(strB, (f0) obj2);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: lk0.c
                    public final Object invoke(Object obj2) {
                        return e.l(strB, (f0) obj2);
                    }
                };
                composerD.I(objO3);
            }
            af.g(strD16, d3.u.f(aVar11117, z21111115, (Function1) objO3, 1, preChatField2), prechatText16, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 0, 0, 262136);
            composerD.l();
            PreChatErrorType preChatErrorTypeF16 = f(o1Var3);
            if (formField2 instanceof PreChatField) {
                preChatField3 = (PreChatField) formField2;
            } else {
                preChatField3 = preChatField2;
            }
            if (preChatField3 != null) {
                strA2 = i2.k.a(StringCompanionObject.INSTANCE);
            } else {
                strA2 = i2.k.a(StringCompanionObject.INSTANCE);
            }
            w.c(null, z21111114, preChatErrorTypeF16, strA2, 0L, 0L, composerD, i1111111 & 112, 49);
            z8 = z21111114;
            composerD = composerD;
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            z10 = z21111113;
            z9 = z12;
            modifier3 = modifier4;
        } else {
            composerD.r();
            modifier3 = modifier2;
            z8 = z4;
            z9 = z5;
            z10 = z6;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: lk0.d
                public final Object invoke(Object obj2, Object obj3) {
                    return e.m(formField2, modifier3, z8, z9, z10, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final PreChatErrorType f(o1<PreChatErrorType> o1Var) {
        return (PreChatErrorType) o1Var.getValue();
    }

    private static final void g(o1<PreChatErrorType> o1Var, PreChatErrorType preChatErrorType) {
        o1Var.setValue(preChatErrorType);
    }

    private static final boolean h(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void i(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.j0(f0Var, d3.g.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(boolean z, FormField formField, boolean z2, o1 o1Var, o1 o1Var2, boolean z3) {
        if (z) {
            i(o1Var, z3);
            formField.setUserInput(String.valueOf(z3));
        }
        if (z2) {
            formField.setErrorType(formField.validate());
            g(o1Var2, formField.getErrorType());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(FormField formField, Modifier modifier, boolean z, boolean z2, boolean z3, int i, int i2, Composer composer, int i3) {
        e(formField, modifier, z, z2, z3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
