package com.disney.wdpro.ma.jetpack.compose.composable.ma_switch;

import a0.e0;
import a0.v2;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.e1;
import androidx.compose.foundation.h1;
import androidx.compose.foundation.layout.f2;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.v;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.graphics.j0;
import androidx.compose.ui.graphics.l1;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.platform.g1;
import androidx.compose.ui.platform.j3;
import androidx.compose.ui.platform.w1;
import androidx.compose.ui.platform.y1;
import c1.g6;
import c1.k2;
import c1.n2;
import c1.z3;
import d0.g2;
import d0.j1;
import d0.q0;
import d0.r0;
import f0.l;
import f0.m;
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
import n1.b2;
import n1.b3;
import n1.h0;
import n1.i0;
import n1.i4;
import n1.j4;
import n1.v0;
import n1.v4;
import n1.w;
import n1.w0;
import n1.w2;
import n1.w3;
import n1.z0;
import n1.z4;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.d0;
import x3.n;
import x3.t;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0091\u0001\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0012\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aS\u0010\u001c\u001a\u00020\u0003*\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\fH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a+\u0010#\u001a\u00020\u0003*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u0017H\u0002¢\u0006\u0004\b!\u0010\"\u001aI\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000*\"\b\b\u0000\u0010%*\u00020$2\u0006\u0010&\u001a\u00028\u00002\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000(H\u0001¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010-\u001a\u00020\u0005*\u00020\u0005H\u0000¢\u0006\u0004\b-\u0010.\"\u0014\u0010/\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100\"\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u0017018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103\"\u0014\u00104\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00100\"\u0014\u00105\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00100\"&\u00107\u001a\b\u0012\u0004\u0012\u00020\u0000068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b;\u0010<\u001a\u0004\b9\u0010:¨\u0006>²\u0006\f\u0010\u001f\u001a\u00020\u001e8\nX\u008a\u0084\u0002²\u0006\f\u0010=\u001a\u00020\u001e8\nX\u008a\u0084\u0002"}, d2 = {_UrlKt.FRAGMENT_ENCODE_SET, "checked", "Lkotlin/Function1;", _UrlKt.FRAGMENT_ENCODE_SET, "onCheckedChange", "Landroidx/compose/ui/e;", "modifier", "enabled", "Lf0/m;", "interactionSource", "Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;", "colors", "Lx3/h;", "minBoundPadding", "maxBoundPadding", "trackStrokeWidth", "trackWidth", "thumbDiameter", "defaultSwitchPadding", "MASwitch-Qk2qQNU", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;ZLf0/m;Lcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;FFFFFFLn1/m;III)V", "MASwitch", "Landroidx/compose/foundation/layout/v;", _UrlKt.FRAGMENT_ENCODE_SET, "thumbValue", "Lf0/k;", "SwitchImpl-KuetKXA", "(Landroidx/compose/foundation/layout/v;ZZLcom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/SwitchColors;FLf0/k;FFFLn1/m;I)V", "SwitchImpl", "Lj2/f;", "Landroidx/compose/ui/graphics/i0;", "trackColor", "strokeWidth", "drawTrack-RPmYEkk", "(Lj2/f;JFF)V", "drawTrack", _UrlKt.FRAGMENT_ENCODE_SET, "T", "value", "onValueChange", "Ld0/q0;", "anchors", "Ld0/l;", "rememberAnchoredDraggableStateFor", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Ld0/q0;Ln1/m;I)Ld0/l;", "minimumTouchTargetSize", "(Landroidx/compose/ui/e;)Landroidx/compose/ui/e;", "ThumbRippleRadius", "F", "La0/v2;", "AnimationSpec", "La0/v2;", "ThumbDefaultElevation", "ThumbPressedElevation", "Ln1/w2;", "LocalMinimumTouchTargetEnforcement", "Ln1/w2;", "getLocalMinimumTouchTargetEnforcement", "()Ln1/w2;", "getLocalMinimumTouchTargetEnforcement$annotations", "()V", "thumbColor", "ma-jetpack-compose_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMASwitchTouchTarget.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MASwitchTouchTarget.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/MASwitchTouchTargetKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 8 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 9 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 10 Composer.kt\nandroidx/compose/runtime/Updater\n+ 11 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 15 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 16 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 17 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n+ 18 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,500:1\n1282#2,6:501\n1282#2,6:516\n1282#2,6:522\n1282#2,6:528\n1282#2,6:576\n1282#2,6:582\n1282#2,6:588\n1282#2,6:597\n1282#2,6:617\n1282#2,6:623\n1282#2,6:629\n1282#2,6:635\n113#3:507\n113#3:508\n113#3:509\n113#3:510\n113#3:511\n113#3:512\n113#3:653\n113#3:654\n113#3:655\n52#4:513\n49#4:596\n75#5:514\n75#5:534\n75#5:594\n75#5:595\n75#5:651\n75#5:652\n1#6:515\n70#7:535\n67#7,9:536\n77#7:575\n80#8,6:545\n87#8,3:560\n90#8,2:569\n94#8:574\n391#9,9:551\n400#9,3:571\n4360#10,6:563\n69#11:603\n69#11:610\n70#12:604\n53#12,3:607\n70#12:611\n53#12,3:614\n80#12:645\n22#13:605\n22#13:612\n30#14:606\n30#14:613\n110#15:641\n85#16:642\n85#16:643\n32#17:644\n66#18,5:646\n*S KotlinDebug\n*F\n+ 1 MASwitchTouchTarget.kt\ncom/disney/wdpro/ma/jetpack/compose/composable/ma_switch/MASwitchTouchTargetKt\n*L\n106#1:501,6\n121#1:516,6\n127#1:522,6\n132#1:528,6\n220#1:576,6\n222#1:582,6\n245#1:588,6\n260#1:597,6\n417#1:617,6\n423#1:623,6\n424#1:629,6\n429#1:635,6\n108#1:507\n109#1:508\n110#1:509\n111#1:510\n112#1:511\n113#1:512\n283#1:653\n288#1:654\n289#1:655\n117#1:513\n250#1:596\n118#1:514\n135#1:534\n249#1:594\n250#1:595\n451#1:651\n453#1:652\n150#1:535\n150#1:536,9\n150#1:575\n150#1:545,6\n150#1:560,3\n150#1:569,2\n150#1:574\n150#1:551,9\n150#1:571,3\n150#1:563,6\n275#1:603\n276#1:610\n275#1:604\n275#1:607,3\n276#1:611\n276#1:614,3\n260#1:645\n275#1:605\n276#1:612\n275#1:606\n276#1:613\n445#1:641\n241#1:642\n248#1:643\n260#1:644\n434#1:646,5\n*E\n"})
public final class MASwitchTouchTargetKt {
    private static final float ThumbRippleRadius = x3.h.h(24);

    @NotNull
    private static final v2<Float> AnimationSpec = new v2<>(100, 0, (e0) null, 6, (DefaultConstructorMarker) null);
    private static final float ThumbDefaultElevation = x3.h.h(1);
    private static final float ThumbPressedElevation = x3.h.h(6);

    @NotNull
    private static final w2<Boolean> LocalMinimumTouchTargetEnforcement = h0.j(new Function0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.c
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
    public static final void m258MASwitchQk2qQNU(final boolean z, @Nullable final Function1<? super Boolean, Unit> function1, @Nullable androidx.compose.ui.e eVar, boolean z2, @Nullable m mVar, @Nullable SwitchColors switchColors, float f, float f2, float f3, float f4, float f5, float f6, @Nullable n1.m mVar2, final int i, final int i2, final int i3) {
        int i4;
        androidx.compose.ui.e eVar2;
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
        n1.m mVar3;
        final float fH2;
        final SwitchColors switchColors3;
        final float f8;
        final androidx.compose.ui.e eVar3;
        final boolean z5;
        final float f9;
        final float f10;
        final float f11;
        final float f12;
        final m mVar4;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        m mVar5;
        n1.m mVar6;
        SwitchColors switchColorsM263colorsSQMK_m0;
        float fH3;
        float fH4;
        float fH5;
        float fH6;
        Object objN;
        final float fT1;
        final float fT2;
        boolean zU;
        Object objN2;
        Function1<? super Boolean, Unit> function2;
        Object objN3;
        boolean z6;
        boolean z7;
        m mVar7;
        androidx.compose.ui.e eVarA;
        androidx.compose.ui.e eVarMinimumTouchTargetSize;
        int iHashCode;
        Function0 function0A;
        n1.m mVarA;
        Function2 function2B;
        Object objN4;
        int i27;
        n1.m mVarA2 = mVar2.A(1158017122);
        if ((i & 6) == 0) {
            i4 = (mVarA2.t(z) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= mVarA2.P(function1) ? 32 : 16;
        }
        int i28 = i3 & 4;
        if (i28 == 0) {
            if ((i & 384) == 0) {
                eVar2 = eVar;
                i4 |= mVarA2.changed(eVar2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z2;
                    if (mVarA2.t(z3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i & 24576) == 0) {
                        if (mVarA2.changed(mVar)) {
                            i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i & 196608) == 0) {
                        switchColors2 = switchColors;
                        if ((i3 & 32) == 0 || !mVarA2.changed(switchColors2)) {
                            i27 = 65536;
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
                            if (mVarA2.u(f7)) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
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
                            if (mVarA2.u(fH)) {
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
                            if (mVarA2.u(f3)) {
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
                            if (mVarA2.u(f4)) {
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
                            if (mVarA2.u(f5)) {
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
                            if (mVarA2.u(f6)) {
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
                    if (mVarA2.e(z4, i4 & 1)) {
                        mVarA2.Q();
                        if ((i & 1) != 0 || mVarA2.p()) {
                            if (i28 != 0) {
                                eVar4 = androidx.compose.ui.e.a;
                            } else {
                                eVar4 = eVar2;
                            }
                            if (i5 != 0) {
                                z3 = true;
                            }
                            if (i7 != 0) {
                                objN = mVarA2.N();
                                if (objN == n1.m.a.a()) {
                                    objN = l.a();
                                    mVarA2.G(objN);
                                }
                                mVar5 = (m) objN;
                            } else {
                                mVar5 = mVar;
                            }
                            if ((i3 & 32) != 0) {
                                switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                                mVar6 = mVarA2;
                                i4 &= -458753;
                            } else {
                                mVar6 = mVarA2;
                                switchColorsM263colorsSQMK_m0 = switchColors2;
                            }
                            if (i9 != 0) {
                                fH3 = x3.h.h(0);
                            } else {
                                fH3 = f7;
                            }
                            if (i11 != 0) {
                                fH = x3.h.h(0);
                            }
                            if (i14 != 0) {
                                fH4 = x3.h.h(31);
                            } else {
                                fH4 = f3;
                            }
                            if (i17 != 0) {
                                fH5 = x3.h.h(51);
                            } else {
                                fH5 = f4;
                            }
                            if (i20 != 0) {
                                fH2 = x3.h.h(28);
                            } else {
                                fH2 = f5;
                            }
                            if (i24 != 0) {
                                fH6 = x3.h.h(2);
                            } else {
                                fH6 = f6;
                            }
                        } else {
                            mVarA2.n();
                            if ((i3 & 32) != 0) {
                                i4 &= -458753;
                            }
                            mVar5 = mVar;
                            fH2 = f5;
                            fH6 = f6;
                            fH3 = f7;
                            eVar4 = eVar2;
                            fH5 = f4;
                            mVar6 = mVarA2;
                            switchColorsM263colorsSQMK_m0 = switchColors2;
                            fH4 = f3;
                        }
                        mVar6.H();
                        if (w.P()) {
                            w.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                        }
                        float fH7 = x3.h.h(fH5 - fH2);
                        x3.d dVar = (x3.d) mVar6.l(g1.f());
                        fT1 = dVar.T1(fH3);
                        fT2 = dVar.T1(fH7) - dVar.T1(fH);
                        zU = mVar6.u(fT1) | mVar6.u(fT2);
                        float f13 = fH3;
                        objN2 = mVar6.N();
                        if (zU || objN2 == n1.m.a.a()) {
                            objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                                public final Object invoke(Object obj) {
                                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                                }
                            };
                            mVar6.G(objN2);
                        }
                        q0 q0VarG = androidx.compose.foundation.gestures.a.g((Function1) objN2);
                        Boolean boolValueOf = Boolean.valueOf(z);
                        if (function1 == null) {
                            mVar6.s(1311772926);
                            objN4 = mVar6.N();
                            if (objN4 == n1.m.a.a()) {
                                objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                                    public final Object invoke(Object obj) {
                                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                                    }
                                };
                                mVar6.G(objN4);
                            }
                            function2 = (Function1) objN4;
                            mVar6.q();
                        } else {
                            mVar6.s(457956663);
                            mVar6.q();
                            function2 = function1;
                        }
                        d0.l lVarRememberAnchoredDraggableStateFor = rememberAnchoredDraggableStateFor(boolValueOf, function2, q0VarG, mVar6, i4 & 14);
                        d0.d dVar2 = d0.d.a;
                        objN3 = mVar6.N();
                        if (objN3 == n1.m.a.a()) {
                            objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                                public final Object invoke(Object obj) {
                                    return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                                }
                            };
                            mVar6.G(objN3);
                        }
                        g2 g2VarC = dVar2.c(lVarRememberAnchoredDraggableStateFor, (Function1) objN3, AnimationSpec, mVar6, (d0.d.e << 9) | 432, 0);
                        if (mVar6.l(g1.l()) == t.Rtl) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (function1 != null) {
                            m mVar8 = mVar5;
                            boolean z8 = z3;
                            eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.a, z, mVar8, (e1) null, z8, g3.j.j(g3.j.b.g()), function1);
                            mVar7 = mVar8;
                            z7 = z8;
                        } else {
                            z7 = z3;
                            mVar7 = mVar5;
                            eVarA = androidx.compose.ui.e.a;
                        }
                        eVarMinimumTouchTargetSize = androidx.compose.ui.e.a;
                        if (function1 != null) {
                            eVarMinimumTouchTargetSize = minimumTouchTargetSize(eVarMinimumTouchTargetSize);
                        }
                        androidx.compose.ui.e eVarS = androidx.compose.foundation.gestures.a.s(eVar4.then(eVarMinimumTouchTargetSize).then(eVarA), lVarRememberAnchoredDraggableStateFor, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar7, (OverscrollEffect) null, g2VarC, 32, (Object) null);
                        b2.e.a aVar = b2.e.a;
                        androidx.compose.ui.e eVar5 = eVar4;
                        androidx.compose.ui.e eVarN = i3.n(p2.n(i3.C(eVarS, aVar.e(), false, 2, (Object) null), fH6), fH5, fH2);
                        d0 d0VarI = q.i(aVar.o(), false);
                        iHashCode = Long.hashCode(n1.h.b(mVar6, 0));
                        i0 i0VarF = mVar6.f();
                        androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar6, eVarN);
                        z2.g.a aVar2 = z2.g.k0;
                        function0A = aVar2.a();
                        if (mVar6.B() == null) {
                            n1.h.d();
                        }
                        mVar6.k();
                        if (mVar6.z()) {
                            mVar6.T(function0A);
                        } else {
                            mVar6.g();
                        }
                        mVarA = z4.a(mVar6);
                        float f14 = fH6;
                        z4.b(mVarA, d0VarI, aVar2.e());
                        z4.b(mVarA, i0VarF, aVar2.g());
                        function2B = aVar2.b();
                        if (mVarA.z() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iHashCode))) {
                            mVarA.G(Integer.valueOf(iHashCode));
                            mVarA.c(Integer.valueOf(iHashCode), function2B);
                        }
                        z4.b(mVarA, eVarE, aVar2.f());
                        int i29 = i4 << 3;
                        int i30 = i4 >> 6;
                        n1.m mVar9 = mVar6;
                        boolean z9 = z7;
                        SwitchColors switchColors4 = switchColorsM263colorsSQMK_m0;
                        m259SwitchImplKuetKXA(androidx.compose.foundation.layout.w.a, z, z9, switchColors4, lVarRememberAnchoredDraggableStateFor.u(), mVar7, fH4, fH5, fH2, mVar9, (i29 & 458752) | (i29 & 112) | 6 | ((i4 >> 3) & 896) | (i30 & 7168) | (3670016 & i30) | (29360128 & i30) | ((i26 << 24) & 234881024));
                        mVar3 = mVar9;
                        mVar3.i();
                        if (w.P()) {
                            w.X();
                        }
                        f10 = fH5;
                        z5 = z7;
                        switchColors3 = switchColorsM263colorsSQMK_m0;
                        f8 = f13;
                        eVar3 = eVar5;
                        f9 = fH4;
                        f12 = fH;
                        mVar4 = mVar7;
                        f11 = f14;
                    } else {
                        mVar3 = mVarA2;
                        mVar3.n();
                        fH2 = f5;
                        switchColors3 = switchColors2;
                        f8 = f7;
                        eVar3 = eVar2;
                        z5 = z3;
                        f9 = f3;
                        f10 = f4;
                        f11 = f6;
                        f12 = fH;
                        mVar4 = mVar;
                    }
                    w3VarC = mVar3.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                            public final Object invoke(Object obj, Object obj2) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, eVar3, z5, mVar4, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                if ((i & 196608) == 0) {
                    switchColors2 = switchColors;
                    if ((i3 & 32) == 0) {
                        i27 = 65536;
                    } else {
                        i27 = 65536;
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
                        if (mVarA2.u(f7)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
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
                        if (mVarA2.u(fH)) {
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
                        if (mVarA2.u(f3)) {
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
                        if (mVarA2.u(f4)) {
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
                        if (mVarA2.u(f5)) {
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
                        if (mVarA2.u(f6)) {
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
                if (mVarA2.e(z4, i4 & 1)) {
                    mVarA2.Q();
                    if ((i & 1) != 0) {
                        if (i28 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = l.a();
                                mVarA2.G(objN);
                            }
                            mVar5 = (m) objN;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVar6 = mVarA2;
                            i4 &= -458753;
                        } else {
                            mVar6 = mVarA2;
                            switchColorsM263colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = x3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = x3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = x3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = x3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = x3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = x3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    } else {
                        if (i28 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = l.a();
                                mVarA2.G(objN);
                            }
                            mVar5 = (m) objN;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVar6 = mVarA2;
                            i4 &= -458753;
                        } else {
                            mVar6 = mVarA2;
                            switchColorsM263colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = x3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = x3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = x3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = x3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = x3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = x3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    }
                    mVar6.H();
                    if (w.P()) {
                        w.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                    }
                    float fH8 = x3.h.h(fH5 - fH2);
                    x3.d dVar3 = (x3.d) mVar6.l(g1.f());
                    fT1 = dVar3.T1(fH3);
                    fT2 = dVar3.T1(fH8) - dVar3.T1(fH);
                    zU = mVar6.u(fT1) | mVar6.u(fT2);
                    float f15 = fH3;
                    objN2 = mVar6.N();
                    if (zU) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                            }
                        };
                        mVar6.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                            }
                        };
                        mVar6.G(objN2);
                    }
                    q0 q0VarG2 = androidx.compose.foundation.gestures.a.g((Function1) objN2);
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    if (function1 == null) {
                        mVar6.s(1311772926);
                        objN4 = mVar6.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                                public final Object invoke(Object obj) {
                                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                                }
                            };
                            mVar6.G(objN4);
                        }
                        function2 = (Function1) objN4;
                        mVar6.q();
                    } else {
                        mVar6.s(457956663);
                        mVar6.q();
                        function2 = function1;
                    }
                    d0.l lVarRememberAnchoredDraggableStateFor2 = rememberAnchoredDraggableStateFor(boolValueOf2, function2, q0VarG2, mVar6, i4 & 14);
                    d0.d dVar4 = d0.d.a;
                    objN3 = mVar6.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                            public final Object invoke(Object obj) {
                                return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                            }
                        };
                        mVar6.G(objN3);
                    }
                    g2 g2VarC2 = dVar4.c(lVarRememberAnchoredDraggableStateFor2, (Function1) objN3, AnimationSpec, mVar6, (d0.d.e << 9) | 432, 0);
                    if (mVar6.l(g1.l()) == t.Rtl) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (function1 != null) {
                        m mVar10 = mVar5;
                        boolean z10 = z3;
                        eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.a, z, mVar10, (e1) null, z10, g3.j.j(g3.j.b.g()), function1);
                        mVar7 = mVar10;
                        z7 = z10;
                    } else {
                        z7 = z3;
                        mVar7 = mVar5;
                        eVarA = androidx.compose.ui.e.a;
                    }
                    eVarMinimumTouchTargetSize = androidx.compose.ui.e.a;
                    if (function1 != null) {
                        eVarMinimumTouchTargetSize = minimumTouchTargetSize(eVarMinimumTouchTargetSize);
                    }
                    androidx.compose.ui.e eVarS2 = androidx.compose.foundation.gestures.a.s(eVar4.then(eVarMinimumTouchTargetSize).then(eVarA), lVarRememberAnchoredDraggableStateFor2, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar7, (OverscrollEffect) null, g2VarC2, 32, (Object) null);
                    b2.e.a aVar3 = b2.e.a;
                    androidx.compose.ui.e eVar6 = eVar4;
                    androidx.compose.ui.e eVarN2 = i3.n(p2.n(i3.C(eVarS2, aVar3.e(), false, 2, (Object) null), fH6), fH5, fH2);
                    d0 d0VarI2 = q.i(aVar3.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVar6, 0));
                    i0 i0VarF2 = mVar6.f();
                    androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar6, eVarN2);
                    z2.g.a aVar4 = z2.g.k0;
                    function0A = aVar4.a();
                    if (mVar6.B() == null) {
                        n1.h.d();
                    }
                    mVar6.k();
                    if (mVar6.z()) {
                        mVar6.T(function0A);
                    } else {
                        mVar6.g();
                    }
                    mVarA = z4.a(mVar6);
                    float f16 = fH6;
                    z4.b(mVarA, d0VarI2, aVar4.e());
                    z4.b(mVarA, i0VarF2, aVar4.g());
                    function2B = aVar4.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE2, aVar4.f());
                    int i210 = i4 << 3;
                    int i31 = i4 >> 6;
                    n1.m mVar11 = mVar6;
                    boolean z11 = z7;
                    SwitchColors switchColors5 = switchColorsM263colorsSQMK_m0;
                    m259SwitchImplKuetKXA(androidx.compose.foundation.layout.w.a, z, z11, switchColors5, lVarRememberAnchoredDraggableStateFor2.u(), mVar7, fH4, fH5, fH2, mVar11, (i210 & 458752) | (i210 & 112) | 6 | ((i4 >> 3) & 896) | (i31 & 7168) | (3670016 & i31) | (29360128 & i31) | ((i26 << 24) & 234881024));
                    mVar3 = mVar11;
                    mVar3.i();
                    if (w.P()) {
                        w.X();
                    }
                    f10 = fH5;
                    z5 = z7;
                    switchColors3 = switchColorsM263colorsSQMK_m0;
                    f8 = f15;
                    eVar3 = eVar6;
                    f9 = fH4;
                    f12 = fH;
                    mVar4 = mVar7;
                    f11 = f16;
                } else {
                    mVar3 = mVarA2;
                    mVar3.n();
                    fH2 = f5;
                    switchColors3 = switchColors2;
                    f8 = f7;
                    eVar3 = eVar2;
                    z5 = z3;
                    f9 = f3;
                    f10 = f4;
                    f11 = f6;
                    f12 = fH;
                    mVar4 = mVar;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                        public final Object invoke(Object obj, Object obj2) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, eVar3, z5, mVar4, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            z3 = z2;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    if (mVarA2.changed(mVar)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i & 196608) == 0) {
                    switchColors2 = switchColors;
                    if ((i3 & 32) == 0) {
                        i27 = 65536;
                    } else {
                        i27 = 65536;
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
                        if (mVarA2.u(f7)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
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
                        if (mVarA2.u(fH)) {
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
                        if (mVarA2.u(f3)) {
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
                        if (mVarA2.u(f4)) {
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
                        if (mVarA2.u(f5)) {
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
                        if (mVarA2.u(f6)) {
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
                if (mVarA2.e(z4, i4 & 1)) {
                    mVarA2.Q();
                    if ((i & 1) != 0) {
                        if (i28 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = l.a();
                                mVarA2.G(objN);
                            }
                            mVar5 = (m) objN;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVar6 = mVarA2;
                            i4 &= -458753;
                        } else {
                            mVar6 = mVarA2;
                            switchColorsM263colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = x3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = x3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = x3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = x3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = x3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = x3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    } else {
                        if (i28 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = l.a();
                                mVarA2.G(objN);
                            }
                            mVar5 = (m) objN;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVar6 = mVarA2;
                            i4 &= -458753;
                        } else {
                            mVar6 = mVarA2;
                            switchColorsM263colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = x3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = x3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = x3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = x3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = x3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = x3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    }
                    mVar6.H();
                    if (w.P()) {
                        w.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                    }
                    float fH9 = x3.h.h(fH5 - fH2);
                    x3.d dVar5 = (x3.d) mVar6.l(g1.f());
                    fT1 = dVar5.T1(fH3);
                    fT2 = dVar5.T1(fH9) - dVar5.T1(fH);
                    zU = mVar6.u(fT1) | mVar6.u(fT2);
                    float f17 = fH3;
                    objN2 = mVar6.N();
                    if (zU) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                            }
                        };
                        mVar6.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                            }
                        };
                        mVar6.G(objN2);
                    }
                    q0 q0VarG3 = androidx.compose.foundation.gestures.a.g((Function1) objN2);
                    Boolean boolValueOf3 = Boolean.valueOf(z);
                    if (function1 == null) {
                        mVar6.s(1311772926);
                        objN4 = mVar6.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                                public final Object invoke(Object obj) {
                                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                                }
                            };
                            mVar6.G(objN4);
                        }
                        function2 = (Function1) objN4;
                        mVar6.q();
                    } else {
                        mVar6.s(457956663);
                        mVar6.q();
                        function2 = function1;
                    }
                    d0.l lVarRememberAnchoredDraggableStateFor3 = rememberAnchoredDraggableStateFor(boolValueOf3, function2, q0VarG3, mVar6, i4 & 14);
                    d0.d dVar6 = d0.d.a;
                    objN3 = mVar6.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                            public final Object invoke(Object obj) {
                                return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                            }
                        };
                        mVar6.G(objN3);
                    }
                    g2 g2VarC3 = dVar6.c(lVarRememberAnchoredDraggableStateFor3, (Function1) objN3, AnimationSpec, mVar6, (d0.d.e << 9) | 432, 0);
                    if (mVar6.l(g1.l()) == t.Rtl) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (function1 != null) {
                        m mVar12 = mVar5;
                        boolean z12 = z3;
                        eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.a, z, mVar12, (e1) null, z12, g3.j.j(g3.j.b.g()), function1);
                        mVar7 = mVar12;
                        z7 = z12;
                    } else {
                        z7 = z3;
                        mVar7 = mVar5;
                        eVarA = androidx.compose.ui.e.a;
                    }
                    eVarMinimumTouchTargetSize = androidx.compose.ui.e.a;
                    if (function1 != null) {
                        eVarMinimumTouchTargetSize = minimumTouchTargetSize(eVarMinimumTouchTargetSize);
                    }
                    androidx.compose.ui.e eVarS3 = androidx.compose.foundation.gestures.a.s(eVar4.then(eVarMinimumTouchTargetSize).then(eVarA), lVarRememberAnchoredDraggableStateFor3, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar7, (OverscrollEffect) null, g2VarC3, 32, (Object) null);
                    b2.e.a aVar5 = b2.e.a;
                    androidx.compose.ui.e eVar7 = eVar4;
                    androidx.compose.ui.e eVarN3 = i3.n(p2.n(i3.C(eVarS3, aVar5.e(), false, 2, (Object) null), fH6), fH5, fH2);
                    d0 d0VarI3 = q.i(aVar5.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVar6, 0));
                    i0 i0VarF3 = mVar6.f();
                    androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVar6, eVarN3);
                    z2.g.a aVar6 = z2.g.k0;
                    function0A = aVar6.a();
                    if (mVar6.B() == null) {
                        n1.h.d();
                    }
                    mVar6.k();
                    if (mVar6.z()) {
                        mVar6.T(function0A);
                    } else {
                        mVar6.g();
                    }
                    mVarA = z4.a(mVar6);
                    float f18 = fH6;
                    z4.b(mVarA, d0VarI3, aVar6.e());
                    z4.b(mVarA, i0VarF3, aVar6.g());
                    function2B = aVar6.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE3, aVar6.f());
                    int i211 = i4 << 3;
                    int i32 = i4 >> 6;
                    n1.m mVar13 = mVar6;
                    boolean z13 = z7;
                    SwitchColors switchColors6 = switchColorsM263colorsSQMK_m0;
                    m259SwitchImplKuetKXA(androidx.compose.foundation.layout.w.a, z, z13, switchColors6, lVarRememberAnchoredDraggableStateFor3.u(), mVar7, fH4, fH5, fH2, mVar13, (i211 & 458752) | (i211 & 112) | 6 | ((i4 >> 3) & 896) | (i32 & 7168) | (3670016 & i32) | (29360128 & i32) | ((i26 << 24) & 234881024));
                    mVar3 = mVar13;
                    mVar3.i();
                    if (w.P()) {
                        w.X();
                    }
                    f10 = fH5;
                    z5 = z7;
                    switchColors3 = switchColorsM263colorsSQMK_m0;
                    f8 = f17;
                    eVar3 = eVar7;
                    f9 = fH4;
                    f12 = fH;
                    mVar4 = mVar7;
                    f11 = f18;
                } else {
                    mVar3 = mVarA2;
                    mVar3.n();
                    fH2 = f5;
                    switchColors3 = switchColors2;
                    f8 = f7;
                    eVar3 = eVar2;
                    z5 = z3;
                    f9 = f3;
                    f10 = f4;
                    f11 = f6;
                    f12 = fH;
                    mVar4 = mVar;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                        public final Object invoke(Object obj, Object obj2) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, eVar3, z5, mVar4, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            if ((i & 196608) == 0) {
                switchColors2 = switchColors;
                if ((i3 & 32) == 0) {
                    i27 = 65536;
                } else {
                    i27 = 65536;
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
                    if (mVarA2.u(f7)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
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
                    if (mVarA2.u(fH)) {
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
                    if (mVarA2.u(f3)) {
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
                    if (mVarA2.u(f4)) {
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
                    if (mVarA2.u(f5)) {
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
                    if (mVarA2.u(f6)) {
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
            if (mVarA2.e(z4, i4 & 1)) {
                mVarA2.Q();
                if ((i & 1) != 0) {
                    if (i28 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVar6 = mVarA2;
                        i4 &= -458753;
                    } else {
                        mVar6 = mVarA2;
                        switchColorsM263colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = x3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = x3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = x3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = x3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = x3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = x3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                } else {
                    if (i28 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVar6 = mVarA2;
                        i4 &= -458753;
                    } else {
                        mVar6 = mVarA2;
                        switchColorsM263colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = x3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = x3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = x3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = x3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = x3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = x3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                }
                mVar6.H();
                if (w.P()) {
                    w.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                }
                float fH10 = x3.h.h(fH5 - fH2);
                x3.d dVar7 = (x3.d) mVar6.l(g1.f());
                fT1 = dVar7.T1(fH3);
                fT2 = dVar7.T1(fH10) - dVar7.T1(fH);
                zU = mVar6.u(fT1) | mVar6.u(fT2);
                float f19 = fH3;
                objN2 = mVar6.N();
                if (zU) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                        }
                    };
                    mVar6.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                        }
                    };
                    mVar6.G(objN2);
                }
                q0 q0VarG4 = androidx.compose.foundation.gestures.a.g((Function1) objN2);
                Boolean boolValueOf4 = Boolean.valueOf(z);
                if (function1 == null) {
                    mVar6.s(1311772926);
                    objN4 = mVar6.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                            }
                        };
                        mVar6.G(objN4);
                    }
                    function2 = (Function1) objN4;
                    mVar6.q();
                } else {
                    mVar6.s(457956663);
                    mVar6.q();
                    function2 = function1;
                }
                d0.l lVarRememberAnchoredDraggableStateFor4 = rememberAnchoredDraggableStateFor(boolValueOf4, function2, q0VarG4, mVar6, i4 & 14);
                d0.d dVar8 = d0.d.a;
                objN3 = mVar6.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                        public final Object invoke(Object obj) {
                            return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                        }
                    };
                    mVar6.G(objN3);
                }
                g2 g2VarC4 = dVar8.c(lVarRememberAnchoredDraggableStateFor4, (Function1) objN3, AnimationSpec, mVar6, (d0.d.e << 9) | 432, 0);
                if (mVar6.l(g1.l()) == t.Rtl) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (function1 != null) {
                    m mVar14 = mVar5;
                    boolean z14 = z3;
                    eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.a, z, mVar14, (e1) null, z14, g3.j.j(g3.j.b.g()), function1);
                    mVar7 = mVar14;
                    z7 = z14;
                } else {
                    z7 = z3;
                    mVar7 = mVar5;
                    eVarA = androidx.compose.ui.e.a;
                }
                eVarMinimumTouchTargetSize = androidx.compose.ui.e.a;
                if (function1 != null) {
                    eVarMinimumTouchTargetSize = minimumTouchTargetSize(eVarMinimumTouchTargetSize);
                }
                androidx.compose.ui.e eVarS4 = androidx.compose.foundation.gestures.a.s(eVar4.then(eVarMinimumTouchTargetSize).then(eVarA), lVarRememberAnchoredDraggableStateFor4, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar7, (OverscrollEffect) null, g2VarC4, 32, (Object) null);
                b2.e.a aVar7 = b2.e.a;
                androidx.compose.ui.e eVar8 = eVar4;
                androidx.compose.ui.e eVarN4 = i3.n(p2.n(i3.C(eVarS4, aVar7.e(), false, 2, (Object) null), fH6), fH5, fH2);
                d0 d0VarI4 = q.i(aVar7.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVar6, 0));
                i0 i0VarF4 = mVar6.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVar6, eVarN4);
                z2.g.a aVar8 = z2.g.k0;
                function0A = aVar8.a();
                if (mVar6.B() == null) {
                    n1.h.d();
                }
                mVar6.k();
                if (mVar6.z()) {
                    mVar6.T(function0A);
                } else {
                    mVar6.g();
                }
                mVarA = z4.a(mVar6);
                float f110 = fH6;
                z4.b(mVarA, d0VarI4, aVar8.e());
                z4.b(mVarA, i0VarF4, aVar8.g());
                function2B = aVar8.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE4, aVar8.f());
                int i212 = i4 << 3;
                int i33 = i4 >> 6;
                n1.m mVar15 = mVar6;
                boolean z15 = z7;
                SwitchColors switchColors7 = switchColorsM263colorsSQMK_m0;
                m259SwitchImplKuetKXA(androidx.compose.foundation.layout.w.a, z, z15, switchColors7, lVarRememberAnchoredDraggableStateFor4.u(), mVar7, fH4, fH5, fH2, mVar15, (i212 & 458752) | (i212 & 112) | 6 | ((i4 >> 3) & 896) | (i33 & 7168) | (3670016 & i33) | (29360128 & i33) | ((i26 << 24) & 234881024));
                mVar3 = mVar15;
                mVar3.i();
                if (w.P()) {
                    w.X();
                }
                f10 = fH5;
                z5 = z7;
                switchColors3 = switchColorsM263colorsSQMK_m0;
                f8 = f19;
                eVar3 = eVar8;
                f9 = fH4;
                f12 = fH;
                mVar4 = mVar7;
                f11 = f110;
            } else {
                mVar3 = mVarA2;
                mVar3.n();
                fH2 = f5;
                switchColors3 = switchColors2;
                f8 = f7;
                eVar3 = eVar2;
                z5 = z3;
                f9 = f3;
                f10 = f4;
                f11 = f6;
                f12 = fH;
                mVar4 = mVar;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                    public final Object invoke(Object obj, Object obj2) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, eVar3, z5, mVar4, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        eVar2 = eVar;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                if (mVarA2.t(z3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i & 24576) == 0) {
                    if (mVarA2.changed(mVar)) {
                        i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i & 196608) == 0) {
                    switchColors2 = switchColors;
                    if ((i3 & 32) == 0) {
                        i27 = 65536;
                    } else {
                        i27 = 65536;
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
                        if (mVarA2.u(f7)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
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
                        if (mVarA2.u(fH)) {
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
                        if (mVarA2.u(f3)) {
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
                        if (mVarA2.u(f4)) {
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
                        if (mVarA2.u(f5)) {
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
                        if (mVarA2.u(f6)) {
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
                if (mVarA2.e(z4, i4 & 1)) {
                    mVarA2.Q();
                    if ((i & 1) != 0) {
                        if (i28 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = l.a();
                                mVarA2.G(objN);
                            }
                            mVar5 = (m) objN;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVar6 = mVarA2;
                            i4 &= -458753;
                        } else {
                            mVar6 = mVarA2;
                            switchColorsM263colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = x3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = x3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = x3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = x3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = x3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = x3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    } else {
                        if (i28 != 0) {
                            eVar4 = androidx.compose.ui.e.a;
                        } else {
                            eVar4 = eVar2;
                        }
                        if (i5 != 0) {
                            z3 = true;
                        }
                        if (i7 != 0) {
                            objN = mVarA2.N();
                            if (objN == n1.m.a.a()) {
                                objN = l.a();
                                mVarA2.G(objN);
                            }
                            mVar5 = (m) objN;
                        } else {
                            mVar5 = mVar;
                        }
                        if ((i3 & 32) != 0) {
                            switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                            mVar6 = mVarA2;
                            i4 &= -458753;
                        } else {
                            mVar6 = mVarA2;
                            switchColorsM263colorsSQMK_m0 = switchColors2;
                        }
                        if (i9 != 0) {
                            fH3 = x3.h.h(0);
                        } else {
                            fH3 = f7;
                        }
                        if (i11 != 0) {
                            fH = x3.h.h(0);
                        }
                        if (i14 != 0) {
                            fH4 = x3.h.h(31);
                        } else {
                            fH4 = f3;
                        }
                        if (i17 != 0) {
                            fH5 = x3.h.h(51);
                        } else {
                            fH5 = f4;
                        }
                        if (i20 != 0) {
                            fH2 = x3.h.h(28);
                        } else {
                            fH2 = f5;
                        }
                        if (i24 != 0) {
                            fH6 = x3.h.h(2);
                        } else {
                            fH6 = f6;
                        }
                    }
                    mVar6.H();
                    if (w.P()) {
                        w.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                    }
                    float fH11 = x3.h.h(fH5 - fH2);
                    x3.d dVar9 = (x3.d) mVar6.l(g1.f());
                    fT1 = dVar9.T1(fH3);
                    fT2 = dVar9.T1(fH11) - dVar9.T1(fH);
                    zU = mVar6.u(fT1) | mVar6.u(fT2);
                    float f111 = fH3;
                    objN2 = mVar6.N();
                    if (zU) {
                        objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                            }
                        };
                        mVar6.G(objN2);
                    } else {
                        objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                            }
                        };
                        mVar6.G(objN2);
                    }
                    q0 q0VarG5 = androidx.compose.foundation.gestures.a.g((Function1) objN2);
                    Boolean boolValueOf5 = Boolean.valueOf(z);
                    if (function1 == null) {
                        mVar6.s(1311772926);
                        objN4 = mVar6.N();
                        if (objN4 == n1.m.a.a()) {
                            objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                                public final Object invoke(Object obj) {
                                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                                }
                            };
                            mVar6.G(objN4);
                        }
                        function2 = (Function1) objN4;
                        mVar6.q();
                    } else {
                        mVar6.s(457956663);
                        mVar6.q();
                        function2 = function1;
                    }
                    d0.l lVarRememberAnchoredDraggableStateFor5 = rememberAnchoredDraggableStateFor(boolValueOf5, function2, q0VarG5, mVar6, i4 & 14);
                    d0.d dVar10 = d0.d.a;
                    objN3 = mVar6.N();
                    if (objN3 == n1.m.a.a()) {
                        objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                            public final Object invoke(Object obj) {
                                return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                            }
                        };
                        mVar6.G(objN3);
                    }
                    g2 g2VarC5 = dVar10.c(lVarRememberAnchoredDraggableStateFor5, (Function1) objN3, AnimationSpec, mVar6, (d0.d.e << 9) | 432, 0);
                    if (mVar6.l(g1.l()) == t.Rtl) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (function1 != null) {
                        m mVar16 = mVar5;
                        boolean z16 = z3;
                        eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.a, z, mVar16, (e1) null, z16, g3.j.j(g3.j.b.g()), function1);
                        mVar7 = mVar16;
                        z7 = z16;
                    } else {
                        z7 = z3;
                        mVar7 = mVar5;
                        eVarA = androidx.compose.ui.e.a;
                    }
                    eVarMinimumTouchTargetSize = androidx.compose.ui.e.a;
                    if (function1 != null) {
                        eVarMinimumTouchTargetSize = minimumTouchTargetSize(eVarMinimumTouchTargetSize);
                    }
                    androidx.compose.ui.e eVarS5 = androidx.compose.foundation.gestures.a.s(eVar4.then(eVarMinimumTouchTargetSize).then(eVarA), lVarRememberAnchoredDraggableStateFor5, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar7, (OverscrollEffect) null, g2VarC5, 32, (Object) null);
                    b2.e.a aVar9 = b2.e.a;
                    androidx.compose.ui.e eVar9 = eVar4;
                    androidx.compose.ui.e eVarN5 = i3.n(p2.n(i3.C(eVarS5, aVar9.e(), false, 2, (Object) null), fH6), fH5, fH2);
                    d0 d0VarI5 = q.i(aVar9.o(), false);
                    iHashCode = Long.hashCode(n1.h.b(mVar6, 0));
                    i0 i0VarF5 = mVar6.f();
                    androidx.compose.ui.e eVarE5 = androidx.compose.ui.c.e(mVar6, eVarN5);
                    z2.g.a aVar10 = z2.g.k0;
                    function0A = aVar10.a();
                    if (mVar6.B() == null) {
                        n1.h.d();
                    }
                    mVar6.k();
                    if (mVar6.z()) {
                        mVar6.T(function0A);
                    } else {
                        mVar6.g();
                    }
                    mVarA = z4.a(mVar6);
                    float f112 = fH6;
                    z4.b(mVarA, d0VarI5, aVar10.e());
                    z4.b(mVarA, i0VarF5, aVar10.g());
                    function2B = aVar10.b();
                    if (mVarA.z()) {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    } else {
                        mVarA.G(Integer.valueOf(iHashCode));
                        mVarA.c(Integer.valueOf(iHashCode), function2B);
                    }
                    z4.b(mVarA, eVarE5, aVar10.f());
                    int i213 = i4 << 3;
                    int i34 = i4 >> 6;
                    n1.m mVar17 = mVar6;
                    boolean z17 = z7;
                    SwitchColors switchColors8 = switchColorsM263colorsSQMK_m0;
                    m259SwitchImplKuetKXA(androidx.compose.foundation.layout.w.a, z, z17, switchColors8, lVarRememberAnchoredDraggableStateFor5.u(), mVar7, fH4, fH5, fH2, mVar17, (i213 & 458752) | (i213 & 112) | 6 | ((i4 >> 3) & 896) | (i34 & 7168) | (3670016 & i34) | (29360128 & i34) | ((i26 << 24) & 234881024));
                    mVar3 = mVar17;
                    mVar3.i();
                    if (w.P()) {
                        w.X();
                    }
                    f10 = fH5;
                    z5 = z7;
                    switchColors3 = switchColorsM263colorsSQMK_m0;
                    f8 = f111;
                    eVar3 = eVar9;
                    f9 = fH4;
                    f12 = fH;
                    mVar4 = mVar7;
                    f11 = f112;
                } else {
                    mVar3 = mVarA2;
                    mVar3.n();
                    fH2 = f5;
                    switchColors3 = switchColors2;
                    f8 = f7;
                    eVar3 = eVar2;
                    z5 = z3;
                    f9 = f3;
                    f10 = f4;
                    f11 = f6;
                    f12 = fH;
                    mVar4 = mVar;
                }
                w3VarC = mVar3.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                        public final Object invoke(Object obj, Object obj2) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, eVar3, z5, mVar4, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            if ((i & 196608) == 0) {
                switchColors2 = switchColors;
                if ((i3 & 32) == 0) {
                    i27 = 65536;
                } else {
                    i27 = 65536;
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
                    if (mVarA2.u(f7)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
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
                    if (mVarA2.u(fH)) {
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
                    if (mVarA2.u(f3)) {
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
                    if (mVarA2.u(f4)) {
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
                    if (mVarA2.u(f5)) {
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
                    if (mVarA2.u(f6)) {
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
            if (mVarA2.e(z4, i4 & 1)) {
                mVarA2.Q();
                if ((i & 1) != 0) {
                    if (i28 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVar6 = mVarA2;
                        i4 &= -458753;
                    } else {
                        mVar6 = mVarA2;
                        switchColorsM263colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = x3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = x3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = x3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = x3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = x3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = x3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                } else {
                    if (i28 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVar6 = mVarA2;
                        i4 &= -458753;
                    } else {
                        mVar6 = mVarA2;
                        switchColorsM263colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = x3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = x3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = x3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = x3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = x3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = x3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                }
                mVar6.H();
                if (w.P()) {
                    w.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                }
                float fH12 = x3.h.h(fH5 - fH2);
                x3.d dVar11 = (x3.d) mVar6.l(g1.f());
                fT1 = dVar11.T1(fH3);
                fT2 = dVar11.T1(fH12) - dVar11.T1(fH);
                zU = mVar6.u(fT1) | mVar6.u(fT2);
                float f113 = fH3;
                objN2 = mVar6.N();
                if (zU) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                        }
                    };
                    mVar6.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                        }
                    };
                    mVar6.G(objN2);
                }
                q0 q0VarG6 = androidx.compose.foundation.gestures.a.g((Function1) objN2);
                Boolean boolValueOf6 = Boolean.valueOf(z);
                if (function1 == null) {
                    mVar6.s(1311772926);
                    objN4 = mVar6.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                            }
                        };
                        mVar6.G(objN4);
                    }
                    function2 = (Function1) objN4;
                    mVar6.q();
                } else {
                    mVar6.s(457956663);
                    mVar6.q();
                    function2 = function1;
                }
                d0.l lVarRememberAnchoredDraggableStateFor6 = rememberAnchoredDraggableStateFor(boolValueOf6, function2, q0VarG6, mVar6, i4 & 14);
                d0.d dVar12 = d0.d.a;
                objN3 = mVar6.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                        public final Object invoke(Object obj) {
                            return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                        }
                    };
                    mVar6.G(objN3);
                }
                g2 g2VarC6 = dVar12.c(lVarRememberAnchoredDraggableStateFor6, (Function1) objN3, AnimationSpec, mVar6, (d0.d.e << 9) | 432, 0);
                if (mVar6.l(g1.l()) == t.Rtl) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (function1 != null) {
                    m mVar18 = mVar5;
                    boolean z18 = z3;
                    eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.a, z, mVar18, (e1) null, z18, g3.j.j(g3.j.b.g()), function1);
                    mVar7 = mVar18;
                    z7 = z18;
                } else {
                    z7 = z3;
                    mVar7 = mVar5;
                    eVarA = androidx.compose.ui.e.a;
                }
                eVarMinimumTouchTargetSize = androidx.compose.ui.e.a;
                if (function1 != null) {
                    eVarMinimumTouchTargetSize = minimumTouchTargetSize(eVarMinimumTouchTargetSize);
                }
                androidx.compose.ui.e eVarS6 = androidx.compose.foundation.gestures.a.s(eVar4.then(eVarMinimumTouchTargetSize).then(eVarA), lVarRememberAnchoredDraggableStateFor6, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar7, (OverscrollEffect) null, g2VarC6, 32, (Object) null);
                b2.e.a aVar11 = b2.e.a;
                androidx.compose.ui.e eVar10 = eVar4;
                androidx.compose.ui.e eVarN6 = i3.n(p2.n(i3.C(eVarS6, aVar11.e(), false, 2, (Object) null), fH6), fH5, fH2);
                d0 d0VarI6 = q.i(aVar11.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVar6, 0));
                i0 i0VarF6 = mVar6.f();
                androidx.compose.ui.e eVarE6 = androidx.compose.ui.c.e(mVar6, eVarN6);
                z2.g.a aVar12 = z2.g.k0;
                function0A = aVar12.a();
                if (mVar6.B() == null) {
                    n1.h.d();
                }
                mVar6.k();
                if (mVar6.z()) {
                    mVar6.T(function0A);
                } else {
                    mVar6.g();
                }
                mVarA = z4.a(mVar6);
                float f114 = fH6;
                z4.b(mVarA, d0VarI6, aVar12.e());
                z4.b(mVarA, i0VarF6, aVar12.g());
                function2B = aVar12.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE6, aVar12.f());
                int i214 = i4 << 3;
                int i35 = i4 >> 6;
                n1.m mVar19 = mVar6;
                boolean z19 = z7;
                SwitchColors switchColors9 = switchColorsM263colorsSQMK_m0;
                m259SwitchImplKuetKXA(androidx.compose.foundation.layout.w.a, z, z19, switchColors9, lVarRememberAnchoredDraggableStateFor6.u(), mVar7, fH4, fH5, fH2, mVar19, (i214 & 458752) | (i214 & 112) | 6 | ((i4 >> 3) & 896) | (i35 & 7168) | (3670016 & i35) | (29360128 & i35) | ((i26 << 24) & 234881024));
                mVar3 = mVar19;
                mVar3.i();
                if (w.P()) {
                    w.X();
                }
                f10 = fH5;
                z5 = z7;
                switchColors3 = switchColorsM263colorsSQMK_m0;
                f8 = f113;
                eVar3 = eVar10;
                f9 = fH4;
                f12 = fH;
                mVar4 = mVar7;
                f11 = f114;
            } else {
                mVar3 = mVarA2;
                mVar3.n();
                fH2 = f5;
                switchColors3 = switchColors2;
                f8 = f7;
                eVar3 = eVar2;
                z5 = z3;
                f9 = f3;
                f10 = f4;
                f11 = f6;
                f12 = fH;
                mVar4 = mVar;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                    public final Object invoke(Object obj, Object obj2) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, eVar3, z5, mVar4, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        z3 = z2;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i & 24576) == 0) {
                if (mVarA2.changed(mVar)) {
                    i8 = Http2.INITIAL_MAX_FRAME_SIZE;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i & 196608) == 0) {
                switchColors2 = switchColors;
                if ((i3 & 32) == 0) {
                    i27 = 65536;
                } else {
                    i27 = 65536;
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
                    if (mVarA2.u(f7)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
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
                    if (mVarA2.u(fH)) {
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
                    if (mVarA2.u(f3)) {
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
                    if (mVarA2.u(f4)) {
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
                    if (mVarA2.u(f5)) {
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
                    if (mVarA2.u(f6)) {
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
            if (mVarA2.e(z4, i4 & 1)) {
                mVarA2.Q();
                if ((i & 1) != 0) {
                    if (i28 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVar6 = mVarA2;
                        i4 &= -458753;
                    } else {
                        mVar6 = mVarA2;
                        switchColorsM263colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = x3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = x3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = x3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = x3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = x3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = x3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                } else {
                    if (i28 != 0) {
                        eVar4 = androidx.compose.ui.e.a;
                    } else {
                        eVar4 = eVar2;
                    }
                    if (i5 != 0) {
                        z3 = true;
                    }
                    if (i7 != 0) {
                        objN = mVarA2.N();
                        if (objN == n1.m.a.a()) {
                            objN = l.a();
                            mVarA2.G(objN);
                        }
                        mVar5 = (m) objN;
                    } else {
                        mVar5 = mVar;
                    }
                    if ((i3 & 32) != 0) {
                        switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                        mVar6 = mVarA2;
                        i4 &= -458753;
                    } else {
                        mVar6 = mVarA2;
                        switchColorsM263colorsSQMK_m0 = switchColors2;
                    }
                    if (i9 != 0) {
                        fH3 = x3.h.h(0);
                    } else {
                        fH3 = f7;
                    }
                    if (i11 != 0) {
                        fH = x3.h.h(0);
                    }
                    if (i14 != 0) {
                        fH4 = x3.h.h(31);
                    } else {
                        fH4 = f3;
                    }
                    if (i17 != 0) {
                        fH5 = x3.h.h(51);
                    } else {
                        fH5 = f4;
                    }
                    if (i20 != 0) {
                        fH2 = x3.h.h(28);
                    } else {
                        fH2 = f5;
                    }
                    if (i24 != 0) {
                        fH6 = x3.h.h(2);
                    } else {
                        fH6 = f6;
                    }
                }
                mVar6.H();
                if (w.P()) {
                    w.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
                }
                float fH13 = x3.h.h(fH5 - fH2);
                x3.d dVar13 = (x3.d) mVar6.l(g1.f());
                fT1 = dVar13.T1(fH3);
                fT2 = dVar13.T1(fH13) - dVar13.T1(fH);
                zU = mVar6.u(fT1) | mVar6.u(fT2);
                float f115 = fH3;
                objN2 = mVar6.N();
                if (zU) {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                        }
                    };
                    mVar6.G(objN2);
                } else {
                    objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                        }
                    };
                    mVar6.G(objN2);
                }
                q0 q0VarG7 = androidx.compose.foundation.gestures.a.g((Function1) objN2);
                Boolean boolValueOf7 = Boolean.valueOf(z);
                if (function1 == null) {
                    mVar6.s(1311772926);
                    objN4 = mVar6.N();
                    if (objN4 == n1.m.a.a()) {
                        objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                            public final Object invoke(Object obj) {
                                return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                            }
                        };
                        mVar6.G(objN4);
                    }
                    function2 = (Function1) objN4;
                    mVar6.q();
                } else {
                    mVar6.s(457956663);
                    mVar6.q();
                    function2 = function1;
                }
                d0.l lVarRememberAnchoredDraggableStateFor7 = rememberAnchoredDraggableStateFor(boolValueOf7, function2, q0VarG7, mVar6, i4 & 14);
                d0.d dVar14 = d0.d.a;
                objN3 = mVar6.N();
                if (objN3 == n1.m.a.a()) {
                    objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                        public final Object invoke(Object obj) {
                            return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                        }
                    };
                    mVar6.G(objN3);
                }
                g2 g2VarC7 = dVar14.c(lVarRememberAnchoredDraggableStateFor7, (Function1) objN3, AnimationSpec, mVar6, (d0.d.e << 9) | 432, 0);
                if (mVar6.l(g1.l()) == t.Rtl) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (function1 != null) {
                    m mVar110 = mVar5;
                    boolean z110 = z3;
                    eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.a, z, mVar110, (e1) null, z110, g3.j.j(g3.j.b.g()), function1);
                    mVar7 = mVar110;
                    z7 = z110;
                } else {
                    z7 = z3;
                    mVar7 = mVar5;
                    eVarA = androidx.compose.ui.e.a;
                }
                eVarMinimumTouchTargetSize = androidx.compose.ui.e.a;
                if (function1 != null) {
                    eVarMinimumTouchTargetSize = minimumTouchTargetSize(eVarMinimumTouchTargetSize);
                }
                androidx.compose.ui.e eVarS7 = androidx.compose.foundation.gestures.a.s(eVar4.then(eVarMinimumTouchTargetSize).then(eVarA), lVarRememberAnchoredDraggableStateFor7, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar7, (OverscrollEffect) null, g2VarC7, 32, (Object) null);
                b2.e.a aVar13 = b2.e.a;
                androidx.compose.ui.e eVar11 = eVar4;
                androidx.compose.ui.e eVarN7 = i3.n(p2.n(i3.C(eVarS7, aVar13.e(), false, 2, (Object) null), fH6), fH5, fH2);
                d0 d0VarI7 = q.i(aVar13.o(), false);
                iHashCode = Long.hashCode(n1.h.b(mVar6, 0));
                i0 i0VarF7 = mVar6.f();
                androidx.compose.ui.e eVarE7 = androidx.compose.ui.c.e(mVar6, eVarN7);
                z2.g.a aVar14 = z2.g.k0;
                function0A = aVar14.a();
                if (mVar6.B() == null) {
                    n1.h.d();
                }
                mVar6.k();
                if (mVar6.z()) {
                    mVar6.T(function0A);
                } else {
                    mVar6.g();
                }
                mVarA = z4.a(mVar6);
                float f116 = fH6;
                z4.b(mVarA, d0VarI7, aVar14.e());
                z4.b(mVarA, i0VarF7, aVar14.g());
                function2B = aVar14.b();
                if (mVarA.z()) {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iHashCode));
                    mVarA.c(Integer.valueOf(iHashCode), function2B);
                }
                z4.b(mVarA, eVarE7, aVar14.f());
                int i215 = i4 << 3;
                int i36 = i4 >> 6;
                n1.m mVar111 = mVar6;
                boolean z111 = z7;
                SwitchColors switchColors10 = switchColorsM263colorsSQMK_m0;
                m259SwitchImplKuetKXA(androidx.compose.foundation.layout.w.a, z, z111, switchColors10, lVarRememberAnchoredDraggableStateFor7.u(), mVar7, fH4, fH5, fH2, mVar111, (i215 & 458752) | (i215 & 112) | 6 | ((i4 >> 3) & 896) | (i36 & 7168) | (3670016 & i36) | (29360128 & i36) | ((i26 << 24) & 234881024));
                mVar3 = mVar111;
                mVar3.i();
                if (w.P()) {
                    w.X();
                }
                f10 = fH5;
                z5 = z7;
                switchColors3 = switchColorsM263colorsSQMK_m0;
                f8 = f115;
                eVar3 = eVar11;
                f9 = fH4;
                f12 = fH;
                mVar4 = mVar7;
                f11 = f116;
            } else {
                mVar3 = mVarA2;
                mVar3.n();
                fH2 = f5;
                switchColors3 = switchColors2;
                f8 = f7;
                eVar3 = eVar2;
                z5 = z3;
                f9 = f3;
                f10 = f4;
                f11 = f6;
                f12 = fH;
                mVar4 = mVar;
            }
            w3VarC = mVar3.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                    public final Object invoke(Object obj, Object obj2) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, eVar3, z5, mVar4, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        if ((i & 196608) == 0) {
            switchColors2 = switchColors;
            if ((i3 & 32) == 0) {
                i27 = 65536;
            } else {
                i27 = 65536;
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
                if (mVarA2.u(f7)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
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
                if (mVarA2.u(fH)) {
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
                if (mVarA2.u(f3)) {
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
                if (mVarA2.u(f4)) {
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
                if (mVarA2.u(f5)) {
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
                if (mVarA2.u(f6)) {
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
        if (mVarA2.e(z4, i4 & 1)) {
            mVarA2.Q();
            if ((i & 1) != 0) {
                if (i28 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if (i7 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = l.a();
                        mVarA2.G(objN);
                    }
                    mVar5 = (m) objN;
                } else {
                    mVar5 = mVar;
                }
                if ((i3 & 32) != 0) {
                    switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                    mVar6 = mVarA2;
                    i4 &= -458753;
                } else {
                    mVar6 = mVarA2;
                    switchColorsM263colorsSQMK_m0 = switchColors2;
                }
                if (i9 != 0) {
                    fH3 = x3.h.h(0);
                } else {
                    fH3 = f7;
                }
                if (i11 != 0) {
                    fH = x3.h.h(0);
                }
                if (i14 != 0) {
                    fH4 = x3.h.h(31);
                } else {
                    fH4 = f3;
                }
                if (i17 != 0) {
                    fH5 = x3.h.h(51);
                } else {
                    fH5 = f4;
                }
                if (i20 != 0) {
                    fH2 = x3.h.h(28);
                } else {
                    fH2 = f5;
                }
                if (i24 != 0) {
                    fH6 = x3.h.h(2);
                } else {
                    fH6 = f6;
                }
            } else {
                if (i28 != 0) {
                    eVar4 = androidx.compose.ui.e.a;
                } else {
                    eVar4 = eVar2;
                }
                if (i5 != 0) {
                    z3 = true;
                }
                if (i7 != 0) {
                    objN = mVarA2.N();
                    if (objN == n1.m.a.a()) {
                        objN = l.a();
                        mVarA2.G(objN);
                    }
                    mVar5 = (m) objN;
                } else {
                    mVar5 = mVar;
                }
                if ((i3 & 32) != 0) {
                    switchColorsM263colorsSQMK_m0 = SwitchDefaults.INSTANCE.m263colorsSQMK_m0(0L, 0L, 0.0f, 0L, 0L, 0.0f, 0L, 0L, 0L, 0L, mVarA2, 0, 6, 1023);
                    mVar6 = mVarA2;
                    i4 &= -458753;
                } else {
                    mVar6 = mVarA2;
                    switchColorsM263colorsSQMK_m0 = switchColors2;
                }
                if (i9 != 0) {
                    fH3 = x3.h.h(0);
                } else {
                    fH3 = f7;
                }
                if (i11 != 0) {
                    fH = x3.h.h(0);
                }
                if (i14 != 0) {
                    fH4 = x3.h.h(31);
                } else {
                    fH4 = f3;
                }
                if (i17 != 0) {
                    fH5 = x3.h.h(51);
                } else {
                    fH5 = f4;
                }
                if (i20 != 0) {
                    fH2 = x3.h.h(28);
                } else {
                    fH2 = f5;
                }
                if (i24 != 0) {
                    fH6 = x3.h.h(2);
                } else {
                    fH6 = f6;
                }
            }
            mVar6.H();
            if (w.P()) {
                w.Y(1158017122, i4, i26, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitch (MASwitchTouchTarget.kt:113)");
            }
            float fH14 = x3.h.h(fH5 - fH2);
            x3.d dVar15 = (x3.d) mVar6.l(g1.f());
            fT1 = dVar15.T1(fH3);
            fT2 = dVar15.T1(fH14) - dVar15.T1(fH);
            zU = mVar6.u(fT1) | mVar6.u(fT2);
            float f117 = fH3;
            objN2 = mVar6.N();
            if (zU) {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                    public final Object invoke(Object obj) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                    }
                };
                mVar6.G(objN2);
            } else {
                objN2 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.g
                    public final Object invoke(Object obj) {
                        return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$3$0(fT1, fT2, (r0) obj);
                    }
                };
                mVar6.G(objN2);
            }
            q0 q0VarG8 = androidx.compose.foundation.gestures.a.g((Function1) objN2);
            Boolean boolValueOf8 = Boolean.valueOf(z);
            if (function1 == null) {
                mVar6.s(1311772926);
                objN4 = mVar6.N();
                if (objN4 == n1.m.a.a()) {
                    objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.h
                        public final Object invoke(Object obj) {
                            return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$4$0(((Boolean) obj).booleanValue());
                        }
                    };
                    mVar6.G(objN4);
                }
                function2 = (Function1) objN4;
                mVar6.q();
            } else {
                mVar6.s(457956663);
                mVar6.q();
                function2 = function1;
            }
            d0.l lVarRememberAnchoredDraggableStateFor8 = rememberAnchoredDraggableStateFor(boolValueOf8, function2, q0VarG8, mVar6, i4 & 14);
            d0.d dVar16 = d0.d.a;
            objN3 = mVar6.N();
            if (objN3 == n1.m.a.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.i
                    public final Object invoke(Object obj) {
                        return Float.valueOf(MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$5$0(((Float) obj).floatValue()));
                    }
                };
                mVar6.G(objN3);
            }
            g2 g2VarC8 = dVar16.c(lVarRememberAnchoredDraggableStateFor8, (Function1) objN3, AnimationSpec, mVar6, (d0.d.e << 9) | 432, 0);
            if (mVar6.l(g1.l()) == t.Rtl) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (function1 != null) {
                m mVar112 = mVar5;
                boolean z112 = z3;
                eVarA = androidx.compose.foundation.selection.c.a(androidx.compose.ui.e.a, z, mVar112, (e1) null, z112, g3.j.j(g3.j.b.g()), function1);
                mVar7 = mVar112;
                z7 = z112;
            } else {
                z7 = z3;
                mVar7 = mVar5;
                eVarA = androidx.compose.ui.e.a;
            }
            eVarMinimumTouchTargetSize = androidx.compose.ui.e.a;
            if (function1 != null) {
                eVarMinimumTouchTargetSize = minimumTouchTargetSize(eVarMinimumTouchTargetSize);
            }
            androidx.compose.ui.e eVarS8 = androidx.compose.foundation.gestures.a.s(eVar4.then(eVarMinimumTouchTargetSize).then(eVarA), lVarRememberAnchoredDraggableStateFor8, z6, j1.Horizontal, (z7 || function1 == null) ? false : true, mVar7, (OverscrollEffect) null, g2VarC8, 32, (Object) null);
            b2.e.a aVar15 = b2.e.a;
            androidx.compose.ui.e eVar12 = eVar4;
            androidx.compose.ui.e eVarN8 = i3.n(p2.n(i3.C(eVarS8, aVar15.e(), false, 2, (Object) null), fH6), fH5, fH2);
            d0 d0VarI8 = q.i(aVar15.o(), false);
            iHashCode = Long.hashCode(n1.h.b(mVar6, 0));
            i0 i0VarF8 = mVar6.f();
            androidx.compose.ui.e eVarE8 = androidx.compose.ui.c.e(mVar6, eVarN8);
            z2.g.a aVar16 = z2.g.k0;
            function0A = aVar16.a();
            if (mVar6.B() == null) {
                n1.h.d();
            }
            mVar6.k();
            if (mVar6.z()) {
                mVar6.T(function0A);
            } else {
                mVar6.g();
            }
            mVarA = z4.a(mVar6);
            float f118 = fH6;
            z4.b(mVarA, d0VarI8, aVar16.e());
            z4.b(mVarA, i0VarF8, aVar16.g());
            function2B = aVar16.b();
            if (mVarA.z()) {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            } else {
                mVarA.G(Integer.valueOf(iHashCode));
                mVarA.c(Integer.valueOf(iHashCode), function2B);
            }
            z4.b(mVarA, eVarE8, aVar16.f());
            int i216 = i4 << 3;
            int i37 = i4 >> 6;
            n1.m mVar113 = mVar6;
            boolean z113 = z7;
            SwitchColors switchColors11 = switchColorsM263colorsSQMK_m0;
            m259SwitchImplKuetKXA(androidx.compose.foundation.layout.w.a, z, z113, switchColors11, lVarRememberAnchoredDraggableStateFor8.u(), mVar7, fH4, fH5, fH2, mVar113, (i216 & 458752) | (i216 & 112) | 6 | ((i4 >> 3) & 896) | (i37 & 7168) | (3670016 & i37) | (29360128 & i37) | ((i26 << 24) & 234881024));
            mVar3 = mVar113;
            mVar3.i();
            if (w.P()) {
                w.X();
            }
            f10 = fH5;
            z5 = z7;
            switchColors3 = switchColorsM263colorsSQMK_m0;
            f8 = f117;
            eVar3 = eVar12;
            f9 = fH4;
            f12 = fH;
            mVar4 = mVar7;
            f11 = f118;
        } else {
            mVar3 = mVarA2;
            mVar3.n();
            fH2 = f5;
            switchColors3 = switchColors2;
            f8 = f7;
            eVar3 = eVar2;
            z5 = z3;
            f9 = f3;
            f10 = f4;
            f11 = f6;
            f12 = fH;
            mVar4 = mVar;
        }
        w3VarC = mVar3.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.j
                public final Object invoke(Object obj, Object obj2) {
                    return MASwitchTouchTargetKt.MASwitch_Qk2qQNU$lambda$7(z, function1, eVar3, z5, mVar4, switchColors3, f8, f12, f9, f10, fH2, f11, i, i2, i3, (n1.m) obj, ((Integer) obj2).intValue());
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
    public static final Unit MASwitch_Qk2qQNU$lambda$7(boolean z, Function1 function1, androidx.compose.ui.e eVar, boolean z2, m mVar, SwitchColors switchColors, float f, float f2, float f3, float f4, float f5, float f6, int i, int i2, int i3, n1.m mVar2, int i4) {
        m258MASwitchQk2qQNU(z, function1, eVar, z2, mVar, switchColors, f, f2, f3, f4, f5, f6, mVar2, b3.a(i | 1), b3.a(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: SwitchImpl-KuetKXA, reason: not valid java name */
    private static final void m259SwitchImplKuetKXA(final v vVar, final boolean z, final boolean z2, final SwitchColors switchColors, final float f, final f0.k kVar, final float f2, final float f3, final float f4, n1.m mVar, final int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        long jSwitchImpl_KuetKXA$lambda$4;
        n1.m mVarA = mVar.A(-269853113);
        if ((i & 6) == 0) {
            i2 = (mVarA.changed(vVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= mVarA.t(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= mVarA.t(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= mVarA.changed(switchColors) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= mVarA.u(f) ? Http2.INITIAL_MAX_FRAME_SIZE : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= mVarA.changed(kVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= mVarA.u(f2) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= mVarA.u(f3) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= mVarA.u(f4) ? 67108864 : 33554432;
        }
        if (mVarA.e((38347923 & i2) != 38347922, i2 & 1)) {
            if (w.P()) {
                w.Y(-269853113, i2, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.SwitchImpl (MASwitchTouchTarget.kt:218)");
            }
            Object objN = mVarA.N();
            n1.m.a aVar = n1.m.a;
            if (objN == aVar.a()) {
                objN = j4.f();
                mVarA.G(objN);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objN;
            boolean z3 = (458752 & i2) == 131072;
            Object objN2 = mVarA.N();
            if (z3 || objN2 == aVar.a()) {
                objN2 = new MASwitchTouchTargetKt$SwitchImpl$1$1(kVar, snapshotStateList, null);
                mVarA.G(objN2);
            }
            z0.g(kVar, (Function2) objN2, mVarA, (i2 >> 15) & 14);
            float f5 = !snapshotStateList.isEmpty() ? ThumbPressedElevation : ThumbDefaultElevation;
            int i6 = ((i2 >> 6) & 14) | (i2 & 112) | ((i2 >> 3) & 896);
            final v4<androidx.compose.ui.graphics.i0> v4VarTrackColor = switchColors.trackColor(z2, z, mVarA, i6);
            androidx.compose.ui.e.a aVar2 = androidx.compose.ui.e.a;
            b2.e.a aVar3 = b2.e.a;
            int i7 = i2;
            androidx.compose.ui.e eVarF = i3.f(vVar.h(aVar2, aVar3.e()), 0.0f, 1, (Object) null);
            boolean zChanged = mVarA.changed(v4VarTrackColor) | ((i7 & 29360128) == 8388608) | ((i7 & 3670016) == 1048576);
            Object objN3 = mVarA.N();
            if (zChanged || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.d
                    public final Object invoke(Object obj) {
                        return MASwitchTouchTargetKt.SwitchImpl_KuetKXA$lambda$3$0(f3, f2, v4VarTrackColor, (j2.f) obj);
                    }
                };
                mVarA.G(objN3);
            }
            androidx.compose.foundation.w.b(eVarF, (Function1) objN3, mVarA, 0);
            v4<androidx.compose.ui.graphics.i0> v4VarThumbColor = switchColors.thumbColor(z2, z, mVarA, i6);
            k2 k2Var = (k2) mVarA.l(n2.h());
            float fH = x3.h.h(((x3.h) mVarA.l(n2.g())).o() + f5);
            if (!androidx.compose.ui.graphics.i0.s(SwitchImpl_KuetKXA$lambda$4(v4VarThumbColor), z3.a.a(mVarA, z3.b).n()) || k2Var == null) {
                i3 = 0;
                i4 = Http2.INITIAL_MAX_FRAME_SIZE;
                i5 = 1;
                mVarA.s(986421817);
                mVarA.q();
                jSwitchImpl_KuetKXA$lambda$4 = SwitchImpl_KuetKXA$lambda$4(v4VarThumbColor);
            } else {
                mVarA.s(986340814);
                long jSwitchImpl_KuetKXA$lambda$5 = SwitchImpl_KuetKXA$lambda$4(v4VarThumbColor);
                i3 = 0;
                i4 = Http2.INITIAL_MAX_FRAME_SIZE;
                i5 = 1;
                jSwitchImpl_KuetKXA$lambda$4 = k2Var.a(jSwitchImpl_KuetKXA$lambda$5, fH, mVarA, 0);
                mVarA.q();
            }
            androidx.compose.ui.e eVarH = vVar.h(aVar2, aVar3.h());
            int i8 = (i7 & 57344) == i4 ? i5 : i3;
            Object objN4 = mVarA.N();
            if (i8 != 0 || objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.e
                    public final Object invoke(Object obj) {
                        return MASwitchTouchTargetKt.SwitchImpl_KuetKXA$lambda$5$0(f, (x3.d) obj);
                    }
                };
                mVarA.G(objN4);
            }
            l3.a(androidx.compose.foundation.h.c(f2.m.b(i3.m(h1.d(f2.c(eVarH, (Function1) objN4), kVar, g6.h(false, ThumbRippleRadius, 0L, 4, (Object) null)), f4), f5, o0.h.g(), false, 0L, 0L, 24, (Object) null), jSwitchImpl_KuetKXA$lambda$4, o0.h.g()), mVarA, i3);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.f
                public final Object invoke(Object obj, Object obj2) {
                    return MASwitchTouchTargetKt.SwitchImpl_KuetKXA$lambda$6(vVar, z, z2, switchColors, f, kVar, f2, f3, f4, i, (n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final long SwitchImpl_KuetKXA$lambda$2(v4<androidx.compose.ui.graphics.i0> v4Var) {
        return ((androidx.compose.ui.graphics.i0) v4Var.getValue()).A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwitchImpl_KuetKXA$lambda$3$0(float f, float f2, v4 v4Var, j2.f fVar) {
        Intrinsics.checkNotNullParameter(fVar, "$this$Canvas");
        m260drawTrackRPmYEkk(fVar, SwitchImpl_KuetKXA$lambda$2(v4Var), fVar.T1(f), fVar.T1(f2));
        return Unit.INSTANCE;
    }

    private static final long SwitchImpl_KuetKXA$lambda$4(v4<androidx.compose.ui.graphics.i0> v4Var) {
        return ((androidx.compose.ui.graphics.i0) v4Var.getValue()).A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n SwitchImpl_KuetKXA$lambda$5$0(float f, x3.d dVar) {
        Intrinsics.checkNotNullParameter(dVar, "$this$offset");
        return n.c(n.d((((long) MathKt.roundToInt(f)) << 32) | (((long) 0) & 4294967295L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SwitchImpl_KuetKXA$lambda$6(v vVar, boolean z, boolean z2, SwitchColors switchColors, float f, f0.k kVar, float f2, float f3, float f4, int i, n1.m mVar, int i2) {
        m259SwitchImplKuetKXA(vVar, z, z2, switchColors, f, kVar, f2, f3, f4, mVar, b3.a(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: drawTrack-RPmYEkk, reason: not valid java name */
    private static final void m260drawTrackRPmYEkk(j2.f fVar, long j, float f, float f2) {
        float f3 = f2 / 2;
        j2.f.g2(fVar, j, h2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f3) << 32)), h2.e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(f - f3) << 32)), f2, z1.a.b(), (l1) null, 0.0f, (j0) null, 0, 480, (Object) null);
    }

    @NotNull
    public static final w2<Boolean> getLocalMinimumTouchTargetEnforcement() {
        return LocalMinimumTouchTargetEnforcement;
    }

    public static /* synthetic */ void getLocalMinimumTouchTargetEnforcement$annotations() {
    }

    @NotNull
    public static final androidx.compose.ui.e minimumTouchTargetSize(@NotNull androidx.compose.ui.e eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        return androidx.compose.ui.c.b(eVar, w1.b() ? new Function1<y1, Unit>() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitchTouchTargetKt$minimumTouchTargetSize$$inlined$debugInspectorInfo$1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((y1) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(y1 y1Var) {
                y1Var.d("minimumTouchTargetSize");
                y1Var.b().a("README", "Adds outer padding to measure at least 48.dp (default) in size to disambiguate touch interactions if the element would measure smaller");
            }
        } : w1.a(), new Function3() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.a
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return MASwitchTouchTargetKt.minimumTouchTargetSize$lambda$1((androidx.compose.ui.e) obj, (n1.m) obj2, ((Integer) obj3).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.e minimumTouchTargetSize$lambda$1(androidx.compose.ui.e eVar, n1.m mVar, int i) {
        MinimumTouchTargetModifier minimumTouchTargetModifier;
        Intrinsics.checkNotNullParameter(eVar, "$this$composed");
        mVar.s(-1831410662);
        if (w.P()) {
            w.Y(-1831410662, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.minimumTouchTargetSize.<anonymous> (MASwitchTouchTarget.kt:450)");
        }
        if (((Boolean) mVar.l(LocalMinimumTouchTargetEnforcement)).booleanValue()) {
            mVar.s(-585410908);
            minimumTouchTargetModifier = new MinimumTouchTargetModifier(((j3) mVar.l(g1.s())).h(), null);
            mVar.q();
        } else {
            mVar.s(-585215856);
            mVar.q();
            minimumTouchTargetModifier = androidx.compose.ui.e.a;
        }
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return minimumTouchTargetModifier;
    }

    @NotNull
    public static final <T> d0.l<T> rememberAnchoredDraggableStateFor(@NotNull final T t, @NotNull final Function1<? super T, Unit> function1, @NotNull q0<T> q0Var, @Nullable n1.m mVar, int i) {
        Intrinsics.checkNotNullParameter(t, "value");
        Intrinsics.checkNotNullParameter(function1, "onValueChange");
        Intrinsics.checkNotNullParameter(q0Var, "anchors");
        if (w.P()) {
            w.Y(-816242301, i, -1, "com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.rememberAnchoredDraggableStateFor (MASwitchTouchTarget.kt:415)");
        }
        Object objN = mVar.N();
        n1.m.a aVar = n1.m.a;
        if (objN == aVar.a()) {
            objN = new d0.l(t, q0Var);
            mVar.G(objN);
        }
        final d0.l<T> lVar = (d0.l) objN;
        Object objN2 = mVar.N();
        if (objN2 == aVar.a()) {
            objN2 = j4.i(Boolean.FALSE, (i4) null, 2, (Object) null);
            mVar.G(objN2);
        }
        final b2 b2Var = (b2) objN2;
        Object value = b2Var.getValue();
        int i2 = (i & 14) ^ 6;
        boolean z = (i2 > 4 && mVar.P(t)) || (i & 6) == 4;
        Object objN3 = mVar.N();
        if (z || objN3 == aVar.a()) {
            objN3 = new MASwitchTouchTargetKt$rememberAnchoredDraggableStateFor$1$1(t, lVar, null);
            mVar.G(objN3);
        }
        int i3 = i & 8;
        z0.f(t, value, (Function2) objN3, mVar, i & 14);
        Object objQ = lVar.q();
        boolean z2 = ((i2 > 4 && mVar.P(t)) || (i & 6) == 4) | ((((i & 112) ^ 48) > 32 && mVar.changed(function1)) || (i & 48) == 32);
        Object objN4 = mVar.N();
        if (z2 || objN4 == aVar.a()) {
            objN4 = new Function1() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.b
                public final Object invoke(Object obj) {
                    return MASwitchTouchTargetKt.rememberAnchoredDraggableStateFor$lambda$3$0(t, lVar, function1, b2Var, (w0) obj);
                }
            };
            mVar.G(objN4);
        }
        z0.c(objQ, (Function1) objN4, mVar, i3);
        if (w.P()) {
            w.X();
        }
        return lVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v0 rememberAnchoredDraggableStateFor$lambda$3$0(Object obj, d0.l lVar, Function1 function1, b2 b2Var, w0 w0Var) {
        Intrinsics.checkNotNullParameter(w0Var, "$this$DisposableEffect");
        if (!Intrinsics.areEqual(obj, lVar.q())) {
            function1.invoke(lVar.q());
            b2Var.setValue(Boolean.valueOf(!((Boolean) b2Var.getValue()).booleanValue()));
        }
        return new v0() { // from class: com.disney.wdpro.ma.jetpack.compose.composable.ma_switch.MASwitchTouchTargetKt$rememberAnchoredDraggableStateFor$lambda$3$0$$inlined$onDispose$1
            public void dispose() {
            }
        };
    }
}
