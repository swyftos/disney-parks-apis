package p005g1;

import androidx.collection.p;
import androidx.collection.q;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.b3;
import androidx.compose.foundation.layout.e3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.j3;
import androidx.compose.foundation.layout.o2;
import androidx.compose.foundation.q0;
import androidx.compose.material3.ClockDialModifier;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.x;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import com.baidu.location.LocationConst;
import e2.l;
import g2.c;
import g3.TextStyle;
import h1.a2;
import h1.b2;
import j1.a0;
import j1.u0;
import j1.v0;
import java.util.ArrayList;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z0;
import p004d3.f0;
import p004d3.u;
import p008k1.b0;
import p008k1.d3;
import p008k1.h2;
import p008k1.k2;
import p008k1.n3;
import p008k1.o1;
import p008k1.q3;
import p010y.j;
import r3.LineHeightStyle;
import u1.z;
import u2.c0;
import u2.d0;
import u2.e0;
import u2.r;
import u3.n;
import u3.s;
import u3.t;
import w2.z1;
import z.k;
import z.k1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a3\u0010\u0018\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001aJ\u0010\u001e\u001a\u00020\b*\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\u001f\u001a3\u0010 \u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u001a2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000eH\u0001¢\u0006\u0004\b \u0010!\u001a3\u0010\"\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u001a2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\"\u0010!\u001a\u001f\u0010#\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b%\u0010$\u001a\u001f\u0010&\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b&\u0010$\u001a'\u0010'\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b'\u0010(\u001a'\u0010)\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b)\u0010(\u001a?\u0010/\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0003¢\u0006\u0004\b/\u00100\u001aN\u00109\u001a\u00020\b2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020,2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\b032\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u00108\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\b05¢\u0006\u0002\b7H\u0003¢\u0006\u0004\b9\u0010:\u001a\u0017\u0010;\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b;\u0010<\u001a7\u0010@\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b@\u0010A\u001a/\u0010B\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000eH\u0001¢\u0006\u0004\bB\u0010C\u001a#\u0010D\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bD\u0010E\u001a/\u0010F\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000eH\u0003¢\u0006\u0004\bF\u0010G\u001a1\u0010I\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010H\u001a\u00020\u00122\f\u00108\u001a\b\u0012\u0004\u0012\u00020\b03H\u0003¢\u0006\u0004\bI\u0010J\u001a'\u0010M\u001a\u00020L2\u0006\u0010?\u001a\u00020>2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000bH\u0001¢\u0006\u0004\bM\u0010N\u001a/\u0010S\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u000bH\u0002¢\u0006\u0004\bS\u0010T\u001a\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bU\u0010V\"\u0014\u0010X\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010I\"\u0014\u0010Z\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010I\"\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010I\"\u0014\u0010_\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010I\"\u0014\u0010a\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010I\"\u0014\u0010c\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010I\"\u0014\u0010e\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010I\"\u0014\u0010g\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010I\"\u0014\u0010i\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010I\"\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010l\"\u0014\u0010o\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010l\"\u0014\u0010q\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010l\"\u0014\u0010s\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010I\"\u0014\u0010u\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010I\"\u0014\u0010w\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010I\"\u0014\u0010y\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010I\"\u001a\u0010}\u001a\u00020[8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010I\u001a\u0004\b{\u0010|\"\u0016\u0010\u0080\u0001\u001a\u00020\u000e*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b~\u0010\u007f\"\u001b\u0010\u0083\u0001\u001a\u00020\u000b*\u00020\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u001c\u0010\u0087\u0001\u001a\u00030\u0084\u0001*\u00020\u001a8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u001f\u0010\u008c\u0001\u001a\u00020\u00068AX\u0080\u0004¢\u0006\u0010\u0012\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001¨\u0006\u0096\u0001²\u0006\r\u0010\u008d\u0001\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u008f\u0001\u001a\u00030\u008e\u00018\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0090\u0001\u001a\u00030\u008e\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0017\u001a\u00030\u0091\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0092\u0001\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0094\u0001\u001a\u00030\u0093\u00018\n@\nX\u008a\u008e\u0002²\u0006\r\u0010\u0095\u0001\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, d2 = {"Lg1/ug;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Landroidx/compose/ui/Modifier;", "modifier", "Lg1/cf;", "colors", "Lg1/sg;", "layoutType", "", "o0", "(Lg1/ug;Landroidx/compose/ui/Modifier;Lg1/cf;ILandroidx/compose/runtime/Composer;II)V", "", "initialHour", "initialMinute", "", "is24Hour", "k1", "(IIZLandroidx/compose/runtime/Composer;II)Lg1/ug;", "", "x", "y", "maxDist", "Lu3/n;", "center", "h1", "(Lg1/ug;FFFJ)V", "Lg1/i;", "autoSwitchToMinute", "Lz/k;", "animationSpec", "j1", "(Lg1/i;FFFZJLz/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C0", "(Lg1/i;Landroidx/compose/ui/Modifier;Lg1/cf;ZLandroidx/compose/runtime/Composer;II)V", "g0", "c0", "(Lg1/ug;Lg1/cf;Landroidx/compose/runtime/Composer;I)V", "y0", "H", "e0", "(Landroidx/compose/ui/Modifier;Lg1/ug;Lg1/cf;Landroidx/compose/runtime/Composer;I)V", "A0", "Lu2/d0;", "measurePolicy", "Landroidx/compose/ui/graphics/x1;", "startShape", "endShape", "j0", "(Landroidx/compose/ui/Modifier;Lg1/ug;Lg1/cf;Lu2/d0;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/x1;Landroidx/compose/runtime/Composer;I)V", "checked", "shape", "Lkotlin/Function0;", "onClick", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/e3;", "Lkotlin/ExtensionFunctionType;", "content", "v0", "(ZLandroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Lg1/cf;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;I)V", "Z", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;I)V", "value", "Lg1/tg;", "selection", "r0", "(Landroidx/compose/ui/Modifier;ILg1/ug;ILg1/cf;Landroidx/compose/runtime/Composer;I)V", "J", "(Landroidx/compose/ui/Modifier;Lg1/i;Lg1/cf;ZLandroidx/compose/runtime/Composer;I)V", "a1", "(Landroidx/compose/ui/Modifier;Lg1/i;Lg1/cf;)Landroidx/compose/ui/Modifier;", "L", "(Landroidx/compose/ui/Modifier;Lg1/i;IZLandroidx/compose/runtime/Composer;I)V", "radiusToSizeRatio", "F", "(Landroidx/compose/ui/Modifier;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "number", "", "i1", "(IZILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "x1", "y1", "x2", "y2", "Z0", "(FFII)F", "Y0", "(FF)F", "a", "OuterCircleToSizeRatio", "b", "InnerCircleToSizeRatio", "Lu3/h;", "c", "ClockDisplayBottomMargin", "d", "ClockFaceBottomMargin", "e", "DisplaySeparatorWidth", "f", "SupportLabelTop", "g", "TimeInputBottomPadding", "h", "MaxDistance", "i", "MinimumInteractiveSize", "Landroidx/collection/p;", "j", "Landroidx/collection/p;", "Minutes", "k", "Hours", "l", "ExtraHours", "m", "PeriodToggleMargin", "n", "TimePickerMaxHeight", "o", "TimePickerMidHeight", "p", "ClockDialMidContainerSize", "q", "c1", "()F", "ClockDialMinContainerSize", "g1", "(Lg1/ug;)Z", "isPm", "e1", "(Lg1/ug;)I", "hourForDisplay", "Lu3/j;", "f1", "(Lg1/i;)J", "selectorPos", "d1", "(Landroidx/compose/runtime/Composer;I)I", "getDefaultTimePickerLayoutType$annotations", "()V", "defaultTimePickerLayoutType", "a11yServicesEnabled", "Ll3/t0;", "hourValue", "minuteValue", "Le2/e;", "parentCenter", "Le2/g;", "boundsInParent", "selected", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 13 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 15 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 16 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 17 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 18 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 19 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 20 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,2144:1\n1282#2,6:2145\n1282#2,6:2151\n1282#2,6:2157\n1282#2,6:2163\n1282#2,6:2194\n1282#2,6:2241\n1282#2,6:2288\n1282#2,6:2294\n1282#2,6:2300\n1282#2,6:2306\n1282#2,6:2560\n1282#2,6:2566\n1282#2,6:2573\n1282#2,6:2606\n1282#2,6:2612\n1282#2,6:2621\n1282#2,6:2629\n1282#2,6:2677\n1282#2,6:2683\n1282#2,6:2691\n1282#2,6:2697\n1282#2,6:2703\n1282#2,3:2716\n1285#2,3:2720\n1282#2,6:2723\n1282#2,6:2729\n1282#2,6:2735\n1282#2,6:2777\n1282#2,6:2787\n1282#2,6:2793\n1282#2,6:2875\n1282#2,6:2886\n1282#2,6:2898\n1282#2,6:2904\n63#3:2169\n58#3,9:2170\n66#3:2179\n66#3:2180\n52#3:2181\n49#3:2183\n66#3:2184\n60#3:2185\n49#3:2186\n66#3:2187\n60#3:2188\n49#3:2189\n63#3:2974\n63#3:2976\n113#4:2182\n188#4:2190\n113#4:2627\n113#4:2973\n113#4:2975\n113#4:2977\n113#4:2978\n113#4:2979\n113#4:2980\n113#4:2981\n113#4:2982\n113#4:2983\n113#4:2991\n113#4:2992\n113#4:2993\n113#4:2994\n113#4:2995\n53#5,3:2191\n53#5,3:2952\n53#5,3:2956\n53#5,3:2969\n87#6:2200\n84#6,9:2201\n94#6:2240\n87#6:2394\n83#6,10:2395\n94#6:2476\n87#6:2799\n84#6,9:2800\n94#6:2897\n79#7,6:2210\n86#7,3:2225\n89#7,2:2234\n93#7:2239\n79#7,6:2257\n86#7,3:2272\n89#7,2:2281\n93#7:2286\n79#7,6:2322\n86#7,3:2337\n89#7,2:2346\n79#7,6:2359\n86#7,3:2374\n89#7,2:2383\n93#7:2388\n93#7:2392\n79#7,6:2405\n86#7,3:2420\n89#7,2:2429\n79#7,6:2442\n86#7,3:2457\n89#7,2:2466\n93#7:2471\n93#7:2475\n79#7,6:2488\n86#7,3:2503\n89#7,2:2512\n79#7,6:2525\n86#7,3:2540\n89#7,2:2549\n93#7:2554\n93#7:2558\n79#7,6:2579\n86#7,3:2594\n89#7,2:2603\n93#7:2620\n79#7,6:2644\n86#7,3:2659\n89#7,2:2668\n93#7:2673\n79#7,6:2750\n86#7,3:2765\n89#7,2:2774\n93#7:2785\n79#7,6:2809\n86#7,3:2824\n89#7,2:2833\n79#7,6:2848\n86#7,3:2863\n89#7,2:2872\n93#7:2884\n93#7:2896\n79#7,6:2910\n86#7,3:2925\n89#7,2:2934\n93#7:2939\n347#8,9:2216\n356#8,3:2236\n347#8,9:2263\n356#8,3:2283\n347#8,9:2328\n356#8:2348\n347#8,9:2365\n356#8,3:2385\n357#8,2:2390\n347#8,9:2411\n356#8:2431\n347#8,9:2448\n356#8,3:2468\n357#8,2:2473\n347#8,9:2494\n356#8:2514\n347#8,9:2531\n356#8,3:2551\n357#8,2:2556\n347#8,9:2585\n356#8:2605\n357#8,2:2618\n347#8,9:2650\n356#8,3:2670\n347#8,9:2756\n356#8:2776\n357#8,2:2783\n347#8,9:2815\n356#8:2835\n347#8,9:2854\n356#8:2874\n357#8,2:2882\n357#8,2:2894\n347#8,9:2916\n356#8,3:2936\n4206#9,6:2228\n4206#9,6:2275\n4206#9,6:2340\n4206#9,6:2377\n4206#9,6:2423\n4206#9,6:2460\n4206#9,6:2506\n4206#9,6:2543\n4206#9,6:2597\n4206#9,6:2662\n4206#9,6:2768\n4206#9,6:2827\n4206#9,6:2866\n4206#9,6:2928\n99#10:2247\n96#10,9:2248\n106#10:2287\n99#10:2312\n96#10,9:2313\n106#10:2393\n99#10:2477\n95#10,10:2478\n106#10:2559\n70#11:2349\n67#11,9:2350\n77#11:2389\n70#11:2432\n67#11,9:2433\n77#11:2472\n70#11:2515\n67#11,9:2516\n77#11:2555\n70#11:2635\n68#11,8:2636\n77#11:2674\n70#11:2741\n68#11,8:2742\n77#11:2786\n70#11:2838\n67#11,9:2839\n77#11:2885\n210#12:2572\n216#12:2675\n213#12:2676\n237#12:2836\n234#12:2837\n228#12:2892\n231#12:2893\n222#12:2940\n225#12:2941\n219#12:2942\n75#13:2628\n75#13:2689\n75#13:2881\n1#14:2690\n607#15:2709\n604#15,6:2710\n605#16:2719\n110#17:2943\n85#18:2944\n85#18:2945\n117#18,2:2946\n85#18:2948\n117#18,2:2949\n85#18:2959\n117#18,2:2960\n85#18:2962\n117#18,2:2963\n85#18:2965\n117#18,2:2966\n85#18:2972\n30#19:2951\n30#19:2955\n30#19:2968\n65#20:2984\n237#20,6:2985\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt\n*L\n227#1:2145,6\n229#1:2151,6\n231#1:2157,6\n590#1:2163,6\n960#1:2194,6\n983#1:2241,6\n1003#1:2288,6\n1006#1:2294,6\n1008#1:2300,6\n1010#1:2306,6\n1208#1:2560,6\n1254#1:2566,6\n1311#1:2573,6\n1322#1:2606,6\n1340#1:2612,6\n1366#1:2621,6\n1391#1:2629,6\n1419#1:2677,6\n1423#1:2683,6\n1732#1:2691,6\n1733#1:2697,6\n1734#1:2703,6\n1735#1:2716,3\n1735#1:2720,3\n1745#1:2723,6\n1758#1:2729,6\n1766#1:2735,6\n1785#1:2777,6\n1868#1:2787,6\n1869#1:2793,6\n1909#1:2875,6\n1949#1:2886,6\n1963#1:2898,6\n1980#1:2904,6\n933#1:2169\n934#1:2170,9\n937#1:2179\n939#1:2180\n941#1:2181\n944#1:2183\n945#1:2184\n945#1:2185\n945#1:2186\n946#1:2187\n946#1:2188\n946#1:2189\n2066#1:2974\n2067#1:2976\n942#1:2182\n948#1:2190\n1367#1:2627\n2066#1:2973\n2067#1:2975\n2068#1:2977\n2069#1:2978\n2070#1:2979\n2072#1:2980\n2073#1:2981\n2074#1:2982\n2075#1:2983\n2080#1:2991\n2082#1:2992\n2083#1:2993\n2084#1:2994\n2085#1:2995\n948#1:2191,3\n1662#1:2952,3\n1691#1:2956,3\n1748#1:2969,3\n959#1:2200\n959#1:2201,9\n959#1:2240\n1135#1:2394\n1135#1:2395,10\n1135#1:2476\n1877#1:2799\n1877#1:2800,9\n1877#1:2897\n959#1:2210,6\n959#1:2225,3\n959#1:2234,2\n959#1:2239\n982#1:2257,6\n982#1:2272,3\n982#1:2281,2\n982#1:2286\n1018#1:2322,6\n1018#1:2337,3\n1018#1:2346,2\n1121#1:2359,6\n1121#1:2374,3\n1121#1:2383,2\n1121#1:2388\n1018#1:2392\n1135#1:2405,6\n1135#1:2420,3\n1135#1:2429,2\n1138#1:2442,6\n1138#1:2457,3\n1138#1:2466,2\n1138#1:2471\n1135#1:2475\n1155#1:2488,6\n1155#1:2503,3\n1155#1:2512,2\n1158#1:2525,6\n1158#1:2540,3\n1158#1:2549,2\n1158#1:2554\n1155#1:2558\n1308#1:2579,6\n1308#1:2594,3\n1308#1:2603,2\n1308#1:2620\n1391#1:2644,6\n1391#1:2659,3\n1391#1:2668,2\n1391#1:2673\n1754#1:2750,6\n1754#1:2765,3\n1754#1:2774,2\n1754#1:2785\n1877#1:2809,6\n1877#1:2824,3\n1877#1:2833,2\n1902#1:2848,6\n1902#1:2863,3\n1902#1:2872,2\n1902#1:2884\n1877#1:2896\n1980#1:2910,6\n1980#1:2925,3\n1980#1:2934,2\n1980#1:2939\n959#1:2216,9\n959#1:2236,3\n982#1:2263,9\n982#1:2283,3\n1018#1:2328,9\n1018#1:2348\n1121#1:2365,9\n1121#1:2385,3\n1018#1:2390,2\n1135#1:2411,9\n1135#1:2431\n1138#1:2448,9\n1138#1:2468,3\n1135#1:2473,2\n1155#1:2494,9\n1155#1:2514\n1158#1:2531,9\n1158#1:2551,3\n1155#1:2556,2\n1308#1:2585,9\n1308#1:2605\n1308#1:2618,2\n1391#1:2650,9\n1391#1:2670,3\n1754#1:2756,9\n1754#1:2776\n1754#1:2783,2\n1877#1:2815,9\n1877#1:2835\n1902#1:2854,9\n1902#1:2874\n1902#1:2882,2\n1877#1:2894,2\n1980#1:2916,9\n1980#1:2936,3\n959#1:2228,6\n982#1:2275,6\n1018#1:2340,6\n1121#1:2377,6\n1135#1:2423,6\n1138#1:2460,6\n1155#1:2506,6\n1158#1:2543,6\n1308#1:2597,6\n1391#1:2662,6\n1754#1:2768,6\n1877#1:2827,6\n1902#1:2866,6\n1980#1:2928,6\n982#1:2247\n982#1:2248,9\n982#1:2287\n1018#1:2312\n1018#1:2313,9\n1018#1:2393\n1155#1:2477\n1155#1:2478,10\n1155#1:2559\n1121#1:2349\n1121#1:2350,9\n1121#1:2389\n1138#1:2432\n1138#1:2433,9\n1138#1:2472\n1158#1:2515\n1158#1:2516,9\n1158#1:2555\n1391#1:2635\n1391#1:2636,8\n1391#1:2674\n1754#1:2741\n1754#1:2742,8\n1754#1:2786\n1902#1:2838\n1902#1:2839,9\n1902#1:2885\n1307#1:2572\n1409#1:2675\n1411#1:2676\n1896#1:2836\n1898#1:2837\n1953#1:2892\n1955#1:2893\n2023#1:2940\n2025#1:2941\n2027#1:2942\n1382#1:2628\n1730#1:2689\n1913#1:2881\n1735#1:2709\n1735#1:2710,6\n1735#1:2719\n2096#1:2943\n226#1:2944\n1003#1:2945\n1003#1:2946,2\n1006#1:2948\n1006#1:2949,2\n1732#1:2959\n1732#1:2960,2\n1733#1:2962\n1733#1:2963,2\n1734#1:2965\n1734#1:2966,2\n1745#1:2972\n1662#1:2951\n1691#1:2955\n1748#1:2968\n2079#1:2984\n2079#1:2985,6\n*E\n"})
public final class lg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f13949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f13950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f13951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f13952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f13953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f13954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f13955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f13956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f13957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final p f13958j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final p f13959k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final p f13960l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f13961m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f13962n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f13963o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f13964p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f13965q;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n230#2,3:2145\n34#2,6:2148\n233#2:2154\n150#2,3:2155\n34#2,6:2158\n153#2:2164\n117#2,2:2165\n34#2,6:2167\n119#2:2173\n117#2,2:2174\n34#2,6:2176\n119#2:2182\n70#2,6:2183\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n*L\n1985#1:2145,3\n1985#1:2148,6\n1985#1:2154\n1988#1:2155,3\n1988#1:2158,6\n1988#1:2164\n1989#1:2165,2\n1989#1:2167,6\n1989#1:2173\n1990#1:2174,2\n1990#1:2176,6\n1990#1:2182\n1998#1:2183,6\n*E\n"})
    static final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f13966a;

        a(float f6) {
            this.f13966a = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(v vVar, List list, v vVar2, long j6, float f6, float f7, v.a aVar) {
            if (vVar != null) {
                v.a.J(aVar, vVar, 0, 0, 0.0f, 4, null);
            }
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                v vVar3 = (v) list.get(i6);
                double d7 = f6;
                double d8 = ((double) (i6 * f7)) - 1.5707963267948966d;
                v.a.J(aVar, vVar3, MathKt.roundToInt((Math.cos(d8) * d7) + ((double) ((u3.b.l(j6) / 2) - (vVar3.getWidth() / 2)))), MathKt.roundToInt((d7 * Math.sin(d8)) + ((double) ((u3.b.k(j6) / 2) - (vVar3.getHeight() / 2)))), 0.0f, 4, null);
            }
            if (vVar2 != null) {
                v.a.J(aVar, vVar2, (u3.b.n(j6) - vVar2.getWidth()) / 2, (u3.b.m(j6) - vVar2.getHeight()) / 2, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        @Override // u2.d0
        public final e0 e(m mVar, List<? extends c0> list, final long j6) {
            c0 c0Var;
            c0 c0Var2;
            final float fK = u3.b.k(j6) * this.f13966a;
            int i6 = 0;
            long jD = u3.b.d(j6, 0, 0, 0, 0, 10, null);
            ArrayList arrayList = new ArrayList(list.size());
            List<? extends c0> list2 = list;
            int size = list2.size();
            for (int i7 = 0; i7 < size; i7++) {
                c0 c0Var3 = list.get(i7);
                c0 c0Var4 = c0Var3;
                if (androidx.compose.ui.layout.i.a(c0Var4) != s7.Selector && androidx.compose.ui.layout.i.a(c0Var4) != s7.InnerCircle) {
                    arrayList.add(c0Var3);
                }
            }
            final ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i8 = 0; i8 < size2; i8++) {
                arrayList2.add(((c0) arrayList.get(i8)).n0(jD));
            }
            int size3 = list2.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size3) {
                    c0Var = null;
                    break;
                }
                c0Var = list.get(i9);
                if (androidx.compose.ui.layout.i.a(c0Var) == s7.Selector) {
                    break;
                }
                i9++;
            }
            c0 c0Var5 = c0Var;
            int size4 = list2.size();
            while (true) {
                if (i6 >= size4) {
                    c0Var2 = null;
                    break;
                }
                c0Var2 = list.get(i6);
                if (androidx.compose.ui.layout.i.a(c0Var2) == s7.InnerCircle) {
                    break;
                }
                i6++;
            }
            c0 c0Var6 = c0Var2;
            final float size5 = 6.2831855f / arrayList2.size();
            v vVarN0 = c0Var5 != null ? c0Var5.n0(jD) : null;
            final v vVarN1 = c0Var6 != null ? c0Var6.n0(jD) : null;
            final v vVar = vVarN0;
            return m.q1(mVar, u3.b.n(j6), u3.b.m(j6), null, new Function1() { // from class: g1.kg
                public final Object invoke(Object obj) {
                    return lg.a.d(vVar, arrayList2, vVarN1, j6, fK, size5, (v.a) obj);
                }
            }, 4, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2144:1\n99#2:2145\n95#2,10:2146\n106#2:2186\n79#3,6:2156\n86#3,3:2171\n89#3,2:2180\n93#3:2185\n347#4,9:2162\n356#4,3:2182\n4206#5,6:2174\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n*L\n1180#1:2145\n1180#1:2146,10\n1180#1:2186\n1180#1:2156,6\n1180#1:2171,3\n1180#1:2180,2\n1180#1:2185\n1180#1:2162,9\n1180#1:2182,3\n1180#1:2174,6\n*E\n"})
    static final class b implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ug f13967a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ cf f13968b;

        b(ug ugVar, cf cfVar) {
            this.f13967a = ugVar;
            this.f13968b = cfVar;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-477913269, i6, -1, "androidx.compose.material3.ClockDisplayNumbers.<anonymous> (TimePicker.kt:1179)");
            }
            ug ugVar = this.f13967a;
            cf cfVar = this.f13968b;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.f3440a.j(), y1.e.INSTANCE.l(), composer, 0);
            int iA = p008k1.g.a(composer, 0);
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarB, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            f3 f3Var = f3.f3382a;
            v0 v0Var = v0.f18219a;
            Modifier modifierT = g3.t(companion, v0Var.w(), v0Var.u());
            int iE1 = lg.e1(ugVar);
            tg.Companion companion3 = tg.INSTANCE;
            lg.r0(modifierT, iE1, ugVar, companion3.a(), cfVar, composer, 3078);
            lg.Z(g3.t(companion, lg.f13953e, v0Var.s()), composer, 6);
            lg.r0(g3.t(companion, v0Var.w(), v0Var.u()), ugVar.f(), ugVar, companion3.b(), cfVar, composer, 3078);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n1282#2,6:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n*L\n1611#1:2145,6\n*E\n"})
    static final class c implements Function3<p, Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ cf f13969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p005g1.i f13970b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f13971c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<Composer, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ cf f13972a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p f13973b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p005g1.i f13974c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f13975d;

            /* JADX INFO: renamed from: g1.lg$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n*L\n1617#1:2145\n1625#1:2146,6\n*E\n"})
            static final class C0191a implements Function2<Composer, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p f13976a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ p005g1.i f13977b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ boolean f13978c;

                /* JADX INFO: renamed from: g1.lg$c$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n*L\n1640#1:2145\n1644#1:2146,6\n*E\n"})
                static final class C0192a implements Function2<Composer, Integer, Unit> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ p005g1.i f13979a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ boolean f13980b;

                    C0192a(p005g1.i iVar, boolean z6) {
                        this.f13979a = iVar;
                        this.f13980b = z6;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit c(int i6, f0 f0Var) {
                        p004d3.d0.C0(f0Var, 12 + i6);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void b(Composer composer, int i6) throws NoWhenBranchMatchedException {
                        if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                            composer.r();
                            return;
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(-1385767514, i6, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1639)");
                        }
                        int i7 = lg.f13960l._size;
                        p005g1.i iVar = this.f13979a;
                        boolean z6 = this.f13980b;
                        for (final int i8 = 0; i8 < i7; i8++) {
                            int iE = lg.f13960l.e(i8);
                            Modifier.Companion companion = Modifier.INSTANCE;
                            boolean z7 = composer.z(i8);
                            Object objO = composer.O();
                            if (z7 || objO == Composer.INSTANCE.a()) {
                                objO = new Function1() { // from class: g1.og
                                    public final Object invoke(Object obj) {
                                        return lg.c.a.C0191a.C0192a.c(i8, (f0) obj);
                                    }
                                };
                                composer.I(objO);
                            }
                            lg.L(u.f(companion, false, (Function1) objO, 1, null), iVar, iE, z6, composer, 0);
                        }
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
                        b((Composer) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }
                }

                C0191a(p pVar, p005g1.i iVar, boolean z6) {
                    this.f13976a = pVar;
                    this.f13977b = iVar;
                    this.f13978c = z6;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit c(int i6, f0 f0Var) {
                    p004d3.d0.C0(f0Var, i6 + 1.0f);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void b(Composer composer, int i6) throws NoWhenBranchMatchedException {
                    if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                        composer.r();
                        return;
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-596940007, i6, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1616)");
                    }
                    composer.v(1866272144);
                    p pVar = this.f13976a;
                    int i7 = pVar._size;
                    p005g1.i iVar = this.f13977b;
                    boolean z6 = this.f13978c;
                    for (final int i8 = 0; i8 < i7; i8++) {
                        int iE = (!iVar.getIs24hour() || tg.f(iVar.c(), tg.INSTANCE.b())) ? pVar.e(i8) : pVar.e(i8) % 12;
                        Modifier.Companion companion = Modifier.INSTANCE;
                        boolean z7 = composer.z(i8);
                        Object objO = composer.O();
                        if (z7 || objO == Composer.INSTANCE.a()) {
                            objO = new Function1() { // from class: g1.ng
                                public final Object invoke(Object obj) {
                                    return lg.c.a.C0191a.c(i8, (f0) obj);
                                }
                            };
                            composer.I(objO);
                        }
                        lg.L(u.f(companion, false, (Function1) objO, 1, null), iVar, iE, z6, composer, 0);
                    }
                    composer.t();
                    if (tg.f(this.f13977b.c(), tg.INSTANCE.a()) && this.f13977b.getIs24hour()) {
                        composer.v(2020585964);
                        lg.F(androidx.compose.foundation.h.c(g3.r(androidx.compose.ui.layout.i.b(Modifier.INSTANCE, s7.InnerCircle), v0.f18219a.b()), i0.INSTANCE.h(), n0.h.g()), lg.f13950b, s1.v.e(-1385767514, true, new C0192a(this.f13977b, this.f13978c), composer, 54), composer, 432, 0);
                        composer.t();
                    } else {
                        composer.v(2021505641);
                        composer.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
                    b((Composer) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            a(cf cfVar, p pVar, p005g1.i iVar, boolean z6) {
                this.f13972a = cfVar;
                this.f13973b = pVar;
                this.f13974c = iVar;
                this.f13975d = z6;
            }

            public final void a(Composer composer, int i6) {
                if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                    composer.r();
                    return;
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-99063847, i6, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous> (TimePicker.kt:1613)");
                }
                b0.c(n2.a().d(i0.l(this.f13972a.a(false))), s1.v.e(-596940007, true, new C0191a(this.f13973b, this.f13974c, this.f13975d), composer, 54), composer, h2.f19058i | 48);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((Composer) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        c(cf cfVar, p005g1.i iVar, boolean z6) {
            this.f13969a = cfVar;
            this.f13970b = iVar;
            this.f13971c = z6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(f0 f0Var) {
            p004d3.d0.Y(f0Var);
            return Unit.INSTANCE;
        }

        public final void b(p pVar, Composer composer, int i6) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(747010833, i6, -1, "androidx.compose.material3.ClockFace.<anonymous> (TimePicker.kt:1609)");
            }
            Modifier modifierR = g3.r(Modifier.INSTANCE, v0.f18219a.b());
            Object objO = composer.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.mg
                    public final Object invoke(Object obj) {
                        return lg.c.c((f0) obj);
                    }
                };
                composer.I(objO);
            }
            lg.F(u.f(modifierR, false, (Function1) objO, 1, null), lg.f13949a, s1.v.e(-99063847, true, new a(this.f13969a, pVar, this.f13970b, this.f13971c), composer, 54), composer, 432, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            b((p) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt$ClockText$2$1$1$1", f = "TimePicker.kt", i = {}, l = {1769}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockText$2$1$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockText$2$1$1$1\n*L\n1770#1:2145\n1771#1:2148\n1770#1:2146\n1771#1:2149\n1770#1:2147\n1771#1:2150\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f13981j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ p005g1.i f13982k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ float f13983l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ boolean f13984m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ o1<e2.e> f13985n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ o1<n> f13986o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(p005g1.i iVar, float f6, boolean z6, o1<e2.e> o1Var, o1<n> o1Var2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f13982k = iVar;
            this.f13983l = f6;
            this.f13984m = z6;
            this.f13985n = o1Var;
            this.f13986o = o1Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f13982k, this.f13983l, this.f13984m, this.f13985n, this.f13986o, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f13981j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p005g1.i iVar = this.f13982k;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (lg.M(this.f13985n) >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (lg.M(this.f13985n) & 4294967295L));
                float f6 = this.f13983l;
                boolean z6 = this.f13984m;
                long jO = lg.O(this.f13986o);
                k1 k1Var = new k1(0, 1, null);
                this.f13981j = 1;
                if (lg.j1(iVar, fIntBitsToFloat, fIntBitsToFloat2, f6, z6, jO, k1Var, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i6 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n563#2,2:2145\n34#2,6:2147\n565#2:2153\n230#2,3:2154\n34#2,6:2157\n233#2:2163\n150#2,3:2164\n34#2,6:2167\n153#2:2173\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$HorizontalPeriodToggle$measurePolicy$1$1\n*L\n1210#1:2145,2\n1210#1:2147,6\n1210#1:2153\n1221#1:2154,3\n1221#1:2157,6\n1221#1:2163\n1222#1:2164,3\n1222#1:2167,6\n1222#1:2173\n*E\n"})
    static final class e implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f13987a = new e();

        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(List list, v vVar, v.a aVar) {
            v.a.J(aVar, (v) list.get(0), 0, 0, 0.0f, 4, null);
            v.a.J(aVar, (v) list.get(1), ((v) list.get(0)).getWidth(), 0, 0.0f, 4, null);
            v.a.J(aVar, vVar, ((v) list.get(0)).getWidth() - (vVar.getWidth() / 2), 0, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // u2.d0
        public final e0 e(m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                c0 c0Var = list.get(i6);
                if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var), "Spacer")) {
                    final v vVarN0 = c0Var.n0(u3.b.d(j6, 0, mVar.o1(v0.f18219a.o()), 0, 0, 12, null));
                    ArrayList arrayList = new ArrayList(list.size());
                    int size2 = list.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        c0 c0Var2 = list.get(i7);
                        if (!Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var2), "Spacer")) {
                            arrayList.add(c0Var2);
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size3 = arrayList.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        arrayList2.add(((c0) arrayList.get(i8)).n0(u3.b.d(j6, 0, u3.b.l(j6) / 2, 0, 0, 12, null)));
                    }
                    return m.q1(mVar, u3.b.l(j6), u3.b.k(j6), null, new Function1() { // from class: g1.pg
                        public final Object invoke(Object obj) {
                            return lg.e.d(arrayList2, vVarN0, (v.a) obj);
                        }
                    }, 4, null);
                }
            }
            w3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt$TimePicker$1$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f13988j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ z1<Boolean> f13989k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ p005g1.i f13990l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ ug f13991m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(z1<Boolean> z1Var, p005g1.i iVar, ug ugVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f13989k = z1Var;
            this.f13990l = iVar;
            this.f13991m = ugVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f13989k, this.f13990l, this.f13991m, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f13988j != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.f13989k.a(), Boxing.boxBoolean(true))) {
                this.f13990l.d(this.f13991m.a());
                this.f13990l.e(this.f13991m.f());
            }
            this.f13989k.b(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimeSelector$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n70#2:2145\n66#2,10:2146\n77#2:2192\n79#3,6:2156\n86#3,3:2171\n89#3,2:2180\n93#3:2191\n347#4,9:2162\n356#4:2182\n357#4,2:2189\n4206#5,6:2174\n1282#6,6:2183\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimeSelector$3\n*L\n1439#1:2145\n1439#1:2146,10\n1439#1:2192\n1439#1:2156,6\n1439#1:2171,3\n1439#1:2180,2\n1439#1:2191\n1439#1:2162,9\n1439#1:2182\n1439#1:2189,2\n1439#1:2174,6\n1441#1:2183,6\n*E\n"})
    static final class g implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ug f13993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f13994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f13995d;

        g(int i6, ug ugVar, int i7, long j6) {
            this.f13992a = i6;
            this.f13993b = ugVar;
            this.f13994c = i7;
            this.f13995d = j6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, f0 f0Var) {
            p004d3.d0.d0(f0Var, str);
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1477282471, i6, -1, "androidx.compose.material3.TimeSelector.<anonymous> (TimePicker.kt:1431)");
            }
            final String strI1 = lg.i1(this.f13992a, this.f13993b.getIs24hour(), this.f13994c, composer, 0);
            y1.e eVarE = y1.e.INSTANCE.e();
            int i7 = this.f13994c;
            long j6 = this.f13995d;
            Modifier.Companion companion = Modifier.INSTANCE;
            d0 d0VarI = androidx.compose.foundation.layout.p.i(eVarE, false);
            int iA = p008k1.g.a(composer, 0);
            p008k1.c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, companion);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                p008k1.g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            boolean zChanged = composer.changed(strI1);
            Object objO = composer.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.qg
                    public final Object invoke(Object obj) {
                        return lg.g.c(strI1, (f0) obj);
                    }
                };
                composer.I(objO);
            }
            af.g(b1.c(i7, 2, 0, false, null, 14, null), u.f(companion, false, (Function1) objO, 1, null), j6, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262136);
            composer.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n563#2,2:2145\n34#2,6:2147\n565#2:2153\n230#2,3:2154\n34#2,6:2157\n233#2:2163\n150#2,3:2164\n34#2,6:2167\n153#2:2173\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1\n*L\n1256#1:2145,2\n1256#1:2147,6\n1256#1:2153\n1267#1:2154,3\n1267#1:2157,6\n1267#1:2163\n1268#1:2164,3\n1268#1:2167,6\n1268#1:2173\n*E\n"})
    static final class h implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f13996a = new h();

        h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(List list, v vVar, v.a aVar) {
            v.a.J(aVar, (v) list.get(0), 0, 0, 0.0f, 4, null);
            v.a.J(aVar, (v) list.get(1), 0, ((v) list.get(0)).getHeight(), 0.0f, 4, null);
            v.a.J(aVar, vVar, 0, ((v) list.get(0)).getHeight() - (vVar.getHeight() / 2), 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // u2.d0
        public final e0 e(m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                c0 c0Var = list.get(i6);
                if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var), "Spacer")) {
                    final v vVarN0 = c0Var.n0(u3.b.d(j6, 0, 0, 0, mVar.o1(v0.f18219a.o()), 3, null));
                    ArrayList arrayList = new ArrayList(list.size());
                    int size2 = list.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        c0 c0Var2 = list.get(i7);
                        if (!Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var2), "Spacer")) {
                            arrayList.add(c0Var2);
                        }
                    }
                    final ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size3 = arrayList.size();
                    for (int i8 = 0; i8 < size3; i8++) {
                        arrayList2.add(((c0) arrayList.get(i8)).n0(u3.b.d(j6, 0, 0, 0, u3.b.k(j6) / 2, 3, null)));
                    }
                    return m.q1(mVar, u3.b.l(j6), u3.b.k(j6), null, new Function1() { // from class: g1.rg
                        public final Object invoke(Object obj) {
                            return lg.h.d(arrayList2, vVarN0, (v.a) obj);
                        }
                    }, 4, null);
                }
            }
            w3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt", f = "TimePicker.kt", i = {0, 0, 1, 1}, l = {920, 923}, m = "onTap-uYHVD98", n = {"$this$onTap_u2duYHVD98", "autoSwitchToMinute", "$this$onTap_u2duYHVD98", "autoSwitchToMinute"}, s = {"L$0", "Z$0", "L$0", "Z$0"})
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Object f13997j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        boolean f13998k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        /* synthetic */ Object f13999l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        int f14000m;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.f13999l = obj;
            this.f14000m |= Integer.MIN_VALUE;
            return lg.j1(null, 0.0f, 0.0f, 0.0f, false, 0L, null, this);
        }
    }

    static {
        float fH = u3.h.h(LocationConst.TrafficStatus.TRAFFIC_SCAN_BLUETOOTH_FINISH);
        v0 v0Var = v0.f18219a;
        f13949a = fH / v0Var.b();
        f13950b = u3.h.h(69) / v0Var.b();
        f13951c = u3.h.h(36);
        float f6 = 24;
        f13952d = u3.h.h(f6);
        f13953e = u3.h.h(f6);
        f13954f = u3.h.h(7);
        f13955g = u3.h.h(f6);
        f13956h = u3.h.h(74);
        f13957i = u3.h.h(48);
        f13958j = q.c(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);
        p pVarC = q.c(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        f13959k = pVarC;
        androidx.collection.i0 i0Var = new androidx.collection.i0(pVarC._size);
        int[] iArr = pVarC.content;
        int i6 = pVarC._size;
        for (int i7 = 0; i7 < i6; i7++) {
            i0Var.k((iArr[i7] % 12) + 12);
        }
        f13960l = i0Var;
        f13961m = u3.h.h(12);
        f13962n = u3.h.h(384);
        f13963o = u3.h.h(330);
        f13964p = u3.h.h(238);
        f13965q = u3.h.h(200);
    }

    private static final void A0(Modifier modifier, ug ugVar, cf cfVar, Composer composer, final int i6) {
        int i7;
        final Modifier modifier2;
        final ug ugVar2;
        final cf cfVar2;
        Composer composerD = composer.D(-1898918107);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? composerD.changed(ugVar) : composerD.R(ugVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.changed(cfVar) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1898918107, i7, -1, "androidx.compose.material3.VerticalPeriodToggle (TimePicker.kt:1252)");
            }
            Object objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = h.f13996a;
                composerD.I(objO);
            }
            d0 d0Var = (d0) objO;
            x1 x1VarI = bc.i(v0.f18219a.k(), composerD, 6);
            Intrinsics.checkNotNull(x1VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            n0.a aVar = (n0.a) x1VarI;
            modifier2 = modifier;
            ugVar2 = ugVar;
            cfVar2 = cfVar;
            j0(modifier2, ugVar2, cfVar2, d0Var, bc.m(aVar, null, 1, null), bc.d(aVar, null, 1, null), composerD, (i7 & 14) | 3072 | (i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i7 & 896));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            modifier2 = modifier;
            ugVar2 = ugVar;
            cfVar2 = cfVar;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.hf
                public final Object invoke(Object obj, Object obj2) {
                    return lg.B0(modifier2, ugVar2, cfVar2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B0(Modifier modifier, ug ugVar, cf cfVar, int i6, Composer composer, int i7) {
        A0(modifier, ugVar, cfVar, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0112  */
    /* JADX WARN: Code duplicated, block: B:79:0x011e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0122  */
    /* JADX WARN: Code duplicated, block: B:83:0x0141  */
    /* JADX WARN: Code duplicated, block: B:85:0x014f  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void C0(final p005g1.i iVar, Modifier modifier, cf cfVar, final boolean z6, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        cf cfVar2;
        boolean z7;
        int i9;
        boolean z8;
        final Modifier modifier3;
        final cf cfVar3;
        d3 d3VarF;
        Modifier modifier4;
        int i10;
        cf cfVarA;
        Modifier modifier5;
        Object objO;
        int iA;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        Composer composerD = composer.D(1249591487);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(iVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i11 = i7 & 2;
        if (i11 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    cfVar2 = cfVar;
                    int i12 = composerD.changed(cfVar2) ? 256 : 128;
                    i8 |= i12;
                } else {
                    cfVar2 = cfVar;
                }
                i8 |= i12;
            } else {
                cfVar2 = cfVar;
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 3072) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i8 |= i9;
                }
                if ((i8 & 1171) != 1170) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0 || composerD.s()) {
                        if (i11 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            modifier5 = modifier4;
                            i10 = i8 & (-897);
                            cfVarA = df.f13009a.a(composerD, 6);
                        } else {
                            Modifier modifier6 = modifier4;
                            i10 = i8;
                            cfVarA = cfVar2;
                            modifier5 = modifier6;
                        }
                    } else {
                        composerD.r();
                        if ((i7 & 4) != 0) {
                            i8 &= -897;
                        }
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1249591487, i10, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:957)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: g1.bg
                            public final Object invoke(Object obj) {
                                return lg.E0((f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierF = u.f(modifier5, false, (Function1) objO, 1, null);
                    d0 d0VarA = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.g(), composerD, 48);
                    iA = p008k1.g.a(composerD, 0);
                    p008k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
                    w2.g.Companion companion = w2.g.INSTANCE;
                    function0A = companion.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarA, companion.e());
                    q3.b(composerA, c0VarI, companion.g());
                    function2B = companion.b();
                    if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE, companion.f());
                    androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.f3379a;
                    y0(iVar, cfVarA, composerD, (i10 & 14) | ((i10 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    j3.a(g3.i(companion2, f13951c), composerD, 6);
                    J(g3.r(companion2, v0.f18219a.b()), iVar, cfVarA, z7, composerD, ((i10 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6 | (i10 & 896) | (i10 & 7168));
                    j3.a(g3.i(companion2, f13952d), composerD, 6);
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    cfVar3 = cfVarA;
                    modifier3 = modifier5;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    cfVar3 = cfVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.dg
                        public final Object invoke(Object obj, Object obj2) {
                            return lg.D0(iVar, modifier3, cfVar3, z6, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z7 = z6;
            if ((i8 & 1171) != 1170) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        modifier5 = modifier4;
                        i10 = i8 & (-897);
                        cfVarA = df.f13009a.a(composerD, 6);
                    } else {
                        Modifier modifier7 = modifier4;
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier7;
                    }
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        modifier5 = modifier4;
                        i10 = i8 & (-897);
                        cfVarA = df.f13009a.a(composerD, 6);
                    } else {
                        Modifier modifier8 = modifier4;
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier8;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1249591487, i10, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:957)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: g1.bg
                        public final Object invoke(Object obj) {
                            return lg.E0((f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF2 = u.f(modifier5, false, (Function1) objO, 1, null);
                d0 d0VarA2 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.g(), composerD, 48);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF2);
                w2.g.Companion companion3 = w2.g.INSTANCE;
                function0A = companion3.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA2, companion3.e());
                q3.b(composerA, c0VarI2, companion3.g());
                function2B = companion3.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE2, companion3.f());
                androidx.compose.foundation.layout.f0 f0Var2 = androidx.compose.foundation.layout.f0.f3379a;
                y0(iVar, cfVarA, composerD, (i10 & 14) | ((i10 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                Modifier.Companion companion4 = Modifier.INSTANCE;
                j3.a(g3.i(companion4, f13951c), composerD, 6);
                J(g3.r(companion4, v0.f18219a.b()), iVar, cfVarA, z7, composerD, ((i10 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6 | (i10 & 896) | (i10 & 7168));
                j3.a(g3.i(companion4, f13952d), composerD, 6);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                cfVar3 = cfVarA;
                modifier3 = modifier5;
            } else {
                composerD.r();
                modifier3 = modifier2;
                cfVar3 = cfVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.dg
                    public final Object invoke(Object obj, Object obj2) {
                        return lg.D0(iVar, modifier3, cfVar3, z6, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                cfVar2 = cfVar;
                if (composerD.changed(cfVar2)) {
                }
                i8 |= i12;
            } else {
                cfVar2 = cfVar;
            }
            i8 |= i12;
        } else {
            cfVar2 = cfVar;
        }
        if ((i7 & 8) != 0) {
            if ((i6 & 3072) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i8 & 1171) != 1170) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        modifier5 = modifier4;
                        i10 = i8 & (-897);
                        cfVarA = df.f13009a.a(composerD, 6);
                    } else {
                        Modifier modifier9 = modifier4;
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier9;
                    }
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        modifier5 = modifier4;
                        i10 = i8 & (-897);
                        cfVarA = df.f13009a.a(composerD, 6);
                    } else {
                        Modifier modifier10 = modifier4;
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier10;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1249591487, i10, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:957)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: g1.bg
                        public final Object invoke(Object obj) {
                            return lg.E0((f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF3 = u.f(modifier5, false, (Function1) objO, 1, null);
                d0 d0VarA3 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.g(), composerD, 48);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierF3);
                w2.g.Companion companion5 = w2.g.INSTANCE;
                function0A = companion5.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarA3, companion5.e());
                q3.b(composerA, c0VarI3, companion5.g());
                function2B = companion5.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE3, companion5.f());
                androidx.compose.foundation.layout.f0 f0Var3 = androidx.compose.foundation.layout.f0.f3379a;
                y0(iVar, cfVarA, composerD, (i10 & 14) | ((i10 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                Modifier.Companion companion6 = Modifier.INSTANCE;
                j3.a(g3.i(companion6, f13951c), composerD, 6);
                J(g3.r(companion6, v0.f18219a.b()), iVar, cfVarA, z7, composerD, ((i10 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6 | (i10 & 896) | (i10 & 7168));
                j3.a(g3.i(companion6, f13952d), composerD, 6);
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                cfVar3 = cfVarA;
                modifier3 = modifier5;
            } else {
                composerD.r();
                modifier3 = modifier2;
                cfVar3 = cfVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.dg
                    public final Object invoke(Object obj, Object obj2) {
                        return lg.D0(iVar, modifier3, cfVar3, z6, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z7 = z6;
        if ((i8 & 1171) != 1170) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 4) != 0) {
                    modifier5 = modifier4;
                    i10 = i8 & (-897);
                    cfVarA = df.f13009a.a(composerD, 6);
                } else {
                    Modifier modifier11 = modifier4;
                    i10 = i8;
                    cfVarA = cfVar2;
                    modifier5 = modifier11;
                }
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 4) != 0) {
                    modifier5 = modifier4;
                    i10 = i8 & (-897);
                    cfVarA = df.f13009a.a(composerD, 6);
                } else {
                    Modifier modifier12 = modifier4;
                    i10 = i8;
                    cfVarA = cfVar2;
                    modifier5 = modifier12;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1249591487, i10, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:957)");
            }
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.bg
                    public final Object invoke(Object obj) {
                        return lg.E0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF4 = u.f(modifier5, false, (Function1) objO, 1, null);
            d0 d0VarA4 = androidx.compose.foundation.layout.b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.g(), composerD, 48);
            iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierF4);
            w2.g.Companion companion7 = w2.g.INSTANCE;
            function0A = companion7.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarA4, companion7.e());
            q3.b(composerA, c0VarI4, companion7.g());
            function2B = companion7.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE4, companion7.f());
            androidx.compose.foundation.layout.f0 f0Var4 = androidx.compose.foundation.layout.f0.f3379a;
            y0(iVar, cfVarA, composerD, (i10 & 14) | ((i10 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            Modifier.Companion companion8 = Modifier.INSTANCE;
            j3.a(g3.i(companion8, f13951c), composerD, 6);
            J(g3.r(companion8, v0.f18219a.b()), iVar, cfVarA, z7, composerD, ((i10 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 6 | (i10 & 896) | (i10 & 7168));
            j3.a(g3.i(companion8, f13952d), composerD, 6);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            cfVar3 = cfVarA;
            modifier3 = modifier5;
        } else {
            composerD.r();
            modifier3 = modifier2;
            cfVar3 = cfVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.dg
                public final Object invoke(Object obj, Object obj2) {
                    return lg.D0(iVar, modifier3, cfVar3, z6, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D0(p005g1.i iVar, Modifier modifier, cf cfVar, boolean z6, int i6, int i7, Composer composer, int i8) {
        C0(iVar, modifier, cfVar, z6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(f0 f0Var) {
        p004d3.d0.B0(f0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(Modifier modifier, final float f6, final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i6, final int i7) {
        int i8;
        Composer composerD = composer.D(-1041042571);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.x(f6) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= composerD.R(function2) ? 256 : 128;
        }
        if (composerD.g((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1041042571, i8, -1, "androidx.compose.material3.CircularLayout (TimePicker.kt:1978)");
            }
            boolean z6 = (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32;
            Object objO = composerD.O();
            if (z6 || objO == Composer.INSTANCE.a()) {
                objO = new a(f6);
                composerD.I(objO);
            }
            d0 d0Var = (d0) objO;
            int i10 = ((i8 >> 6) & 14) | ((i8 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA);
            int iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifier);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            int i11 = ((i10 << 6) & 896) | 6;
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0Var, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            function2.invoke(composerD, Integer.valueOf((i11 >> 6) & 14));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        final Modifier modifier2 = modifier;
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.tf
                public final Object invoke(Object obj, Object obj2) {
                    return lg.G(modifier2, f6, function2, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(Modifier modifier, float f6, Function2 function2, int i6, int i7, Composer composer, int i8) {
        F(modifier, f6, function2, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void H(final ug ugVar, final cf cfVar, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(-934561141);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? composerD.changed(ugVar) : composerD.R(ugVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(cfVar) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-934561141, i7, -1, "androidx.compose.material3.ClockDisplayNumbers (TimePicker.kt:1173)");
            }
            b0.d(new h2[]{af.i().d(zh.e(v0.f18219a.x(), composerD, 6)), g1.l().d(t.Ltr)}, s1.v.e(-477913269, true, new b(ugVar, cfVar), composerD, 54), composerD, h2.f19058i | 48);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.jg
                public final Object invoke(Object obj, Object obj2) {
                    return lg.I(ugVar, cfVar, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(ug ugVar, cf cfVar, int i6, Composer composer, int i7) {
        H(ugVar, cfVar, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void J(final Modifier modifier, p005g1.i iVar, final cf cfVar, final boolean z6, Composer composer, final int i6) {
        int i7;
        final p005g1.i iVar2 = iVar;
        Composer composerD = composer.D(-478841003);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.R(iVar2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.changed(cfVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.w(z6) ? 2048 : 1024;
        }
        if (composerD.g((i7 & 1171) != 1170, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-478841003, i7, -1, "androidx.compose.material3.ClockFace (TimePicker.kt:1591)");
            }
            iVar2 = iVar;
            j.a(iVar2.s(), a1(androidx.compose.foundation.h.c(modifier, cfVar.getClockDialColor(), n0.h.g()).then(new ClockDialModifier(iVar, z6, iVar.c(), n9.b(a0.DefaultSpatial, composerD, 6), null)), iVar2, cfVar), n9.b(a0.DefaultEffects, composerD, 6), null, s1.v.e(747010833, true, new c(cfVar, iVar2, z6), composerD, 54), composerD, 24576, 8);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.gg
                public final Object invoke(Object obj, Object obj2) {
                    return lg.K(modifier, iVar2, cfVar, z6, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(Modifier modifier, p005g1.i iVar, cf cfVar, boolean z6, int i6, Composer composer, int i7) {
        J(modifier, iVar, cfVar, z6, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void L(final Modifier modifier, final p005g1.i iVar, final int i6, final boolean z6, Composer composer, final int i7) throws NoWhenBranchMatchedException {
        int i8;
        Composer composer2;
        Composer composerD = composer.D(-206784607);
        if ((i7 & 6) == 0) {
            i8 = (composerD.changed(modifier) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= composerD.R(iVar) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= composerD.z(i6) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= composerD.w(z6) ? 2048 : 1024;
        }
        int i9 = i8;
        if (composerD.g((i9 & 1171) != 1170, i9 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-206784607, i9, -1, "androidx.compose.material3.ClockText (TimePicker.kt:1727)");
            }
            TextStyle textStyleE = zh.e(v0.f18219a.c(), composerD, 6);
            final u3.d dVar = (u3.d) composerD.p(g1.f());
            final float fV1 = dVar.V1(f13956h);
            Object objO = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = k0.d(e2.e.d(e2.e.INSTANCE.c()), null, 2, null);
                composerD.I(objO);
            }
            final o1 o1Var = (o1) objO;
            Object objO2 = composerD.O();
            if (objO2 == companion.a()) {
                objO2 = k0.d(n.c(n.INSTANCE.b()), null, 2, null);
                composerD.I(objO2);
            }
            final o1 o1Var2 = (o1) objO2;
            Object objO3 = composerD.O();
            if (objO3 == companion.a()) {
                objO3 = k0.d(e2.g.INSTANCE.a(), null, 2, null);
                composerD.I(objO3);
            }
            final o1 o1Var3 = (o1) objO3;
            Object objO4 = composerD.O();
            if (objO4 == companion.a()) {
                objO4 = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composerD);
                composerD.I(objO4);
            }
            final p0 p0Var = (p0) objO4;
            final String strI1 = i1(iVar.c(), iVar.getIs24hour(), i6, composerD, i9 & 896);
            String strC = b1.c(i6, 0, 0, false, null, 15, null);
            boolean zChanged = composerD.changed(iVar);
            Object objO5 = composerD.O();
            if (zChanged || objO5 == companion.a()) {
                objO5 = androidx.compose.runtime.d0.e(new Function0() { // from class: g1.uf
                    public final Object invoke() {
                        return Boolean.valueOf(lg.S(iVar, dVar, o1Var3));
                    }
                });
                composerD.I(objO5);
            }
            final n3 n3Var = (n3) objO5;
            y1.e eVarE = y1.e.INSTANCE.e();
            Object objO6 = composerD.O();
            if (objO6 == companion.a()) {
                objO6 = new Function1() { // from class: g1.vf
                    public final Object invoke(Object obj) {
                        return lg.U(o1Var2, o1Var3, o1Var, (r) obj);
                    }
                };
                composerD.I(objO6);
            }
            Modifier modifierB = q0.b(g3.r(r7.h(o.a(modifier, (Function1) objO6)), f13957i), false, null, 3, null);
            boolean zR = composerD.R(p0Var) | composerD.R(iVar) | composerD.x(fV1) | ((i9 & 7168) == 2048) | composerD.changed(n3Var);
            Object objO7 = composerD.O();
            if (zR || objO7 == companion.a()) {
                Function1 function1 = new Function1() { // from class: g1.wf
                    public final Object invoke(Object obj) {
                        return lg.V(p0Var, iVar, fV1, z6, o1Var, o1Var2, n3Var, (f0) obj);
                    }
                };
                composerD.I(function1);
                objO7 = function1;
            }
            Modifier modifierE = u.e(modifierB, true, (Function1) objO7);
            d0 d0VarI = androidx.compose.foundation.layout.p.i(eVarE, false);
            int iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierE);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE2, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            Modifier.Companion companion3 = Modifier.INSTANCE;
            boolean zChanged2 = composerD.changed(strI1);
            Object objO8 = composerD.O();
            if (zChanged2 || objO8 == companion.a()) {
                objO8 = new Function1() { // from class: g1.xf
                    public final Object invoke(Object obj) {
                        return lg.X(strI1, (f0) obj);
                    }
                };
                composerD.I(objO8);
            }
            composer2 = composerD;
            af.g(strC, u.c(companion3, (Function1) objO8), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleE, composer2, 0, 0, 131068);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.yf
                public final Object invoke(Object obj, Object obj2) {
                    return lg.Y(modifier, iVar, i6, z6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long M(o1<e2.e> o1Var) {
        return o1Var.getValue().getPackedValue();
    }

    private static final void N(o1<e2.e> o1Var, long j6) {
        o1Var.setValue(e2.e.d(j6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long O(o1<n> o1Var) {
        return o1Var.getValue().getPackedValue();
    }

    private static final void P(o1<n> o1Var, long j6) {
        o1Var.setValue(n.c(j6));
    }

    private static final e2.g Q(o1<e2.g> o1Var) {
        return o1Var.getValue();
    }

    private static final void R(o1<e2.g> o1Var, e2.g gVar) {
        o1Var.setValue(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S(p005g1.i iVar, u3.d dVar, o1 o1Var) {
        long jF1 = f1(iVar);
        float fV1 = dVar.V1(u3.j.e(jF1));
        return Q(o1Var).b(e2.e.e((((long) Float.floatToRawIntBits(dVar.V1(u3.j.f(jF1)))) & 4294967295L) | (Float.floatToRawIntBits(fV1) << 32)));
    }

    private static final boolean T(n3<Boolean> n3Var) {
        return n3Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(o1 o1Var, o1 o1Var2, o1 o1Var3, r rVar) {
        r rVarU = rVar.U();
        P(o1Var, rVarU != null ? s.b(rVarU.a()) : n.INSTANCE.b());
        R(o1Var2, u2.s.a(rVar));
        N(o1Var3, Q(o1Var2).g());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(final p0 p0Var, final p005g1.i iVar, final float f6, final boolean z6, final o1 o1Var, final o1 o1Var2, n3 n3Var, f0 f0Var) {
        p004d3.d0.A(f0Var, null, new Function0() { // from class: g1.cg
            public final Object invoke() {
                return Boolean.valueOf(lg.W(p0Var, iVar, f6, z6, o1Var, o1Var2));
            }
        }, 1, null);
        p004d3.d0.n0(f0Var, T(n3Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(p0 p0Var, p005g1.i iVar, float f6, boolean z6, o1 o1Var, o1 o1Var2) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new d(iVar, f6, z6, o1Var, o1Var2, null), 3, (Object) null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(String str, f0 f0Var) {
        p004d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Y(Modifier modifier, p005g1.i iVar, int i6, boolean z6, int i7, Composer composer, int i8) throws NoWhenBranchMatchedException {
        L(modifier, iVar, i6, z6, composer, k2.a(i7 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Y0(float f6, float f7) {
        float fAtan2 = ((float) Math.atan2(f6, f7)) - 1.5707964f;
        return fAtan2 < 0.0f ? fAtan2 + 6.2831855f : fAtan2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(final Modifier modifier, Composer composer, final int i6) {
        int i7;
        Composer composer2;
        Composer composerD = composer.D(2100674302);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (composerD.g((i7 & 3) != 2, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2100674302, i7, -1, "androidx.compose.material3.DisplaySeparator (TimePicker.kt:1379)");
            }
            TextStyle textStyleC = TextStyle.c((TextStyle) composerD.p(af.i()), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, r3.j.INSTANCE.a(), 0, 0L, null, null, new LineHeightStyle(LineHeightStyle.a.INSTANCE.a(), LineHeightStyle.d.INSTANCE.a(), (DefaultConstructorMarker) null), 0, 0, null, 15695871, null);
            Object objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.mf
                    public final Object invoke(Object obj) {
                        return lg.a0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierC = u.c(modifier, (Function1) objO);
            d0 d0VarI = androidx.compose.foundation.layout.p.i(y1.e.INSTANCE.e(), false);
            int iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierC);
            w2.g.Companion companion = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarI, companion.e());
            q3.b(composerA, c0VarI, companion.g());
            Function2<w2.g, Integer, Unit> function2B = companion.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            composer2 = composerD;
            af.g(":", null, d2.n(u0.f18179a.a(), composerD, 6), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleC, composer2, 6, 0, 131066);
            composer2.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.nf
                public final Object invoke(Object obj, Object obj2) {
                    return lg.b0(modifier, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float Z0(float f6, float f7, int i6, int i7) {
        return (float) Math.hypot(i6 - f6, i7 - f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(f0 f0Var) {
        return Unit.INSTANCE;
    }

    private static final Modifier a1(Modifier modifier, final p005g1.i iVar, final cf cfVar) {
        return androidx.compose.ui.draw.b.d(modifier, new Function1() { // from class: g1.gf
            public final Object invoke(Object obj) {
                return lg.b1(iVar, cfVar, (c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(Modifier modifier, int i6, Composer composer, int i7) {
        Z(modifier, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b1(p005g1.i iVar, cf cfVar, g2.c cVar) {
        float fV1 = cVar.V1(u3.j.e(f1(iVar)));
        long jE = e2.e.e((((long) Float.floatToRawIntBits(cVar.V1(u3.j.f(f1(iVar))))) & 4294967295L) | (Float.floatToRawIntBits(fV1) << 32));
        v0 v0Var = v0.f18219a;
        float fV2 = ((cVar.V1(v0Var.g()) / 2.0f) * cVar.o1(iVar.u())) / cVar.o1(v0Var.b());
        long selectorColor = cfVar.getSelectorColor();
        long jA = i0.INSTANCE.a();
        x.Companion companion = x.INSTANCE;
        g2.f.g2(cVar, jA, fV2, jE, 0.0f, null, null, companion.a(), 56, null);
        cVar.M0();
        g2.f.g2(cVar, selectorColor, fV2, jE, 0.0f, null, null, companion.C(), 56, null);
        float fV3 = cVar.V1(v0Var.h());
        float fCos = ((float) Math.cos(iVar.t())) * fV2;
        g2.f.Z0(cVar, selectorColor, l.b(cVar.b()), e2.e.p(jE, e2.e.e((((long) Float.floatToRawIntBits(((float) Math.sin(iVar.t())) * fV2)) & 4294967295L) | (Float.floatToRawIntBits(fCos) << 32))), fV3, 0, null, 0.0f, null, companion.B(), 240, null);
        g2.f.g2(cVar, selectorColor, cVar.V1(v0Var.e()) / 2, l.b(cVar.b()), 0.0f, null, null, 0, 120, null);
        g2.f.g2(cVar, cfVar.a(true), fV2, jE, 0.0f, null, null, companion.k(), 56, null);
        return Unit.INSTANCE;
    }

    private static final void c0(final ug ugVar, final cf cfVar, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(755539561);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? composerD.changed(ugVar) : composerD.R(ugVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(cfVar) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(755539561, i7, -1, "androidx.compose.material3.HorizontalClockDisplay (TimePicker.kt:1133)");
            }
            androidx.compose.foundation.layout.i.f fVarE = androidx.compose.foundation.layout.i.f3440a.e();
            Modifier.Companion companion = Modifier.INSTANCE;
            y1.e.Companion companion2 = y1.e.INSTANCE;
            d0 d0VarA = androidx.compose.foundation.layout.b0.a(fVarE, companion2.k(), composerD, 6);
            int iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, companion);
            w2.g.Companion companion3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion3.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarA, companion3.e());
            q3.b(composerA, c0VarI, companion3.g());
            Function2<w2.g, Integer, Unit> function2B = companion3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion3.f());
            androidx.compose.foundation.layout.f0 f0Var = androidx.compose.foundation.layout.f0.f3379a;
            H(ugVar, cfVar, composerD, i7 & 126);
            if (ugVar.getIs24hour()) {
                composerD.v(999020143);
                composerD.t();
            } else {
                composerD.v(998576161);
                Modifier modifierR = o2.r(companion, 0.0f, f13961m, 0.0f, 0.0f, 13, null);
                d0 d0VarI = androidx.compose.foundation.layout.p.i(companion2.o(), false);
                int iA2 = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierR);
                Function0<w2.g> function0A2 = companion3.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarI, companion3.e());
                q3.b(composerA2, c0VarI2, companion3.g());
                Function2<w2.g, Integer, Unit> function2B2 = companion3.b();
                if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE2, companion3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                v0 v0Var = v0.f18219a;
                int i8 = i7 << 3;
                e0(g3.t(companion, v0Var.m(), v0Var.l()), ugVar, cfVar, composerD, 6 | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896));
                composerD.l();
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.ig
                public final Object invoke(Object obj, Object obj2) {
                    return lg.d0(ugVar, cfVar, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float c1() {
        return f13965q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(ug ugVar, cf cfVar, int i6, Composer composer, int i7) {
        c0(ugVar, cfVar, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @JvmName(name = "getDefaultTimePickerLayoutType")
    public static final int d1(Composer composer, int i6) {
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(435687004, i6, -1, "androidx.compose.material3.<get-defaultTimePickerLayoutType> (TimePicker.kt:2051)");
        }
        int iA = yg.a(composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return iA;
    }

    private static final void e0(Modifier modifier, ug ugVar, cf cfVar, Composer composer, final int i6) {
        int i7;
        final Modifier modifier2;
        final ug ugVar2;
        final cf cfVar2;
        Composer composerD = composer.D(1261215927);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? composerD.changed(ugVar) : composerD.R(ugVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.changed(cfVar) ? 256 : 128;
        }
        if (composerD.g((i7 & 147) != 146, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1261215927, i7, -1, "androidx.compose.material3.HorizontalPeriodToggle (TimePicker.kt:1206)");
            }
            Object objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = e.f13987a;
                composerD.I(objO);
            }
            d0 d0Var = (d0) objO;
            x1 x1VarI = bc.i(v0.f18219a.k(), composerD, 6);
            Intrinsics.checkNotNull(x1VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            n0.a aVar = (n0.a) x1VarI;
            modifier2 = modifier;
            ugVar2 = ugVar;
            cfVar2 = cfVar;
            j0(modifier2, ugVar2, cfVar2, d0Var, bc.k(aVar, null, 1, null), bc.f(aVar, null, 1, null), composerD, (i7 & 14) | 3072 | (i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i7 & 896));
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            modifier2 = modifier;
            ugVar2 = ugVar;
            cfVar2 = cfVar;
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.ff
                public final Object invoke(Object obj, Object obj2) {
                    return lg.f0(modifier2, ugVar2, cfVar2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int e1(ug ugVar) {
        if (ugVar.getIs24hour()) {
            return ugVar.a() % 24;
        }
        if (ugVar.a() % 12 == 0) {
            return 12;
        }
        return g1(ugVar) ? ugVar.a() - 12 : ugVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(Modifier modifier, ug ugVar, cf cfVar, int i6, Composer composer, int i7) {
        e0(modifier, ugVar, cfVar, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final long f1(p005g1.i iVar) {
        float fU = iVar.u();
        v0 v0Var = v0.f18219a;
        float fH = u3.h.h(u3.h.h(v0Var.g() / 2.0f) * (fU / v0Var.b()));
        float fH2 = u3.h.h(((u3.h) RangesKt.coerceAtLeast(u3.h.e(u3.h.h(((iVar.getIs24hour() && g1(iVar) && tg.f(iVar.c(), tg.INSTANCE.a())) ? u3.h.h(iVar.u() * f13950b) : u3.h.h(iVar.u() * f13949a)) - fH)), u3.h.e(u3.h.h(0)))).getValue() + fH);
        float f6 = 2;
        return u3.j.b((((long) Float.floatToRawIntBits(u3.h.h(u3.h.h(((float) Math.cos(iVar.t())) * fH2) + u3.h.h(iVar.u() / f6)))) << 32) | (((long) Float.floatToRawIntBits(u3.h.h(u3.h.h(fH2 * ((float) Math.sin(iVar.t()))) + u3.h.h(iVar.u() / f6)))) & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0043  */
    /* JADX WARN: Code duplicated, block: B:28:0x0047  */
    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0063  */
    /* JADX WARN: Code duplicated, block: B:41:0x0067  */
    /* JADX WARN: Code duplicated, block: B:43:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0072  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0112  */
    /* JADX WARN: Code duplicated, block: B:79:0x011e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0122  */
    /* JADX WARN: Code duplicated, block: B:83:0x0141  */
    /* JADX WARN: Code duplicated, block: B:85:0x014f  */
    /* JADX WARN: Code duplicated, block: B:88:0x019b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    public static final void g0(final p005g1.i iVar, Modifier modifier, cf cfVar, final boolean z6, Composer composer, final int i6, final int i7) {
        int i8;
        Modifier modifier2;
        cf cfVar2;
        boolean z7;
        int i9;
        boolean z8;
        final Modifier modifier3;
        final cf cfVar3;
        d3 d3VarF;
        Modifier modifier4;
        int i10;
        cf cfVarA;
        Modifier modifier5;
        Object objO;
        int iA;
        Function0<w2.g> function0A;
        Composer composerA;
        Function2<w2.g, Integer, Unit> function2B;
        Composer composerD = composer.D(1432307537);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(iVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i11 = i7 & 2;
        if (i11 == 0) {
            if ((i6 & 48) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    cfVar2 = cfVar;
                    int i12 = composerD.changed(cfVar2) ? 256 : 128;
                    i8 |= i12;
                } else {
                    cfVar2 = cfVar;
                }
                i8 |= i12;
            } else {
                cfVar2 = cfVar;
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 3072) == 0) {
                    z7 = z6;
                    if (composerD.w(z7)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i8 |= i9;
                }
                if ((i8 & 1171) != 1170) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (composerD.g(z8, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0 || composerD.s()) {
                        if (i11 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i7 & 4) != 0) {
                            modifier5 = modifier4;
                            i10 = i8 & (-897);
                            cfVarA = df.f13009a.a(composerD, 6);
                        } else {
                            Modifier modifier6 = modifier4;
                            i10 = i8;
                            cfVarA = cfVar2;
                            modifier5 = modifier6;
                        }
                    } else {
                        composerD.r();
                        if ((i7 & 4) != 0) {
                            i8 &= -897;
                        }
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier2;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1432307537, i10, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:980)");
                    }
                    objO = composerD.O();
                    if (objO == Composer.INSTANCE.a()) {
                        objO = new Function1() { // from class: g1.eg
                            public final Object invoke(Object obj) {
                                return lg.h0((f0) obj);
                            }
                        };
                        composerD.I(objO);
                    }
                    Modifier modifierF = u.f(modifier5, false, (Function1) objO, 1, null);
                    d0 d0VarB = b3.b(androidx.compose.foundation.layout.i.f3440a.j(), y1.e.INSTANCE.i(), composerD, 48);
                    iA = p008k1.g.a(composerD, 0);
                    p008k1.c0 c0VarI = composerD.i();
                    Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierF);
                    w2.g.Companion companion = w2.g.INSTANCE;
                    function0A = companion.a();
                    if (composerD.E() == null) {
                        p008k1.g.d();
                    }
                    composerD.n();
                    if (composerD.getInserting()) {
                        composerD.V(function0A);
                    } else {
                        composerD.j();
                    }
                    composerA = q3.a(composerD);
                    q3.b(composerA, d0VarB, companion.e());
                    q3.b(composerA, c0VarI, companion.g());
                    function2B = companion.b();
                    if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                        composerA.I(Integer.valueOf(iA));
                        composerA.e(Integer.valueOf(iA), function2B);
                    }
                    q3.b(composerA, modifierE, companion.f());
                    f3 f3Var = f3.f3382a;
                    c0(iVar, cfVarA, composerD, (i10 & 14) | ((i10 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    j3.a(g3.w(companion2, f13951c), composerD, 6);
                    J(companion2.then(new y1()), iVar, cfVarA, z7, composerD, ((i10 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168));
                    composerD.l();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    cfVar3 = cfVarA;
                    modifier3 = modifier5;
                } else {
                    composerD.r();
                    modifier3 = modifier2;
                    cfVar3 = cfVar2;
                }
                d3VarF = composerD.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.fg
                        public final Object invoke(Object obj, Object obj2) {
                            return lg.i0(iVar, modifier3, cfVar3, z6, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z7 = z6;
            if ((i8 & 1171) != 1170) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        modifier5 = modifier4;
                        i10 = i8 & (-897);
                        cfVarA = df.f13009a.a(composerD, 6);
                    } else {
                        Modifier modifier7 = modifier4;
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier7;
                    }
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        modifier5 = modifier4;
                        i10 = i8 & (-897);
                        cfVarA = df.f13009a.a(composerD, 6);
                    } else {
                        Modifier modifier8 = modifier4;
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier8;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1432307537, i10, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:980)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: g1.eg
                        public final Object invoke(Object obj) {
                            return lg.h0((f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF2 = u.f(modifier5, false, (Function1) objO, 1, null);
                d0 d0VarB2 = b3.b(androidx.compose.foundation.layout.i.f3440a.j(), y1.e.INSTANCE.i(), composerD, 48);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierF2);
                w2.g.Companion companion3 = w2.g.INSTANCE;
                function0A = companion3.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB2, companion3.e());
                q3.b(composerA, c0VarI2, companion3.g());
                function2B = companion3.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE2, companion3.f());
                f3 f3Var2 = f3.f3382a;
                c0(iVar, cfVarA, composerD, (i10 & 14) | ((i10 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                Modifier.Companion companion4 = Modifier.INSTANCE;
                j3.a(g3.w(companion4, f13951c), composerD, 6);
                J(companion4.then(new y1()), iVar, cfVarA, z7, composerD, ((i10 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                cfVar3 = cfVarA;
                modifier3 = modifier5;
            } else {
                composerD.r();
                modifier3 = modifier2;
                cfVar3 = cfVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.fg
                    public final Object invoke(Object obj, Object obj2) {
                        return lg.i0(iVar, modifier3, cfVar3, z6, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        modifier2 = modifier;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                cfVar2 = cfVar;
                if (composerD.changed(cfVar2)) {
                }
                i8 |= i12;
            } else {
                cfVar2 = cfVar;
            }
            i8 |= i12;
        } else {
            cfVar2 = cfVar;
        }
        if ((i7 & 8) != 0) {
            if ((i6 & 3072) == 0) {
                z7 = z6;
                if (composerD.w(z7)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i8 & 1171) != 1170) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (composerD.g(z8, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        modifier5 = modifier4;
                        i10 = i8 & (-897);
                        cfVarA = df.f13009a.a(composerD, 6);
                    } else {
                        Modifier modifier9 = modifier4;
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier9;
                    }
                } else {
                    if (i11 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i7 & 4) != 0) {
                        modifier5 = modifier4;
                        i10 = i8 & (-897);
                        cfVarA = df.f13009a.a(composerD, 6);
                    } else {
                        Modifier modifier10 = modifier4;
                        i10 = i8;
                        cfVarA = cfVar2;
                        modifier5 = modifier10;
                    }
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1432307537, i10, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:980)");
                }
                objO = composerD.O();
                if (objO == Composer.INSTANCE.a()) {
                    objO = new Function1() { // from class: g1.eg
                        public final Object invoke(Object obj) {
                            return lg.h0((f0) obj);
                        }
                    };
                    composerD.I(objO);
                }
                Modifier modifierF3 = u.f(modifier5, false, (Function1) objO, 1, null);
                d0 d0VarB3 = b3.b(androidx.compose.foundation.layout.i.f3440a.j(), y1.e.INSTANCE.i(), composerD, 48);
                iA = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI3 = composerD.i();
                Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierF3);
                w2.g.Companion companion5 = w2.g.INSTANCE;
                function0A = companion5.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A);
                } else {
                    composerD.j();
                }
                composerA = q3.a(composerD);
                q3.b(composerA, d0VarB3, companion5.e());
                q3.b(composerA, c0VarI3, companion5.g());
                function2B = companion5.b();
                if (composerA.getInserting()) {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                } else {
                    composerA.I(Integer.valueOf(iA));
                    composerA.e(Integer.valueOf(iA), function2B);
                }
                q3.b(composerA, modifierE3, companion5.f());
                f3 f3Var3 = f3.f3382a;
                c0(iVar, cfVarA, composerD, (i10 & 14) | ((i10 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
                Modifier.Companion companion6 = Modifier.INSTANCE;
                j3.a(g3.w(companion6, f13951c), composerD, 6);
                J(companion6.then(new y1()), iVar, cfVarA, z7, composerD, ((i10 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168));
                composerD.l();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                cfVar3 = cfVarA;
                modifier3 = modifier5;
            } else {
                composerD.r();
                modifier3 = modifier2;
                cfVar3 = cfVar2;
            }
            d3VarF = composerD.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.fg
                    public final Object invoke(Object obj, Object obj2) {
                        return lg.i0(iVar, modifier3, cfVar3, z6, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z7 = z6;
        if ((i8 & 1171) != 1170) {
            z8 = true;
        } else {
            z8 = false;
        }
        if (composerD.g(z8, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 4) != 0) {
                    modifier5 = modifier4;
                    i10 = i8 & (-897);
                    cfVarA = df.f13009a.a(composerD, 6);
                } else {
                    Modifier modifier11 = modifier4;
                    i10 = i8;
                    cfVarA = cfVar2;
                    modifier5 = modifier11;
                }
            } else {
                if (i11 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i7 & 4) != 0) {
                    modifier5 = modifier4;
                    i10 = i8 & (-897);
                    cfVarA = df.f13009a.a(composerD, 6);
                } else {
                    Modifier modifier12 = modifier4;
                    i10 = i8;
                    cfVarA = cfVar2;
                    modifier5 = modifier12;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1432307537, i10, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:980)");
            }
            objO = composerD.O();
            if (objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.eg
                    public final Object invoke(Object obj) {
                        return lg.h0((f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierF4 = u.f(modifier5, false, (Function1) objO, 1, null);
            d0 d0VarB4 = b3.b(androidx.compose.foundation.layout.i.f3440a.j(), y1.e.INSTANCE.i(), composerD, 48);
            iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI4 = composerD.i();
            Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierF4);
            w2.g.Companion companion7 = w2.g.INSTANCE;
            function0A = companion7.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            composerA = q3.a(composerD);
            q3.b(composerA, d0VarB4, companion7.e());
            q3.b(composerA, c0VarI4, companion7.g());
            function2B = companion7.b();
            if (composerA.getInserting()) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            } else {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE4, companion7.f());
            f3 f3Var4 = f3.f3382a;
            c0(iVar, cfVarA, composerD, (i10 & 14) | ((i10 >> 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA));
            Modifier.Companion companion8 = Modifier.INSTANCE;
            j3.a(g3.w(companion8, f13951c), composerD, 6);
            J(companion8.then(new y1()), iVar, cfVarA, z7, composerD, ((i10 << 3) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i10 & 896) | (i10 & 7168));
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            cfVar3 = cfVarA;
            modifier3 = modifier5;
        } else {
            composerD.r();
            modifier3 = modifier2;
            cfVar3 = cfVar2;
        }
        d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.fg
                public final Object invoke(Object obj, Object obj2) {
                    return lg.i0(iVar, modifier3, cfVar3, z6, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean g1(ug ugVar) {
        return ugVar.a() >= 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(f0 f0Var) {
        p004d3.d0.B0(f0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(ug ugVar, float f6, float f7, float f8, long j6) {
        if (tg.f(ugVar.c(), tg.INSTANCE.a()) && ugVar.getIs24hour()) {
            float fZ0 = Z0(f6, f7, n.i(j6), n.j(j6));
            if (g1(ugVar)) {
                ugVar.d(ugVar.a() - (fZ0 >= f8 ? 12 : 0));
            } else {
                ugVar.d(ugVar.a() + (fZ0 < f8 ? 12 : 0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(p005g1.i iVar, Modifier modifier, cf cfVar, boolean z6, int i6, int i7, Composer composer, int i8) {
        g0(iVar, modifier, cfVar, z6, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    public static final String i1(int i6, boolean z6, int i7, Composer composer, int i8) {
        int iA;
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(194237364, i8, -1, "androidx.compose.material3.numberContentDescription (TimePicker.kt:2019)");
        }
        if (tg.f(i6, tg.INSTANCE.b())) {
            a2.Companion companion = a2.INSTANCE;
            iA = a2.a(ra.Q);
        } else if (z6) {
            a2.Companion companion2 = a2.INSTANCE;
            iA = a2.a(ra.M);
        } else {
            a2.Companion companion3 = a2.INSTANCE;
            iA = a2.a(ra.O);
        }
        String strC = b2.c(iA, new Object[]{Integer.valueOf(i7)}, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return strC;
    }

    private static final void j0(final Modifier modifier, final ug ugVar, final cf cfVar, final d0 d0Var, final x1 x1Var, final x1 x1Var2, Composer composer, final int i6) {
        int i7;
        x1 x1Var3;
        Composer composerD = composer.D(1374241901);
        if ((i6 & 6) == 0) {
            i7 = (composerD.changed(modifier) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? composerD.changed(ugVar) : composerD.R(ugVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.changed(cfVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(d0Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.changed(x1Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            x1Var3 = x1Var2;
            i7 |= composerD.changed(x1Var3) ? 131072 : 65536;
        } else {
            x1Var3 = x1Var2;
        }
        if (composerD.g((74899 & i7) != 74898, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1374241901, i7, -1, "androidx.compose.material3.PeriodToggleImpl (TimePicker.kt:1301)");
            }
            v0 v0Var = v0.f18219a;
            BorderStroke borderStrokeA = androidx.compose.foundation.u.a(v0Var.o(), cfVar.getPeriodSelectorBorderColor());
            x1 x1VarI = bc.i(v0Var.k(), composerD, 6);
            Intrinsics.checkNotNull(x1VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            n0.a aVar = (n0.a) x1VarI;
            a2.Companion companion = a2.INSTANCE;
            final String strB = b2.b(a2.a(ra.R), composerD, 0);
            boolean zChanged = composerD.changed(strB);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.of
                    public final Object invoke(Object obj) {
                        return lg.k0(strB, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierG = androidx.compose.foundation.m.g(m0.b.b(u.f(modifier, false, (Function1) objO, 1, null)), borderStrokeA, aVar);
            int iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierG);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0Var, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            boolean z6 = !g1(ugVar);
            int i8 = i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
            boolean z7 = i8 == 32 || ((i7 & 64) != 0 && composerD.R(ugVar));
            Object objO2 = composerD.O();
            if (z7 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function0() { // from class: g1.pf
                    public final Object invoke() {
                        return lg.l0(ugVar);
                    }
                };
                composerD.I(objO2);
            }
            m2 m2Var = m2.f14015a;
            int i9 = (i7 << 3) & 7168;
            v0(z6, x1Var, (Function0) objO2, cfVar, m2Var.b(), composerD, ((i7 >> 9) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | i9);
            j3.a(androidx.compose.foundation.h.d(g3.f(y1.p.a(androidx.compose.ui.layout.i.b(Modifier.INSTANCE, "Spacer"), 2.0f), 0.0f, 1, null), cfVar.getPeriodSelectorBorderColor(), null, 2, null), composerD, 0);
            boolean z8 = false;
            boolean zG1 = g1(ugVar);
            if (i8 == 32 || ((i7 & 64) != 0 && composerD.R(ugVar))) {
                z8 = true;
            }
            Object objO3 = composerD.O();
            if (z8 || objO3 == Composer.INSTANCE.a()) {
                objO3 = new Function0() { // from class: g1.rf
                    public final Object invoke() {
                        return lg.m0(ugVar);
                    }
                };
                composerD.I(objO3);
            }
            v0(zG1, x1Var3, (Function0) objO3, cfVar, m2Var.a(), composerD, ((i7 >> 12) & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | 24576 | i9);
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.sf
                public final Object invoke(Object obj, Object obj2) {
                    return lg.n0(modifier, ugVar, cfVar, d0Var, x1Var, x1Var2, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object j1(p005g1.i iVar, float f6, float f7, float f8, boolean z6, long j6, k<Float> kVar, Continuation<? super Unit> continuation) {
        i iVar2;
        float f9;
        float fRint;
        p005g1.i iVar3;
        boolean z7;
        p005g1.i iVar4;
        if (continuation instanceof i) {
            iVar2 = (i) continuation;
            int i6 = iVar2.f14000m;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                iVar2.f14000m = i6 - Integer.MIN_VALUE;
            } else {
                iVar2 = new i(continuation);
            }
        } else {
            iVar2 = new i(continuation);
        }
        i iVar5 = iVar2;
        Object obj = iVar5.f13999l;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = iVar5.f14000m;
        if (i7 != 0) {
            if (i7 == 1) {
                z7 = iVar5.f13998k;
                p005g1.i iVar6 = (p005g1.i) iVar5.f13997j;
                ResultKt.throwOnFailure(obj);
                iVar3 = iVar6;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z7 = iVar5.f13998k;
                iVar4 = (p005g1.i) iVar5.f13997j;
                ResultKt.throwOnFailure(obj);
            }
            iVar3 = iVar4;
            if (z7) {
                iVar3.b(tg.INSTANCE.b());
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        float fY0 = Y0(f7 - n.j(j6), f6 - n.i(j6));
        if (tg.f(iVar.c(), tg.INSTANCE.b())) {
            f9 = 0.10471976f;
            fRint = ((float) Math.rint((fY0 / 0.10471976f) / 5.0f)) * 5.0f;
        } else {
            f9 = 0.5235988f;
            fRint = (float) Math.rint(fY0 / 0.5235988f);
        }
        float f10 = fRint * f9;
        h1(iVar, f6, f7, f8, j6);
        iVar5.f13997j = iVar;
        iVar5.f13998k = z6;
        iVar5.f14000m = 1;
        if (iVar.A(f10, kVar, true, iVar5) != coroutine_suspended) {
            iVar3 = iVar;
            z7 = z6;
        }
        return coroutine_suspended;
        if (tg.f(iVar3.c(), tg.INSTANCE.a()) && z7) {
            iVar5.f13997j = iVar3;
            iVar5.f13998k = z7;
            iVar5.f14000m = 2;
            if (z0.b(100L, iVar5) != coroutine_suspended) {
                iVar4 = iVar3;
                iVar3 = iVar4;
            }
            return coroutine_suspended;
        }
        if (z7) {
            iVar3.b(tg.INSTANCE.b());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(String str, f0 f0Var) {
        p004d3.d0.B0(f0Var, true);
        p004d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    public static final ug k1(final int i6, final int i7, final boolean z6, Composer composer, int i8, int i9) {
        if ((i9 & 1) != 0) {
            i6 = 0;
        }
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            z6 = bf.a(composer, 0);
        }
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.Y(1237715277, i8, -1, "androidx.compose.material3.rememberTimePickerState (TimePicker.kt:587)");
        }
        Object[] objArr = new Object[0];
        z<xg, ?> zVarC = xg.INSTANCE.c();
        boolean z7 = true;
        boolean z8 = ((((i8 & 14) ^ 6) > 4 && composer.z(i6)) || (i8 & 6) == 4) | ((((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) ^ 48) > 32 && composer.z(i7)) || (i8 & 48) == 32);
        if ((((i8 & 896) ^ 384) <= 256 || !composer.w(z6)) && (i8 & 384) != 256) {
            z7 = false;
        }
        boolean z9 = z8 | z7;
        Object objO = composer.O();
        if (z9 || objO == Composer.INSTANCE.a()) {
            objO = new Function0() { // from class: g1.qf
                public final Object invoke() {
                    return lg.l1(i6, i7, z6);
                }
            };
            composer.I(objO);
        }
        xg xgVar = (xg) u1.h.i(objArr, zVarC, (Function0) objO, composer, 0);
        if (androidx.compose.runtime.d.P()) {
            androidx.compose.runtime.d.X();
        }
        return xgVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(ug ugVar) {
        if (g1(ugVar)) {
            ugVar.d(ugVar.a() - 12);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final xg l1(int i6, int i7, boolean z6) {
        return new xg(i6, i7, z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(ug ugVar) {
        if (!g1(ugVar)) {
            ugVar.d(ugVar.a() + 12);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(Modifier modifier, ug ugVar, cf cfVar, d0 d0Var, x1 x1Var, x1 x1Var2, int i6, Composer composer, int i7) {
        j0(modifier, ugVar, cfVar, d0Var, x1Var, x1Var2, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0150  */
    /* JADX WARN: Code duplicated, block: B:107:0x015d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0167  */
    /* JADX WARN: Code duplicated, block: B:112:0x016d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0187  */
    /* JADX WARN: Code duplicated, block: B:116:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:121:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x0068  */
    /* JADX WARN: Code duplicated, block: B:42:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:84:0x0100  */
    /* JADX WARN: Code duplicated, block: B:87:0x010e  */
    /* JADX WARN: Code duplicated, block: B:93:0x011b  */
    /* JADX WARN: Code duplicated, block: B:96:0x0122  */
    /* JADX WARN: Code duplicated, block: B:98:0x0128  */
    public static final void o0(final ug ugVar, Modifier modifier, cf cfVar, int i6, Composer composer, final int i7, final int i8) {
        int i9;
        Modifier modifier2;
        cf cfVar2;
        int i10;
        boolean z6;
        Composer composer2;
        final Modifier modifier3;
        final cf cfVar3;
        final int i11;
        d3 d3VarF;
        Modifier modifier4;
        cf cfVarA;
        int i12;
        cf cfVar4;
        int iC;
        n3<Boolean> n3VarN;
        Object objO;
        Composer.Companion companion;
        z1 z1Var;
        int i13;
        boolean z7;
        Object objO2;
        p005g1.i iVar;
        boolean z8;
        boolean z9;
        Object objO3;
        cf cfVar5;
        Modifier modifier5;
        Composer composerD = composer.D(-619286452);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = ((i7 & 8) == 0 ? composerD.changed(ugVar) : composerD.R(ugVar) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i14 = i8 & 2;
        if (i14 == 0) {
            if ((i7 & 48) == 0) {
                modifier2 = modifier;
                i9 |= composerD.changed(modifier2) ? 32 : 16;
            }
            if ((i7 & 384) == 0) {
                if ((i8 & 4) == 0) {
                    cfVar2 = cfVar;
                    int i15 = composerD.changed(cfVar2) ? 256 : 128;
                    i9 |= i15;
                } else {
                    cfVar2 = cfVar;
                }
                i9 |= i15;
            } else {
                cfVar2 = cfVar;
            }
            if ((i7 & 3072) == 0) {
                if ((i8 & 8) == 0) {
                    i10 = i6;
                    int i16 = composerD.z(i10) ? 2048 : 1024;
                    i9 |= i16;
                } else {
                    i10 = i6;
                }
                i9 |= i16;
            } else {
                i10 = i6;
            }
            if ((i9 & 1171) != 1170) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i7 & 1) != 0 || composerD.s()) {
                    if (i14 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 4) != 0) {
                        cfVarA = df.f13009a.a(composerD, 6);
                        i9 &= -897;
                    } else {
                        cfVarA = cfVar2;
                    }
                    if ((i8 & 8) != 0) {
                        i12 = i9 & (-7169);
                        cfVar4 = cfVarA;
                        iC = df.f13009a.c(composerD, 6);
                    } else {
                        i12 = i9;
                        cfVar4 = cfVarA;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(-619286452, i12, -1, "androidx.compose.material3.TimePicker (TimePicker.kt:224)");
                    }
                    n3VarN = h1.h.n(false, false, false, composerD, 0, 7);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = new z1();
                        composerD.I(objO);
                    }
                    z1Var = (z1) objO;
                    i13 = i12 & 14;
                    if (i13 != 4 || ((i12 & 8) != 0 && composerD.changed(ugVar))) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    objO2 = composerD.O();
                    if (z7 || objO2 == companion.a()) {
                        objO2 = new p005g1.i(ugVar, z1Var);
                        composerD.I(objO2);
                    }
                    iVar = (p005g1.i) objO2;
                    Integer numValueOf = Integer.valueOf(ugVar.a());
                    Integer numValueOf2 = Integer.valueOf(ugVar.f());
                    boolean zR = composerD.R(z1Var) | composerD.R(iVar);
                    if (i13 != 4 || ((i12 & 8) != 0 && composerD.R(ugVar))) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zR | z8;
                    objO3 = composerD.O();
                    if (z9 || objO3 == companion.a()) {
                        objO3 = new f(z1Var, iVar, ugVar, null);
                        composerD.I(objO3);
                    }
                    p008k1.Function0.f(numValueOf, numValueOf2, (Function2) objO3, composerD, 0);
                    if (sg.d(iC, sg.INSTANCE.b())) {
                        composerD.v(2017551219);
                        cfVar5 = cfVar4;
                        modifier5 = modifier4;
                        C0(iVar, modifier5, cfVar5, !p0(n3VarN), composerD, i12 & 1008, 0);
                        composer2 = composerD;
                        composer2.t();
                    } else {
                        cfVar5 = cfVar4;
                        modifier5 = modifier4;
                        composerD.v(2017750673);
                        g0(iVar, modifier5, cfVar5, !p0(n3VarN), composerD, i12 & 1008, 0);
                        composer2 = composerD;
                        composer2.t();
                    }
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    cfVar3 = cfVar5;
                    i11 = iC;
                } else {
                    composerD.r();
                    if ((i8 & 4) != 0) {
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        i9 &= -7169;
                    }
                    i12 = i9;
                    modifier4 = modifier2;
                    cfVar4 = cfVar2;
                }
                iC = i10;
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(-619286452, i12, -1, "androidx.compose.material3.TimePicker (TimePicker.kt:224)");
                }
                n3VarN = h1.h.n(false, false, false, composerD, 0, 7);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = new z1();
                    composerD.I(objO);
                }
                z1Var = (z1) objO;
                i13 = i12 & 14;
                if (i13 != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                objO2 = composerD.O();
                if (z7) {
                    objO2 = new p005g1.i(ugVar, z1Var);
                    composerD.I(objO2);
                } else {
                    objO2 = new p005g1.i(ugVar, z1Var);
                    composerD.I(objO2);
                }
                iVar = (p005g1.i) objO2;
                Integer numValueOf3 = Integer.valueOf(ugVar.a());
                Integer numValueOf4 = Integer.valueOf(ugVar.f());
                boolean zR2 = composerD.R(z1Var) | composerD.R(iVar);
                if (i13 != 4) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                z9 = zR2 | z8;
                objO3 = composerD.O();
                if (z9) {
                    objO3 = new f(z1Var, iVar, ugVar, null);
                    composerD.I(objO3);
                } else {
                    objO3 = new f(z1Var, iVar, ugVar, null);
                    composerD.I(objO3);
                }
                p008k1.Function0.f(numValueOf3, numValueOf4, (Function2) objO3, composerD, 0);
                if (sg.d(iC, sg.INSTANCE.b())) {
                    composerD.v(2017551219);
                    cfVar5 = cfVar4;
                    modifier5 = modifier4;
                    C0(iVar, modifier5, cfVar5, !p0(n3VarN), composerD, i12 & 1008, 0);
                    composer2 = composerD;
                    composer2.t();
                } else {
                    cfVar5 = cfVar4;
                    modifier5 = modifier4;
                    composerD.v(2017750673);
                    g0(iVar, modifier5, cfVar5, !p0(n3VarN), composerD, i12 & 1008, 0);
                    composer2 = composerD;
                    composer2.t();
                }
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier5;
                cfVar3 = cfVar5;
                i11 = iC;
            } else {
                composer2 = composerD;
                composer2.r();
                modifier3 = modifier2;
                cfVar3 = cfVar2;
                i11 = i10;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.ef
                    public final Object invoke(Object obj, Object obj2) {
                        return lg.q0(ugVar, modifier3, cfVar3, i11, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        modifier2 = modifier;
        if ((i7 & 384) == 0) {
            if ((i8 & 4) == 0) {
                cfVar2 = cfVar;
                if (composerD.changed(cfVar2)) {
                }
                i9 |= i15;
            } else {
                cfVar2 = cfVar;
            }
            i9 |= i15;
        } else {
            cfVar2 = cfVar;
        }
        if ((i7 & 3072) == 0) {
            if ((i8 & 8) == 0) {
                i10 = i6;
                if (composerD.z(i10)) {
                }
                i9 |= i16;
            } else {
                i10 = i6;
            }
            i9 |= i16;
        } else {
            i10 = i6;
        }
        if ((i9 & 1171) != 1170) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i7 & 1) != 0) {
                if (i14 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 4) != 0) {
                    cfVarA = df.f13009a.a(composerD, 6);
                    i9 &= -897;
                } else {
                    cfVarA = cfVar2;
                }
                if ((i8 & 8) != 0) {
                    i12 = i9 & (-7169);
                    cfVar4 = cfVarA;
                    iC = df.f13009a.c(composerD, 6);
                } else {
                    i12 = i9;
                    cfVar4 = cfVarA;
                    iC = i10;
                }
            } else {
                if (i14 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 4) != 0) {
                    cfVarA = df.f13009a.a(composerD, 6);
                    i9 &= -897;
                } else {
                    cfVarA = cfVar2;
                }
                if ((i8 & 8) != 0) {
                    i12 = i9 & (-7169);
                    cfVar4 = cfVarA;
                    iC = df.f13009a.c(composerD, 6);
                } else {
                    i12 = i9;
                    cfVar4 = cfVarA;
                    iC = i10;
                }
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-619286452, i12, -1, "androidx.compose.material3.TimePicker (TimePicker.kt:224)");
            }
            n3VarN = h1.h.n(false, false, false, composerD, 0, 7);
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new z1();
                composerD.I(objO);
            }
            z1Var = (z1) objO;
            i13 = i12 & 14;
            if (i13 != 4) {
                z7 = true;
            } else {
                z7 = true;
            }
            objO2 = composerD.O();
            if (z7) {
                objO2 = new p005g1.i(ugVar, z1Var);
                composerD.I(objO2);
            } else {
                objO2 = new p005g1.i(ugVar, z1Var);
                composerD.I(objO2);
            }
            iVar = (p005g1.i) objO2;
            Integer numValueOf5 = Integer.valueOf(ugVar.a());
            Integer numValueOf6 = Integer.valueOf(ugVar.f());
            boolean zR3 = composerD.R(z1Var) | composerD.R(iVar);
            if (i13 != 4) {
                z8 = true;
            } else {
                z8 = true;
            }
            z9 = zR3 | z8;
            objO3 = composerD.O();
            if (z9) {
                objO3 = new f(z1Var, iVar, ugVar, null);
                composerD.I(objO3);
            } else {
                objO3 = new f(z1Var, iVar, ugVar, null);
                composerD.I(objO3);
            }
            p008k1.Function0.f(numValueOf5, numValueOf6, (Function2) objO3, composerD, 0);
            if (sg.d(iC, sg.INSTANCE.b())) {
                composerD.v(2017551219);
                cfVar5 = cfVar4;
                modifier5 = modifier4;
                C0(iVar, modifier5, cfVar5, !p0(n3VarN), composerD, i12 & 1008, 0);
                composer2 = composerD;
                composer2.t();
            } else {
                cfVar5 = cfVar4;
                modifier5 = modifier4;
                composerD.v(2017750673);
                g0(iVar, modifier5, cfVar5, !p0(n3VarN), composerD, i12 & 1008, 0);
                composer2 = composerD;
                composer2.t();
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier5;
            cfVar3 = cfVar5;
            i11 = iC;
        } else {
            composer2 = composerD;
            composer2.r();
            modifier3 = modifier2;
            cfVar3 = cfVar2;
            i11 = i10;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.ef
                public final Object invoke(Object obj, Object obj2) {
                    return lg.q0(ugVar, modifier3, cfVar3, i11, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean p0(n3<Boolean> n3Var) {
        return n3Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q0(ug ugVar, Modifier modifier, cf cfVar, int i6, int i7, int i8, Composer composer, int i9) {
        o0(ugVar, modifier, cfVar, i6, composer, k2.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(final Modifier modifier, final int i6, final ug ugVar, final int i7, final cf cfVar, Composer composer, final int i8) {
        int i9;
        Composer composer2;
        int iA;
        Composer composerD = composer.D(-1148055889);
        if ((i8 & 6) == 0) {
            i9 = (composerD.changed(modifier) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= composerD.z(i6) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= (i8 & 512) == 0 ? composerD.changed(ugVar) : composerD.R(ugVar) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= composerD.z(i7) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= composerD.changed(cfVar) ? 16384 : 8192;
        }
        if (composerD.g((i9 & 9363) != 9362, i9 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1148055889, i9, -1, "androidx.compose.material3.TimeSelector (TimePicker.kt:1403)");
            }
            boolean zF = tg.f(ugVar.c(), i7);
            if (tg.f(i7, tg.INSTANCE.a())) {
                a2.Companion companion = a2.INSTANCE;
                iA = a2.a(ra.N);
            } else {
                a2.Companion companion2 = a2.INSTANCE;
                iA = a2.a(ra.P);
            }
            final String strB = b2.b(iA, composerD, 0);
            long jG = cfVar.g(zF);
            long jH = cfVar.h(zF);
            boolean zChanged = composerD.changed(strB);
            Object objO = composerD.O();
            if (zChanged || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.jf
                    public final Object invoke(Object obj) {
                        return lg.s0(strB, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            Modifier modifierE = u.e(modifier, true, (Function1) objO);
            x1 x1VarI = bc.i(v0.f18219a.v(), composerD, 6);
            boolean z6 = ((i9 & 7168) == 2048) | ((i9 & 896) == 256 || ((i9 & 512) != 0 && composerD.R(ugVar)));
            Object objO2 = composerD.O();
            if (z6 || objO2 == Composer.INSTANCE.a()) {
                objO2 = new Function0() { // from class: g1.kf
                    public final Object invoke() {
                        return lg.t0(i7, ugVar);
                    }
                };
                composerD.I(objO2);
            }
            composer2 = composerD;
            pd.d(zF, (Function0) objO2, modifierE, false, x1VarI, jG, 0L, 0.0f, 0.0f, null, null, s1.v.e(-1477282471, true, new g(i7, ugVar, i6, jH), composerD, 54), composer2, 0, 48, 1992);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.lf
                public final Object invoke(Object obj, Object obj2) {
                    return lg.u0(modifier, i6, ugVar, i7, cfVar, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(String str, f0 f0Var) {
        p004d3.d0.m0(f0Var, p004d3.j.INSTANCE.f());
        p004d3.d0.d0(f0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(int i6, ug ugVar) {
        if (!tg.f(i6, ugVar.c())) {
            ugVar.b(i6);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(Modifier modifier, int i6, ug ugVar, int i7, cf cfVar, int i8, Composer composer, int i9) {
        r0(modifier, i6, ugVar, i7, cfVar, composer, k2.a(i8 | 1));
        return Unit.INSTANCE;
    }

    private static final void v0(final boolean z6, final x1 x1Var, final Function0<Unit> function0, final cf cfVar, final Function3<? super e3, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6) {
        int i7;
        Composer composer2;
        Composer composerD = composer.D(1523811083);
        if ((i6 & 6) == 0) {
            i7 = (composerD.w(z6) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(x1Var) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= composerD.R(function0) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= composerD.changed(cfVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.R(function3) ? 16384 : 8192;
        }
        if (composerD.g((i7 & 9363) != 9362, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1523811083, i7, -1, "androidx.compose.material3.ToggleItem (TimePicker.kt:1359)");
            }
            long jF = cfVar.f(z6);
            long jE = cfVar.e(z6);
            Modifier modifierF = g3.f(y1.p.a(Modifier.INSTANCE, z6 ? 0.0f : 1.0f), 0.0f, 1, null);
            boolean z7 = (i7 & 14) == 4;
            Object objO = composerD.O();
            if (z7 || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.zf
                    public final Object invoke(Object obj) {
                        return lg.w0(z6, (f0) obj);
                    }
                };
                composerD.I(objO);
            }
            C0341z0.m(function0, u.f(modifierF, false, (Function1) objO, 1, null), false, x1Var, s0.f14739a.w(jE, jF, 0L, 0L, composerD, 24576, 12), null, null, o2.e(u3.h.h(0)), null, function3, composerD, ((i7 >> 6) & 14) | 12582912 | ((i7 << 6) & 7168) | ((i7 << 15) & 1879048192), 356);
            composer2 = composerD;
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composer2 = composerD;
            composer2.r();
        }
        d3 d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.ag
                public final Object invoke(Object obj, Object obj2) {
                    return lg.x0(z6, x1Var, function0, cfVar, function3, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(boolean z6, f0 f0Var) {
        p004d3.d0.n0(f0Var, z6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(boolean z6, x1 x1Var, Function0 function0, cf cfVar, Function3 function3, int i6, Composer composer, int i7) {
        v0(z6, x1Var, function0, cfVar, function3, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final void y0(final ug ugVar, final cf cfVar, Composer composer, final int i6) {
        int i7;
        Composer composerD = composer.D(2054675515);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? composerD.changed(ugVar) : composerD.R(ugVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= composerD.changed(cfVar) ? 32 : 16;
        }
        if (composerD.g((i7 & 19) != 18, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(2054675515, i7, -1, "androidx.compose.material3.VerticalClockDisplay (TimePicker.kt:1153)");
            }
            androidx.compose.foundation.layout.i.f fVarE = androidx.compose.foundation.layout.i.f3440a.e();
            Modifier.Companion companion = Modifier.INSTANCE;
            y1.e.Companion companion2 = y1.e.INSTANCE;
            d0 d0VarB = b3.b(fVarE, companion2.l(), composerD, 6);
            int iA = p008k1.g.a(composerD, 0);
            p008k1.c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, companion);
            w2.g.Companion companion3 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion3.a();
            if (composerD.E() == null) {
                p008k1.g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A);
            } else {
                composerD.j();
            }
            Composer composerA = q3.a(composerD);
            q3.b(composerA, d0VarB, companion3.e());
            q3.b(composerA, c0VarI, companion3.g());
            Function2<w2.g, Integer, Unit> function2B = companion3.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion3.f());
            f3 f3Var = f3.f3382a;
            H(ugVar, cfVar, composerD, i7 & 126);
            if (ugVar.getIs24hour()) {
                composerD.v(1364727499);
                composerD.t();
            } else {
                composerD.v(1364287361);
                Modifier modifierR = o2.r(companion, f13961m, 0.0f, 0.0f, 0.0f, 14, null);
                d0 d0VarI = androidx.compose.foundation.layout.p.i(companion2.o(), false);
                int iA2 = p008k1.g.a(composerD, 0);
                p008k1.c0 c0VarI2 = composerD.i();
                Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierR);
                Function0<w2.g> function0A2 = companion3.a();
                if (composerD.E() == null) {
                    p008k1.g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A2);
                } else {
                    composerD.j();
                }
                Composer composerA2 = q3.a(composerD);
                q3.b(composerA2, d0VarI, companion3.e());
                q3.b(composerA2, c0VarI2, companion3.g());
                Function2<w2.g, Integer, Unit> function2B2 = companion3.b();
                if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                    composerA2.I(Integer.valueOf(iA2));
                    composerA2.e(Integer.valueOf(iA2), function2B2);
                }
                q3.b(composerA2, modifierE2, companion3.f());
                androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
                v0 v0Var = v0.f18219a;
                int i8 = i7 << 3;
                A0(g3.t(companion, v0Var.t(), v0Var.s()), ugVar, cfVar, composerD, 6 | (i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i8 & 896));
                composerD.l();
                composerD.t();
            }
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.hg
                public final Object invoke(Object obj, Object obj2) {
                    return lg.z0(ugVar, cfVar, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z0(ug ugVar, cf cfVar, int i6, Composer composer, int i7) {
        y0(ugVar, cfVar, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
