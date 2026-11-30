package mk0;

import a1.o2;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.v2;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.he;
import g1.q9;
import g1.u7;
import g1.x9;
import g3.x2;
import g3.y2;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import l3.e1;
import l3.l0;
import l3.t0;
import l3.u;
import lk0.w;
import o0.i3;
import o0.m2;
import o0.n2;
import rk0.PreChatBranding;
import s1.v;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aE\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatField", "", "readOnly", "displayValidationErrors", "Lo0/m2;", "keyboardActions", "Ll3/u;", "imeOptions", "", "g", "(Landroidx/compose/ui/Modifier;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;ZZLo0/m2;Ll3/u;Landroidx/compose/runtime/Composer;II)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreChatTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreChatTextField.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/fields/PreChatTextFieldKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,180:1\n1282#2,6:181\n1282#2,6:187\n1282#2,6:231\n1282#2,6:237\n1282#2,6:250\n87#3:193\n83#3,10:194\n94#3:246\n87#3:256\n84#3,9:257\n94#3:297\n80#4,6:204\n87#4,3:219\n90#4,2:228\n94#4:245\n80#4,6:266\n87#4,3:281\n90#4,2:290\n94#4:296\n391#5,9:210\n400#5:230\n401#5,2:243\n391#5,9:272\n400#5:292\n401#5,2:294\n4360#6,6:222\n4360#6,6:284\n85#7:247\n117#7,2:248\n1#8:293\n*S KotlinDebug\n*F\n+ 1 PreChatTextField.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/fields/PreChatTextFieldKt\n*L\n55#1:181,6\n64#1:187,6\n76#1:231,6\n104#1:237,6\n116#1:250,6\n71#1:193\n71#1:194,10\n71#1:246\n127#1:256\n127#1:257,9\n127#1:297\n71#1:204,6\n71#1:219,3\n71#1:228,2\n71#1:245\n127#1:266,6\n127#1:281,3\n127#1:290,2\n127#1:296\n71#1:210,9\n71#1:230\n71#1:243,2\n127#1:272,9\n127#1:292\n127#1:294,2\n71#1:222,6\n127#1:284,6\n64#1:247\n64#1:248,2\n*E\n"})
public final class o {
    /* JADX WARN: Code duplicated, block: B:102:0x034b  */
    /* JADX WARN: Code duplicated, block: B:103:0x034d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0351  */
    /* JADX WARN: Code duplicated, block: B:106:0x0354  */
    /* JADX WARN: Code duplicated, block: B:109:0x035e  */
    /* JADX WARN: Code duplicated, block: B:112:0x036f  */
    /* JADX WARN: Code duplicated, block: B:114:0x0375  */
    /* JADX WARN: Code duplicated, block: B:117:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:119:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:122:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0081  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00be  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x0119  */
    /* JADX WARN: Code duplicated, block: B:79:0x011b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0122  */
    /* JADX WARN: Code duplicated, block: B:84:0x0128  */
    /* JADX WARN: Code duplicated, block: B:87:0x0177  */
    /* JADX WARN: Code duplicated, block: B:90:0x0183  */
    /* JADX WARN: Code duplicated, block: B:91:0x0187  */
    /* JADX WARN: Code duplicated, block: B:94:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01dc  */
    public static final void g(Modifier modifier, final PreChatField preChatField, boolean z, boolean z2, final m2 m2Var, final u uVar, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        Composer composer2;
        final Modifier modifier3;
        final boolean z6;
        final boolean z7;
        d3 d3VarF;
        Modifier modifier4;
        boolean z8;
        Object objO;
        Composer.a aVar;
        final o1 o1Var;
        int i6;
        boolean z9;
        Object objO2;
        final o1 o1Var2;
        final boolean z10;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO3;
        boolean z11;
        final boolean z12;
        boolean z13;
        boolean zIsEditable;
        boolean zChanged;
        Object objO4;
        int i7;
        int i8;
        Intrinsics.checkNotNullParameter(preChatField, "preChatField");
        Intrinsics.checkNotNullParameter(m2Var, "keyboardActions");
        Intrinsics.checkNotNullParameter(uVar, "imeOptions");
        Composer composerD = composer.D(629791991);
        int i9 = i2 & 1;
        if (i9 != 0) {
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
            i3 |= composerD.R(preChatField) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & 384) == 0) {
                z3 = z;
                i3 |= composerD.w(z3) ? AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (composerD.w(z4)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if (composerD.changed(m2Var)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((196608 & i) == 0) {
                    if (composerD.changed(uVar)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((74899 & i3) != 74898) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerD.g(z5, i3 & 1)) {
                    if (i9 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i10 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(629791991, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField (PreChatTextField.kt:51)");
                    }
                    PreChatBranding preChat = pk0.k.j(u7.a, composerD, u7.b).getPreChat();
                    objO = composerD.O();
                    aVar = Composer.a;
                    if (objO == aVar.a()) {
                        objO = d0.i(new t0(preChatField.getUserInput(), y2.a(preChatField.getUserInput().length()), (x2) null, 4, (DefaultConstructorMarker) null), (l3) null, 2, (Object) null);
                        composerD.I(objO);
                    }
                    o1Var = (o1) objO;
                    i6 = i3 & 7168;
                    if (i6 == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objO2 = composerD.O();
                    if (z9 || objO2 == aVar.a()) {
                        objO2 = d0.i(preChatField.getErrorType(), (l3) null, 2, (Object) null);
                        composerD.I(objO2);
                    }
                    o1Var2 = (o1) objO2;
                    int i11 = (i3 >> 3) & 14;
                    final String strD = nk0.a.d(preChatField, composerD, i11);
                    final String strB = nk0.a.b(preChatField, composerD, i11);
                    Modifier.a aVar2 = Modifier.a;
                    z10 = z8;
                    u2.d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                    iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, aVar2);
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
                    q3.b(composerA, d0VarA, aVar3.e());
                    q3.b(composerA, c0VarI, aVar3.g());
                    function2B = aVar3.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar3.f());
                    f0 f0Var = f0.a;
                    Modifier modifierH = g3.h(modifier4, 0.0f, 1, (Object) null);
                    objO3 = composerD.O();
                    if (objO3 == aVar.a()) {
                        objO3 = new Function1() { // from class: mk0.i
                            public final Object invoke(Object obj) {
                                return o.j((d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierC = i2.r.c(d3.u.f(modifierH, false, (Function1) objO3, 1, (Object) null), composerD, 0);
                    int i12 = i3;
                    q9 q9Var = q9.a;
                    long prechatText = preChat.getPrechatText();
                    long prechatTextActive = preChat.getPrechatTextActive();
                    z11 = false;
                    long prechatText2 = preChat.getPrechatText();
                    z12 = z4;
                    Modifier modifier5 = modifier4;
                    he heVarH = q9Var.h(preChat.getPrechatText(), prechatText2, preChat.getPrechatText(), 0L, preChat.getPrechatInputBackground(), preChat.getPrechatInputBackground(), 0L, preChat.getPrechatInputBackground(), 0L, 0L, (o2) null, preChat.getPrechatTextActive(), 0L, preChat.getPrechatBorder(), preChat.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive, prechatText, preChat.getPrechatText(), 0L, 0L, 0L, 0L, preChat.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, 0, 0, 3072, 1014994760, 4095);
                    t0 t0Var = (t0) o1Var.getValue();
                    n0.g gVarD = n0.h.d(pk0.a.d.a.a());
                    n2 n2Var = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (n3.e) null, 115, (DefaultConstructorMarker) null);
                    if (h(o1Var2) != PreChatErrorType.None) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z10) {
                        zIsEditable = false;
                    } else {
                        zIsEditable = preChatField.isEditable();
                    }
                    boolean zR = composerD.R(preChatField);
                    if (i6 == 2048) {
                        z11 = true;
                    }
                    zChanged = zR | z11 | composerD.changed(o1Var2);
                    objO4 = composerD.O();
                    if (zChanged || objO4 == aVar.a()) {
                        objO4 = new Function1() { // from class: mk0.j
                            public final Object invoke(Object obj) {
                                return o.k(o1Var, preChatField, z12, o1Var2, (t0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    s1.b bVarE = v.e(1855041415, true, new Function2() { // from class: mk0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return o.l(strD, strB, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54);
                    s1.b bVarE2 = v.e(313334164, true, new Function2() { // from class: mk0.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.n(z10, preChatField, z12, o1Var, o1Var2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerD, 54);
                    int i13 = i12 << 6;
                    composer2 = composerD;
                    x9.g(t0Var, (Function1) objO4, modifierC, zIsEditable, z10, (z2) null, bVarE, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, bVarE2, z13, (e1) null, n2Var, m2Var, false, 0, 0, (e0.m) null, gVarD, heVarH, composer2, (57344 & i13) | 1572864, (i13 & 3670016) | 384, 0, 1986464);
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    z7 = z12;
                    z6 = z10;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    modifier3 = modifier2;
                    z6 = z3;
                    z7 = z4;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: mk0.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.o(modifier3, preChatField, z6, z7, m2Var, uVar, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i & 24576) == 0) {
                if (composerD.changed(m2Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((196608 & i) == 0) {
                if (composerD.changed(uVar)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerD.g(z5, i3 & 1)) {
                if (i9 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i10 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(629791991, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField (PreChatTextField.kt:51)");
                }
                PreChatBranding preChat2 = pk0.k.j(u7.a, composerD, u7.b).getPreChat();
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(new t0(preChatField.getUserInput(), y2.a(preChatField.getUserInput().length()), (x2) null, 4, (DefaultConstructorMarker) null), (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                i6 = i3 & 7168;
                if (i6 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO2 = composerD.O();
                if (z9) {
                    objO2 = d0.i(preChatField.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objO2);
                } else {
                    objO2 = d0.i(preChatField.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objO2);
                }
                o1Var2 = (o1) objO2;
                int i14 = (i3 >> 3) & 14;
                final String strD2 = nk0.a.d(preChatField, composerD, i14);
                final String strB2 = nk0.a.b(preChatField, composerD, i14);
                Modifier.a aVar4 = Modifier.a;
                z10 = z8;
                u2.d0 d0VarA2 = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, aVar4);
                w2.g.a aVar5 = w2.g.y0;
                function0A = aVar5.a();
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
                q3.b(composerA, d0VarA2, aVar5.e());
                q3.b(composerA, c0VarI2, aVar5.g());
                function2B = aVar5.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar5.f());
                f0 f0Var2 = f0.a;
                Modifier modifierH2 = g3.h(modifier4, 0.0f, 1, (Object) null);
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: mk0.i
                        public final Object invoke(Object obj) {
                            return o.j((d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierC2 = i2.r.c(d3.u.f(modifierH2, false, (Function1) objO3, 1, (Object) null), composerD, 0);
                int i15 = i3;
                q9 q9Var2 = q9.a;
                long prechatText3 = preChat2.getPrechatText();
                long prechatTextActive2 = preChat2.getPrechatTextActive();
                z11 = false;
                long prechatText4 = preChat2.getPrechatText();
                z12 = z4;
                Modifier modifier6 = modifier4;
                he heVarH2 = q9Var2.h(preChat2.getPrechatText(), prechatText4, preChat2.getPrechatText(), 0L, preChat2.getPrechatInputBackground(), preChat2.getPrechatInputBackground(), 0L, preChat2.getPrechatInputBackground(), 0L, 0L, (o2) null, preChat2.getPrechatTextActive(), 0L, preChat2.getPrechatBorder(), preChat2.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive2, prechatText3, preChat2.getPrechatText(), 0L, 0L, 0L, 0L, preChat2.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, 0, 0, 3072, 1014994760, 4095);
                t0 t0Var2 = (t0) o1Var.getValue();
                n0.g gVarD2 = n0.h.d(pk0.a.d.a.a());
                n2 n2Var2 = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (n3.e) null, 115, (DefaultConstructorMarker) null);
                if (h(o1Var2) != PreChatErrorType.None) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z10) {
                    zIsEditable = false;
                } else {
                    zIsEditable = preChatField.isEditable();
                }
                boolean zR2 = composerD.R(preChatField);
                if (i6 == 2048) {
                    z11 = true;
                }
                zChanged = zR2 | z11 | composerD.changed(o1Var2);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = new Function1() { // from class: mk0.j
                        public final Object invoke(Object obj) {
                            return o.k(o1Var, preChatField, z12, o1Var2, (t0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: mk0.j
                        public final Object invoke(Object obj) {
                            return o.k(o1Var, preChatField, z12, o1Var2, (t0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                s1.b bVarE3 = v.e(1855041415, true, new Function2() { // from class: mk0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return o.l(strD2, strB2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54);
                s1.b bVarE4 = v.e(313334164, true, new Function2() { // from class: mk0.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.n(z10, preChatField, z12, o1Var, o1Var2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54);
                int i16 = i15 << 6;
                composer2 = composerD;
                x9.g(t0Var2, (Function1) objO4, modifierC2, zIsEditable, z10, (z2) null, bVarE3, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, bVarE4, z13, (e1) null, n2Var2, m2Var, false, 0, 0, (e0.m) null, gVarD2, heVarH2, composer2, (57344 & i16) | 1572864, (i16 & 3670016) | 384, 0, 1986464);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier6;
                z7 = z12;
                z6 = z10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z6 = z3;
                z7 = z4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: mk0.m
                    public final Object invoke(Object obj, Object obj2) {
                        return o.o(modifier3, preChatField, z6, z7, m2Var, uVar, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (composerD.w(z4)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (composerD.changed(m2Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((196608 & i) == 0) {
                if (composerD.changed(uVar)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((74899 & i3) != 74898) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerD.g(z5, i3 & 1)) {
                if (i9 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i10 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(629791991, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField (PreChatTextField.kt:51)");
                }
                PreChatBranding preChat3 = pk0.k.j(u7.a, composerD, u7.b).getPreChat();
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(new t0(preChatField.getUserInput(), y2.a(preChatField.getUserInput().length()), (x2) null, 4, (DefaultConstructorMarker) null), (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                i6 = i3 & 7168;
                if (i6 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objO2 = composerD.O();
                if (z9) {
                    objO2 = d0.i(preChatField.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objO2);
                } else {
                    objO2 = d0.i(preChatField.getErrorType(), (l3) null, 2, (Object) null);
                    composerD.I(objO2);
                }
                o1Var2 = (o1) objO2;
                int i17 = (i3 >> 3) & 14;
                final String strD3 = nk0.a.d(preChatField, composerD, i17);
                final String strB3 = nk0.a.b(preChatField, composerD, i17);
                Modifier.a aVar6 = Modifier.a;
                z10 = z8;
                u2.d0 d0VarA3 = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, aVar6);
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
                q3.b(composerA, d0VarA3, aVar7.e());
                q3.b(composerA, c0VarI3, aVar7.g());
                function2B = aVar7.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar7.f());
                f0 f0Var3 = f0.a;
                Modifier modifierH3 = g3.h(modifier4, 0.0f, 1, (Object) null);
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: mk0.i
                        public final Object invoke(Object obj) {
                            return o.j((d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierC3 = i2.r.c(d3.u.f(modifierH3, false, (Function1) objO3, 1, (Object) null), composerD, 0);
                int i18 = i3;
                q9 q9Var3 = q9.a;
                long prechatText5 = preChat3.getPrechatText();
                long prechatTextActive3 = preChat3.getPrechatTextActive();
                z11 = false;
                long prechatText6 = preChat3.getPrechatText();
                z12 = z4;
                Modifier modifier7 = modifier4;
                he heVarH3 = q9Var3.h(preChat3.getPrechatText(), prechatText6, preChat3.getPrechatText(), 0L, preChat3.getPrechatInputBackground(), preChat3.getPrechatInputBackground(), 0L, preChat3.getPrechatInputBackground(), 0L, 0L, (o2) null, preChat3.getPrechatTextActive(), 0L, preChat3.getPrechatBorder(), preChat3.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive3, prechatText5, preChat3.getPrechatText(), 0L, 0L, 0L, 0L, preChat3.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, 0, 0, 3072, 1014994760, 4095);
                t0 t0Var3 = (t0) o1Var.getValue();
                n0.g gVarD3 = n0.h.d(pk0.a.d.a.a());
                n2 n2Var3 = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (n3.e) null, 115, (DefaultConstructorMarker) null);
                if (h(o1Var2) != PreChatErrorType.None) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z10) {
                    zIsEditable = false;
                } else {
                    zIsEditable = preChatField.isEditable();
                }
                boolean zR3 = composerD.R(preChatField);
                if (i6 == 2048) {
                    z11 = true;
                }
                zChanged = zR3 | z11 | composerD.changed(o1Var2);
                objO4 = composerD.O();
                if (zChanged) {
                    objO4 = new Function1() { // from class: mk0.j
                        public final Object invoke(Object obj) {
                            return o.k(o1Var, preChatField, z12, o1Var2, (t0) obj);
                        }
                    };
                    composerD.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: mk0.j
                        public final Object invoke(Object obj) {
                            return o.k(o1Var, preChatField, z12, o1Var2, (t0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                s1.b bVarE5 = v.e(1855041415, true, new Function2() { // from class: mk0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return o.l(strD3, strB3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54);
                s1.b bVarE6 = v.e(313334164, true, new Function2() { // from class: mk0.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.n(z10, preChatField, z12, o1Var, o1Var2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerD, 54);
                int i19 = i18 << 6;
                composer2 = composerD;
                x9.g(t0Var3, (Function1) objO4, modifierC3, zIsEditable, z10, (z2) null, bVarE5, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, bVarE6, z13, (e1) null, n2Var3, m2Var, false, 0, 0, (e0.m) null, gVarD3, heVarH3, composer2, (57344 & i19) | 1572864, (i19 & 3670016) | 384, 0, 1986464);
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier7;
                z7 = z12;
                z6 = z10;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                z6 = z3;
                z7 = z4;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: mk0.m
                    public final Object invoke(Object obj, Object obj2) {
                        return o.o(modifier3, preChatField, z6, z7, m2Var, uVar, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i & 24576) == 0) {
            if (composerD.changed(m2Var)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((196608 & i) == 0) {
            if (composerD.changed(uVar)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i3 |= i7;
        }
        if ((74899 & i3) != 74898) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerD.g(z5, i3 & 1)) {
            if (i9 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i10 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (i4 != 0) {
                z4 = false;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(629791991, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField (PreChatTextField.kt:51)");
            }
            PreChatBranding preChat4 = pk0.k.j(u7.a, composerD, u7.b).getPreChat();
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(new t0(preChatField.getUserInput(), y2.a(preChatField.getUserInput().length()), (x2) null, 4, (DefaultConstructorMarker) null), (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            i6 = i3 & 7168;
            if (i6 == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            objO2 = composerD.O();
            if (z9) {
                objO2 = d0.i(preChatField.getErrorType(), (l3) null, 2, (Object) null);
                composerD.I(objO2);
            } else {
                objO2 = d0.i(preChatField.getErrorType(), (l3) null, 2, (Object) null);
                composerD.I(objO2);
            }
            o1Var2 = (o1) objO2;
            int i110 = (i3 >> 3) & 14;
            final String strD4 = nk0.a.d(preChatField, composerD, i110);
            final String strB4 = nk0.a.b(preChatField, composerD, i110);
            Modifier.a aVar8 = Modifier.a;
            z10 = z8;
            u2.d0 d0VarA4 = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, aVar8);
            w2.g.a aVar9 = w2.g.y0;
            function0A = aVar9.a();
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
            q3.b(composerA, d0VarA4, aVar9.e());
            q3.b(composerA, c0VarI4, aVar9.g());
            function2B = aVar9.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar9.f());
            f0 f0Var4 = f0.a;
            Modifier modifierH4 = g3.h(modifier4, 0.0f, 1, (Object) null);
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: mk0.i
                    public final Object invoke(Object obj) {
                        return o.j((d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierC4 = i2.r.c(d3.u.f(modifierH4, false, (Function1) objO3, 1, (Object) null), composerD, 0);
            int i111 = i3;
            q9 q9Var4 = q9.a;
            long prechatText7 = preChat4.getPrechatText();
            long prechatTextActive4 = preChat4.getPrechatTextActive();
            z11 = false;
            long prechatText8 = preChat4.getPrechatText();
            z12 = z4;
            Modifier modifier8 = modifier4;
            he heVarH4 = q9Var4.h(preChat4.getPrechatText(), prechatText8, preChat4.getPrechatText(), 0L, preChat4.getPrechatInputBackground(), preChat4.getPrechatInputBackground(), 0L, preChat4.getPrechatInputBackground(), 0L, 0L, (o2) null, preChat4.getPrechatTextActive(), 0L, preChat4.getPrechatBorder(), preChat4.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive4, prechatText7, preChat4.getPrechatText(), 0L, 0L, 0L, 0L, preChat4.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerD, 0, 0, 0, 0, 3072, 1014994760, 4095);
            t0 t0Var4 = (t0) o1Var.getValue();
            n0.g gVarD4 = n0.h.d(pk0.a.d.a.a());
            n2 n2Var4 = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (n3.e) null, 115, (DefaultConstructorMarker) null);
            if (h(o1Var2) != PreChatErrorType.None) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z10) {
                zIsEditable = false;
            } else {
                zIsEditable = preChatField.isEditable();
            }
            boolean zR4 = composerD.R(preChatField);
            if (i6 == 2048) {
                z11 = true;
            }
            zChanged = zR4 | z11 | composerD.changed(o1Var2);
            objO4 = composerD.O();
            if (zChanged) {
                objO4 = new Function1() { // from class: mk0.j
                    public final Object invoke(Object obj) {
                        return o.k(o1Var, preChatField, z12, o1Var2, (t0) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: mk0.j
                    public final Object invoke(Object obj) {
                        return o.k(o1Var, preChatField, z12, o1Var2, (t0) obj);
                    }
                };
                composerD.I(objO4);
            }
            s1.b bVarE7 = v.e(1855041415, true, new Function2() { // from class: mk0.k
                public final Object invoke(Object obj, Object obj2) {
                    return o.l(strD4, strB4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54);
            s1.b bVarE8 = v.e(313334164, true, new Function2() { // from class: mk0.l
                public final Object invoke(Object obj, Object obj2) {
                    return o.n(z10, preChatField, z12, o1Var, o1Var2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerD, 54);
            int i112 = i111 << 6;
            composer2 = composerD;
            x9.g(t0Var4, (Function1) objO4, modifierC4, zIsEditable, z10, (z2) null, bVarE7, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, bVarE8, z13, (e1) null, n2Var4, m2Var, false, 0, 0, (e0.m) null, gVarD4, heVarH4, composer2, (57344 & i112) | 1572864, (i112 & 3670016) | 384, 0, 1986464);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier8;
            z7 = z12;
            z6 = z10;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            z6 = z3;
            z7 = z4;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: mk0.m
                public final Object invoke(Object obj, Object obj2) {
                    return o.o(modifier3, preChatField, z6, z7, m2Var, uVar, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PreChatErrorType h(o1<PreChatErrorType> o1Var) {
        return (PreChatErrorType) o1Var.getValue();
    }

    private static final void i(o1<PreChatErrorType> o1Var, PreChatErrorType preChatErrorType) {
        o1Var.setValue(preChatErrorType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.j0(f0Var, d3.g.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(o1 o1Var, PreChatField preChatField, boolean z, o1 o1Var2, t0 t0Var) {
        Intrinsics.checkNotNullParameter(t0Var, "value");
        String strSubstring = t0Var.m().substring(0, RangesKt.coerceAtMost(preChatField.getMaxLength(), t0Var.m().length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        t0 t0VarI = t0.i(t0Var, strSubstring, 0L, (x2) null, 6, (Object) null);
        preChatField.setUserInput(t0VarI.m());
        o1Var.setValue(t0VarI);
        if (z) {
            preChatField.setErrorType(preChatField.validate());
            i(o1Var2, preChatField.getErrorType());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, final String str2, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1855041415, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField.<anonymous>.<anonymous> (PreChatTextField.kt:115)");
            }
            Modifier.a aVar = Modifier.a;
            boolean zChanged = composer.changed(str2);
            Object objO = composer.O();
            if (zChanged || objO == Composer.a.a()) {
                objO = new Function1() { // from class: mk0.n
                    public final Object invoke(Object obj) {
                        return o.m(str2, (d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(str, d3.u.f(aVar, false, (Function1) objO, 1, (Object) null), 0L, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262140);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z, PreChatField preChatField, boolean z2, o1 o1Var, o1 o1Var2, Composer composer, int i) {
        Composer composer2 = composer;
        if (composer2.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(313334164, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField.<anonymous>.<anonymous> (PreChatTextField.kt:125)");
            }
            if (z) {
                composer2.v(1568499054);
            } else {
                composer2.v(1574228722);
                Modifier.a aVar = Modifier.a;
                Modifier modifierH = g3.h(aVar, 0.0f, 1, (Object) null);
                i0.a aVar2 = i0.b;
                Modifier modifierD = androidx.compose.foundation.h.d(modifierH, aVar2.h(), (x1) null, 2, (Object) null);
                u2.d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer2, 0);
                int iHashCode = Long.hashCode(k1.g.b(composer2, 0));
                c0 c0VarI = composer2.i();
                Modifier modifierE = androidx.compose.ui.c.e(composer2, modifierD);
                w2.g.a aVar3 = w2.g.y0;
                Function0 function0A = aVar3.a();
                if (composer2.E() == null) {
                    k1.g.d();
                }
                composer2.n();
                if (composer2.C()) {
                    composer2.V(function0A);
                } else {
                    composer2.j();
                }
                Composer composerA = q3.a(composer2);
                q3.b(composerA, d0VarA, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                Function2 function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                f0 f0Var = f0.a;
                Integer numValueOf = Integer.valueOf(preChatField.getMaxLength());
                Integer num = ((double) ((t0) o1Var.getValue()).m().length()) / ((double) numValueOf.intValue()) >= 0.8d ? numValueOf : null;
                if (num == null) {
                    composer2.v(643130824);
                    composer2.t();
                } else {
                    composer2.v(643130825);
                    String strB = b3.h.b(kj0.h.V, new Object[]{Integer.valueOf(((t0) o1Var.getValue()).m().length()), Integer.valueOf(num.intValue())}, composer2, 0);
                    Modifier modifierA = v2.a(androidx.compose.foundation.h.d(aVar, aVar2.h(), (x1) null, 2, (Object) null), "PRE_CHAT_CHAR_COUNT");
                    int iB = r3.j.b.b();
                    u7 u7Var = u7.a;
                    int i2 = u7.b;
                    z2 z2VarW = u7Var.e(composer2, i2).w();
                    composer2.v(1544790220);
                    h(o1Var2);
                    long jQ = u7Var.a(composer2, i2).q();
                    composer2.t();
                    af.g(strB, modifierA, jQ, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(iB), 0L, 0, false, 0, 0, (Function1) null, z2VarW, composer, 48, 0, 130040);
                    composer.t();
                }
                composer2 = composer;
                w.c(null, z2, h(o1Var2), preChatField.getLabels().getDisplay(), 0L, 0L, composer2, 0, 49);
                composer2.l();
            }
            composer2.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(Modifier modifier, PreChatField preChatField, boolean z, boolean z2, m2 m2Var, u uVar, int i, int i2, Composer composer, int i3) {
        g(modifier, preChatField, z, z2, m2Var, uVar, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
