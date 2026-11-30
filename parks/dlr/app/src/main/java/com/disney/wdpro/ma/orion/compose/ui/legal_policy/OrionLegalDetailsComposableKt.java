package com.disney.wdpro.ma.orion.compose.ui.legal_policy;

import a0.v2;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.s2;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.t;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.x1;
import c1.a5;
import c1.g5;
import c1.h1;
import c1.h5;
import c1.k0;
import c1.l4;
import c1.oa;
import com.disney.wdpro.ma.jetpack.compose.common.MATextStyleConfig;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import d0.w0;
import g3.u;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import n1.b2;
import n1.b3;
import n1.i4;
import n1.j4;
import n1.m;
import n1.v4;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import v1.v;
import x2.d0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a;\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u0011\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0017²\u0006\f\u0010\u0014\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;", "content", "Lkotlin/Function0;", "", "modalDismissStateListener", "Landroidx/compose/ui/graphics/i0;", "scrimColor", "OrionLegalDetailsBottomSheetComposable-ww6aTOc", "(Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;Lkotlin/jvm/functions/Function0;JLn1/m;II)V", "OrionLegalDetailsBottomSheetComposable", "color", "", "visible", "Scrim-Iv8Zu3U", "(JZLn1/m;I)V", "Scrim", "OrionLegalDetailsSheetContentComposable", "(Lcom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalPolicyUiModel;Landroidx/compose/ui/e;Ln1/m;II)V", "skipHalfExpanded", "", "alpha", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionLegalDetailsComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionLegalDetailsComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalDetailsComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 LazyDsl.kt\nandroidx/compose/foundation/lazy/LazyDslKt\n*L\n1#1,247:1\n1282#2,6:248\n1282#2,6:254\n1282#2,3:267\n1285#2,3:271\n1282#2,6:274\n1282#2,6:280\n1282#2,6:287\n1282#2,6:342\n607#3:260\n604#3,6:261\n605#4:270\n113#5:286\n113#5:293\n113#5:331\n113#5:332\n113#5:333\n113#5:334\n113#5:335\n87#6:294\n84#6,9:295\n94#6:339\n80#7,6:304\n87#7,3:319\n90#7,2:328\n94#7:338\n391#8,9:310\n400#8:330\n401#8,2:336\n4360#9,6:322\n85#10:340\n85#10:341\n204#11,13:348\n*S KotlinDebug\n*F\n+ 1 OrionLegalDetailsComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/legal_policy/OrionLegalDetailsComposableKt\n*L\n51#1:248,6\n54#1:254,6\n59#1:267,3\n59#1:271,3\n61#1:274,6\n65#1:280,6\n102#1:287,6\n132#1:342,6\n59#1:260\n59#1:261,6\n59#1:270\n78#1:286\n115#1:293\n120#1:331\n123#1:332\n124#1:333\n127#1:334\n129#1:335\n113#1:294\n113#1:295,9\n113#1:339\n113#1:304,6\n113#1:319,3\n113#1:328,2\n113#1:338\n113#1:310,9\n113#1:330\n113#1:336,2\n113#1:322,6\n54#1:340\n95#1:341\n134#1:348,13\n*E\n"})
public final class OrionLegalDetailsComposableKt {
    /* JADX WARN: Code duplicated, block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:48:0x008a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00db  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:77:0x0117  */
    /* JADX WARN: Code duplicated, block: B:82:0x013b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0152  */
    /* JADX WARN: Code duplicated, block: B:86:0x0154  */
    /* JADX WARN: Code duplicated, block: B:91:0x0162  */
    /* JADX WARN: Code duplicated, block: B:94:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:96:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:99:0x01d2  */
    /* JADX INFO: renamed from: OrionLegalDetailsBottomSheetComposable-ww6aTOc, reason: not valid java name */
    public static final void m303OrionLegalDetailsBottomSheetComposableww6aTOc(@Nullable androidx.compose.ui.e eVar, @NotNull final OrionLegalPolicyUiModel orionLegalPolicyUiModel, @Nullable Function0<Unit> function0, long j, @Nullable m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar2;
        int i3;
        Function0<Unit> function1;
        long jC;
        boolean z;
        m mVar2;
        final androidx.compose.ui.e eVar3;
        final Function0<Unit> function2;
        final long j2;
        w3 w3VarC;
        Object objN;
        Function0<Unit> function3;
        Object objN2;
        m.a aVar;
        final g5 g5VarH;
        Object objN3;
        final p0 p0Var;
        boolean zP;
        Object objN4;
        boolean z2;
        boolean z3;
        Object objN5;
        int i4;
        Intrinsics.checkNotNullParameter(orionLegalPolicyUiModel, "content");
        m mVarA = mVar.A(-1690424699);
        int i5 = i2 & 1;
        if (i5 != 0) {
            i3 = i | 6;
            eVar2 = eVar;
        } else if ((i & 6) == 0) {
            eVar2 = eVar;
            i3 = (mVarA.changed(eVar2) ? 4 : 2) | i;
        } else {
            eVar2 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(orionLegalPolicyUiModel) ? 32 : 16;
        }
        int i6 = i2 & 4;
        if (i6 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= mVarA.P(function1) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    jC = j;
                    if (mVarA.x(jC)) {
                        i4 = 2048;
                    }
                    i3 |= i4;
                } else {
                    jC = j;
                }
                i4 = Defaults.RESPONSE_BODY_LIMIT;
                i3 |= i4;
            } else {
                jC = j;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA.e(z, i3 & 1)) {
                mVarA.Q();
                if ((i & 1) != 0 || mVarA.p()) {
                    if (i5 != 0) {
                        eVar3 = androidx.compose.ui.e.a;
                    } else {
                        eVar3 = eVar2;
                    }
                    if (i6 != 0) {
                        objN = mVarA.N();
                        if (objN == m.a.a()) {
                            objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.b
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            mVarA.G(objN);
                        }
                        function1 = (Function0) objN;
                    }
                    if ((i2 & 8) != 0) {
                        jC = l4.a.c(mVarA, l4.d);
                        i3 &= -7169;
                    }
                } else {
                    mVarA.n();
                    if ((i2 & 8) != 0) {
                        i3 &= -7169;
                    }
                    eVar3 = eVar2;
                }
                function3 = function1;
                mVarA.H();
                if (w.P()) {
                    w.Y(-1690424699, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsBottomSheetComposable (OrionLegalDetailsComposable.kt:52)");
                }
                objN2 = mVarA.N();
                aVar = m.a;
                if (objN2 == aVar.a()) {
                    objN2 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                    mVarA.G(objN2);
                }
                final long j3 = jC;
                g5VarH = a5.H(h5.Hidden, (a0.k) null, (Function1) null, OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$2((b2) objN2), mVarA, 6, 6);
                objN3 = mVarA.N();
                if (objN3 == aVar.a()) {
                    objN3 = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                    mVarA.G(objN3);
                }
                p0Var = (p0) objN3;
                boolean zO = g5VarH.o();
                zP = mVarA.P(p0Var) | mVarA.P(g5VarH);
                objN4 = mVarA.N();
                if (zP || objN4 == aVar.a()) {
                    objN4 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.c
                        public final Object invoke() {
                            return OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$3$0(p0Var, g5VarH);
                        }
                    };
                    mVarA.G(objN4);
                }
                d.m.g(zO, (Function0) objN4, mVarA, 0, 0);
                boolean zP2 = mVarA.P(g5VarH);
                if ((i3 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zP2 | z2;
                objN5 = mVarA.N();
                if (z3 || objN5 == aVar.a()) {
                    objN5 = new OrionLegalDetailsComposableKt$OrionLegalDetailsBottomSheetComposable$3$1(g5VarH, function3, null);
                    mVarA.G(objN5);
                }
                int i7 = g5.e;
                z0.g(g5VarH, (Function2) objN5, mVarA, i7);
                i0.a aVar2 = i0.b;
                mVar2 = mVarA;
                a5.p(v.e(782870679, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.d
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$5(orionLegalPolicyUiModel, eVar3, (f0) obj, (m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), (androidx.compose.ui.e) null, g5VarH, false, (x1) null, x3.h.h(0), aVar2.i(), 0L, aVar2.i(), v.e(1852467198, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.e
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$6(j3, g5VarH, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar2, 54), mVar2, (i7 << 6) | 907739142, 154);
                if (w.P()) {
                    w.X();
                }
                function2 = function3;
                j2 = j3;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                function2 = function1;
                j2 = jC;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.f
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$7(eVar3, orionLegalPolicyUiModel, function2, j2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                jC = j;
                if (mVarA.x(jC)) {
                    i4 = 2048;
                }
                i3 |= i4;
            } else {
                jC = j;
            }
            i4 = Defaults.RESPONSE_BODY_LIMIT;
            i3 |= i4;
        } else {
            jC = j;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA.e(z, i3 & 1)) {
            mVarA.Q();
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i6 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.b
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    function1 = (Function0) objN;
                }
                if ((i2 & 8) != 0) {
                    jC = l4.a.c(mVarA, l4.d);
                    i3 &= -7169;
                }
            } else {
                if (i5 != 0) {
                    eVar3 = androidx.compose.ui.e.a;
                } else {
                    eVar3 = eVar2;
                }
                if (i6 != 0) {
                    objN = mVarA.N();
                    if (objN == m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.b
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    function1 = (Function0) objN;
                }
                if ((i2 & 8) != 0) {
                    jC = l4.a.c(mVarA, l4.d);
                    i3 &= -7169;
                }
            }
            function3 = function1;
            mVarA.H();
            if (w.P()) {
                w.Y(-1690424699, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsBottomSheetComposable (OrionLegalDetailsComposable.kt:52)");
            }
            objN2 = mVarA.N();
            aVar = m.a;
            if (objN2 == aVar.a()) {
                objN2 = j4.i(Boolean.TRUE, (i4) null, 2, (Object) null);
                mVarA.G(objN2);
            }
            final long j4 = jC;
            g5VarH = a5.H(h5.Hidden, (a0.k) null, (Function1) null, OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$2((b2) objN2), mVarA, 6, 6);
            objN3 = mVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = z0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN3);
            }
            p0Var = (p0) objN3;
            boolean zO2 = g5VarH.o();
            zP = mVarA.P(p0Var) | mVarA.P(g5VarH);
            objN4 = mVarA.N();
            if (zP) {
                objN4 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.c
                    public final Object invoke() {
                        return OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$3$0(p0Var, g5VarH);
                    }
                };
                mVarA.G(objN4);
            } else {
                objN4 = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.c
                    public final Object invoke() {
                        return OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$3$0(p0Var, g5VarH);
                    }
                };
                mVarA.G(objN4);
            }
            d.m.g(zO2, (Function0) objN4, mVarA, 0, 0);
            boolean zP3 = mVarA.P(g5VarH);
            if ((i3 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zP3 | z2;
            objN5 = mVarA.N();
            if (z3) {
                objN5 = new OrionLegalDetailsComposableKt$OrionLegalDetailsBottomSheetComposable$3$1(g5VarH, function3, null);
                mVarA.G(objN5);
            } else {
                objN5 = new OrionLegalDetailsComposableKt$OrionLegalDetailsBottomSheetComposable$3$1(g5VarH, function3, null);
                mVarA.G(objN5);
            }
            int i8 = g5.e;
            z0.g(g5VarH, (Function2) objN5, mVarA, i8);
            i0.a aVar3 = i0.b;
            mVar2 = mVarA;
            a5.p(v.e(782870679, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.d
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$5(orionLegalPolicyUiModel, eVar3, (f0) obj, (m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), (androidx.compose.ui.e) null, g5VarH, false, (x1) null, x3.h.h(0), aVar3.i(), 0L, aVar3.i(), v.e(1852467198, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.e
                public final Object invoke(Object obj, Object obj2) {
                    return OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$6(j4, g5VarH, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVar2, 54), mVar2, (i8 << 6) | 907739142, 154);
            if (w.P()) {
                w.X();
            }
            function2 = function3;
            j2 = j4;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            function2 = function1;
            j2 = jC;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.f
                public final Object invoke(Object obj, Object obj2) {
                    return OrionLegalDetailsComposableKt.OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$7(eVar3, orionLegalPolicyUiModel, function2, j2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$2(b2<Boolean> b2Var) {
        return ((Boolean) b2Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$3$0(p0 p0Var, g5 g5Var) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new OrionLegalDetailsComposableKt$OrionLegalDetailsBottomSheetComposable$2$1$1(g5Var, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$5(OrionLegalPolicyUiModel orionLegalPolicyUiModel, androidx.compose.ui.e eVar, f0 f0Var, m mVar, int i) {
        Intrinsics.checkNotNullParameter(f0Var, "$this$ModalBottomSheetLayout");
        if (mVar.e((i & 17) != 16, i & 1)) {
            if (w.P()) {
                w.Y(782870679, i, -1, "com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsBottomSheetComposable.<anonymous> (OrionLegalDetailsComposable.kt:78)");
            }
            OrionLegalDetailsSheetContentComposable(orionLegalPolicyUiModel, eVar, mVar, 0, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$6(long j, g5 g5Var, m mVar, int i) {
        boolean z = true;
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(1852467198, i, -1, "com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsBottomSheetComposable.<anonymous> (OrionLegalDetailsComposable.kt:80)");
            }
            h5 h5VarK = g5Var.k();
            h5 h5Var = h5.Hidden;
            if (h5VarK == h5Var && g5Var.i() == h5Var) {
                z = false;
            }
            m304ScrimIv8Zu3U(j, z, mVar, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLegalDetailsBottomSheetComposable_ww6aTOc$lambda$7(androidx.compose.ui.e eVar, OrionLegalPolicyUiModel orionLegalPolicyUiModel, Function0 function0, long j, int i, int i2, m mVar, int i3) {
        m303OrionLegalDetailsBottomSheetComposableww6aTOc(eVar, orionLegalPolicyUiModel, function0, j, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0048  */
    /* JADX WARN: Code duplicated, block: B:24:0x004a  */
    /* JADX WARN: Code duplicated, block: B:27:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:47:0x018b  */
    /* JADX WARN: Code duplicated, block: B:48:0x018f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0199  */
    /* JADX WARN: Code duplicated, block: B:53:? A[RETURN, SYNTHETIC] */
    public static final void OrionLegalDetailsSheetContentComposable(@NotNull final OrionLegalPolicyUiModel orionLegalPolicyUiModel, @Nullable androidx.compose.ui.e eVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        androidx.compose.ui.e eVar2;
        boolean z;
        final androidx.compose.ui.e eVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        Intrinsics.checkNotNullParameter(orionLegalPolicyUiModel, "content");
        m mVarA2 = mVar.A(2134946772);
        if ((i & 6) == 0) {
            i3 = i | (mVarA2.P(orionLegalPolicyUiModel) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 == 0) {
            if ((i & 48) == 0) {
                eVar2 = eVar;
                i3 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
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
                if (w.P()) {
                    w.Y(2134946772, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsSheetContentComposable (OrionLegalDetailsComposable.kt:111)");
                }
                androidx.compose.ui.e eVarC = i3.c(i3.b(eVar4, 0.0f, x3.h.h(400), 1, (Object) null), 0.9285714f);
                d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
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
                z4.b(mVarA, d0VarA, aVar.e());
                z4.b(mVarA, i0VarF, aVar.g());
                function2B = aVar.b();
                if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE, aVar.f());
                g0 g0Var = g0.a;
                float f = 8;
                o0.g gVarD = o0.h.d(x3.h.h(f));
                i0.a aVar2 = i0.b;
                eVar3 = eVar4;
                k0.a(i3.i(i3.w(eVar4, x3.h.h(36)), x3.h.h(5)), gVarD, aVar2.k(), 0L, (t) null, 0.0f, ComposableSingletons$OrionLegalDetailsComposableKt.INSTANCE.getLambda$583736557$orion_compose_ui_release(), mVarA2, 1573248, 56);
                l3.a(i3.i(eVar3, x3.h.h(f)), mVarA2, 0);
                float f2 = 16;
                float f3 = 0;
                k0.a((androidx.compose.ui.e) null, o0.h.e(x3.h.h(f2), x3.h.h(f2), x3.h.h(f3), x3.h.h(f3)), aVar2.k(), 0L, (t) null, 0.0f, v.e(-1692542044, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.h
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionLegalDetailsComposableKt.OrionLegalDetailsSheetContentComposable$lambda$0$0(orionLegalPolicyUiModel, eVar3, (m) obj, ((Integer) obj2).intValue());
                    }
                }, mVarA2, 54), mVarA2, 1573248, 57);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA2.n();
                eVar3 = eVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.i
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionLegalDetailsComposableKt.OrionLegalDetailsSheetContentComposable$lambda$1(orionLegalPolicyUiModel, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        eVar2 = eVar;
        if ((i3 & 19) != 18) {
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
            if (w.P()) {
                w.Y(2134946772, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsSheetContentComposable (OrionLegalDetailsComposable.kt:111)");
            }
            androidx.compose.ui.e eVarC2 = i3.c(i3.b(eVar4, 0.0f, x3.h.h(400), 1, (Object) null), 0.9285714f);
            d0 d0VarA2 = c0.a(androidx.compose.foundation.layout.j.a.k(), b2.e.a.g(), mVarA2, 48);
            iHashCode = Long.hashCode(n1.h.b(mVarA2, 0));
            n1.i0 i0VarF2 = mVarA2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarC2);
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
            g0 g0Var2 = g0.a;
            float f4 = 8;
            o0.g gVarD2 = o0.h.d(x3.h.h(f4));
            i0.a aVar4 = i0.b;
            eVar3 = eVar4;
            k0.a(i3.i(i3.w(eVar4, x3.h.h(36)), x3.h.h(5)), gVarD2, aVar4.k(), 0L, (t) null, 0.0f, ComposableSingletons$OrionLegalDetailsComposableKt.INSTANCE.getLambda$583736557$orion_compose_ui_release(), mVarA2, 1573248, 56);
            l3.a(i3.i(eVar3, x3.h.h(f4)), mVarA2, 0);
            float f5 = 16;
            float f6 = 0;
            k0.a((androidx.compose.ui.e) null, o0.h.e(x3.h.h(f5), x3.h.h(f5), x3.h.h(f6), x3.h.h(f6)), aVar4.k(), 0L, (t) null, 0.0f, v.e(-1692542044, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.h
                public final Object invoke(Object obj, Object obj2) {
                    return OrionLegalDetailsComposableKt.OrionLegalDetailsSheetContentComposable$lambda$0$0(orionLegalPolicyUiModel, eVar3, (m) obj, ((Integer) obj2).intValue());
                }
            }, mVarA2, 54), mVarA2, 1573248, 57);
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA2.n();
            eVar3 = eVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.i
                public final Object invoke(Object obj, Object obj2) {
                    return OrionLegalDetailsComposableKt.OrionLegalDetailsSheetContentComposable$lambda$1(orionLegalPolicyUiModel, eVar3, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLegalDetailsSheetContentComposable$lambda$0$0(final OrionLegalPolicyUiModel orionLegalPolicyUiModel, final androidx.compose.ui.e eVar, m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (w.P()) {
                w.Y(-1692542044, i, -1, "com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsSheetContentComposable.<anonymous>.<anonymous> (OrionLegalDetailsComposable.kt:131)");
            }
            b2.e.b bVarG = b2.e.a.g();
            boolean zP = mVar.P(orionLegalPolicyUiModel) | mVar.changed(eVar);
            Object objN = mVar.N();
            if (zP || objN == m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.g
                    public final Object invoke(Object obj) {
                        return OrionLegalDetailsComposableKt.OrionLegalDetailsSheetContentComposable$lambda$0$0$0$0(orionLegalPolicyUiModel, eVar, (LazyListScope) obj);
                    }
                };
                mVar.G(objN);
            }
            LazyDslKt.LazyColumn((androidx.compose.ui.e) null, (LazyListState) null, (s2) null, false, (androidx.compose.foundation.layout.j.m) null, bVarG, (w0) null, false, (OverscrollEffect) null, (Function1) objN, mVar, 196608, 479);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLegalDetailsSheetContentComposable$lambda$0$0$0$0(final OrionLegalPolicyUiModel orionLegalPolicyUiModel, final androidx.compose.ui.e eVar, LazyListScope lazyListScope) {
        Intrinsics.checkNotNullParameter(lazyListScope, "$this$LazyColumn");
        final List<OrionLegalItemUiModel> copy = orionLegalPolicyUiModel.getCopy();
        lazyListScope.items(copy.size(), (Function1) null, new Function1<Integer, Object>() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsComposableKt$OrionLegalDetailsSheetContentComposable$lambda$0$0$0$0$$inlined$itemsIndexed$default$2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                copy.get(i);
                return null;
            }
        }, v.c(2039820996, true, new Function4<i0.h, Integer, m, Integer, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsComposableKt$OrionLegalDetailsSheetContentComposable$lambda$0$0$0$0$$inlined$itemsIndexed$default$3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((i0.h) obj, ((Number) obj2).intValue(), (m) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(i0.h hVar, int i, m mVar, int i2) {
                int i3;
                OrionLegalItemUiModel orionLegalItemUiModel;
                int i4;
                float f;
                int i5;
                TextWithAccessibility textWithAccessibility;
                TextWithAccessibility textWithAccessibility2;
                float f2;
                androidx.compose.ui.e eVarP;
                TextWithAccessibility textWithAccessibility3;
                TextWithAccessibility textWithAccessibility4;
                m mVar2 = mVar;
                if ((i2 & 6) == 0) {
                    i3 = i2 | (mVar2.changed(hVar) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= mVar2.w(i) ? 32 : 16;
                }
                if (!mVar2.e((i3 & 147) != 146, i3 & 1)) {
                    mVar2.n();
                    return;
                }
                if (w.P()) {
                    w.Y(2039820996, i3, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:214)");
                }
                final OrionLegalItemUiModel orionLegalItemUiModel2 = (OrionLegalItemUiModel) copy.get(i);
                mVar2.s(-1263254392);
                MATextStyleConfig productName = orionLegalItemUiModel2.getProductName();
                String text = (productName == null || (textWithAccessibility4 = productName.getTextWithAccessibility()) == null) ? null : textWithAccessibility4.getText();
                if (i == 0) {
                    mVar2.s(-1263240505);
                    oa.l(orionLegalPolicyUiModel.getScreenTitle().getTextWithAccessibility().getText(), p2.q(eVar, orionLegalPolicyUiModel.getScreenTitle().getPadding().getStart-D9Ej5fM(), orionLegalPolicyUiModel.getScreenTitle().getPadding().getTop-D9Ej5fM(), orionLegalPolicyUiModel.getScreenTitle().getPadding().getEnd-D9Ej5fM(), orionLegalPolicyUiModel.getScreenTitle().getPadding().getBottom-D9Ej5fM()), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, orionLegalPolicyUiModel.getScreenTitle().getFontStyle(), mVar, 0, 0, 65532);
                    long j = MAHyperionColors.INSTANCE.getCoolGrey().getColor300-0d7_KjU();
                    MATextStyleConfig productName2 = orionLegalItemUiModel2.getProductName();
                    String text2 = (productName2 == null || (textWithAccessibility3 = productName2.getTextWithAccessibility()) == null) ? null : textWithAccessibility3.getText();
                    if (text2 == null || text2.length() == 0) {
                        f2 = 0.0f;
                        eVarP = eVar;
                    } else {
                        f2 = 0.0f;
                        eVarP = p2.p(eVar, x3.h.h(16), 0.0f, 2, (Object) null);
                    }
                    mVar2 = mVar;
                    h1.b(eVarP, j, 0.0f, 0.0f, mVar2, 0, 12);
                    if (text == null || text.length() <= 0) {
                        f = f2;
                        orionLegalItemUiModel = orionLegalItemUiModel2;
                        i4 = -1268064477;
                        mVar2.s(-1268064477);
                        mVar2.q();
                    } else {
                        mVar2.s(-1262169207);
                        int i6 = orionLegalItemUiModel2.getProductName().getTextAlign-e0LSkKk();
                        androidx.compose.ui.e eVarH = i3.h(p2.q(eVar, orionLegalItemUiModel2.getProductName().getPadding().getStart-D9Ej5fM(), orionLegalItemUiModel2.getProductName().getPadding().getTop-D9Ej5fM(), orionLegalItemUiModel2.getProductName().getPadding().getEnd-D9Ej5fM(), orionLegalItemUiModel2.getProductName().getPadding().getBottom-D9Ej5fM()), f2, 1, (Object) null);
                        boolean zP = mVar2.P(orionLegalItemUiModel2);
                        Object objN = mVar2.N();
                        if (zP || objN == m.a.a()) {
                            objN = new Function1<g3.g0, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsComposableKt$OrionLegalDetailsSheetContentComposable$1$1$1$1$1$1$1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((g3.g0) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(g3.g0 g0Var) {
                                    Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
                                    g3.d0.f0(g0Var, orionLegalItemUiModel2.getProductName().getTextWithAccessibility().getAccessibilityText());
                                }
                            };
                            mVar2.G(objN);
                        }
                        f = f2;
                        orionLegalItemUiModel = orionLegalItemUiModel2;
                        oa.l(text, u.f(eVarH, false, (Function1) objN, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(i6), 0L, 0, false, 0, 0, (Function1) null, orionLegalItemUiModel2.getProductName().getFontStyle(), mVar, 0, 0, 65020);
                        mVar2 = mVar;
                        mVar2.q();
                        i4 = -1268064477;
                    }
                } else {
                    orionLegalItemUiModel = orionLegalItemUiModel2;
                    i4 = -1268064477;
                    f = 0.0f;
                    mVar2.s(-1268064477);
                }
                mVar2.q();
                MATextStyleConfig header = orionLegalItemUiModel.getHeader();
                String text3 = (header == null || (textWithAccessibility2 = header.getTextWithAccessibility()) == null) ? null : textWithAccessibility2.getText();
                if (text3 == null || text3.length() <= 0) {
                    i5 = 1;
                    mVar2.s(i4);
                } else {
                    mVar2.s(-1260973134);
                    int i7 = orionLegalItemUiModel.getHeader().getTextAlign-e0LSkKk();
                    androidx.compose.ui.e eVarH2 = i3.h(p2.q(eVar, orionLegalItemUiModel.getHeader().getPadding().getStart-D9Ej5fM(), orionLegalItemUiModel.getHeader().getPadding().getTop-D9Ej5fM(), orionLegalItemUiModel.getHeader().getPadding().getEnd-D9Ej5fM(), orionLegalItemUiModel.getHeader().getPadding().getBottom-D9Ej5fM()), f, 1, (Object) null);
                    final OrionLegalItemUiModel orionLegalItemUiModel3 = orionLegalItemUiModel;
                    boolean zP2 = mVar2.P(orionLegalItemUiModel3);
                    Object objN2 = mVar2.N();
                    if (zP2 || objN2 == m.a.a()) {
                        objN2 = new Function1<g3.g0, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsComposableKt$OrionLegalDetailsSheetContentComposable$1$1$1$1$1$2$1
                            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                invoke((g3.g0) obj);
                                return Unit.INSTANCE;
                            }

                            public final void invoke(g3.g0 g0Var) {
                                Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
                                g3.d0.f0(g0Var, orionLegalItemUiModel3.getHeader().getTextWithAccessibility().getAccessibilityText());
                            }
                        };
                        mVar2.G(objN2);
                    }
                    i5 = 1;
                    orionLegalItemUiModel = orionLegalItemUiModel3;
                    oa.l(text3, u.f(eVarH2, false, (Function1) objN2, 1, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(i7), 0L, 0, false, 0, 0, (Function1) null, orionLegalItemUiModel3.getHeader().getFontStyle(), mVar, 0, 0, 65020);
                    mVar2 = mVar;
                }
                mVar2.q();
                MATextStyleConfig paragraph = orionLegalItemUiModel.getParagraph();
                String text4 = (paragraph == null || (textWithAccessibility = paragraph.getTextWithAccessibility()) == null) ? null : textWithAccessibility.getText();
                if (text4 == null) {
                    mVar2.s(-1260021590);
                } else {
                    mVar2.s(-1260021589);
                    if (text4.length() > 0) {
                        mVar2.s(682714410);
                        float fH = (text3 == null || text3.length() != 0) ? x3.h.h(5) : x3.h.h(16);
                        float fH2 = orionLegalPolicyUiModel.getCopy().size() == i + 1 ? x3.h.h(16) : x3.h.h(5);
                        int iF = u3.j.b.f();
                        androidx.compose.ui.e eVarH3 = i3.h(p2.q(eVar, orionLegalItemUiModel.getParagraph().getPadding().getStart-D9Ej5fM(), fH, orionLegalItemUiModel.getParagraph().getPadding().getEnd-D9Ej5fM(), fH2), 0.0f, i5, (Object) null);
                        final OrionLegalItemUiModel orionLegalItemUiModel4 = orionLegalItemUiModel;
                        boolean zP3 = mVar2.P(orionLegalItemUiModel4);
                        Object objN3 = mVar2.N();
                        if (zP3 || objN3 == m.a.a()) {
                            objN3 = new Function1<g3.g0, Unit>() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.OrionLegalDetailsComposableKt$OrionLegalDetailsSheetContentComposable$1$1$1$1$1$3$1$1
                                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                                    invoke((g3.g0) obj);
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(g3.g0 g0Var) {
                                    Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
                                    g3.d0.f0(g0Var, orionLegalItemUiModel4.getParagraph().getTextWithAccessibility().getAccessibilityText());
                                }
                            };
                            mVar2.G(objN3);
                        }
                        oa.l(text4, u.f(eVarH3, false, (Function1) objN3, i5, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(iF), 0L, 0, false, 0, 0, (Function1) null, orionLegalItemUiModel4.getParagraph().getFontStyle(), mVar, 0, 0, 65020);
                        mVar2 = mVar;
                    } else {
                        mVar2.s(674603973);
                    }
                    mVar2.q();
                }
                mVar2.q();
                mVar2.q();
                if (w.P()) {
                    w.X();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionLegalDetailsSheetContentComposable$lambda$1(OrionLegalPolicyUiModel orionLegalPolicyUiModel, androidx.compose.ui.e eVar, int i, int i2, m mVar, int i3) {
        OrionLegalDetailsSheetContentComposable(orionLegalPolicyUiModel, eVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: Scrim-Iv8Zu3U, reason: not valid java name */
    private static final void m304ScrimIv8Zu3U(final long j, final boolean z, m mVar, final int i) {
        int i2;
        m mVarA = mVar.A(-1928794886);
        if ((i & 6) == 0) {
            i2 = (mVarA.x(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        int i3 = i2;
        if (mVarA.e((i3 & 19) != 18, i3 & 1)) {
            if (w.P()) {
                w.Y(-1928794886, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.legal_policy.Scrim (OrionLegalDetailsComposable.kt:93)");
            }
            boolean z2 = true;
            final v4 v4VarE = a0.e.e(z ? 1.0f : 0.0f, new v2(0, 0, (a0.e0) null, 7, (DefaultConstructorMarker) null), 0.0f, (String) null, (Function1) null, mVarA, 48, 28);
            androidx.compose.ui.e eVarF = i3.f(androidx.compose.ui.e.a, 0.0f, 1, (Object) null);
            if ((i3 & 14) != 4) {
                z2 = false;
            }
            boolean zChanged = mVarA.changed(v4VarE) | z2;
            Object objN = mVarA.N();
            if (zChanged || objN == m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.j
                    public final Object invoke(Object obj) {
                        return OrionLegalDetailsComposableKt.Scrim_Iv8Zu3U$lambda$1$0(j, v4VarE, (j2.f) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.foundation.w.b(eVarF, (Function1) objN, mVarA, 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.legal_policy.k
                public final Object invoke(Object obj, Object obj2) {
                    return OrionLegalDetailsComposableKt.Scrim_Iv8Zu3U$lambda$2(j, z, i, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float Scrim_Iv8Zu3U$lambda$0(v4<Float> v4Var) {
        return ((Number) v4Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Scrim_Iv8Zu3U$lambda$1$0(long j, v4 v4Var, j2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        j2.f.O1(fVar, j, 0L, 0L, Scrim_Iv8Zu3U$lambda$0(v4Var), (j2.g) null, (j0) null, 0, 118, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Scrim_Iv8Zu3U$lambda$2(long j, boolean z, int i, m mVar, int i2) {
        m304ScrimIv8Zu3U(j, z, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
