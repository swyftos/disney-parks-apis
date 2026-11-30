package p005g1;

import a1.SelectionColors;
import androidx.compose.animation.h;
import androidx.compose.animation.j;
import androidx.compose.foundation.layout.b0;
import androidx.compose.foundation.layout.e0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.s3;
import androidx.compose.foundation.layout.v3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.foundation.t1;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.k0;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.l0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import androidx.p000activity.BackEventCompat;
import com.baidu.location.LocationConst;
import e2.k;
import h1.s1;
import h1.x1;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import p008k1.c0;
import p008k1.c2;
import p008k1.d3;
import p008k1.g;
import p008k1.k2;
import p008k1.l1;
import p008k1.n3;
import p008k1.o1;
import p008k1.q3;
import u2.d0;
import u3.r;
import u3.t;
import y1.p;
import z.CubicBezierEasing;
import z.b;
import z.h0;
import z.l;
import z.o;
import z.u2;

/* JADX INFO: renamed from: g1.tb, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u008e\u0001\u0010\u0015\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aº\u0001\u0010\"\u001a\u00020\u00012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0014\u0010 \u001a\u0010\u0012\f\u0012\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f0\u001d2\u0014\u0010!\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f0\u001d2\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0013H\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0093\u0001\u0010%\u001a\u00020\u00012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0014\u0010 \u001a\u0010\u0012\f\u0012\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f0\u001d2\u0014\u0010!\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f0\u001d2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0003¢\u0006\u0004\b%\u0010&\u001a/\u0010(\u001a\u00020\u00182\u000e\u0010!\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u0006\u0010'\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010)\u001aG\u00101\u001a\u00020,2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u000e\u0010!\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u0006\u0010/\u001a\u00020.2\u0006\u0010'\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0018H\u0002¢\u0006\u0004\b1\u00102\u001aW\u00105\u001a\u00020,2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u000e\u0010!\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u000e\u0010 \u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u0006\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020,2\u0006\u00100\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u00106\"\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\"\u001a\u0010>\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b<\u0010=\"\u001a\u0010B\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b?\u00105\u0012\u0004\b@\u0010A\"\u001a\u0010E\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u00105\u001a\u0004\bD\u0010=\"\u001a\u0010H\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u00105\u001a\u0004\bG\u0010=\"\u0014\u0010J\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u00105\"\u001a\u0010M\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u00105\u001a\u0004\bL\u0010=\"\u0014\u0010N\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00105\"\u0014\u0010O\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00105\"\u0014\u0010Q\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u00105\"\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T\"\u0014\u0010W\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010T\"\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00180X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z\"\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00180X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010Z\"\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00180X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010Z\"\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020`0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010Z\"\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020`0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010Z\"\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f\"\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010j¨\u0006p²\u0006\f\u0010l\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010m\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010o\u001a\u00020n8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "inputField", "", "expanded", "Lkotlin/Function1;", "onExpandedChange", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Lg1/gb;", "colors", "Lu3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/layout/s3;", "windowInsets", "Landroidx/compose/foundation/layout/e0;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/graphics/x1;Lg1/gb;FFLandroidx/compose/foundation/layout/s3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "Lz/b;", "", "Lz/o;", "animationProgress", "Lk1/l1;", "finalBackProgress", "Lk1/o1;", "Landroidx/activity/e;", "Landroidx/compose/material3/internal/BackEventCompat;", "firstBackEvent", "currentBackEvent", "i", "(Lz/b;Lk1/l1;Lk1/o1;Lk1/o1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;Lg1/gb;FFLandroidx/compose/foundation/layout/s3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;III)V", "surface", "p", "(Lz/b;Lk1/l1;Lk1/o1;Lk1/o1;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/s3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "progress", "D", "(Landroidx/activity/e;FF)F", "Lu3/b;", "constraints", "", "minMargin", "Lu3/t;", "layoutDirection", "predictiveBackMultiplier", "E", "(JILandroidx/activity/e;Lu3/t;FF)I", "height", "maxOffsetY", "F", "(JILandroidx/activity/e;Landroidx/activity/e;IIF)I", "Lg1/he;", "a", "Lg1/he;", "UnspecifiedTextFieldColors", "b", "getSearchBarAsTopBarPadding", "()F", "SearchBarAsTopBarPadding", "c", "getSearchBarCornerRadius$annotations", "()V", "SearchBarCornerRadius", "d", "getDockedExpandedTableMinHeight", "DockedExpandedTableMinHeight", "e", "G", "SearchBarMinWidth", "f", "SearchBarMaxWidth", "g", "H", "SearchBarVerticalPadding", "SearchBarIconOffsetX", "SearchBarPredictiveBackMinMargin", "j", "SearchBarPredictiveBackMaxOffsetY", "Lz/y;", "k", "Lz/y;", "AnimationEnterEasing", "l", "AnimationExitEasing", "Lz/h0;", "m", "Lz/h0;", "AnimationEnterFloatSpec", "n", "AnimationExitFloatSpec", "o", "AnimationPredictiveBackExitFloatSpec", "Lu3/r;", "AnimationEnterSizeSpec", "q", "AnimationExitSizeSpec", "Landroidx/compose/animation/h;", "r", "Landroidx/compose/animation/h;", "DockedEnterTransition", "Landroidx/compose/animation/j;", "s", "Landroidx/compose/animation/j;", "DockedExitTransition", "useFullScreenShape", "showContent", "", "backEvent", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 14 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 15 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 16 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,3:2773\n1285#2,3:2777\n1282#2,6:2780\n1282#2,6:2786\n1282#2,3:2799\n1285#2,3:2803\n1282#2,6:2806\n1282#2,3:2819\n1285#2,3:2823\n1282#2,6:2826\n1282#2,6:2832\n1282#2,6:2838\n1282#2,6:2844\n1282#2,6:2850\n1282#2,6:2856\n1282#2,6:2862\n1282#2,6:2868\n1282#2,6:2874\n1282#2,6:2881\n1282#2,6:2887\n1282#2,6:2893\n1282#2,6:2899\n1282#2,6:2905\n1282#2,6:2911\n1282#2,3:3077\n1285#2,3:3081\n1282#2,6:3084\n1282#2,6:3090\n1282#2,6:3096\n1282#2,6:3102\n1282#2,6:3109\n1282#2,6:3115\n1282#2,6:3121\n1282#2,6:3127\n1282#2,6:3245\n1#3:2765\n607#4:2766\n604#4,6:2767\n607#4:2792\n604#4,6:2793\n607#4:2812\n604#4,6:2813\n607#4:3070\n604#4,6:3071\n605#5:2776\n605#5:2802\n605#5:2822\n605#5:3080\n75#6:2880\n75#6:3108\n79#7,6:2917\n86#7,3:2932\n89#7,2:2941\n79#7,6:2954\n86#7,3:2969\n89#7,2:2978\n93#7:2983\n79#7,6:2995\n86#7,3:3010\n89#7,2:3019\n93#7:3024\n79#7,6:3036\n86#7,3:3051\n89#7,2:3060\n93#7:3065\n93#7:3069\n79#7,6:3133\n86#7,3:3148\n89#7,2:3157\n79#7,6:3170\n86#7,3:3185\n89#7,2:3194\n93#7:3199\n79#7,6:3211\n86#7,3:3226\n89#7,2:3235\n93#7:3240\n93#7:3244\n347#8,9:2923\n356#8:2943\n347#8,9:2960\n356#8,3:2980\n347#8,9:3001\n356#8,3:3021\n347#8,9:3042\n356#8,3:3062\n357#8,2:3067\n347#8,9:3139\n356#8:3159\n347#8,9:3176\n356#8,3:3196\n347#8,9:3217\n356#8,3:3237\n357#8,2:3242\n4206#9,6:2935\n4206#9,6:2972\n4206#9,6:3013\n4206#9,6:3054\n4206#9,6:3151\n4206#9,6:3188\n4206#9,6:3229\n70#10:2944\n67#10,9:2945\n77#10:2984\n70#10:2985\n67#10,9:2986\n77#10:3025\n70#10:3026\n67#10,9:3027\n77#10:3066\n70#10:3160\n67#10,9:3161\n77#10:3200\n87#11:3201\n84#11,9:3202\n94#11:3241\n85#12:3251\n85#12:3257\n85#12:3258\n66#13:3252\n66#13:3259\n60#13:3265\n33#14:3253\n33#14:3260\n53#15,3:3254\n53#15,3:3261\n113#16:3264\n113#16:3266\n113#16:3267\n113#16:3268\n113#16:3269\n113#16:3270\n113#16:3271\n113#16:3272\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt\n*L\n235#1:2759,6\n357#1:2773,3\n357#1:2777,3\n360#1:2780,6\n440#1:2786,6\n451#1:2799,3\n451#1:2803,3\n455#1:2806,6\n546#1:2819,3\n546#1:2823,3\n547#1:2826,6\n548#1:2832,6\n549#1:2838,6\n550#1:2844,6\n552#1:2850,6\n568#1:2856,6\n569#1:2862,6\n687#1:2868,6\n830#1:2874,6\n2099#1:2881,6\n2103#1:2887,6\n2130#1:2893,6\n2172#1:2899,6\n2177#1:2905,6\n2192#1:2911,6\n2325#1:3077,3\n2325#1:3081,3\n2326#1:3084,6\n2400#1:3090,6\n2402#1:3096,6\n2411#1:3102,6\n2423#1:3109,6\n2448#1:3115,6\n2454#1:3121,6\n2485#1:3127,6\n2594#1:3245,6\n357#1:2766\n357#1:2767,6\n451#1:2792\n451#1:2793,6\n546#1:2812\n546#1:2813,6\n2325#1:3070\n2325#1:3071,6\n357#1:2776\n451#1:2802\n546#1:2822\n2325#1:3080\n2095#1:2880\n2420#1:3108\n2173#1:2917,6\n2173#1:2932,3\n2173#1:2941,2\n2182#1:2954,6\n2182#1:2969,3\n2182#1:2978,2\n2182#1:2983\n2183#1:2995,6\n2183#1:3010,3\n2183#1:3019,2\n2183#1:3024\n2187#1:3036,6\n2187#1:3051,3\n2187#1:3060,2\n2187#1:3065\n2173#1:3069\n2451#1:3133,6\n2451#1:3148,3\n2451#1:3157,2\n2459#1:3170,6\n2459#1:3185,3\n2459#1:3194,2\n2459#1:3199\n2478#1:3211,6\n2478#1:3226,3\n2478#1:3235,2\n2478#1:3240\n2451#1:3244\n2173#1:2923,9\n2173#1:2943\n2182#1:2960,9\n2182#1:2980,3\n2183#1:3001,9\n2183#1:3021,3\n2187#1:3042,9\n2187#1:3062,3\n2173#1:3067,2\n2451#1:3139,9\n2451#1:3159\n2459#1:3176,9\n2459#1:3196,3\n2478#1:3217,9\n2478#1:3237,3\n2451#1:3242,2\n2173#1:2935,6\n2182#1:2972,6\n2183#1:3013,6\n2187#1:3054,6\n2451#1:3151,6\n2459#1:3188,6\n2478#1:3229,6\n2182#1:2944\n2182#1:2945,9\n2182#1:2984\n2183#1:2985\n2183#1:2986,9\n2183#1:3025\n2187#1:3026\n2187#1:3027,9\n2187#1:3066\n2459#1:3160\n2459#1:3161,9\n2459#1:3200\n2478#1:3201\n2478#1:3202,9\n2478#1:3241\n2099#1:3251\n2130#1:3257\n2400#1:3258\n2110#1:3252\n2431#1:3259\n2709#1:3265\n2112#1:3253\n2436#1:3260\n2112#1:3254,3\n2436#1:3261,3\n2708#1:3264\n2710#1:3266\n2712#1:3267\n2713#1:3268\n2714#1:3269\n2716#1:3270\n2718#1:3271\n2720#1:3272\n*E\n"})
public final class C0339tb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final he f14854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f14855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f14856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f14857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f14858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f14859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f14860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f14861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f14862i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f14863j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final CubicBezierEasing f14864k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final CubicBezierEasing f14865l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final h0<Float> f14866m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final h0<Float> f14867n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final h0<Float> f14868o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final h0<r> f14869p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final h0<r> f14870q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final h f14871r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final j f14872s;

    /* JADX INFO: renamed from: g1.tb$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$3$1", f = "SearchBar.kt", i = {}, l = {559}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14873j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ b<Float, o> f14874k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ boolean f14875l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ l1 f14876m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ o1<BackEventCompat> f14877n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ o1<BackEventCompat> f14878o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<Float, o> bVar, boolean z6, l1 l1Var, o1<BackEventCompat> o1Var, o1<BackEventCompat> o1Var2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f14874k = bVar;
            this.f14875l = z6;
            this.f14876m = l1Var;
            this.f14877n = o1Var;
            this.f14878o = o1Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f14874k, this.f14875l, this.f14876m, this.f14877n, this.f14878o, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        public final Object invokeSuspend(Object obj) {
            h0 h0Var;
            a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14873j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f14874k.m().floatValue() <= 0.0f || this.f14874k.m().floatValue() >= 1.0f) {
                    h0Var = this.f14875l ? C0339tb.f14866m : C0339tb.f14867n;
                } else {
                    h0Var = C0339tb.f14868o;
                }
                h0 h0Var2 = h0Var;
                float f6 = this.f14875l ? 1.0f : 0.0f;
                if (this.f14874k.m().floatValue() != f6) {
                    b<Float, o> bVar = this.f14874k;
                    Float fBoxFloat = Boxing.boxFloat(f6);
                    this.f14873j = 1;
                    aVar = this;
                    if (b.f(bVar, fBoxFloat, h0Var2, null, null, aVar, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (!aVar.f14875l) {
                    aVar.f14876m.o(Float.NaN);
                    aVar.f14877n.setValue(null);
                    aVar.f14878o.setValue(null);
                }
                return Unit.INSTANCE;
            }
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            aVar = this;
            if (!aVar.f14875l) {
                aVar.f14876m.o(Float.NaN);
                aVar.f14877n.setValue(null);
                aVar.f14878o.setValue(null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: g1.tb$b, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lln0/i;", "Landroidx/activity/e;", "Landroidx/compose/material3/internal/BackEventCompat;", "progress", "", "<anonymous>", "(Lln0/i;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1", f = "SearchBar.kt", i = {}, l = {570}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<ln0.i<? extends BackEventCompat>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        int f14879j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        /* synthetic */ Object f14880k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ t1 f14881l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        final /* synthetic */ l1 f14882m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        final /* synthetic */ b<Float, o> f14883n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f14884o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ p0 f14885p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ o1<BackEventCompat> f14886q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ o1<BackEventCompat> f14887r;

        /* JADX INFO: renamed from: g1.tb$b$a */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1$1", f = "SearchBar.kt", i = {}, l = {573}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f14888j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            final /* synthetic */ l1 f14889k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ ln0.i<BackEventCompat> f14890l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ z.b<Float, o> f14891m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            final /* synthetic */ Function1<Boolean, Unit> f14892n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            final /* synthetic */ p0 f14893o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ o1<BackEventCompat> f14894p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ o1<BackEventCompat> f14895q;

            /* JADX INFO: renamed from: g1.tb$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0198a<T> implements ln0.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ o1<BackEventCompat> f14896a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ o1<BackEventCompat> f14897b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ z.b<Float, o> f14898c;

                C0198a(o1<BackEventCompat> o1Var, o1<BackEventCompat> o1Var2, z.b<Float, o> bVar) {
                    this.f14896a = o1Var;
                    this.f14897b = o1Var2;
                    this.f14898c = bVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(BackEventCompat backEventCompat, Continuation<? super Unit> continuation) {
                    if (this.f14896a.getValue() == null) {
                        this.f14896a.setValue(backEventCompat);
                    }
                    this.f14897b.setValue(backEventCompat);
                    Object objT = this.f14898c.t(Boxing.boxFloat(1 - x1.f16475a.a(backEventCompat.getProgress())), continuation);
                    return objT == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objT : Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: g1.tb$b$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1$1$2", f = "SearchBar.kt", i = {}, l = {585}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                int f14899j;

                /* JADX INFO: renamed from: k, reason: collision with root package name */
                final /* synthetic */ z.b<Float, o> f14900k;

                /* JADX INFO: renamed from: l, reason: collision with root package name */
                final /* synthetic */ l1 f14901l;

                /* JADX INFO: renamed from: m, reason: collision with root package name */
                final /* synthetic */ o1<BackEventCompat> f14902m;

                /* JADX INFO: renamed from: n, reason: collision with root package name */
                final /* synthetic */ o1<BackEventCompat> f14903n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(z.b<Float, o> bVar, l1 l1Var, o1<BackEventCompat> o1Var, o1<BackEventCompat> o1Var2, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f14900k = bVar;
                    this.f14901l = l1Var;
                    this.f14902m = o1Var;
                    this.f14903n = o1Var2;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f14900k, this.f14901l, this.f14902m, this.f14903n, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    b bVar;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f14899j;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        z.b<Float, o> bVar2 = this.f14900k;
                        Float fBoxFloat = Boxing.boxFloat(1.0f);
                        h0 h0Var = C0339tb.f14868o;
                        this.f14899j = 1;
                        bVar = this;
                        if (z.b.f(bVar2, fBoxFloat, h0Var, null, null, bVar, 12, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        bVar = this;
                    }
                    bVar.f14901l.o(Float.NaN);
                    bVar.f14902m.setValue(null);
                    bVar.f14903n.setValue(null);
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(l1 l1Var, ln0.i<BackEventCompat> iVar, z.b<Float, o> bVar, Function1<? super Boolean, Unit> function1, p0 p0Var, o1<BackEventCompat> o1Var, o1<BackEventCompat> o1Var2, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f14889k = l1Var;
                this.f14890l = iVar;
                this.f14891m = bVar;
                this.f14892n = function1;
                this.f14893o = p0Var;
                this.f14894p = o1Var;
                this.f14895q = o1Var2;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f14889k, this.f14890l, this.f14891m, this.f14892n, this.f14893o, this.f14894p, this.f14895q, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f14888j;
                try {
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.f14889k.o(Float.NaN);
                        ln0.i<BackEventCompat> iVar = this.f14890l;
                        C0198a c0198a = new C0198a(this.f14894p, this.f14895q, this.f14891m);
                        this.f14888j = 1;
                        if (iVar.collect(c0198a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.f14889k.o(this.f14891m.m().floatValue());
                    this.f14892n.invoke(Boxing.boxBoolean(false));
                } catch (CancellationException unused) {
                    kotlinx.coroutines.i.d(this.f14893o, (CoroutineContext) null, (r0) null, new b(this.f14891m, this.f14889k, this.f14894p, this.f14895q, null), 3, (Object) null);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(t1 t1Var, l1 l1Var, b<Float, o> bVar, Function1<? super Boolean, Unit> function1, p0 p0Var, o1<BackEventCompat> o1Var, o1<BackEventCompat> o1Var2, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f14881l = t1Var;
            this.f14882m = l1Var;
            this.f14883n = bVar;
            this.f14884o = function1;
            this.f14885p = p0Var;
            this.f14886q = o1Var;
            this.f14887r = o1Var2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(ln0.i<BackEventCompat> iVar, Continuation<? super Unit> continuation) {
            return create(iVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f14881l, this.f14882m, this.f14883n, this.f14884o, this.f14885p, this.f14886q, this.f14887r, continuation);
            iVar.f14880k = obj;
            return iVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f14879j;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                ln0.i iVar = (ln0.i) this.f14880k;
                t1 t1Var = this.f14881l;
                a aVar = new a(this.f14882m, iVar, this.f14883n, this.f14884o, this.f14885p, this.f14886q, this.f14887r, null);
                this.f14879j = 1;
                if (t1.e(t1Var, null, aVar, this, 1, null) == coroutine_suspended) {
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
    }

    /* JADX INFO: renamed from: g1.tb$c */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.x1 f14904a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ gb f14905b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f14906c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f14907d;

        c(androidx.compose.ui.graphics.x1 x1Var, gb gbVar, float f6, float f7) {
            this.f14904a = x1Var;
            this.f14905b = gbVar;
            this.f14906c = f6;
            this.f14907d = f7;
        }

        public final void a(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(-1304392981, i6, -1, "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:2119)");
            }
            pd.c(null, this.f14904a, this.f14905b.getContainerColor(), d2.g(this.f14905b.getContainerColor(), composer, 0), this.f14906c, this.f14907d, null, i2.f13560a.a(), composer, 12582912, 65);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((Composer) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: g1.tb$d */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarImpl$wrappedContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n1282#2,6:2759\n87#3:2765\n84#3,9:2766\n94#3:2805\n79#4,6:2775\n86#4,3:2790\n89#4,2:2799\n93#4:2804\n347#5,9:2781\n356#5,3:2801\n4206#6,6:2793\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarImpl$wrappedContent$1\n*L\n2136#1:2759,6\n2136#1:2765\n2136#1:2766,9\n2136#1:2805\n2136#1:2775,6\n2136#1:2790,3\n2136#1:2799,2\n2136#1:2804\n2136#1:2781,9\n2136#1:2801,3\n2136#1:2793,6\n*E\n"})
    static final class d implements Function2<Composer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b<Float, o> f14908a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ gb f14909b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<e0, Composer, Integer, Unit> f14910c;

        /* JADX WARN: Multi-variable type inference failed */
        d(b<Float, o> bVar, gb gbVar, Function3<? super e0, ? super Composer, ? super Integer, Unit> function3) {
            this.f14908a = bVar;
            this.f14909b = gbVar;
            this.f14910c = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(b bVar, x0 x0Var) {
            x0Var.c(((Number) bVar.m()).floatValue());
            return Unit.INSTANCE;
        }

        public final void b(Composer composer, int i6) {
            if (!composer.g((i6 & 3) != 2, i6 & 1)) {
                composer.r();
                return;
            }
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1831594093, i6, -1, "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:2135)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean zR = composer.R(this.f14908a);
            final b<Float, o> bVar = this.f14908a;
            Object objO = composer.O();
            if (zR || objO == Composer.INSTANCE.a()) {
                objO = new Function1() { // from class: g1.ub
                    public final Object invoke(Object obj) {
                        return C0339tb.d.c(bVar, (x0) obj);
                    }
                };
                composer.I(objO);
            }
            Modifier modifierA = w0.a(companion, (Function1) objO);
            gb gbVar = this.f14909b;
            Function3<e0, Composer, Integer, Unit> function3 = this.f14910c;
            d0 d0VarA = b0.a(androidx.compose.foundation.layout.i.f3440a.k(), y1.e.INSTANCE.k(), composer, 0);
            int iA = g.a(composer, 0);
            c0 c0VarI = composer.i();
            Modifier modifierE = androidx.compose.ui.c.e(composer, modifierA);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composer.E() == null) {
                g.d();
            }
            composer.n();
            if (composer.getInserting()) {
                composer.V(function0A);
            } else {
                composer.j();
            }
            Composer composerA = q3.a(composer);
            q3.b(composerA, d0VarA, companion2.e());
            q3.b(composerA, c0VarI, companion2.g());
            Function2<w2.g, Integer, Unit> function2B = companion2.b();
            if (composerA.getInserting() || !Intrinsics.areEqual(composerA.O(), Integer.valueOf(iA))) {
                composerA.I(Integer.valueOf(iA));
                composerA.e(Integer.valueOf(iA), function2B);
            }
            q3.b(composerA, modifierE, companion2.f());
            f0 f0Var = f0.f3379a;
            b6.c(null, 0.0f, gbVar.getDividerColor(), composer, 0, 3);
            function3.invoke(f0Var, composer, 6);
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

    /* JADX INFO: renamed from: g1.tb$e */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2758:1\n563#2,2:2759\n34#2,6:2761\n565#2:2767\n563#2,2:2768\n34#2,6:2770\n565#2:2776\n117#2,2:2777\n34#2,6:2779\n119#2:2785\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarLayout$2$1\n*L\n2195#1:2759,2\n2195#1:2761,6\n2195#1:2767\n2196#1:2768,2\n2196#1:2770,6\n2196#1:2776\n2197#1:2777,2\n2197#1:2779,6\n2197#1:2785\n*E\n"})
    static final class e implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b<Float, o> f14911a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f14912b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ o1<BackEventCompat> f14913c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ l1 f14914d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ o1<BackEventCompat> f14915e;

        e(b<Float, o> bVar, s1 s1Var, o1<BackEventCompat> o1Var, l1 l1Var, o1<BackEventCompat> o1Var2) {
            this.f14911a = bVar;
            this.f14912b = s1Var;
            this.f14913c = o1Var;
            this.f14914d = l1Var;
            this.f14915e = o1Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(m mVar, long j6, o1 o1Var, float f6, float f7, o1 o1Var2, int i6, v vVar, int i7, v vVar2, int i8, v vVar3, int i9, v.a aVar) {
            int iO1 = mVar.o1(C0339tb.f14862i);
            int iE = C0339tb.E(j6, iO1, (BackEventCompat) o1Var.getValue(), mVar.getLayoutDirection(), f6, f7);
            int iF = C0339tb.F(j6, iO1, (BackEventCompat) o1Var.getValue(), (BackEventCompat) o1Var2.getValue(), i6, mVar.o1(C0339tb.f14863j), f7);
            v.a.R(aVar, vVar, iE, iF + i7, 0.0f, 4, null);
            int i10 = iF + i8;
            v.a.R(aVar, vVar2, iE, i10, 0.0f, 4, null);
            if (vVar3 != null) {
                v.a.R(aVar, vVar3, iE, i10 + vVar2.getHeight() + i9, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // u2.d0
        public final u2.e0 e(final m mVar, List<? extends u2.c0> list, final long j6) throws KotlinNothingValueException {
            u2.c0 c0Var;
            final v vVarN0;
            int i6;
            int iK;
            final float fFloatValue = this.f14911a.m().floatValue();
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                u2.c0 c0Var2 = list.get(i7);
                if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var2), "InputField")) {
                    List<? extends u2.c0> list2 = list;
                    int size2 = list2.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        u2.c0 c0Var3 = list.get(i8);
                        if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var3), "Surface")) {
                            int size3 = list2.size();
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size3) {
                                    c0Var = null;
                                    break;
                                }
                                c0Var = list.get(i9);
                                if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var), "Content")) {
                                    break;
                                }
                                i9++;
                            }
                            u2.c0 c0Var4 = c0Var;
                            final int iB = this.f14912b.b(mVar) + mVar.o1(C0339tb.H());
                            int iO1 = mVar.o1(C0339tb.H());
                            int iG = u3.c.g(j6, c0Var2.m0(u3.b.k(j6)));
                            int iF = u3.c.f(j6, c0Var2.a0(u3.b.l(j6)));
                            int iRoundToInt = MathKt.roundToInt(u3.b.l(j6) * 0.9f);
                            int iRoundToInt2 = MathKt.roundToInt(u3.b.k(j6) * 0.9f);
                            final float fD = C0339tb.D(this.f14913c.getValue(), fFloatValue, this.f14914d.a());
                            int iC = w3.c.c(iG, iRoundToInt, fD);
                            int i10 = iB + iF;
                            int iC2 = w3.c.c(i10, iRoundToInt2, fD);
                            int iL = u3.b.l(j6);
                            int iK2 = u3.b.k(j6);
                            int iC3 = w3.c.c(iC, iL, fFloatValue);
                            final int iC4 = w3.c.c(iC2, iK2, fFloatValue);
                            final int iC5 = w3.c.c(iB, 0, fFloatValue);
                            final int iC6 = w3.c.c(0, iO1, fFloatValue);
                            final v vVarN1 = c0Var2.n0(u3.c.a(iC3, iL, iF, iF));
                            int width = vVarN1.getWidth();
                            final v vVarN2 = c0Var3.n0(u3.b.INSTANCE.c(width, iC4 - iC5));
                            if (c0Var4 != null) {
                                if (u3.b.g(j6)) {
                                    i6 = 0;
                                    iK = RangesKt.coerceAtLeast(u3.b.k(j6) - (i10 + iO1), 0);
                                } else {
                                    i6 = 0;
                                    iK = u3.b.k(j6);
                                }
                                vVarN0 = c0Var4.n0(u3.c.a(width, width, i6, iK));
                            } else {
                                vVarN0 = null;
                            }
                            final o1<BackEventCompat> o1Var = this.f14913c;
                            final o1<BackEventCompat> o1Var2 = this.f14915e;
                            return m.q1(mVar, width, iC4, null, new Function1() { // from class: g1.vb
                                public final Object invoke(Object obj) {
                                    return C0339tb.e.d(mVar, j6, o1Var, fFloatValue, fD, o1Var2, iC4, vVarN2, iC5, vVarN1, iB, vVarN0, iC6, (v.a) obj);
                                }
                            }, 4, null);
                        }
                        i8++;
                        mVar = mVar;
                        j6 = j6;
                    }
                    w3.b.f("Collection contains no element matching the predicate.");
                    throw new KotlinNothingValueException();
                }
            }
            w3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: g1.tb$f */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements l0, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f14916a;

        f(Function0 function0) {
            this.f14916a = function0;
        }

        @Override // androidx.compose.ui.graphics.l0
        public final /* synthetic */ long a() {
            return ((i0) this.f14916a.invoke()).getValue();
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof l0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        public final Function<?> getFunctionDelegate() {
            return this.f14916a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    static {
        i0.Companion companion = i0.INSTANCE;
        f14854a = new he(companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), new SelectionColors(companion.i(), companion.i(), null), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), companion.i(), null);
        float f6 = 8;
        f14855b = u3.h.h(f6);
        f14856c = u3.h.h(lb.f13890a.l() / 2);
        f14857d = u3.h.h(240);
        f14858e = u3.h.h(360);
        f14859f = u3.h.h(720);
        f14860g = u3.h.h(f6);
        f14861h = u3.h.h(4);
        f14862i = u3.h.h(f6);
        f14863j = u3.h.h(24);
        CubicBezierEasing cubicBezierEasingB = j1.b0.f17581a.b();
        f14864k = cubicBezierEasingB;
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.0f, 1.0f, 0.0f, 1.0f);
        f14865l = cubicBezierEasing;
        u2 u2VarK = l.k(600, 100, cubicBezierEasingB);
        f14866m = u2VarK;
        u2 u2VarK2 = l.k(350, 100, cubicBezierEasing);
        f14867n = u2VarK2;
        f14868o = l.l(350, 0, cubicBezierEasing, 2, null);
        u2 u2VarK3 = l.k(600, 100, cubicBezierEasingB);
        f14869p = u2VarK3;
        u2 u2VarK4 = l.k(350, 100, cubicBezierEasing);
        f14870q = u2VarK4;
        f14871r = androidx.compose.animation.f.o(u2VarK, 0.0f, 2, null).c(androidx.compose.animation.f.m(u2VarK3, null, false, null, 14, null));
        f14872s = androidx.compose.animation.f.q(u2VarK2, 0.0f, 2, null).c(androidx.compose.animation.f.y(u2VarK4, null, false, null, 14, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float D(BackEventCompat backEventCompat, float f6, float f7) {
        if (backEventCompat == null) {
            return 0.0f;
        }
        if (Float.isNaN(f7)) {
            return 1.0f;
        }
        if (f7 <= 0.0f) {
            return 0.0f;
        }
        return f6 / f7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int E(long j6, int i6, BackEventCompat backEventCompat, t tVar, float f6, float f7) {
        if (backEventCompat == null || f7 == 0.0f) {
            return 0;
        }
        return MathKt.roundToInt(((u3.b.l(j6) * 0.05f) - i6) * (1 - f6) * f7 * (backEventCompat.getSwipeEdge() == 0 ? 1 : -1) * (tVar == t.Ltr ? 1 : -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int F(long j6, int i6, BackEventCompat backEventCompat, BackEventCompat backEventCompat2, int i7, int i8, float f6) {
        if (backEventCompat2 == null || backEventCompat == null || f6 == 0.0f) {
            return 0;
        }
        int iMin = Math.min(Math.max(0, ((u3.b.k(j6) - i7) / 2) - i6), i8);
        float touchY = backEventCompat.getTouchY() - backEventCompat2.getTouchY();
        return MathKt.roundToInt(w3.c.c(0, iMin, Math.abs(touchY) / u3.b.k(j6)) * f6 * Math.signum(touchY));
    }

    public static final float G() {
        return f14858e;
    }

    public static final float H() {
        return f14860g;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010c  */
    /* JADX WARN: Code duplicated, block: B:102:0x0111  */
    /* JADX WARN: Code duplicated, block: B:104:0x0115  */
    /* JADX WARN: Code duplicated, block: B:106:0x011d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0120  */
    /* JADX WARN: Code duplicated, block: B:111:0x0131  */
    /* JADX WARN: Code duplicated, block: B:112:0x0134  */
    /* JADX WARN: Code duplicated, block: B:115:0x013d  */
    /* JADX WARN: Code duplicated, block: B:117:0x014d  */
    /* JADX WARN: Code duplicated, block: B:130:0x0177 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0179  */
    /* JADX WARN: Code duplicated, block: B:134:0x0181  */
    /* JADX WARN: Code duplicated, block: B:135:0x018a  */
    /* JADX WARN: Code duplicated, block: B:138:0x018f  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:141:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:152:0x01de  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:158:0x020b  */
    /* JADX WARN: Code duplicated, block: B:160:0x020e  */
    /* JADX WARN: Code duplicated, block: B:162:0x0212  */
    /* JADX WARN: Code duplicated, block: B:166:0x0227  */
    /* JADX WARN: Code duplicated, block: B:169:0x023c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0245  */
    /* JADX WARN: Code duplicated, block: B:173:0x0254  */
    /* JADX WARN: Code duplicated, block: B:176:0x026d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0270  */
    /* JADX WARN: Code duplicated, block: B:180:0x0278  */
    /* JADX WARN: Code duplicated, block: B:182:0x027e  */
    /* JADX WARN: Code duplicated, block: B:187:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:190:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:191:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:196:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:201:0x0353  */
    /* JADX WARN: Code duplicated, block: B:203:0x0363  */
    /* JADX WARN: Code duplicated, block: B:206:0x0378  */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007b  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00db  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:89:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:93:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:97:0x0104  */
    public static final void h(final Function2<? super Composer, ? super Integer, Unit> function2, boolean z6, final Function1<? super Boolean, Unit> function1, Modifier modifier, androidx.compose.ui.graphics.x1 x1Var, gb gbVar, float f6, float f7, s3 s3Var, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7) {
        int i8;
        Function1<? super Boolean, Unit> function4;
        Modifier modifier2;
        androidx.compose.ui.graphics.x1 x1Var2;
        gb gbVarJ;
        int i9;
        float f8;
        int i10;
        int i11;
        int i12;
        s3 s3VarP;
        int i13;
        boolean z7;
        final boolean z8;
        Composer composer2;
        final float f9;
        final float f10;
        final s3 s3Var2;
        final Modifier modifier3;
        final androidx.compose.ui.graphics.x1 x1Var3;
        final gb gbVar2;
        d3 d3VarF;
        androidx.compose.ui.graphics.x1 x1VarM;
        Composer composer3;
        float fO;
        float fN;
        float f11;
        s3 s3Var3;
        float f12;
        gb gbVar3;
        androidx.compose.ui.graphics.x1 x1Var4;
        int i14;
        Object objO;
        Composer.Companion companion;
        p0 p0Var;
        Object objO2;
        b bVar;
        Object objO3;
        l1 l1Var;
        Object objO4;
        int i15;
        o1 o1Var;
        Object objO5;
        o1 o1Var2;
        Boolean boolValueOf;
        boolean z9;
        boolean z10;
        Object objO6;
        Boolean bool;
        l1 l1Var2;
        Object objO7;
        t1 t1Var;
        boolean z11;
        boolean zR;
        Object objO8;
        b bVar2;
        int i16;
        Composer composer4;
        l1 l1Var3;
        float f13;
        Composer composerD = composer.D(1451547856);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (composerD.R(function2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= composerD.w(z6) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
            function4 = function1;
        } else {
            function4 = function1;
            if ((i6 & 384) == 0) {
                i8 |= composerD.R(function4) ? 256 : 128;
            }
        }
        int i17 = i7 & 8;
        if (i17 == 0) {
            if ((i6 & 3072) == 0) {
                modifier2 = modifier;
                i8 |= composerD.changed(modifier2) ? 2048 : 1024;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    int i18 = composerD.changed(x1Var2) ? 16384 : 8192;
                    i8 |= i18;
                } else {
                    x1Var2 = x1Var;
                }
                i8 |= i18;
            } else {
                x1Var2 = x1Var;
            }
            if ((196608 & i6) == 0) {
                if ((i7 & 32) == 0) {
                    gbVarJ = gbVar;
                    int i19 = composerD.changed(gbVarJ) ? 131072 : 65536;
                    i8 |= i19;
                } else {
                    gbVarJ = gbVar;
                }
                i8 |= i19;
            } else {
                gbVarJ = gbVar;
            }
            i9 = i7 & 64;
            if (i9 != 0) {
                if ((1572864 & i6) == 0) {
                    f8 = f6;
                    if (composerD.x(f8)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 128;
                if (i11 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (composerD.x(f7)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i8 |= i12;
                }
                if ((i6 & 100663296) == 0) {
                    if ((i7 & 256) == 0) {
                        s3VarP = s3Var;
                        int i20 = composerD.changed(s3VarP) ? 67108864 : 33554432;
                        i8 |= i20;
                    } else {
                        s3VarP = s3Var;
                    }
                    i8 |= i20;
                } else {
                    s3VarP = s3Var;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.R(function3)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (composerD.g(z7, i8 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0 || composerD.s()) {
                            if (i17 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarM = lb.f13890a.m(composerD, 6);
                                i8 &= -57345;
                            } else {
                                x1VarM = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                composer3 = composerD;
                                i8 &= -458753;
                                gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            } else {
                                composer3 = composerD;
                            }
                            if (i9 != 0) {
                                fO = lb.f13890a.o();
                            } else {
                                fO = f6;
                            }
                            if (i11 != 0) {
                                fN = lb.f13890a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i7 & 256) != 0) {
                                s3VarP = lb.f13890a.p(composer3, 6);
                                i8 &= -234881025;
                            }
                            f11 = fO;
                            s3Var3 = s3VarP;
                            f12 = fN;
                            gbVar3 = gbVarJ;
                            x1Var4 = x1VarM;
                            i14 = i8;
                        } else {
                            composerD.r();
                            if ((i7 & 16) != 0) {
                                i8 &= -57345;
                            }
                            if ((i7 & 32) != 0) {
                                i8 &= -458753;
                            }
                            if ((i7 & 256) != 0) {
                                i8 &= -234881025;
                            }
                            f12 = f7;
                            s3Var3 = s3VarP;
                            x1Var4 = x1Var2;
                            gbVar3 = gbVarJ;
                            f11 = f8;
                            composer3 = composerD;
                            i14 = i8;
                        }
                        composer3.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                        }
                        objO = composer3.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composer3);
                            composer3.I(objO);
                        }
                        p0Var = (p0) objO;
                        objO2 = composer3.O();
                        if (objO2 == companion.a()) {
                            if (z6) {
                                f13 = 1.0f;
                            } else {
                                f13 = 0.0f;
                            }
                            objO2 = z.c.b(f13, 0.0f, 2, null);
                            composer3.I(objO2);
                        }
                        bVar = (b) objO2;
                        objO3 = composer3.O();
                        if (objO3 == companion.a()) {
                            objO3 = c2.a(Float.NaN);
                            composer3.I(objO3);
                        }
                        l1Var = (l1) objO3;
                        objO4 = composer3.O();
                        if (objO4 == companion.a()) {
                            i15 = 2;
                            objO4 = k0.d(null, null, 2, null);
                            composer3.I(objO4);
                        } else {
                            i15 = 2;
                        }
                        o1Var = (o1) objO4;
                        objO5 = composer3.O();
                        if (objO5 == companion.a()) {
                            objO5 = k0.d(null, null, i15, null);
                            composer3.I(objO5);
                        }
                        o1Var2 = (o1) objO5;
                        boolValueOf = Boolean.valueOf(z6);
                        boolean zR2 = composer3.R(bVar);
                        if ((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = zR2 | z9;
                        objO6 = composer3.O();
                        if (!z10 || objO6 == companion.a()) {
                            bool = boolValueOf;
                            l1Var2 = l1Var;
                            z8 = z6;
                            a aVar = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                            composer3.I(aVar);
                            objO6 = aVar;
                        } else {
                            l1Var2 = l1Var;
                            z8 = z6;
                            bool = boolValueOf;
                        }
                        int i21 = (i14 >> 3) & 14;
                        p008k1.Function0.g(bool, (Function2) objO6, composer3, i21);
                        objO7 = composer3.O();
                        if (objO7 == companion.a()) {
                            objO7 = new t1();
                            composer3.I(objO7);
                        }
                        t1Var = (t1) objO7;
                        boolean zR3 = composer3.R(bVar);
                        if ((i14 & 896) == 256) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zR = zR3 | z11 | composer3.R(p0Var);
                        objO8 = composer3.O();
                        if (!zR || objO8 == companion.a()) {
                            bVar2 = bVar;
                            l1 l1Var4 = l1Var2;
                            i16 = i14;
                            composer4 = composer3;
                            i iVar = new i(t1Var, l1Var4, bVar2, function4, p0Var, o1Var, o1Var2, null);
                            l1Var3 = l1Var4;
                            composer4.I(iVar);
                            objO8 = iVar;
                        } else {
                            int i22 = i14;
                            l1Var3 = l1Var2;
                            i16 = i22;
                            bVar2 = bVar;
                            composer4 = composer3;
                        }
                        h1.d0.e(z8, (Function2) objO8, composer4, i21, 0);
                        int i23 = i16 << 6;
                        gb gbVar4 = gbVar3;
                        float f14 = f12;
                        composer2 = composer4;
                        Modifier modifier4 = modifier2;
                        float f15 = f11;
                        androidx.compose.ui.graphics.x1 x1Var5 = x1Var4;
                        i(bVar2, l1Var3, o1Var, o1Var2, modifier4, function2, x1Var5, gbVar4, f15, f14, s3Var3, function3, composer2, b.f24050m | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i23) | (29360128 & i23) | (234881024 & i23) | (i23 & 1879048192), (i16 >> 24) & 126, 0);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        modifier3 = modifier4;
                        x1Var3 = x1Var5;
                        gbVar2 = gbVar4;
                        f9 = f15;
                        f10 = f14;
                        s3Var2 = s3Var3;
                    } else {
                        z8 = z6;
                        composer2 = composerD;
                        composer2.r();
                        f9 = f6;
                        f10 = f7;
                        s3Var2 = s3VarP;
                        modifier3 = modifier2;
                        x1Var3 = x1Var2;
                        gbVar2 = gbVarJ;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.mb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0339tb.s(function2, z8, function1, modifier3, x1Var3, gbVar2, f9, f10, s3Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i8 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = lb.f13890a.m(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            composer3 = composerD;
                            i8 &= -458753;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        } else {
                            composer3 = composerD;
                        }
                        if (i9 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            s3VarP = lb.f13890a.p(composer3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        s3Var3 = s3VarP;
                        f12 = fN;
                        gbVar3 = gbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = lb.f13890a.m(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            composer3 = composerD;
                            i8 &= -458753;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        } else {
                            composer3 = composerD;
                        }
                        if (i9 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            s3VarP = lb.f13890a.p(composer3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        s3Var3 = s3VarP;
                        f12 = fN;
                        gbVar3 = gbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    }
                    composer3.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                    }
                    objO = composer3.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composer3);
                        composer3.I(objO);
                    }
                    p0Var = (p0) objO;
                    objO2 = composer3.O();
                    if (objO2 == companion.a()) {
                        if (z6) {
                            f13 = 1.0f;
                        } else {
                            f13 = 0.0f;
                        }
                        objO2 = z.c.b(f13, 0.0f, 2, null);
                        composer3.I(objO2);
                    }
                    bVar = (b) objO2;
                    objO3 = composer3.O();
                    if (objO3 == companion.a()) {
                        objO3 = c2.a(Float.NaN);
                        composer3.I(objO3);
                    }
                    l1Var = (l1) objO3;
                    objO4 = composer3.O();
                    if (objO4 == companion.a()) {
                        i15 = 2;
                        objO4 = k0.d(null, null, 2, null);
                        composer3.I(objO4);
                    } else {
                        i15 = 2;
                    }
                    o1Var = (o1) objO4;
                    objO5 = composer3.O();
                    if (objO5 == companion.a()) {
                        objO5 = k0.d(null, null, i15, null);
                        composer3.I(objO5);
                    }
                    o1Var2 = (o1) objO5;
                    boolValueOf = Boolean.valueOf(z6);
                    boolean zR4 = composer3.R(bVar);
                    if ((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = zR4 | z9;
                    objO6 = composer3.O();
                    if (z10) {
                        bool = boolValueOf;
                        l1Var2 = l1Var;
                        z8 = z6;
                        a aVar2 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                        composer3.I(aVar2);
                        objO6 = aVar2;
                    } else {
                        bool = boolValueOf;
                        l1Var2 = l1Var;
                        z8 = z6;
                        a aVar3 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                        composer3.I(aVar3);
                        objO6 = aVar3;
                    }
                    int i24 = (i14 >> 3) & 14;
                    p008k1.Function0.g(bool, (Function2) objO6, composer3, i24);
                    objO7 = composer3.O();
                    if (objO7 == companion.a()) {
                        objO7 = new t1();
                        composer3.I(objO7);
                    }
                    t1Var = (t1) objO7;
                    boolean zR5 = composer3.R(bVar);
                    if ((i14 & 896) == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zR = zR5 | z11 | composer3.R(p0Var);
                    objO8 = composer3.O();
                    if (zR) {
                        bVar2 = bVar;
                        l1 l1Var5 = l1Var2;
                        i16 = i14;
                        composer4 = composer3;
                        i iVar2 = new i(t1Var, l1Var5, bVar2, function4, p0Var, o1Var, o1Var2, null);
                        l1Var3 = l1Var5;
                        composer4.I(iVar2);
                        objO8 = iVar2;
                    } else {
                        bVar2 = bVar;
                        l1 l1Var6 = l1Var2;
                        i16 = i14;
                        composer4 = composer3;
                        i iVar3 = new i(t1Var, l1Var6, bVar2, function4, p0Var, o1Var, o1Var2, null);
                        l1Var3 = l1Var6;
                        composer4.I(iVar3);
                        objO8 = iVar3;
                    }
                    h1.d0.e(z8, (Function2) objO8, composer4, i24, 0);
                    int i25 = i16 << 6;
                    gb gbVar5 = gbVar3;
                    float f16 = f12;
                    composer2 = composer4;
                    Modifier modifier5 = modifier2;
                    float f17 = f11;
                    androidx.compose.ui.graphics.x1 x1Var6 = x1Var4;
                    i(bVar2, l1Var3, o1Var, o1Var2, modifier5, function2, x1Var6, gbVar5, f17, f16, s3Var3, function3, composer2, b.f24050m | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i25) | (29360128 & i25) | (234881024 & i25) | (i25 & 1879048192), (i16 >> 24) & 126, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier5;
                    x1Var3 = x1Var6;
                    gbVar2 = gbVar5;
                    f9 = f17;
                    f10 = f16;
                    s3Var2 = s3Var3;
                } else {
                    z8 = z6;
                    composer2 = composerD;
                    composer2.r();
                    f9 = f6;
                    f10 = f7;
                    s3Var2 = s3VarP;
                    modifier3 = modifier2;
                    x1Var3 = x1Var2;
                    gbVar2 = gbVarJ;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.mb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0339tb.s(function2, z8, function1, modifier3, x1Var3, gbVar2, f9, f10, s3Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 1572864;
            f8 = f6;
            i11 = i7 & 128;
            if (i11 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.x(f7)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i8 |= i12;
            }
            if ((i6 & 100663296) == 0) {
                if ((i7 & 256) == 0) {
                    s3VarP = s3Var;
                    if (composerD.changed(s3VarP)) {
                    }
                    i8 |= i20;
                } else {
                    s3VarP = s3Var;
                }
                i8 |= i20;
            } else {
                s3VarP = s3Var;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = lb.f13890a.m(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            composer3 = composerD;
                            i8 &= -458753;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        } else {
                            composer3 = composerD;
                        }
                        if (i9 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            s3VarP = lb.f13890a.p(composer3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        s3Var3 = s3VarP;
                        f12 = fN;
                        gbVar3 = gbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = lb.f13890a.m(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            composer3 = composerD;
                            i8 &= -458753;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        } else {
                            composer3 = composerD;
                        }
                        if (i9 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            s3VarP = lb.f13890a.p(composer3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        s3Var3 = s3VarP;
                        f12 = fN;
                        gbVar3 = gbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    }
                    composer3.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                    }
                    objO = composer3.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composer3);
                        composer3.I(objO);
                    }
                    p0Var = (p0) objO;
                    objO2 = composer3.O();
                    if (objO2 == companion.a()) {
                        if (z6) {
                            f13 = 1.0f;
                        } else {
                            f13 = 0.0f;
                        }
                        objO2 = z.c.b(f13, 0.0f, 2, null);
                        composer3.I(objO2);
                    }
                    bVar = (b) objO2;
                    objO3 = composer3.O();
                    if (objO3 == companion.a()) {
                        objO3 = c2.a(Float.NaN);
                        composer3.I(objO3);
                    }
                    l1Var = (l1) objO3;
                    objO4 = composer3.O();
                    if (objO4 == companion.a()) {
                        i15 = 2;
                        objO4 = k0.d(null, null, 2, null);
                        composer3.I(objO4);
                    } else {
                        i15 = 2;
                    }
                    o1Var = (o1) objO4;
                    objO5 = composer3.O();
                    if (objO5 == companion.a()) {
                        objO5 = k0.d(null, null, i15, null);
                        composer3.I(objO5);
                    }
                    o1Var2 = (o1) objO5;
                    boolValueOf = Boolean.valueOf(z6);
                    boolean zR6 = composer3.R(bVar);
                    if ((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = zR6 | z9;
                    objO6 = composer3.O();
                    if (z10) {
                        bool = boolValueOf;
                        l1Var2 = l1Var;
                        z8 = z6;
                        a aVar4 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                        composer3.I(aVar4);
                        objO6 = aVar4;
                    } else {
                        bool = boolValueOf;
                        l1Var2 = l1Var;
                        z8 = z6;
                        a aVar5 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                        composer3.I(aVar5);
                        objO6 = aVar5;
                    }
                    int i26 = (i14 >> 3) & 14;
                    p008k1.Function0.g(bool, (Function2) objO6, composer3, i26);
                    objO7 = composer3.O();
                    if (objO7 == companion.a()) {
                        objO7 = new t1();
                        composer3.I(objO7);
                    }
                    t1Var = (t1) objO7;
                    boolean zR7 = composer3.R(bVar);
                    if ((i14 & 896) == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zR = zR7 | z11 | composer3.R(p0Var);
                    objO8 = composer3.O();
                    if (zR) {
                        bVar2 = bVar;
                        l1 l1Var7 = l1Var2;
                        i16 = i14;
                        composer4 = composer3;
                        i iVar4 = new i(t1Var, l1Var7, bVar2, function4, p0Var, o1Var, o1Var2, null);
                        l1Var3 = l1Var7;
                        composer4.I(iVar4);
                        objO8 = iVar4;
                    } else {
                        bVar2 = bVar;
                        l1 l1Var8 = l1Var2;
                        i16 = i14;
                        composer4 = composer3;
                        i iVar5 = new i(t1Var, l1Var8, bVar2, function4, p0Var, o1Var, o1Var2, null);
                        l1Var3 = l1Var8;
                        composer4.I(iVar5);
                        objO8 = iVar5;
                    }
                    h1.d0.e(z8, (Function2) objO8, composer4, i26, 0);
                    int i27 = i16 << 6;
                    gb gbVar6 = gbVar3;
                    float f18 = f12;
                    composer2 = composer4;
                    Modifier modifier6 = modifier2;
                    float f19 = f11;
                    androidx.compose.ui.graphics.x1 x1Var7 = x1Var4;
                    i(bVar2, l1Var3, o1Var, o1Var2, modifier6, function2, x1Var7, gbVar6, f19, f18, s3Var3, function3, composer2, b.f24050m | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i27) | (29360128 & i27) | (234881024 & i27) | (i27 & 1879048192), (i16 >> 24) & 126, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier6;
                    x1Var3 = x1Var7;
                    gbVar2 = gbVar6;
                    f9 = f19;
                    f10 = f18;
                    s3Var2 = s3Var3;
                } else {
                    z8 = z6;
                    composer2 = composerD;
                    composer2.r();
                    f9 = f6;
                    f10 = f7;
                    s3Var2 = s3VarP;
                    modifier3 = modifier2;
                    x1Var3 = x1Var2;
                    gbVar2 = gbVarJ;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.mb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0339tb.s(function2, z8, function1, modifier3, x1Var3, gbVar2, f9, f10, s3Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = lb.f13890a.m(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        composer3 = composerD;
                        i8 &= -458753;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                    } else {
                        composer3 = composerD;
                    }
                    if (i9 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        s3VarP = lb.f13890a.p(composer3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    s3Var3 = s3VarP;
                    f12 = fN;
                    gbVar3 = gbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = lb.f13890a.m(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        composer3 = composerD;
                        i8 &= -458753;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                    } else {
                        composer3 = composerD;
                    }
                    if (i9 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        s3VarP = lb.f13890a.p(composer3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    s3Var3 = s3VarP;
                    f12 = fN;
                    gbVar3 = gbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                }
                composer3.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                }
                objO = composer3.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composer3);
                    composer3.I(objO);
                }
                p0Var = (p0) objO;
                objO2 = composer3.O();
                if (objO2 == companion.a()) {
                    if (z6) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    objO2 = z.c.b(f13, 0.0f, 2, null);
                    composer3.I(objO2);
                }
                bVar = (b) objO2;
                objO3 = composer3.O();
                if (objO3 == companion.a()) {
                    objO3 = c2.a(Float.NaN);
                    composer3.I(objO3);
                }
                l1Var = (l1) objO3;
                objO4 = composer3.O();
                if (objO4 == companion.a()) {
                    i15 = 2;
                    objO4 = k0.d(null, null, 2, null);
                    composer3.I(objO4);
                } else {
                    i15 = 2;
                }
                o1Var = (o1) objO4;
                objO5 = composer3.O();
                if (objO5 == companion.a()) {
                    objO5 = k0.d(null, null, i15, null);
                    composer3.I(objO5);
                }
                o1Var2 = (o1) objO5;
                boolValueOf = Boolean.valueOf(z6);
                boolean zR8 = composer3.R(bVar);
                if ((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zR8 | z9;
                objO6 = composer3.O();
                if (z10) {
                    bool = boolValueOf;
                    l1Var2 = l1Var;
                    z8 = z6;
                    a aVar6 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                    composer3.I(aVar6);
                    objO6 = aVar6;
                } else {
                    bool = boolValueOf;
                    l1Var2 = l1Var;
                    z8 = z6;
                    a aVar7 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                    composer3.I(aVar7);
                    objO6 = aVar7;
                }
                int i28 = (i14 >> 3) & 14;
                p008k1.Function0.g(bool, (Function2) objO6, composer3, i28);
                objO7 = composer3.O();
                if (objO7 == companion.a()) {
                    objO7 = new t1();
                    composer3.I(objO7);
                }
                t1Var = (t1) objO7;
                boolean zR9 = composer3.R(bVar);
                if ((i14 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zR = zR9 | z11 | composer3.R(p0Var);
                objO8 = composer3.O();
                if (zR) {
                    bVar2 = bVar;
                    l1 l1Var9 = l1Var2;
                    i16 = i14;
                    composer4 = composer3;
                    i iVar6 = new i(t1Var, l1Var9, bVar2, function4, p0Var, o1Var, o1Var2, null);
                    l1Var3 = l1Var9;
                    composer4.I(iVar6);
                    objO8 = iVar6;
                } else {
                    bVar2 = bVar;
                    l1 l1Var10 = l1Var2;
                    i16 = i14;
                    composer4 = composer3;
                    i iVar7 = new i(t1Var, l1Var10, bVar2, function4, p0Var, o1Var, o1Var2, null);
                    l1Var3 = l1Var10;
                    composer4.I(iVar7);
                    objO8 = iVar7;
                }
                h1.d0.e(z8, (Function2) objO8, composer4, i28, 0);
                int i29 = i16 << 6;
                gb gbVar7 = gbVar3;
                float f110 = f12;
                composer2 = composer4;
                Modifier modifier7 = modifier2;
                float f111 = f11;
                androidx.compose.ui.graphics.x1 x1Var8 = x1Var4;
                i(bVar2, l1Var3, o1Var, o1Var2, modifier7, function2, x1Var8, gbVar7, f111, f110, s3Var3, function3, composer2, b.f24050m | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i29) | (29360128 & i29) | (234881024 & i29) | (i29 & 1879048192), (i16 >> 24) & 126, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier7;
                x1Var3 = x1Var8;
                gbVar2 = gbVar7;
                f9 = f111;
                f10 = f110;
                s3Var2 = s3Var3;
            } else {
                z8 = z6;
                composer2 = composerD;
                composer2.r();
                f9 = f6;
                f10 = f7;
                s3Var2 = s3VarP;
                modifier3 = modifier2;
                x1Var3 = x1Var2;
                gbVar2 = gbVarJ;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.mb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0339tb.s(function2, z8, function1, modifier3, x1Var3, gbVar2, f9, f10, s3Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        modifier2 = modifier;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                x1Var2 = x1Var;
                if (composerD.changed(x1Var2)) {
                }
                i8 |= i18;
            } else {
                x1Var2 = x1Var;
            }
            i8 |= i18;
        } else {
            x1Var2 = x1Var;
        }
        if ((196608 & i6) == 0) {
            if ((i7 & 32) == 0) {
                gbVarJ = gbVar;
                if (composerD.changed(gbVarJ)) {
                }
                i8 |= i19;
            } else {
                gbVarJ = gbVar;
            }
            i8 |= i19;
        } else {
            gbVarJ = gbVar;
        }
        i9 = i7 & 64;
        if (i9 != 0) {
            if ((1572864 & i6) == 0) {
                f8 = f6;
                if (composerD.x(f8)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i8 |= i10;
            }
            i11 = i7 & 128;
            if (i11 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (composerD.x(f7)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i8 |= i12;
            }
            if ((i6 & 100663296) == 0) {
                if ((i7 & 256) == 0) {
                    s3VarP = s3Var;
                    if (composerD.changed(s3VarP)) {
                    }
                    i8 |= i20;
                } else {
                    s3VarP = s3Var;
                }
                i8 |= i20;
            } else {
                s3VarP = s3Var;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.R(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (composerD.g(z7, i8 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = lb.f13890a.m(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            composer3 = composerD;
                            i8 &= -458753;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        } else {
                            composer3 = composerD;
                        }
                        if (i9 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            s3VarP = lb.f13890a.p(composer3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        s3Var3 = s3VarP;
                        f12 = fN;
                        gbVar3 = gbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    } else {
                        if (i17 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = lb.f13890a.m(composerD, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            composer3 = composerD;
                            i8 &= -458753;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        } else {
                            composer3 = composerD;
                        }
                        if (i9 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            s3VarP = lb.f13890a.p(composer3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        s3Var3 = s3VarP;
                        f12 = fN;
                        gbVar3 = gbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    }
                    composer3.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                    }
                    objO = composer3.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composer3);
                        composer3.I(objO);
                    }
                    p0Var = (p0) objO;
                    objO2 = composer3.O();
                    if (objO2 == companion.a()) {
                        if (z6) {
                            f13 = 1.0f;
                        } else {
                            f13 = 0.0f;
                        }
                        objO2 = z.c.b(f13, 0.0f, 2, null);
                        composer3.I(objO2);
                    }
                    bVar = (b) objO2;
                    objO3 = composer3.O();
                    if (objO3 == companion.a()) {
                        objO3 = c2.a(Float.NaN);
                        composer3.I(objO3);
                    }
                    l1Var = (l1) objO3;
                    objO4 = composer3.O();
                    if (objO4 == companion.a()) {
                        i15 = 2;
                        objO4 = k0.d(null, null, 2, null);
                        composer3.I(objO4);
                    } else {
                        i15 = 2;
                    }
                    o1Var = (o1) objO4;
                    objO5 = composer3.O();
                    if (objO5 == companion.a()) {
                        objO5 = k0.d(null, null, i15, null);
                        composer3.I(objO5);
                    }
                    o1Var2 = (o1) objO5;
                    boolValueOf = Boolean.valueOf(z6);
                    boolean zR10 = composer3.R(bVar);
                    if ((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = zR10 | z9;
                    objO6 = composer3.O();
                    if (z10) {
                        bool = boolValueOf;
                        l1Var2 = l1Var;
                        z8 = z6;
                        a aVar8 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                        composer3.I(aVar8);
                        objO6 = aVar8;
                    } else {
                        bool = boolValueOf;
                        l1Var2 = l1Var;
                        z8 = z6;
                        a aVar9 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                        composer3.I(aVar9);
                        objO6 = aVar9;
                    }
                    int i210 = (i14 >> 3) & 14;
                    p008k1.Function0.g(bool, (Function2) objO6, composer3, i210);
                    objO7 = composer3.O();
                    if (objO7 == companion.a()) {
                        objO7 = new t1();
                        composer3.I(objO7);
                    }
                    t1Var = (t1) objO7;
                    boolean zR11 = composer3.R(bVar);
                    if ((i14 & 896) == 256) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zR = zR11 | z11 | composer3.R(p0Var);
                    objO8 = composer3.O();
                    if (zR) {
                        bVar2 = bVar;
                        l1 l1Var11 = l1Var2;
                        i16 = i14;
                        composer4 = composer3;
                        i iVar8 = new i(t1Var, l1Var11, bVar2, function4, p0Var, o1Var, o1Var2, null);
                        l1Var3 = l1Var11;
                        composer4.I(iVar8);
                        objO8 = iVar8;
                    } else {
                        bVar2 = bVar;
                        l1 l1Var12 = l1Var2;
                        i16 = i14;
                        composer4 = composer3;
                        i iVar9 = new i(t1Var, l1Var12, bVar2, function4, p0Var, o1Var, o1Var2, null);
                        l1Var3 = l1Var12;
                        composer4.I(iVar9);
                        objO8 = iVar9;
                    }
                    h1.d0.e(z8, (Function2) objO8, composer4, i210, 0);
                    int i211 = i16 << 6;
                    gb gbVar8 = gbVar3;
                    float f112 = f12;
                    composer2 = composer4;
                    Modifier modifier8 = modifier2;
                    float f113 = f11;
                    androidx.compose.ui.graphics.x1 x1Var9 = x1Var4;
                    i(bVar2, l1Var3, o1Var, o1Var2, modifier8, function2, x1Var9, gbVar8, f113, f112, s3Var3, function3, composer2, b.f24050m | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i211) | (29360128 & i211) | (234881024 & i211) | (i211 & 1879048192), (i16 >> 24) & 126, 0);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    modifier3 = modifier8;
                    x1Var3 = x1Var9;
                    gbVar2 = gbVar8;
                    f9 = f113;
                    f10 = f112;
                    s3Var2 = s3Var3;
                } else {
                    z8 = z6;
                    composer2 = composerD;
                    composer2.r();
                    f9 = f6;
                    f10 = f7;
                    s3Var2 = s3VarP;
                    modifier3 = modifier2;
                    x1Var3 = x1Var2;
                    gbVar2 = gbVarJ;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.mb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0339tb.s(function2, z8, function1, modifier3, x1Var3, gbVar2, f9, f10, s3Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = lb.f13890a.m(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        composer3 = composerD;
                        i8 &= -458753;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                    } else {
                        composer3 = composerD;
                    }
                    if (i9 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        s3VarP = lb.f13890a.p(composer3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    s3Var3 = s3VarP;
                    f12 = fN;
                    gbVar3 = gbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = lb.f13890a.m(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        composer3 = composerD;
                        i8 &= -458753;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                    } else {
                        composer3 = composerD;
                    }
                    if (i9 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        s3VarP = lb.f13890a.p(composer3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    s3Var3 = s3VarP;
                    f12 = fN;
                    gbVar3 = gbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                }
                composer3.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                }
                objO = composer3.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composer3);
                    composer3.I(objO);
                }
                p0Var = (p0) objO;
                objO2 = composer3.O();
                if (objO2 == companion.a()) {
                    if (z6) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    objO2 = z.c.b(f13, 0.0f, 2, null);
                    composer3.I(objO2);
                }
                bVar = (b) objO2;
                objO3 = composer3.O();
                if (objO3 == companion.a()) {
                    objO3 = c2.a(Float.NaN);
                    composer3.I(objO3);
                }
                l1Var = (l1) objO3;
                objO4 = composer3.O();
                if (objO4 == companion.a()) {
                    i15 = 2;
                    objO4 = k0.d(null, null, 2, null);
                    composer3.I(objO4);
                } else {
                    i15 = 2;
                }
                o1Var = (o1) objO4;
                objO5 = composer3.O();
                if (objO5 == companion.a()) {
                    objO5 = k0.d(null, null, i15, null);
                    composer3.I(objO5);
                }
                o1Var2 = (o1) objO5;
                boolValueOf = Boolean.valueOf(z6);
                boolean zR12 = composer3.R(bVar);
                if ((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zR12 | z9;
                objO6 = composer3.O();
                if (z10) {
                    bool = boolValueOf;
                    l1Var2 = l1Var;
                    z8 = z6;
                    a aVar10 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                    composer3.I(aVar10);
                    objO6 = aVar10;
                } else {
                    bool = boolValueOf;
                    l1Var2 = l1Var;
                    z8 = z6;
                    a aVar11 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                    composer3.I(aVar11);
                    objO6 = aVar11;
                }
                int i212 = (i14 >> 3) & 14;
                p008k1.Function0.g(bool, (Function2) objO6, composer3, i212);
                objO7 = composer3.O();
                if (objO7 == companion.a()) {
                    objO7 = new t1();
                    composer3.I(objO7);
                }
                t1Var = (t1) objO7;
                boolean zR13 = composer3.R(bVar);
                if ((i14 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zR = zR13 | z11 | composer3.R(p0Var);
                objO8 = composer3.O();
                if (zR) {
                    bVar2 = bVar;
                    l1 l1Var13 = l1Var2;
                    i16 = i14;
                    composer4 = composer3;
                    i iVar10 = new i(t1Var, l1Var13, bVar2, function4, p0Var, o1Var, o1Var2, null);
                    l1Var3 = l1Var13;
                    composer4.I(iVar10);
                    objO8 = iVar10;
                } else {
                    bVar2 = bVar;
                    l1 l1Var14 = l1Var2;
                    i16 = i14;
                    composer4 = composer3;
                    i iVar11 = new i(t1Var, l1Var14, bVar2, function4, p0Var, o1Var, o1Var2, null);
                    l1Var3 = l1Var14;
                    composer4.I(iVar11);
                    objO8 = iVar11;
                }
                h1.d0.e(z8, (Function2) objO8, composer4, i212, 0);
                int i213 = i16 << 6;
                gb gbVar9 = gbVar3;
                float f114 = f12;
                composer2 = composer4;
                Modifier modifier9 = modifier2;
                float f115 = f11;
                androidx.compose.ui.graphics.x1 x1Var10 = x1Var4;
                i(bVar2, l1Var3, o1Var, o1Var2, modifier9, function2, x1Var10, gbVar9, f115, f114, s3Var3, function3, composer2, b.f24050m | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i213) | (29360128 & i213) | (234881024 & i213) | (i213 & 1879048192), (i16 >> 24) & 126, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier9;
                x1Var3 = x1Var10;
                gbVar2 = gbVar9;
                f9 = f115;
                f10 = f114;
                s3Var2 = s3Var3;
            } else {
                z8 = z6;
                composer2 = composerD;
                composer2.r();
                f9 = f6;
                f10 = f7;
                s3Var2 = s3VarP;
                modifier3 = modifier2;
                x1Var3 = x1Var2;
                gbVar2 = gbVarJ;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.mb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0339tb.s(function2, z8, function1, modifier3, x1Var3, gbVar2, f9, f10, s3Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 1572864;
        f8 = f6;
        i11 = i7 & 128;
        if (i11 != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (composerD.x(f7)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i8 |= i12;
        }
        if ((i6 & 100663296) == 0) {
            if ((i7 & 256) == 0) {
                s3VarP = s3Var;
                if (composerD.changed(s3VarP)) {
                }
                i8 |= i20;
            } else {
                s3VarP = s3Var;
            }
            i8 |= i20;
        } else {
            s3VarP = s3Var;
        }
        if ((i7 & 512) != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.R(function3)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i8 |= i13;
            }
            if ((i8 & 306783379) != 306783378) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (composerD.g(z7, i8 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = lb.f13890a.m(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        composer3 = composerD;
                        i8 &= -458753;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                    } else {
                        composer3 = composerD;
                    }
                    if (i9 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        s3VarP = lb.f13890a.p(composer3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    s3Var3 = s3VarP;
                    f12 = fN;
                    gbVar3 = gbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                } else {
                    if (i17 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = lb.f13890a.m(composerD, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        composer3 = composerD;
                        i8 &= -458753;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                    } else {
                        composer3 = composerD;
                    }
                    if (i9 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        s3VarP = lb.f13890a.p(composer3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    s3Var3 = s3VarP;
                    f12 = fN;
                    gbVar3 = gbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                }
                composer3.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                }
                objO = composer3.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composer3);
                    composer3.I(objO);
                }
                p0Var = (p0) objO;
                objO2 = composer3.O();
                if (objO2 == companion.a()) {
                    if (z6) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    objO2 = z.c.b(f13, 0.0f, 2, null);
                    composer3.I(objO2);
                }
                bVar = (b) objO2;
                objO3 = composer3.O();
                if (objO3 == companion.a()) {
                    objO3 = c2.a(Float.NaN);
                    composer3.I(objO3);
                }
                l1Var = (l1) objO3;
                objO4 = composer3.O();
                if (objO4 == companion.a()) {
                    i15 = 2;
                    objO4 = k0.d(null, null, 2, null);
                    composer3.I(objO4);
                } else {
                    i15 = 2;
                }
                o1Var = (o1) objO4;
                objO5 = composer3.O();
                if (objO5 == companion.a()) {
                    objO5 = k0.d(null, null, i15, null);
                    composer3.I(objO5);
                }
                o1Var2 = (o1) objO5;
                boolValueOf = Boolean.valueOf(z6);
                boolean zR14 = composer3.R(bVar);
                if ((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = zR14 | z9;
                objO6 = composer3.O();
                if (z10) {
                    bool = boolValueOf;
                    l1Var2 = l1Var;
                    z8 = z6;
                    a aVar12 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                    composer3.I(aVar12);
                    objO6 = aVar12;
                } else {
                    bool = boolValueOf;
                    l1Var2 = l1Var;
                    z8 = z6;
                    a aVar13 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                    composer3.I(aVar13);
                    objO6 = aVar13;
                }
                int i214 = (i14 >> 3) & 14;
                p008k1.Function0.g(bool, (Function2) objO6, composer3, i214);
                objO7 = composer3.O();
                if (objO7 == companion.a()) {
                    objO7 = new t1();
                    composer3.I(objO7);
                }
                t1Var = (t1) objO7;
                boolean zR15 = composer3.R(bVar);
                if ((i14 & 896) == 256) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zR = zR15 | z11 | composer3.R(p0Var);
                objO8 = composer3.O();
                if (zR) {
                    bVar2 = bVar;
                    l1 l1Var15 = l1Var2;
                    i16 = i14;
                    composer4 = composer3;
                    i iVar12 = new i(t1Var, l1Var15, bVar2, function4, p0Var, o1Var, o1Var2, null);
                    l1Var3 = l1Var15;
                    composer4.I(iVar12);
                    objO8 = iVar12;
                } else {
                    bVar2 = bVar;
                    l1 l1Var16 = l1Var2;
                    i16 = i14;
                    composer4 = composer3;
                    i iVar13 = new i(t1Var, l1Var16, bVar2, function4, p0Var, o1Var, o1Var2, null);
                    l1Var3 = l1Var16;
                    composer4.I(iVar13);
                    objO8 = iVar13;
                }
                h1.d0.e(z8, (Function2) objO8, composer4, i214, 0);
                int i215 = i16 << 6;
                gb gbVar10 = gbVar3;
                float f116 = f12;
                composer2 = composer4;
                Modifier modifier10 = modifier2;
                float f117 = f11;
                androidx.compose.ui.graphics.x1 x1Var11 = x1Var4;
                i(bVar2, l1Var3, o1Var, o1Var2, modifier10, function2, x1Var11, gbVar10, f117, f116, s3Var3, function3, composer2, b.f24050m | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i215) | (29360128 & i215) | (234881024 & i215) | (i215 & 1879048192), (i16 >> 24) & 126, 0);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                modifier3 = modifier10;
                x1Var3 = x1Var11;
                gbVar2 = gbVar10;
                f9 = f117;
                f10 = f116;
                s3Var2 = s3Var3;
            } else {
                z8 = z6;
                composer2 = composerD;
                composer2.r();
                f9 = f6;
                f10 = f7;
                s3Var2 = s3VarP;
                modifier3 = modifier2;
                x1Var3 = x1Var2;
                gbVar2 = gbVarJ;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.mb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0339tb.s(function2, z8, function1, modifier3, x1Var3, gbVar2, f9, f10, s3Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 805306368;
        if ((i8 & 306783379) != 306783378) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (composerD.g(z7, i8 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i7 & 16) != 0) {
                    x1VarM = lb.f13890a.m(composerD, 6);
                    i8 &= -57345;
                } else {
                    x1VarM = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    composer3 = composerD;
                    i8 &= -458753;
                    gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                } else {
                    composer3 = composerD;
                }
                if (i9 != 0) {
                    fO = lb.f13890a.o();
                } else {
                    fO = f6;
                }
                if (i11 != 0) {
                    fN = lb.f13890a.n();
                } else {
                    fN = f7;
                }
                if ((i7 & 256) != 0) {
                    s3VarP = lb.f13890a.p(composer3, 6);
                    i8 &= -234881025;
                }
                f11 = fO;
                s3Var3 = s3VarP;
                f12 = fN;
                gbVar3 = gbVarJ;
                x1Var4 = x1VarM;
                i14 = i8;
            } else {
                if (i17 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i7 & 16) != 0) {
                    x1VarM = lb.f13890a.m(composerD, 6);
                    i8 &= -57345;
                } else {
                    x1VarM = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    composer3 = composerD;
                    i8 &= -458753;
                    gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                } else {
                    composer3 = composerD;
                }
                if (i9 != 0) {
                    fO = lb.f13890a.o();
                } else {
                    fO = f6;
                }
                if (i11 != 0) {
                    fN = lb.f13890a.n();
                } else {
                    fN = f7;
                }
                if ((i7 & 256) != 0) {
                    s3VarP = lb.f13890a.p(composer3, 6);
                    i8 &= -234881025;
                }
                f11 = fO;
                s3Var3 = s3VarP;
                f12 = fN;
                gbVar3 = gbVarJ;
                x1Var4 = x1VarM;
                i14 = i8;
            }
            composer3.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
            }
            objO = composer3.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = p008k1.Function0.k(EmptyCoroutineContext.INSTANCE, composer3);
                composer3.I(objO);
            }
            p0Var = (p0) objO;
            objO2 = composer3.O();
            if (objO2 == companion.a()) {
                if (z6) {
                    f13 = 1.0f;
                } else {
                    f13 = 0.0f;
                }
                objO2 = z.c.b(f13, 0.0f, 2, null);
                composer3.I(objO2);
            }
            bVar = (b) objO2;
            objO3 = composer3.O();
            if (objO3 == companion.a()) {
                objO3 = c2.a(Float.NaN);
                composer3.I(objO3);
            }
            l1Var = (l1) objO3;
            objO4 = composer3.O();
            if (objO4 == companion.a()) {
                i15 = 2;
                objO4 = k0.d(null, null, 2, null);
                composer3.I(objO4);
            } else {
                i15 = 2;
            }
            o1Var = (o1) objO4;
            objO5 = composer3.O();
            if (objO5 == companion.a()) {
                objO5 = k0.d(null, null, i15, null);
                composer3.I(objO5);
            }
            o1Var2 = (o1) objO5;
            boolValueOf = Boolean.valueOf(z6);
            boolean zR16 = composer3.R(bVar);
            if ((i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = zR16 | z9;
            objO6 = composer3.O();
            if (z10) {
                bool = boolValueOf;
                l1Var2 = l1Var;
                z8 = z6;
                a aVar14 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                composer3.I(aVar14);
                objO6 = aVar14;
            } else {
                bool = boolValueOf;
                l1Var2 = l1Var;
                z8 = z6;
                a aVar15 = new a(bVar, z8, l1Var2, o1Var, o1Var2, null);
                composer3.I(aVar15);
                objO6 = aVar15;
            }
            int i216 = (i14 >> 3) & 14;
            p008k1.Function0.g(bool, (Function2) objO6, composer3, i216);
            objO7 = composer3.O();
            if (objO7 == companion.a()) {
                objO7 = new t1();
                composer3.I(objO7);
            }
            t1Var = (t1) objO7;
            boolean zR17 = composer3.R(bVar);
            if ((i14 & 896) == 256) {
                z11 = true;
            } else {
                z11 = false;
            }
            zR = zR17 | z11 | composer3.R(p0Var);
            objO8 = composer3.O();
            if (zR) {
                bVar2 = bVar;
                l1 l1Var17 = l1Var2;
                i16 = i14;
                composer4 = composer3;
                i iVar14 = new i(t1Var, l1Var17, bVar2, function4, p0Var, o1Var, o1Var2, null);
                l1Var3 = l1Var17;
                composer4.I(iVar14);
                objO8 = iVar14;
            } else {
                bVar2 = bVar;
                l1 l1Var18 = l1Var2;
                i16 = i14;
                composer4 = composer3;
                i iVar15 = new i(t1Var, l1Var18, bVar2, function4, p0Var, o1Var, o1Var2, null);
                l1Var3 = l1Var18;
                composer4.I(iVar15);
                objO8 = iVar15;
            }
            h1.d0.e(z8, (Function2) objO8, composer4, i216, 0);
            int i217 = i16 << 6;
            gb gbVar11 = gbVar3;
            float f118 = f12;
            composer2 = composer4;
            Modifier modifier11 = modifier2;
            float f119 = f11;
            androidx.compose.ui.graphics.x1 x1Var12 = x1Var4;
            i(bVar2, l1Var3, o1Var, o1Var2, modifier11, function2, x1Var12, gbVar11, f119, f118, s3Var3, function3, composer2, b.f24050m | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i217) | (29360128 & i217) | (234881024 & i217) | (i217 & 1879048192), (i16 >> 24) & 126, 0);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            modifier3 = modifier11;
            x1Var3 = x1Var12;
            gbVar2 = gbVar11;
            f9 = f119;
            f10 = f118;
            s3Var2 = s3Var3;
        } else {
            z8 = z6;
            composer2 = composerD;
            composer2.r();
            f9 = f6;
            f10 = f7;
            s3Var2 = s3VarP;
            modifier3 = modifier2;
            x1Var3 = x1Var2;
            gbVar2 = gbVarJ;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.mb
                public final Object invoke(Object obj, Object obj2) {
                    return C0339tb.s(function2, z8, function1, modifier3, x1Var3, gbVar2, f9, f10, s3Var2, function3, i6, i7, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x011e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0125  */
    /* JADX WARN: Code duplicated, block: B:106:0x0129  */
    /* JADX WARN: Code duplicated, block: B:108:0x0133  */
    /* JADX WARN: Code duplicated, block: B:109:0x0136  */
    /* JADX WARN: Code duplicated, block: B:113:0x013e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0142  */
    /* JADX WARN: Code duplicated, block: B:117:0x014a  */
    /* JADX WARN: Code duplicated, block: B:118:0x014d  */
    /* JADX WARN: Code duplicated, block: B:121:0x0154  */
    /* JADX WARN: Code duplicated, block: B:124:0x015c  */
    /* JADX WARN: Code duplicated, block: B:125:0x015f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0163  */
    /* JADX WARN: Code duplicated, block: B:129:0x0169  */
    /* JADX WARN: Code duplicated, block: B:130:0x016c  */
    /* JADX WARN: Code duplicated, block: B:134:0x017a  */
    /* JADX WARN: Code duplicated, block: B:138:0x0183  */
    /* JADX WARN: Code duplicated, block: B:141:0x018c  */
    /* JADX WARN: Code duplicated, block: B:143:0x0194  */
    /* JADX WARN: Code duplicated, block: B:156:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:158:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:161:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:163:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:166:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:169:0x0207  */
    /* JADX WARN: Code duplicated, block: B:170:0x020e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0212  */
    /* JADX WARN: Code duplicated, block: B:173:0x0219  */
    /* JADX WARN: Code duplicated, block: B:176:0x021f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0233  */
    /* JADX WARN: Code duplicated, block: B:181:0x0247  */
    /* JADX WARN: Code duplicated, block: B:182:0x0252  */
    /* JADX WARN: Code duplicated, block: B:185:0x027b  */
    /* JADX WARN: Code duplicated, block: B:188:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:190:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:196:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:198:0x02be  */
    /* JADX WARN: Code duplicated, block: B:200:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:201:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:203:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:204:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:208:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:211:0x0310  */
    /* JADX WARN: Code duplicated, block: B:212:0x0329  */
    /* JADX WARN: Code duplicated, block: B:215:0x0373  */
    /* JADX WARN: Code duplicated, block: B:217:0x0380  */
    /* JADX WARN: Code duplicated, block: B:220:0x0394  */
    /* JADX WARN: Code duplicated, block: B:222:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x008b  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:93:0x0103  */
    /* JADX WARN: Code duplicated, block: B:95:0x0107  */
    /* JADX WARN: Code duplicated, block: B:97:0x0111  */
    /* JADX WARN: Code duplicated, block: B:98:0x0114  */
    public static final void i(final b<Float, o> bVar, final l1 l1Var, final o1<BackEventCompat> o1Var, final o1<BackEventCompat> o1Var2, Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> function2, androidx.compose.ui.graphics.x1 x1Var, gb gbVar, float f6, float f7, s3 s3Var, final Function3<? super e0, ? super Composer, ? super Integer, Unit> function3, Composer composer, final int i6, final int i7, final int i8) {
        int i9;
        l1 l1Var2;
        o1<BackEventCompat> o1Var3;
        int i10;
        Modifier modifier2;
        int i11;
        int i12;
        gb gbVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        s3 s3Var2;
        int i17;
        int i18;
        boolean z6;
        final androidx.compose.ui.graphics.x1 x1Var2;
        final float f8;
        final s3 s3Var3;
        Composer composer2;
        final Modifier modifier3;
        final float f9;
        final gb gbVar3;
        d3 d3VarF;
        Modifier modifier4;
        androidx.compose.ui.graphics.x1 x1VarM;
        int i19;
        int i20;
        gb gbVarJ;
        int i21;
        float fO;
        float fN;
        s3 s3VarP;
        int i22;
        Modifier modifier5;
        final u3.d dVar;
        androidx.compose.ui.graphics.x1 x1VarM2;
        androidx.compose.ui.graphics.x1 x1VarK;
        Object objO;
        Composer.Companion companion;
        n3 n3Var;
        boolean zW;
        Object objO2;
        androidx.compose.ui.graphics.x1 eVar;
        Object objO3;
        s1.b bVarE;
        int i23;
        Composer composerD = composer.D(501752896);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = ((i6 & 8) == 0 ? composerD.changed(bVar) : composerD.R(bVar) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) != 0) {
            i9 |= 48;
            l1Var2 = l1Var;
        } else {
            l1Var2 = l1Var;
            if ((i6 & 48) == 0) {
                i9 |= composerD.changed(l1Var2) ? 32 : 16;
            }
        }
        if ((i8 & 4) != 0) {
            i9 |= 384;
            o1Var3 = o1Var;
        } else {
            o1Var3 = o1Var;
            if ((i6 & 384) == 0) {
                i9 |= composerD.changed(o1Var3) ? 256 : 128;
            }
        }
        if ((i8 & 8) == 0) {
            if ((i6 & 3072) == 0) {
                i9 |= composerD.changed(o1Var2) ? 2048 : 1024;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i6 & 24576) == 0) {
                    modifier2 = modifier;
                    if (composerD.changed(modifier2)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i9 |= i11;
                }
                if ((i8 & 32) != 0) {
                    i9 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (composerD.R(function2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i9 |= i12;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i8 & 64) == 0 || !composerD.changed(x1Var)) {
                        i23 = 524288;
                    } else {
                        i23 = 1048576;
                    }
                    i9 |= i23;
                }
                if ((i6 & 12582912) == 0) {
                    if ((i8 & 128) == 0) {
                        gbVar2 = gbVar;
                        int i24 = composerD.changed(gbVar2) ? 8388608 : 4194304;
                        i9 |= i24;
                    } else {
                        gbVar2 = gbVar;
                    }
                    i9 |= i24;
                } else {
                    gbVar2 = gbVar;
                }
                i13 = i8 & 256;
                if (i13 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (composerD.x(f6)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i9 |= i14;
                    }
                    i15 = i8 & 512;
                    if (i15 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (composerD.x(f7)) {
                                i16 = 536870912;
                            } else {
                                i16 = 268435456;
                            }
                            i9 |= i16;
                        }
                        if ((i7 & 6) == 0) {
                            if ((i8 & 1024) == 0) {
                                s3Var2 = s3Var;
                                int i25 = composerD.changed(s3Var2) ? 4 : 2;
                                i17 = i7 | i25;
                            } else {
                                s3Var2 = s3Var;
                            }
                            i17 = i7 | i25;
                        } else {
                            s3Var2 = s3Var;
                            i17 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            i17 |= 48;
                        } else if ((i7 & 48) == 0) {
                            if (composerD.R(function3)) {
                                i18 = 32;
                            } else {
                                i18 = 16;
                            }
                            i17 |= i18;
                        }
                        if ((306783379 & i9) == 306783378 || (i17 & 19) != 18) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (composerD.g(z6, i9 & 1)) {
                            composerD.S();
                            if ((i6 & 1) != 0 || composerD.s()) {
                                if (i10 != 0) {
                                    modifier4 = Modifier.INSTANCE;
                                } else {
                                    modifier4 = modifier2;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    x1VarM = lb.f13890a.m(composerD, 6);
                                } else {
                                    x1VarM = x1Var;
                                }
                                i19 = i9;
                                if ((i8 & 128) != 0) {
                                    i20 = 6;
                                    gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                                    i21 = i19 & (-29360129);
                                } else {
                                    i20 = 6;
                                    gbVarJ = gbVar2;
                                    i21 = i19;
                                }
                                if (i13 != 0) {
                                    fO = lb.f13890a.o();
                                } else {
                                    fO = f6;
                                }
                                if (i15 != 0) {
                                    fN = lb.f13890a.n();
                                } else {
                                    fN = f7;
                                }
                                if ((i8 & 1024) != 0) {
                                    s3VarP = lb.f13890a.p(composerD, i20);
                                    i22 = i17 & (-15);
                                } else {
                                    s3VarP = s3Var;
                                    i22 = i17;
                                }
                                modifier5 = modifier4;
                            } else {
                                composerD.r();
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                }
                                if ((i8 & 128) != 0) {
                                    i9 &= -29360129;
                                }
                                if ((i8 & 1024) != 0) {
                                    i17 &= -15;
                                }
                                fO = f6;
                                i21 = i9;
                                gbVarJ = gbVar2;
                                modifier5 = modifier2;
                                i22 = i17;
                                x1VarM = x1Var;
                                s3VarP = s3Var2;
                                fN = f7;
                            }
                            composerD.J();
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                            }
                            dVar = (u3.d) composerD.p(g1.f());
                            lb lbVar = lb.f13890a;
                            s3 s3Var4 = s3VarP;
                            int i26 = i22;
                            x1VarM2 = lbVar.m(composerD, 6);
                            x1VarK = lbVar.k(composerD, 6);
                            objO = composerD.O();
                            companion = Composer.INSTANCE;
                            if (objO == companion.a()) {
                                objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                                    public final Object invoke() {
                                        return Boolean.valueOf(C0339tb.j(bVar));
                                    }
                                });
                                composerD.I(objO);
                            }
                            n3Var = (n3) objO;
                            zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                            objO2 = composerD.O();
                            if (zW || objO2 == companion.a()) {
                                if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                    eVar = new n0.e(new Function3() { // from class: g1.ob
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                        }
                                    });
                                } else if (k(n3Var)) {
                                    eVar = x1VarK;
                                } else {
                                    eVar = x1VarM;
                                }
                                composerD.I(eVar);
                                objO2 = eVar;
                            }
                            s1.b bVarE2 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                            objO3 = composerD.O();
                            if (objO3 == companion.a()) {
                                objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                                    public final Object invoke() {
                                        return Boolean.valueOf(C0339tb.m(bVar));
                                    }
                                });
                                composerD.I(objO3);
                            }
                            if (n((n3) objO3)) {
                                composerD.v(1236615731);
                                bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                                composerD.t();
                            } else {
                                composerD.v(1236851485);
                                composerD.t();
                                bVarE = null;
                            }
                            int i27 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i26 << 15) & 458752) | ((i21 << 3) & 3670016);
                            Modifier modifier6 = modifier5;
                            androidx.compose.ui.graphics.x1 x1Var3 = x1VarM;
                            float f10 = fN;
                            gb gbVar4 = gbVarJ;
                            float f11 = fO;
                            p(bVar, l1Var2, o1Var3, o1Var2, modifier6, s3Var4, function2, bVarE2, bVarE, composerD, i27);
                            if (androidx.compose.runtime.d.P()) {
                                androidx.compose.runtime.d.X();
                            }
                            composer2 = composerD;
                            gbVar3 = gbVar4;
                            f8 = f11;
                            f9 = f10;
                            x1Var2 = x1Var3;
                            s3Var3 = s3Var4;
                            modifier3 = modifier6;
                        } else {
                            composerD.r();
                            x1Var2 = x1Var;
                            f8 = f6;
                            s3Var3 = s3Var;
                            composer2 = composerD;
                            modifier3 = modifier2;
                            f9 = f7;
                            gbVar3 = gbVar2;
                        }
                        d3VarF = composer2.F();
                        if (d3VarF != null) {
                            d3VarF.a(new Function2() { // from class: g1.qb
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            s3Var2 = s3Var;
                            if (composerD.changed(s3Var2)) {
                            }
                            i17 = i7 | i25;
                        } else {
                            s3Var2 = s3Var;
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                        i17 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i17 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (composerD.R(function3)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i9) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = lb.f13890a.m(composerD, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                gbVarJ = gbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = lb.f13890a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = lb.f13890a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                s3VarP = lb.f13890a.p(composerD, i20);
                                i22 = i17 & (-15);
                            } else {
                                s3VarP = s3Var;
                                i22 = i17;
                            }
                            modifier5 = modifier4;
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = lb.f13890a.m(composerD, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                gbVarJ = gbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = lb.f13890a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = lb.f13890a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                s3VarP = lb.f13890a.p(composerD, i20);
                                i22 = i17 & (-15);
                            } else {
                                s3VarP = s3Var;
                                i22 = i17;
                            }
                            modifier5 = modifier4;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                        }
                        dVar = (u3.d) composerD.p(g1.f());
                        lb lbVar2 = lb.f13890a;
                        s3 s3Var5 = s3VarP;
                        int i28 = i22;
                        x1VarM2 = lbVar2.m(composerD, 6);
                        x1VarK = lbVar2.k(composerD, 6);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0339tb.j(bVar));
                                }
                            });
                            composerD.I(objO);
                        }
                        n3Var = (n3) objO;
                        zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                        objO2 = composerD.O();
                        if (zW) {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar = new n0.e(new Function3() { // from class: g1.ob
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(n3Var)) {
                                eVar = x1VarK;
                            } else {
                                eVar = x1VarM;
                            }
                            composerD.I(eVar);
                            objO2 = eVar;
                        } else {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar = new n0.e(new Function3() { // from class: g1.ob
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(n3Var)) {
                                eVar = x1VarK;
                            } else {
                                eVar = x1VarM;
                            }
                            composerD.I(eVar);
                            objO2 = eVar;
                        }
                        s1.b bVarE3 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0339tb.m(bVar));
                                }
                            });
                            composerD.I(objO3);
                        }
                        if (n((n3) objO3)) {
                            composerD.v(1236615731);
                            bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                            composerD.t();
                        } else {
                            composerD.v(1236851485);
                            composerD.t();
                            bVarE = null;
                        }
                        int i29 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i28 << 15) & 458752) | ((i21 << 3) & 3670016);
                        Modifier modifier7 = modifier5;
                        androidx.compose.ui.graphics.x1 x1Var4 = x1VarM;
                        float f12 = fN;
                        gb gbVar5 = gbVarJ;
                        float f13 = fO;
                        p(bVar, l1Var2, o1Var3, o1Var2, modifier7, s3Var5, function2, bVarE3, bVarE, composerD, i29);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        composer2 = composerD;
                        gbVar3 = gbVar5;
                        f8 = f13;
                        f9 = f12;
                        x1Var2 = x1Var4;
                        s3Var3 = s3Var5;
                        modifier3 = modifier7;
                    } else {
                        composerD.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        s3Var3 = s3Var;
                        composer2 = composerD;
                        modifier3 = modifier2;
                        f9 = f7;
                        gbVar3 = gbVar2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                i15 = i8 & 512;
                if (i15 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.x(f7)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                        i9 |= i16;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            s3Var2 = s3Var;
                            if (composerD.changed(s3Var2)) {
                            }
                            i17 = i7 | i25;
                        } else {
                            s3Var2 = s3Var;
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                        i17 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i17 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (composerD.R(function3)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i9) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = lb.f13890a.m(composerD, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                gbVarJ = gbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = lb.f13890a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = lb.f13890a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                s3VarP = lb.f13890a.p(composerD, i20);
                                i22 = i17 & (-15);
                            } else {
                                s3VarP = s3Var;
                                i22 = i17;
                            }
                            modifier5 = modifier4;
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = lb.f13890a.m(composerD, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                gbVarJ = gbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = lb.f13890a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = lb.f13890a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                s3VarP = lb.f13890a.p(composerD, i20);
                                i22 = i17 & (-15);
                            } else {
                                s3VarP = s3Var;
                                i22 = i17;
                            }
                            modifier5 = modifier4;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                        }
                        dVar = (u3.d) composerD.p(g1.f());
                        lb lbVar3 = lb.f13890a;
                        s3 s3Var6 = s3VarP;
                        int i210 = i22;
                        x1VarM2 = lbVar3.m(composerD, 6);
                        x1VarK = lbVar3.k(composerD, 6);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0339tb.j(bVar));
                                }
                            });
                            composerD.I(objO);
                        }
                        n3Var = (n3) objO;
                        zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                        objO2 = composerD.O();
                        if (zW) {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar = new n0.e(new Function3() { // from class: g1.ob
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(n3Var)) {
                                eVar = x1VarK;
                            } else {
                                eVar = x1VarM;
                            }
                            composerD.I(eVar);
                            objO2 = eVar;
                        } else {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar = new n0.e(new Function3() { // from class: g1.ob
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(n3Var)) {
                                eVar = x1VarK;
                            } else {
                                eVar = x1VarM;
                            }
                            composerD.I(eVar);
                            objO2 = eVar;
                        }
                        s1.b bVarE4 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0339tb.m(bVar));
                                }
                            });
                            composerD.I(objO3);
                        }
                        if (n((n3) objO3)) {
                            composerD.v(1236615731);
                            bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                            composerD.t();
                        } else {
                            composerD.v(1236851485);
                            composerD.t();
                            bVarE = null;
                        }
                        int i211 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i210 << 15) & 458752) | ((i21 << 3) & 3670016);
                        Modifier modifier8 = modifier5;
                        androidx.compose.ui.graphics.x1 x1Var5 = x1VarM;
                        float f14 = fN;
                        gb gbVar6 = gbVarJ;
                        float f15 = fO;
                        p(bVar, l1Var2, o1Var3, o1Var2, modifier8, s3Var6, function2, bVarE4, bVarE, composerD, i211);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        composer2 = composerD;
                        gbVar3 = gbVar6;
                        f8 = f15;
                        f9 = f14;
                        x1Var2 = x1Var5;
                        s3Var3 = s3Var6;
                        modifier3 = modifier8;
                    } else {
                        composerD.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        s3Var3 = s3Var;
                        composer2 = composerD;
                        modifier3 = modifier2;
                        f9 = f7;
                        gbVar3 = gbVar2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        s3Var2 = s3Var;
                        if (composerD.changed(s3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (composerD.R(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (u3.d) composerD.p(g1.f());
                    lb lbVar4 = lb.f13890a;
                    s3 s3Var7 = s3VarP;
                    int i212 = i22;
                    x1VarM2 = lbVar4.m(composerD, 6);
                    x1VarK = lbVar4.k(composerD, 6);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.j(bVar));
                            }
                        });
                        composerD.I(objO);
                    }
                    n3Var = (n3) objO;
                    zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objO2 = composerD.O();
                    if (zW) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    }
                    s1.b bVarE5 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.m(bVar));
                            }
                        });
                        composerD.I(objO3);
                    }
                    if (n((n3) objO3)) {
                        composerD.v(1236615731);
                        bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(1236851485);
                        composerD.t();
                        bVarE = null;
                    }
                    int i213 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i212 << 15) & 458752) | ((i21 << 3) & 3670016);
                    Modifier modifier9 = modifier5;
                    androidx.compose.ui.graphics.x1 x1Var6 = x1VarM;
                    float f16 = fN;
                    gb gbVar7 = gbVarJ;
                    float f17 = fO;
                    p(bVar, l1Var2, o1Var3, o1Var2, modifier9, s3Var7, function2, bVarE5, bVarE, composerD, i213);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    gbVar3 = gbVar7;
                    f8 = f17;
                    f9 = f16;
                    x1Var2 = x1Var6;
                    s3Var3 = s3Var7;
                    modifier3 = modifier9;
                } else {
                    composerD.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    s3Var3 = s3Var;
                    composer2 = composerD;
                    modifier3 = modifier2;
                    f9 = f7;
                    gbVar3 = gbVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            modifier2 = modifier;
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.R(function2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i9 |= i12;
            }
            if ((i6 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i23 = 524288;
                } else {
                    i23 = 524288;
                }
                i9 |= i23;
            }
            if ((i6 & 12582912) == 0) {
                if ((i8 & 128) == 0) {
                    gbVar2 = gbVar;
                    if (composerD.changed(gbVar2)) {
                    }
                    i9 |= i24;
                } else {
                    gbVar2 = gbVar;
                }
                i9 |= i24;
            } else {
                gbVar2 = gbVar;
            }
            i13 = i8 & 256;
            if (i13 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.x(f6)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i9 |= i14;
                }
                i15 = i8 & 512;
                if (i15 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.x(f7)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                        i9 |= i16;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            s3Var2 = s3Var;
                            if (composerD.changed(s3Var2)) {
                            }
                            i17 = i7 | i25;
                        } else {
                            s3Var2 = s3Var;
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                        i17 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i17 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (composerD.R(function3)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i9) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = lb.f13890a.m(composerD, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                gbVarJ = gbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = lb.f13890a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = lb.f13890a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                s3VarP = lb.f13890a.p(composerD, i20);
                                i22 = i17 & (-15);
                            } else {
                                s3VarP = s3Var;
                                i22 = i17;
                            }
                            modifier5 = modifier4;
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = lb.f13890a.m(composerD, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                gbVarJ = gbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = lb.f13890a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = lb.f13890a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                s3VarP = lb.f13890a.p(composerD, i20);
                                i22 = i17 & (-15);
                            } else {
                                s3VarP = s3Var;
                                i22 = i17;
                            }
                            modifier5 = modifier4;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                        }
                        dVar = (u3.d) composerD.p(g1.f());
                        lb lbVar5 = lb.f13890a;
                        s3 s3Var8 = s3VarP;
                        int i214 = i22;
                        x1VarM2 = lbVar5.m(composerD, 6);
                        x1VarK = lbVar5.k(composerD, 6);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0339tb.j(bVar));
                                }
                            });
                            composerD.I(objO);
                        }
                        n3Var = (n3) objO;
                        zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                        objO2 = composerD.O();
                        if (zW) {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar = new n0.e(new Function3() { // from class: g1.ob
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(n3Var)) {
                                eVar = x1VarK;
                            } else {
                                eVar = x1VarM;
                            }
                            composerD.I(eVar);
                            objO2 = eVar;
                        } else {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar = new n0.e(new Function3() { // from class: g1.ob
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(n3Var)) {
                                eVar = x1VarK;
                            } else {
                                eVar = x1VarM;
                            }
                            composerD.I(eVar);
                            objO2 = eVar;
                        }
                        s1.b bVarE6 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0339tb.m(bVar));
                                }
                            });
                            composerD.I(objO3);
                        }
                        if (n((n3) objO3)) {
                            composerD.v(1236615731);
                            bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                            composerD.t();
                        } else {
                            composerD.v(1236851485);
                            composerD.t();
                            bVarE = null;
                        }
                        int i215 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i214 << 15) & 458752) | ((i21 << 3) & 3670016);
                        Modifier modifier10 = modifier5;
                        androidx.compose.ui.graphics.x1 x1Var7 = x1VarM;
                        float f18 = fN;
                        gb gbVar8 = gbVarJ;
                        float f19 = fO;
                        p(bVar, l1Var2, o1Var3, o1Var2, modifier10, s3Var8, function2, bVarE6, bVarE, composerD, i215);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        composer2 = composerD;
                        gbVar3 = gbVar8;
                        f8 = f19;
                        f9 = f18;
                        x1Var2 = x1Var7;
                        s3Var3 = s3Var8;
                        modifier3 = modifier10;
                    } else {
                        composerD.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        s3Var3 = s3Var;
                        composer2 = composerD;
                        modifier3 = modifier2;
                        f9 = f7;
                        gbVar3 = gbVar2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        s3Var2 = s3Var;
                        if (composerD.changed(s3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (composerD.R(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (u3.d) composerD.p(g1.f());
                    lb lbVar6 = lb.f13890a;
                    s3 s3Var9 = s3VarP;
                    int i216 = i22;
                    x1VarM2 = lbVar6.m(composerD, 6);
                    x1VarK = lbVar6.k(composerD, 6);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.j(bVar));
                            }
                        });
                        composerD.I(objO);
                    }
                    n3Var = (n3) objO;
                    zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objO2 = composerD.O();
                    if (zW) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    }
                    s1.b bVarE7 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.m(bVar));
                            }
                        });
                        composerD.I(objO3);
                    }
                    if (n((n3) objO3)) {
                        composerD.v(1236615731);
                        bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(1236851485);
                        composerD.t();
                        bVarE = null;
                    }
                    int i217 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i216 << 15) & 458752) | ((i21 << 3) & 3670016);
                    Modifier modifier11 = modifier5;
                    androidx.compose.ui.graphics.x1 x1Var8 = x1VarM;
                    float f110 = fN;
                    gb gbVar9 = gbVarJ;
                    float f111 = fO;
                    p(bVar, l1Var2, o1Var3, o1Var2, modifier11, s3Var9, function2, bVarE7, bVarE, composerD, i217);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    gbVar3 = gbVar9;
                    f8 = f111;
                    f9 = f110;
                    x1Var2 = x1Var8;
                    s3Var3 = s3Var9;
                    modifier3 = modifier11;
                } else {
                    composerD.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    s3Var3 = s3Var;
                    composer2 = composerD;
                    modifier3 = modifier2;
                    f9 = f7;
                    gbVar3 = gbVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i15 = i8 & 512;
            if (i15 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.x(f7)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i9 |= i16;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        s3Var2 = s3Var;
                        if (composerD.changed(s3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (composerD.R(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (u3.d) composerD.p(g1.f());
                    lb lbVar7 = lb.f13890a;
                    s3 s3Var10 = s3VarP;
                    int i218 = i22;
                    x1VarM2 = lbVar7.m(composerD, 6);
                    x1VarK = lbVar7.k(composerD, 6);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.j(bVar));
                            }
                        });
                        composerD.I(objO);
                    }
                    n3Var = (n3) objO;
                    zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objO2 = composerD.O();
                    if (zW) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    }
                    s1.b bVarE8 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.m(bVar));
                            }
                        });
                        composerD.I(objO3);
                    }
                    if (n((n3) objO3)) {
                        composerD.v(1236615731);
                        bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(1236851485);
                        composerD.t();
                        bVarE = null;
                    }
                    int i219 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i218 << 15) & 458752) | ((i21 << 3) & 3670016);
                    Modifier modifier12 = modifier5;
                    androidx.compose.ui.graphics.x1 x1Var9 = x1VarM;
                    float f112 = fN;
                    gb gbVar10 = gbVarJ;
                    float f113 = fO;
                    p(bVar, l1Var2, o1Var3, o1Var2, modifier12, s3Var10, function2, bVarE8, bVarE, composerD, i219);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    gbVar3 = gbVar10;
                    f8 = f113;
                    f9 = f112;
                    x1Var2 = x1Var9;
                    s3Var3 = s3Var10;
                    modifier3 = modifier12;
                } else {
                    composerD.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    s3Var3 = s3Var;
                    composer2 = composerD;
                    modifier3 = modifier2;
                    f9 = f7;
                    gbVar3 = gbVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    s3Var2 = s3Var;
                    if (composerD.changed(s3Var2)) {
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                }
                i17 = i7 | i25;
            } else {
                s3Var2 = s3Var;
                i17 = i7;
            }
            if ((i8 & 2048) != 0) {
                i17 |= 48;
            } else if ((i7 & 48) == 0) {
                if (composerD.R(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i17 |= i18;
            }
            if ((306783379 & i9) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = lb.f13890a.m(composerD, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        gbVarJ = gbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        s3VarP = lb.f13890a.p(composerD, i20);
                        i22 = i17 & (-15);
                    } else {
                        s3VarP = s3Var;
                        i22 = i17;
                    }
                    modifier5 = modifier4;
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = lb.f13890a.m(composerD, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        gbVarJ = gbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        s3VarP = lb.f13890a.p(composerD, i20);
                        i22 = i17 & (-15);
                    } else {
                        s3VarP = s3Var;
                        i22 = i17;
                    }
                    modifier5 = modifier4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                }
                dVar = (u3.d) composerD.p(g1.f());
                lb lbVar8 = lb.f13890a;
                s3 s3Var11 = s3VarP;
                int i2110 = i22;
                x1VarM2 = lbVar8.m(composerD, 6);
                x1VarK = lbVar8.k(composerD, 6);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                        public final Object invoke() {
                            return Boolean.valueOf(C0339tb.j(bVar));
                        }
                    });
                    composerD.I(objO);
                }
                n3Var = (n3) objO;
                zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                objO2 = composerD.O();
                if (zW) {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar = new n0.e(new Function3() { // from class: g1.ob
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(n3Var)) {
                        eVar = x1VarK;
                    } else {
                        eVar = x1VarM;
                    }
                    composerD.I(eVar);
                    objO2 = eVar;
                } else {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar = new n0.e(new Function3() { // from class: g1.ob
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(n3Var)) {
                        eVar = x1VarK;
                    } else {
                        eVar = x1VarM;
                    }
                    composerD.I(eVar);
                    objO2 = eVar;
                }
                s1.b bVarE9 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                objO3 = composerD.O();
                if (objO3 == companion.a()) {
                    objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                        public final Object invoke() {
                            return Boolean.valueOf(C0339tb.m(bVar));
                        }
                    });
                    composerD.I(objO3);
                }
                if (n((n3) objO3)) {
                    composerD.v(1236615731);
                    bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(1236851485);
                    composerD.t();
                    bVarE = null;
                }
                int i2111 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2110 << 15) & 458752) | ((i21 << 3) & 3670016);
                Modifier modifier13 = modifier5;
                androidx.compose.ui.graphics.x1 x1Var10 = x1VarM;
                float f114 = fN;
                gb gbVar11 = gbVarJ;
                float f115 = fO;
                p(bVar, l1Var2, o1Var3, o1Var2, modifier13, s3Var11, function2, bVarE9, bVarE, composerD, i2111);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer2 = composerD;
                gbVar3 = gbVar11;
                f8 = f115;
                f9 = f114;
                x1Var2 = x1Var10;
                s3Var3 = s3Var11;
                modifier3 = modifier13;
            } else {
                composerD.r();
                x1Var2 = x1Var;
                f8 = f6;
                s3Var3 = s3Var;
                composer2 = composerD;
                modifier3 = modifier2;
                f9 = f7;
                gbVar3 = gbVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.qb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i6 & 24576) == 0) {
                modifier2 = modifier;
                if (composerD.changed(modifier2)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i9 |= i11;
            }
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (composerD.R(function2)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i9 |= i12;
            }
            if ((i6 & 1572864) != 0) {
                if ((i8 & 64) == 0) {
                    i23 = 524288;
                } else {
                    i23 = 524288;
                }
                i9 |= i23;
            }
            if ((i6 & 12582912) == 0) {
                if ((i8 & 128) == 0) {
                    gbVar2 = gbVar;
                    if (composerD.changed(gbVar2)) {
                    }
                    i9 |= i24;
                } else {
                    gbVar2 = gbVar;
                }
                i9 |= i24;
            } else {
                gbVar2 = gbVar;
            }
            i13 = i8 & 256;
            if (i13 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (composerD.x(f6)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i9 |= i14;
                }
                i15 = i8 & 512;
                if (i15 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (composerD.x(f7)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                        i9 |= i16;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            s3Var2 = s3Var;
                            if (composerD.changed(s3Var2)) {
                            }
                            i17 = i7 | i25;
                        } else {
                            s3Var2 = s3Var;
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                        i17 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i17 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (composerD.R(function3)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i9) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerD.g(z6, i9 & 1)) {
                        composerD.S();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = lb.f13890a.m(composerD, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                gbVarJ = gbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = lb.f13890a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = lb.f13890a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                s3VarP = lb.f13890a.p(composerD, i20);
                                i22 = i17 & (-15);
                            } else {
                                s3VarP = s3Var;
                                i22 = i17;
                            }
                            modifier5 = modifier4;
                        } else {
                            if (i10 != 0) {
                                modifier4 = Modifier.INSTANCE;
                            } else {
                                modifier4 = modifier2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = lb.f13890a.m(composerD, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                gbVarJ = gbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = lb.f13890a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = lb.f13890a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                s3VarP = lb.f13890a.p(composerD, i20);
                                i22 = i17 & (-15);
                            } else {
                                s3VarP = s3Var;
                                i22 = i17;
                            }
                            modifier5 = modifier4;
                        }
                        composerD.J();
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                        }
                        dVar = (u3.d) composerD.p(g1.f());
                        lb lbVar9 = lb.f13890a;
                        s3 s3Var12 = s3VarP;
                        int i2112 = i22;
                        x1VarM2 = lbVar9.m(composerD, 6);
                        x1VarK = lbVar9.k(composerD, 6);
                        objO = composerD.O();
                        companion = Composer.INSTANCE;
                        if (objO == companion.a()) {
                            objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0339tb.j(bVar));
                                }
                            });
                            composerD.I(objO);
                        }
                        n3Var = (n3) objO;
                        zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                        objO2 = composerD.O();
                        if (zW) {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar = new n0.e(new Function3() { // from class: g1.ob
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(n3Var)) {
                                eVar = x1VarK;
                            } else {
                                eVar = x1VarM;
                            }
                            composerD.I(eVar);
                            objO2 = eVar;
                        } else {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar = new n0.e(new Function3() { // from class: g1.ob
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(n3Var)) {
                                eVar = x1VarK;
                            } else {
                                eVar = x1VarM;
                            }
                            composerD.I(eVar);
                            objO2 = eVar;
                        }
                        s1.b bVarE10 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                        objO3 = composerD.O();
                        if (objO3 == companion.a()) {
                            objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0339tb.m(bVar));
                                }
                            });
                            composerD.I(objO3);
                        }
                        if (n((n3) objO3)) {
                            composerD.v(1236615731);
                            bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                            composerD.t();
                        } else {
                            composerD.v(1236851485);
                            composerD.t();
                            bVarE = null;
                        }
                        int i2113 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2112 << 15) & 458752) | ((i21 << 3) & 3670016);
                        Modifier modifier14 = modifier5;
                        androidx.compose.ui.graphics.x1 x1Var11 = x1VarM;
                        float f116 = fN;
                        gb gbVar12 = gbVarJ;
                        float f117 = fO;
                        p(bVar, l1Var2, o1Var3, o1Var2, modifier14, s3Var12, function2, bVarE10, bVarE, composerD, i2113);
                        if (androidx.compose.runtime.d.P()) {
                            androidx.compose.runtime.d.X();
                        }
                        composer2 = composerD;
                        gbVar3 = gbVar12;
                        f8 = f117;
                        f9 = f116;
                        x1Var2 = x1Var11;
                        s3Var3 = s3Var12;
                        modifier3 = modifier14;
                    } else {
                        composerD.r();
                        x1Var2 = x1Var;
                        f8 = f6;
                        s3Var3 = s3Var;
                        composer2 = composerD;
                        modifier3 = modifier2;
                        f9 = f7;
                        gbVar3 = gbVar2;
                    }
                    d3VarF = composer2.F();
                    if (d3VarF != null) {
                        d3VarF.a(new Function2() { // from class: g1.qb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        s3Var2 = s3Var;
                        if (composerD.changed(s3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (composerD.R(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (u3.d) composerD.p(g1.f());
                    lb lbVar10 = lb.f13890a;
                    s3 s3Var13 = s3VarP;
                    int i2114 = i22;
                    x1VarM2 = lbVar10.m(composerD, 6);
                    x1VarK = lbVar10.k(composerD, 6);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.j(bVar));
                            }
                        });
                        composerD.I(objO);
                    }
                    n3Var = (n3) objO;
                    zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objO2 = composerD.O();
                    if (zW) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    }
                    s1.b bVarE11 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.m(bVar));
                            }
                        });
                        composerD.I(objO3);
                    }
                    if (n((n3) objO3)) {
                        composerD.v(1236615731);
                        bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(1236851485);
                        composerD.t();
                        bVarE = null;
                    }
                    int i2115 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2114 << 15) & 458752) | ((i21 << 3) & 3670016);
                    Modifier modifier15 = modifier5;
                    androidx.compose.ui.graphics.x1 x1Var12 = x1VarM;
                    float f118 = fN;
                    gb gbVar13 = gbVarJ;
                    float f119 = fO;
                    p(bVar, l1Var2, o1Var3, o1Var2, modifier15, s3Var13, function2, bVarE11, bVarE, composerD, i2115);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    gbVar3 = gbVar13;
                    f8 = f119;
                    f9 = f118;
                    x1Var2 = x1Var12;
                    s3Var3 = s3Var13;
                    modifier3 = modifier15;
                } else {
                    composerD.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    s3Var3 = s3Var;
                    composer2 = composerD;
                    modifier3 = modifier2;
                    f9 = f7;
                    gbVar3 = gbVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i15 = i8 & 512;
            if (i15 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.x(f7)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i9 |= i16;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        s3Var2 = s3Var;
                        if (composerD.changed(s3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (composerD.R(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (u3.d) composerD.p(g1.f());
                    lb lbVar11 = lb.f13890a;
                    s3 s3Var14 = s3VarP;
                    int i2116 = i22;
                    x1VarM2 = lbVar11.m(composerD, 6);
                    x1VarK = lbVar11.k(composerD, 6);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.j(bVar));
                            }
                        });
                        composerD.I(objO);
                    }
                    n3Var = (n3) objO;
                    zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objO2 = composerD.O();
                    if (zW) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    }
                    s1.b bVarE12 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.m(bVar));
                            }
                        });
                        composerD.I(objO3);
                    }
                    if (n((n3) objO3)) {
                        composerD.v(1236615731);
                        bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(1236851485);
                        composerD.t();
                        bVarE = null;
                    }
                    int i2117 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2116 << 15) & 458752) | ((i21 << 3) & 3670016);
                    Modifier modifier16 = modifier5;
                    androidx.compose.ui.graphics.x1 x1Var13 = x1VarM;
                    float f1110 = fN;
                    gb gbVar14 = gbVarJ;
                    float f1111 = fO;
                    p(bVar, l1Var2, o1Var3, o1Var2, modifier16, s3Var14, function2, bVarE12, bVarE, composerD, i2117);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    gbVar3 = gbVar14;
                    f8 = f1111;
                    f9 = f1110;
                    x1Var2 = x1Var13;
                    s3Var3 = s3Var14;
                    modifier3 = modifier16;
                } else {
                    composerD.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    s3Var3 = s3Var;
                    composer2 = composerD;
                    modifier3 = modifier2;
                    f9 = f7;
                    gbVar3 = gbVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    s3Var2 = s3Var;
                    if (composerD.changed(s3Var2)) {
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                }
                i17 = i7 | i25;
            } else {
                s3Var2 = s3Var;
                i17 = i7;
            }
            if ((i8 & 2048) != 0) {
                i17 |= 48;
            } else if ((i7 & 48) == 0) {
                if (composerD.R(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i17 |= i18;
            }
            if ((306783379 & i9) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = lb.f13890a.m(composerD, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        gbVarJ = gbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        s3VarP = lb.f13890a.p(composerD, i20);
                        i22 = i17 & (-15);
                    } else {
                        s3VarP = s3Var;
                        i22 = i17;
                    }
                    modifier5 = modifier4;
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = lb.f13890a.m(composerD, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        gbVarJ = gbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        s3VarP = lb.f13890a.p(composerD, i20);
                        i22 = i17 & (-15);
                    } else {
                        s3VarP = s3Var;
                        i22 = i17;
                    }
                    modifier5 = modifier4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                }
                dVar = (u3.d) composerD.p(g1.f());
                lb lbVar12 = lb.f13890a;
                s3 s3Var15 = s3VarP;
                int i2118 = i22;
                x1VarM2 = lbVar12.m(composerD, 6);
                x1VarK = lbVar12.k(composerD, 6);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                        public final Object invoke() {
                            return Boolean.valueOf(C0339tb.j(bVar));
                        }
                    });
                    composerD.I(objO);
                }
                n3Var = (n3) objO;
                zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                objO2 = composerD.O();
                if (zW) {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar = new n0.e(new Function3() { // from class: g1.ob
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(n3Var)) {
                        eVar = x1VarK;
                    } else {
                        eVar = x1VarM;
                    }
                    composerD.I(eVar);
                    objO2 = eVar;
                } else {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar = new n0.e(new Function3() { // from class: g1.ob
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(n3Var)) {
                        eVar = x1VarK;
                    } else {
                        eVar = x1VarM;
                    }
                    composerD.I(eVar);
                    objO2 = eVar;
                }
                s1.b bVarE13 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                objO3 = composerD.O();
                if (objO3 == companion.a()) {
                    objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                        public final Object invoke() {
                            return Boolean.valueOf(C0339tb.m(bVar));
                        }
                    });
                    composerD.I(objO3);
                }
                if (n((n3) objO3)) {
                    composerD.v(1236615731);
                    bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(1236851485);
                    composerD.t();
                    bVarE = null;
                }
                int i2119 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2118 << 15) & 458752) | ((i21 << 3) & 3670016);
                Modifier modifier17 = modifier5;
                androidx.compose.ui.graphics.x1 x1Var14 = x1VarM;
                float f1112 = fN;
                gb gbVar15 = gbVarJ;
                float f1113 = fO;
                p(bVar, l1Var2, o1Var3, o1Var2, modifier17, s3Var15, function2, bVarE13, bVarE, composerD, i2119);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer2 = composerD;
                gbVar3 = gbVar15;
                f8 = f1113;
                f9 = f1112;
                x1Var2 = x1Var14;
                s3Var3 = s3Var15;
                modifier3 = modifier17;
            } else {
                composerD.r();
                x1Var2 = x1Var;
                f8 = f6;
                s3Var3 = s3Var;
                composer2 = composerD;
                modifier3 = modifier2;
                f9 = f7;
                gbVar3 = gbVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.qb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        modifier2 = modifier;
        if ((i8 & 32) != 0) {
            i9 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (composerD.R(function2)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i9 |= i12;
        }
        if ((i6 & 1572864) != 0) {
            if ((i8 & 64) == 0) {
                i23 = 524288;
            } else {
                i23 = 524288;
            }
            i9 |= i23;
        }
        if ((i6 & 12582912) == 0) {
            if ((i8 & 128) == 0) {
                gbVar2 = gbVar;
                if (composerD.changed(gbVar2)) {
                }
                i9 |= i24;
            } else {
                gbVar2 = gbVar;
            }
            i9 |= i24;
        } else {
            gbVar2 = gbVar;
        }
        i13 = i8 & 256;
        if (i13 != 0) {
            if ((i6 & 100663296) == 0) {
                if (composerD.x(f6)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i9 |= i14;
            }
            i15 = i8 & 512;
            if (i15 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (composerD.x(f7)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i9 |= i16;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        s3Var2 = s3Var;
                        if (composerD.changed(s3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        s3Var2 = s3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (composerD.R(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerD.g(z6, i9 & 1)) {
                    composerD.S();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    } else {
                        if (i10 != 0) {
                            modifier4 = Modifier.INSTANCE;
                        } else {
                            modifier4 = modifier2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = lb.f13890a.m(composerD, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            gbVarJ = gbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = lb.f13890a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = lb.f13890a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            s3VarP = lb.f13890a.p(composerD, i20);
                            i22 = i17 & (-15);
                        } else {
                            s3VarP = s3Var;
                            i22 = i17;
                        }
                        modifier5 = modifier4;
                    }
                    composerD.J();
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (u3.d) composerD.p(g1.f());
                    lb lbVar13 = lb.f13890a;
                    s3 s3Var16 = s3VarP;
                    int i21110 = i22;
                    x1VarM2 = lbVar13.m(composerD, 6);
                    x1VarK = lbVar13.k(composerD, 6);
                    objO = composerD.O();
                    companion = Composer.INSTANCE;
                    if (objO == companion.a()) {
                        objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.j(bVar));
                            }
                        });
                        composerD.I(objO);
                    }
                    n3Var = (n3) objO;
                    zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objO2 = composerD.O();
                    if (zW) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar = new n0.e(new Function3() { // from class: g1.ob
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(n3Var)) {
                            eVar = x1VarK;
                        } else {
                            eVar = x1VarM;
                        }
                        composerD.I(eVar);
                        objO2 = eVar;
                    }
                    s1.b bVarE14 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                    objO3 = composerD.O();
                    if (objO3 == companion.a()) {
                        objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                            public final Object invoke() {
                                return Boolean.valueOf(C0339tb.m(bVar));
                            }
                        });
                        composerD.I(objO3);
                    }
                    if (n((n3) objO3)) {
                        composerD.v(1236615731);
                        bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                        composerD.t();
                    } else {
                        composerD.v(1236851485);
                        composerD.t();
                        bVarE = null;
                    }
                    int i21111 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i21110 << 15) & 458752) | ((i21 << 3) & 3670016);
                    Modifier modifier18 = modifier5;
                    androidx.compose.ui.graphics.x1 x1Var15 = x1VarM;
                    float f1114 = fN;
                    gb gbVar16 = gbVarJ;
                    float f1115 = fO;
                    p(bVar, l1Var2, o1Var3, o1Var2, modifier18, s3Var16, function2, bVarE14, bVarE, composerD, i21111);
                    if (androidx.compose.runtime.d.P()) {
                        androidx.compose.runtime.d.X();
                    }
                    composer2 = composerD;
                    gbVar3 = gbVar16;
                    f8 = f1115;
                    f9 = f1114;
                    x1Var2 = x1Var15;
                    s3Var3 = s3Var16;
                    modifier3 = modifier18;
                } else {
                    composerD.r();
                    x1Var2 = x1Var;
                    f8 = f6;
                    s3Var3 = s3Var;
                    composer2 = composerD;
                    modifier3 = modifier2;
                    f9 = f7;
                    gbVar3 = gbVar2;
                }
                d3VarF = composer2.F();
                if (d3VarF != null) {
                    d3VarF.a(new Function2() { // from class: g1.qb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    s3Var2 = s3Var;
                    if (composerD.changed(s3Var2)) {
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                }
                i17 = i7 | i25;
            } else {
                s3Var2 = s3Var;
                i17 = i7;
            }
            if ((i8 & 2048) != 0) {
                i17 |= 48;
            } else if ((i7 & 48) == 0) {
                if (composerD.R(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i17 |= i18;
            }
            if ((306783379 & i9) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = lb.f13890a.m(composerD, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        gbVarJ = gbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        s3VarP = lb.f13890a.p(composerD, i20);
                        i22 = i17 & (-15);
                    } else {
                        s3VarP = s3Var;
                        i22 = i17;
                    }
                    modifier5 = modifier4;
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = lb.f13890a.m(composerD, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        gbVarJ = gbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        s3VarP = lb.f13890a.p(composerD, i20);
                        i22 = i17 & (-15);
                    } else {
                        s3VarP = s3Var;
                        i22 = i17;
                    }
                    modifier5 = modifier4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                }
                dVar = (u3.d) composerD.p(g1.f());
                lb lbVar14 = lb.f13890a;
                s3 s3Var17 = s3VarP;
                int i21112 = i22;
                x1VarM2 = lbVar14.m(composerD, 6);
                x1VarK = lbVar14.k(composerD, 6);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                        public final Object invoke() {
                            return Boolean.valueOf(C0339tb.j(bVar));
                        }
                    });
                    composerD.I(objO);
                }
                n3Var = (n3) objO;
                zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                objO2 = composerD.O();
                if (zW) {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar = new n0.e(new Function3() { // from class: g1.ob
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(n3Var)) {
                        eVar = x1VarK;
                    } else {
                        eVar = x1VarM;
                    }
                    composerD.I(eVar);
                    objO2 = eVar;
                } else {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar = new n0.e(new Function3() { // from class: g1.ob
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(n3Var)) {
                        eVar = x1VarK;
                    } else {
                        eVar = x1VarM;
                    }
                    composerD.I(eVar);
                    objO2 = eVar;
                }
                s1.b bVarE15 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                objO3 = composerD.O();
                if (objO3 == companion.a()) {
                    objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                        public final Object invoke() {
                            return Boolean.valueOf(C0339tb.m(bVar));
                        }
                    });
                    composerD.I(objO3);
                }
                if (n((n3) objO3)) {
                    composerD.v(1236615731);
                    bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(1236851485);
                    composerD.t();
                    bVarE = null;
                }
                int i21113 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i21112 << 15) & 458752) | ((i21 << 3) & 3670016);
                Modifier modifier19 = modifier5;
                androidx.compose.ui.graphics.x1 x1Var16 = x1VarM;
                float f1116 = fN;
                gb gbVar17 = gbVarJ;
                float f1117 = fO;
                p(bVar, l1Var2, o1Var3, o1Var2, modifier19, s3Var17, function2, bVarE15, bVarE, composerD, i21113);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer2 = composerD;
                gbVar3 = gbVar17;
                f8 = f1117;
                f9 = f1116;
                x1Var2 = x1Var16;
                s3Var3 = s3Var17;
                modifier3 = modifier19;
            } else {
                composerD.r();
                x1Var2 = x1Var;
                f8 = f6;
                s3Var3 = s3Var;
                composer2 = composerD;
                modifier3 = modifier2;
                f9 = f7;
                gbVar3 = gbVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.qb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
        i15 = i8 & 512;
        if (i15 != 0) {
            if ((i6 & 805306368) == 0) {
                if (composerD.x(f7)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
                i9 |= i16;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    s3Var2 = s3Var;
                    if (composerD.changed(s3Var2)) {
                    }
                    i17 = i7 | i25;
                } else {
                    s3Var2 = s3Var;
                }
                i17 = i7 | i25;
            } else {
                s3Var2 = s3Var;
                i17 = i7;
            }
            if ((i8 & 2048) != 0) {
                i17 |= 48;
            } else if ((i7 & 48) == 0) {
                if (composerD.R(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i17 |= i18;
            }
            if ((306783379 & i9) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerD.g(z6, i9 & 1)) {
                composerD.S();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = lb.f13890a.m(composerD, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        gbVarJ = gbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        s3VarP = lb.f13890a.p(composerD, i20);
                        i22 = i17 & (-15);
                    } else {
                        s3VarP = s3Var;
                        i22 = i17;
                    }
                    modifier5 = modifier4;
                } else {
                    if (i10 != 0) {
                        modifier4 = Modifier.INSTANCE;
                    } else {
                        modifier4 = modifier2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = lb.f13890a.m(composerD, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        gbVarJ = gbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = lb.f13890a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = lb.f13890a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        s3VarP = lb.f13890a.p(composerD, i20);
                        i22 = i17 & (-15);
                    } else {
                        s3VarP = s3Var;
                        i22 = i17;
                    }
                    modifier5 = modifier4;
                }
                composerD.J();
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                }
                dVar = (u3.d) composerD.p(g1.f());
                lb lbVar15 = lb.f13890a;
                s3 s3Var18 = s3VarP;
                int i21114 = i22;
                x1VarM2 = lbVar15.m(composerD, 6);
                x1VarK = lbVar15.k(composerD, 6);
                objO = composerD.O();
                companion = Composer.INSTANCE;
                if (objO == companion.a()) {
                    objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                        public final Object invoke() {
                            return Boolean.valueOf(C0339tb.j(bVar));
                        }
                    });
                    composerD.I(objO);
                }
                n3Var = (n3) objO;
                zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                objO2 = composerD.O();
                if (zW) {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar = new n0.e(new Function3() { // from class: g1.ob
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(n3Var)) {
                        eVar = x1VarK;
                    } else {
                        eVar = x1VarM;
                    }
                    composerD.I(eVar);
                    objO2 = eVar;
                } else {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar = new n0.e(new Function3() { // from class: g1.ob
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(n3Var)) {
                        eVar = x1VarK;
                    } else {
                        eVar = x1VarM;
                    }
                    composerD.I(eVar);
                    objO2 = eVar;
                }
                s1.b bVarE16 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
                objO3 = composerD.O();
                if (objO3 == companion.a()) {
                    objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                        public final Object invoke() {
                            return Boolean.valueOf(C0339tb.m(bVar));
                        }
                    });
                    composerD.I(objO3);
                }
                if (n((n3) objO3)) {
                    composerD.v(1236615731);
                    bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                    composerD.t();
                } else {
                    composerD.v(1236851485);
                    composerD.t();
                    bVarE = null;
                }
                int i21115 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i21114 << 15) & 458752) | ((i21 << 3) & 3670016);
                Modifier modifier110 = modifier5;
                androidx.compose.ui.graphics.x1 x1Var17 = x1VarM;
                float f1118 = fN;
                gb gbVar18 = gbVarJ;
                float f1119 = fO;
                p(bVar, l1Var2, o1Var3, o1Var2, modifier110, s3Var18, function2, bVarE16, bVarE, composerD, i21115);
                if (androidx.compose.runtime.d.P()) {
                    androidx.compose.runtime.d.X();
                }
                composer2 = composerD;
                gbVar3 = gbVar18;
                f8 = f1119;
                f9 = f1118;
                x1Var2 = x1Var17;
                s3Var3 = s3Var18;
                modifier3 = modifier110;
            } else {
                composerD.r();
                x1Var2 = x1Var;
                f8 = f6;
                s3Var3 = s3Var;
                composer2 = composerD;
                modifier3 = modifier2;
                f9 = f7;
                gbVar3 = gbVar2;
            }
            d3VarF = composer2.F();
            if (d3VarF != null) {
                d3VarF.a(new Function2() { // from class: g1.qb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i7 & 6) == 0) {
            if ((i8 & 1024) == 0) {
                s3Var2 = s3Var;
                if (composerD.changed(s3Var2)) {
                }
                i17 = i7 | i25;
            } else {
                s3Var2 = s3Var;
            }
            i17 = i7 | i25;
        } else {
            s3Var2 = s3Var;
            i17 = i7;
        }
        if ((i8 & 2048) != 0) {
            i17 |= 48;
        } else if ((i7 & 48) == 0) {
            if (composerD.R(function3)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i17 |= i18;
        }
        if ((306783379 & i9) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (composerD.g(z6, i9 & 1)) {
            composerD.S();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 64) != 0) {
                    i9 &= -3670017;
                    x1VarM = lb.f13890a.m(composerD, 6);
                } else {
                    x1VarM = x1Var;
                }
                i19 = i9;
                if ((i8 & 128) != 0) {
                    i20 = 6;
                    gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                    i21 = i19 & (-29360129);
                } else {
                    i20 = 6;
                    gbVarJ = gbVar2;
                    i21 = i19;
                }
                if (i13 != 0) {
                    fO = lb.f13890a.o();
                } else {
                    fO = f6;
                }
                if (i15 != 0) {
                    fN = lb.f13890a.n();
                } else {
                    fN = f7;
                }
                if ((i8 & 1024) != 0) {
                    s3VarP = lb.f13890a.p(composerD, i20);
                    i22 = i17 & (-15);
                } else {
                    s3VarP = s3Var;
                    i22 = i17;
                }
                modifier5 = modifier4;
            } else {
                if (i10 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if ((i8 & 64) != 0) {
                    i9 &= -3670017;
                    x1VarM = lb.f13890a.m(composerD, 6);
                } else {
                    x1VarM = x1Var;
                }
                i19 = i9;
                if ((i8 & 128) != 0) {
                    i20 = 6;
                    gbVarJ = lb.f13890a.j(0L, 0L, null, composerD, 3072, 7);
                    i21 = i19 & (-29360129);
                } else {
                    i20 = 6;
                    gbVarJ = gbVar2;
                    i21 = i19;
                }
                if (i13 != 0) {
                    fO = lb.f13890a.o();
                } else {
                    fO = f6;
                }
                if (i15 != 0) {
                    fN = lb.f13890a.n();
                } else {
                    fN = f7;
                }
                if ((i8 & 1024) != 0) {
                    s3VarP = lb.f13890a.p(composerD, i20);
                    i22 = i17 & (-15);
                } else {
                    s3VarP = s3Var;
                    i22 = i17;
                }
                modifier5 = modifier4;
            }
            composerD.J();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
            }
            dVar = (u3.d) composerD.p(g1.f());
            lb lbVar16 = lb.f13890a;
            s3 s3Var19 = s3VarP;
            int i21116 = i22;
            x1VarM2 = lbVar16.m(composerD, 6);
            x1VarK = lbVar16.k(composerD, 6);
            objO = composerD.O();
            companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.nb
                    public final Object invoke() {
                        return Boolean.valueOf(C0339tb.j(bVar));
                    }
                });
                composerD.I(objO);
            }
            n3Var = (n3) objO;
            zW = composerD.w(k(n3Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && composerD.changed(x1VarM)) || (i21 & 1572864) == 1048576);
            objO2 = composerD.O();
            if (zW) {
                if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                    eVar = new n0.e(new Function3() { // from class: g1.ob
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                        }
                    });
                } else if (k(n3Var)) {
                    eVar = x1VarK;
                } else {
                    eVar = x1VarM;
                }
                composerD.I(eVar);
                objO2 = eVar;
            } else {
                if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                    eVar = new n0.e(new Function3() { // from class: g1.ob
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return C0339tb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                        }
                    });
                } else if (k(n3Var)) {
                    eVar = x1VarK;
                } else {
                    eVar = x1VarM;
                }
                composerD.I(eVar);
                objO2 = eVar;
            }
            s1.b bVarE17 = s1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objO2, gbVarJ, fO, fN), composerD, 54);
            objO3 = composerD.O();
            if (objO3 == companion.a()) {
                objO3 = androidx.compose.runtime.d0.d(androidx.compose.runtime.d0.q(), new Function0() { // from class: g1.pb
                    public final Object invoke() {
                        return Boolean.valueOf(C0339tb.m(bVar));
                    }
                });
                composerD.I(objO3);
            }
            if (n((n3) objO3)) {
                composerD.v(1236615731);
                bVarE = s1.v.e(1831594093, true, new d(bVar, gbVarJ, function3), composerD, 54);
                composerD.t();
            } else {
                composerD.v(1236851485);
                composerD.t();
                bVarE = null;
            }
            int i21117 = b.f24050m | 12582912 | (i21 & 14) | (i21 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i21116 << 15) & 458752) | ((i21 << 3) & 3670016);
            Modifier modifier111 = modifier5;
            androidx.compose.ui.graphics.x1 x1Var18 = x1VarM;
            float f11110 = fN;
            gb gbVar19 = gbVarJ;
            float f11111 = fO;
            p(bVar, l1Var2, o1Var3, o1Var2, modifier111, s3Var19, function2, bVarE17, bVarE, composerD, i21117);
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
            composer2 = composerD;
            gbVar3 = gbVar19;
            f8 = f11111;
            f9 = f11110;
            x1Var2 = x1Var18;
            s3Var3 = s3Var19;
            modifier3 = modifier111;
        } else {
            composerD.r();
            x1Var2 = x1Var;
            f8 = f6;
            s3Var3 = s3Var;
            composer2 = composerD;
            modifier3 = modifier2;
            f9 = f7;
            gbVar3 = gbVar2;
        }
        d3VarF = composer2.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.qb
                public final Object invoke(Object obj, Object obj2) {
                    return C0339tb.o(bVar, l1Var, o1Var, o1Var2, modifier3, function2, x1Var2, gbVar3, f8, f9, s3Var3, function3, i6, i7, i8, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(b bVar) {
        return ((Number) bVar.m()).floatValue() == 1.0f;
    }

    private static final boolean k(n3<Boolean> n3Var) {
        return n3Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(u3.d dVar, b bVar, k1 k1Var, k kVar, t tVar) {
        float fV1 = dVar.V1(u3.h.h(f14856c * (1 - ((Number) bVar.m()).floatValue())));
        k1.t(k1Var, e2.j.f(e2.l.c(kVar.getPackedValue()), e2.a.b((((long) Float.floatToRawIntBits(fV1)) << 32) | (((long) Float.floatToRawIntBits(fV1)) & 4294967295L))), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(b bVar) {
        return ((Number) bVar.m()).floatValue() > 0.0f;
    }

    private static final boolean n(n3<Boolean> n3Var) {
        return n3Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(b bVar, l1 l1Var, o1 o1Var, o1 o1Var2, Modifier modifier, Function2 function2, androidx.compose.ui.graphics.x1 x1Var, gb gbVar, float f6, float f7, s3 s3Var, Function3 function3, int i6, int i7, int i8, Composer composer, int i9) {
        i(bVar, l1Var, o1Var, o1Var2, modifier, function2, x1Var, gbVar, f6, f7, s3Var, function3, composer, k2.a(i6 | 1), k2.a(i7), i8);
        return Unit.INSTANCE;
    }

    private static final void p(final b<Float, o> bVar, final l1 l1Var, final o1<BackEventCompat> o1Var, final o1<BackEventCompat> o1Var2, final Modifier modifier, final s3 s3Var, final Function2<? super Composer, ? super Integer, Unit> function2, final Function2<? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> function4, Composer composer, final int i6) {
        int i7;
        l1 l1Var2;
        o1<BackEventCompat> o1Var3;
        o1<BackEventCompat> o1Var4;
        Composer composerD = composer.D(1217602934);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? composerD.changed(bVar) : composerD.R(bVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            l1Var2 = l1Var;
            i7 |= composerD.changed(l1Var2) ? 32 : 16;
        } else {
            l1Var2 = l1Var;
        }
        if ((i6 & 384) == 0) {
            o1Var3 = o1Var;
            i7 |= composerD.changed(o1Var3) ? 256 : 128;
        } else {
            o1Var3 = o1Var;
        }
        if ((i6 & 3072) == 0) {
            o1Var4 = o1Var2;
            i7 |= composerD.changed(o1Var4) ? 2048 : 1024;
        } else {
            o1Var4 = o1Var2;
        }
        if ((i6 & 24576) == 0) {
            i7 |= composerD.changed(modifier) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= composerD.changed(s3Var) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= composerD.R(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= composerD.R(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & i6) == 0) {
            i7 |= composerD.R(function4) ? 67108864 : 33554432;
        }
        if (composerD.g((38347923 & i7) != 38347922, i7 & 1)) {
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.Y(1217602934, i7, -1, "androidx.compose.material3.SearchBarLayout (SearchBar.kt:2167)");
            }
            Object objO = composerD.O();
            Composer.Companion companion = Composer.INSTANCE;
            if (objO == companion.a()) {
                objO = new s1(null, 1, null);
                composerD.I(objO);
            }
            final s1 s1Var = (s1) objO;
            Modifier modifierA = p.a(modifier, 1.0f);
            boolean z6 = (i7 & 458752) == 131072;
            Object objO2 = composerD.O();
            if (z6 || objO2 == companion.a()) {
                objO2 = new Function1() { // from class: g1.rb
                    public final Object invoke(Object obj) {
                        return C0339tb.q(s1Var, s3Var, (s3) obj);
                    }
                };
                composerD.I(objO2);
            }
            Modifier modifierD = x3.d(x3.f(modifierA, (Function1) objO2), s3Var);
            boolean z7 = ((i7 & 7168) == 2048) | ((i7 & 14) == 4 || ((i7 & 8) != 0 && composerD.R(bVar))) | ((i7 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 32) | ((i7 & 896) == 256);
            Object objO3 = composerD.O();
            if (z7 || objO3 == companion.a()) {
                e eVar = new e(bVar, s1Var, o1Var4, l1Var2, o1Var3);
                composerD.I(eVar);
                objO3 = eVar;
            }
            d0 d0Var = (d0) objO3;
            int iA = g.a(composerD, 0);
            c0 c0VarI = composerD.i();
            Modifier modifierE = androidx.compose.ui.c.e(composerD, modifierD);
            w2.g.Companion companion2 = w2.g.INSTANCE;
            Function0<w2.g> function0A = companion2.a();
            if (composerD.E() == null) {
                g.d();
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
            Modifier.Companion companion3 = Modifier.INSTANCE;
            Modifier modifierB = androidx.compose.ui.layout.i.b(companion3, "Surface");
            y1.e.Companion companion4 = y1.e.INSTANCE;
            d0 d0VarI = androidx.compose.foundation.layout.p.i(companion4.o(), true);
            int iA2 = g.a(composerD, 0);
            c0 c0VarI2 = composerD.i();
            Modifier modifierE2 = androidx.compose.ui.c.e(composerD, modifierB);
            Function0<w2.g> function0A2 = companion2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A2);
            } else {
                composerD.j();
            }
            Composer composerA2 = q3.a(composerD);
            q3.b(composerA2, d0VarI, companion2.e());
            q3.b(composerA2, c0VarI2, companion2.g());
            Function2<w2.g, Integer, Unit> function2B2 = companion2.b();
            if (composerA2.getInserting() || !Intrinsics.areEqual(composerA2.O(), Integer.valueOf(iA2))) {
                composerA2.I(Integer.valueOf(iA2));
                composerA2.e(Integer.valueOf(iA2), function2B2);
            }
            q3.b(composerA2, modifierE2, companion2.f());
            androidx.compose.foundation.layout.v vVar = androidx.compose.foundation.layout.v.f3649a;
            function3.invoke(composerD, Integer.valueOf((i7 >> 21) & 14));
            composerD.l();
            Modifier modifierB2 = androidx.compose.ui.layout.i.b(companion3, "InputField");
            d0 d0VarI2 = androidx.compose.foundation.layout.p.i(companion4.o(), true);
            int iA3 = g.a(composerD, 0);
            c0 c0VarI3 = composerD.i();
            Modifier modifierE3 = androidx.compose.ui.c.e(composerD, modifierB2);
            Function0<w2.g> function0A3 = companion2.a();
            if (composerD.E() == null) {
                g.d();
            }
            composerD.n();
            if (composerD.getInserting()) {
                composerD.V(function0A3);
            } else {
                composerD.j();
            }
            Composer composerA3 = q3.a(composerD);
            q3.b(composerA3, d0VarI2, companion2.e());
            q3.b(composerA3, c0VarI3, companion2.g());
            Function2<w2.g, Integer, Unit> function2B3 = companion2.b();
            if (composerA3.getInserting() || !Intrinsics.areEqual(composerA3.O(), Integer.valueOf(iA3))) {
                composerA3.I(Integer.valueOf(iA3));
                composerA3.e(Integer.valueOf(iA3), function2B3);
            }
            q3.b(composerA3, modifierE3, companion2.f());
            function2.invoke(composerD, Integer.valueOf((i7 >> 18) & 14));
            composerD.l();
            if (function4 == null) {
                composerD.v(2058820276);
            } else {
                composerD.v(2058820277);
                Modifier modifierB3 = androidx.compose.ui.layout.i.b(companion3, "Content");
                d0 d0VarI3 = androidx.compose.foundation.layout.p.i(companion4.o(), true);
                int iA4 = g.a(composerD, 0);
                c0 c0VarI4 = composerD.i();
                Modifier modifierE4 = androidx.compose.ui.c.e(composerD, modifierB3);
                Function0<w2.g> function0A4 = companion2.a();
                if (composerD.E() == null) {
                    g.d();
                }
                composerD.n();
                if (composerD.getInserting()) {
                    composerD.V(function0A4);
                } else {
                    composerD.j();
                }
                Composer composerA4 = q3.a(composerD);
                q3.b(composerA4, d0VarI3, companion2.e());
                q3.b(composerA4, c0VarI4, companion2.g());
                Function2<w2.g, Integer, Unit> function2B4 = companion2.b();
                if (composerA4.getInserting() || !Intrinsics.areEqual(composerA4.O(), Integer.valueOf(iA4))) {
                    composerA4.I(Integer.valueOf(iA4));
                    composerA4.e(Integer.valueOf(iA4), function2B4);
                }
                q3.b(composerA4, modifierE4, companion2.f());
                function4.invoke(composerD, 0);
                composerD.l();
                Unit unit = Unit.INSTANCE;
            }
            composerD.t();
            composerD.l();
            if (androidx.compose.runtime.d.P()) {
                androidx.compose.runtime.d.X();
            }
        } else {
            composerD.r();
        }
        d3 d3VarF = composerD.F();
        if (d3VarF != null) {
            d3VarF.a(new Function2() { // from class: g1.sb
                public final Object invoke(Object obj, Object obj2) {
                    return C0339tb.r(bVar, l1Var, o1Var, o1Var2, modifier, s3Var, function2, function3, function4, i6, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(s1 s1Var, s3 s3Var, s3 s3Var2) {
        s1Var.f(v3.i(s3Var, s3Var2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(b bVar, l1 l1Var, o1 o1Var, o1 o1Var2, Modifier modifier, s3 s3Var, Function2 function2, Function2 function3, Function2 function4, int i6, Composer composer, int i7) {
        p(bVar, l1Var, o1Var, o1Var2, modifier, s3Var, function2, function3, function4, composer, k2.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function2 function2, boolean z6, Function1 function1, Modifier modifier, androidx.compose.ui.graphics.x1 x1Var, gb gbVar, float f6, float f7, s3 s3Var, Function3 function3, int i6, int i7, Composer composer, int i8) {
        h(function2, z6, function1, modifier, x1Var, gbVar, f6, f7, s3Var, function3, composer, k2.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
