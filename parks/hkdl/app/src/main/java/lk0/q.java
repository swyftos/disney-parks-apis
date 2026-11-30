package lk0;

import a1.o2;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.layout.t1;
import androidx.compose.foundation.layout.v1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.v2;
import com.salesforce.android.smi.network.data.domain.prechat.PreChatErrorType;
import com.salesforce.android.smi.network.data.domain.prechat.choicelist.ChoiceListValue;
import com.twobigears.audio360.AudioEngine;
import g1.af;
import g1.b8;
import g1.h6;
import g1.he;
import g1.q9;
import g1.u7;
import g1.x9;
import g3.z2;
import java.util.Iterator;
import java.util.List;
import k1.c0;
import k1.d3;
import k1.h3;
import k1.k2;
import k1.l3;
import k1.m1;
import k1.o1;
import k1.q3;
import k3.y;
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
import l3.e1;
import l3.l0;
import o0.i3;
import o0.m2;
import o0.n2;
import rk0.PreChatBranding;

/* JADX INFO: loaded from: hkdl-dex\classes7.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u0099\u0001\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u001026\u0010\u0017\u001a2\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\f0\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001d²\u0006\u000e\u0010\u001a\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001c\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isEditable", "", "label", "", "Lcom/salesforce/android/smi/network/data/domain/prechat/choicelist/ChoiceListValue;", "items", "Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;", "validationError", "Lkotlin/Function0;", "", "supportingText", "", "selectedIndex", "Ll3/u;", "imeOptions", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "index", "item", "onItemSelected", "l", "(Landroidx/compose/ui/Modifier;ZLjava/lang/String;Ljava/util/List;Lcom/salesforce/android/smi/network/data/domain/prechat/PreChatErrorType;Lkotlin/jvm/functions/Function2;ILl3/u;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "expanded", "selectedItem", "selectedItemIndex", "ui_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFormDropDownMenu.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FormDropDownMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/FormDropDownMenuKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 8 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,161:1\n1282#2,6:162\n1282#2,6:168\n1282#2,6:211\n1282#2,6:221\n1282#2,6:271\n1282#2,6:277\n1282#2,6:288\n1282#2,6:298\n87#3:174\n84#3,9:175\n94#3:220\n87#3:233\n83#3,10:234\n94#3:286\n80#4,6:184\n87#4,3:199\n90#4,2:208\n94#4:219\n80#4,6:244\n87#4,3:259\n90#4,2:268\n94#4:285\n391#5,9:190\n400#5:210\n401#5,2:217\n391#5,9:250\n400#5:270\n401#5,2:283\n4360#6,6:202\n4360#6,6:262\n85#7:227\n117#7,2:228\n78#8:230\n111#8,2:231\n78#8:295\n111#8,2:296\n1869#9:287\n1870#9:294\n*S KotlinDebug\n*F\n+ 1 FormDropDownMenu.kt\ncom/salesforce/android/smi/ui/internal/screens/prechat/components/FormDropDownMenuKt\n*L\n51#1:162,6\n55#1:168,6\n68#1:211,6\n145#1:221,6\n103#1:271,6\n120#1:277,6\n125#1:288,6\n156#1:298,6\n60#1:174\n60#1:175,9\n60#1:220\n70#1:233\n70#1:234,10\n70#1:286\n60#1:184,6\n60#1:199,3\n60#1:208,2\n60#1:219\n70#1:244,6\n70#1:259,3\n70#1:268,2\n70#1:285\n60#1:190,9\n60#1:210\n60#1:217,2\n70#1:250,9\n70#1:270\n70#1:283,2\n60#1:202,6\n70#1:262,6\n51#1:227\n51#1:228,2\n55#1:230\n55#1:231,2\n145#1:295\n145#1:296,2\n122#1:287\n122#1:294\n*E\n"})
public final class q {
    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(Modifier modifier, boolean z, String str, List list, PreChatErrorType preChatErrorType, Function2 function2, int i, l3.u uVar, Function2 function3, int i2, int i3, Composer composer, int i4) {
        l(modifier, z, str, list, preChatErrorType, function2, i, uVar, function3, composer, k2.a(i2 | 1), i3);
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
    public static final void l(Modifier modifier, boolean z, final String str, final List<ChoiceListValue> list, PreChatErrorType preChatErrorType, final Function2<? super Composer, ? super Integer, Unit> function2, final int i, final l3.u uVar, final Function2<? super Integer, ? super ChoiceListValue, Unit> function3, Composer composer, final int i2, final int i3) {
        final Modifier modifier2;
        int i4;
        boolean z2;
        int i5;
        int iOrdinal;
        int i6;
        boolean z3;
        final Modifier modifier3;
        Composer composer2;
        final PreChatErrorType preChatErrorType2;
        final boolean z4;
        d3 d3VarF;
        final boolean z5;
        PreChatErrorType preChatErrorType3;
        Object objO;
        Composer.a aVar;
        final o1 o1Var;
        boolean z6;
        Object objO2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO3;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        Intrinsics.checkNotNullParameter(str, "label");
        Intrinsics.checkNotNullParameter(list, "items");
        Intrinsics.checkNotNullParameter(function2, "supportingText");
        Intrinsics.checkNotNullParameter(uVar, "imeOptions");
        Intrinsics.checkNotNullParameter(function3, "onItemSelected");
        Composer composerD = composer.D(175458341);
        int i13 = i3 & 1;
        if (i13 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerD.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 == 0) {
            if ((i2 & 48) == 0) {
                z2 = z;
                i4 |= composerD.w(z2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (composerD.changed(str)) {
                    i12 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
                } else {
                    i12 = 128;
                }
                i4 |= i12;
            }
            if ((i2 & 3072) == 0) {
                if (composerD.R(list)) {
                    i11 = 2048;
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
                if (composerD.z(iOrdinal)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((196608 & i2) == 0) {
                if (composerD.R(function2)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i4 |= i10;
            }
            if ((1572864 & i2) == 0) {
                if (composerD.z(i)) {
                    i9 = 1048576;
                } else {
                    i9 = 524288;
                }
                i4 |= i9;
            }
            if ((12582912 & i2) == 0) {
                if (composerD.changed(uVar)) {
                    i8 = 8388608;
                } else {
                    i8 = 4194304;
                }
                i4 |= i8;
            }
            if ((100663296 & i2) == 0) {
                if (composerD.R(function3)) {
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
            if (composerD.g(z3, i4 & 1)) {
                if (i13 != 0) {
                    modifier2 = Modifier.a;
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
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(175458341, i4, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu (FormDropDownMenu.kt:49)");
                }
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                    composerD.I(objO);
                }
                o1Var = (o1) objO;
                Object[] objArr = new Object[0];
                if ((3670016 & i4) == 1048576) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                objO2 = composerD.O();
                if (z6 || objO2 == aVar.a()) {
                    objO2 = new Function0() { // from class: lk0.f
                        public final Object invoke() {
                            return q.o(i);
                        }
                    };
                    composerD.I(objO2);
                }
                final m1 m1Var = (m1) u1.h.g(objArr, (Function0) objO2, composerD, 0);
                final PreChatBranding preChat = pk0.k.j(u7.a, composerD, u7.b).getPreChat();
                final PreChatErrorType preChatErrorType4 = preChatErrorType3;
                Modifier modifierH = g3.h(modifier2, 0.0f, 1, (Object) null);
                u2.d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierH);
                w2.g.a aVar2 = w2.g.y0;
                function0A = aVar2.a();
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
                q3.b(composerA, d0VarA, aVar2.e());
                q3.b(composerA, c0VarI, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar2.f());
                f0 f0Var = f0.a;
                Modifier modifierA = v2.a(t1.a(Modifier.a, v1.Min), "FORM_DROP_DOWN_MENU");
                boolean zM = m(o1Var);
                objO3 = composerD.O();
                if (objO3 == aVar.a()) {
                    objO3 = new Function1() { // from class: lk0.h
                        public final Object invoke(Object obj) {
                            return q.r(o1Var, ((Boolean) obj).booleanValue());
                        }
                    };
                    composerD.I(objO3);
                }
                Function1 function1 = (Function1) objO3;
                Function3 function4 = new Function3() { // from class: lk0.i
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return q.s(preChat, list, modifier2, uVar, preChatErrorType4, z5, function2, m1Var, str, o1Var, function3, (androidx.compose.material3.c) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                };
                Modifier modifier4 = modifier2;
                z2 = z5;
                androidx.compose.material3.e.h(zM, function1, modifierA, s1.v.e(557170353, true, function4, composerD, 54), composerD, 3504, 0);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                composer2 = composerD;
                preChatErrorType2 = preChatErrorType4;
            } else {
                composerD.r();
                modifier3 = modifier2;
                composer2 = composerD;
                preChatErrorType2 = preChatErrorType;
            }
            z4 = z2;
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: lk0.j
                    public final Object invoke(Object obj, Object obj2) {
                        return q.A(modifier3, z4, str, list, preChatErrorType2, function2, i, uVar, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        z2 = z;
        if ((i2 & 384) == 0) {
            if (composerD.changed(str)) {
                i12 = AudioEngine.AUDIO360_MAX_BUS_NAME_SIZE;
            } else {
                i12 = 128;
            }
            i4 |= i12;
        }
        if ((i2 & 3072) == 0) {
            if (composerD.R(list)) {
                i11 = 2048;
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
            if (composerD.z(iOrdinal)) {
                i6 = 16384;
            } else {
                i6 = 8192;
            }
            i4 |= i6;
        }
        if ((196608 & i2) == 0) {
            if (composerD.R(function2)) {
                i10 = 131072;
            } else {
                i10 = 65536;
            }
            i4 |= i10;
        }
        if ((1572864 & i2) == 0) {
            if (composerD.z(i)) {
                i9 = 1048576;
            } else {
                i9 = 524288;
            }
            i4 |= i9;
        }
        if ((12582912 & i2) == 0) {
            if (composerD.changed(uVar)) {
                i8 = 8388608;
            } else {
                i8 = 4194304;
            }
            i4 |= i8;
        }
        if ((100663296 & i2) == 0) {
            if (composerD.R(function3)) {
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
        if (composerD.g(z3, i4 & 1)) {
            if (i13 != 0) {
                modifier2 = Modifier.a;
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
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(175458341, i4, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu (FormDropDownMenu.kt:49)");
            }
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            o1Var = (o1) objO;
            Object[] objArr2 = new Object[0];
            if ((3670016 & i4) == 1048576) {
                z6 = true;
            } else {
                z6 = false;
            }
            objO2 = composerD.O();
            if (z6) {
                objO2 = new Function0() { // from class: lk0.f
                    public final Object invoke() {
                        return q.o(i);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function0() { // from class: lk0.f
                    public final Object invoke() {
                        return q.o(i);
                    }
                };
                composerD.I(objO2);
            }
            final m1 m1Var2 = (m1) u1.h.g(objArr2, (Function0) objO2, composerD, 0);
            final PreChatBranding preChat2 = pk0.k.j(u7.a, composerD, u7.b).getPreChat();
            final PreChatErrorType preChatErrorType5 = preChatErrorType3;
            Modifier modifierH2 = g3.h(modifier2, 0.0f, 1, (Object) null);
            u2.d0 d0VarA2 = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierH2);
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
            q3.b(composerA, d0VarA2, aVar3.e());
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
            f0 f0Var2 = f0.a;
            Modifier modifierA2 = v2.a(t1.a(Modifier.a, v1.Min), "FORM_DROP_DOWN_MENU");
            boolean zM2 = m(o1Var);
            objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: lk0.h
                    public final Object invoke(Object obj) {
                        return q.r(o1Var, ((Boolean) obj).booleanValue());
                    }
                };
                composerD.I(objO3);
            }
            Function1 function5 = (Function1) objO3;
            Function3 function6 = new Function3() { // from class: lk0.i
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q.s(preChat2, list, modifier2, uVar, preChatErrorType5, z5, function2, m1Var2, str, o1Var, function3, (androidx.compose.material3.c) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            Modifier modifier5 = modifier2;
            z2 = z5;
            androidx.compose.material3.e.h(zM2, function5, modifierA2, s1.v.e(557170353, true, function6, composerD, 54), composerD, 3504, 0);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
            composer2 = composerD;
            preChatErrorType2 = preChatErrorType5;
        } else {
            composerD.r();
            modifier3 = modifier2;
            composer2 = composerD;
            preChatErrorType2 = preChatErrorType;
        }
        z4 = z2;
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: lk0.j
                public final Object invoke(Object obj, Object obj2) {
                    return q.A(modifier3, z4, str, list, preChatErrorType2, function2, i, uVar, function3, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean m(o1<Boolean> o1Var) {
        return ((Boolean) o1Var.getValue()).booleanValue();
    }

    private static final void n(o1<Boolean> o1Var, boolean z) {
        o1Var.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m1 o(int i) {
        return h3.a(i);
    }

    private static final int p(m1 m1Var) {
        return m1Var.c();
    }

    private static final void q(m1 m1Var, int i) {
        m1Var.g(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(o1 o1Var, boolean z) {
        n(o1Var, !m(o1Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(PreChatBranding preChatBranding, final List list, Modifier modifier, l3.u uVar, PreChatErrorType preChatErrorType, final boolean z, Function2 function2, final m1 m1Var, final String str, final o1 o1Var, final Function2 function3, androidx.compose.material3.c cVar, Composer composer, int i) {
        int i2;
        String label;
        final o1 o1Var2;
        Intrinsics.checkNotNullParameter(cVar, "$this$ExposedDropdownMenuBox");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? composer.changed(cVar) : composer.R(cVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.g((i2 & 19) != 18, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(557170353, i2, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous> (FormDropDownMenu.kt:69)");
            }
            Modifier.a aVar = Modifier.a;
            u2.d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.a.k(), y1.e.a.k(), composer, 0);
            int iHashCode = Long.hashCode(k1.g.b(composer, 0));
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, aVar);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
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
            q3.b(composerA, d0VarA, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f0 f0Var = f0.a;
            q9 q9Var = q9.a;
            long prechatText = preChatBranding.getPrechatText();
            long prechatTextActive = preChatBranding.getPrechatTextActive();
            long prechatText2 = preChatBranding.getPrechatText();
            int i3 = i2;
            he heVarH = q9Var.h(preChatBranding.getPrechatText(), prechatText2, preChatBranding.getPrechatText(), 0L, preChatBranding.getPrechatInputBackground(), preChatBranding.getPrechatInputBackground(), 0L, preChatBranding.getPrechatInputBackground(), 0L, 0L, (o2) null, preChatBranding.getPrechatTextActive(), 0L, preChatBranding.getPrechatBorder(), preChatBranding.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, prechatTextActive, prechatText, preChatBranding.getPrechatText(), 0L, 0L, 0L, 0L, preChatBranding.getPrechatError(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 0, 0, 0, 0, 3072, 1014994760, 4095);
            ChoiceListValue choiceListValue = (ChoiceListValue) CollectionsKt.getOrNull(list, p(m1Var));
            if (choiceListValue == null || (label = choiceListValue.getLabel()) == null) {
                label = "";
            }
            n0.g gVarD = n0.h.d(pk0.a.d.a.a());
            Modifier modifierC = i2.r.c(g3.h(cVar.k(modifier, androidx.compose.material3.b.b.b(), true), 0.0f, 1, (Object) null), composer, 0);
            n2 n2Var = new n2(0, (Boolean) null, uVar.h(), uVar.g(), (l0) null, (Boolean) null, (n3.e) null, 115, (DefaultConstructorMarker) null);
            boolean z2 = preChatErrorType != PreChatErrorType.None;
            Object objO = composer.O();
            Composer.a aVar3 = Composer.a;
            if (objO == aVar3.a()) {
                objO = new Function1() { // from class: lk0.k
                    public final Object invoke(Object obj) {
                        return q.t((String) obj);
                    }
                };
                composer.I(objO);
            }
            x9.f(label, (Function1) objO, modifierC, z, true, (z2) null, s1.v.e(660743489, true, new Function2() { // from class: lk0.l
                public final Object invoke(Object obj, Object obj2) {
                    return q.u(str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2) null, (Function2) null, s1.v.e(447186910, true, new Function2() { // from class: lk0.m
                public final Object invoke(Object obj, Object obj2) {
                    return q.v(z, o1Var, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2) null, (Function2) null, function2, z2, (e1) null, n2Var, (m2) null, false, 0, 0, (e0.m) null, gVarD, heVarH, composer, 806903856, 0, 0, 2051488);
            Modifier modifierH = g3.h(modifier, 0.0f, 1, (Object) null);
            boolean zM = z ? m(o1Var) : false;
            Object objO2 = composer.O();
            if (objO2 == aVar3.a()) {
                o1Var2 = o1Var;
                objO2 = new Function0() { // from class: lk0.n
                    public final Object invoke() {
                        return q.w(o1Var2);
                    }
                };
                composer.I(objO2);
            } else {
                o1Var2 = o1Var;
            }
            cVar.d(zM, (Function0) objO2, modifierH, (androidx.compose.foundation.v2) null, false, (x1) null, 0L, 0.0f, 0.0f, (androidx.compose.foundation.t) null, s1.v.e(995032805, true, new Function3() { // from class: lk0.o
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return q.x(list, m1Var, function3, o1Var2, (e0) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 48, (androidx.compose.material3.c.a << 3) | 6 | ((i3 << 3) & 112), 1016);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(String str) {
        Intrinsics.checkNotNullParameter(str, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(String str, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(660743489, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormDropDownMenu.kt:87)");
            }
            af.g(str, (Modifier) null, 0L, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262142);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(boolean z, o1 o1Var, Composer composer, int i) {
        Composer composer2;
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(447186910, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormDropDownMenu.kt:98)");
            }
            if (z) {
                composer.v(-843266873);
                composer2 = composer;
                h6.a.b(m(o1Var), (Modifier) null, composer2, h6.c << 6, 2);
            } else {
                composer2 = composer;
                composer2.v(-848058140);
            }
            composer2.t();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(o1 o1Var) {
        n(o1Var, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(final List list, final m1 m1Var, final Function2 function2, final o1 o1Var, e0 e0Var, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(e0Var, "$this$ExposedDropdownMenu");
        if (composer2.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(995032805, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormDropDownMenu.kt:121)");
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final ChoiceListValue choiceListValue = (ChoiceListValue) it.next();
                s1.b bVarE = s1.v.e(-1208332944, true, new Function2() { // from class: lk0.p
                    public final Object invoke(Object obj, Object obj2) {
                        return q.y(choiceListValue, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54);
                boolean zChanged = composer2.changed(m1Var) | composer2.R(list) | composer2.R(choiceListValue) | composer2.changed(function2);
                Object objO = composer2.O();
                if (zChanged || objO == Composer.a.a()) {
                    Function0 function0 = new Function0() { // from class: lk0.g
                        public final Object invoke() {
                            return q.z(list, choiceListValue, function2, m1Var, o1Var);
                        }
                    };
                    composer2.I(function0);
                    objO = function0;
                }
                g1.o.e(bVarE, (Function0) objO, (Modifier) null, (Function2) null, (Function2) null, false, (b8) null, (r2) null, (e0.m) null, composer2, 6, 508);
                composer2 = composer;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(ChoiceListValue choiceListValue, Composer composer, int i) {
        if (composer.g((i & 3) != 2, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1208332944, i, -1, "com.salesforce.android.smi.ui.internal.screens.prechat.components.FormDropdownMenu.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FormDropDownMenu.kt:123)");
            }
            af.g(choiceListValue.getLabel(), (Modifier) null, 0L, (i3) null, 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 0, 0, 262142);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(List list, ChoiceListValue choiceListValue, Function2 function2, m1 m1Var, o1 o1Var) {
        q(m1Var, list.indexOf(choiceListValue));
        function2.invoke(Integer.valueOf(list.indexOf(choiceListValue)), choiceListValue);
        n(o1Var, false);
        return Unit.INSTANCE;
    }
}
