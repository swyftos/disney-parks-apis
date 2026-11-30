package com.disney.commerce.hkdlcommercelib.features.linktable;

import android.content.Context;
import androidx.compose.foundation.d1;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.r2;
import androidx.compose.foundation.t;
import androidx.compose.foundation.z;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.c;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import b3.a;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.R;
import com.disney.commerce.hkdlcommercelib.constants.AutomationID;
import com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposableKt;
import com.disney.hkdlcore.extensions.ViewKt;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import d3.f0;
import d3.u;
import g1.af;
import g1.r0;
import g1.s0;
import g1.t0;
import g1.z0;
import g3.z2;
import k1.c0;
import k1.d3;
import k1.g;
import k1.k2;
import k1.n3;
import k1.q3;
import k3.k;
import k3.l;
import k3.m;
import k3.s;
import k3.y;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;
import r3.j;
import s1.b;
import s1.v;
import u2.d0;
import u3.h;
import u3.w;
import y1.e;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u00002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a?\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007¢\u0006\u0002\u0010\t\u001a?\u0010\n\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\f2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\r\u001a!\u0010\u000e\u001a\u00020\u0001*\u00020\u000f2\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0010\u001a!\u0010\u000e\u001a\u00020\u0001*\u00020\u00112\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0003¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0016\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0018\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0014¨\u0006\u0019²\u0006\n\u0010\u000b\u001a\u00020\fX\u008a\u0084\u0002"}, d2 = {"LinkTableComposable", C4Constants.LogDomain.DEFAULT, "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel;", "onClickLinkTable", "Lkotlin/Function0;", "onClickEdit", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "LinkTableComposableContent", "uiState", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState;", "(Landroidx/compose/ui/Modifier;Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Composable", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState$PendingToLink;", "(Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState$PendingToLink;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState$Linked;", "(Lcom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableUiState$Linked;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SectionTitle", "(Landroidx/compose/runtime/Composer;I)V", "LinkTableImage", "PreviewLinkTablePendingComposable", "PreviewLinkTablePendingAlertComposable", "PreviewLinkTableLinkedComposable", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nLinkTableComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkTableComposable.kt\ncom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,294:1\n1282#2,6:295\n1282#2,6:301\n1282#2,6:307\n1282#2,6:313\n1282#2,6:362\n1282#2,6:453\n1282#2,6:464\n1282#2,6:470\n1282#2,6:476\n1282#2,6:559\n1282#2,6:565\n1282#2,6:574\n1282#2,6:580\n1282#2,6:594\n1282#2,6:645\n113#3:319\n113#3:357\n113#3:407\n113#3:408\n113#3:409\n113#3:452\n113#3:463\n113#3:558\n113#3:571\n113#3:572\n113#3:573\n113#3:637\n113#3:638\n113#3:644\n113#3:652\n87#4:320\n84#4,9:321\n94#4:361\n87#4:521\n84#4,9:522\n94#4:589\n80#5,6:330\n87#5,3:345\n90#5,2:354\n94#5:360\n80#5,6:380\n87#5,3:395\n90#5,2:404\n94#5:412\n80#5,6:425\n87#5,3:440\n90#5,2:449\n94#5:461\n80#5,6:494\n87#5,3:509\n90#5,2:518\n80#5,6:531\n87#5,3:546\n90#5,2:555\n94#5:588\n94#5:592\n80#5,6:610\n87#5,3:625\n90#5,2:634\n94#5:642\n391#6,9:336\n400#6:356\n401#6,2:358\n391#6,9:386\n400#6:406\n401#6,2:410\n391#6,9:431\n400#6:451\n401#6,2:459\n391#6,9:500\n400#6:520\n391#6,9:537\n400#6:557\n401#6,2:586\n401#6,2:590\n391#6,9:616\n400#6:636\n401#6,2:640\n4360#7,6:348\n4360#7,6:398\n4360#7,6:443\n4360#7,6:512\n4360#7,6:549\n4360#7,6:628\n75#8:368\n75#8:482\n75#8:639\n99#9:369\n95#9,10:370\n106#9:413\n99#9:414\n95#9,10:415\n106#9:462\n99#9:483\n95#9,10:484\n106#9:593\n99#9:600\n96#9,9:601\n106#9:643\n85#10:651\n*S KotlinDebug\n*F\n+ 1 LinkTableComposable.kt\ncom/disney/commerce/hkdlcommercelib/features/linktable/LinkTableComposableKt\n*L\n41#1:295,6\n42#1:301,6\n58#1:307,6\n59#1:313,6\n89#1:362,6\n128#1:453,6\n144#1:464,6\n150#1:470,6\n167#1:476,6\n181#1:559,6\n195#1:565,6\n215#1:574,6\n216#1:580,6\n235#1:594,6\n262#1:645,6\n67#1:319\n70#1:357\n101#1:407\n102#1:408\n110#1:409\n126#1:452\n141#1:463\n180#1:558\n198#1:571\n199#1:572\n214#1:573\n241#1:637\n242#1:638\n261#1:644\n154#1:652\n61#1:320\n61#1:321,9\n61#1:361\n175#1:521\n175#1:522,9\n175#1:589\n61#1:330,6\n61#1:345,3\n61#1:354,2\n61#1:360\n94#1:380,6\n94#1:395,3\n94#1:404,2\n94#1:412\n121#1:425,6\n121#1:440,3\n121#1:449,2\n121#1:461\n172#1:494,6\n172#1:509,3\n172#1:518,2\n175#1:531,6\n175#1:546,3\n175#1:555,2\n175#1:588\n172#1:592\n234#1:610,6\n234#1:625,3\n234#1:634,2\n234#1:642\n61#1:336,9\n61#1:356\n61#1:358,2\n94#1:386,9\n94#1:406\n94#1:410,2\n121#1:431,9\n121#1:451\n121#1:459,2\n172#1:500,9\n172#1:520\n175#1:537,9\n175#1:557\n175#1:586,2\n172#1:590,2\n234#1:616,9\n234#1:636\n234#1:640,2\n61#1:348,6\n94#1:398,6\n121#1:443,6\n172#1:512,6\n175#1:549,6\n234#1:628,6\n91#1:368\n170#1:482\n247#1:639\n94#1:369\n94#1:370,10\n94#1:413\n121#1:414\n121#1:415,10\n121#1:462\n172#1:483\n172#1:484,10\n172#1:593\n234#1:600\n234#1:601,9\n234#1:643\n44#1:651\n*E\n"})
public final class LinkTableComposableKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0065  */
    /* JADX WARN: Code duplicated, block: B:35:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0107  */
    /* JADX WARN: Code duplicated, block: B:52:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x0233  */
    /* JADX WARN: Code duplicated, block: B:58:0x023f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0243  */
    /* JADX WARN: Code duplicated, block: B:64:0x0270  */
    /* JADX WARN: Code duplicated, block: B:67:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:70:0x033b  */
    /* JADX WARN: Code duplicated, block: B:73:0x036b  */
    /* JADX WARN: Code duplicated, block: B:74:0x036d  */
    /* JADX WARN: Code duplicated, block: B:81:0x037e  */
    /* JADX WARN: Code duplicated, block: B:84:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:85:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:88:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    private static final void Composable(final LinkTableUiState.PendingToLink pendingToLink, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        boolean z;
        Composer composer2;
        final Function0<Unit> function2;
        d3 d3VarF;
        Function0<Unit> function3;
        final Context context;
        e.a aVar;
        Modifier modifier;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        e3 e3Var;
        int i4;
        Function0<Unit> function4;
        Modifier modifier2;
        e3 e3Var2;
        int i5;
        ?? r2;
        int i6;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        Object objO;
        Composer.a aVar2;
        Composer composer3;
        Object objO2;
        ?? r10;
        Object objO3;
        Object objO4;
        Composer composerD = composer.D(1238688128);
        if ((i & 6) == 0) {
            i3 = i | (composerD.changed(pendingToLink) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i7 = i2 & 1;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= composerD.R(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i7 != 0) {
                    objO4 = composerD.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function0() { // from class: pk.x
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO4);
                    }
                    function3 = (Function0) objO4;
                } else {
                    function3 = function1;
                }
                if (d.P()) {
                    d.Y(1238688128, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.Composable (LinkTableComposable.kt:89)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                aVar = e.a;
                e.c cVarI = aVar.i();
                modifier = Modifier.a;
                i iVar = i.a;
                d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, modifier);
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
                q3.b(composerA, d0VarB, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                e3Var = f3.a;
                if (pendingToLink.isShowAlert()) {
                    composerD.v(-1452760763);
                    float f = 16;
                    i4 = i3;
                    r2 = 0;
                    function4 = function3;
                    i6 = 18;
                    d1.c(b3.d.c(R.drawable.ic_det_exclamation_orange, composerD, 0), (String) null, g3.r(o2.r(e3Var.b(modifier, aVar.l()), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(4), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), h.h(f)), (e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, j0.a.b(j0.b, a.a(j70.c.hyperion_orange_700, composerD, 0), 0, 2, (Object) null), composerD, 48, 56);
                    e3Var2 = e3Var;
                    modifier2 = modifier;
                    i5 = 48;
                    af.g(ViewKt.localize(context, "link_order.title.missing_link.text"), o2.r(g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), a.a(j70.c.hyperion_orange_700, composerD, 0), (i3) null, w.f(16), (y) null, (k3.d0) null, m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 24624, 0, 261992);
                    composerD = composerD;
                } else {
                    i4 = i3;
                    function4 = function3;
                    modifier2 = modifier;
                    e3Var2 = e3Var;
                    i5 = 48;
                    r2 = 0;
                    i6 = 18;
                    composerD.v(-1455857818);
                }
                composerD.t();
                composerD.l();
                d0 d0VarB2 = b3.b(iVar.j(), aVar.i(), composerD, i5);
                iHashCode2 = Long.hashCode(g.b(composerD, (int) r2));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = c.e(composerD, modifier2);
                function0A2 = aVar3.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarB2, aVar3.e());
                q3.b(composerA2, c0VarI2, aVar3.g());
                function2B2 = aVar3.b();
                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar3.f());
                float f2 = 16;
                Modifier modifierC = e3.c(e3Var2, o2.r(modifier2, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f2), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), 1.0f, false, 2, (Object) null);
                objO = composerD.O();
                aVar2 = Composer.a;
                if (objO == aVar2.a()) {
                    objO = new Function1() { // from class: pk.y
                        public final Object invoke(Object obj) {
                            return LinkTableComposableKt.Composable$lambda$2$0$0((f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = u.f(modifierC, (boolean) r2, (Function1) objO, 1, (Object) null);
                String strLocalize = ViewKt.localize(context, "link_order.description.reminder.text");
                k[] kVarArr = new k[1];
                kVarArr[r2] = s.b(com.disney.hkdlcore.R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null);
                composer3 = composerD;
                af.g(strLocalize, modifierF, a.a(j70.c.hyperion_slate_900, composerD, (int) r2), (i3) null, w.f(i6), (y) null, (k3.d0) null, m.b(kVarArr), 0L, (r3.k) null, (j) null, 0L, 0, false, 3, 0, (Function1) null, (z2) null, composer3, 24576, 24576, 245608);
                LinkTableImage(composer3, r2);
                composer3.l();
                j3.a(g3.i(modifier2, h.h(f2)), composer3, 6);
                Modifier modifierH = g3.h(modifier2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
                objO2 = composer3.O();
                if (objO2 == aVar2.a()) {
                    objO2 = new Function1() { // from class: pk.b
                        public final Object invoke(Object obj) {
                            return LinkTableComposableKt.Composable$lambda$3$0((f0) obj);
                        }
                    };
                    composer3.I(objO2);
                }
                Modifier modifierF2 = u.f(modifierH, (boolean) r2, (Function1) objO2, 1, (Object) null);
                r0 r0VarD = r0.d(s0.a.a(composer3, s0.r), a.a(R.color.hyperion_blue_700, composer3, (int) r2), 0L, 0L, 0L, 14, (Object) null);
                if ((i4 & 112) == 32) {
                    r10 = 1;
                } else {
                    r10 = r2;
                }
                objO3 = composer3.O();
                if (r10 == 0 || objO3 == aVar2.a()) {
                    function2 = function4;
                    objO3 = new Function0() { // from class: pk.c
                        public final Object invoke() {
                            return LinkTableComposableKt.Composable$lambda$4$0(function2);
                        }
                    };
                    composer3.I(objO3);
                } else {
                    function2 = function4;
                }
                b bVarE = v.e(1810761616, true, new Function3() { // from class: pk.d
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return LinkTableComposableKt.Composable$lambda$5(context, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54);
                composer2 = composer3;
                z0.f((Function0) objO3, modifierF2, false, (x1) null, r0VarD, (t0) null, (t) null, (r2) null, (e0.m) null, bVarE, composer2, 805306368, 492);
                if (d.P()) {
                    d.X();
                }
            } else {
                composer2 = composerD;
                composer2.r();
                function2 = function1;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pk.e
                    public final Object invoke(Object obj, Object obj2) {
                        return LinkTableComposableKt.Composable$lambda$6(pendingToLink, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i7 != 0) {
                objO4 = composerD.O();
                if (objO4 == Composer.a.a()) {
                    objO4 = new Function0() { // from class: pk.x
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO4);
                }
                function3 = (Function0) objO4;
            } else {
                function3 = function1;
            }
            if (d.P()) {
                d.Y(1238688128, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.Composable (LinkTableComposable.kt:89)");
            }
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            aVar = e.a;
            e.c cVarI2 = aVar.i();
            modifier = Modifier.a;
            i iVar2 = i.a;
            d0 d0VarB3 = b3.b(iVar2.j(), cVarI2, composerD, 48);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = c.e(composerD, modifier);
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
            e3Var = f3.a;
            if (pendingToLink.isShowAlert()) {
                composerD.v(-1452760763);
                float f3 = 16;
                i4 = i3;
                r2 = 0;
                function4 = function3;
                i6 = 18;
                d1.c(b3.d.c(R.drawable.ic_det_exclamation_orange, composerD, 0), (String) null, g3.r(o2.r(e3Var.b(modifier, aVar.l()), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(4), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), h.h(f3)), (e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, j0.a.b(j0.b, a.a(j70.c.hyperion_orange_700, composerD, 0), 0, 2, (Object) null), composerD, 48, 56);
                e3Var2 = e3Var;
                modifier2 = modifier;
                i5 = 48;
                af.g(ViewKt.localize(context, "link_order.title.missing_link.text"), o2.r(g3.h(modifier, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f3), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), a.a(j70.c.hyperion_orange_700, composerD, 0), (i3) null, w.f(16), (y) null, (k3.d0) null, m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 24624, 0, 261992);
                composerD = composerD;
            } else {
                i4 = i3;
                function4 = function3;
                modifier2 = modifier;
                e3Var2 = e3Var;
                i5 = 48;
                r2 = 0;
                i6 = 18;
                composerD.v(-1455857818);
            }
            composerD.t();
            composerD.l();
            d0 d0VarB4 = b3.b(iVar2.j(), aVar.i(), composerD, i5);
            iHashCode2 = Long.hashCode(g.b(composerD, (int) r2));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = c.e(composerD, modifier2);
            function0A2 = aVar4.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarB4, aVar4.e());
            q3.b(composerA2, c0VarI4, aVar4.g());
            function2B2 = aVar4.b();
            if (composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE4, aVar4.f());
            float f4 = 16;
            Modifier modifierC2 = e3.c(e3Var2, o2.r(modifier2, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f4), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), 1.0f, false, 2, (Object) null);
            objO = composerD.O();
            aVar2 = Composer.a;
            if (objO == aVar2.a()) {
                objO = new Function1() { // from class: pk.y
                    public final Object invoke(Object obj) {
                        return LinkTableComposableKt.Composable$lambda$2$0$0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF3 = u.f(modifierC2, (boolean) r2, (Function1) objO, 1, (Object) null);
            String strLocalize2 = ViewKt.localize(context, "link_order.description.reminder.text");
            k[] kVarArr2 = new k[1];
            kVarArr2[r2] = s.b(com.disney.hkdlcore.R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null);
            composer3 = composerD;
            af.g(strLocalize2, modifierF3, a.a(j70.c.hyperion_slate_900, composerD, (int) r2), (i3) null, w.f(i6), (y) null, (k3.d0) null, m.b(kVarArr2), 0L, (r3.k) null, (j) null, 0L, 0, false, 3, 0, (Function1) null, (z2) null, composer3, 24576, 24576, 245608);
            LinkTableImage(composer3, r2);
            composer3.l();
            j3.a(g3.i(modifier2, h.h(f4)), composer3, 6);
            Modifier modifierH2 = g3.h(modifier2, BitmapDescriptorFactory.HUE_RED, 1, (Object) null);
            objO2 = composer3.O();
            if (objO2 == aVar2.a()) {
                objO2 = new Function1() { // from class: pk.b
                    public final Object invoke(Object obj) {
                        return LinkTableComposableKt.Composable$lambda$3$0((f0) obj);
                    }
                };
                composer3.I(objO2);
            }
            Modifier modifierF4 = u.f(modifierH2, (boolean) r2, (Function1) objO2, 1, (Object) null);
            r0 r0VarD2 = r0.d(s0.a.a(composer3, s0.r), a.a(R.color.hyperion_blue_700, composer3, (int) r2), 0L, 0L, 0L, 14, (Object) null);
            if ((i4 & 112) == 32) {
                r10 = 1;
            } else {
                r10 = r2;
            }
            objO3 = composer3.O();
            if (r10 == 0) {
                function2 = function4;
                objO3 = new Function0() { // from class: pk.c
                    public final Object invoke() {
                        return LinkTableComposableKt.Composable$lambda$4$0(function2);
                    }
                };
                composer3.I(objO3);
            } else {
                function2 = function4;
                objO3 = new Function0() { // from class: pk.c
                    public final Object invoke() {
                        return LinkTableComposableKt.Composable$lambda$4$0(function2);
                    }
                };
                composer3.I(objO3);
            }
            b bVarE2 = v.e(1810761616, true, new Function3() { // from class: pk.d
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LinkTableComposableKt.Composable$lambda$5(context, (e3) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54);
            composer2 = composer3;
            z0.f((Function0) objO3, modifierF4, false, (x1) null, r0VarD2, (t0) null, (t) null, (r2) null, (e0.m) null, bVarE2, composer2, 805306368, 492);
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
            function2 = function1;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk.e
                public final Object invoke(Object obj, Object obj2) {
                    return LinkTableComposableKt.Composable$lambda$6(pendingToLink, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$2$0$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_TEXT_FULFILLMENT_LOCATION_DESCRIPTION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$3$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_BTN_FULFILLMENT_LOCATION_LINK.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$4$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$5(Context context, e3 e3Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(e3Var, "$this$Button");
        if (composer.g((i & 17) != 16, i & 1)) {
            if (d.P()) {
                d.Y(1810761616, i, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.Composable.<anonymous> (LinkTableComposable.kt:151)");
            }
            af.g(ViewKt.localize(context, "link_order.cta.link.text"), o2.r(Modifier.a, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(16), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), a.a(com.disney.hkdlcore.R.color.text_white, composer, 0), (i3) null, w.f(16), (y) null, (k3.d0) null, m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer, 24624, 0, 261992);
            if (d.P()) {
                d.X();
            }
        } else {
            composer.r();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$6(LinkTableUiState.PendingToLink pendingToLink, Function0 function0, int i, int i2, Composer composer, int i3) {
        Composable(pendingToLink, (Function0<Unit>) function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$8$0$0$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_TEXT_FULFILLMENT_LOCATION_DESCRIPTION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$8$0$1$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_TEXT_FULFILLMENT_LOCATION_LOCATION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$8$0$3$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$8$0$4$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_BTN_FULFILLMENT_LOCATION_EDIT.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Composable$lambda$9(LinkTableUiState.Linked linked, Function0 function0, int i, int i2, Composer composer, int i3) {
        Composable(linked, (Function0<Unit>) function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x008b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:73:0x0102  */
    /* JADX WARN: Code duplicated, block: B:75:? A[RETURN, SYNTHETIC] */
    public static final void LinkTableComposable(Modifier modifier, final LinkTableViewModel linkTableViewModel, Function0<Unit> function0, Function0<Unit> function1, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        Function0<Unit> function2;
        int i4;
        Function0<Unit> function3;
        int i5;
        boolean z;
        final Modifier modifier3;
        final Function0<Unit> function4;
        final Function0<Unit> function5;
        d3 d3VarF;
        int i6;
        Modifier modifier4;
        int i7;
        Function0<Unit> function6;
        Object objO;
        Object objO2;
        Intrinsics.checkNotNullParameter(linkTableViewModel, "viewModel");
        Composer composerD = composer.D(615579579);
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
            i3 |= composerD.R(linkTableViewModel) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                function2 = function0;
                i3 |= composerD.R(function2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function1;
                    if (composerD.R(function3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i8 != 0) {
                        modifier4 = Modifier.a;
                        i6 = i9;
                    } else {
                        i6 = i9;
                        modifier4 = modifier2;
                    }
                    if (i6 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: pk.u
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO2);
                        }
                        function6 = (Function0) objO2;
                        i7 = i4;
                    } else {
                        i7 = i4;
                        function6 = function2;
                    }
                    if (i7 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: pk.v
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO);
                        }
                        function3 = (Function0) objO;
                    }
                    if (d.P()) {
                        d.Y(615579579, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposable (LinkTableComposable.kt:42)");
                    }
                    LinkTableComposableContent(modifier4, LinkTableComposable$lambda$2(androidx.compose.runtime.d0.a(linkTableViewModel.getLinkTableUiState(), (CoroutineContext) null, composerD, 0, 1)), function6, function3, composerD, i3 & 8078, 0);
                    if (d.P()) {
                        d.X();
                    }
                    modifier3 = modifier4;
                    function4 = function6;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    function4 = function2;
                }
                function5 = function3;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: pk.w
                        public final Object invoke(Object obj, Object obj2) {
                            return LinkTableComposableKt.LinkTableComposable$lambda$3(modifier3, linkTableViewModel, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function1;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i8 != 0) {
                    modifier4 = Modifier.a;
                    i6 = i9;
                } else {
                    i6 = i9;
                    modifier4 = modifier2;
                }
                if (i6 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: pk.u
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO2);
                    }
                    function6 = (Function0) objO2;
                    i7 = i4;
                } else {
                    i7 = i4;
                    function6 = function2;
                }
                if (i7 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: pk.v
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO);
                    }
                    function3 = (Function0) objO;
                }
                if (d.P()) {
                    d.Y(615579579, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposable (LinkTableComposable.kt:42)");
                }
                LinkTableComposableContent(modifier4, LinkTableComposable$lambda$2(androidx.compose.runtime.d0.a(linkTableViewModel.getLinkTableUiState(), (CoroutineContext) null, composerD, 0, 1)), function6, function3, composerD, i3 & 8078, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                function4 = function6;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function4 = function2;
            }
            function5 = function3;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pk.w
                    public final Object invoke(Object obj, Object obj2) {
                        return LinkTableComposableKt.LinkTableComposable$lambda$3(modifier3, linkTableViewModel, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function3 = function1;
                if (composerD.R(function3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i8 != 0) {
                    modifier4 = Modifier.a;
                    i6 = i9;
                } else {
                    i6 = i9;
                    modifier4 = modifier2;
                }
                if (i6 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: pk.u
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO2);
                    }
                    function6 = (Function0) objO2;
                    i7 = i4;
                } else {
                    i7 = i4;
                    function6 = function2;
                }
                if (i7 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: pk.v
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO);
                    }
                    function3 = (Function0) objO;
                }
                if (d.P()) {
                    d.Y(615579579, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposable (LinkTableComposable.kt:42)");
                }
                LinkTableComposableContent(modifier4, LinkTableComposable$lambda$2(androidx.compose.runtime.d0.a(linkTableViewModel.getLinkTableUiState(), (CoroutineContext) null, composerD, 0, 1)), function6, function3, composerD, i3 & 8078, 0);
                if (d.P()) {
                    d.X();
                }
                modifier3 = modifier4;
                function4 = function6;
            } else {
                composerD.r();
                modifier3 = modifier2;
                function4 = function2;
            }
            function5 = function3;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pk.w
                    public final Object invoke(Object obj, Object obj2) {
                        return LinkTableComposableKt.LinkTableComposable$lambda$3(modifier3, linkTableViewModel, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function1;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i8 != 0) {
                modifier4 = Modifier.a;
                i6 = i9;
            } else {
                i6 = i9;
                modifier4 = modifier2;
            }
            if (i6 != 0) {
                objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: pk.u
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO2);
                }
                function6 = (Function0) objO2;
                i7 = i4;
            } else {
                i7 = i4;
                function6 = function2;
            }
            if (i7 != 0) {
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function0() { // from class: pk.v
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO);
                }
                function3 = (Function0) objO;
            }
            if (d.P()) {
                d.Y(615579579, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposable (LinkTableComposable.kt:42)");
            }
            LinkTableComposableContent(modifier4, LinkTableComposable$lambda$2(androidx.compose.runtime.d0.a(linkTableViewModel.getLinkTableUiState(), (CoroutineContext) null, composerD, 0, 1)), function6, function3, composerD, i3 & 8078, 0);
            if (d.P()) {
                d.X();
            }
            modifier3 = modifier4;
            function4 = function6;
        } else {
            composerD.r();
            modifier3 = modifier2;
            function4 = function2;
        }
        function5 = function3;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk.w
                public final Object invoke(Object obj, Object obj2) {
                    return LinkTableComposableKt.LinkTableComposable$lambda$3(modifier3, linkTableViewModel, function4, function5, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final LinkTableUiState LinkTableComposable$lambda$2(n3<? extends LinkTableUiState> n3Var) {
        return (LinkTableUiState) n3Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit LinkTableComposable$lambda$3(Modifier modifier, LinkTableViewModel linkTableViewModel, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        LinkTableComposable(modifier, linkTableViewModel, function0, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00af  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:69:0x011d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0129  */
    /* JADX WARN: Code duplicated, block: B:73:0x012d  */
    /* JADX WARN: Code duplicated, block: B:76:0x014c  */
    /* JADX WARN: Code duplicated, block: B:78:0x015a  */
    /* JADX WARN: Code duplicated, block: B:81:0x0186  */
    /* JADX WARN: Code duplicated, block: B:82:0x019f  */
    /* JADX WARN: Code duplicated, block: B:84:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:89:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:91:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01de  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    private static final void LinkTableComposableContent(Modifier modifier, final LinkTableUiState linkTableUiState, Function0<Unit> function0, Function0<Unit> function1, Composer composer, final int i, final int i2) throws NoWhenBranchMatchedException {
        Modifier modifier2;
        int i3;
        Function0<Unit> function2;
        int i4;
        Function0<Unit> function3;
        int i5;
        boolean z;
        Modifier modifier3;
        final Function0<Unit> function4;
        d3 d3VarF;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO;
        Object objO2;
        Composer composerD = composer.D(-819917977);
        int i6 = i2 & 1;
        if (i6 != 0) {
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
            i3 |= (i & 64) == 0 ? composerD.changed(linkTableUiState) : composerD.R(linkTableUiState) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                function2 = function0;
                i3 |= composerD.R(function2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    function3 = function1;
                    if (composerD.R(function3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((i3 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerD.g(z, i3 & 1)) {
                    if (i6 != 0) {
                        modifier3 = Modifier.a;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i7 != 0) {
                        objO2 = composerD.O();
                        if (objO2 == Composer.a.a()) {
                            objO2 = new Function0() { // from class: pk.r
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO2);
                        }
                        function2 = (Function0) objO2;
                    }
                    if (i4 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = new Function0() { // from class: pk.s
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerD.I(objO);
                        }
                        function3 = (Function0) objO;
                    }
                    if (d.P()) {
                        d.Y(-819917977, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposableContent (LinkTableComposable.kt:59)");
                    }
                    float f = 16;
                    Modifier modifierN = o2.n(androidx.compose.foundation.h.d(g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(R.color.white, composerD, 0), (x1) null, 2, (Object) null), h.h(f));
                    d0 d0VarA = b0.a(i.a.k(), e.a.k(), composerD, 0);
                    iHashCode = Long.hashCode(g.b(composerD, 0));
                    c0 c0VarI = composerD.i();
                    Modifier modifierE = c.e(composerD, modifierN);
                    w2.g.a aVar = w2.g.y0;
                    function0A = aVar.a();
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
                    q3.b(composerA, d0VarA, aVar.e());
                    q3.b(composerA, c0VarI, aVar.g());
                    function2B = aVar.b();
                    if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE, aVar.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                    SectionTitle(composerD, 0);
                    j3.a(g3.i(Modifier.a, h.h(f)), composerD, 6);
                    if (linkTableUiState instanceof LinkTableUiState.Linked) {
                        composerD.v(-1363426652);
                        Composable((LinkTableUiState.Linked) linkTableUiState, function3, composerD, ((i3 >> 6) & 112) | ((i3 >> 3) & 14), 0);
                        composerD.t();
                    } else {
                        if (linkTableUiState instanceof LinkTableUiState.PendingToLink) {
                            composerD.v(-1152361805);
                            composerD.t();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerD.v(-1363298188);
                        Composable((LinkTableUiState.PendingToLink) linkTableUiState, function2, composerD, (i3 >> 3) & 126, 0);
                        composerD.t();
                    }
                    composerD.l();
                    if (d.P()) {
                        d.X();
                    }
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                }
                function4 = function3;
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    final Modifier modifier4 = modifier3;
                    final Function0<Unit> function5 = function2;
                    d3VarF.a(new Function2() { // from class: pk.t
                        public final Object invoke(Object obj, Object obj2) {
                            return LinkTableComposableKt.LinkTableComposableContent$lambda$3(modifier4, linkTableUiState, function5, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            function3 = function1;
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: pk.r
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO2);
                    }
                    function2 = (Function0) objO2;
                }
                if (i4 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: pk.s
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO);
                    }
                    function3 = (Function0) objO;
                }
                if (d.P()) {
                    d.Y(-819917977, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposableContent (LinkTableComposable.kt:59)");
                }
                float f2 = 16;
                Modifier modifierN2 = o2.n(androidx.compose.foundation.h.d(g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(R.color.white, composerD, 0), (x1) null, 2, (Object) null), h.h(f2));
                d0 d0VarA2 = b0.a(i.a.k(), e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = c.e(composerD, modifierN2);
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
                q3.b(composerA, d0VarA2, aVar2.e());
                q3.b(composerA, c0VarI2, aVar2.g());
                function2B = aVar2.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE2, aVar2.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
                SectionTitle(composerD, 0);
                j3.a(g3.i(Modifier.a, h.h(f2)), composerD, 6);
                if (linkTableUiState instanceof LinkTableUiState.Linked) {
                    composerD.v(-1363426652);
                    Composable((LinkTableUiState.Linked) linkTableUiState, function3, composerD, ((i3 >> 6) & 112) | ((i3 >> 3) & 14), 0);
                    composerD.t();
                } else {
                    if (linkTableUiState instanceof LinkTableUiState.PendingToLink) {
                        composerD.v(-1152361805);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(-1363298188);
                    Composable((LinkTableUiState.PendingToLink) linkTableUiState, function2, composerD, (i3 >> 3) & 126, 0);
                    composerD.t();
                }
                composerD.l();
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            function4 = function3;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier5 = modifier3;
                final Function0 function6 = function2;
                d3VarF.a(new Function2() { // from class: pk.t
                    public final Object invoke(Object obj, Object obj2) {
                        return LinkTableComposableKt.LinkTableComposableContent$lambda$3(modifier5, linkTableUiState, function6, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                function3 = function1;
                if (composerD.R(function3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i6 != 0) {
                    modifier3 = Modifier.a;
                } else {
                    modifier3 = modifier2;
                }
                if (i7 != 0) {
                    objO2 = composerD.O();
                    if (objO2 == Composer.a.a()) {
                        objO2 = new Function0() { // from class: pk.r
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO2);
                    }
                    function2 = (Function0) objO2;
                }
                if (i4 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = new Function0() { // from class: pk.s
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO);
                    }
                    function3 = (Function0) objO;
                }
                if (d.P()) {
                    d.Y(-819917977, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposableContent (LinkTableComposable.kt:59)");
                }
                float f3 = 16;
                Modifier modifierN3 = o2.n(androidx.compose.foundation.h.d(g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(R.color.white, composerD, 0), (x1) null, 2, (Object) null), h.h(f3));
                d0 d0VarA3 = b0.a(i.a.k(), e.a.k(), composerD, 0);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = c.e(composerD, modifierN3);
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
                q3.b(composerA, d0VarA3, aVar3.e());
                q3.b(composerA, c0VarI3, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE3, aVar3.f());
                androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.a;
                SectionTitle(composerD, 0);
                j3.a(g3.i(Modifier.a, h.h(f3)), composerD, 6);
                if (linkTableUiState instanceof LinkTableUiState.Linked) {
                    composerD.v(-1363426652);
                    Composable((LinkTableUiState.Linked) linkTableUiState, function3, composerD, ((i3 >> 6) & 112) | ((i3 >> 3) & 14), 0);
                    composerD.t();
                } else {
                    if (linkTableUiState instanceof LinkTableUiState.PendingToLink) {
                        composerD.v(-1152361805);
                        composerD.t();
                        throw new NoWhenBranchMatchedException();
                    }
                    composerD.v(-1363298188);
                    Composable((LinkTableUiState.PendingToLink) linkTableUiState, function2, composerD, (i3 >> 3) & 126, 0);
                    composerD.t();
                }
                composerD.l();
                if (d.P()) {
                    d.X();
                }
            } else {
                composerD.r();
                modifier3 = modifier2;
            }
            function4 = function3;
            d3VarF = composerD.F();
            if (d3VarF != null) {
                final Modifier modifier6 = modifier3;
                final Function0 function7 = function2;
                d3VarF.a(new Function2() { // from class: pk.t
                    public final Object invoke(Object obj, Object obj2) {
                        return LinkTableComposableKt.LinkTableComposableContent$lambda$3(modifier6, linkTableUiState, function7, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        function3 = function1;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i6 != 0) {
                modifier3 = Modifier.a;
            } else {
                modifier3 = modifier2;
            }
            if (i7 != 0) {
                objO2 = composerD.O();
                if (objO2 == Composer.a.a()) {
                    objO2 = new Function0() { // from class: pk.r
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO2);
                }
                function2 = (Function0) objO2;
            }
            if (i4 != 0) {
                objO = composerD.O();
                if (objO == Composer.a.a()) {
                    objO = new Function0() { // from class: pk.s
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO);
                }
                function3 = (Function0) objO;
            }
            if (d.P()) {
                d.Y(-819917977, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableComposableContent (LinkTableComposable.kt:59)");
            }
            float f4 = 16;
            Modifier modifierN4 = o2.n(androidx.compose.foundation.h.d(g3.h(modifier3, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), a.a(R.color.white, composerD, 0), (x1) null, 2, (Object) null), h.h(f4));
            d0 d0VarA4 = b0.a(i.a.k(), e.a.k(), composerD, 0);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = c.e(composerD, modifierN4);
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
            q3.b(composerA, d0VarA4, aVar4.e());
            q3.b(composerA, c0VarI4, aVar4.g());
            function2B = aVar4.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE4, aVar4.f());
            androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.a;
            SectionTitle(composerD, 0);
            j3.a(g3.i(Modifier.a, h.h(f4)), composerD, 6);
            if (linkTableUiState instanceof LinkTableUiState.Linked) {
                composerD.v(-1363426652);
                Composable((LinkTableUiState.Linked) linkTableUiState, function3, composerD, ((i3 >> 6) & 112) | ((i3 >> 3) & 14), 0);
                composerD.t();
            } else {
                if (linkTableUiState instanceof LinkTableUiState.PendingToLink) {
                    composerD.v(-1152361805);
                    composerD.t();
                    throw new NoWhenBranchMatchedException();
                }
                composerD.v(-1363298188);
                Composable((LinkTableUiState.PendingToLink) linkTableUiState, function2, composerD, (i3 >> 3) & 126, 0);
                composerD.t();
            }
            composerD.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
            modifier3 = modifier2;
        }
        function4 = function3;
        d3VarF = composerD.F();
        if (d3VarF != null) {
            final Modifier modifier7 = modifier3;
            final Function0 function8 = function2;
            d3VarF.a(new Function2() { // from class: pk.t
                public final Object invoke(Object obj, Object obj2) {
                    return LinkTableComposableKt.LinkTableComposableContent$lambda$3(modifier7, linkTableUiState, function8, function4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit LinkTableComposableContent$lambda$3(Modifier modifier, LinkTableUiState linkTableUiState, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) throws NoWhenBranchMatchedException {
        LinkTableComposableContent(modifier, linkTableUiState, function0, function1, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final void LinkTableImage(Composer composer, final int i) {
        Composer composerD = composer.D(1753148422);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(1753148422, i, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.LinkTableImage (LinkTableComposable.kt:257)");
            }
            Modifier modifierR = g3.r(Modifier.a, h.h(80));
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: pk.g
                    public final Object invoke(Object obj) {
                        return LinkTableComposableKt.LinkTableImage$lambda$0$0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            d1.c(b3.d.c(R.drawable.image_preparing, composerD, 0), (String) null, u.f(modifierR, false, (Function1) objO, 1, (Object) null), (e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, composerD, 48, 120);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk.h
                public final Object invoke(Object obj, Object obj2) {
                    return LinkTableComposableKt.LinkTableImage$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkTableImage$lambda$0$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_IMAGE_FULFILLMENT_LOCATION.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LinkTableImage$lambda$1(int i, Composer composer, int i2) {
        LinkTableImage(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PreviewLinkTableLinkedComposable(Composer composer, final int i) throws NoWhenBranchMatchedException {
        Composer composerD = composer.D(-763623429);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(-763623429, i, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.PreviewLinkTableLinkedComposable (LinkTableComposable.kt:287)");
            }
            LinkTableComposableContent(null, new LinkTableUiState.Linked("<table number>"), null, null, composerD, 0, 13);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk.l
                public final Object invoke(Object obj, Object obj2) {
                    return LinkTableComposableKt.PreviewLinkTableLinkedComposable$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PreviewLinkTableLinkedComposable$lambda$0(int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        PreviewLinkTableLinkedComposable(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PreviewLinkTablePendingAlertComposable(Composer composer, final int i) throws NoWhenBranchMatchedException {
        Composer composerD = composer.D(179233295);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(179233295, i, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.PreviewLinkTablePendingAlertComposable (LinkTableComposable.kt:279)");
            }
            LinkTableComposableContent(null, new LinkTableUiState.PendingToLink(true), null, null, composerD, 0, 13);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk.a
                public final Object invoke(Object obj, Object obj2) {
                    return LinkTableComposableKt.PreviewLinkTablePendingAlertComposable$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PreviewLinkTablePendingAlertComposable$lambda$0(int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        PreviewLinkTablePendingAlertComposable(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static final void PreviewLinkTablePendingComposable(Composer composer, final int i) throws NoWhenBranchMatchedException {
        Composer composerD = composer.D(1355522737);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(1355522737, i, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.PreviewLinkTablePendingComposable (LinkTableComposable.kt:271)");
            }
            LinkTableComposableContent(null, new LinkTableUiState.PendingToLink(false, 1, null), null, null, composerD, 0, 13);
            if (d.P()) {
                d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk.f
                public final Object invoke(Object obj, Object obj2) {
                    return LinkTableComposableKt.PreviewLinkTablePendingComposable$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit PreviewLinkTablePendingComposable$lambda$0(int i, Composer composer, int i2) throws NoWhenBranchMatchedException {
        PreviewLinkTablePendingComposable(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    private static final void SectionTitle(Composer composer, final int i) {
        Composer composer2;
        Composer composerD = composer.D(952461146);
        if (composerD.g(i != 0, i & 1)) {
            if (d.P()) {
                d.Y(952461146, i, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.SectionTitle (LinkTableComposable.kt:232)");
            }
            Modifier.a aVar = Modifier.a;
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function1() { // from class: pk.i
                    public final Object invoke(Object obj) {
                        return LinkTableComposableKt.SectionTitle$lambda$0$0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF = u.f(aVar, false, (Function1) objO, 1, (Object) null);
            d0 d0VarB = b3.b(i.a.j(), e.a.i(), composerD, 48);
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
            q3.b(composerA, d0VarB, aVar2.e());
            q3.b(composerA, c0VarI, aVar2.g());
            Function2 function2B = aVar2.b();
            if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE, aVar2.f());
            f3 f3Var = f3.a;
            d1.c(b3.d.c(R.drawable.icon_priority_seating, composerD, 0), (String) null, g3.r(o2.r(aVar, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(16), BitmapDescriptorFactory.HUE_RED, 11, (Object) null), h.h(24)), (e) null, (u2.h) null, BitmapDescriptorFactory.HUE_RED, (j0) null, composerD, 432, 120);
            composer2 = composerD;
            af.g(ViewKt.localize((Context) composerD.p(AndroidCompositionLocals_androidKt.g()), "checkout.title.link_order.text"), (Modifier) null, a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, w.f(20), (y) null, (k3.d0) null, m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composer2, 24576, 0, 261994);
            composer2.l();
            if (d.P()) {
                d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk.j
                public final Object invoke(Object obj, Object obj2) {
                    return LinkTableComposableKt.SectionTitle$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionTitle$lambda$0$0(f0 f0Var) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        d3.d0.d0(f0Var, AutomationID.CHECKOUT_TEXT_FULFILLMENT_LOCATION_TITLE.getValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SectionTitle$lambda$2(int i, Composer composer, int i2) {
        SectionTitle(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:27:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:50:0x0134  */
    /* JADX WARN: Code duplicated, block: B:53:0x0140  */
    /* JADX WARN: Code duplicated, block: B:54:0x0144  */
    /* JADX WARN: Code duplicated, block: B:59:0x0171  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0245  */
    /* JADX WARN: Code duplicated, block: B:68:0x0315  */
    /* JADX WARN: Code duplicated, block: B:69:0x0317  */
    /* JADX WARN: Code duplicated, block: B:76:0x0328  */
    /* JADX WARN: Code duplicated, block: B:79:0x034a  */
    /* JADX WARN: Code duplicated, block: B:82:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:84:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:87:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    private static final void Composable(final LinkTableUiState.Linked linked, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function1;
        boolean z;
        d3 d3VarF;
        Function0<Unit> function2;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        Object objO;
        Composer.a aVar;
        int i4;
        Function0<Unit> function3;
        Object objO2;
        boolean z2;
        Object objO3;
        final Function0<Unit> function4;
        Object objO4;
        Object objO5;
        Composer composerD = composer.D(-943420425);
        if ((i & 6) == 0) {
            i3 = i | (composerD.changed(linked) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 1;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= composerD.R(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i5 != 0) {
                    objO5 = composerD.O();
                    if (objO5 == Composer.a.a()) {
                        objO5 = new Function0() { // from class: pk.k
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerD.I(objO5);
                    }
                    function2 = (Function0) objO5;
                } else {
                    function2 = function1;
                }
                if (d.P()) {
                    d.Y(-943420425, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.Composable (LinkTableComposable.kt:167)");
                }
                Context context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                e.a aVar2 = e.a;
                e.c cVarI = aVar2.i();
                Modifier.a aVar3 = Modifier.a;
                i iVar = i.a;
                d0 d0VarB = b3.b(iVar.j(), cVarI, composerD, 48);
                iHashCode = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI = composerD.i();
                Modifier modifierE = c.e(composerD, aVar3);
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
                q3.b(composerA, d0VarB, aVar4.e());
                q3.b(composerA, c0VarI, aVar4.g());
                function2B = aVar4.b();
                if (!composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar4.f());
                Modifier modifierC = e3.c(f3.a, aVar3, 1.0f, false, 2, (Object) null);
                d0 d0VarA = b0.a(iVar.k(), aVar2.k(), composerD, 0);
                iHashCode2 = Long.hashCode(g.b(composerD, 0));
                c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = c.e(composerD, modifierC);
                function0A2 = aVar4.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.C()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarA, aVar4.e());
                q3.b(composerA2, c0VarI2, aVar4.g());
                function2B2 = aVar4.b();
                if (!composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                    composerA2.I(Integer.valueOf(iHashCode2));
                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                }
                q3.b(composerA2, modifierE2, aVar4.f());
                androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.a;
                float f = 16;
                Modifier modifierR = o2.r(aVar3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f), BitmapDescriptorFactory.HUE_RED, 11, (Object) null);
                objO = composerD.O();
                aVar = Composer.a;
                if (objO == aVar.a()) {
                    objO = new Function1() { // from class: pk.m
                        public final Object invoke(Object obj) {
                            return LinkTableComposableKt.Composable$lambda$8$0$0$0((f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF = u.f(modifierR, false, (Function1) objO, 1, (Object) null);
                String strLocalize = ViewKt.localize(context, "link_order.description.linked.text");
                l lVarB = m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
                long jF = w.f(18);
                long jA = a.a(j70.c.hyperion_slate_900, composerD, 0);
                r3.v.a aVar5 = r3.v.a;
                i4 = i3;
                function3 = function2;
                af.g(strLocalize, modifierF, jA, (i3) null, jF, (y) null, (k3.d0) null, lVarB, 0L, (r3.k) null, (j) null, 0L, aVar5.b(), false, 1, 0, (Function1) null, (z2) null, composerD, 24576, 24960, 241512);
                objO2 = composerD.O();
                if (objO2 == aVar.a()) {
                    objO2 = new Function1() { // from class: pk.n
                        public final Object invoke(Object obj) {
                            return LinkTableComposableKt.Composable$lambda$8$0$1$0((f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierR2 = o2.r(o2.p(u.f(aVar3, false, (Function1) objO2, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, h.h(8), 1, (Object) null), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f), BitmapDescriptorFactory.HUE_RED, 11, (Object) null);
                StringBuilder sb = new StringBuilder();
                sb.append(ViewKt.localize(context, "link_order.label.linked_number.text") + " ");
                sb.append(linked.getTableNumber());
                af.g(sb.toString(), modifierR2, a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, w.f(24), (y) null, (k3.d0) null, m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, aVar5.b(), false, 0, 0, (Function1) null, (z2) null, composerD, 24576, 384, 257896);
                Modifier modifierR3 = o2.r(aVar3, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f), BitmapDescriptorFactory.HUE_RED, 11, (Object) null);
                if ((i4 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO3 = composerD.O();
                if (!z2 || objO3 == aVar.a()) {
                    function4 = function3;
                    objO3 = new Function0() { // from class: pk.o
                        public final Object invoke() {
                            return LinkTableComposableKt.Composable$lambda$8$0$3$0(function4);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    function4 = function3;
                }
                Modifier modifierJ = z.j(modifierR3, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
                objO4 = composerD.O();
                if (objO4 == aVar.a()) {
                    objO4 = new Function1() { // from class: pk.p
                        public final Object invoke(Object obj) {
                            return LinkTableComposableKt.Composable$lambda$8$0$4$0((f0) obj);
                        }
                    };
                    composerD.I(objO4);
                }
                Function0<Unit> function5 = function4;
                af.g(ViewKt.localize(context, "link_order.cta.edit.text"), u.f(modifierJ, false, (Function1) objO4, 1, (Object) null), a.a(com.disney.hkdlcore.R.color.hyperion_blue_700, composerD, 0), (i3) null, w.f(14), (y) null, (k3.d0) null, m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 24576, 0, 261992);
                composerD = composerD;
                composerD.l();
                LinkTableImage(composerD, 0);
                composerD.l();
                if (d.P()) {
                    d.X();
                }
                function1 = function5;
            } else {
                composerD.r();
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: pk.q
                    public final Object invoke(Object obj, Object obj2) {
                        return LinkTableComposableKt.Composable$lambda$9(linked, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i5 != 0) {
                objO5 = composerD.O();
                if (objO5 == Composer.a.a()) {
                    objO5 = new Function0() { // from class: pk.k
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerD.I(objO5);
                }
                function2 = (Function0) objO5;
            } else {
                function2 = function1;
            }
            if (d.P()) {
                d.Y(-943420425, i3, -1, "com.disney.commerce.hkdlcommercelib.features.linktable.Composable (LinkTableComposable.kt:167)");
            }
            Context context2 = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            e.a aVar6 = e.a;
            e.c cVarI2 = aVar6.i();
            Modifier.a aVar7 = Modifier.a;
            i iVar2 = i.a;
            d0 d0VarB2 = b3.b(iVar2.j(), cVarI2, composerD, 48);
            iHashCode = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = c.e(composerD, aVar7);
            w2.g.a aVar8 = w2.g.y0;
            function0A = aVar8.a();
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
            q3.b(composerA, d0VarB2, aVar8.e());
            q3.b(composerA, c0VarI3, aVar8.g());
            function2B = aVar8.b();
            if (!composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE3, aVar8.f());
            Modifier modifierC2 = e3.c(f3.a, aVar7, 1.0f, false, 2, (Object) null);
            d0 d0VarA2 = b0.a(iVar2.k(), aVar6.k(), composerD, 0);
            iHashCode2 = Long.hashCode(g.b(composerD, 0));
            c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = c.e(composerD, modifierC2);
            function0A2 = aVar8.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.C()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarA2, aVar8.e());
            q3.b(composerA2, c0VarI4, aVar8.g());
            function2B2 = aVar8.b();
            if (!composerA2.C()) {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            } else {
                composerA2.I(Integer.valueOf(iHashCode2));
                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
            }
            q3.b(composerA2, modifierE4, aVar8.f());
            androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.a;
            float f2 = 16;
            Modifier modifierR4 = o2.r(aVar7, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f2), BitmapDescriptorFactory.HUE_RED, 11, (Object) null);
            objO = composerD.O();
            aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = new Function1() { // from class: pk.m
                    public final Object invoke(Object obj) {
                        return LinkTableComposableKt.Composable$lambda$8$0$0$0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF2 = u.f(modifierR4, false, (Function1) objO, 1, (Object) null);
            String strLocalize2 = ViewKt.localize(context2, "link_order.description.linked.text");
            l lVarB2 = m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jF2 = w.f(18);
            long jA2 = a.a(j70.c.hyperion_slate_900, composerD, 0);
            r3.v.a aVar9 = r3.v.a;
            i4 = i3;
            function3 = function2;
            af.g(strLocalize2, modifierF2, jA2, (i3) null, jF2, (y) null, (k3.d0) null, lVarB2, 0L, (r3.k) null, (j) null, 0L, aVar9.b(), false, 1, 0, (Function1) null, (z2) null, composerD, 24576, 24960, 241512);
            objO2 = composerD.O();
            if (objO2 == aVar.a()) {
                objO2 = new Function1() { // from class: pk.n
                    public final Object invoke(Object obj) {
                        return LinkTableComposableKt.Composable$lambda$8$0$1$0((f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierR5 = o2.r(o2.p(u.f(aVar7, false, (Function1) objO2, 1, (Object) null), BitmapDescriptorFactory.HUE_RED, h.h(8), 1, (Object) null), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f2), BitmapDescriptorFactory.HUE_RED, 11, (Object) null);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ViewKt.localize(context2, "link_order.label.linked_number.text") + " ");
            sb2.append(linked.getTableNumber());
            af.g(sb2.toString(), modifierR5, a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, w.f(24), (y) null, (k3.d0) null, m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, aVar9.b(), false, 0, 0, (Function1) null, (z2) null, composerD, 24576, 384, 257896);
            Modifier modifierR6 = o2.r(aVar7, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, h.h(f2), BitmapDescriptorFactory.HUE_RED, 11, (Object) null);
            if ((i4 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            objO3 = composerD.O();
            if (z2) {
                function4 = function3;
                objO3 = new Function0() { // from class: pk.o
                    public final Object invoke() {
                        return LinkTableComposableKt.Composable$lambda$8$0$3$0(function4);
                    }
                };
                composerD.I(objO3);
            } else {
                function4 = function3;
                objO3 = new Function0() { // from class: pk.o
                    public final Object invoke() {
                        return LinkTableComposableKt.Composable$lambda$8$0$3$0(function4);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierJ2 = z.j(modifierR6, false, (String) null, (d3.j) null, (e0.m) null, (Function0) objO3, 15, (Object) null);
            objO4 = composerD.O();
            if (objO4 == aVar.a()) {
                objO4 = new Function1() { // from class: pk.p
                    public final Object invoke(Object obj) {
                        return LinkTableComposableKt.Composable$lambda$8$0$4$0((f0) obj);
                    }
                };
                composerD.I(objO4);
            }
            Function0<Unit> function6 = function4;
            af.g(ViewKt.localize(context2, "link_order.cta.edit.text"), u.f(modifierJ2, false, (Function1) objO4, 1, (Object) null), a.a(com.disney.hkdlcore.R.color.hyperion_blue_700, composerD, 0), (i3) null, w.f(14), (y) null, (k3.d0) null, m.b(new k[]{s.b(com.disney.hkdlcore.R.font.inspiretwdc_heavy, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 24576, 0, 261992);
            composerD = composerD;
            composerD.l();
            LinkTableImage(composerD, 0);
            composerD.l();
            if (d.P()) {
                d.X();
            }
            function1 = function6;
        } else {
            composerD.r();
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: pk.q
                public final Object invoke(Object obj, Object obj2) {
                    return LinkTableComposableKt.Composable$lambda$9(linked, function1, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
