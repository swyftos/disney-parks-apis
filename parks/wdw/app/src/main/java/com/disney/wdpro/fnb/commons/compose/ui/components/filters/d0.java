package com.disney.wdpro.fnb.commons.compose.ui.components.filters;

import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import j3.g3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aW\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/foundation/layout/s2;", "contentPadding", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;", "filterToggleModel", "", "groupPosition", "groupTotal", "Lkotlin/Function1;", "", "onClick", "g", "(Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/s2;Lcom/disney/wdpro/fnb/commons/compose/ui/components/filters/n;IILkotlin/jvm/functions/Function1;Ln1/m;II)V", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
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
    public static final void g(@Nullable androidx.compose.ui.e eVar, @Nullable s2 s2Var, @Nullable FilterToggleModel filterToggleModel, int i, int i2, @Nullable Function1<? super FilterToggleModel, Unit> function1, @Nullable n1.m mVar, final int i3, final int i4) {
        androidx.compose.ui.e eVar2;
        int i5;
        s2 s2VarF;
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
        final androidx.compose.ui.e eVar3;
        final s2 s2Var2;
        final FilterToggleModel filterToggleModel3;
        final int i14;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int i15;
        int i16;
        s2 s2Var3;
        Object objN;
        long jK;
        long jD;
        long jD2;
        String strA;
        final String strB;
        int i17;
        final String str;
        boolean zChanged;
        Object objN2;
        boolean z3;
        boolean z4;
        Object objN3;
        n1.m mVarA = mVar.A(-1649801040);
        int i18 = i4 & 1;
        if (i18 != 0) {
            i5 = i3 | 6;
            eVar2 = eVar;
        } else if ((i3 & 6) == 0) {
            eVar2 = eVar;
            i5 = (mVarA.changed(eVar2) ? 4 : 2) | i3;
        } else {
            eVar2 = eVar;
            i5 = i3;
        }
        int i19 = i4 & 2;
        if (i19 == 0) {
            if ((i3 & 48) == 0) {
                s2VarF = s2Var;
                i5 |= mVarA.changed(s2VarF) ? 32 : 16;
            }
            if ((i3 & 384) == 0) {
                if ((i4 & 4) == 0) {
                    filterToggleModel2 = filterToggleModel;
                    int i20 = mVarA.changed(filterToggleModel2) ? 256 : 128;
                    i5 |= i20;
                } else {
                    filterToggleModel2 = filterToggleModel;
                }
                i5 |= i20;
            } else {
                filterToggleModel2 = filterToggleModel;
            }
            i6 = i4 & 8;
            if (i6 != 0) {
                if ((i3 & 3072) == 0) {
                    i7 = i;
                    if (mVarA.w(i7)) {
                        i8 = 2048;
                    } else {
                        i8 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 16;
                if (i9 != 0) {
                    if ((i3 & 24576) == 0) {
                        if (mVarA.w(i2)) {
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
                        if (mVarA.P(function1)) {
                            i12 = 131072;
                        } else {
                            i12 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i5 |= i12;
                    }
                    z = false;
                    if ((i5 & 74899) != 74898) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (mVarA.e(z2, i5 & 1)) {
                        mVarA.Q();
                        if ((i3 & 1) != 0 || mVarA.p()) {
                            if (i18 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i19 != 0) {
                                s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                                objN = mVarA.N();
                                if (objN == n1.m.a.a()) {
                                    objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                        public final Object invoke(Object obj) {
                                            return d0.h((FilterToggleModel) obj);
                                        }
                                    };
                                    mVarA.G(objN);
                                }
                                function2 = (Function1) objN;
                            } else {
                                function2 = function1;
                            }
                            i16 = i5;
                            filterToggleModel3 = filterToggleModel2;
                            i14 = i7;
                            i13 = i15;
                            s2Var3 = s2VarF;
                        } else {
                            mVarA.n();
                            if ((i4 & 4) != 0) {
                                i5 &= -897;
                            }
                            function2 = function1;
                            eVar4 = eVar2;
                            i16 = i5;
                            s2Var3 = s2VarF;
                            filterToggleModel3 = filterToggleModel2;
                            i14 = i7;
                            i13 = i2;
                        }
                        mVarA.H();
                        if (n1.w.P()) {
                            n1.w.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                        }
                        if (filterToggleModel3.getEnabled()) {
                            jK = n3.a.C();
                        } else {
                            jK = androidx.compose.ui.graphics.i0.b.k();
                        }
                        if (filterToggleModel3.getEnabled()) {
                            jD = androidx.compose.ui.graphics.i0.b.k();
                        } else {
                            jD = n3.a.d();
                        }
                        if (filterToggleModel3.getEnabled()) {
                            jD2 = n3.a.C();
                        } else {
                            jD2 = n3.a.d();
                        }
                        final long j = jD;
                        long j2 = jD2;
                        if (filterToggleModel3.getEnabled()) {
                            mVarA.s(-1911348630);
                            strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_active, mVarA, 0);
                            mVarA.q();
                        } else {
                            mVarA.s(-1911271130);
                            strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_not_active, mVarA, 0);
                            mVarA.q();
                        }
                        if (i13 > 0) {
                            mVarA.s(-1911145146);
                            z = false;
                            strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, mVarA, 0);
                            mVarA.q();
                        } else {
                            mVarA.s(-1911034848);
                            mVarA.q();
                            strB = "";
                        }
                        androidx.compose.foundation.t tVarA = androidx.compose.foundation.u.a(x3.h.h(2), j2);
                        o0.g gVarA = o0.h.a(50);
                        i17 = i16;
                        str = strA;
                        c1.e0 e0VarH = c1.f0.a.h(jK, 0L, 0L, mVarA, c1.f0.l << 9, 6);
                        float f = 1;
                        float f2 = 0;
                        androidx.compose.ui.e eVarO = p2.o(i3.a(eVar4, x3.h.h(f), x3.h.h(f)), x3.h.h(f2), x3.h.h(f2));
                        int i21 = (i17 & 896) ^ 384;
                        zChanged = ((i21 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256) | mVarA.changed(strB) | mVarA.changed(str);
                        objN2 = mVarA.N();
                        if (zChanged || objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                                public final Object invoke(Object obj) {
                                    return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        androidx.compose.ui.e eVarF = g3.u.f(eVarO, false, (Function1) objN2, 1, (Object) null);
                        if ((458752 & i17) == 131072) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        z4 = z3 | ((i21 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256);
                        objN3 = mVarA.N();
                        if (z4 || objN3 == n1.m.a.a()) {
                            objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                                public final Object invoke() {
                                    return d0.j(function2, filterToggleModel3);
                                }
                            };
                            mVarA.G(objN3);
                        }
                        s2 s2Var4 = s2Var3;
                        c1.j0.g((Function0) objN3, eVarF, false, (f0.m) null, (c1.g0) null, gVarA, tVarA, e0VarH, s2Var4, v1.v.e(769427838, true, new Function3() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a0
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return d0.k(filterToggleModel3, j, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                            }
                        }, mVarA, 54), mVarA, ((i17 << 21) & 234881024) | 805306368, 28);
                        mVarA = mVarA;
                        if (n1.w.P()) {
                            n1.w.X();
                        }
                        eVar3 = eVar4;
                        s2Var2 = s2Var4;
                    } else {
                        mVarA.n();
                        i13 = i2;
                        function2 = function1;
                        eVar3 = eVar2;
                        s2Var2 = s2VarF;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                    }
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b0
                            public final Object invoke(Object obj, Object obj2) {
                                return d0.m(eVar3, s2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i5 |= 24576;
                i11 = i4 & 32;
                if (i11 != 0) {
                    i5 |= 196608;
                } else if ((i3 & 196608) == 0) {
                    if (mVarA.P(function1)) {
                        i12 = 131072;
                    } else {
                        i12 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i12;
                }
                z = false;
                if ((i5 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mVarA.e(z2, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        s2Var3 = s2VarF;
                    } else {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        s2Var3 = s2VarF;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jK = n3.a.C();
                    } else {
                        jK = androidx.compose.ui.graphics.i0.b.k();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jD = androidx.compose.ui.graphics.i0.b.k();
                    } else {
                        jD = n3.a.d();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jD2 = n3.a.C();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j3 = jD;
                    long j4 = jD2;
                    if (filterToggleModel3.getEnabled()) {
                        mVarA.s(-1911348630);
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_active, mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(-1911271130);
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_not_active, mVarA, 0);
                        mVarA.q();
                    }
                    if (i13 > 0) {
                        mVarA.s(-1911145146);
                        z = false;
                        strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(-1911034848);
                        mVarA.q();
                        strB = "";
                    }
                    androidx.compose.foundation.t tVarA2 = androidx.compose.foundation.u.a(x3.h.h(2), j4);
                    o0.g gVarA2 = o0.h.a(50);
                    i17 = i16;
                    str = strA;
                    c1.e0 e0VarH2 = c1.f0.a.h(jK, 0L, 0L, mVarA, c1.f0.l << 9, 6);
                    float f3 = 1;
                    float f4 = 0;
                    androidx.compose.ui.e eVarO2 = p2.o(i3.a(eVar4, x3.h.h(f3), x3.h.h(f3)), x3.h.h(f4), x3.h.h(f4));
                    int i22 = (i17 & 896) ^ 384;
                    zChanged = ((i22 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256) | mVarA.changed(strB) | mVarA.changed(str);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarF2 = g3.u.f(eVarO2, false, (Function1) objN2, 1, (Object) null);
                    if ((458752 & i17) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | ((i22 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256);
                    objN3 = mVarA.N();
                    if (z4) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    s2 s2Var5 = s2Var3;
                    c1.j0.g((Function0) objN3, eVarF2, false, (f0.m) null, (c1.g0) null, gVarA2, tVarA2, e0VarH2, s2Var5, v1.v.e(769427838, true, new Function3() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.k(filterToggleModel3, j3, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i17 << 21) & 234881024) | 805306368, 28);
                    mVarA = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    s2Var2 = s2Var5;
                } else {
                    mVarA.n();
                    i13 = i2;
                    function2 = function1;
                    eVar3 = eVar2;
                    s2Var2 = s2VarF;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.m(eVar3, s2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 3072;
            i7 = i;
            i9 = i4 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (mVarA.w(i2)) {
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
                    if (mVarA.P(function1)) {
                        i12 = 131072;
                    } else {
                        i12 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i12;
                }
                z = false;
                if ((i5 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mVarA.e(z2, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        s2Var3 = s2VarF;
                    } else {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        s2Var3 = s2VarF;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jK = n3.a.C();
                    } else {
                        jK = androidx.compose.ui.graphics.i0.b.k();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jD = androidx.compose.ui.graphics.i0.b.k();
                    } else {
                        jD = n3.a.d();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jD2 = n3.a.C();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j5 = jD;
                    long j6 = jD2;
                    if (filterToggleModel3.getEnabled()) {
                        mVarA.s(-1911348630);
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_active, mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(-1911271130);
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_not_active, mVarA, 0);
                        mVarA.q();
                    }
                    if (i13 > 0) {
                        mVarA.s(-1911145146);
                        z = false;
                        strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(-1911034848);
                        mVarA.q();
                        strB = "";
                    }
                    androidx.compose.foundation.t tVarA3 = androidx.compose.foundation.u.a(x3.h.h(2), j6);
                    o0.g gVarA3 = o0.h.a(50);
                    i17 = i16;
                    str = strA;
                    c1.e0 e0VarH3 = c1.f0.a.h(jK, 0L, 0L, mVarA, c1.f0.l << 9, 6);
                    float f5 = 1;
                    float f6 = 0;
                    androidx.compose.ui.e eVarO3 = p2.o(i3.a(eVar4, x3.h.h(f5), x3.h.h(f5)), x3.h.h(f6), x3.h.h(f6));
                    int i23 = (i17 & 896) ^ 384;
                    zChanged = ((i23 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256) | mVarA.changed(strB) | mVarA.changed(str);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarF3 = g3.u.f(eVarO3, false, (Function1) objN2, 1, (Object) null);
                    if ((458752 & i17) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | ((i23 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256);
                    objN3 = mVarA.N();
                    if (z4) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    s2 s2Var6 = s2Var3;
                    c1.j0.g((Function0) objN3, eVarF3, false, (f0.m) null, (c1.g0) null, gVarA3, tVarA3, e0VarH3, s2Var6, v1.v.e(769427838, true, new Function3() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.k(filterToggleModel3, j5, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i17 << 21) & 234881024) | 805306368, 28);
                    mVarA = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    s2Var2 = s2Var6;
                } else {
                    mVarA.n();
                    i13 = i2;
                    function2 = function1;
                    eVar3 = eVar2;
                    s2Var2 = s2VarF;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.m(eVar3, s2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            i11 = i4 & 32;
            if (i11 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (mVarA.P(function1)) {
                    i12 = 131072;
                } else {
                    i12 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i12;
            }
            z = false;
            if ((i5 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA.e(z2, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    s2Var3 = s2VarF;
                } else {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    s2Var3 = s2VarF;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                }
                if (filterToggleModel3.getEnabled()) {
                    jK = n3.a.C();
                } else {
                    jK = androidx.compose.ui.graphics.i0.b.k();
                }
                if (filterToggleModel3.getEnabled()) {
                    jD = androidx.compose.ui.graphics.i0.b.k();
                } else {
                    jD = n3.a.d();
                }
                if (filterToggleModel3.getEnabled()) {
                    jD2 = n3.a.C();
                } else {
                    jD2 = n3.a.d();
                }
                final long j7 = jD;
                long j8 = jD2;
                if (filterToggleModel3.getEnabled()) {
                    mVarA.s(-1911348630);
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_active, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(-1911271130);
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_not_active, mVarA, 0);
                    mVarA.q();
                }
                if (i13 > 0) {
                    mVarA.s(-1911145146);
                    z = false;
                    strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(-1911034848);
                    mVarA.q();
                    strB = "";
                }
                androidx.compose.foundation.t tVarA4 = androidx.compose.foundation.u.a(x3.h.h(2), j8);
                o0.g gVarA4 = o0.h.a(50);
                i17 = i16;
                str = strA;
                c1.e0 e0VarH4 = c1.f0.a.h(jK, 0L, 0L, mVarA, c1.f0.l << 9, 6);
                float f7 = 1;
                float f8 = 0;
                androidx.compose.ui.e eVarO4 = p2.o(i3.a(eVar4, x3.h.h(f7), x3.h.h(f7)), x3.h.h(f8), x3.h.h(f8));
                int i24 = (i17 & 896) ^ 384;
                zChanged = ((i24 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256) | mVarA.changed(strB) | mVarA.changed(str);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarF4 = g3.u.f(eVarO4, false, (Function1) objN2, 1, (Object) null);
                if ((458752 & i17) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | ((i24 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256);
                objN3 = mVarA.N();
                if (z4) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    mVarA.G(objN3);
                }
                s2 s2Var7 = s2Var3;
                c1.j0.g((Function0) objN3, eVarF4, false, (f0.m) null, (c1.g0) null, gVarA4, tVarA4, e0VarH4, s2Var7, v1.v.e(769427838, true, new Function3() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.k(filterToggleModel3, j7, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i17 << 21) & 234881024) | 805306368, 28);
                mVarA = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                s2Var2 = s2Var7;
            } else {
                mVarA.n();
                i13 = i2;
                function2 = function1;
                eVar3 = eVar2;
                s2Var2 = s2VarF;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.m(eVar3, s2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        s2VarF = s2Var;
        if ((i3 & 384) == 0) {
            if ((i4 & 4) == 0) {
                filterToggleModel2 = filterToggleModel;
                if (mVarA.changed(filterToggleModel2)) {
                }
                i5 |= i20;
            } else {
                filterToggleModel2 = filterToggleModel;
            }
            i5 |= i20;
        } else {
            filterToggleModel2 = filterToggleModel;
        }
        i6 = i4 & 8;
        if (i6 != 0) {
            if ((i3 & 3072) == 0) {
                i7 = i;
                if (mVarA.w(i7)) {
                    i8 = 2048;
                } else {
                    i8 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i5 |= i8;
            }
            i9 = i4 & 16;
            if (i9 != 0) {
                if ((i3 & 24576) == 0) {
                    if (mVarA.w(i2)) {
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
                    if (mVarA.P(function1)) {
                        i12 = 131072;
                    } else {
                        i12 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i5 |= i12;
                }
                z = false;
                if ((i5 & 74899) != 74898) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (mVarA.e(z2, i5 & 1)) {
                    mVarA.Q();
                    if ((i3 & 1) != 0) {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        s2Var3 = s2VarF;
                    } else {
                        if (i18 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i19 != 0) {
                            s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                            objN = mVarA.N();
                            if (objN == n1.m.a.a()) {
                                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                    public final Object invoke(Object obj) {
                                        return d0.h((FilterToggleModel) obj);
                                    }
                                };
                                mVarA.G(objN);
                            }
                            function2 = (Function1) objN;
                        } else {
                            function2 = function1;
                        }
                        i16 = i5;
                        filterToggleModel3 = filterToggleModel2;
                        i14 = i7;
                        i13 = i15;
                        s2Var3 = s2VarF;
                    }
                    mVarA.H();
                    if (n1.w.P()) {
                        n1.w.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jK = n3.a.C();
                    } else {
                        jK = androidx.compose.ui.graphics.i0.b.k();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jD = androidx.compose.ui.graphics.i0.b.k();
                    } else {
                        jD = n3.a.d();
                    }
                    if (filterToggleModel3.getEnabled()) {
                        jD2 = n3.a.C();
                    } else {
                        jD2 = n3.a.d();
                    }
                    final long j9 = jD;
                    long j10 = jD2;
                    if (filterToggleModel3.getEnabled()) {
                        mVarA.s(-1911348630);
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_active, mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(-1911271130);
                        strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_not_active, mVarA, 0);
                        mVarA.q();
                    }
                    if (i13 > 0) {
                        mVarA.s(-1911145146);
                        z = false;
                        strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, mVarA, 0);
                        mVarA.q();
                    } else {
                        mVarA.s(-1911034848);
                        mVarA.q();
                        strB = "";
                    }
                    androidx.compose.foundation.t tVarA5 = androidx.compose.foundation.u.a(x3.h.h(2), j10);
                    o0.g gVarA5 = o0.h.a(50);
                    i17 = i16;
                    str = strA;
                    c1.e0 e0VarH5 = c1.f0.a.h(jK, 0L, 0L, mVarA, c1.f0.l << 9, 6);
                    float f9 = 1;
                    float f10 = 0;
                    androidx.compose.ui.e eVarO5 = p2.o(i3.a(eVar4, x3.h.h(f9), x3.h.h(f9)), x3.h.h(f10), x3.h.h(f10));
                    int i25 = (i17 & 896) ^ 384;
                    zChanged = ((i25 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256) | mVarA.changed(strB) | mVarA.changed(str);
                    objN2 = mVarA.N();
                    if (zChanged) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                            public final Object invoke(Object obj) {
                                return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    androidx.compose.ui.e eVarF5 = g3.u.f(eVarO5, false, (Function1) objN2, 1, (Object) null);
                    if ((458752 & i17) == 131072) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = z3 | ((i25 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256);
                    objN3 = mVarA.N();
                    if (z4) {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        mVarA.G(objN3);
                    } else {
                        objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                            public final Object invoke() {
                                return d0.j(function2, filterToggleModel3);
                            }
                        };
                        mVarA.G(objN3);
                    }
                    s2 s2Var8 = s2Var3;
                    c1.j0.g((Function0) objN3, eVarF5, false, (f0.m) null, (c1.g0) null, gVarA5, tVarA5, e0VarH5, s2Var8, v1.v.e(769427838, true, new Function3() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a0
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return d0.k(filterToggleModel3, j9, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVarA, ((i17 << 21) & 234881024) | 805306368, 28);
                    mVarA = mVarA;
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    eVar3 = eVar4;
                    s2Var2 = s2Var8;
                } else {
                    mVarA.n();
                    i13 = i2;
                    function2 = function1;
                    eVar3 = eVar2;
                    s2Var2 = s2VarF;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b0
                        public final Object invoke(Object obj, Object obj2) {
                            return d0.m(eVar3, s2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            i11 = i4 & 32;
            if (i11 != 0) {
                i5 |= 196608;
            } else if ((i3 & 196608) == 0) {
                if (mVarA.P(function1)) {
                    i12 = 131072;
                } else {
                    i12 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i12;
            }
            z = false;
            if ((i5 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA.e(z2, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    s2Var3 = s2VarF;
                } else {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    s2Var3 = s2VarF;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                }
                if (filterToggleModel3.getEnabled()) {
                    jK = n3.a.C();
                } else {
                    jK = androidx.compose.ui.graphics.i0.b.k();
                }
                if (filterToggleModel3.getEnabled()) {
                    jD = androidx.compose.ui.graphics.i0.b.k();
                } else {
                    jD = n3.a.d();
                }
                if (filterToggleModel3.getEnabled()) {
                    jD2 = n3.a.C();
                } else {
                    jD2 = n3.a.d();
                }
                final long j11 = jD;
                long j12 = jD2;
                if (filterToggleModel3.getEnabled()) {
                    mVarA.s(-1911348630);
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_active, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(-1911271130);
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_not_active, mVarA, 0);
                    mVarA.q();
                }
                if (i13 > 0) {
                    mVarA.s(-1911145146);
                    z = false;
                    strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(-1911034848);
                    mVarA.q();
                    strB = "";
                }
                androidx.compose.foundation.t tVarA6 = androidx.compose.foundation.u.a(x3.h.h(2), j12);
                o0.g gVarA6 = o0.h.a(50);
                i17 = i16;
                str = strA;
                c1.e0 e0VarH6 = c1.f0.a.h(jK, 0L, 0L, mVarA, c1.f0.l << 9, 6);
                float f11 = 1;
                float f12 = 0;
                androidx.compose.ui.e eVarO6 = p2.o(i3.a(eVar4, x3.h.h(f11), x3.h.h(f11)), x3.h.h(f12), x3.h.h(f12));
                int i26 = (i17 & 896) ^ 384;
                zChanged = ((i26 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256) | mVarA.changed(strB) | mVarA.changed(str);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarF6 = g3.u.f(eVarO6, false, (Function1) objN2, 1, (Object) null);
                if ((458752 & i17) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | ((i26 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256);
                objN3 = mVarA.N();
                if (z4) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    mVarA.G(objN3);
                }
                s2 s2Var9 = s2Var3;
                c1.j0.g((Function0) objN3, eVarF6, false, (f0.m) null, (c1.g0) null, gVarA6, tVarA6, e0VarH6, s2Var9, v1.v.e(769427838, true, new Function3() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.k(filterToggleModel3, j11, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i17 << 21) & 234881024) | 805306368, 28);
                mVarA = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                s2Var2 = s2Var9;
            } else {
                mVarA.n();
                i13 = i2;
                function2 = function1;
                eVar3 = eVar2;
                s2Var2 = s2VarF;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.m(eVar3, s2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 3072;
        i7 = i;
        i9 = i4 & 16;
        if (i9 != 0) {
            if ((i3 & 24576) == 0) {
                if (mVarA.w(i2)) {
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
                if (mVarA.P(function1)) {
                    i12 = 131072;
                } else {
                    i12 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i5 |= i12;
            }
            z = false;
            if ((i5 & 74899) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (mVarA.e(z2, i5 & 1)) {
                mVarA.Q();
                if ((i3 & 1) != 0) {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    s2Var3 = s2VarF;
                } else {
                    if (i18 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i19 != 0) {
                        s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                        objN = mVarA.N();
                        if (objN == n1.m.a.a()) {
                            objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                                public final Object invoke(Object obj) {
                                    return d0.h((FilterToggleModel) obj);
                                }
                            };
                            mVarA.G(objN);
                        }
                        function2 = (Function1) objN;
                    } else {
                        function2 = function1;
                    }
                    i16 = i5;
                    filterToggleModel3 = filterToggleModel2;
                    i14 = i7;
                    i13 = i15;
                    s2Var3 = s2VarF;
                }
                mVarA.H();
                if (n1.w.P()) {
                    n1.w.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
                }
                if (filterToggleModel3.getEnabled()) {
                    jK = n3.a.C();
                } else {
                    jK = androidx.compose.ui.graphics.i0.b.k();
                }
                if (filterToggleModel3.getEnabled()) {
                    jD = androidx.compose.ui.graphics.i0.b.k();
                } else {
                    jD = n3.a.d();
                }
                if (filterToggleModel3.getEnabled()) {
                    jD2 = n3.a.C();
                } else {
                    jD2 = n3.a.d();
                }
                final long j13 = jD;
                long j14 = jD2;
                if (filterToggleModel3.getEnabled()) {
                    mVarA.s(-1911348630);
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_active, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(-1911271130);
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_not_active, mVarA, 0);
                    mVarA.q();
                }
                if (i13 > 0) {
                    mVarA.s(-1911145146);
                    z = false;
                    strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, mVarA, 0);
                    mVarA.q();
                } else {
                    mVarA.s(-1911034848);
                    mVarA.q();
                    strB = "";
                }
                androidx.compose.foundation.t tVarA7 = androidx.compose.foundation.u.a(x3.h.h(2), j14);
                o0.g gVarA7 = o0.h.a(50);
                i17 = i16;
                str = strA;
                c1.e0 e0VarH7 = c1.f0.a.h(jK, 0L, 0L, mVarA, c1.f0.l << 9, 6);
                float f13 = 1;
                float f14 = 0;
                androidx.compose.ui.e eVarO7 = p2.o(i3.a(eVar4, x3.h.h(f13), x3.h.h(f13)), x3.h.h(f14), x3.h.h(f14));
                int i27 = (i17 & 896) ^ 384;
                zChanged = ((i27 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256) | mVarA.changed(strB) | mVarA.changed(str);
                objN2 = mVarA.N();
                if (zChanged) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                        public final Object invoke(Object obj) {
                            return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                        }
                    };
                    mVarA.G(objN2);
                }
                androidx.compose.ui.e eVarF7 = g3.u.f(eVarO7, false, (Function1) objN2, 1, (Object) null);
                if ((458752 & i17) == 131072) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = z3 | ((i27 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256);
                objN3 = mVarA.N();
                if (z4) {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    mVarA.G(objN3);
                } else {
                    objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                        public final Object invoke() {
                            return d0.j(function2, filterToggleModel3);
                        }
                    };
                    mVarA.G(objN3);
                }
                s2 s2Var10 = s2Var3;
                c1.j0.g((Function0) objN3, eVarF7, false, (f0.m) null, (c1.g0) null, gVarA7, tVarA7, e0VarH7, s2Var10, v1.v.e(769427838, true, new Function3() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a0
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return d0.k(filterToggleModel3, j13, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVarA, ((i17 << 21) & 234881024) | 805306368, 28);
                mVarA = mVarA;
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar4;
                s2Var2 = s2Var10;
            } else {
                mVarA.n();
                i13 = i2;
                function2 = function1;
                eVar3 = eVar2;
                s2Var2 = s2VarF;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b0
                    public final Object invoke(Object obj, Object obj2) {
                        return d0.m(eVar3, s2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        i11 = i4 & 32;
        if (i11 != 0) {
            i5 |= 196608;
        } else if ((i3 & 196608) == 0) {
            if (mVarA.P(function1)) {
                i12 = 131072;
            } else {
                i12 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i5 |= i12;
        }
        z = false;
        if ((i5 & 74899) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (mVarA.e(z2, i5 & 1)) {
            mVarA.Q();
            if ((i3 & 1) != 0) {
                if (i18 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i19 != 0) {
                    s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                            public final Object invoke(Object obj) {
                                return d0.h((FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function1) objN;
                } else {
                    function2 = function1;
                }
                i16 = i5;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
                i13 = i15;
                s2Var3 = s2VarF;
            } else {
                if (i18 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i19 != 0) {
                    s2VarF = p2.f(x3.h.h(16), x3.h.h(4));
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
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.x
                            public final Object invoke(Object obj) {
                                return d0.h((FilterToggleModel) obj);
                            }
                        };
                        mVarA.G(objN);
                    }
                    function2 = (Function1) objN;
                } else {
                    function2 = function1;
                }
                i16 = i5;
                filterToggleModel3 = filterToggleModel2;
                i14 = i7;
                i13 = i15;
                s2Var3 = s2VarF;
            }
            mVarA.H();
            if (n1.w.P()) {
                n1.w.Y(-1649801040, i16, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton (StatelessFilterToggleButton.kt:40)");
            }
            if (filterToggleModel3.getEnabled()) {
                jK = n3.a.C();
            } else {
                jK = androidx.compose.ui.graphics.i0.b.k();
            }
            if (filterToggleModel3.getEnabled()) {
                jD = androidx.compose.ui.graphics.i0.b.k();
            } else {
                jD = n3.a.d();
            }
            if (filterToggleModel3.getEnabled()) {
                jD2 = n3.a.C();
            } else {
                jD2 = n3.a.d();
            }
            final long j15 = jD;
            long j16 = jD2;
            if (filterToggleModel3.getEnabled()) {
                mVarA.s(-1911348630);
                strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_active, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-1911271130);
                strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_toggle_not_active, mVarA, 0);
                mVarA.q();
            }
            if (i13 > 0) {
                mVarA.s(-1911145146);
                z = false;
                strB = e3.h.b(com.disney.wdpro.fnb.commons.h.mobile_order_filter_sheet_count, new Object[]{Integer.valueOf(i14 + 1), Integer.valueOf(i13)}, mVarA, 0);
                mVarA.q();
            } else {
                mVarA.s(-1911034848);
                mVarA.q();
                strB = "";
            }
            androidx.compose.foundation.t tVarA8 = androidx.compose.foundation.u.a(x3.h.h(2), j16);
            o0.g gVarA8 = o0.h.a(50);
            i17 = i16;
            str = strA;
            c1.e0 e0VarH8 = c1.f0.a.h(jK, 0L, 0L, mVarA, c1.f0.l << 9, 6);
            float f15 = 1;
            float f16 = 0;
            androidx.compose.ui.e eVarO8 = p2.o(i3.a(eVar4, x3.h.h(f15), x3.h.h(f15)), x3.h.h(f16), x3.h.h(f16));
            int i28 = (i17 & 896) ^ 384;
            zChanged = ((i28 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256) | mVarA.changed(strB) | mVarA.changed(str);
            objN2 = mVarA.N();
            if (zChanged) {
                objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                    public final Object invoke(Object obj) {
                        return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.y
                    public final Object invoke(Object obj) {
                        return d0.i(filterToggleModel3, strB, str, (g3.g0) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarF8 = g3.u.f(eVarO8, false, (Function1) objN2, 1, (Object) null);
            if ((458752 & i17) == 131072) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = z3 | ((i28 <= 256 && mVarA.changed(filterToggleModel3)) || (i17 & 384) == 256);
            objN3 = mVarA.N();
            if (z4) {
                objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                    public final Object invoke() {
                        return d0.j(function2, filterToggleModel3);
                    }
                };
                mVarA.G(objN3);
            } else {
                objN3 = new Function0() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.z
                    public final Object invoke() {
                        return d0.j(function2, filterToggleModel3);
                    }
                };
                mVarA.G(objN3);
            }
            s2 s2Var11 = s2Var3;
            c1.j0.g((Function0) objN3, eVarF8, false, (f0.m) null, (c1.g0) null, gVarA8, tVarA8, e0VarH8, s2Var11, v1.v.e(769427838, true, new Function3() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.a0
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return d0.k(filterToggleModel3, j15, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVarA, ((i17 << 21) & 234881024) | 805306368, 28);
            mVarA = mVarA;
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar4;
            s2Var2 = s2Var11;
        } else {
            mVarA.n();
            i13 = i2;
            function2 = function1;
            eVar3 = eVar2;
            s2Var2 = s2VarF;
            filterToggleModel3 = filterToggleModel2;
            i14 = i7;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.b0
                public final Object invoke(Object obj, Object obj2) {
                    return d0.m(eVar3, s2Var2, filterToggleModel3, i14, i13, function2, i3, i4, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit i(FilterToggleModel filterToggleModel, String str, String str2, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, filterToggleModel.getText() + ", " + str);
        g3.d0.v0(g0Var, str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function1 function1, FilterToggleModel filterToggleModel) {
        function1.invoke(filterToggleModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(FilterToggleModel filterToggleModel, long j, f3 f3Var, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(f3Var, "$this$OutlinedButton");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(769427838, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.filters.StatelessFilterToggleButton.<anonymous> (StatelessFilterToggleButton.kt:70)");
            }
            String text = filterToggleModel.getText();
            float f = 1;
            androidx.compose.ui.e eVarA = i3.a(p2.n(androidx.compose.ui.e.a, x3.h.h(0)), x3.h.h(f), x3.h.h(f));
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.fnb.commons.compose.ui.components.filters.c0
                    public final Object invoke(Object obj) {
                        return d0.l((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            oa.l(text, g3.u.c(eVarA, (Function1) objN), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(n3.g3.j(), j, 0L, (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777214, (Object) null), mVar, 0, 0, 65532);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(androidx.compose.ui.e eVar, s2 s2Var, FilterToggleModel filterToggleModel, int i, int i2, Function1 function1, int i3, int i4, n1.m mVar, int i5) {
        g(eVar, s2Var, filterToggleModel, i, i2, function1, mVar, b3.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
