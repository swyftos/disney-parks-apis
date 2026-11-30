package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.x2;
import c1.oa;
import com.disney.wdpro.sag.R;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.w3;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a5\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;", "model", "Lkotlin/Function1;", "Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpItemModel;", "", "onItemClick", "Landroidx/compose/ui/e;", "modifier", "NeedHelpSection", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Ln1/m;II)V", ScanAndGoApiPathConstants.PATH_ITEM, "Lkotlin/Function0;", "onClick", "NeedHelpItem", "(Lcom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpItemModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/e;Ln1/m;II)V", "NeedHelpSectionPreview", "(Ln1/m;I)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNeedHelpSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NeedHelpSection.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n*L\n1#1,173:1\n87#2:174\n84#2,9:175\n94#2:225\n80#3,6:184\n87#3,3:199\n90#3,2:208\n94#3:224\n80#3,6:249\n87#3,3:264\n90#3,2:273\n94#3:285\n391#4,9:190\n400#4:210\n401#4,2:222\n391#4,9:255\n400#4:275\n401#4,2:283\n4360#5,6:202\n4360#5,6:267\n113#6:211\n113#6:220\n113#6:232\n113#6:282\n1878#7,2:212\n1880#7:221\n1282#8,6:214\n1282#8,6:226\n1282#8,6:233\n1282#8,6:276\n1282#8,6:287\n99#9:239\n96#9,9:240\n106#9:286\n*S KotlinDebug\n*F\n+ 1 NeedHelpSection.kt\ncom/disney/wdpro/sag/store_list_uplift/presentation/components/NeedHelpSectionKt\n*L\n85#1:174\n85#1:175,9\n85#1:225\n85#1:184,6\n85#1:199,3\n85#1:208,2\n85#1:224\n124#1:249,6\n124#1:264,3\n124#1:273,2\n124#1:285\n85#1:190,9\n85#1:210\n85#1:222,2\n124#1:255,9\n124#1:275\n124#1:283,2\n85#1:202,6\n124#1:267,6\n91#1:211\n101#1:220\n128#1:232\n138#1:282\n92#1:212,2\n92#1:221\n95#1:214,6\n127#1:226,6\n130#1:233,6\n134#1:276,6\n170#1:287,6\n124#1:239\n124#1:240,9\n124#1:286\n*E\n"})
public final class NeedHelpSectionKt {
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x0062  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
    /* JADX WARN: Code duplicated, block: B:56:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0126  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0157  */
    /* JADX WARN: Code duplicated, block: B:68:0x017c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0266  */
    /* JADX WARN: Code duplicated, block: B:81:0x0273  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    private static final void NeedHelpItem(NeedHelpItemModel needHelpItemModel, final Function0<Unit> function0, androidx.compose.ui.e eVar, n1.m mVar, final int i, final int i2) {
        NeedHelpItemModel needHelpItemModel2;
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        final String strB;
        boolean z2;
        Object objN;
        boolean zChanged;
        Object objN2;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN3;
        int icon;
        n1.m mVarA2 = mVar.A(-1503520757);
        if ((i & 6) == 0) {
            needHelpItemModel2 = needHelpItemModel;
            i3 = (mVarA2.changed(needHelpItemModel2) ? 4 : 2) | i;
        } else {
            needHelpItemModel2 = needHelpItemModel;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA2.P(function0) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-1503520757, i3, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpItem (NeedHelpSection.kt:118)");
                }
                strB = e3.h.b(R.string.scanngo_accessibility_link, new Object[]{needHelpItemModel2.getLabel()}, mVarA2, 0);
                androidx.compose.ui.e eVarH = i3.h(eVar4, 0.0f, 1, (Object) null);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA2.N();
                if (z2 || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.j
                        public final Object invoke() {
                            return NeedHelpSectionKt.NeedHelpItem$lambda$0$0(function0);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarJ = androidx.compose.foundation.z.j(eVarH, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
                float f = 12;
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(p2.p(eVarJ, 0.0f, x3.h.h(f), 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null);
                zChanged = mVarA2.changed(strB);
                objN2 = mVarA2.N();
                if (zChanged || objN2 == n1.m.a.a()) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.k
                        public final Object invoke(Object obj) {
                            return NeedHelpSectionKt.NeedHelpItem$lambda$1$0(strB, (g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                androidx.compose.ui.e eVarC = g3.u.c(eVarD, (Function1) objN2);
                x2.d0 d0VarB = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarC);
                z2.g.a aVar = z2.g.k0;
                function0A = aVar.a();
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
                z4.b(mVarA, d0VarB, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                g3 g3Var = g3.a;
                androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                objN3 = mVarA2.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.l
                        public final Object invoke(Object obj) {
                            return NeedHelpSectionKt.NeedHelpItem$lambda$2$0$0((g3.g0) obj);
                        }
                    };
                    mVarA2.G(objN3);
                }
                androidx.compose.ui.e eVarC2 = g3.u.c(aVar2, (Function1) objN3);
                icon = needHelpItemModel2.getIcon();
                if (icon >= 0 || icon > 65535) {
                    throw new IllegalArgumentException("Invalid Char code: " + icon);
                }
                eVar3 = eVar4;
                mVar2 = mVarA2;
                oa.l(String.valueOf((char) icon), eVarC2, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, j3.g3.c(xp.b.a(), xp.a.c(), x3.w.i(20), (n3.e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (u3.s) null, (j3.o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mVar2, 0, 0, 65532);
                l3.a(i3.w(aVar2, x3.h.h(f)), mVar2, 6);
                oa.l(needHelpItemModel2.getLabel(), (androidx.compose.ui.e) null, 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, xp.b.g(), mVar2, 0, 0, 65534);
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                final NeedHelpItemModel needHelpItemModel3 = needHelpItemModel2;
                final androidx.compose.ui.e eVar5 = eVar3;
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.m
                    public final Object invoke(Object obj, Object obj2) {
                        return NeedHelpSectionKt.NeedHelpItem$lambda$3(needHelpItemModel3, function0, eVar5, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-1503520757, i3, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpItem (NeedHelpSection.kt:118)");
            }
            strB = e3.h.b(R.string.scanngo_accessibility_link, new Object[]{needHelpItemModel2.getLabel()}, mVarA2, 0);
            androidx.compose.ui.e eVarH2 = i3.h(eVar4, 0.0f, 1, (Object) null);
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA2.N();
            if (z2) {
                objN = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.j
                    public final Object invoke() {
                        return NeedHelpSectionKt.NeedHelpItem$lambda$0$0(function0);
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.j
                    public final Object invoke() {
                        return NeedHelpSectionKt.NeedHelpItem$lambda$0$0(function0);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarJ2 = androidx.compose.foundation.z.j(eVarH2, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN, 15, (Object) null);
            float f2 = 12;
            androidx.compose.ui.e eVarD2 = androidx.compose.foundation.h.d(p2.p(eVarJ2, 0.0f, x3.h.h(f2), 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null);
            zChanged = mVarA2.changed(strB);
            objN2 = mVarA2.N();
            if (zChanged) {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.k
                    public final Object invoke(Object obj) {
                        return NeedHelpSectionKt.NeedHelpItem$lambda$1$0(strB, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.k
                    public final Object invoke(Object obj) {
                        return NeedHelpSectionKt.NeedHelpItem$lambda$1$0(strB, (g3.g0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            androidx.compose.ui.e eVarC3 = g3.u.c(eVarD2, (Function1) objN2);
            x2.d0 d0VarB2 = c3.b(androidx.compose.foundation.layout.j.a.j(), b2.e.a.i(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarC3);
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
            z4.b(mVarA, d0VarB2, aVar3.e());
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
            g3 g3Var2 = g3.a;
            androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
            objN3 = mVarA2.N();
            if (objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.l
                    public final Object invoke(Object obj) {
                        return NeedHelpSectionKt.NeedHelpItem$lambda$2$0$0((g3.g0) obj);
                    }
                };
                mVarA2.G(objN3);
            }
            androidx.compose.ui.e eVarC4 = g3.u.c(aVar4, (Function1) objN3);
            icon = needHelpItemModel2.getIcon();
            if (icon >= 0) {
            }
            throw new IllegalArgumentException("Invalid Char code: " + icon);
        }
        mVar2 = mVarA2;
        mVar2.n();
        eVar3 = eVar2;
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            final NeedHelpItemModel needHelpItemModel4 = needHelpItemModel2;
            final androidx.compose.ui.e eVar6 = eVar3;
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.m
                public final Object invoke(Object obj, Object obj2) {
                    return NeedHelpSectionKt.NeedHelpItem$lambda$3(needHelpItemModel4, function0, eVar6, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NeedHelpItem$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NeedHelpItem$lambda$1$0(String str, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NeedHelpItem$lambda$2$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NeedHelpItem$lambda$3(NeedHelpItemModel needHelpItemModel, Function0 function0, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        NeedHelpItem(needHelpItemModel, function0, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:55:0x013c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0144  */
    /* JADX WARN: Code duplicated, block: B:60:0x014d  */
    /* JADX WARN: Code duplicated, block: B:61:0x014f  */
    /* JADX WARN: Code duplicated, block: B:66:0x0163  */
    /* JADX WARN: Code duplicated, block: B:69:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:80:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    public static final void NeedHelpSection(@NotNull final NeedHelpSectionModel needHelpSectionModel, @NotNull final Function1<? super NeedHelpItemModel, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        boolean z;
        n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int i3;
        final NeedHelpItemModel needHelpItemModel;
        boolean z2;
        boolean zChanged;
        Object objN;
        n1.m mVar3;
        androidx.compose.ui.e eVar5;
        Intrinsics.checkNotNullParameter(needHelpSectionModel, "model");
        Intrinsics.checkNotNullParameter(function1, "onItemClick");
        n1.m mVarA2 = mVar.A(-2077722186);
        int i4 = (i & 6) == 0 ? (mVarA2.P(needHelpSectionModel) ? 4 : 2) | i : i;
        int i5 = 32;
        if ((i & 48) == 0) {
            i4 |= mVarA2.P(function1) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i4 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i4 & 1)) {
                if (i6 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (n1.w.P()) {
                    n1.w.Y(-2077722186, i4, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpSection (NeedHelpSection.kt:83)");
                }
                androidx.compose.ui.e eVarA = x2.a(androidx.compose.foundation.h.d(i3.h(eVar4, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.NEED_HELP_SECTION);
                x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
                n1.i0 i0VarF = mVarA2.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarA);
                z2.g.a aVar = z2.g.k0;
                function0A = aVar.a();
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
                z4.b(mVarA, d0VarA, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                l3.a(i3.r(androidx.compose.ui.e.a, x3.h.h(16)), mVarA2, 6);
                mVarA2.s(499260703);
                i3 = 0;
                for (Object obj : needHelpSectionModel.getItems()) {
                    int i7 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    needHelpItemModel = (NeedHelpItemModel) obj;
                    if ((i4 & 112) == i5) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    zChanged = z2 | mVarA2.changed(needHelpItemModel);
                    objN = mVarA2.N();
                    if (zChanged || objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.f
                            public final Object invoke() {
                                return NeedHelpSectionKt.NeedHelpSection$lambda$0$0$0$0(function1, needHelpItemModel);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    Function0 function0 = (Function0) objN;
                    androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
                    String lowerCase = needHelpItemModel.getAction().name().toLowerCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    mVar3 = mVarA2;
                    NeedHelpItem(needHelpItemModel, function0, x2.a(aVar2, StoreListTestTags.NEED_HELP_ITEM_PREFIX + lowerCase), mVar3, 0, 0);
                    if (i3 < CollectionsKt.getLastIndex(needHelpSectionModel.getItems())) {
                        mVar3.s(-899306940);
                        eVar5 = eVar4;
                        c1.h1.b((androidx.compose.ui.e) null, xp.a.x(), x3.h.h(1), 0.0f, mVar3, 384, 9);
                        mVar3 = mVar3;
                    } else {
                        eVar5 = eVar4;
                        mVar3.s(-902935986);
                    }
                    mVar3.q();
                    mVarA2 = mVar3;
                    eVar4 = eVar5;
                    i3 = i7;
                    i5 = 32;
                }
                mVar2 = mVarA2;
                androidx.compose.ui.e eVar6 = eVar4;
                mVar2.q();
                mVar2.i();
                if (n1.w.P()) {
                    n1.w.X();
                }
                eVar3 = eVar6;
            } else {
                mVar2 = mVarA2;
                mVar2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.g
                    public final Object invoke(Object obj2, Object obj3) {
                        return NeedHelpSectionKt.NeedHelpSection$lambda$1(needHelpSectionModel, function1, eVar3, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        eVar2 = eVar;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i4 & 1)) {
            if (i6 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (n1.w.P()) {
                n1.w.Y(-2077722186, i4, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpSection (NeedHelpSection.kt:83)");
            }
            androidx.compose.ui.e eVarA2 = x2.a(androidx.compose.foundation.h.d(i3.h(eVar4, 0.0f, 1, (Object) null), xp.a.w(), (x1) null, 2, (Object) null), StoreListTestTags.NEED_HELP_SECTION);
            x2.d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.k(), mVarA2, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarA2);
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
            androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
            l3.a(i3.r(androidx.compose.ui.e.a, x3.h.h(16)), mVarA2, 6);
            mVarA2.s(499260703);
            i3 = 0;
            while (r0.hasNext()) {
                int i8 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                needHelpItemModel = (NeedHelpItemModel) obj;
                if ((i4 & 112) == i5) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                zChanged = z2 | mVarA2.changed(needHelpItemModel);
                objN = mVarA2.N();
                if (zChanged) {
                    objN = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.f
                        public final Object invoke() {
                            return NeedHelpSectionKt.NeedHelpSection$lambda$0$0$0$0(function1, needHelpItemModel);
                        }
                    };
                    mVarA2.G(objN);
                } else {
                    objN = new Function0() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.f
                        public final Object invoke() {
                            return NeedHelpSectionKt.NeedHelpSection$lambda$0$0$0$0(function1, needHelpItemModel);
                        }
                    };
                    mVarA2.G(objN);
                }
                Function0 function2 = (Function0) objN;
                androidx.compose.ui.e.a aVar4 = androidx.compose.ui.e.a;
                String lowerCase2 = needHelpItemModel.getAction().name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                mVar3 = mVarA2;
                NeedHelpItem(needHelpItemModel, function2, x2.a(aVar4, StoreListTestTags.NEED_HELP_ITEM_PREFIX + lowerCase2), mVar3, 0, 0);
                if (i3 < CollectionsKt.getLastIndex(needHelpSectionModel.getItems())) {
                    mVar3.s(-899306940);
                    eVar5 = eVar4;
                    c1.h1.b((androidx.compose.ui.e) null, xp.a.x(), x3.h.h(1), 0.0f, mVar3, 384, 9);
                    mVar3 = mVar3;
                } else {
                    eVar5 = eVar4;
                    mVar3.s(-902935986);
                }
                mVar3.q();
                mVarA2 = mVar3;
                eVar4 = eVar5;
                i3 = i8;
                i5 = 32;
            }
            mVar2 = mVarA2;
            androidx.compose.ui.e eVar7 = eVar4;
            mVar2.q();
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
            eVar3 = eVar7;
        } else {
            mVar2 = mVarA2;
            mVar2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.g
                public final Object invoke(Object obj2, Object obj3) {
                    return NeedHelpSectionKt.NeedHelpSection$lambda$1(needHelpSectionModel, function1, eVar3, i, i2, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NeedHelpSection$lambda$0$0$0$0(Function1 function1, NeedHelpItemModel needHelpItemModel) {
        function1.invoke(needHelpItemModel);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NeedHelpSection$lambda$1(NeedHelpSectionModel needHelpSectionModel, Function1 function1, androidx.compose.ui.e eVar, int i, int i2, n1.m mVar, int i3) {
        NeedHelpSection(needHelpSectionModel, function1, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void NeedHelpSectionPreview(n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(111813891);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(111813891, i, -1, "com.disney.wdpro.sag.store_list_uplift.presentation.components.NeedHelpSectionPreview (NeedHelpSection.kt:147)");
            }
            NeedHelpSectionModel needHelpSectionModel = new NeedHelpSectionModel("Need Help?", CollectionsKt.listOf(new NeedHelpItemModel[]{new NeedHelpItemModel("Check Purchase History", com.disney.wdpro.fnb.commons.util.y.n("e0d1", "e240"), NeedHelpAction.PURCHASE_HISTORY, null, 8, null), new NeedHelpItemModel("View Tutorial", com.disney.wdpro.fnb.commons.util.y.n("e086", "e240"), NeedHelpAction.VIEW_TUTORIAL, null, 8, null), new NeedHelpItemModel("Learn More", com.disney.wdpro.fnb.commons.util.y.n("e25b", "e240"), NeedHelpAction.LEARN_MORE, null, 8, null)}));
            Object objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.h
                    public final Object invoke(Object obj) {
                        return NeedHelpSectionKt.NeedHelpSectionPreview$lambda$0$0((NeedHelpItemModel) obj);
                    }
                };
                mVarA.G(objN);
            }
            NeedHelpSection(needHelpSectionModel, (Function1) objN, null, mVarA, 48, 4);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.sag.store_list_uplift.presentation.components.i
                public final Object invoke(Object obj, Object obj2) {
                    return NeedHelpSectionKt.NeedHelpSectionPreview$lambda$1(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NeedHelpSectionPreview$lambda$0$0(NeedHelpItemModel needHelpItemModel) {
        Intrinsics.checkNotNullParameter(needHelpItemModel, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NeedHelpSectionPreview$lambda$1(int i, n1.m mVar, int i2) {
        NeedHelpSectionPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
