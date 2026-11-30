package com.disney.wdpro.ma.orion.compose.ui.experiences.modify;

import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import c1.l0;
import c1.oa;
import c1.s6;
import c1.v0;
import com.disney.wdpro.ma.jetpack.compose.composable.button.MAHyperionColorSelectionStates;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionThemeKt;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.orion.compose.ui.common.MAPeptasiaColorStatesListComposableKt;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b3;
import n1.v4;
import n1.w3;
import n1.x2;
import n1.z4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001ae\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a5\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u0019\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u000f\u0010\u001b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001b\u0010\u001a\u001a\u000f\u0010\u001c\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001c\u0010\u001a\u001a\u000f\u0010\u001d\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u001d\u0010\u001a¨\u0006\u001e²\u0006\f\u0010\u0015\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/e;", "modifier", "Lkotlin/Function0;", "", "onClick", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusActionItemTextConfiguration;", "textConfiguration", "Lj3/e;", "infoText", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusActionItemPeptasiaIconConfiguration;", "iconConfiguration", "Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusActionItemCtaConfiguration;", "ctaConfiguration", "", "isEnabled", "", "contentDescription", "OrionGPlusStandByActionItemComposable", "(Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function0;Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusActionItemTextConfiguration;Lj3/e;Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusActionItemPeptasiaIconConfiguration;Lcom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusActionItemCtaConfiguration;ZLjava/lang/String;Ln1/m;II)V", "Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;", "colorStates", "isPressed", "content", "ProvideCtaTextColor", "(Lcom/disney/wdpro/ma/jetpack/compose/composable/button/MAHyperionColorSelectionStates;ZZLkotlin/jvm/functions/Function2;Ln1/m;I)V", "PreviewStandByLineWithCtaEnabled", "(Ln1/m;I)V", "PreviewStandByLineWithoutCtaEnabled", "PreviewGPlusLLEnabled", "PreviewGPlusLLDisabled", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGPlusStandByActionItemComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGPlusStandByActionItemComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusStandByActionItemComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 AnnotatedString.kt\nandroidx/compose/ui/text/AnnotatedStringKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,310:1\n1282#2,6:311\n1282#2,6:330\n1282#2,6:349\n1282#2,6:362\n1282#2,6:375\n1282#2,6:495\n1282#2,6:514\n1282#2,6:521\n1574#3:317\n1394#3,6:318\n1394#3,6:324\n1574#3:336\n1394#3,6:337\n1394#3,6:343\n1574#3:355\n1394#3,6:356\n1574#3:368\n1394#3,6:369\n85#4:381\n87#5:382\n83#5,10:383\n94#5:513\n80#6,6:393\n87#6,3:408\n90#6,2:417\n80#6,6:429\n87#6,3:444\n90#6,2:453\n80#6,6:467\n87#6,3:482\n90#6,2:491\n94#6:503\n94#6:508\n94#6:512\n391#7,9:399\n400#7:419\n391#7,9:435\n400#7:455\n391#7,9:473\n400#7:493\n401#7,2:501\n401#7,2:506\n401#7,2:510\n4360#8,6:411\n4360#8,6:447\n4360#8,6:485\n99#9:420\n97#9,8:421\n99#9:456\n95#9,10:457\n106#9:504\n106#9:509\n113#10:494\n113#10:505\n113#10:520\n*S KotlinDebug\n*F\n+ 1 OrionGPlusStandByActionItemComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/experiences/modify/OrionGPlusStandByActionItemComposableKt\n*L\n56#1:311,6\n204#1:330,6\n236#1:349,6\n265#1:362,6\n291#1:375,6\n85#1:495,6\n100#1:514,6\n117#1:521,6\n211#1:317\n213#1:318,6\n222#1:324,6\n240#1:336\n242#1:337,6\n251#1:343,6\n275#1:355\n277#1:356,6\n301#1:368\n303#1:369,6\n57#1:381\n64#1:382\n64#1:383,10\n64#1:513\n64#1:393,6\n64#1:408,3\n64#1:417,2\n65#1:429,6\n65#1:444,3\n65#1:453,2\n70#1:467,6\n70#1:482,3\n70#1:491,2\n70#1:503\n65#1:508\n64#1:512\n64#1:399,9\n64#1:419\n65#1:435,9\n65#1:455\n70#1:473,9\n70#1:493\n70#1:501,2\n65#1:506,2\n64#1:510,2\n64#1:411,6\n65#1:447,6\n70#1:485,6\n65#1:420\n65#1:421,8\n70#1:456\n70#1:457,10\n70#1:504\n65#1:509\n74#1:494\n97#1:505\n116#1:520\n*E\n"})
public final class OrionGPlusStandByActionItemComposableKt {
    /* JADX WARN: Code duplicated, block: B:101:0x0121  */
    /* JADX WARN: Code duplicated, block: B:104:0x0136  */
    /* JADX WARN: Code duplicated, block: B:107:0x018c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0197  */
    /* JADX WARN: Code duplicated, block: B:112:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0093 A[PHI: r12
  0x0093: PHI (r12v14 int) = (r12v0 int), (r12v6 int), (r12v7 int) binds: [B:46:0x0091, B:56:0x00ab, B:55:0x00a8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:52:0x009d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0102  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105  */
    /* JADX WARN: Code duplicated, block: B:89:0x0109  */
    /* JADX WARN: Code duplicated, block: B:91:0x010c  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:95:0x0114  */
    /* JADX WARN: Code duplicated, block: B:97:0x0117  */
    /* JADX WARN: Code duplicated, block: B:98:0x0119  */
    public static final void OrionGPlusStandByActionItemComposable(@Nullable androidx.compose.ui.e eVar, @NotNull final Function0<Unit> function0, @NotNull final OrionGPlusActionItemTextConfiguration orionGPlusActionItemTextConfiguration, @NotNull final j3.e eVar2, @Nullable OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration, @Nullable OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration, boolean z, @Nullable String str, @Nullable n1.m mVar, final int i, final int i2) {
        androidx.compose.ui.e eVar3;
        int i3;
        OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration2;
        int i4;
        int i5;
        boolean zP;
        int i6;
        boolean z2;
        int i7;
        int i8;
        int i9;
        boolean z3;
        n1.m mVar2;
        final OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration2;
        final androidx.compose.ui.e eVar4;
        final OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration3;
        final boolean z4;
        final String str2;
        w3 w3VarC;
        androidx.compose.ui.e eVar5;
        final OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration3;
        boolean z5;
        String str3;
        Object objN;
        Intrinsics.checkNotNullParameter(function0, "onClick");
        Intrinsics.checkNotNullParameter(orionGPlusActionItemTextConfiguration, "textConfiguration");
        Intrinsics.checkNotNullParameter(eVar2, "infoText");
        n1.m mVarA = mVar.A(802888298);
        int i10 = i2 & 1;
        if (i10 != 0) {
            i3 = i | 6;
            eVar3 = eVar;
        } else if ((i & 6) == 0) {
            eVar3 = eVar;
            i3 = (mVarA.changed(eVar3) ? 4 : 2) | i;
        } else {
            eVar3 = eVar;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= mVarA.changed(orionGPlusActionItemTextConfiguration) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i3 |= mVarA.changed(eVar2) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        int i11 = i2 & 16;
        if (i11 == 0) {
            if ((i & 24576) == 0) {
                orionGPlusActionItemPeptasiaIconConfiguration2 = orionGPlusActionItemPeptasiaIconConfiguration;
                i3 |= mVarA.changed(orionGPlusActionItemPeptasiaIconConfiguration2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            i5 = 196608;
            if (i4 == 0) {
                i3 |= i5;
            } else if ((196608 & i) == 0) {
                if ((262144 & i) == 0) {
                    zP = mVarA.changed(orionGPlusActionItemCtaConfiguration);
                } else {
                    zP = mVarA.P(orionGPlusActionItemCtaConfiguration);
                }
                if (zP) {
                    i5 = 131072;
                } else {
                    i5 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i5;
            }
            i6 = i2 & 64;
            if (i6 != 0) {
                if ((1572864 & i) == 0) {
                    z2 = z;
                    if (mVarA.t(z2)) {
                        i7 = 1048576;
                    } else {
                        i7 = 524288;
                    }
                    i3 |= i7;
                }
                i8 = i2 & Gestures.TYPE_LONG_PRESS;
                if (i8 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (mVarA.changed(str)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i3 & 4793491) != 4793490) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (mVarA.e(z3, i3 & 1)) {
                    if (i10 != 0) {
                        eVar5 = androidx.compose.ui.e.a;
                    } else {
                        eVar5 = eVar3;
                    }
                    if (i11 != 0) {
                        orionGPlusActionItemPeptasiaIconConfiguration2 = null;
                    }
                    if (i4 != 0) {
                        orionGPlusActionItemCtaConfiguration3 = null;
                    } else {
                        orionGPlusActionItemCtaConfiguration3 = orionGPlusActionItemCtaConfiguration;
                    }
                    if (i6 != 0) {
                        z5 = true;
                    } else {
                        z5 = z2;
                    }
                    if (i8 != 0) {
                        str3 = null;
                    } else {
                        str3 = str;
                    }
                    if (n1.w.P()) {
                        n1.w.Y(802888298, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusStandByActionItemComposable (OrionGPlusStandByActionItemComposable.kt:54)");
                    }
                    objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = f0.l.a();
                        mVarA.G(objN);
                    }
                    final f0.m mVar3 = (f0.m) objN;
                    final v4 v4VarA = f0.p.a(mVar3, mVarA, 6);
                    int i12 = i3;
                    final OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration4 = orionGPlusActionItemPeptasiaIconConfiguration2;
                    final boolean z6 = z5;
                    OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration4 = orionGPlusActionItemCtaConfiguration3;
                    String str4 = str3;
                    androidx.compose.ui.e eVar6 = eVar5;
                    mVar2 = mVarA;
                    OrionActionItemComposableKt.OrionActionItemComposable(i3.h(eVar5, 0.0f, 1, (Object) null), null, function0, z6, null, mVar3, str4, 0L, v1.v.e(-1058592822, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.v
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$2(orionGPlusActionItemCtaConfiguration3, orionGPlusActionItemPeptasiaIconConfiguration4, orionGPlusActionItemTextConfiguration, mVar3, z6, v4VarA, eVar2, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                        }
                    }, mVarA, 54), mVar2, ((i12 << 3) & 896) | 100859904 | ((i12 >> 9) & 7168) | (3670016 & (i12 >> 3)), 146);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                    z4 = z6;
                    eVar4 = eVar6;
                    orionGPlusActionItemPeptasiaIconConfiguration3 = orionGPlusActionItemPeptasiaIconConfiguration4;
                    str2 = str4;
                    orionGPlusActionItemCtaConfiguration2 = orionGPlusActionItemCtaConfiguration4;
                } else {
                    mVar2 = mVarA;
                    mVar2.n();
                    orionGPlusActionItemCtaConfiguration2 = orionGPlusActionItemCtaConfiguration;
                    eVar4 = eVar3;
                    orionGPlusActionItemPeptasiaIconConfiguration3 = orionGPlusActionItemPeptasiaIconConfiguration2;
                    z4 = z2;
                    str2 = str;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.w
                        public final Object invoke(Object obj, Object obj2) {
                            return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$3(eVar4, function0, orionGPlusActionItemTextConfiguration, eVar2, orionGPlusActionItemPeptasiaIconConfiguration3, orionGPlusActionItemCtaConfiguration2, z4, str2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 1572864;
            z2 = z;
            i8 = i2 & Gestures.TYPE_LONG_PRESS;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (mVarA.changed(str)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i10 != 0) {
                    eVar5 = androidx.compose.ui.e.a;
                } else {
                    eVar5 = eVar3;
                }
                if (i11 != 0) {
                    orionGPlusActionItemPeptasiaIconConfiguration2 = null;
                }
                if (i4 != 0) {
                    orionGPlusActionItemCtaConfiguration3 = null;
                } else {
                    orionGPlusActionItemCtaConfiguration3 = orionGPlusActionItemCtaConfiguration;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (n1.w.P()) {
                    n1.w.Y(802888298, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusStandByActionItemComposable (OrionGPlusStandByActionItemComposable.kt:54)");
                }
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = f0.l.a();
                    mVarA.G(objN);
                }
                final f0.m mVar4 = (f0.m) objN;
                final v4 v4VarA2 = f0.p.a(mVar4, mVarA, 6);
                int i13 = i3;
                final OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration5 = orionGPlusActionItemPeptasiaIconConfiguration2;
                final boolean z7 = z5;
                OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration5 = orionGPlusActionItemCtaConfiguration3;
                String str5 = str3;
                androidx.compose.ui.e eVar7 = eVar5;
                mVar2 = mVarA;
                OrionActionItemComposableKt.OrionActionItemComposable(i3.h(eVar5, 0.0f, 1, (Object) null), null, function0, z7, null, mVar4, str5, 0L, v1.v.e(-1058592822, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.v
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$2(orionGPlusActionItemCtaConfiguration3, orionGPlusActionItemPeptasiaIconConfiguration5, orionGPlusActionItemTextConfiguration, mVar4, z7, v4VarA2, eVar2, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVar2, ((i13 << 3) & 896) | 100859904 | ((i13 >> 9) & 7168) | (3670016 & (i13 >> 3)), 146);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z7;
                eVar4 = eVar7;
                orionGPlusActionItemPeptasiaIconConfiguration3 = orionGPlusActionItemPeptasiaIconConfiguration5;
                str2 = str5;
                orionGPlusActionItemCtaConfiguration2 = orionGPlusActionItemCtaConfiguration5;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                orionGPlusActionItemCtaConfiguration2 = orionGPlusActionItemCtaConfiguration;
                eVar4 = eVar3;
                orionGPlusActionItemPeptasiaIconConfiguration3 = orionGPlusActionItemPeptasiaIconConfiguration2;
                z4 = z2;
                str2 = str;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.w
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$3(eVar4, function0, orionGPlusActionItemTextConfiguration, eVar2, orionGPlusActionItemPeptasiaIconConfiguration3, orionGPlusActionItemCtaConfiguration2, z4, str2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        orionGPlusActionItemPeptasiaIconConfiguration2 = orionGPlusActionItemPeptasiaIconConfiguration;
        i4 = i2 & 32;
        i5 = 196608;
        if (i4 == 0) {
            i3 |= i5;
        } else if ((196608 & i) == 0) {
            if ((262144 & i) == 0) {
                zP = mVarA.changed(orionGPlusActionItemCtaConfiguration);
            } else {
                zP = mVarA.P(orionGPlusActionItemCtaConfiguration);
            }
            if (zP) {
                i5 = 131072;
            } else {
                i5 = Streams.DEFAULT_BUFFER_SIZE;
            }
            i3 |= i5;
        }
        i6 = i2 & 64;
        if (i6 != 0) {
            if ((1572864 & i) == 0) {
                z2 = z;
                if (mVarA.t(z2)) {
                    i7 = 1048576;
                } else {
                    i7 = 524288;
                }
                i3 |= i7;
            }
            i8 = i2 & Gestures.TYPE_LONG_PRESS;
            if (i8 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (mVarA.changed(str)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i3 & 4793491) != 4793490) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (mVarA.e(z3, i3 & 1)) {
                if (i10 != 0) {
                    eVar5 = androidx.compose.ui.e.a;
                } else {
                    eVar5 = eVar3;
                }
                if (i11 != 0) {
                    orionGPlusActionItemPeptasiaIconConfiguration2 = null;
                }
                if (i4 != 0) {
                    orionGPlusActionItemCtaConfiguration3 = null;
                } else {
                    orionGPlusActionItemCtaConfiguration3 = orionGPlusActionItemCtaConfiguration;
                }
                if (i6 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                if (i8 != 0) {
                    str3 = null;
                } else {
                    str3 = str;
                }
                if (n1.w.P()) {
                    n1.w.Y(802888298, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusStandByActionItemComposable (OrionGPlusStandByActionItemComposable.kt:54)");
                }
                objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = f0.l.a();
                    mVarA.G(objN);
                }
                final f0.m mVar5 = (f0.m) objN;
                final v4 v4VarA3 = f0.p.a(mVar5, mVarA, 6);
                int i14 = i3;
                final OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration6 = orionGPlusActionItemPeptasiaIconConfiguration2;
                final boolean z8 = z5;
                OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration6 = orionGPlusActionItemCtaConfiguration3;
                String str6 = str3;
                androidx.compose.ui.e eVar8 = eVar5;
                mVar2 = mVarA;
                OrionActionItemComposableKt.OrionActionItemComposable(i3.h(eVar5, 0.0f, 1, (Object) null), null, function0, z8, null, mVar5, str6, 0L, v1.v.e(-1058592822, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.v
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$2(orionGPlusActionItemCtaConfiguration3, orionGPlusActionItemPeptasiaIconConfiguration6, orionGPlusActionItemTextConfiguration, mVar5, z8, v4VarA3, eVar2, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                    }
                }, mVarA, 54), mVar2, ((i14 << 3) & 896) | 100859904 | ((i14 >> 9) & 7168) | (3670016 & (i14 >> 3)), 146);
                if (n1.w.P()) {
                    n1.w.X();
                }
                z4 = z8;
                eVar4 = eVar8;
                orionGPlusActionItemPeptasiaIconConfiguration3 = orionGPlusActionItemPeptasiaIconConfiguration6;
                str2 = str6;
                orionGPlusActionItemCtaConfiguration2 = orionGPlusActionItemCtaConfiguration6;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                orionGPlusActionItemCtaConfiguration2 = orionGPlusActionItemCtaConfiguration;
                eVar4 = eVar3;
                orionGPlusActionItemPeptasiaIconConfiguration3 = orionGPlusActionItemPeptasiaIconConfiguration2;
                z4 = z2;
                str2 = str;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.w
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$3(eVar4, function0, orionGPlusActionItemTextConfiguration, eVar2, orionGPlusActionItemPeptasiaIconConfiguration3, orionGPlusActionItemCtaConfiguration2, z4, str2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 1572864;
        z2 = z;
        i8 = i2 & Gestures.TYPE_LONG_PRESS;
        if (i8 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (mVarA.changed(str)) {
                i9 = 8388608;
            } else {
                i9 = 4194304;
            }
            i3 |= i9;
        }
        if ((i3 & 4793491) != 4793490) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (mVarA.e(z3, i3 & 1)) {
            if (i10 != 0) {
                eVar5 = androidx.compose.ui.e.a;
            } else {
                eVar5 = eVar3;
            }
            if (i11 != 0) {
                orionGPlusActionItemPeptasiaIconConfiguration2 = null;
            }
            if (i4 != 0) {
                orionGPlusActionItemCtaConfiguration3 = null;
            } else {
                orionGPlusActionItemCtaConfiguration3 = orionGPlusActionItemCtaConfiguration;
            }
            if (i6 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            if (i8 != 0) {
                str3 = null;
            } else {
                str3 = str;
            }
            if (n1.w.P()) {
                n1.w.Y(802888298, i3, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusStandByActionItemComposable (OrionGPlusStandByActionItemComposable.kt:54)");
            }
            objN = mVarA.N();
            if (objN == n1.m.a.a()) {
                objN = f0.l.a();
                mVarA.G(objN);
            }
            final f0.m mVar6 = (f0.m) objN;
            final v4 v4VarA4 = f0.p.a(mVar6, mVarA, 6);
            int i15 = i3;
            final OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration7 = orionGPlusActionItemPeptasiaIconConfiguration2;
            final boolean z9 = z5;
            OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration7 = orionGPlusActionItemCtaConfiguration3;
            String str7 = str3;
            androidx.compose.ui.e eVar9 = eVar5;
            mVar2 = mVarA;
            OrionActionItemComposableKt.OrionActionItemComposable(i3.h(eVar5, 0.0f, 1, (Object) null), null, function0, z9, null, mVar6, str7, 0L, v1.v.e(-1058592822, true, new Function3() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.v
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$2(orionGPlusActionItemCtaConfiguration3, orionGPlusActionItemPeptasiaIconConfiguration7, orionGPlusActionItemTextConfiguration, mVar6, z9, v4VarA4, eVar2, (f3) obj, (n1.m) obj2, ((Integer) obj3).intValue());
                }
            }, mVarA, 54), mVar2, ((i15 << 3) & 896) | 100859904 | ((i15 >> 9) & 7168) | (3670016 & (i15 >> 3)), 146);
            if (n1.w.P()) {
                n1.w.X();
            }
            z4 = z9;
            eVar4 = eVar9;
            orionGPlusActionItemPeptasiaIconConfiguration3 = orionGPlusActionItemPeptasiaIconConfiguration7;
            str2 = str7;
            orionGPlusActionItemCtaConfiguration2 = orionGPlusActionItemCtaConfiguration7;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            orionGPlusActionItemCtaConfiguration2 = orionGPlusActionItemCtaConfiguration;
            eVar4 = eVar3;
            orionGPlusActionItemPeptasiaIconConfiguration3 = orionGPlusActionItemPeptasiaIconConfiguration2;
            z4 = z2;
            str2 = str;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.w
                public final Object invoke(Object obj, Object obj2) {
                    return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$3(eVar4, function0, orionGPlusActionItemTextConfiguration, eVar2, orionGPlusActionItemPeptasiaIconConfiguration3, orionGPlusActionItemCtaConfiguration2, z4, str2, i, i2, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean OrionGPlusStandByActionItemComposable$lambda$1(v4<Boolean> v4Var) {
        return ((Boolean) v4Var.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionGPlusStandByActionItemComposable$lambda$2(final OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration, OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration, OrionGPlusActionItemTextConfiguration orionGPlusActionItemTextConfiguration, f0.m mVar, boolean z, v4 v4Var, final j3.e eVar, f3 f3Var, n1.m mVar2, int i) {
        int i2;
        boolean z2;
        Intrinsics.checkNotNullParameter(f3Var, "$this$OrionActionItemComposable");
        if (mVar2.e((i & 17) != 16, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-1058592822, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusStandByActionItemComposable.<anonymous> (OrionGPlusStandByActionItemComposable.kt:63)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            androidx.compose.foundation.layout.j jVar = androidx.compose.foundation.layout.j.a;
            androidx.compose.foundation.layout.j.m mVarK = jVar.k();
            b2.e.a aVar2 = b2.e.a;
            x2.d0 d0VarA = androidx.compose.foundation.layout.c0.a(mVarK, aVar2.k(), mVar2, 0);
            int iHashCode = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF = mVar2.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar2, aVar);
            z2.g.a aVar3 = z2.g.k0;
            Function0 function0A = aVar3.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A);
            } else {
                mVar2.g();
            }
            n1.m mVarA = z4.a(mVar2);
            z4.b(mVarA, d0VarA, aVar3.e());
            z4.b(mVarA, i0VarF, aVar3.g());
            Function2 function2B = aVar3.b();
            if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE, aVar3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
            androidx.compose.ui.e eVarH = i3.h(aVar, 0.0f, 1, (Object) null);
            x2.d0 d0VarB = c3.b(jVar.h(), aVar2.l(), mVar2, 6);
            int iHashCode2 = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF2 = mVar2.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar2, eVarH);
            Function0 function0A2 = aVar3.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A2);
            } else {
                mVar2.g();
            }
            n1.m mVarA2 = z4.a(mVar2);
            z4.b(mVarA2, d0VarB, aVar3.e());
            z4.b(mVarA2, i0VarF2, aVar3.g());
            Function2 function2B2 = aVar3.b();
            if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE2, aVar3.f());
            g3 g3Var = g3.a;
            x2.d0 d0VarB2 = c3.b(jVar.j(), aVar2.l(), mVar2, 0);
            int iHashCode3 = Long.hashCode(n1.h.b(mVar2, 0));
            n1.i0 i0VarF3 = mVar2.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar2, aVar);
            Function0 function0A3 = aVar3.a();
            if (mVar2.B() == null) {
                n1.h.d();
            }
            mVar2.k();
            if (mVar2.z()) {
                mVar2.T(function0A3);
            } else {
                mVar2.g();
            }
            n1.m mVarA3 = z4.a(mVar2);
            z4.b(mVarA3, d0VarB2, aVar3.e());
            z4.b(mVarA3, i0VarF3, aVar3.g());
            Function2 function2B3 = aVar3.b();
            if (mVarA3.z() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iHashCode3))) {
                mVarA3.G(Integer.valueOf(iHashCode3));
                mVarA3.c(Integer.valueOf(iHashCode3), function2B3);
            }
            z4.b(mVarA3, eVarE3, aVar3.f());
            if (orionGPlusActionItemPeptasiaIconConfiguration == null) {
                mVar2.s(-373537507);
                mVar2.q();
                i2 = 8;
            } else {
                mVar2.s(-373537506);
                i2 = 8;
                MAPeptasiaColorStatesListComposableKt.MAPeptasiaColorStatesListComposable(p2.r(aVar, 0.0f, 0.0f, x3.h.h(8), 0.0f, 11, (Object) null), orionGPlusActionItemPeptasiaIconConfiguration.getPeptasiaText(), null, orionGPlusActionItemPeptasiaIconConfiguration.getSize(), null, mVar, z, null, mVar2, 196614, 148);
                Unit unit = Unit.INSTANCE;
                mVar2.q();
            }
            mVar2.s(1096344072);
            String text = orionGPlusActionItemTextConfiguration.getText();
            Object objN = mVar2.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.s
                    public final Object invoke(Object obj) {
                        return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$2$0$0$0$1$0$0((g3.g0) obj);
                    }
                };
                mVar2.G(objN);
            }
            int i3 = i2;
            oa.l(text, g3.u.c(aVar, (Function1) objN), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, orionGPlusActionItemTextConfiguration.getFontWeight(), orionGPlusActionItemTextConfiguration.getFontSize(), androidx.compose.ui.graphics.i0.b.j(), (n3.m) null, Integer.valueOf(orionGPlusActionItemTextConfiguration.getLineHeight()), 8, (Object) null), mVar2, 0, 0, 65532);
            Unit unit2 = Unit.INSTANCE;
            mVar2.q();
            mVar2.i();
            if (orionGPlusActionItemCtaConfiguration == null) {
                mVar2.s(1405507920);
                mVar2.q();
                z2 = true;
            } else {
                mVar2.s(1405507921);
                l3.a(i3.w(aVar, x3.h.h(i3)), mVar2, 6);
                z2 = true;
                ProvideCtaTextColor(orionGPlusActionItemCtaConfiguration.getColorStates(), z, OrionGPlusStandByActionItemComposable$lambda$1(v4Var), v1.v.e(1513309639, true, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.t
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$2$0$0$1$0(orionGPlusActionItemCtaConfiguration, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                }, mVar2, 54), mVar2, MAHyperionColorSelectionStates.$stable | 3072);
                mVar2.q();
            }
            mVar2.i();
            MAHyperionThemeKt.MAHyperionTheme((l0) null, (MAHyperionTypography) null, (s6) null, v1.v.e(-192297749, z2, new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.u
                public final Object invoke(Object obj, Object obj2) {
                    return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$2$0$1(eVar, (n1.m) obj, ((Integer) obj2).intValue());
                }
            }, mVar2, 54), mVar2, 3072, 7);
            mVar2.i();
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar2.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionGPlusStandByActionItemComposable$lambda$2$0$0$0$1$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionGPlusStandByActionItemComposable$lambda$2$0$0$1$0(OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1513309639, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusStandByActionItemComposable.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OrionGPlusStandByActionItemComposable.kt:98)");
            }
            androidx.compose.ui.e.a aVar = androidx.compose.ui.e.a;
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.z
                    public final Object invoke(Object obj) {
                        return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$2$0$0$1$0$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            oa.l(orionGPlusActionItemCtaConfiguration.getText(), g3.u.c(aVar, (Function1) objN), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, u3.j.h(u3.j.b.b()), 0L, 0, false, 0, 0, (Function1) null, MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, orionGPlusActionItemCtaConfiguration.getFontWeight(), orionGPlusActionItemCtaConfiguration.getFontSize(), androidx.compose.ui.graphics.i0.b.j(), (n3.m) null, (Integer) null, 24, (Object) null), mVar, 0, 0, 65020);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionGPlusStandByActionItemComposable$lambda$2$0$0$1$0$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionGPlusStandByActionItemComposable$lambda$2$0$1(j3.e eVar, n1.m mVar, int i) {
        if (mVar.e((i & 3) != 2, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-192297749, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.OrionGPlusStandByActionItemComposable.<anonymous>.<anonymous>.<anonymous> (OrionGPlusStandByActionItemComposable.kt:113)");
            }
            androidx.compose.ui.e eVarR = p2.r(androidx.compose.ui.e.a, 0.0f, x3.h.h(3), 0.0f, 0.0f, 13, (Object) null);
            Object objN = mVar.N();
            if (objN == n1.m.a.a()) {
                objN = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.l
                    public final Object invoke(Object obj) {
                        return OrionGPlusStandByActionItemComposableKt.OrionGPlusStandByActionItemComposable$lambda$2$0$1$0$0((g3.g0) obj);
                    }
                };
                mVar.G(objN);
            }
            oa.m(eVar, g3.u.c(eVarR, (Function1) objN), 0L, 0L, (n3.z) null, (n3.e0) null, (n3.m) null, 0L, (u3.k) null, (u3.j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) null, (j3.g3) null, mVar, 0, 0, 262140);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVar.n();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionGPlusStandByActionItemComposable$lambda$2$0$1$0$0(g3.g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionGPlusStandByActionItemComposable$lambda$3(androidx.compose.ui.e eVar, Function0 function0, OrionGPlusActionItemTextConfiguration orionGPlusActionItemTextConfiguration, j3.e eVar2, OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration, OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration, boolean z, String str, int i, int i2, n1.m mVar, int i3) {
        OrionGPlusStandByActionItemComposable(eVar, function0, orionGPlusActionItemTextConfiguration, eVar2, orionGPlusActionItemPeptasiaIconConfiguration, orionGPlusActionItemCtaConfiguration, z, str, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void PreviewGPlusLLDisabled(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(561999135);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(561999135, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.PreviewGPlusLLDisabled (OrionGPlusStandByActionItemComposable.kt:287)");
            }
            OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration = new OrionGPlusActionItemPeptasiaIconConfiguration("\ue55b", 0.0f, 2, null);
            OrionGPlusActionItemTextConfiguration orionGPlusActionItemTextConfiguration = new OrionGPlusActionItemTextConfiguration("Disney Genie+", 0, null, 0, 14, null);
            OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration = new OrionGPlusActionItemCtaConfiguration("Swap for This Time", null, 0, null, 0, 30, null);
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW = bVar.w(OrionGPlusActionItemComposableDefaults.INSTANCE.getBoldSpanStyle());
            try {
                bVar.n("2:30 PM");
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                j3.e eVarX = bVar.x();
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.a0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                OrionGPlusStandByActionItemComposable(null, (Function0) objN, orionGPlusActionItemTextConfiguration, eVarX, orionGPlusActionItemPeptasiaIconConfiguration, orionGPlusActionItemCtaConfiguration, false, null, mVarA, (MAHyperionColorSelectionStates.$stable << 15) | 1572912, 129);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } catch (Throwable th) {
                bVar.s(iW);
                throw th;
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.m
                public final Object invoke(Object obj, Object obj2) {
                    return OrionGPlusStandByActionItemComposableKt.PreviewGPlusLLDisabled$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewGPlusLLDisabled$lambda$2(int i, n1.m mVar, int i2) {
        PreviewGPlusLLDisabled(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewGPlusLLEnabled(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1819615862);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1819615862, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.PreviewGPlusLLEnabled (OrionGPlusStandByActionItemComposable.kt:261)");
            }
            OrionGPlusActionItemPeptasiaIconConfiguration orionGPlusActionItemPeptasiaIconConfiguration = new OrionGPlusActionItemPeptasiaIconConfiguration("\ue55b", 0.0f, 2, null);
            OrionGPlusActionItemTextConfiguration orionGPlusActionItemTextConfiguration = new OrionGPlusActionItemTextConfiguration("Disney Genie+", 0, null, 0, 14, null);
            OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration = new OrionGPlusActionItemCtaConfiguration("Swap for This Time", null, 0, null, 0, 30, null);
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            int iW = bVar.w(OrionGPlusActionItemComposableDefaults.INSTANCE.getBoldSpanStyle());
            try {
                bVar.n("2:30 PM");
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                j3.e eVarX = bVar.x();
                Object objN = mVarA.N();
                if (objN == n1.m.a.a()) {
                    objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.q
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    mVarA.G(objN);
                }
                OrionGPlusStandByActionItemComposable(null, (Function0) objN, orionGPlusActionItemTextConfiguration, eVarX, orionGPlusActionItemPeptasiaIconConfiguration, orionGPlusActionItemCtaConfiguration, true, null, mVarA, (MAHyperionColorSelectionStates.$stable << 15) | 1572912, 129);
                if (n1.w.P()) {
                    n1.w.X();
                }
            } catch (Throwable th) {
                bVar.s(iW);
                throw th;
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.r
                public final Object invoke(Object obj, Object obj2) {
                    return OrionGPlusStandByActionItemComposableKt.PreviewGPlusLLEnabled$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewGPlusLLEnabled$lambda$2(int i, n1.m mVar, int i2) {
        PreviewGPlusLLEnabled(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewStandByLineWithCtaEnabled(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(2068404570);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(2068404570, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.PreviewStandByLineWithCtaEnabled (OrionGPlusStandByActionItemComposable.kt:200)");
            }
            OrionGPlusActionItemTextConfiguration orionGPlusActionItemTextConfiguration = new OrionGPlusActionItemTextConfiguration("Standby Line", 0, null, 0, 14, null);
            OrionGPlusActionItemCtaConfiguration orionGPlusActionItemCtaConfiguration = new OrionGPlusActionItemCtaConfiguration("View Details", null, 0, null, 0, 30, null);
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            OrionGPlusActionItemComposableDefaults orionGPlusActionItemComposableDefaults = OrionGPlusActionItemComposableDefaults.INSTANCE;
            int iW = bVar.w(orionGPlusActionItemComposableDefaults.getBoldSpanStyle());
            try {
                bVar.n("55");
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                bVar.n(" ");
                int iW2 = bVar.w(orionGPlusActionItemComposableDefaults.getNormalSpanStyle());
                try {
                    bVar.n("Minutes");
                    bVar.s(iW2);
                    j3.e eVarX = bVar.x();
                    Object objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.x
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    OrionGPlusStandByActionItemComposable(null, (Function0) objN, orionGPlusActionItemTextConfiguration, eVarX, null, orionGPlusActionItemCtaConfiguration, true, null, mVarA, (MAHyperionColorSelectionStates.$stable << 15) | 1572912, 145);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } catch (Throwable th) {
                    bVar.s(iW2);
                    throw th;
                }
            } catch (Throwable th2) {
                bVar.s(iW);
                throw th2;
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.y
                public final Object invoke(Object obj, Object obj2) {
                    return OrionGPlusStandByActionItemComposableKt.PreviewStandByLineWithCtaEnabled$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewStandByLineWithCtaEnabled$lambda$2(int i, n1.m mVar, int i2) {
        PreviewStandByLineWithCtaEnabled(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PreviewStandByLineWithoutCtaEnabled(@Nullable n1.m mVar, final int i) {
        n1.m mVarA = mVar.A(1548630126);
        if (mVarA.e(i != 0, i & 1)) {
            if (n1.w.P()) {
                n1.w.Y(1548630126, i, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.PreviewStandByLineWithoutCtaEnabled (OrionGPlusStandByActionItemComposable.kt:232)");
            }
            OrionGPlusActionItemTextConfiguration orionGPlusActionItemTextConfiguration = new OrionGPlusActionItemTextConfiguration("Standby Line", 0, null, 0, 14, null);
            j3.e.b bVar = new j3.e.b(0, 1, (DefaultConstructorMarker) null);
            OrionGPlusActionItemComposableDefaults orionGPlusActionItemComposableDefaults = OrionGPlusActionItemComposableDefaults.INSTANCE;
            int iW = bVar.w(orionGPlusActionItemComposableDefaults.getBoldSpanStyle());
            try {
                bVar.n("55");
                Unit unit = Unit.INSTANCE;
                bVar.s(iW);
                bVar.n(" ");
                int iW2 = bVar.w(orionGPlusActionItemComposableDefaults.getNormalSpanStyle());
                try {
                    bVar.n("Minutes");
                    bVar.s(iW2);
                    j3.e eVarX = bVar.x();
                    Object objN = mVarA.N();
                    if (objN == n1.m.a.a()) {
                        objN = new Function0() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.o
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        mVarA.G(objN);
                    }
                    OrionGPlusStandByActionItemComposable(null, (Function0) objN, orionGPlusActionItemTextConfiguration, eVarX, null, null, true, null, mVarA, 1572912, 177);
                    if (n1.w.P()) {
                        n1.w.X();
                    }
                } catch (Throwable th) {
                    bVar.s(iW2);
                    throw th;
                }
            } catch (Throwable th2) {
                bVar.s(iW);
                throw th2;
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.p
                public final Object invoke(Object obj, Object obj2) {
                    return OrionGPlusStandByActionItemComposableKt.PreviewStandByLineWithoutCtaEnabled$lambda$2(i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewStandByLineWithoutCtaEnabled$lambda$2(int i, n1.m mVar, int i2) {
        PreviewStandByLineWithoutCtaEnabled(mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    public static final void ProvideCtaTextColor(@NotNull final MAHyperionColorSelectionStates mAHyperionColorSelectionStates, final boolean z, final boolean z2, @NotNull final Function2<? super n1.m, ? super Integer, Unit> function2, @Nullable n1.m mVar, final int i) {
        int i2;
        long j;
        Intrinsics.checkNotNullParameter(mAHyperionColorSelectionStates, "colorStates");
        Intrinsics.checkNotNullParameter(function2, "content");
        n1.m mVarA = mVar.A(-286136637);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? mVarA.changed(mAHyperionColorSelectionStates) : mVarA.P(mAHyperionColorSelectionStates) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.t(z2) ? 256 : Gestures.TYPE_LONG_PRESS;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.P(function2) ? 2048 : Defaults.RESPONSE_BODY_LIMIT;
        }
        if (mVarA.e((i2 & 1171) != 1170, i2 & 1)) {
            if (n1.w.P()) {
                n1.w.Y(-286136637, i2, -1, "com.disney.wdpro.ma.orion.compose.ui.experiences.modify.ProvideCtaTextColor (OrionGPlusStandByActionItemComposable.kt:131)");
            }
            if (z) {
                j = z2 ? mAHyperionColorSelectionStates.getPressed-0d7_KjU() : mAHyperionColorSelectionStates.getEnabled-0d7_KjU();
            } else {
                j = mAHyperionColorSelectionStates.getDisabled-0d7_KjU();
            }
            n1.h0.c(v0.a().d(androidx.compose.ui.graphics.i0.m(j)), function2, mVarA, ((i2 >> 6) & 112) | x2.i);
            if (n1.w.P()) {
                n1.w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.experiences.modify.n
                public final Object invoke(Object obj, Object obj2) {
                    return OrionGPlusStandByActionItemComposableKt.ProvideCtaTextColor$lambda$0(mAHyperionColorSelectionStates, z, z2, function2, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProvideCtaTextColor$lambda$0(MAHyperionColorSelectionStates mAHyperionColorSelectionStates, boolean z, boolean z2, Function2 function2, int i, n1.m mVar, int i2) {
        ProvideCtaTextColor(mAHyperionColorSelectionStates, z, z2, function2, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }
}
