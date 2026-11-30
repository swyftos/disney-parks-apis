package com.disney.commerce.hkdlcommercelib.features.voucher;

import android.content.Context;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.R;
import com.disney.hkdlcore.extensions.ViewKt;
import com.disney.hkdlcore.models.ui.EmptyStatus;
import com.disney.hkdlcore.models.ui.EmptyStatusDisplayModel;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import g1.af;
import g3.z2;
import k1.d3;
import k1.k2;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.i3;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007H\u0007¢\u0006\u0002\u0010\b\u001a\r\u0010\t\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\n¨\u0006\u000b"}, d2 = {"ErrorScreen", C4Constants.LogDomain.DEFAULT, "emptyStatus", "Lcom/disney/hkdlcore/models/ui/EmptyStatus;", "displayModel", "Lcom/disney/hkdlcore/models/ui/EmptyStatusDisplayModel;", "onButtonClick", "Lkotlin/Function0;", "(Lcom/disney/hkdlcore/models/ui/EmptyStatus;Lcom/disney/hkdlcore/models/ui/EmptyStatusDisplayModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PreviewErrorScreen", "(Landroidx/compose/runtime/Composer;I)V", "hkdl-commerce-lib_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nErrorScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ErrorScreen.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/ErrorScreenKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,121:1\n75#2:122\n87#3:123\n85#3,8:124\n87#3:183\n84#3,9:184\n94#3:229\n94#3:233\n80#4,6:132\n87#4,3:147\n90#4,2:156\n80#4,6:193\n87#4,3:208\n90#4,2:217\n94#4:228\n94#4:232\n391#5,9:138\n400#5:158\n391#5,9:199\n400#5:219\n401#5,2:226\n401#5,2:230\n4360#6,6:150\n4360#6,6:211\n113#7:159\n113#7:166\n113#7:173\n113#7:174\n113#7:181\n113#7:182\n1282#8,6:160\n1282#8,6:167\n1282#8,6:175\n1282#8,6:220\n1282#8,6:234\n*S KotlinDebug\n*F\n+ 1 ErrorScreen.kt\ncom/disney/commerce/hkdlcommercelib/features/voucher/ErrorScreenKt\n*L\n41#1:122\n42#1:123\n42#1:124,8\n93#1:183\n93#1:184,9\n93#1:229\n42#1:233\n42#1:132,6\n42#1:147,3\n42#1:156,2\n93#1:193,6\n93#1:208,3\n93#1:217,2\n93#1:228\n42#1:232\n42#1:138,9\n42#1:158\n93#1:199,9\n93#1:219\n93#1:226,2\n42#1:230,2\n42#1:150,6\n93#1:211,6\n52#1:159\n63#1:166\n74#1:173\n79#1:174\n92#1:181\n96#1:182\n54#1:160,6\n64#1:167,6\n80#1:175,6\n100#1:220,6\n117#1:234,6\n*E\n"})
public final class ErrorScreenKt {
    /* JADX WARN: Code duplicated, block: B:101:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:103:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:107:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:109:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:112:0x0355  */
    /* JADX WARN: Code duplicated, block: B:113:0x0357  */
    /* JADX WARN: Code duplicated, block: B:115:0x035d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0360  */
    /* JADX WARN: Code duplicated, block: B:119:0x0364  */
    /* JADX WARN: Code duplicated, block: B:120:0x0366  */
    /* JADX WARN: Code duplicated, block: B:122:0x0369  */
    /* JADX WARN: Code duplicated, block: B:124:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:127:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:128:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:131:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:133:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:136:0x040c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0412  */
    /* JADX WARN: Code duplicated, block: B:142:0x041b  */
    /* JADX WARN: Code duplicated, block: B:146:0x0424  */
    /* JADX WARN: Code duplicated, block: B:148:0x042c  */
    /* JADX WARN: Code duplicated, block: B:151:0x0459  */
    /* JADX WARN: Code duplicated, block: B:154:0x046d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0473  */
    /* JADX WARN: Code duplicated, block: B:159:0x047e  */
    /* JADX WARN: Code duplicated, block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:51:0x00de  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:60:0x011b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:74:0x0168  */
    /* JADX WARN: Code duplicated, block: B:79:0x0177  */
    /* JADX WARN: Code duplicated, block: B:88:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:96:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:98:0x02af  */
    public static final void ErrorScreen(final EmptyStatus emptyStatus, EmptyStatusDisplayModel emptyStatusDisplayModel, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        boolean z;
        final EmptyStatusDisplayModel emptyStatusDisplayModel2;
        final Function0<Unit> function2;
        d3 d3VarF;
        Function0<Unit> function3;
        Context context;
        Modifier.a aVar;
        androidx.compose.foundation.layout.i iVar;
        y1.e.a aVar2;
        int iHashCode;
        w2.g.a aVar3;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        androidx.compose.foundation.layout.f0 f0Var;
        String imageContentDescription;
        int i4;
        boolean z2;
        Object objO;
        int i5;
        float f;
        boolean z3;
        Object objO2;
        EmptyStatusDisplayModel emptyStatusDisplayModel3;
        final EmptyStatusDisplayModel emptyStatusDisplayModel4;
        boolean z4;
        Object objO3;
        EmptyStatusDisplayModel emptyStatusDisplayModel5;
        String action;
        Function0<Unit> function4;
        final EmptyStatusDisplayModel emptyStatusDisplayModel6;
        boolean z5;
        int iHashCode2;
        Function0 function0A2;
        Composer composerA2;
        Function2 function2B2;
        boolean z6;
        Object objO4;
        boolean z7;
        final EmptyStatusDisplayModel emptyStatusDisplayModel7 = emptyStatusDisplayModel;
        Intrinsics.checkNotNullParameter(emptyStatus, "emptyStatus");
        Composer composerD = composer.D(-1507199427);
        if ((i & 6) == 0) {
            i3 = (composerD.z(emptyStatus.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerD.changed(emptyStatusDisplayModel7) : composerD.R(emptyStatusDisplayModel7) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= composerD.R(function1) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerD.g(z, i3 & 1)) {
                if (i6 != 0) {
                    emptyStatusDisplayModel7 = null;
                }
                if (i7 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-1507199427, i3, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.ErrorScreen (ErrorScreen.kt:39)");
                }
                context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
                aVar = Modifier.a;
                Modifier modifierD = androidx.compose.foundation.h.d(g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), androidx.compose.ui.graphics.i0.b.j(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
                iVar = androidx.compose.foundation.layout.i.a;
                androidx.compose.foundation.layout.i.f fVarE = iVar.e();
                aVar2 = y1.e.a;
                u2.d0 d0VarA = androidx.compose.foundation.layout.b0.a(fVarE, aVar2.k(), composerD, 6);
                iHashCode = Long.hashCode(k1.g.b(composerD, 0));
                k1.c0 c0VarI = composerD.i();
                Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
                aVar3 = w2.g.y0;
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
                q3.b(composerA, d0VarA, aVar3.e());
                q3.b(composerA, c0VarI, aVar3.g());
                function2B = aVar3.b();
                if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE, aVar3.f());
                f0Var = androidx.compose.foundation.layout.f0.a;
                i2.d dVarC = b3.d.c(emptyStatus.getDrawableID(), composerD, 0);
                if (emptyStatusDisplayModel7 != null || (imageContentDescription = emptyStatusDisplayModel7.getImageContentDescription()) == null) {
                    imageContentDescription = C4Constants.LogDomain.DEFAULT;
                }
                Modifier modifierB = f0Var.b(g3.r(aVar, u3.h.h(240)), aVar2.g());
                i4 = i3 & 112;
                if (i4 != 32 || ((i3 & 64) != 0 && composerD.R(emptyStatusDisplayModel7))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objO = composerD.O();
                if (z2 || objO == Composer.a.a()) {
                    objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h
                        public final Object invoke(Object obj) {
                            return ErrorScreenKt.ErrorScreen$lambda$0$0$0(emptyStatusDisplayModel7, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                i5 = i3;
                androidx.compose.foundation.d1.c(dVarC, imageContentDescription, d3.u.f(modifierB, false, (Function1) objO, 1, (Object) null), (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composerD, 24576, 104);
                String strLocalize = ViewKt.localize(context, emptyStatus.getTitle());
                f = 24;
                Modifier modifierP = o2.p(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                if (i4 != 32 || ((i5 & 64) != 0 && composerD.R(emptyStatusDisplayModel7))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                objO2 = composerD.O();
                if (z3 || objO2 == Composer.a.a()) {
                    objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i
                        public final Object invoke(Object obj) {
                            return ErrorScreenKt.ErrorScreen$lambda$0$1$0(emptyStatusDisplayModel7, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO2);
                }
                Modifier modifierF = d3.u.f(modifierP, false, (Function1) objO2, 1, (Object) null);
                r3.j.a aVar4 = r3.j.b;
                int iA = aVar4.a();
                k3.d0.a aVar5 = k3.d0.b;
                emptyStatusDisplayModel3 = emptyStatusDisplayModel7;
                af.g(strLocalize, modifierF, b3.a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, u3.w.f(24), (k3.y) null, aVar5.c(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(iA), u3.w.f(32), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                j3.a(g3.r(aVar, u3.h.h(8)), composerD, 6);
                String strLocalize2 = ViewKt.localize(context, emptyStatus.getContent());
                Modifier modifierP2 = o2.p(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                if (i4 != 32) {
                    if ((i5 & 64) != 0) {
                        emptyStatusDisplayModel4 = emptyStatusDisplayModel3;
                        if (composerD.R(emptyStatusDisplayModel4)) {
                        }
                        objO3 = composerD.O();
                        if (z4 || objO3 == Composer.a.a()) {
                            objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                                public final Object invoke(Object obj) {
                                    return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO3);
                        }
                        Modifier modifierF2 = d3.u.f(modifierP2, false, (Function1) objO3, 1, (Object) null);
                        int iA2 = aVar4.a();
                        k3.d0 d0VarF = aVar5.f();
                        k3.l lVarB = k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)});
                        long jF = u3.w.f(16);
                        long jF2 = u3.w.f(24);
                        long jA = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                        r3.j jVarH = r3.j.h(iA2);
                        emptyStatusDisplayModel5 = emptyStatusDisplayModel4;
                        af.g(strLocalize2, modifierF2, jA, (i3) null, jF, (k3.y) null, d0VarF, lVarB, 0L, (r3.k) null, jVarH, jF2, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                        composerD = composerD;
                        action = emptyStatus.getAction();
                        if (function3 == null) {
                            function4 = function3;
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            composerD.v(1701142095);
                        } else {
                            if (action == null) {
                                z5 = false;
                            } else {
                                if (action.length() > 0) {
                                    z7 = true;
                                } else {
                                    z7 = false;
                                }
                                if (z7) {
                                    z5 = true;
                                } else {
                                    z5 = false;
                                }
                            }
                            if (z5) {
                                composerD.v(1704856608);
                                j3.a(g3.r(aVar, u3.h.h(f)), composerD, 6);
                                Modifier modifierP3 = o2.p(f0Var.b(aVar, aVar2.g()), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                                u2.d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.k(), composerD, 0);
                                iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                                k1.c0 c0VarI2 = composerD.i();
                                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierP3);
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
                                q3.b(composerA2, c0VarI2, aVar3.g());
                                function2B2 = aVar3.b();
                                if (composerA2.C() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iHashCode2))) {
                                    composerA2.I(Integer.valueOf(iHashCode2));
                                    composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                                }
                                q3.b(composerA2, modifierE2, aVar3.f());
                                if (i4 != 32) {
                                    if ((i5 & 64) != 0 || !composerD.R(emptyStatusDisplayModel6)) {
                                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                                        z6 = false;
                                    }
                                    objO4 = composerD.O();
                                    if (z6 || objO4 == Composer.a.a()) {
                                        objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                            public final Object invoke(Object obj) {
                                                return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                            }
                                        };
                                        composerD.I(objO4);
                                    }
                                    function4 = function3;
                                    LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                                    composerD.l();
                                } else {
                                    emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                                }
                                emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                                z6 = true;
                                objO4 = composerD.O();
                                if (z6) {
                                    objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                        public final Object invoke(Object obj) {
                                            return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                        }
                                    };
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                        public final Object invoke(Object obj) {
                                            return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                        }
                                    };
                                    composerD.I(objO4);
                                }
                                function4 = function3;
                                LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                                composerD.l();
                            } else {
                                function4 = function3;
                                emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                                composerD.v(1701142095);
                            }
                        }
                        composerD.t();
                        composerD.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        function2 = function4;
                        emptyStatusDisplayModel2 = emptyStatusDisplayModel6;
                    } else {
                        emptyStatusDisplayModel4 = emptyStatusDisplayModel3;
                    }
                    z4 = false;
                    objO3 = composerD.O();
                    if (z4) {
                        objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                            public final Object invoke(Object obj) {
                                return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                            public final Object invoke(Object obj) {
                                return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierF3 = d3.u.f(modifierP2, false, (Function1) objO3, 1, (Object) null);
                    int iA3 = aVar4.a();
                    k3.d0 d0VarF2 = aVar5.f();
                    k3.l lVarB2 = k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)});
                    long jF3 = u3.w.f(16);
                    long jF4 = u3.w.f(24);
                    long jA2 = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                    r3.j jVarH2 = r3.j.h(iA3);
                    emptyStatusDisplayModel5 = emptyStatusDisplayModel4;
                    af.g(strLocalize2, modifierF3, jA2, (i3) null, jF3, (k3.y) null, d0VarF2, lVarB2, 0L, (r3.k) null, jVarH2, jF4, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                    composerD = composerD;
                    action = emptyStatus.getAction();
                    if (function3 == null) {
                        function4 = function3;
                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        composerD.v(1701142095);
                    } else {
                        if (action == null) {
                            z5 = false;
                        } else {
                            if (action.length() > 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        }
                        if (z5) {
                            composerD.v(1704856608);
                            j3.a(g3.r(aVar, u3.h.h(f)), composerD, 6);
                            Modifier modifierP4 = o2.p(f0Var.b(aVar, aVar2.g()), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                            u2.d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.k(), composerD, 0);
                            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                            k1.c0 c0VarI3 = composerD.i();
                            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierP4);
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
                            q3.b(composerA2, d0VarA3, aVar3.e());
                            q3.b(composerA2, c0VarI3, aVar3.g());
                            function2B2 = aVar3.b();
                            if (composerA2.C()) {
                                composerA2.I(Integer.valueOf(iHashCode2));
                                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                            } else {
                                composerA2.I(Integer.valueOf(iHashCode2));
                                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                            }
                            q3.b(composerA2, modifierE3, aVar3.f());
                            if (i4 != 32) {
                                if ((i5 & 64) != 0) {
                                }
                                emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                                emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                                z6 = false;
                                objO4 = composerD.O();
                                if (z6) {
                                    objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                        public final Object invoke(Object obj) {
                                            return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                        }
                                    };
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                        public final Object invoke(Object obj) {
                                            return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                        }
                                    };
                                    composerD.I(objO4);
                                }
                                function4 = function3;
                                LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                                composerD.l();
                            } else {
                                emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            }
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            z6 = true;
                            objO4 = composerD.O();
                            if (z6) {
                                objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                    public final Object invoke(Object obj) {
                                        return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            } else {
                                objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                    public final Object invoke(Object obj) {
                                        return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function4 = function3;
                            LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                            composerD.l();
                        } else {
                            function4 = function3;
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            composerD.v(1701142095);
                        }
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function2 = function4;
                    emptyStatusDisplayModel2 = emptyStatusDisplayModel6;
                } else {
                    emptyStatusDisplayModel4 = emptyStatusDisplayModel3;
                }
                z4 = true;
                objO3 = composerD.O();
                if (z4) {
                    objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                        public final Object invoke(Object obj) {
                            return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                        public final Object invoke(Object obj) {
                            return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierF4 = d3.u.f(modifierP2, false, (Function1) objO3, 1, (Object) null);
                int iA4 = aVar4.a();
                k3.d0 d0VarF3 = aVar5.f();
                k3.l lVarB3 = k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)});
                long jF5 = u3.w.f(16);
                long jF6 = u3.w.f(24);
                long jA3 = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                r3.j jVarH3 = r3.j.h(iA4);
                emptyStatusDisplayModel5 = emptyStatusDisplayModel4;
                af.g(strLocalize2, modifierF4, jA3, (i3) null, jF5, (k3.y) null, d0VarF3, lVarB3, 0L, (r3.k) null, jVarH3, jF6, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                composerD = composerD;
                action = emptyStatus.getAction();
                if (function3 == null) {
                    function4 = function3;
                    emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                    composerD.v(1701142095);
                } else {
                    if (action == null) {
                        z5 = false;
                    } else {
                        if (action.length() > 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    if (z5) {
                        composerD.v(1704856608);
                        j3.a(g3.r(aVar, u3.h.h(f)), composerD, 6);
                        Modifier modifierP5 = o2.p(f0Var.b(aVar, aVar2.g()), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                        u2.d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.k(), composerD, 0);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        k1.c0 c0VarI4 = composerD.i();
                        Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierP5);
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
                        q3.b(composerA2, d0VarA4, aVar3.e());
                        q3.b(composerA2, c0VarI4, aVar3.g());
                        function2B2 = aVar3.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE4, aVar3.f());
                        if (i4 != 32) {
                            if ((i5 & 64) != 0) {
                            }
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            z6 = false;
                            objO4 = composerD.O();
                            if (z6) {
                                objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                    public final Object invoke(Object obj) {
                                        return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            } else {
                                objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                    public final Object invoke(Object obj) {
                                        return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function4 = function3;
                            LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                            composerD.l();
                        } else {
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        }
                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        z6 = true;
                        objO4 = composerD.O();
                        if (z6) {
                            objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                public final Object invoke(Object obj) {
                                    return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                public final Object invoke(Object obj) {
                                    return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function4 = function3;
                        LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                        composerD.l();
                    } else {
                        function4 = function3;
                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        composerD.v(1701142095);
                    }
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function2 = function4;
                emptyStatusDisplayModel2 = emptyStatusDisplayModel6;
            } else {
                composerD.r();
                emptyStatusDisplayModel2 = emptyStatusDisplayModel7;
                function2 = function1;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.l
                    public final Object invoke(Object obj, Object obj2) {
                        return ErrorScreenKt.ErrorScreen$lambda$1(emptyStatus, emptyStatusDisplayModel2, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerD.g(z, i3 & 1)) {
            if (i6 != 0) {
                emptyStatusDisplayModel7 = null;
            }
            if (i7 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1507199427, i3, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.ErrorScreen (ErrorScreen.kt:39)");
            }
            context = (Context) composerD.p(AndroidCompositionLocals_androidKt.g());
            aVar = Modifier.a;
            Modifier modifierD2 = androidx.compose.foundation.h.d(g3.f(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), androidx.compose.ui.graphics.i0.b.j(), (androidx.compose.ui.graphics.x1) null, 2, (Object) null);
            iVar = androidx.compose.foundation.layout.i.a;
            androidx.compose.foundation.layout.i.f fVarE2 = iVar.e();
            aVar2 = y1.e.a;
            u2.d0 d0VarA5 = androidx.compose.foundation.layout.b0.a(fVarE2, aVar2.k(), composerD, 6);
            iHashCode = Long.hashCode(k1.g.b(composerD, 0));
            k1.c0 c0VarI5 = composerD.i();
            Modifier modifierE5 = androidx.compose.ui.c.e(composerD, modifierD2);
            aVar3 = w2.g.y0;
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
            q3.b(composerA, d0VarA5, aVar3.e());
            q3.b(composerA, c0VarI5, aVar3.g());
            function2B = aVar3.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE5, aVar3.f());
            f0Var = androidx.compose.foundation.layout.f0.a;
            i2.d dVarC2 = b3.d.c(emptyStatus.getDrawableID(), composerD, 0);
            if (emptyStatusDisplayModel7 != null) {
                imageContentDescription = C4Constants.LogDomain.DEFAULT;
            } else {
                imageContentDescription = C4Constants.LogDomain.DEFAULT;
            }
            Modifier modifierB2 = f0Var.b(g3.r(aVar, u3.h.h(240)), aVar2.g());
            i4 = i3 & 112;
            if (i4 != 32) {
                z2 = true;
            } else {
                z2 = true;
            }
            objO = composerD.O();
            if (z2) {
                objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h
                    public final Object invoke(Object obj) {
                        return ErrorScreenKt.ErrorScreen$lambda$0$0$0(emptyStatusDisplayModel7, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            } else {
                objO = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.h
                    public final Object invoke(Object obj) {
                        return ErrorScreenKt.ErrorScreen$lambda$0$0$0(emptyStatusDisplayModel7, (d3.f0) obj);
                    }
                };
                composerD.I(objO);
            }
            i5 = i3;
            androidx.compose.foundation.d1.c(dVarC2, imageContentDescription, d3.u.f(modifierB2, false, (Function1) objO, 1, (Object) null), (y1.e) null, u2.h.a.e(), BitmapDescriptorFactory.HUE_RED, (androidx.compose.ui.graphics.j0) null, composerD, 24576, 104);
            String strLocalize3 = ViewKt.localize(context, emptyStatus.getTitle());
            f = 24;
            Modifier modifierP6 = o2.p(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
            if (i4 != 32) {
                z3 = true;
            } else {
                z3 = true;
            }
            objO2 = composerD.O();
            if (z3) {
                objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i
                    public final Object invoke(Object obj) {
                        return ErrorScreenKt.ErrorScreen$lambda$0$1$0(emptyStatusDisplayModel7, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            } else {
                objO2 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.i
                    public final Object invoke(Object obj) {
                        return ErrorScreenKt.ErrorScreen$lambda$0$1$0(emptyStatusDisplayModel7, (d3.f0) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierF5 = d3.u.f(modifierP6, false, (Function1) objO2, 1, (Object) null);
            r3.j.a aVar6 = r3.j.b;
            int iA5 = aVar6.a();
            k3.d0.a aVar7 = k3.d0.b;
            emptyStatusDisplayModel3 = emptyStatusDisplayModel7;
            af.g(strLocalize3, modifierF5, b3.a.a(j70.c.hyperion_slate_900, composerD, 0), (i3) null, u3.w.f(24), (k3.y) null, aVar7.c(), k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_black, (k3.d0) null, 0, 0, 14, (Object) null)}), 0L, (r3.k) null, r3.j.h(iA5), u3.w.f(32), 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
            j3.a(g3.r(aVar, u3.h.h(8)), composerD, 6);
            String strLocalize4 = ViewKt.localize(context, emptyStatus.getContent());
            Modifier modifierP7 = o2.p(g3.h(aVar, BitmapDescriptorFactory.HUE_RED, 1, (Object) null), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
            if (i4 != 32) {
                if ((i5 & 64) != 0) {
                    emptyStatusDisplayModel4 = emptyStatusDisplayModel3;
                    if (composerD.R(emptyStatusDisplayModel4)) {
                    }
                    objO3 = composerD.O();
                    if (z4) {
                        objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                            public final Object invoke(Object obj) {
                                return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    } else {
                        objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                            public final Object invoke(Object obj) {
                                return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO3);
                    }
                    Modifier modifierF6 = d3.u.f(modifierP7, false, (Function1) objO3, 1, (Object) null);
                    int iA6 = aVar6.a();
                    k3.d0 d0VarF4 = aVar7.f();
                    k3.l lVarB4 = k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)});
                    long jF7 = u3.w.f(16);
                    long jF8 = u3.w.f(24);
                    long jA4 = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                    r3.j jVarH4 = r3.j.h(iA6);
                    emptyStatusDisplayModel5 = emptyStatusDisplayModel4;
                    af.g(strLocalize4, modifierF6, jA4, (i3) null, jF7, (k3.y) null, d0VarF4, lVarB4, 0L, (r3.k) null, jVarH4, jF8, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                    composerD = composerD;
                    action = emptyStatus.getAction();
                    if (function3 == null) {
                        function4 = function3;
                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        composerD.v(1701142095);
                    } else {
                        if (action == null) {
                            z5 = false;
                        } else {
                            if (action.length() > 0) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (z7) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        }
                        if (z5) {
                            composerD.v(1704856608);
                            j3.a(g3.r(aVar, u3.h.h(f)), composerD, 6);
                            Modifier modifierP8 = o2.p(f0Var.b(aVar, aVar2.g()), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                            u2.d0 d0VarA6 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.k(), composerD, 0);
                            iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                            k1.c0 c0VarI6 = composerD.i();
                            Modifier modifierE6 = androidx.compose.ui.c.e(composerD, modifierP8);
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
                            q3.b(composerA2, d0VarA6, aVar3.e());
                            q3.b(composerA2, c0VarI6, aVar3.g());
                            function2B2 = aVar3.b();
                            if (composerA2.C()) {
                                composerA2.I(Integer.valueOf(iHashCode2));
                                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                            } else {
                                composerA2.I(Integer.valueOf(iHashCode2));
                                composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                            }
                            q3.b(composerA2, modifierE6, aVar3.f());
                            if (i4 != 32) {
                                if ((i5 & 64) != 0) {
                                }
                                emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                                emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                                z6 = false;
                                objO4 = composerD.O();
                                if (z6) {
                                    objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                        public final Object invoke(Object obj) {
                                            return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                        }
                                    };
                                    composerD.I(objO4);
                                } else {
                                    objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                        public final Object invoke(Object obj) {
                                            return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                        }
                                    };
                                    composerD.I(objO4);
                                }
                                function4 = function3;
                                LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                                composerD.l();
                            } else {
                                emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            }
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            z6 = true;
                            objO4 = composerD.O();
                            if (z6) {
                                objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                    public final Object invoke(Object obj) {
                                        return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            } else {
                                objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                    public final Object invoke(Object obj) {
                                        return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function4 = function3;
                            LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                            composerD.l();
                        } else {
                            function4 = function3;
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            composerD.v(1701142095);
                        }
                    }
                    composerD.t();
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    function2 = function4;
                    emptyStatusDisplayModel2 = emptyStatusDisplayModel6;
                } else {
                    emptyStatusDisplayModel4 = emptyStatusDisplayModel3;
                }
                z4 = false;
                objO3 = composerD.O();
                if (z4) {
                    objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                        public final Object invoke(Object obj) {
                            return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                } else {
                    objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                        public final Object invoke(Object obj) {
                            return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                        }
                    };
                    composerD.I(objO3);
                }
                Modifier modifierF7 = d3.u.f(modifierP7, false, (Function1) objO3, 1, (Object) null);
                int iA7 = aVar6.a();
                k3.d0 d0VarF5 = aVar7.f();
                k3.l lVarB5 = k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)});
                long jF9 = u3.w.f(16);
                long jF10 = u3.w.f(24);
                long jA5 = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
                r3.j jVarH5 = r3.j.h(iA7);
                emptyStatusDisplayModel5 = emptyStatusDisplayModel4;
                af.g(strLocalize4, modifierF7, jA5, (i3) null, jF9, (k3.y) null, d0VarF5, lVarB5, 0L, (r3.k) null, jVarH5, jF10, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
                composerD = composerD;
                action = emptyStatus.getAction();
                if (function3 == null) {
                    function4 = function3;
                    emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                    composerD.v(1701142095);
                } else {
                    if (action == null) {
                        z5 = false;
                    } else {
                        if (action.length() > 0) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    if (z5) {
                        composerD.v(1704856608);
                        j3.a(g3.r(aVar, u3.h.h(f)), composerD, 6);
                        Modifier modifierP9 = o2.p(f0Var.b(aVar, aVar2.g()), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                        u2.d0 d0VarA7 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.k(), composerD, 0);
                        iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                        k1.c0 c0VarI7 = composerD.i();
                        Modifier modifierE7 = androidx.compose.ui.c.e(composerD, modifierP9);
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
                        q3.b(composerA2, d0VarA7, aVar3.e());
                        q3.b(composerA2, c0VarI7, aVar3.g());
                        function2B2 = aVar3.b();
                        if (composerA2.C()) {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        } else {
                            composerA2.I(Integer.valueOf(iHashCode2));
                            composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                        }
                        q3.b(composerA2, modifierE7, aVar3.f());
                        if (i4 != 32) {
                            if ((i5 & 64) != 0) {
                            }
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                            z6 = false;
                            objO4 = composerD.O();
                            if (z6) {
                                objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                    public final Object invoke(Object obj) {
                                        return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            } else {
                                objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                    public final Object invoke(Object obj) {
                                        return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                    }
                                };
                                composerD.I(objO4);
                            }
                            function4 = function3;
                            LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                            composerD.l();
                        } else {
                            emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        }
                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        z6 = true;
                        objO4 = composerD.O();
                        if (z6) {
                            objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                public final Object invoke(Object obj) {
                                    return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                public final Object invoke(Object obj) {
                                    return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function4 = function3;
                        LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                        composerD.l();
                    } else {
                        function4 = function3;
                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        composerD.v(1701142095);
                    }
                }
                composerD.t();
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                function2 = function4;
                emptyStatusDisplayModel2 = emptyStatusDisplayModel6;
            } else {
                emptyStatusDisplayModel4 = emptyStatusDisplayModel3;
            }
            z4 = true;
            objO3 = composerD.O();
            if (z4) {
                objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                    public final Object invoke(Object obj) {
                        return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            } else {
                objO3 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.j
                    public final Object invoke(Object obj) {
                        return ErrorScreenKt.ErrorScreen$lambda$0$2$0(emptyStatusDisplayModel4, (d3.f0) obj);
                    }
                };
                composerD.I(objO3);
            }
            Modifier modifierF8 = d3.u.f(modifierP7, false, (Function1) objO3, 1, (Object) null);
            int iA8 = aVar6.a();
            k3.d0 d0VarF6 = aVar7.f();
            k3.l lVarB6 = k3.m.b(new k3.k[]{k3.s.b(R.font.inspiretwdc_roman, (k3.d0) null, 0, 0, 14, (Object) null)});
            long jF11 = u3.w.f(16);
            long jF12 = u3.w.f(24);
            long jA6 = b3.a.a(j70.c.hyperion_slate_900, composerD, 0);
            r3.j jVarH6 = r3.j.h(iA8);
            emptyStatusDisplayModel5 = emptyStatusDisplayModel4;
            af.g(strLocalize4, modifierF8, jA6, (i3) null, jF11, (k3.y) null, d0VarF6, lVarB6, 0L, (r3.k) null, jVarH6, jF12, 0, false, 0, 0, (Function1) null, (z2) null, composerD, 1597440, 48, 258856);
            composerD = composerD;
            action = emptyStatus.getAction();
            if (function3 == null) {
                function4 = function3;
                emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                composerD.v(1701142095);
            } else {
                if (action == null) {
                    z5 = false;
                } else {
                    if (action.length() > 0) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
                if (z5) {
                    composerD.v(1704856608);
                    j3.a(g3.r(aVar, u3.h.h(f)), composerD, 6);
                    Modifier modifierP10 = o2.p(f0Var.b(aVar, aVar2.g()), u3.h.h(f), BitmapDescriptorFactory.HUE_RED, 2, (Object) null);
                    u2.d0 d0VarA8 = androidx.compose.foundation.layout.b0.a(iVar.k(), aVar2.k(), composerD, 0);
                    iHashCode2 = Long.hashCode(k1.g.b(composerD, 0));
                    k1.c0 c0VarI8 = composerD.i();
                    Modifier modifierE8 = androidx.compose.ui.c.e(composerD, modifierP10);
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
                    q3.b(composerA2, d0VarA8, aVar3.e());
                    q3.b(composerA2, c0VarI8, aVar3.g());
                    function2B2 = aVar3.b();
                    if (composerA2.C()) {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        composerA2.I(Integer.valueOf(iHashCode2));
                        composerA2.e(Integer.valueOf(iHashCode2), function2B2);
                    }
                    q3.b(composerA2, modifierE8, aVar3.f());
                    if (i4 != 32) {
                        if ((i5 & 64) != 0) {
                        }
                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                        z6 = false;
                        objO4 = composerD.O();
                        if (z6) {
                            objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                public final Object invoke(Object obj) {
                                    return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO4);
                        } else {
                            objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                                public final Object invoke(Object obj) {
                                    return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                                }
                            };
                            composerD.I(objO4);
                        }
                        function4 = function3;
                        LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                        composerD.l();
                    } else {
                        emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                    }
                    emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                    z6 = true;
                    objO4 = composerD.O();
                    if (z6) {
                        objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                            public final Object invoke(Object obj) {
                                return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    } else {
                        objO4 = new Function1() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.k
                            public final Object invoke(Object obj) {
                                return ErrorScreenKt.ErrorScreen$lambda$0$3$0$0(emptyStatusDisplayModel6, (d3.f0) obj);
                            }
                        };
                        composerD.I(objO4);
                    }
                    function4 = function3;
                    LargeButtonKt.LargeButton(d3.u.f(aVar, false, (Function1) objO4, 1, (Object) null), ButtonStyle.Secondary.INSTANCE, ViewKt.localize(context, action), false, function4, composerD, ((i5 << 6) & 57344) | 48, 8);
                    composerD.l();
                } else {
                    function4 = function3;
                    emptyStatusDisplayModel6 = emptyStatusDisplayModel5;
                    composerD.v(1701142095);
                }
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            function2 = function4;
            emptyStatusDisplayModel2 = emptyStatusDisplayModel6;
        } else {
            composerD.r();
            emptyStatusDisplayModel2 = emptyStatusDisplayModel7;
            function2 = function1;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.l
                public final Object invoke(Object obj, Object obj2) {
                    return ErrorScreenKt.ErrorScreen$lambda$1(emptyStatus, emptyStatusDisplayModel2, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorScreen$lambda$0$0$0(EmptyStatusDisplayModel emptyStatusDisplayModel, d3.f0 f0Var) {
        String imageContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (emptyStatusDisplayModel == null || (imageContentDescription = emptyStatusDisplayModel.getImageContentDescription()) == null) {
            imageContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, imageContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorScreen$lambda$0$1$0(EmptyStatusDisplayModel emptyStatusDisplayModel, d3.f0 f0Var) {
        String titleContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (emptyStatusDisplayModel == null || (titleContentDescription = emptyStatusDisplayModel.getTitleContentDescription()) == null) {
            titleContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, titleContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorScreen$lambda$0$2$0(EmptyStatusDisplayModel emptyStatusDisplayModel, d3.f0 f0Var) {
        String descriptionContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (emptyStatusDisplayModel == null || (descriptionContentDescription = emptyStatusDisplayModel.getDescriptionContentDescription()) == null) {
            descriptionContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, descriptionContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorScreen$lambda$0$3$0$0(EmptyStatusDisplayModel emptyStatusDisplayModel, d3.f0 f0Var) {
        String buttonContentDescription;
        Intrinsics.checkNotNullParameter(f0Var, "$this$semantics");
        if (emptyStatusDisplayModel == null || (buttonContentDescription = emptyStatusDisplayModel.getButtonContentDescription()) == null) {
            buttonContentDescription = C4Constants.LogDomain.DEFAULT;
        }
        d3.d0.d0(f0Var, buttonContentDescription);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ErrorScreen$lambda$1(EmptyStatus emptyStatus, EmptyStatusDisplayModel emptyStatusDisplayModel, Function0 function0, int i, int i2, Composer composer, int i3) {
        ErrorScreen(emptyStatus, emptyStatusDisplayModel, function0, composer, k2.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewErrorScreen(Composer composer, final int i) {
        Composer composerD = composer.D(-1683556408);
        if (composerD.g(i != 0, i & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1683556408, i, -1, "com.disney.commerce.hkdlcommercelib.features.voucher.PreviewErrorScreen (ErrorScreen.kt:113)");
            }
            EmptyStatus emptyStatus = EmptyStatus.SystemError;
            Object objO = composerD.O();
            if (objO == Composer.a.a()) {
                objO = new Function0() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.m
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerD.I(objO);
            }
            ErrorScreen(emptyStatus, null, (Function0) objO, composerD, 390, 2);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.commerce.hkdlcommercelib.features.voucher.n
                public final Object invoke(Object obj, Object obj2) {
                    return ErrorScreenKt.PreviewErrorScreen$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewErrorScreen$lambda$1(int i, Composer composer, int i2) {
        PreviewErrorScreen(composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }
}
