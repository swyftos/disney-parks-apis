package kotlin;

import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s2;
import androidx.compose.ui.c;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.i;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b3;
import p008n1.i0;
import p008n1.m;
import p008n1.w;
import p008n1.w3;
import p008n1.z4;
import x2.d0;
import x3.h;
import x3.t;
import z2.g;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0083\u0001\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a?\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001aW\u0010#\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010$\u001a{\u00100\u001a\u00020\u0003*\u00020%2\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010(2\b\u0010,\u001a\u0004\u0018\u00010(2\b\u0010-\u001a\u0004\u0018\u00010(2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010.\u001a\u00020\u00122\u0006\u0010/\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\fH\u0002¢\u0006\u0004\b0\u00101\u001aa\u00103\u001a\u00020\u0003*\u00020%2\u0006\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u00122\u0006\u00102\u001a\u00020(2\b\u0010+\u001a\u0004\u0018\u00010(2\b\u0010,\u001a\u0004\u0018\u00010(2\b\u0010-\u001a\u0004\u0018\u00010(2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b3\u00104\"\u001a\u0010:\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u001a\u0010<\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u00107\u001a\u0004\b;\u00109\"\u001a\u0010?\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b>\u00109¨\u0006@"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "textField", "label", "Lkotlin/Function1;", "placeholder", "leading", "trailing", "", "singleLine", "", "animationProgress", "Landroidx/compose/foundation/layout/s2;", "paddingValues", "b", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZFLandroidx/compose/foundation/layout/s2;Ln1/m;I)V", "", "leadingWidth", "trailingWidth", "textFieldWidth", "labelWidth", "placeholderWidth", "Lx3/b;", "constraints", "i", "(IIIIIJ)I", "textFieldHeight", "hasLabel", "labelBaseline", "leadingHeight", "trailingHeight", "placeholderHeight", "density", "h", "(IZIIIIJFLandroidx/compose/foundation/layout/s2;)I", "Landroidx/compose/ui/layout/v$a;", "width", "height", "Landroidx/compose/ui/layout/v;", "textfieldPlaceable", "labelPlaceable", "placeholderPlaceable", "leadingPlaceable", "trailingPlaceable", "labelEndPosition", "textPosition", "k", "(Landroidx/compose/ui/layout/v$a;IILandroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;ZIIFF)V", "textPlaceable", "l", "(Landroidx/compose/ui/layout/v$a;IILandroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;Landroidx/compose/ui/layout/v;ZFLandroidx/compose/foundation/layout/s2;)V", "Lx3/h;", "a", "F", "getFirstBaselineOffset", "()F", "FirstBaselineOffset", "getTextFieldBottomPadding", "TextFieldBottomPadding", "c", "j", "TextFieldTopPadding", "material"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextField.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1114:1\n75#2:1115\n75#2:1124\n75#2:1133\n75#2:1140\n75#2:1149\n75#2:1162\n1282#3,6:1116\n1282#3,6:1125\n1282#3,6:1134\n1282#3,6:1141\n1282#3,6:1150\n1282#3,6:1156\n646#4:1122\n635#4:1123\n646#4:1131\n635#4:1132\n646#4:1147\n635#4:1148\n79#5,6:1163\n86#5,3:1178\n89#5,2:1187\n79#5,6:1199\n86#5,3:1214\n89#5,2:1223\n93#5:1228\n79#5,6:1239\n86#5,3:1254\n89#5,2:1263\n93#5:1268\n79#5,6:1286\n86#5,3:1301\n89#5,2:1310\n93#5:1315\n79#5,6:1327\n86#5,3:1342\n89#5,2:1351\n93#5:1356\n93#5:1360\n347#6,9:1169\n356#6:1189\n347#6,9:1205\n356#6,3:1225\n347#6,9:1245\n356#6,3:1265\n347#6,9:1292\n356#6,3:1312\n347#6,9:1333\n356#6,3:1353\n357#6,2:1358\n4206#7,6:1181\n4206#7,6:1217\n4206#7,6:1257\n4206#7,6:1304\n4206#7,6:1345\n70#8:1190\n68#8,8:1191\n77#8:1229\n70#8:1230\n68#8,8:1231\n77#8:1269\n70#8:1276\n67#8,9:1277\n77#8:1316\n70#8:1317\n67#8,9:1318\n77#8:1357\n52#9:1270\n52#9:1273\n113#10:1271\n152#10:1272\n113#10:1274\n152#10:1275\n113#10:1374\n113#10:1375\n113#10:1376\n61#11:1361\n57#11:1368\n70#12:1362\n53#12,3:1365\n60#12:1369\n53#12,3:1371\n22#13:1363\n22#13:1370\n30#14:1364\n*S KotlinDebug\n*F\n+ 1 TextField.kt\nandroidx/compose/material/TextFieldKt\n*L\n183#1:1115\n330#1:1124\n407#1:1133\n520#1:1140\n597#1:1149\n656#1:1162\n200#1:1116,6\n347#1:1125,6\n418#1:1134,6\n537#1:1141,6\n608#1:1150,6\n653#1:1156,6\n202#1:1122\n202#1:1123\n349#1:1131\n349#1:1132\n539#1:1147\n539#1:1148\n657#1:1163,6\n657#1:1178,3\n657#1:1187,2\n661#1:1199,6\n661#1:1214,3\n661#1:1223,2\n661#1:1228\n669#1:1239,6\n669#1:1254,3\n669#1:1263,2\n669#1:1268\n698#1:1286,6\n698#1:1301,3\n698#1:1310,2\n698#1:1315\n700#1:1327,6\n700#1:1342,3\n700#1:1351,2\n700#1:1356\n657#1:1360\n657#1:1169,9\n657#1:1189\n661#1:1205,9\n661#1:1225,3\n669#1:1245,9\n669#1:1265,3\n698#1:1292,9\n698#1:1312,3\n700#1:1333,9\n700#1:1353,3\n657#1:1358,2\n657#1:1181,6\n661#1:1217,6\n669#1:1257,6\n698#1:1304,6\n700#1:1345,6\n661#1:1190\n661#1:1191,8\n661#1:1229\n669#1:1230\n669#1:1231,8\n669#1:1269\n698#1:1276\n698#1:1277,9\n698#1:1316\n700#1:1317\n700#1:1318,9\n700#1:1357\n683#1:1270\n689#1:1273\n683#1:1271\n683#1:1272\n689#1:1274\n689#1:1275\n1106#1:1374\n1109#1:1375\n1113#1:1376\n1100#1:1361\n1101#1:1368\n1100#1:1362\n1101#1:1365,3\n1101#1:1369\n1101#1:1371,3\n1100#1:1363\n1101#1:1370\n1101#1:1364\n*E\n"})
public final class w9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f10060a = h.h(20);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f10061b = h.h(10);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f10062c = h.h(2);

    public static final void b(@NotNull final e eVar, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable final Function2<? super m, ? super Integer, Unit> function3, @Nullable final Function3<? super e, ? super m, ? super Integer, Unit> function4, @Nullable final Function2<? super m, ? super Integer, Unit> function5, @Nullable final Function2<? super m, ? super Integer, Unit> function6, final boolean z5, final float f6, @NotNull final s2 s2Var, @Nullable m mVar, final int i6) {
        int i7;
        int i8;
        m mVarA = mVar.A(-1595074580);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(function2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function3) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.P(function4) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(function5) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.P(function6) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.t(z5) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= mVarA.u(f6) ? 8388608 : 4194304;
        }
        if ((100663296 & i6) == 0) {
            i7 |= mVarA.changed(s2Var) ? 67108864 : 33554432;
        }
        if (mVarA.e((38347923 & i7) != 38347922, i7 & 1)) {
            if (w.P()) {
                w.Y(-1595074580, i7, -1, "androidx.compose.material.TextFieldLayout (TextField.kt:650)");
            }
            boolean z6 = ((3670016 & i7) == 1048576) | ((29360128 & i7) == 8388608) | ((234881024 & i7) == 67108864);
            Object objN = mVarA.N();
            if (z6 || objN == m.INSTANCE.a()) {
                objN = new ca(z5, f6, s2Var);
                mVarA.G(objN);
            }
            ca caVar = (ca) objN;
            t tVar = (t) mVarA.l(g1.l());
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            e eVarE = c.e(mVarA, eVar);
            g.Companion companion = g.INSTANCE;
            Function0<g> function0A = companion.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, caVar, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            if (function5 != null) {
                mVarA.s(-1444611617);
                e eVarE2 = w3.e(i.b(e.INSTANCE, "Leading"));
                d0 d0VarI = q.i(b2.e.INSTANCE.e(), false);
                int iA2 = p008n1.h.a(mVarA, 0);
                i0 i0VarF2 = mVarA.f();
                e eVarE3 = c.e(mVarA, eVarE2);
                Function0<g> function0A2 = companion.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarI, companion.e());
                z4.b(mVarA3, i0VarF2, companion.g());
                Function2<g, Integer, Unit> function2B2 = companion.b();
                if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                    mVarA3.G(Integer.valueOf(iA2));
                    mVarA3.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA3, eVarE3, companion.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
                function5.invoke(mVarA, Integer.valueOf((i7 >> 12) & 14));
                mVarA.i();
                mVarA.q();
            } else {
                mVarA.s(-1444365601);
                mVarA.q();
            }
            if (function6 != null) {
                mVarA.s(-1444322883);
                e eVarE4 = w3.e(i.b(e.INSTANCE, "Trailing"));
                d0 d0VarI2 = q.i(b2.e.INSTANCE.e(), false);
                int iA3 = p008n1.h.a(mVarA, 0);
                i0 i0VarF3 = mVarA.f();
                e eVarE5 = c.e(mVarA, eVarE4);
                Function0<g> function0A3 = companion.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A3);
                } else {
                    mVarA.g();
                }
                m mVarA4 = z4.a(mVarA);
                z4.b(mVarA4, d0VarI2, companion.e());
                z4.b(mVarA4, i0VarF3, companion.g());
                Function2<g, Integer, Unit> function2B3 = companion.b();
                if (mVarA4.getInserting() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iA3))) {
                    mVarA4.G(Integer.valueOf(iA3));
                    mVarA4.c(Integer.valueOf(iA3), function2B3);
                }
                z4.b(mVarA4, eVarE5, companion.f());
                androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.f3820a;
                function6.invoke(mVarA, Integer.valueOf((i7 >> 15) & 14));
                mVarA.i();
                mVarA.q();
            } else {
                mVarA.s(-1444074945);
                mVarA.q();
            }
            float fK = p2.k(s2Var, tVar);
            float fJ = p2.j(s2Var, tVar);
            e.Companion companion2 = e.INSTANCE;
            if (function5 != null) {
                i8 = 0;
                fK = h.h(RangesKt.coerceAtLeast(h.h(fK - u9.j()), h.h(0)));
            } else {
                i8 = 0;
            }
            float f7 = fK;
            if (function6 != null) {
                fJ = h.h(RangesKt.coerceAtLeast(h.h(fJ - u9.j()), h.h(i8)));
            }
            e eVarR = p2.r(companion2, f7, 0.0f, fJ, 0.0f, 10, null);
            if (function4 != null) {
                mVarA.s(-1443222972);
                function4.invoke(i.b(companion2, "Hint").then(eVarR), mVarA, Integer.valueOf((i7 >> 6) & 112));
                mVarA.q();
            } else {
                mVarA.s(-1443135521);
                mVarA.q();
            }
            if (function3 != null) {
                mVarA.s(-1443101018);
                e eVarThen = i.b(companion2, "Label").then(eVarR);
                d0 d0VarI3 = q.i(b2.e.INSTANCE.o(), false);
                int iA4 = p008n1.h.a(mVarA, 0);
                i0 i0VarF4 = mVarA.f();
                e eVarE6 = c.e(mVarA, eVarThen);
                Function0<g> function0A4 = companion.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A4);
                } else {
                    mVarA.g();
                }
                m mVarA5 = z4.a(mVarA);
                z4.b(mVarA5, d0VarI3, companion.e());
                z4.b(mVarA5, i0VarF4, companion.g());
                Function2<g, Integer, Unit> function2B4 = companion.b();
                if (mVarA5.getInserting() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iA4))) {
                    mVarA5.G(Integer.valueOf(iA4));
                    mVarA5.c(Integer.valueOf(iA4), function2B4);
                }
                z4.b(mVarA5, eVarE6, companion.f());
                androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.f3820a;
                function3.invoke(mVarA, Integer.valueOf((i7 >> 6) & 14));
                mVarA.i();
                mVarA.q();
            } else {
                mVarA.s(-1443015489);
                mVarA.q();
            }
            e eVarThen2 = i.b(companion2, "TextField").then(eVarR);
            d0 d0VarI4 = q.i(b2.e.INSTANCE.o(), true);
            int iA5 = p008n1.h.a(mVarA, 0);
            i0 i0VarF5 = mVarA.f();
            e eVarE7 = c.e(mVarA, eVarThen2);
            Function0<g> function0A5 = companion.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A5);
            } else {
                mVarA.g();
            }
            m mVarA6 = z4.a(mVarA);
            z4.b(mVarA6, d0VarI4, companion.e());
            z4.b(mVarA6, i0VarF5, companion.g());
            Function2<g, Integer, Unit> function2B5 = companion.b();
            if (mVarA6.getInserting() || !Intrinsics.areEqual(mVarA6.N(), Integer.valueOf(iA5))) {
                mVarA6.G(Integer.valueOf(iA5));
                mVarA6.c(Integer.valueOf(iA5), function2B5);
            }
            z4.b(mVarA6, eVarE7, companion.f());
            androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.f3820a;
            function2.invoke(mVarA, Integer.valueOf((i7 >> 3) & 14));
            mVarA.i();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: c1.v9
                public final Object invoke(Object obj, Object obj2) {
                    return w9.c(eVar, function2, function3, function4, function5, function6, z5, f6, s2Var, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c(e eVar, Function2 function2, Function2 function3, Function3 function4, Function2 function5, Function2 function6, boolean z5, float f6, s2 s2Var, int i6, m mVar, int i7) {
        b(eVar, function2, function3, function4, function5, function6, z5, f6, s2Var, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int h(int i6, boolean z5, int i7, int i8, int i9, int i10, long j6, float f6, s2 s2Var) {
        float f7 = f10062c * f6;
        float top = s2Var.getTop() * f6;
        float bottom = s2Var.getBottom() * f6;
        int iMax = Math.max(i6, i10);
        return x3.c.f(j6, Math.max(MathKt.roundToInt(z5 ? i7 + f7 + iMax + bottom : top + iMax + bottom), Math.max(i8, i9)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int i(int i6, int i7, int i8, int i9, int i10, long j6) {
        return x3.c.g(j6, i6 + Math.max(i8, Math.max(i9, i10)) + i7);
    }

    public static final float j() {
        return f10062c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(v.a aVar, int i6, int i7, v vVar, v vVar2, v vVar3, v vVar4, v vVar5, boolean z5, int i8, int i9, float f6, float f7) {
        if (vVar4 != null) {
            v.a.Q(aVar, vVar4, 0, b2.e.INSTANCE.i().a(vVar4.getHeight(), i7), 0.0f, 4, null);
        }
        if (vVar5 != null) {
            v.a.Q(aVar, vVar5, i6 - vVar5.getWidth(), b2.e.INSTANCE.i().a(vVar5.getHeight(), i7), 0.0f, 4, null);
        }
        if (vVar2 != null) {
            int iA = z5 ? b2.e.INSTANCE.i().a(vVar2.getHeight(), i7) : MathKt.roundToInt(u9.l() * f7);
            v.a.Q(aVar, vVar2, u9.n(vVar4), iA - MathKt.roundToInt((iA - i8) * f6), 0.0f, 4, null);
        }
        v.a.Q(aVar, vVar, u9.n(vVar4), i9, 0.0f, 4, null);
        if (vVar3 != null) {
            v.a.Q(aVar, vVar3, u9.n(vVar4), i9, 0.0f, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(v.a aVar, int i6, int i7, v vVar, v vVar2, v vVar3, v vVar4, boolean z5, float f6, s2 s2Var) {
        int iRoundToInt = MathKt.roundToInt(s2Var.getTop() * f6);
        if (vVar3 != null) {
            v.a.Q(aVar, vVar3, 0, b2.e.INSTANCE.i().a(vVar3.getHeight(), i7), 0.0f, 4, null);
        }
        if (vVar4 != null) {
            v.a.Q(aVar, vVar4, i6 - vVar4.getWidth(), b2.e.INSTANCE.i().a(vVar4.getHeight(), i7), 0.0f, 4, null);
        }
        v.a.Q(aVar, vVar, u9.n(vVar3), z5 ? b2.e.INSTANCE.i().a(vVar.getHeight(), i7) : iRoundToInt, 0.0f, 4, null);
        if (vVar2 != null) {
            if (z5) {
                iRoundToInt = b2.e.INSTANCE.i().a(vVar2.getHeight(), i7);
            }
            v.a.Q(aVar, vVar2, u9.n(vVar3), iRoundToInt, 0.0f, 4, null);
        }
    }
}
