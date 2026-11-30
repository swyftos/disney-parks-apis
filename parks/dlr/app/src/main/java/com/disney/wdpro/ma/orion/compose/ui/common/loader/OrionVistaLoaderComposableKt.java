package com.disney.wdpro.ma.orion.compose.ui.common.loader;

import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.ui.e;
import androidx.compose.ui.graphics.v1;
import c1.oa;
import com.disney.wdpro.analytics.t;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionColors;
import com.disney.wdpro.ma.jetpack.compose.ui.theme.hyperion.MAHyperionTypography;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.support.radial_spinner.d;
import com.disney.wdpro.support.radial_spinner.f;
import com.disney.wdpro.support.radial_spinner.g;
import com.disney.wdpro.support.radial_spinner.i;
import com.looksery.sdk.touch.Gestures;
import com.newrelic.agent.android.agentdata.HexAttribute;
import com.newrelic.agent.android.api.v1.Defaults;
import com.newrelic.agent.android.util.Streams;
import g3.g0;
import g3.u;
import j3.g3;
import j3.o0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import n1.b2;
import n1.b3;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.m;
import n1.w;
import n1.w3;
import n1.z0;
import n1.z4;
import n3.a0;
import n3.e0;
import n3.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import u3.k;
import u3.s;
import x2.d0;
import x3.h;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aa\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"", "loaderTag", HexAttribute.HEX_ATTR_CLASS_NAME, "Landroidx/compose/ui/e;", "modifier", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "message", "elapsedMessage", "", "elapsedThresholdSeconds", "Lcom/disney/wdpro/support/radial_spinner/h;", "size", "Lcom/disney/wdpro/analytics/t$b;", "spinnerType", "", "OrionVistaLoaderComposable", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/e;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Ljava/lang/Long;Lcom/disney/wdpro/support/radial_spinner/h;Lcom/disney/wdpro/analytics/t$b;Ln1/m;II)V", "MILLIS_PER_SECOND", "J", "", "MESSAGE_FONT_SIZE", "I", "Lx3/h;", "MESSAGE_TOP_PADDING", "F", "currentMessage", "orion-compose-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionVistaLoaderComposable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionVistaLoaderComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/loader/OrionVistaLoaderComposableKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,130:1\n1282#2,6:131\n1282#2,6:137\n1282#2,6:143\n1282#2,6:149\n1282#2,6:191\n1282#2,6:235\n70#3:155\n68#3,8:156\n77#3:248\n80#4,6:164\n87#4,3:179\n90#4,2:188\n80#4,6:207\n87#4,3:222\n90#4,2:231\n94#4:243\n94#4:247\n391#5,9:170\n400#5:190\n391#5,9:213\n400#5:233\n401#5,2:241\n401#5,2:245\n4360#6,6:182\n4360#6,6:225\n87#7:197\n84#7,9:198\n94#7:244\n1#8:234\n85#9:249\n117#9,2:250\n113#10:252\n*S KotlinDebug\n*F\n+ 1 OrionVistaLoaderComposable.kt\ncom/disney/wdpro/ma/orion/compose/ui/common/loader/OrionVistaLoaderComposableKt\n*L\n67#1:131,6\n73#1:137,6\n82#1:143,6\n86#1:149,6\n96#1:191,6\n107#1:235,6\n94#1:155\n94#1:156,8\n94#1:248\n94#1:164,6\n94#1:179,3\n94#1:188,2\n95#1:207,6\n95#1:222,3\n95#1:231,2\n95#1:243\n94#1:247\n94#1:170,9\n94#1:190\n95#1:213,9\n95#1:233\n95#1:241,2\n94#1:245,2\n94#1:182,6\n95#1:225,6\n95#1:197\n95#1:198,9\n95#1:244\n82#1:249\n82#1:250,2\n129#1:252\n*E\n"})
public final class OrionVistaLoaderComposableKt {
    private static final int MESSAGE_FONT_SIZE = 14;
    private static final float MESSAGE_TOP_PADDING = h.h(20);
    private static final long MILLIS_PER_SECOND = 1000;

    /* JADX WARN: Code duplicated, block: B:100:0x0117  */
    /* JADX WARN: Code duplicated, block: B:102:0x011a  */
    /* JADX WARN: Code duplicated, block: B:103:0x011f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0123  */
    /* JADX WARN: Code duplicated, block: B:106:0x0126  */
    /* JADX WARN: Code duplicated, block: B:109:0x012e  */
    /* JADX WARN: Code duplicated, block: B:112:0x013e  */
    /* JADX WARN: Code duplicated, block: B:113:0x0140  */
    /* JADX WARN: Code duplicated, block: B:116:0x0147  */
    /* JADX WARN: Code duplicated, block: B:120:0x0153  */
    /* JADX WARN: Code duplicated, block: B:123:0x0176  */
    /* JADX WARN: Code duplicated, block: B:124:0x0178  */
    /* JADX WARN: Code duplicated, block: B:127:0x017f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0181  */
    /* JADX WARN: Code duplicated, block: B:131:0x018a  */
    /* JADX WARN: Code duplicated, block: B:132:0x018c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0194  */
    /* JADX WARN: Code duplicated, block: B:137:0x019c  */
    /* JADX WARN: Code duplicated, block: B:142:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:146:0x01db  */
    /* JADX WARN: Code duplicated, block: B:148:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:151:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:152:0x0201  */
    /* JADX WARN: Code duplicated, block: B:155:0x0209  */
    /* JADX WARN: Code duplicated, block: B:157:0x0211  */
    /* JADX WARN: Code duplicated, block: B:160:0x0274  */
    /* JADX WARN: Code duplicated, block: B:163:0x0280  */
    /* JADX WARN: Code duplicated, block: B:164:0x0284  */
    /* JADX WARN: Code duplicated, block: B:167:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:169:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:172:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:175:0x0314  */
    /* JADX WARN: Code duplicated, block: B:178:0x0320  */
    /* JADX WARN: Code duplicated, block: B:179:0x0324  */
    /* JADX WARN: Code duplicated, block: B:182:0x0345  */
    /* JADX WARN: Code duplicated, block: B:184:0x0353  */
    /* JADX WARN: Code duplicated, block: B:187:0x038e  */
    /* JADX WARN: Code duplicated, block: B:192:0x039b  */
    /* JADX WARN: Code duplicated, block: B:194:0x039e  */
    /* JADX WARN: Code duplicated, block: B:196:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:198:0x03be  */
    /* JADX WARN: Code duplicated, block: B:200:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:204:0x047d  */
    /* JADX WARN: Code duplicated, block: B:206:0x048a  */
    /* JADX WARN: Code duplicated, block: B:209:0x049c  */
    /* JADX WARN: Code duplicated, block: B:211:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063  */
    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:90:0x0101  */
    /* JADX WARN: Code duplicated, block: B:93:0x010a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x010c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0111  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    public static final void OrionVistaLoaderComposable(@NotNull final String str, @NotNull final String str2, @Nullable e eVar, @Nullable TextWithAccessibility textWithAccessibility, @Nullable TextWithAccessibility textWithAccessibility2, @Nullable Long l, @Nullable com.disney.wdpro.support.radial_spinner.h hVar, @Nullable t.b bVar, @Nullable m mVar, final int i, final int i2) {
        int i3;
        e eVar2;
        int i4;
        TextWithAccessibility textWithAccessibility3;
        int i5;
        int i6;
        TextWithAccessibility textWithAccessibility4;
        int i7;
        int i8;
        Long l2;
        int i9;
        int i10;
        int iOrdinal;
        int i11;
        int i12;
        int iOrdinal2;
        int i13;
        int i14;
        boolean z;
        m mVar2;
        final t.b bVar2;
        final e eVar3;
        final Long l3;
        final TextWithAccessibility textWithAccessibility5;
        final TextWithAccessibility textWithAccessibility6;
        final com.disney.wdpro.support.radial_spinner.h hVar2;
        w3 w3VarC;
        com.disney.wdpro.support.radial_spinner.h hVar3;
        t.b bVar3;
        boolean z2;
        Object objN;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        Object objN2;
        e eVar4;
        int i15;
        i4 i4Var;
        int i16;
        boolean z7;
        boolean z8;
        Object objN3;
        final b2 b2Var;
        boolean z9;
        boolean z10;
        Object objN4;
        int iHashCode;
        Function0 function0A;
        m mVarA;
        Function2 function2B;
        e.a aVar;
        Object objN5;
        m.a aVar2;
        int iHashCode2;
        Function0 function0A2;
        m mVarA2;
        Function2 function2B2;
        TextWithAccessibility textWithAccessibilityOrionVistaLoaderComposable$lambda$3;
        final String text;
        boolean zChanged;
        Object objN6;
        Intrinsics.checkNotNullParameter(str, "loaderTag");
        Intrinsics.checkNotNullParameter(str2, HexAttribute.HEX_ATTR_CLASS_NAME);
        m mVarA3 = mVar.A(-405049362);
        if ((i & 6) == 0) {
            i3 = (mVarA3.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= mVarA3.changed(str2) ? 32 : 16;
        }
        int i17 = i2 & 4;
        if (i17 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i3 |= mVarA3.changed(eVar2) ? 256 : Gestures.TYPE_LONG_PRESS;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    textWithAccessibility3 = textWithAccessibility;
                    if (mVarA3.P(textWithAccessibility3)) {
                        i5 = 2048;
                    } else {
                        i5 = Defaults.RESPONSE_BODY_LIMIT;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        textWithAccessibility4 = textWithAccessibility2;
                        if (mVarA3.P(textWithAccessibility4)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i2 & 32;
                    if (i8 != 0) {
                        i3 |= 196608;
                        l2 = l;
                    } else {
                        l2 = l;
                        if ((i & 196608) == 0) {
                            if (mVarA3.changed(l2)) {
                                i9 = 131072;
                            } else {
                                i9 = Streams.DEFAULT_BUFFER_SIZE;
                            }
                            i3 |= i9;
                        }
                    }
                    i10 = i2 & 64;
                    if (i10 != 0) {
                        i3 |= 1572864;
                    } else if ((i & 1572864) == 0) {
                        if (hVar == null) {
                            iOrdinal = -1;
                        } else {
                            iOrdinal = hVar.ordinal();
                        }
                        if (mVarA3.w(iOrdinal)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i3 |= i11;
                    }
                    i12 = i2 & Gestures.TYPE_LONG_PRESS;
                    if (i12 != 0) {
                        i3 |= 12582912;
                    } else if ((i & 12582912) == 0) {
                        if (bVar == null) {
                            iOrdinal2 = -1;
                        } else {
                            iOrdinal2 = bVar.ordinal();
                        }
                        if (mVarA3.w(iOrdinal2)) {
                            i13 = 8388608;
                        } else {
                            i13 = 4194304;
                        }
                        i3 |= i13;
                    }
                    i14 = i3;
                    if ((4793491 & i14) != 4793490) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (mVarA3.e(z, i14 & 1)) {
                        if (i17 != 0) {
                            eVar2 = e.a;
                        }
                        if (i4 != 0) {
                            textWithAccessibility3 = null;
                        }
                        if (i6 != 0) {
                            textWithAccessibility4 = null;
                        }
                        if (i8 != 0) {
                            l2 = null;
                        }
                        if (i10 != 0) {
                            hVar3 = com.disney.wdpro.support.radial_spinner.h.MEDIUM;
                        } else {
                            hVar3 = hVar;
                        }
                        if (i12 != 0) {
                            bVar3 = t.b.FULL;
                        } else {
                            bVar3 = bVar;
                        }
                        if (w.P()) {
                            w.Y(-405049362, i14, -1, "com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposable (OrionVistaLoaderComposable.kt:65)");
                        }
                        if ((3670016 & i14) == 1048576) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        objN = mVarA3.N();
                        if (z2 || objN == m.a.a()) {
                            objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                            mVarA3.G(objN);
                        }
                        g gVar = (g) objN;
                        if ((i14 & 14) == 4) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if ((i14 & 112) == 32) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        boolean z11 = z4 | z3;
                        if ((29360128 & i14) == 8388608) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        z6 = z11 | z5;
                        objN2 = mVarA3.N();
                        if (!z6 || objN2 == m.a.a()) {
                            eVar4 = eVar2;
                            i15 = i14;
                            i4Var = null;
                            com.disney.wdpro.support.radial_spinner.a aVar3 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                            mVarA3.G(aVar3);
                            objN2 = aVar3;
                        } else {
                            i15 = i14;
                            eVar4 = eVar2;
                            i4Var = null;
                        }
                        com.disney.wdpro.support.radial_spinner.a aVar4 = (com.disney.wdpro.support.radial_spinner.a) objN2;
                        boolean zChanged2 = mVarA3.changed(textWithAccessibility3) | mVarA3.changed(textWithAccessibility4);
                        i16 = i15 & 458752;
                        if (i16 == 131072) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        z8 = zChanged2 | z7;
                        objN3 = mVarA3.N();
                        if (z8 || objN3 == m.a.a()) {
                            objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                            mVarA3.G(objN3);
                        }
                        b2Var = (b2) objN3;
                        boolean zChanged3 = mVarA3.changed(b2Var) | mVarA3.P(textWithAccessibility3) | mVarA3.P(textWithAccessibility4);
                        if (i16 == 131072) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = zChanged3 | z9;
                        objN4 = mVarA3.N();
                        if (z10 || objN4 == m.a.a()) {
                            objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                            mVarA3.G(objN4);
                        }
                        Long l4 = l2;
                        TextWithAccessibility textWithAccessibility7 = textWithAccessibility3;
                        TextWithAccessibility textWithAccessibility8 = textWithAccessibility4;
                        z0.e(textWithAccessibility7, textWithAccessibility8, l4, (Function2) objN4, mVarA3, (i15 >> 9) & 1022);
                        e eVar5 = eVar4;
                        e eVarF = i3.f(eVar5, 0.0f, 1, i4Var);
                        b2.e.a aVar5 = b2.e.a;
                        d0 d0VarI = q.i(aVar5.e(), false);
                        iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF = mVarA3.f();
                        e eVarE = androidx.compose.ui.c.e(mVarA3, eVarF);
                        z2.g.a aVar6 = z2.g.k0;
                        function0A = aVar6.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A);
                        } else {
                            mVarA3.g();
                        }
                        mVarA = z4.a(mVarA3);
                        z4.b(mVarA, d0VarI, aVar6.e());
                        z4.b(mVarA, i0VarF, aVar6.g());
                        function2B = aVar6.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar6.f());
                        androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.a;
                        aVar = e.a;
                        objN5 = mVarA3.N();
                        aVar2 = m.a;
                        if (objN5 == aVar2.a()) {
                            objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.a
                                public final Object invoke(Object obj) {
                                    return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$0$0((g0) obj);
                                }
                            };
                            mVarA3.G(objN5);
                        }
                        e eVarE2 = u.e(aVar, true, (Function1) objN5);
                        d0 d0VarA = c0.a(j.a.k(), aVar5.g(), mVarA3, 48);
                        iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                        i0 i0VarF2 = mVarA3.f();
                        e eVarE3 = androidx.compose.ui.c.e(mVarA3, eVarE2);
                        function0A2 = aVar6.a();
                        if (mVarA3.B() == null) {
                            n1.h.d();
                        }
                        mVarA3.k();
                        if (mVarA3.z()) {
                            mVarA3.T(function0A2);
                        } else {
                            mVarA3.g();
                        }
                        mVarA2 = z4.a(mVarA3);
                        z4.b(mVarA2, d0VarA, aVar6.e());
                        z4.b(mVarA2, i0VarF2, aVar6.g());
                        function2B2 = aVar6.b();
                        if (mVarA2.z() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iHashCode2))) {
                            mVarA2.G(Integer.valueOf(iHashCode2));
                            mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                        }
                        z4.b(mVarA2, eVarE3, aVar6.f());
                        androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.a;
                        b80.e.e(gVar, aVar4, true, (e) null, mVarA3, g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 8);
                        mVar2 = mVarA3;
                        textWithAccessibilityOrionVistaLoaderComposable$lambda$3 = OrionVistaLoaderComposable$lambda$3(b2Var);
                        if (textWithAccessibilityOrionVistaLoaderComposable$lambda$3 != null || (text = textWithAccessibilityOrionVistaLoaderComposable$lambda$3.getText()) == null || text.length() <= 0) {
                            text = null;
                        }
                        if (text == null) {
                            mVar2.s(1730263090);
                        } else {
                            mVar2.s(1730263091);
                            zChanged = mVar2.changed(b2Var) | mVar2.changed(text);
                            objN6 = mVar2.N();
                            if (zChanged || objN6 == aVar2.a()) {
                                objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                                    public final Object invoke(Object obj) {
                                        return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                                    }
                                };
                                mVar2.G(objN6);
                            }
                            oa.l(text, p2.r(u.f(aVar, false, (Function1) objN6, 1, (Object) null), 0.0f, MESSAGE_TOP_PADDING, 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVar2, 0, 0, 65532);
                            Unit unit = Unit.INSTANCE;
                        }
                        mVar2.q();
                        mVar2.i();
                        mVar2.i();
                        if (w.P()) {
                            w.X();
                        }
                        l3 = l4;
                        eVar3 = eVar5;
                        hVar2 = hVar3;
                        textWithAccessibility6 = textWithAccessibility8;
                        bVar2 = bVar3;
                        textWithAccessibility5 = textWithAccessibility7;
                    } else {
                        mVar2 = mVarA3;
                        mVar2.n();
                        bVar2 = bVar;
                        eVar3 = eVar2;
                        l3 = l2;
                        textWithAccessibility5 = textWithAccessibility3;
                        textWithAccessibility6 = textWithAccessibility4;
                        hVar2 = hVar;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.c
                            public final Object invoke(Object obj, Object obj2) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$7(str, str2, eVar3, textWithAccessibility5, textWithAccessibility6, l3, hVar2, bVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                textWithAccessibility4 = textWithAccessibility2;
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    l2 = l;
                } else {
                    l2 = l;
                    if ((i & 196608) == 0) {
                        if (mVarA3.changed(l2)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (hVar == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = hVar.ordinal();
                    }
                    if (mVarA3.w(iOrdinal)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                i12 = i2 & Gestures.TYPE_LONG_PRESS;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (bVar == null) {
                        iOrdinal2 = -1;
                    } else {
                        iOrdinal2 = bVar.ordinal();
                    }
                    if (mVarA3.w(iOrdinal2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i3;
                if ((4793491 & i14) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i14 & 1)) {
                    if (i17 != 0) {
                        eVar2 = e.a;
                    }
                    if (i4 != 0) {
                        textWithAccessibility3 = null;
                    }
                    if (i6 != 0) {
                        textWithAccessibility4 = null;
                    }
                    if (i8 != 0) {
                        l2 = null;
                    }
                    if (i10 != 0) {
                        hVar3 = com.disney.wdpro.support.radial_spinner.h.MEDIUM;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i12 != 0) {
                        bVar3 = t.b.FULL;
                    } else {
                        bVar3 = bVar;
                    }
                    if (w.P()) {
                        w.Y(-405049362, i14, -1, "com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposable (OrionVistaLoaderComposable.kt:65)");
                    }
                    if ((3670016 & i14) == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA3.N();
                    if (z2) {
                        objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                        mVarA3.G(objN);
                    } else {
                        objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                        mVarA3.G(objN);
                    }
                    g gVar2 = (g) objN;
                    if ((i14 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i14 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z12 = z4 | z3;
                    if ((29360128 & i14) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z12 | z5;
                    objN2 = mVarA3.N();
                    if (z6) {
                        eVar4 = eVar2;
                        i15 = i14;
                        i4Var = null;
                        com.disney.wdpro.support.radial_spinner.a aVar7 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                        mVarA3.G(aVar7);
                        objN2 = aVar7;
                    } else {
                        eVar4 = eVar2;
                        i15 = i14;
                        i4Var = null;
                        com.disney.wdpro.support.radial_spinner.a aVar8 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                        mVarA3.G(aVar8);
                        objN2 = aVar8;
                    }
                    com.disney.wdpro.support.radial_spinner.a aVar9 = (com.disney.wdpro.support.radial_spinner.a) objN2;
                    boolean zChanged4 = mVarA3.changed(textWithAccessibility3) | mVarA3.changed(textWithAccessibility4);
                    i16 = i15 & 458752;
                    if (i16 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = zChanged4 | z7;
                    objN3 = mVarA3.N();
                    if (z8) {
                        objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                        mVarA3.G(objN3);
                    } else {
                        objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                        mVarA3.G(objN3);
                    }
                    b2Var = (b2) objN3;
                    boolean zChanged5 = mVarA3.changed(b2Var) | mVarA3.P(textWithAccessibility3) | mVarA3.P(textWithAccessibility4);
                    if (i16 == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = zChanged5 | z9;
                    objN4 = mVarA3.N();
                    if (z10) {
                        objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                        mVarA3.G(objN4);
                    } else {
                        objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                        mVarA3.G(objN4);
                    }
                    Long l5 = l2;
                    TextWithAccessibility textWithAccessibility9 = textWithAccessibility3;
                    TextWithAccessibility textWithAccessibility10 = textWithAccessibility4;
                    z0.e(textWithAccessibility9, textWithAccessibility10, l5, (Function2) objN4, mVarA3, (i15 >> 9) & 1022);
                    e eVar6 = eVar4;
                    e eVarF2 = i3.f(eVar6, 0.0f, 1, i4Var);
                    b2.e.a aVar10 = b2.e.a;
                    d0 d0VarI2 = q.i(aVar10.e(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF3 = mVarA3.f();
                    e eVarE4 = androidx.compose.ui.c.e(mVarA3, eVarF2);
                    z2.g.a aVar11 = z2.g.k0;
                    function0A = aVar11.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarI2, aVar11.e());
                    z4.b(mVarA, i0VarF3, aVar11.g());
                    function2B = aVar11.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE4, aVar11.f());
                    androidx.compose.foundation.layout.w wVar2 = androidx.compose.foundation.layout.w.a;
                    aVar = e.a;
                    objN5 = mVarA3.N();
                    aVar2 = m.a;
                    if (objN5 == aVar2.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.a
                            public final Object invoke(Object obj) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$0$0((g0) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    e eVarE5 = u.e(aVar, true, (Function1) objN5);
                    d0 d0VarA2 = c0.a(j.a.k(), aVar10.g(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF4 = mVarA3.f();
                    e eVarE6 = androidx.compose.ui.c.e(mVarA3, eVarE5);
                    function0A2 = aVar11.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA2, aVar11.e());
                    z4.b(mVarA2, i0VarF4, aVar11.g());
                    function2B2 = aVar11.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE6, aVar11.f());
                    androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.a;
                    b80.e.e(gVar2, aVar9, true, (e) null, mVarA3, g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 8);
                    mVar2 = mVarA3;
                    textWithAccessibilityOrionVistaLoaderComposable$lambda$3 = OrionVistaLoaderComposable$lambda$3(b2Var);
                    if (textWithAccessibilityOrionVistaLoaderComposable$lambda$3 != null) {
                        text = null;
                    } else {
                        text = null;
                    }
                    if (text == null) {
                        mVar2.s(1730263090);
                    } else {
                        mVar2.s(1730263091);
                        zChanged = mVar2.changed(b2Var) | mVar2.changed(text);
                        objN6 = mVar2.N();
                        if (zChanged) {
                            objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                                public final Object invoke(Object obj) {
                                    return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                                }
                            };
                            mVar2.G(objN6);
                        } else {
                            objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                                public final Object invoke(Object obj) {
                                    return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                                }
                            };
                            mVar2.G(objN6);
                        }
                        oa.l(text, p2.r(u.f(aVar, false, (Function1) objN6, 1, (Object) null), 0.0f, MESSAGE_TOP_PADDING, 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVar2, 0, 0, 65532);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    mVar2.q();
                    mVar2.i();
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    l3 = l5;
                    eVar3 = eVar6;
                    hVar2 = hVar3;
                    textWithAccessibility6 = textWithAccessibility10;
                    bVar2 = bVar3;
                    textWithAccessibility5 = textWithAccessibility9;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    bVar2 = bVar;
                    eVar3 = eVar2;
                    l3 = l2;
                    textWithAccessibility5 = textWithAccessibility3;
                    textWithAccessibility6 = textWithAccessibility4;
                    hVar2 = hVar;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.c
                        public final Object invoke(Object obj, Object obj2) {
                            return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$7(str, str2, eVar3, textWithAccessibility5, textWithAccessibility6, l3, hVar2, bVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            textWithAccessibility3 = textWithAccessibility;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    textWithAccessibility4 = textWithAccessibility2;
                    if (mVarA3.P(textWithAccessibility4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    l2 = l;
                } else {
                    l2 = l;
                    if ((i & 196608) == 0) {
                        if (mVarA3.changed(l2)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (hVar == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = hVar.ordinal();
                    }
                    if (mVarA3.w(iOrdinal)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                i12 = i2 & Gestures.TYPE_LONG_PRESS;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (bVar == null) {
                        iOrdinal2 = -1;
                    } else {
                        iOrdinal2 = bVar.ordinal();
                    }
                    if (mVarA3.w(iOrdinal2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i3;
                if ((4793491 & i14) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i14 & 1)) {
                    if (i17 != 0) {
                        eVar2 = e.a;
                    }
                    if (i4 != 0) {
                        textWithAccessibility3 = null;
                    }
                    if (i6 != 0) {
                        textWithAccessibility4 = null;
                    }
                    if (i8 != 0) {
                        l2 = null;
                    }
                    if (i10 != 0) {
                        hVar3 = com.disney.wdpro.support.radial_spinner.h.MEDIUM;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i12 != 0) {
                        bVar3 = t.b.FULL;
                    } else {
                        bVar3 = bVar;
                    }
                    if (w.P()) {
                        w.Y(-405049362, i14, -1, "com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposable (OrionVistaLoaderComposable.kt:65)");
                    }
                    if ((3670016 & i14) == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA3.N();
                    if (z2) {
                        objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                        mVarA3.G(objN);
                    } else {
                        objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                        mVarA3.G(objN);
                    }
                    g gVar3 = (g) objN;
                    if ((i14 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i14 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z13 = z4 | z3;
                    if ((29360128 & i14) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z13 | z5;
                    objN2 = mVarA3.N();
                    if (z6) {
                        eVar4 = eVar2;
                        i15 = i14;
                        i4Var = null;
                        com.disney.wdpro.support.radial_spinner.a aVar12 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                        mVarA3.G(aVar12);
                        objN2 = aVar12;
                    } else {
                        eVar4 = eVar2;
                        i15 = i14;
                        i4Var = null;
                        com.disney.wdpro.support.radial_spinner.a aVar13 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                        mVarA3.G(aVar13);
                        objN2 = aVar13;
                    }
                    com.disney.wdpro.support.radial_spinner.a aVar14 = (com.disney.wdpro.support.radial_spinner.a) objN2;
                    boolean zChanged6 = mVarA3.changed(textWithAccessibility3) | mVarA3.changed(textWithAccessibility4);
                    i16 = i15 & 458752;
                    if (i16 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = zChanged6 | z7;
                    objN3 = mVarA3.N();
                    if (z8) {
                        objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                        mVarA3.G(objN3);
                    } else {
                        objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                        mVarA3.G(objN3);
                    }
                    b2Var = (b2) objN3;
                    boolean zChanged7 = mVarA3.changed(b2Var) | mVarA3.P(textWithAccessibility3) | mVarA3.P(textWithAccessibility4);
                    if (i16 == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = zChanged7 | z9;
                    objN4 = mVarA3.N();
                    if (z10) {
                        objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                        mVarA3.G(objN4);
                    } else {
                        objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                        mVarA3.G(objN4);
                    }
                    Long l6 = l2;
                    TextWithAccessibility textWithAccessibility11 = textWithAccessibility3;
                    TextWithAccessibility textWithAccessibility12 = textWithAccessibility4;
                    z0.e(textWithAccessibility11, textWithAccessibility12, l6, (Function2) objN4, mVarA3, (i15 >> 9) & 1022);
                    e eVar7 = eVar4;
                    e eVarF3 = i3.f(eVar7, 0.0f, 1, i4Var);
                    b2.e.a aVar15 = b2.e.a;
                    d0 d0VarI3 = q.i(aVar15.e(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF5 = mVarA3.f();
                    e eVarE7 = androidx.compose.ui.c.e(mVarA3, eVarF3);
                    z2.g.a aVar16 = z2.g.k0;
                    function0A = aVar16.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarI3, aVar16.e());
                    z4.b(mVarA, i0VarF5, aVar16.g());
                    function2B = aVar16.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE7, aVar16.f());
                    androidx.compose.foundation.layout.w wVar3 = androidx.compose.foundation.layout.w.a;
                    aVar = e.a;
                    objN5 = mVarA3.N();
                    aVar2 = m.a;
                    if (objN5 == aVar2.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.a
                            public final Object invoke(Object obj) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$0$0((g0) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    e eVarE8 = u.e(aVar, true, (Function1) objN5);
                    d0 d0VarA3 = c0.a(j.a.k(), aVar15.g(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF6 = mVarA3.f();
                    e eVarE9 = androidx.compose.ui.c.e(mVarA3, eVarE8);
                    function0A2 = aVar16.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA3, aVar16.e());
                    z4.b(mVarA2, i0VarF6, aVar16.g());
                    function2B2 = aVar16.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE9, aVar16.f());
                    androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.a;
                    b80.e.e(gVar3, aVar14, true, (e) null, mVarA3, g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 8);
                    mVar2 = mVarA3;
                    textWithAccessibilityOrionVistaLoaderComposable$lambda$3 = OrionVistaLoaderComposable$lambda$3(b2Var);
                    if (textWithAccessibilityOrionVistaLoaderComposable$lambda$3 != null) {
                        text = null;
                    } else {
                        text = null;
                    }
                    if (text == null) {
                        mVar2.s(1730263090);
                    } else {
                        mVar2.s(1730263091);
                        zChanged = mVar2.changed(b2Var) | mVar2.changed(text);
                        objN6 = mVar2.N();
                        if (zChanged) {
                            objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                                public final Object invoke(Object obj) {
                                    return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                                }
                            };
                            mVar2.G(objN6);
                        } else {
                            objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                                public final Object invoke(Object obj) {
                                    return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                                }
                            };
                            mVar2.G(objN6);
                        }
                        oa.l(text, p2.r(u.f(aVar, false, (Function1) objN6, 1, (Object) null), 0.0f, MESSAGE_TOP_PADDING, 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVar2, 0, 0, 65532);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    mVar2.q();
                    mVar2.i();
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    l3 = l6;
                    eVar3 = eVar7;
                    hVar2 = hVar3;
                    textWithAccessibility6 = textWithAccessibility12;
                    bVar2 = bVar3;
                    textWithAccessibility5 = textWithAccessibility11;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    bVar2 = bVar;
                    eVar3 = eVar2;
                    l3 = l2;
                    textWithAccessibility5 = textWithAccessibility3;
                    textWithAccessibility6 = textWithAccessibility4;
                    hVar2 = hVar;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.c
                        public final Object invoke(Object obj, Object obj2) {
                            return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$7(str, str2, eVar3, textWithAccessibility5, textWithAccessibility6, l3, hVar2, bVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            textWithAccessibility4 = textWithAccessibility2;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                l2 = l;
            } else {
                l2 = l;
                if ((i & 196608) == 0) {
                    if (mVarA3.changed(l2)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (hVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = hVar.ordinal();
                }
                if (mVarA3.w(iOrdinal)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            i12 = i2 & Gestures.TYPE_LONG_PRESS;
            if (i12 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (bVar == null) {
                    iOrdinal2 = -1;
                } else {
                    iOrdinal2 = bVar.ordinal();
                }
                if (mVarA3.w(iOrdinal2)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i14 = i3;
            if ((4793491 & i14) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i14 & 1)) {
                if (i17 != 0) {
                    eVar2 = e.a;
                }
                if (i4 != 0) {
                    textWithAccessibility3 = null;
                }
                if (i6 != 0) {
                    textWithAccessibility4 = null;
                }
                if (i8 != 0) {
                    l2 = null;
                }
                if (i10 != 0) {
                    hVar3 = com.disney.wdpro.support.radial_spinner.h.MEDIUM;
                } else {
                    hVar3 = hVar;
                }
                if (i12 != 0) {
                    bVar3 = t.b.FULL;
                } else {
                    bVar3 = bVar;
                }
                if (w.P()) {
                    w.Y(-405049362, i14, -1, "com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposable (OrionVistaLoaderComposable.kt:65)");
                }
                if ((3670016 & i14) == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA3.N();
                if (z2) {
                    objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                    mVarA3.G(objN);
                } else {
                    objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                    mVarA3.G(objN);
                }
                g gVar4 = (g) objN;
                if ((i14 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i14 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z14 = z4 | z3;
                if ((29360128 & i14) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z14 | z5;
                objN2 = mVarA3.N();
                if (z6) {
                    eVar4 = eVar2;
                    i15 = i14;
                    i4Var = null;
                    com.disney.wdpro.support.radial_spinner.a aVar17 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                    mVarA3.G(aVar17);
                    objN2 = aVar17;
                } else {
                    eVar4 = eVar2;
                    i15 = i14;
                    i4Var = null;
                    com.disney.wdpro.support.radial_spinner.a aVar18 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                    mVarA3.G(aVar18);
                    objN2 = aVar18;
                }
                com.disney.wdpro.support.radial_spinner.a aVar19 = (com.disney.wdpro.support.radial_spinner.a) objN2;
                boolean zChanged8 = mVarA3.changed(textWithAccessibility3) | mVarA3.changed(textWithAccessibility4);
                i16 = i15 & 458752;
                if (i16 == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zChanged8 | z7;
                objN3 = mVarA3.N();
                if (z8) {
                    objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                    mVarA3.G(objN3);
                } else {
                    objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                    mVarA3.G(objN3);
                }
                b2Var = (b2) objN3;
                boolean zChanged9 = mVarA3.changed(b2Var) | mVarA3.P(textWithAccessibility3) | mVarA3.P(textWithAccessibility4);
                if (i16 == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zChanged9 | z9;
                objN4 = mVarA3.N();
                if (z10) {
                    objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                    mVarA3.G(objN4);
                } else {
                    objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                    mVarA3.G(objN4);
                }
                Long l7 = l2;
                TextWithAccessibility textWithAccessibility13 = textWithAccessibility3;
                TextWithAccessibility textWithAccessibility14 = textWithAccessibility4;
                z0.e(textWithAccessibility13, textWithAccessibility14, l7, (Function2) objN4, mVarA3, (i15 >> 9) & 1022);
                e eVar8 = eVar4;
                e eVarF4 = i3.f(eVar8, 0.0f, 1, i4Var);
                b2.e.a aVar110 = b2.e.a;
                d0 d0VarI4 = q.i(aVar110.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF7 = mVarA3.f();
                e eVarE10 = androidx.compose.ui.c.e(mVarA3, eVarF4);
                z2.g.a aVar111 = z2.g.k0;
                function0A = aVar111.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarI4, aVar111.e());
                z4.b(mVarA, i0VarF7, aVar111.g());
                function2B = aVar111.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE10, aVar111.f());
                androidx.compose.foundation.layout.w wVar4 = androidx.compose.foundation.layout.w.a;
                aVar = e.a;
                objN5 = mVarA3.N();
                aVar2 = m.a;
                if (objN5 == aVar2.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.a
                        public final Object invoke(Object obj) {
                            return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$0$0((g0) obj);
                        }
                    };
                    mVarA3.G(objN5);
                }
                e eVarE11 = u.e(aVar, true, (Function1) objN5);
                d0 d0VarA4 = c0.a(j.a.k(), aVar110.g(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF8 = mVarA3.f();
                e eVarE12 = androidx.compose.ui.c.e(mVarA3, eVarE11);
                function0A2 = aVar111.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarA4, aVar111.e());
                z4.b(mVarA2, i0VarF8, aVar111.g());
                function2B2 = aVar111.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE12, aVar111.f());
                androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.a;
                b80.e.e(gVar4, aVar19, true, (e) null, mVarA3, g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 8);
                mVar2 = mVarA3;
                textWithAccessibilityOrionVistaLoaderComposable$lambda$3 = OrionVistaLoaderComposable$lambda$3(b2Var);
                if (textWithAccessibilityOrionVistaLoaderComposable$lambda$3 != null) {
                    text = null;
                } else {
                    text = null;
                }
                if (text == null) {
                    mVar2.s(1730263090);
                } else {
                    mVar2.s(1730263091);
                    zChanged = mVar2.changed(b2Var) | mVar2.changed(text);
                    objN6 = mVar2.N();
                    if (zChanged) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                            public final Object invoke(Object obj) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                            }
                        };
                        mVar2.G(objN6);
                    } else {
                        objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                            public final Object invoke(Object obj) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                            }
                        };
                        mVar2.G(objN6);
                    }
                    oa.l(text, p2.r(u.f(aVar, false, (Function1) objN6, 1, (Object) null), 0.0f, MESSAGE_TOP_PADDING, 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVar2, 0, 0, 65532);
                    Unit unit4 = Unit.INSTANCE;
                }
                mVar2.q();
                mVar2.i();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                l3 = l7;
                eVar3 = eVar8;
                hVar2 = hVar3;
                textWithAccessibility6 = textWithAccessibility14;
                bVar2 = bVar3;
                textWithAccessibility5 = textWithAccessibility13;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                bVar2 = bVar;
                eVar3 = eVar2;
                l3 = l2;
                textWithAccessibility5 = textWithAccessibility3;
                textWithAccessibility6 = textWithAccessibility4;
                hVar2 = hVar;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.c
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$7(str, str2, eVar3, textWithAccessibility5, textWithAccessibility6, l3, hVar2, bVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        eVar2 = eVar;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                textWithAccessibility3 = textWithAccessibility;
                if (mVarA3.P(textWithAccessibility3)) {
                    i5 = 2048;
                } else {
                    i5 = Defaults.RESPONSE_BODY_LIMIT;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    textWithAccessibility4 = textWithAccessibility2;
                    if (mVarA3.P(textWithAccessibility4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i2 & 32;
                if (i8 != 0) {
                    i3 |= 196608;
                    l2 = l;
                } else {
                    l2 = l;
                    if ((i & 196608) == 0) {
                        if (mVarA3.changed(l2)) {
                            i9 = 131072;
                        } else {
                            i9 = Streams.DEFAULT_BUFFER_SIZE;
                        }
                        i3 |= i9;
                    }
                }
                i10 = i2 & 64;
                if (i10 != 0) {
                    i3 |= 1572864;
                } else if ((i & 1572864) == 0) {
                    if (hVar == null) {
                        iOrdinal = -1;
                    } else {
                        iOrdinal = hVar.ordinal();
                    }
                    if (mVarA3.w(iOrdinal)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i3 |= i11;
                }
                i12 = i2 & Gestures.TYPE_LONG_PRESS;
                if (i12 != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (bVar == null) {
                        iOrdinal2 = -1;
                    } else {
                        iOrdinal2 = bVar.ordinal();
                    }
                    if (mVarA3.w(iOrdinal2)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i3 |= i13;
                }
                i14 = i3;
                if ((4793491 & i14) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (mVarA3.e(z, i14 & 1)) {
                    if (i17 != 0) {
                        eVar2 = e.a;
                    }
                    if (i4 != 0) {
                        textWithAccessibility3 = null;
                    }
                    if (i6 != 0) {
                        textWithAccessibility4 = null;
                    }
                    if (i8 != 0) {
                        l2 = null;
                    }
                    if (i10 != 0) {
                        hVar3 = com.disney.wdpro.support.radial_spinner.h.MEDIUM;
                    } else {
                        hVar3 = hVar;
                    }
                    if (i12 != 0) {
                        bVar3 = t.b.FULL;
                    } else {
                        bVar3 = bVar;
                    }
                    if (w.P()) {
                        w.Y(-405049362, i14, -1, "com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposable (OrionVistaLoaderComposable.kt:65)");
                    }
                    if ((3670016 & i14) == 1048576) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objN = mVarA3.N();
                    if (z2) {
                        objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                        mVarA3.G(objN);
                    } else {
                        objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                        mVarA3.G(objN);
                    }
                    g gVar5 = (g) objN;
                    if ((i14 & 14) == 4) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if ((i14 & 112) == 32) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    boolean z15 = z4 | z3;
                    if ((29360128 & i14) == 8388608) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    z6 = z15 | z5;
                    objN2 = mVarA3.N();
                    if (z6) {
                        eVar4 = eVar2;
                        i15 = i14;
                        i4Var = null;
                        com.disney.wdpro.support.radial_spinner.a aVar112 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                        mVarA3.G(aVar112);
                        objN2 = aVar112;
                    } else {
                        eVar4 = eVar2;
                        i15 = i14;
                        i4Var = null;
                        com.disney.wdpro.support.radial_spinner.a aVar113 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                        mVarA3.G(aVar113);
                        objN2 = aVar113;
                    }
                    com.disney.wdpro.support.radial_spinner.a aVar114 = (com.disney.wdpro.support.radial_spinner.a) objN2;
                    boolean zChanged10 = mVarA3.changed(textWithAccessibility3) | mVarA3.changed(textWithAccessibility4);
                    i16 = i15 & 458752;
                    if (i16 == 131072) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = zChanged10 | z7;
                    objN3 = mVarA3.N();
                    if (z8) {
                        objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                        mVarA3.G(objN3);
                    } else {
                        objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                        mVarA3.G(objN3);
                    }
                    b2Var = (b2) objN3;
                    boolean zChanged11 = mVarA3.changed(b2Var) | mVarA3.P(textWithAccessibility3) | mVarA3.P(textWithAccessibility4);
                    if (i16 == 131072) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = zChanged11 | z9;
                    objN4 = mVarA3.N();
                    if (z10) {
                        objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                        mVarA3.G(objN4);
                    } else {
                        objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                        mVarA3.G(objN4);
                    }
                    Long l8 = l2;
                    TextWithAccessibility textWithAccessibility15 = textWithAccessibility3;
                    TextWithAccessibility textWithAccessibility16 = textWithAccessibility4;
                    z0.e(textWithAccessibility15, textWithAccessibility16, l8, (Function2) objN4, mVarA3, (i15 >> 9) & 1022);
                    e eVar9 = eVar4;
                    e eVarF5 = i3.f(eVar9, 0.0f, 1, i4Var);
                    b2.e.a aVar115 = b2.e.a;
                    d0 d0VarI5 = q.i(aVar115.e(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF9 = mVarA3.f();
                    e eVarE13 = androidx.compose.ui.c.e(mVarA3, eVarF5);
                    z2.g.a aVar116 = z2.g.k0;
                    function0A = aVar116.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A);
                    } else {
                        mVarA3.g();
                    }
                    mVarA = z4.a(mVarA3);
                    z4.b(mVarA, d0VarI5, aVar116.e());
                    z4.b(mVarA, i0VarF9, aVar116.g());
                    function2B = aVar116.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE13, aVar116.f());
                    androidx.compose.foundation.layout.w wVar5 = androidx.compose.foundation.layout.w.a;
                    aVar = e.a;
                    objN5 = mVarA3.N();
                    aVar2 = m.a;
                    if (objN5 == aVar2.a()) {
                        objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.a
                            public final Object invoke(Object obj) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$0$0((g0) obj);
                            }
                        };
                        mVarA3.G(objN5);
                    }
                    e eVarE14 = u.e(aVar, true, (Function1) objN5);
                    d0 d0VarA5 = c0.a(j.a.k(), aVar115.g(), mVarA3, 48);
                    iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                    i0 i0VarF10 = mVarA3.f();
                    e eVarE15 = androidx.compose.ui.c.e(mVarA3, eVarE14);
                    function0A2 = aVar116.a();
                    if (mVarA3.B() == null) {
                        n1.h.d();
                    }
                    mVarA3.k();
                    if (mVarA3.z()) {
                        mVarA3.T(function0A2);
                    } else {
                        mVarA3.g();
                    }
                    mVarA2 = z4.a(mVarA3);
                    z4.b(mVarA2, d0VarA5, aVar116.e());
                    z4.b(mVarA2, i0VarF10, aVar116.g());
                    function2B2 = aVar116.b();
                    if (mVarA2.z()) {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    } else {
                        mVarA2.G(Integer.valueOf(iHashCode2));
                        mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                    }
                    z4.b(mVarA2, eVarE15, aVar116.f());
                    androidx.compose.foundation.layout.g0 g0Var5 = androidx.compose.foundation.layout.g0.a;
                    b80.e.e(gVar5, aVar114, true, (e) null, mVarA3, g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 8);
                    mVar2 = mVarA3;
                    textWithAccessibilityOrionVistaLoaderComposable$lambda$3 = OrionVistaLoaderComposable$lambda$3(b2Var);
                    if (textWithAccessibilityOrionVistaLoaderComposable$lambda$3 != null) {
                        text = null;
                    } else {
                        text = null;
                    }
                    if (text == null) {
                        mVar2.s(1730263090);
                    } else {
                        mVar2.s(1730263091);
                        zChanged = mVar2.changed(b2Var) | mVar2.changed(text);
                        objN6 = mVar2.N();
                        if (zChanged) {
                            objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                                public final Object invoke(Object obj) {
                                    return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                                }
                            };
                            mVar2.G(objN6);
                        } else {
                            objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                                public final Object invoke(Object obj) {
                                    return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                                }
                            };
                            mVar2.G(objN6);
                        }
                        oa.l(text, p2.r(u.f(aVar, false, (Function1) objN6, 1, (Object) null), 0.0f, MESSAGE_TOP_PADDING, 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVar2, 0, 0, 65532);
                        Unit unit5 = Unit.INSTANCE;
                    }
                    mVar2.q();
                    mVar2.i();
                    mVar2.i();
                    if (w.P()) {
                        w.X();
                    }
                    l3 = l8;
                    eVar3 = eVar9;
                    hVar2 = hVar3;
                    textWithAccessibility6 = textWithAccessibility16;
                    bVar2 = bVar3;
                    textWithAccessibility5 = textWithAccessibility15;
                } else {
                    mVar2 = mVarA3;
                    mVar2.n();
                    bVar2 = bVar;
                    eVar3 = eVar2;
                    l3 = l2;
                    textWithAccessibility5 = textWithAccessibility3;
                    textWithAccessibility6 = textWithAccessibility4;
                    hVar2 = hVar;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.c
                        public final Object invoke(Object obj, Object obj2) {
                            return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$7(str, str2, eVar3, textWithAccessibility5, textWithAccessibility6, l3, hVar2, bVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            textWithAccessibility4 = textWithAccessibility2;
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                l2 = l;
            } else {
                l2 = l;
                if ((i & 196608) == 0) {
                    if (mVarA3.changed(l2)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (hVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = hVar.ordinal();
                }
                if (mVarA3.w(iOrdinal)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            i12 = i2 & Gestures.TYPE_LONG_PRESS;
            if (i12 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (bVar == null) {
                    iOrdinal2 = -1;
                } else {
                    iOrdinal2 = bVar.ordinal();
                }
                if (mVarA3.w(iOrdinal2)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i14 = i3;
            if ((4793491 & i14) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i14 & 1)) {
                if (i17 != 0) {
                    eVar2 = e.a;
                }
                if (i4 != 0) {
                    textWithAccessibility3 = null;
                }
                if (i6 != 0) {
                    textWithAccessibility4 = null;
                }
                if (i8 != 0) {
                    l2 = null;
                }
                if (i10 != 0) {
                    hVar3 = com.disney.wdpro.support.radial_spinner.h.MEDIUM;
                } else {
                    hVar3 = hVar;
                }
                if (i12 != 0) {
                    bVar3 = t.b.FULL;
                } else {
                    bVar3 = bVar;
                }
                if (w.P()) {
                    w.Y(-405049362, i14, -1, "com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposable (OrionVistaLoaderComposable.kt:65)");
                }
                if ((3670016 & i14) == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA3.N();
                if (z2) {
                    objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                    mVarA3.G(objN);
                } else {
                    objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                    mVarA3.G(objN);
                }
                g gVar6 = (g) objN;
                if ((i14 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i14 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z16 = z4 | z3;
                if ((29360128 & i14) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z16 | z5;
                objN2 = mVarA3.N();
                if (z6) {
                    eVar4 = eVar2;
                    i15 = i14;
                    i4Var = null;
                    com.disney.wdpro.support.radial_spinner.a aVar117 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                    mVarA3.G(aVar117);
                    objN2 = aVar117;
                } else {
                    eVar4 = eVar2;
                    i15 = i14;
                    i4Var = null;
                    com.disney.wdpro.support.radial_spinner.a aVar118 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                    mVarA3.G(aVar118);
                    objN2 = aVar118;
                }
                com.disney.wdpro.support.radial_spinner.a aVar119 = (com.disney.wdpro.support.radial_spinner.a) objN2;
                boolean zChanged12 = mVarA3.changed(textWithAccessibility3) | mVarA3.changed(textWithAccessibility4);
                i16 = i15 & 458752;
                if (i16 == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zChanged12 | z7;
                objN3 = mVarA3.N();
                if (z8) {
                    objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                    mVarA3.G(objN3);
                } else {
                    objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                    mVarA3.G(objN3);
                }
                b2Var = (b2) objN3;
                boolean zChanged13 = mVarA3.changed(b2Var) | mVarA3.P(textWithAccessibility3) | mVarA3.P(textWithAccessibility4);
                if (i16 == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zChanged13 | z9;
                objN4 = mVarA3.N();
                if (z10) {
                    objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                    mVarA3.G(objN4);
                } else {
                    objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                    mVarA3.G(objN4);
                }
                Long l9 = l2;
                TextWithAccessibility textWithAccessibility17 = textWithAccessibility3;
                TextWithAccessibility textWithAccessibility18 = textWithAccessibility4;
                z0.e(textWithAccessibility17, textWithAccessibility18, l9, (Function2) objN4, mVarA3, (i15 >> 9) & 1022);
                e eVar10 = eVar4;
                e eVarF6 = i3.f(eVar10, 0.0f, 1, i4Var);
                b2.e.a aVar1110 = b2.e.a;
                d0 d0VarI6 = q.i(aVar1110.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF11 = mVarA3.f();
                e eVarE16 = androidx.compose.ui.c.e(mVarA3, eVarF6);
                z2.g.a aVar1111 = z2.g.k0;
                function0A = aVar1111.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarI6, aVar1111.e());
                z4.b(mVarA, i0VarF11, aVar1111.g());
                function2B = aVar1111.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE16, aVar1111.f());
                androidx.compose.foundation.layout.w wVar6 = androidx.compose.foundation.layout.w.a;
                aVar = e.a;
                objN5 = mVarA3.N();
                aVar2 = m.a;
                if (objN5 == aVar2.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.a
                        public final Object invoke(Object obj) {
                            return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$0$0((g0) obj);
                        }
                    };
                    mVarA3.G(objN5);
                }
                e eVarE17 = u.e(aVar, true, (Function1) objN5);
                d0 d0VarA6 = c0.a(j.a.k(), aVar1110.g(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF12 = mVarA3.f();
                e eVarE18 = androidx.compose.ui.c.e(mVarA3, eVarE17);
                function0A2 = aVar1111.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarA6, aVar1111.e());
                z4.b(mVarA2, i0VarF12, aVar1111.g());
                function2B2 = aVar1111.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE18, aVar1111.f());
                androidx.compose.foundation.layout.g0 g0Var6 = androidx.compose.foundation.layout.g0.a;
                b80.e.e(gVar6, aVar119, true, (e) null, mVarA3, g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 8);
                mVar2 = mVarA3;
                textWithAccessibilityOrionVistaLoaderComposable$lambda$3 = OrionVistaLoaderComposable$lambda$3(b2Var);
                if (textWithAccessibilityOrionVistaLoaderComposable$lambda$3 != null) {
                    text = null;
                } else {
                    text = null;
                }
                if (text == null) {
                    mVar2.s(1730263090);
                } else {
                    mVar2.s(1730263091);
                    zChanged = mVar2.changed(b2Var) | mVar2.changed(text);
                    objN6 = mVar2.N();
                    if (zChanged) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                            public final Object invoke(Object obj) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                            }
                        };
                        mVar2.G(objN6);
                    } else {
                        objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                            public final Object invoke(Object obj) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                            }
                        };
                        mVar2.G(objN6);
                    }
                    oa.l(text, p2.r(u.f(aVar, false, (Function1) objN6, 1, (Object) null), 0.0f, MESSAGE_TOP_PADDING, 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVar2, 0, 0, 65532);
                    Unit unit6 = Unit.INSTANCE;
                }
                mVar2.q();
                mVar2.i();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                l3 = l9;
                eVar3 = eVar10;
                hVar2 = hVar3;
                textWithAccessibility6 = textWithAccessibility18;
                bVar2 = bVar3;
                textWithAccessibility5 = textWithAccessibility17;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                bVar2 = bVar;
                eVar3 = eVar2;
                l3 = l2;
                textWithAccessibility5 = textWithAccessibility3;
                textWithAccessibility6 = textWithAccessibility4;
                hVar2 = hVar;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.c
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$7(str, str2, eVar3, textWithAccessibility5, textWithAccessibility6, l3, hVar2, bVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        textWithAccessibility3 = textWithAccessibility;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                textWithAccessibility4 = textWithAccessibility2;
                if (mVarA3.P(textWithAccessibility4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i2 & 32;
            if (i8 != 0) {
                i3 |= 196608;
                l2 = l;
            } else {
                l2 = l;
                if ((i & 196608) == 0) {
                    if (mVarA3.changed(l2)) {
                        i9 = 131072;
                    } else {
                        i9 = Streams.DEFAULT_BUFFER_SIZE;
                    }
                    i3 |= i9;
                }
            }
            i10 = i2 & 64;
            if (i10 != 0) {
                i3 |= 1572864;
            } else if ((i & 1572864) == 0) {
                if (hVar == null) {
                    iOrdinal = -1;
                } else {
                    iOrdinal = hVar.ordinal();
                }
                if (mVarA3.w(iOrdinal)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i3 |= i11;
            }
            i12 = i2 & Gestures.TYPE_LONG_PRESS;
            if (i12 != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (bVar == null) {
                    iOrdinal2 = -1;
                } else {
                    iOrdinal2 = bVar.ordinal();
                }
                if (mVarA3.w(iOrdinal2)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i3 |= i13;
            }
            i14 = i3;
            if ((4793491 & i14) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (mVarA3.e(z, i14 & 1)) {
                if (i17 != 0) {
                    eVar2 = e.a;
                }
                if (i4 != 0) {
                    textWithAccessibility3 = null;
                }
                if (i6 != 0) {
                    textWithAccessibility4 = null;
                }
                if (i8 != 0) {
                    l2 = null;
                }
                if (i10 != 0) {
                    hVar3 = com.disney.wdpro.support.radial_spinner.h.MEDIUM;
                } else {
                    hVar3 = hVar;
                }
                if (i12 != 0) {
                    bVar3 = t.b.FULL;
                } else {
                    bVar3 = bVar;
                }
                if (w.P()) {
                    w.Y(-405049362, i14, -1, "com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposable (OrionVistaLoaderComposable.kt:65)");
                }
                if ((3670016 & i14) == 1048576) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objN = mVarA3.N();
                if (z2) {
                    objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                    mVarA3.G(objN);
                } else {
                    objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                    mVarA3.G(objN);
                }
                g gVar7 = (g) objN;
                if ((i14 & 14) == 4) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if ((i14 & 112) == 32) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z17 = z4 | z3;
                if ((29360128 & i14) == 8388608) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                z6 = z17 | z5;
                objN2 = mVarA3.N();
                if (z6) {
                    eVar4 = eVar2;
                    i15 = i14;
                    i4Var = null;
                    com.disney.wdpro.support.radial_spinner.a aVar1112 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                    mVarA3.G(aVar1112);
                    objN2 = aVar1112;
                } else {
                    eVar4 = eVar2;
                    i15 = i14;
                    i4Var = null;
                    com.disney.wdpro.support.radial_spinner.a aVar1113 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                    mVarA3.G(aVar1113);
                    objN2 = aVar1113;
                }
                com.disney.wdpro.support.radial_spinner.a aVar1114 = (com.disney.wdpro.support.radial_spinner.a) objN2;
                boolean zChanged14 = mVarA3.changed(textWithAccessibility3) | mVarA3.changed(textWithAccessibility4);
                i16 = i15 & 458752;
                if (i16 == 131072) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                z8 = zChanged14 | z7;
                objN3 = mVarA3.N();
                if (z8) {
                    objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                    mVarA3.G(objN3);
                } else {
                    objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                    mVarA3.G(objN3);
                }
                b2Var = (b2) objN3;
                boolean zChanged15 = mVarA3.changed(b2Var) | mVarA3.P(textWithAccessibility3) | mVarA3.P(textWithAccessibility4);
                if (i16 == 131072) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zChanged15 | z9;
                objN4 = mVarA3.N();
                if (z10) {
                    objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                    mVarA3.G(objN4);
                } else {
                    objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                    mVarA3.G(objN4);
                }
                Long l10 = l2;
                TextWithAccessibility textWithAccessibility19 = textWithAccessibility3;
                TextWithAccessibility textWithAccessibility110 = textWithAccessibility4;
                z0.e(textWithAccessibility19, textWithAccessibility110, l10, (Function2) objN4, mVarA3, (i15 >> 9) & 1022);
                e eVar11 = eVar4;
                e eVarF7 = i3.f(eVar11, 0.0f, 1, i4Var);
                b2.e.a aVar1115 = b2.e.a;
                d0 d0VarI7 = q.i(aVar1115.e(), false);
                iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF13 = mVarA3.f();
                e eVarE19 = androidx.compose.ui.c.e(mVarA3, eVarF7);
                z2.g.a aVar1116 = z2.g.k0;
                function0A = aVar1116.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A);
                } else {
                    mVarA3.g();
                }
                mVarA = z4.a(mVarA3);
                z4.b(mVarA, d0VarI7, aVar1116.e());
                z4.b(mVarA, i0VarF13, aVar1116.g());
                function2B = aVar1116.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE19, aVar1116.f());
                androidx.compose.foundation.layout.w wVar7 = androidx.compose.foundation.layout.w.a;
                aVar = e.a;
                objN5 = mVarA3.N();
                aVar2 = m.a;
                if (objN5 == aVar2.a()) {
                    objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.a
                        public final Object invoke(Object obj) {
                            return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$0$0((g0) obj);
                        }
                    };
                    mVarA3.G(objN5);
                }
                e eVarE110 = u.e(aVar, true, (Function1) objN5);
                d0 d0VarA7 = c0.a(j.a.k(), aVar1115.g(), mVarA3, 48);
                iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
                i0 i0VarF14 = mVarA3.f();
                e eVarE111 = androidx.compose.ui.c.e(mVarA3, eVarE110);
                function0A2 = aVar1116.a();
                if (mVarA3.B() == null) {
                    n1.h.d();
                }
                mVarA3.k();
                if (mVarA3.z()) {
                    mVarA3.T(function0A2);
                } else {
                    mVarA3.g();
                }
                mVarA2 = z4.a(mVarA3);
                z4.b(mVarA2, d0VarA7, aVar1116.e());
                z4.b(mVarA2, i0VarF14, aVar1116.g());
                function2B2 = aVar1116.b();
                if (mVarA2.z()) {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                } else {
                    mVarA2.G(Integer.valueOf(iHashCode2));
                    mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
                }
                z4.b(mVarA2, eVarE111, aVar1116.f());
                androidx.compose.foundation.layout.g0 g0Var7 = androidx.compose.foundation.layout.g0.a;
                b80.e.e(gVar7, aVar1114, true, (e) null, mVarA3, g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 8);
                mVar2 = mVarA3;
                textWithAccessibilityOrionVistaLoaderComposable$lambda$3 = OrionVistaLoaderComposable$lambda$3(b2Var);
                if (textWithAccessibilityOrionVistaLoaderComposable$lambda$3 != null) {
                    text = null;
                } else {
                    text = null;
                }
                if (text == null) {
                    mVar2.s(1730263090);
                } else {
                    mVar2.s(1730263091);
                    zChanged = mVar2.changed(b2Var) | mVar2.changed(text);
                    objN6 = mVar2.N();
                    if (zChanged) {
                        objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                            public final Object invoke(Object obj) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                            }
                        };
                        mVar2.G(objN6);
                    } else {
                        objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                            public final Object invoke(Object obj) {
                                return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                            }
                        };
                        mVar2.G(objN6);
                    }
                    oa.l(text, p2.r(u.f(aVar, false, (Function1) objN6, 1, (Object) null), 0.0f, MESSAGE_TOP_PADDING, 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVar2, 0, 0, 65532);
                    Unit unit7 = Unit.INSTANCE;
                }
                mVar2.q();
                mVar2.i();
                mVar2.i();
                if (w.P()) {
                    w.X();
                }
                l3 = l10;
                eVar3 = eVar11;
                hVar2 = hVar3;
                textWithAccessibility6 = textWithAccessibility110;
                bVar2 = bVar3;
                textWithAccessibility5 = textWithAccessibility19;
            } else {
                mVar2 = mVarA3;
                mVar2.n();
                bVar2 = bVar;
                eVar3 = eVar2;
                l3 = l2;
                textWithAccessibility5 = textWithAccessibility3;
                textWithAccessibility6 = textWithAccessibility4;
                hVar2 = hVar;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.c
                    public final Object invoke(Object obj, Object obj2) {
                        return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$7(str, str2, eVar3, textWithAccessibility5, textWithAccessibility6, l3, hVar2, bVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        textWithAccessibility4 = textWithAccessibility2;
        i8 = i2 & 32;
        if (i8 != 0) {
            i3 |= 196608;
            l2 = l;
        } else {
            l2 = l;
            if ((i & 196608) == 0) {
                if (mVarA3.changed(l2)) {
                    i9 = 131072;
                } else {
                    i9 = Streams.DEFAULT_BUFFER_SIZE;
                }
                i3 |= i9;
            }
        }
        i10 = i2 & 64;
        if (i10 != 0) {
            i3 |= 1572864;
        } else if ((i & 1572864) == 0) {
            if (hVar == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = hVar.ordinal();
            }
            if (mVarA3.w(iOrdinal)) {
                i11 = 1048576;
            } else {
                i11 = 524288;
            }
            i3 |= i11;
        }
        i12 = i2 & Gestures.TYPE_LONG_PRESS;
        if (i12 != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (bVar == null) {
                iOrdinal2 = -1;
            } else {
                iOrdinal2 = bVar.ordinal();
            }
            if (mVarA3.w(iOrdinal2)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i3 |= i13;
        }
        i14 = i3;
        if ((4793491 & i14) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (mVarA3.e(z, i14 & 1)) {
            if (i17 != 0) {
                eVar2 = e.a;
            }
            if (i4 != 0) {
                textWithAccessibility3 = null;
            }
            if (i6 != 0) {
                textWithAccessibility4 = null;
            }
            if (i8 != 0) {
                l2 = null;
            }
            if (i10 != 0) {
                hVar3 = com.disney.wdpro.support.radial_spinner.h.MEDIUM;
            } else {
                hVar3 = hVar;
            }
            if (i12 != 0) {
                bVar3 = t.b.FULL;
            } else {
                bVar3 = bVar;
            }
            if (w.P()) {
                w.Y(-405049362, i14, -1, "com.disney.wdpro.ma.orion.compose.ui.common.loader.OrionVistaLoaderComposable (OrionVistaLoaderComposable.kt:65)");
            }
            if ((3670016 & i14) == 1048576) {
                z2 = true;
            } else {
                z2 = false;
            }
            objN = mVarA3.N();
            if (z2) {
                objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                mVarA3.G(objN);
            } else {
                objN = new g((String) null, (i) null, hVar3, (f) null, d.LOTTIE, (Function0) null, (Function0) null, 107, (DefaultConstructorMarker) null);
                mVarA3.G(objN);
            }
            g gVar8 = (g) objN;
            if ((i14 & 14) == 4) {
                z3 = true;
            } else {
                z3 = false;
            }
            if ((i14 & 112) == 32) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z18 = z4 | z3;
            if ((29360128 & i14) == 8388608) {
                z5 = true;
            } else {
                z5 = false;
            }
            z6 = z18 | z5;
            objN2 = mVarA3.N();
            if (z6) {
                eVar4 = eVar2;
                i15 = i14;
                i4Var = null;
                com.disney.wdpro.support.radial_spinner.a aVar1117 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                mVarA3.G(aVar1117);
                objN2 = aVar1117;
            } else {
                eVar4 = eVar2;
                i15 = i14;
                i4Var = null;
                com.disney.wdpro.support.radial_spinner.a aVar1118 = new com.disney.wdpro.support.radial_spinner.a(str, str2, t.c.MA, bVar3, (Map) null, 16, (DefaultConstructorMarker) null);
                mVarA3.G(aVar1118);
                objN2 = aVar1118;
            }
            com.disney.wdpro.support.radial_spinner.a aVar1119 = (com.disney.wdpro.support.radial_spinner.a) objN2;
            boolean zChanged16 = mVarA3.changed(textWithAccessibility3) | mVarA3.changed(textWithAccessibility4);
            i16 = i15 & 458752;
            if (i16 == 131072) {
                z7 = true;
            } else {
                z7 = false;
            }
            z8 = zChanged16 | z7;
            objN3 = mVarA3.N();
            if (z8) {
                objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                mVarA3.G(objN3);
            } else {
                objN3 = j4.i(textWithAccessibility3, i4Var, 2, i4Var);
                mVarA3.G(objN3);
            }
            b2Var = (b2) objN3;
            boolean zChanged17 = mVarA3.changed(b2Var) | mVarA3.P(textWithAccessibility3) | mVarA3.P(textWithAccessibility4);
            if (i16 == 131072) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = zChanged17 | z9;
            objN4 = mVarA3.N();
            if (z10) {
                objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                mVarA3.G(objN4);
            } else {
                objN4 = new OrionVistaLoaderComposableKt$OrionVistaLoaderComposable$1$1(textWithAccessibility3, textWithAccessibility4, l2, b2Var, null);
                mVarA3.G(objN4);
            }
            Long l11 = l2;
            TextWithAccessibility textWithAccessibility111 = textWithAccessibility3;
            TextWithAccessibility textWithAccessibility112 = textWithAccessibility4;
            z0.e(textWithAccessibility111, textWithAccessibility112, l11, (Function2) objN4, mVarA3, (i15 >> 9) & 1022);
            e eVar12 = eVar4;
            e eVarF8 = i3.f(eVar12, 0.0f, 1, i4Var);
            b2.e.a aVar11110 = b2.e.a;
            d0 d0VarI8 = q.i(aVar11110.e(), false);
            iHashCode = Long.hashCode(n1.h.b(mVarA3, 0));
            i0 i0VarF15 = mVarA3.f();
            e eVarE112 = androidx.compose.ui.c.e(mVarA3, eVarF8);
            z2.g.a aVar11111 = z2.g.k0;
            function0A = aVar11111.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A);
            } else {
                mVarA3.g();
            }
            mVarA = z4.a(mVarA3);
            z4.b(mVarA, d0VarI8, aVar11111.e());
            z4.b(mVarA, i0VarF15, aVar11111.g());
            function2B = aVar11111.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE112, aVar11111.f());
            androidx.compose.foundation.layout.w wVar8 = androidx.compose.foundation.layout.w.a;
            aVar = e.a;
            objN5 = mVarA3.N();
            aVar2 = m.a;
            if (objN5 == aVar2.a()) {
                objN5 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.a
                    public final Object invoke(Object obj) {
                        return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$0$0((g0) obj);
                    }
                };
                mVarA3.G(objN5);
            }
            e eVarE113 = u.e(aVar, true, (Function1) objN5);
            d0 d0VarA8 = c0.a(j.a.k(), aVar11110.g(), mVarA3, 48);
            iHashCode2 = Long.hashCode(n1.h.b(mVarA3, 0));
            i0 i0VarF16 = mVarA3.f();
            e eVarE114 = androidx.compose.ui.c.e(mVarA3, eVarE113);
            function0A2 = aVar11111.a();
            if (mVarA3.B() == null) {
                n1.h.d();
            }
            mVarA3.k();
            if (mVarA3.z()) {
                mVarA3.T(function0A2);
            } else {
                mVarA3.g();
            }
            mVarA2 = z4.a(mVarA3);
            z4.b(mVarA2, d0VarA8, aVar11111.e());
            z4.b(mVarA2, i0VarF16, aVar11111.g());
            function2B2 = aVar11111.b();
            if (mVarA2.z()) {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            } else {
                mVarA2.G(Integer.valueOf(iHashCode2));
                mVarA2.c(Integer.valueOf(iHashCode2), function2B2);
            }
            z4.b(mVarA2, eVarE114, aVar11111.f());
            androidx.compose.foundation.layout.g0 g0Var8 = androidx.compose.foundation.layout.g0.a;
            b80.e.e(gVar8, aVar1119, true, (e) null, mVarA3, g.$stable | 384 | (com.disney.wdpro.support.radial_spinner.a.$stable << 3), 8);
            mVar2 = mVarA3;
            textWithAccessibilityOrionVistaLoaderComposable$lambda$3 = OrionVistaLoaderComposable$lambda$3(b2Var);
            if (textWithAccessibilityOrionVistaLoaderComposable$lambda$3 != null) {
                text = null;
            } else {
                text = null;
            }
            if (text == null) {
                mVar2.s(1730263090);
            } else {
                mVar2.s(1730263091);
                zChanged = mVar2.changed(b2Var) | mVar2.changed(text);
                objN6 = mVar2.N();
                if (zChanged) {
                    objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                        public final Object invoke(Object obj) {
                            return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                        }
                    };
                    mVar2.G(objN6);
                } else {
                    objN6 = new Function1() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.b
                        public final Object invoke(Object obj) {
                            return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$6$1$1$0$0(text, b2Var, (g0) obj);
                        }
                    };
                    mVar2.G(objN6);
                }
                oa.l(text, p2.r(u.f(aVar, false, (Function1) objN6, 1, (Object) null), 0.0f, MESSAGE_TOP_PADDING, 0.0f, 0.0f, 13, (Object) null), 0L, 0L, (z) null, (e0) null, (n3.m) null, 0L, (k) null, (u3.j) null, 0L, 0, false, 0, 0, (Function1) null, g3.c(MAHyperionTypography.Companion.getTextStyle-XO-JAsU$default(MAHyperionTypography.Companion, MAHyperionTypography.HyperionFontWeight.HEAVY_700, 14, MAHyperionColors.INSTANCE.getCoolGrey().getColor700-0d7_KjU(), (n3.m) null, (Integer) null, 24, (Object) null), 0L, 0L, (e0) null, (z) null, (a0) null, (n3.m) null, (String) null, 0L, (u3.a) null, (u3.q) null, (q3.e) null, 0L, (k) null, (v1) null, (j2.g) null, u3.j.b.a(), 0, 0L, (s) null, (o0) null, (u3.h) null, 0, 0, (u3.u) null, 16744447, (Object) null), mVar2, 0, 0, 65532);
                Unit unit8 = Unit.INSTANCE;
            }
            mVar2.q();
            mVar2.i();
            mVar2.i();
            if (w.P()) {
                w.X();
            }
            l3 = l11;
            eVar3 = eVar12;
            hVar2 = hVar3;
            textWithAccessibility6 = textWithAccessibility112;
            bVar2 = bVar3;
            textWithAccessibility5 = textWithAccessibility111;
        } else {
            mVar2 = mVarA3;
            mVar2.n();
            bVar2 = bVar;
            eVar3 = eVar2;
            l3 = l2;
            textWithAccessibility5 = textWithAccessibility3;
            textWithAccessibility6 = textWithAccessibility4;
            hVar2 = hVar;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.orion.compose.ui.common.loader.c
                public final Object invoke(Object obj, Object obj2) {
                    return OrionVistaLoaderComposableKt.OrionVistaLoaderComposable$lambda$7(str, str2, eVar3, textWithAccessibility5, textWithAccessibility6, l3, hVar2, bVar2, i, i2, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TextWithAccessibility OrionVistaLoaderComposable$lambda$3(b2<TextWithAccessibility> b2Var) {
        return (TextWithAccessibility) b2Var.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionVistaLoaderComposable$lambda$6$0$0(g0 g0Var) {
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionVistaLoaderComposable$lambda$6$1$1$0$0(String str, b2 b2Var, g0 g0Var) {
        String accessibilityText;
        Intrinsics.checkNotNullParameter(g0Var, "$this$semantics");
        TextWithAccessibility textWithAccessibilityOrionVistaLoaderComposable$lambda$3 = OrionVistaLoaderComposable$lambda$3(b2Var);
        if (textWithAccessibilityOrionVistaLoaderComposable$lambda$3 != null && (accessibilityText = textWithAccessibilityOrionVistaLoaderComposable$lambda$3.getAccessibilityText()) != null) {
            if (accessibilityText.length() <= 0) {
                accessibilityText = null;
            }
            if (accessibilityText != null) {
                str = accessibilityText;
            }
        }
        g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit OrionVistaLoaderComposable$lambda$7(String str, String str2, e eVar, TextWithAccessibility textWithAccessibility, TextWithAccessibility textWithAccessibility2, Long l, com.disney.wdpro.support.radial_spinner.h hVar, t.b bVar, int i, int i2, m mVar, int i3) {
        OrionVistaLoaderComposable(str, str2, eVar, textWithAccessibility, textWithAccessibility2, l, hVar, bVar, mVar, b3.a(i | 1), i2);
        return Unit.INSTANCE;
    }
}
