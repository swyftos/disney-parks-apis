package p004i1;

import a0.CubicBezierEasing;
import a0.b;
import a0.h0;
import a0.l;
import a0.o;
import a0.v2;
import androidx.compose.animation.h;
import androidx.compose.animation.j;
import androidx.compose.foundation.layout.c0;
import androidx.compose.foundation.layout.f0;
import androidx.compose.foundation.layout.g0;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.u3;
import androidx.compose.foundation.layout.x3;
import androidx.compose.foundation.layout.z3;
import androidx.compose.foundation.t1;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.l0;
import androidx.compose.ui.graphics.w0;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.v;
import androidx.compose.ui.platform.g1;
import androidx.core.app.NotificationCompat;
import androidx.p000activity.BackEventCompat;
import b1.SelectionColors;
import b2.p;
import h2.k;
import j1.s1;
import j1.x1;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.b2;
import p008n1.b3;
import p008n1.i0;
import p008n1.j4;
import p008n1.m;
import p008n1.q4;
import p008n1.r2;
import p008n1.v4;
import p008n1.w;
import p008n1.w3;
import p008n1.y1;
import p008n1.z4;
import x2.d0;
import x2.e0;
import x3.r;
import x3.t;
import z2.g;

/* JADX INFO: renamed from: i1.yb, reason: from Kotlin metadata and case insensitive filesystem */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u008e\u0001\u0010\u0015\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aº\u0001\u0010\"\u001a\u00020\u00012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0014\u0010 \u001a\u0010\u0012\f\u0012\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f0\u001d2\u0014\u0010!\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f0\u001d2\b\b\u0002\u0010\b\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0017\u0010\u0014\u001a\u0013\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0013H\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0093\u0001\u0010%\u001a\u00020\u00012\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00172\u0006\u0010\u001c\u001a\u00020\u001b2\u0014\u0010 \u001a\u0010\u0012\f\u0012\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f0\u001d2\u0014\u0010!\u001a\u0010\u0012\f\u0012\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f0\u001d2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0003¢\u0006\u0004\b%\u0010&\u001a/\u0010(\u001a\u00020\u00182\u000e\u0010!\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u0006\u0010'\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u0018H\u0002¢\u0006\u0004\b(\u0010)\u001aG\u00101\u001a\u00020,2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u000e\u0010!\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u0006\u0010/\u001a\u00020.2\u0006\u0010'\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0018H\u0002¢\u0006\u0004\b1\u00102\u001aW\u00105\u001a\u00020,2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,2\u000e\u0010!\u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u000e\u0010 \u001a\n\u0018\u00010\u001ej\u0004\u0018\u0001`\u001f2\u0006\u00103\u001a\u00020,2\u0006\u00104\u001a\u00020,2\u0006\u00100\u001a\u00020\u0018H\u0002¢\u0006\u0004\b5\u00106\"\u0014\u0010:\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109\"\u001a\u0010>\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b;\u00105\u001a\u0004\b<\u0010=\"\u001a\u0010B\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b?\u00105\u0012\u0004\b@\u0010A\"\u001a\u0010E\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u00105\u001a\u0004\bD\u0010=\"\u001a\u0010H\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u00105\u001a\u0004\bG\u0010=\"\u0014\u0010J\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u00105\"\u001a\u0010M\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u00105\u001a\u0004\bL\u0010=\"\u0014\u0010N\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u00105\"\u0014\u0010O\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u00105\"\u0014\u0010Q\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u00105\"\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T\"\u0014\u0010W\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010T\"\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020\u00180X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010Z\"\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00180X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010Z\"\u001a\u0010_\u001a\b\u0012\u0004\u0012\u00020\u00180X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010Z\"\u001a\u0010a\u001a\b\u0012\u0004\u0012\u00020`0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010Z\"\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020`0X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010Z\"\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f\"\u0014\u0010k\u001a\u00020h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010j¨\u0006p²\u0006\f\u0010l\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010m\u001a\u00020\u00038\nX\u008a\u0084\u0002²\u0006\f\u0010o\u001a\u00020n8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "inputField", "", "expanded", "Lkotlin/Function1;", "onExpandedChange", "Landroidx/compose/ui/e;", "modifier", "Landroidx/compose/ui/graphics/x1;", "shape", "Li1/lb;", "colors", "Lx3/h;", "tonalElevation", "shadowElevation", "Landroidx/compose/foundation/layout/u3;", "windowInsets", "Landroidx/compose/foundation/layout/f0;", "Lkotlin/ExtensionFunctionType;", "content", "h", "(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/e;Landroidx/compose/ui/graphics/x1;Li1/lb;FFLandroidx/compose/foundation/layout/u3;Lkotlin/jvm/functions/Function3;Ln1/m;II)V", "La0/b;", "", "La0/o;", "animationProgress", "Ln1/y1;", "finalBackProgress", "Ln1/b2;", "Landroidx/activity/e;", "Landroidx/compose/material3/internal/BackEventCompat;", "firstBackEvent", "currentBackEvent", "i", "(La0/b;Ln1/y1;Ln1/b2;Ln1/b2;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/x1;Li1/lb;FFLandroidx/compose/foundation/layout/u3;Lkotlin/jvm/functions/Function3;Ln1/m;III)V", "surface", "p", "(La0/b;Ln1/y1;Ln1/b2;Ln1/b2;Landroidx/compose/ui/e;Landroidx/compose/foundation/layout/u3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Ln1/m;I)V", NotificationCompat.CATEGORY_PROGRESS, "D", "(Landroidx/activity/e;FF)F", "Lx3/b;", "constraints", "", "minMargin", "Lx3/t;", "layoutDirection", "predictiveBackMultiplier", "E", "(JILandroidx/activity/e;Lx3/t;FF)I", "height", "maxOffsetY", "F", "(JILandroidx/activity/e;Landroidx/activity/e;IIF)I", "Li1/nf;", "a", "Li1/nf;", "UnspecifiedTextFieldColors", "b", "getSearchBarAsTopBarPadding", "()F", "SearchBarAsTopBarPadding", "c", "getSearchBarCornerRadius$annotations", "()V", "SearchBarCornerRadius", "d", "getDockedExpandedTableMinHeight", "DockedExpandedTableMinHeight", "e", "G", "SearchBarMinWidth", "f", "SearchBarMaxWidth", "g", "H", "SearchBarVerticalPadding", "SearchBarIconOffsetX", "SearchBarPredictiveBackMinMargin", "j", "SearchBarPredictiveBackMaxOffsetY", "La0/y;", "k", "La0/y;", "AnimationEnterEasing", "l", "AnimationExitEasing", "La0/h0;", "m", "La0/h0;", "AnimationEnterFloatSpec", "n", "AnimationExitFloatSpec", "o", "AnimationPredictiveBackExitFloatSpec", "Lx3/r;", "AnimationEnterSizeSpec", "q", "AnimationExitSizeSpec", "Landroidx/compose/animation/h;", "r", "Landroidx/compose/animation/h;", "DockedEnterTransition", "Landroidx/compose/animation/j;", "s", "Landroidx/compose/animation/j;", "DockedExitTransition", "useFullScreenShape", "showContent", "", "backEvent", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 5 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 14 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 15 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 16 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,2758:1\n1282#2,6:2759\n1282#2,3:2773\n1285#2,3:2777\n1282#2,6:2780\n1282#2,6:2786\n1282#2,3:2799\n1285#2,3:2803\n1282#2,6:2806\n1282#2,3:2819\n1285#2,3:2823\n1282#2,6:2826\n1282#2,6:2832\n1282#2,6:2838\n1282#2,6:2844\n1282#2,6:2850\n1282#2,6:2856\n1282#2,6:2862\n1282#2,6:2868\n1282#2,6:2874\n1282#2,6:2881\n1282#2,6:2887\n1282#2,6:2893\n1282#2,6:2899\n1282#2,6:2905\n1282#2,6:2911\n1282#2,3:3077\n1285#2,3:3081\n1282#2,6:3084\n1282#2,6:3090\n1282#2,6:3096\n1282#2,6:3102\n1282#2,6:3109\n1282#2,6:3115\n1282#2,6:3121\n1282#2,6:3127\n1282#2,6:3245\n1#3:2765\n607#4:2766\n604#4,6:2767\n607#4:2792\n604#4,6:2793\n607#4:2812\n604#4,6:2813\n607#4:3070\n604#4,6:3071\n605#5:2776\n605#5:2802\n605#5:2822\n605#5:3080\n75#6:2880\n75#6:3108\n79#7,6:2917\n86#7,3:2932\n89#7,2:2941\n79#7,6:2954\n86#7,3:2969\n89#7,2:2978\n93#7:2983\n79#7,6:2995\n86#7,3:3010\n89#7,2:3019\n93#7:3024\n79#7,6:3036\n86#7,3:3051\n89#7,2:3060\n93#7:3065\n93#7:3069\n79#7,6:3133\n86#7,3:3148\n89#7,2:3157\n79#7,6:3170\n86#7,3:3185\n89#7,2:3194\n93#7:3199\n79#7,6:3211\n86#7,3:3226\n89#7,2:3235\n93#7:3240\n93#7:3244\n347#8,9:2923\n356#8:2943\n347#8,9:2960\n356#8,3:2980\n347#8,9:3001\n356#8,3:3021\n347#8,9:3042\n356#8,3:3062\n357#8,2:3067\n347#8,9:3139\n356#8:3159\n347#8,9:3176\n356#8,3:3196\n347#8,9:3217\n356#8,3:3237\n357#8,2:3242\n4206#9,6:2935\n4206#9,6:2972\n4206#9,6:3013\n4206#9,6:3054\n4206#9,6:3151\n4206#9,6:3188\n4206#9,6:3229\n70#10:2944\n67#10,9:2945\n77#10:2984\n70#10:2985\n67#10,9:2986\n77#10:3025\n70#10:3026\n67#10,9:3027\n77#10:3066\n70#10:3160\n67#10,9:3161\n77#10:3200\n87#11:3201\n84#11,9:3202\n94#11:3241\n85#12:3251\n85#12:3257\n85#12:3258\n66#13:3252\n66#13:3259\n60#13:3265\n33#14:3253\n33#14:3260\n53#15,3:3254\n53#15,3:3261\n113#16:3264\n113#16:3266\n113#16:3267\n113#16:3268\n113#16:3269\n113#16:3270\n113#16:3271\n113#16:3272\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt\n*L\n235#1:2759,6\n357#1:2773,3\n357#1:2777,3\n360#1:2780,6\n440#1:2786,6\n451#1:2799,3\n451#1:2803,3\n455#1:2806,6\n546#1:2819,3\n546#1:2823,3\n547#1:2826,6\n548#1:2832,6\n549#1:2838,6\n550#1:2844,6\n552#1:2850,6\n568#1:2856,6\n569#1:2862,6\n687#1:2868,6\n830#1:2874,6\n2099#1:2881,6\n2103#1:2887,6\n2130#1:2893,6\n2172#1:2899,6\n2177#1:2905,6\n2192#1:2911,6\n2325#1:3077,3\n2325#1:3081,3\n2326#1:3084,6\n2400#1:3090,6\n2402#1:3096,6\n2411#1:3102,6\n2423#1:3109,6\n2448#1:3115,6\n2454#1:3121,6\n2485#1:3127,6\n2594#1:3245,6\n357#1:2766\n357#1:2767,6\n451#1:2792\n451#1:2793,6\n546#1:2812\n546#1:2813,6\n2325#1:3070\n2325#1:3071,6\n357#1:2776\n451#1:2802\n546#1:2822\n2325#1:3080\n2095#1:2880\n2420#1:3108\n2173#1:2917,6\n2173#1:2932,3\n2173#1:2941,2\n2182#1:2954,6\n2182#1:2969,3\n2182#1:2978,2\n2182#1:2983\n2183#1:2995,6\n2183#1:3010,3\n2183#1:3019,2\n2183#1:3024\n2187#1:3036,6\n2187#1:3051,3\n2187#1:3060,2\n2187#1:3065\n2173#1:3069\n2451#1:3133,6\n2451#1:3148,3\n2451#1:3157,2\n2459#1:3170,6\n2459#1:3185,3\n2459#1:3194,2\n2459#1:3199\n2478#1:3211,6\n2478#1:3226,3\n2478#1:3235,2\n2478#1:3240\n2451#1:3244\n2173#1:2923,9\n2173#1:2943\n2182#1:2960,9\n2182#1:2980,3\n2183#1:3001,9\n2183#1:3021,3\n2187#1:3042,9\n2187#1:3062,3\n2173#1:3067,2\n2451#1:3139,9\n2451#1:3159\n2459#1:3176,9\n2459#1:3196,3\n2478#1:3217,9\n2478#1:3237,3\n2451#1:3242,2\n2173#1:2935,6\n2182#1:2972,6\n2183#1:3013,6\n2187#1:3054,6\n2451#1:3151,6\n2459#1:3188,6\n2478#1:3229,6\n2182#1:2944\n2182#1:2945,9\n2182#1:2984\n2183#1:2985\n2183#1:2986,9\n2183#1:3025\n2187#1:3026\n2187#1:3027,9\n2187#1:3066\n2459#1:3160\n2459#1:3161,9\n2459#1:3200\n2478#1:3201\n2478#1:3202,9\n2478#1:3241\n2099#1:3251\n2130#1:3257\n2400#1:3258\n2110#1:3252\n2431#1:3259\n2709#1:3265\n2112#1:3253\n2436#1:3260\n2112#1:3254,3\n2436#1:3261,3\n2708#1:3264\n2710#1:3266\n2712#1:3267\n2713#1:3268\n2714#1:3269\n2716#1:3270\n2718#1:3271\n2720#1:3272\n*E\n"})
public final class C0312yb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final nf f15760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f15761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f15762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f15763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f15764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f15765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f15766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f15767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f15768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f15769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private static final CubicBezierEasing f15770k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private static final CubicBezierEasing f15771l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private static final h0<Float> f15772m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private static final h0<Float> f15773n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private static final h0<Float> f15774o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private static final h0<r> f15775p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private static final h0<r> f15776q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private static final h f15777r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private static final j f15778s;

    /* JADX INFO: renamed from: i1.yb$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$3$1", f = "SearchBar.kt", i = {}, l = {559}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15779o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ b<Float, o> f15780p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f15781q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ y1 f15782r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ b2<BackEventCompat> f15783s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ b2<BackEventCompat> f15784t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(b<Float, o> bVar, boolean z5, y1 y1Var, b2<BackEventCompat> b2Var, b2<BackEventCompat> b2Var2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15780p = bVar;
            this.f15781q = z5;
            this.f15782r = y1Var;
            this.f15783s = b2Var;
            this.f15784t = b2Var2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15780p, this.f15781q, this.f15782r, this.f15783s, this.f15784t, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0081  */
        public final Object invokeSuspend(Object obj) {
            h0 h0Var;
            a aVar;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15779o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.f15780p.n().floatValue() <= 0.0f || this.f15780p.n().floatValue() >= 1.0f) {
                    h0Var = this.f15781q ? C0312yb.f15772m : C0312yb.f15773n;
                } else {
                    h0Var = C0312yb.f15774o;
                }
                h0 h0Var2 = h0Var;
                float f6 = this.f15781q ? 1.0f : 0.0f;
                if (this.f15780p.n().floatValue() != f6) {
                    b<Float, o> bVar = this.f15780p;
                    Float fBoxFloat = Boxing.boxFloat(f6);
                    this.f15779o = 1;
                    aVar = this;
                    if (b.g(bVar, fBoxFloat, h0Var2, null, null, aVar, 12, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (!aVar.f15781q) {
                    aVar.f15782r.n(Float.NaN);
                    aVar.f15783s.setValue(null);
                    aVar.f15784t.setValue(null);
                }
                return Unit.INSTANCE;
            }
            if (i6 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            aVar = this;
            if (!aVar.f15781q) {
                aVar.f15782r.n(Float.NaN);
                aVar.f15783s.setValue(null);
                aVar.f15784t.setValue(null);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: i1.yb$b, reason: from Kotlin metadata */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0003\u001a\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lzm0/i;", "Landroidx/activity/e;", "Landroidx/compose/material3/internal/BackEventCompat;", NotificationCompat.CATEGORY_PROGRESS, "", "<anonymous>", "(Lzm0/i;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1", f = "SearchBar.kt", i = {}, l = {570}, m = "invokeSuspend", n = {}, s = {})
    static final class i extends SuspendLambda implements Function2<zm0.i<? extends BackEventCompat>, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15785o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        /* synthetic */ Object f15786p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ t1 f15787q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        final /* synthetic */ y1 f15788r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        final /* synthetic */ b<Float, o> f15789s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        final /* synthetic */ Function1<Boolean, Unit> f15790t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        final /* synthetic */ p0 f15791u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        final /* synthetic */ b2<BackEventCompat> f15792v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        final /* synthetic */ b2<BackEventCompat> f15793w;

        /* JADX INFO: renamed from: i1.yb$b$a */
        @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 0, 0}, xi = 48)
        @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1$1", f = "SearchBar.kt", i = {}, l = {573}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            int f15794o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            final /* synthetic */ y1 f15795p;

            /* JADX INFO: renamed from: q, reason: collision with root package name */
            final /* synthetic */ zm0.i<BackEventCompat> f15796q;

            /* JADX INFO: renamed from: r, reason: collision with root package name */
            final /* synthetic */ a0.b<Float, o> f15797r;

            /* JADX INFO: renamed from: s, reason: collision with root package name */
            final /* synthetic */ Function1<Boolean, Unit> f15798s;

            /* JADX INFO: renamed from: t, reason: collision with root package name */
            final /* synthetic */ p0 f15799t;

            /* JADX INFO: renamed from: u, reason: collision with root package name */
            final /* synthetic */ b2<BackEventCompat> f15800u;

            /* JADX INFO: renamed from: v, reason: collision with root package name */
            final /* synthetic */ b2<BackEventCompat> f15801v;

            /* JADX INFO: renamed from: i1.yb$b$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
            static final class C0193a<T> implements zm0.j {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ b2<BackEventCompat> f15802a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ b2<BackEventCompat> f15803b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ a0.b<Float, o> f15804c;

                C0193a(b2<BackEventCompat> b2Var, b2<BackEventCompat> b2Var2, a0.b<Float, o> bVar) {
                    this.f15802a = b2Var;
                    this.f15803b = b2Var2;
                    this.f15804c = bVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(BackEventCompat backEventCompat, Continuation<? super Unit> continuation) {
                    if (this.f15802a.getValue() == null) {
                        this.f15802a.setValue(backEventCompat);
                    }
                    this.f15803b.setValue(backEventCompat);
                    Object objU = this.f15804c.u(Boxing.boxFloat(1 - x1.f16836a.a(backEventCompat.getProgress())), continuation);
                    return objU == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objU : Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: i1.yb$b$a$b */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
            @DebugMetadata(c = "androidx.compose.material3.SearchBarKt$SearchBar$4$1$1$2", f = "SearchBar.kt", i = {}, l = {585}, m = "invokeSuspend", n = {}, s = {})
            static final class b extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: o, reason: collision with root package name */
                int f15805o;

                /* JADX INFO: renamed from: p, reason: collision with root package name */
                final /* synthetic */ a0.b<Float, o> f15806p;

                /* JADX INFO: renamed from: q, reason: collision with root package name */
                final /* synthetic */ y1 f15807q;

                /* JADX INFO: renamed from: r, reason: collision with root package name */
                final /* synthetic */ b2<BackEventCompat> f15808r;

                /* JADX INFO: renamed from: s, reason: collision with root package name */
                final /* synthetic */ b2<BackEventCompat> f15809s;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(a0.b<Float, o> bVar, y1 y1Var, b2<BackEventCompat> b2Var, b2<BackEventCompat> b2Var2, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f15806p = bVar;
                    this.f15807q = y1Var;
                    this.f15808r = b2Var;
                    this.f15809s = b2Var2;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f15806p, this.f15807q, this.f15808r, this.f15809s, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    b bVar;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i6 = this.f15805o;
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        a0.b<Float, o> bVar2 = this.f15806p;
                        Float fBoxFloat = Boxing.boxFloat(1.0f);
                        h0 h0Var = C0312yb.f15774o;
                        this.f15805o = 1;
                        bVar = this;
                        if (a0.b.g(bVar2, fBoxFloat, h0Var, null, null, bVar, 12, null) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        bVar = this;
                    }
                    bVar.f15807q.n(Float.NaN);
                    bVar.f15808r.setValue(null);
                    bVar.f15809s.setValue(null);
                    return Unit.INSTANCE;
                }

                public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(y1 y1Var, zm0.i<BackEventCompat> iVar, a0.b<Float, o> bVar, Function1<? super Boolean, Unit> function1, p0 p0Var, b2<BackEventCompat> b2Var, b2<BackEventCompat> b2Var2, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f15795p = y1Var;
                this.f15796q = iVar;
                this.f15797r = bVar;
                this.f15798s = function1;
                this.f15799t = p0Var;
                this.f15800u = b2Var;
                this.f15801v = b2Var2;
            }

            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f15795p, this.f15796q, this.f15797r, this.f15798s, this.f15799t, this.f15800u, this.f15801v, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i6 = this.f15794o;
                try {
                    if (i6 == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.f15795p.n(Float.NaN);
                        zm0.i<BackEventCompat> iVar = this.f15796q;
                        C0193a c0193a = new C0193a(this.f15800u, this.f15801v, this.f15797r);
                        this.f15794o = 1;
                        if (iVar.collect(c0193a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i6 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    this.f15795p.n(this.f15797r.n().floatValue());
                    this.f15798s.invoke(Boxing.boxBoolean(false));
                } catch (CancellationException unused) {
                    kotlinx.coroutines.i.d(this.f15799t, (CoroutineContext) null, (r0) null, new b(this.f15797r, this.f15795p, this.f15800u, this.f15801v, null), 3, (Object) null);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(Continuation<? super Unit> continuation) {
                return create(continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        i(t1 t1Var, y1 y1Var, b<Float, o> bVar, Function1<? super Boolean, Unit> function1, p0 p0Var, b2<BackEventCompat> b2Var, b2<BackEventCompat> b2Var2, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f15787q = t1Var;
            this.f15788r = y1Var;
            this.f15789s = bVar;
            this.f15790t = function1;
            this.f15791u = p0Var;
            this.f15792v = b2Var;
            this.f15793w = b2Var2;
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(zm0.i<BackEventCompat> iVar, Continuation<? super Unit> continuation) {
            return create(iVar, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = new i(this.f15787q, this.f15788r, this.f15789s, this.f15790t, this.f15791u, this.f15792v, this.f15793w, continuation);
            iVar.f15786p = obj;
            return iVar;
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15785o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                zm0.i iVar = (zm0.i) this.f15786p;
                t1 t1Var = this.f15787q;
                a aVar = new a(this.f15788r, iVar, this.f15789s, this.f15790t, this.f15791u, this.f15792v, this.f15793w, null);
                this.f15785o = 1;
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

    /* JADX INFO: renamed from: i1.yb$c */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class c implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.x1 f15810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ lb f15811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f15812c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f15813d;

        c(androidx.compose.ui.graphics.x1 x1Var, lb lbVar, float f6, float f7) {
            this.f15810a = x1Var;
            this.f15811b = lbVar;
            this.f15812c = f6;
            this.f15813d = f7;
        }

        public final void a(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(-1304392981, i6, -1, "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:2119)");
            }
            gf.c(null, this.f15810a, this.f15811b.getContainerColor(), h2.g(this.f15811b.getContainerColor(), mVar, 0), this.f15812c, this.f15813d, null, m2.f14193a.a(), mVar, 12582912, 65);
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: i1.yb$d */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarImpl$wrappedContent$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,2758:1\n1282#2,6:2759\n87#3:2765\n84#3,9:2766\n94#3:2805\n79#4,6:2775\n86#4,3:2790\n89#4,2:2799\n93#4:2804\n347#5,9:2781\n356#5,3:2801\n4206#6,6:2793\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarImpl$wrappedContent$1\n*L\n2136#1:2759,6\n2136#1:2765\n2136#1:2766,9\n2136#1:2805\n2136#1:2775,6\n2136#1:2790,3\n2136#1:2799,2\n2136#1:2804\n2136#1:2781,9\n2136#1:2801,3\n2136#1:2793,6\n*E\n"})
    static final class d implements Function2<m, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b<Float, o> f15814a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ lb f15815b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function3<f0, m, Integer, Unit> f15816c;

        /* JADX WARN: Multi-variable type inference failed */
        d(b<Float, o> bVar, lb lbVar, Function3<? super f0, ? super m, ? super Integer, Unit> function3) {
            this.f15814a = bVar;
            this.f15815b = lbVar;
            this.f15816c = function3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(b bVar, x0 x0Var) {
            x0Var.c(((Number) bVar.n()).floatValue());
            return Unit.INSTANCE;
        }

        public final void b(m mVar, int i6) {
            if (!mVar.e((i6 & 3) != 2, i6 & 1)) {
                mVar.n();
                return;
            }
            if (w.P()) {
                w.Y(1831594093, i6, -1, "androidx.compose.material3.SearchBarImpl.<anonymous> (SearchBar.kt:2135)");
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            boolean zP = mVar.P(this.f15814a);
            final b<Float, o> bVar = this.f15814a;
            Object objN = mVar.N();
            if (zP || objN == m.INSTANCE.a()) {
                objN = new Function1() { // from class: i1.zb
                    public final Object invoke(Object obj) {
                        return C0312yb.d.c(bVar, (x0) obj);
                    }
                };
                mVar.G(objN);
            }
            androidx.compose.ui.e eVarA = w0.a(companion, (Function1) objN);
            lb lbVar = this.f15815b;
            Function3<f0, m, Integer, Unit> function3 = this.f15816c;
            d0 d0VarA = c0.a(androidx.compose.foundation.layout.j.f3637a.k(), b2.e.INSTANCE.k(), mVar, 0);
            int iA = p008n1.h.a(mVar, 0);
            i0 i0VarF = mVar.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVar, eVarA);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
            if (mVar.B() == null) {
                p008n1.h.d();
            }
            mVar.k();
            if (mVar.getInserting()) {
                mVar.T(function0A);
            } else {
                mVar.g();
            }
            m mVarA = z4.a(mVar);
            z4.b(mVarA, d0VarA, companion2.e());
            z4.b(mVarA, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA.getInserting() || !Intrinsics.areEqual(mVarA.N(), Integer.valueOf(iA))) {
                mVarA.G(Integer.valueOf(iA));
                mVarA.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA, eVarE, companion2.f());
            g0 g0Var = g0.f3571a;
            f6.c(null, 0.0f, lbVar.getDividerColor(), mVar, 0, 3);
            function3.invoke(g0Var, mVar, 6);
            mVar.i();
            if (w.P()) {
                w.X();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((m) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: i1.yb$e */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSearchBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarLayout$2$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,2758:1\n563#2,2:2759\n34#2,6:2761\n565#2:2767\n563#2,2:2768\n34#2,6:2770\n565#2:2776\n117#2,2:2777\n34#2,6:2779\n119#2:2785\n*S KotlinDebug\n*F\n+ 1 SearchBar.kt\nandroidx/compose/material3/SearchBarKt$SearchBarLayout$2$1\n*L\n2195#1:2759,2\n2195#1:2761,6\n2195#1:2767\n2196#1:2768,2\n2196#1:2770,6\n2196#1:2776\n2197#1:2777,2\n2197#1:2779,6\n2197#1:2785\n*E\n"})
    static final class e implements d0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b<Float, o> f15817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ s1 f15818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b2<BackEventCompat> f15819c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ y1 f15820d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ b2<BackEventCompat> f15821e;

        e(b<Float, o> bVar, s1 s1Var, b2<BackEventCompat> b2Var, y1 y1Var, b2<BackEventCompat> b2Var2) {
            this.f15817a = bVar;
            this.f15818b = s1Var;
            this.f15819c = b2Var;
            this.f15820d = y1Var;
            this.f15821e = b2Var2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit b(androidx.compose.ui.layout.m mVar, long j6, b2 b2Var, float f6, float f7, b2 b2Var2, int i6, v vVar, int i7, v vVar2, int i8, v vVar3, int i9, v.a aVar) {
            int iR1 = mVar.r1(C0312yb.f15768i);
            int iE = C0312yb.E(j6, iR1, (BackEventCompat) b2Var.getValue(), mVar.getLayoutDirection(), f6, f7);
            int iF = C0312yb.F(j6, iR1, (BackEventCompat) b2Var.getValue(), (BackEventCompat) b2Var2.getValue(), i6, mVar.r1(C0312yb.f15769j), f7);
            v.a.Q(aVar, vVar, iE, iF + i7, 0.0f, 4, null);
            int i10 = iF + i8;
            v.a.Q(aVar, vVar2, iE, i10, 0.0f, 4, null);
            if (vVar3 != null) {
                v.a.Q(aVar, vVar3, iE, i10 + vVar2.getHeight() + i9, 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // x2.d0
        public final e0 c(final androidx.compose.ui.layout.m mVar, List<? extends x2.c0> list, final long j6) throws KotlinNothingValueException {
            x2.c0 c0Var;
            final v vVarU0;
            int i6;
            int iK;
            final float fFloatValue = this.f15817a.n().floatValue();
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                x2.c0 c0Var2 = list.get(i7);
                if (Intrinsics.areEqual(androidx.compose.ui.layout.i.a(c0Var2), "InputField")) {
                    List<? extends x2.c0> list2 = list;
                    int size2 = list2.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        x2.c0 c0Var3 = list.get(i8);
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
                            x2.c0 c0Var4 = c0Var;
                            final int iA = this.f15818b.a(mVar) + mVar.r1(C0312yb.H());
                            int iR1 = mVar.r1(C0312yb.H());
                            int iG = x3.c.g(j6, c0Var2.t0(x3.b.k(j6)));
                            int iF = x3.c.f(j6, c0Var2.m0(x3.b.l(j6)));
                            int iRoundToInt = MathKt.roundToInt(x3.b.l(j6) * 0.9f);
                            int iRoundToInt2 = MathKt.roundToInt(x3.b.k(j6) * 0.9f);
                            final float fD = C0312yb.D(this.f15819c.getValue(), fFloatValue, this.f15820d.a());
                            int iC = z3.c.c(iG, iRoundToInt, fD);
                            int i10 = iA + iF;
                            int iC2 = z3.c.c(i10, iRoundToInt2, fD);
                            int iL = x3.b.l(j6);
                            int iK2 = x3.b.k(j6);
                            int iC3 = z3.c.c(iC, iL, fFloatValue);
                            final int iC4 = z3.c.c(iC2, iK2, fFloatValue);
                            final int iC5 = z3.c.c(iA, 0, fFloatValue);
                            final int iC6 = z3.c.c(0, iR1, fFloatValue);
                            final v vVarU1 = c0Var2.u0(x3.c.a(iC3, iL, iF, iF));
                            int width = vVarU1.getWidth();
                            final v vVarU2 = c0Var3.u0(x3.b.INSTANCE.c(width, iC4 - iC5));
                            if (c0Var4 != null) {
                                if (x3.b.g(j6)) {
                                    i6 = 0;
                                    iK = RangesKt.coerceAtLeast(x3.b.k(j6) - (i10 + iR1), 0);
                                } else {
                                    i6 = 0;
                                    iK = x3.b.k(j6);
                                }
                                vVarU0 = c0Var4.u0(x3.c.a(width, width, i6, iK));
                            } else {
                                vVarU0 = null;
                            }
                            final b2<BackEventCompat> b2Var = this.f15819c;
                            final b2<BackEventCompat> b2Var2 = this.f15821e;
                            return androidx.compose.ui.layout.m.s1(mVar, width, iC4, null, new Function1() { // from class: i1.ac
                                public final Object invoke(Object obj) {
                                    return C0312yb.e.b(mVar, j6, b2Var, fFloatValue, fD, b2Var2, iC4, vVarU2, iC5, vVarU1, iA, vVarU0, iC6, (v.a) obj);
                                }
                            }, 4, null);
                        }
                        i8++;
                        mVar = mVar;
                        j6 = j6;
                    }
                    z3.b.f("Collection contains no element matching the predicate.");
                    throw new KotlinNothingValueException();
                }
            }
            z3.b.f("Collection contains no element matching the predicate.");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: i1.yb$f */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements l0, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f15822a;

        f(Function0 function0) {
            this.f15822a = function0;
        }

        @Override // androidx.compose.ui.graphics.l0
        public final /* synthetic */ long a() {
            return ((androidx.compose.ui.graphics.i0) this.f15822a.invoke()).getValue();
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof l0) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.f15822a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    static {
        androidx.compose.ui.graphics.i0.Companion companion = androidx.compose.ui.graphics.i0.INSTANCE;
        f15760a = new nf(companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), new SelectionColors(companion.j(), companion.j(), null), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), companion.j(), null);
        float f6 = 8;
        f15761b = x3.h.h(f6);
        f15762c = x3.h.h(qb.f14620a.l() / 2);
        f15763d = x3.h.h(240);
        f15764e = x3.h.h(360);
        f15765f = x3.h.h(720);
        f15766g = x3.h.h(f6);
        f15767h = x3.h.h(4);
        f15768i = x3.h.h(f6);
        f15769j = x3.h.h(24);
        CubicBezierEasing cubicBezierEasingB = m1.c0.f18208a.b();
        f15770k = cubicBezierEasingB;
        CubicBezierEasing cubicBezierEasing = new CubicBezierEasing(0.0f, 1.0f, 0.0f, 1.0f);
        f15771l = cubicBezierEasing;
        v2 v2VarK = l.k(600, 100, cubicBezierEasingB);
        f15772m = v2VarK;
        v2 v2VarK2 = l.k(350, 100, cubicBezierEasing);
        f15773n = v2VarK2;
        f15774o = l.l(350, 0, cubicBezierEasing, 2, null);
        v2 v2VarK3 = l.k(600, 100, cubicBezierEasingB);
        f15775p = v2VarK3;
        v2 v2VarK4 = l.k(350, 100, cubicBezierEasing);
        f15776q = v2VarK4;
        f15777r = androidx.compose.animation.f.o(v2VarK, 0.0f, 2, null).c(androidx.compose.animation.f.m(v2VarK3, null, false, null, 14, null));
        f15778s = androidx.compose.animation.f.q(v2VarK2, 0.0f, 2, null).c(androidx.compose.animation.f.y(v2VarK4, null, false, null, 14, null));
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
        return MathKt.roundToInt(((x3.b.l(j6) * 0.05f) - i6) * (1 - f6) * f7 * (backEventCompat.getSwipeEdge() == 0 ? 1 : -1) * (tVar == t.Ltr ? 1 : -1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int F(long j6, int i6, BackEventCompat backEventCompat, BackEventCompat backEventCompat2, int i7, int i8, float f6) {
        if (backEventCompat2 == null || backEventCompat == null || f6 == 0.0f) {
            return 0;
        }
        int iMin = Math.min(Math.max(0, ((x3.b.k(j6) - i7) / 2) - i6), i8);
        float touchY = backEventCompat.getTouchY() - backEventCompat2.getTouchY();
        return MathKt.roundToInt(z3.c.c(0, iMin, Math.abs(touchY) / x3.b.k(j6)) * f6 * Math.signum(touchY));
    }

    public static final float G() {
        return f15764e;
    }

    public static final float H() {
        return f15766g;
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
    public static final void h(@NotNull final Function2<? super m, ? super Integer, Unit> function2, boolean z5, @NotNull final Function1<? super Boolean, Unit> function1, @Nullable androidx.compose.ui.e eVar, @Nullable androidx.compose.ui.graphics.x1 x1Var, @Nullable lb lbVar, float f6, float f7, @Nullable u3 u3Var, @NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7) {
        int i8;
        Function1<? super Boolean, Unit> function4;
        androidx.compose.ui.e eVar2;
        androidx.compose.ui.graphics.x1 x1Var2;
        lb lbVarJ;
        int i9;
        float f8;
        int i10;
        int i11;
        int i12;
        u3 u3VarP;
        int i13;
        boolean z6;
        final boolean z7;
        m mVar2;
        final float f9;
        final float f10;
        final u3 u3Var2;
        final androidx.compose.ui.e eVar3;
        final androidx.compose.ui.graphics.x1 x1Var3;
        final lb lbVar2;
        w3 w3VarC;
        androidx.compose.ui.graphics.x1 x1VarM;
        m mVar3;
        float fO;
        float fN;
        float f11;
        u3 u3Var3;
        float f12;
        lb lbVar3;
        androidx.compose.ui.graphics.x1 x1Var4;
        int i14;
        Object objN;
        m.Companion companion;
        p0 p0Var;
        Object objN2;
        b bVar;
        Object objN3;
        y1 y1Var;
        Object objN4;
        int i15;
        b2 b2Var;
        Object objN5;
        b2 b2Var2;
        Boolean boolValueOf;
        boolean z8;
        boolean z9;
        Object objN6;
        Boolean bool;
        y1 y1Var2;
        Object objN7;
        t1 t1Var;
        boolean z10;
        boolean zP;
        Object objN8;
        b bVar2;
        int i16;
        m mVar4;
        y1 y1Var3;
        float f13;
        m mVarA = mVar.A(1451547856);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(function2) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i7 & 2) != 0) {
            i8 |= 48;
        } else if ((i6 & 48) == 0) {
            i8 |= mVarA.t(z5) ? 32 : 16;
        }
        if ((i7 & 4) != 0) {
            i8 |= 384;
            function4 = function1;
        } else {
            function4 = function1;
            if ((i6 & 384) == 0) {
                i8 |= mVarA.P(function4) ? 256 : 128;
            }
        }
        int i17 = i7 & 8;
        if (i17 == 0) {
            if ((i6 & 3072) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 2048 : 1024;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    x1Var2 = x1Var;
                    int i18 = mVarA.changed(x1Var2) ? 16384 : 8192;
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
                    lbVarJ = lbVar;
                    int i19 = mVarA.changed(lbVarJ) ? 131072 : 65536;
                    i8 |= i19;
                } else {
                    lbVarJ = lbVar;
                }
                i8 |= i19;
            } else {
                lbVarJ = lbVar;
            }
            i9 = i7 & 64;
            if (i9 != 0) {
                if ((1572864 & i6) == 0) {
                    f8 = f6;
                    if (mVarA.u(f8)) {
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
                    if (mVarA.u(f7)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i8 |= i12;
                }
                if ((i6 & 100663296) == 0) {
                    if ((i7 & 256) == 0) {
                        u3VarP = u3Var;
                        int i20 = mVarA.changed(u3VarP) ? 67108864 : 33554432;
                        i8 |= i20;
                    } else {
                        u3VarP = u3Var;
                    }
                    i8 |= i20;
                } else {
                    u3VarP = u3Var;
                }
                if ((i7 & 512) != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.P(function3)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 306783379) != 306783378) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (mVarA.e(z6, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i17 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 16) != 0) {
                                x1VarM = qb.f14620a.m(mVarA, 6);
                                i8 &= -57345;
                            } else {
                                x1VarM = x1Var2;
                            }
                            if ((i7 & 32) != 0) {
                                mVar3 = mVarA;
                                i8 &= -458753;
                                lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            } else {
                                mVar3 = mVarA;
                            }
                            if (i9 != 0) {
                                fO = qb.f14620a.o();
                            } else {
                                fO = f6;
                            }
                            if (i11 != 0) {
                                fN = qb.f14620a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i7 & 256) != 0) {
                                u3VarP = qb.f14620a.p(mVar3, 6);
                                i8 &= -234881025;
                            }
                            f11 = fO;
                            u3Var3 = u3VarP;
                            f12 = fN;
                            lbVar3 = lbVarJ;
                            x1Var4 = x1VarM;
                            i14 = i8;
                        } else {
                            mVarA.n();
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
                            u3Var3 = u3VarP;
                            x1Var4 = x1Var2;
                            lbVar3 = lbVarJ;
                            f11 = f8;
                            mVar3 = mVarA;
                            i14 = i8;
                        }
                        mVar3.H();
                        if (w.P()) {
                            w.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                        }
                        objN = mVar3.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                            mVar3.G(objN);
                        }
                        p0Var = (p0) objN;
                        objN2 = mVar3.N();
                        if (objN2 == companion.a()) {
                            if (z5) {
                                f13 = 1.0f;
                            } else {
                                f13 = 0.0f;
                            }
                            objN2 = a0.c.b(f13, 0.0f, 2, null);
                            mVar3.G(objN2);
                        }
                        bVar = (b) objN2;
                        objN3 = mVar3.N();
                        if (objN3 == companion.a()) {
                            objN3 = r2.a(Float.NaN);
                            mVar3.G(objN3);
                        }
                        y1Var = (y1) objN3;
                        objN4 = mVar3.N();
                        if (objN4 == companion.a()) {
                            i15 = 2;
                            objN4 = q4.d(null, null, 2, null);
                            mVar3.G(objN4);
                        } else {
                            i15 = 2;
                        }
                        b2Var = (b2) objN4;
                        objN5 = mVar3.N();
                        if (objN5 == companion.a()) {
                            objN5 = q4.d(null, null, i15, null);
                            mVar3.G(objN5);
                        }
                        b2Var2 = (b2) objN5;
                        boolValueOf = Boolean.valueOf(z5);
                        boolean zP2 = mVar3.P(bVar);
                        if ((i14 & 112) == 32) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        z9 = zP2 | z8;
                        objN6 = mVar3.N();
                        if (!z9 || objN6 == companion.a()) {
                            bool = boolValueOf;
                            y1Var2 = y1Var;
                            z7 = z5;
                            a aVar = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                            mVar3.G(aVar);
                            objN6 = aVar;
                        } else {
                            y1Var2 = y1Var;
                            z7 = z5;
                            bool = boolValueOf;
                        }
                        int i21 = (i14 >> 3) & 14;
                        p008n1.Function0.g(bool, (Function2) objN6, mVar3, i21);
                        objN7 = mVar3.N();
                        if (objN7 == companion.a()) {
                            objN7 = new t1();
                            mVar3.G(objN7);
                        }
                        t1Var = (t1) objN7;
                        boolean zP3 = mVar3.P(bVar);
                        if ((i14 & 896) == 256) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        zP = zP3 | z10 | mVar3.P(p0Var);
                        objN8 = mVar3.N();
                        if (!zP || objN8 == companion.a()) {
                            bVar2 = bVar;
                            y1 y1Var4 = y1Var2;
                            i16 = i14;
                            mVar4 = mVar3;
                            i iVar = new i(t1Var, y1Var4, bVar2, function4, p0Var, b2Var, b2Var2, null);
                            y1Var3 = y1Var4;
                            mVar4.G(iVar);
                            objN8 = iVar;
                        } else {
                            int i22 = i14;
                            y1Var3 = y1Var2;
                            i16 = i22;
                            bVar2 = bVar;
                            mVar4 = mVar3;
                        }
                        j1.d0.e(z7, (Function2) objN8, mVar4, i21, 0);
                        int i23 = i16 << 6;
                        lb lbVar4 = lbVar3;
                        float f14 = f12;
                        mVar2 = mVar4;
                        androidx.compose.ui.e eVar4 = eVar2;
                        float f15 = f11;
                        androidx.compose.ui.graphics.x1 x1Var5 = x1Var4;
                        i(bVar2, y1Var3, b2Var, b2Var2, eVar4, function2, x1Var5, lbVar4, f15, f14, u3Var3, function3, mVar2, b.f29o | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i23) | (29360128 & i23) | (234881024 & i23) | (i23 & 1879048192), (i16 >> 24) & 126, 0);
                        if (w.P()) {
                            w.X();
                        }
                        eVar3 = eVar4;
                        x1Var3 = x1Var5;
                        lbVar2 = lbVar4;
                        f9 = f15;
                        f10 = f14;
                        u3Var2 = u3Var3;
                    } else {
                        z7 = z5;
                        mVar2 = mVarA;
                        mVar2.n();
                        f9 = f6;
                        f10 = f7;
                        u3Var2 = u3VarP;
                        eVar3 = eVar2;
                        x1Var3 = x1Var2;
                        lbVar2 = lbVarJ;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.rb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0312yb.s(function2, z7, function1, eVar3, x1Var3, lbVar2, f9, f10, u3Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 805306368;
                if ((i8 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = qb.f14620a.m(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            mVar3 = mVarA;
                            i8 &= -458753;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        } else {
                            mVar3 = mVarA;
                        }
                        if (i9 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            u3VarP = qb.f14620a.p(mVar3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        u3Var3 = u3VarP;
                        f12 = fN;
                        lbVar3 = lbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    } else {
                        if (i17 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = qb.f14620a.m(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            mVar3 = mVarA;
                            i8 &= -458753;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        } else {
                            mVar3 = mVarA;
                        }
                        if (i9 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            u3VarP = qb.f14620a.p(mVar3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        u3Var3 = u3VarP;
                        f12 = fN;
                        lbVar3 = lbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    }
                    mVar3.H();
                    if (w.P()) {
                        w.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                    }
                    objN = mVar3.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                        mVar3.G(objN);
                    }
                    p0Var = (p0) objN;
                    objN2 = mVar3.N();
                    if (objN2 == companion.a()) {
                        if (z5) {
                            f13 = 1.0f;
                        } else {
                            f13 = 0.0f;
                        }
                        objN2 = a0.c.b(f13, 0.0f, 2, null);
                        mVar3.G(objN2);
                    }
                    bVar = (b) objN2;
                    objN3 = mVar3.N();
                    if (objN3 == companion.a()) {
                        objN3 = r2.a(Float.NaN);
                        mVar3.G(objN3);
                    }
                    y1Var = (y1) objN3;
                    objN4 = mVar3.N();
                    if (objN4 == companion.a()) {
                        i15 = 2;
                        objN4 = q4.d(null, null, 2, null);
                        mVar3.G(objN4);
                    } else {
                        i15 = 2;
                    }
                    b2Var = (b2) objN4;
                    objN5 = mVar3.N();
                    if (objN5 == companion.a()) {
                        objN5 = q4.d(null, null, i15, null);
                        mVar3.G(objN5);
                    }
                    b2Var2 = (b2) objN5;
                    boolValueOf = Boolean.valueOf(z5);
                    boolean zP4 = mVar3.P(bVar);
                    if ((i14 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zP4 | z8;
                    objN6 = mVar3.N();
                    if (z9) {
                        bool = boolValueOf;
                        y1Var2 = y1Var;
                        z7 = z5;
                        a aVar2 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                        mVar3.G(aVar2);
                        objN6 = aVar2;
                    } else {
                        bool = boolValueOf;
                        y1Var2 = y1Var;
                        z7 = z5;
                        a aVar3 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                        mVar3.G(aVar3);
                        objN6 = aVar3;
                    }
                    int i24 = (i14 >> 3) & 14;
                    p008n1.Function0.g(bool, (Function2) objN6, mVar3, i24);
                    objN7 = mVar3.N();
                    if (objN7 == companion.a()) {
                        objN7 = new t1();
                        mVar3.G(objN7);
                    }
                    t1Var = (t1) objN7;
                    boolean zP5 = mVar3.P(bVar);
                    if ((i14 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zP = zP5 | z10 | mVar3.P(p0Var);
                    objN8 = mVar3.N();
                    if (zP) {
                        bVar2 = bVar;
                        y1 y1Var5 = y1Var2;
                        i16 = i14;
                        mVar4 = mVar3;
                        i iVar2 = new i(t1Var, y1Var5, bVar2, function4, p0Var, b2Var, b2Var2, null);
                        y1Var3 = y1Var5;
                        mVar4.G(iVar2);
                        objN8 = iVar2;
                    } else {
                        bVar2 = bVar;
                        y1 y1Var6 = y1Var2;
                        i16 = i14;
                        mVar4 = mVar3;
                        i iVar3 = new i(t1Var, y1Var6, bVar2, function4, p0Var, b2Var, b2Var2, null);
                        y1Var3 = y1Var6;
                        mVar4.G(iVar3);
                        objN8 = iVar3;
                    }
                    j1.d0.e(z7, (Function2) objN8, mVar4, i24, 0);
                    int i25 = i16 << 6;
                    lb lbVar5 = lbVar3;
                    float f16 = f12;
                    mVar2 = mVar4;
                    androidx.compose.ui.e eVar5 = eVar2;
                    float f17 = f11;
                    androidx.compose.ui.graphics.x1 x1Var6 = x1Var4;
                    i(bVar2, y1Var3, b2Var, b2Var2, eVar5, function2, x1Var6, lbVar5, f17, f16, u3Var3, function3, mVar2, b.f29o | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i25) | (29360128 & i25) | (234881024 & i25) | (i25 & 1879048192), (i16 >> 24) & 126, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar5;
                    x1Var3 = x1Var6;
                    lbVar2 = lbVar5;
                    f9 = f17;
                    f10 = f16;
                    u3Var2 = u3Var3;
                } else {
                    z7 = z5;
                    mVar2 = mVarA;
                    mVar2.n();
                    f9 = f6;
                    f10 = f7;
                    u3Var2 = u3VarP;
                    eVar3 = eVar2;
                    x1Var3 = x1Var2;
                    lbVar2 = lbVarJ;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.rb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0312yb.s(function2, z7, function1, eVar3, x1Var3, lbVar2, f9, f10, u3Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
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
                if (mVarA.u(f7)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i8 |= i12;
            }
            if ((i6 & 100663296) == 0) {
                if ((i7 & 256) == 0) {
                    u3VarP = u3Var;
                    if (mVarA.changed(u3VarP)) {
                    }
                    i8 |= i20;
                } else {
                    u3VarP = u3Var;
                }
                i8 |= i20;
            } else {
                u3VarP = u3Var;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = qb.f14620a.m(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            mVar3 = mVarA;
                            i8 &= -458753;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        } else {
                            mVar3 = mVarA;
                        }
                        if (i9 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            u3VarP = qb.f14620a.p(mVar3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        u3Var3 = u3VarP;
                        f12 = fN;
                        lbVar3 = lbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    } else {
                        if (i17 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = qb.f14620a.m(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            mVar3 = mVarA;
                            i8 &= -458753;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        } else {
                            mVar3 = mVarA;
                        }
                        if (i9 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            u3VarP = qb.f14620a.p(mVar3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        u3Var3 = u3VarP;
                        f12 = fN;
                        lbVar3 = lbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    }
                    mVar3.H();
                    if (w.P()) {
                        w.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                    }
                    objN = mVar3.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                        mVar3.G(objN);
                    }
                    p0Var = (p0) objN;
                    objN2 = mVar3.N();
                    if (objN2 == companion.a()) {
                        if (z5) {
                            f13 = 1.0f;
                        } else {
                            f13 = 0.0f;
                        }
                        objN2 = a0.c.b(f13, 0.0f, 2, null);
                        mVar3.G(objN2);
                    }
                    bVar = (b) objN2;
                    objN3 = mVar3.N();
                    if (objN3 == companion.a()) {
                        objN3 = r2.a(Float.NaN);
                        mVar3.G(objN3);
                    }
                    y1Var = (y1) objN3;
                    objN4 = mVar3.N();
                    if (objN4 == companion.a()) {
                        i15 = 2;
                        objN4 = q4.d(null, null, 2, null);
                        mVar3.G(objN4);
                    } else {
                        i15 = 2;
                    }
                    b2Var = (b2) objN4;
                    objN5 = mVar3.N();
                    if (objN5 == companion.a()) {
                        objN5 = q4.d(null, null, i15, null);
                        mVar3.G(objN5);
                    }
                    b2Var2 = (b2) objN5;
                    boolValueOf = Boolean.valueOf(z5);
                    boolean zP6 = mVar3.P(bVar);
                    if ((i14 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zP6 | z8;
                    objN6 = mVar3.N();
                    if (z9) {
                        bool = boolValueOf;
                        y1Var2 = y1Var;
                        z7 = z5;
                        a aVar4 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                        mVar3.G(aVar4);
                        objN6 = aVar4;
                    } else {
                        bool = boolValueOf;
                        y1Var2 = y1Var;
                        z7 = z5;
                        a aVar5 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                        mVar3.G(aVar5);
                        objN6 = aVar5;
                    }
                    int i26 = (i14 >> 3) & 14;
                    p008n1.Function0.g(bool, (Function2) objN6, mVar3, i26);
                    objN7 = mVar3.N();
                    if (objN7 == companion.a()) {
                        objN7 = new t1();
                        mVar3.G(objN7);
                    }
                    t1Var = (t1) objN7;
                    boolean zP7 = mVar3.P(bVar);
                    if ((i14 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zP = zP7 | z10 | mVar3.P(p0Var);
                    objN8 = mVar3.N();
                    if (zP) {
                        bVar2 = bVar;
                        y1 y1Var7 = y1Var2;
                        i16 = i14;
                        mVar4 = mVar3;
                        i iVar4 = new i(t1Var, y1Var7, bVar2, function4, p0Var, b2Var, b2Var2, null);
                        y1Var3 = y1Var7;
                        mVar4.G(iVar4);
                        objN8 = iVar4;
                    } else {
                        bVar2 = bVar;
                        y1 y1Var8 = y1Var2;
                        i16 = i14;
                        mVar4 = mVar3;
                        i iVar5 = new i(t1Var, y1Var8, bVar2, function4, p0Var, b2Var, b2Var2, null);
                        y1Var3 = y1Var8;
                        mVar4.G(iVar5);
                        objN8 = iVar5;
                    }
                    j1.d0.e(z7, (Function2) objN8, mVar4, i26, 0);
                    int i27 = i16 << 6;
                    lb lbVar6 = lbVar3;
                    float f18 = f12;
                    mVar2 = mVar4;
                    androidx.compose.ui.e eVar6 = eVar2;
                    float f19 = f11;
                    androidx.compose.ui.graphics.x1 x1Var7 = x1Var4;
                    i(bVar2, y1Var3, b2Var, b2Var2, eVar6, function2, x1Var7, lbVar6, f19, f18, u3Var3, function3, mVar2, b.f29o | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i27) | (29360128 & i27) | (234881024 & i27) | (i27 & 1879048192), (i16 >> 24) & 126, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar6;
                    x1Var3 = x1Var7;
                    lbVar2 = lbVar6;
                    f9 = f19;
                    f10 = f18;
                    u3Var2 = u3Var3;
                } else {
                    z7 = z5;
                    mVar2 = mVarA;
                    mVar2.n();
                    f9 = f6;
                    f10 = f7;
                    u3Var2 = u3VarP;
                    eVar3 = eVar2;
                    x1Var3 = x1Var2;
                    lbVar2 = lbVarJ;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.rb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0312yb.s(function2, z7, function1, eVar3, x1Var3, lbVar2, f9, f10, u3Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = qb.f14620a.m(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        mVar3 = mVarA;
                        i8 &= -458753;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                    } else {
                        mVar3 = mVarA;
                    }
                    if (i9 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        u3VarP = qb.f14620a.p(mVar3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    u3Var3 = u3VarP;
                    f12 = fN;
                    lbVar3 = lbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                } else {
                    if (i17 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = qb.f14620a.m(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        mVar3 = mVarA;
                        i8 &= -458753;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                    } else {
                        mVar3 = mVarA;
                    }
                    if (i9 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        u3VarP = qb.f14620a.p(mVar3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    u3Var3 = u3VarP;
                    f12 = fN;
                    lbVar3 = lbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                }
                mVar3.H();
                if (w.P()) {
                    w.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                }
                objN = mVar3.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                    mVar3.G(objN);
                }
                p0Var = (p0) objN;
                objN2 = mVar3.N();
                if (objN2 == companion.a()) {
                    if (z5) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    objN2 = a0.c.b(f13, 0.0f, 2, null);
                    mVar3.G(objN2);
                }
                bVar = (b) objN2;
                objN3 = mVar3.N();
                if (objN3 == companion.a()) {
                    objN3 = r2.a(Float.NaN);
                    mVar3.G(objN3);
                }
                y1Var = (y1) objN3;
                objN4 = mVar3.N();
                if (objN4 == companion.a()) {
                    i15 = 2;
                    objN4 = q4.d(null, null, 2, null);
                    mVar3.G(objN4);
                } else {
                    i15 = 2;
                }
                b2Var = (b2) objN4;
                objN5 = mVar3.N();
                if (objN5 == companion.a()) {
                    objN5 = q4.d(null, null, i15, null);
                    mVar3.G(objN5);
                }
                b2Var2 = (b2) objN5;
                boolValueOf = Boolean.valueOf(z5);
                boolean zP8 = mVar3.P(bVar);
                if ((i14 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zP8 | z8;
                objN6 = mVar3.N();
                if (z9) {
                    bool = boolValueOf;
                    y1Var2 = y1Var;
                    z7 = z5;
                    a aVar6 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                    mVar3.G(aVar6);
                    objN6 = aVar6;
                } else {
                    bool = boolValueOf;
                    y1Var2 = y1Var;
                    z7 = z5;
                    a aVar7 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                    mVar3.G(aVar7);
                    objN6 = aVar7;
                }
                int i28 = (i14 >> 3) & 14;
                p008n1.Function0.g(bool, (Function2) objN6, mVar3, i28);
                objN7 = mVar3.N();
                if (objN7 == companion.a()) {
                    objN7 = new t1();
                    mVar3.G(objN7);
                }
                t1Var = (t1) objN7;
                boolean zP9 = mVar3.P(bVar);
                if ((i14 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zP = zP9 | z10 | mVar3.P(p0Var);
                objN8 = mVar3.N();
                if (zP) {
                    bVar2 = bVar;
                    y1 y1Var9 = y1Var2;
                    i16 = i14;
                    mVar4 = mVar3;
                    i iVar6 = new i(t1Var, y1Var9, bVar2, function4, p0Var, b2Var, b2Var2, null);
                    y1Var3 = y1Var9;
                    mVar4.G(iVar6);
                    objN8 = iVar6;
                } else {
                    bVar2 = bVar;
                    y1 y1Var10 = y1Var2;
                    i16 = i14;
                    mVar4 = mVar3;
                    i iVar7 = new i(t1Var, y1Var10, bVar2, function4, p0Var, b2Var, b2Var2, null);
                    y1Var3 = y1Var10;
                    mVar4.G(iVar7);
                    objN8 = iVar7;
                }
                j1.d0.e(z7, (Function2) objN8, mVar4, i28, 0);
                int i29 = i16 << 6;
                lb lbVar7 = lbVar3;
                float f110 = f12;
                mVar2 = mVar4;
                androidx.compose.ui.e eVar7 = eVar2;
                float f111 = f11;
                androidx.compose.ui.graphics.x1 x1Var8 = x1Var4;
                i(bVar2, y1Var3, b2Var, b2Var2, eVar7, function2, x1Var8, lbVar7, f111, f110, u3Var3, function3, mVar2, b.f29o | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i29) | (29360128 & i29) | (234881024 & i29) | (i29 & 1879048192), (i16 >> 24) & 126, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar7;
                x1Var3 = x1Var8;
                lbVar2 = lbVar7;
                f9 = f111;
                f10 = f110;
                u3Var2 = u3Var3;
            } else {
                z7 = z5;
                mVar2 = mVarA;
                mVar2.n();
                f9 = f6;
                f10 = f7;
                u3Var2 = u3VarP;
                eVar3 = eVar2;
                x1Var3 = x1Var2;
                lbVar2 = lbVarJ;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.rb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0312yb.s(function2, z7, function1, eVar3, x1Var3, lbVar2, f9, f10, u3Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        eVar2 = eVar;
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                x1Var2 = x1Var;
                if (mVarA.changed(x1Var2)) {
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
                lbVarJ = lbVar;
                if (mVarA.changed(lbVarJ)) {
                }
                i8 |= i19;
            } else {
                lbVarJ = lbVar;
            }
            i8 |= i19;
        } else {
            lbVarJ = lbVar;
        }
        i9 = i7 & 64;
        if (i9 != 0) {
            if ((1572864 & i6) == 0) {
                f8 = f6;
                if (mVarA.u(f8)) {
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
                if (mVarA.u(f7)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i8 |= i12;
            }
            if ((i6 & 100663296) == 0) {
                if ((i7 & 256) == 0) {
                    u3VarP = u3Var;
                    if (mVarA.changed(u3VarP)) {
                    }
                    i8 |= i20;
                } else {
                    u3VarP = u3Var;
                }
                i8 |= i20;
            } else {
                u3VarP = u3Var;
            }
            if ((i7 & 512) != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.P(function3)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i8 |= i13;
                }
                if ((i8 & 306783379) != 306783378) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (mVarA.e(z6, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i17 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = qb.f14620a.m(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            mVar3 = mVarA;
                            i8 &= -458753;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        } else {
                            mVar3 = mVarA;
                        }
                        if (i9 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            u3VarP = qb.f14620a.p(mVar3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        u3Var3 = u3VarP;
                        f12 = fN;
                        lbVar3 = lbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    } else {
                        if (i17 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 16) != 0) {
                            x1VarM = qb.f14620a.m(mVarA, 6);
                            i8 &= -57345;
                        } else {
                            x1VarM = x1Var2;
                        }
                        if ((i7 & 32) != 0) {
                            mVar3 = mVarA;
                            i8 &= -458753;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        } else {
                            mVar3 = mVarA;
                        }
                        if (i9 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i11 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i7 & 256) != 0) {
                            u3VarP = qb.f14620a.p(mVar3, 6);
                            i8 &= -234881025;
                        }
                        f11 = fO;
                        u3Var3 = u3VarP;
                        f12 = fN;
                        lbVar3 = lbVarJ;
                        x1Var4 = x1VarM;
                        i14 = i8;
                    }
                    mVar3.H();
                    if (w.P()) {
                        w.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                    }
                    objN = mVar3.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                        mVar3.G(objN);
                    }
                    p0Var = (p0) objN;
                    objN2 = mVar3.N();
                    if (objN2 == companion.a()) {
                        if (z5) {
                            f13 = 1.0f;
                        } else {
                            f13 = 0.0f;
                        }
                        objN2 = a0.c.b(f13, 0.0f, 2, null);
                        mVar3.G(objN2);
                    }
                    bVar = (b) objN2;
                    objN3 = mVar3.N();
                    if (objN3 == companion.a()) {
                        objN3 = r2.a(Float.NaN);
                        mVar3.G(objN3);
                    }
                    y1Var = (y1) objN3;
                    objN4 = mVar3.N();
                    if (objN4 == companion.a()) {
                        i15 = 2;
                        objN4 = q4.d(null, null, 2, null);
                        mVar3.G(objN4);
                    } else {
                        i15 = 2;
                    }
                    b2Var = (b2) objN4;
                    objN5 = mVar3.N();
                    if (objN5 == companion.a()) {
                        objN5 = q4.d(null, null, i15, null);
                        mVar3.G(objN5);
                    }
                    b2Var2 = (b2) objN5;
                    boolValueOf = Boolean.valueOf(z5);
                    boolean zP10 = mVar3.P(bVar);
                    if ((i14 & 112) == 32) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = zP10 | z8;
                    objN6 = mVar3.N();
                    if (z9) {
                        bool = boolValueOf;
                        y1Var2 = y1Var;
                        z7 = z5;
                        a aVar8 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                        mVar3.G(aVar8);
                        objN6 = aVar8;
                    } else {
                        bool = boolValueOf;
                        y1Var2 = y1Var;
                        z7 = z5;
                        a aVar9 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                        mVar3.G(aVar9);
                        objN6 = aVar9;
                    }
                    int i210 = (i14 >> 3) & 14;
                    p008n1.Function0.g(bool, (Function2) objN6, mVar3, i210);
                    objN7 = mVar3.N();
                    if (objN7 == companion.a()) {
                        objN7 = new t1();
                        mVar3.G(objN7);
                    }
                    t1Var = (t1) objN7;
                    boolean zP11 = mVar3.P(bVar);
                    if ((i14 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zP = zP11 | z10 | mVar3.P(p0Var);
                    objN8 = mVar3.N();
                    if (zP) {
                        bVar2 = bVar;
                        y1 y1Var11 = y1Var2;
                        i16 = i14;
                        mVar4 = mVar3;
                        i iVar8 = new i(t1Var, y1Var11, bVar2, function4, p0Var, b2Var, b2Var2, null);
                        y1Var3 = y1Var11;
                        mVar4.G(iVar8);
                        objN8 = iVar8;
                    } else {
                        bVar2 = bVar;
                        y1 y1Var12 = y1Var2;
                        i16 = i14;
                        mVar4 = mVar3;
                        i iVar9 = new i(t1Var, y1Var12, bVar2, function4, p0Var, b2Var, b2Var2, null);
                        y1Var3 = y1Var12;
                        mVar4.G(iVar9);
                        objN8 = iVar9;
                    }
                    j1.d0.e(z7, (Function2) objN8, mVar4, i210, 0);
                    int i211 = i16 << 6;
                    lb lbVar8 = lbVar3;
                    float f112 = f12;
                    mVar2 = mVar4;
                    androidx.compose.ui.e eVar8 = eVar2;
                    float f113 = f11;
                    androidx.compose.ui.graphics.x1 x1Var9 = x1Var4;
                    i(bVar2, y1Var3, b2Var, b2Var2, eVar8, function2, x1Var9, lbVar8, f113, f112, u3Var3, function3, mVar2, b.f29o | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i211) | (29360128 & i211) | (234881024 & i211) | (i211 & 1879048192), (i16 >> 24) & 126, 0);
                    if (w.P()) {
                        w.X();
                    }
                    eVar3 = eVar8;
                    x1Var3 = x1Var9;
                    lbVar2 = lbVar8;
                    f9 = f113;
                    f10 = f112;
                    u3Var2 = u3Var3;
                } else {
                    z7 = z5;
                    mVar2 = mVarA;
                    mVar2.n();
                    f9 = f6;
                    f10 = f7;
                    u3Var2 = u3VarP;
                    eVar3 = eVar2;
                    x1Var3 = x1Var2;
                    lbVar2 = lbVarJ;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.rb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0312yb.s(function2, z7, function1, eVar3, x1Var3, lbVar2, f9, f10, u3Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 805306368;
            if ((i8 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = qb.f14620a.m(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        mVar3 = mVarA;
                        i8 &= -458753;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                    } else {
                        mVar3 = mVarA;
                    }
                    if (i9 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        u3VarP = qb.f14620a.p(mVar3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    u3Var3 = u3VarP;
                    f12 = fN;
                    lbVar3 = lbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                } else {
                    if (i17 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = qb.f14620a.m(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        mVar3 = mVarA;
                        i8 &= -458753;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                    } else {
                        mVar3 = mVarA;
                    }
                    if (i9 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        u3VarP = qb.f14620a.p(mVar3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    u3Var3 = u3VarP;
                    f12 = fN;
                    lbVar3 = lbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                }
                mVar3.H();
                if (w.P()) {
                    w.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                }
                objN = mVar3.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                    mVar3.G(objN);
                }
                p0Var = (p0) objN;
                objN2 = mVar3.N();
                if (objN2 == companion.a()) {
                    if (z5) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    objN2 = a0.c.b(f13, 0.0f, 2, null);
                    mVar3.G(objN2);
                }
                bVar = (b) objN2;
                objN3 = mVar3.N();
                if (objN3 == companion.a()) {
                    objN3 = r2.a(Float.NaN);
                    mVar3.G(objN3);
                }
                y1Var = (y1) objN3;
                objN4 = mVar3.N();
                if (objN4 == companion.a()) {
                    i15 = 2;
                    objN4 = q4.d(null, null, 2, null);
                    mVar3.G(objN4);
                } else {
                    i15 = 2;
                }
                b2Var = (b2) objN4;
                objN5 = mVar3.N();
                if (objN5 == companion.a()) {
                    objN5 = q4.d(null, null, i15, null);
                    mVar3.G(objN5);
                }
                b2Var2 = (b2) objN5;
                boolValueOf = Boolean.valueOf(z5);
                boolean zP12 = mVar3.P(bVar);
                if ((i14 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zP12 | z8;
                objN6 = mVar3.N();
                if (z9) {
                    bool = boolValueOf;
                    y1Var2 = y1Var;
                    z7 = z5;
                    a aVar10 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                    mVar3.G(aVar10);
                    objN6 = aVar10;
                } else {
                    bool = boolValueOf;
                    y1Var2 = y1Var;
                    z7 = z5;
                    a aVar11 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                    mVar3.G(aVar11);
                    objN6 = aVar11;
                }
                int i212 = (i14 >> 3) & 14;
                p008n1.Function0.g(bool, (Function2) objN6, mVar3, i212);
                objN7 = mVar3.N();
                if (objN7 == companion.a()) {
                    objN7 = new t1();
                    mVar3.G(objN7);
                }
                t1Var = (t1) objN7;
                boolean zP13 = mVar3.P(bVar);
                if ((i14 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zP = zP13 | z10 | mVar3.P(p0Var);
                objN8 = mVar3.N();
                if (zP) {
                    bVar2 = bVar;
                    y1 y1Var13 = y1Var2;
                    i16 = i14;
                    mVar4 = mVar3;
                    i iVar10 = new i(t1Var, y1Var13, bVar2, function4, p0Var, b2Var, b2Var2, null);
                    y1Var3 = y1Var13;
                    mVar4.G(iVar10);
                    objN8 = iVar10;
                } else {
                    bVar2 = bVar;
                    y1 y1Var14 = y1Var2;
                    i16 = i14;
                    mVar4 = mVar3;
                    i iVar11 = new i(t1Var, y1Var14, bVar2, function4, p0Var, b2Var, b2Var2, null);
                    y1Var3 = y1Var14;
                    mVar4.G(iVar11);
                    objN8 = iVar11;
                }
                j1.d0.e(z7, (Function2) objN8, mVar4, i212, 0);
                int i213 = i16 << 6;
                lb lbVar9 = lbVar3;
                float f114 = f12;
                mVar2 = mVar4;
                androidx.compose.ui.e eVar9 = eVar2;
                float f115 = f11;
                androidx.compose.ui.graphics.x1 x1Var10 = x1Var4;
                i(bVar2, y1Var3, b2Var, b2Var2, eVar9, function2, x1Var10, lbVar9, f115, f114, u3Var3, function3, mVar2, b.f29o | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i213) | (29360128 & i213) | (234881024 & i213) | (i213 & 1879048192), (i16 >> 24) & 126, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar9;
                x1Var3 = x1Var10;
                lbVar2 = lbVar9;
                f9 = f115;
                f10 = f114;
                u3Var2 = u3Var3;
            } else {
                z7 = z5;
                mVar2 = mVarA;
                mVar2.n();
                f9 = f6;
                f10 = f7;
                u3Var2 = u3VarP;
                eVar3 = eVar2;
                x1Var3 = x1Var2;
                lbVar2 = lbVarJ;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.rb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0312yb.s(function2, z7, function1, eVar3, x1Var3, lbVar2, f9, f10, u3Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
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
            if (mVarA.u(f7)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i8 |= i12;
        }
        if ((i6 & 100663296) == 0) {
            if ((i7 & 256) == 0) {
                u3VarP = u3Var;
                if (mVarA.changed(u3VarP)) {
                }
                i8 |= i20;
            } else {
                u3VarP = u3Var;
            }
            i8 |= i20;
        } else {
            u3VarP = u3Var;
        }
        if ((i7 & 512) != 0) {
            if ((i6 & 805306368) == 0) {
                if (mVarA.P(function3)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i8 |= i13;
            }
            if ((i8 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (mVarA.e(z6, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i17 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = qb.f14620a.m(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        mVar3 = mVarA;
                        i8 &= -458753;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                    } else {
                        mVar3 = mVarA;
                    }
                    if (i9 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        u3VarP = qb.f14620a.p(mVar3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    u3Var3 = u3VarP;
                    f12 = fN;
                    lbVar3 = lbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                } else {
                    if (i17 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 16) != 0) {
                        x1VarM = qb.f14620a.m(mVarA, 6);
                        i8 &= -57345;
                    } else {
                        x1VarM = x1Var2;
                    }
                    if ((i7 & 32) != 0) {
                        mVar3 = mVarA;
                        i8 &= -458753;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                    } else {
                        mVar3 = mVarA;
                    }
                    if (i9 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i11 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i7 & 256) != 0) {
                        u3VarP = qb.f14620a.p(mVar3, 6);
                        i8 &= -234881025;
                    }
                    f11 = fO;
                    u3Var3 = u3VarP;
                    f12 = fN;
                    lbVar3 = lbVarJ;
                    x1Var4 = x1VarM;
                    i14 = i8;
                }
                mVar3.H();
                if (w.P()) {
                    w.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
                }
                objN = mVar3.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                    mVar3.G(objN);
                }
                p0Var = (p0) objN;
                objN2 = mVar3.N();
                if (objN2 == companion.a()) {
                    if (z5) {
                        f13 = 1.0f;
                    } else {
                        f13 = 0.0f;
                    }
                    objN2 = a0.c.b(f13, 0.0f, 2, null);
                    mVar3.G(objN2);
                }
                bVar = (b) objN2;
                objN3 = mVar3.N();
                if (objN3 == companion.a()) {
                    objN3 = r2.a(Float.NaN);
                    mVar3.G(objN3);
                }
                y1Var = (y1) objN3;
                objN4 = mVar3.N();
                if (objN4 == companion.a()) {
                    i15 = 2;
                    objN4 = q4.d(null, null, 2, null);
                    mVar3.G(objN4);
                } else {
                    i15 = 2;
                }
                b2Var = (b2) objN4;
                objN5 = mVar3.N();
                if (objN5 == companion.a()) {
                    objN5 = q4.d(null, null, i15, null);
                    mVar3.G(objN5);
                }
                b2Var2 = (b2) objN5;
                boolValueOf = Boolean.valueOf(z5);
                boolean zP14 = mVar3.P(bVar);
                if ((i14 & 112) == 32) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = zP14 | z8;
                objN6 = mVar3.N();
                if (z9) {
                    bool = boolValueOf;
                    y1Var2 = y1Var;
                    z7 = z5;
                    a aVar12 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                    mVar3.G(aVar12);
                    objN6 = aVar12;
                } else {
                    bool = boolValueOf;
                    y1Var2 = y1Var;
                    z7 = z5;
                    a aVar13 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                    mVar3.G(aVar13);
                    objN6 = aVar13;
                }
                int i214 = (i14 >> 3) & 14;
                p008n1.Function0.g(bool, (Function2) objN6, mVar3, i214);
                objN7 = mVar3.N();
                if (objN7 == companion.a()) {
                    objN7 = new t1();
                    mVar3.G(objN7);
                }
                t1Var = (t1) objN7;
                boolean zP15 = mVar3.P(bVar);
                if ((i14 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zP = zP15 | z10 | mVar3.P(p0Var);
                objN8 = mVar3.N();
                if (zP) {
                    bVar2 = bVar;
                    y1 y1Var15 = y1Var2;
                    i16 = i14;
                    mVar4 = mVar3;
                    i iVar12 = new i(t1Var, y1Var15, bVar2, function4, p0Var, b2Var, b2Var2, null);
                    y1Var3 = y1Var15;
                    mVar4.G(iVar12);
                    objN8 = iVar12;
                } else {
                    bVar2 = bVar;
                    y1 y1Var16 = y1Var2;
                    i16 = i14;
                    mVar4 = mVar3;
                    i iVar13 = new i(t1Var, y1Var16, bVar2, function4, p0Var, b2Var, b2Var2, null);
                    y1Var3 = y1Var16;
                    mVar4.G(iVar13);
                    objN8 = iVar13;
                }
                j1.d0.e(z7, (Function2) objN8, mVar4, i214, 0);
                int i215 = i16 << 6;
                lb lbVar10 = lbVar3;
                float f116 = f12;
                mVar2 = mVar4;
                androidx.compose.ui.e eVar10 = eVar2;
                float f117 = f11;
                androidx.compose.ui.graphics.x1 x1Var11 = x1Var4;
                i(bVar2, y1Var3, b2Var, b2Var2, eVar10, function2, x1Var11, lbVar10, f117, f116, u3Var3, function3, mVar2, b.f29o | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i215) | (29360128 & i215) | (234881024 & i215) | (i215 & 1879048192), (i16 >> 24) & 126, 0);
                if (w.P()) {
                    w.X();
                }
                eVar3 = eVar10;
                x1Var3 = x1Var11;
                lbVar2 = lbVar10;
                f9 = f117;
                f10 = f116;
                u3Var2 = u3Var3;
            } else {
                z7 = z5;
                mVar2 = mVarA;
                mVar2.n();
                f9 = f6;
                f10 = f7;
                u3Var2 = u3VarP;
                eVar3 = eVar2;
                x1Var3 = x1Var2;
                lbVar2 = lbVarJ;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.rb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0312yb.s(function2, z7, function1, eVar3, x1Var3, lbVar2, f9, f10, u3Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 805306368;
        if ((i8 & 306783379) != 306783378) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (mVarA.e(z6, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i17 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 16) != 0) {
                    x1VarM = qb.f14620a.m(mVarA, 6);
                    i8 &= -57345;
                } else {
                    x1VarM = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    mVar3 = mVarA;
                    i8 &= -458753;
                    lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                } else {
                    mVar3 = mVarA;
                }
                if (i9 != 0) {
                    fO = qb.f14620a.o();
                } else {
                    fO = f6;
                }
                if (i11 != 0) {
                    fN = qb.f14620a.n();
                } else {
                    fN = f7;
                }
                if ((i7 & 256) != 0) {
                    u3VarP = qb.f14620a.p(mVar3, 6);
                    i8 &= -234881025;
                }
                f11 = fO;
                u3Var3 = u3VarP;
                f12 = fN;
                lbVar3 = lbVarJ;
                x1Var4 = x1VarM;
                i14 = i8;
            } else {
                if (i17 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 16) != 0) {
                    x1VarM = qb.f14620a.m(mVarA, 6);
                    i8 &= -57345;
                } else {
                    x1VarM = x1Var2;
                }
                if ((i7 & 32) != 0) {
                    mVar3 = mVarA;
                    i8 &= -458753;
                    lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                } else {
                    mVar3 = mVarA;
                }
                if (i9 != 0) {
                    fO = qb.f14620a.o();
                } else {
                    fO = f6;
                }
                if (i11 != 0) {
                    fN = qb.f14620a.n();
                } else {
                    fN = f7;
                }
                if ((i7 & 256) != 0) {
                    u3VarP = qb.f14620a.p(mVar3, 6);
                    i8 &= -234881025;
                }
                f11 = fO;
                u3Var3 = u3VarP;
                f12 = fN;
                lbVar3 = lbVarJ;
                x1Var4 = x1VarM;
                i14 = i8;
            }
            mVar3.H();
            if (w.P()) {
                w.Y(1451547856, i14, -1, "androidx.compose.material3.SearchBar (SearchBar.kt:544)");
            }
            objN = mVar3.N();
            companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = p008n1.Function0.k(EmptyCoroutineContext.INSTANCE, mVar3);
                mVar3.G(objN);
            }
            p0Var = (p0) objN;
            objN2 = mVar3.N();
            if (objN2 == companion.a()) {
                if (z5) {
                    f13 = 1.0f;
                } else {
                    f13 = 0.0f;
                }
                objN2 = a0.c.b(f13, 0.0f, 2, null);
                mVar3.G(objN2);
            }
            bVar = (b) objN2;
            objN3 = mVar3.N();
            if (objN3 == companion.a()) {
                objN3 = r2.a(Float.NaN);
                mVar3.G(objN3);
            }
            y1Var = (y1) objN3;
            objN4 = mVar3.N();
            if (objN4 == companion.a()) {
                i15 = 2;
                objN4 = q4.d(null, null, 2, null);
                mVar3.G(objN4);
            } else {
                i15 = 2;
            }
            b2Var = (b2) objN4;
            objN5 = mVar3.N();
            if (objN5 == companion.a()) {
                objN5 = q4.d(null, null, i15, null);
                mVar3.G(objN5);
            }
            b2Var2 = (b2) objN5;
            boolValueOf = Boolean.valueOf(z5);
            boolean zP16 = mVar3.P(bVar);
            if ((i14 & 112) == 32) {
                z8 = true;
            } else {
                z8 = false;
            }
            z9 = zP16 | z8;
            objN6 = mVar3.N();
            if (z9) {
                bool = boolValueOf;
                y1Var2 = y1Var;
                z7 = z5;
                a aVar14 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                mVar3.G(aVar14);
                objN6 = aVar14;
            } else {
                bool = boolValueOf;
                y1Var2 = y1Var;
                z7 = z5;
                a aVar15 = new a(bVar, z7, y1Var2, b2Var, b2Var2, null);
                mVar3.G(aVar15);
                objN6 = aVar15;
            }
            int i216 = (i14 >> 3) & 14;
            p008n1.Function0.g(bool, (Function2) objN6, mVar3, i216);
            objN7 = mVar3.N();
            if (objN7 == companion.a()) {
                objN7 = new t1();
                mVar3.G(objN7);
            }
            t1Var = (t1) objN7;
            boolean zP17 = mVar3.P(bVar);
            if ((i14 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            zP = zP17 | z10 | mVar3.P(p0Var);
            objN8 = mVar3.N();
            if (zP) {
                bVar2 = bVar;
                y1 y1Var17 = y1Var2;
                i16 = i14;
                mVar4 = mVar3;
                i iVar14 = new i(t1Var, y1Var17, bVar2, function4, p0Var, b2Var, b2Var2, null);
                y1Var3 = y1Var17;
                mVar4.G(iVar14);
                objN8 = iVar14;
            } else {
                bVar2 = bVar;
                y1 y1Var18 = y1Var2;
                i16 = i14;
                mVar4 = mVar3;
                i iVar15 = new i(t1Var, y1Var18, bVar2, function4, p0Var, b2Var, b2Var2, null);
                y1Var3 = y1Var18;
                mVar4.G(iVar15);
                objN8 = iVar15;
            }
            j1.d0.e(z7, (Function2) objN8, mVar4, i216, 0);
            int i217 = i16 << 6;
            lb lbVar11 = lbVar3;
            float f118 = f12;
            mVar2 = mVar4;
            androidx.compose.ui.e eVar11 = eVar2;
            float f119 = f11;
            androidx.compose.ui.graphics.x1 x1Var12 = x1Var4;
            i(bVar2, y1Var3, b2Var, b2Var2, eVar11, function2, x1Var12, lbVar11, f119, f118, u3Var3, function3, mVar2, b.f29o | 3504 | (57344 & (i16 << 3)) | ((i16 << 15) & 458752) | (3670016 & i217) | (29360128 & i217) | (234881024 & i217) | (i217 & 1879048192), (i16 >> 24) & 126, 0);
            if (w.P()) {
                w.X();
            }
            eVar3 = eVar11;
            x1Var3 = x1Var12;
            lbVar2 = lbVar11;
            f9 = f119;
            f10 = f118;
            u3Var2 = u3Var3;
        } else {
            z7 = z5;
            mVar2 = mVarA;
            mVar2.n();
            f9 = f6;
            f10 = f7;
            u3Var2 = u3VarP;
            eVar3 = eVar2;
            x1Var3 = x1Var2;
            lbVar2 = lbVarJ;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.rb
                public final Object invoke(Object obj, Object obj2) {
                    return C0312yb.s(function2, z7, function1, eVar3, x1Var3, lbVar2, f9, f10, u3Var2, function3, i6, i7, (m) obj, ((Integer) obj2).intValue());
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
    public static final void i(@NotNull final b<Float, o> bVar, @NotNull final y1 y1Var, @NotNull final b2<BackEventCompat> b2Var, @NotNull final b2<BackEventCompat> b2Var2, @Nullable androidx.compose.ui.e eVar, @NotNull final Function2<? super m, ? super Integer, Unit> function2, @Nullable androidx.compose.ui.graphics.x1 x1Var, @Nullable lb lbVar, float f6, float f7, @Nullable u3 u3Var, @NotNull final Function3<? super f0, ? super m, ? super Integer, Unit> function3, @Nullable m mVar, final int i6, final int i7, final int i8) {
        int i9;
        y1 y1Var2;
        b2<BackEventCompat> b2Var3;
        int i10;
        androidx.compose.ui.e eVar2;
        int i11;
        int i12;
        lb lbVar2;
        int i13;
        int i14;
        int i15;
        int i16;
        u3 u3Var2;
        int i17;
        int i18;
        boolean z5;
        final androidx.compose.ui.graphics.x1 x1Var2;
        final float f8;
        final u3 u3Var3;
        m mVar2;
        final androidx.compose.ui.e eVar3;
        final float f9;
        final lb lbVar3;
        w3 w3VarC;
        androidx.compose.ui.e eVar4;
        androidx.compose.ui.graphics.x1 x1VarM;
        int i19;
        int i20;
        lb lbVarJ;
        int i21;
        float fO;
        float fN;
        u3 u3VarP;
        int i22;
        androidx.compose.ui.e eVar5;
        final x3.d dVar;
        androidx.compose.ui.graphics.x1 x1VarM2;
        androidx.compose.ui.graphics.x1 x1VarK;
        Object objN;
        m.Companion companion;
        v4 v4Var;
        boolean zT;
        Object objN2;
        androidx.compose.ui.graphics.x1 eVar6;
        Object objN3;
        v1.b bVarE;
        int i23;
        m mVarA = mVar.A(501752896);
        if ((i8 & 1) != 0) {
            i9 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i9 = ((i6 & 8) == 0 ? mVarA.changed(bVar) : mVarA.P(bVar) ? 4 : 2) | i6;
        } else {
            i9 = i6;
        }
        if ((i8 & 2) != 0) {
            i9 |= 48;
            y1Var2 = y1Var;
        } else {
            y1Var2 = y1Var;
            if ((i6 & 48) == 0) {
                i9 |= mVarA.changed(y1Var2) ? 32 : 16;
            }
        }
        if ((i8 & 4) != 0) {
            i9 |= 384;
            b2Var3 = b2Var;
        } else {
            b2Var3 = b2Var;
            if ((i6 & 384) == 0) {
                i9 |= mVarA.changed(b2Var3) ? 256 : 128;
            }
        }
        if ((i8 & 8) == 0) {
            if ((i6 & 3072) == 0) {
                i9 |= mVarA.changed(b2Var2) ? 2048 : 1024;
            }
            i10 = i8 & 16;
            if (i10 != 0) {
                if ((i6 & 24576) == 0) {
                    eVar2 = eVar;
                    if (mVarA.changed(eVar2)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i9 |= i11;
                }
                if ((i8 & 32) != 0) {
                    i9 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.P(function2)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i9 |= i12;
                }
                if ((i6 & 1572864) != 0) {
                    if ((i8 & 64) == 0 || !mVarA.changed(x1Var)) {
                        i23 = 524288;
                    } else {
                        i23 = 1048576;
                    }
                    i9 |= i23;
                }
                if ((i6 & 12582912) == 0) {
                    if ((i8 & 128) == 0) {
                        lbVar2 = lbVar;
                        int i24 = mVarA.changed(lbVar2) ? 8388608 : 4194304;
                        i9 |= i24;
                    } else {
                        lbVar2 = lbVar;
                    }
                    i9 |= i24;
                } else {
                    lbVar2 = lbVar;
                }
                i13 = i8 & 256;
                if (i13 != 0) {
                    if ((i6 & 100663296) == 0) {
                        if (mVarA.u(f6)) {
                            i14 = 67108864;
                        } else {
                            i14 = 33554432;
                        }
                        i9 |= i14;
                    }
                    i15 = i8 & 512;
                    if (i15 != 0) {
                        if ((i6 & 805306368) == 0) {
                            if (mVarA.u(f7)) {
                                i16 = 536870912;
                            } else {
                                i16 = 268435456;
                            }
                            i9 |= i16;
                        }
                        if ((i7 & 6) == 0) {
                            if ((i8 & 1024) == 0) {
                                u3Var2 = u3Var;
                                int i25 = mVarA.changed(u3Var2) ? 4 : 2;
                                i17 = i7 | i25;
                            } else {
                                u3Var2 = u3Var;
                            }
                            i17 = i7 | i25;
                        } else {
                            u3Var2 = u3Var;
                            i17 = i7;
                        }
                        if ((i8 & 2048) != 0) {
                            i17 |= 48;
                        } else if ((i7 & 48) == 0) {
                            if (mVarA.P(function3)) {
                                i18 = 32;
                            } else {
                                i18 = 16;
                            }
                            i17 |= i18;
                        }
                        if ((306783379 & i9) == 306783378 || (i17 & 19) != 18) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (mVarA.e(z5, i9 & 1)) {
                            mVarA.Q();
                            if ((i6 & 1) != 0 || mVarA.p()) {
                                if (i10 != 0) {
                                    eVar4 = androidx.compose.ui.e.INSTANCE;
                                } else {
                                    eVar4 = eVar2;
                                }
                                if ((i8 & 64) != 0) {
                                    i9 &= -3670017;
                                    x1VarM = qb.f14620a.m(mVarA, 6);
                                } else {
                                    x1VarM = x1Var;
                                }
                                i19 = i9;
                                if ((i8 & 128) != 0) {
                                    i20 = 6;
                                    lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                                    i21 = i19 & (-29360129);
                                } else {
                                    i20 = 6;
                                    lbVarJ = lbVar2;
                                    i21 = i19;
                                }
                                if (i13 != 0) {
                                    fO = qb.f14620a.o();
                                } else {
                                    fO = f6;
                                }
                                if (i15 != 0) {
                                    fN = qb.f14620a.n();
                                } else {
                                    fN = f7;
                                }
                                if ((i8 & 1024) != 0) {
                                    u3VarP = qb.f14620a.p(mVarA, i20);
                                    i22 = i17 & (-15);
                                } else {
                                    u3VarP = u3Var;
                                    i22 = i17;
                                }
                                eVar5 = eVar4;
                            } else {
                                mVarA.n();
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
                                lbVarJ = lbVar2;
                                eVar5 = eVar2;
                                i22 = i17;
                                x1VarM = x1Var;
                                u3VarP = u3Var2;
                                fN = f7;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                            }
                            dVar = (x3.d) mVarA.l(g1.f());
                            qb qbVar = qb.f14620a;
                            u3 u3Var4 = u3VarP;
                            int i26 = i22;
                            x1VarM2 = qbVar.m(mVarA, 6);
                            x1VarK = qbVar.k(mVarA, 6);
                            objN = mVarA.N();
                            companion = m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                                    public final Object invoke() {
                                        return Boolean.valueOf(C0312yb.j(bVar));
                                    }
                                });
                                mVarA.G(objN);
                            }
                            v4Var = (v4) objN;
                            zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                            objN2 = mVarA.N();
                            if (zT || objN2 == companion.a()) {
                                if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                    eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                                            return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                        }
                                    });
                                } else if (k(v4Var)) {
                                    eVar6 = x1VarK;
                                } else {
                                    eVar6 = x1VarM;
                                }
                                mVarA.G(eVar6);
                                objN2 = eVar6;
                            }
                            v1.b bVarE2 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                            objN3 = mVarA.N();
                            if (objN3 == companion.a()) {
                                objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                                    public final Object invoke() {
                                        return Boolean.valueOf(C0312yb.m(bVar));
                                    }
                                });
                                mVarA.G(objN3);
                            }
                            if (n((v4) objN3)) {
                                mVarA.s(1236615731);
                                bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                                mVarA.q();
                            } else {
                                mVarA.s(1236851485);
                                mVarA.q();
                                bVarE = null;
                            }
                            int i27 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i26 << 15) & 458752) | ((i21 << 3) & 3670016);
                            androidx.compose.ui.e eVar7 = eVar5;
                            androidx.compose.ui.graphics.x1 x1Var3 = x1VarM;
                            float f10 = fN;
                            lb lbVar4 = lbVarJ;
                            float f11 = fO;
                            p(bVar, y1Var2, b2Var3, b2Var2, eVar7, u3Var4, function2, bVarE2, bVarE, mVarA, i27);
                            if (w.P()) {
                                w.X();
                            }
                            mVar2 = mVarA;
                            lbVar3 = lbVar4;
                            f8 = f11;
                            f9 = f10;
                            x1Var2 = x1Var3;
                            u3Var3 = u3Var4;
                            eVar3 = eVar7;
                        } else {
                            mVarA.n();
                            x1Var2 = x1Var;
                            f8 = f6;
                            u3Var3 = u3Var;
                            mVar2 = mVarA;
                            eVar3 = eVar2;
                            f9 = f7;
                            lbVar3 = lbVar2;
                        }
                        w3VarC = mVar2.C();
                        if (w3VarC != null) {
                            w3VarC.a(new Function2() { // from class: i1.vb
                                public final Object invoke(Object obj, Object obj2) {
                                    return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i9 |= 805306368;
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            u3Var2 = u3Var;
                            if (mVarA.changed(u3Var2)) {
                            }
                            i17 = i7 | i25;
                        } else {
                            u3Var2 = u3Var;
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                        i17 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i17 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (mVarA.P(function3)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i9) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = qb.f14620a.m(mVarA, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                lbVarJ = lbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = qb.f14620a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = qb.f14620a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                u3VarP = qb.f14620a.p(mVarA, i20);
                                i22 = i17 & (-15);
                            } else {
                                u3VarP = u3Var;
                                i22 = i17;
                            }
                            eVar5 = eVar4;
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = qb.f14620a.m(mVarA, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                lbVarJ = lbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = qb.f14620a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = qb.f14620a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                u3VarP = qb.f14620a.p(mVarA, i20);
                                i22 = i17 & (-15);
                            } else {
                                u3VarP = u3Var;
                                i22 = i17;
                            }
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                        }
                        dVar = (x3.d) mVarA.l(g1.f());
                        qb qbVar2 = qb.f14620a;
                        u3 u3Var5 = u3VarP;
                        int i28 = i22;
                        x1VarM2 = qbVar2.m(mVarA, 6);
                        x1VarK = qbVar2.k(mVarA, 6);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0312yb.j(bVar));
                                }
                            });
                            mVarA.G(objN);
                        }
                        v4Var = (v4) objN;
                        zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                        objN2 = mVarA.N();
                        if (zT) {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(v4Var)) {
                                eVar6 = x1VarK;
                            } else {
                                eVar6 = x1VarM;
                            }
                            mVarA.G(eVar6);
                            objN2 = eVar6;
                        } else {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(v4Var)) {
                                eVar6 = x1VarK;
                            } else {
                                eVar6 = x1VarM;
                            }
                            mVarA.G(eVar6);
                            objN2 = eVar6;
                        }
                        v1.b bVarE3 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                                public final Object invoke() {
                                    return Boolean.valueOf(C0312yb.m(bVar));
                                }
                            });
                            mVarA.G(objN3);
                        }
                        if (n((v4) objN3)) {
                            mVarA.s(1236615731);
                            bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                            mVarA.q();
                        } else {
                            mVarA.s(1236851485);
                            mVarA.q();
                            bVarE = null;
                        }
                        int i29 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i28 << 15) & 458752) | ((i21 << 3) & 3670016);
                        androidx.compose.ui.e eVar8 = eVar5;
                        androidx.compose.ui.graphics.x1 x1Var4 = x1VarM;
                        float f12 = fN;
                        lb lbVar5 = lbVarJ;
                        float f13 = fO;
                        p(bVar, y1Var2, b2Var3, b2Var2, eVar8, u3Var5, function2, bVarE3, bVarE, mVarA, i29);
                        if (w.P()) {
                            w.X();
                        }
                        mVar2 = mVarA;
                        lbVar3 = lbVar5;
                        f8 = f13;
                        f9 = f12;
                        x1Var2 = x1Var4;
                        u3Var3 = u3Var5;
                        eVar3 = eVar8;
                    } else {
                        mVarA.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        u3Var3 = u3Var;
                        mVar2 = mVarA;
                        eVar3 = eVar2;
                        f9 = f7;
                        lbVar3 = lbVar2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.vb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 100663296;
                i15 = i8 & 512;
                if (i15 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.u(f7)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                        i9 |= i16;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            u3Var2 = u3Var;
                            if (mVarA.changed(u3Var2)) {
                            }
                            i17 = i7 | i25;
                        } else {
                            u3Var2 = u3Var;
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                        i17 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i17 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (mVarA.P(function3)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i9) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = qb.f14620a.m(mVarA, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                lbVarJ = lbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = qb.f14620a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = qb.f14620a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                u3VarP = qb.f14620a.p(mVarA, i20);
                                i22 = i17 & (-15);
                            } else {
                                u3VarP = u3Var;
                                i22 = i17;
                            }
                            eVar5 = eVar4;
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = qb.f14620a.m(mVarA, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                lbVarJ = lbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = qb.f14620a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = qb.f14620a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                u3VarP = qb.f14620a.p(mVarA, i20);
                                i22 = i17 & (-15);
                            } else {
                                u3VarP = u3Var;
                                i22 = i17;
                            }
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                        }
                        dVar = (x3.d) mVarA.l(g1.f());
                        qb qbVar3 = qb.f14620a;
                        u3 u3Var6 = u3VarP;
                        int i210 = i22;
                        x1VarM2 = qbVar3.m(mVarA, 6);
                        x1VarK = qbVar3.k(mVarA, 6);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0312yb.j(bVar));
                                }
                            });
                            mVarA.G(objN);
                        }
                        v4Var = (v4) objN;
                        zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                        objN2 = mVarA.N();
                        if (zT) {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(v4Var)) {
                                eVar6 = x1VarK;
                            } else {
                                eVar6 = x1VarM;
                            }
                            mVarA.G(eVar6);
                            objN2 = eVar6;
                        } else {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(v4Var)) {
                                eVar6 = x1VarK;
                            } else {
                                eVar6 = x1VarM;
                            }
                            mVarA.G(eVar6);
                            objN2 = eVar6;
                        }
                        v1.b bVarE4 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                                public final Object invoke() {
                                    return Boolean.valueOf(C0312yb.m(bVar));
                                }
                            });
                            mVarA.G(objN3);
                        }
                        if (n((v4) objN3)) {
                            mVarA.s(1236615731);
                            bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                            mVarA.q();
                        } else {
                            mVarA.s(1236851485);
                            mVarA.q();
                            bVarE = null;
                        }
                        int i211 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i210 << 15) & 458752) | ((i21 << 3) & 3670016);
                        androidx.compose.ui.e eVar9 = eVar5;
                        androidx.compose.ui.graphics.x1 x1Var5 = x1VarM;
                        float f14 = fN;
                        lb lbVar6 = lbVarJ;
                        float f15 = fO;
                        p(bVar, y1Var2, b2Var3, b2Var2, eVar9, u3Var6, function2, bVarE4, bVarE, mVarA, i211);
                        if (w.P()) {
                            w.X();
                        }
                        mVar2 = mVarA;
                        lbVar3 = lbVar6;
                        f8 = f15;
                        f9 = f14;
                        x1Var2 = x1Var5;
                        u3Var3 = u3Var6;
                        eVar3 = eVar9;
                    } else {
                        mVarA.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        u3Var3 = u3Var;
                        mVar2 = mVarA;
                        eVar3 = eVar2;
                        f9 = f7;
                        lbVar3 = lbVar2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.vb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        u3Var2 = u3Var;
                        if (mVarA.changed(u3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (x3.d) mVarA.l(g1.f());
                    qb qbVar4 = qb.f14620a;
                    u3 u3Var7 = u3VarP;
                    int i212 = i22;
                    x1VarM2 = qbVar4.m(mVarA, 6);
                    x1VarK = qbVar4.k(mVarA, 6);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.j(bVar));
                            }
                        });
                        mVarA.G(objN);
                    }
                    v4Var = (v4) objN;
                    zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objN2 = mVarA.N();
                    if (zT) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    }
                    v1.b bVarE5 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.m(bVar));
                            }
                        });
                        mVarA.G(objN3);
                    }
                    if (n((v4) objN3)) {
                        mVarA.s(1236615731);
                        bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(1236851485);
                        mVarA.q();
                        bVarE = null;
                    }
                    int i213 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i212 << 15) & 458752) | ((i21 << 3) & 3670016);
                    androidx.compose.ui.e eVar10 = eVar5;
                    androidx.compose.ui.graphics.x1 x1Var6 = x1VarM;
                    float f16 = fN;
                    lb lbVar7 = lbVarJ;
                    float f17 = fO;
                    p(bVar, y1Var2, b2Var3, b2Var2, eVar10, u3Var7, function2, bVarE5, bVarE, mVarA, i213);
                    if (w.P()) {
                        w.X();
                    }
                    mVar2 = mVarA;
                    lbVar3 = lbVar7;
                    f8 = f17;
                    f9 = f16;
                    x1Var2 = x1Var6;
                    u3Var3 = u3Var7;
                    eVar3 = eVar10;
                } else {
                    mVarA.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    u3Var3 = u3Var;
                    mVar2 = mVarA;
                    eVar3 = eVar2;
                    f9 = f7;
                    lbVar3 = lbVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.vb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 24576;
            eVar2 = eVar;
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.P(function2)) {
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
                    lbVar2 = lbVar;
                    if (mVarA.changed(lbVar2)) {
                    }
                    i9 |= i24;
                } else {
                    lbVar2 = lbVar;
                }
                i9 |= i24;
            } else {
                lbVar2 = lbVar;
            }
            i13 = i8 & 256;
            if (i13 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f6)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i9 |= i14;
                }
                i15 = i8 & 512;
                if (i15 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.u(f7)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                        i9 |= i16;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            u3Var2 = u3Var;
                            if (mVarA.changed(u3Var2)) {
                            }
                            i17 = i7 | i25;
                        } else {
                            u3Var2 = u3Var;
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                        i17 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i17 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (mVarA.P(function3)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i9) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = qb.f14620a.m(mVarA, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                lbVarJ = lbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = qb.f14620a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = qb.f14620a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                u3VarP = qb.f14620a.p(mVarA, i20);
                                i22 = i17 & (-15);
                            } else {
                                u3VarP = u3Var;
                                i22 = i17;
                            }
                            eVar5 = eVar4;
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = qb.f14620a.m(mVarA, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                lbVarJ = lbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = qb.f14620a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = qb.f14620a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                u3VarP = qb.f14620a.p(mVarA, i20);
                                i22 = i17 & (-15);
                            } else {
                                u3VarP = u3Var;
                                i22 = i17;
                            }
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                        }
                        dVar = (x3.d) mVarA.l(g1.f());
                        qb qbVar5 = qb.f14620a;
                        u3 u3Var8 = u3VarP;
                        int i214 = i22;
                        x1VarM2 = qbVar5.m(mVarA, 6);
                        x1VarK = qbVar5.k(mVarA, 6);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0312yb.j(bVar));
                                }
                            });
                            mVarA.G(objN);
                        }
                        v4Var = (v4) objN;
                        zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                        objN2 = mVarA.N();
                        if (zT) {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(v4Var)) {
                                eVar6 = x1VarK;
                            } else {
                                eVar6 = x1VarM;
                            }
                            mVarA.G(eVar6);
                            objN2 = eVar6;
                        } else {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(v4Var)) {
                                eVar6 = x1VarK;
                            } else {
                                eVar6 = x1VarM;
                            }
                            mVarA.G(eVar6);
                            objN2 = eVar6;
                        }
                        v1.b bVarE6 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                                public final Object invoke() {
                                    return Boolean.valueOf(C0312yb.m(bVar));
                                }
                            });
                            mVarA.G(objN3);
                        }
                        if (n((v4) objN3)) {
                            mVarA.s(1236615731);
                            bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                            mVarA.q();
                        } else {
                            mVarA.s(1236851485);
                            mVarA.q();
                            bVarE = null;
                        }
                        int i215 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i214 << 15) & 458752) | ((i21 << 3) & 3670016);
                        androidx.compose.ui.e eVar11 = eVar5;
                        androidx.compose.ui.graphics.x1 x1Var7 = x1VarM;
                        float f18 = fN;
                        lb lbVar8 = lbVarJ;
                        float f19 = fO;
                        p(bVar, y1Var2, b2Var3, b2Var2, eVar11, u3Var8, function2, bVarE6, bVarE, mVarA, i215);
                        if (w.P()) {
                            w.X();
                        }
                        mVar2 = mVarA;
                        lbVar3 = lbVar8;
                        f8 = f19;
                        f9 = f18;
                        x1Var2 = x1Var7;
                        u3Var3 = u3Var8;
                        eVar3 = eVar11;
                    } else {
                        mVarA.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        u3Var3 = u3Var;
                        mVar2 = mVarA;
                        eVar3 = eVar2;
                        f9 = f7;
                        lbVar3 = lbVar2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.vb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        u3Var2 = u3Var;
                        if (mVarA.changed(u3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (x3.d) mVarA.l(g1.f());
                    qb qbVar6 = qb.f14620a;
                    u3 u3Var9 = u3VarP;
                    int i216 = i22;
                    x1VarM2 = qbVar6.m(mVarA, 6);
                    x1VarK = qbVar6.k(mVarA, 6);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.j(bVar));
                            }
                        });
                        mVarA.G(objN);
                    }
                    v4Var = (v4) objN;
                    zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objN2 = mVarA.N();
                    if (zT) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    }
                    v1.b bVarE7 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.m(bVar));
                            }
                        });
                        mVarA.G(objN3);
                    }
                    if (n((v4) objN3)) {
                        mVarA.s(1236615731);
                        bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(1236851485);
                        mVarA.q();
                        bVarE = null;
                    }
                    int i217 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i216 << 15) & 458752) | ((i21 << 3) & 3670016);
                    androidx.compose.ui.e eVar12 = eVar5;
                    androidx.compose.ui.graphics.x1 x1Var8 = x1VarM;
                    float f110 = fN;
                    lb lbVar9 = lbVarJ;
                    float f111 = fO;
                    p(bVar, y1Var2, b2Var3, b2Var2, eVar12, u3Var9, function2, bVarE7, bVarE, mVarA, i217);
                    if (w.P()) {
                        w.X();
                    }
                    mVar2 = mVarA;
                    lbVar3 = lbVar9;
                    f8 = f111;
                    f9 = f110;
                    x1Var2 = x1Var8;
                    u3Var3 = u3Var9;
                    eVar3 = eVar12;
                } else {
                    mVarA.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    u3Var3 = u3Var;
                    mVar2 = mVarA;
                    eVar3 = eVar2;
                    f9 = f7;
                    lbVar3 = lbVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.vb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i15 = i8 & 512;
            if (i15 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.u(f7)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i9 |= i16;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        u3Var2 = u3Var;
                        if (mVarA.changed(u3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (x3.d) mVarA.l(g1.f());
                    qb qbVar7 = qb.f14620a;
                    u3 u3Var10 = u3VarP;
                    int i218 = i22;
                    x1VarM2 = qbVar7.m(mVarA, 6);
                    x1VarK = qbVar7.k(mVarA, 6);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.j(bVar));
                            }
                        });
                        mVarA.G(objN);
                    }
                    v4Var = (v4) objN;
                    zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objN2 = mVarA.N();
                    if (zT) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    }
                    v1.b bVarE8 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.m(bVar));
                            }
                        });
                        mVarA.G(objN3);
                    }
                    if (n((v4) objN3)) {
                        mVarA.s(1236615731);
                        bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(1236851485);
                        mVarA.q();
                        bVarE = null;
                    }
                    int i219 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i218 << 15) & 458752) | ((i21 << 3) & 3670016);
                    androidx.compose.ui.e eVar13 = eVar5;
                    androidx.compose.ui.graphics.x1 x1Var9 = x1VarM;
                    float f112 = fN;
                    lb lbVar10 = lbVarJ;
                    float f113 = fO;
                    p(bVar, y1Var2, b2Var3, b2Var2, eVar13, u3Var10, function2, bVarE8, bVarE, mVarA, i219);
                    if (w.P()) {
                        w.X();
                    }
                    mVar2 = mVarA;
                    lbVar3 = lbVar10;
                    f8 = f113;
                    f9 = f112;
                    x1Var2 = x1Var9;
                    u3Var3 = u3Var10;
                    eVar3 = eVar13;
                } else {
                    mVarA.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    u3Var3 = u3Var;
                    mVar2 = mVarA;
                    eVar3 = eVar2;
                    f9 = f7;
                    lbVar3 = lbVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.vb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    u3Var2 = u3Var;
                    if (mVarA.changed(u3Var2)) {
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                }
                i17 = i7 | i25;
            } else {
                u3Var2 = u3Var;
                i17 = i7;
            }
            if ((i8 & 2048) != 0) {
                i17 |= 48;
            } else if ((i7 & 48) == 0) {
                if (mVarA.P(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i17 |= i18;
            }
            if ((306783379 & i9) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = qb.f14620a.m(mVarA, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        lbVarJ = lbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        u3VarP = qb.f14620a.p(mVarA, i20);
                        i22 = i17 & (-15);
                    } else {
                        u3VarP = u3Var;
                        i22 = i17;
                    }
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = qb.f14620a.m(mVarA, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        lbVarJ = lbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        u3VarP = qb.f14620a.p(mVarA, i20);
                        i22 = i17 & (-15);
                    } else {
                        u3VarP = u3Var;
                        i22 = i17;
                    }
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                }
                dVar = (x3.d) mVarA.l(g1.f());
                qb qbVar8 = qb.f14620a;
                u3 u3Var11 = u3VarP;
                int i2110 = i22;
                x1VarM2 = qbVar8.m(mVarA, 6);
                x1VarK = qbVar8.k(mVarA, 6);
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                        public final Object invoke() {
                            return Boolean.valueOf(C0312yb.j(bVar));
                        }
                    });
                    mVarA.G(objN);
                }
                v4Var = (v4) objN;
                zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                objN2 = mVarA.N();
                if (zT) {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar6 = new o0.e(new Function3() { // from class: i1.tb
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(v4Var)) {
                        eVar6 = x1VarK;
                    } else {
                        eVar6 = x1VarM;
                    }
                    mVarA.G(eVar6);
                    objN2 = eVar6;
                } else {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar6 = new o0.e(new Function3() { // from class: i1.tb
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(v4Var)) {
                        eVar6 = x1VarK;
                    } else {
                        eVar6 = x1VarM;
                    }
                    mVarA.G(eVar6);
                    objN2 = eVar6;
                }
                v1.b bVarE9 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                objN3 = mVarA.N();
                if (objN3 == companion.a()) {
                    objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                        public final Object invoke() {
                            return Boolean.valueOf(C0312yb.m(bVar));
                        }
                    });
                    mVarA.G(objN3);
                }
                if (n((v4) objN3)) {
                    mVarA.s(1236615731);
                    bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(1236851485);
                    mVarA.q();
                    bVarE = null;
                }
                int i2111 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2110 << 15) & 458752) | ((i21 << 3) & 3670016);
                androidx.compose.ui.e eVar14 = eVar5;
                androidx.compose.ui.graphics.x1 x1Var10 = x1VarM;
                float f114 = fN;
                lb lbVar11 = lbVarJ;
                float f115 = fO;
                p(bVar, y1Var2, b2Var3, b2Var2, eVar14, u3Var11, function2, bVarE9, bVarE, mVarA, i2111);
                if (w.P()) {
                    w.X();
                }
                mVar2 = mVarA;
                lbVar3 = lbVar11;
                f8 = f115;
                f9 = f114;
                x1Var2 = x1Var10;
                u3Var3 = u3Var11;
                eVar3 = eVar14;
            } else {
                mVarA.n();
                x1Var2 = x1Var;
                f8 = f6;
                u3Var3 = u3Var;
                mVar2 = mVarA;
                eVar3 = eVar2;
                f9 = f7;
                lbVar3 = lbVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.vb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 3072;
        i10 = i8 & 16;
        if (i10 != 0) {
            if ((i6 & 24576) == 0) {
                eVar2 = eVar;
                if (mVarA.changed(eVar2)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i9 |= i11;
            }
            if ((i8 & 32) != 0) {
                i9 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.P(function2)) {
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
                    lbVar2 = lbVar;
                    if (mVarA.changed(lbVar2)) {
                    }
                    i9 |= i24;
                } else {
                    lbVar2 = lbVar;
                }
                i9 |= i24;
            } else {
                lbVar2 = lbVar;
            }
            i13 = i8 & 256;
            if (i13 != 0) {
                if ((i6 & 100663296) == 0) {
                    if (mVarA.u(f6)) {
                        i14 = 67108864;
                    } else {
                        i14 = 33554432;
                    }
                    i9 |= i14;
                }
                i15 = i8 & 512;
                if (i15 != 0) {
                    if ((i6 & 805306368) == 0) {
                        if (mVarA.u(f7)) {
                            i16 = 536870912;
                        } else {
                            i16 = 268435456;
                        }
                        i9 |= i16;
                    }
                    if ((i7 & 6) == 0) {
                        if ((i8 & 1024) == 0) {
                            u3Var2 = u3Var;
                            if (mVarA.changed(u3Var2)) {
                            }
                            i17 = i7 | i25;
                        } else {
                            u3Var2 = u3Var;
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                        i17 = i7;
                    }
                    if ((i8 & 2048) != 0) {
                        i17 |= 48;
                    } else if ((i7 & 48) == 0) {
                        if (mVarA.P(function3)) {
                            i18 = 32;
                        } else {
                            i18 = 16;
                        }
                        i17 |= i18;
                    }
                    if ((306783379 & i9) == 306783378) {
                        z5 = true;
                    } else {
                        z5 = true;
                    }
                    if (mVarA.e(z5, i9 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0) {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = qb.f14620a.m(mVarA, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                lbVarJ = lbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = qb.f14620a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = qb.f14620a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                u3VarP = qb.f14620a.p(mVarA, i20);
                                i22 = i17 & (-15);
                            } else {
                                u3VarP = u3Var;
                                i22 = i17;
                            }
                            eVar5 = eVar4;
                        } else {
                            if (i10 != 0) {
                                eVar4 = androidx.compose.ui.e.INSTANCE;
                            } else {
                                eVar4 = eVar2;
                            }
                            if ((i8 & 64) != 0) {
                                i9 &= -3670017;
                                x1VarM = qb.f14620a.m(mVarA, 6);
                            } else {
                                x1VarM = x1Var;
                            }
                            i19 = i9;
                            if ((i8 & 128) != 0) {
                                i20 = 6;
                                lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                                i21 = i19 & (-29360129);
                            } else {
                                i20 = 6;
                                lbVarJ = lbVar2;
                                i21 = i19;
                            }
                            if (i13 != 0) {
                                fO = qb.f14620a.o();
                            } else {
                                fO = f6;
                            }
                            if (i15 != 0) {
                                fN = qb.f14620a.n();
                            } else {
                                fN = f7;
                            }
                            if ((i8 & 1024) != 0) {
                                u3VarP = qb.f14620a.p(mVarA, i20);
                                i22 = i17 & (-15);
                            } else {
                                u3VarP = u3Var;
                                i22 = i17;
                            }
                            eVar5 = eVar4;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                        }
                        dVar = (x3.d) mVarA.l(g1.f());
                        qb qbVar9 = qb.f14620a;
                        u3 u3Var12 = u3VarP;
                        int i2112 = i22;
                        x1VarM2 = qbVar9.m(mVarA, 6);
                        x1VarK = qbVar9.k(mVarA, 6);
                        objN = mVarA.N();
                        companion = m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                                public final Object invoke() {
                                    return Boolean.valueOf(C0312yb.j(bVar));
                                }
                            });
                            mVarA.G(objN);
                        }
                        v4Var = (v4) objN;
                        zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                        objN2 = mVarA.N();
                        if (zT) {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(v4Var)) {
                                eVar6 = x1VarK;
                            } else {
                                eVar6 = x1VarM;
                            }
                            mVarA.G(eVar6);
                            objN2 = eVar6;
                        } else {
                            if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                                eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                                        return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                    }
                                });
                            } else if (k(v4Var)) {
                                eVar6 = x1VarK;
                            } else {
                                eVar6 = x1VarM;
                            }
                            mVarA.G(eVar6);
                            objN2 = eVar6;
                        }
                        v1.b bVarE10 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                        objN3 = mVarA.N();
                        if (objN3 == companion.a()) {
                            objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                                public final Object invoke() {
                                    return Boolean.valueOf(C0312yb.m(bVar));
                                }
                            });
                            mVarA.G(objN3);
                        }
                        if (n((v4) objN3)) {
                            mVarA.s(1236615731);
                            bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                            mVarA.q();
                        } else {
                            mVarA.s(1236851485);
                            mVarA.q();
                            bVarE = null;
                        }
                        int i2113 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2112 << 15) & 458752) | ((i21 << 3) & 3670016);
                        androidx.compose.ui.e eVar15 = eVar5;
                        androidx.compose.ui.graphics.x1 x1Var11 = x1VarM;
                        float f116 = fN;
                        lb lbVar12 = lbVarJ;
                        float f117 = fO;
                        p(bVar, y1Var2, b2Var3, b2Var2, eVar15, u3Var12, function2, bVarE10, bVarE, mVarA, i2113);
                        if (w.P()) {
                            w.X();
                        }
                        mVar2 = mVarA;
                        lbVar3 = lbVar12;
                        f8 = f117;
                        f9 = f116;
                        x1Var2 = x1Var11;
                        u3Var3 = u3Var12;
                        eVar3 = eVar15;
                    } else {
                        mVarA.n();
                        x1Var2 = x1Var;
                        f8 = f6;
                        u3Var3 = u3Var;
                        mVar2 = mVarA;
                        eVar3 = eVar2;
                        f9 = f7;
                        lbVar3 = lbVar2;
                    }
                    w3VarC = mVar2.C();
                    if (w3VarC != null) {
                        w3VarC.a(new Function2() { // from class: i1.vb
                            public final Object invoke(Object obj, Object obj2) {
                                return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i9 |= 805306368;
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        u3Var2 = u3Var;
                        if (mVarA.changed(u3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (x3.d) mVarA.l(g1.f());
                    qb qbVar10 = qb.f14620a;
                    u3 u3Var13 = u3VarP;
                    int i2114 = i22;
                    x1VarM2 = qbVar10.m(mVarA, 6);
                    x1VarK = qbVar10.k(mVarA, 6);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.j(bVar));
                            }
                        });
                        mVarA.G(objN);
                    }
                    v4Var = (v4) objN;
                    zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objN2 = mVarA.N();
                    if (zT) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    }
                    v1.b bVarE11 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.m(bVar));
                            }
                        });
                        mVarA.G(objN3);
                    }
                    if (n((v4) objN3)) {
                        mVarA.s(1236615731);
                        bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(1236851485);
                        mVarA.q();
                        bVarE = null;
                    }
                    int i2115 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2114 << 15) & 458752) | ((i21 << 3) & 3670016);
                    androidx.compose.ui.e eVar16 = eVar5;
                    androidx.compose.ui.graphics.x1 x1Var12 = x1VarM;
                    float f118 = fN;
                    lb lbVar13 = lbVarJ;
                    float f119 = fO;
                    p(bVar, y1Var2, b2Var3, b2Var2, eVar16, u3Var13, function2, bVarE11, bVarE, mVarA, i2115);
                    if (w.P()) {
                        w.X();
                    }
                    mVar2 = mVarA;
                    lbVar3 = lbVar13;
                    f8 = f119;
                    f9 = f118;
                    x1Var2 = x1Var12;
                    u3Var3 = u3Var13;
                    eVar3 = eVar16;
                } else {
                    mVarA.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    u3Var3 = u3Var;
                    mVar2 = mVarA;
                    eVar3 = eVar2;
                    f9 = f7;
                    lbVar3 = lbVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.vb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 100663296;
            i15 = i8 & 512;
            if (i15 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.u(f7)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i9 |= i16;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        u3Var2 = u3Var;
                        if (mVarA.changed(u3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (x3.d) mVarA.l(g1.f());
                    qb qbVar11 = qb.f14620a;
                    u3 u3Var14 = u3VarP;
                    int i2116 = i22;
                    x1VarM2 = qbVar11.m(mVarA, 6);
                    x1VarK = qbVar11.k(mVarA, 6);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.j(bVar));
                            }
                        });
                        mVarA.G(objN);
                    }
                    v4Var = (v4) objN;
                    zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objN2 = mVarA.N();
                    if (zT) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    }
                    v1.b bVarE12 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.m(bVar));
                            }
                        });
                        mVarA.G(objN3);
                    }
                    if (n((v4) objN3)) {
                        mVarA.s(1236615731);
                        bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(1236851485);
                        mVarA.q();
                        bVarE = null;
                    }
                    int i2117 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2116 << 15) & 458752) | ((i21 << 3) & 3670016);
                    androidx.compose.ui.e eVar17 = eVar5;
                    androidx.compose.ui.graphics.x1 x1Var13 = x1VarM;
                    float f1110 = fN;
                    lb lbVar14 = lbVarJ;
                    float f1111 = fO;
                    p(bVar, y1Var2, b2Var3, b2Var2, eVar17, u3Var14, function2, bVarE12, bVarE, mVarA, i2117);
                    if (w.P()) {
                        w.X();
                    }
                    mVar2 = mVarA;
                    lbVar3 = lbVar14;
                    f8 = f1111;
                    f9 = f1110;
                    x1Var2 = x1Var13;
                    u3Var3 = u3Var14;
                    eVar3 = eVar17;
                } else {
                    mVarA.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    u3Var3 = u3Var;
                    mVar2 = mVarA;
                    eVar3 = eVar2;
                    f9 = f7;
                    lbVar3 = lbVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.vb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    u3Var2 = u3Var;
                    if (mVarA.changed(u3Var2)) {
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                }
                i17 = i7 | i25;
            } else {
                u3Var2 = u3Var;
                i17 = i7;
            }
            if ((i8 & 2048) != 0) {
                i17 |= 48;
            } else if ((i7 & 48) == 0) {
                if (mVarA.P(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i17 |= i18;
            }
            if ((306783379 & i9) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = qb.f14620a.m(mVarA, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        lbVarJ = lbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        u3VarP = qb.f14620a.p(mVarA, i20);
                        i22 = i17 & (-15);
                    } else {
                        u3VarP = u3Var;
                        i22 = i17;
                    }
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = qb.f14620a.m(mVarA, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        lbVarJ = lbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        u3VarP = qb.f14620a.p(mVarA, i20);
                        i22 = i17 & (-15);
                    } else {
                        u3VarP = u3Var;
                        i22 = i17;
                    }
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                }
                dVar = (x3.d) mVarA.l(g1.f());
                qb qbVar12 = qb.f14620a;
                u3 u3Var15 = u3VarP;
                int i2118 = i22;
                x1VarM2 = qbVar12.m(mVarA, 6);
                x1VarK = qbVar12.k(mVarA, 6);
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                        public final Object invoke() {
                            return Boolean.valueOf(C0312yb.j(bVar));
                        }
                    });
                    mVarA.G(objN);
                }
                v4Var = (v4) objN;
                zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                objN2 = mVarA.N();
                if (zT) {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar6 = new o0.e(new Function3() { // from class: i1.tb
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(v4Var)) {
                        eVar6 = x1VarK;
                    } else {
                        eVar6 = x1VarM;
                    }
                    mVarA.G(eVar6);
                    objN2 = eVar6;
                } else {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar6 = new o0.e(new Function3() { // from class: i1.tb
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(v4Var)) {
                        eVar6 = x1VarK;
                    } else {
                        eVar6 = x1VarM;
                    }
                    mVarA.G(eVar6);
                    objN2 = eVar6;
                }
                v1.b bVarE13 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                objN3 = mVarA.N();
                if (objN3 == companion.a()) {
                    objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                        public final Object invoke() {
                            return Boolean.valueOf(C0312yb.m(bVar));
                        }
                    });
                    mVarA.G(objN3);
                }
                if (n((v4) objN3)) {
                    mVarA.s(1236615731);
                    bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(1236851485);
                    mVarA.q();
                    bVarE = null;
                }
                int i2119 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i2118 << 15) & 458752) | ((i21 << 3) & 3670016);
                androidx.compose.ui.e eVar18 = eVar5;
                androidx.compose.ui.graphics.x1 x1Var14 = x1VarM;
                float f1112 = fN;
                lb lbVar15 = lbVarJ;
                float f1113 = fO;
                p(bVar, y1Var2, b2Var3, b2Var2, eVar18, u3Var15, function2, bVarE13, bVarE, mVarA, i2119);
                if (w.P()) {
                    w.X();
                }
                mVar2 = mVarA;
                lbVar3 = lbVar15;
                f8 = f1113;
                f9 = f1112;
                x1Var2 = x1Var14;
                u3Var3 = u3Var15;
                eVar3 = eVar18;
            } else {
                mVarA.n();
                x1Var2 = x1Var;
                f8 = f6;
                u3Var3 = u3Var;
                mVar2 = mVarA;
                eVar3 = eVar2;
                f9 = f7;
                lbVar3 = lbVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.vb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 24576;
        eVar2 = eVar;
        if ((i8 & 32) != 0) {
            i9 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA.P(function2)) {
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
                lbVar2 = lbVar;
                if (mVarA.changed(lbVar2)) {
                }
                i9 |= i24;
            } else {
                lbVar2 = lbVar;
            }
            i9 |= i24;
        } else {
            lbVar2 = lbVar;
        }
        i13 = i8 & 256;
        if (i13 != 0) {
            if ((i6 & 100663296) == 0) {
                if (mVarA.u(f6)) {
                    i14 = 67108864;
                } else {
                    i14 = 33554432;
                }
                i9 |= i14;
            }
            i15 = i8 & 512;
            if (i15 != 0) {
                if ((i6 & 805306368) == 0) {
                    if (mVarA.u(f7)) {
                        i16 = 536870912;
                    } else {
                        i16 = 268435456;
                    }
                    i9 |= i16;
                }
                if ((i7 & 6) == 0) {
                    if ((i8 & 1024) == 0) {
                        u3Var2 = u3Var;
                        if (mVarA.changed(u3Var2)) {
                        }
                        i17 = i7 | i25;
                    } else {
                        u3Var2 = u3Var;
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                    i17 = i7;
                }
                if ((i8 & 2048) != 0) {
                    i17 |= 48;
                } else if ((i7 & 48) == 0) {
                    if (mVarA.P(function3)) {
                        i18 = 32;
                    } else {
                        i18 = 16;
                    }
                    i17 |= i18;
                }
                if ((306783379 & i9) == 306783378) {
                    z5 = true;
                } else {
                    z5 = true;
                }
                if (mVarA.e(z5, i9 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    } else {
                        if (i10 != 0) {
                            eVar4 = androidx.compose.ui.e.INSTANCE;
                        } else {
                            eVar4 = eVar2;
                        }
                        if ((i8 & 64) != 0) {
                            i9 &= -3670017;
                            x1VarM = qb.f14620a.m(mVarA, 6);
                        } else {
                            x1VarM = x1Var;
                        }
                        i19 = i9;
                        if ((i8 & 128) != 0) {
                            i20 = 6;
                            lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                            i21 = i19 & (-29360129);
                        } else {
                            i20 = 6;
                            lbVarJ = lbVar2;
                            i21 = i19;
                        }
                        if (i13 != 0) {
                            fO = qb.f14620a.o();
                        } else {
                            fO = f6;
                        }
                        if (i15 != 0) {
                            fN = qb.f14620a.n();
                        } else {
                            fN = f7;
                        }
                        if ((i8 & 1024) != 0) {
                            u3VarP = qb.f14620a.p(mVarA, i20);
                            i22 = i17 & (-15);
                        } else {
                            u3VarP = u3Var;
                            i22 = i17;
                        }
                        eVar5 = eVar4;
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                    }
                    dVar = (x3.d) mVarA.l(g1.f());
                    qb qbVar13 = qb.f14620a;
                    u3 u3Var16 = u3VarP;
                    int i21110 = i22;
                    x1VarM2 = qbVar13.m(mVarA, 6);
                    x1VarK = qbVar13.k(mVarA, 6);
                    objN = mVarA.N();
                    companion = m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.j(bVar));
                            }
                        });
                        mVarA.G(objN);
                    }
                    v4Var = (v4) objN;
                    zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                    objN2 = mVarA.N();
                    if (zT) {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    } else {
                        if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                            eVar6 = new o0.e(new Function3() { // from class: i1.tb
                                public final Object invoke(Object obj, Object obj2, Object obj3) {
                                    return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                                }
                            });
                        } else if (k(v4Var)) {
                            eVar6 = x1VarK;
                        } else {
                            eVar6 = x1VarM;
                        }
                        mVarA.G(eVar6);
                        objN2 = eVar6;
                    }
                    v1.b bVarE14 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                    objN3 = mVarA.N();
                    if (objN3 == companion.a()) {
                        objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                            public final Object invoke() {
                                return Boolean.valueOf(C0312yb.m(bVar));
                            }
                        });
                        mVarA.G(objN3);
                    }
                    if (n((v4) objN3)) {
                        mVarA.s(1236615731);
                        bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                        mVarA.q();
                    } else {
                        mVarA.s(1236851485);
                        mVarA.q();
                        bVarE = null;
                    }
                    int i21111 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i21110 << 15) & 458752) | ((i21 << 3) & 3670016);
                    androidx.compose.ui.e eVar19 = eVar5;
                    androidx.compose.ui.graphics.x1 x1Var15 = x1VarM;
                    float f1114 = fN;
                    lb lbVar16 = lbVarJ;
                    float f1115 = fO;
                    p(bVar, y1Var2, b2Var3, b2Var2, eVar19, u3Var16, function2, bVarE14, bVarE, mVarA, i21111);
                    if (w.P()) {
                        w.X();
                    }
                    mVar2 = mVarA;
                    lbVar3 = lbVar16;
                    f8 = f1115;
                    f9 = f1114;
                    x1Var2 = x1Var15;
                    u3Var3 = u3Var16;
                    eVar3 = eVar19;
                } else {
                    mVarA.n();
                    x1Var2 = x1Var;
                    f8 = f6;
                    u3Var3 = u3Var;
                    mVar2 = mVarA;
                    eVar3 = eVar2;
                    f9 = f7;
                    lbVar3 = lbVar2;
                }
                w3VarC = mVar2.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.vb
                        public final Object invoke(Object obj, Object obj2) {
                            return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i9 |= 805306368;
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    u3Var2 = u3Var;
                    if (mVarA.changed(u3Var2)) {
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                }
                i17 = i7 | i25;
            } else {
                u3Var2 = u3Var;
                i17 = i7;
            }
            if ((i8 & 2048) != 0) {
                i17 |= 48;
            } else if ((i7 & 48) == 0) {
                if (mVarA.P(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i17 |= i18;
            }
            if ((306783379 & i9) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = qb.f14620a.m(mVarA, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        lbVarJ = lbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        u3VarP = qb.f14620a.p(mVarA, i20);
                        i22 = i17 & (-15);
                    } else {
                        u3VarP = u3Var;
                        i22 = i17;
                    }
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = qb.f14620a.m(mVarA, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        lbVarJ = lbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        u3VarP = qb.f14620a.p(mVarA, i20);
                        i22 = i17 & (-15);
                    } else {
                        u3VarP = u3Var;
                        i22 = i17;
                    }
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                }
                dVar = (x3.d) mVarA.l(g1.f());
                qb qbVar14 = qb.f14620a;
                u3 u3Var17 = u3VarP;
                int i21112 = i22;
                x1VarM2 = qbVar14.m(mVarA, 6);
                x1VarK = qbVar14.k(mVarA, 6);
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                        public final Object invoke() {
                            return Boolean.valueOf(C0312yb.j(bVar));
                        }
                    });
                    mVarA.G(objN);
                }
                v4Var = (v4) objN;
                zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                objN2 = mVarA.N();
                if (zT) {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar6 = new o0.e(new Function3() { // from class: i1.tb
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(v4Var)) {
                        eVar6 = x1VarK;
                    } else {
                        eVar6 = x1VarM;
                    }
                    mVarA.G(eVar6);
                    objN2 = eVar6;
                } else {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar6 = new o0.e(new Function3() { // from class: i1.tb
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(v4Var)) {
                        eVar6 = x1VarK;
                    } else {
                        eVar6 = x1VarM;
                    }
                    mVarA.G(eVar6);
                    objN2 = eVar6;
                }
                v1.b bVarE15 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                objN3 = mVarA.N();
                if (objN3 == companion.a()) {
                    objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                        public final Object invoke() {
                            return Boolean.valueOf(C0312yb.m(bVar));
                        }
                    });
                    mVarA.G(objN3);
                }
                if (n((v4) objN3)) {
                    mVarA.s(1236615731);
                    bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(1236851485);
                    mVarA.q();
                    bVarE = null;
                }
                int i21113 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i21112 << 15) & 458752) | ((i21 << 3) & 3670016);
                androidx.compose.ui.e eVar110 = eVar5;
                androidx.compose.ui.graphics.x1 x1Var16 = x1VarM;
                float f1116 = fN;
                lb lbVar17 = lbVarJ;
                float f1117 = fO;
                p(bVar, y1Var2, b2Var3, b2Var2, eVar110, u3Var17, function2, bVarE15, bVarE, mVarA, i21113);
                if (w.P()) {
                    w.X();
                }
                mVar2 = mVarA;
                lbVar3 = lbVar17;
                f8 = f1117;
                f9 = f1116;
                x1Var2 = x1Var16;
                u3Var3 = u3Var17;
                eVar3 = eVar110;
            } else {
                mVarA.n();
                x1Var2 = x1Var;
                f8 = f6;
                u3Var3 = u3Var;
                mVar2 = mVarA;
                eVar3 = eVar2;
                f9 = f7;
                lbVar3 = lbVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.vb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 100663296;
        i15 = i8 & 512;
        if (i15 != 0) {
            if ((i6 & 805306368) == 0) {
                if (mVarA.u(f7)) {
                    i16 = 536870912;
                } else {
                    i16 = 268435456;
                }
                i9 |= i16;
            }
            if ((i7 & 6) == 0) {
                if ((i8 & 1024) == 0) {
                    u3Var2 = u3Var;
                    if (mVarA.changed(u3Var2)) {
                    }
                    i17 = i7 | i25;
                } else {
                    u3Var2 = u3Var;
                }
                i17 = i7 | i25;
            } else {
                u3Var2 = u3Var;
                i17 = i7;
            }
            if ((i8 & 2048) != 0) {
                i17 |= 48;
            } else if ((i7 & 48) == 0) {
                if (mVarA.P(function3)) {
                    i18 = 32;
                } else {
                    i18 = 16;
                }
                i17 |= i18;
            }
            if ((306783379 & i9) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (mVarA.e(z5, i9 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = qb.f14620a.m(mVarA, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        lbVarJ = lbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        u3VarP = qb.f14620a.p(mVarA, i20);
                        i22 = i17 & (-15);
                    } else {
                        u3VarP = u3Var;
                        i22 = i17;
                    }
                    eVar5 = eVar4;
                } else {
                    if (i10 != 0) {
                        eVar4 = androidx.compose.ui.e.INSTANCE;
                    } else {
                        eVar4 = eVar2;
                    }
                    if ((i8 & 64) != 0) {
                        i9 &= -3670017;
                        x1VarM = qb.f14620a.m(mVarA, 6);
                    } else {
                        x1VarM = x1Var;
                    }
                    i19 = i9;
                    if ((i8 & 128) != 0) {
                        i20 = 6;
                        lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                        i21 = i19 & (-29360129);
                    } else {
                        i20 = 6;
                        lbVarJ = lbVar2;
                        i21 = i19;
                    }
                    if (i13 != 0) {
                        fO = qb.f14620a.o();
                    } else {
                        fO = f6;
                    }
                    if (i15 != 0) {
                        fN = qb.f14620a.n();
                    } else {
                        fN = f7;
                    }
                    if ((i8 & 1024) != 0) {
                        u3VarP = qb.f14620a.p(mVarA, i20);
                        i22 = i17 & (-15);
                    } else {
                        u3VarP = u3Var;
                        i22 = i17;
                    }
                    eVar5 = eVar4;
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
                }
                dVar = (x3.d) mVarA.l(g1.f());
                qb qbVar15 = qb.f14620a;
                u3 u3Var18 = u3VarP;
                int i21114 = i22;
                x1VarM2 = qbVar15.m(mVarA, 6);
                x1VarK = qbVar15.k(mVarA, 6);
                objN = mVarA.N();
                companion = m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                        public final Object invoke() {
                            return Boolean.valueOf(C0312yb.j(bVar));
                        }
                    });
                    mVarA.G(objN);
                }
                v4Var = (v4) objN;
                zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
                objN2 = mVarA.N();
                if (zT) {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar6 = new o0.e(new Function3() { // from class: i1.tb
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(v4Var)) {
                        eVar6 = x1VarK;
                    } else {
                        eVar6 = x1VarM;
                    }
                    mVarA.G(eVar6);
                    objN2 = eVar6;
                } else {
                    if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                        eVar6 = new o0.e(new Function3() { // from class: i1.tb
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                            }
                        });
                    } else if (k(v4Var)) {
                        eVar6 = x1VarK;
                    } else {
                        eVar6 = x1VarM;
                    }
                    mVarA.G(eVar6);
                    objN2 = eVar6;
                }
                v1.b bVarE16 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
                objN3 = mVarA.N();
                if (objN3 == companion.a()) {
                    objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                        public final Object invoke() {
                            return Boolean.valueOf(C0312yb.m(bVar));
                        }
                    });
                    mVarA.G(objN3);
                }
                if (n((v4) objN3)) {
                    mVarA.s(1236615731);
                    bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                    mVarA.q();
                } else {
                    mVarA.s(1236851485);
                    mVarA.q();
                    bVarE = null;
                }
                int i21115 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i21114 << 15) & 458752) | ((i21 << 3) & 3670016);
                androidx.compose.ui.e eVar111 = eVar5;
                androidx.compose.ui.graphics.x1 x1Var17 = x1VarM;
                float f1118 = fN;
                lb lbVar18 = lbVarJ;
                float f1119 = fO;
                p(bVar, y1Var2, b2Var3, b2Var2, eVar111, u3Var18, function2, bVarE16, bVarE, mVarA, i21115);
                if (w.P()) {
                    w.X();
                }
                mVar2 = mVarA;
                lbVar3 = lbVar18;
                f8 = f1119;
                f9 = f1118;
                x1Var2 = x1Var17;
                u3Var3 = u3Var18;
                eVar3 = eVar111;
            } else {
                mVarA.n();
                x1Var2 = x1Var;
                f8 = f6;
                u3Var3 = u3Var;
                mVar2 = mVarA;
                eVar3 = eVar2;
                f9 = f7;
                lbVar3 = lbVar2;
            }
            w3VarC = mVar2.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.vb
                    public final Object invoke(Object obj, Object obj2) {
                        return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i9 |= 805306368;
        if ((i7 & 6) == 0) {
            if ((i8 & 1024) == 0) {
                u3Var2 = u3Var;
                if (mVarA.changed(u3Var2)) {
                }
                i17 = i7 | i25;
            } else {
                u3Var2 = u3Var;
            }
            i17 = i7 | i25;
        } else {
            u3Var2 = u3Var;
            i17 = i7;
        }
        if ((i8 & 2048) != 0) {
            i17 |= 48;
        } else if ((i7 & 48) == 0) {
            if (mVarA.P(function3)) {
                i18 = 32;
            } else {
                i18 = 16;
            }
            i17 |= i18;
        }
        if ((306783379 & i9) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (mVarA.e(z5, i9 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 64) != 0) {
                    i9 &= -3670017;
                    x1VarM = qb.f14620a.m(mVarA, 6);
                } else {
                    x1VarM = x1Var;
                }
                i19 = i9;
                if ((i8 & 128) != 0) {
                    i20 = 6;
                    lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                    i21 = i19 & (-29360129);
                } else {
                    i20 = 6;
                    lbVarJ = lbVar2;
                    i21 = i19;
                }
                if (i13 != 0) {
                    fO = qb.f14620a.o();
                } else {
                    fO = f6;
                }
                if (i15 != 0) {
                    fN = qb.f14620a.n();
                } else {
                    fN = f7;
                }
                if ((i8 & 1024) != 0) {
                    u3VarP = qb.f14620a.p(mVarA, i20);
                    i22 = i17 & (-15);
                } else {
                    u3VarP = u3Var;
                    i22 = i17;
                }
                eVar5 = eVar4;
            } else {
                if (i10 != 0) {
                    eVar4 = androidx.compose.ui.e.INSTANCE;
                } else {
                    eVar4 = eVar2;
                }
                if ((i8 & 64) != 0) {
                    i9 &= -3670017;
                    x1VarM = qb.f14620a.m(mVarA, 6);
                } else {
                    x1VarM = x1Var;
                }
                i19 = i9;
                if ((i8 & 128) != 0) {
                    i20 = 6;
                    lbVarJ = qb.f14620a.j(0L, 0L, null, mVarA, 3072, 7);
                    i21 = i19 & (-29360129);
                } else {
                    i20 = 6;
                    lbVarJ = lbVar2;
                    i21 = i19;
                }
                if (i13 != 0) {
                    fO = qb.f14620a.o();
                } else {
                    fO = f6;
                }
                if (i15 != 0) {
                    fN = qb.f14620a.n();
                } else {
                    fN = f7;
                }
                if ((i8 & 1024) != 0) {
                    u3VarP = qb.f14620a.p(mVarA, i20);
                    i22 = i17 & (-15);
                } else {
                    u3VarP = u3Var;
                    i22 = i17;
                }
                eVar5 = eVar4;
            }
            mVarA.H();
            if (w.P()) {
                w.Y(501752896, i21, i22, "androidx.compose.material3.SearchBarImpl (SearchBar.kt:2093)");
            }
            dVar = (x3.d) mVarA.l(g1.f());
            qb qbVar16 = qb.f14620a;
            u3 u3Var19 = u3VarP;
            int i21116 = i22;
            x1VarM2 = qbVar16.m(mVarA, 6);
            x1VarK = qbVar16.k(mVarA, 6);
            objN = mVarA.N();
            companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = j4.e(j4.q(), new Function0() { // from class: i1.sb
                    public final Object invoke() {
                        return Boolean.valueOf(C0312yb.j(bVar));
                    }
                });
                mVarA.G(objN);
            }
            v4Var = (v4) objN;
            zT = mVarA.t(k(v4Var)) | ((((i21 & 3670016) ^ 1572864) <= 1048576 && mVarA.changed(x1VarM)) || (i21 & 1572864) == 1048576);
            objN2 = mVarA.N();
            if (zT) {
                if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                    eVar6 = new o0.e(new Function3() { // from class: i1.tb
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                        }
                    });
                } else if (k(v4Var)) {
                    eVar6 = x1VarK;
                } else {
                    eVar6 = x1VarM;
                }
                mVarA.G(eVar6);
                objN2 = eVar6;
            } else {
                if (Intrinsics.areEqual(x1VarM, x1VarM2)) {
                    eVar6 = new o0.e(new Function3() { // from class: i1.tb
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return C0312yb.l(dVar, bVar, (k1) obj, (k) obj2, (t) obj3);
                        }
                    });
                } else if (k(v4Var)) {
                    eVar6 = x1VarK;
                } else {
                    eVar6 = x1VarM;
                }
                mVarA.G(eVar6);
                objN2 = eVar6;
            }
            v1.b bVarE17 = v1.v.e(-1304392981, true, new c((androidx.compose.ui.graphics.x1) objN2, lbVarJ, fO, fN), mVarA, 54);
            objN3 = mVarA.N();
            if (objN3 == companion.a()) {
                objN3 = j4.e(j4.q(), new Function0() { // from class: i1.ub
                    public final Object invoke() {
                        return Boolean.valueOf(C0312yb.m(bVar));
                    }
                });
                mVarA.G(objN3);
            }
            if (n((v4) objN3)) {
                mVarA.s(1236615731);
                bVarE = v1.v.e(1831594093, true, new d(bVar, lbVarJ, function3), mVarA, 54);
                mVarA.q();
            } else {
                mVarA.s(1236851485);
                mVarA.q();
                bVarE = null;
            }
            int i21117 = b.f29o | 12582912 | (i21 & 14) | (i21 & 112) | (i21 & 896) | (i21 & 7168) | (57344 & i21) | ((i21116 << 15) & 458752) | ((i21 << 3) & 3670016);
            androidx.compose.ui.e eVar112 = eVar5;
            androidx.compose.ui.graphics.x1 x1Var18 = x1VarM;
            float f11110 = fN;
            lb lbVar19 = lbVarJ;
            float f11111 = fO;
            p(bVar, y1Var2, b2Var3, b2Var2, eVar112, u3Var19, function2, bVarE17, bVarE, mVarA, i21117);
            if (w.P()) {
                w.X();
            }
            mVar2 = mVarA;
            lbVar3 = lbVar19;
            f8 = f11111;
            f9 = f11110;
            x1Var2 = x1Var18;
            u3Var3 = u3Var19;
            eVar3 = eVar112;
        } else {
            mVarA.n();
            x1Var2 = x1Var;
            f8 = f6;
            u3Var3 = u3Var;
            mVar2 = mVarA;
            eVar3 = eVar2;
            f9 = f7;
            lbVar3 = lbVar2;
        }
        w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.vb
                public final Object invoke(Object obj, Object obj2) {
                    return C0312yb.o(bVar, y1Var, b2Var, b2Var2, eVar3, function2, x1Var2, lbVar3, f8, f9, u3Var3, function3, i6, i7, i8, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(b bVar) {
        return ((Number) bVar.n()).floatValue() == 1.0f;
    }

    private static final boolean k(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(x3.d dVar, b bVar, k1 k1Var, k kVar, t tVar) {
        float fT1 = dVar.T1(x3.h.h(f15762c * (1 - ((Number) bVar.n()).floatValue())));
        k1.r(k1Var, h2.j.f(h2.l.c(kVar.getPackedValue()), h2.a.b((((long) Float.floatToRawIntBits(fT1)) << 32) | (((long) Float.floatToRawIntBits(fT1)) & 4294967295L))), null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(b bVar) {
        return ((Number) bVar.n()).floatValue() > 0.0f;
    }

    private static final boolean n(v4<Boolean> v4Var) {
        return v4Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(b bVar, y1 y1Var, b2 b2Var, b2 b2Var2, androidx.compose.ui.e eVar, Function2 function2, androidx.compose.ui.graphics.x1 x1Var, lb lbVar, float f6, float f7, u3 u3Var, Function3 function3, int i6, int i7, int i8, m mVar, int i9) {
        i(bVar, y1Var, b2Var, b2Var2, eVar, function2, x1Var, lbVar, f6, f7, u3Var, function3, mVar, b3.a(i6 | 1), b3.a(i7), i8);
        return Unit.INSTANCE;
    }

    private static final void p(final b<Float, o> bVar, final y1 y1Var, final b2<BackEventCompat> b2Var, final b2<BackEventCompat> b2Var2, final androidx.compose.ui.e eVar, final u3 u3Var, final Function2<? super m, ? super Integer, Unit> function2, final Function2<? super m, ? super Integer, Unit> function3, final Function2<? super m, ? super Integer, Unit> function4, m mVar, final int i6) {
        int i7;
        y1 y1Var2;
        b2<BackEventCompat> b2Var3;
        b2<BackEventCompat> b2Var4;
        m mVarA = mVar.A(1217602934);
        if ((i6 & 6) == 0) {
            i7 = ((i6 & 8) == 0 ? mVarA.changed(bVar) : mVarA.P(bVar) ? 4 : 2) | i6;
        } else {
            i7 = i6;
        }
        if ((i6 & 48) == 0) {
            y1Var2 = y1Var;
            i7 |= mVarA.changed(y1Var2) ? 32 : 16;
        } else {
            y1Var2 = y1Var;
        }
        if ((i6 & 384) == 0) {
            b2Var3 = b2Var;
            i7 |= mVarA.changed(b2Var3) ? 256 : 128;
        } else {
            b2Var3 = b2Var;
        }
        if ((i6 & 3072) == 0) {
            b2Var4 = b2Var2;
            i7 |= mVarA.changed(b2Var4) ? 2048 : 1024;
        } else {
            b2Var4 = b2Var2;
        }
        if ((i6 & 24576) == 0) {
            i7 |= mVarA.changed(eVar) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i7 |= mVarA.changed(u3Var) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i7 |= mVarA.P(function2) ? 1048576 : 524288;
        }
        if ((12582912 & i6) == 0) {
            i7 |= mVarA.P(function3) ? 8388608 : 4194304;
        }
        if ((100663296 & i6) == 0) {
            i7 |= mVarA.P(function4) ? 67108864 : 33554432;
        }
        if (mVarA.e((38347923 & i7) != 38347922, i7 & 1)) {
            if (w.P()) {
                w.Y(1217602934, i7, -1, "androidx.compose.material3.SearchBarLayout (SearchBar.kt:2167)");
            }
            Object objN = mVarA.N();
            m.Companion companion = m.INSTANCE;
            if (objN == companion.a()) {
                objN = new s1(null, 1, null);
                mVarA.G(objN);
            }
            final s1 s1Var = (s1) objN;
            androidx.compose.ui.e eVarA = p.a(eVar, 1.0f);
            boolean z5 = (i7 & 458752) == 131072;
            Object objN2 = mVarA.N();
            if (z5 || objN2 == companion.a()) {
                objN2 = new Function1() { // from class: i1.wb
                    public final Object invoke(Object obj) {
                        return C0312yb.q(s1Var, u3Var, (u3) obj);
                    }
                };
                mVarA.G(objN2);
            }
            androidx.compose.ui.e eVarD = z3.d(z3.f(eVarA, (Function1) objN2), u3Var);
            boolean z6 = ((i7 & 7168) == 2048) | ((i7 & 14) == 4 || ((i7 & 8) != 0 && mVarA.P(bVar))) | ((i7 & 112) == 32) | ((i7 & 896) == 256);
            Object objN3 = mVarA.N();
            if (z6 || objN3 == companion.a()) {
                e eVar2 = new e(bVar, s1Var, b2Var4, y1Var2, b2Var3);
                mVarA.G(eVar2);
                objN3 = eVar2;
            }
            d0 d0Var = (d0) objN3;
            int iA = p008n1.h.a(mVarA, 0);
            i0 i0VarF = mVarA.f();
            androidx.compose.ui.e eVarE = androidx.compose.ui.c.e(mVarA, eVarD);
            g.Companion companion2 = g.INSTANCE;
            Function0<g> function0A = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A);
            } else {
                mVarA.g();
            }
            m mVarA2 = z4.a(mVarA);
            z4.b(mVarA2, d0Var, companion2.e());
            z4.b(mVarA2, i0VarF, companion2.g());
            Function2<g, Integer, Unit> function2B = companion2.b();
            if (mVarA2.getInserting() || !Intrinsics.areEqual(mVarA2.N(), Integer.valueOf(iA))) {
                mVarA2.G(Integer.valueOf(iA));
                mVarA2.c(Integer.valueOf(iA), function2B);
            }
            z4.b(mVarA2, eVarE, companion2.f());
            androidx.compose.ui.e.Companion companion3 = androidx.compose.ui.e.INSTANCE;
            androidx.compose.ui.e eVarB = androidx.compose.ui.layout.i.b(companion3, "Surface");
            b2.e.Companion companion4 = b2.e.INSTANCE;
            d0 d0VarI = q.i(companion4.o(), true);
            int iA2 = p008n1.h.a(mVarA, 0);
            i0 i0VarF2 = mVarA.f();
            androidx.compose.ui.e eVarE2 = androidx.compose.ui.c.e(mVarA, eVarB);
            Function0<g> function0A2 = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A2);
            } else {
                mVarA.g();
            }
            m mVarA3 = z4.a(mVarA);
            z4.b(mVarA3, d0VarI, companion2.e());
            z4.b(mVarA3, i0VarF2, companion2.g());
            Function2<g, Integer, Unit> function2B2 = companion2.b();
            if (mVarA3.getInserting() || !Intrinsics.areEqual(mVarA3.N(), Integer.valueOf(iA2))) {
                mVarA3.G(Integer.valueOf(iA2));
                mVarA3.c(Integer.valueOf(iA2), function2B2);
            }
            z4.b(mVarA3, eVarE2, companion2.f());
            androidx.compose.foundation.layout.w wVar = androidx.compose.foundation.layout.w.f3820a;
            function3.invoke(mVarA, Integer.valueOf((i7 >> 21) & 14));
            mVarA.i();
            androidx.compose.ui.e eVarB2 = androidx.compose.ui.layout.i.b(companion3, "InputField");
            d0 d0VarI2 = q.i(companion4.o(), true);
            int iA3 = p008n1.h.a(mVarA, 0);
            i0 i0VarF3 = mVarA.f();
            androidx.compose.ui.e eVarE3 = androidx.compose.ui.c.e(mVarA, eVarB2);
            Function0<g> function0A3 = companion2.a();
            if (mVarA.B() == null) {
                p008n1.h.d();
            }
            mVarA.k();
            if (mVarA.getInserting()) {
                mVarA.T(function0A3);
            } else {
                mVarA.g();
            }
            m mVarA4 = z4.a(mVarA);
            z4.b(mVarA4, d0VarI2, companion2.e());
            z4.b(mVarA4, i0VarF3, companion2.g());
            Function2<g, Integer, Unit> function2B3 = companion2.b();
            if (mVarA4.getInserting() || !Intrinsics.areEqual(mVarA4.N(), Integer.valueOf(iA3))) {
                mVarA4.G(Integer.valueOf(iA3));
                mVarA4.c(Integer.valueOf(iA3), function2B3);
            }
            z4.b(mVarA4, eVarE3, companion2.f());
            function2.invoke(mVarA, Integer.valueOf((i7 >> 18) & 14));
            mVarA.i();
            if (function4 == null) {
                mVarA.s(2058820276);
            } else {
                mVarA.s(2058820277);
                androidx.compose.ui.e eVarB3 = androidx.compose.ui.layout.i.b(companion3, "Content");
                d0 d0VarI3 = q.i(companion4.o(), true);
                int iA4 = p008n1.h.a(mVarA, 0);
                i0 i0VarF4 = mVarA.f();
                androidx.compose.ui.e eVarE4 = androidx.compose.ui.c.e(mVarA, eVarB3);
                Function0<g> function0A4 = companion2.a();
                if (mVarA.B() == null) {
                    p008n1.h.d();
                }
                mVarA.k();
                if (mVarA.getInserting()) {
                    mVarA.T(function0A4);
                } else {
                    mVarA.g();
                }
                m mVarA5 = z4.a(mVarA);
                z4.b(mVarA5, d0VarI3, companion2.e());
                z4.b(mVarA5, i0VarF4, companion2.g());
                Function2<g, Integer, Unit> function2B4 = companion2.b();
                if (mVarA5.getInserting() || !Intrinsics.areEqual(mVarA5.N(), Integer.valueOf(iA4))) {
                    mVarA5.G(Integer.valueOf(iA4));
                    mVarA5.c(Integer.valueOf(iA4), function2B4);
                }
                z4.b(mVarA5, eVarE4, companion2.f());
                function4.invoke(mVarA, 0);
                mVarA.i();
                Unit unit = Unit.INSTANCE;
            }
            mVarA.q();
            mVarA.i();
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
        }
        w3 w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.xb
                public final Object invoke(Object obj, Object obj2) {
                    return C0312yb.r(bVar, y1Var, b2Var, b2Var2, eVar, u3Var, function2, function3, function4, i6, (m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(s1 s1Var, u3 u3Var, u3 u3Var2) {
        s1Var.f(x3.h(u3Var, u3Var2));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(b bVar, y1 y1Var, b2 b2Var, b2 b2Var2, androidx.compose.ui.e eVar, u3 u3Var, Function2 function2, Function2 function3, Function2 function4, int i6, m mVar, int i7) {
        p(bVar, y1Var, b2Var, b2Var2, eVar, u3Var, function2, function3, function4, mVar, b3.a(i6 | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(Function2 function2, boolean z5, Function1 function1, androidx.compose.ui.e eVar, androidx.compose.ui.graphics.x1 x1Var, lb lbVar, float f6, float f7, u3 u3Var, Function3 function3, int i6, int i7, m mVar, int i8) {
        h(function2, z5, function1, eVar, x1Var, lbVar, f6, f7, u3Var, function3, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }
}
