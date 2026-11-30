package com.disney.hkdluilib.view.column;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import bb.t;
import com.disney.hkdluilib.R;
import com.disney.hkdluilib.utils.DimensionExtensionsKt;
import com.disney.hkdluilib.view.column.OrderItemRowKt;
import com.disney.hkdluilib.view.styletextview.StyleTextView;
import com.disney.hkdluilib.view.styletextview.StyleTextViewDisplayModel;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.android.gms.vision.barcode.Barcode;
import d3.u;
import g1.af;
import g3.z2;
import j70.f;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.q3;
import k3.k;
import k3.l;
import k3.m;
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
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\u001a\u001f\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001aM\u0010\u0007\u001a\u00020\u00012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0002\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\r\u0010\u0012\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0013¨\u0006\u0014"}, d2 = {"OrderItemRow", "", "modifier", "Landroidx/compose/ui/Modifier;", "model", "Lcom/disney/hkdluilib/view/column/OrderItemRowDisplayModel;", "(Landroidx/compose/ui/Modifier;Lcom/disney/hkdluilib/view/column/OrderItemRowDisplayModel;Landroidx/compose/runtime/Composer;II)V", "OrderItemStyleLabel", "styleLabel", "", "styleImageRes", "", "styleImageWidthRes", "styleImageHeightRes", "styleFontColorRes", "styleLabelContentDescriptionValue", "(Ljava/lang/String;Ljava/lang/Integer;IILjava/lang/Integer;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "OrderItemInfoColumn", "PreviewOrderItemRow", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrderItemRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderItemRow.kt\ncom/disney/hkdluilib/view/column/OrderItemRowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,254:1\n113#2:255\n113#2:293\n113#2:331\n113#2:380\n113#2:434\n113#2:445\n99#3:256\n96#3,9:257\n99#3:336\n96#3,9:337\n106#3:384\n106#3:388\n99#3:395\n96#3,9:396\n106#3:444\n80#4,6:266\n87#4,3:281\n90#4,2:290\n80#4,6:304\n87#4,3:319\n90#4,2:328\n94#4:334\n80#4,6:346\n87#4,3:361\n90#4,2:370\n94#4:383\n94#4:387\n80#4,6:405\n87#4,3:420\n90#4,2:429\n94#4:443\n80#4,6:456\n87#4,3:471\n90#4,2:480\n94#4:505\n391#5,9:272\n400#5:292\n391#5,9:310\n400#5:330\n401#5,2:332\n391#5,9:352\n400#5:372\n401#5,2:381\n401#5,2:385\n391#5,9:411\n400#5:431\n401#5,2:441\n391#5,9:462\n400#5:482\n401#5,2:503\n4360#6,6:284\n4360#6,6:322\n4360#6,6:364\n4360#6,6:423\n4360#6,6:474\n70#7:294\n67#7,9:295\n77#7:335\n75#8:373\n75#8:432\n75#8:433\n75#8:483\n75#8:490\n1282#9,6:374\n1282#9,6:389\n1282#9,6:435\n1282#9,6:484\n1282#9,6:491\n1282#9,6:497\n87#10:446\n84#10,9:447\n94#10:506\n*S KotlinDebug\n*F\n+ 1 OrderItemRow.kt\ncom/disney/hkdluilib/view/column/OrderItemRowKt\n*L\n49#1:255\n53#1:293\n58#1:331\n98#1:380\n134#1:434\n169#1:445\n45#1:256\n45#1:257,9\n73#1:336\n73#1:337,9\n73#1:384\n45#1:388\n120#1:395\n120#1:396,9\n120#1:444\n45#1:266,6\n45#1:281,3\n45#1:290,2\n51#1:304,6\n51#1:319,3\n51#1:328,2\n51#1:334\n73#1:346,6\n73#1:361,3\n73#1:370,2\n73#1:383\n45#1:387\n120#1:405,6\n120#1:420,3\n120#1:429,2\n120#1:443\n167#1:456,6\n167#1:471,3\n167#1:480,2\n167#1:505\n45#1:272,9\n45#1:292\n51#1:310,9\n51#1:330\n51#1:332,2\n73#1:352,9\n73#1:372\n73#1:381,2\n45#1:385,2\n120#1:411,9\n120#1:431\n120#1:441,2\n167#1:462,9\n167#1:482\n167#1:503,2\n45#1:284,6\n51#1:322,6\n73#1:364,6\n120#1:423,6\n167#1:474,6\n51#1:294\n51#1:295,9\n51#1:335\n79#1:373\n128#1:432\n129#1:433\n183#1:483\n201#1:490\n84#1:374,6\n122#1:389,6\n142#1:435,6\n189#1:484,6\n208#1:491,6\n225#1:497,6\n167#1:446\n167#1:447,9\n167#1:506\n*E\n"})
public final class OrderItemRowKt {
    public static final void OrderItemInfoColumn(Modifier modifier, final OrderItemRowDisplayModel orderItemRowDisplayModel, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        final OrderItemRowDisplayModel orderItemRowDisplayModel2;
        int i4;
        Intrinsics.checkNotNullParameter(orderItemRowDisplayModel, "model");
        Composer composerD = composer.D(1329113131);
        int i5 = i2 & 1;
        if (i5 != 0) {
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
            i3 |= composerD.R(orderItemRowDisplayModel) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            Modifier modifier3 = i5 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(1329113131, i3, -1, "com.disney.hkdluilib.view.column.OrderItemInfoColumn (OrderItemRow.kt:165)");
            }
            Modifier modifierR = o2.r(modifier3, 0.0f, 0.0f, h.h(8), 0.0f, 11, (Object) null);
            Modifier modifier4 = modifier3;
            d0 d0VarA = b0.a(i.a.k(), e.a.k(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierR);
            w2.g.a aVar = w2.g.y0;
            Function0 function0A = aVar.a();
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
            q3.b(composerA, d0VarA, aVar.e());
            q3.b(composerA, c0VarI, aVar.g());
            Function2 function2B = aVar.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar.f());
            f0 f0Var = f0.a;
            if (orderItemRowDisplayModel.getStyleLabel() == null || StringsKt.isBlank(orderItemRowDisplayModel.getStyleLabel())) {
                composerD.v(-1005618963);
            } else {
                composerD.v(-999353150);
                OrderItemStyleLabel(orderItemRowDisplayModel.getStyleLabel().toString(), orderItemRowDisplayModel.getStyleImageRes(), orderItemRowDisplayModel.getStyleImageWidthRes(), orderItemRowDisplayModel.getStyleImageHeightRes(), orderItemRowDisplayModel.getStyleFontColorRes(), orderItemRowDisplayModel.getStyleLabelContentDescriptionValue(), composerD, 0, 0);
                composerD = composerD;
            }
            composerD.t();
            int i6 = j70.d.font_size_16;
            Resources resources = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            long jConvertDimensionResToSp = DimensionExtensionsKt.convertDimensionResToSp(i6, resources, null, composerD, 0, 2);
            Modifier.a aVar2 = Modifier.a;
            Modifier modifierA = g3.A(g3.h(aVar2, 0.0f, 1, (Object) null), (e.c) null, false, 3, (Object) null);
            boolean zR = composerD.R(orderItemRowDisplayModel);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: am.j
                    public final Object invoke(Object obj) {
                        return OrderItemRowKt.OrderItemInfoColumn$lambda$0$0$0(orderItemRowDisplayModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = u.f(modifierA, false, (Function1) objO, 1, (Object) null);
            String name = orderItemRowDisplayModel.getName();
            l lVarB = m.b(new k[]{s.b(f.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jF = w.f(21);
            long jA = a.a(j70.c.hyperion_slate_900, composerD, 0);
            k3.d0.a aVar3 = k3.d0.b;
            Composer composer2 = composerD;
            af.g(name, modifierF, jA, (i3) null, jConvertDimensionResToSp, (y) null, aVar3.b(), lVarB, 0L, (r3.k) null, (j) null, jF, 0, false, 0, 0, (Function1) null, (z2) null, composer2, 1572864, 48, 259880);
            composerD = composer2;
            int i7 = j70.d.font_size_12;
            Resources resources2 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
            Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
            long jConvertDimensionResToSp2 = DimensionExtensionsKt.convertDimensionResToSp(i7, resources2, null, composerD, 0, 2);
            if (orderItemRowDisplayModel.getDescription1() == null || StringsKt.isBlank(orderItemRowDisplayModel.getDescription1())) {
                i4 = 1;
                composerD.v(-1005618963);
            } else {
                composerD.v(-997905977);
                i4 = 1;
                Modifier modifierA2 = g3.A(g3.h(aVar2, 0.0f, 1, (Object) null), (e.c) null, false, 3, (Object) null);
                boolean zR2 = composerD.R(orderItemRowDisplayModel);
                Object objO2 = composerD.O();
                if (zR2 || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: am.k
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemInfoColumn$lambda$0$1$0(orderItemRowDisplayModel, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                af.g(orderItemRowDisplayModel.getDescription1(), u.f(modifierA2, false, (Function1) objO2, 1, (Object) null), a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, jConvertDimensionResToSp2, (y) null, aVar3.b(), m.b(new k[]{s.b(f.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1572864, 48, 259880);
                composerD = composerD;
            }
            composerD.t();
            if (orderItemRowDisplayModel.getDescription2() == null || StringsKt.isBlank(orderItemRowDisplayModel.getDescription2())) {
                orderItemRowDisplayModel2 = orderItemRowDisplayModel;
                composerD.v(-1005618963);
            } else {
                composerD.v(-997164891);
                Modifier modifierA3 = g3.A(g3.h(aVar2, 0.0f, i4, (Object) null), (e.c) null, false, 3, (Object) null);
                orderItemRowDisplayModel2 = orderItemRowDisplayModel;
                boolean zR3 = composerD.R(orderItemRowDisplayModel2);
                Object objO3 = composerD.O();
                if (zR3 || objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: am.l
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemInfoColumn$lambda$0$2$0(orderItemRowDisplayModel2, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierF2 = u.f(modifierA3, false, (Function1) objO3, i4, (Object) null);
                String description2 = orderItemRowDisplayModel2.getDescription2();
                k[] kVarArr = new k[i4];
                kVarArr[0] = s.b(f.inspiretwdc_light, (k3.d0) null, 0, 0, 14, (Object) null);
                Composer composer3 = composerD;
                af.g(description2, modifierF2, a.a(j70.c.hyperion_cool_gray_700, composerD, 0), (i3) null, jConvertDimensionResToSp2, (y) null, aVar3.f(), m.b(kVarArr), 0L, (r3.k) null, (j) null, w.f(18), 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1572864, 48, 259880);
                composerD = composer3;
            }
            composerD.t();
            composerD.l();
            if (d.P()) {
                d.X();
            }
            modifier2 = modifier4;
        } else {
            orderItemRowDisplayModel2 = orderItemRowDisplayModel;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: am.m
                public final Object invoke(Object obj, Object obj2) {
                    return OrderItemRowKt.OrderItemInfoColumn$lambda$1(modifier2, orderItemRowDisplayModel2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemInfoColumn$lambda$0$0$0(OrderItemRowDisplayModel orderItemRowDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String nameContentDescriptionValue = orderItemRowDisplayModel.getNameContentDescriptionValue();
        if (nameContentDescriptionValue == null) {
            nameContentDescriptionValue = "";
        }
        d3.d0.d0(f0Var, nameContentDescriptionValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemInfoColumn$lambda$0$1$0(OrderItemRowDisplayModel orderItemRowDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String description1ContentDescriptionValue = orderItemRowDisplayModel.getDescription1ContentDescriptionValue();
        if (description1ContentDescriptionValue == null) {
            description1ContentDescriptionValue = "";
        }
        d3.d0.d0(f0Var, description1ContentDescriptionValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemInfoColumn$lambda$0$2$0(OrderItemRowDisplayModel orderItemRowDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String description2ContentDescriptionValue = orderItemRowDisplayModel.getDescription2ContentDescriptionValue();
        if (description2ContentDescriptionValue == null) {
            description2ContentDescriptionValue = "";
        }
        d3.d0.d0(f0Var, description2ContentDescriptionValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemInfoColumn$lambda$1(Modifier modifier, OrderItemRowDisplayModel orderItemRowDisplayModel, int i, int i2, Composer composer, int i3) {
        OrderItemInfoColumn(modifier, orderItemRowDisplayModel, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void OrderItemRow(Modifier modifier, final OrderItemRowDisplayModel orderItemRowDisplayModel, Composer composer, final int i, final int i2) {
        final Modifier modifier2;
        int i3;
        Intrinsics.checkNotNullParameter(orderItemRowDisplayModel, "model");
        Composer composerD = composer.D(1240640635);
        int i4 = i2 & 1;
        if (i4 != 0) {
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
            i3 |= composerD.R(orderItemRowDisplayModel) ? 32 : 16;
        }
        if (composerD.g((i3 & 19) != 18, i3 & 1)) {
            Modifier modifier3 = i4 != 0 ? Modifier.a : modifier2;
            if (d.P()) {
                d.Y(1240640635, i3, -1, "com.disney.hkdluilib.view.column.OrderItemRow (OrderItemRow.kt:43)");
            }
            float f = 8;
            Modifier modifierP = o2.p(g3.A(g3.h(modifier3, 0.0f, 1, (Object) null), (e.c) null, false, 3, (Object) null), 0.0f, h.h(f), 1, (Object) null);
            i iVar = i.a;
            i.e eVarJ = iVar.j();
            e.a aVar = e.a;
            d0 d0VarB = b3.b(eVarJ, aVar.l(), composerD, 0);
            int iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI = composerD.i();
            Modifier modifierE = c.e(composerD, modifierP);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            Modifier.a aVar3 = Modifier.a;
            Modifier modifierR = o2.r(aVar3, 0.0f, 0.0f, h.h(16), 0.0f, 11, (Object) null);
            d0 d0VarI = p.i(aVar.o(), false);
            int iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = c.e(composerD, modifierR);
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
            q3.b(composerA2, d0VarI, aVar2.e());
            q3.b(composerA2, c0VarI2, aVar2.g());
            Function2 function2B2 = aVar2.b();
            if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE2, aVar2.f());
            v vVar = v.a;
            Modifier modifier4 = modifier3;
            t.a(orderItemRowDisplayModel.getThumbnailUrl(), orderItemRowDisplayModel.getThumbnailContentDescriptionValue(), c2.e.a(g3.r(aVar3, orderItemRowDisplayModel.m98getThumbnailImageSizeDpD9Ej5fM()), n0.h.d(h.h(f))), (Function1) null, (Function1) null, (e) null, u2.h.a.a(), 0.0f, (j0) null, 0, false, composerD, 1572864, 0, 1976);
            composerD.l();
            OrderItemInfoColumn(e3.c(f3Var, g3.A(g3.h(modifier4, 0.0f, 1, (Object) null), (e.c) null, false, 3, (Object) null), 1.0f, false, 2, (Object) null), orderItemRowDisplayModel, composerD, i3 & 112, 0);
            Modifier modifierA = g3.A(g3.E(aVar3, aVar.j(), false, 2, (Object) null), (e.c) null, false, 3, (Object) null);
            d0 d0VarB2 = b3.b(iVar.j(), aVar.l(), composerD, 0);
            int iHashCode3 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = c.e(composerD, modifierA);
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
            q3.b(composerA3, d0VarB2, aVar2.e());
            q3.b(composerA3, c0VarI3, aVar2.g());
            Function2 function2B3 = aVar2.b();
            if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                composerA3.I(Integer.valueOf(iHashCode3));
                composerA3.e(Integer.valueOf(iHashCode3), function2B3);
            }
            q3.b(composerA3, modifierE3, aVar2.f());
            int i5 = j70.d.font_size_14;
            Resources resources = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            long jConvertDimensionResToSp = DimensionExtensionsKt.convertDimensionResToSp(i5, resources, null, composerD, 0, 2);
            Modifier modifierC = g3.C(aVar3, (e) null, false, 3, (Object) null);
            boolean zR = composerD.R(orderItemRowDisplayModel);
            Object objO = composerD.O();
            if (zR || objO == Composer.a.a()) {
                objO = new Function1() { // from class: am.o
                    public final Object invoke(Object obj) {
                        return OrderItemRowKt.OrderItemRow$lambda$0$1$0$0(orderItemRowDisplayModel, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = u.f(modifierC, false, (Function1) objO, 1, (Object) null);
            String quantity = orderItemRowDisplayModel.getQuantity();
            j.a aVar4 = j.b;
            int iB = aVar4.b();
            l lVarB = m.b(new k[]{s.b(f.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jA = a.a(j70.c.hyperion_slate_900, composerD, 0);
            k3.d0.a aVar5 = k3.d0.b;
            af.g(quantity, modifierF, jA, (i3) null, jConvertDimensionResToSp, (y) null, aVar5.b(), lVarB, 0L, (r3.k) null, j.h(iB), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1572864, 0, 260904);
            composerD = composerD;
            if (orderItemRowDisplayModel.getPrice() != null) {
                composerD.v(-1956967285);
                af.g(orderItemRowDisplayModel.getPrice(), g3.y(aVar3, h.h(88), 0.0f, 2, (Object) null), a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, jConvertDimensionResToSp, (y) null, aVar5.c(), m.b(new k[]{s.b(f.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, j.h(aVar4.b()), 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1572912, 0, 260904);
                composerD = composerD;
            } else {
                composerD.v(-1960647233);
            }
            composerD.t();
            composerD.l();
            composerD.l();
            if (d.P()) {
                d.X();
            }
            modifier2 = modifier4;
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: am.p
                public final Object invoke(Object obj, Object obj2) {
                    return OrderItemRowKt.OrderItemRow$lambda$1(modifier2, orderItemRowDisplayModel, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemRow$lambda$0$1$0$0(OrderItemRowDisplayModel orderItemRowDisplayModel, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String quantityContentDescriptionValue = orderItemRowDisplayModel.getQuantityContentDescriptionValue();
        if (quantityContentDescriptionValue == null) {
            quantityContentDescriptionValue = "";
        }
        d3.d0.d0(f0Var, quantityContentDescriptionValue);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemRow$lambda$1(Modifier modifier, OrderItemRowDisplayModel orderItemRowDisplayModel, int i, int i2, Composer composer, int i3) {
        OrderItemRow(modifier, orderItemRowDisplayModel, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0172  */
    /* JADX WARN: Code duplicated, block: B:104:0x018b  */
    /* JADX WARN: Code duplicated, block: B:106:0x021a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0234  */
    /* JADX WARN: Code duplicated, block: B:110:0x0236  */
    /* JADX WARN: Code duplicated, block: B:113:0x023b  */
    /* JADX WARN: Code duplicated, block: B:116:0x0243  */
    /* JADX WARN: Code duplicated, block: B:118:0x024b  */
    /* JADX WARN: Code duplicated, block: B:121:0x026b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0275  */
    /* JADX WARN: Code duplicated, block: B:127:0x0282  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:29:0x0053  */
    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0077  */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x0141  */
    /* JADX WARN: Code duplicated, block: B:96:0x0145  */
    /* JADX WARN: Code duplicated, block: B:99:0x0164  */
    public static final void OrderItemStyleLabel(String str, Integer num, final int i, final int i2, Integer num2, String str2, Composer composer, final int i3, final int i4) {
        String str3;
        int i5;
        Integer num3;
        int i6;
        int i7;
        Integer num4;
        int i8;
        int i9;
        final String str4;
        int i10;
        boolean z;
        final String str5;
        final Integer num5;
        final String str6;
        final Integer num6;
        d3 d3VarF;
        final String str7;
        Integer num7;
        Modifier.a aVar;
        boolean z2;
        Object objO;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int i11;
        boolean z3;
        final Integer num8;
        boolean z4;
        int i12;
        Composer composer2;
        int i13;
        boolean z5;
        boolean z6;
        Object objO2;
        int i14;
        int i15;
        Composer composerD = composer.D(-2001805183);
        int i16 = i4 & 1;
        if (i16 != 0) {
            i5 = i3 | 6;
            str3 = str;
        } else if ((i3 & 6) == 0) {
            str3 = str;
            i5 = (composerD.changed(str3) ? 4 : 2) | i3;
        } else {
            str3 = str;
            i5 = i3;
        }
        int i17 = i4 & 2;
        if (i17 == 0) {
            if ((i3 & 48) == 0) {
                num3 = num;
                i5 |= composerD.changed(num3) ? 32 : 16;
            }
            if ((i3 & 384) != 0) {
                if (composerD.z(i)) {
                    i15 = 256;
                } else {
                    i15 = Barcode.ITF;
                }
                i5 |= i15;
            }
            if ((i3 & 3072) == 0) {
                i6 = i2;
                if (composerD.z(i6)) {
                    i14 = Barcode.PDF417;
                } else {
                    i14 = Barcode.UPC_E;
                }
                i5 |= i14;
            } else {
                i6 = i2;
            }
            i7 = i4 & 16;
            if (i7 != 0) {
                if ((i3 & 24576) == 0) {
                    num4 = num2;
                    if (composerD.changed(num4)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i5 |= i8;
                }
                i9 = i4 & 32;
                if (i9 != 0) {
                    i5 |= 196608;
                    str4 = str2;
                } else {
                    str4 = str2;
                    if ((i3 & 196608) == 0) {
                        if (composerD.changed(str4)) {
                            i10 = 131072;
                        } else {
                            i10 = 65536;
                        }
                        i5 |= i10;
                    }
                }
                if ((i5 & 74899) != 74898) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i5 & 1)) {
                    if (i16 != 0) {
                        str7 = null;
                    } else {
                        str7 = str3;
                    }
                    if (i17 != 0) {
                        num7 = null;
                    } else {
                        num7 = num3;
                    }
                    if (i7 != 0) {
                        num4 = null;
                    }
                    if (i9 != 0) {
                        str4 = null;
                    }
                    if (d.P()) {
                        d.Y(-2001805183, i5, -1, "com.disney.hkdluilib.view.column.OrderItemStyleLabel (OrderItemRow.kt:118)");
                    }
                    aVar = Modifier.a;
                    if ((458752 & i5) == 131072) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objO = composerD.O();
                    if (z2 || objO == Composer.a.a()) {
                        objO = new Function1() { // from class: am.q
                            public final Object invoke(Object obj) {
                                return OrderItemRowKt.OrderItemStyleLabel$lambda$0$0(str4, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierF = u.f(aVar, false, (Function1) objO, 1, (Object) null);
                    d0 d0VarB = b3.b(i.a.j(), e.a.i(), composerD, 48);
                    iHashCode = Long.hashCode(g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = c.e(composerD, modifierF);
                    w2.g.a aVar2 = w2.g.y0;
                    function0A = aVar2.a();
                    if (composerD.E() == null) {
                        g.d();
                    }
                    composerD.n();
                    if (composerD.C()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarB, aVar2.e());
                    q3.b(composerA, c0VarI, aVar2.g());
                    function2B = aVar2.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar2.f());
                    f3 f3Var = f3.a;
                    if (num7 != null) {
                        composerD.v(229301488);
                        Resources resources = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                        i11 = i5;
                        float fConvertDimensionResToDp = DimensionExtensionsKt.convertDimensionResToDp(i, resources, Integer.valueOf(j70.d.margin_normal), composerD, (i5 >> 6) & 14, 0);
                        Resources resources2 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                        Modifier modifierR = o2.r(g3.t(aVar, fConvertDimensionResToDp, DimensionExtensionsKt.convertDimensionResToDp(i6, resources2, Integer.valueOf(j70.d.margin_normal), composerD, (i11 >> 9) & 14, 0)), 0.0f, 0.0f, h.h(5), 0.0f, 11, (Object) null);
                        i2.d dVarC = b3.d.c(num7.intValue(), composerD, (i11 >> 3) & 14);
                        z4 = false;
                        composer2 = composerD;
                        i13 = 16384;
                        num8 = num4;
                        z3 = true;
                        i12 = 4;
                        d1.c(dVarC, (String) null, modifierR, (e) null, (u2.h) null, 0.0f, (j0) null, composer2, 48, 120);
                    } else {
                        i11 = i5;
                        z3 = true;
                        num8 = num4;
                        z4 = false;
                        i12 = 4;
                        composer2 = composerD;
                        i13 = 16384;
                        composer2.v(224585861);
                    }
                    composer2.t();
                    if ((i11 & 57344) == i13) {
                        z5 = z3;
                    } else {
                        z5 = z4;
                    }
                    if ((i11 & 14) == i12) {
                        z4 = z3;
                    }
                    z6 = z4 | z5;
                    objO2 = composer2.O();
                    if (z6 || objO2 == Composer.a.a()) {
                        objO2 = new Function1() { // from class: am.r
                            public final Object invoke(Object obj) {
                                return OrderItemRowKt.OrderItemStyleLabel$lambda$1$0$0(num8, str7, (Context) obj);
                            }
                        };
                        composer2.I(objO2);
                    }
                    Function1 function1 = (Function1) objO2;
                    num4 = num8;
                    String str8 = str7;
                    composerD = composer2;
                    androidx.compose.ui.viewinterop.d.a(function1, aVar, (Function1) null, composerD, 48, 4);
                    composerD.l();
                    if (d.P()) {
                        d.X();
                    }
                    str5 = str8;
                    num5 = num7;
                    str6 = str4;
                } else {
                    composerD.r();
                    str5 = str3;
                    num5 = num3;
                    str6 = str4;
                }
                num6 = num4;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: am.s
                        public final Object invoke(Object obj, Object obj2) {
                            return OrderItemRowKt.OrderItemStyleLabel$lambda$2(str5, num5, i, i2, num6, str6, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i5 |= 24576;
            num4 = num2;
            i9 = i4 & 32;
            if (i9 != 0) {
                i5 |= 196608;
                str4 = str2;
            } else {
                str4 = str2;
                if ((i3 & 196608) == 0) {
                    if (composerD.changed(str4)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i5 |= i10;
                }
            }
            if ((i5 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i5 & 1)) {
                if (i16 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i17 != 0) {
                    num7 = null;
                } else {
                    num7 = num3;
                }
                if (i7 != 0) {
                    num4 = null;
                }
                if (i9 != 0) {
                    str4 = null;
                }
                if (d.P()) {
                    d.Y(-2001805183, i5, -1, "com.disney.hkdluilib.view.column.OrderItemStyleLabel (OrderItemRow.kt:118)");
                }
                aVar = Modifier.a;
                if ((458752 & i5) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2) {
                    objO = new Function1() { // from class: am.q
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemStyleLabel$lambda$0$0(str4, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: am.q
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemStyleLabel$lambda$0$0(str4, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF2 = u.f(aVar, false, (Function1) objO, 1, (Object) null);
                d0 d0VarB2 = b3.b(i.a.j(), e.a.i(), composerD, 48);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = c.e(composerD, modifierF2);
                w2.g.a aVar3 = w2.g.y0;
                function0A = aVar3.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB2, aVar3.e());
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
                f3 f3Var2 = f3.a;
                if (num7 != null) {
                    composerD.v(229301488);
                    Resources resources3 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
                    i11 = i5;
                    float fConvertDimensionResToDp2 = DimensionExtensionsKt.convertDimensionResToDp(i, resources3, Integer.valueOf(j70.d.margin_normal), composerD, (i5 >> 6) & 14, 0);
                    Resources resources4 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
                    Modifier modifierR2 = o2.r(g3.t(aVar, fConvertDimensionResToDp2, DimensionExtensionsKt.convertDimensionResToDp(i6, resources4, Integer.valueOf(j70.d.margin_normal), composerD, (i11 >> 9) & 14, 0)), 0.0f, 0.0f, h.h(5), 0.0f, 11, (Object) null);
                    i2.d dVarC2 = b3.d.c(num7.intValue(), composerD, (i11 >> 3) & 14);
                    z4 = false;
                    composer2 = composerD;
                    i13 = 16384;
                    num8 = num4;
                    z3 = true;
                    i12 = 4;
                    d1.c(dVarC2, (String) null, modifierR2, (e) null, (u2.h) null, 0.0f, (j0) null, composer2, 48, 120);
                } else {
                    i11 = i5;
                    z3 = true;
                    num8 = num4;
                    z4 = false;
                    i12 = 4;
                    composer2 = composerD;
                    i13 = 16384;
                    composer2.v(224585861);
                }
                composer2.t();
                if ((i11 & 57344) == i13) {
                    z5 = z3;
                } else {
                    z5 = z4;
                }
                if ((i11 & 14) == i12) {
                    z4 = z3;
                }
                z6 = z4 | z5;
                objO2 = composer2.O();
                if (z6) {
                    objO2 = new Function1() { // from class: am.r
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemStyleLabel$lambda$1$0$0(num8, str7, (Context) obj);
                        }
                    };
                    composer2.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: am.r
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemStyleLabel$lambda$1$0$0(num8, str7, (Context) obj);
                        }
                    };
                    composer2.I(objO2);
                }
                Function1 function2 = (Function1) objO2;
                num4 = num8;
                String str9 = str7;
                composerD = composer2;
                androidx.compose.ui.viewinterop.d.a(function2, aVar, (Function1) null, composerD, 48, 4);
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                str5 = str9;
                num5 = num7;
                str6 = str4;
            } else {
                composerD.r();
                str5 = str3;
                num5 = num3;
                str6 = str4;
            }
            num6 = num4;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: am.s
                    public final Object invoke(Object obj, Object obj2) {
                        return OrderItemRowKt.OrderItemStyleLabel$lambda$2(str5, num5, i, i2, num6, str6, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 48;
        num3 = num;
        if ((i3 & 384) != 0) {
            if (composerD.z(i)) {
                i15 = 256;
            } else {
                i15 = Barcode.ITF;
            }
            i5 |= i15;
        }
        if ((i3 & 3072) == 0) {
            i6 = i2;
            if (composerD.z(i6)) {
                i14 = Barcode.PDF417;
            } else {
                i14 = Barcode.UPC_E;
            }
            i5 |= i14;
        } else {
            i6 = i2;
        }
        i7 = i4 & 16;
        if (i7 != 0) {
            if ((i3 & 24576) == 0) {
                num4 = num2;
                if (composerD.changed(num4)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i5 |= i8;
            }
            i9 = i4 & 32;
            if (i9 != 0) {
                i5 |= 196608;
                str4 = str2;
            } else {
                str4 = str2;
                if ((i3 & 196608) == 0) {
                    if (composerD.changed(str4)) {
                        i10 = 131072;
                    } else {
                        i10 = 65536;
                    }
                    i5 |= i10;
                }
            }
            if ((i5 & 74899) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i5 & 1)) {
                if (i16 != 0) {
                    str7 = null;
                } else {
                    str7 = str3;
                }
                if (i17 != 0) {
                    num7 = null;
                } else {
                    num7 = num3;
                }
                if (i7 != 0) {
                    num4 = null;
                }
                if (i9 != 0) {
                    str4 = null;
                }
                if (d.P()) {
                    d.Y(-2001805183, i5, -1, "com.disney.hkdluilib.view.column.OrderItemStyleLabel (OrderItemRow.kt:118)");
                }
                aVar = Modifier.a;
                if ((458752 & i5) == 131072) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2) {
                    objO = new Function1() { // from class: am.q
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemStyleLabel$lambda$0$0(str4, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                } else {
                    objO = new Function1() { // from class: am.q
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemStyleLabel$lambda$0$0(str4, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF3 = u.f(aVar, false, (Function1) objO, 1, (Object) null);
                d0 d0VarB3 = b3.b(i.a.j(), e.a.i(), composerD, 48);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = c.e(composerD, modifierF3);
                w2.g.a aVar4 = w2.g.y0;
                function0A = aVar4.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB3, aVar4.e());
                q3.b(composerA, c0VarI3, aVar4.g());
                function2B = aVar4.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar4.f());
                f3 f3Var3 = f3.a;
                if (num7 != null) {
                    composerD.v(229301488);
                    Resources resources5 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources5, "getResources(...)");
                    i11 = i5;
                    float fConvertDimensionResToDp3 = DimensionExtensionsKt.convertDimensionResToDp(i, resources5, Integer.valueOf(j70.d.margin_normal), composerD, (i5 >> 6) & 14, 0);
                    Resources resources6 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                    Intrinsics.checkNotNullExpressionValue(resources6, "getResources(...)");
                    Modifier modifierR3 = o2.r(g3.t(aVar, fConvertDimensionResToDp3, DimensionExtensionsKt.convertDimensionResToDp(i6, resources6, Integer.valueOf(j70.d.margin_normal), composerD, (i11 >> 9) & 14, 0)), 0.0f, 0.0f, h.h(5), 0.0f, 11, (Object) null);
                    i2.d dVarC3 = b3.d.c(num7.intValue(), composerD, (i11 >> 3) & 14);
                    z4 = false;
                    composer2 = composerD;
                    i13 = 16384;
                    num8 = num4;
                    z3 = true;
                    i12 = 4;
                    d1.c(dVarC3, (String) null, modifierR3, (e) null, (u2.h) null, 0.0f, (j0) null, composer2, 48, 120);
                } else {
                    i11 = i5;
                    z3 = true;
                    num8 = num4;
                    z4 = false;
                    i12 = 4;
                    composer2 = composerD;
                    i13 = 16384;
                    composer2.v(224585861);
                }
                composer2.t();
                if ((i11 & 57344) == i13) {
                    z5 = z3;
                } else {
                    z5 = z4;
                }
                if ((i11 & 14) == i12) {
                    z4 = z3;
                }
                z6 = z4 | z5;
                objO2 = composer2.O();
                if (z6) {
                    objO2 = new Function1() { // from class: am.r
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemStyleLabel$lambda$1$0$0(num8, str7, (Context) obj);
                        }
                    };
                    composer2.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: am.r
                        public final Object invoke(Object obj) {
                            return OrderItemRowKt.OrderItemStyleLabel$lambda$1$0$0(num8, str7, (Context) obj);
                        }
                    };
                    composer2.I(objO2);
                }
                Function1 function3 = (Function1) objO2;
                num4 = num8;
                String str10 = str7;
                composerD = composer2;
                androidx.compose.ui.viewinterop.d.a(function3, aVar, (Function1) null, composerD, 48, 4);
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                str5 = str10;
                num5 = num7;
                str6 = str4;
            } else {
                composerD.r();
                str5 = str3;
                num5 = num3;
                str6 = str4;
            }
            num6 = num4;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: am.s
                    public final Object invoke(Object obj, Object obj2) {
                        return OrderItemRowKt.OrderItemStyleLabel$lambda$2(str5, num5, i, i2, num6, str6, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i5 |= 24576;
        num4 = num2;
        i9 = i4 & 32;
        if (i9 != 0) {
            i5 |= 196608;
            str4 = str2;
        } else {
            str4 = str2;
            if ((i3 & 196608) == 0) {
                if (composerD.changed(str4)) {
                    i10 = 131072;
                } else {
                    i10 = 65536;
                }
                i5 |= i10;
            }
        }
        if ((i5 & 74899) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i5 & 1)) {
            if (i16 != 0) {
                str7 = null;
            } else {
                str7 = str3;
            }
            if (i17 != 0) {
                num7 = null;
            } else {
                num7 = num3;
            }
            if (i7 != 0) {
                num4 = null;
            }
            if (i9 != 0) {
                str4 = null;
            }
            if (d.P()) {
                d.Y(-2001805183, i5, -1, "com.disney.hkdluilib.view.column.OrderItemStyleLabel (OrderItemRow.kt:118)");
            }
            aVar = Modifier.a;
            if ((458752 & i5) == 131072) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function1() { // from class: am.q
                    public final Object invoke(Object obj) {
                        return OrderItemRowKt.OrderItemStyleLabel$lambda$0$0(str4, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: am.q
                    public final Object invoke(Object obj) {
                        return OrderItemRowKt.OrderItemStyleLabel$lambda$0$0(str4, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF4 = u.f(aVar, false, (Function1) objO, 1, (Object) null);
            d0 d0VarB4 = b3.b(i.a.j(), e.a.i(), composerD, 48);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = c.e(composerD, modifierF4);
            w2.g.a aVar5 = w2.g.y0;
            function0A = aVar5.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB4, aVar5.e());
            q3.b(composerA, c0VarI4, aVar5.g());
            function2B = aVar5.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar5.f());
            f3 f3Var4 = f3.a;
            if (num7 != null) {
                composerD.v(229301488);
                Resources resources7 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                Intrinsics.checkNotNullExpressionValue(resources7, "getResources(...)");
                i11 = i5;
                float fConvertDimensionResToDp4 = DimensionExtensionsKt.convertDimensionResToDp(i, resources7, Integer.valueOf(j70.d.margin_normal), composerD, (i5 >> 6) & 14, 0);
                Resources resources8 = ((Context) composerD.p(AndroidCompositionLocals_androidKt.g())).getResources();
                Intrinsics.checkNotNullExpressionValue(resources8, "getResources(...)");
                Modifier modifierR4 = o2.r(g3.t(aVar, fConvertDimensionResToDp4, DimensionExtensionsKt.convertDimensionResToDp(i6, resources8, Integer.valueOf(j70.d.margin_normal), composerD, (i11 >> 9) & 14, 0)), 0.0f, 0.0f, h.h(5), 0.0f, 11, (Object) null);
                i2.d dVarC4 = b3.d.c(num7.intValue(), composerD, (i11 >> 3) & 14);
                z4 = false;
                composer2 = composerD;
                i13 = 16384;
                num8 = num4;
                z3 = true;
                i12 = 4;
                d1.c(dVarC4, (String) null, modifierR4, (e) null, (u2.h) null, 0.0f, (j0) null, composer2, 48, 120);
            } else {
                i11 = i5;
                z3 = true;
                num8 = num4;
                z4 = false;
                i12 = 4;
                composer2 = composerD;
                i13 = 16384;
                composer2.v(224585861);
            }
            composer2.t();
            if ((i11 & 57344) == i13) {
                z5 = z3;
            } else {
                z5 = z4;
            }
            if ((i11 & 14) == i12) {
                z4 = z3;
            }
            z6 = z4 | z5;
            objO2 = composer2.O();
            if (z6) {
                objO2 = new Function1() { // from class: am.r
                    public final Object invoke(Object obj) {
                        return OrderItemRowKt.OrderItemStyleLabel$lambda$1$0$0(num8, str7, (Context) obj);
                    }
                };
                composer2.I(objO2);
            } else {
                objO2 = new Function1() { // from class: am.r
                    public final Object invoke(Object obj) {
                        return OrderItemRowKt.OrderItemStyleLabel$lambda$1$0$0(num8, str7, (Context) obj);
                    }
                };
                composer2.I(objO2);
            }
            Function1 function4 = (Function1) objO2;
            num4 = num8;
            String str11 = str7;
            composerD = composer2;
            androidx.compose.ui.viewinterop.d.a(function4, aVar, (Function1) null, composerD, 48, 4);
            composerD.l();
            if (d.P()) {
                d.X();
            }
            str5 = str11;
            num5 = num7;
            str6 = str4;
        } else {
            composerD.r();
            str5 = str3;
            num5 = num3;
            str6 = str4;
        }
        num6 = num4;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: am.s
                public final Object invoke(Object obj, Object obj2) {
                    return OrderItemRowKt.OrderItemStyleLabel$lambda$2(str5, num5, i, i2, num6, str6, i3, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemStyleLabel$lambda$0$0(String str, d3.f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (str == null) {
            str = "";
        }
        d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StyleTextView OrderItemStyleLabel$lambda$1$0$0(Integer num, String str, Context context) {
        Intrinsics.checkNotNullParameter(context, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT);
        StyleTextView styleTextView = new StyleTextView(context, null, 0, 6, null);
        styleTextView.bind(num != null ? new StyleTextViewDisplayModel(null, null, str, num.intValue(), 0, 0, 0, 0, null, null, 1011, null) : new StyleTextViewDisplayModel(null, null, str, 0, 0, 0, 0, 0, null, null, 1019, null));
        return styleTextView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrderItemStyleLabel$lambda$2(String str, Integer num, int i, int i2, Integer num2, String str2, int i3, int i4, Composer composer, int i5) {
        OrderItemStyleLabel(str, num, i, i2, num2, str2, composer, k2.a(i3 | 1), i4);
        return Unit.INSTANCE;
    }

    public static final void PreviewOrderItemRow(Composer composer, final int i) {
        Composer composerD = composer.D(6650938);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(6650938, i, -1, "com.disney.hkdluilib.view.column.PreviewOrderItemRow (OrderItemRow.kt:240)");
            }
            OrderItemRow(null, new OrderItemRowDisplayModel("Royal Chicken Roll", "Coke 16oz", "Valid till 2024/10/10", "", 0.0f, "x1", "HK$218.00", Integer.valueOf(R.drawable.discount), 0, 0, "Discount Applicable", Integer.valueOf(R.array.discount_colors), null, null, null, null, null, null, null, 520976, null), composerD, 0, 1);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: am.n
                public final Object invoke(Object obj, Object obj2) {
                    return OrderItemRowKt.PreviewOrderItemRow$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewOrderItemRow$lambda$0(int i, Composer composer, int i2) {
        PreviewOrderItemRow(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
