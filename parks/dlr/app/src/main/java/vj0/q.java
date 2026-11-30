package vj0;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.layout.u1;
import androidx.compose.foundation.layout.w1;
import androidx.compose.foundation.w2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import b1.o2;
import bk0.PreChatBranding;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListValue;
import i1.ca;
import i1.g8;
import i1.jg;
import i1.l6;
import i1.nf;
import i1.v9;
import i1.z7;
import j3.g3;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.e4;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.w3;
import n1.z1;
import n1.z4;
import n3.e0;
import n3.z;
import o3.e1;
import o3.l0;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.bouncycastle.pqc.crypto.crystals.kyber.KyberEngine;
import org.bouncycastle.pqc.crypto.newhope.NewHope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p0.m2;
import p0.n2;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0099\u0001\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u001026\u0010\u0017\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\f0\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001d²\u0006\u000e\u0010\u001a\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "", "isEditable", "", AnnotatedPrivateKey.LABEL, "", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValue;", "items", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "Lkotlin/Function0;", "", "supportingText", "", "selectedIndex", "Lo3/u;", "imeOptions", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "index", "item", "onItemSelected", "l", "(Landroidx/compose/ui/e;ZLjava/lang/String;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;Lkotlin/jvm/functions/Function2;ILo3/u;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "expanded", "selectedItem", "selectedItemIndex", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormDropDownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormDropDownMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/FormDropDownMenuKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1282#2,6:162\n1282#2,6:168\n1282#2,6:211\n1282#2,6:221\n1282#2,6:271\n1282#2,6:277\n1282#2,6:288\n1282#2,6:298\n87#3:174\n84#3,9:175\n94#3:220\n87#3:233\n83#3,10:234\n94#3:286\n80#4,6:184\n87#4,3:199\n90#4,2:208\n94#4:219\n80#4,6:244\n87#4,3:259\n90#4,2:268\n94#4:285\n391#5,9:190\n400#5:210\n401#5,2:217\n391#5,9:250\n400#5:270\n401#5,2:283\n4360#6,6:202\n4360#6,6:262\n85#7:227\n117#7,2:228\n78#8:230\n111#8,2:231\n78#8:295\n111#8,2:296\n1869#9:287\n1870#9:294\n*S KotlinDebug\n*F\n+ 1 FormDropDownMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/FormDropDownMenuKt\n*L\n51#1:162,6\n55#1:168,6\n68#1:211,6\n145#1:221,6\n103#1:271,6\n120#1:277,6\n125#1:288,6\n156#1:298,6\n60#1:174\n60#1:175,9\n60#1:220\n70#1:233\n70#1:234,10\n70#1:286\n60#1:184,6\n60#1:199,3\n60#1:208,2\n60#1:219\n70#1:244,6\n70#1:259,3\n70#1:268,2\n70#1:285\n60#1:190,9\n60#1:210\n60#1:217,2\n70#1:250,9\n70#1:270\n70#1:283,2\n60#1:202,6\n70#1:262,6\n51#1:227\n51#1:228,2\n55#1:230\n55#1:231,2\n145#1:295\n145#1:296,2\n122#1:287\n122#1:294\n*E\n"})
public final class q {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(androidx.compose.ui.e eVar, boolean z, String str, List list, PreChatErrorType preChatErrorType, Function2 function2, int i, o3.u uVar, Function2 function3, int i2, int i3, n1.m mVar, int i4) {
        l(eVar, z, str, list, preChatErrorType, function2, i, uVar, function3, mVar, b3.a(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0146  */
    /* JADX WARN: Code duplicated, block: B:102:0x0148  */
    /* JADX WARN: Code duplicated, block: B:107:0x0155  */
    /* JADX WARN: Code duplicated, block: B:110:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:119:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:122:0x021d  */
    /* JADX WARN: Code duplicated, block: B:125:0x025b  */
    /* JADX WARN: Code duplicated, block: B:128:0x0263  */
    /* JADX WARN: Code duplicated, block: B:131:0x0272  */
    /* JADX WARN: Code duplicated, block: B:133:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:29:0x0076  */
    /* JADX WARN: Code duplicated, block: B:33:0x007d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0083  */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    /* JADX WARN: Code duplicated, block: B:40:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0104  */
    /* JADX WARN: Code duplicated, block: B:88:0x0109  */
    /* JADX WARN: Code duplicated, block: B:89:0x010b  */
    /* JADX WARN: Code duplicated, block: B:91:0x010e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0111  */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    /* JADX WARN: Code duplicated, block: B:98:0x012f  */
    public static final void l(@Nullable androidx.compose.ui.e eVar, boolean z, @NotNull final String str, @NotNull final List<ChoiceListValue> list, @Nullable PreChatErrorType preChatErrorType, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, final int i, @NotNull final o3.u uVar, @NotNull final Function2<? super Integer, ? super ChoiceListValue, Unit> function3, @Nullable n1.m mVar, final int i2, final int i3) {
        final androidx.compose.ui.e eVar2;
        int i4;
        boolean z2;
        int i5;
        int iOrdinal;
        int i6;
        boolean z3;
        final androidx.compose.ui.e eVar3;
        n1.m mVar2;
        final PreChatErrorType preChatErrorType2;
        final boolean z4;
        w3 w3VarC;
        final boolean z5;
        PreChatErrorType preChatErrorType3;
        Object objN;
        n1.m.a aVar;
        final b2 b2Var;
        boolean z6;
        Object objN2;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(str, AnnotatedPrivateKey.LABEL);
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(function2, "supportingText");
        Intrinsics.checkNotNullParameter(uVar, "imeOptions");
        Intrinsics.checkNotNullParameter(function3, "onItemSelected");
        n1.m mVarA2 = mVar.A(175458341);
        int i13 = i3 & 1;
        if (i13 != 0) {
            i4 = i2 | 6;
            eVar2 = eVar;
        } else if ((i2 & 6) == 0) {
            eVar2 = eVar;
            i4 = (mVarA2.changed(eVar2) ? 4 : 2) | i2;
        } else {
            eVar2 = eVar;
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 == 0) {
            if ((i2 & 48) == 0) {
                z2 = z;
                i4 |= mVarA2.t(z2) ? 32 : 16;
            }
            if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
                if (mVarA2.changed(str)) {
                    i12 = 256;
                } else {
                    i12 = 128;
                }
                i4 |= i12;
            }
            if ((i2 & 3072) == 0) {
                if (mVarA2.P(list)) {
                    i11 = NewHope.SENDB_BYTES;
                } else {
                    i11 = 1024;
                }
                i4 |= i11;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                i4 |= 24576;
            } else if ((i2 & 24576) == 0) {
                if (preChatErrorType == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = preChatErrorType.ordinal();
                }
                if (mVarA2.w(iOrdinal)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((196608 & i2) == 0) {
                if (mVarA2.P(function2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((1572864 & i2) == 0) {
                if (mVarA2.w(i)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            if ((12582912 & i2) == 0) {
                if (mVarA2.changed(uVar)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            if ((100663296 & i2) == 0) {
                if (mVarA2.P(function3)) {
                    i7 = 67108864;
                } else {
                    i7 = 33554432;
                }
                i4 |= i7;
            }
            if ((38347923 & i4) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA2.e(z3, i4 & 1)) {
                if (i13 != 0) {
                    eVar2 = androidx.compose.ui.e.a;
                }
                if (i14 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i5 != 0) {
                    preChatErrorType3 = PreChatErrorType.None;
                } else {
                    preChatErrorType3 = preChatErrorType;
                }
                if (n1.w.P()) {
                    n1.w.Y(175458341, i4, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu (FormDropDownMenu.kt:49)");
                }
                objN = mVarA2.N();
                aVar = n1.m.a;
                if (objN == aVar.a()) {
                    objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                    mVarA2.G(objN);
                }
                b2Var = (b2) objN;
                Object[] objArr = new Object[0];
                if ((3670016 & i4) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objN2 = mVarA2.N();
                if (z6 || objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: vj0.f
                        public final Object invoke() {
                            return q.o(i);
                        }
                    };
                    mVarA2.G(objN2);
                }
                final z1 z1Var = (z1) x1.h.g(objArr, (Function0) objN2, mVarA2, 0);
                final PreChatBranding preChat = zj0.k.j(z7.a, mVarA2, z7.b).getPreChat();
                final PreChatErrorType preChatErrorType4 = preChatErrorType3;
                androidx.compose.ui.e eVarH = i3.h(eVar2, 0.0f, 1, (Object) null);
                d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarH);
                z2.g.a aVar2 = z2.g.k0;
                function0A = aVar2.a();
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
                z4.b(mVarA, d0VarA, aVar2.e());
                z4.b(mVarA, i0VarF, aVar2.g());
                function2B = aVar2.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar2.f());
                g0 g0Var = g0.a;
                androidx.compose.ui.e eVarA = x2.a(u1.a(androidx.compose.ui.e.a, w1.Min), "FORM_DROP_DOWN_MENU");
                boolean zM = m(b2Var);
                objN3 = mVarA2.N();
                if (objN3 == aVar.a()) {
                    objN3 = new Function1() { // from class: vj0.h
                        public final Object invoke(Object obj) {
                            return q.r(b2Var, ((Boolean) obj).booleanValue());
                        }
                    };
                    mVarA2.G(objN3);
                }
                Function1 function1 = (Function1) objN3;
                Function3 function4 = new Function3() { // from class: vj0.i
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return q.s(preChat, list, eVar2, uVar, preChatErrorType4, z5, function2, z1Var, str, b2Var, function3, (androidx.compose.material3.c) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                };
                androidx.compose.ui.e eVar4 = eVar2;
                z2 = z5;
                androidx.compose.material3.e.h(zM, function1, eVarA, v1.v.e(557170353, true, function4, mVarA2, 54), mVarA2, 3504, 0);
                mVarA2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                mVar2 = mVarA2;
                preChatErrorType2 = preChatErrorType4;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                mVar2 = mVarA2;
                preChatErrorType2 = preChatErrorType;
            }
            z4 = z2;
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: vj0.j
                    public final Object invoke(Object obj, Object obj2) {
                        return q.A(eVar3, z4, str, list, preChatErrorType2, function2, i, uVar, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        z2 = z;
        if ((i2 & KyberEngine.KyberPolyBytes) == 0) {
            if (mVarA2.changed(str)) {
                i12 = 256;
            } else {
                i12 = 128;
            }
            i4 |= i12;
        }
        if ((i2 & 3072) == 0) {
            if (mVarA2.P(list)) {
                i11 = NewHope.SENDB_BYTES;
            } else {
                i11 = 1024;
            }
            i4 |= i11;
        }
        i5 = i3 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            if (preChatErrorType == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = preChatErrorType.ordinal();
            }
            if (mVarA2.w(iOrdinal)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i4 |= i6;
        }
        if ((196608 & i2) == 0) {
            if (mVarA2.P(function2)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i4 |= i10;
        }
        if ((1572864 & i2) == 0) {
            if (mVarA2.w(i)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i4 |= i9;
        }
        if ((12582912 & i2) == 0) {
            if (mVarA2.changed(uVar)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i4 |= i8;
        }
        if ((100663296 & i2) == 0) {
            if (mVarA2.P(function3)) {
                i7 = 67108864;
            } else {
                i7 = 33554432;
            }
            i4 |= i7;
        }
        if ((38347923 & i4) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA2.e(z3, i4 & 1)) {
            if (i13 != 0) {
                eVar2 = androidx.compose.ui.e.a;
            }
            if (i14 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i5 != 0) {
                preChatErrorType3 = PreChatErrorType.None;
            } else {
                preChatErrorType3 = preChatErrorType;
            }
            if (n1.w.P()) {
                n1.w.Y(175458341, i4, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu (FormDropDownMenu.kt:49)");
            }
            objN = mVarA2.N();
            aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
                mVarA2.G(objN);
            }
            b2Var = (b2) objN;
            Object[] objArr2 = new Object[0];
            if ((3670016 & i4) == 1048576) {
                z6 = true;
            } else {
                z6 = false;
            }
            objN2 = mVarA2.N();
            if (z6) {
                objN2 = new Function0() { // from class: vj0.f
                    public final Object invoke() {
                        return q.o(i);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function0() { // from class: vj0.f
                    public final Object invoke() {
                        return q.o(i);
                    }
                };
                mVarA2.G(objN2);
            }
            final z1 z1Var2 = (z1) x1.h.g(objArr2, (Function0) objN2, mVarA2, 0);
            final PreChatBranding preChat2 = zj0.k.j(z7.a, mVarA2, z7.b).getPreChat();
            final PreChatErrorType preChatErrorType5 = preChatErrorType3;
            androidx.compose.ui.e eVarH2 = i3.h(eVar2, 0.0f, 1, (Object) null);
            d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarH2);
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
            z4.b(mVarA, d0VarA2, aVar3.e());
            z4.b(mVarA, i0VarF2, aVar3.g());
            function2B = aVar3.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE2, aVar3.f());
            g0 g0Var2 = g0.a;
            androidx.compose.ui.e eVarA2 = x2.a(u1.a(androidx.compose.ui.e.a, w1.Min), "FORM_DROP_DOWN_MENU");
            boolean zM2 = m(b2Var);
            objN3 = mVarA2.N();
            if (objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: vj0.h
                    public final Object invoke(Object obj) {
                        return q.r(b2Var, ((Boolean) obj).booleanValue());
                    }
                };
                mVarA2.G(objN3);
            }
            Function1 function5 = (Function1) objN3;
            Function3 function6 = new Function3() { // from class: vj0.i
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q.s(preChat2, list, eVar2, uVar, preChatErrorType5, z5, function2, z1Var2, str, b2Var, function3, (androidx.compose.material3.c) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            };
            androidx.compose.ui.e eVar5 = eVar2;
            z2 = z5;
            androidx.compose.material3.e.h(zM2, function5, eVarA2, v1.v.e(557170353, true, function6, mVarA2, 54), mVarA2, 3504, 0);
            mVarA2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar5;
            mVar2 = mVarA2;
            preChatErrorType2 = preChatErrorType5;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            mVar2 = mVarA2;
            preChatErrorType2 = preChatErrorType;
        }
        z4 = z2;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: vj0.j
                public final Object invoke(Object obj, Object obj2) {
                    return q.A(eVar3, z4, str, list, preChatErrorType2, function2, i, uVar, function3, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean m(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    private static final void n(b2<Boolean> b2Var, boolean z) {
        b2Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final z1 o(int i) {
        return e4.a(i);
    }

    private static final int p(z1 z1Var) {
        return z1Var.c();
    }

    private static final void q(z1 z1Var, int i) {
        z1Var.f(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(b2 b2Var, boolean z) {
        n(b2Var, !m(b2Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(PreChatBranding preChatBranding, final List list, androidx.compose.ui.e eVar, o3.u uVar, PreChatErrorType preChatErrorType, final boolean z, Function2 function2, final z1 z1Var, final String str, final b2 b2Var, final Function2 function3, androidx.compose.material3.c cVar, n1.m mVar, int i) {
        int i2;
        String label;
        final b2 b2Var2;
        Intrinsics.checkNotNullParameter(cVar, "$this$ExposedDropdownMenuBox");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? mVar.changed(cVar) : mVar.P(cVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (mVar.e((i2 & 19) != 18, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(557170353, i2, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous> (FormDropDownMenu.kt:69)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVar, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar, 0));
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, aVar);
            z2.g.a aVar2 = z2.g.k0;
            Function0 function0A = aVar2.a();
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
            z4.b(mVarA, d0VarA, aVar2.e());
            z4.b(mVarA, i0VarF, aVar2.g());
            Function2 function2B = aVar2.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar2.f());
            g0 g0Var = g0.a;
            v9 v9Var = v9.a;
            long prechatText = preChatBranding.getPrechatText();
            long prechatTextActive = preChatBranding.getPrechatTextActive();
            long prechatText2 = preChatBranding.getPrechatText();
            int i3 = i2;
            nf nfVarH = v9Var.h(preChatBranding.getPrechatText(), prechatText2, preChatBranding.getPrechatText(), 0L, preChatBranding.getPrechatInputBackground(), preChatBranding.getPrechatInputBackground(), 0L, preChatBranding.getPrechatInputBackground(), 0L, 0L, (o2) null, preChatBranding.getPrechatTextActive(), 0L, preChatBranding.getPrechatBorder(), preChatBranding.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive, prechatText, preChatBranding.getPrechatText(), 0L, 0L, 0L, 0L, preChatBranding.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, mVar, 0, 0, 0, 0, 3072, 1014994760, 4095);
            ChoiceListValue choiceListValue = (ChoiceListValue) CollectionsKt.getOrNull(list, p(z1Var));
            if (choiceListValue == null || (label = choiceListValue.getLabel()) == null) {
                label = "";
            }
            o0.g gVarD = o0.h.d(zj0.a.d.a.a());
            androidx.compose.ui.e eVarC = l2.r.c(i3.h(cVar.k(eVar, androidx.compose.material3.b.b.b(), true), 0.0f, 1, (Object) null), mVar, 0);
            n2 n2Var = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (q3.e) null, 115, (DefaultConstructorMarker) null);
            boolean z2 = preChatErrorType != PreChatErrorType.None;
            Object objN = mVar.N();
            n1.m.a aVar3 = n1.m.a;
            if (objN == aVar3.a()) {
                objN = new Function1() { // from class: vj0.k
                    public final Object invoke(Object obj) {
                        return q.t((String) obj);
                    }
                };
                mVar.G(objN);
            }
            ca.f(label, (Function1) objN, eVarC, z, true, (g3) null, v1.v.e(660743489, true, new Function2() { // from class: vj0.l
                public final Object invoke(Object obj, Object obj2) {
                    return q.u(str, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), (Function2) null, (Function2) null, v1.v.e(447186910, true, new Function2() { // from class: vj0.m
                public final Object invoke(Object obj, Object obj2) {
                    return q.v(z, b2Var, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar, 54), (Function2) null, (Function2) null, function2, z2, (e1) null, n2Var, (m2) null, false, 0, 0, (f0.m) null, gVarD, nfVarH, mVar, 806903856, 0, 0, 2051488);
            androidx.compose.ui.e eVarH = i3.h(eVar, 0.0f, 1, (Object) null);
            boolean zM = z ? m(b2Var) : false;
            Object objN2 = mVar.N();
            if (objN2 == aVar3.a()) {
                b2Var2 = b2Var;
                objN2 = new Function0() { // from class: vj0.n
                    public final Object invoke() {
                        return q.w(b2Var2);
                    }
                };
                mVar.G(objN2);
            } else {
                b2Var2 = b2Var;
            }
            cVar.d(zM, (Function0) objN2, eVarH, (w2) null, false, (x1) null, 0L, 0.0f, 0.0f, (androidx.compose.foundation.t) null, v1.v.e(995032805, true, new Function3() { // from class: vj0.o
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q.x(list, z1Var, function3, b2Var2, (f0) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVar, 54), mVar, 48, (androidx.compose.material3.c.a << 3) | 6 | ((i3 << 3) & 112), 1016);
            mVar.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(660743489, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormDropDownMenu.kt:87)");
            }
            jg.j(str, (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262142);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(boolean z, b2 b2Var, n1.m mVar, int i) {
        n1.m mVar2;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(447186910, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormDropDownMenu.kt:98)");
            }
            if (z) {
                mVar.s(-843266873);
                mVar2 = mVar;
                l6.a.b(m(b2Var), (androidx.compose.ui.e) null, mVar2, l6.c << 6, 2);
            } else {
                mVar2 = mVar;
                mVar2.s(-848058140);
            }
            mVar2.q();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(b2 b2Var) {
        n(b2Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(final List list, final z1 z1Var, final Function2 function2, final b2 b2Var, f0 f0Var, n1.m mVar, int i) {
        n1.m mVar2 = mVar;
        Intrinsics.checkNotNullParameter(f0Var, "$this$ExposedDropdownMenu");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(995032805, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormDropDownMenu.kt:121)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final ChoiceListValue choiceListValue = (ChoiceListValue) it.next();
                v1.b bVarE = v1.v.e(-1208332944, true, new Function2() { // from class: vj0.p
                    public final Object invoke(Object obj, Object obj2) {
                        return q.y(choiceListValue, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar2, 54);
                boolean zChanged = mVar2.changed(z1Var) | mVar2.P(list) | mVar2.P(choiceListValue) | mVar2.changed(function2);
                Object objN = mVar2.N();
                if (zChanged || objN == n1.m.a.a()) {
                    Function0 function0 = new Function0() { // from class: vj0.g
                        public final Object invoke() {
                            return q.z(list, choiceListValue, function2, z1Var, b2Var);
                        }
                    };
                    mVar2.G(function0);
                    objN = function0;
                }
                i1.o.e(bVarE, (Function0) objN, (androidx.compose.ui.e) null, (Function2) null, (Function2) null, false, (g8) null, (s2) null, (f0.m) null, mVar2, 6, 508);
                mVar2 = mVar;
            }
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(ChoiceListValue choiceListValue, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1208332944, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormDropDownMenu.kt:123)");
            }
            jg.j(choiceListValue.getLabel(), (androidx.compose.ui.e) null, 0L, (p0.i3) null, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, (g3) null, mVar, 0, 0, 262142);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(List list, ChoiceListValue choiceListValue, Function2 function2, z1 z1Var, b2 b2Var) {
        q(z1Var, list.indexOf(choiceListValue));
        function2.invoke(Integer.valueOf(list.indexOf(choiceListValue)), choiceListValue);
        n(b2Var, false);
        return Unit.INSTANCE;
    }
}
