package p004i1;

import a0.k;
import a0.l1;
import androidx.collection.p;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.c3;
import androidx.compose.foundation.layout.f3;
import androidx.compose.foundation.layout.g3;
import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.layout.p2;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.q0;
import androidx.compose.material3.ClockDialModifier;
import androidx.compose.ui.graphics.x;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.o;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import h2.l;
import j1.a2;
import j2.c;
import j3.TextStyle;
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
import m1.b0;
import m1.w0;
import m1.x0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p002g3.g0;
import p002g3.u;
import p008n1.b2;
import p008n1.b3;
import p008n1.h0;
import p008n1.i0;
import p008n1.j4;
import p008n1.q4;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.x2;
import p008n1.z4;
import u3.LineHeightStyle;
import x1.z;
import x2.c0;
import x2.d0;
import x2.e0;
import x2.r;
import x3.n;
import x3.s;
import x3.t;
import z2.z1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a3\u0010\u0018\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001aJ\u0010\u001e\u001a\u00020\b*\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\u001f\u001a3\u0010 \u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u001a2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000eH\u0001¢\u0006\u0004\b \u0010!\u001a3\u0010\"\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u001a2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\"\u0010!\u001a\u001f\u0010#\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010%\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b%\u0010$\u001a\u001f\u0010&\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b&\u0010$\u001a'\u0010'\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b'\u0010(\u001a'\u0010)\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b)\u0010(\u001a?\u0010/\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0003¢\u0006\u0004\b/\u00100\u001aN\u00109\u001a\u00020\b2\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020,2\f\u00104\u001a\b\u0012\u0004\u0012\u00020\b032\u0006\u0010\u0005\u001a\u00020\u00042\u0017\u00108\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\b05¢\u0006\u0002\b7H\u0003¢\u0006\u0004\b9\u0010:\u001a\u0017\u0010;\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b;\u0010<\u001a7\u0010@\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010?\u001a\u00020>2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b@\u0010A\u001a/\u0010B\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u000eH\u0001¢\u0006\u0004\bB\u0010C\u001a#\u0010D\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\bD\u0010E\u001a/\u0010F\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u001a2\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u000eH\u0003¢\u0006\u0004\bF\u0010G\u001a1\u0010I\u001a\u00020\b2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010H\u001a\u00020\u00122\f\u00108\u001a\b\u0012\u0004\u0012\u00020\b03H\u0003¢\u0006\u0004\bI\u0010J\u001a'\u0010M\u001a\u00020L2\u0006\u0010?\u001a\u00020>2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000bH\u0001¢\u0006\u0004\bM\u0010N\u001a/\u0010S\u001a\u00020\u00122\u0006\u0010O\u001a\u00020\u00122\u0006\u0010P\u001a\u00020\u00122\u0006\u0010Q\u001a\u00020\u000b2\u0006\u0010R\u001a\u00020\u000bH\u0002¢\u0006\u0004\bS\u0010T\u001a\u001f\u0010U\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\bU\u0010V\"\u0014\u0010X\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010I\"\u0014\u0010Z\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010I\"\u0014\u0010]\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010I\"\u0014\u0010_\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010I\"\u0014\u0010a\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010I\"\u0014\u0010c\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010I\"\u0014\u0010e\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010I\"\u0014\u0010g\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010I\"\u0014\u0010i\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010I\"\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010l\"\u0014\u0010o\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010l\"\u0014\u0010q\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010l\"\u0014\u0010s\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\br\u0010I\"\u0014\u0010u\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010I\"\u0014\u0010w\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bv\u0010I\"\u0014\u0010y\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010I\"\u001a\u0010}\u001a\u00020[8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010I\u001a\u0004\b{\u0010|\"\u0016\u0010\u0080\u0001\u001a\u00020\u000e*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b~\u0010\u007f\"\u001b\u0010\u0083\u0001\u001a\u00020\u000b*\u00020\u00008@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u001c\u0010\u0087\u0001\u001a\u00030\u0084\u0001*\u00020\u001a8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u001f\u0010\u008c\u0001\u001a\u00020\u00068AX\u0080\u0004¢\u0006\u0010\u0012\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001¨\u0006\u0096\u0001²\u0006\r\u0010\u008d\u0001\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u0010\u0010\u008f\u0001\u001a\u00030\u008e\u00018\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0090\u0001\u001a\u00030\u008e\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0017\u001a\u00030\u0091\u00018\n@\nX\u008a\u008e\u0002²\u0006\u000f\u0010\u0092\u0001\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0094\u0001\u001a\u00030\u0093\u00018\n@\nX\u008a\u008e\u0002²\u0006\r\u0010\u0095\u0001\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, d2 = {"Li1/ci;", "state", "Landroidx/compose/ui/e;", "modifier", "Li1/lg;", "colors", "Li1/ai;", "layoutType", "", "o0", "(Li1/ci;Landroidx/compose/ui/e;Li1/lg;ILn1/m;II)V", "", "initialHour", "initialMinute", "", "is24Hour", "k1", "(IIZLn1/m;II)Li1/ci;", "", "x", "y", "maxDist", "Lx3/n;", "center", "h1", "(Li1/ci;FFFJ)V", "Li1/i;", "autoSwitchToMinute", "La0/k;", "animationSpec", "j1", "(Li1/i;FFFZJLa0/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C0", "(Li1/i;Landroidx/compose/ui/e;Li1/lg;ZLn1/m;II)V", "g0", "c0", "(Li1/ci;Li1/lg;Ln1/m;I)V", "y0", "H", "e0", "(Landroidx/compose/ui/e;Li1/ci;Li1/lg;Ln1/m;I)V", "A0", "Lx2/d0;", "measurePolicy", "Landroidx/compose/ui/graphics/x1;", "startShape", "endShape", "j0", "(Landroidx/compose/ui/e;Li1/ci;Li1/lg;Lx2/d0;Landroidx/compose/ui/graphics/x1;Landroidx/compose/ui/graphics/x1;Ln1/m;I)V", "checked", "shape", "Lkotlin/Function0;", "onClick", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f3;", "Lkotlin/ExtensionFunctionType;", "content", "v0", "(ZLandroidx/compose/ui/graphics/x1;Lkotlin/jvm/functions/Function0;Li1/lg;Lkotlin/jvm/functions/Function3;Ln1/m;I)V", "Z", "(Landroidx/compose/ui/e;Ln1/m;I)V", "value", "Li1/bi;", "selection", "r0", "(Landroidx/compose/ui/e;ILi1/ci;ILi1/lg;Ln1/m;I)V", "J", "(Landroidx/compose/ui/e;Li1/i;Li1/lg;ZLn1/m;I)V", "a1", "(Landroidx/compose/ui/e;Li1/i;Li1/lg;)Landroidx/compose/ui/e;", "L", "(Landroidx/compose/ui/e;Li1/i;IZLn1/m;I)V", "radiusToSizeRatio", "F", "(Landroidx/compose/ui/e;FLkotlin/jvm/functions/Function2;Ln1/m;II)V", "number", "", "i1", "(IZILn1/m;I)Ljava/lang/String;", "x1", "y1", "x2", "y2", "Z0", "(FFII)F", "Y0", "(FF)F", "a", "OuterCircleToSizeRatio", "b", "InnerCircleToSizeRatio", "Lx3/h;", "c", "ClockDisplayBottomMargin", "d", "ClockFaceBottomMargin", "e", "DisplaySeparatorWidth", "f", "SupportLabelTop", "g", "TimeInputBottomPadding", "h", "MaxDistance", "i", "MinimumInteractiveSize", "Landroidx/collection/p;", "j", "Landroidx/collection/p;", "Minutes", "k", "Hours", "l", "ExtraHours", "m", "PeriodToggleMargin", "n", "TimePickerMaxHeight", "o", "TimePickerMidHeight", "p", "ClockDialMidContainerSize", "q", "c1", "()F", "ClockDialMinContainerSize", "g1", "(Li1/ci;)Z", "isPm", "e1", "(Li1/ci;)I", "hourForDisplay", "Lx3/j;", "f1", "(Li1/i;)J", "selectorPos", "d1", "(Ln1/m;I)I", "getDefaultTimePickerLayoutType$annotations", "()V", "defaultTimePickerLayoutType", "a11yServicesEnabled", "Lo3/t0;", "hourValue", "minuteValue", "Lh2/e;", "parentCenter", "Lh2/g;", "boundsInParent", "selected", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 12 Strings.android.kt\nandroidx/compose/material3/internal/Strings$Companion\n+ 13 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 14 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 15 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 16 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 17 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 18 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 19 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 20 IntList.kt\nandroidx/collection/IntList\n*L\n1#1,2144:1\n1282#2,6:2145\n1282#2,6:2151\n1282#2,6:2157\n1282#2,6:2163\n1282#2,6:2194\n1282#2,6:2241\n1282#2,6:2288\n1282#2,6:2294\n1282#2,6:2300\n1282#2,6:2306\n1282#2,6:2560\n1282#2,6:2566\n1282#2,6:2573\n1282#2,6:2606\n1282#2,6:2612\n1282#2,6:2621\n1282#2,6:2629\n1282#2,6:2677\n1282#2,6:2683\n1282#2,6:2691\n1282#2,6:2697\n1282#2,6:2703\n1282#2,3:2716\n1285#2,3:2720\n1282#2,6:2723\n1282#2,6:2729\n1282#2,6:2735\n1282#2,6:2777\n1282#2,6:2787\n1282#2,6:2793\n1282#2,6:2875\n1282#2,6:2886\n1282#2,6:2898\n1282#2,6:2904\n63#3:2169\n58#3,9:2170\n66#3:2179\n66#3:2180\n52#3:2181\n49#3:2183\n66#3:2184\n60#3:2185\n49#3:2186\n66#3:2187\n60#3:2188\n49#3:2189\n63#3:2974\n63#3:2976\n113#4:2182\n188#4:2190\n113#4:2627\n113#4:2973\n113#4:2975\n113#4:2977\n113#4:2978\n113#4:2979\n113#4:2980\n113#4:2981\n113#4:2982\n113#4:2983\n113#4:2991\n113#4:2992\n113#4:2993\n113#4:2994\n113#4:2995\n53#5,3:2191\n53#5,3:2952\n53#5,3:2956\n53#5,3:2969\n87#6:2200\n84#6,9:2201\n94#6:2240\n87#6:2394\n83#6,10:2395\n94#6:2476\n87#6:2799\n84#6,9:2800\n94#6:2897\n79#7,6:2210\n86#7,3:2225\n89#7,2:2234\n93#7:2239\n79#7,6:2257\n86#7,3:2272\n89#7,2:2281\n93#7:2286\n79#7,6:2322\n86#7,3:2337\n89#7,2:2346\n79#7,6:2359\n86#7,3:2374\n89#7,2:2383\n93#7:2388\n93#7:2392\n79#7,6:2405\n86#7,3:2420\n89#7,2:2429\n79#7,6:2442\n86#7,3:2457\n89#7,2:2466\n93#7:2471\n93#7:2475\n79#7,6:2488\n86#7,3:2503\n89#7,2:2512\n79#7,6:2525\n86#7,3:2540\n89#7,2:2549\n93#7:2554\n93#7:2558\n79#7,6:2579\n86#7,3:2594\n89#7,2:2603\n93#7:2620\n79#7,6:2644\n86#7,3:2659\n89#7,2:2668\n93#7:2673\n79#7,6:2750\n86#7,3:2765\n89#7,2:2774\n93#7:2785\n79#7,6:2809\n86#7,3:2824\n89#7,2:2833\n79#7,6:2848\n86#7,3:2863\n89#7,2:2872\n93#7:2884\n93#7:2896\n79#7,6:2910\n86#7,3:2925\n89#7,2:2934\n93#7:2939\n347#8,9:2216\n356#8,3:2236\n347#8,9:2263\n356#8,3:2283\n347#8,9:2328\n356#8:2348\n347#8,9:2365\n356#8,3:2385\n357#8,2:2390\n347#8,9:2411\n356#8:2431\n347#8,9:2448\n356#8,3:2468\n357#8,2:2473\n347#8,9:2494\n356#8:2514\n347#8,9:2531\n356#8,3:2551\n357#8,2:2556\n347#8,9:2585\n356#8:2605\n357#8,2:2618\n347#8,9:2650\n356#8,3:2670\n347#8,9:2756\n356#8:2776\n357#8,2:2783\n347#8,9:2815\n356#8:2835\n347#8,9:2854\n356#8:2874\n357#8,2:2882\n357#8,2:2894\n347#8,9:2916\n356#8,3:2936\n4206#9,6:2228\n4206#9,6:2275\n4206#9,6:2340\n4206#9,6:2377\n4206#9,6:2423\n4206#9,6:2460\n4206#9,6:2506\n4206#9,6:2543\n4206#9,6:2597\n4206#9,6:2662\n4206#9,6:2768\n4206#9,6:2827\n4206#9,6:2866\n4206#9,6:2928\n99#10:2247\n96#10,9:2248\n106#10:2287\n99#10:2312\n96#10,9:2313\n106#10:2393\n99#10:2477\n95#10,10:2478\n106#10:2559\n70#11:2349\n67#11,9:2350\n77#11:2389\n70#11:2432\n67#11,9:2433\n77#11:2472\n70#11:2515\n67#11,9:2516\n77#11:2555\n70#11:2635\n68#11,8:2636\n77#11:2674\n70#11:2741\n68#11,8:2742\n77#11:2786\n70#11:2838\n67#11,9:2839\n77#11:2885\n210#12:2572\n216#12:2675\n213#12:2676\n237#12:2836\n234#12:2837\n228#12:2892\n231#12:2893\n222#12:2940\n225#12:2941\n219#12:2942\n75#13:2628\n75#13:2689\n75#13:2881\n1#14:2690\n607#15:2709\n604#15,6:2710\n605#16:2719\n110#17:2943\n85#18:2944\n85#18:2945\n117#18,2:2946\n85#18:2948\n117#18,2:2949\n85#18:2959\n117#18,2:2960\n85#18:2962\n117#18,2:2963\n85#18:2965\n117#18,2:2966\n85#18:2972\n30#19:2951\n30#19:2955\n30#19:2968\n65#20:2984\n237#20,6:2985\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt\n*L\n227#1:2145,6\n229#1:2151,6\n231#1:2157,6\n590#1:2163,6\n960#1:2194,6\n983#1:2241,6\n1003#1:2288,6\n1006#1:2294,6\n1008#1:2300,6\n1010#1:2306,6\n1208#1:2560,6\n1254#1:2566,6\n1311#1:2573,6\n1322#1:2606,6\n1340#1:2612,6\n1366#1:2621,6\n1391#1:2629,6\n1419#1:2677,6\n1423#1:2683,6\n1732#1:2691,6\n1733#1:2697,6\n1734#1:2703,6\n1735#1:2716,3\n1735#1:2720,3\n1745#1:2723,6\n1758#1:2729,6\n1766#1:2735,6\n1785#1:2777,6\n1868#1:2787,6\n1869#1:2793,6\n1909#1:2875,6\n1949#1:2886,6\n1963#1:2898,6\n1980#1:2904,6\n933#1:2169\n934#1:2170,9\n937#1:2179\n939#1:2180\n941#1:2181\n944#1:2183\n945#1:2184\n945#1:2185\n945#1:2186\n946#1:2187\n946#1:2188\n946#1:2189\n2066#1:2974\n2067#1:2976\n942#1:2182\n948#1:2190\n1367#1:2627\n2066#1:2973\n2067#1:2975\n2068#1:2977\n2069#1:2978\n2070#1:2979\n2072#1:2980\n2073#1:2981\n2074#1:2982\n2075#1:2983\n2080#1:2991\n2082#1:2992\n2083#1:2993\n2084#1:2994\n2085#1:2995\n948#1:2191,3\n1662#1:2952,3\n1691#1:2956,3\n1748#1:2969,3\n959#1:2200\n959#1:2201,9\n959#1:2240\n1135#1:2394\n1135#1:2395,10\n1135#1:2476\n1877#1:2799\n1877#1:2800,9\n1877#1:2897\n959#1:2210,6\n959#1:2225,3\n959#1:2234,2\n959#1:2239\n982#1:2257,6\n982#1:2272,3\n982#1:2281,2\n982#1:2286\n1018#1:2322,6\n1018#1:2337,3\n1018#1:2346,2\n1121#1:2359,6\n1121#1:2374,3\n1121#1:2383,2\n1121#1:2388\n1018#1:2392\n1135#1:2405,6\n1135#1:2420,3\n1135#1:2429,2\n1138#1:2442,6\n1138#1:2457,3\n1138#1:2466,2\n1138#1:2471\n1135#1:2475\n1155#1:2488,6\n1155#1:2503,3\n1155#1:2512,2\n1158#1:2525,6\n1158#1:2540,3\n1158#1:2549,2\n1158#1:2554\n1155#1:2558\n1308#1:2579,6\n1308#1:2594,3\n1308#1:2603,2\n1308#1:2620\n1391#1:2644,6\n1391#1:2659,3\n1391#1:2668,2\n1391#1:2673\n1754#1:2750,6\n1754#1:2765,3\n1754#1:2774,2\n1754#1:2785\n1877#1:2809,6\n1877#1:2824,3\n1877#1:2833,2\n1902#1:2848,6\n1902#1:2863,3\n1902#1:2872,2\n1902#1:2884\n1877#1:2896\n1980#1:2910,6\n1980#1:2925,3\n1980#1:2934,2\n1980#1:2939\n959#1:2216,9\n959#1:2236,3\n982#1:2263,9\n982#1:2283,3\n1018#1:2328,9\n1018#1:2348\n1121#1:2365,9\n1121#1:2385,3\n1018#1:2390,2\n1135#1:2411,9\n1135#1:2431\n1138#1:2448,9\n1138#1:2468,3\n1135#1:2473,2\n1155#1:2494,9\n1155#1:2514\n1158#1:2531,9\n1158#1:2551,3\n1155#1:2556,2\n1308#1:2585,9\n1308#1:2605\n1308#1:2618,2\n1391#1:2650,9\n1391#1:2670,3\n1754#1:2756,9\n1754#1:2776\n1754#1:2783,2\n1877#1:2815,9\n1877#1:2835\n1902#1:2854,9\n1902#1:2874\n1902#1:2882,2\n1877#1:2894,2\n1980#1:2916,9\n1980#1:2936,3\n959#1:2228,6\n982#1:2275,6\n1018#1:2340,6\n1121#1:2377,6\n1135#1:2423,6\n1138#1:2460,6\n1155#1:2506,6\n1158#1:2543,6\n1308#1:2597,6\n1391#1:2662,6\n1754#1:2768,6\n1877#1:2827,6\n1902#1:2866,6\n1980#1:2928,6\n982#1:2247\n982#1:2248,9\n982#1:2287\n1018#1:2312\n1018#1:2313,9\n1018#1:2393\n1155#1:2477\n1155#1:2478,10\n1155#1:2559\n1121#1:2349\n1121#1:2350,9\n1121#1:2389\n1138#1:2432\n1138#1:2433,9\n1138#1:2472\n1158#1:2515\n1158#1:2516,9\n1158#1:2555\n1391#1:2635\n1391#1:2636,8\n1391#1:2674\n1754#1:2741\n1754#1:2742,8\n1754#1:2786\n1902#1:2838\n1902#1:2839,9\n1902#1:2885\n1307#1:2572\n1409#1:2675\n1411#1:2676\n1896#1:2836\n1898#1:2837\n1953#1:2892\n1955#1:2893\n2023#1:2940\n2025#1:2941\n2027#1:2942\n1382#1:2628\n1730#1:2689\n1913#1:2881\n1735#1:2709\n1735#1:2710,6\n1735#1:2719\n2096#1:2943\n226#1:2944\n1003#1:2945\n1003#1:2946,2\n1006#1:2948\n1006#1:2949,2\n1732#1:2959\n1732#1:2960,2\n1733#1:2962\n1733#1:2963,2\n1734#1:2965\n1734#1:2966,2\n1745#1:2972\n1662#1:2951\n1691#1:2955\n1748#1:2968\n2079#1:2984\n2079#1:2985,6\n*E\n"})
public final class th {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f14674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f14677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f14678e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f14679f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f14680g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f14681h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f14682i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final p f14683j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private static final p f14684k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private static final p f14685l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f14686m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f14687n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f14688o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f14689p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f14690q;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n230#2,3:2145\n34#2,6:2148\n233#2:2154\n150#2,3:2155\n34#2,6:2158\n153#2:2164\n117#2,2:2165\n34#2,6:2167\n119#2:2173\n117#2,2:2174\n34#2,6:2176\n119#2:2182\n70#2,6:2183\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$CircularLayout$1$1\n*L\n1985#1:2145,3\n1985#1:2148,6\n1985#1:2154\n1988#1:2155,3\n1988#1:2158,6\n1988#1:2164\n1989#1:2165,2\n1989#1:2167,6\n1989#1:2173\n1990#1:2174,2\n1990#1:2176,6\n1990#1:2182\n1998#1:2183,6\n*E\n"})
    static final class a implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ float f14691a;

        a(float f6) {
            this.f14691a = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(v vVar, List list, v vVar2, long j6, float f6, float f7, v.a aVar) {
            if (vVar != null) {
                v.a.K(aVar, vVar, 0, 0, 0.0f, 4, null);
            }
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                v vVar3 = (v) list.get(i6);
                double d6 = f6;
                double d7 = ((double) (i6 * f7)) - 1.5707963267948966d;
                v.a.K(aVar, vVar3, MathKt.roundToInt((Math.cos(d7) * d6) + ((double) ((x3.b.l(j6) / 2) - (vVar3.getWidth() / 2)))), MathKt.roundToInt((d6 * Math.sin(d7)) + ((double) ((x3.b.k(j6) / 2) - (vVar3.getHeight() / 2)))), 0.0f, 4, null);
            }
            if (vVar2 != null) {
                v.a.K(aVar, vVar2, (x3.b.n(j6) - vVar2.getWidth()) / 2, (x3.b.m(j6) - vVar2.getHeight()) / 2, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        @Override // x2.d0
        public final e0 c(m mVar, List<? extends c0> list, final long j6) {
            c0 c0Var;
            c0 c0Var2;
            final float fK = x3.b.k(j6) * this.f14691a;
            int i6 = 0;
            long jD = x3.b.d(j6, 0, 0, 0, 0, 10, null);
            ArrayList arrayList = new ArrayList(list.size());
            List<? extends c0> list2 = list;
            int size = list2.size();
            for (int i7 = 0; i7 < size; i7++) {
                c0 c0Var3 = list.get(i7);
                c0 c0Var4 = c0Var3;
                if (androidx.compose.ui.layout.i.a(c0Var4) != x7.Selector && androidx.compose.ui.layout.i.a(c0Var4) != x7.InnerCircle) {
                    arrayList.add(c0Var3);
                }
            }
            final ArrayList arrayList2 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i8 = 0; i8 < size2; i8++) {
                arrayList2.add(((c0) arrayList.get(i8)).u0(jD));
            }
            int size3 = list2.size();
            int i9 = 0;
            while (true) {
                if (i9 >= size3) {
                    c0Var = null;
                    break;
                }
                c0Var = list.get(i9);
                if (androidx.compose.ui.layout.i.a(c0Var) == x7.Selector) {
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
                if (androidx.compose.ui.layout.i.a(c0Var2) == x7.InnerCircle) {
                    break;
                }
                i6++;
            }
            c0 c0Var6 = c0Var2;
            final float size5 = 6.2831855f / arrayList2.size();
            v vVarU0 = c0Var5 != null ? c0Var5.u0(jD) : null;
            final v vVarU1 = c0Var6 != null ? c0Var6.u0(jD) : null;
            final v vVar = vVarU0;
            return m.s1(mVar, x3.b.n(j6), x3.b.m(j6), null, new Function1() { // from class: i1.sh
                public final Object invoke(Object obj) {
                    return th.a.b(vVar, arrayList2, vVarU1, j6, fK, size5, (v.a) obj);
                }
            }, 4, null);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2144:1\n99#2:2145\n95#2,10:2146\n106#2:2186\n79#3,6:2156\n86#3,3:2171\n89#3,2:2180\n93#3:2185\n347#4,9:2162\n356#4,3:2182\n4206#5,6:2174\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockDisplayNumbers$1\n*L\n1180#1:2145\n1180#1:2146,10\n1180#1:2186\n1180#1:2156,6\n1180#1:2171,3\n1180#1:2180,2\n1180#1:2185\n1180#1:2162,9\n1180#1:2182,3\n1180#1:2174,6\n*E\n"})
    static final class b implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ci f14692a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ lg f14693b;

        b(ci ciVar, lg lgVar) {
            this.f14692a = ciVar;
            this.f14693b = lgVar;
        }

        public final void a(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-477913269, i6, -1, "androidx.compose.material3.ClockDisplayNumbers.<anonymous> (TimePicker.kt:1179)");
            }
            ci ciVar = this.f14692a;
            lg lgVar = this.f14693b;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarB = c3.b(j.f3631a.j(), b2.e.INSTANCE.l(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarB, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            g3 g3Var = g3.f3568a;
            x0 x0Var = x0.f18321a;
            androidx.compose.ui.e eVarT = i3.t(companion, x0Var.w(), x0Var.u());
            int iE1 = th.e1(ciVar);
            bi.Companion companion3 = bi.INSTANCE;
            th.r0(eVarT, iE1, ciVar, companion3.a(), lgVar, mVar, 3078);
            th.Z(i3.t(companion, th.f14678e, x0Var.s()), mVar, 6);
            th.r0(i3.t(companion, x0Var.w(), x0Var.u()), ciVar.f(), ciVar, companion3.b(), lgVar, mVar, 3078);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n1282#2,6:2145\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1\n*L\n1611#1:2145,6\n*E\n"})
    static final class c implements Function3<p, p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ lg f14694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p004i1.i f14695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f14696c;

        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<p008n1.m, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ lg f14697a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ p f14698b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ p004i1.i f14699c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ boolean f14700d;

            /* JADX INFO: renamed from: i1.th$c$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1\n*L\n1617#1:2145\n1625#1:2146,6\n*E\n"})
            static final class C0186a implements Function2<p008n1.m, Integer, Unit> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ p f14701a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ p004i1.i f14702b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ boolean f14703c;

                /* JADX INFO: renamed from: i1.th$c$a$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
                @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n+ 2 IntList.kt\nandroidx/collection/IntList\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n65#2:2145\n1282#3,6:2146\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockFace$1$2$1$2\n*L\n1640#1:2145\n1644#1:2146,6\n*E\n"})
                static final class C0187a implements Function2<p008n1.m, Integer, Unit> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    final /* synthetic */ p004i1.i f14704a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ boolean f14705b;

                    C0187a(p004i1.i iVar, boolean z5) {
                        this.f14704a = iVar;
                        this.f14705b = z5;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit c(int i6, g0 g0Var) {
                        p002g3.d0.G0(g0Var, 12 + i6);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public final void b(p008n1.m mVar, int i6) throws NoWhenBranchMatchedException {
                        if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                            mVar.n();
                            return;
                        }
                        if (w.P()) {
                            w.Y(-1385767514, i6, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1639)");
                        }
                        int i7 = th.f14685l._size;
                        p004i1.i iVar = this.f14704a;
                        boolean z5 = this.f14705b;
                        for (final int i8 = 0; i8 < i7; i8++) {
                            int iE = th.f14685l.e(i8);
                            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                            boolean zW = mVar.w(i8);
                            Object objN = mVar.N();
                            if (zW || objN == p008n1.m.INSTANCE.a()) {
                                objN = new Function1() { // from class: i1.wh
                                    public final Object invoke(Object obj) {
                                        return th.c.a.C0186a.C0187a.c(i8, (g0) obj);
                                    }
                                };
                                mVar.G(objN);
                            }
                            th.L(u.f(companion, false, (Function1) objN, 1, null), iVar, iE, z5, mVar, 0);
                        }
                        if (w.P()) {
                            w.X();
                        }
                    }

                    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
                        b((p008n1.m) obj, ((Number) obj2).intValue());
                        return Unit.INSTANCE;
                    }
                }

                C0186a(p pVar, p004i1.i iVar, boolean z5) {
                    this.f14701a = pVar;
                    this.f14702b = iVar;
                    this.f14703c = z5;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit c(int i6, g0 g0Var) {
                    p002g3.d0.G0(g0Var, i6 + 1.0f);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void b(p008n1.m mVar, int i6) throws NoWhenBranchMatchedException {
                    if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                        mVar.n();
                        return;
                    }
                    if (w.P()) {
                        w.Y(-596940007, i6, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous>.<anonymous> (TimePicker.kt:1616)");
                    }
                    mVar.s(1866272144);
                    p pVar = this.f14701a;
                    int i7 = pVar._size;
                    p004i1.i iVar = this.f14702b;
                    boolean z5 = this.f14703c;
                    for (final int i8 = 0; i8 < i7; i8++) {
                        int iE = (!iVar.getIs24hour() || bi.f(iVar.c(), bi.INSTANCE.b())) ? pVar.e(i8) : pVar.e(i8) % 12;
                        androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
                        boolean zW = mVar.w(i8);
                        Object objN = mVar.N();
                        if (zW || objN == p008n1.m.INSTANCE.a()) {
                            objN = new Function1() { // from class: i1.vh
                                public final Object invoke(Object obj) {
                                    return th.c.a.C0186a.c(i8, (g0) obj);
                                }
                            };
                            mVar.G(objN);
                        }
                        th.L(u.f(companion, false, (Function1) objN, 1, null), iVar, iE, z5, mVar, 0);
                    }
                    mVar.q();
                    if (bi.f(this.f14702b.c(), bi.INSTANCE.a()) && this.f14702b.getIs24hour()) {
                        mVar.s(2020585964);
                        th.F(androidx.compose.foundation.h.c(i3.r(androidx.compose.ui.layout.i.b(androidx.compose.ui.e.INSTANCE, x7.InnerCircle), x0.f18321a.b()), androidx.compose.ui.graphics.i0.INSTANCE.i(), o0.h.g()), th.f14675b, v1.v.e(-1385767514, true, new C0187a(this.f14702b, this.f14703c), mVar, 54), mVar, 432, 0);
                        mVar.q();
                    } else {
                        mVar.s(2021505641);
                        mVar.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
                    b((p008n1.m) obj, ((Number) obj2).intValue());
                    return Unit.INSTANCE;
                }
            }

            a(lg lgVar, p pVar, p004i1.i iVar, boolean z5) {
                this.f14697a = lgVar;
                this.f14698b = pVar;
                this.f14699c = iVar;
                this.f14700d = z5;
            }

            public final void a(p008n1.m mVar, int i6) {
                if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                    mVar.n();
                    return;
                }
                if (w.P()) {
                    w.Y(-99063847, i6, -1, "androidx.compose.material3.ClockFace.<anonymous>.<anonymous> (TimePicker.kt:1613)");
                }
                h0.c(r2.a().d(androidx.compose.ui.graphics.i0.m(this.f14697a.a(false))), v1.v.e(-596940007, true, new C0186a(this.f14698b, this.f14699c, this.f14700d), mVar, 54), mVar, x2.f19194i | 48);
                if (w.P()) {
                    w.X();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((p008n1.m) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }
        }

        c(lg lgVar, p004i1.i iVar, boolean z5) {
            this.f14694a = lgVar;
            this.f14695b = iVar;
            this.f14696c = z5;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(g0 g0Var) {
            p002g3.d0.a0(g0Var);
            return Unit.INSTANCE;
        }

        public final void b(p pVar, p008n1.m mVar, int i6) {
            if (w.P()) {
                w.Y(747010833, i6, -1, "androidx.compose.material3.ClockFace.<anonymous> (TimePicker.kt:1609)");
            }
            androidx.compose.ui.e eVarR = i3.r(androidx.compose.ui.e.INSTANCE, x0.f18321a.b());
            Object objN = mVar.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.uh
                    public final Object invoke(Object obj) {
                        return th.c.c((g0) obj);
                    }
                };
                mVar.G(objN);
            }
            th.F(u.f(eVarR, false, (Function1) objN, 1, null), th.f14674a, v1.v.e(-99063847, true, new a(this.f14694a, pVar, this.f14695b, this.f14696c), mVar, 54), mVar, 432, 0);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            b((p) obj, (p008n1.m) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt$ClockText$2$1$1$1", f = "TimePicker.kt", i = {}, l = {1769}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockText$2$1$1$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$ClockText$2$1$1$1\n*L\n1770#1:2145\n1771#1:2148\n1770#1:2146\n1771#1:2149\n1770#1:2147\n1771#1:2150\n*E\n"})
    static final class d extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14706o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p004i1.i f14707p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ float f14708q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ boolean f14709r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ b2<h2.e> f14710s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ b2<n> f14711t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(p004i1.i iVar, float f6, boolean z5, b2<h2.e> b2Var, b2<n> b2Var2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f14707p = iVar;
            this.f14708q = f6;
            this.f14709r = z5;
            this.f14710s = b2Var;
            this.f14711t = b2Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f14707p, this.f14708q, this.f14709r, this.f14710s, this.f14711t, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14706o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                p004i1.i iVar = this.f14707p;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (th.M(this.f14710s) >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (th.M(this.f14710s) & 4294967295L));
                float f6 = this.f14708q;
                boolean z5 = this.f14709r;
                long jO = th.O(this.f14711t);
                l1 l1Var = new l1(0, 1, null);
                this.f14706o = 1;
                if (th.j1(iVar, fIntBitsToFloat, fIntBitsToFloat2, f6, z5, jO, l1Var, this) == coroutine_suspended) {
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
        public static final e f14712a = new e();

        e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(List list, v vVar, v.a aVar) {
            v.a.K(aVar, (v) list.get(0), 0, 0, 0.0f, 4, null);
            v.a.K(aVar, (v) list.get(1), ((v) list.get(0)).getWidth(), 0, 0.0f, 4, null);
            v.a.K(aVar, vVar, ((v) list.get(0)).getWidth() - (vVar.getWidth() / 2), 0, 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // x2.d0
        public final e0 c(m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                c0 c0Var = list.get(i6);
                if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var), "Spacer")) {
                    final v vVarU0 = c0Var.u0(x3.b.d(j6, 0, mVar.r1(x0.f18321a.o()), 0, 0, 12, null));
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
                        arrayList2.add(((c0) arrayList.get(i8)).u0(x3.b.d(j6, 0, x3.b.l(j6) / 2, 0, 0, 12, null)));
                    }
                    return m.s1(mVar, x3.b.l(j6), x3.b.k(j6), null, new Function1() { // from class: i1.xh
                        public final Object invoke(Object obj) {
                            return th.e.b(arrayList2, vVarU0, (v.a) obj);
                        }
                    }, 4, null);
                }
            }
            z3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt$TimePicker$1$1", f = "TimePicker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f14713o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ z1<Boolean> f14714p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ p004i1.i f14715q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ ci f14716r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(z1<Boolean> z1Var, p004i1.i iVar, ci ciVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f14714p = z1Var;
            this.f14715q = iVar;
            this.f14716r = ciVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f14714p, this.f14715q, this.f14716r, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f14713o != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.f14714p.a(), Boxing.boxBoolean(true))) {
                this.f14715q.d(this.f14716r.a());
                this.f14715q.e(this.f14716r.f());
            }
            this.f14714p.b(Boxing.boxBoolean(true));
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimeSelector$3\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,2144:1\n70#2:2145\n66#2,10:2146\n77#2:2192\n79#3,6:2156\n86#3,3:2171\n89#3,2:2180\n93#3:2191\n347#4,9:2162\n356#4:2182\n357#4,2:2189\n4206#5,6:2174\n1282#6,6:2183\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$TimeSelector$3\n*L\n1439#1:2145\n1439#1:2146,10\n1439#1:2192\n1439#1:2156,6\n1439#1:2171,3\n1439#1:2180,2\n1439#1:2191\n1439#1:2162,9\n1439#1:2182\n1439#1:2189,2\n1439#1:2174,6\n1441#1:2183,6\n*E\n"})
    static final class g implements Function2<p008n1.m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f14717a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ci f14718b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f14719c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f14720d;

        g(int i6, ci ciVar, int i7, long j6) {
            this.f14717a = i6;
            this.f14718b = ciVar;
            this.f14719c = i7;
            this.f14720d = j6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(String str, g0 g0Var) {
            p002g3.d0.f0(g0Var, str);
            return Unit.INSTANCE;
        }

        public final void b(p008n1.m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1477282471, i6, -1, "androidx.compose.material3.TimeSelector.<anonymous> (TimePicker.kt:1431)");
            }
            final String strI1 = th.i1(this.f14717a, this.f14718b.getIs24hour(), this.f14719c, mVar, 0);
            b2.e eVarE = b2.e.INSTANCE.e();
            int i7 = this.f14719c;
            long j6 = this.f14720d;
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            d0 d0VarI = q.i(eVarE, false);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVar, companion);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            p008n1.m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarI, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE2, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            boolean zChanged = mVar.changed(strI1);
            Object objN = mVar.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.yh
                    public final Object invoke(Object obj) {
                        return th.g.c(strI1, (g0) obj);
                    }
                };
                mVar.G(objN);
            }
            jg.j(a1.c(i7, 2, 0, false, null, 14, null), u.f(companion, false, (Function1) objN, 1, null), j6, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, mVar, 0, 0, 262136);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((p008n1.m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2144:1\n563#2,2:2145\n34#2,6:2147\n565#2:2153\n230#2,3:2154\n34#2,6:2157\n233#2:2163\n150#2,3:2164\n34#2,6:2167\n153#2:2173\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/TimePickerKt$VerticalPeriodToggle$measurePolicy$1$1\n*L\n1256#1:2145,2\n1256#1:2147,6\n1256#1:2153\n1267#1:2154,3\n1267#1:2157,6\n1267#1:2163\n1268#1:2164,3\n1268#1:2167,6\n1268#1:2173\n*E\n"})
    static final class h implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f14721a = new h();

        h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(List list, v vVar, v.a aVar) {
            v.a.K(aVar, (v) list.get(0), 0, 0, 0.0f, 4, null);
            v.a.K(aVar, (v) list.get(1), 0, ((v) list.get(0)).getHeight(), 0.0f, 4, null);
            v.a.K(aVar, vVar, 0, ((v) list.get(0)).getHeight() - (vVar.getHeight() / 2), 0.0f, 4, null);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // x2.d0
        public final e0 c(m mVar, List<? extends c0> list, long j6) throws KotlinNothingValueException {
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                c0 c0Var = list.get(i6);
                if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var), "Spacer")) {
                    final v vVarU0 = c0Var.u0(x3.b.d(j6, 0, 0, 0, mVar.r1(x0.f18321a.o()), 3, null));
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
                        arrayList2.add(((c0) arrayList.get(i8)).u0(x3.b.d(j6, 0, 0, 0, x3.b.k(j6) / 2, 3, null)));
                    }
                    return m.s1(mVar, x3.b.l(j6), x3.b.k(j6), null, new Function1() { // from class: i1.zh
                        public final Object invoke(Object obj) {
                            return th.h.b(arrayList2, vVarU0, (v.a) obj);
                        }
                    }, 4, null);
                }
            }
            z3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.TimePickerKt", f = "TimePicker.kt", i = {0, 0, 1, 1}, l = {920, 923}, m = "onTap-uYHVD98", n = {"$this$onTap_u2duYHVD98", "autoSwitchToMinute", "$this$onTap_u2duYHVD98", "autoSwitchToMinute"}, s = {"L$0", "Z$0", "L$0", "Z$0"})
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        Object f14722o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        boolean f14723p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        /* synthetic */ Object f14724q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        int f14725r;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f14724q = obj;
            this.f14725r |= androidx.customview.widget.a.INVALID_ID;
            return th.j1(null, 0.0f, 0.0f, 0.0f, false, 0L, null, this);
        }
    }

    static {
        float fH = x3.h.h(101);
        x0 x0Var = x0.f18321a;
        f14674a = fH / x0Var.b();
        f14675b = x3.h.h(69) / x0Var.b();
        f14676c = x3.h.h(36);
        float f6 = 24;
        f14677d = x3.h.h(f6);
        f14678e = x3.h.h(f6);
        f14679f = x3.h.h(7);
        f14680g = x3.h.h(f6);
        f14681h = x3.h.h(74);
        f14682i = x3.h.h(48);
        f14683j = androidx.collection.q.c(0, 5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55);
        p pVarC = androidx.collection.q.c(12, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
        f14684k = pVarC;
        androidx.collection.i0 i0Var = new androidx.collection.i0(pVarC._size);
        int[] iArr = pVarC.content;
        int i6 = pVarC._size;
        for (int i7 = 0; i7 < i6; i7++) {
            i0Var.k((iArr[i7] % 12) + 12);
        }
        f14685l = i0Var;
        f14686m = x3.h.h(12);
        f14687n = x3.h.h(384);
        f14688o = x3.h.h(330);
        f14689p = x3.h.h(238);
        f14690q = x3.h.h(200);
    }

    private static final void A0(androidx.compose.ui.e eVar, ci ciVar, lg lgVar, p008n1.m mVar, final int i6) {
        int i7;
        final androidx.compose.ui.e eVar2;
        final ci ciVar2;
        final lg lgVar2;
        p008n1.m mVarA = mVar.A(-1898918107);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? mVarA.changed(ciVar) : mVarA.P(ciVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.changed(lgVar) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (w.P()) {
                w.Y(-1898918107, i7, -1, "androidx.compose.material3.VerticalPeriodToggle (TimePicker.kt:1252)");
            }
            Object objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = h.f14721a;
                mVarA.G(objN);
            }
            d0 d0Var = (d0) objN;
            x1 x1VarI = vc.i(x0.f18321a.k(), mVarA, 6);
            Intrinsics.checkNotNull(x1VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            o0.a aVar = (o0.a) x1VarI;
            eVar2 = eVar;
            ciVar2 = ciVar;
            lgVar2 = lgVar;
            j0(eVar2, ciVar2, lgVar2, d0Var, vc.m(aVar, null, 1, null), vc.d(aVar, null, 1, null), mVarA, (i7 & 14) | 3072 | (i7 & 112) | (i7 & 896));
            if (w.P()) {
                w.X();
            }
        } else {
            eVar2 = eVar;
            ciVar2 = ciVar;
            lgVar2 = lgVar;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.qg
                public final Object invoke(Object obj, Object obj2) {
                    return th.B0(eVar2, ciVar2, lgVar2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B0(androidx.compose.ui.e eVar, ci ciVar, lg lgVar, int i6, p008n1.m mVar, int i7) {
        A0(eVar, ciVar, lgVar, mVar, b3.a(i6 | 1));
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
    public static final void C0(@NotNull final p004i1.i iVar, @Nullable androidx.compose.ui.e eVar, @Nullable lg lgVar, final boolean z5, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        lg lgVar2;
        boolean z6;
        int i9;
        boolean z7;
        final androidx.compose.ui.e eVar3;
        final lg lgVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int i10;
        lg lgVarA;
        androidx.compose.ui.e eVar5;
        Object objN;
        int iA;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        p008n1.m mVarA2 = mVar.A(1249591487);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.P(iVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i11 = i7 & 2;
        if (i11 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    lgVar2 = lgVar;
                    int i12 = mVarA2.changed(lgVar2) ? 256 : 128;
                    i8 |= i12;
                } else {
                    lgVar2 = lgVar;
                }
                i8 |= i12;
            } else {
                lgVar2 = lgVar;
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 3072) == 0) {
                    z6 = z5;
                    if (mVarA2.t(z6)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i8 |= i9;
                }
                if ((i8 & 1171) != 1170) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    mVarA2.Q();
                    if ((i6 & 1) != 0 || mVarA2.p()) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i7 & 4) != 0) {
                            eVar5 = eVar4;
                            i10 = i8 & (-897);
                            lgVarA = mg.f13723a.a(mVarA2, 6);
                        } else {
                            androidx.compose.ui.e eVar6 = eVar4;
                            i10 = i8;
                            lgVarA = lgVar2;
                            eVar5 = eVar6;
                        }
                    } else {
                        mVarA2.n();
                        if ((i7 & 4) != 0) {
                            i8 &= -897;
                        }
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar2;
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(1249591487, i10, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:957)");
                    }
                    objN = mVarA2.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = new Function1() { // from class: i1.jh
                            public final Object invoke(Object obj) {
                                return th.E0((g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarF = u.f(eVar5, false, (Function1) objN, 1, null);
                    d0 d0VarA = androidx.compose.foundation.layout.c0.a(j.f3631a.k(), b2.e.INSTANCE.g(), mVarA2, 48);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarF);
                    z2.g.Companion companion = z2.g.INSTANCE;
                    function0A = companion.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarA, companion.e());
                    z4.b(mVarA, i0VarF, companion.g());
                    function2B = companion.b();
                    if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE, companion.f());
                    androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.f3565a;
                    y0(iVar, lgVarA, mVarA2, (i10 & 14) | ((i10 >> 3) & 112));
                    androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
                    l3.a(i3.i(companion2, f14676c), mVarA2, 6);
                    J(i3.r(companion2, x0.f18321a.b()), iVar, lgVarA, z6, mVarA2, ((i10 << 3) & 112) | 6 | (i10 & 896) | (i10 & 7168));
                    l3.a(i3.i(companion2, f14677d), mVarA2, 6);
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    lgVar3 = lgVarA;
                    eVar3 = eVar5;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    lgVar3 = lgVar2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.lh
                        public final Object invoke(Object obj, Object obj2) {
                            return th.D0(iVar, eVar3, lgVar3, z5, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z6 = z5;
            if ((i8 & 1171) != 1170) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 4) != 0) {
                        eVar5 = eVar4;
                        i10 = i8 & (-897);
                        lgVarA = mg.f13723a.a(mVarA2, 6);
                    } else {
                        androidx.compose.ui.e eVar7 = eVar4;
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar7;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 4) != 0) {
                        eVar5 = eVar4;
                        i10 = i8 & (-897);
                        lgVarA = mg.f13723a.a(mVarA2, 6);
                    } else {
                        androidx.compose.ui.e eVar8 = eVar4;
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar8;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(1249591487, i10, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:957)");
                }
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.jh
                        public final Object invoke(Object obj) {
                            return th.E0((g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarF2 = u.f(eVar5, false, (Function1) objN, 1, null);
                d0 d0VarA2 = androidx.compose.foundation.layout.c0.a(j.f3631a.k(), b2.e.INSTANCE.g(), mVarA2, 48);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarF2);
                z2.g.Companion companion3 = z2.g.INSTANCE;
                function0A = companion3.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA2, companion3.e());
                z4.b(mVarA, i0VarF2, companion3.g());
                function2B = companion3.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE2, companion3.f());
                androidx.compose.foundation.layout.g0 g0Var2 = androidx.compose.foundation.layout.g0.f3565a;
                y0(iVar, lgVarA, mVarA2, (i10 & 14) | ((i10 >> 3) & 112));
                androidx.compose.ui.e.Companion companion4 = androidx.compose.ui.e.INSTANCE;
                l3.a(i3.i(companion4, f14676c), mVarA2, 6);
                J(i3.r(companion4, x0.f18321a.b()), iVar, lgVarA, z6, mVarA2, ((i10 << 3) & 112) | 6 | (i10 & 896) | (i10 & 7168));
                l3.a(i3.i(companion4, f14677d), mVarA2, 6);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                lgVar3 = lgVarA;
                eVar3 = eVar5;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                lgVar3 = lgVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.lh
                    public final Object invoke(Object obj, Object obj2) {
                        return th.D0(iVar, eVar3, lgVar3, z5, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                lgVar2 = lgVar;
                if (mVarA2.changed(lgVar2)) {
                }
                i8 |= i12;
            } else {
                lgVar2 = lgVar;
            }
            i8 |= i12;
        } else {
            lgVar2 = lgVar;
        }
        if ((i7 & 8) != 0) {
            if ((i6 & 3072) == 0) {
                z6 = z5;
                if (mVarA2.t(z6)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i8 & 1171) != 1170) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 4) != 0) {
                        eVar5 = eVar4;
                        i10 = i8 & (-897);
                        lgVarA = mg.f13723a.a(mVarA2, 6);
                    } else {
                        androidx.compose.ui.e eVar9 = eVar4;
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar9;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 4) != 0) {
                        eVar5 = eVar4;
                        i10 = i8 & (-897);
                        lgVarA = mg.f13723a.a(mVarA2, 6);
                    } else {
                        androidx.compose.ui.e eVar10 = eVar4;
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar10;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(1249591487, i10, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:957)");
                }
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.jh
                        public final Object invoke(Object obj) {
                            return th.E0((g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarF3 = u.f(eVar5, false, (Function1) objN, 1, null);
                d0 d0VarA3 = androidx.compose.foundation.layout.c0.a(j.f3631a.k(), b2.e.INSTANCE.g(), mVarA2, 48);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarF3);
                z2.g.Companion companion5 = z2.g.INSTANCE;
                function0A = companion5.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarA3, companion5.e());
                z4.b(mVarA, i0VarF3, companion5.g());
                function2B = companion5.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE3, companion5.f());
                androidx.compose.foundation.layout.g0 g0Var3 = androidx.compose.foundation.layout.g0.f3565a;
                y0(iVar, lgVarA, mVarA2, (i10 & 14) | ((i10 >> 3) & 112));
                androidx.compose.ui.e.Companion companion6 = androidx.compose.ui.e.INSTANCE;
                l3.a(i3.i(companion6, f14676c), mVarA2, 6);
                J(i3.r(companion6, x0.f18321a.b()), iVar, lgVarA, z6, mVarA2, ((i10 << 3) & 112) | 6 | (i10 & 896) | (i10 & 7168));
                l3.a(i3.i(companion6, f14677d), mVarA2, 6);
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                lgVar3 = lgVarA;
                eVar3 = eVar5;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                lgVar3 = lgVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.lh
                    public final Object invoke(Object obj, Object obj2) {
                        return th.D0(iVar, eVar3, lgVar3, z5, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z6 = z5;
        if ((i8 & 1171) != 1170) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA2.e(z7, i8 & 1)) {
            mVarA2.Q();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 4) != 0) {
                    eVar5 = eVar4;
                    i10 = i8 & (-897);
                    lgVarA = mg.f13723a.a(mVarA2, 6);
                } else {
                    androidx.compose.ui.e eVar11 = eVar4;
                    i10 = i8;
                    lgVarA = lgVar2;
                    eVar5 = eVar11;
                }
            } else {
                if (i11 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 4) != 0) {
                    eVar5 = eVar4;
                    i10 = i8 & (-897);
                    lgVarA = mg.f13723a.a(mVarA2, 6);
                } else {
                    androidx.compose.ui.e eVar12 = eVar4;
                    i10 = i8;
                    lgVarA = lgVar2;
                    eVar5 = eVar12;
                }
            }
            mVarA2.H();
            if (w.P()) {
                w.Y(1249591487, i10, -1, "androidx.compose.material3.VerticalTimePicker (TimePicker.kt:957)");
            }
            objN = mVarA2.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.jh
                    public final Object invoke(Object obj) {
                        return th.E0((g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarF4 = u.f(eVar5, false, (Function1) objN, 1, null);
            d0 d0VarA4 = androidx.compose.foundation.layout.c0.a(j.f3631a.k(), b2.e.INSTANCE.g(), mVarA2, 48);
            iA = p008n1.h.a(mVarA2, 0);
            i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarF4);
            z2.g.Companion companion7 = z2.g.INSTANCE;
            function0A = companion7.a();
            if (mVarA2.B() == null) {
                p008n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarA4, companion7.e());
            z4.b(mVarA, i0VarF4, companion7.g());
            function2B = companion7.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE4, companion7.f());
            androidx.compose.foundation.layout.g0 g0Var4 = androidx.compose.foundation.layout.g0.f3565a;
            y0(iVar, lgVarA, mVarA2, (i10 & 14) | ((i10 >> 3) & 112));
            androidx.compose.ui.e.Companion companion8 = androidx.compose.ui.e.INSTANCE;
            l3.a(i3.i(companion8, f14676c), mVarA2, 6);
            J(i3.r(companion8, x0.f18321a.b()), iVar, lgVarA, z6, mVarA2, ((i10 << 3) & 112) | 6 | (i10 & 896) | (i10 & 7168));
            l3.a(i3.i(companion8, f14677d), mVarA2, 6);
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            lgVar3 = lgVarA;
            eVar3 = eVar5;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            lgVar3 = lgVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.lh
                public final Object invoke(Object obj, Object obj2) {
                    return th.D0(iVar, eVar3, lgVar3, z5, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D0(p004i1.i iVar, androidx.compose.ui.e eVar, lg lgVar, boolean z5, int i6, int i7, p008n1.m mVar, int i8) {
        C0(iVar, eVar, lgVar, z5, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(g0 g0Var) {
        p002g3.d0.F0(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F(androidx.compose.ui.e eVar, final float f6, final Function2<? super p008n1.m, ? super Integer, Unit> function2, p008n1.m mVar, final int i6, final int i7) {
        int i8;
        p008n1.m mVarA = mVar.A(-1041042571);
        int i9 = i7 & 1;
        if (i9 != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.u(f6) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
        } else if ((i6 & 384) == 0) {
            i8 |= mVarA.P(function2) ? 256 : 128;
        }
        if (mVarA.e((i8 & 147) != 146, i8 & 1)) {
            if (i9 != 0) {
                eVar = androidx.compose.ui.e.INSTANCE;
            }
            if (w.P()) {
                w.Y(-1041042571, i8, -1, "androidx.compose.material3.CircularLayout (TimePicker.kt:1978)");
            }
            boolean z5 = (i8 & 112) == 32;
            Object objN = mVarA.N();
            if (z5 || objN == p008n1.m.INSTANCE.a()) {
                objN = new a(f6);
                mVarA.G(objN);
            }
            d0 d0Var = (d0) objN;
            int i10 = ((i8 >> 6) & 14) | ((i8 << 3) & 112);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVar);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            int i11 = ((i10 << 6) & 896) | 6;
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            function2.invoke(mVarA, Integer.valueOf((i11 >> 6) & 14));
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        final androidx.compose.ui.e eVar2 = eVar;
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.bh
                public final Object invoke(Object obj, Object obj2) {
                    return th.G(eVar2, f6, function2, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(androidx.compose.ui.e eVar, float f6, Function2 function2, int i6, int i7, p008n1.m mVar, int i8) {
        F(eVar, f6, function2, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private static final void H(final ci ciVar, final lg lgVar, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(-934561141);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(ciVar) : mVarA.P(ciVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(lgVar) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (w.P()) {
                w.Y(-934561141, i7, -1, "androidx.compose.material3.ClockDisplayNumbers (TimePicker.kt:1173)");
            }
            h0.d(new x2[]{jg.q().d(hj.e(x0.f18321a.x(), mVarA, 6)), g1.l().d(t.Ltr)}, v1.v.e(-477913269, true, new b(ciVar, lgVar), mVarA, 54), mVarA, x2.f19194i | 48);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.rh
                public final Object invoke(Object obj, Object obj2) {
                    return th.I(ciVar, lgVar, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(ci ciVar, lg lgVar, int i6, p008n1.m mVar, int i7) {
        H(ciVar, lgVar, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final void J(@NotNull final androidx.compose.ui.e eVar, @NotNull p004i1.i iVar, @NotNull final lg lgVar, final boolean z5, @Nullable p008n1.m mVar, final int i6) {
        int i7;
        final p004i1.i iVar2 = iVar;
        p008n1.m mVarA = mVar.A(-478841003);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.P(iVar2) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.changed(lgVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.t(z5) ? 2048 : 1024;
        }
        if (mVarA.e((i7 & 1171) != 1170, i7 & 1)) {
            if (w.P()) {
                w.Y(-478841003, i7, -1, "androidx.compose.material3.ClockFace (TimePicker.kt:1591)");
            }
            iVar2 = iVar;
            p010z.j.b(iVar2.s(), a1(androidx.compose.foundation.h.c(eVar, lgVar.getClockDialColor(), o0.h.g()).then(new ClockDialModifier(iVar, z5, iVar.c(), s9.b(b0.DefaultSpatial, mVarA, 6), null)), iVar2, lgVar), s9.b(b0.DefaultEffects, mVarA, 6), null, v1.v.e(747010833, true, new c(lgVar, iVar2, z5), mVarA, 54), mVarA, 24576, 8);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.oh
                public final Object invoke(Object obj, Object obj2) {
                    return th.K(eVar, iVar2, lgVar, z5, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(androidx.compose.ui.e eVar, p004i1.i iVar, lg lgVar, boolean z5, int i6, p008n1.m mVar, int i7) {
        J(eVar, iVar, lgVar, z5, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final void L(final androidx.compose.ui.e eVar, final p004i1.i iVar, final int i6, final boolean z5, p008n1.m mVar, final int i7) throws NoWhenBranchMatchedException {
        int i8;
        p008n1.m mVar2;
        p008n1.m mVarA = mVar.A(-206784607);
        if ((i7 & 6) == 0) {
            i8 = (mVarA.changed(eVar) ? 4 : 2) | i7;
        } else {
            i8 = i7;
        }
        if ((i7 & 48) == 0) {
            i8 |= mVarA.P(iVar) ? 32 : 16;
        }
        if ((i7 & 384) == 0) {
            i8 |= mVarA.w(i6) ? 256 : 128;
        }
        if ((i7 & 3072) == 0) {
            i8 |= mVarA.t(z5) ? 2048 : 1024;
        }
        int i9 = i8;
        if (mVarA.e((i9 & 1171) != 1170, i9 & 1)) {
            if (w.P()) {
                w.Y(-206784607, i9, -1, "androidx.compose.material3.ClockText (TimePicker.kt:1727)");
            }
            TextStyle textStyleE = hj.e(x0.f18321a.c(), mVarA, 6);
            final x3.d dVar = (x3.d) mVarA.l(g1.f());
            final float fT1 = dVar.T1(f14681h);
            Object objN = mVarA.N();
            p008n1.m.Companion companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = q4.d(h2.e.d(h2.e.INSTANCE.c()), null, 2, null);
                mVarA.G(objN);
            }
            final b2 b2Var = (b2) objN;
            Object objN2 = mVarA.N();
            if (objN2 == companion.a()) {
                objN2 = q4.d(n.c(n.INSTANCE.b()), null, 2, null);
                mVarA.G(objN2);
            }
            final b2 b2Var2 = (b2) objN2;
            Object objN3 = mVarA.N();
            if (objN3 == companion.a()) {
                objN3 = q4.d(h2.g.INSTANCE.a(), null, 2, null);
                mVarA.G(objN3);
            }
            final b2 b2Var3 = (b2) objN3;
            Object objN4 = mVarA.N();
            if (objN4 == companion.a()) {
                objN4 = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVarA);
                mVarA.G(objN4);
            }
            final p0 p0Var = (p0) objN4;
            final String strI1 = i1(iVar.c(), iVar.getIs24hour(), i6, mVarA, i9 & 896);
            String strC = a1.c(i6, 0, 0, false, null, 15, null);
            boolean zChanged = mVarA.changed(iVar);
            Object objN5 = mVarA.N();
            if (zChanged || objN5 == companion.a()) {
                objN5 = j4.d(new Function0() { // from class: i1.ch
                    public final Object invoke() {
                        return Boolean.valueOf(th.S(iVar, dVar, b2Var3));
                    }
                });
                mVarA.G(objN5);
            }
            final v4 v4Var = (v4) objN5;
            b2.e eVarE = b2.e.INSTANCE.e();
            Object objN6 = mVarA.N();
            if (objN6 == companion.a()) {
                objN6 = new Function1() { // from class: i1.dh
                    public final Object invoke(Object obj) {
                        return th.U(b2Var2, b2Var3, b2Var, (r) obj);
                    }
                };
                mVarA.G(objN6);
            }
            androidx.compose.ui.e eVarB = q0.b(i3.r(w7.h(o.a(eVar, (Function1) objN6)), f14682i), false, null, 3, null);
            boolean zP = mVarA.P(p0Var) | mVarA.P(iVar) | mVarA.u(fT1) | ((i9 & 7168) == 2048) | mVarA.changed(v4Var);
            Object objN7 = mVarA.N();
            if (zP || objN7 == companion.a()) {
                Function1 function1 = new Function1() { // from class: i1.eh
                    public final Object invoke(Object obj) {
                        return th.V(p0Var, iVar, fT1, z5, b2Var, b2Var2, v4Var, (g0) obj);
                    }
                };
                mVarA.G(function1);
                objN7 = function1;
            }
            androidx.compose.ui.e eVarE2 = u.e(eVarB, true, (Function1) objN7);
            d0 d0VarI = q.i(eVarE, false);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarE2);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, companion2.e());
            z4.b(mVarA2, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE3, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            androidx.compose.ui.e.Companion companion3 = androidx.compose.ui.e.INSTANCE;
            boolean zChanged2 = mVarA.changed(strI1);
            Object objN8 = mVarA.N();
            if (zChanged2 || objN8 == companion.a()) {
                objN8 = new Function1() { // from class: i1.fh
                    public final Object invoke(Object obj) {
                        return th.X(strI1, (g0) obj);
                    }
                };
                mVarA.G(objN8);
            }
            mVar2 = mVarA;
            jg.j(strC, u.c(companion3, (Function1) objN8), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleE, mVar2, 0, 0, 131068);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.gh
                public final Object invoke(Object obj, Object obj2) {
                    return th.Y(eVar, iVar, i6, z5, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long M(b2<h2.e> b2Var) {
        return b2Var.getValue().getPackedValue();
    }

    private static final void N(b2<h2.e> b2Var, long j6) {
        b2Var.setValue(h2.e.d(j6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long O(b2<n> b2Var) {
        return b2Var.getValue().getPackedValue();
    }

    private static final void P(b2<n> b2Var, long j6) {
        b2Var.setValue(n.c(j6));
    }

    private static final h2.g Q(b2<h2.g> b2Var) {
        return b2Var.getValue();
    }

    private static final void R(b2<h2.g> b2Var, h2.g gVar) {
        b2Var.setValue(gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean S(p004i1.i iVar, x3.d dVar, b2 b2Var) {
        long jF1 = f1(iVar);
        float fT1 = dVar.T1(x3.j.e(jF1));
        return Q(b2Var).b(h2.e.e((((long) Float.floatToRawIntBits(dVar.T1(x3.j.f(jF1)))) & 4294967295L) | (Float.floatToRawIntBits(fT1) << 32)));
    }

    private static final boolean T(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(b2 b2Var, b2 b2Var2, b2 b2Var3, r rVar) {
        r rVarY = rVar.Y();
        P(b2Var, rVarY != null ? s.b(rVarY.a()) : n.INSTANCE.b());
        R(b2Var2, x2.s.a(rVar));
        N(b2Var3, Q(b2Var2).g());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(final p0 p0Var, final p004i1.i iVar, final float f6, final boolean z5, final b2 b2Var, final b2 b2Var2, v4 v4Var, g0 g0Var) {
        p002g3.d0.C(g0Var, null, new Function0() { // from class: i1.kh
            public final Object invoke() {
                return Boolean.valueOf(th.W(p0Var, iVar, f6, z5, b2Var, b2Var2));
            }
        }, 1, null);
        p002g3.d0.r0(g0Var, T(v4Var));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(p0 p0Var, p004i1.i iVar, float f6, boolean z5, b2 b2Var, b2 b2Var2) {
        kotlinx.coroutines.i.d(p0Var, (CoroutineContext) null, (r0) null, new d(iVar, f6, z5, b2Var, b2Var2, null), 3, (Object) null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(String str, g0 g0Var) {
        p002g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit Y(androidx.compose.ui.e eVar, p004i1.i iVar, int i6, boolean z5, int i7, p008n1.m mVar, int i8) throws NoWhenBranchMatchedException {
        L(eVar, iVar, i6, z5, mVar, b3.a(i7 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Y0(float f6, float f7) {
        float fAtan2 = ((float) Math.atan2(f6, f7)) - 1.5707964f;
        return fAtan2 < 0.0f ? fAtan2 + 6.2831855f : fAtan2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z(final androidx.compose.ui.e eVar, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVar2;
        p008n1.m mVarA = mVar.A(2100674302);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if (mVarA.e((i7 & 3) != 2, i7 & 1)) {
            if (w.P()) {
                w.Y(2100674302, i7, -1, "androidx.compose.material3.DisplaySeparator (TimePicker.kt:1379)");
            }
            TextStyle textStyleC = TextStyle.c((TextStyle) mVarA.l(jg.q()), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, u3.j.INSTANCE.a(), 0, 0L, null, null, new LineHeightStyle(LineHeightStyle.a.INSTANCE.a(), LineHeightStyle.d.INSTANCE.a(), (DefaultConstructorMarker) null), 0, 0, null, 15695871, null);
            Object objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.ug
                    public final Object invoke(Object obj) {
                        return th.a0((g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarC = u.c(eVar, (Function1) objN);
            d0 d0VarI = q.i(b2.e.INSTANCE.e(), false);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarC);
            z2.g.Companion companion = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarI, companion.e());
            z4.b(mVarA2, i0VarF, companion.g());
            Function2<z2.g, Integer, Unit> function2B = companion.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
            mVar2 = mVarA;
            jg.j(":", null, h2.n(w0.f18253a.a(), mVarA, 6), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleC, mVar2, 6, 0, 131066);
            mVar2.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.vg
                public final Object invoke(Object obj, Object obj2) {
                    return th.b0(eVar, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final float Z0(float f6, float f7, int i6, int i7) {
        return (float) Math.hypot(i6 - f6, i7 - f7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a0(g0 g0Var) {
        return Unit.INSTANCE;
    }

    private static final androidx.compose.ui.e a1(androidx.compose.ui.e eVar, final p004i1.i iVar, final lg lgVar) {
        return androidx.compose.ui.draw.b.d(eVar, new Function1() { // from class: i1.pg
            public final Object invoke(Object obj) {
                return th.b1(iVar, lgVar, (c) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(androidx.compose.ui.e eVar, int i6, p008n1.m mVar, int i7) {
        Z(eVar, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b1(p004i1.i iVar, lg lgVar, j2.c cVar) {
        float fT1 = cVar.T1(x3.j.e(f1(iVar)));
        long jE = h2.e.e((((long) Float.floatToRawIntBits(cVar.T1(x3.j.f(f1(iVar))))) & 4294967295L) | (Float.floatToRawIntBits(fT1) << 32));
        x0 x0Var = x0.f18321a;
        float fT2 = ((cVar.T1(x0Var.g()) / 2.0f) * cVar.r1(iVar.u())) / cVar.r1(x0Var.b());
        long selectorColor = lgVar.getSelectorColor();
        long jA = androidx.compose.ui.graphics.i0.INSTANCE.a();
        x.Companion companion = x.INSTANCE;
        j2.f.i0(cVar, jA, fT2, jE, 0.0f, null, null, companion.a(), 56, null);
        cVar.O0();
        j2.f.i0(cVar, selectorColor, fT2, jE, 0.0f, null, null, companion.C(), 56, null);
        float fT3 = cVar.T1(x0Var.h());
        float fCos = ((float) Math.cos(iVar.t())) * fT2;
        j2.f.g2(cVar, selectorColor, l.b(cVar.b()), h2.e.p(jE, h2.e.e((((long) Float.floatToRawIntBits(((float) Math.sin(iVar.t())) * fT2)) & 4294967295L) | (Float.floatToRawIntBits(fCos) << 32))), fT3, 0, null, 0.0f, null, companion.B(), 240, null);
        j2.f.i0(cVar, selectorColor, cVar.T1(x0Var.e()) / 2, l.b(cVar.b()), 0.0f, null, null, 0, 120, null);
        j2.f.i0(cVar, lgVar.a(true), fT2, jE, 0.0f, null, null, companion.k(), 56, null);
        return Unit.INSTANCE;
    }

    private static final void c0(final ci ciVar, final lg lgVar, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(755539561);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(ciVar) : mVarA.P(ciVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(lgVar) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (w.P()) {
                w.Y(755539561, i7, -1, "androidx.compose.material3.HorizontalClockDisplay (TimePicker.kt:1133)");
            }
            j.f fVarE = j.f3631a.e();
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            b2.e.Companion companion2 = b2.e.INSTANCE;
            d0 d0VarA = androidx.compose.foundation.layout.c0.a(fVarE, companion2.k(), mVarA, 6);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, companion);
            z2.g.Companion companion3 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion3.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarA, companion3.e());
            z4.b(mVarA2, i0VarF, companion3.g());
            Function2<z2.g, Integer, Unit> function2B = companion3.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion3.f());
            androidx.compose.foundation.layout.g0 g0Var = androidx.compose.foundation.layout.g0.f3565a;
            H(ciVar, lgVar, mVarA, i7 & 126);
            if (ciVar.getIs24hour()) {
                mVarA.s(999020143);
                mVarA.q();
            } else {
                mVarA.s(998576161);
                androidx.compose.ui.e eVarR = p2.r(companion, 0.0f, f14686m, 0.0f, 0.0f, 13, null);
                d0 d0VarI = q.i(companion2.o(), false);
                int iA2 = p008n1.h.a(mVarA, 0);
                i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarR);
                Function0<z2.g> function0A2 = companion3.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarI, companion3.e());
                z4.b(mVarA3, i0VarF2, companion3.g());
                Function2<z2.g, Integer, Unit> function2B2 = companion3.b();
                if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                    mVarA3.G(Integer.valueOf(iA2));
                    mVarA3.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA3, eVarE2, companion3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                x0 x0Var = x0.f18321a;
                int i8 = i7 << 3;
                e0(i3.t(companion, x0Var.m(), x0Var.l()), ciVar, lgVar, mVarA, 6 | (i8 & 112) | (i8 & 896));
                mVarA.i();
                mVarA.q();
            }
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.qh
                public final Object invoke(Object obj, Object obj2) {
                    return th.d0(ciVar, lgVar, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float c1() {
        return f14690q;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(ci ciVar, lg lgVar, int i6, p008n1.m mVar, int i7) {
        c0(ciVar, lgVar, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    @JvmName(name = "getDefaultTimePickerLayoutType")
    public static final int d1(@Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(435687004, i6, -1, "androidx.compose.material3.<get-defaultTimePickerLayoutType> (TimePicker.kt:2051)");
        }
        int iA = gi.a(mVar, 0);
        if (w.P()) {
            w.X();
        }
        return iA;
    }

    private static final void e0(androidx.compose.ui.e eVar, ci ciVar, lg lgVar, p008n1.m mVar, final int i6) {
        int i7;
        final androidx.compose.ui.e eVar2;
        final ci ciVar2;
        final lg lgVar2;
        p008n1.m mVarA = mVar.A(1261215927);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? mVarA.changed(ciVar) : mVarA.P(ciVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.changed(lgVar) ? 256 : 128;
        }
        if (mVarA.e((i7 & 147) != 146, i7 & 1)) {
            if (w.P()) {
                w.Y(1261215927, i7, -1, "androidx.compose.material3.HorizontalPeriodToggle (TimePicker.kt:1206)");
            }
            Object objN = mVarA.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = e.f14712a;
                mVarA.G(objN);
            }
            d0 d0Var = (d0) objN;
            x1 x1VarI = vc.i(x0.f18321a.k(), mVarA, 6);
            Intrinsics.checkNotNull(x1VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            o0.a aVar = (o0.a) x1VarI;
            eVar2 = eVar;
            ciVar2 = ciVar;
            lgVar2 = lgVar;
            j0(eVar2, ciVar2, lgVar2, d0Var, vc.k(aVar, null, 1, null), vc.f(aVar, null, 1, null), mVarA, (i7 & 14) | 3072 | (i7 & 112) | (i7 & 896));
            if (w.P()) {
                w.X();
            }
        } else {
            eVar2 = eVar;
            ciVar2 = ciVar;
            lgVar2 = lgVar;
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.og
                public final Object invoke(Object obj, Object obj2) {
                    return th.f0(eVar2, ciVar2, lgVar2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final int e1(@NotNull ci ciVar) {
        if (ciVar.getIs24hour()) {
            return ciVar.a() % 24;
        }
        if (ciVar.a() % 12 == 0) {
            return 12;
        }
        return g1(ciVar) ? ciVar.a() - 12 : ciVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(androidx.compose.ui.e eVar, ci ciVar, lg lgVar, int i6, p008n1.m mVar, int i7) {
        e0(eVar, ciVar, lgVar, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    public static final long f1(@NotNull p004i1.i iVar) {
        float fU = iVar.u();
        x0 x0Var = x0.f18321a;
        float fH = x3.h.h(x3.h.h(x0Var.g() / 2.0f) * (fU / x0Var.b()));
        float fH2 = x3.h.h(((x3.h) RangesKt.coerceAtLeast(x3.h.e(x3.h.h(((iVar.getIs24hour() && g1(iVar) && bi.f(iVar.c(), bi.INSTANCE.a())) ? x3.h.h(iVar.u() * f14675b) : x3.h.h(iVar.u() * f14674a)) - fH)), x3.h.e(x3.h.h(0)))).getValue() + fH);
        float f6 = 2;
        return x3.j.b((((long) Float.floatToRawIntBits(x3.h.h(x3.h.h(((float) Math.cos(iVar.t())) * fH2) + x3.h.h(iVar.u() / f6)))) << 32) | (((long) Float.floatToRawIntBits(x3.h.h(x3.h.h(fH2 * ((float) Math.sin(iVar.t()))) + x3.h.h(iVar.u() / f6)))) & 4294967295L));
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
    public static final void g0(@NotNull final p004i1.i iVar, @Nullable androidx.compose.ui.e eVar, @Nullable lg lgVar, final boolean z5, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        lg lgVar2;
        boolean z6;
        int i9;
        boolean z7;
        final androidx.compose.ui.e eVar3;
        final lg lgVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        int i10;
        lg lgVarA;
        androidx.compose.ui.e eVar5;
        Object objN;
        int iA;
        Function0<z2.g> function0A;
        p008n1.m mVarA;
        Function2<z2.g, Integer, Unit> function2B;
        p008n1.m mVarA2 = mVar.A(1432307537);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA2.P(iVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i11 = i7 & 2;
        if (i11 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA2.changed(eVar2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    lgVar2 = lgVar;
                    int i12 = mVarA2.changed(lgVar2) ? 256 : 128;
                    i8 |= i12;
                } else {
                    lgVar2 = lgVar;
                }
                i8 |= i12;
            } else {
                lgVar2 = lgVar;
            }
            if ((i7 & 8) != 0) {
                if ((i6 & 3072) == 0) {
                    z6 = z5;
                    if (mVarA2.t(z6)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i8 |= i9;
                }
                if ((i8 & 1171) != 1170) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA2.e(z7, i8 & 1)) {
                    mVarA2.Q();
                    if ((i6 & 1) != 0 || mVarA2.p()) {
                        if (i11 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i7 & 4) != 0) {
                            eVar5 = eVar4;
                            i10 = i8 & (-897);
                            lgVarA = mg.f13723a.a(mVarA2, 6);
                        } else {
                            androidx.compose.ui.e eVar6 = eVar4;
                            i10 = i8;
                            lgVarA = lgVar2;
                            eVar5 = eVar6;
                        }
                    } else {
                        mVarA2.n();
                        if ((i7 & 4) != 0) {
                            i8 &= -897;
                        }
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar2;
                    }
                    mVarA2.H();
                    if (w.P()) {
                        w.Y(1432307537, i10, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:980)");
                    }
                    objN = mVarA2.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = new Function1() { // from class: i1.mh
                            public final Object invoke(Object obj) {
                                return th.h0((g0) obj);
                            }
                        };
                        mVarA2.G(objN);
                    }
                    androidx.compose.ui.e eVarF = u.f(eVar5, false, (Function1) objN, 1, null);
                    d0 d0VarB = c3.b(j.f3631a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                    iA = p008n1.h.a(mVarA2, 0);
                    i0 i0VarF = mVarA2.f();
                    androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA2, eVarF);
                    z2.g.Companion companion = z2.g.INSTANCE;
                    function0A = companion.a();
                    if (mVarA2.B() == null) {
                        p008n1.h.d();
                    }
                    mVarA2.k();
                    if (mVarA2.getInserting()) {
                        mVarA2.T(function0A);
                    } else {
                        mVarA2.g();
                    }
                    mVarA = z4.a(mVarA2);
                    z4.b(mVarA, d0VarB, companion.e());
                    z4.b(mVarA, i0VarF, companion.g());
                    function2B = companion.b();
                    if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                        mVarA.G(Integer.valueOf(iA));
                        mVarA.c(Integer.valueOf(iA), function2B);
                    }
                    z4.b(mVarA, eVarE, companion.f());
                    g3 g3Var = g3.f3568a;
                    c0(iVar, lgVarA, mVarA2, (i10 & 14) | ((i10 >> 3) & 112));
                    androidx.compose.ui.e.Companion companion2 = androidx.compose.ui.e.INSTANCE;
                    l3.a(i3.w(companion2, f14676c), mVarA2, 6);
                    J(companion2.then(new c2()), iVar, lgVarA, z6, mVarA2, ((i10 << 3) & 112) | (i10 & 896) | (i10 & 7168));
                    mVarA2.i();
                    if (w.P()) {
                        w.X();
                    }
                    lgVar3 = lgVarA;
                    eVar3 = eVar5;
                } else {
                    mVarA2.n();
                    eVar3 = eVar2;
                    lgVar3 = lgVar2;
                }
                w3VarC = mVarA2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.nh
                        public final Object invoke(Object obj, Object obj2) {
                            return th.i0(iVar, eVar3, lgVar3, z5, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z6 = z5;
            if ((i8 & 1171) != 1170) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 4) != 0) {
                        eVar5 = eVar4;
                        i10 = i8 & (-897);
                        lgVarA = mg.f13723a.a(mVarA2, 6);
                    } else {
                        androidx.compose.ui.e eVar7 = eVar4;
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar7;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 4) != 0) {
                        eVar5 = eVar4;
                        i10 = i8 & (-897);
                        lgVarA = mg.f13723a.a(mVarA2, 6);
                    } else {
                        androidx.compose.ui.e eVar8 = eVar4;
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar8;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(1432307537, i10, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:980)");
                }
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.mh
                        public final Object invoke(Object obj) {
                            return th.h0((g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarF2 = u.f(eVar5, false, (Function1) objN, 1, null);
                d0 d0VarB2 = c3.b(j.f3631a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF2 = mVarA2.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA2, eVarF2);
                z2.g.Companion companion3 = z2.g.INSTANCE;
                function0A = companion3.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB2, companion3.e());
                z4.b(mVarA, i0VarF2, companion3.g());
                function2B = companion3.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE2, companion3.f());
                g3 g3Var2 = g3.f3568a;
                c0(iVar, lgVarA, mVarA2, (i10 & 14) | ((i10 >> 3) & 112));
                androidx.compose.ui.e.Companion companion4 = androidx.compose.ui.e.INSTANCE;
                l3.a(i3.w(companion4, f14676c), mVarA2, 6);
                J(companion4.then(new c2()), iVar, lgVarA, z6, mVarA2, ((i10 << 3) & 112) | (i10 & 896) | (i10 & 7168));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                lgVar3 = lgVarA;
                eVar3 = eVar5;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                lgVar3 = lgVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.nh
                    public final Object invoke(Object obj, Object obj2) {
                        return th.i0(iVar, eVar3, lgVar3, z5, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                lgVar2 = lgVar;
                if (mVarA2.changed(lgVar2)) {
                }
                i8 |= i12;
            } else {
                lgVar2 = lgVar;
            }
            i8 |= i12;
        } else {
            lgVar2 = lgVar;
        }
        if ((i7 & 8) != 0) {
            if ((i6 & 3072) == 0) {
                z6 = z5;
                if (mVarA2.t(z6)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i8 |= i9;
            }
            if ((i8 & 1171) != 1170) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA2.e(z7, i8 & 1)) {
                mVarA2.Q();
                if ((i6 & 1) != 0) {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 4) != 0) {
                        eVar5 = eVar4;
                        i10 = i8 & (-897);
                        lgVarA = mg.f13723a.a(mVarA2, 6);
                    } else {
                        androidx.compose.ui.e eVar9 = eVar4;
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar9;
                    }
                } else {
                    if (i11 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i7 & 4) != 0) {
                        eVar5 = eVar4;
                        i10 = i8 & (-897);
                        lgVarA = mg.f13723a.a(mVarA2, 6);
                    } else {
                        androidx.compose.ui.e eVar10 = eVar4;
                        i10 = i8;
                        lgVarA = lgVar2;
                        eVar5 = eVar10;
                    }
                }
                mVarA2.H();
                if (w.P()) {
                    w.Y(1432307537, i10, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:980)");
                }
                objN = mVarA2.N();
                if (objN == p008n1.m.INSTANCE.a()) {
                    objN = new Function1() { // from class: i1.mh
                        public final Object invoke(Object obj) {
                            return th.h0((g0) obj);
                        }
                    };
                    mVarA2.G(objN);
                }
                androidx.compose.ui.e eVarF3 = u.f(eVar5, false, (Function1) objN, 1, null);
                d0 d0VarB3 = c3.b(j.f3631a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
                iA = p008n1.h.a(mVarA2, 0);
                i0 i0VarF3 = mVarA2.f();
                androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA2, eVarF3);
                z2.g.Companion companion5 = z2.g.INSTANCE;
                function0A = companion5.a();
                if (mVarA2.B() == null) {
                    p008n1.h.d();
                }
                mVarA2.k();
                if (mVarA2.getInserting()) {
                    mVarA2.T(function0A);
                } else {
                    mVarA2.g();
                }
                mVarA = z4.a(mVarA2);
                z4.b(mVarA, d0VarB3, companion5.e());
                z4.b(mVarA, i0VarF3, companion5.g());
                function2B = companion5.b();
                if (mVarA.getInserting()) {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                } else {
                    mVarA.G(Integer.valueOf(iA));
                    mVarA.c(Integer.valueOf(iA), function2B);
                }
                z4.b(mVarA, eVarE3, companion5.f());
                g3 g3Var3 = g3.f3568a;
                c0(iVar, lgVarA, mVarA2, (i10 & 14) | ((i10 >> 3) & 112));
                androidx.compose.ui.e.Companion companion6 = androidx.compose.ui.e.INSTANCE;
                l3.a(i3.w(companion6, f14676c), mVarA2, 6);
                J(companion6.then(new c2()), iVar, lgVarA, z6, mVarA2, ((i10 << 3) & 112) | (i10 & 896) | (i10 & 7168));
                mVarA2.i();
                if (w.P()) {
                    w.X();
                }
                lgVar3 = lgVarA;
                eVar3 = eVar5;
            } else {
                mVarA2.n();
                eVar3 = eVar2;
                lgVar3 = lgVar2;
            }
            w3VarC = mVarA2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.nh
                    public final Object invoke(Object obj, Object obj2) {
                        return th.i0(iVar, eVar3, lgVar3, z5, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z6 = z5;
        if ((i8 & 1171) != 1170) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA2.e(z7, i8 & 1)) {
            mVarA2.Q();
            if ((i6 & 1) != 0) {
                if (i11 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 4) != 0) {
                    eVar5 = eVar4;
                    i10 = i8 & (-897);
                    lgVarA = mg.f13723a.a(mVarA2, 6);
                } else {
                    androidx.compose.ui.e eVar11 = eVar4;
                    i10 = i8;
                    lgVarA = lgVar2;
                    eVar5 = eVar11;
                }
            } else {
                if (i11 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i7 & 4) != 0) {
                    eVar5 = eVar4;
                    i10 = i8 & (-897);
                    lgVarA = mg.f13723a.a(mVarA2, 6);
                } else {
                    androidx.compose.ui.e eVar12 = eVar4;
                    i10 = i8;
                    lgVarA = lgVar2;
                    eVar5 = eVar12;
                }
            }
            mVarA2.H();
            if (w.P()) {
                w.Y(1432307537, i10, -1, "androidx.compose.material3.HorizontalTimePicker (TimePicker.kt:980)");
            }
            objN = mVarA2.N();
            if (objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.mh
                    public final Object invoke(Object obj) {
                        return th.h0((g0) obj);
                    }
                };
                mVarA2.G(objN);
            }
            androidx.compose.ui.e eVarF4 = u.f(eVar5, false, (Function1) objN, 1, null);
            d0 d0VarB4 = c3.b(j.f3631a.j(), b2.e.INSTANCE.i(), mVarA2, 48);
            iA = p008n1.h.a(mVarA2, 0);
            i0 i0VarF4 = mVarA2.f();
            androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA2, eVarF4);
            z2.g.Companion companion7 = z2.g.INSTANCE;
            function0A = companion7.a();
            if (mVarA2.B() == null) {
                p008n1.h.d();
            }
            mVarA2.k();
            if (mVarA2.getInserting()) {
                mVarA2.T(function0A);
            } else {
                mVarA2.g();
            }
            mVarA = z4.a(mVarA2);
            z4.b(mVarA, d0VarB4, companion7.e());
            z4.b(mVarA, i0VarF4, companion7.g());
            function2B = companion7.b();
            if (mVarA.getInserting()) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            } else {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE4, companion7.f());
            g3 g3Var4 = g3.f3568a;
            c0(iVar, lgVarA, mVarA2, (i10 & 14) | ((i10 >> 3) & 112));
            androidx.compose.ui.e.Companion companion8 = androidx.compose.ui.e.INSTANCE;
            l3.a(i3.w(companion8, f14676c), mVarA2, 6);
            J(companion8.then(new c2()), iVar, lgVarA, z6, mVarA2, ((i10 << 3) & 112) | (i10 & 896) | (i10 & 7168));
            mVarA2.i();
            if (w.P()) {
                w.X();
            }
            lgVar3 = lgVarA;
            eVar3 = eVar5;
        } else {
            mVarA2.n();
            eVar3 = eVar2;
            lgVar3 = lgVar2;
        }
        w3VarC = mVarA2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.nh
                public final Object invoke(Object obj, Object obj2) {
                    return th.i0(iVar, eVar3, lgVar3, z5, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean g1(@NotNull ci ciVar) {
        return ciVar.a() >= 12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(g0 g0Var) {
        p002g3.d0.F0(g0Var, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(ci ciVar, float f6, float f7, float f8, long j6) {
        if (bi.f(ciVar.c(), bi.INSTANCE.a()) && ciVar.getIs24hour()) {
            float fZ0 = Z0(f6, f7, n.i(j6), n.j(j6));
            if (g1(ciVar)) {
                ciVar.d(ciVar.a() - (fZ0 >= f8 ? 12 : 0));
            } else {
                ciVar.d(ciVar.a() + (fZ0 < f8 ? 12 : 0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i0(p004i1.i iVar, androidx.compose.ui.e eVar, lg lgVar, boolean z5, int i6, int i7, p008n1.m mVar, int i8) {
        g0(iVar, eVar, lgVar, z5, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final String i1(int i6, boolean z5, int i7, @Nullable p008n1.m mVar, int i8) {
        int iA;
        if (w.P()) {
            w.Y(194237364, i8, -1, "androidx.compose.material3.numberContentDescription (TimePicker.kt:2019)");
        }
        if (bi.f(i6, bi.INSTANCE.b())) {
            a2.Companion companion = a2.INSTANCE;
            iA = a2.a(wa.m3c_time_picker_minute_suffix);
        } else if (z5) {
            a2.Companion companion2 = a2.INSTANCE;
            iA = a2.a(wa.m3c_time_picker_hour_24h_suffix);
        } else {
            a2.Companion companion3 = a2.INSTANCE;
            iA = a2.a(wa.m3c_time_picker_hour_suffix);
        }
        String strC = j1.b2.c(iA, new Object[]{Integer.valueOf(i7)}, mVar, 0);
        if (w.P()) {
            w.X();
        }
        return strC;
    }

    private static final void j0(final androidx.compose.ui.e eVar, final ci ciVar, final lg lgVar, final d0 d0Var, final x1 x1Var, final x1 x1Var2, p008n1.m mVar, final int i6) {
        int i7;
        x1 x1Var3;
        p008n1.m mVarA = mVar.A(1374241901);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.changed(eVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= (i6 & 64) == 0 ? mVarA.changed(ciVar) : mVarA.P(ciVar) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.changed(lgVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(d0Var) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.changed(x1Var) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            x1Var3 = x1Var2;
            i7 |= mVarA.changed(x1Var3) ? 131072 : 65536;
        } else {
            x1Var3 = x1Var2;
        }
        if (mVarA.e((74899 & i7) != 74898, i7 & 1)) {
            if (w.P()) {
                w.Y(1374241901, i7, -1, "androidx.compose.material3.PeriodToggleImpl (TimePicker.kt:1301)");
            }
            x0 x0Var = x0.f18321a;
            BorderStroke borderStrokeA = androidx.compose.foundation.u.a(x0Var.o(), lgVar.getPeriodSelectorBorderColor());
            x1 x1VarI = vc.i(x0Var.k(), mVarA, 6);
            Intrinsics.checkNotNull(x1VarI, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape");
            o0.a aVar = (o0.a) x1VarI;
            a2.Companion companion = a2.INSTANCE;
            final String strB = j1.b2.b(a2.a(wa.m3c_time_picker_period_toggle_description), mVarA, 0);
            boolean zChanged = mVarA.changed(strB);
            Object objN = mVarA.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.wg
                    public final Object invoke(Object obj) {
                        return th.k0(strB, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarG = androidx.compose.foundation.m.g(n0.b.b(u.f(eVar, false, (Function1) objN, 1, null)), borderStrokeA, aVar);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarG);
            z2.g.Companion companion2 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion2.e());
            z4.b(mVarA2, i0VarF, companion2.g());
            Function2<z2.g, Integer, Unit> function2B = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion2.f());
            boolean z5 = !g1(ciVar);
            int i8 = i7 & 112;
            boolean z6 = i8 == 32 || ((i7 & 64) != 0 && mVarA.P(ciVar));
            Object objN2 = mVarA.N();
            if (z6 || objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = new Function0() { // from class: i1.xg
                    public final Object invoke() {
                        return th.l0(ciVar);
                    }
                };
                mVarA.G(objN2);
            }
            q2 q2Var = q2.f14072a;
            int i9 = (i7 << 3) & 7168;
            v0(z5, x1Var, (Function0) objN2, lgVar, q2Var.b(), mVarA, ((i7 >> 9) & 112) | 24576 | i9);
            l3.a(androidx.compose.foundation.h.d(i3.f(b2.p.a(androidx.compose.ui.layout.i.b(androidx.compose.ui.e.INSTANCE, "Spacer"), 2.0f), 0.0f, 1, null), lgVar.getPeriodSelectorBorderColor(), null, 2, null), mVarA, 0);
            boolean z7 = false;
            boolean zG1 = g1(ciVar);
            if (i8 == 32 || ((i7 & 64) != 0 && mVarA.P(ciVar))) {
                z7 = true;
            }
            Object objN3 = mVarA.N();
            if (z7 || objN3 == p008n1.m.INSTANCE.a()) {
                objN3 = new Function0() { // from class: i1.zg
                    public final Object invoke() {
                        return th.m0(ciVar);
                    }
                };
                mVarA.G(objN3);
            }
            v0(zG1, x1Var3, (Function0) objN3, lgVar, q2Var.a(), mVarA, ((i7 >> 12) & 112) | 24576 | i9);
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ah
                public final Object invoke(Object obj, Object obj2) {
                    return th.n0(eVar, ciVar, lgVar, d0Var, x1Var, x1Var2, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object j1(p004i1.i iVar, float f6, float f7, float f8, boolean z5, long j6, k<Float> kVar, Continuation<? super Unit> continuation) {
        i iVar2;
        float f9;
        float fRint;
        p004i1.i iVar3;
        boolean z6;
        p004i1.i iVar4;
        if (continuation instanceof i) {
            iVar2 = (i) continuation;
            int i6 = iVar2.f14725r;
            if ((i6 & androidx.customview.widget.a.INVALID_ID) != 0) {
                iVar2.f14725r = i6 - androidx.customview.widget.a.INVALID_ID;
            } else {
                iVar2 = new i(continuation);
            }
        } else {
            iVar2 = new i(continuation);
        }
        i iVar5 = iVar2;
        Object obj = iVar5.f14724q;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i7 = iVar5.f14725r;
        if (i7 != 0) {
            if (i7 == 1) {
                z6 = iVar5.f14723p;
                p004i1.i iVar6 = (p004i1.i) iVar5.f14722o;
                ResultKt.throwOnFailure(obj);
                iVar3 = iVar6;
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z6 = iVar5.f14723p;
                iVar4 = (p004i1.i) iVar5.f14722o;
                ResultKt.throwOnFailure(obj);
            }
            iVar3 = iVar4;
            if (z6) {
                iVar3.b(bi.INSTANCE.b());
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        float fY0 = Y0(f7 - n.j(j6), f6 - n.i(j6));
        if (bi.f(iVar.c(), bi.INSTANCE.b())) {
            f9 = 0.10471976f;
            fRint = ((float) Math.rint((fY0 / 0.10471976f) / 5.0f)) * 5.0f;
        } else {
            f9 = 0.5235988f;
            fRint = (float) Math.rint(fY0 / 0.5235988f);
        }
        float f10 = fRint * f9;
        h1(iVar, f6, f7, f8, j6);
        iVar5.f14722o = iVar;
        iVar5.f14723p = z5;
        iVar5.f14725r = 1;
        if (iVar.A(f10, kVar, true, iVar5) != coroutine_suspended) {
            iVar3 = iVar;
            z6 = z5;
        }
        return coroutine_suspended;
        if (bi.f(iVar3.c(), bi.INSTANCE.a()) && z6) {
            iVar5.f14722o = iVar3;
            iVar5.f14723p = z6;
            iVar5.f14725r = 2;
            if (z0.b(100L, iVar5) != coroutine_suspended) {
                iVar4 = iVar3;
                iVar3 = iVar4;
            }
            return coroutine_suspended;
        }
        if (z6) {
            iVar3.b(bi.INSTANCE.b());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k0(String str, g0 g0Var) {
        p002g3.d0.F0(g0Var, true);
        p002g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    @NotNull
    public static final ci k1(final int i6, final int i7, final boolean z5, @Nullable p008n1.m mVar, int i8, int i9) {
        if ((i9 & 1) != 0) {
            i6 = 0;
        }
        if ((i9 & 2) != 0) {
            i7 = 0;
        }
        if ((i9 & 4) != 0) {
            z5 = kg.a(mVar, 0);
        }
        if (w.P()) {
            w.Y(1237715277, i8, -1, "androidx.compose.material3.rememberTimePickerState (TimePicker.kt:587)");
        }
        Object[] objArr = new Object[0];
        z<fi, ?> zVarC = fi.INSTANCE.c();
        boolean z6 = true;
        boolean z7 = ((((i8 & 14) ^ 6) > 4 && mVar.w(i6)) || (i8 & 6) == 4) | ((((i8 & 112) ^ 48) > 32 && mVar.w(i7)) || (i8 & 48) == 32);
        if ((((i8 & 896) ^ 384) <= 256 || !mVar.t(z5)) && (i8 & 384) != 256) {
            z6 = false;
        }
        boolean z8 = z7 | z6;
        Object objN = mVar.N();
        if (z8 || objN == p008n1.m.INSTANCE.a()) {
            objN = new Function0() { // from class: i1.yg
                public final Object invoke() {
                    return th.l1(i6, i7, z5);
                }
            };
            mVar.G(objN);
        }
        fi fiVar = (fi) x1.h.i(objArr, zVarC, (Function0) objN, mVar, 0);
        if (w.P()) {
            w.X();
        }
        return fiVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(ci ciVar) {
        if (g1(ciVar)) {
            ciVar.d(ciVar.a() - 12);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fi l1(int i6, int i7, boolean z5) {
        return new fi(i6, i7, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(ci ciVar) {
        if (!g1(ciVar)) {
            ciVar.d(ciVar.a() + 12);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(androidx.compose.ui.e eVar, ci ciVar, lg lgVar, d0 d0Var, x1 x1Var, x1 x1Var2, int i6, p008n1.m mVar, int i7) {
        j0(eVar, ciVar, lgVar, d0Var, x1Var, x1Var2, mVar, b3.a(i6 | 1));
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
    public static final void o0(@NotNull final ci ciVar, @Nullable androidx.compose.ui.e eVar, @Nullable lg lgVar, int i6, @Nullable p008n1.m mVar, final int i7, final int i8) {
        int i9;
        androidx.compose.ui.e eVar2;
        lg lgVar2;
        int i10;
        boolean z5;
        p008n1.m mVar2;
        final androidx.compose.ui.e eVar3;
        final lg lgVar3;
        final int i11;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        lg lgVarA;
        int i12;
        lg lgVar4;
        int iC;
        v4<Boolean> v4VarN;
        Object objN;
        p008n1.m.Companion companion;
        z1 z1Var;
        int i13;
        boolean z6;
        Object objN2;
        p004i1.i iVar;
        boolean z7;
        boolean z8;
        Object objN3;
        lg lgVar5;
        androidx.compose.ui.e eVar5;
        p008n1.m mVarA = mVar.A(-619286452);
        if ((i8 & 1) != 0) {
            i9 = i7 | 6;
        } else if ((i7 & 6) == 0) {
            i9 = ((i7 & 8) == 0 ? mVarA.changed(ciVar) : mVarA.P(ciVar) ? 4 : 2) | i7;
        } else {
            i9 = i7;
        }
        int i14 = i8 & 2;
        if (i14 == 0) {
            if ((i7 & 48) == 0) {
                eVar2 = eVar;
                i9 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            if ((i7 & 384) == 0) {
                if ((i8 & 4) == 0) {
                    lgVar2 = lgVar;
                    int i15 = mVarA.changed(lgVar2) ? 256 : 128;
                    i9 |= i15;
                } else {
                    lgVar2 = lgVar;
                }
                i9 |= i15;
            } else {
                lgVar2 = lgVar;
            }
            if ((i7 & 3072) == 0) {
                if ((i8 & 8) == 0) {
                    i10 = i6;
                    int i16 = mVarA.w(i10) ? 2048 : 1024;
                    i9 |= i16;
                } else {
                    i10 = i6;
                }
                i9 |= i16;
            } else {
                i10 = i6;
            }
            if ((i9 & 1171) != 1170) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i7 & 1) != 0 || mVarA.p()) {
                    if (i14 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 4) != 0) {
                        lgVarA = mg.f13723a.a(mVarA, 6);
                        i9 &= -897;
                    } else {
                        lgVarA = lgVar2;
                    }
                    if ((i8 & 8) != 0) {
                        i12 = i9 & (-7169);
                        lgVar4 = lgVarA;
                        iC = mg.f13723a.c(mVarA, 6);
                    } else {
                        i12 = i9;
                        lgVar4 = lgVarA;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-619286452, i12, -1, "androidx.compose.material3.TimePicker (TimePicker.kt:224)");
                    }
                    v4VarN = j1.h.n(false, false, false, mVarA, 0, 7);
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = new z1();
                        mVarA.G(objN);
                    }
                    z1Var = (z1) objN;
                    i13 = i12 & 14;
                    if (i13 != 4 || ((i12 & 8) != 0 && mVarA.changed(ciVar))) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    objN2 = mVarA.N();
                    if (z6 || objN2 == companion.a()) {
                        objN2 = new p004i1.i(ciVar, z1Var);
                        mVarA.G(objN2);
                    }
                    iVar = (p004i1.i) objN2;
                    Integer numValueOf = Integer.valueOf(ciVar.a());
                    Integer numValueOf2 = Integer.valueOf(ciVar.f());
                    boolean zP = mVarA.P(z1Var) | mVarA.P(iVar);
                    if (i13 != 4 || ((i12 & 8) != 0 && mVarA.P(ciVar))) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    z8 = zP | z7;
                    objN3 = mVarA.N();
                    if (z8 || objN3 == companion.a()) {
                        objN3 = new f(z1Var, iVar, ciVar, null);
                        mVarA.G(objN3);
                    }
                    p008n1.Function0.f(numValueOf, numValueOf2, (Function2) objN3, mVarA, 0);
                    if (ai.d(iC, ai.INSTANCE.b())) {
                        mVarA.s(2017551219);
                        lgVar5 = lgVar4;
                        eVar5 = eVar4;
                        C0(iVar, eVar5, lgVar5, !p0(v4VarN), mVarA, i12 & 1008, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    } else {
                        lgVar5 = lgVar4;
                        eVar5 = eVar4;
                        mVarA.s(2017750673);
                        g0(iVar, eVar5, lgVar5, !p0(v4VarN), mVarA, i12 & 1008, 0);
                        mVar2 = mVarA;
                        mVar2.q();
                    }
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    lgVar3 = lgVar5;
                    i11 = iC;
                } else {
                    mVarA.n();
                    if ((i8 & 4) != 0) {
                        i9 &= -897;
                    }
                    if ((i8 & 8) != 0) {
                        i9 &= -7169;
                    }
                    i12 = i9;
                    eVar4 = eVar2;
                    lgVar4 = lgVar2;
                }
                iC = i10;
                mVarA.H();
                if (w.P()) {
                    w.Y(-619286452, i12, -1, "androidx.compose.material3.TimePicker (TimePicker.kt:224)");
                }
                v4VarN = j1.h.n(false, false, false, mVarA, 0, 7);
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = new z1();
                    mVarA.G(objN);
                }
                z1Var = (z1) objN;
                i13 = i12 & 14;
                if (i13 != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                objN2 = mVarA.N();
                if (z6) {
                    objN2 = new p004i1.i(ciVar, z1Var);
                    mVarA.G(objN2);
                } else {
                    objN2 = new p004i1.i(ciVar, z1Var);
                    mVarA.G(objN2);
                }
                iVar = (p004i1.i) objN2;
                Integer numValueOf3 = Integer.valueOf(ciVar.a());
                Integer numValueOf4 = Integer.valueOf(ciVar.f());
                boolean zP2 = mVarA.P(z1Var) | mVarA.P(iVar);
                if (i13 != 4) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                z8 = zP2 | z7;
                objN3 = mVarA.N();
                if (z8) {
                    objN3 = new f(z1Var, iVar, ciVar, null);
                    mVarA.G(objN3);
                } else {
                    objN3 = new f(z1Var, iVar, ciVar, null);
                    mVarA.G(objN3);
                }
                p008n1.Function0.f(numValueOf3, numValueOf4, (Function2) objN3, mVarA, 0);
                if (ai.d(iC, ai.INSTANCE.b())) {
                    mVarA.s(2017551219);
                    lgVar5 = lgVar4;
                    eVar5 = eVar4;
                    C0(iVar, eVar5, lgVar5, !p0(v4VarN), mVarA, i12 & 1008, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                } else {
                    lgVar5 = lgVar4;
                    eVar5 = eVar4;
                    mVarA.s(2017750673);
                    g0(iVar, eVar5, lgVar5, !p0(v4VarN), mVarA, i12 & 1008, 0);
                    mVar2 = mVarA;
                    mVar2.q();
                }
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar5;
                lgVar3 = lgVar5;
                i11 = iC;
            } else {
                mVar2 = mVarA;
                mVar2.n();
                eVar3 = eVar2;
                lgVar3 = lgVar2;
                i11 = i10;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.ng
                    public final Object invoke(Object obj, Object obj2) {
                        return th.q0(ciVar, eVar3, lgVar3, i11, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 48;
        eVar2 = eVar;
        if ((i7 & 384) == 0) {
            if ((i8 & 4) == 0) {
                lgVar2 = lgVar;
                if (mVarA.changed(lgVar2)) {
                }
                i9 |= i15;
            } else {
                lgVar2 = lgVar;
            }
            i9 |= i15;
        } else {
            lgVar2 = lgVar;
        }
        if ((i7 & 3072) == 0) {
            if ((i8 & 8) == 0) {
                i10 = i6;
                if (mVarA.w(i10)) {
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
            z5 = true;
        } else {
            z5 = false;
        }
        if (mVarA.e(z5, i9 & 1)) {
            mVarA.Q();
            if ((i7 & 1) != 0) {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 4) != 0) {
                    lgVarA = mg.f13723a.a(mVarA, 6);
                    i9 &= -897;
                } else {
                    lgVarA = lgVar2;
                }
                if ((i8 & 8) != 0) {
                    i12 = i9 & (-7169);
                    lgVar4 = lgVarA;
                    iC = mg.f13723a.c(mVarA, 6);
                } else {
                    i12 = i9;
                    lgVar4 = lgVarA;
                    iC = i10;
                }
            } else {
                if (i14 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 4) != 0) {
                    lgVarA = mg.f13723a.a(mVarA, 6);
                    i9 &= -897;
                } else {
                    lgVarA = lgVar2;
                }
                if ((i8 & 8) != 0) {
                    i12 = i9 & (-7169);
                    lgVar4 = lgVarA;
                    iC = mg.f13723a.c(mVarA, 6);
                } else {
                    i12 = i9;
                    lgVar4 = lgVarA;
                    iC = i10;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-619286452, i12, -1, "androidx.compose.material3.TimePicker (TimePicker.kt:224)");
            }
            v4VarN = j1.h.n(false, false, false, mVarA, 0, 7);
            objN = mVarA.N();
            companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = new z1();
                mVarA.G(objN);
            }
            z1Var = (z1) objN;
            i13 = i12 & 14;
            if (i13 != 4) {
                z6 = true;
            } else {
                z6 = true;
            }
            objN2 = mVarA.N();
            if (z6) {
                objN2 = new p004i1.i(ciVar, z1Var);
                mVarA.G(objN2);
            } else {
                objN2 = new p004i1.i(ciVar, z1Var);
                mVarA.G(objN2);
            }
            iVar = (p004i1.i) objN2;
            Integer numValueOf5 = Integer.valueOf(ciVar.a());
            Integer numValueOf6 = Integer.valueOf(ciVar.f());
            boolean zP3 = mVarA.P(z1Var) | mVarA.P(iVar);
            if (i13 != 4) {
                z7 = true;
            } else {
                z7 = true;
            }
            z8 = zP3 | z7;
            objN3 = mVarA.N();
            if (z8) {
                objN3 = new f(z1Var, iVar, ciVar, null);
                mVarA.G(objN3);
            } else {
                objN3 = new f(z1Var, iVar, ciVar, null);
                mVarA.G(objN3);
            }
            p008n1.Function0.f(numValueOf5, numValueOf6, (Function2) objN3, mVarA, 0);
            if (ai.d(iC, ai.INSTANCE.b())) {
                mVarA.s(2017551219);
                lgVar5 = lgVar4;
                eVar5 = eVar4;
                C0(iVar, eVar5, lgVar5, !p0(v4VarN), mVarA, i12 & 1008, 0);
                mVar2 = mVarA;
                mVar2.q();
            } else {
                lgVar5 = lgVar4;
                eVar5 = eVar4;
                mVarA.s(2017750673);
                g0(iVar, eVar5, lgVar5, !p0(v4VarN), mVarA, i12 & 1008, 0);
                mVar2 = mVarA;
                mVar2.q();
            }
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar5;
            lgVar3 = lgVar5;
            i11 = iC;
        } else {
            mVar2 = mVarA;
            mVar2.n();
            eVar3 = eVar2;
            lgVar3 = lgVar2;
            i11 = i10;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ng
                public final Object invoke(Object obj, Object obj2) {
                    return th.q0(ciVar, eVar3, lgVar3, i11, i7, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean p0(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q0(ci ciVar, androidx.compose.ui.e eVar, lg lgVar, int i6, int i7, int i8, p008n1.m mVar, int i9) {
        o0(ciVar, eVar, lgVar, i6, mVar, b3.a(i7 | 1), i8);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r0(final androidx.compose.ui.e eVar, final int i6, final ci ciVar, final int i7, final lg lgVar, p008n1.m mVar, final int i8) {
        int i9;
        p008n1.m mVar2;
        int iA;
        p008n1.m mVarA = mVar.A(-1148055889);
        if ((i8 & 6) == 0) {
            i9 = (mVarA.changed(eVar) ? 4 : 2) | i8;
        } else {
            i9 = i8;
        }
        if ((i8 & 48) == 0) {
            i9 |= mVarA.w(i6) ? 32 : 16;
        }
        if ((i8 & 384) == 0) {
            i9 |= (i8 & 512) == 0 ? mVarA.changed(ciVar) : mVarA.P(ciVar) ? 256 : 128;
        }
        if ((i8 & 3072) == 0) {
            i9 |= mVarA.w(i7) ? 2048 : 1024;
        }
        if ((i8 & 24576) == 0) {
            i9 |= mVarA.changed(lgVar) ? 16384 : 8192;
        }
        if (mVarA.e((i9 & 9363) != 9362, i9 & 1)) {
            if (w.P()) {
                w.Y(-1148055889, i9, -1, "androidx.compose.material3.TimeSelector (TimePicker.kt:1403)");
            }
            boolean zF = bi.f(ciVar.c(), i7);
            if (bi.f(i7, bi.INSTANCE.a())) {
                a2.Companion companion = a2.INSTANCE;
                iA = a2.a(wa.m3c_time_picker_hour_selection);
            } else {
                a2.Companion companion2 = a2.INSTANCE;
                iA = a2.a(wa.m3c_time_picker_minute_selection);
            }
            final String strB = j1.b2.b(iA, mVarA, 0);
            long jG = lgVar.g(zF);
            long jH = lgVar.h(zF);
            boolean zChanged = mVarA.changed(strB);
            Object objN = mVarA.N();
            if (zChanged || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.rg
                    public final Object invoke(Object obj) {
                        return th.s0(strB, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarE = u.e(eVar, true, (Function1) objN);
            x1 x1VarI = vc.i(x0.f18321a.v(), mVarA, 6);
            boolean z5 = ((i9 & 7168) == 2048) | ((i9 & 896) == 256 || ((i9 & 512) != 0 && mVarA.P(ciVar)));
            Object objN2 = mVarA.N();
            if (z5 || objN2 == p008n1.m.INSTANCE.a()) {
                objN2 = new Function0() { // from class: i1.sg
                    public final Object invoke() {
                        return th.t0(i7, ciVar);
                    }
                };
                mVarA.G(objN2);
            }
            mVar2 = mVarA;
            gf.d(zF, (Function0) objN2, eVarE, false, x1VarI, jG, 0L, 0.0f, 0.0f, null, null, v1.v.e(-1477282471, true, new g(i7, ciVar, i6, jH), mVarA, 54), mVar2, 0, 48, 1992);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.tg
                public final Object invoke(Object obj, Object obj2) {
                    return th.u0(eVar, i6, ciVar, i7, lgVar, i8, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(String str, g0 g0Var) {
        p002g3.d0.q0(g0Var, p002g3.j.INSTANCE.f());
        p002g3.d0.f0(g0Var, str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(int i6, ci ciVar) {
        if (!bi.f(i6, ciVar.c())) {
            ciVar.b(i6);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u0(androidx.compose.ui.e eVar, int i6, ci ciVar, int i7, lg lgVar, int i8, p008n1.m mVar, int i9) {
        r0(eVar, i6, ciVar, i7, lgVar, mVar, b3.a(i8 | 1));
        return Unit.INSTANCE;
    }

    private static final void v0(final boolean z5, final x1 x1Var, final Function0<Unit> function0, final lg lgVar, final Function3<? super f3, ? super p008n1.m, ? super Integer, Unit> function3, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVar2;
        p008n1.m mVarA = mVar.A(1523811083);
        if ((i6 & 6) == 0) {
            i7 = (mVarA.t(z5) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(x1Var) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i7 |= mVarA.P(function0) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i7 |= mVarA.changed(lgVar) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.P(function3) ? 16384 : 8192;
        }
        if (mVarA.e((i7 & 9363) != 9362, i7 & 1)) {
            if (w.P()) {
                w.Y(1523811083, i7, -1, "androidx.compose.material3.ToggleItem (TimePicker.kt:1359)");
            }
            long jF = lgVar.f(z5);
            long jE = lgVar.e(z5);
            androidx.compose.ui.e eVarF = i3.f(b2.p.a(androidx.compose.ui.e.INSTANCE, z5 ? 0.0f : 1.0f), 0.0f, 1, null);
            boolean z6 = (i7 & 14) == 4;
            Object objN = mVarA.N();
            if (z6 || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.hh
                    public final Object invoke(Object obj) {
                        return th.w0(z5, (g0) obj);
                    }
                };
                mVarA.G(objN);
            }
            C0311y0.m(function0, u.f(eVarF, false, (Function1) objN, 1, null), false, x1Var, r0.f14160a.w(jE, jF, 0L, 0L, mVarA, 24576, 12), null, null, p2.e(x3.h.h(0)), null, function3, mVarA, ((i7 >> 6) & 14) | 12582912 | ((i7 << 6) & 7168) | ((i7 << 15) & 1879048192), 356);
            mVar2 = mVarA;
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ih
                public final Object invoke(Object obj, Object obj2) {
                    return th.x0(z5, x1Var, function0, lgVar, function3, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w0(boolean z5, g0 g0Var) {
        p002g3.d0.r0(g0Var, z5);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(boolean z5, x1 x1Var, Function0 function0, lg lgVar, Function3 function3, int i6, p008n1.m mVar, int i7) {
        v0(z5, x1Var, function0, lgVar, function3, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    private static final void y0(final ci ciVar, final lg lgVar, p008n1.m mVar, final int i6) {
        int i7;
        p008n1.m mVarA = mVar.A(2054675515);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(ciVar) : mVarA.P(ciVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            i7 |= mVarA.changed(lgVar) ? 32 : 16;
        }
        if (mVarA.e((i7 & 19) != 18, i7 & 1)) {
            if (w.P()) {
                w.Y(2054675515, i7, -1, "androidx.compose.material3.VerticalClockDisplay (TimePicker.kt:1153)");
            }
            j.f fVarE = j.f3631a.e();
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            b2.e.Companion companion2 = b2.e.INSTANCE;
            d0 d0VarB = c3.b(fVarE, companion2.l(), mVarA, 6);
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, companion);
            z2.g.Companion companion3 = z2.g.INSTANCE;
            Function0<z2.g> function0A = companion3.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            p008n1.m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0VarB, companion3.e());
            z4.b(mVarA2, i0VarF, companion3.g());
            Function2<z2.g, Integer, Unit> function2B = companion3.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion3.f());
            g3 g3Var = g3.f3568a;
            H(ciVar, lgVar, mVarA, i7 & 126);
            if (ciVar.getIs24hour()) {
                mVarA.s(1364727499);
                mVarA.q();
            } else {
                mVarA.s(1364287361);
                androidx.compose.ui.e eVarR = p2.r(companion, f14686m, 0.0f, 0.0f, 0.0f, 14, null);
                d0 d0VarI = q.i(companion2.o(), false);
                int iA2 = p008n1.h.a(mVarA, 0);
                i0 i0VarF2 = mVarA.f();
                androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarR);
                Function0<z2.g> function0A2 = companion3.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A2);
                } else {
                    mVarA.g();
                }
                p008n1.m mVarA3 = z4.a(mVarA);
                z4.b(mVarA3, d0VarI, companion3.e());
                z4.b(mVarA3, i0VarF2, companion3.g());
                Function2<z2.g, Integer, Unit> function2B2 = companion3.b();
                if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                    mVarA3.G(Integer.valueOf(iA2));
                    mVarA3.c(Integer.valueOf(iA2), function2B2);
                }
                z4.b(mVarA3, eVarE2, companion3.f());
                androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3814a;
                x0 x0Var = x0.f18321a;
                int i8 = i7 << 3;
                A0(i3.t(companion, x0Var.t(), x0Var.s()), ciVar, lgVar, mVarA, 6 | (i8 & 112) | (i8 & 896));
                mVarA.i();
                mVarA.q();
            }
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ph
                public final Object invoke(Object obj, Object obj2) {
                    return th.z0(ciVar, lgVar, i6, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z0(ci ciVar, lg lgVar, int i6, p008n1.m mVar, int i7) {
        y0(ciVar, lgVar, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }
}
