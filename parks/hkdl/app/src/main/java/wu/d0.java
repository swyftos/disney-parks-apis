package wu;

import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.v1;
import b1.y5;
import com.google.android.gms.vision.barcode.Barcode;
import g3.z2;
import k1.d3;
import k1.k2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aW\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/r2;", "contentPadding", "Lwu/n;", "filterToggleModel", "", "groupPosition", "groupTotal", "Lkotlin/Function1;", "", "onClick", "g", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/r2;Lwu/n;IILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStatelessFilterToggleButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StatelessFilterToggleButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/StatelessFilterToggleButtonKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,81:1\n113#2:82\n113#2:89\n113#2:90\n113#2:91\n113#2:104\n113#2:105\n1282#3,6:83\n1282#3,6:92\n1282#3,6:98\n1282#3,6:106\n*S KotlinDebug\n*F\n+ 1 StatelessFilterToggleButton.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/filters/StatelessFilterToggleButtonKt\n*L\n36#1:82\n59#1:89\n63#1:90\n64#1:91\n74#1:104\n75#1:105\n40#1:83,6\n65#1:92,6\n56#1:98,6\n76#1:106,6\n*E\n"})
public final class d0 {
    /* JADX WARN: Code duplicated, block: B:101:0x0149  */
    /* JADX WARN: Code duplicated, block: B:104:0x0155  */
    /* JADX WARN: Code duplicated, block: B:107:0x0163  */
    /* JADX WARN: Code duplicated, block: B:108:0x0168  */
    /* JADX WARN: Code duplicated, block: B:111:0x0174  */
    /* JADX WARN: Code duplicated, block: B:112:0x017b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0185  */
    /* JADX WARN: Code duplicated, block: B:117:0x018e  */
    /* JADX WARN: Code duplicated, block: B:120:0x0199  */
    /* JADX WARN: Code duplicated, block: B:121:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:123:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:125:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:128:0x0242  */
    /* JADX WARN: Code duplicated, block: B:130:0x0248  */
    /* JADX WARN: Code duplicated, block: B:136:0x0262  */
    /* JADX WARN: Code duplicated, block: B:138:0x026a  */
    /* JADX WARN: Code duplicated, block: B:141:0x0281  */
    /* JADX WARN: Code duplicated, block: B:143:0x0285  */
    /* JADX WARN: Code duplicated, block: B:145:0x0289  */
    /* JADX WARN: Code duplicated, block: B:147:0x028f  */
    /* JADX WARN: Code duplicated, block: B:152:0x029c  */
    /* JADX WARN: Code duplicated, block: B:154:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:157:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:159:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:31:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009e  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:86:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x010c  */
    /* JADX WARN: Code duplicated, block: B:91:0x0123  */
    /* JADX WARN: Code duplicated, block: B:93:0x0126  */
    /* JADX WARN: Code duplicated, block: B:94:0x0128  */
    /* JADX WARN: Code duplicated, block: B:96:0x012c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0138  */
    public static final void g(Modifier modifier, r2 r2Var, FilterToggleModel filterToggleModel, int i, int i2, Function1<? super FilterToggleModel, Unit> function1, Composer composer, final int i3, final int i4) {
        Modifier modifier2;
        int i5;
        r2 r2VarF;
        FilterToggleModel filterToggleModel2;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        boolean z;
        boolean z2;
        final int i13;
        final Function1<? super FilterToggleModel, Unit> function2;
        final Modifier modifier3;
        final r2 r2Var2;
        final FilterToggleModel filterToggleModel3;
        final int i14;
        d3 d3VarF;
        Modifier modifier4;
        int i15;
        int i16;
        r2 r2Var3;
        Object objO;
        long j;
        long jC;
        long jC2;
        String strA;
        final String strB;
        int i17;
        final String str;
        boolean zChanged;
        Object objO2;
        boolean z3;
        boolean z4;
        Object objO3;
        int i18;
        Composer composerD = composer.D(-1649801040);
        int i19 = i4 & 1;
        if (i19 != 0) {
            i5 = i3 | 6;
            modifier2 = modifier;
        } else if ((i3 & 6) == 0) {
            modifier2 = modifier;
            i5 = (composerD.changed(modifier2) ? 4 : 2) | i3;
        } else {
            modifier2 = modifier;
            i5 = i3;
        }
        int i20 = i4 & 2;
        if (i20 == 0) {
            if ((i3 & 48) == 0) {
                r2VarF = r2Var;
                i5 |= composerD.changed(r2VarF) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    filterToggleModel2 = filterToggleModel;
                    if (composerD.changed(filterToggleModel2)) {
                        i18 = 256;
                    }
                    i5 |= i18;
                } else {
                    filterToggleModel2 = filterToggleModel;
                }
                i18 = Barcode.ITF;
                i5 |= i18;
            } else {
                filterToggleModel2 = filterToggleModel;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    i7 = i;
                    if (composerD.z(i7)) {
                        i8 = Barcode.PDF417;
                    } else {
                        i8 = Barcode.UPC_E;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 16;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        if (composerD.z(i2)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i5 |= i10;
                    }
                    i11 = i4 & 32;
                    if (i11 != 0) {
                        i5 |= 196608;
                    } else if ((i3 & 196608) == 0) {
                        if (composerD.R(function1)) {
                            i12 = 131072;
                        } else {
                            i12 = 65536;
                        }
                        i5 |= i12;
                    }
                    z = false;
                    if ((i5 & 74899) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (composerD.g(z2, i5 & 1)) {
                        composerD.S();
                        if ((i3 & 1) != 0 || composerD.s()) {
                            if (i19 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i20 != 0) {
                                r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                            }
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                                filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                            }
                            if (i6 != 0) {
                                i7 = -1;
                            }
                            if (i9 != 0) {
                                i15 = 0;
                            } else {
                                i15 = i2;
                            }
                            if (i11 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = new Function1() { // from class: wu.x
                                        public final Object invoke(Object obj) {
                                            return d0.h((FilterToggleModel) obj);
                                        }
                                    };
                                    composerD.I(objO);
                                }
                                function2 = (Function1) objO;
                            } else {
                                function2 = function1;
                            }
                            i16 = i5;
                            filterToggleModel3 = filterToggleModel2;
                            i14 = i7;
                            i13 = i15;
                            r2Var3 = r2VarF;
                        } else {
                            composerD.r();
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                            }
                            function2 = function1;
                            modifier4 = modifier2;
                            i16 = i5;
                            r2Var3 = r2VarF;
                            filterToggleModel3 = filterToggleModel2;
                            i14 = i7;
                            i13 = i2;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                        }
                        if (filterToggleModel3.getEnabled()) {
                            j = k3.a.t();
                        } else {
                            j = androidx.compose.ui.graphics.i0.b.j();
                        }
                        if (filterToggleModel3.getEnabled()) {
                            jC = androidx.compose.ui.graphics.i0.b.j();
                        } else {
                            jC = k3.a.c();
                        }
                        if (filterToggleModel3.getEnabled()) {
                            jC2 = k3.a.t();
                        } else {
                            jC2 = k3.a.c();
                        }
                        final long j2 = jC;
                        long j3 = jC2;
                        if (filterToggleModel3.getEnabled()) {
                            composerD.v(-1911348630);
                            strA = b3.h.a(pu.f.mobile_order_home_toggle_active, composerD, 0);
                            composerD.t();
                        } else {
                            composerD.v(-1911271130);
                            strA = b3.h.a(pu.f.mobile_order_home_toggle_not_active, composerD, 0);
                            composerD.t();
                        }
                        if (i13 > 0) {
                            composerD.v(-1911145146);
                            z = false;
                            strB = b3.h.b(pu.f.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, composerD, 0);
                            composerD.t();
                        } else {
                            composerD.v(-1911034848);
                            composerD.t();
                            strB = "";
                        }
                        androidx.compose.foundation.t tVarA = androidx.compose.foundation.u.a(u3.h.h(2), j3);
                        n0.g gVarA = n0.h.a(50);
                        i17 = i16;
                        str = strA;
                        b1.w wVarH = b1.x.a.h(j, 0L, 0L, composerD, b1.x.l << 9, 6);
                        float f = 1;
                        float f2 = 0;
                        Modifier modifierO = o2.o(g3.a(modifier4, u3.h.h(f), u3.h.h(f)), u3.h.h(f2), u3.h.h(f2));
                        int i21 = (i17 & 896) ^ 384;
                        zChanged = ((i21 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256) | composerD.changed(strB) | composerD.changed(str);
                        objO2 = composerD.O();
                        if (zChanged || objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: wu.y
                                public final Object invoke(Object obj) {
                                    return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO2);
                        }
                        Modifier modifierF = d3.u.f(modifierO, false, (Function1) objO2, 1, (Object) null);
                        if ((458752 & i17) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | ((i21 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256);
                        objO3 = composerD.O();
                        if (z4 || objO3 == Composer.a.a()) {
                            objO3 = new Function0() { // from class: wu.z
                                public final Object invoke() {
                                    return d0.j(function2, filterToggleModel3);
                                }
                            };
                            composerD.I(objO3);
                        }
                        r2 r2Var4 = r2Var3;
                        b1.b0.g((Function0) objO3, modifierF, false, (e0.m) null, (b1.y) null, gVarA, tVarA, wVarH, r2Var4, s1.v.e(769427838, true, new Function3() { // from class: wu.a0
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return d0.k(filterToggleModel3, j2, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerD, 54), composerD, ((i17 << 21) & 234881024) | 805306368, 28);
                        composerD = composerD;
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        r2Var2 = r2Var4;
                    } else {
                        composerD.r();
                        i13 = i2;
                        function2 = function1;
                        modifier3 = modifier2;
                        r2Var2 = r2VarF;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                    }
                    d3VarF = composerD.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: wu.b0
                            public final Object invoke(Object obj, Object obj2) {
                                return d0.m(modifier3, r2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 24576;
                i11 = i4 & 32;
                if (i11 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerD.R(function1)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                z = false;
                if ((i5 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerD.g(z2, i5 & 1)) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i19 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i20 != 0) {
                            r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i15 = 0;
                        } else {
                            i15 = i2;
                        }
                        if (i11 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        r2Var3 = r2VarF;
                    } else {
                        if (i19 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i20 != 0) {
                            r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i15 = 0;
                        } else {
                            i15 = i2;
                        }
                        if (i11 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        r2Var3 = r2VarF;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                    }
                    if (filterToggleModel3.getEnabled()) {
                        j = k3.a.t();
                    } else {
                        j = androidx.compose.ui.graphics.i0.b.j();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jC = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        jC = k3.a.c();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jC2 = k3.a.t();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j4 = jC;
                    long j5 = jC2;
                    if (filterToggleModel3.getEnabled()) {
                        composerD.v(-1911348630);
                        strA = b3.h.a(pu.f.mobile_order_home_toggle_active, composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(-1911271130);
                        strA = b3.h.a(pu.f.mobile_order_home_toggle_not_active, composerD, 0);
                        composerD.t();
                    }
                    if (i13 > 0) {
                        composerD.v(-1911145146);
                        z = false;
                        strB = b3.h.b(pu.f.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(-1911034848);
                        composerD.t();
                        strB = "";
                    }
                    androidx.compose.foundation.t tVarA2 = androidx.compose.foundation.u.a(u3.h.h(2), j5);
                    n0.g gVarA2 = n0.h.a(50);
                    i17 = i16;
                    str = strA;
                    b1.w wVarH2 = b1.x.a.h(j, 0L, 0L, composerD, b1.x.l << 9, 6);
                    float f3 = 1;
                    float f4 = 0;
                    Modifier modifierO2 = o2.o(g3.a(modifier4, u3.h.h(f3), u3.h.h(f3)), u3.h.h(f4), u3.h.h(f4));
                    int i22 = (i17 & 896) ^ 384;
                    zChanged = ((i22 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256) | composerD.changed(strB) | composerD.changed(str);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: wu.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: wu.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierF2 = d3.u.f(modifierO2, false, (Function1) objO2, 1, (Object) null);
                    if ((458752 & i17) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | ((i22 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256);
                    objO3 = composerD.O();
                    if (z4) {
                        objO3 = new Function0() { // from class: wu.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: wu.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        composerD.I(objO3);
                    }
                    r2 r2Var5 = r2Var3;
                    b1.b0.g((Function0) objO3, modifierF2, false, (e0.m) null, (b1.y) null, gVarA2, tVarA2, wVarH2, r2Var5, s1.v.e(769427838, true, new Function3() { // from class: wu.a0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.k(filterToggleModel3, j4, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i17 << 21) & 234881024) | 805306368, 28);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    r2Var2 = r2Var5;
                } else {
                    composerD.r();
                    i13 = i2;
                    function2 = function1;
                    modifier3 = modifier2;
                    r2Var2 = r2VarF;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: wu.b0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.m(modifier3, r2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            i7 = i;
            i9 = i4 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerD.z(i2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 32;
                if (i11 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerD.R(function1)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                z = false;
                if ((i5 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerD.g(z2, i5 & 1)) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i19 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i20 != 0) {
                            r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i15 = 0;
                        } else {
                            i15 = i2;
                        }
                        if (i11 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        r2Var3 = r2VarF;
                    } else {
                        if (i19 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i20 != 0) {
                            r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i15 = 0;
                        } else {
                            i15 = i2;
                        }
                        if (i11 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        r2Var3 = r2VarF;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                    }
                    if (filterToggleModel3.getEnabled()) {
                        j = k3.a.t();
                    } else {
                        j = androidx.compose.ui.graphics.i0.b.j();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jC = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        jC = k3.a.c();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jC2 = k3.a.t();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j6 = jC;
                    long j7 = jC2;
                    if (filterToggleModel3.getEnabled()) {
                        composerD.v(-1911348630);
                        strA = b3.h.a(pu.f.mobile_order_home_toggle_active, composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(-1911271130);
                        strA = b3.h.a(pu.f.mobile_order_home_toggle_not_active, composerD, 0);
                        composerD.t();
                    }
                    if (i13 > 0) {
                        composerD.v(-1911145146);
                        z = false;
                        strB = b3.h.b(pu.f.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(-1911034848);
                        composerD.t();
                        strB = "";
                    }
                    androidx.compose.foundation.t tVarA3 = androidx.compose.foundation.u.a(u3.h.h(2), j7);
                    n0.g gVarA3 = n0.h.a(50);
                    i17 = i16;
                    str = strA;
                    b1.w wVarH3 = b1.x.a.h(j, 0L, 0L, composerD, b1.x.l << 9, 6);
                    float f5 = 1;
                    float f6 = 0;
                    Modifier modifierO3 = o2.o(g3.a(modifier4, u3.h.h(f5), u3.h.h(f5)), u3.h.h(f6), u3.h.h(f6));
                    int i23 = (i17 & 896) ^ 384;
                    zChanged = ((i23 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256) | composerD.changed(strB) | composerD.changed(str);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: wu.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: wu.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierF3 = d3.u.f(modifierO3, false, (Function1) objO2, 1, (Object) null);
                    if ((458752 & i17) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | ((i23 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256);
                    objO3 = composerD.O();
                    if (z4) {
                        objO3 = new Function0() { // from class: wu.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: wu.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        composerD.I(objO3);
                    }
                    r2 r2Var6 = r2Var3;
                    b1.b0.g((Function0) objO3, modifierF3, false, (e0.m) null, (b1.y) null, gVarA3, tVarA3, wVarH3, r2Var6, s1.v.e(769427838, true, new Function3() { // from class: wu.a0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.k(filterToggleModel3, j6, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i17 << 21) & 234881024) | 805306368, 28);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    r2Var2 = r2Var6;
                } else {
                    composerD.r();
                    i13 = i2;
                    function2 = function1;
                    modifier3 = modifier2;
                    r2Var2 = r2VarF;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: wu.b0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.m(modifier3, r2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            i11 = i4 & 32;
            if (i11 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerD.R(function1)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            z = false;
            if ((i5 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i5 & 1)) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i19 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i20 != 0) {
                        r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i15 = 0;
                    } else {
                        i15 = i2;
                    }
                    if (i11 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    r2Var3 = r2VarF;
                } else {
                    if (i19 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i20 != 0) {
                        r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i15 = 0;
                    } else {
                        i15 = i2;
                    }
                    if (i11 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    r2Var3 = r2VarF;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                }
                if (filterToggleModel3.getEnabled()) {
                    j = k3.a.t();
                } else {
                    j = androidx.compose.ui.graphics.i0.b.j();
                }
                if (filterToggleModel3.getEnabled()) {
                    jC = androidx.compose.ui.graphics.i0.b.j();
                } else {
                    jC = k3.a.c();
                }
                if (filterToggleModel3.getEnabled()) {
                    jC2 = k3.a.t();
                } else {
                    jC2 = k3.a.c();
                }
                final long j8 = jC;
                long j9 = jC2;
                if (filterToggleModel3.getEnabled()) {
                    composerD.v(-1911348630);
                    strA = b3.h.a(pu.f.mobile_order_home_toggle_active, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-1911271130);
                    strA = b3.h.a(pu.f.mobile_order_home_toggle_not_active, composerD, 0);
                    composerD.t();
                }
                if (i13 > 0) {
                    composerD.v(-1911145146);
                    z = false;
                    strB = b3.h.b(pu.f.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-1911034848);
                    composerD.t();
                    strB = "";
                }
                androidx.compose.foundation.t tVarA4 = androidx.compose.foundation.u.a(u3.h.h(2), j9);
                n0.g gVarA4 = n0.h.a(50);
                i17 = i16;
                str = strA;
                b1.w wVarH4 = b1.x.a.h(j, 0L, 0L, composerD, b1.x.l << 9, 6);
                float f7 = 1;
                float f8 = 0;
                Modifier modifierO4 = o2.o(g3.a(modifier4, u3.h.h(f7), u3.h.h(f7)), u3.h.h(f8), u3.h.h(f8));
                int i24 = (i17 & 896) ^ 384;
                zChanged = ((i24 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256) | composerD.changed(strB) | composerD.changed(str);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: wu.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: wu.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF4 = d3.u.f(modifierO4, false, (Function1) objO2, 1, (Object) null);
                if ((458752 & i17) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | ((i24 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256);
                objO3 = composerD.O();
                if (z4) {
                    objO3 = new Function0() { // from class: wu.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: wu.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    composerD.I(objO3);
                }
                r2 r2Var7 = r2Var3;
                b1.b0.g((Function0) objO3, modifierF4, false, (e0.m) null, (b1.y) null, gVarA4, tVarA4, wVarH4, r2Var7, s1.v.e(769427838, true, new Function3() { // from class: wu.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.k(filterToggleModel3, j8, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i17 << 21) & 234881024) | 805306368, 28);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                r2Var2 = r2Var7;
            } else {
                composerD.r();
                i13 = i2;
                function2 = function1;
                modifier3 = modifier2;
                r2Var2 = r2VarF;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: wu.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.m(modifier3, r2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        r2VarF = r2Var;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                filterToggleModel2 = filterToggleModel;
                if (composerD.changed(filterToggleModel2)) {
                    i18 = 256;
                }
                i5 |= i18;
            } else {
                filterToggleModel2 = filterToggleModel;
            }
            i18 = Barcode.ITF;
            i5 |= i18;
        } else {
            filterToggleModel2 = filterToggleModel;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                i7 = i;
                if (composerD.z(i7)) {
                    i8 = Barcode.PDF417;
                } else {
                    i8 = Barcode.UPC_E;
                }
                i5 |= i8;
            }
            i9 = i4 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (composerD.z(i2)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i5 |= i10;
                }
                i11 = i4 & 32;
                if (i11 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (composerD.R(function1)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i5 |= i12;
                }
                z = false;
                if ((i5 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerD.g(z2, i5 & 1)) {
                    composerD.S();
                    if ((i3 & 1) != 0) {
                        if (i19 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i20 != 0) {
                            r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i15 = 0;
                        } else {
                            i15 = i2;
                        }
                        if (i11 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        r2Var3 = r2VarF;
                    } else {
                        if (i19 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i20 != 0) {
                            r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                        }
                        if ((i4 & 4) != 0) {
                            i5 &= -897;
                            filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                        }
                        if (i6 != 0) {
                            i7 = -1;
                        }
                        if (i9 != 0) {
                            i15 = 0;
                        } else {
                            i15 = i2;
                        }
                        if (i11 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = new Function1() { // from class: wu.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                composerD.I(objO);
                            }
                            function2 = (Function1) objO;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        r2Var3 = r2VarF;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                    }
                    if (filterToggleModel3.getEnabled()) {
                        j = k3.a.t();
                    } else {
                        j = androidx.compose.ui.graphics.i0.b.j();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jC = androidx.compose.ui.graphics.i0.b.j();
                    } else {
                        jC = k3.a.c();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jC2 = k3.a.t();
                    } else {
                        jC2 = k3.a.c();
                    }
                    final long j10 = jC;
                    long j11 = jC2;
                    if (filterToggleModel3.getEnabled()) {
                        composerD.v(-1911348630);
                        strA = b3.h.a(pu.f.mobile_order_home_toggle_active, composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(-1911271130);
                        strA = b3.h.a(pu.f.mobile_order_home_toggle_not_active, composerD, 0);
                        composerD.t();
                    }
                    if (i13 > 0) {
                        composerD.v(-1911145146);
                        z = false;
                        strB = b3.h.b(pu.f.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, composerD, 0);
                        composerD.t();
                    } else {
                        composerD.v(-1911034848);
                        composerD.t();
                        strB = "";
                    }
                    androidx.compose.foundation.t tVarA5 = androidx.compose.foundation.u.a(u3.h.h(2), j11);
                    n0.g gVarA5 = n0.h.a(50);
                    i17 = i16;
                    str = strA;
                    b1.w wVarH5 = b1.x.a.h(j, 0L, 0L, composerD, b1.x.l << 9, 6);
                    float f9 = 1;
                    float f10 = 0;
                    Modifier modifierO5 = o2.o(g3.a(modifier4, u3.h.h(f9), u3.h.h(f9)), u3.h.h(f10), u3.h.h(f10));
                    int i25 = (i17 & 896) ^ 384;
                    zChanged = ((i25 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256) | composerD.changed(strB) | composerD.changed(str);
                    objO2 = composerD.O();
                    if (zChanged) {
                        objO2 = new Function1() { // from class: wu.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: wu.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO2);
                    }
                    Modifier modifierF5 = d3.u.f(modifierO5, false, (Function1) objO2, 1, (Object) null);
                    if ((458752 & i17) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | ((i25 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256);
                    objO3 = composerD.O();
                    if (z4) {
                        objO3 = new Function0() { // from class: wu.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function0() { // from class: wu.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        composerD.I(objO3);
                    }
                    r2 r2Var8 = r2Var3;
                    b1.b0.g((Function0) objO3, modifierF5, false, (e0.m) null, (b1.y) null, gVarA5, tVarA5, wVarH5, r2Var8, s1.v.e(769427838, true, new Function3() { // from class: wu.a0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.k(filterToggleModel3, j10, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerD, 54), composerD, ((i17 << 21) & 234881024) | 805306368, 28);
                    composerD = composerD;
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier4;
                    r2Var2 = r2Var8;
                } else {
                    composerD.r();
                    i13 = i2;
                    function2 = function1;
                    modifier3 = modifier2;
                    r2Var2 = r2VarF;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: wu.b0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.m(modifier3, r2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            i11 = i4 & 32;
            if (i11 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerD.R(function1)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            z = false;
            if ((i5 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i5 & 1)) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i19 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i20 != 0) {
                        r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i15 = 0;
                    } else {
                        i15 = i2;
                    }
                    if (i11 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    r2Var3 = r2VarF;
                } else {
                    if (i19 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i20 != 0) {
                        r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i15 = 0;
                    } else {
                        i15 = i2;
                    }
                    if (i11 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    r2Var3 = r2VarF;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                }
                if (filterToggleModel3.getEnabled()) {
                    j = k3.a.t();
                } else {
                    j = androidx.compose.ui.graphics.i0.b.j();
                }
                if (filterToggleModel3.getEnabled()) {
                    jC = androidx.compose.ui.graphics.i0.b.j();
                } else {
                    jC = k3.a.c();
                }
                if (filterToggleModel3.getEnabled()) {
                    jC2 = k3.a.t();
                } else {
                    jC2 = k3.a.c();
                }
                final long j12 = jC;
                long j13 = jC2;
                if (filterToggleModel3.getEnabled()) {
                    composerD.v(-1911348630);
                    strA = b3.h.a(pu.f.mobile_order_home_toggle_active, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-1911271130);
                    strA = b3.h.a(pu.f.mobile_order_home_toggle_not_active, composerD, 0);
                    composerD.t();
                }
                if (i13 > 0) {
                    composerD.v(-1911145146);
                    z = false;
                    strB = b3.h.b(pu.f.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-1911034848);
                    composerD.t();
                    strB = "";
                }
                androidx.compose.foundation.t tVarA6 = androidx.compose.foundation.u.a(u3.h.h(2), j13);
                n0.g gVarA6 = n0.h.a(50);
                i17 = i16;
                str = strA;
                b1.w wVarH6 = b1.x.a.h(j, 0L, 0L, composerD, b1.x.l << 9, 6);
                float f11 = 1;
                float f12 = 0;
                Modifier modifierO6 = o2.o(g3.a(modifier4, u3.h.h(f11), u3.h.h(f11)), u3.h.h(f12), u3.h.h(f12));
                int i26 = (i17 & 896) ^ 384;
                zChanged = ((i26 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256) | composerD.changed(strB) | composerD.changed(str);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: wu.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: wu.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF6 = d3.u.f(modifierO6, false, (Function1) objO2, 1, (Object) null);
                if ((458752 & i17) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | ((i26 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256);
                objO3 = composerD.O();
                if (z4) {
                    objO3 = new Function0() { // from class: wu.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: wu.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    composerD.I(objO3);
                }
                r2 r2Var9 = r2Var3;
                b1.b0.g((Function0) objO3, modifierF6, false, (e0.m) null, (b1.y) null, gVarA6, tVarA6, wVarH6, r2Var9, s1.v.e(769427838, true, new Function3() { // from class: wu.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.k(filterToggleModel3, j12, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i17 << 21) & 234881024) | 805306368, 28);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                r2Var2 = r2Var9;
            } else {
                composerD.r();
                i13 = i2;
                function2 = function1;
                modifier3 = modifier2;
                r2Var2 = r2VarF;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: wu.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.m(modifier3, r2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        i7 = i;
        i9 = i4 & 16;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                if (composerD.z(i2)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i5 |= i10;
            }
            i11 = i4 & 32;
            if (i11 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (composerD.R(function1)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i5 |= i12;
            }
            z = false;
            if ((i5 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerD.g(z2, i5 & 1)) {
                composerD.S();
                if ((i3 & 1) != 0) {
                    if (i19 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i20 != 0) {
                        r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i15 = 0;
                    } else {
                        i15 = i2;
                    }
                    if (i11 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    r2Var3 = r2VarF;
                } else {
                    if (i19 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i20 != 0) {
                        r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                    }
                    if ((i4 & 4) != 0) {
                        i5 &= -897;
                        filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                    }
                    if (i6 != 0) {
                        i7 = -1;
                    }
                    if (i9 != 0) {
                        i15 = 0;
                    } else {
                        i15 = i2;
                    }
                    if (i11 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function1() { // from class: wu.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            composerD.I(objO);
                        }
                        function2 = (Function1) objO;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    r2Var3 = r2VarF;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                }
                if (filterToggleModel3.getEnabled()) {
                    j = k3.a.t();
                } else {
                    j = androidx.compose.ui.graphics.i0.b.j();
                }
                if (filterToggleModel3.getEnabled()) {
                    jC = androidx.compose.ui.graphics.i0.b.j();
                } else {
                    jC = k3.a.c();
                }
                if (filterToggleModel3.getEnabled()) {
                    jC2 = k3.a.t();
                } else {
                    jC2 = k3.a.c();
                }
                final long j14 = jC;
                long j15 = jC2;
                if (filterToggleModel3.getEnabled()) {
                    composerD.v(-1911348630);
                    strA = b3.h.a(pu.f.mobile_order_home_toggle_active, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-1911271130);
                    strA = b3.h.a(pu.f.mobile_order_home_toggle_not_active, composerD, 0);
                    composerD.t();
                }
                if (i13 > 0) {
                    composerD.v(-1911145146);
                    z = false;
                    strB = b3.h.b(pu.f.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-1911034848);
                    composerD.t();
                    strB = "";
                }
                androidx.compose.foundation.t tVarA7 = androidx.compose.foundation.u.a(u3.h.h(2), j15);
                n0.g gVarA7 = n0.h.a(50);
                i17 = i16;
                str = strA;
                b1.w wVarH7 = b1.x.a.h(j, 0L, 0L, composerD, b1.x.l << 9, 6);
                float f13 = 1;
                float f14 = 0;
                Modifier modifierO7 = o2.o(g3.a(modifier4, u3.h.h(f13), u3.h.h(f13)), u3.h.h(f14), u3.h.h(f14));
                int i27 = (i17 & 896) ^ 384;
                zChanged = ((i27 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256) | composerD.changed(strB) | composerD.changed(str);
                objO2 = composerD.O();
                if (zChanged) {
                    objO2 = new Function1() { // from class: wu.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: wu.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF7 = d3.u.f(modifierO7, false, (Function1) objO2, 1, (Object) null);
                if ((458752 & i17) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | ((i27 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256);
                objO3 = composerD.O();
                if (z4) {
                    objO3 = new Function0() { // from class: wu.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function0() { // from class: wu.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    composerD.I(objO3);
                }
                r2 r2Var10 = r2Var3;
                b1.b0.g((Function0) objO3, modifierF7, false, (e0.m) null, (b1.y) null, gVarA7, tVarA7, wVarH7, r2Var10, s1.v.e(769427838, true, new Function3() { // from class: wu.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.k(filterToggleModel3, j14, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, ((i17 << 21) & 234881024) | 805306368, 28);
                composerD = composerD;
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier4;
                r2Var2 = r2Var10;
            } else {
                composerD.r();
                i13 = i2;
                function2 = function1;
                modifier3 = modifier2;
                r2Var2 = r2VarF;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: wu.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.m(modifier3, r2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        i11 = i4 & 32;
        if (i11 != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (composerD.R(function1)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i5 |= i12;
        }
        z = false;
        if ((i5 & 74899) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerD.g(z2, i5 & 1)) {
            composerD.S();
            if ((i3 & 1) != 0) {
                if (i19 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i20 != 0) {
                    r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                }
                if (i6 != 0) {
                    i7 = -1;
                }
                if (i9 != 0) {
                    i15 = 0;
                } else {
                    i15 = i2;
                }
                if (i11 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: wu.x
                            public final Object invoke(Object obj) {
                                return d0.h((FilterToggleModel) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function2 = (Function1) objO;
                } else {
                    function2 = function1;
                }
                i16 = i5;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
                i13 = i15;
                r2Var3 = r2VarF;
            } else {
                if (i19 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i20 != 0) {
                    r2VarF = o2.f(u3.h.h(16), u3.h.h(4));
                }
                if ((i4 & 4) != 0) {
                    i5 &= -897;
                    filterToggleModel2 = new FilterToggleModel(null, "Toggle", false, false, 9, null);
                }
                if (i6 != 0) {
                    i7 = -1;
                }
                if (i9 != 0) {
                    i15 = 0;
                } else {
                    i15 = i2;
                }
                if (i11 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function1() { // from class: wu.x
                            public final Object invoke(Object obj) {
                                return d0.h((FilterToggleModel) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    function2 = (Function1) objO;
                } else {
                    function2 = function1;
                }
                i16 = i5;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
                i13 = i15;
                r2Var3 = r2VarF;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
            }
            if (filterToggleModel3.getEnabled()) {
                j = k3.a.t();
            } else {
                j = androidx.compose.ui.graphics.i0.b.j();
            }
            if (filterToggleModel3.getEnabled()) {
                jC = androidx.compose.ui.graphics.i0.b.j();
            } else {
                jC = k3.a.c();
            }
            if (filterToggleModel3.getEnabled()) {
                jC2 = k3.a.t();
            } else {
                jC2 = k3.a.c();
            }
            final long j16 = jC;
            long j17 = jC2;
            if (filterToggleModel3.getEnabled()) {
                composerD.v(-1911348630);
                strA = b3.h.a(pu.f.mobile_order_home_toggle_active, composerD, 0);
                composerD.t();
            } else {
                composerD.v(-1911271130);
                strA = b3.h.a(pu.f.mobile_order_home_toggle_not_active, composerD, 0);
                composerD.t();
            }
            if (i13 > 0) {
                composerD.v(-1911145146);
                z = false;
                strB = b3.h.b(pu.f.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, composerD, 0);
                composerD.t();
            } else {
                composerD.v(-1911034848);
                composerD.t();
                strB = "";
            }
            androidx.compose.foundation.t tVarA8 = androidx.compose.foundation.u.a(u3.h.h(2), j17);
            n0.g gVarA8 = n0.h.a(50);
            i17 = i16;
            str = strA;
            b1.w wVarH8 = b1.x.a.h(j, 0L, 0L, composerD, b1.x.l << 9, 6);
            float f15 = 1;
            float f16 = 0;
            Modifier modifierO8 = o2.o(g3.a(modifier4, u3.h.h(f15), u3.h.h(f15)), u3.h.h(f16), u3.h.h(f16));
            int i28 = (i17 & 896) ^ 384;
            zChanged = ((i28 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256) | composerD.changed(strB) | composerD.changed(str);
            objO2 = composerD.O();
            if (zChanged) {
                objO2 = new Function1() { // from class: wu.y
                    public final Object invoke(Object obj) {
                        return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: wu.y
                    public final Object invoke(Object obj) {
                        return d0.i(filterToggleModel3, strB, str, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF8 = d3.u.f(modifierO8, false, (Function1) objO2, 1, (Object) null);
            if ((458752 & i17) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | ((i28 <= 256 && composerD.changed(filterToggleModel3)) || (i17 & 384) == 256);
            objO3 = composerD.O();
            if (z4) {
                objO3 = new Function0() { // from class: wu.z
                    public final Object invoke() {
                        return d0.j(function2, filterToggleModel3);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function0() { // from class: wu.z
                    public final Object invoke() {
                        return d0.j(function2, filterToggleModel3);
                    }
                };
                composerD.I(objO3);
            }
            r2 r2Var11 = r2Var3;
            b1.b0.g((Function0) objO3, modifierF8, false, (e0.m) null, (b1.y) null, gVarA8, tVarA8, wVarH8, r2Var11, s1.v.e(769427838, true, new Function3() { // from class: wu.a0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return d0.k(filterToggleModel3, j16, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, ((i17 << 21) & 234881024) | 805306368, 28);
            composerD = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier4;
            r2Var2 = r2Var11;
        } else {
            composerD.r();
            i13 = i2;
            function2 = function1;
            modifier3 = modifier2;
            r2Var2 = r2VarF;
            filterToggleModel3 = filterToggleModel2;
            i14 = i7;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: wu.b0
                public final Object invoke(Object obj, Object obj2) {
                    return d0.m(modifier3, r2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h(FilterToggleModel filterToggleModel) {
        Intrinsics.checkNotNullParameter(filterToggleModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(FilterToggleModel filterToggleModel, String str, String str2, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, filterToggleModel.getText() + ", " + str);
        d3.d0.r0(f0Var, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function1 function1, FilterToggleModel filterToggleModel) {
        function1.invoke(filterToggleModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(FilterToggleModel filterToggleModel, long j, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$OutlinedButton");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(769427838, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton.<anonymous> (StatelessFilterToggleButton.kt:70)");
            }
            String text = filterToggleModel.getText();
            float f = 1;
            Modifier modifierA = g3.a(o2.n(Modifier.a, u3.h.h(0)), u3.h.h(f), u3.h.h(f));
            Object objO = composer.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: wu.c0
                    public final Object invoke(Object obj) {
                        return d0.l((d3.f0) obj);
                    }
                };
                composer.I(objO);
            }
            y5.l(text, d3.u.c(modifierA, (Function1) objO), 0L, 0L, (k3.y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2.c(k3.z2.c(), j, 0L, (k3.d0) null, (k3.y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (r3.q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (r3.s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777214, (Object) null), composer, 0, 0, 65532);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(Modifier modifier, r2 r2Var, FilterToggleModel filterToggleModel, int i, int i2, Function1 function1, int i3, int i4, Composer composer, int i5) {
        g(modifier, r2Var, filterToggleModel, i, i2, function1, composer, k2.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
