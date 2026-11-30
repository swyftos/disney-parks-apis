package com.disney.hkdluilib.qrcodecard;

import android.content.Context;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import bb.e;
import bb.t;
import com.disney.hkdluilib.qrcodecard.QRCodeCardKt;
import com.disney.hkdluilib.view.AsyncImageExKt;
import com.disney.wdpro.baidu.clusterutil.clustering.algo.NonHierarchicalDistanceBasedAlgorithm;
import com.google.android.gms.vision.barcode.Barcode;
import d3.f0;
import d3.j;
import d3.u;
import e0.l;
import e0.m;
import g1.af;
import g3.z2;
import j70.c;
import k1.c0;
import k1.d3;
import k1.k2;
import k1.l3;
import k1.o1;
import k1.q3;
import k3.k;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import n0.h;
import o0.i3;
import rb.f;
import u3.w;
import w2.g;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\u001aI\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u001e\u0010\t\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u000f\u0010\f\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f²\u0006\u0010\u0010\u000e\u001a\u0004\u0018\u00010\b8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/disney/hkdluilib/qrcodecard/QRCodeCardDisplayModel;", "qrCodeCardDisplayModel", "Lkotlin/Function0;", "", "onClickCard", "Lkotlin/Function1;", "Lkotlin/Pair;", "Lbb/e$c;", "", "onImageErrorState", "QRCodeCard", "(Lcom/disney/hkdluilib/qrcodecard/QRCodeCardDisplayModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewQRCodeCard", "(Landroidx/compose/runtime/Composer;I)V", "title", "hkdl-ui-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQRCodeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QRCodeCard.kt\ncom/disney/hkdluilib/qrcodecard/QRCodeCardKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 9 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,182:1\n1282#2,6:183\n1282#2,6:193\n1282#2,6:314\n1282#2,6:320\n1282#2,6:332\n1282#2,6:339\n1282#2,6:354\n1282#2,6:360\n1282#2,6:366\n113#3:189\n113#3:190\n113#3:191\n113#3:192\n113#3:236\n113#3:274\n113#3:275\n113#3:276\n113#3:330\n113#3:331\n113#3:338\n113#3:345\n70#4:199\n67#4,9:200\n70#4:277\n68#4,8:278\n77#4:329\n77#4:353\n80#5,6:209\n87#5,3:224\n90#5,2:233\n80#5,6:247\n87#5,3:262\n90#5,2:271\n80#5,6:286\n87#5,3:301\n90#5,2:310\n94#5:328\n94#5:348\n94#5:352\n391#6,9:215\n400#6:235\n391#6,9:253\n400#6:273\n391#6,9:292\n400#6:312\n401#6,2:326\n401#6,2:346\n401#6,2:350\n4360#7,6:227\n4360#7,6:265\n4360#7,6:304\n87#8:237\n84#8,9:238\n94#8:349\n75#9:313\n85#10:372\n117#10,2:373\n*S KotlinDebug\n*F\n+ 1 QRCodeCard.kt\ncom/disney/hkdluilib/qrcodecard/QRCodeCardKt\n*L\n57#1:183,6\n69#1:193,6\n96#1:314,6\n100#1:320,6\n115#1:332,6\n133#1:339,6\n158#1:354,6\n167#1:360,6\n174#1:366,6\n61#1:189\n63#1:190\n65#1:191\n67#1:192\n76#1:236\n79#1:274\n83#1:275\n84#1:276\n108#1:330\n113#1:331\n132#1:338\n147#1:345\n50#1:199\n50#1:200,9\n81#1:277\n81#1:278,8\n81#1:329\n50#1:353\n50#1:209,6\n50#1:224,3\n50#1:233,2\n73#1:247,6\n73#1:262,3\n73#1:271,2\n81#1:286,6\n81#1:301,3\n81#1:310,2\n81#1:328\n73#1:348\n50#1:352\n50#1:215,9\n50#1:235\n73#1:253,9\n73#1:273\n81#1:292,9\n81#1:312\n81#1:326,2\n73#1:346,2\n50#1:350,2\n50#1:227,6\n73#1:265,6\n81#1:304,6\n73#1:237\n73#1:238,9\n73#1:349\n90#1:313\n158#1:372\n158#1:373,2\n*E\n"})
public final class QRCodeCardKt {
    public static final void PreviewQRCodeCard(Composer composer, final int i) {
        Composer composerD = composer.D(-416506857);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-416506857, i, -1, "com.disney.hkdluilib.qrcodecard.PreviewQRCodeCard (QRCodeCard.kt:154)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            final String str = "9e3e3f5b-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e";
            if (objO == aVar.a()) {
                objO = d0.i("9e3e3f5b-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e9e3e3f5b-a65c-4e94-bb4e", (l3) null, 2, (Object) null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            QRCodeCardDisplayModel qRCodeCardDisplayModel = new QRCodeCardDisplayModel("https://placehold.co/200x200.png", false, PreviewQRCodeCard$lambda$1(o1Var), false, "Valid till 2024/7/31", null, null, null, null, 488, null);
            Object objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function0() { // from class: xl.g
                    public final Object invoke() {
                        return QRCodeCardKt.PreviewQRCodeCard$lambda$3$0(str, o1Var);
                    }
                };
                composerD.I(objO2);
            }
            Function0 function0 = (Function0) objO2;
            Object objO3 = composerD.O();
            if (objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: xl.h
                    public final Object invoke(Object obj) {
                        return QRCodeCardKt.PreviewQRCodeCard$lambda$4$0((Pair) obj);
                    }
                };
                composerD.I(objO3);
            }
            QRCodeCard(qRCodeCardDisplayModel, function0, (Function1) objO3, composerD, 432, 0);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: xl.i
                public final Object invoke(Object obj, Object obj2) {
                    return QRCodeCardKt.PreviewQRCodeCard$lambda$5(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String PreviewQRCodeCard$lambda$1(o1<String> o1Var) {
        return (String) o1Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewQRCodeCard$lambda$3$0(String str, o1 o1Var) {
        if (PreviewQRCodeCard$lambda$1(o1Var) != null) {
            str = null;
        }
        o1Var.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewQRCodeCard$lambda$4$0(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewQRCodeCard$lambda$5(int i, Composer composer, int i2) {
        PreviewQRCodeCard(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x030f  */
    /* JADX WARN: Code duplicated, block: B:102:0x0311  */
    /* JADX WARN: Code duplicated, block: B:107:0x0320  */
    /* JADX WARN: Code duplicated, block: B:110:0x0337  */
    /* JADX WARN: Code duplicated, block: B:112:0x033a  */
    /* JADX WARN: Code duplicated, block: B:114:0x033e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0341  */
    /* JADX WARN: Code duplicated, block: B:120:0x0353  */
    /* JADX WARN: Code duplicated, block: B:123:0x0392  */
    /* JADX WARN: Code duplicated, block: B:126:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:129:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:130:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:132:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:133:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:136:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:137:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:142:0x0407  */
    /* JADX WARN: Code duplicated, block: B:146:0x0490  */
    /* JADX WARN: Code duplicated, block: B:148:0x049b  */
    /* JADX WARN: Code duplicated, block: B:150:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:151:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:156:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:160:0x0547  */
    /* JADX WARN: Code duplicated, block: B:162:0x054d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0558  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x0094  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x0125  */
    /* JADX WARN: Code duplicated, block: B:61:0x015a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0166  */
    /* JADX WARN: Code duplicated, block: B:65:0x016a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0197  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:82:0x0220  */
    /* JADX WARN: Code duplicated, block: B:85:0x0244  */
    /* JADX WARN: Code duplicated, block: B:87:0x0291  */
    /* JADX WARN: Code duplicated, block: B:90:0x029d  */
    /* JADX WARN: Code duplicated, block: B:91:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e9  */
    public static final void QRCodeCard(final QRCodeCardDisplayModel qRCodeCardDisplayModel, Function0<Unit> function0, final Function1<? super Pair<? extends e.c, String>, Unit> function1, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function2;
        boolean z;
        Composer composer2;
        final Function0<Unit> function3;
        d3 d3VarF;
        Function0<Unit> function4;
        Modifier modifier;
        Object objO;
        Modifier modifier2;
        Modifier modifier3;
        float f;
        i0.a aVar;
        int i4;
        boolean z2;
        Object objO2;
        y1.e.a aVar2;
        int iHashCode;
        g.a aVar3;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        int i5;
        float f2;
        Modifier modifier4;
        int i6;
        float f3;
        boolean z3;
        Object objO3;
        int i7;
        boolean z4;
        Object objO4;
        int iHashCode3;
        Function0 function0A3;
        Composer composerA3;
        Function2 function2B3;
        boolean z5;
        Object objO5;
        boolean z6;
        boolean z7;
        boolean z8;
        Object objO6;
        int i8;
        Intrinsics.checkNotNullParameter(qRCodeCardDisplayModel, "qrCodeCardDisplayModel");
        Intrinsics.checkNotNullParameter(function1, "onImageErrorState");
        Composer composerD = composer.D(-1393171327);
        if ((i & 6) == 0) {
            i3 = (composerD.changed(qRCodeCardDisplayModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                function2 = function0;
                i3 |= composerD.R(function2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerD.R(function1)) {
                    i8 = 256;
                } else {
                    i8 = Barcode.ITF;
                }
                i3 |= i8;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i9 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
                if (d.P()) {
                    d.Y(-1393171327, i3, -1, "com.disney.hkdluilib.qrcodecard.QRCodeCard (QRCodeCard.kt:48)");
                }
                modifier = Modifier.a;
                if (function4 == null) {
                    composerD.v(-1697748794);
                    composerD.t();
                    modifier2 = null;
                } else {
                    composerD.v(-1697748793);
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = l.a();
                        composerD.I(objO);
                    }
                    Modifier modifierF = z.f(modifier, (m) objO, (e1) null, false, (String) null, (j) null, function4, 28, (Object) null);
                    composerD.t();
                    modifier2 = modifierF;
                }
                if (modifier2 == null) {
                    modifier3 = modifier;
                } else {
                    modifier3 = modifier2;
                }
                float f4 = 32;
                f = 16;
                Modifier modifierN = o2.n(androidx.compose.foundation.m.h(c2.e.a(modifier.then(modifier3), h.d(u3.h.h(f4))), u3.h.h(f), a.a(c.hyperion_slate_800, composerD, 0), h.d(u3.h.h(f4))), u3.h.h(f));
                aVar = i0.b;
                Modifier modifierD = androidx.compose.foundation.h.d(modifierN, aVar.j(), (x1) null, 2, (Object) null);
                i4 = i3 & 14;
                if (i4 == 4) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO2 = composerD.O();
                if (z2 || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: xl.a
                        public final Object invoke(Object obj) {
                            return QRCodeCardKt.QRCodeCard$lambda$1$0(qRCodeCardDisplayModel, (f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF2 = u.f(modifierD, false, (Function1) objO2, 1, (Object) null);
                aVar2 = y1.e.a;
                u2.d0 d0VarI = p.i(aVar2.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF2);
                aVar3 = g.y0;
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
                q3.b(composerA, d0VarI, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                v vVar = v.a;
                y1.e.b bVarG = aVar2.g();
                Modifier modifierP = o2.p(modifier, u3.h.h(f), 0.0f, 2, (Object) null);
                u2.d0 d0VarA = b0.a(i.a.k(), bVarG, composerD, 48);
                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierP);
                function0A2 = aVar3.a();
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
                q3.b(composerA2, d0VarA, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                if (StringsKt.isBlank(qRCodeCardDisplayModel.getQrImageUrl())) {
                    composer2 = composerD;
                    i5 = 6;
                    f2 = f;
                    modifier4 = modifier;
                    i6 = i4;
                    composer2.v(38600421);
                } else {
                    composerD.v(41678442);
                    j3.a(g3.r(modifier, u3.h.h(f)), composerD, 6);
                    Modifier modifierC = androidx.compose.foundation.h.c(g3.r(modifier, u3.h.h(NonHierarchicalDistanceBasedAlgorithm.MAX_DISTANCE_AT_ZOOM)), aVar.j(), h.d(u3.h.h(f)));
                    u2.d0 d0VarI2 = p.i(aVar2.e(), false);
                    iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                    c0 c0VarI3 = composerD.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierC);
                    function0A3 = aVar3.a();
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
                    q3.b(composerA3, d0VarI2, aVar3.e());
                    q3.b(composerA3, c0VarI3, aVar3.g());
                    function2B3 = aVar3.b();
                    if (composerA3.C() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iHashCode3))) {
                        composerA3.I(Integer.valueOf(iHashCode3));
                        composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                    }
                    q3.b(composerA3, modifierE3, aVar3.f());
                    if (qRCodeCardDisplayModel.isQrImageUrlError()) {
                        composer2 = composerD;
                        i5 = 6;
                        f2 = f;
                        modifier4 = modifier;
                        i6 = i4;
                        composer2.v(973258372);
                    } else {
                        composerD.v(976737099);
                        f fVarA = AsyncImageExKt.getImageRequestFromCache((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), qRCodeCardDisplayModel.getQrImageUrl()).a();
                        Modifier modifierF3 = g3.f(modifier, 0.0f, 1, (Object) null);
                        if (i4 == 4) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        objO5 = composerD.O();
                        if (z5 || objO5 == Composer.a.a()) {
                            objO5 = new Function1() { // from class: xl.b
                                public final Object invoke(Object obj) {
                                    return QRCodeCardKt.QRCodeCard$lambda$2$0$0$0$0(qRCodeCardDisplayModel, (f0) obj);
                                }
                            };
                            composerD.I(objO5);
                        }
                        Modifier modifierF4 = u.f(modifierF3, false, (Function1) objO5, 1, (Object) null);
                        if ((i3 & 896) == 256) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i4 == 4) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = z6 | z7;
                        objO6 = composerD.O();
                        if (z8 || objO6 == Composer.a.a()) {
                            objO6 = new Function1() { // from class: xl.c
                                public final Object invoke(Object obj) {
                                    return QRCodeCardKt.QRCodeCard$lambda$2$0$0$1$0(function1, qRCodeCardDisplayModel, (bb.e.c) obj);
                                }
                            };
                            composerD.I(objO6);
                        }
                        f2 = f;
                        i6 = i4;
                        i5 = 6;
                        modifier4 = modifier;
                        t.a(fVarA, (String) null, modifierF4, (Function1) null, (Function1) objO6, (y1.e) null, (u2.h) null, 0.0f, (j0) null, 0, false, composerD, 48, 0, 2024);
                        composer2 = composerD;
                    }
                    composer2.t();
                    composer2.l();
                }
                composer2.t();
                j3.a(g3.r(modifier4, u3.h.h(f2)), composer2, i5);
                if (qRCodeCardDisplayModel.getTitle() == null) {
                    composer2.v(43057600);
                    composer2.t();
                    i7 = 4;
                } else {
                    composer2.v(43057601);
                    Modifier modifierW = g3.w(modifier4, u3.h.h(NonHierarchicalDistanceBasedAlgorithm.MAX_DISTANCE_AT_ZOOM));
                    if (qRCodeCardDisplayModel.isTitleVisible()) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    Modifier modifierA = c2.a.a(modifierW, f3);
                    if (i6 == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objO3 = composer2.O();
                    if (z3 || objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: xl.d
                            public final Object invoke(Object obj) {
                                return QRCodeCardKt.QRCodeCard$lambda$2$0$1$0$0(qRCodeCardDisplayModel, (f0) obj);
                            }
                        };
                        composer2.I(objO3);
                    }
                    Composer composer3 = composer2;
                    i7 = 4;
                    af.g(qRCodeCardDisplayModel.getTitle(), u.f(modifierA, false, (Function1) objO3, 1, (Object) null), a.a(c.hyperion_slate_900, composer2, 0), (i3) null, w.f(14), (y) null, k3.d0.b.f(), k3.m.b(new k[]{s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer3, 1597440, 48, 258856);
                    composer2 = composer3;
                    Unit unit = Unit.INSTANCE;
                    composer2.t();
                }
                if (qRCodeCardDisplayModel.getSubtitle() == null) {
                    composer2.v(43961095);
                } else {
                    composer2.v(43961096);
                    Modifier modifierW2 = g3.w(modifier4, u3.h.h(NonHierarchicalDistanceBasedAlgorithm.MAX_DISTANCE_AT_ZOOM));
                    if (i6 == i7) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objO4 = composer2.O();
                    if (z4 || objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: xl.e
                            public final Object invoke(Object obj) {
                                return QRCodeCardKt.QRCodeCard$lambda$2$0$2$0$0(qRCodeCardDisplayModel, (f0) obj);
                            }
                        };
                        composer2.I(objO4);
                    }
                    Composer composer4 = composer2;
                    af.g(qRCodeCardDisplayModel.getSubtitle(), u.f(modifierW2, false, (Function1) objO4, 1, (Object) null), a.a(c.hyperion_slate_900, composer2, 0), (i3) null, w.f(14), (y) null, k3.d0.b.f(), k3.m.b(new k[]{s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer4, 1597440, 48, 258856);
                    composer2 = composer4;
                    Unit unit2 = Unit.INSTANCE;
                }
                composer2.t();
                j3.a(g3.r(modifier4, u3.h.h(8)), composer2, 6);
                composer2.l();
                composer2.l();
                if (d.P()) {
                    d.X();
                }
                function3 = function4;
            } else {
                composer2 = composerD;
                composer2.r();
                function3 = function2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: xl.f
                    public final Object invoke(Object obj, Object obj2) {
                        return QRCodeCardKt.QRCodeCard$lambda$3(qRCodeCardDisplayModel, function3, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function2 = function0;
        if ((i & 384) == 0) {
            if (composerD.R(function1)) {
                i8 = 256;
            } else {
                i8 = Barcode.ITF;
            }
            i3 |= i8;
        }
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i9 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            if (d.P()) {
                d.Y(-1393171327, i3, -1, "com.disney.hkdluilib.qrcodecard.QRCodeCard (QRCodeCard.kt:48)");
            }
            modifier = Modifier.a;
            if (function4 == null) {
                composerD.v(-1697748794);
                composerD.t();
                modifier2 = null;
            } else {
                composerD.v(-1697748793);
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = l.a();
                    composerD.I(objO);
                }
                Modifier modifierF5 = z.f(modifier, (m) objO, (e1) null, false, (String) null, (j) null, function4, 28, (Object) null);
                composerD.t();
                modifier2 = modifierF5;
            }
            if (modifier2 == null) {
                modifier3 = modifier;
            } else {
                modifier3 = modifier2;
            }
            float f5 = 32;
            f = 16;
            Modifier modifierN2 = o2.n(androidx.compose.foundation.m.h(c2.e.a(modifier.then(modifier3), h.d(u3.h.h(f5))), u3.h.h(f), a.a(c.hyperion_slate_800, composerD, 0), h.d(u3.h.h(f5))), u3.h.h(f));
            aVar = i0.b;
            Modifier modifierD2 = androidx.compose.foundation.h.d(modifierN2, aVar.j(), (x1) null, 2, (Object) null);
            i4 = i3 & 14;
            if (i4 == 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO2 = composerD.O();
            if (z2) {
                objO2 = new Function1() { // from class: xl.a
                    public final Object invoke(Object obj) {
                        return QRCodeCardKt.QRCodeCard$lambda$1$0(qRCodeCardDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: xl.a
                    public final Object invoke(Object obj) {
                        return QRCodeCardKt.QRCodeCard$lambda$1$0(qRCodeCardDisplayModel, (f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF6 = u.f(modifierD2, false, (Function1) objO2, 1, (Object) null);
            aVar2 = y1.e.a;
            u2.d0 d0VarI3 = p.i(aVar2.o(), false);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierF6);
            aVar3 = g.y0;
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
            q3.b(composerA, d0VarI3, aVar3.e());
            q3.b(composerA, c0VarI4, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar3.f());
            v vVar2 = v.a;
            y1.e.b bVarG2 = aVar2.g();
            Modifier modifierP2 = o2.p(modifier, u3.h.h(f), 0.0f, 2, (Object) null);
            u2.d0 d0VarA2 = b0.a(i.a.k(), bVarG2, composerD, 48);
            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
            c0 c0VarI5 = composerD.i();
            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierP2);
            function0A2 = aVar3.a();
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
            q3.b(composerA2, d0VarA2, aVar3.e());
            q3.b(composerA2, c0VarI5, aVar3.g());
            function2B2 = aVar3.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE5, aVar3.f());
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            if (StringsKt.isBlank(qRCodeCardDisplayModel.getQrImageUrl())) {
                composerD.v(41678442);
                j3.a(g3.r(modifier, u3.h.h(f)), composerD, 6);
                Modifier modifierC2 = androidx.compose.foundation.h.c(g3.r(modifier, u3.h.h(NonHierarchicalDistanceBasedAlgorithm.MAX_DISTANCE_AT_ZOOM)), aVar.j(), h.d(u3.h.h(f)));
                u2.d0 d0VarI4 = p.i(aVar2.e(), false);
                iHashCode3 = Long.hashCode(k1.g.b(composerD, 0));
                c0 c0VarI6 = composerD.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierC2);
                function0A3 = aVar3.a();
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
                q3.b(composerA3, d0VarI4, aVar3.e());
                q3.b(composerA3, c0VarI6, aVar3.g());
                function2B3 = aVar3.b();
                if (composerA3.C()) {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                } else {
                    composerA3.I(Integer.valueOf(iHashCode3));
                    composerA3.e(Integer.valueOf(iHashCode3), function2B3);
                }
                q3.b(composerA3, modifierE6, aVar3.f());
                if (qRCodeCardDisplayModel.isQrImageUrlError()) {
                    composerD.v(976737099);
                    f fVarA2 = AsyncImageExKt.getImageRequestFromCache((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), qRCodeCardDisplayModel.getQrImageUrl()).a();
                    Modifier modifierF7 = g3.f(modifier, 0.0f, 1, (Object) null);
                    if (i4 == 4) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    objO5 = composerD.O();
                    if (z5) {
                        objO5 = new Function1() { // from class: xl.b
                            public final Object invoke(Object obj) {
                                return QRCodeCardKt.QRCodeCard$lambda$2$0$0$0$0(qRCodeCardDisplayModel, (f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    } else {
                        objO5 = new Function1() { // from class: xl.b
                            public final Object invoke(Object obj) {
                                return QRCodeCardKt.QRCodeCard$lambda$2$0$0$0$0(qRCodeCardDisplayModel, (f0) obj);
                            }
                        };
                        composerD.I(objO5);
                    }
                    Modifier modifierF8 = u.f(modifierF7, false, (Function1) objO5, 1, (Object) null);
                    if ((i3 & 896) == 256) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (i4 == 4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = z6 | z7;
                    objO6 = composerD.O();
                    if (z8) {
                        objO6 = new Function1() { // from class: xl.c
                            public final Object invoke(Object obj) {
                                return QRCodeCardKt.QRCodeCard$lambda$2$0$0$1$0(function1, qRCodeCardDisplayModel, (bb.e.c) obj);
                            }
                        };
                        composerD.I(objO6);
                    } else {
                        objO6 = new Function1() { // from class: xl.c
                            public final Object invoke(Object obj) {
                                return QRCodeCardKt.QRCodeCard$lambda$2$0$0$1$0(function1, qRCodeCardDisplayModel, (bb.e.c) obj);
                            }
                        };
                        composerD.I(objO6);
                    }
                    f2 = f;
                    i6 = i4;
                    i5 = 6;
                    modifier4 = modifier;
                    t.a(fVarA2, (String) null, modifierF8, (Function1) null, (Function1) objO6, (y1.e) null, (u2.h) null, 0.0f, (j0) null, 0, false, composerD, 48, 0, 2024);
                    composer2 = composerD;
                } else {
                    composer2 = composerD;
                    i5 = 6;
                    f2 = f;
                    modifier4 = modifier;
                    i6 = i4;
                    composer2.v(973258372);
                }
                composer2.t();
                composer2.l();
            } else {
                composer2 = composerD;
                i5 = 6;
                f2 = f;
                modifier4 = modifier;
                i6 = i4;
                composer2.v(38600421);
            }
            composer2.t();
            j3.a(g3.r(modifier4, u3.h.h(f2)), composer2, i5);
            if (qRCodeCardDisplayModel.getTitle() == null) {
                composer2.v(43057600);
                composer2.t();
                i7 = 4;
            } else {
                composer2.v(43057601);
                Modifier modifierW3 = g3.w(modifier4, u3.h.h(NonHierarchicalDistanceBasedAlgorithm.MAX_DISTANCE_AT_ZOOM));
                if (qRCodeCardDisplayModel.isTitleVisible()) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                Modifier modifierA2 = c2.a.a(modifierW3, f3);
                if (i6 == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO3 = composer2.O();
                if (z3) {
                    objO3 = new Function1() { // from class: xl.d
                        public final Object invoke(Object obj) {
                            return QRCodeCardKt.QRCodeCard$lambda$2$0$1$0$0(qRCodeCardDisplayModel, (f0) obj);
                        }
                    };
                    composer2.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: xl.d
                        public final Object invoke(Object obj) {
                            return QRCodeCardKt.QRCodeCard$lambda$2$0$1$0$0(qRCodeCardDisplayModel, (f0) obj);
                        }
                    };
                    composer2.I(objO3);
                }
                Composer composer5 = composer2;
                i7 = 4;
                af.g(qRCodeCardDisplayModel.getTitle(), u.f(modifierA2, false, (Function1) objO3, 1, (Object) null), a.a(c.hyperion_slate_900, composer2, 0), (i3) null, w.f(14), (y) null, k3.d0.b.f(), k3.m.b(new k[]{s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer5, 1597440, 48, 258856);
                composer2 = composer5;
                Unit unit3 = Unit.INSTANCE;
                composer2.t();
            }
            if (qRCodeCardDisplayModel.getSubtitle() == null) {
                composer2.v(43961095);
            } else {
                composer2.v(43961096);
                Modifier modifierW4 = g3.w(modifier4, u3.h.h(NonHierarchicalDistanceBasedAlgorithm.MAX_DISTANCE_AT_ZOOM));
                if (i6 == i7) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                objO4 = composer2.O();
                if (z4) {
                    objO4 = new Function1() { // from class: xl.e
                        public final Object invoke(Object obj) {
                            return QRCodeCardKt.QRCodeCard$lambda$2$0$2$0$0(qRCodeCardDisplayModel, (f0) obj);
                        }
                    };
                    composer2.I(objO4);
                } else {
                    objO4 = new Function1() { // from class: xl.e
                        public final Object invoke(Object obj) {
                            return QRCodeCardKt.QRCodeCard$lambda$2$0$2$0$0(qRCodeCardDisplayModel, (f0) obj);
                        }
                    };
                    composer2.I(objO4);
                }
                Composer composer6 = composer2;
                af.g(qRCodeCardDisplayModel.getSubtitle(), u.f(modifierW4, false, (Function1) objO4, 1, (Object) null), a.a(c.hyperion_slate_900, composer2, 0), (i3) null, w.f(14), (y) null, k3.d0.b.f(), k3.m.b(new k[]{s.b(j70.f.twdc_font_medium, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(r3.j.b.a()), w.f(21), 0, false, 0, 0, (Function1) null, (z2) null, composer6, 1597440, 48, 258856);
                composer2 = composer6;
                Unit unit4 = Unit.INSTANCE;
            }
            composer2.t();
            j3.a(g3.r(modifier4, u3.h.h(8)), composer2, 6);
            composer2.l();
            composer2.l();
            if (d.P()) {
                d.X();
            }
            function3 = function4;
        } else {
            composer2 = composerD;
            composer2.r();
            function3 = function2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: xl.f
                public final Object invoke(Object obj, Object obj2) {
                    return QRCodeCardKt.QRCodeCard$lambda$3(qRCodeCardDisplayModel, function3, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QRCodeCard$lambda$1$0(QRCodeCardDisplayModel qRCodeCardDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String containerContentDescription = qRCodeCardDisplayModel.getContainerContentDescription();
        if (containerContentDescription == null) {
            containerContentDescription = "";
        }
        d3.d0.d0(f0Var, containerContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QRCodeCard$lambda$2$0$0$0$0(QRCodeCardDisplayModel qRCodeCardDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String qrImageContentDescription = qRCodeCardDisplayModel.getQrImageContentDescription();
        if (qrImageContentDescription == null) {
            qrImageContentDescription = "";
        }
        d3.d0.d0(f0Var, qrImageContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QRCodeCard$lambda$2$0$0$1$0(Function1 function1, QRCodeCardDisplayModel qRCodeCardDisplayModel, e.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "it");
        function1.invoke(new Pair(cVar, qRCodeCardDisplayModel.getQrImageUrl()));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QRCodeCard$lambda$2$0$1$0$0(QRCodeCardDisplayModel qRCodeCardDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String titleContentDescription = qRCodeCardDisplayModel.getTitleContentDescription();
        if (titleContentDescription == null) {
            titleContentDescription = "";
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QRCodeCard$lambda$2$0$2$0$0(QRCodeCardDisplayModel qRCodeCardDisplayModel, f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        String subtitleContentDescription = qRCodeCardDisplayModel.getSubtitleContentDescription();
        if (subtitleContentDescription == null) {
            subtitleContentDescription = "";
        }
        d3.d0.d0(f0Var, subtitleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit QRCodeCard$lambda$3(QRCodeCardDisplayModel qRCodeCardDisplayModel, Function0 function0, Function1 function1, int i, int i2, Composer composer, int i3) {
        QRCodeCard(qRCodeCardDisplayModel, function0, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
