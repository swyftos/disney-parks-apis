package wj0;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import b1.o2;
import bk0.PreChatBranding;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatField;
import i1.ca;
import i1.jg;
import i1.nf;
import i1.v9;
import i1.z7;
import j3.e3;
import j3.f3;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import n3.z;
import o3.e1;
import o3.l0;
import o3.t0;
import o3.u;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.m2;
import p0.n2;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aE\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;", "preChatField", "", "readOnly", "displayValidationErrors", "Lp0/m2;", "keyboardActions", "Lo3/u;", "imeOptions", "", "g", "(Landroidx/compose/ui/e;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatField;ZZLp0/m2;Lo3/u;Ln1/m;II)V", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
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
    public static final void g(@Nullable androidx.compose.ui.e eVar, @NotNull final PreChatField preChatField, boolean z, boolean z2, @NotNull final m2 m2Var, @NotNull final u uVar, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final boolean z6;
        final boolean z7;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        boolean z8;
        Object objN;
        n1.m.a aVar;
        final b2 b2Var;
        int i6;
        boolean z9;
        Object objN2;
        final b2 b2Var2;
        final boolean z10;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN3;
        boolean z11;
        final boolean z12;
        boolean z13;
        boolean zIsEditable;
        boolean zChanged;
        Object objN4;
        int i7;
        int i8;
        Intrinsics.checkNotNullParameter(preChatField, "preChatField");
        Intrinsics.checkNotNullParameter(m2Var, "keyboardActions");
        Intrinsics.checkNotNullParameter(uVar, "imeOptions");
        n1.m mVarA2 = mVar.A(629791991);
        int i9 = i2 & 1;
        if (i9 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA2.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(preChatField) ? 32 : 16;
        }
        int i10 = i2 & 4;
        if (i10 == 0) {
            if ((i & KyberEngine.KyberPolyBytes) == 0) {
                z3 = z;
                i3 |= mVarA2.t(z3) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (mVarA2.t(z4)) {
                        i5 = NewHope.SENDB_BYTES;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i & 24576) == 0) {
                    if (mVarA2.changed(m2Var)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((196608 & i) == 0) {
                    if (mVarA2.changed(uVar)) {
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
                if (mVarA2.e(z5, i3 & 1)) {
                    if (i9 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i10 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i4 != 0) {
                        z4 = false;
                    }
                    if (w.P()) {
                        w.Y(629791991, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField (PreChatTextField.kt:51)");
                    }
                    PreChatBranding preChat = zj0.k.j(z7.a, mVarA2, z7.b).getPreChat();
                    objN = mVarA2.N();
                    aVar = n1.m.a;
                    if (objN == aVar.a()) {
                        objN = j4.i(new t0(preChatField.getUserInput(), f3.a(preChatField.getUserInput().length()), (e3) null, 4, (DefaultConstructorMarker) null), (i4) null, 2, (Object) null);
                        mVarA2.G(objN);
                    }
                    b2Var = (b2) objN;
                    i6 = i3 & 7168;
                    if (i6 == 2048) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    objN2 = mVarA2.N();
                    if (z9 || objN2 == aVar.a()) {
                        objN2 = j4.i(preChatField.getErrorType(), (i4) null, 2, (Object) null);
                        mVarA2.G(objN2);
                    }
                    b2Var2 = (b2) objN2;
                    int i11 = (i3 >> 3) & 14;
                    final String strD = xj0.a.d(preChatField, mVarA2, i11);
                    final String strB = xj0.a.b(preChatField, mVarA2, i11);
                    androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                    z10 = z8;
                    d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                    iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                    i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, aVar2);
                    z2.g.a aVar3 = z2.g.k0;
                    function0A = aVar3.a();
                    if (mVarA2.B() == null) {
                        n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA, aVar3.e());
                    z4.b(mVarA, i0VarF, aVar3.g());
                    function2B = aVar3.b();
                    if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE, aVar3.f());
                    g0 g0Var = g0.a;
                    androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
                    objN3 = mVarA2.N();
                    if (objN3 == aVar.a()) {
                        objN3 = new Function1() { // from class: wj0.i
                            public final Object invoke(Object obj) {
                                return o.j((g3.g0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    androidx.compose.ui.e eVarC = l2.r.c(g3.u.f(eVarH, false, (Function1) objN3, 1, (Object) null), mVarA2, 0);
                    int i12 = i3;
                    v9 v9Var = v9.a;
                    long prechatText = preChat.getPrechatText();
                    long prechatTextActive = preChat.getPrechatTextActive();
                    z11 = false;
                    long prechatText2 = preChat.getPrechatText();
                    z12 = z4;
                    androidx.compose.ui.e eVar5 = eVar4;
                    nf nfVarH = v9Var.h(preChat.getPrechatText(), prechatText2, preChat.getPrechatText(), 0L, preChat.getPrechatInputBackground(), preChat.getPrechatInputBackground(), 0L, preChat.getPrechatInputBackground(), 0L, 0L, (o2) null, preChat.getPrechatTextActive(), 0L, preChat.getPrechatBorder(), preChat.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive, prechatText, preChat.getPrechatText(), 0L, 0L, 0L, 0L, preChat.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA2, 0, 0, 0, 0, 3072, 1014994760, 4095);
                    t0 t0Var = (t0) b2Var.getValue();
                    o0.g gVarD = o0.h.d(zj0.a.d.a.a());
                    n2 n2Var = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (q3.e) null, 115, (DefaultConstructorMarker) null);
                    if (h(b2Var2) != PreChatErrorType.None) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z10) {
                        zIsEditable = false;
                    } else {
                        zIsEditable = preChatField.isEditable();
                    }
                    boolean zP = mVarA2.P(preChatField);
                    if (i6 == 2048) {
                        z11 = true;
                    }
                    zChanged = zP | z11 | mVarA2.changed(b2Var2);
                    objN4 = mVarA2.N();
                    if (zChanged || objN4 == aVar.a()) {
                        objN4 = new Function1() { // from class: wj0.j
                            public final Object invoke(Object obj) {
                                return o.k(b2Var, preChatField, z12, b2Var2, (t0) obj);
                            }
                        };
                        mVarA2.G(objN4);
                    }
                    v1.b bVarE = v.e(1855041415, true, new Function2() { // from class: wj0.k
                        public final Object invoke(Object obj, Object obj2) {
                            return o.l(strD, strB, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54);
                    v1.b bVarE2 = v.e(313334164, true, new Function2() { // from class: wj0.l
                        public final Object invoke(Object obj, Object obj2) {
                            return o.n(z10, preChatField, z12, b2Var, b2Var2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    }, mVarA2, 54);
                    int i13 = i12 << 6;
                    mVar2 = mVarA2;
                    ca.g(t0Var, (Function1) objN4, eVarC, zIsEditable, z10, (g3) null, bVarE, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, bVarE2, z13, (e1) null, n2Var, m2Var, false, 0, 0, (f0.m) null, gVarD, nfVarH, mVar2, (57344 & i13) | 1572864, (i13 & 3670016) | KyberEngine.KyberPolyBytes, 0, 1986464);
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    z7 = z12;
                    z6 = z10;
                } else {
                    mVar2 = mVarA2;
                    mVar2.n();
                    eVar3 = eVar2;
                    z6 = z3;
                    z7 = z4;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: wj0.m
                        public final Object invoke(Object obj, Object obj2) {
                            return o.o(eVar3, preChatField, z6, z7, m2Var, uVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z4 = z2;
            if ((i & 24576) == 0) {
                if (mVarA2.changed(m2Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((196608 & i) == 0) {
                if (mVarA2.changed(uVar)) {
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
            if (mVarA2.e(z5, i3 & 1)) {
                if (i9 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i10 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if (w.P()) {
                    w.Y(629791991, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField (PreChatTextField.kt:51)");
                }
                PreChatBranding preChat2 = zj0.k.j(z7.a, mVarA2, z7.b).getPreChat();
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(new t0(preChatField.getUserInput(), f3.a(preChatField.getUserInput().length()), (e3) null, 4, (DefaultConstructorMarker) null), (i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (b2) objN;
                i6 = i3 & 7168;
                if (i6 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN2 = mVarA2.N();
                if (z9) {
                    objN2 = j4.i(preChatField.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA2.G(objN2);
                } else {
                    objN2 = j4.i(preChatField.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA2.G(objN2);
                }
                b2Var2 = (b2) objN2;
                int i14 = (i3 >> 3) & 14;
                final String strD2 = xj0.a.d(preChatField, mVarA2, i14);
                final String strB2 = xj0.a.b(preChatField, mVarA2, i14);
                androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                z10 = z8;
                d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, aVar4);
                z2.g.a aVar5 = z2.g.k0;
                function0A = aVar5.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA2, aVar5.e());
                z4.b(mVarA, i0VarF2, aVar5.g());
                function2B = aVar5.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE2, aVar5.f());
                g0 g0Var2 = g0.a;
                androidx.compose.ui.e eVarH2 = i3.h(eVar4, 0.0f, 1, (Object) null);
                objN3 = mVarA2.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: wj0.i
                        public final Object invoke(Object obj) {
                            return o.j((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                }
                androidx.compose.ui.e eVarC2 = l2.r.c(g3.u.f(eVarH2, false, (Function1) objN3, 1, (Object) null), mVarA2, 0);
                int i15 = i3;
                v9 v9Var2 = v9.a;
                long prechatText3 = preChat2.getPrechatText();
                long prechatTextActive2 = preChat2.getPrechatTextActive();
                z11 = false;
                long prechatText4 = preChat2.getPrechatText();
                z12 = z4;
                androidx.compose.ui.e eVar6 = eVar4;
                nf nfVarH2 = v9Var2.h(preChat2.getPrechatText(), prechatText4, preChat2.getPrechatText(), 0L, preChat2.getPrechatInputBackground(), preChat2.getPrechatInputBackground(), 0L, preChat2.getPrechatInputBackground(), 0L, 0L, (o2) null, preChat2.getPrechatTextActive(), 0L, preChat2.getPrechatBorder(), preChat2.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive2, prechatText3, preChat2.getPrechatText(), 0L, 0L, 0L, 0L, preChat2.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA2, 0, 0, 0, 0, 3072, 1014994760, 4095);
                t0 t0Var2 = (t0) b2Var.getValue();
                o0.g gVarD2 = o0.h.d(zj0.a.d.a.a());
                n2 n2Var2 = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (q3.e) null, 115, (DefaultConstructorMarker) null);
                if (h(b2Var2) != PreChatErrorType.None) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z10) {
                    zIsEditable = false;
                } else {
                    zIsEditable = preChatField.isEditable();
                }
                boolean zP2 = mVarA2.P(preChatField);
                if (i6 == 2048) {
                    z11 = true;
                }
                zChanged = zP2 | z11 | mVarA2.changed(b2Var2);
                objN4 = mVarA2.N();
                if (zChanged) {
                    objN4 = new Function1() { // from class: wj0.j
                        public final Object invoke(Object obj) {
                            return o.k(b2Var, preChatField, z12, b2Var2, (t0) obj);
                        }
                    };
                    mVarA2.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: wj0.j
                        public final Object invoke(Object obj) {
                            return o.k(b2Var, preChatField, z12, b2Var2, (t0) obj);
                        }
                    };
                    mVarA2.G(objN4);
                }
                v1.b bVarE3 = v.e(1855041415, true, new Function2() { // from class: wj0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return o.l(strD2, strB2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54);
                v1.b bVarE4 = v.e(313334164, true, new Function2() { // from class: wj0.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.n(z10, preChatField, z12, b2Var, b2Var2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54);
                int i16 = i15 << 6;
                mVar2 = mVarA2;
                ca.g(t0Var2, (Function1) objN4, eVarC2, zIsEditable, z10, (g3) null, bVarE3, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, bVarE4, z13, (e1) null, n2Var2, m2Var, false, 0, 0, (f0.m) null, gVarD2, nfVarH2, mVar2, (57344 & i16) | 1572864, (i16 & 3670016) | KyberEngine.KyberPolyBytes, 0, 1986464);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar6;
                z7 = z12;
                z6 = z10;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: wj0.m
                    public final Object invoke(Object obj, Object obj2) {
                        return o.o(eVar3, preChatField, z6, z7, m2Var, uVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= KyberEngine.KyberPolyBytes;
        z3 = z;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (mVarA2.t(z4)) {
                    i5 = NewHope.SENDB_BYTES;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i & 24576) == 0) {
                if (mVarA2.changed(m2Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((196608 & i) == 0) {
                if (mVarA2.changed(uVar)) {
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
            if (mVarA2.e(z5, i3 & 1)) {
                if (i9 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i10 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i4 != 0) {
                    z4 = false;
                }
                if (w.P()) {
                    w.Y(629791991, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField (PreChatTextField.kt:51)");
                }
                PreChatBranding preChat3 = zj0.k.j(z7.a, mVarA2, z7.b).getPreChat();
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(new t0(preChatField.getUserInput(), f3.a(preChatField.getUserInput().length()), (e3) null, 4, (DefaultConstructorMarker) null), (i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (b2) objN;
                i6 = i3 & 7168;
                if (i6 == 2048) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                objN2 = mVarA2.N();
                if (z9) {
                    objN2 = j4.i(preChatField.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA2.G(objN2);
                } else {
                    objN2 = j4.i(preChatField.getErrorType(), (i4) null, 2, (Object) null);
                    mVarA2.G(objN2);
                }
                b2Var2 = (b2) objN2;
                int i17 = (i3 >> 3) & 14;
                final String strD3 = xj0.a.d(preChatField, mVarA2, i17);
                final String strB3 = xj0.a.b(preChatField, mVarA2, i17);
                androidx.compose.ui.e.a aVar6 = androidx.compose.ui.e.a;
                z10 = z8;
                d0 d0VarA3 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, aVar6);
                z2.g.a aVar7 = z2.g.k0;
                function0A = aVar7.a();
                if (mVarA2.B() == null) {
                    n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA3, aVar7.e());
                z4.b(mVarA, i0VarF3, aVar7.g());
                function2B = aVar7.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE3, aVar7.f());
                g0 g0Var3 = g0.a;
                androidx.compose.ui.e eVarH3 = i3.h(eVar4, 0.0f, 1, (Object) null);
                objN3 = mVarA2.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: wj0.i
                        public final Object invoke(Object obj) {
                            return o.j((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                }
                androidx.compose.ui.e eVarC3 = l2.r.c(g3.u.f(eVarH3, false, (Function1) objN3, 1, (Object) null), mVarA2, 0);
                int i18 = i3;
                v9 v9Var3 = v9.a;
                long prechatText5 = preChat3.getPrechatText();
                long prechatTextActive3 = preChat3.getPrechatTextActive();
                z11 = false;
                long prechatText6 = preChat3.getPrechatText();
                z12 = z4;
                androidx.compose.ui.e eVar7 = eVar4;
                nf nfVarH3 = v9Var3.h(preChat3.getPrechatText(), prechatText6, preChat3.getPrechatText(), 0L, preChat3.getPrechatInputBackground(), preChat3.getPrechatInputBackground(), 0L, preChat3.getPrechatInputBackground(), 0L, 0L, (o2) null, preChat3.getPrechatTextActive(), 0L, preChat3.getPrechatBorder(), preChat3.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive3, prechatText5, preChat3.getPrechatText(), 0L, 0L, 0L, 0L, preChat3.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA2, 0, 0, 0, 0, 3072, 1014994760, 4095);
                t0 t0Var3 = (t0) b2Var.getValue();
                o0.g gVarD3 = o0.h.d(zj0.a.d.a.a());
                n2 n2Var3 = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (q3.e) null, 115, (DefaultConstructorMarker) null);
                if (h(b2Var2) != PreChatErrorType.None) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z10) {
                    zIsEditable = false;
                } else {
                    zIsEditable = preChatField.isEditable();
                }
                boolean zP3 = mVarA2.P(preChatField);
                if (i6 == 2048) {
                    z11 = true;
                }
                zChanged = zP3 | z11 | mVarA2.changed(b2Var2);
                objN4 = mVarA2.N();
                if (zChanged) {
                    objN4 = new Function1() { // from class: wj0.j
                        public final Object invoke(Object obj) {
                            return o.k(b2Var, preChatField, z12, b2Var2, (t0) obj);
                        }
                    };
                    mVarA2.G(objN4);
                } else {
                    objN4 = new Function1() { // from class: wj0.j
                        public final Object invoke(Object obj) {
                            return o.k(b2Var, preChatField, z12, b2Var2, (t0) obj);
                        }
                    };
                    mVarA2.G(objN4);
                }
                v1.b bVarE5 = v.e(1855041415, true, new Function2() { // from class: wj0.k
                    public final Object invoke(Object obj, Object obj2) {
                        return o.l(strD3, strB3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54);
                v1.b bVarE6 = v.e(313334164, true, new Function2() { // from class: wj0.l
                    public final Object invoke(Object obj, Object obj2) {
                        return o.n(z10, preChatField, z12, b2Var, b2Var2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54);
                int i19 = i18 << 6;
                mVar2 = mVarA2;
                ca.g(t0Var3, (Function1) objN4, eVarC3, zIsEditable, z10, (g3) null, bVarE5, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, bVarE6, z13, (e1) null, n2Var3, m2Var, false, 0, 0, (f0.m) null, gVarD3, nfVarH3, mVar2, (57344 & i19) | 1572864, (i19 & 3670016) | KyberEngine.KyberPolyBytes, 0, 1986464);
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar7;
                z7 = z12;
                z6 = z10;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
                z6 = z3;
                z7 = z4;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: wj0.m
                    public final Object invoke(Object obj, Object obj2) {
                        return o.o(eVar3, preChatField, z6, z7, m2Var, uVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z4 = z2;
        if ((i & 24576) == 0) {
            if (mVarA2.changed(m2Var)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((196608 & i) == 0) {
            if (mVarA2.changed(uVar)) {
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
        if (mVarA2.e(z5, i3 & 1)) {
            if (i9 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i10 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (i4 != 0) {
                z4 = false;
            }
            if (w.P()) {
                w.Y(629791991, i3, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField (PreChatTextField.kt:51)");
            }
            PreChatBranding preChat4 = zj0.k.j(z7.a, mVarA2, z7.b).getPreChat();
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(new t0(preChatField.getUserInput(), f3.a(preChatField.getUserInput().length()), (e3) null, 4, (DefaultConstructorMarker) null), (i4) null, 2, (Object) null);
                mVarA2.G(objN);
            }
            b2Var = (b2) objN;
            i6 = i3 & 7168;
            if (i6 == 2048) {
                z9 = true;
            } else {
                z9 = false;
            }
            objN2 = mVarA2.N();
            if (z9) {
                objN2 = j4.i(preChatField.getErrorType(), (i4) null, 2, (Object) null);
                mVarA2.G(objN2);
            } else {
                objN2 = j4.i(preChatField.getErrorType(), (i4) null, 2, (Object) null);
                mVarA2.G(objN2);
            }
            b2Var2 = (b2) objN2;
            int i110 = (i3 >> 3) & 14;
            final String strD4 = xj0.a.d(preChatField, mVarA2, i110);
            final String strB4 = xj0.a.b(preChatField, mVarA2, i110);
            androidx.compose.ui.e.a aVar8 = androidx.compose.ui.e.a;
            z10 = z8;
            d0 d0VarA4 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, aVar8);
            z2.g.a aVar9 = z2.g.k0;
            function0A = aVar9.a();
            if (mVarA2.B() == null) {
                n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA4, aVar9.e());
            z4.b(mVarA, i0VarF4, aVar9.g());
            function2B = aVar9.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE4, aVar9.f());
            g0 g0Var4 = g0.a;
            androidx.compose.ui.e eVarH4 = i3.h(eVar4, 0.0f, 1, (Object) null);
            objN3 = mVarA2.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: wj0.i
                    public final Object invoke(Object obj) {
                        return o.j((g3.g0) obj);
                    }
                };
                mVarA2.G(objN3);
            }
            androidx.compose.ui.e eVarC4 = l2.r.c(g3.u.f(eVarH4, false, (Function1) objN3, 1, (Object) null), mVarA2, 0);
            int i111 = i3;
            v9 v9Var4 = v9.a;
            long prechatText7 = preChat4.getPrechatText();
            long prechatTextActive4 = preChat4.getPrechatTextActive();
            z11 = false;
            long prechatText8 = preChat4.getPrechatText();
            z12 = z4;
            androidx.compose.ui.e eVar8 = eVar4;
            nf nfVarH4 = v9Var4.h(preChat4.getPrechatText(), prechatText8, preChat4.getPrechatText(), 0L, preChat4.getPrechatInputBackground(), preChat4.getPrechatInputBackground(), 0L, preChat4.getPrechatInputBackground(), 0L, 0L, (o2) null, preChat4.getPrechatTextActive(), 0L, preChat4.getPrechatBorder(), preChat4.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive4, prechatText7, preChat4.getPrechatText(), 0L, 0L, 0L, 0L, preChat4.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVarA2, 0, 0, 0, 0, 3072, 1014994760, 4095);
            t0 t0Var4 = (t0) b2Var.getValue();
            o0.g gVarD4 = o0.h.d(zj0.a.d.a.a());
            n2 n2Var4 = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (q3.e) null, 115, (DefaultConstructorMarker) null);
            if (h(b2Var2) != PreChatErrorType.None) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z10) {
                zIsEditable = false;
            } else {
                zIsEditable = preChatField.isEditable();
            }
            boolean zP4 = mVarA2.P(preChatField);
            if (i6 == 2048) {
                z11 = true;
            }
            zChanged = zP4 | z11 | mVarA2.changed(b2Var2);
            objN4 = mVarA2.N();
            if (zChanged) {
                objN4 = new Function1() { // from class: wj0.j
                    public final Object invoke(Object obj) {
                        return o.k(b2Var, preChatField, z12, b2Var2, (t0) obj);
                    }
                };
                mVarA2.G(objN4);
            } else {
                objN4 = new Function1() { // from class: wj0.j
                    public final Object invoke(Object obj) {
                        return o.k(b2Var, preChatField, z12, b2Var2, (t0) obj);
                    }
                };
                mVarA2.G(objN4);
            }
            v1.b bVarE7 = v.e(1855041415, true, new Function2() { // from class: wj0.k
                public final Object invoke(Object obj, Object obj2) {
                    return o.l(strD4, strB4, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54);
            v1.b bVarE8 = v.e(313334164, true, new Function2() { // from class: wj0.l
                public final Object invoke(Object obj, Object obj2) {
                    return o.n(z10, preChatField, z12, b2Var, b2Var2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54);
            int i112 = i111 << 6;
            mVar2 = mVarA2;
            ca.g(t0Var4, (Function1) objN4, eVarC4, zIsEditable, z10, (g3) null, bVarE7, (Function2) null, (Function2) null, (Function2) null, (Function2) null, (Function2) null, bVarE8, z13, (e1) null, n2Var4, m2Var, false, 0, 0, (f0.m) null, gVarD4, nfVarH4, mVar2, (57344 & i112) | 1572864, (i112 & 3670016) | KyberEngine.KyberPolyBytes, 0, 1986464);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar8;
            z7 = z12;
            z6 = z10;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            eVar3 = eVar2;
            z6 = z3;
            z7 = z4;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: wj0.m
                public final Object invoke(Object obj, Object obj2) {
                    return o.o(eVar3, preChatField, z6, z7, m2Var, uVar, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final PreChatErrorType h(b2<PreChatErrorType> b2Var) {
        return (PreChatErrorType) b2Var.getValue();
    }

    private static final void i(b2<PreChatErrorType> b2Var, PreChatErrorType preChatErrorType) {
        b2Var.setValue(preChatErrorType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.l0(g0Var, g3.g.b.a());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(b2 b2Var, PreChatField preChatField, boolean z, b2 b2Var2, t0 t0Var) {
        Intrinsics.checkNotNullParameter(t0Var, "value");
        String strSubstring = t0Var.m().substring(0, RangesKt.coerceAtMost(preChatField.getMaxLength(), t0Var.m().length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        t0 t0VarI = t0.i(t0Var, strSubstring, 0L, (e3) null, 6, (Object) null);
        preChatField.setUserInput(t0VarI.m());
        b2Var.setValue(t0VarI);
        if (z) {
            preChatField.setErrorType(preChatField.validate());
            i(b2Var2, preChatField.getErrorType());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(String str, final String str2, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1855041415, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField.<anonymous>.<anonymous> (PreChatTextField.kt:115)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            boolean zChanged = mVar.changed(str2);
            Object objN = mVar.N();
            if (zChanged || objN == n1.m.a.a()) {
                objN = new Function1() { // from class: wj0.n
                    public final Object invoke(Object obj) {
                        return o.m(str2, (g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            jg.j(str, g3.u.f(aVar, false, (Function1) objN, 1, (Object) null), 0L, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262140);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(boolean z, PreChatField preChatField, boolean z2, b2 b2Var, b2 b2Var2, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        if (mVar2.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(313334164, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.fields.PreChatTextField.<anonymous>.<anonymous> (PreChatTextField.kt:125)");
            }
            if (z) {
                mVar2.s(1568499054);
            } else {
                mVar2.s(1574228722);
                androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
                androidx.compose.ui.graphics.i0.a aVar2 = androidx.compose.ui.graphics.i0.b;
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(eVarH, aVar2.i(), (x1) null, 2, (Object) null);
                d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar2, 0);
                int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
                i0 i0VarF = mVar2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, eVarD);
                z2.g.a aVar3 = z2.g.k0;
                Function0 function0A = aVar3.a();
                if (mVar2.B() == null) {
                    n1.h.d();
                }
                mVar2.k();
                if (mVar2.z()) {
                    mVar2.T(function0A);
                } else {
                    mVar2.g();
                }
                n1.m mVarA = z4.a(mVar2);
                z4.b(mVarA, d0VarA, aVar3.e());
                z4.b(mVarA, i0VarF, aVar3.g());
                Function2 function2B = aVar3.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar3.f());
                g0 g0Var = g0.a;
                Integer numValueOf = Integer.valueOf(preChatField.getMaxLength());
                Integer num = ((double) ((t0) b2Var.getValue()).m().length()) / ((double) numValueOf.intValue()) >= 0.8d ? numValueOf : null;
                if (num == null) {
                    mVar2.s(643130824);
                    mVar2.q();
                } else {
                    mVar2.s(643130825);
                    String strB = e3.h.b(ui0.h.V, new Object[]{Integer.valueOf(((t0) b2Var.getValue()).m().length()), Integer.valueOf(num.intValue())}, mVar2, 0);
                    androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.h.d(aVar, aVar2.i(), (x1) null, 2, (Object) null), "PRE_CHAT_CHAR_COUNT");
                    int iB = u3.j.b.b();
                    z7 z7Var = z7.a;
                    int i2 = z7.b;
                    g3 g3VarY = z7Var.e(mVar2, i2).y();
                    mVar2.s(1544790220);
                    h(b2Var2);
                    long jT = z7Var.a(mVar2, i2).t();
                    mVar2.q();
                    jg.j(strB, eVarA, jT, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iB), 0L, 0, false, 0, 0, (Function1) null, g3VarY, mVar, 48, 0, 130040);
                    mVar.q();
                }
                mVar2 = mVar;
                vj0.w.c(null, z2, h(b2Var2), preChatField.getLabels().getDisplay(), 0L, 0L, mVar2, 0, 49);
                mVar2.i();
            }
            mVar2.q();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(androidx.compose.ui.e eVar, PreChatField preChatField, boolean z, boolean z2, m2 m2Var, u uVar, int i, int i2, n1.m mVar, int i3) {
        g(eVar, preChatField, z, z2, m2Var, uVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
