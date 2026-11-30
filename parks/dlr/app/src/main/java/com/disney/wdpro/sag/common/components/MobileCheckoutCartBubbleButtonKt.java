package com.disney.wdpro.sag.common.components;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.z;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import c1.oa;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.sag.common.PeptasiaIconsKt;
import com.disney.wdpro.sag.common.components.MobileCheckoutCartBubbleButtonKt;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import g3.g0;
import g3.j;
import g3.u;
import j3.g3;
import j3.o0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.h;
import n1.i0;
import n1.m;
import n1.w;
import n1.w3;
import n1.z4;
import n3.a0;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.a;
import u3.k;
import u3.s;
import x2.d0;
import xp.b;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a#\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/sag/common/components/MobileCheckoutCartBubbleButtonModel;", "model", "Lcom/disney/wdpro/sag/common/components/MobileCheckoutCartBubbleButtonAccessibilityModel;", "accessibilityModel", "", "MobileCheckoutCartBubbleButton", "(Lcom/disney/wdpro/sag/common/components/MobileCheckoutCartBubbleButtonModel;Lcom/disney/wdpro/sag/common/components/MobileCheckoutCartBubbleButtonAccessibilityModel;Ln1/m;II)V", "MobileCheckoutCartBubbleButtonPreview", "(Ln1/m;I)V", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileCheckoutCartBubbleButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileCheckoutCartBubbleButton.kt\ncom/disney/wdpro/sag/common/components/MobileCheckoutCartBubbleButtonKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,112:1\n1282#2,6:113\n1282#2,6:157\n1282#2,6:201\n1282#2,6:215\n70#3:119\n67#3,9:120\n70#3:165\n68#3,8:166\n77#3:210\n77#3:214\n80#4,6:129\n87#4,3:144\n90#4,2:153\n80#4,6:174\n87#4,3:189\n90#4,2:198\n94#4:209\n94#4:213\n391#5,9:135\n400#5:155\n391#5,9:180\n400#5:200\n401#5,2:207\n401#5,2:211\n4360#6,6:147\n4360#6,6:192\n113#7:156\n113#7:163\n113#7:164\n*S KotlinDebug\n*F\n+ 1 MobileCheckoutCartBubbleButton.kt\ncom/disney/wdpro/sag/common/components/MobileCheckoutCartBubbleButtonKt\n*L\n59#1:113,6\n66#1:157,6\n84#1:201,6\n103#1:215,6\n53#1:119\n53#1:120,9\n74#1:165\n74#1:166,8\n74#1:210\n53#1:214\n53#1:129,6\n53#1:144,3\n53#1:153,2\n74#1:174,6\n74#1:189,3\n74#1:198,2\n74#1:209\n53#1:213\n53#1:135,9\n53#1:155\n74#1:180,9\n74#1:200\n74#1:207,2\n53#1:211,2\n53#1:147,6\n74#1:192,6\n66#1:156\n76#1:163\n77#1:164\n*E\n"})
public final class MobileCheckoutCartBubbleButtonKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x004b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0088  */
    /* JADX WARN: Code duplicated, block: B:41:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0099  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x0143  */
    /* JADX WARN: Code duplicated, block: B:92:0x0377  */
    /* JADX WARN: Code duplicated, block: B:95:0x0380  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void MobileCheckoutCartBubbleButton(@NotNull final MobileCheckoutCartBubbleButtonModel mobileCheckoutCartBubbleButtonModel, @Nullable MobileCheckoutCartBubbleButtonAccessibilityModel mobileCheckoutCartBubbleButtonAccessibilityModel, @Nullable m mVar, final int i, final int i2) {
        int i3;
        final MobileCheckoutCartBubbleButtonAccessibilityModel mobileCheckoutCartBubbleButtonAccessibilityModel2;
        boolean z;
        w3 w3VarC;
        final MobileCheckoutCartBubbleButtonAccessibilityModel mobileCheckoutCartBubbleButtonAccessibilityModel3;
        String iconRole;
        boolean z2;
        Object objN;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        Object objN2;
        m.a aVar;
        int iN;
        Intrinsics.checkNotNullParameter(mobileCheckoutCartBubbleButtonModel, "model");
        m mVarA2 = mVar.A(-1168285659);
        if ((i & 6) == 0) {
            i3 = i | (mVarA2.changed(mobileCheckoutCartBubbleButtonModel) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                mobileCheckoutCartBubbleButtonAccessibilityModel2 = mobileCheckoutCartBubbleButtonAccessibilityModel;
                i3 |= mVarA2.changed(mobileCheckoutCartBubbleButtonAccessibilityModel2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA2.e(z, i3 & 1)) {
                if (i4 != 0) {
                    mobileCheckoutCartBubbleButtonAccessibilityModel3 = null;
                } else {
                    mobileCheckoutCartBubbleButtonAccessibilityModel3 = mobileCheckoutCartBubbleButtonAccessibilityModel2;
                }
                if (w.P()) {
                    w.Y(-1168285659, i3, -1, "com.disney.wdpro.sag.common.components.MobileCheckoutCartBubbleButton (MobileCheckoutCartBubbleButton.kt:51)");
                }
                e.a aVar2 = e.a;
                Function0<Unit> onClick = mobileCheckoutCartBubbleButtonModel.getOnClick();
                if (mobileCheckoutCartBubbleButtonAccessibilityModel3 != null) {
                    iconRole = mobileCheckoutCartBubbleButtonAccessibilityModel3.getIconRole();
                } else {
                    iconRole = null;
                }
                e eVarJ = z.j(aVar2, false, iconRole, (j) null, (f0.m) null, onClick, 13, (Object) null);
                if ((i3 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA2.N();
                if (z2 || objN == m.a.a()) {
                    objN = new Function1() { // from class: j60.g
                        public final Object invoke(Object obj) {
                            return MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButton$lambda$0$0(mobileCheckoutCartBubbleButtonAccessibilityModel3, (g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                e eVarF = u.f(eVarJ, false, (Function1) objN, 1, (Object) null);
                b2.e.a aVar3 = b2.e.a;
                d0 d0VarI = q.i(aVar3.o(), false);
                iHashCode = Long.hashCode(h.b(mVarA2, 0));
                i0 i0VarF = mVarA2.f();
                e eVarE = c.e(mVarA2, eVarF);
                g.a aVar4 = g.k0;
                function0A = aVar4.a();
                if (mVarA2.B() == null) {
                    h.d();
                }
                mVarA2.k();
                if (mVarA2.z()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarI, aVar4.e());
                z4.b(mVarA, i0VarF, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar4.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                float f = 8;
                e eVarR = p2.r(aVar2, 0.0f, x3.h.h(f), x3.h.h(f), 0.0f, 9, (Object) null);
                objN2 = mVarA2.N();
                aVar = m.a;
                if (objN2 == aVar.a()) {
                    objN2 = new Function1() { // from class: j60.h
                        public final Object invoke(Object obj) {
                            return MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButton$lambda$1$0$0((g0) obj);
                        }
                    };
                    mVarA2.G(objN2);
                }
                e eVarC = u.c(eVarR, (Function1) objN2);
                iN = y.n(mobileCheckoutCartBubbleButtonModel.getBagIconPeptasia(), PeptasiaIconsKt.DEFAULT_ICON);
                if (iN >= 0 || iN > 65535) {
                    throw new IllegalArgumentException("Invalid Char code: " + iN);
                }
                MobileCheckoutCartBubbleButtonAccessibilityModel mobileCheckoutCartBubbleButtonAccessibilityModel4 = mobileCheckoutCartBubbleButtonAccessibilityModel3;
                oa.l(String.valueOf((char) iN), eVarC, 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(b.a(), mobileCheckoutCartBubbleButtonModel.m151getColorIcon0d7_KjU(), x3.w.i(20), (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777212, (Object) null), mVarA2, 0, 0, 65532);
                if (mobileCheckoutCartBubbleButtonModel.getNumberOfItems() > 0) {
                    mVarA2.s(501091257);
                    e eVarH = wVar.h(androidx.compose.foundation.h.d(f2.e.a(i3.t(aVar2, x3.h.h(20), x3.h.h(15)), o0.h.d(x3.h.h(10))), xp.a.J(), (x1) null, 2, (Object) null), aVar3.n());
                    d0 d0VarI2 = q.i(aVar3.e(), false);
                    int iHashCode2 = Long.hashCode(h.b(mVarA2, 0));
                    i0 i0VarF2 = mVarA2.f();
                    e eVarE2 = c.e(mVarA2, eVarH);
                    Function0 function0A2 = aVar4.a();
                    if (mVarA2.B() == null) {
                        mVarA2 = mVarA2;
                        h.d();
                    }
                    mVarA2 = mVarA2;
                    mVarA2.k();
                    if (mVarA2.z()) {
                        mVarA2.T(function0A2);
                    } else {
                        mVarA2.g();
                    }
                    m mVarA3 = z4.a(mVarA2);
                    z4.b(mVarA3, d0VarI2, aVar4.e());
                    z4.b(mVarA3, i0VarF2, aVar4.g());
                    Function2 function2B2 = aVar4.b();
                    if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode2))) {
                        mVarA3.G(Integer.valueOf(iHashCode2));
                        mVarA3.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA3, eVarE2, aVar4.f());
                    e eVarA = i3.A(aVar2, aVar3.i(), false, 2, (Object) null);
                    Object objN3 = mVarA2.N();
                    if (objN3 == aVar.a()) {
                        objN3 = new Function1() { // from class: j60.i
                            public final Object invoke(Object obj) {
                                return MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButton$lambda$1$1$0$0((g0) obj);
                            }
                        };
                        mVarA2.G(objN3);
                    }
                    oa.l(String.valueOf(mobileCheckoutCartBubbleButtonModel.getNumberOfItems()), u.c(eVarA, (Function1) objN3), 0L, 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(b.j(), androidx.compose.ui.graphics.i0.b.k(), x3.w.i(12), (e0) null, (n3.z) null, (a0) null, (n3.m) null, (String) null, 0L, (a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744444, (Object) null), mVarA2, 0, 0, 65532);
                    mVarA2 = mVarA2;
                    mVarA2.i();
                } else {
                    mVarA2 = mVarA2;
                    mVarA2.s(498322275);
                }
                mVarA2.q();
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                mobileCheckoutCartBubbleButtonAccessibilityModel2 = mobileCheckoutCartBubbleButtonAccessibilityModel4;
            } else {
                mVarA2.n();
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: j60.j
                    public final Object invoke(Object obj, Object obj2) {
                        return MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButton$lambda$2(mobileCheckoutCartBubbleButtonModel, mobileCheckoutCartBubbleButtonAccessibilityModel2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        mobileCheckoutCartBubbleButtonAccessibilityModel2 = mobileCheckoutCartBubbleButtonAccessibilityModel;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA2.e(z, i3 & 1)) {
            if (i4 != 0) {
                mobileCheckoutCartBubbleButtonAccessibilityModel3 = null;
            } else {
                mobileCheckoutCartBubbleButtonAccessibilityModel3 = mobileCheckoutCartBubbleButtonAccessibilityModel2;
            }
            if (w.P()) {
                w.Y(-1168285659, i3, -1, "com.disney.wdpro.sag.common.components.MobileCheckoutCartBubbleButton (MobileCheckoutCartBubbleButton.kt:51)");
            }
            e.a aVar5 = e.a;
            Function0<Unit> onClick2 = mobileCheckoutCartBubbleButtonModel.getOnClick();
            if (mobileCheckoutCartBubbleButtonAccessibilityModel3 != null) {
                iconRole = mobileCheckoutCartBubbleButtonAccessibilityModel3.getIconRole();
            } else {
                iconRole = null;
            }
            e eVarJ2 = z.j(aVar5, false, iconRole, (j) null, (f0.m) null, onClick2, 13, (Object) null);
            if ((i3 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA2.N();
            if (z2) {
                objN = new Function1() { // from class: j60.g
                    public final Object invoke(Object obj) {
                        return MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButton$lambda$0$0(mobileCheckoutCartBubbleButtonAccessibilityModel3, (g0) obj);
                    }
                };
                mVarA2.G(objN);
            } else {
                objN = new Function1() { // from class: j60.g
                    public final Object invoke(Object obj) {
                        return MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButton$lambda$0$0(mobileCheckoutCartBubbleButtonAccessibilityModel3, (g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            e eVarF2 = u.f(eVarJ2, false, (Function1) objN, 1, (Object) null);
            b2.e.a aVar6 = b2.e.a;
            d0 d0VarI3 = q.i(aVar6.o(), false);
            iHashCode = Long.hashCode(h.b(mVarA2, 0));
            i0 i0VarF3 = mVarA2.f();
            e eVarE3 = c.e(mVarA2, eVarF2);
            g.a aVar7 = g.k0;
            function0A = aVar7.a();
            if (mVarA2.B() == null) {
                h.d();
            }
            mVarA2.k();
            if (mVarA2.z()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarI3, aVar7.e());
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
            androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
            float f2 = 8;
            e eVarR2 = p2.r(aVar5, 0.0f, x3.h.h(f2), x3.h.h(f2), 0.0f, 9, (Object) null);
            objN2 = mVarA2.N();
            aVar = m.a;
            if (objN2 == aVar.a()) {
                objN2 = new Function1() { // from class: j60.h
                    public final Object invoke(Object obj) {
                        return MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButton$lambda$1$0$0((g0) obj);
                    }
                };
                mVarA2.G(objN2);
            }
            e eVarC2 = u.c(eVarR2, (Function1) objN2);
            iN = y.n(mobileCheckoutCartBubbleButtonModel.getBagIconPeptasia(), PeptasiaIconsKt.DEFAULT_ICON);
            if (iN >= 0) {
            }
            throw new IllegalArgumentException("Invalid Char code: " + iN);
        }
        mVarA2.n();
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j60.j
                public final Object invoke(Object obj, Object obj2) {
                    return MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButton$lambda$2(mobileCheckoutCartBubbleButtonModel, mobileCheckoutCartBubbleButtonAccessibilityModel2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutCartBubbleButton$lambda$0$0(MobileCheckoutCartBubbleButtonAccessibilityModel mobileCheckoutCartBubbleButtonAccessibilityModel, g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.q0(g0Var, j.b.a());
        String iconContentDescription = mobileCheckoutCartBubbleButtonAccessibilityModel != null ? mobileCheckoutCartBubbleButtonAccessibilityModel.getIconContentDescription() : null;
        if (iconContentDescription == null) {
            iconContentDescription = "";
        }
        g3.d0.f0(g0Var, iconContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutCartBubbleButton$lambda$1$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutCartBubbleButton$lambda$1$1$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutCartBubbleButton$lambda$2(MobileCheckoutCartBubbleButtonModel mobileCheckoutCartBubbleButtonModel, MobileCheckoutCartBubbleButtonAccessibilityModel mobileCheckoutCartBubbleButtonAccessibilityModel, int i, int i2, m mVar, int i3) {
        MobileCheckoutCartBubbleButton(mobileCheckoutCartBubbleButtonModel, mobileCheckoutCartBubbleButtonAccessibilityModel, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void MobileCheckoutCartBubbleButtonPreview(@Nullable m mVar, final int i) {
        m mVarA = mVar.A(-978868401);
        if (mVarA.e(i != 0, i & 1)) {
            if (w.P()) {
                w.Y(-978868401, i, -1, "com.disney.wdpro.sag.common.components.MobileCheckoutCartBubbleButtonPreview (MobileCheckoutCartBubbleButton.kt:98)");
            }
            Object objN = mVarA.N();
            if (objN == m.a.a()) {
                objN = new Function0() { // from class: j60.k
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                mVarA.G(objN);
            }
            MobileCheckoutCartBubbleButton(new MobileCheckoutCartBubbleButtonModel(0L, null, 2, (Function0) objN, 3, null), new MobileCheckoutCartBubbleButtonAccessibilityModel("", ""), mVarA, 0, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: j60.l
                public final Object invoke(Object obj, Object obj2) {
                    return MobileCheckoutCartBubbleButtonKt.MobileCheckoutCartBubbleButtonPreview$lambda$1(i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MobileCheckoutCartBubbleButtonPreview$lambda$1(int i, m mVar, int i2) {
        MobileCheckoutCartBubbleButtonPreview(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
