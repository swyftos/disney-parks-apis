package com.disney.wdpro.ma.jetpack.compose.composable.ma_switch;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h1;
import androidx.compose.foundation.layout.e2;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.layout.p;
import androidx.compose.foundation.layout.u;
import androidx.compose.foundation.layout.v;
import androidx.compose.foundation.w;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.h3;
import androidx.compose.ui.platform.w1;
import b1.b2;
import b1.k3;
import b1.s2;
import b1.y1;
import c0.f2;
import c0.j1;
import c0.q0;
import c0.r0;
import com.google.ar.core.ImageMetadata;
import e0.l;
import e0.m;
import k1.b0;
import k1.c0;
import k1.d3;
import k1.g2;
import k1.k2;
import k1.l3;
import k1.m0;
import k1.n0;
import k1.n3;
import k1.o1;
import k1.q3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import u2.d0;
import u3.n;
import u3.t;
import z.e0;
import z.u2;

/* JADX INFO: loaded from: hkdl-dex\classes18.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0091\u0001\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aS\u0010\u001c\u001a\u00020\u0003*\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010#\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"\u001aI\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*\"\b\b\u0000\u0010%*\u00020$2\u0006\u0010&\u001a\u00028\u00002\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0001¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010-\u001a\u00020\u0005*\u00020\u0005H\u0000¢\u0006\u0004\b-\u0010.\"\u0014\u0010/\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u0017018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103\"\u0014\u00104\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00100\"\u0014\u00105\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00100\"&\u00107\u001a\b\u0012\u0004\u0012\u00020\u0000068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b;\u0010<\u001a\u0004\b9\u0010:¨\u0006>²\u0006\f\u0010\u001f\u001a\u00020\u001e8\nX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u00020\u001e8\nX\u008a\u0084\u0002"}, d2 = {"", "checked", "Lkotlin/Function1;", "", "onCheckedChange", "Landroidx/compose/ui/Modifier;", "modifier", "enabled", "Le0/m;", "interactionSource", "Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;", "colors", "Lu3/h;", "minBoundPadding", "maxBoundPadding", "trackStrokeWidth", "trackWidth", "thumbDiameter", "defaultSwitchPadding", "MASwitch-Qk2qQNU", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLe0/m;Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;FFFFFFLandroidx/compose/runtime/Composer;III)V", "MASwitch", "Landroidx/compose/foundation/layout/u;", "", "thumbValue", "Le0/k;", "SwitchImpl-KuetKXA", "(Landroidx/compose/foundation/layout/u;ZZLcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;FLe0/k;FFFLandroidx/compose/runtime/Composer;I)V", "SwitchImpl", "Lg2/f;", "Landroidx/compose/ui/graphics/i0;", "trackColor", "strokeWidth", "drawTrack-RPmYEkk", "(Lg2/f;JFF)V", "drawTrack", "", "T", "value", "onValueChange", "Lc0/q0;", "anchors", "Lc0/l;", "rememberAnchoredDraggableStateFor", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lc0/q0;Landroidx/compose/runtime/Composer;I)Lc0/l;", "minimumTouchTargetSize", "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;", "ThumbRippleRadius", "F", "Lz/u2;", "AnimationSpec", "Lz/u2;", "ThumbDefaultElevation", "ThumbPressedElevation", "Lk1/g2;", "LocalMinimumTouchTargetEnforcement", "Lk1/g2;", "getLocalMinimumTouchTargetEnforcement", "()Lk1/g2;", "getLocalMinimumTouchTargetEnforcement$annotations", "()V", "thumbColor", "ma-jetpack-compose_release"}, k = ImageMetadata.COLOR_CORRECTION_GAINS, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMASwitchTouchTarget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MASwitchTouchTarget.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/MASwitchTouchTargetKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 15 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 17 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 18 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,500:1\n1282#2,6:501\n1282#2,6:516\n1282#2,6:522\n1282#2,6:528\n1282#2,6:576\n1282#2,6:582\n1282#2,6:588\n1282#2,6:597\n1282#2,6:617\n1282#2,6:623\n1282#2,6:629\n1282#2,6:635\n113#3:507\n113#3:508\n113#3:509\n113#3:510\n113#3:511\n113#3:512\n113#3:653\n113#3:654\n113#3:655\n52#4:513\n49#4:596\n75#5:514\n75#5:534\n75#5:594\n75#5:595\n75#5:651\n75#5:652\n1#6:515\n70#7:535\n67#7,9:536\n77#7:575\n80#8,6:545\n87#8,3:560\n90#8,2:569\n94#8:574\n391#9,9:551\n400#9,3:571\n4360#10,6:563\n69#11:603\n69#11:610\n70#12:604\n53#12,3:607\n70#12:611\n53#12,3:614\n80#12:645\n22#13:605\n22#13:612\n30#14:606\n30#14:613\n110#15:641\n85#16:642\n85#16:643\n32#17:644\n66#18,5:646\n*S KotlinDebug\n*F\n+ 1 MASwitchTouchTarget.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/MASwitchTouchTargetKt\n*L\n106#1:501,6\n121#1:516,6\n127#1:522,6\n132#1:528,6\n220#1:576,6\n222#1:582,6\n245#1:588,6\n260#1:597,6\n417#1:617,6\n423#1:623,6\n424#1:629,6\n429#1:635,6\n108#1:507\n109#1:508\n110#1:509\n111#1:510\n112#1:511\n113#1:512\n283#1:653\n288#1:654\n289#1:655\n117#1:513\n250#1:596\n118#1:514\n135#1:534\n249#1:594\n250#1:595\n451#1:651\n453#1:652\n150#1:535\n150#1:536,9\n150#1:575\n150#1:545,6\n150#1:560,3\n150#1:569,2\n150#1:574\n150#1:551,9\n150#1:571,3\n150#1:563,6\n275#1:603\n276#1:610\n275#1:604\n275#1:607,3\n276#1:611\n276#1:614,3\n260#1:645\n275#1:605\n276#1:612\n275#1:606\n276#1:613\n445#1:641\n241#1:642\n248#1:643\n260#1:644\n434#1:646,5\n*E\n"})
public final class MASwitchTouchTargetKt {
    private static final float ThumbRippleRadius = u3.h.h(24);
    private static final u2<Float> AnimationSpec = new u2<>(100, 0, (e0) null, 6, (DefaultConstructorMarker) null);
    private static final float ThumbDefaultElevation = u3.h.h(1);
    private static final float ThumbPressedElevation = u3.h.h(6);
    private static final g2<Boolean> LocalMinimumTouchTargetEnforcement = b0.j(new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.c
        public final Object invoke() {
            return Boolean.valueOf(MASwitchTouchTargetKt.LocalMinimumTouchTargetEnforcement$lambda$0());
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean LocalMinimumTouchTargetEnforcement$lambda$0() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0127  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:105:0x0136  */
    /* JADX WARN: Code duplicated, block: B:107:0x013c  */
    /* JADX WARN: Code duplicated, block: B:108:0x013f  */
    /* JADX WARN: Code duplicated, block: B:110:0x0144  */
    /* JADX WARN: Code duplicated, block: B:113:0x014a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0151  */
    /* JADX WARN: Code duplicated, block: B:117:0x0159  */
    /* JADX WARN: Code duplicated, block: B:119:0x015f  */
    /* JADX WARN: Code duplicated, block: B:120:0x0162  */
    /* JADX WARN: Code duplicated, block: B:124:0x0174  */
    /* JADX WARN: Code duplicated, block: B:128:0x017d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0187  */
    /* JADX WARN: Code duplicated, block: B:133:0x0191  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:154:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:156:0x0202  */
    /* JADX WARN: Code duplicated, block: B:157:0x0208  */
    /* JADX WARN: Code duplicated, block: B:159:0x020b  */
    /* JADX WARN: Code duplicated, block: B:161:0x0212  */
    /* JADX WARN: Code duplicated, block: B:162:0x021a  */
    /* JADX WARN: Code duplicated, block: B:164:0x021e  */
    /* JADX WARN: Code duplicated, block: B:165:0x0226  */
    /* JADX WARN: Code duplicated, block: B:167:0x022a  */
    /* JADX WARN: Code duplicated, block: B:168:0x0232  */
    /* JADX WARN: Code duplicated, block: B:170:0x0236  */
    /* JADX WARN: Code duplicated, block: B:171:0x023d  */
    /* JADX WARN: Code duplicated, block: B:174:0x0248  */
    /* JADX WARN: Code duplicated, block: B:175:0x0253  */
    /* JADX WARN: Code duplicated, block: B:178:0x0286  */
    /* JADX WARN: Code duplicated, block: B:180:0x028e  */
    /* JADX WARN: Code duplicated, block: B:183:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:185:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:187:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:190:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:193:0x0315  */
    /* JADX WARN: Code duplicated, block: B:194:0x0318  */
    /* JADX WARN: Code duplicated, block: B:196:0x031b  */
    /* JADX WARN: Code duplicated, block: B:197:0x0340  */
    /* JADX WARN: Code duplicated, block: B:200:0x0348  */
    /* JADX WARN: Code duplicated, block: B:203:0x035c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:205:0x035f  */
    /* JADX WARN: Code duplicated, block: B:208:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:211:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:212:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:215:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:217:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:220:0x045c  */
    /* JADX WARN: Code duplicated, block: B:222:0x046d  */
    /* JADX WARN: Code duplicated, block: B:225:0x0487  */
    /* JADX WARN: Code duplicated, block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:52:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:57:0x009a  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:92:0x0107  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0116  */
    /* JADX WARN: Code duplicated, block: B:97:0x011c  */
    /* JADX WARN: Code duplicated, block: B:98:0x011f  */
    /* JADX INFO: renamed from: MASwitch-Qk2qQNU, reason: not valid java name */
    public static final void m64MASwitchQk2qQNU(final boolean z, final Function1<? super Boolean, Unit> function1, Modifier modifier, boolean z2, m mVar, SwitchColors switchColors, float f, float f2, float f3, float f4, float f5, float f6, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        boolean z3;
        int i6;
        int i7;
        int i8;
        SwitchColors switchColors2;
        int i9;
        float f7;
        int i10;
        int i11;
        float fH;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean z4;
        Composer composer2;
        final float fH2;
        final SwitchColors switchColors3;
        final float f8;
        final Modifier modifier3;
        final boolean z5;
        final float f9;
        final float f10;
        final float f11;
        final float f12;
        final m mVar2;
        d3 d3VarF;
        Modifier modifier4;
        m mVar3;
        Composer composer3;
        SwitchColors switchColorsM69colorsSQMK_m0;
        float fH3;
        float fH4;
        float fH5;
        float fH6;
        Object objO;
        final float fV1;
        final float fV2;
        boolean zX;
        Object objO2;
        Function1<? super Boolean, Unit> function2;
        Object objO3;
        boolean z6;
        boolean z7;
        m mVar4;
        Modifier modifierA;
        Modifier modifierMinimumTouchTargetSize;
        int iHashCode;
        Function0 function0A;
        Composer composerA;
        Function2 function2B;
        Object objO4;
        int i27;
        Composer composerD = composer.D(1158017122);
        if ((i & 6) == 0) {
            i4 = (composerD.w(z) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerD.R(function1) ? 32 : 16;
        }
        int i28 = i3 & 4;
        if (i28 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i4 |= composerD.changed(modifier2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z2;
                    if (composerD.w(z3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i & 24576) == 0) {
                        if (composerD.changed(mVar)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i & ImageMetadata.EDGE_MODE) == 0) {
                        switchColors2 = switchColors;
                        if ((i3 & 32) == 0 || !composerD.changed(switchColors2)) {
                            i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                        } else {
                            i27 = 131072;
                        }
                        i4 |= i27;
                    } else {
                        switchColors2 = switchColors;
                    }
                    i9 = i3 & 64;
                    if (i9 != 0) {
                        i4 |= 1572864;
                        f7 = f;
                    } else {
                        f7 = f;
                        if ((i & 1572864) == 0) {
                            if (composerD.x(f7)) {
                                i10 = ImageMetadata.SHADING_MODE;
                            } else {
                                i10 = ImageMetadata.LENS_APERTURE;
                            }
                            i4 |= i10;
                        }
                    }
                    i11 = i3 & 128;
                    if (i11 != 0) {
                        i4 |= 12582912;
                        fH = f2;
                    } else {
                        fH = f2;
                        if ((i & 12582912) == 0) {
                            if (composerD.x(fH)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i4 |= i12;
                        }
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                        i14 = i13;
                    } else {
                        i14 = i13;
                        if ((i & 100663296) == 0) {
                            if (composerD.x(f3)) {
                                i15 = 67108864;
                            } else {
                                i15 = 33554432;
                            }
                            i4 |= i15;
                        }
                    }
                    i16 = i3 & 512;
                    if (i16 != 0) {
                        i4 |= 805306368;
                        i17 = i16;
                    } else {
                        i17 = i16;
                        if ((i & 805306368) == 0) {
                            if (composerD.x(f4)) {
                                i18 = 536870912;
                            } else {
                                i18 = 268435456;
                            }
                            i4 |= i18;
                        }
                    }
                    i19 = i3 & 1024;
                    if (i19 != 0) {
                        i21 = i2 | 6;
                        i20 = i19;
                    } else {
                        i20 = i19;
                        if ((i2 & 6) == 0) {
                            if (composerD.x(f5)) {
                                i22 = 4;
                            } else {
                                i22 = 2;
                            }
                            i21 = i2 | i22;
                        } else {
                            i21 = i2;
                        }
                    }
                    i23 = i3 & 2048;
                    if (i23 != 0) {
                        i21 |= 48;
                        i24 = i23;
                    } else {
                        i24 = i23;
                        if ((i2 & 48) == 0) {
                            if (composerD.x(f6)) {
                                i25 = 32;
                            } else {
                                i25 = 16;
                            }
                            i21 |= i25;
                        }
                    }
                    i26 = i21;
                    if ((i4 & 306783379) == 306783378 || (i26 & 19) != 18) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (composerD.g(z4, i4 & 1)) {
                        composerD.S();
                        if ((i & 1) != 0 || composerD.s()) {
                            if (i28 != 0) {
                                modifier4 = Modifier.a;
                            } else {
                                modifier4 = modifier2;
                            }
                            if (i5 != 0) {
                                z3 = true;
                            }
                            if (i7 != 0) {
                                objO = composerD.O();
                                if (objO == Composer.a.a()) {
                                    objO = l.a();
                                    composerD.I(objO);
                                }
                                mVar3 = (m) objO;
                            } else {
                                mVar3 = mVar;
                            }
                            if ((i3 & 32) != 0) {
                                switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                                composer3 = composerD;
                                i4 &= -458753;
                            } else {
                                composer3 = composerD;
                                switchColorsM69colorsSQMK_m0 = switchColors2;
                            }
                            if (i9 != 0) {
                                fH3 = u3.h.h(0);
                            } else {
                                fH3 = f7;
                            }
                            if (i11 != 0) {
                                fH = u3.h.h(0);
                            }
                            if (i14 != 0) {
                                fH4 = u3.h.h(31);
                            } else {
                                fH4 = f3;
                            }
                            if (i17 != 0) {
                                fH5 = u3.h.h(51);
                            } else {
                                fH5 = f4;
                            }
                            if (i20 != 0) {
                                fH2 = u3.h.h(28);
                            } else {
                                fH2 = f5;
                            }
                            if (i24 != 0) {
                                fH6 = u3.h.h(2);
                            } else {
                                fH6 = f6;
                            }
                        } else {
                            composerD.r();
                            if ((i3 & 32) != 0) {
                                i4 &= -458753;
                            }
                            mVar3 = mVar;
                            fH2 = f5;
                            fH6 = f6;
                            fH3 = f7;
                            modifier4 = modifier2;
                            fH5 = f4;
                            composer3 = composerD;
                            switchColorsM69colorsSQMK_m0 = switchColors2;
                            fH4 = f3;
                        }
                        composer3.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                        }
                        float fH7 = u3.h.h(fH5 - fH2);
                        u3.d dVar = (u3.d) composer3.p(g1.f());
                        fV1 = dVar.V1(fH3);
                        fV2 = dVar.V1(fH7) - dVar.V1(fH);
                        zX = composer3.x(fV1) | composer3.x(fV2);
                        float f13 = fH3;
                        objO2 = composer3.O();
                        if (zX || objO2 == Composer.a.a()) {
                            objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                                public final Object invoke(Object obj) {
                                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                                }
                            };
                            composer3.I(objO2);
                        }
                        q0 q0VarG = androidx.compose.foundation.gestures.a.g((Function1) objO2);
                        Boolean boolValueOf = Boolean.valueOf(z);
                        if (function1 == null) {
                            composer3.v(1311772926);
                            objO4 = composer3.O();
                            if (objO4 == Composer.a.a()) {
                                objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                                    public final Object invoke(Object obj) {
                                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                                    }
                                };
                                composer3.I(objO4);
                            }
                            function2 = (Function1) objO4;
                            composer3.t();
                        } else {
                            composer3.v(457956663);
                            composer3.t();
                            function2 = function1;
                        }
                        c0.l lVarRememberAnchoredDraggableStateFor = rememberAnchoredDraggableStateFor(boolValueOf, function2, q0VarG, composer3, i4 & 14);
                        c0.d dVar2 = c0.d.a;
                        objO3 = composer3.O();
                        if (objO3 == Composer.a.a()) {
                            objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                                public final Object invoke(Object obj) {
                                    return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                                }
                            };
                            composer3.I(objO3);
                        }
                        f2 f2VarC = dVar2.c(lVarRememberAnchoredDraggableStateFor, (Function1) objO3, AnimationSpec, composer3, (c0.d.e << 9) | 432, 0);
                        if (composer3.p(g1.l()) == t.Rtl) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (function1 != null) {
                            m mVar5 = mVar3;
                            boolean z8 = z3;
                            modifierA = androidx.compose.foundation.selection.c.a(Modifier.a, z, mVar5, (e1) null, z8, d3.j.j(d3.j.b.g()), function1);
                            mVar4 = mVar5;
                            z7 = z8;
                        } else {
                            z7 = z3;
                            mVar4 = mVar3;
                            modifierA = Modifier.a;
                        }
                        modifierMinimumTouchTargetSize = Modifier.a;
                        if (function1 != null) {
                            modifierMinimumTouchTargetSize = minimumTouchTargetSize(modifierMinimumTouchTargetSize);
                        }
                        Modifier modifierQ = androidx.compose.foundation.gestures.a.q(modifier4.then(modifierMinimumTouchTargetSize).then(modifierA), lVarRememberAnchoredDraggableStateFor, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar4, (OverscrollEffect) null, f2VarC, 32, (Object) null);
                        y1.e.a aVar = y1.e.a;
                        Modifier modifier5 = modifier4;
                        Modifier modifierN = g3.n(o2.n(g3.C(modifierQ, aVar.e(), false, 2, (Object) null), fH6), fH5, fH2);
                        d0 d0VarI = p.i(aVar.o(), false);
                        iHashCode = Long.hashCode(k1.g.b(composer3, 0));
                        c0 c0VarI = composer3.i();
                        Modifier modifierE = androidx.compose.ui.c.e(composer3, modifierN);
                        w2.g.a aVar2 = w2.g.y0;
                        function0A = aVar2.a();
                        if (composer3.E() == null) {
                            k1.g.d();
                        }
                        composer3.n();
                        if (composer3.C()) {
                            composer3.V(function0A);
                        } else {
                            composer3.j();
                        }
                        composerA = q3.a(composer3);
                        float f14 = fH6;
                        q3.b(composerA, d0VarI, aVar2.e());
                        q3.b(composerA, c0VarI, aVar2.g());
                        function2B = aVar2.b();
                        if (composerA.C() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iHashCode))) {
                            composerA.I(Integer.valueOf(iHashCode));
                            composerA.e(Integer.valueOf(iHashCode), function2B);
                        }
                        q3.b(composerA, modifierE, aVar2.f());
                        int i29 = i4 << 3;
                        int i30 = i4 >> 6;
                        Composer composer4 = composer3;
                        boolean z9 = z7;
                        SwitchColors switchColors4 = switchColorsM69colorsSQMK_m0;
                        m65SwitchImplKuetKXA(v.a, z, z9, switchColors4, lVarRememberAnchoredDraggableStateFor.u(), mVar4, fH4, fH5, fH2, composer4, (i29 & ImageMetadata.JPEG_GPS_COORDINATES) | (i29 & 112) | 6 | ((i4 >> 3) & 896) | (i30 & 7168) | (3670016 & i30) | (29360128 & i30) | ((i26 << 24) & 234881024));
                        composer2 = composer4;
                        composer2.l();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        f10 = fH5;
                        z5 = z7;
                        switchColors3 = switchColorsM69colorsSQMK_m0;
                        f8 = f13;
                        modifier3 = modifier5;
                        f9 = fH4;
                        f12 = fH;
                        mVar2 = mVar4;
                        f11 = f14;
                    } else {
                        composer2 = composerD;
                        composer2.r();
                        fH2 = f5;
                        switchColors3 = switchColors2;
                        f8 = f7;
                        modifier3 = modifier2;
                        z5 = z3;
                        f9 = f3;
                        f10 = f4;
                        f11 = f6;
                        f12 = fH;
                        mVar2 = mVar;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                            public final Object invoke(Object obj, Object obj2) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, modifier3, z5, mVar2, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                if ((i & ImageMetadata.EDGE_MODE) == 0) {
                    switchColors2 = switchColors;
                    if ((i3 & 32) == 0) {
                        i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                    } else {
                        i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                    }
                    i4 |= i27;
                } else {
                    switchColors2 = switchColors;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    f7 = f;
                } else {
                    f7 = f;
                    if ((i & 1572864) == 0) {
                        if (composerD.x(f7)) {
                            i10 = ImageMetadata.SHADING_MODE;
                        } else {
                            i10 = ImageMetadata.LENS_APERTURE;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    fH = f2;
                } else {
                    fH = f2;
                    if ((i & 12582912) == 0) {
                        if (composerD.x(fH)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                    i14 = i13;
                } else {
                    i14 = i13;
                    if ((i & 100663296) == 0) {
                        if (composerD.x(f3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i4 |= i15;
                    }
                }
                i16 = i3 & 512;
                if (i16 != 0) {
                    i4 |= 805306368;
                    i17 = i16;
                } else {
                    i17 = i16;
                    if ((i & 805306368) == 0) {
                        if (composerD.x(f4)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                }
                i19 = i3 & 1024;
                if (i19 != 0) {
                    i21 = i2 | 6;
                    i20 = i19;
                } else {
                    i20 = i19;
                    if ((i2 & 6) == 0) {
                        if (composerD.x(f5)) {
                            i22 = 4;
                        } else {
                            i22 = 2;
                        }
                        i21 = i2 | i22;
                    } else {
                        i21 = i2;
                    }
                }
                i23 = i3 & 2048;
                if (i23 != 0) {
                    i21 |= 48;
                    i24 = i23;
                } else {
                    i24 = i23;
                    if ((i2 & 48) == 0) {
                        if (composerD.x(f6)) {
                            i25 = 32;
                        } else {
                            i25 = 16;
                        }
                        i21 |= i25;
                    }
                }
                i26 = i21;
                if ((i4 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (composerD.g(z4, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i28 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = l.a();
                                composerD.I(objO);
                            }
                            mVar3 = (m) objO;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                            composer3 = composerD;
                            i4 &= -458753;
                        } else {
                            composer3 = composerD;
                            switchColorsM69colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = u3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = u3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = u3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = u3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = u3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = u3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    } else {
                        if (i28 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = l.a();
                                composerD.I(objO);
                            }
                            mVar3 = (m) objO;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                            composer3 = composerD;
                            i4 &= -458753;
                        } else {
                            composer3 = composerD;
                            switchColorsM69colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = u3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = u3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = u3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = u3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = u3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = u3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    }
                    composer3.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                    }
                    float fH8 = u3.h.h(fH5 - fH2);
                    u3.d dVar3 = (u3.d) composer3.p(g1.f());
                    fV1 = dVar3.V1(fH3);
                    fV2 = dVar3.V1(fH8) - dVar3.V1(fH);
                    zX = composer3.x(fV1) | composer3.x(fV2);
                    float f15 = fH3;
                    objO2 = composer3.O();
                    if (zX) {
                        objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                            }
                        };
                        composer3.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                            }
                        };
                        composer3.I(objO2);
                    }
                    q0 q0VarG2 = androidx.compose.foundation.gestures.a.g((Function1) objO2);
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    if (function1 == null) {
                        composer3.v(1311772926);
                        objO4 = composer3.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                                public final Object invoke(Object obj) {
                                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                                }
                            };
                            composer3.I(objO4);
                        }
                        function2 = (Function1) objO4;
                        composer3.t();
                    } else {
                        composer3.v(457956663);
                        composer3.t();
                        function2 = function1;
                    }
                    c0.l lVarRememberAnchoredDraggableStateFor2 = rememberAnchoredDraggableStateFor(boolValueOf2, function2, q0VarG2, composer3, i4 & 14);
                    c0.d dVar4 = c0.d.a;
                    objO3 = composer3.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                            public final Object invoke(Object obj) {
                                return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                            }
                        };
                        composer3.I(objO3);
                    }
                    f2 f2VarC2 = dVar4.c(lVarRememberAnchoredDraggableStateFor2, (Function1) objO3, AnimationSpec, composer3, (c0.d.e << 9) | 432, 0);
                    if (composer3.p(g1.l()) == t.Rtl) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (function1 != null) {
                        m mVar6 = mVar3;
                        boolean z10 = z3;
                        modifierA = androidx.compose.foundation.selection.c.a(Modifier.a, z, mVar6, (e1) null, z10, d3.j.j(d3.j.b.g()), function1);
                        mVar4 = mVar6;
                        z7 = z10;
                    } else {
                        z7 = z3;
                        mVar4 = mVar3;
                        modifierA = Modifier.a;
                    }
                    modifierMinimumTouchTargetSize = Modifier.a;
                    if (function1 != null) {
                        modifierMinimumTouchTargetSize = minimumTouchTargetSize(modifierMinimumTouchTargetSize);
                    }
                    Modifier modifierQ2 = androidx.compose.foundation.gestures.a.q(modifier4.then(modifierMinimumTouchTargetSize).then(modifierA), lVarRememberAnchoredDraggableStateFor2, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar4, (OverscrollEffect) null, f2VarC2, 32, (Object) null);
                    y1.e.a aVar3 = y1.e.a;
                    Modifier modifier6 = modifier4;
                    Modifier modifierN2 = g3.n(o2.n(g3.C(modifierQ2, aVar3.e(), false, 2, (Object) null), fH6), fH5, fH2);
                    d0 d0VarI2 = p.i(aVar3.o(), false);
                    iHashCode = Long.hashCode(k1.g.b(composer3, 0));
                    c0 c0VarI2 = composer3.i();
                    Modifier modifierE2 = androidx.compose.ui.c.e(composer3, modifierN2);
                    w2.g.a aVar4 = w2.g.y0;
                    function0A = aVar4.a();
                    if (composer3.E() == null) {
                        k1.g.d();
                    }
                    composer3.n();
                    if (composer3.C()) {
                        composer3.V(function0A);
                    } else {
                        composer3.j();
                    }
                    composerA = q3.a(composer3);
                    float f16 = fH6;
                    q3.b(composerA, d0VarI2, aVar4.e());
                    q3.b(composerA, c0VarI2, aVar4.g());
                    function2B = aVar4.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE2, aVar4.f());
                    int i210 = i4 << 3;
                    int i31 = i4 >> 6;
                    Composer composer5 = composer3;
                    boolean z11 = z7;
                    SwitchColors switchColors5 = switchColorsM69colorsSQMK_m0;
                    m65SwitchImplKuetKXA(v.a, z, z11, switchColors5, lVarRememberAnchoredDraggableStateFor2.u(), mVar4, fH4, fH5, fH2, composer5, (i210 & ImageMetadata.JPEG_GPS_COORDINATES) | (i210 & 112) | 6 | ((i4 >> 3) & 896) | (i31 & 7168) | (3670016 & i31) | (29360128 & i31) | ((i26 << 24) & 234881024));
                    composer2 = composer5;
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    f10 = fH5;
                    z5 = z7;
                    switchColors3 = switchColorsM69colorsSQMK_m0;
                    f8 = f15;
                    modifier3 = modifier6;
                    f9 = fH4;
                    f12 = fH;
                    mVar2 = mVar4;
                    f11 = f16;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    fH2 = f5;
                    switchColors3 = switchColors2;
                    f8 = f7;
                    modifier3 = modifier2;
                    z5 = z3;
                    f9 = f3;
                    f10 = f4;
                    f11 = f6;
                    f12 = fH;
                    mVar2 = mVar;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                        public final Object invoke(Object obj, Object obj2) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, modifier3, z5, mVar2, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            z3 = z2;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    if (composerD.changed(mVar)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i & ImageMetadata.EDGE_MODE) == 0) {
                    switchColors2 = switchColors;
                    if ((i3 & 32) == 0) {
                        i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                    } else {
                        i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                    }
                    i4 |= i27;
                } else {
                    switchColors2 = switchColors;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    f7 = f;
                } else {
                    f7 = f;
                    if ((i & 1572864) == 0) {
                        if (composerD.x(f7)) {
                            i10 = ImageMetadata.SHADING_MODE;
                        } else {
                            i10 = ImageMetadata.LENS_APERTURE;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    fH = f2;
                } else {
                    fH = f2;
                    if ((i & 12582912) == 0) {
                        if (composerD.x(fH)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                    i14 = i13;
                } else {
                    i14 = i13;
                    if ((i & 100663296) == 0) {
                        if (composerD.x(f3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i4 |= i15;
                    }
                }
                i16 = i3 & 512;
                if (i16 != 0) {
                    i4 |= 805306368;
                    i17 = i16;
                } else {
                    i17 = i16;
                    if ((i & 805306368) == 0) {
                        if (composerD.x(f4)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                }
                i19 = i3 & 1024;
                if (i19 != 0) {
                    i21 = i2 | 6;
                    i20 = i19;
                } else {
                    i20 = i19;
                    if ((i2 & 6) == 0) {
                        if (composerD.x(f5)) {
                            i22 = 4;
                        } else {
                            i22 = 2;
                        }
                        i21 = i2 | i22;
                    } else {
                        i21 = i2;
                    }
                }
                i23 = i3 & 2048;
                if (i23 != 0) {
                    i21 |= 48;
                    i24 = i23;
                } else {
                    i24 = i23;
                    if ((i2 & 48) == 0) {
                        if (composerD.x(f6)) {
                            i25 = 32;
                        } else {
                            i25 = 16;
                        }
                        i21 |= i25;
                    }
                }
                i26 = i21;
                if ((i4 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (composerD.g(z4, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i28 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = l.a();
                                composerD.I(objO);
                            }
                            mVar3 = (m) objO;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                            composer3 = composerD;
                            i4 &= -458753;
                        } else {
                            composer3 = composerD;
                            switchColorsM69colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = u3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = u3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = u3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = u3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = u3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = u3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    } else {
                        if (i28 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = l.a();
                                composerD.I(objO);
                            }
                            mVar3 = (m) objO;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                            composer3 = composerD;
                            i4 &= -458753;
                        } else {
                            composer3 = composerD;
                            switchColorsM69colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = u3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = u3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = u3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = u3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = u3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = u3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    }
                    composer3.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                    }
                    float fH9 = u3.h.h(fH5 - fH2);
                    u3.d dVar5 = (u3.d) composer3.p(g1.f());
                    fV1 = dVar5.V1(fH3);
                    fV2 = dVar5.V1(fH9) - dVar5.V1(fH);
                    zX = composer3.x(fV1) | composer3.x(fV2);
                    float f17 = fH3;
                    objO2 = composer3.O();
                    if (zX) {
                        objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                            }
                        };
                        composer3.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                            }
                        };
                        composer3.I(objO2);
                    }
                    q0 q0VarG3 = androidx.compose.foundation.gestures.a.g((Function1) objO2);
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    if (function1 == null) {
                        composer3.v(1311772926);
                        objO4 = composer3.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                                public final Object invoke(Object obj) {
                                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                                }
                            };
                            composer3.I(objO4);
                        }
                        function2 = (Function1) objO4;
                        composer3.t();
                    } else {
                        composer3.v(457956663);
                        composer3.t();
                        function2 = function1;
                    }
                    c0.l lVarRememberAnchoredDraggableStateFor3 = rememberAnchoredDraggableStateFor(boolValueOf3, function2, q0VarG3, composer3, i4 & 14);
                    c0.d dVar6 = c0.d.a;
                    objO3 = composer3.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                            public final Object invoke(Object obj) {
                                return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                            }
                        };
                        composer3.I(objO3);
                    }
                    f2 f2VarC3 = dVar6.c(lVarRememberAnchoredDraggableStateFor3, (Function1) objO3, AnimationSpec, composer3, (c0.d.e << 9) | 432, 0);
                    if (composer3.p(g1.l()) == t.Rtl) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (function1 != null) {
                        m mVar7 = mVar3;
                        boolean z12 = z3;
                        modifierA = androidx.compose.foundation.selection.c.a(Modifier.a, z, mVar7, (e1) null, z12, d3.j.j(d3.j.b.g()), function1);
                        mVar4 = mVar7;
                        z7 = z12;
                    } else {
                        z7 = z3;
                        mVar4 = mVar3;
                        modifierA = Modifier.a;
                    }
                    modifierMinimumTouchTargetSize = Modifier.a;
                    if (function1 != null) {
                        modifierMinimumTouchTargetSize = minimumTouchTargetSize(modifierMinimumTouchTargetSize);
                    }
                    Modifier modifierQ3 = androidx.compose.foundation.gestures.a.q(modifier4.then(modifierMinimumTouchTargetSize).then(modifierA), lVarRememberAnchoredDraggableStateFor3, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar4, (OverscrollEffect) null, f2VarC3, 32, (Object) null);
                    y1.e.a aVar5 = y1.e.a;
                    Modifier modifier7 = modifier4;
                    Modifier modifierN3 = g3.n(o2.n(g3.C(modifierQ3, aVar5.e(), false, 2, (Object) null), fH6), fH5, fH2);
                    d0 d0VarI3 = p.i(aVar5.o(), false);
                    iHashCode = Long.hashCode(k1.g.b(composer3, 0));
                    c0 c0VarI3 = composer3.i();
                    Modifier modifierE3 = androidx.compose.ui.c.e(composer3, modifierN3);
                    w2.g.a aVar6 = w2.g.y0;
                    function0A = aVar6.a();
                    if (composer3.E() == null) {
                        k1.g.d();
                    }
                    composer3.n();
                    if (composer3.C()) {
                        composer3.V(function0A);
                    } else {
                        composer3.j();
                    }
                    composerA = q3.a(composer3);
                    float f18 = fH6;
                    q3.b(composerA, d0VarI3, aVar6.e());
                    q3.b(composerA, c0VarI3, aVar6.g());
                    function2B = aVar6.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE3, aVar6.f());
                    int i211 = i4 << 3;
                    int i32 = i4 >> 6;
                    Composer composer6 = composer3;
                    boolean z13 = z7;
                    SwitchColors switchColors6 = switchColorsM69colorsSQMK_m0;
                    m65SwitchImplKuetKXA(v.a, z, z13, switchColors6, lVarRememberAnchoredDraggableStateFor3.u(), mVar4, fH4, fH5, fH2, composer6, (i211 & ImageMetadata.JPEG_GPS_COORDINATES) | (i211 & 112) | 6 | ((i4 >> 3) & 896) | (i32 & 7168) | (3670016 & i32) | (29360128 & i32) | ((i26 << 24) & 234881024));
                    composer2 = composer6;
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    f10 = fH5;
                    z5 = z7;
                    switchColors3 = switchColorsM69colorsSQMK_m0;
                    f8 = f17;
                    modifier3 = modifier7;
                    f9 = fH4;
                    f12 = fH;
                    mVar2 = mVar4;
                    f11 = f18;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    fH2 = f5;
                    switchColors3 = switchColors2;
                    f8 = f7;
                    modifier3 = modifier2;
                    z5 = z3;
                    f9 = f3;
                    f10 = f4;
                    f11 = f6;
                    f12 = fH;
                    mVar2 = mVar;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                        public final Object invoke(Object obj, Object obj2) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, modifier3, z5, mVar2, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            if ((i & ImageMetadata.EDGE_MODE) == 0) {
                switchColors2 = switchColors;
                if ((i3 & 32) == 0) {
                    i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                } else {
                    i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                }
                i4 |= i27;
            } else {
                switchColors2 = switchColors;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                f7 = f;
            } else {
                f7 = f;
                if ((i & 1572864) == 0) {
                    if (composerD.x(f7)) {
                        i10 = ImageMetadata.SHADING_MODE;
                    } else {
                        i10 = ImageMetadata.LENS_APERTURE;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
                fH = f2;
            } else {
                fH = f2;
                if ((i & 12582912) == 0) {
                    if (composerD.x(fH)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
                i14 = i13;
            } else {
                i14 = i13;
                if ((i & 100663296) == 0) {
                    if (composerD.x(f3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i4 |= i15;
                }
            }
            i16 = i3 & 512;
            if (i16 != 0) {
                i4 |= 805306368;
                i17 = i16;
            } else {
                i17 = i16;
                if ((i & 805306368) == 0) {
                    if (composerD.x(f4)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
            }
            i19 = i3 & 1024;
            if (i19 != 0) {
                i21 = i2 | 6;
                i20 = i19;
            } else {
                i20 = i19;
                if ((i2 & 6) == 0) {
                    if (composerD.x(f5)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i2 | i22;
                } else {
                    i21 = i2;
                }
            }
            i23 = i3 & 2048;
            if (i23 != 0) {
                i21 |= 48;
                i24 = i23;
            } else {
                i24 = i23;
                if ((i2 & 48) == 0) {
                    if (composerD.x(f6)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i21 |= i25;
                }
            }
            i26 = i21;
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerD.g(z4, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i28 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = l.a();
                            composerD.I(objO);
                        }
                        mVar3 = (m) objO;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                        composer3 = composerD;
                        i4 &= -458753;
                    } else {
                        composer3 = composerD;
                        switchColorsM69colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = u3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = u3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = u3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = u3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = u3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = u3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                } else {
                    if (i28 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = l.a();
                            composerD.I(objO);
                        }
                        mVar3 = (m) objO;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                        composer3 = composerD;
                        i4 &= -458753;
                    } else {
                        composer3 = composerD;
                        switchColorsM69colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = u3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = u3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = u3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = u3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = u3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = u3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                }
                composer3.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                }
                float fH10 = u3.h.h(fH5 - fH2);
                u3.d dVar7 = (u3.d) composer3.p(g1.f());
                fV1 = dVar7.V1(fH3);
                fV2 = dVar7.V1(fH10) - dVar7.V1(fH);
                zX = composer3.x(fV1) | composer3.x(fV2);
                float f19 = fH3;
                objO2 = composer3.O();
                if (zX) {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                        }
                    };
                    composer3.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                        }
                    };
                    composer3.I(objO2);
                }
                q0 q0VarG4 = androidx.compose.foundation.gestures.a.g((Function1) objO2);
                Boolean boolValueOf4 = Boolean.valueOf(z);
                if (function1 == null) {
                    composer3.v(1311772926);
                    objO4 = composer3.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composer3.I(objO4);
                    }
                    function2 = (Function1) objO4;
                    composer3.t();
                } else {
                    composer3.v(457956663);
                    composer3.t();
                    function2 = function1;
                }
                c0.l lVarRememberAnchoredDraggableStateFor4 = rememberAnchoredDraggableStateFor(boolValueOf4, function2, q0VarG4, composer3, i4 & 14);
                c0.d dVar8 = c0.d.a;
                objO3 = composer3.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                        public final Object invoke(Object obj) {
                            return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                        }
                    };
                    composer3.I(objO3);
                }
                f2 f2VarC4 = dVar8.c(lVarRememberAnchoredDraggableStateFor4, (Function1) objO3, AnimationSpec, composer3, (c0.d.e << 9) | 432, 0);
                if (composer3.p(g1.l()) == t.Rtl) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (function1 != null) {
                    m mVar8 = mVar3;
                    boolean z14 = z3;
                    modifierA = androidx.compose.foundation.selection.c.a(Modifier.a, z, mVar8, (e1) null, z14, d3.j.j(d3.j.b.g()), function1);
                    mVar4 = mVar8;
                    z7 = z14;
                } else {
                    z7 = z3;
                    mVar4 = mVar3;
                    modifierA = Modifier.a;
                }
                modifierMinimumTouchTargetSize = Modifier.a;
                if (function1 != null) {
                    modifierMinimumTouchTargetSize = minimumTouchTargetSize(modifierMinimumTouchTargetSize);
                }
                Modifier modifierQ4 = androidx.compose.foundation.gestures.a.q(modifier4.then(modifierMinimumTouchTargetSize).then(modifierA), lVarRememberAnchoredDraggableStateFor4, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar4, (OverscrollEffect) null, f2VarC4, 32, (Object) null);
                y1.e.a aVar7 = y1.e.a;
                Modifier modifier8 = modifier4;
                Modifier modifierN4 = g3.n(o2.n(g3.C(modifierQ4, aVar7.e(), false, 2, (Object) null), fH6), fH5, fH2);
                d0 d0VarI4 = p.i(aVar7.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composer3, 0));
                c0 c0VarI4 = composer3.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composer3, modifierN4);
                w2.g.a aVar8 = w2.g.y0;
                function0A = aVar8.a();
                if (composer3.E() == null) {
                    k1.g.d();
                }
                composer3.n();
                if (composer3.C()) {
                    composer3.V(function0A);
                } else {
                    composer3.j();
                }
                composerA = q3.a(composer3);
                float f110 = fH6;
                q3.b(composerA, d0VarI4, aVar8.e());
                q3.b(composerA, c0VarI4, aVar8.g());
                function2B = aVar8.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE4, aVar8.f());
                int i212 = i4 << 3;
                int i33 = i4 >> 6;
                Composer composer7 = composer3;
                boolean z15 = z7;
                SwitchColors switchColors7 = switchColorsM69colorsSQMK_m0;
                m65SwitchImplKuetKXA(v.a, z, z15, switchColors7, lVarRememberAnchoredDraggableStateFor4.u(), mVar4, fH4, fH5, fH2, composer7, (i212 & ImageMetadata.JPEG_GPS_COORDINATES) | (i212 & 112) | 6 | ((i4 >> 3) & 896) | (i33 & 7168) | (3670016 & i33) | (29360128 & i33) | ((i26 << 24) & 234881024));
                composer2 = composer7;
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                f10 = fH5;
                z5 = z7;
                switchColors3 = switchColorsM69colorsSQMK_m0;
                f8 = f19;
                modifier3 = modifier8;
                f9 = fH4;
                f12 = fH;
                mVar2 = mVar4;
                f11 = f110;
            } else {
                composer2 = composerD;
                composer2.r();
                fH2 = f5;
                switchColors3 = switchColors2;
                f8 = f7;
                modifier3 = modifier2;
                z5 = z3;
                f9 = f3;
                f10 = f4;
                f11 = f6;
                f12 = fH;
                mVar2 = mVar;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                    public final Object invoke(Object obj, Object obj2) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, modifier3, z5, mVar2, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        modifier2 = modifier;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                if (composerD.w(z3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    if (composerD.changed(mVar)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i & ImageMetadata.EDGE_MODE) == 0) {
                    switchColors2 = switchColors;
                    if ((i3 & 32) == 0) {
                        i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                    } else {
                        i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                    }
                    i4 |= i27;
                } else {
                    switchColors2 = switchColors;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    f7 = f;
                } else {
                    f7 = f;
                    if ((i & 1572864) == 0) {
                        if (composerD.x(f7)) {
                            i10 = ImageMetadata.SHADING_MODE;
                        } else {
                            i10 = ImageMetadata.LENS_APERTURE;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    fH = f2;
                } else {
                    fH = f2;
                    if ((i & 12582912) == 0) {
                        if (composerD.x(fH)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                    i14 = i13;
                } else {
                    i14 = i13;
                    if ((i & 100663296) == 0) {
                        if (composerD.x(f3)) {
                            i15 = 67108864;
                        } else {
                            i15 = 33554432;
                        }
                        i4 |= i15;
                    }
                }
                i16 = i3 & 512;
                if (i16 != 0) {
                    i4 |= 805306368;
                    i17 = i16;
                } else {
                    i17 = i16;
                    if ((i & 805306368) == 0) {
                        if (composerD.x(f4)) {
                            i18 = 536870912;
                        } else {
                            i18 = 268435456;
                        }
                        i4 |= i18;
                    }
                }
                i19 = i3 & 1024;
                if (i19 != 0) {
                    i21 = i2 | 6;
                    i20 = i19;
                } else {
                    i20 = i19;
                    if ((i2 & 6) == 0) {
                        if (composerD.x(f5)) {
                            i22 = 4;
                        } else {
                            i22 = 2;
                        }
                        i21 = i2 | i22;
                    } else {
                        i21 = i2;
                    }
                }
                i23 = i3 & 2048;
                if (i23 != 0) {
                    i21 |= 48;
                    i24 = i23;
                } else {
                    i24 = i23;
                    if ((i2 & 48) == 0) {
                        if (composerD.x(f6)) {
                            i25 = 32;
                        } else {
                            i25 = 16;
                        }
                        i21 |= i25;
                    }
                }
                i26 = i21;
                if ((i4 & 306783379) == 306783378) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                if (composerD.g(z4, i4 & 1)) {
                    composerD.S();
                    if ((i & 1) != 0) {
                        if (i28 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = l.a();
                                composerD.I(objO);
                            }
                            mVar3 = (m) objO;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                            composer3 = composerD;
                            i4 &= -458753;
                        } else {
                            composer3 = composerD;
                            switchColorsM69colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = u3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = u3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = u3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = u3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = u3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = u3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    } else {
                        if (i28 != 0) {
                            modifier4 = Modifier.a;
                        } else {
                            modifier4 = modifier2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objO = composerD.O();
                            if (objO == Composer.a.a()) {
                                objO = l.a();
                                composerD.I(objO);
                            }
                            mVar3 = (m) objO;
                        } else {
                            mVar3 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                            composer3 = composerD;
                            i4 &= -458753;
                        } else {
                            composer3 = composerD;
                            switchColorsM69colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = u3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = u3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = u3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = u3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = u3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = u3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    }
                    composer3.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                    }
                    float fH11 = u3.h.h(fH5 - fH2);
                    u3.d dVar9 = (u3.d) composer3.p(g1.f());
                    fV1 = dVar9.V1(fH3);
                    fV2 = dVar9.V1(fH11) - dVar9.V1(fH);
                    zX = composer3.x(fV1) | composer3.x(fV2);
                    float f111 = fH3;
                    objO2 = composer3.O();
                    if (zX) {
                        objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                            }
                        };
                        composer3.I(objO2);
                    } else {
                        objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                            }
                        };
                        composer3.I(objO2);
                    }
                    q0 q0VarG5 = androidx.compose.foundation.gestures.a.g((Function1) objO2);
                    Boolean boolValueOf5 = Boolean.valueOf(z);
                    if (function1 == null) {
                        composer3.v(1311772926);
                        objO4 = composer3.O();
                        if (objO4 == Composer.a.a()) {
                            objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                                public final Object invoke(Object obj) {
                                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                                }
                            };
                            composer3.I(objO4);
                        }
                        function2 = (Function1) objO4;
                        composer3.t();
                    } else {
                        composer3.v(457956663);
                        composer3.t();
                        function2 = function1;
                    }
                    c0.l lVarRememberAnchoredDraggableStateFor5 = rememberAnchoredDraggableStateFor(boolValueOf5, function2, q0VarG5, composer3, i4 & 14);
                    c0.d dVar10 = c0.d.a;
                    objO3 = composer3.O();
                    if (objO3 == Composer.a.a()) {
                        objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                            public final Object invoke(Object obj) {
                                return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                            }
                        };
                        composer3.I(objO3);
                    }
                    f2 f2VarC5 = dVar10.c(lVarRememberAnchoredDraggableStateFor5, (Function1) objO3, AnimationSpec, composer3, (c0.d.e << 9) | 432, 0);
                    if (composer3.p(g1.l()) == t.Rtl) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (function1 != null) {
                        m mVar9 = mVar3;
                        boolean z16 = z3;
                        modifierA = androidx.compose.foundation.selection.c.a(Modifier.a, z, mVar9, (e1) null, z16, d3.j.j(d3.j.b.g()), function1);
                        mVar4 = mVar9;
                        z7 = z16;
                    } else {
                        z7 = z3;
                        mVar4 = mVar3;
                        modifierA = Modifier.a;
                    }
                    modifierMinimumTouchTargetSize = Modifier.a;
                    if (function1 != null) {
                        modifierMinimumTouchTargetSize = minimumTouchTargetSize(modifierMinimumTouchTargetSize);
                    }
                    Modifier modifierQ5 = androidx.compose.foundation.gestures.a.q(modifier4.then(modifierMinimumTouchTargetSize).then(modifierA), lVarRememberAnchoredDraggableStateFor5, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar4, (OverscrollEffect) null, f2VarC5, 32, (Object) null);
                    y1.e.a aVar9 = y1.e.a;
                    Modifier modifier9 = modifier4;
                    Modifier modifierN5 = g3.n(o2.n(g3.C(modifierQ5, aVar9.e(), false, 2, (Object) null), fH6), fH5, fH2);
                    d0 d0VarI5 = p.i(aVar9.o(), false);
                    iHashCode = Long.hashCode(k1.g.b(composer3, 0));
                    c0 c0VarI5 = composer3.i();
                    Modifier modifierE5 = androidx.compose.ui.c.e(composer3, modifierN5);
                    w2.g.a aVar10 = w2.g.y0;
                    function0A = aVar10.a();
                    if (composer3.E() == null) {
                        k1.g.d();
                    }
                    composer3.n();
                    if (composer3.C()) {
                        composer3.V(function0A);
                    } else {
                        composer3.j();
                    }
                    composerA = q3.a(composer3);
                    float f112 = fH6;
                    q3.b(composerA, d0VarI5, aVar10.e());
                    q3.b(composerA, c0VarI5, aVar10.g());
                    function2B = aVar10.b();
                    if (composerA.C()) {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    } else {
                        composerA.I(Integer.valueOf(iHashCode));
                        composerA.e(Integer.valueOf(iHashCode), function2B);
                    }
                    q3.b(composerA, modifierE5, aVar10.f());
                    int i213 = i4 << 3;
                    int i34 = i4 >> 6;
                    Composer composer8 = composer3;
                    boolean z17 = z7;
                    SwitchColors switchColors8 = switchColorsM69colorsSQMK_m0;
                    m65SwitchImplKuetKXA(v.a, z, z17, switchColors8, lVarRememberAnchoredDraggableStateFor5.u(), mVar4, fH4, fH5, fH2, composer8, (i213 & ImageMetadata.JPEG_GPS_COORDINATES) | (i213 & 112) | 6 | ((i4 >> 3) & 896) | (i34 & 7168) | (3670016 & i34) | (29360128 & i34) | ((i26 << 24) & 234881024));
                    composer2 = composer8;
                    composer2.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    f10 = fH5;
                    z5 = z7;
                    switchColors3 = switchColorsM69colorsSQMK_m0;
                    f8 = f111;
                    modifier3 = modifier9;
                    f9 = fH4;
                    f12 = fH;
                    mVar2 = mVar4;
                    f11 = f112;
                } else {
                    composer2 = composerD;
                    composer2.r();
                    fH2 = f5;
                    switchColors3 = switchColors2;
                    f8 = f7;
                    modifier3 = modifier2;
                    z5 = z3;
                    f9 = f3;
                    f10 = f4;
                    f11 = f6;
                    f12 = fH;
                    mVar2 = mVar;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                        public final Object invoke(Object obj, Object obj2) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, modifier3, z5, mVar2, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            if ((i & ImageMetadata.EDGE_MODE) == 0) {
                switchColors2 = switchColors;
                if ((i3 & 32) == 0) {
                    i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                } else {
                    i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                }
                i4 |= i27;
            } else {
                switchColors2 = switchColors;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                f7 = f;
            } else {
                f7 = f;
                if ((i & 1572864) == 0) {
                    if (composerD.x(f7)) {
                        i10 = ImageMetadata.SHADING_MODE;
                    } else {
                        i10 = ImageMetadata.LENS_APERTURE;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
                fH = f2;
            } else {
                fH = f2;
                if ((i & 12582912) == 0) {
                    if (composerD.x(fH)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
                i14 = i13;
            } else {
                i14 = i13;
                if ((i & 100663296) == 0) {
                    if (composerD.x(f3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i4 |= i15;
                }
            }
            i16 = i3 & 512;
            if (i16 != 0) {
                i4 |= 805306368;
                i17 = i16;
            } else {
                i17 = i16;
                if ((i & 805306368) == 0) {
                    if (composerD.x(f4)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
            }
            i19 = i3 & 1024;
            if (i19 != 0) {
                i21 = i2 | 6;
                i20 = i19;
            } else {
                i20 = i19;
                if ((i2 & 6) == 0) {
                    if (composerD.x(f5)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i2 | i22;
                } else {
                    i21 = i2;
                }
            }
            i23 = i3 & 2048;
            if (i23 != 0) {
                i21 |= 48;
                i24 = i23;
            } else {
                i24 = i23;
                if ((i2 & 48) == 0) {
                    if (composerD.x(f6)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i21 |= i25;
                }
            }
            i26 = i21;
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerD.g(z4, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i28 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = l.a();
                            composerD.I(objO);
                        }
                        mVar3 = (m) objO;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                        composer3 = composerD;
                        i4 &= -458753;
                    } else {
                        composer3 = composerD;
                        switchColorsM69colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = u3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = u3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = u3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = u3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = u3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = u3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                } else {
                    if (i28 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = l.a();
                            composerD.I(objO);
                        }
                        mVar3 = (m) objO;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                        composer3 = composerD;
                        i4 &= -458753;
                    } else {
                        composer3 = composerD;
                        switchColorsM69colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = u3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = u3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = u3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = u3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = u3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = u3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                }
                composer3.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                }
                float fH12 = u3.h.h(fH5 - fH2);
                u3.d dVar11 = (u3.d) composer3.p(g1.f());
                fV1 = dVar11.V1(fH3);
                fV2 = dVar11.V1(fH12) - dVar11.V1(fH);
                zX = composer3.x(fV1) | composer3.x(fV2);
                float f113 = fH3;
                objO2 = composer3.O();
                if (zX) {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                        }
                    };
                    composer3.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                        }
                    };
                    composer3.I(objO2);
                }
                q0 q0VarG6 = androidx.compose.foundation.gestures.a.g((Function1) objO2);
                Boolean boolValueOf6 = Boolean.valueOf(z);
                if (function1 == null) {
                    composer3.v(1311772926);
                    objO4 = composer3.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composer3.I(objO4);
                    }
                    function2 = (Function1) objO4;
                    composer3.t();
                } else {
                    composer3.v(457956663);
                    composer3.t();
                    function2 = function1;
                }
                c0.l lVarRememberAnchoredDraggableStateFor6 = rememberAnchoredDraggableStateFor(boolValueOf6, function2, q0VarG6, composer3, i4 & 14);
                c0.d dVar12 = c0.d.a;
                objO3 = composer3.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                        public final Object invoke(Object obj) {
                            return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                        }
                    };
                    composer3.I(objO3);
                }
                f2 f2VarC6 = dVar12.c(lVarRememberAnchoredDraggableStateFor6, (Function1) objO3, AnimationSpec, composer3, (c0.d.e << 9) | 432, 0);
                if (composer3.p(g1.l()) == t.Rtl) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (function1 != null) {
                    m mVar10 = mVar3;
                    boolean z18 = z3;
                    modifierA = androidx.compose.foundation.selection.c.a(Modifier.a, z, mVar10, (e1) null, z18, d3.j.j(d3.j.b.g()), function1);
                    mVar4 = mVar10;
                    z7 = z18;
                } else {
                    z7 = z3;
                    mVar4 = mVar3;
                    modifierA = Modifier.a;
                }
                modifierMinimumTouchTargetSize = Modifier.a;
                if (function1 != null) {
                    modifierMinimumTouchTargetSize = minimumTouchTargetSize(modifierMinimumTouchTargetSize);
                }
                Modifier modifierQ6 = androidx.compose.foundation.gestures.a.q(modifier4.then(modifierMinimumTouchTargetSize).then(modifierA), lVarRememberAnchoredDraggableStateFor6, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar4, (OverscrollEffect) null, f2VarC6, 32, (Object) null);
                y1.e.a aVar11 = y1.e.a;
                Modifier modifier10 = modifier4;
                Modifier modifierN6 = g3.n(o2.n(g3.C(modifierQ6, aVar11.e(), false, 2, (Object) null), fH6), fH5, fH2);
                d0 d0VarI6 = p.i(aVar11.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composer3, 0));
                c0 c0VarI6 = composer3.i();
                Modifier modifierE6 = androidx.compose.ui.c.e(composer3, modifierN6);
                w2.g.a aVar12 = w2.g.y0;
                function0A = aVar12.a();
                if (composer3.E() == null) {
                    k1.g.d();
                }
                composer3.n();
                if (composer3.C()) {
                    composer3.V(function0A);
                } else {
                    composer3.j();
                }
                composerA = q3.a(composer3);
                float f114 = fH6;
                q3.b(composerA, d0VarI6, aVar12.e());
                q3.b(composerA, c0VarI6, aVar12.g());
                function2B = aVar12.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE6, aVar12.f());
                int i214 = i4 << 3;
                int i35 = i4 >> 6;
                Composer composer9 = composer3;
                boolean z19 = z7;
                SwitchColors switchColors9 = switchColorsM69colorsSQMK_m0;
                m65SwitchImplKuetKXA(v.a, z, z19, switchColors9, lVarRememberAnchoredDraggableStateFor6.u(), mVar4, fH4, fH5, fH2, composer9, (i214 & ImageMetadata.JPEG_GPS_COORDINATES) | (i214 & 112) | 6 | ((i4 >> 3) & 896) | (i35 & 7168) | (3670016 & i35) | (29360128 & i35) | ((i26 << 24) & 234881024));
                composer2 = composer9;
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                f10 = fH5;
                z5 = z7;
                switchColors3 = switchColorsM69colorsSQMK_m0;
                f8 = f113;
                modifier3 = modifier10;
                f9 = fH4;
                f12 = fH;
                mVar2 = mVar4;
                f11 = f114;
            } else {
                composer2 = composerD;
                composer2.r();
                fH2 = f5;
                switchColors3 = switchColors2;
                f8 = f7;
                modifier3 = modifier2;
                z5 = z3;
                f9 = f3;
                f10 = f4;
                f11 = f6;
                f12 = fH;
                mVar2 = mVar;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                    public final Object invoke(Object obj, Object obj2) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, modifier3, z5, mVar2, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        z3 = z2;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i & 24576) == 0) {
                if (composerD.changed(mVar)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i & ImageMetadata.EDGE_MODE) == 0) {
                switchColors2 = switchColors;
                if ((i3 & 32) == 0) {
                    i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                } else {
                    i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
                }
                i4 |= i27;
            } else {
                switchColors2 = switchColors;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                f7 = f;
            } else {
                f7 = f;
                if ((i & 1572864) == 0) {
                    if (composerD.x(f7)) {
                        i10 = ImageMetadata.SHADING_MODE;
                    } else {
                        i10 = ImageMetadata.LENS_APERTURE;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
                fH = f2;
            } else {
                fH = f2;
                if ((i & 12582912) == 0) {
                    if (composerD.x(fH)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
                i14 = i13;
            } else {
                i14 = i13;
                if ((i & 100663296) == 0) {
                    if (composerD.x(f3)) {
                        i15 = 67108864;
                    } else {
                        i15 = 33554432;
                    }
                    i4 |= i15;
                }
            }
            i16 = i3 & 512;
            if (i16 != 0) {
                i4 |= 805306368;
                i17 = i16;
            } else {
                i17 = i16;
                if ((i & 805306368) == 0) {
                    if (composerD.x(f4)) {
                        i18 = 536870912;
                    } else {
                        i18 = 268435456;
                    }
                    i4 |= i18;
                }
            }
            i19 = i3 & 1024;
            if (i19 != 0) {
                i21 = i2 | 6;
                i20 = i19;
            } else {
                i20 = i19;
                if ((i2 & 6) == 0) {
                    if (composerD.x(f5)) {
                        i22 = 4;
                    } else {
                        i22 = 2;
                    }
                    i21 = i2 | i22;
                } else {
                    i21 = i2;
                }
            }
            i23 = i3 & 2048;
            if (i23 != 0) {
                i21 |= 48;
                i24 = i23;
            } else {
                i24 = i23;
                if ((i2 & 48) == 0) {
                    if (composerD.x(f6)) {
                        i25 = 32;
                    } else {
                        i25 = 16;
                    }
                    i21 |= i25;
                }
            }
            i26 = i21;
            if ((i4 & 306783379) == 306783378) {
                z4 = true;
            } else {
                z4 = true;
            }
            if (composerD.g(z4, i4 & 1)) {
                composerD.S();
                if ((i & 1) != 0) {
                    if (i28 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = l.a();
                            composerD.I(objO);
                        }
                        mVar3 = (m) objO;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                        composer3 = composerD;
                        i4 &= -458753;
                    } else {
                        composer3 = composerD;
                        switchColorsM69colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = u3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = u3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = u3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = u3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = u3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = u3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                } else {
                    if (i28 != 0) {
                        modifier4 = Modifier.a;
                    } else {
                        modifier4 = modifier2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objO = composerD.O();
                        if (objO == Composer.a.a()) {
                            objO = l.a();
                            composerD.I(objO);
                        }
                        mVar3 = (m) objO;
                    } else {
                        mVar3 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                        composer3 = composerD;
                        i4 &= -458753;
                    } else {
                        composer3 = composerD;
                        switchColorsM69colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = u3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = u3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = u3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = u3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = u3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = u3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                }
                composer3.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                }
                float fH13 = u3.h.h(fH5 - fH2);
                u3.d dVar13 = (u3.d) composer3.p(g1.f());
                fV1 = dVar13.V1(fH3);
                fV2 = dVar13.V1(fH13) - dVar13.V1(fH);
                zX = composer3.x(fV1) | composer3.x(fV2);
                float f115 = fH3;
                objO2 = composer3.O();
                if (zX) {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                        }
                    };
                    composer3.I(objO2);
                } else {
                    objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                        }
                    };
                    composer3.I(objO2);
                }
                q0 q0VarG7 = androidx.compose.foundation.gestures.a.g((Function1) objO2);
                Boolean boolValueOf7 = Boolean.valueOf(z);
                if (function1 == null) {
                    composer3.v(1311772926);
                    objO4 = composer3.O();
                    if (objO4 == Composer.a.a()) {
                        objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                            }
                        };
                        composer3.I(objO4);
                    }
                    function2 = (Function1) objO4;
                    composer3.t();
                } else {
                    composer3.v(457956663);
                    composer3.t();
                    function2 = function1;
                }
                c0.l lVarRememberAnchoredDraggableStateFor7 = rememberAnchoredDraggableStateFor(boolValueOf7, function2, q0VarG7, composer3, i4 & 14);
                c0.d dVar14 = c0.d.a;
                objO3 = composer3.O();
                if (objO3 == Composer.a.a()) {
                    objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                        public final Object invoke(Object obj) {
                            return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                        }
                    };
                    composer3.I(objO3);
                }
                f2 f2VarC7 = dVar14.c(lVarRememberAnchoredDraggableStateFor7, (Function1) objO3, AnimationSpec, composer3, (c0.d.e << 9) | 432, 0);
                if (composer3.p(g1.l()) == t.Rtl) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (function1 != null) {
                    m mVar11 = mVar3;
                    boolean z110 = z3;
                    modifierA = androidx.compose.foundation.selection.c.a(Modifier.a, z, mVar11, (e1) null, z110, d3.j.j(d3.j.b.g()), function1);
                    mVar4 = mVar11;
                    z7 = z110;
                } else {
                    z7 = z3;
                    mVar4 = mVar3;
                    modifierA = Modifier.a;
                }
                modifierMinimumTouchTargetSize = Modifier.a;
                if (function1 != null) {
                    modifierMinimumTouchTargetSize = minimumTouchTargetSize(modifierMinimumTouchTargetSize);
                }
                Modifier modifierQ7 = androidx.compose.foundation.gestures.a.q(modifier4.then(modifierMinimumTouchTargetSize).then(modifierA), lVarRememberAnchoredDraggableStateFor7, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar4, (OverscrollEffect) null, f2VarC7, 32, (Object) null);
                y1.e.a aVar13 = y1.e.a;
                Modifier modifier11 = modifier4;
                Modifier modifierN7 = g3.n(o2.n(g3.C(modifierQ7, aVar13.e(), false, 2, (Object) null), fH6), fH5, fH2);
                d0 d0VarI7 = p.i(aVar13.o(), false);
                iHashCode = Long.hashCode(k1.g.b(composer3, 0));
                c0 c0VarI7 = composer3.i();
                Modifier modifierE7 = androidx.compose.ui.c.e(composer3, modifierN7);
                w2.g.a aVar14 = w2.g.y0;
                function0A = aVar14.a();
                if (composer3.E() == null) {
                    k1.g.d();
                }
                composer3.n();
                if (composer3.C()) {
                    composer3.V(function0A);
                } else {
                    composer3.j();
                }
                composerA = q3.a(composer3);
                float f116 = fH6;
                q3.b(composerA, d0VarI7, aVar14.e());
                q3.b(composerA, c0VarI7, aVar14.g());
                function2B = aVar14.b();
                if (composerA.C()) {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                } else {
                    composerA.I(Integer.valueOf(iHashCode));
                    composerA.e(Integer.valueOf(iHashCode), function2B);
                }
                q3.b(composerA, modifierE7, aVar14.f());
                int i215 = i4 << 3;
                int i36 = i4 >> 6;
                Composer composer10 = composer3;
                boolean z111 = z7;
                SwitchColors switchColors10 = switchColorsM69colorsSQMK_m0;
                m65SwitchImplKuetKXA(v.a, z, z111, switchColors10, lVarRememberAnchoredDraggableStateFor7.u(), mVar4, fH4, fH5, fH2, composer10, (i215 & ImageMetadata.JPEG_GPS_COORDINATES) | (i215 & 112) | 6 | ((i4 >> 3) & 896) | (i36 & 7168) | (3670016 & i36) | (29360128 & i36) | ((i26 << 24) & 234881024));
                composer2 = composer10;
                composer2.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                f10 = fH5;
                z5 = z7;
                switchColors3 = switchColorsM69colorsSQMK_m0;
                f8 = f115;
                modifier3 = modifier11;
                f9 = fH4;
                f12 = fH;
                mVar2 = mVar4;
                f11 = f116;
            } else {
                composer2 = composerD;
                composer2.r();
                fH2 = f5;
                switchColors3 = switchColors2;
                f8 = f7;
                modifier3 = modifier2;
                z5 = z3;
                f9 = f3;
                f10 = f4;
                f11 = f6;
                f12 = fH;
                mVar2 = mVar;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                    public final Object invoke(Object obj, Object obj2) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, modifier3, z5, mVar2, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        if ((i & ImageMetadata.EDGE_MODE) == 0) {
            switchColors2 = switchColors;
            if ((i3 & 32) == 0) {
                i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
            } else {
                i27 = ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
            }
            i4 |= i27;
        } else {
            switchColors2 = switchColors;
        }
        i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 1572864;
            f7 = f;
        } else {
            f7 = f;
            if ((i & 1572864) == 0) {
                if (composerD.x(f7)) {
                    i10 = ImageMetadata.SHADING_MODE;
                } else {
                    i10 = ImageMetadata.LENS_APERTURE;
                }
                i4 |= i10;
            }
        }
        i11 = i3 & 128;
        if (i11 != 0) {
            i4 |= 12582912;
            fH = f2;
        } else {
            fH = f2;
            if ((i & 12582912) == 0) {
                if (composerD.x(fH)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
        }
        i13 = i3 & 256;
        if (i13 != 0) {
            i4 |= 100663296;
            i14 = i13;
        } else {
            i14 = i13;
            if ((i & 100663296) == 0) {
                if (composerD.x(f3)) {
                    i15 = 67108864;
                } else {
                    i15 = 33554432;
                }
                i4 |= i15;
            }
        }
        i16 = i3 & 512;
        if (i16 != 0) {
            i4 |= 805306368;
            i17 = i16;
        } else {
            i17 = i16;
            if ((i & 805306368) == 0) {
                if (composerD.x(f4)) {
                    i18 = 536870912;
                } else {
                    i18 = 268435456;
                }
                i4 |= i18;
            }
        }
        i19 = i3 & 1024;
        if (i19 != 0) {
            i21 = i2 | 6;
            i20 = i19;
        } else {
            i20 = i19;
            if ((i2 & 6) == 0) {
                if (composerD.x(f5)) {
                    i22 = 4;
                } else {
                    i22 = 2;
                }
                i21 = i2 | i22;
            } else {
                i21 = i2;
            }
        }
        i23 = i3 & 2048;
        if (i23 != 0) {
            i21 |= 48;
            i24 = i23;
        } else {
            i24 = i23;
            if ((i2 & 48) == 0) {
                if (composerD.x(f6)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i21 |= i25;
            }
        }
        i26 = i21;
        if ((i4 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (composerD.g(z4, i4 & 1)) {
            composerD.S();
            if ((i & 1) != 0) {
                if (i28 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if (i7 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = l.a();
                        composerD.I(objO);
                    }
                    mVar3 = (m) objO;
                } else {
                    mVar3 = mVar;
                }
                if ((i3 & 32) != 0) {
                    switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                    composer3 = composerD;
                    i4 &= -458753;
                } else {
                    composer3 = composerD;
                    switchColorsM69colorsSQMK_m0 = switchColors2;
                }
                if (i9 != 0) {
                    fH3 = u3.h.h(0);
                } else {
                    fH3 = f7;
                }
                if (i11 != 0) {
                    fH = u3.h.h(0);
                }
                if (i14 != 0) {
                    fH4 = u3.h.h(31);
                } else {
                    fH4 = f3;
                }
                if (i17 != 0) {
                    fH5 = u3.h.h(51);
                } else {
                    fH5 = f4;
                }
                if (i20 != 0) {
                    fH2 = u3.h.h(28);
                } else {
                    fH2 = f5;
                }
                if (i24 != 0) {
                    fH6 = u3.h.h(2);
                } else {
                    fH6 = f6;
                }
            } else {
                if (i28 != 0) {
                    modifier4 = Modifier.a;
                } else {
                    modifier4 = modifier2;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if (i7 != 0) {
                    objO = composerD.O();
                    if (objO == Composer.a.a()) {
                        objO = l.a();
                        composerD.I(objO);
                    }
                    mVar3 = (m) objO;
                } else {
                    mVar3 = mVar;
                }
                if ((i3 & 32) != 0) {
                    switchColorsM69colorsSQMK_m0 = SwitchDefaults.INSTANCE.m69colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, composerD, 0, 6, 1023);
                    composer3 = composerD;
                    i4 &= -458753;
                } else {
                    composer3 = composerD;
                    switchColorsM69colorsSQMK_m0 = switchColors2;
                }
                if (i9 != 0) {
                    fH3 = u3.h.h(0);
                } else {
                    fH3 = f7;
                }
                if (i11 != 0) {
                    fH = u3.h.h(0);
                }
                if (i14 != 0) {
                    fH4 = u3.h.h(31);
                } else {
                    fH4 = f3;
                }
                if (i17 != 0) {
                    fH5 = u3.h.h(51);
                } else {
                    fH5 = f4;
                }
                if (i20 != 0) {
                    fH2 = u3.h.h(28);
                } else {
                    fH2 = f5;
                }
                if (i24 != 0) {
                    fH6 = u3.h.h(2);
                } else {
                    fH6 = f6;
                }
            }
            composer3.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
            }
            float fH14 = u3.h.h(fH5 - fH2);
            u3.d dVar15 = (u3.d) composer3.p(g1.f());
            fV1 = dVar15.V1(fH3);
            fV2 = dVar15.V1(fH14) - dVar15.V1(fH);
            zX = composer3.x(fV1) | composer3.x(fV2);
            float f117 = fH3;
            objO2 = composer3.O();
            if (zX) {
                objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                    public final Object invoke(Object obj) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                    }
                };
                composer3.I(objO2);
            } else {
                objO2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                    public final Object invoke(Object obj) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fV1, fV2, (r0) obj);
                    }
                };
                composer3.I(objO2);
            }
            q0 q0VarG8 = androidx.compose.foundation.gestures.a.g((Function1) objO2);
            Boolean boolValueOf8 = Boolean.valueOf(z);
            if (function1 == null) {
                composer3.v(1311772926);
                objO4 = composer3.O();
                if (objO4 == Composer.a.a()) {
                    objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                        }
                    };
                    composer3.I(objO4);
                }
                function2 = (Function1) objO4;
                composer3.t();
            } else {
                composer3.v(457956663);
                composer3.t();
                function2 = function1;
            }
            c0.l lVarRememberAnchoredDraggableStateFor8 = rememberAnchoredDraggableStateFor(boolValueOf8, function2, q0VarG8, composer3, i4 & 14);
            c0.d dVar16 = c0.d.a;
            objO3 = composer3.O();
            if (objO3 == Composer.a.a()) {
                objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                    public final Object invoke(Object obj) {
                        return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                    }
                };
                composer3.I(objO3);
            }
            f2 f2VarC8 = dVar16.c(lVarRememberAnchoredDraggableStateFor8, (Function1) objO3, AnimationSpec, composer3, (c0.d.e << 9) | 432, 0);
            if (composer3.p(g1.l()) == t.Rtl) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (function1 != null) {
                m mVar12 = mVar3;
                boolean z112 = z3;
                modifierA = androidx.compose.foundation.selection.c.a(Modifier.a, z, mVar12, (e1) null, z112, d3.j.j(d3.j.b.g()), function1);
                mVar4 = mVar12;
                z7 = z112;
            } else {
                z7 = z3;
                mVar4 = mVar3;
                modifierA = Modifier.a;
            }
            modifierMinimumTouchTargetSize = Modifier.a;
            if (function1 != null) {
                modifierMinimumTouchTargetSize = minimumTouchTargetSize(modifierMinimumTouchTargetSize);
            }
            Modifier modifierQ8 = androidx.compose.foundation.gestures.a.q(modifier4.then(modifierMinimumTouchTargetSize).then(modifierA), lVarRememberAnchoredDraggableStateFor8, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar4, (OverscrollEffect) null, f2VarC8, 32, (Object) null);
            y1.e.a aVar15 = y1.e.a;
            Modifier modifier12 = modifier4;
            Modifier modifierN8 = g3.n(o2.n(g3.C(modifierQ8, aVar15.e(), false, 2, (Object) null), fH6), fH5, fH2);
            d0 d0VarI8 = p.i(aVar15.o(), false);
            iHashCode = Long.hashCode(k1.g.b(composer3, 0));
            c0 c0VarI8 = composer3.i();
            Modifier modifierE8 = androidx.compose.ui.c.e(composer3, modifierN8);
            w2.g.a aVar16 = w2.g.y0;
            function0A = aVar16.a();
            if (composer3.E() == null) {
                k1.g.d();
            }
            composer3.n();
            if (composer3.C()) {
                composer3.V(function0A);
            } else {
                composer3.j();
            }
            composerA = q3.a(composer3);
            float f118 = fH6;
            q3.b(composerA, d0VarI8, aVar16.e());
            q3.b(composerA, c0VarI8, aVar16.g());
            function2B = aVar16.b();
            if (composerA.C()) {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            } else {
                composerA.I(Integer.valueOf(iHashCode));
                composerA.e(Integer.valueOf(iHashCode), function2B);
            }
            q3.b(composerA, modifierE8, aVar16.f());
            int i216 = i4 << 3;
            int i37 = i4 >> 6;
            Composer composer11 = composer3;
            boolean z113 = z7;
            SwitchColors switchColors11 = switchColorsM69colorsSQMK_m0;
            m65SwitchImplKuetKXA(v.a, z, z113, switchColors11, lVarRememberAnchoredDraggableStateFor8.u(), mVar4, fH4, fH5, fH2, composer11, (i216 & ImageMetadata.JPEG_GPS_COORDINATES) | (i216 & 112) | 6 | ((i4 >> 3) & 896) | (i37 & 7168) | (3670016 & i37) | (29360128 & i37) | ((i26 << 24) & 234881024));
            composer2 = composer11;
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            f10 = fH5;
            z5 = z7;
            switchColors3 = switchColorsM69colorsSQMK_m0;
            f8 = f117;
            modifier3 = modifier12;
            f9 = fH4;
            f12 = fH;
            mVar2 = mVar4;
            f11 = f118;
        } else {
            composer2 = composerD;
            composer2.r();
            fH2 = f5;
            switchColors3 = switchColors2;
            f8 = f7;
            modifier3 = modifier2;
            z5 = z3;
            f9 = f3;
            f10 = f4;
            f11 = f6;
            f12 = fH;
            mVar2 = mVar;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                public final Object invoke(Object obj, Object obj2) {
                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, modifier3, z5, mVar2, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MASwitch_Qk2qQNU$lambda$3$0(float f, float f2, r0 r0Var) {
        Intrinsics.checkNotNullParameter(r0Var, "$this$DraggableAnchors");
        r0Var.a(Boolean.FALSE, f);
        r0Var.a(Boolean.TRUE, f2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MASwitch_Qk2qQNU$lambda$4$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float MASwitch_Qk2qQNU$lambda$5$0(float f) {
        return f * 0.5f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MASwitch_Qk2qQNU$lambda$7(boolean z, Function1 function1, Modifier modifier, boolean z2, m mVar, SwitchColors switchColors, float f, float f2, float f3, float f4, float f5, float f6, int i, int i2, int i3, Composer composer, int i4) {
        m64MASwitchQk2qQNU(z, function1, modifier, z2, mVar, switchColors, f, f2, f3, f4, f5, f6, composer, k2.a(i | 1), k2.a(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SwitchImpl-KuetKXA, reason: not valid java name */
    private static final void m65SwitchImplKuetKXA(final u uVar, final boolean z, final boolean z2, final SwitchColors switchColors, final float f, final e0.k kVar, final float f2, final float f3, final float f4, Composer composer, final int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        long jSwitchImpl_KuetKXA$lambda$4;
        Composer composerD = composer.D(-269853113);
        if ((i & 6) == 0) {
            i2 = (composerD.changed(uVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerD.w(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerD.w(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerD.changed(switchColors) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerD.x(f) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerD.changed(kVar) ? 131072 : ImageMetadata.CONTROL_AE_ANTIBANDING_MODE;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerD.x(f2) ? ImageMetadata.SHADING_MODE : ImageMetadata.LENS_APERTURE;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerD.x(f3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerD.x(f4) ? 67108864 : 33554432;
        }
        if (composerD.g((38347923 & i2) != 38347922, i2 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-269853113, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.SwitchImpl (MASwitchTouchTarget.kt:218)");
            }
            Object objO = composerD.O();
            Composer.a aVar = Composer.a;
            if (objO == aVar.a()) {
                objO = androidx.compose.runtime.d0.f();
                composerD.I(objO);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objO;
            boolean z3 = (458752 & i2) == 131072;
            Object objO2 = composerD.O();
            if (z3 || objO2 == aVar.a()) {
                objO2 = new MASwitchTouchTargetKt$SwitchImpl$1$1(kVar, snapshotStateList, null);
                composerD.I(objO2);
            }
            k1.q0.g(kVar, (Function2) objO2, composerD, (i2 >> 15) & 14);
            float f5 = !snapshotStateList.isEmpty() ? ThumbPressedElevation : ThumbDefaultElevation;
            int i6 = ((i2 >> 6) & 14) | (i2 & 112) | ((i2 >> 3) & 896);
            final n3<i0> n3VarTrackColor = switchColors.trackColor(z2, z, composerD, i6);
            Modifier.a aVar2 = Modifier.a;
            y1.e.a aVar3 = y1.e.a;
            int i7 = i2;
            Modifier modifierF = g3.f(uVar.k(aVar2, aVar3.e()), 0.0f, 1, (Object) null);
            boolean zChanged = composerD.changed(n3VarTrackColor) | ((i7 & 29360128) == 8388608) | ((i7 & 3670016) == 1048576);
            Object objO3 = composerD.O();
            if (zChanged || objO3 == aVar.a()) {
                objO3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.d
                    public final Object invoke(Object obj) {
                        return MASwitchTouchTargetKt.SwitchImpl_KuetKXA$lambda$3$0(f3, f2, n3VarTrackColor, (g2.f) obj);
                    }
                };
                composerD.I(objO3);
            }
            w.b(modifierF, (Function1) objO3, composerD, 0);
            n3<i0> n3VarThumbColor = switchColors.thumbColor(z2, z, composerD, i6);
            y1 y1Var = (y1) composerD.p(b2.h());
            float fH = u3.h.h(((u3.h) composerD.p(b2.g())).o() + f5);
            if (!i0.r(SwitchImpl_KuetKXA$lambda$4(n3VarThumbColor), s2.a.a(composerD, s2.b).n()) || y1Var == null) {
                i3 = 0;
                i4 = 16384;
                i5 = 1;
                composerD.v(986421817);
                composerD.t();
                jSwitchImpl_KuetKXA$lambda$4 = SwitchImpl_KuetKXA$lambda$4(n3VarThumbColor);
            } else {
                composerD.v(986340814);
                long jSwitchImpl_KuetKXA$lambda$5 = SwitchImpl_KuetKXA$lambda$4(n3VarThumbColor);
                i3 = 0;
                i4 = 16384;
                i5 = 1;
                jSwitchImpl_KuetKXA$lambda$4 = y1Var.a(jSwitchImpl_KuetKXA$lambda$5, fH, composerD, 0);
                composerD.t();
            }
            Modifier modifierK = uVar.k(aVar2, aVar3.h());
            int i8 = (i7 & 57344) == i4 ? i5 : i3;
            Object objO4 = composerD.O();
            if (i8 != 0 || objO4 == aVar.a()) {
                objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.e
                    public final Object invoke(Object obj) {
                        return MASwitchTouchTargetKt.SwitchImpl_KuetKXA$lambda$5$0(f, (u3.d) obj);
                    }
                };
                composerD.I(objO4);
            }
            j3.a(androidx.compose.foundation.h.c(c2.l.b(g3.m(h1.d(e2.c(modifierK, (Function1) objO4), kVar, k3.h(false, ThumbRippleRadius, 0L, 4, (Object) null)), f4), f5, n0.h.g(), false, 0L, 0L, 24, (Object) null), jSwitchImpl_KuetKXA$lambda$4, n0.h.g()), composerD, i3);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.f
                public final Object invoke(Object obj, Object obj2) {
                    return MASwitchTouchTargetKt.SwitchImpl_KuetKXA$lambda$6(uVar, z, z2, switchColors, f, kVar, f2, f3, f4, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long SwitchImpl_KuetKXA$lambda$2(n3<i0> n3Var) {
        return ((i0) n3Var.getValue()).z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwitchImpl_KuetKXA$lambda$3$0(float f, float f2, n3 n3Var, g2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        m66drawTrackRPmYEkk(fVar, SwitchImpl_KuetKXA$lambda$2(n3Var), fVar.V1(f), fVar.V1(f2));
        return Unit.INSTANCE;
    }

    private static final long SwitchImpl_KuetKXA$lambda$4(n3<i0> n3Var) {
        return ((i0) n3Var.getValue()).z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n SwitchImpl_KuetKXA$lambda$5$0(float f, u3.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$offset");
        return n.c(n.d((((long) MathKt.roundToInt(f)) << 32) | (((long) 0) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwitchImpl_KuetKXA$lambda$6(u uVar, boolean z, boolean z2, SwitchColors switchColors, float f, e0.k kVar, float f2, float f3, float f4, int i, Composer composer, int i2) {
        m65SwitchImplKuetKXA(uVar, z, z2, switchColors, f, kVar, f2, f3, f4, composer, k2.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: drawTrack-RPmYEkk, reason: not valid java name */
    private static final void m66drawTrackRPmYEkk(g2.f fVar, long j, float f, float f2) {
        float f3 = f2 / 2;
        g2.f.Z0(fVar, j, e2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.H0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32)), e2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.H0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f - f3) << 32)), f2, z1.a.b(), (l1) null, 0.0f, (j0) null, 0, 480, (Object) null);
    }

    public static final g2<Boolean> getLocalMinimumTouchTargetEnforcement() {
        return LocalMinimumTouchTargetEnforcement;
    }

    public static /* synthetic */ void getLocalMinimumTouchTargetEnforcement$annotations() {
    }

    public static final Modifier minimumTouchTargetSize(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return androidx.compose.ui.c.b(modifier, w1.b() ? new Function1<androidx.compose.ui.platform.y1, Unit>() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitchTouchTargetKt$minimumTouchTargetSize$$inlined$debugInspectorInfo$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.platform.y1) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.platform.y1 y1Var) {
                y1Var.d("minimumTouchTargetSize");
                y1Var.b().a("README", "Adds outer padding to measure at least 48.dp (default) in size to disambiguate touch interactions if the element would measure smaller");
            }
        } : w1.a(), new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.a
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MASwitchTouchTargetKt.minimumTouchTargetSize$lambda$1((Modifier) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier minimumTouchTargetSize$lambda$1(Modifier modifier, Composer composer, int i) {
        MinimumTouchTargetModifier minimumTouchTargetModifier;
        Intrinsics.checkNotNullParameter(modifier, "$this$composed");
        composer.v(-1831410662);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-1831410662, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.minimumTouchTargetSize.<anonymous> (MASwitchTouchTarget.kt:450)");
        }
        if (((Boolean) composer.p(LocalMinimumTouchTargetEnforcement)).booleanValue()) {
            composer.v(-585410908);
            minimumTouchTargetModifier = new MinimumTouchTargetModifier(((h3) composer.p(g1.s())).g(), null);
            composer.t();
        } else {
            composer.v(-585215856);
            composer.t();
            minimumTouchTargetModifier = Modifier.a;
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        composer.t();
        return minimumTouchTargetModifier;
    }

    public static final <T> c0.l<T> rememberAnchoredDraggableStateFor(final T t, final Function1<? super T, Unit> function1, q0<T> q0Var, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(t, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Intrinsics.checkNotNullParameter(q0Var, "anchors");
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(-816242301, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.rememberAnchoredDraggableStateFor (MASwitchTouchTarget.kt:415)");
        }
        Object objO = composer.O();
        Composer.a aVar = Composer.a;
        if (objO == aVar.a()) {
            objO = new c0.l(t, q0Var);
            composer.I(objO);
        }
        final c0.l<T> lVar = (c0.l) objO;
        Object objO2 = composer.O();
        if (objO2 == aVar.a()) {
            objO2 = androidx.compose.runtime.d0.i(Boolean.FALSE, (l3) null, 2, (Object) null);
            composer.I(objO2);
        }
        final o1 o1Var = (o1) objO2;
        Object value = o1Var.getValue();
        int i2 = (i & 14) ^ 6;
        boolean z = (i2 > 4 && composer.R(t)) || (i & 6) == 4;
        Object objO3 = composer.O();
        if (z || objO3 == aVar.a()) {
            objO3 = new MASwitchTouchTargetKt$rememberAnchoredDraggableStateFor$1$1(t, lVar, null);
            composer.I(objO3);
        }
        int i3 = i & 8;
        k1.q0.f(t, value, (Function2) objO3, composer, i & 14);
        Object objQ = lVar.q();
        boolean z2 = ((i2 > 4 && composer.R(t)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && composer.changed(function1)) || (i & 48) == 32);
        Object objO4 = composer.O();
        if (z2 || objO4 == aVar.a()) {
            objO4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.b
                public final Object invoke(Object obj) {
                    return MASwitchTouchTargetKt.rememberAnchoredDraggableStateFor$lambda$3$0(t, lVar, function1, o1Var, (n0) obj);
                }
            };
            composer.I(objO4);
        }
        k1.q0.c(objQ, (Function1) objO4, composer, i3);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 rememberAnchoredDraggableStateFor$lambda$3$0(Object obj, c0.l lVar, Function1 function1, o1 o1Var, n0 n0Var) {
        Intrinsics.checkNotNullParameter(n0Var, "$this$DisposableEffect");
        if (!Intrinsics.areEqual(obj, lVar.q())) {
            function1.invoke(lVar.q());
            o1Var.setValue(Boolean.valueOf(!((Boolean) o1Var.getValue()).booleanValue()));
        }
        return new m0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitchTouchTargetKt$rememberAnchoredDraggableStateFor$lambda$3$0$$inlined$onDispose$1
            public void dispose() {
            }
        };
    }
}
