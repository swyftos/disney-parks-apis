package eq;

import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.z;
import androidx.compose.ui.graphics.a0;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.v1;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.y1;
import c1.oa;
import com.newrelic.agent.android.api.v1.Defaults;
import g3.u;
import j3.o0;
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
import n1.i4;
import n1.j4;
import n1.w;
import n1.w3;
import n1.z4;
import n3.e0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.q;
import u3.s;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001a\b\u0002\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012²\u0006\u000e\u0010\u000f\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Leq/n;", "model", "Lkotlin/Function2;", "", "", "onToggleAccordionState", "Lkotlin/Function0;", "content", "m", "(Landroidx/compose/ui/e;Leq/n;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;II)V", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "Lx3/h;", "heightBackground", "A", "(Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/i0;F)Landroidx/compose/ui/e;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCustomAccordion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAccordion.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/accordion/CustomAccordionKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 11 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 12 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 13 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,258:1\n1282#2,6:259\n1282#2,6:302\n1282#2,6:310\n1282#2,6:316\n1282#2,6:323\n1282#2,6:366\n1282#2,6:373\n1282#2,6:413\n1282#2,6:419\n1282#2,6:426\n87#3:265\n84#3,9:266\n94#3:444\n80#4,6:275\n87#4,3:290\n90#4,2:299\n80#4,6:339\n87#4,3:354\n90#4,2:363\n80#4,6:386\n87#4,3:401\n90#4,2:410\n94#4:434\n94#4:438\n94#4:443\n391#5,9:281\n400#5:301\n391#5,9:345\n400#5:365\n391#5,9:392\n400#5:412\n401#5,2:432\n401#5,2:436\n401#5,2:441\n4360#6,6:293\n4360#6,6:357\n4360#6,6:404\n113#7:308\n113#7:309\n113#7:322\n113#7:372\n113#7:379\n113#7:425\n113#7:440\n113#7:448\n113#7:449\n113#7:464\n99#8:329\n96#8,9:330\n99#8,6:380\n106#8:435\n106#8:439\n85#9:445\n117#9,2:446\n61#10:450\n57#10:457\n57#10:469\n70#11:451\n53#11,3:454\n60#11:458\n53#11,3:461\n53#11,3:466\n60#11:470\n53#11,3:473\n22#12:452\n22#12:459\n22#12:471\n30#13:453\n30#13:465\n33#14:460\n33#14:472\n*S KotlinDebug\n*F\n+ 1 CustomAccordion.kt\ncom/disney/wdpro/fnb/commons/compose/ui/components/accordion/CustomAccordionKt\n*L\n66#1:259,6\n70#1:302,6\n73#1:310,6\n84#1:316,6\n93#1:323,6\n101#1:366,6\n112#1:373,6\n126#1:413,6\n132#1:419,6\n143#1:426,6\n69#1:265\n69#1:266,9\n69#1:444\n69#1:275,6\n69#1:290,3\n69#1:299,2\n80#1:339,6\n80#1:354,3\n80#1:363,2\n118#1:386,6\n118#1:401,3\n118#1:410,2\n118#1:434\n80#1:438\n69#1:443\n69#1:281,9\n69#1:301\n80#1:345,9\n80#1:365\n118#1:392,9\n118#1:412\n118#1:432,2\n80#1:436,2\n69#1:441,2\n69#1:293,6\n80#1:357,6\n118#1:404,6\n71#1:308\n72#1:309\n92#1:322\n107#1:372\n117#1:379\n143#1:425\n154#1:440\n134#1:448\n159#1:449\n189#1:464\n80#1:329\n80#1:330,9\n118#1:380,6\n118#1:435\n80#1:439\n73#1:445\n73#1:446,2\n177#1:450\n183#1:457\n201#1:469\n177#1:451\n181#1:454,3\n183#1:458\n182#1:461,3\n199#1:466,3\n201#1:470\n200#1:473,3\n177#1:452\n183#1:459\n201#1:471\n181#1:453\n199#1:465\n182#1:460\n200#1:472\n*E\n"})
public final class m {
    private static final androidx.compose.ui.e A(androidx.compose.ui.e eVar, final i0 i0Var, final float f) {
        return androidx.compose.ui.draw.b.b(eVar, new Function1() { // from class: eq.c
            public final Object invoke(Object obj) {
                return m.B(f, i0Var, (j2.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(float f, i0 i0Var, j2.f fVar) {
        float f2;
        Intrinsics.checkNotNullParameter(fVar, "$this$drawBehind");
        float fT1 = fVar.T1(f);
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (fVar.b() & 4294967295L)) - fT1) / 2;
        if (i0Var != null) {
            f2 = 0.0f;
            j2.f.d2(fVar, new y1(i0Var.A(), (DefaultConstructorMarker) null), h2.e.e((((long) Float.floatToRawIntBits(Float.max(fIntBitsToFloat, 0.0f))) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)), h2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fT1)) & 4294967295L)), 0.0f, (j2.g) null, (j0) null, 0, 120, (Object) null);
        } else {
            f2 = 0.0f;
        }
        float f3 = fIntBitsToFloat + fT1;
        float fT2 = fVar.T1(x3.h.h(6));
        j2.f.d2(fVar, a0.a.i(a0.b, CollectionsKt.listOf(new i0[]{i0.m(n3.a.i()), i0.m(i0.b.i())}), f3, f3 + fT2, 0, 8, (Object) null), h2.e.e((((long) Float.floatToRawIntBits(f3)) & 4294967295L) | (Float.floatToRawIntBits(f2) << 32)), h2.k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fT2)) & 4294967295L)), 0.0f, (j2.g) null, (j0) null, 0, 120, (Object) null);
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
    public static final void m(@Nullable androidx.compose.ui.e eVar, @NotNull final CustomAccordionModel customAccordionModel, @Nullable Function2<? super CustomAccordionModel, ? super Boolean, Unit> function2, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function3, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        boolean z;
        final Function2<? super CustomAccordionModel, ? super Boolean, Unit> function4;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        final Function2<? super CustomAccordionModel, ? super Boolean, Unit> function5;
        i0.a aVar;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        int i4;
        boolean z2;
        Object objN;
        final b2 b2Var;
        float fH;
        final float fH2;
        Object objN2;
        n1.m.a aVar2;
        final b2 b2Var2;
        final String strA;
        final String strA2;
        androidx.compose.ui.e eVar5;
        boolean z3;
        boolean z4;
        boolean z5;
        Object objN3;
        boolean z6;
        boolean zChanged;
        Object objN4;
        int iHashCode2;
        Function0 function0A2;
        n1.m mVarA2;
        Function2 function2B2;
        Object objN5;
        int i5;
        i0 customDropdownIconTint;
        long jK;
        float f;
        Integer customHeadingIcon;
        Object objN6;
        float f2;
        int i6;
        int iHashCode3;
        Function0 function0A3;
        n1.m mVarA3;
        Function2 function2B3;
        Object objN7;
        Object objN8;
        String subHeadingText;
        androidx.compose.ui.e eVar6;
        Object objN9;
        Object objN10;
        int i7;
        Intrinsics.checkNotNullParameter(customAccordionModel, "model");
        Intrinsics.checkNotNullParameter(function3, "content");
        n1.m mVarA4 = mVar.A(-1269323341);
        int i8 = i2 & 1;
        if (i8 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA4.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA4.changed(customAccordionModel) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                i3 |= mVarA4.P(function2) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (mVarA4.P(function3)) {
                    i7 = 2048;
                } else {
                    i7 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA4.e(z, i3 & 1)) {
                if (i8 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i9 != 0) {
                    objN10 = mVarA4.N();
                    if (objN10 == n1.m.a.a()) {
                        objN10 = new Function2() { // from class: eq.a
                            public final Object invoke(Object obj, Object obj2) {
                                return m.n((CustomAccordionModel) obj, ((Boolean) obj2).booleanValue());
                            }
                        };
                        mVarA4.G(objN10);
                    }
                    function5 = (Function2) objN10;
                } else {
                    function5 = function2;
                }
                if (w.P()) {
                    w.Y(-1269323341, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.accordion.CustomAccordion (CustomAccordion.kt:67)");
                }
                aVar = i0.b;
                androidx.compose.ui.e eVarD = androidx.compose.foundation.h.d(eVar4, aVar.k(), (x1) null, 2, (Object) null);
                androidx.compose.ui.e eVar7 = eVar4;
                androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
                androidx.compose.foundation.layout.j.m mVarK = jVar.k();
                b2.e.a aVar3 = b2.e.a;
                d0 d0VarA = c0.a(mVarK, aVar3.k(), mVarA4, 0);
                iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF = mVarA4.f();
                androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA4, eVarD);
                z2.g.a aVar4 = z2.g.k0;
                function0A = aVar4.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A);
                } else {
                    mVarA4.g();
                }
                mVarA = z4.a(mVarA4);
                z4.b(mVarA, d0VarA, aVar4.e());
                z4.b(mVarA, i0VarF, aVar4.g());
                function2B = aVar4.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar4.f());
                g0 g0Var = g0.a;
                Object[] objArr = new Object[0];
                i4 = i3 & 112;
                if (i4 == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA4.N();
                if (z2 || objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: eq.e
                        public final Object invoke() {
                            return m.o(customAccordionModel);
                        }
                    };
                    mVarA4.G(objN);
                }
                b2Var = (b2) x1.h.g(objArr, (Function0) objN, mVarA4, 0);
                fH = x3.h.h(56);
                fH2 = x3.h.h(40);
                objN2 = mVarA4.N();
                aVar2 = n1.m.a;
                if (objN2 == aVar2.a()) {
                    objN2 = j4.i(x3.h.e(fH2), (i4) null, 2, (Object) null);
                    mVarA4.G(objN2);
                }
                b2Var2 = (b2) objN2;
                if (((Boolean) b2Var.getValue()).booleanValue()) {
                    mVarA4.s(-155255839);
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_collapse_list, mVarA4, 0);
                    mVarA4.q();
                } else {
                    mVarA4.s(-155253473);
                    strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_expand_list, mVarA4, 0);
                    mVarA4.q();
                }
                if (((Boolean) b2Var.getValue()).booleanValue()) {
                    mVarA4.s(-155249220);
                    strA2 = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_expanded, mVarA4, 0);
                    mVarA4.q();
                } else {
                    mVarA4.s(-155247011);
                    strA2 = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_collapsed, mVarA4, 0);
                    mVarA4.q();
                }
                eVar5 = androidx.compose.ui.e.a;
                androidx.compose.ui.e eVarH = i3.h(i3.b(eVar5, 0.0f, fH, 1, (Object) null), 0.0f, 1, (Object) null);
                boolean zChanged2 = mVarA4.changed(b2Var);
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
                objN3 = mVarA4.N();
                if (z5 || objN3 == aVar2.a()) {
                    objN3 = new Function0() { // from class: eq.f
                        public final Object invoke() {
                            return m.r(b2Var, function5, customAccordionModel);
                        }
                    };
                    mVarA4.G(objN3);
                }
                float f3 = 16;
                androidx.compose.ui.e eVarR = p2.r(A(z.j(eVarH, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null), customAccordionModel.getCustomBackgroundColor(), p(b2Var2)), x3.h.h(f3), 0.0f, x3.h.h(f3), 0.0f, 10, (Object) null);
                if (i4 == 32) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zChanged = z6 | mVarA4.changed(strA2) | mVarA4.changed(strA);
                objN4 = mVarA4.N();
                if (zChanged || objN4 == aVar2.a()) {
                    objN4 = new Function1() { // from class: eq.g
                        public final Object invoke(Object obj) {
                            return m.s(customAccordionModel, strA2, strA, (g3.g0) obj);
                        }
                    };
                    mVarA4.G(objN4);
                }
                androidx.compose.ui.e eVarE2 = u.e(eVarR, true, (Function1) objN4);
                d0 d0VarB = c3.b(jVar.j(), aVar3.i(), mVarA4, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF2 = mVarA4.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA4, eVarE2);
                function0A2 = aVar4.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A2);
                } else {
                    mVarA4.g();
                }
                mVarA2 = z4.a(mVarA4);
                z4.b(mVarA2, d0VarB, aVar4.e());
                z4.b(mVarA2, i0VarF2, aVar4.g());
                function2B2 = aVar4.b();
                if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE3, aVar4.f());
                g3 g3Var = g3.a;
                objN5 = mVarA4.N();
                if (objN5 == aVar2.a()) {
                    objN5 = new Function1() { // from class: eq.h
                        public final Object invoke(Object obj) {
                            return m.t((g3.g0) obj);
                        }
                    };
                    mVarA4.G(objN5);
                }
                androidx.compose.ui.e eVarC = u.c(eVar5, (Function1) objN5);
                if (((Boolean) b2Var.getValue()).booleanValue()) {
                    i5 = 58134;
                } else {
                    i5 = 58126;
                }
                String strValueOf = String.valueOf((char) i5);
                j3.g3 g3VarA = n3.g3.a();
                long jI = x3.w.i(18);
                customDropdownIconTint = customAccordionModel.getCustomDropdownIconTint();
                if (customDropdownIconTint != null) {
                    jK = customDropdownIconTint.A();
                } else {
                    jK = aVar.k();
                }
                Function2<? super CustomAccordionModel, ? super Boolean, Unit> function6 = function5;
                oa.l(strValueOf, eVarC, jK, jI, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarA, mVarA4, 3072, 1572864, 65520);
                f = 12;
                l3.a(i3.r(eVar5, x3.h.h(f)), mVarA4, 6);
                customHeadingIcon = customAccordionModel.getCustomHeadingIcon();
                if (customHeadingIcon == null) {
                    mVarA4.s(1927788651);
                    mVarA4.q();
                    f2 = f;
                    i6 = 6;
                } else {
                    mVarA4.s(1927788652);
                    int iIntValue = customHeadingIcon.intValue();
                    androidx.compose.ui.e eVarR2 = i3.r(eVar5, fH);
                    objN6 = mVarA4.N();
                    if (objN6 == aVar2.a()) {
                        objN6 = new Function1() { // from class: eq.i
                            public final Object invoke(Object obj) {
                                return m.u((g3.g0) obj);
                            }
                        };
                        mVarA4.G(objN6);
                    }
                    androidx.compose.ui.e eVarC2 = u.c(eVarR2, (Function1) objN6);
                    f2 = f;
                    i6 = 6;
                    d1.c(e3.d.c(iIntValue, mVarA4, 0), (String) null, eVarC2, (b2.e) null, (x2.h) null, 0.0f, (j0) null, mVarA4, 48, 120);
                    Unit unit = Unit.INSTANCE;
                    mVarA4.q();
                }
                l3.a(i3.r(eVar5, x3.h.h(f2)), mVarA4, i6);
                androidx.compose.ui.e eVarH2 = i3.h(eVar5, 0.0f, 1, (Object) null);
                d0 d0VarB2 = c3.b(jVar.h(), aVar3.i(), mVarA4, 54);
                iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
                n1.i0 i0VarF3 = mVarA4.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA4, eVarH2);
                function0A3 = aVar4.a();
                if (mVarA4.B() == null) {
                    n1.h.d();
                }
                mVarA4.k();
                if (mVarA4.z()) {
                    mVarA4.T(function0A3);
                } else {
                    mVarA4.g();
                }
                mVarA3 = z4.a(mVarA4);
                z4.b(mVarA3, d0VarB2, aVar4.e());
                z4.b(mVarA3, i0VarF3, aVar4.g());
                function2B3 = aVar4.b();
                if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                    mVarA3.G(Integer.valueOf(iHashCode3));
                    mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
                }
                z4.b(mVarA3, eVarE4, aVar4.f());
                androidx.compose.ui.e eVarD2 = f3.d(g3Var, eVar5, 1.0f, false, 2, (Object) null);
                objN7 = mVarA4.N();
                if (objN7 == aVar2.a()) {
                    objN7 = new Function1() { // from class: eq.j
                        public final Object invoke(Object obj) {
                            return m.v((g3.g0) obj);
                        }
                    };
                    mVarA4.G(objN7);
                }
                androidx.compose.ui.e eVarC3 = u.c(eVarD2, (Function1) objN7);
                String headingText = customAccordionModel.getHeadingText();
                j3.g3 g3VarM = n3.g3.m();
                long jK2 = aVar.k();
                j3.g3 g3VarC = j3.g3.c(n3.g3.m(), 0L, x3.w.i(14), (e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null);
                objN8 = mVarA4.N();
                if (objN8 == aVar2.a()) {
                    objN8 = new Function1() { // from class: eq.k
                        public final Object invoke(Object obj) {
                            return m.w(fH2, b2Var2, ((Integer) obj).intValue());
                        }
                    };
                    mVarA4.G(objN8);
                }
                mq.c.c(eVarC3, headingText, g3VarM, jK2, 2, g3VarC, (Function1) objN8, mVarA4, 1600896, 0);
                mVarA4 = mVarA4;
                subHeadingText = customAccordionModel.getSubHeadingText();
                if (subHeadingText == null) {
                    mVarA4.s(-1827877198);
                    mVarA4.q();
                    eVar6 = eVar5;
                } else {
                    mVarA4.s(-1827877197);
                    androidx.compose.ui.e eVarR3 = p2.r(eVar5, x3.h.h(4), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                    eVar6 = eVar5;
                    objN9 = mVarA4.N();
                    if (objN9 == aVar2.a()) {
                        objN9 = new Function1() { // from class: eq.l
                            public final Object invoke(Object obj) {
                                return m.x((g3.g0) obj);
                            }
                        };
                        mVarA4.G(objN9);
                    }
                    oa.l(subHeadingText, u.c(eVarR3, (Function1) objN9), aVar.k(), 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.e()), 0L, 0, false, 1, 0, (Function1) null, n3.g3.k(), mVarA4, 384, 1575936, 56824);
                    mVarA4 = mVarA4;
                    Unit unit2 = Unit.INSTANCE;
                    mVarA4.q();
                }
                mVarA4.i();
                mVarA4.i();
                if (((Boolean) b2Var.getValue()).booleanValue()) {
                    mVarA4.s(-521485063);
                } else {
                    mVarA4.s(-514525563);
                    l3.a(i3.r(eVar6, x3.h.h(18)), mVarA4, i6);
                }
                mVarA4.q();
                z.d.e(g0Var, ((Boolean) b2Var.getValue()).booleanValue(), (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, (androidx.compose.animation.j) null, (String) null, v.e(-558223103, true, new Function3() { // from class: eq.b
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return m.y(function3, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA4, 54), mVarA4, 1572870, 30);
                mVarA4.i();
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar7;
                function4 = function6;
            } else {
                mVarA4.n();
                function4 = function2;
                eVar3 = eVar2;
            }
            w3VarC = mVarA4.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: eq.d
                    public final Object invoke(Object obj, Object obj2) {
                        return m.z(eVar3, customAccordionModel, function4, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        if ((i & 3072) == 0) {
            if (mVarA4.P(function3)) {
                i7 = 2048;
            } else {
                i7 = Defaults.RESPONSE_BODY_LIMIT;
            }
            i3 |= i7;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA4.e(z, i3 & 1)) {
            if (i8 != 0) {
                eVar4 = androidx.compose.ui.e.a;
            } else {
                eVar4 = eVar2;
            }
            if (i9 != 0) {
                objN10 = mVarA4.N();
                if (objN10 == n1.m.a.a()) {
                    objN10 = new Function2() { // from class: eq.a
                        public final Object invoke(Object obj, Object obj2) {
                            return m.n((CustomAccordionModel) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    mVarA4.G(objN10);
                }
                function5 = (Function2) objN10;
            } else {
                function5 = function2;
            }
            if (w.P()) {
                w.Y(-1269323341, i3, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.accordion.CustomAccordion (CustomAccordion.kt:67)");
            }
            aVar = i0.b;
            androidx.compose.ui.e eVarD3 = androidx.compose.foundation.h.d(eVar4, aVar.k(), (x1) null, 2, (Object) null);
            androidx.compose.ui.e eVar8 = eVar4;
            androidx.compose.foundation.layout.j jVar2 = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK2 = jVar2.k();
            b2.e.a aVar5 = b2.e.a;
            d0 d0VarA2 = c0.a(mVarK2, aVar5.k(), mVarA4, 0);
            iHashCode = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF4 = mVarA4.f();
            androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVarA4, eVarD3);
            z2.g.a aVar6 = z2.g.k0;
            function0A = aVar6.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A);
            } else {
                mVarA4.g();
            }
            mVarA = z4.a(mVarA4);
            z4.b(mVarA, d0VarA2, aVar6.e());
            z4.b(mVarA, i0VarF4, aVar6.g());
            function2B = aVar6.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE5, aVar6.f());
            g0 g0Var2 = g0.a;
            Object[] objArr2 = new Object[0];
            i4 = i3 & 112;
            if (i4 == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA4.N();
            if (z2) {
                objN = new Function0() { // from class: eq.e
                    public final Object invoke() {
                        return m.o(customAccordionModel);
                    }
                };
                mVarA4.G(objN);
            } else {
                objN = new Function0() { // from class: eq.e
                    public final Object invoke() {
                        return m.o(customAccordionModel);
                    }
                };
                mVarA4.G(objN);
            }
            b2Var = (b2) x1.h.g(objArr2, (Function0) objN, mVarA4, 0);
            fH = x3.h.h(56);
            fH2 = x3.h.h(40);
            objN2 = mVarA4.N();
            aVar2 = n1.m.a;
            if (objN2 == aVar2.a()) {
                objN2 = j4.i(x3.h.e(fH2), (i4) null, 2, (Object) null);
                mVarA4.G(objN2);
            }
            b2Var2 = (b2) objN2;
            if (((Boolean) b2Var.getValue()).booleanValue()) {
                mVarA4.s(-155255839);
                strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_collapse_list, mVarA4, 0);
                mVarA4.q();
            } else {
                mVarA4.s(-155253473);
                strA = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_expand_list, mVarA4, 0);
                mVarA4.q();
            }
            if (((Boolean) b2Var.getValue()).booleanValue()) {
                mVarA4.s(-155249220);
                strA2 = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_expanded, mVarA4, 0);
                mVarA4.q();
            } else {
                mVarA4.s(-155247011);
                strA2 = e3.h.a(com.disney.wdpro.fnb.commons.h.mobile_order_home_collapsed, mVarA4, 0);
                mVarA4.q();
            }
            eVar5 = androidx.compose.ui.e.a;
            androidx.compose.ui.e eVarH3 = i3.h(i3.b(eVar5, 0.0f, fH, 1, (Object) null), 0.0f, 1, (Object) null);
            boolean zChanged3 = mVarA4.changed(b2Var);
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
            objN3 = mVarA4.N();
            if (z5) {
                objN3 = new Function0() { // from class: eq.f
                    public final Object invoke() {
                        return m.r(b2Var, function5, customAccordionModel);
                    }
                };
                mVarA4.G(objN3);
            } else {
                objN3 = new Function0() { // from class: eq.f
                    public final Object invoke() {
                        return m.r(b2Var, function5, customAccordionModel);
                    }
                };
                mVarA4.G(objN3);
            }
            float f4 = 16;
            androidx.compose.ui.e eVarR4 = p2.r(A(z.j(eVarH3, false, (String) null, (g3.j) null, (f0.m) null, (Function0) objN3, 15, (Object) null), customAccordionModel.getCustomBackgroundColor(), p(b2Var2)), x3.h.h(f4), 0.0f, x3.h.h(f4), 0.0f, 10, (Object) null);
            if (i4 == 32) {
                z6 = true;
            } else {
                z6 = false;
            }
            zChanged = z6 | mVarA4.changed(strA2) | mVarA4.changed(strA);
            objN4 = mVarA4.N();
            if (zChanged) {
                objN4 = new Function1() { // from class: eq.g
                    public final Object invoke(Object obj) {
                        return m.s(customAccordionModel, strA2, strA, (g3.g0) obj);
                    }
                };
                mVarA4.G(objN4);
            } else {
                objN4 = new Function1() { // from class: eq.g
                    public final Object invoke(Object obj) {
                        return m.s(customAccordionModel, strA2, strA, (g3.g0) obj);
                    }
                };
                mVarA4.G(objN4);
            }
            androidx.compose.ui.e eVarE6 = u.e(eVarR4, true, (Function1) objN4);
            d0 d0VarB3 = c3.b(jVar2.j(), aVar5.i(), mVarA4, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF5 = mVarA4.f();
            androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVarA4, eVarE6);
            function0A2 = aVar6.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A2);
            } else {
                mVarA4.g();
            }
            mVarA2 = z4.a(mVarA4);
            z4.b(mVarA2, d0VarB3, aVar6.e());
            z4.b(mVarA2, i0VarF5, aVar6.g());
            function2B2 = aVar6.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE7, aVar6.f());
            g3 g3Var2 = g3.a;
            objN5 = mVarA4.N();
            if (objN5 == aVar2.a()) {
                objN5 = new Function1() { // from class: eq.h
                    public final Object invoke(Object obj) {
                        return m.t((g3.g0) obj);
                    }
                };
                mVarA4.G(objN5);
            }
            androidx.compose.ui.e eVarC4 = u.c(eVar5, (Function1) objN5);
            if (((Boolean) b2Var.getValue()).booleanValue()) {
                i5 = 58134;
            } else {
                i5 = 58126;
            }
            String strValueOf2 = String.valueOf((char) i5);
            j3.g3 g3VarA2 = n3.g3.a();
            long jI2 = x3.w.i(18);
            customDropdownIconTint = customAccordionModel.getCustomDropdownIconTint();
            if (customDropdownIconTint != null) {
                jK = customDropdownIconTint.A();
            } else {
                jK = aVar.k();
            }
            Function2<? super CustomAccordionModel, ? super Boolean, Unit> function7 = function5;
            oa.l(strValueOf2, eVarC4, jK, jI2, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3VarA2, mVarA4, 3072, 1572864, 65520);
            f = 12;
            l3.a(i3.r(eVar5, x3.h.h(f)), mVarA4, 6);
            customHeadingIcon = customAccordionModel.getCustomHeadingIcon();
            if (customHeadingIcon == null) {
                mVarA4.s(1927788651);
                mVarA4.q();
                f2 = f;
                i6 = 6;
            } else {
                mVarA4.s(1927788652);
                int iIntValue2 = customHeadingIcon.intValue();
                androidx.compose.ui.e eVarR5 = i3.r(eVar5, fH);
                objN6 = mVarA4.N();
                if (objN6 == aVar2.a()) {
                    objN6 = new Function1() { // from class: eq.i
                        public final Object invoke(Object obj) {
                            return m.u((g3.g0) obj);
                        }
                    };
                    mVarA4.G(objN6);
                }
                androidx.compose.ui.e eVarC5 = u.c(eVarR5, (Function1) objN6);
                f2 = f;
                i6 = 6;
                d1.c(e3.d.c(iIntValue2, mVarA4, 0), (String) null, eVarC5, (b2.e) null, (x2.h) null, 0.0f, (j0) null, mVarA4, 48, 120);
                Unit unit3 = Unit.INSTANCE;
                mVarA4.q();
            }
            l3.a(i3.r(eVar5, x3.h.h(f2)), mVarA4, i6);
            androidx.compose.ui.e eVarH4 = i3.h(eVar5, 0.0f, 1, (Object) null);
            d0 d0VarB4 = c3.b(jVar2.h(), aVar5.i(), mVarA4, 54);
            iHashCode3 = Long.hashCode(n1.h.b(mVarA4, 0));
            n1.i0 i0VarF6 = mVarA4.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVarA4, eVarH4);
            function0A3 = aVar6.a();
            if (mVarA4.B() == null) {
                n1.h.d();
            }
            mVarA4.k();
            if (mVarA4.z()) {
                mVarA4.T(function0A3);
            } else {
                mVarA4.g();
            }
            mVarA3 = z4.a(mVarA4);
            z4.b(mVarA3, d0VarB4, aVar6.e());
            z4.b(mVarA3, i0VarF6, aVar6.g());
            function2B3 = aVar6.b();
            if (mVarA3.z()) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            } else {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE8, aVar6.f());
            androidx.compose.ui.e eVarD4 = f3.d(g3Var2, eVar5, 1.0f, false, 2, (Object) null);
            objN7 = mVarA4.N();
            if (objN7 == aVar2.a()) {
                objN7 = new Function1() { // from class: eq.j
                    public final Object invoke(Object obj) {
                        return m.v((g3.g0) obj);
                    }
                };
                mVarA4.G(objN7);
            }
            androidx.compose.ui.e eVarC6 = u.c(eVarD4, (Function1) objN7);
            String headingText2 = customAccordionModel.getHeadingText();
            j3.g3 g3VarM2 = n3.g3.m();
            long jK3 = aVar.k();
            j3.g3 g3VarC2 = j3.g3.c(n3.g3.m(), 0L, x3.w.i(14), (e0) null, (n3.z) null, (n3.a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (q) null, (q3.e) null, 0L, (u3.k) null, (v1) null, (j2.g) null, 0, 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16777213, (Object) null);
            objN8 = mVarA4.N();
            if (objN8 == aVar2.a()) {
                objN8 = new Function1() { // from class: eq.k
                    public final Object invoke(Object obj) {
                        return m.w(fH2, b2Var2, ((Integer) obj).intValue());
                    }
                };
                mVarA4.G(objN8);
            }
            mq.c.c(eVarC6, headingText2, g3VarM2, jK3, 2, g3VarC2, (Function1) objN8, mVarA4, 1600896, 0);
            mVarA4 = mVarA4;
            subHeadingText = customAccordionModel.getSubHeadingText();
            if (subHeadingText == null) {
                mVarA4.s(-1827877198);
                mVarA4.q();
                eVar6 = eVar5;
            } else {
                mVarA4.s(-1827877197);
                androidx.compose.ui.e eVarR6 = p2.r(eVar5, x3.h.h(4), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                eVar6 = eVar5;
                objN9 = mVarA4.N();
                if (objN9 == aVar2.a()) {
                    objN9 = new Function1() { // from class: eq.l
                        public final Object invoke(Object obj) {
                            return m.x((g3.g0) obj);
                        }
                    };
                    mVarA4.G(objN9);
                }
                oa.l(subHeadingText, u.c(eVarR6, (Function1) objN9), aVar.k(), 0L, (n3.z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.e()), 0L, 0, false, 1, 0, (Function1) null, n3.g3.k(), mVarA4, 384, 1575936, 56824);
                mVarA4 = mVarA4;
                Unit unit4 = Unit.INSTANCE;
                mVarA4.q();
            }
            mVarA4.i();
            mVarA4.i();
            if (((Boolean) b2Var.getValue()).booleanValue()) {
                mVarA4.s(-514525563);
                l3.a(i3.r(eVar6, x3.h.h(18)), mVarA4, i6);
            } else {
                mVarA4.s(-521485063);
            }
            mVarA4.q();
            z.d.e(g0Var2, ((Boolean) b2Var.getValue()).booleanValue(), (androidx.compose.ui.e) null, (androidx.compose.animation.h) null, (androidx.compose.animation.j) null, (String) null, v.e(-558223103, true, new Function3() { // from class: eq.b
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return m.y(function3, (z.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA4, 54), mVarA4, 1572870, 30);
            mVarA4.i();
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar8;
            function4 = function7;
        } else {
            mVarA4.n();
            function4 = function2;
            eVar3 = eVar2;
        }
        w3VarC = mVarA4.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: eq.d
                public final Object invoke(Object obj, Object obj2) {
                    return m.z(eVar3, customAccordionModel, function4, function3, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final b2 o(CustomAccordionModel customAccordionModel) {
        return j4.i(Boolean.valueOf(customAccordionModel.getIsExpanded()), (i4) null, 2, (Object) null);
    }

    private static final float p(b2<x3.h> b2Var) {
        return ((x3.h) b2Var.getValue()).o();
    }

    private static final void q(b2<x3.h> b2Var, float f) {
        b2Var.setValue(x3.h.e(f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(b2 b2Var, Function2 function2, CustomAccordionModel customAccordionModel) {
        b2Var.setValue(Boolean.valueOf(!((Boolean) b2Var.getValue()).booleanValue()));
        function2.invoke(customAccordionModel, b2Var.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(CustomAccordionModel customAccordionModel, String str, String str2, g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        g3.d0.f0(g0Var, customAccordionModel.getContentDescription());
        g3.d0.v0(g0Var, str);
        g3.d0.B(g0Var, str2, (Function0) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(float f, b2 b2Var, int i) {
        if (i > 1) {
            f = x3.h.h(50);
        }
        q(b2Var, f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(Function2 function2, z.e eVar, n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(eVar, "$this$AnimatedVisibility");
        if (w.P()) {
            w.Y(-558223103, i, -1, "com.disney.wdpro.fnb.commons.compose.ui.components.accordion.CustomAccordion.<anonymous>.<anonymous> (CustomAccordion.kt:158)");
        }
        l3.a(i3.r(androidx.compose.ui.e.a, x3.h.h(8)), mVar, 6);
        function2.invoke(mVar, 0);
        if (w.P()) {
            w.X();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(androidx.compose.ui.e eVar, CustomAccordionModel customAccordionModel, Function2 function2, Function2 function3, int i, int i2, n1.m mVar, int i3) {
        m(eVar, customAccordionModel, function2, function3, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
