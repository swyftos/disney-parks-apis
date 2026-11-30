package com.disney.hkdluilib.view.column;

import android.content.Context;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.m;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import bb.t;
import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.view.AsyncImageExKt;
import com.disney.hkdluilib.view.column.ItemStatusRowKt;
import d3.f0;
import d3.u;
import g1.af;
import g1.k7;
import g3.z2;
import j70.f;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.k;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o0.i3;
import r3.j;
import u2.d0;
import u3.h;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\b¨\u0006\t"}, d2 = {"ItemStatusRow", "", "modifier", "Landroidx/compose/ui/Modifier;", "model", "Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/column/ItemStatusRowDisplayModel;Landroidx/compose/runtime/Composer;II)V", "PreviewItemStatusRow", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItemStatusRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemStatusRow.kt\ncom/disney/hkdluilib/view/column/ItemStatusRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,195:1\n113#2:196\n113#2:240\n113#2:241\n113#2:279\n113#2:280\n113#2:323\n113#2:357\n113#2:365\n113#2:408\n113#2:467\n1282#3,6:197\n1282#3,6:317\n1282#3,6:358\n1282#3,6:402\n1282#3,6:447\n1282#3,6:453\n1282#3,6:468\n70#4:203\n67#4,9:204\n70#4:242\n67#4,9:243\n70#4:474\n68#4,8:475\n77#4:513\n77#4:525\n77#4:529\n80#5,6:213\n87#5,3:228\n90#5,2:237\n80#5,6:252\n87#5,3:267\n90#5,2:276\n80#5,6:290\n87#5,3:305\n90#5,2:314\n80#5,6:330\n87#5,3:345\n90#5,2:354\n80#5,6:375\n87#5,3:390\n90#5,2:399\n80#5,6:420\n87#5,3:435\n90#5,2:444\n94#5:461\n94#5:465\n80#5,6:483\n87#5,3:498\n90#5,2:507\n94#5:512\n94#5:516\n94#5:520\n94#5:524\n94#5:528\n391#6,9:219\n400#6:239\n391#6,9:258\n400#6:278\n391#6,9:296\n400#6:316\n391#6,9:336\n400#6:356\n391#6,9:381\n400#6:401\n391#6,9:426\n400#6:446\n401#6,2:459\n401#6,2:463\n391#6,9:489\n400#6,3:509\n401#6,2:514\n401#6,2:518\n401#6,2:522\n401#6,2:526\n4360#7,6:231\n4360#7,6:270\n4360#7,6:308\n4360#7,6:348\n4360#7,6:393\n4360#7,6:438\n4360#7,6:501\n87#8:281\n85#8,8:282\n87#8:366\n85#8,8:367\n94#8:466\n94#8:521\n99#9,6:324\n99#9:409\n95#9,10:410\n106#9:462\n106#9:517\n75#10:364\n*S KotlinDebug\n*F\n+ 1 ItemStatusRow.kt\ncom/disney/hkdluilib/view/column/ItemStatusRowKt\n*L\n43#1:196\n52#1:240\n54#1:241\n59#1:279\n61#1:280\n81#1:323\n88#1:357\n105#1:365\n126#1:408\n162#1:467\n44#1:197,6\n65#1:317,6\n89#1:358,6\n110#1:402,6\n134#1:447,6\n144#1:453,6\n163#1:468,6\n40#1:203\n40#1:204,9\n48#1:242\n48#1:243,9\n160#1:474\n160#1:475,8\n160#1:513\n48#1:525\n40#1:529\n40#1:213,6\n40#1:228,3\n40#1:237,2\n48#1:252,6\n48#1:267,3\n48#1:276,2\n57#1:290,6\n57#1:305,3\n57#1:314,2\n77#1:330,6\n77#1:345,3\n77#1:354,2\n101#1:375,6\n101#1:390,3\n101#1:399,2\n123#1:420,6\n123#1:435,3\n123#1:444,2\n123#1:461\n101#1:465\n160#1:483,6\n160#1:498,3\n160#1:507,2\n160#1:512\n77#1:516\n57#1:520\n48#1:524\n40#1:528\n40#1:219,9\n40#1:239\n48#1:258,9\n48#1:278\n57#1:296,9\n57#1:316\n77#1:336,9\n77#1:356\n101#1:381,9\n101#1:401\n123#1:426,9\n123#1:446\n123#1:459,2\n101#1:463,2\n160#1:489,9\n160#1:509,3\n77#1:514,2\n57#1:518,2\n48#1:522,2\n40#1:526,2\n40#1:231,6\n48#1:270,6\n57#1:308,6\n77#1:348,6\n101#1:393,6\n123#1:438,6\n160#1:501,6\n57#1:281\n57#1:282,8\n101#1:366\n101#1:367,8\n101#1:466\n57#1:521\n77#1:324,6\n123#1:409\n123#1:410,10\n123#1:462\n77#1:517\n93#1:364\n*E\n"})
public final class ItemStatusRowKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void ItemStatusRow(Modifier modifier, final ItemStatusRowDisplayModel itemStatusRowDisplayModel, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        int i4;
        Modifier modifier3;
        Modifier modifier4;
        int i5;
        i iVar;
        float f;
        Object obj;
        int i6;
        int i7;
        int i8;
        Modifier modifier5;
        int i9;
        int i10;
        Modifier modifier6;
        final ItemStatusRowDisplayModel itemStatusRowDisplayModel2;
        Intrinsics.checkNotNullParameter(itemStatusRowDisplayModel, "model");
        Composer composerD = composer.D(1349271609);
        int i11 = i2 & 1;
        if (i11 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = i | (composerD.changed(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerD.changed(itemStatusRowDisplayModel) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            Modifier modifier7 = i11 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(1349271609, i3, -1, "com.disney.hkdluilib.view.column.ItemStatusRow (ItemStatusRow.kt:38)");
            }
            float f2 = 16;
            Modifier modifierO = o2.o(g3.h(modifier7, 0.0f, 1, (Object) null), h.h(f2), h.h(6));
            int i12 = i3 & 112;
            Object[] objArr = i12 == 32;
            Object objO = composerD.O();
            if (objArr != false || objO == Composer.a.a()) {
                objO = new Function1() { // from class: am.a
                    public final Object invoke(Object obj2) {
                        return ItemStatusRowKt.ItemStatusRow$lambda$0$0(itemStatusRowDisplayModel, (f0) obj2);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = u.f(modifierO, false, (Function1) objO, 1, (Object) null);
            e.a aVar = e.a;
            d0 d0VarI = p.i(aVar.o(), false);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierF);
            w2.g.a aVar2 = w2.g.y0;
            Function0 function0A = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            v vVar = v.a;
            Modifier modifier8 = Modifier.a;
            float f3 = 8;
            Modifier modifierH = m.h(g3.h(modifier8, 0.0f, 1, (Object) null), h.h(1), a.a(itemStatusRowDisplayModel.getContainerBorderColorResId(), composerD, 0), n0.h.d(h.h(f3)));
            d0 d0VarI2 = p.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierH);
            Function0 function0A2 = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarI2, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            float f4 = 12;
            float f5 = 4;
            Modifier modifierQ = o2.q(modifier8, h.h(f4), h.h(f4), h.h(f5), h.h(f4));
            i iVar2 = i.a;
            d0 d0VarA = b0.a(iVar2.r(h.h(f4)), aVar.k(), composerD, 6);
            int iHashCode3 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = c.e(composerD, modifierQ);
            Function0 function0A3 = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarA, aVar2.e());
            q3.b(composerA3, c0VarI3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar2.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
            String title = itemStatusRowDisplayModel.getTitle();
            if (title == null || !(!StringsKt.isBlank(title))) {
                i4 = 1;
                modifier3 = modifier7;
                modifier4 = modifier8;
                i5 = i12;
                iVar = iVar2;
                f = f5;
                obj = null;
                i6 = 18;
                i7 = 16;
                composerD.v(326697675);
            } else {
                composerD.v(329089139);
                boolean z = i12 == 32;
                Object objO2 = composerD.O();
                if (z || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: am.b
                        public final Object invoke(Object obj2) {
                            return ItemStatusRowKt.ItemStatusRow$lambda$1$0$0$0$0(itemStatusRowDisplayModel, (f0) obj2);
                        }
                    };
                    composerD.I(objO2);
                }
                modifier3 = modifier7;
                i6 = 18;
                f = f5;
                i4 = 1;
                obj = null;
                iVar = iVar2;
                i5 = i12;
                modifier4 = modifier8;
                i7 = 16;
                af.g(itemStatusRowDisplayModel.getTitle(), u.f(modifier8, false, (Function1) objO2, 1, (Object) null), a.a(j70.c.hyperion_blue_600, composerD, 0), (i3) null, w.f(14), (y) null, k3.d0.b.c(), k3.m.b(new k[]{s.b(f.inspiretwdc_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 259880);
                composerD = composerD;
            }
            composerD.t();
            Modifier modifierH2 = g3.h(modifier4, 0.0f, i4, obj);
            d0 d0VarB = b3.b(iVar.r(h.h(f2)), aVar.l(), composerD, 54);
            int iHashCode4 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = c.e(composerD, modifierH2);
            Function0 function0A4 = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A4);
            } else {
                composerD.j();
            }
            Composer composerA4 = q3.a(composerD);
            q3.b(composerA4, d0VarB, aVar2.e());
            q3.b(composerA4, c0VarI4, aVar2.g());
            Function2 function2B4 = aVar2.b();
            if (composerA4.C() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iHashCode4))) {
                composerA4.I(Integer.valueOf(iHashCode4));
                composerA4.e(Integer.valueOf(iHashCode4), function2B4);
            }
            q3.b(composerA4, modifierE4, aVar2.f());
            f3 f3Var = f3.a;
            String thumbnailUrl = itemStatusRowDisplayModel.getThumbnailUrl();
            if (thumbnailUrl == null || ((StringsKt.isBlank(thumbnailUrl) ? 1 : 0) ^ i4) != i4) {
                i8 = i5;
                composerD.v(137561519);
            } else {
                composerD.v(140936086);
                Modifier modifierA = c2.e.a(g3.r(modifier4, itemStatusRowDisplayModel.m94getThumbnailImageSizeDpD9Ej5fM()), n0.h.d(h.h(f3)));
                int i13 = i5;
                int i14 = i13 == 32 ? i4 : 0;
                Object objO3 = composerD.O();
                if (i14 != 0 || objO3 == Composer.a.a()) {
                    itemStatusRowDisplayModel2 = itemStatusRowDisplayModel;
                    objO3 = new Function1() { // from class: am.c
                        public final Object invoke(Object obj2) {
                            return ItemStatusRowKt.ItemStatusRow$lambda$1$0$0$1$0$0(itemStatusRowDisplayModel2, (f0) obj2);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    itemStatusRowDisplayModel2 = itemStatusRowDisplayModel;
                }
                Composer composer2 = composerD;
                i8 = i13;
                t.a(AsyncImageExKt.getImageRequestFromCache((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), itemStatusRowDisplayModel2.getThumbnailUrl()).a(), (String) null, u.f(modifierA, false, (Function1) objO3, i4, obj), (Function1) null, (Function1) null, (e) null, u2.h.a.a(), 0.0f, (j0) null, 0, false, composer2, 1572912, 0, 1976);
                composerD = composer2;
            }
            composerD.t();
            Modifier modifier9 = modifier4;
            Modifier modifierC = e3.c(f3Var, modifier9, 1.0f, false, 2, (Object) null);
            d0 d0VarA2 = b0.a(iVar.r(h.h(f)), aVar.k(), composerD, 6);
            int iHashCode5 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI5 = composerD.i();
            Modifier modifierE5 = c.e(composerD, modifierC);
            Function0 function0A5 = aVar2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A5);
            } else {
                composerD.j();
            }
            Composer composerA5 = q3.a(composerD);
            q3.b(composerA5, d0VarA2, aVar2.e());
            q3.b(composerA5, c0VarI5, aVar2.g());
            Function2 function2B5 = aVar2.b();
            if (composerA5.C() || !Intrinsics.areEqual(composerA5.O(), Integer.valueOf(iHashCode5))) {
                composerA5.I(Integer.valueOf(iHashCode5));
                composerA5.e(Integer.valueOf(iHashCode5), function2B5);
            }
            q3.b(composerA5, modifierE5, aVar2.f());
            String subtitle = itemStatusRowDisplayModel.getSubtitle();
            if (subtitle == null || ((StringsKt.isBlank(subtitle) ? 1 : 0) ^ i4) != i4) {
                modifier5 = modifier9;
                i9 = 642771365;
                i10 = i8;
                composerD.v(642771365);
            } else {
                composerD.v(647225197);
                i10 = i8;
                int i15 = i10 == 32 ? i4 : 0;
                Object objO4 = composerD.O();
                if (i15 != 0 || objO4 == Composer.a.a()) {
                    objO4 = new Function1() { // from class: am.d
                        public final Object invoke(Object obj2) {
                            return ItemStatusRowKt.ItemStatusRow$lambda$1$0$0$1$1$0$0(itemStatusRowDisplayModel, (f0) obj2);
                        }
                    };
                    composerD.I(objO4);
                }
                Modifier modifierF2 = u.f(modifier9, false, (Function1) objO4, i4, (Object) null);
                String subtitle2 = itemStatusRowDisplayModel.getSubtitle();
                long jF = w.f(i7);
                k[] kVarArr = new k[i4];
                kVarArr[0] = s.b(f.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null);
                Composer composer3 = composerD;
                i9 = 642771365;
                modifier5 = modifier9;
                af.g(subtitle2, modifierF2, a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, jF, (y) null, k3.d0.b.c(), k3.m.b(kVarArr), 0L, (r3.k) null, (j) null, w.f(24), 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1597440, 48, 259880);
                composerD = composer3;
            }
            composerD.t();
            String description1 = itemStatusRowDisplayModel.getDescription1();
            if (description1 == null || (!StringsKt.isBlank(description1) ? 1 : 0) != i4) {
                modifier6 = modifier5;
                composerD.v(i9);
            } else {
                composerD.v(648113068);
                d0 d0VarB2 = b3.b(iVar.r(h.h(f3)), aVar.i(), composerD, 54);
                int iHashCode6 = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI6 = composerD.i();
                Modifier modifier10 = modifier5;
                Modifier modifierE6 = c.e(composerD, modifier10);
                Function0 function0A6 = aVar2.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A6);
                } else {
                    composerD.j();
                }
                Composer composerA6 = q3.a(composerD);
                q3.b(composerA6, d0VarB2, aVar2.e());
                q3.b(composerA6, c0VarI6, aVar2.g());
                Function2 function2B6 = aVar2.b();
                if (composerA6.C() || !Intrinsics.areEqual(composerA6.O(), Integer.valueOf(iHashCode6))) {
                    composerA6.I(Integer.valueOf(iHashCode6));
                    composerA6.e(Integer.valueOf(iHashCode6), function2B6);
                }
                q3.b(composerA6, modifierE6, aVar2.f());
                Integer description1IconResId = itemStatusRowDisplayModel.getDescription1IconResId();
                if (description1IconResId == null) {
                    composerD.v(-972852666);
                } else {
                    composerD.v(-972852665);
                    i2.d dVarC = b3.d.c(description1IconResId.intValue(), composerD, 0);
                    Modifier modifierR = g3.r(modifier10, itemStatusRowDisplayModel.m93getDescription1IconSizeDpD9Ej5fM());
                    boolean z2 = i10 == 32;
                    Object objO5 = composerD.O();
                    if (z2 || objO5 == Composer.a.a()) {
                        objO5 = new Function1() { // from class: am.e
                            public final Object invoke(Object obj2) {
                                return ItemStatusRowKt.ItemStatusRow$lambda$1$0$0$1$1$1$0$0$0(itemStatusRowDisplayModel, (f0) obj2);
                            }
                        };
                        composerD.I(objO5);
                    }
                    k7.d(dVarC, (String) null, u.f(modifierR, false, (Function1) objO5, 1, (Object) null), a.a(j70.c.hyperion_blue_600, composerD, 0), composerD, 48, 0);
                    Unit unit = Unit.INSTANCE;
                }
                composerD.t();
                boolean z3 = i10 == 32;
                Object objO6 = composerD.O();
                if (z3 || objO6 == Composer.a.a()) {
                    objO6 = new Function1() { // from class: am.f
                        public final Object invoke(Object obj2) {
                            return ItemStatusRowKt.ItemStatusRow$lambda$1$0$0$1$1$1$1$0(itemStatusRowDisplayModel, (f0) obj2);
                        }
                    };
                    composerD.I(objO6);
                }
                Composer composer4 = composerD;
                modifier6 = modifier10;
                af.g(itemStatusRowDisplayModel.getDescription1(), u.f(modifier10, false, (Function1) objO6, 1, (Object) null), a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, w.f(12), (y) null, k3.d0.b.f(), k3.m.b(new k[]{s.b(f.inspiretwdc_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, w.f(i6), 0, false, 0, 0, (Function1) null, (z2) null, composer4, 1597440, 48, 259880);
                composerD = composer4;
                composerD.l();
            }
            composerD.t();
            composerD.l();
            Integer rightAccessoryIconResId = itemStatusRowDisplayModel.getRightAccessoryIconResId();
            if (rightAccessoryIconResId == null) {
                composerD.v(144927676);
            } else {
                composerD.v(144927677);
                int iIntValue = rightAccessoryIconResId.intValue();
                Modifier modifierR2 = g3.r(modifier6, h.h(32));
                boolean z4 = i10 == 32;
                Object objO7 = composerD.O();
                if (z4 || objO7 == Composer.a.a()) {
                    objO7 = new Function1() { // from class: am.g
                        public final Object invoke(Object obj2) {
                            return ItemStatusRowKt.ItemStatusRow$lambda$1$0$0$1$2$0$0(itemStatusRowDisplayModel, (f0) obj2);
                        }
                    };
                    composerD.I(objO7);
                }
                Modifier modifierF3 = u.f(modifierR2, false, (Function1) objO7, 1, (Object) null);
                d0 d0VarI3 = p.i(aVar.e(), false);
                int iHashCode7 = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI7 = composerD.i();
                Modifier modifierE7 = c.e(composerD, modifierF3);
                Function0 function0A7 = aVar2.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A7);
                } else {
                    composerD.j();
                }
                Composer composerA7 = q3.a(composerD);
                q3.b(composerA7, d0VarI3, aVar2.e());
                q3.b(composerA7, c0VarI7, aVar2.g());
                Function2 function2B7 = aVar2.b();
                if (composerA7.C() || !Intrinsics.areEqual(composerA7.O(), Integer.valueOf(iHashCode7))) {
                    composerA7.I(Integer.valueOf(iHashCode7));
                    composerA7.e(Integer.valueOf(iHashCode7), function2B7);
                }
                q3.b(composerA7, modifierE7, aVar2.f());
                k7.d(b3.d.c(iIntValue, composerD, 0), (String) null, (Modifier) null, a.a(j70.c.hyperion_blue_700, composerD, 0), composerD, 48, 4);
                composerD.l();
                Unit unit2 = Unit.INSTANCE;
            }
            composerD.t();
            composerD.l();
            composerD.l();
            composerD.l();
            composerD.l();
            if (d.P()) {
                d.X();
            }
            modifier2 = modifier3;
        } else {
            itemStatusRowDisplayModel = itemStatusRowDisplayModel;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: am.h
                public final Object invoke(Object obj2, Object obj3) {
                    return ItemStatusRowKt.ItemStatusRow$lambda$2(modifier2, itemStatusRowDisplayModel, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemStatusRow$lambda$0$0(ItemStatusRowDisplayModel itemStatusRowDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String containerContentDescription = itemStatusRowDisplayModel.getContainerContentDescription();
        if (containerContentDescription == null) {
            containerContentDescription = "";
        }
        d3.d0.d0(f0Var, containerContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemStatusRow$lambda$1$0$0$0$0(ItemStatusRowDisplayModel itemStatusRowDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String titleContentDescription = itemStatusRowDisplayModel.getTitleContentDescription();
        if (titleContentDescription == null) {
            titleContentDescription = "";
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemStatusRow$lambda$1$0$0$1$0$0(ItemStatusRowDisplayModel itemStatusRowDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String thumbnailUrlContentDescription = itemStatusRowDisplayModel.getThumbnailUrlContentDescription();
        if (thumbnailUrlContentDescription == null) {
            thumbnailUrlContentDescription = "";
        }
        d3.d0.d0(f0Var, thumbnailUrlContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemStatusRow$lambda$1$0$0$1$1$0$0(ItemStatusRowDisplayModel itemStatusRowDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String subtitleContentDescription = itemStatusRowDisplayModel.getSubtitleContentDescription();
        if (subtitleContentDescription == null) {
            subtitleContentDescription = "";
        }
        d3.d0.d0(f0Var, subtitleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemStatusRow$lambda$1$0$0$1$1$1$0$0$0(ItemStatusRowDisplayModel itemStatusRowDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String description1IconContentDescription = itemStatusRowDisplayModel.getDescription1IconContentDescription();
        if (description1IconContentDescription == null) {
            description1IconContentDescription = "";
        }
        d3.d0.d0(f0Var, description1IconContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemStatusRow$lambda$1$0$0$1$1$1$1$0(ItemStatusRowDisplayModel itemStatusRowDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String description1ContentDescription = itemStatusRowDisplayModel.getDescription1ContentDescription();
        if (description1ContentDescription == null) {
            description1ContentDescription = "";
        }
        d3.d0.d0(f0Var, description1ContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemStatusRow$lambda$1$0$0$1$2$0$0(ItemStatusRowDisplayModel itemStatusRowDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String rightAccessoryContentDescription = itemStatusRowDisplayModel.getRightAccessoryContentDescription();
        if (rightAccessoryContentDescription == null) {
            rightAccessoryContentDescription = "";
        }
        d3.d0.d0(f0Var, rightAccessoryContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ItemStatusRow$lambda$2(Modifier modifier, ItemStatusRowDisplayModel itemStatusRowDisplayModel, int i, int i2, Composer composer, int i3) {
        ItemStatusRow(modifier, itemStatusRowDisplayModel, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewItemStatusRow(Composer composer, final int i) {
        Composer composerD = composer.D(1543515646);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(1543515646, i, -1, "com.disney.hkdluilib.view.column.PreviewItemStatusRow (ItemStatusRow.kt:183)");
            }
            ItemStatusRow(null, new ItemStatusRowDisplayModel(HKDLProfileConstants.APIConstants.Cookie.SHOW_HYBRID_NAV_BAR, "Preparing Food", "Golden Crocus Inn", "2025/6/12 3:23PM", null, 0.0f, null, 0.0f, Integer.valueOf(R.drawable.next), 0, null, null, null, null, null, null, null, 130800, null), composerD, 0, 1);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: am.i
                public final Object invoke(Object obj, Object obj2) {
                    return ItemStatusRowKt.PreviewItemStatusRow$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewItemStatusRow$lambda$0(int i, Composer composer, int i2) {
        PreviewItemStatusRow(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
