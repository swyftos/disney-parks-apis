package tu;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y1;
import b1.y5;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import d3.u;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import r3.q;
import r3.s;
import s1.v;
import u2.d0;
import u3.w;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ltu/n;", "model", "Lkotlin/Function2;", "", "", "onToggleAccordionState", "Lkotlin/Function0;", UXProxyConstants.FlowControl.CONTENT_KEY, "m", "(Landroidx/compose/ui/Modifier;Ltu/n;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "Lu3/h;", "heightBackground", "A", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/i0;F)Landroidx/compose/ui/Modifier;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomAccordion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAccordion.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/accordion/CustomAccordionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,258:1\n1282#2,6:259\n1282#2,6:302\n1282#2,6:310\n1282#2,6:316\n1282#2,6:323\n1282#2,6:366\n1282#2,6:373\n1282#2,6:413\n1282#2,6:419\n1282#2,6:426\n87#3:265\n84#3,9:266\n94#3:444\n80#4,6:275\n87#4,3:290\n90#4,2:299\n80#4,6:339\n87#4,3:354\n90#4,2:363\n80#4,6:386\n87#4,3:401\n90#4,2:410\n94#4:434\n94#4:438\n94#4:443\n391#5,9:281\n400#5:301\n391#5,9:345\n400#5:365\n391#5,9:392\n400#5:412\n401#5,2:432\n401#5,2:436\n401#5,2:441\n4360#6,6:293\n4360#6,6:357\n4360#6,6:404\n113#7:308\n113#7:309\n113#7:322\n113#7:372\n113#7:379\n113#7:425\n113#7:440\n113#7:448\n113#7:449\n113#7:464\n99#8:329\n96#8,9:330\n99#8,6:380\n106#8:435\n106#8:439\n85#9:445\n117#9,2:446\n61#10:450\n57#10:457\n57#10:469\n70#11:451\n53#11,3:454\n60#11:458\n53#11,3:461\n53#11,3:466\n60#11:470\n53#11,3:473\n22#12:452\n22#12:459\n22#12:471\n30#13:453\n30#13:465\n33#14:460\n33#14:472\n*S KotlinDebug\n*F\n+ 1 CustomAccordion.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/accordion/CustomAccordionKt\n*L\n66#1:259,6\n70#1:302,6\n73#1:310,6\n84#1:316,6\n93#1:323,6\n101#1:366,6\n112#1:373,6\n126#1:413,6\n132#1:419,6\n143#1:426,6\n69#1:265\n69#1:266,9\n69#1:444\n69#1:275,6\n69#1:290,3\n69#1:299,2\n80#1:339,6\n80#1:354,3\n80#1:363,2\n118#1:386,6\n118#1:401,3\n118#1:410,2\n118#1:434\n80#1:438\n69#1:443\n69#1:281,9\n69#1:301\n80#1:345,9\n80#1:365\n118#1:392,9\n118#1:412\n118#1:432,2\n80#1:436,2\n69#1:441,2\n69#1:293,6\n80#1:357,6\n118#1:404,6\n71#1:308\n72#1:309\n92#1:322\n107#1:372\n117#1:379\n143#1:425\n154#1:440\n134#1:448\n159#1:449\n189#1:464\n80#1:329\n80#1:330,9\n118#1:380,6\n118#1:435\n80#1:439\n73#1:445\n73#1:446,2\n177#1:450\n183#1:457\n201#1:469\n177#1:451\n181#1:454,3\n183#1:458\n182#1:461,3\n199#1:466,3\n201#1:470\n200#1:473,3\n177#1:452\n183#1:459\n201#1:471\n181#1:453\n199#1:465\n182#1:460\n200#1:472\n*E\n"})
public final class m {
    private static final Modifier A(Modifier modifier, final i0 i0Var, final float f) {
        return androidx.compose.ui.draw.b.b(modifier, new Function1() { // from class: tu.c
            public final Object invoke(Object obj) {
                return m.B(f, i0Var, (g2.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(float f, i0 i0Var, g2.f fVar) {
        float f2;
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        float fV1 = fVar.V1(f);
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) - fV1) / 2;
        if (i0Var != null) {
            f2 = 0.0f;
            g2.f.F1(fVar, new y1(i0Var.z(), (DefaultConstructorMarker) null), e2.e.e((((long) Float.floatToRawIntBits(Float.max(fIntBitsToFloat, 0.0f))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)), e2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L)), 0.0f, (g2.g) null, (j0) null, 0, 120, (Object) null);
        } else {
            f2 = 0.0f;
        }
        float f3 = fIntBitsToFloat + fV1;
        float fV2 = fVar.V1(u3.h.h(6));
        g2.f.F1(fVar, a0.a.i(a0.b, CollectionsKt.listOf(new i0[]{i0.l(k3.a.h()), i0.l(i0.b.h())}), f3, f3 + fV2, 0, 8, (Object) null), e2.e.e((((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32)), e2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fV2)) & 4294967295L)), 0.0f, (g2.g) null, (j0) null, 0, 120, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0220  */
    /* JADX WARN: Code duplicated, block: B:103:0x0263  */
    /* JADX WARN: Code duplicated, block: B:104:0x0265  */
    /* JADX WARN: Code duplicated, block: B:109:0x027c  */
    /* JADX WARN: Code duplicated, block: B:112:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:115:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:116:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:121:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:124:0x0312  */
    /* JADX WARN: Code duplicated, block: B:127:0x032c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0330  */
    /* JADX WARN: Code duplicated, block: B:131:0x034a  */
    /* JADX WARN: Code duplicated, block: B:132:0x034f  */
    /* JADX WARN: Code duplicated, block: B:135:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:136:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x03df  */
    /* JADX WARN: Code duplicated, block: B:142:0x0448  */
    /* JADX WARN: Code duplicated, block: B:145:0x0454  */
    /* JADX WARN: Code duplicated, block: B:146:0x0458  */
    /* JADX WARN: Code duplicated, block: B:151:0x0485  */
    /* JADX WARN: Code duplicated, block: B:154:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:157:0x051c  */
    /* JADX WARN: Code duplicated, block: B:160:0x053a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0546  */
    /* JADX WARN: Code duplicated, block: B:163:0x0570  */
    /* JADX WARN: Code duplicated, block: B:167:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:169:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:172:0x0617  */
    /* JADX WARN: Code duplicated, block: B:174:0x061f  */
    /* JADX WARN: Code duplicated, block: B:177:0x062b  */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0086 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:48:0x0091  */
    /* JADX WARN: Code duplicated, block: B:50:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:62:0x0104  */
    /* JADX WARN: Code duplicated, block: B:67:0x0131  */
    /* JADX WARN: Code duplicated, block: B:70:0x014e  */
    /* JADX WARN: Code duplicated, block: B:71:0x0150  */
    /* JADX WARN: Code duplicated, block: B:76:0x015f  */
    /* JADX WARN: Code duplicated, block: B:79:0x018a  */
    /* JADX WARN: Code duplicated, block: B:82:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:86:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:87:0x01df  */
    /* JADX WARN: Code duplicated, block: B:90:0x0208  */
    /* JADX WARN: Code duplicated, block: B:91:0x020a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0210  */
    /* JADX WARN: Code duplicated, block: B:95:0x0212  */
    public static final void m(Modifier modifier, final CustomAccordionModel customAccordionModel, Function2<? super CustomAccordionModel, ? super Boolean, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        boolean z;
        final Function2<? super CustomAccordionModel, ? super Boolean, Unit> function4;
        final Modifier modifier3;
        d3 d3VarF;
        Modifier modifier4;
        final Function2<? super CustomAccordionModel, ? super Boolean, Unit> function5;
        i0.a aVar;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i4;
        boolean z2;
        Object objO;
        final o1 o1Var;
        float fH;
        final float fH2;
        Object objO2;
        Composer.a aVar2;
        final o1 o1Var2;
        final String strA;
        final String strA2;
        Modifier modifier5;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objO3;
        boolean z6;
        boolean zChanged;
        Object objO4;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        Object objO5;
        int i5;
        i0 customDropdownIconTint;
        long j;
        float f;
        Integer customHeadingIcon;
        Object objO6;
        float f2;
        int i6;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        Object objO7;
        Object objO8;
        String subHeadingText;
        Modifier modifier6;
        Object objO9;
        Object objO10;
        int i7;
        Intrinsics.checkNotNullParameter(customAccordionModel, "model");
        Intrinsics.checkNotNullParameter(function3, UXProxyConstants.FlowControl.CONTENT_KEY);
        Composer composerD = composer.D(-1269323341);
        int i8 = i2 & 1;
        if (i8 != 0) {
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
            i3 |= composerD.changed(customAccordionModel) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                i3 |= composerD.R(function2) ? 256 : Barcode.ITF;
            }
            if ((i & 3072) == 0) {
                if (composerD.R(function3)) {
                    i7 = Barcode.PDF417;
                } else {
                    i7 = Barcode.UPC_E;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i8 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i9 != 0) {
                    objO10 = composerD.O();
                    if (objO10 == Composer.a.a()) {
                        objO10 = new Function2() { // from class: tu.a
                            public final Object invoke(Object obj, Object obj2) {
                                return m.n((CustomAccordionModel) obj, ((Boolean) obj2).booleanValue());
                            }
                        };
                        composerD.I(objO10);
                    }
                    function5 = (Function2) objO10;
                } else {
                    function5 = function2;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1269323341, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.accordion.CustomAccordion (CustomAccordion.kt:67)");
                }
                aVar = i0.b;
                Modifier modifierD = androidx.compose.foundation.h.d(modifier4, aVar.j(), (x1) null, 2, (Object) null);
                Modifier modifier7 = modifier4;
                androidx.compose.foundation.layout.i iVar = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.m mVarK = iVar.k();
                y1.e.a aVar3 = y1.e.a;
                d0 d0VarA = b0.a(mVarK, aVar3.k(), composerD, 0);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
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
                q3.b(composerA, d0VarA, aVar4.e());
                q3.b(composerA, c0VarI, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar4.f());
                f0 f0Var = f0.a;
                Object[] objArr = new Object[0];
                i4 = i3 & 112;
                if (i4 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2 || objO == Composer.a.a()) {
                    objO = new Function0() { // from class: tu.e
                        public final Object invoke() {
                            return m.o(customAccordionModel);
                        }
                    };
                    composerD.I(objO);
                }
                o1Var = (o1) u1.h.g(objArr, (Function0) objO, composerD, 0);
                fH = u3.h.h(56);
                fH2 = u3.h.h(40);
                objO2 = composerD.O();
                aVar2 = Composer.a;
                if (objO2 == aVar2.a()) {
                    objO2 = androidx.compose.runtime.d0.i(u3.h.e(fH2), (l3) null, 2, (Object) null);
                    composerD.I(objO2);
                }
                o1Var2 = (o1) objO2;
                if (((Boolean) o1Var.getValue()).booleanValue()) {
                    composerD.v(-155255839);
                    strA = b3.h.a(pu.f.mobile_order_home_collapse_list, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-155253473);
                    strA = b3.h.a(pu.f.mobile_order_home_expand_list, composerD, 0);
                    composerD.t();
                }
                if (((Boolean) o1Var.getValue()).booleanValue()) {
                    composerD.v(-155249220);
                    strA2 = b3.h.a(pu.f.mobile_order_home_expanded, composerD, 0);
                    composerD.t();
                } else {
                    composerD.v(-155247011);
                    strA2 = b3.h.a(pu.f.mobile_order_home_collapsed, composerD, 0);
                    composerD.t();
                }
                modifier5 = Modifier.a;
                Modifier modifierH = g3.h(g3.b(modifier5, 0.0f, fH, 1, (Object) null), 0.0f, 1, (Object) null);
                boolean zChanged2 = composerD.changed(o1Var);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                boolean z7 = zChanged2 | z3;
                if (i4 == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                z5 = z7 | z4;
                objO3 = composerD.O();
                if (z5 || objO3 == aVar2.a()) {
                    objO3 = new Function0() { // from class: tu.f
                        public final Object invoke() {
                            return m.r(o1Var, function5, customAccordionModel);
                        }
                    };
                    composerD.I(objO3);
                }
                float f3 = 16;
                Modifier modifierR = o2.r(A(z.j(modifierH, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null), customAccordionModel.getCustomBackgroundColor(), p(o1Var2)), u3.h.h(f3), 0.0f, u3.h.h(f3), 0.0f, 10, (Object) null);
                if (i4 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged = z6 | composerD.changed(strA2) | composerD.changed(strA);
                objO4 = composerD.O();
                if (zChanged || objO4 == aVar2.a()) {
                    objO4 = new Function1() { // from class: tu.g
                        public final Object invoke(Object obj) {
                            return m.s(customAccordionModel, strA2, strA, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierE2 = u.e(modifierR, true, (Function1) objO4);
                d0 d0VarB = b3.b(iVar.j(), aVar3.i(), composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierE2);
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
                objO5 = composerD.O();
                if (objO5 == aVar2.a()) {
                    objO5 = new Function1() { // from class: tu.h
                        public final Object invoke(Object obj) {
                            return m.t((d3.f0) obj);
                        }
                    };
                    composerD.I(objO5);
                }
                Modifier modifierC = u.c(modifier5, (Function1) objO5);
                if (((Boolean) o1Var.getValue()).booleanValue()) {
                    i5 = 58134;
                } else {
                    i5 = 58126;
                }
                String strValueOf = String.valueOf((char) i5);
                z2 z2VarA = k3.z2.a();
                long jF = w.f(18);
                customDropdownIconTint = customAccordionModel.getCustomDropdownIconTint();
                if (customDropdownIconTint != null) {
                    j = customDropdownIconTint.z();
                } else {
                    j = aVar.j();
                }
                Function2<? super CustomAccordionModel, ? super Boolean, Unit> function6 = function5;
                y5.l(strValueOf, modifierC, j, jF, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2VarA, composerD, 3072, 1572864, 65520);
                f = 12;
                j3.a(g3.r(modifier5, u3.h.h(f)), composerD, 6);
                customHeadingIcon = customAccordionModel.getCustomHeadingIcon();
                if (customHeadingIcon == null) {
                    composerD.v(1927788651);
                    composerD.t();
                    f2 = f;
                    i6 = 6;
                } else {
                    composerD.v(1927788652);
                    int iIntValue = customHeadingIcon.intValue();
                    Modifier modifierR2 = g3.r(modifier5, fH);
                    objO6 = composerD.O();
                    if (objO6 == aVar2.a()) {
                        objO6 = new Function1() { // from class: tu.i
                            public final Object invoke(Object obj) {
                                return m.u((d3.f0) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    Modifier modifierC2 = u.c(modifierR2, (Function1) objO6);
                    f2 = f;
                    i6 = 6;
                    d1.c(b3.d.c(iIntValue, composerD, 0), (String) null, modifierC2, (y1.e) null, (u2.h) null, 0.0f, (j0) null, composerD, 48, 120);
                    Unit unit = Unit.INSTANCE;
                    composerD.t();
                }
                j3.a(g3.r(modifier5, u3.h.h(f2)), composerD, i6);
                Modifier modifierH2 = g3.h(modifier5, 0.0f, 1, (Object) null);
                d0 d0VarB2 = b3.b(iVar.h(), aVar3.i(), composerD, 54);
                iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierH2);
                function0A3 = aVar4.a();
                if (composerD.E() == null) {
                    k1.g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A3);
                } else {
                    composerD.j();
                }
                composerA3 = q3.a(composerD);
                q3.b(composerA3, d0VarB2, aVar4.e());
                q3.b(composerA3, c0VarI3, aVar4.g());
                function2B3 = aVar4.b();
                if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE4, aVar4.f());
                Modifier modifierC3 = e3.c(f3Var, modifier5, 1.0f, false, 2, (Object) null);
                objO7 = composerD.O();
                if (objO7 == aVar2.a()) {
                    objO7 = new Function1() { // from class: tu.j
                        public final Object invoke(Object obj) {
                            return m.v((d3.f0) obj);
                        }
                    };
                    composerD.I(objO7);
                }
                Modifier modifierC4 = u.c(modifierC3, (Function1) objO7);
                String headingText = customAccordionModel.getHeadingText();
                z2 z2VarE = k3.z2.e();
                long j2 = aVar.j();
                z2 z2VarC = z2.c(k3.z2.e(), 0L, w.f(14), (k3.d0) null, (y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777213, (Object) null);
                objO8 = composerD.O();
                if (objO8 == aVar2.a()) {
                    objO8 = new Function1() { // from class: tu.k
                        public final Object invoke(Object obj) {
                            return m.w(fH2, o1Var2, ((Integer) obj).intValue());
                        }
                    };
                    composerD.I(objO8);
                }
                bv.c.c(modifierC4, headingText, z2VarE, j2, 2, z2VarC, (Function1) objO8, composerD, 1600896, 0);
                composerD = composerD;
                subHeadingText = customAccordionModel.getSubHeadingText();
                if (subHeadingText == null) {
                    composerD.v(-1827877198);
                    composerD.t();
                    modifier6 = modifier5;
                } else {
                    composerD.v(-1827877197);
                    Modifier modifierR3 = o2.r(modifier5, u3.h.h(4), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    modifier6 = modifier5;
                    objO9 = composerD.O();
                    if (objO9 == aVar2.a()) {
                        objO9 = new Function1() { // from class: tu.l
                            public final Object invoke(Object obj) {
                                return m.x((d3.f0) obj);
                            }
                        };
                        composerD.I(objO9);
                    }
                    y5.l(subHeadingText, u.c(modifierR3, (Function1) objO9), aVar.j(), 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(r3.j.b.e()), 0L, 0, false, 1, 0, (Function1) null, k3.z2.d(), composerD, 384, 1575936, 56824);
                    composerD = composerD;
                    Unit unit2 = Unit.INSTANCE;
                    composerD.t();
                }
                composerD.l();
                composerD.l();
                if (((Boolean) o1Var.getValue()).booleanValue()) {
                    composerD.v(-521485063);
                } else {
                    composerD.v(-514525563);
                    j3.a(g3.r(modifier6, u3.h.h(18)), composerD, i6);
                }
                composerD.t();
                y.d.d(f0Var, ((Boolean) o1Var.getValue()).booleanValue(), (Modifier) null, (androidx.compose.animation.h) null, (androidx.compose.animation.j) null, (String) null, v.e(-558223103, true, new Function3() { // from class: tu.b
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m.y(function3, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerD, 54), composerD, 1572870, 30);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier7;
                function4 = function6;
            } else {
                composerD.r();
                function4 = function2;
                modifier3 = modifier2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: tu.d
                    public final Object invoke(Object obj, Object obj2) {
                        return m.z(modifier3, customAccordionModel, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        if ((i & 3072) == 0) {
            if (composerD.R(function3)) {
                i7 = Barcode.PDF417;
            } else {
                i7 = Barcode.UPC_E;
            }
            i3 |= i7;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i8 != 0) {
                modifier4 = Modifier.a;
            } else {
                modifier4 = modifier2;
            }
            if (i9 != 0) {
                objO10 = composerD.O();
                if (objO10 == Composer.a.a()) {
                    objO10 = new Function2() { // from class: tu.a
                        public final Object invoke(Object obj, Object obj2) {
                            return m.n((CustomAccordionModel) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerD.I(objO10);
                }
                function5 = (Function2) objO10;
            } else {
                function5 = function2;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1269323341, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.accordion.CustomAccordion (CustomAccordion.kt:67)");
            }
            aVar = i0.b;
            Modifier modifierD2 = androidx.compose.foundation.h.d(modifier4, aVar.j(), (x1) null, 2, (Object) null);
            Modifier modifier8 = modifier4;
            androidx.compose.foundation.layout.i iVar2 = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.m mVarK2 = iVar2.k();
            y1.e.a aVar5 = y1.e.a;
            d0 d0VarA2 = b0.a(mVarK2, aVar5.k(), composerD, 0);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierD2);
            w2.g.a aVar6 = w2.g.y0;
            function0A = aVar6.a();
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
            q3.b(composerA, d0VarA2, aVar6.e());
            q3.b(composerA, c0VarI4, aVar6.g());
            function2B = aVar6.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE5, aVar6.f());
            f0 f0Var2 = f0.a;
            Object[] objArr2 = new Object[0];
            i4 = i3 & 112;
            if (i4 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function0() { // from class: tu.e
                    public final Object invoke() {
                        return m.o(customAccordionModel);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function0() { // from class: tu.e
                    public final Object invoke() {
                        return m.o(customAccordionModel);
                    }
                };
                composerD.I(objO);
            }
            o1Var = (o1) u1.h.g(objArr2, (Function0) objO, composerD, 0);
            fH = u3.h.h(56);
            fH2 = u3.h.h(40);
            objO2 = composerD.O();
            aVar2 = Composer.a;
            if (objO2 == aVar2.a()) {
                objO2 = androidx.compose.runtime.d0.i(u3.h.e(fH2), (l3) null, 2, (Object) null);
                composerD.I(objO2);
            }
            o1Var2 = (o1) objO2;
            if (((Boolean) o1Var.getValue()).booleanValue()) {
                composerD.v(-155255839);
                strA = b3.h.a(pu.f.mobile_order_home_collapse_list, composerD, 0);
                composerD.t();
            } else {
                composerD.v(-155253473);
                strA = b3.h.a(pu.f.mobile_order_home_expand_list, composerD, 0);
                composerD.t();
            }
            if (((Boolean) o1Var.getValue()).booleanValue()) {
                composerD.v(-155249220);
                strA2 = b3.h.a(pu.f.mobile_order_home_expanded, composerD, 0);
                composerD.t();
            } else {
                composerD.v(-155247011);
                strA2 = b3.h.a(pu.f.mobile_order_home_collapsed, composerD, 0);
                composerD.t();
            }
            modifier5 = Modifier.a;
            Modifier modifierH3 = g3.h(g3.b(modifier5, 0.0f, fH, 1, (Object) null), 0.0f, 1, (Object) null);
            boolean zChanged3 = composerD.changed(o1Var);
            if ((i3 & 896) == 256) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolean z8 = zChanged3 | z3;
            if (i4 == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            z5 = z8 | z4;
            objO3 = composerD.O();
            if (z5) {
                objO3 = new Function0() { // from class: tu.f
                    public final Object invoke() {
                        return m.r(o1Var, function5, customAccordionModel);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function0() { // from class: tu.f
                    public final Object invoke() {
                        return m.r(o1Var, function5, customAccordionModel);
                    }
                };
                composerD.I(objO3);
            }
            float f4 = 16;
            Modifier modifierR4 = o2.r(A(z.j(modifierH3, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null), customAccordionModel.getCustomBackgroundColor(), p(o1Var2)), u3.h.h(f4), 0.0f, u3.h.h(f4), 0.0f, 10, (Object) null);
            if (i4 == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            zChanged = z6 | composerD.changed(strA2) | composerD.changed(strA);
            objO4 = composerD.O();
            if (zChanged) {
                objO4 = new Function1() { // from class: tu.g
                    public final Object invoke(Object obj) {
                        return m.s(customAccordionModel, strA2, strA, (d3.f0) obj);
                    }
                };
                composerD.I(objO4);
            } else {
                objO4 = new Function1() { // from class: tu.g
                    public final Object invoke(Object obj) {
                        return m.s(customAccordionModel, strA2, strA, (d3.f0) obj);
                    }
                };
                composerD.I(objO4);
            }
            Modifier modifierE6 = u.e(modifierR4, true, (Function1) objO4);
            d0 d0VarB3 = b3.b(iVar2.j(), aVar5.i(), composerD, 48);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI5 = composerD.i();
            Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierE6);
            function0A2 = aVar6.a();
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
            q3.b(composerA2, d0VarB3, aVar6.e());
            q3.b(composerA2, c0VarI5, aVar6.g());
            function2B2 = aVar6.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE7, aVar6.f());
            f3 f3Var2 = f3.a;
            objO5 = composerD.O();
            if (objO5 == aVar2.a()) {
                objO5 = new Function1() { // from class: tu.h
                    public final Object invoke(Object obj) {
                        return m.t((d3.f0) obj);
                    }
                };
                composerD.I(objO5);
            }
            Modifier modifierC5 = u.c(modifier5, (Function1) objO5);
            if (((Boolean) o1Var.getValue()).booleanValue()) {
                i5 = 58134;
            } else {
                i5 = 58126;
            }
            String strValueOf2 = String.valueOf((char) i5);
            z2 z2VarA2 = k3.z2.a();
            long jF2 = w.f(18);
            customDropdownIconTint = customAccordionModel.getCustomDropdownIconTint();
            if (customDropdownIconTint != null) {
                j = customDropdownIconTint.z();
            } else {
                j = aVar.j();
            }
            Function2<? super CustomAccordionModel, ? super Boolean, Unit> function7 = function5;
            y5.l(strValueOf2, modifierC5, j, jF2, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, (r3.j) null, 0L, 0, false, 0, 0, (Function1) null, z2VarA2, composerD, 3072, 1572864, 65520);
            f = 12;
            j3.a(g3.r(modifier5, u3.h.h(f)), composerD, 6);
            customHeadingIcon = customAccordionModel.getCustomHeadingIcon();
            if (customHeadingIcon == null) {
                composerD.v(1927788651);
                composerD.t();
                f2 = f;
                i6 = 6;
            } else {
                composerD.v(1927788652);
                int iIntValue2 = customHeadingIcon.intValue();
                Modifier modifierR5 = g3.r(modifier5, fH);
                objO6 = composerD.O();
                if (objO6 == aVar2.a()) {
                    objO6 = new Function1() { // from class: tu.i
                        public final Object invoke(Object obj) {
                            return m.u((d3.f0) obj);
                        }
                    };
                    composerD.I(objO6);
                }
                Modifier modifierC6 = u.c(modifierR5, (Function1) objO6);
                f2 = f;
                i6 = 6;
                d1.c(b3.d.c(iIntValue2, composerD, 0), (String) null, modifierC6, (y1.e) null, (u2.h) null, 0.0f, (j0) null, composerD, 48, 120);
                Unit unit3 = Unit.INSTANCE;
                composerD.t();
            }
            j3.a(g3.r(modifier5, u3.h.h(f2)), composerD, i6);
            Modifier modifierH4 = g3.h(modifier5, 0.0f, 1, (Object) null);
            d0 d0VarB4 = b3.b(iVar2.h(), aVar5.i(), composerD, 54);
            iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI6 = composerD.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierH4);
            function0A3 = aVar6.a();
            if (composerD.E() == null) {
                k1.g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarB4, aVar6.e());
            q3.b(composerA3, c0VarI6, aVar6.g());
            function2B3 = aVar6.b();
            if (composerA3.C()) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            } else {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE8, aVar6.f());
            Modifier modifierC7 = e3.c(f3Var2, modifier5, 1.0f, false, 2, (Object) null);
            objO7 = composerD.O();
            if (objO7 == aVar2.a()) {
                objO7 = new Function1() { // from class: tu.j
                    public final Object invoke(Object obj) {
                        return m.v((d3.f0) obj);
                    }
                };
                composerD.I(objO7);
            }
            Modifier modifierC8 = u.c(modifierC7, (Function1) objO7);
            String headingText2 = customAccordionModel.getHeadingText();
            z2 z2VarE2 = k3.z2.e();
            long j3 = aVar.j();
            z2 z2VarC2 = z2.c(k3.z2.e(), 0L, w.f(14), (k3.d0) null, (y) null, (k3.z) null, (k3.l) null, (String) null, 0L, (r3.a) null, (q) null, (n3.e) null, 0L, (r3.k) null, (v1) null, (g2.g) null, 0, 0, 0L, (s) null, (g3.i0) null, (r3.h) null, 0, 0, (r3.u) null, 16777213, (Object) null);
            objO8 = composerD.O();
            if (objO8 == aVar2.a()) {
                objO8 = new Function1() { // from class: tu.k
                    public final Object invoke(Object obj) {
                        return m.w(fH2, o1Var2, ((Integer) obj).intValue());
                    }
                };
                composerD.I(objO8);
            }
            bv.c.c(modifierC8, headingText2, z2VarE2, j3, 2, z2VarC2, (Function1) objO8, composerD, 1600896, 0);
            composerD = composerD;
            subHeadingText = customAccordionModel.getSubHeadingText();
            if (subHeadingText == null) {
                composerD.v(-1827877198);
                composerD.t();
                modifier6 = modifier5;
            } else {
                composerD.v(-1827877197);
                Modifier modifierR6 = o2.r(modifier5, u3.h.h(4), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                modifier6 = modifier5;
                objO9 = composerD.O();
                if (objO9 == aVar2.a()) {
                    objO9 = new Function1() { // from class: tu.l
                        public final Object invoke(Object obj) {
                            return m.x((d3.f0) obj);
                        }
                    };
                    composerD.I(objO9);
                }
                y5.l(subHeadingText, u.c(modifierR6, (Function1) objO9), aVar.j(), 0L, (y) null, (k3.d0) null, (k3.l) null, 0L, (r3.k) null, r3.j.h(r3.j.b.e()), 0L, 0, false, 1, 0, (Function1) null, k3.z2.d(), composerD, 384, 1575936, 56824);
                composerD = composerD;
                Unit unit4 = Unit.INSTANCE;
                composerD.t();
            }
            composerD.l();
            composerD.l();
            if (((Boolean) o1Var.getValue()).booleanValue()) {
                composerD.v(-514525563);
                j3.a(g3.r(modifier6, u3.h.h(18)), composerD, i6);
            } else {
                composerD.v(-521485063);
            }
            composerD.t();
            y.d.d(f0Var2, ((Boolean) o1Var.getValue()).booleanValue(), (Modifier) null, (androidx.compose.animation.h) null, (androidx.compose.animation.j) null, (String) null, v.e(-558223103, true, new Function3() { // from class: tu.b
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m.y(function3, (y.e) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerD, 54), composerD, 1572870, 30);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier8;
            function4 = function7;
        } else {
            composerD.r();
            function4 = function2;
            modifier3 = modifier2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: tu.d
                public final Object invoke(Object obj, Object obj2) {
                    return m.z(modifier3, customAccordionModel, function4, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(CustomAccordionModel customAccordionModel, boolean z) {
        Intrinsics.checkNotNullParameter(customAccordionModel, "<unused var>");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o1 o(CustomAccordionModel customAccordionModel) {
        return androidx.compose.runtime.d0.i(Boolean.valueOf(customAccordionModel.getIsExpanded()), (l3) null, 2, (Object) null);
    }

    private static final float p(o1<u3.h> o1Var) {
        return ((u3.h) o1Var.getValue()).o();
    }

    private static final void q(o1<u3.h> o1Var, float f) {
        o1Var.setValue(u3.h.e(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(o1 o1Var, Function2 function2, CustomAccordionModel customAccordionModel) {
        o1Var.setValue(Boolean.valueOf(!((Boolean) o1Var.getValue()).booleanValue()));
        function2.invoke(customAccordionModel, o1Var.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(CustomAccordionModel customAccordionModel, String str, String str2, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, customAccordionModel.getContentDescription());
        d3.d0.r0(f0Var, str);
        d3.d0.z(f0Var, str2, (Function0) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(float f, o1 o1Var, int i) {
        if (i > 1) {
            f = u3.h.h(50);
        }
        q(o1Var, f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(Function2 function2, y.e eVar, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-558223103, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.accordion.CustomAccordion.<anonymous>.<anonymous> (CustomAccordion.kt:158)");
        }
        j3.a(g3.r(Modifier.a, u3.h.h(8)), composer, 6);
        function2.invoke(composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(Modifier modifier, CustomAccordionModel customAccordionModel, Function2 function2, Function2 function3, int i, int i2, Composer composer, int i3) {
        m(modifier, customAccordionModel, function2, function3, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
