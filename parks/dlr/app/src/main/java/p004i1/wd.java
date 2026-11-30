package p004i1;

import androidx.compose.foundation.layout.i3;
import androidx.compose.foundation.layout.l3;
import androidx.compose.foundation.y0;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import androidx.compose.ui.graphics.k1;
import androidx.compose.ui.graphics.s;
import androidx.compose.ui.layout.v;
import f0.c;
import f0.j;
import f0.m;
import f0.o;
import f2.l;
import h2.e;
import h2.k;
import j2.f;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p001d0.j1;
import p008n1.Function0;
import p008n1.b3;
import p008n1.j4;
import p008n1.w;
import p008n1.w3;
import x2.c0;
import x2.e0;
import x3.b;
import x3.h;
import x3.t;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u009d\u0001\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u001f\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122#\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001b\u0010\u001cJï\u0001\u0010-\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020\u00152\u0006\u0010$\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u00152\u0006\u0010&\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u00062\u0006\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u001f\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122#\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\u0006\u0010*\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\n2\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b-\u0010.JC\u00105\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010,\u001a\u00020+2\u0006\u0010/\u001a\u00020\u00102\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u00152\u0006\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u00020\u001fH\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\fH\u0007¢\u0006\u0004\b7\u00108Js\u0010?\u001a\u00020\f2\b\b\u0002\u00109\u001a\u00020\u00152\b\b\u0002\u0010#\u001a\u00020\u00152\b\b\u0002\u0010%\u001a\u00020\u00152\b\b\u0002\u0010\"\u001a\u00020\u00152\b\b\u0002\u0010$\u001a\u00020\u00152\b\b\u0002\u0010:\u001a\u00020\u00152\b\b\u0002\u0010;\u001a\u00020\u00152\b\b\u0002\u0010<\u001a\u00020\u00152\b\b\u0002\u0010=\u001a\u00020\u00152\b\b\u0002\u0010>\u001a\u00020\u0015H\u0007¢\u0006\u0004\b?\u0010@J?\u0010E\u001a\u00020\u00112\u0006\u0010B\u001a\u00020A2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010D\u001a\u00020CH\u0007¢\u0006\u0004\bE\u0010FJ\u0093\u0001\u0010G\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2!\b\u0002\u0010\u0013\u001a\u001b\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000e¢\u0006\u0002\b\u00122%\b\u0002\u0010\u0016\u001a\u001f\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00110\u0014¢\u0006\u0002\b\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u0006H\u0007¢\u0006\u0004\bG\u0010HJ)\u0010I\u001a\u00020\u0011*\u00020\u000f2\u0006\u0010/\u001a\u00020\u00102\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0015¢\u0006\u0004\bI\u0010JR\u0017\u0010O\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010NR\u0017\u0010R\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bP\u0010L\u001a\u0004\bQ\u0010NR\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Z\u001a\u00020\f*\u00020W8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bX\u0010Y¨\u0006["}, d2 = {"Li1/wd;", "", "<init>", "()V", "Li1/he;", "sliderState", "Lx3/h;", "trackCornerSize", "Landroidx/compose/ui/e;", "modifier", "", "enabled", "Li1/nd;", "colors", "Lkotlin/Function2;", "Lj2/f;", "Lh2/e;", "", "Lkotlin/ExtensionFunctionType;", "drawStopIndicator", "Lkotlin/Function3;", "Landroidx/compose/ui/graphics/i0;", "drawTick", "thumbTrackGapSize", "trackInsideCornerSize", "enableCornerShrinking", "isCentered", "k", "(Li1/he;FLandroidx/compose/ui/e;ZLi1/nd;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFZZLn1/m;II)V", "", "tickFractions", "", "activeRangeStart", "activeRangeEnd", "inactiveTrackColor", "activeTrackColor", "inactiveTickColor", "activeTickColor", "startThumbWidth", "startThumbHeight", "endThumbWidth", "endThumbHeight", "isRangeSlider", "Ld0/j1;", "orientation", "u", "(Lj2/f;[FFFJJJJFFFFFFFLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ZZLd0/j1;Z)V", "offset", "Lh2/k;", "size", "color", "startCornerRadius", "endCornerRadius", "v", "(Lj2/f;Ld0/j1;JJJFF)V", "r", "(Ln1/m;I)Li1/nd;", "thumbColor", "disabledThumbColor", "disabledActiveTrackColor", "disabledActiveTickColor", "disabledInactiveTrackColor", "disabledInactiveTickColor", "s", "(JJJJJJJJJJLn1/m;III)Li1/nd;", "Lf0/m;", "interactionSource", "Lx3/k;", "thumbSize", "h", "(Lf0/m;Landroidx/compose/ui/e;Li1/nd;ZJLn1/m;II)V", "j", "(Li1/he;Landroidx/compose/ui/e;ZLi1/nd;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLn1/m;II)V", "t", "(Lj2/f;JFJ)V", "b", "F", "getTrackStopIndicatorSize-D9Ej5fM", "()F", "TrackStopIndicatorSize", "c", "x", "TickSize", "Landroidx/compose/ui/graphics/k1;", "d", "Landroidx/compose/ui/graphics/k1;", "trackPath", "Li1/e2;", "w", "(Li1/e2;)Li1/nd;", "defaultSliderColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 12 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 13 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n+ 14 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 15 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 16 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,3223:1\n1#2:3224\n1282#3,6:3225\n1282#3,6:3231\n1282#3,6:3238\n1282#3,6:3244\n1282#3,6:3252\n1282#3,6:3258\n1282#3,6:3264\n1282#3,6:3270\n1282#3,6:3276\n1282#3,6:3282\n1282#3,6:3288\n1282#3,6:3294\n1282#3,6:3300\n1282#3,6:3306\n1282#3,6:3312\n1282#3,6:3318\n1282#3,6:3324\n1282#3,6:3330\n1282#3,6:3336\n60#4:3237\n60#4:3250\n60#4:3251\n61#5:3342\n57#5:3345\n57#5:3353\n57#5:3364\n61#5:3371\n57#5:3385\n57#5:3413\n57#5:3420\n61#5:3423\n61#5:3429\n57#5:3461\n57#5:3472\n61#5:3479\n61#5:3486\n57#5:3502\n57#5:3527\n61#5:3530\n57#5:3536\n61#5:3539\n57#5:3552\n57#5:3621\n61#5:3624\n61#5:3627\n70#6:3343\n60#6:3346\n70#6:3349\n60#6:3352\n60#6:3354\n53#6,3:3357\n53#6,3:3361\n60#6:3365\n53#6,3:3368\n70#6:3372\n53#6,3:3375\n60#6:3379\n53#6,3:3382\n60#6:3386\n70#6:3389\n53#6,3:3391\n70#6:3395\n53#6,3:3398\n53#6,3:3402\n53#6,3:3406\n53#6,3:3410\n60#6:3414\n53#6,3:3417\n60#6:3421\n70#6:3424\n53#6,3:3426\n70#6:3430\n53#6,3:3433\n60#6:3437\n53#6,3:3440\n70#6:3444\n53#6,3:3447\n70#6:3451\n53#6,3:3454\n53#6,3:3458\n60#6:3462\n53#6,3:3465\n53#6,3:3469\n60#6:3473\n53#6,3:3476\n70#6:3480\n53#6,3:3483\n70#6:3487\n53#6,3:3490\n60#6:3496\n53#6,3:3499\n60#6:3503\n70#6:3506\n53#6,3:3508\n70#6:3512\n53#6,3:3515\n53#6,3:3520\n53#6,3:3524\n60#6:3528\n70#6:3531\n53#6,3:3533\n60#6:3537\n70#6:3540\n53#6,3:3542\n70#6:3546\n53#6,3:3549\n60#6:3553\n70#6:3556\n53#6,3:3558\n60#6:3562\n60#6:3565\n70#6:3568\n53#6,3:3571\n60#6:3575\n60#6:3578\n70#6:3581\n53#6,3:3584\n60#6:3610\n70#6:3613\n53#6,3:3615\n60#6:3622\n70#6:3625\n70#6:3628\n22#7:3344\n22#7:3350\n22#7:3355\n22#7:3366\n22#7:3373\n22#7:3380\n22#7:3387\n22#7:3396\n22#7:3415\n22#7:3422\n22#7:3431\n22#7:3438\n22#7:3445\n22#7:3452\n22#7:3463\n22#7:3474\n22#7:3481\n22#7:3488\n22#7:3497\n22#7:3504\n22#7:3513\n22#7:3529\n22#7:3538\n22#7:3547\n22#7:3554\n22#7:3563\n22#7:3566\n22#7:3569\n22#7:3576\n22#7:3579\n22#7:3582\n22#7:3611\n22#7:3623\n22#7:3626\n22#7:3629\n113#8:3347\n69#9:3348\n65#9:3351\n65#9:3378\n69#9:3388\n69#9:3394\n65#9:3436\n69#9:3443\n69#9:3450\n65#9:3495\n69#9:3505\n69#9:3511\n69#9:3545\n69#9:3555\n65#9:3561\n65#9:3564\n69#9:3567\n65#9:3574\n65#9:3577\n69#9:3580\n65#9:3609\n69#9:3612\n30#10:3356\n30#10:3360\n30#10:3381\n30#10:3390\n30#10:3397\n30#10:3401\n30#10:3405\n30#10:3409\n30#10:3439\n30#10:3446\n30#10:3453\n30#10:3457\n30#10:3464\n30#10:3468\n30#10:3498\n30#10:3507\n30#10:3514\n30#10:3548\n30#10:3557\n30#10:3570\n30#10:3583\n30#10:3614\n33#11:3367\n33#11:3374\n33#11:3416\n33#11:3425\n33#11:3432\n33#11:3475\n33#11:3482\n33#11:3489\n33#11:3532\n33#11:3541\n13524#12,2:3493\n13526#12:3518\n10673#12:3587\n10923#12,3:3588\n10926#12,3:3598\n33#13:3519\n33#13:3523\n381#14,7:3591\n216#15:3601\n217#15:3620\n150#16,3:3602\n34#16,4:3605\n39#16:3618\n153#16:3619\n*S KotlinDebug\n*F\n+ 1 Slider.kt\nandroidx/compose/material3/SliderDefaults\n*L\n1214#1:3225,6\n1215#1:3231,6\n1267#1:3238,6\n1268#1:3244,6\n1324#1:3252,6\n1435#1:3258,6\n1442#1:3264,6\n1491#1:3270,6\n1498#1:3276,6\n1545#1:3282,6\n1552#1:3288,6\n1602#1:3294,6\n1623#1:3300,6\n1723#1:3306,6\n1730#1:3312,6\n1774#1:3318,6\n1781#1:3324,6\n1818#1:3330,6\n1829#1:3336,6\n1230#1:3237\n1284#1:3250\n1286#1:3251\n1885#1:3342\n1885#1:3345\n1942#1:3353\n1948#1:3364\n1950#1:3371\n1964#1:3385\n1997#1:3413\n1999#1:3420\n1999#1:3423\n2001#1:3429\n2051#1:3461\n2058#1:3472\n2060#1:3479\n2062#1:3486\n2102#1:3502\n2127#1:3527\n2127#1:3530\n2135#1:3536\n2135#1:3539\n1327#1:3552\n1627#1:3621\n1629#1:3624\n1832#1:3627\n1885#1:3343\n1885#1:3346\n1922#1:3349\n1922#1:3352\n1942#1:3354\n1942#1:3357,3\n1944#1:3361,3\n1948#1:3365\n1948#1:3368,3\n1950#1:3372\n1950#1:3375,3\n1962#1:3379\n1962#1:3382,3\n1964#1:3386\n1964#1:3389\n1964#1:3391,3\n1966#1:3395\n1966#1:3398,3\n1989#1:3402,3\n1991#1:3406,3\n1993#1:3410,3\n1997#1:3414\n1997#1:3417,3\n1999#1:3421\n1999#1:3424\n1999#1:3426,3\n2001#1:3430\n2001#1:3433,3\n2013#1:3437\n2013#1:3440,3\n2015#1:3444\n2015#1:3447,3\n2017#1:3451\n2017#1:3454,3\n2049#1:3458,3\n2051#1:3462\n2051#1:3465,3\n2053#1:3469,3\n2058#1:3473\n2058#1:3476,3\n2060#1:3480\n2060#1:3483,3\n2062#1:3487\n2062#1:3490,3\n2100#1:3496\n2100#1:3499,3\n2102#1:3503\n2102#1:3506\n2102#1:3508,3\n2104#1:3512\n2104#1:3515,3\n2122#1:3520,3\n2123#1:3524,3\n2127#1:3528\n2127#1:3531\n2127#1:3533,3\n2135#1:3537\n2135#1:3540\n2135#1:3542,3\n1326#1:3546\n1326#1:3549,3\n1327#1:3553\n1327#1:3556\n1327#1:3558,3\n1335#1:3562\n1336#1:3565\n1337#1:3568\n1334#1:3571,3\n1342#1:3575\n1343#1:3578\n1344#1:3581\n1341#1:3584,3\n1361#1:3610\n1361#1:3613\n1361#1:3615,3\n1627#1:3622\n1629#1:3625\n1832#1:3628\n1885#1:3344\n1922#1:3350\n1942#1:3355\n1948#1:3366\n1950#1:3373\n1962#1:3380\n1964#1:3387\n1966#1:3396\n1997#1:3415\n1999#1:3422\n2001#1:3431\n2013#1:3438\n2015#1:3445\n2017#1:3452\n2051#1:3463\n2058#1:3474\n2060#1:3481\n2062#1:3488\n2100#1:3497\n2102#1:3504\n2104#1:3513\n2127#1:3529\n2135#1:3538\n1326#1:3547\n1327#1:3554\n1335#1:3563\n1336#1:3566\n1337#1:3569\n1342#1:3576\n1343#1:3579\n1344#1:3582\n1361#1:3611\n1627#1:3623\n1629#1:3626\n1832#1:3629\n1913#1:3347\n1922#1:3348\n1922#1:3351\n1962#1:3378\n1964#1:3388\n1966#1:3394\n2013#1:3436\n2015#1:3443\n2017#1:3450\n2100#1:3495\n2102#1:3505\n2104#1:3511\n1326#1:3545\n1327#1:3555\n1335#1:3561\n1336#1:3564\n1337#1:3567\n1342#1:3574\n1343#1:3577\n1344#1:3580\n1361#1:3609\n1361#1:3612\n1942#1:3356\n1944#1:3360\n1962#1:3381\n1964#1:3390\n1966#1:3397\n1989#1:3401\n1991#1:3405\n1993#1:3409\n2013#1:3439\n2015#1:3446\n2017#1:3453\n2049#1:3457\n2051#1:3464\n2053#1:3468\n2100#1:3498\n2102#1:3507\n2104#1:3514\n1326#1:3548\n1327#1:3557\n1334#1:3570\n1341#1:3583\n1361#1:3614\n1948#1:3367\n1950#1:3374\n1997#1:3416\n1999#1:3425\n2001#1:3432\n2058#1:3475\n2060#1:3482\n2062#1:3489\n2127#1:3532\n2135#1:3541\n2080#1:3493,2\n2080#1:3518\n1355#1:3587\n1355#1:3588,3\n1355#1:3598,3\n2122#1:3519\n2123#1:3523\n1355#1:3591,7\n1359#1:3601\n1359#1:3620\n1361#1:3602,3\n1361#1:3605,4\n1361#1:3618\n1361#1:3619\n*E\n"})
public final class wd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final wd f15589a = new wd();

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private static final float TrackStopIndicatorSize;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static final float TickSize;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final k1 trackPath;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SliderDefaults$Thumb$1$1", f = "Slider.kt", i = {}, l = {1216}, m = "invokeSuspend", n = {}, s = {})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        int f15593o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        final /* synthetic */ m f15594p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        final /* synthetic */ SnapshotStateList<j> f15595q;

        /* JADX INFO: renamed from: i1.wd$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class C0190a<T> implements zm0.j {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ SnapshotStateList<j> f15596a;

            C0190a(SnapshotStateList<j> snapshotStateList) {
                this.f15596a = snapshotStateList;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(j jVar, Continuation<? super Unit> continuation) {
                if (jVar instanceof o.b) {
                    this.f15596a.add(jVar);
                } else if (jVar instanceof o.c) {
                    this.f15596a.remove(((o.c) jVar).getPress());
                } else if (jVar instanceof o.a) {
                    this.f15596a.remove(((o.a) jVar).getPress());
                } else if (jVar instanceof f0.b) {
                    this.f15596a.add(jVar);
                } else if (jVar instanceof c) {
                    this.f15596a.remove(((c) jVar).getStart());
                } else if (jVar instanceof f0.a) {
                    this.f15596a.remove(((f0.a) jVar).getStart());
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(m mVar, SnapshotStateList<j> snapshotStateList, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15594p = mVar;
            this.f15595q = snapshotStateList;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15594p, this.f15595q, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i6 = this.f15593o;
            if (i6 == 0) {
                ResultKt.throwOnFailure(obj);
                i<j> iVarC = this.f15594p.c();
                C0190a c0190a = new C0190a(this.f15595q);
                this.f15593o = 1;
                if (iVarC.collect(c0190a, this) == coroutine_suspended) {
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
    static final class b implements Function3<f, e, i0, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f15597a = new b();

        b() {
        }

        public final void a(f fVar, long j6, long j7) {
            wd wdVar = wd.f15589a;
            wdVar.t(fVar, j6, wdVar.x(), j7);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((f) obj, ((e) obj2).getPackedValue(), ((i0) obj3).getValue());
            return Unit.INSTANCE;
        }
    }

    static {
        m1.p0 p0Var = m1.p0.f18633a;
        TrackStopIndicatorSize = p0Var.o();
        TickSize = p0Var.o();
        trackPath = s.a();
    }

    private wd() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(wd wdVar, m mVar, androidx.compose.ui.e eVar, nd ndVar, boolean z5, long j6, int i6, int i7, p008n1.m mVar2, int i8) {
        wdVar.h(mVar, eVar, ndVar, z5, j6, mVar2, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    private final void k(final he heVar, final float f6, final androidx.compose.ui.e eVar, final boolean z5, final nd ndVar, final Function2<? super f, ? super e, Unit> function2, final Function3<? super f, ? super e, ? super i0, Unit> function3, final float f7, final float f8, final boolean z6, final boolean z7, p008n1.m mVar, final int i6, final int i7) {
        int i8;
        int i9;
        p008n1.m mVar2;
        androidx.compose.ui.e eVarI;
        androidx.compose.ui.e eVar2;
        p008n1.m mVarA = mVar.A(133396521);
        if ((i6 & 6) == 0) {
            i8 = (mVarA.P(heVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        if ((i6 & 48) == 0) {
            i8 |= mVarA.u(f6) ? 32 : 16;
        }
        if ((i6 & 384) == 0) {
            i8 |= mVarA.changed(eVar) ? 256 : 128;
        }
        if ((i6 & 3072) == 0) {
            i8 |= mVarA.t(z5) ? 2048 : 1024;
        }
        if ((i6 & 24576) == 0) {
            i8 |= mVarA.changed(ndVar) ? 16384 : 8192;
        }
        if ((196608 & i6) == 0) {
            i8 |= mVarA.P(function2) ? 131072 : 65536;
        }
        if ((1572864 & i6) == 0) {
            i8 |= mVarA.P(function3) ? 1048576 : 524288;
        }
        if ((i6 & 12582912) == 0) {
            i8 |= mVarA.u(f7) ? 8388608 : 4194304;
        }
        if ((i6 & 100663296) == 0) {
            i8 |= mVarA.u(f8) ? 67108864 : 33554432;
        }
        if ((i6 & 805306368) == 0) {
            i8 |= mVarA.t(z6) ? 536870912 : 268435456;
        }
        if ((i7 & 6) == 0) {
            i9 = i7 | (mVarA.t(z7) ? 4 : 2);
        } else {
            i9 = i7;
        }
        if (mVarA.e(((i8 & 306783379) == 306783378 && (i9 & 3) == 2) ? false : true, i8 & 1)) {
            if (w.P()) {
                w.Y(133396521, i8, i9, "androidx.compose.material3.SliderDefaults.TrackImpl (Slider.kt:1587)");
            }
            int i10 = i8;
            final long jD = ndVar.d(z5, false);
            final long jD2 = ndVar.d(z5, true);
            final long jC = ndVar.c(z5, false);
            int i11 = i9;
            final long jC2 = ndVar.c(z5, true);
            if (heVar.getOrientation() == j1.Vertical) {
                eVarI = i3.d(i3.w(eVar, de.x()), 0.0f, 1, null);
                if (heVar.getReverseVerticalDirection()) {
                    eVarI = l.b(eVarI, 1.0f, -1.0f);
                }
            } else {
                eVarI = i3.i(i3.h(eVar, 0.0f, 1, null), de.x());
            }
            androidx.compose.ui.e.Companion companion = androidx.compose.ui.e.INSTANCE;
            int i12 = i10 & 112;
            boolean zP = (i12 == 32) | mVarA.P(heVar);
            Object objN = mVarA.N();
            if (zP || objN == p008n1.m.INSTANCE.a()) {
                objN = new Function3() { // from class: i1.sd
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return wd.l(f6, heVar, (androidx.compose.ui.layout.m) obj, (c0) obj2, (b) obj3);
                    }
                };
                mVarA.G(objN);
            }
            androidx.compose.ui.e eVarThen = eVarI.then(androidx.compose.ui.layout.j.a(companion, (Function3) objN));
            boolean zP2 = (i12 == 32) | mVarA.P(heVar) | mVarA.x(jD) | mVarA.x(jD2) | mVarA.x(jC) | mVarA.x(jC2) | ((i10 & 29360128) == 8388608) | ((i10 & 234881024) == 67108864) | ((i10 & 458752) == 131072) | ((i10 & 3670016) == 1048576) | ((i10 & 1879048192) == 536870912) | ((i11 & 14) == 4);
            Object objN2 = mVarA.N();
            if (zP2 || objN2 == p008n1.m.INSTANCE.a()) {
                eVar2 = eVarThen;
                Function1 function1 = new Function1() { // from class: i1.td
                    public final Object invoke(Object obj) {
                        return wd.n(f6, heVar, jD, jD2, jC, jC2, f7, f8, function2, function3, z6, z7, (f) obj);
                    }
                };
                mVar2 = mVarA;
                mVar2.G(function1);
                objN2 = function1;
            } else {
                eVar2 = eVarThen;
                mVar2 = mVarA;
            }
            androidx.compose.foundation.w.b(eVar2, (Function1) objN2, mVar2, 0);
            if (w.P()) {
                w.X();
            }
        } else {
            mVar2 = mVarA;
            mVar2.n();
        }
        w3 w3VarC = mVar2.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.ud
                public final Object invoke(Object obj, Object obj2) {
                    return wd.o(this.f15354a, heVar, f6, eVar, z5, ndVar, function2, function3, f7, f8, z6, z7, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e0 l(float f6, he heVar, androidx.compose.ui.layout.m mVar, c0 c0Var, x3.b bVar) {
        int iR1;
        final v vVarU0 = c0Var.u0(bVar.getValue());
        if (h.j(f6, h.INSTANCE.c())) {
            iR1 = heVar.getOrientation() == j1.Vertical ? vVarU0.getWidth() / 2 : vVarU0.getHeight() / 2;
        } else {
            iR1 = mVar.r1(f6);
        }
        return mVar.E1(vVarU0.getWidth(), vVarU0.getHeight(), MapsKt.mapOf(TuplesKt.to(de.w(), Integer.valueOf(iR1))), new Function1() { // from class: i1.vd
            public final Object invoke(Object obj) {
                return wd.m(vVarU0, (v.a) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m(v vVar, v.a aVar) {
        v.a.K(aVar, vVar, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n(float f6, he heVar, long j6, long j7, long j8, long j9, float f7, float f8, Function2 function2, Function3 function3, boolean z5, boolean z6, f fVar) {
        float fT1;
        if (h.j(f6, h.INSTANCE.c())) {
            fT1 = (heVar.getOrientation() == j1.Vertical ? Float.intBitsToFloat((int) (fVar.b() >> 32)) : Float.intBitsToFloat((int) (fVar.b() & 4294967295L))) / 2;
        } else {
            fT1 = fVar.T1(f6);
        }
        f15589a.u(fVar, heVar.getTickFractions(), 0.0f, heVar.j(), j6, j7, j8, j9, fVar.v0(0), fVar.v0(0), fVar.v0(heVar.t()), fVar.v0(heVar.s()), f7, f8, fVar.w0(fT1), function2, function3, false, z5, heVar.getOrientation(), z6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(wd wdVar, he heVar, float f6, androidx.compose.ui.e eVar, boolean z5, nd ndVar, Function2 function2, Function3 function3, float f7, float f8, boolean z6, boolean z7, int i6, int i7, p008n1.m mVar, int i8) {
        wdVar.k(heVar, f6, eVar, z5, ndVar, function2, function3, f7, f8, z6, z7, mVar, b3.a(i6 | 1), b3.a(i7));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(nd ndVar, boolean z5, f fVar, e eVar) {
        wd wdVar = f15589a;
        long jD = ndVar.d(z5, true);
        wdVar.t(fVar, eVar.getPackedValue(), TrackStopIndicatorSize, jD);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(wd wdVar, he heVar, androidx.compose.ui.e eVar, boolean z5, nd ndVar, Function2 function2, Function3 function3, float f6, float f7, int i6, int i7, p008n1.m mVar, int i8) {
        wdVar.j(heVar, eVar, z5, ndVar, function2, function3, f6, f7, mVar, b3.a(i6 | 1), i7);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0269  */
    /* JADX WARN: Code duplicated, block: B:184:0x0408  */
    /* JADX WARN: Code duplicated, block: B:213:0x050d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0126  */
    private final void u(f fVar, float[] fArr, float f6, float f7, long j6, long j7, long j8, long j9, float f8, float f9, float f10, float f11, float f12, float f13, float f14, Function2<? super f, ? super e, Unit> function2, Function3<? super f, ? super e, ? super i0, Unit> function3, boolean z5, boolean z6, j1 j1Var, boolean z7) {
        float f15;
        float f16;
        boolean z8;
        long jE;
        long jD;
        float f17;
        float f18;
        long jE2;
        float f19;
        float f20;
        float f21;
        ClosedFloatingPointRange closedFloatingPointRange;
        ClosedFloatingPointRange closedFloatingPointRange2;
        long jE3;
        long jE4;
        long jD2;
        long jE5;
        long jD3;
        long jE6;
        float fT1;
        float fT2;
        float fT3;
        boolean z9 = j1Var == j1.Vertical;
        boolean z10 = fVar.getLayoutDirection() == t.Rtl;
        boolean z11 = z10 && !z9;
        float fT4 = fVar.T1(f14);
        long jB = fVar.b();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (z9 ? jB & 4294967295L : jB >> 32));
        boolean z12 = Intrinsics.areEqual(f6, ArraysKt.firstOrNull(fArr)) || Intrinsics.areEqual(f6, ArraysKt.lastOrNull(fArr));
        float f22 = ((fArr.length == 0) || (Intrinsics.areEqual(f7, ArraysKt.firstOrNull(fArr)) || Intrinsics.areEqual(f7, ArraysKt.lastOrNull(fArr)))) ? 0.0f + ((fIntBitsToFloat - 0.0f) * f7) : (((fIntBitsToFloat - 0.0f) - (2 * fT4)) * f7) + 0.0f + fT4;
        float f23 = ((fArr.length == 0) || z12) ? 0.0f + ((fIntBitsToFloat - 0.0f) * f6) : (((fIntBitsToFloat - 0.0f) - (2 * fT4)) * f6) + 0.0f + fT4;
        float fT5 = fVar.T1(f13);
        if (h.g(f12, h.h(0)) > 0) {
            if (z9) {
                float f24 = 2;
                fT1 = (fVar.T1(f9) / f24) + fVar.T1(f12);
                fT2 = fVar.T1(f11) / f24;
                fT3 = fVar.T1(f12);
            } else {
                float f25 = 2;
                fT1 = (fVar.T1(f8) / f25) + fVar.T1(f12);
                fT2 = fVar.T1(f10) / f25;
                fT3 = fVar.T1(f12);
            }
            f15 = fT1;
            f16 = fT2 + fT3;
        } else {
            f15 = 0.0f;
            f16 = 0.0f;
        }
        long jI0 = fVar.I0();
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (z9 ? jI0 & 4294967295L : jI0 >> 32));
        float f26 = f15 + 0.0f;
        if (z6) {
            if (!(fArr.length == 0)) {
                f26 += fT4;
            }
        } else {
            f26 += fT4;
        }
        float fMin = z7 ? Math.min(f22, fIntBitsToFloat2) : f23;
        if ((z7 || z5) && fMin > f26) {
            float f27 = z11 ? fT5 : fT4;
            float f28 = z11 ? fT4 : fT5;
            float f29 = fMin - f15;
            if (z11) {
                z8 = true;
                jE = e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)) - f29)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            } else {
                z8 = true;
                jE = e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            }
            if (z9) {
                jD = k.d((((long) Float.floatToRawIntBits(f29 - 0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)))) << 32));
            } else {
                jD = k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(f29 - 0.0f)) << 32));
            }
            f17 = fIntBitsToFloat2;
            f18 = f22;
            v(fVar, j1Var, jE, jD, j6, f27, f28);
            if (z9) {
                jE2 = e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fT4 + 0.0f)) & 4294967295L));
            } else if (z10) {
                jE2 = e.e((((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (fVar.b() >> 32)) - 0.0f) - fT4)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L));
            } else {
                jE2 = e.e((((long) Float.floatToRawIntBits(fT4 + 0.0f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L));
            }
            if (function2 != null) {
                function2.invoke(fVar, e.d(jE2));
                Unit unit = Unit.INSTANCE;
            }
        } else {
            f17 = fIntBitsToFloat2;
            f18 = f22;
            z8 = true;
        }
        float f30 = fIntBitsToFloat - f16;
        if (z6) {
            if (!(fArr.length == 0 ? z8 : false)) {
                f30 -= fT4;
            }
        } else {
            f30 -= fT4;
        }
        float fMax = z7 ? Math.max(f18, f17) : f18;
        if (fMax < f30) {
            float f31 = z11 ? fT4 : fT5;
            float f32 = z11 ? fT5 : fT4;
            float f33 = fMax + f16;
            float f34 = fIntBitsToFloat - f33;
            if (z9) {
                jE5 = e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f33)) & 4294967295L));
            } else if (z10) {
                jE5 = e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            } else {
                jE5 = e.e((((long) Float.floatToRawIntBits(f33)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            }
            if (z9) {
                jD3 = k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f34)) & 4294967295L));
            } else if (!z10 || z5) {
                jD3 = k.d((((long) Float.floatToRawIntBits(f34)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)))) & 4294967295L));
            } else {
                jD3 = k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)) - f33)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)))) & 4294967295L));
            }
            v(fVar, j1Var, jE5, jD3, j6, f31, f32);
            if (z9) {
                jE6 = e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat - fT4)) & 4294967295L));
            } else if (z10) {
                jE6 = e.e((((long) Float.floatToRawIntBits(fT4)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L));
            } else {
                jE6 = e.e((((long) Float.floatToRawIntBits(fIntBitsToFloat - fT4)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L));
            }
            if (function2 != null) {
                function2.invoke(fVar, e.d(jE6));
                Unit unit2 = Unit.INSTANCE;
            }
        }
        if (z7) {
            f19 = fMin + (fMin < f17 ? f15 : 0.0f);
        } else {
            f19 = z5 ? f23 + f15 : 0.0f;
        }
        if (z7) {
            f20 = fMax - (fMax > f17 ? f16 : 0.0f);
        } else {
            f20 = f18 - f16;
        }
        float f35 = (z11 || z7 || z5) ? fT5 : fT4;
        float f36 = (!z11 || z7 || z5) ? fT5 : fT4;
        float f37 = (!z11 || z7 || z5) ? f20 - f19 : f20;
        if (z6) {
            if (fArr.length == 0 ? z8 : false) {
                f21 = 0.0f;
            } else {
                f21 = f35;
            }
        } else {
            f21 = f35;
        }
        if (f37 > f21) {
            if (z9) {
                jE4 = e.e((((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f19)) & 4294967295L));
            } else if (z10) {
                jE4 = e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)) - f20)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            } else {
                jE4 = e.e((((long) Float.floatToRawIntBits(f19)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
            }
            long j10 = jE4;
            if (z9) {
                jD2 = k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f37)) & 4294967295L));
            } else if (!z10 || z7 || z5) {
                jD2 = k.d((((long) Float.floatToRawIntBits(f37)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)))) & 4294967295L));
            } else {
                jD2 = k.d((((long) Float.floatToRawIntBits(f20)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() & 4294967295L)))) & 4294967295L));
            }
            v(fVar, j1Var, j10, jD2, j7, f35, f36);
        }
        float f38 = 0.0f + fT4;
        float f39 = fIntBitsToFloat - fT4;
        ClosedFloatingPointRange closedFloatingPointRangeRangeTo = RangesKt.rangeTo(f19, f20);
        ClosedFloatingPointRange closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(f17 - f16, f17 + f16);
        ClosedFloatingPointRange closedFloatingPointRangeRangeTo3 = RangesKt.rangeTo(f23 - f15, f23 + f15);
        ClosedFloatingPointRange closedFloatingPointRangeRangeTo4 = RangesKt.rangeTo(f18 - f16, f18 + f16);
        int length = fArr.length;
        int i6 = 0;
        int i7 = 0;
        while (i7 < length) {
            float f40 = fArr[i7];
            int i8 = i6 + 1;
            if (function2 == null || !(((z7 || z5) && i6 == 0) || i6 == fArr.length - 1)) {
                float fB = z3.c.b(f38, f39, f40);
                if ((z7 && closedFloatingPointRangeRangeTo2.contains(Float.valueOf(fB))) || ((z5 && closedFloatingPointRangeRangeTo3.contains(Float.valueOf(fB))) || closedFloatingPointRangeRangeTo4.contains(Float.valueOf(fB)))) {
                    closedFloatingPointRange = closedFloatingPointRangeRangeTo2;
                    closedFloatingPointRange2 = closedFloatingPointRangeRangeTo3;
                } else {
                    if (z9) {
                        closedFloatingPointRange = closedFloatingPointRangeRangeTo2;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo3;
                        jE3 = e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L));
                    } else {
                        closedFloatingPointRange = closedFloatingPointRangeRangeTo2;
                        closedFloatingPointRange2 = closedFloatingPointRangeRangeTo3;
                        if (z10) {
                            jE3 = e.e((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.b() >> 32)) - fB)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L));
                        } else {
                            jE3 = e.e((((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (fVar.I0() & 4294967295L)))) & 4294967295L));
                        }
                    }
                    function3.invoke(fVar, e.d(jE3), i0.m(closedFloatingPointRangeRangeTo.contains(Float.valueOf(fB)) ? j9 : j8));
                }
            } else {
                closedFloatingPointRange = closedFloatingPointRangeRangeTo2;
                closedFloatingPointRange2 = closedFloatingPointRangeRangeTo3;
            }
            i7++;
            closedFloatingPointRangeRangeTo2 = closedFloatingPointRange;
            closedFloatingPointRangeRangeTo3 = closedFloatingPointRange2;
            i6 = i8;
        }
    }

    private final void v(f fVar, j1 j1Var, long j6, long j7, long j8, float f6, float f7) {
        h2.i iVarC;
        long jB = h2.a.b((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L));
        long jB2 = h2.a.b((((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
        if (j1Var == j1.Vertical) {
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j7 >> 32));
            iVarC = h2.j.c(h2.h.c(j6, k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j7 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32))), jB, jB, jB2, jB2);
        } else {
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j7 >> 32));
            iVarC = h2.j.c(h2.h.c(j6, k.d((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j7 & 4294967295L)))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat2) << 32))), jB, jB2, jB2, jB);
        }
        k1 k1Var = trackPath;
        k1.r(k1Var, iVarC, null, 2, null);
        f.f1(fVar, k1Var, j8, 0.0f, null, null, 0, 60, null);
        k1Var.f();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0136  */
    /* JADX WARN: Code duplicated, block: B:105:0x013c  */
    /* JADX WARN: Code duplicated, block: B:108:0x014f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0165  */
    /* JADX WARN: Code duplicated, block: B:112:0x018c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0194  */
    /* JADX WARN: Code duplicated, block: B:118:0x019f  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x0049  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009c  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00dd A[PHI: r4 r9 r10 r12
  0x00dd: PHI (r4v29 int) = (r4v19 int), (r4v17 int), (r4v30 int) binds: [B:89:0x00f8, B:79:0x00d9, B:80:0x00db] A[DONT_GENERATE, DONT_INLINE]
  0x00dd: PHI (r9v8 androidx.compose.ui.e) = (r9v5 androidx.compose.ui.e), (r9v2 androidx.compose.ui.e), (r9v2 androidx.compose.ui.e) binds: [B:89:0x00f8, B:79:0x00d9, B:80:0x00db] A[DONT_GENERATE, DONT_INLINE]
  0x00dd: PHI (r10v12 i1.nd) = (r10v9 i1.nd), (r10v6 i1.nd), (r10v6 i1.nd) binds: [B:89:0x00f8, B:79:0x00d9, B:80:0x00db] A[DONT_GENERATE, DONT_INLINE]
  0x00dd: PHI (r12v7 boolean) = (r12v4 boolean), (r12v2 boolean), (r12v2 boolean) binds: [B:89:0x00f8, B:79:0x00d9, B:80:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:93:0x0109  */
    /* JADX WARN: Code duplicated, block: B:96:0x011e  */
    public final void h(@NotNull final m mVar, @Nullable androidx.compose.ui.e eVar, @Nullable nd ndVar, boolean z5, long j6, @Nullable p008n1.m mVar2, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        nd ndVar2;
        int i9;
        boolean z6;
        int i10;
        int i11;
        long j7;
        int i12;
        int i13;
        boolean z7;
        final long j8;
        final nd ndVar3;
        final boolean z8;
        w3 w3VarC;
        long j9;
        Object objN;
        p008n1.m.Companion companion;
        SnapshotStateList snapshotStateList;
        boolean z9;
        Object objN2;
        int i14;
        long jF;
        p008n1.m mVarA = mVar2.A(-290277409);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.changed(mVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i15 = i7 & 2;
        if (i15 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            if ((i6 & 384) == 0) {
                if ((i7 & 4) == 0) {
                    ndVar2 = ndVar;
                    int i16 = mVarA.changed(ndVar2) ? 256 : 128;
                    i8 |= i16;
                } else {
                    ndVar2 = ndVar;
                }
                i8 |= i16;
            } else {
                ndVar2 = ndVar;
            }
            i9 = i7 & 8;
            if (i9 != 0) {
                if ((i6 & 3072) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i10 = 2048;
                    } else {
                        i10 = 1024;
                    }
                    i8 |= i10;
                }
                i11 = i7 & 16;
                if (i11 != 0) {
                    if ((i6 & 24576) == 0) {
                        j7 = j6;
                        if (mVarA.x(j7)) {
                            i12 = 16384;
                        } else {
                            i12 = 8192;
                        }
                        i8 |= i12;
                    }
                    if ((i7 & 32) != 0) {
                        i8 |= 196608;
                    } else if ((i6 & 196608) == 0) {
                        if (mVarA.changed(this)) {
                            i13 = 131072;
                        } else {
                            i13 = 65536;
                        }
                        i8 |= i13;
                    }
                    if ((i8 & 74899) != 74898) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (mVarA.e(z7, i8 & 1)) {
                        mVarA.Q();
                        if ((i6 & 1) != 0 || mVarA.p()) {
                            if (i15 != 0) {
                                eVar2 = androidx.compose.ui.e.INSTANCE;
                            }
                            if ((i7 & 4) != 0) {
                                nd ndVarR = r(mVarA, (i8 >> 15) & 14);
                                i8 &= -897;
                                ndVar2 = ndVarR;
                            }
                            if (i9 != 0) {
                                z6 = true;
                            }
                            if (i11 != 0) {
                                j9 = de.f13064d;
                            }
                            mVarA.H();
                            if (w.P()) {
                                w.Y(-290277409, i8, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
                            }
                            objN = mVarA.N();
                            companion = p008n1.m.INSTANCE;
                            if (objN == companion.a()) {
                                objN = j4.f();
                                mVarA.G(objN);
                            }
                            snapshotStateList = (SnapshotStateList) objN;
                            int i17 = i8 & 14;
                            z9 = i17 == 4;
                            objN2 = mVarA.N();
                            if (z9 || objN2 == companion.a()) {
                                objN2 = new a(mVar, snapshotStateList, null);
                                mVarA.G(objN2);
                            }
                            Function0.g(mVar, (Function2) objN2, mVarA, i17);
                            if (snapshotStateList.isEmpty()) {
                                i14 = 2;
                                jF = j9;
                            } else {
                                i14 = 2;
                                jF = x3.k.f(j9, h.h(x3.k.j(j9) / 2), 0.0f, 2, null);
                            }
                            l3.a(androidx.compose.foundation.h.c(y0.b(i3.s(eVar2, jF), mVar, false, i14, null), ndVar2.b(z6), vc.i(m1.p0.f18633a.k(), mVarA, 6)), mVarA, 0);
                            if (w.P()) {
                                w.X();
                            }
                            j8 = j9;
                        } else {
                            mVarA.n();
                            if ((i7 & 4) != 0) {
                                i8 &= -897;
                            }
                        }
                        j9 = j7;
                        mVarA.H();
                        if (w.P()) {
                            w.Y(-290277409, i8, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
                        }
                        objN = mVarA.N();
                        companion = p008n1.m.INSTANCE;
                        if (objN == companion.a()) {
                            objN = j4.f();
                            mVarA.G(objN);
                        }
                        snapshotStateList = (SnapshotStateList) objN;
                        int i18 = i8 & 14;
                        if (i18 == 4) {
                        }
                        objN2 = mVarA.N();
                        if (z9) {
                            objN2 = new a(mVar, snapshotStateList, null);
                            mVarA.G(objN2);
                        } else {
                            objN2 = new a(mVar, snapshotStateList, null);
                            mVarA.G(objN2);
                        }
                        Function0.g(mVar, (Function2) objN2, mVarA, i18);
                        if (snapshotStateList.isEmpty()) {
                            i14 = 2;
                            jF = x3.k.f(j9, h.h(x3.k.j(j9) / 2), 0.0f, 2, null);
                        } else {
                            i14 = 2;
                            jF = j9;
                        }
                        l3.a(androidx.compose.foundation.h.c(y0.b(i3.s(eVar2, jF), mVar, false, i14, null), ndVar2.b(z6), vc.i(m1.p0.f18633a.k(), mVarA, 6)), mVarA, 0);
                        if (w.P()) {
                            w.X();
                        }
                        j8 = j9;
                    } else {
                        mVarA.n();
                        j8 = j7;
                    }
                    ndVar3 = ndVar2;
                    z8 = z6;
                    w3VarC = mVarA.C();
                    if (w3VarC != null) {
                        final androidx.compose.ui.e eVar3 = eVar2;
                        w3VarC.a(new Function2() { // from class: i1.rd
                            public final Object invoke(Object obj, Object obj2) {
                                return wd.i(this.f14874a, mVar, eVar3, ndVar3, z8, j8, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i8 |= 24576;
                j7 = j6;
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.changed(this)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i8 |= i13;
                }
                if ((i8 & 74899) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            nd ndVarR2 = r(mVarA, (i8 >> 15) & 14);
                            i8 &= -897;
                            ndVar2 = ndVarR2;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            j9 = de.f13064d;
                        } else {
                            j9 = j7;
                        }
                    } else {
                        if (i15 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            nd ndVarR3 = r(mVarA, (i8 >> 15) & 14);
                            i8 &= -897;
                            ndVar2 = ndVarR3;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            j9 = de.f13064d;
                        } else {
                            j9 = j7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-290277409, i8, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.f();
                        mVarA.G(objN);
                    }
                    snapshotStateList = (SnapshotStateList) objN;
                    int i19 = i8 & 14;
                    if (i19 == 4) {
                    }
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new a(mVar, snapshotStateList, null);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new a(mVar, snapshotStateList, null);
                        mVarA.G(objN2);
                    }
                    Function0.g(mVar, (Function2) objN2, mVarA, i19);
                    if (snapshotStateList.isEmpty()) {
                        i14 = 2;
                        jF = x3.k.f(j9, h.h(x3.k.j(j9) / 2), 0.0f, 2, null);
                    } else {
                        i14 = 2;
                        jF = j9;
                    }
                    l3.a(androidx.compose.foundation.h.c(y0.b(i3.s(eVar2, jF), mVar, false, i14, null), ndVar2.b(z6), vc.i(m1.p0.f18633a.k(), mVarA, 6)), mVarA, 0);
                    if (w.P()) {
                        w.X();
                    }
                    j8 = j9;
                } else {
                    mVarA.n();
                    j8 = j7;
                }
                ndVar3 = ndVar2;
                z8 = z6;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar4 = eVar2;
                    w3VarC.a(new Function2() { // from class: i1.rd
                        public final Object invoke(Object obj, Object obj2) {
                            return wd.i(this.f14874a, mVar, eVar4, ndVar3, z8, j8, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 3072;
            z6 = z5;
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    j7 = j6;
                    if (mVarA.x(j7)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.changed(this)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i8 |= i13;
                }
                if ((i8 & 74899) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            nd ndVarR4 = r(mVarA, (i8 >> 15) & 14);
                            i8 &= -897;
                            ndVar2 = ndVarR4;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            j9 = de.f13064d;
                        } else {
                            j9 = j7;
                        }
                    } else {
                        if (i15 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            nd ndVarR5 = r(mVarA, (i8 >> 15) & 14);
                            i8 &= -897;
                            ndVar2 = ndVarR5;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            j9 = de.f13064d;
                        } else {
                            j9 = j7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-290277409, i8, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.f();
                        mVarA.G(objN);
                    }
                    snapshotStateList = (SnapshotStateList) objN;
                    int i110 = i8 & 14;
                    if (i110 == 4) {
                    }
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new a(mVar, snapshotStateList, null);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new a(mVar, snapshotStateList, null);
                        mVarA.G(objN2);
                    }
                    Function0.g(mVar, (Function2) objN2, mVarA, i110);
                    if (snapshotStateList.isEmpty()) {
                        i14 = 2;
                        jF = x3.k.f(j9, h.h(x3.k.j(j9) / 2), 0.0f, 2, null);
                    } else {
                        i14 = 2;
                        jF = j9;
                    }
                    l3.a(androidx.compose.foundation.h.c(y0.b(i3.s(eVar2, jF), mVar, false, i14, null), ndVar2.b(z6), vc.i(m1.p0.f18633a.k(), mVarA, 6)), mVarA, 0);
                    if (w.P()) {
                        w.X();
                    }
                    j8 = j9;
                } else {
                    mVarA.n();
                    j8 = j7;
                }
                ndVar3 = ndVar2;
                z8 = z6;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar5 = eVar2;
                    w3VarC.a(new Function2() { // from class: i1.rd
                        public final Object invoke(Object obj, Object obj2) {
                            return wd.i(this.f14874a, mVar, eVar5, ndVar3, z8, j8, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            j7 = j6;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.changed(this)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i8 |= i13;
            }
            if ((i8 & 74899) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        nd ndVarR6 = r(mVarA, (i8 >> 15) & 14);
                        i8 &= -897;
                        ndVar2 = ndVarR6;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        j9 = de.f13064d;
                    } else {
                        j9 = j7;
                    }
                } else {
                    if (i15 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        nd ndVarR7 = r(mVarA, (i8 >> 15) & 14);
                        i8 &= -897;
                        ndVar2 = ndVarR7;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        j9 = de.f13064d;
                    } else {
                        j9 = j7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-290277409, i8, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
                }
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.f();
                    mVarA.G(objN);
                }
                snapshotStateList = (SnapshotStateList) objN;
                int i111 = i8 & 14;
                if (i111 == 4) {
                }
                objN2 = mVarA.N();
                if (z9) {
                    objN2 = new a(mVar, snapshotStateList, null);
                    mVarA.G(objN2);
                } else {
                    objN2 = new a(mVar, snapshotStateList, null);
                    mVarA.G(objN2);
                }
                Function0.g(mVar, (Function2) objN2, mVarA, i111);
                if (snapshotStateList.isEmpty()) {
                    i14 = 2;
                    jF = x3.k.f(j9, h.h(x3.k.j(j9) / 2), 0.0f, 2, null);
                } else {
                    i14 = 2;
                    jF = j9;
                }
                l3.a(androidx.compose.foundation.h.c(y0.b(i3.s(eVar2, jF), mVar, false, i14, null), ndVar2.b(z6), vc.i(m1.p0.f18633a.k(), mVarA, 6)), mVarA, 0);
                if (w.P()) {
                    w.X();
                }
                j8 = j9;
            } else {
                mVarA.n();
                j8 = j7;
            }
            ndVar3 = ndVar2;
            z8 = z6;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar6 = eVar2;
                w3VarC.a(new Function2() { // from class: i1.rd
                    public final Object invoke(Object obj, Object obj2) {
                        return wd.i(this.f14874a, mVar, eVar6, ndVar3, z8, j8, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        if ((i6 & 384) == 0) {
            if ((i7 & 4) == 0) {
                ndVar2 = ndVar;
                if (mVarA.changed(ndVar2)) {
                }
                i8 |= i16;
            } else {
                ndVar2 = ndVar;
            }
            i8 |= i16;
        } else {
            ndVar2 = ndVar;
        }
        i9 = i7 & 8;
        if (i9 != 0) {
            if ((i6 & 3072) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i10 = 2048;
                } else {
                    i10 = 1024;
                }
                i8 |= i10;
            }
            i11 = i7 & 16;
            if (i11 != 0) {
                if ((i6 & 24576) == 0) {
                    j7 = j6;
                    if (mVarA.x(j7)) {
                        i12 = 16384;
                    } else {
                        i12 = 8192;
                    }
                    i8 |= i12;
                }
                if ((i7 & 32) != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.changed(this)) {
                        i13 = 131072;
                    } else {
                        i13 = 65536;
                    }
                    i8 |= i13;
                }
                if ((i8 & 74899) != 74898) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0) {
                        if (i15 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            nd ndVarR8 = r(mVarA, (i8 >> 15) & 14);
                            i8 &= -897;
                            ndVar2 = ndVarR8;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            j9 = de.f13064d;
                        } else {
                            j9 = j7;
                        }
                    } else {
                        if (i15 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if ((i7 & 4) != 0) {
                            nd ndVarR9 = r(mVarA, (i8 >> 15) & 14);
                            i8 &= -897;
                            ndVar2 = ndVarR9;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if (i11 != 0) {
                            j9 = de.f13064d;
                        } else {
                            j9 = j7;
                        }
                    }
                    mVarA.H();
                    if (w.P()) {
                        w.Y(-290277409, i8, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
                    }
                    objN = mVarA.N();
                    companion = p008n1.m.INSTANCE;
                    if (objN == companion.a()) {
                        objN = j4.f();
                        mVarA.G(objN);
                    }
                    snapshotStateList = (SnapshotStateList) objN;
                    int i112 = i8 & 14;
                    if (i112 == 4) {
                    }
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new a(mVar, snapshotStateList, null);
                        mVarA.G(objN2);
                    } else {
                        objN2 = new a(mVar, snapshotStateList, null);
                        mVarA.G(objN2);
                    }
                    Function0.g(mVar, (Function2) objN2, mVarA, i112);
                    if (snapshotStateList.isEmpty()) {
                        i14 = 2;
                        jF = x3.k.f(j9, h.h(x3.k.j(j9) / 2), 0.0f, 2, null);
                    } else {
                        i14 = 2;
                        jF = j9;
                    }
                    l3.a(androidx.compose.foundation.h.c(y0.b(i3.s(eVar2, jF), mVar, false, i14, null), ndVar2.b(z6), vc.i(m1.p0.f18633a.k(), mVarA, 6)), mVarA, 0);
                    if (w.P()) {
                        w.X();
                    }
                    j8 = j9;
                } else {
                    mVarA.n();
                    j8 = j7;
                }
                ndVar3 = ndVar2;
                z8 = z6;
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    final androidx.compose.ui.e eVar7 = eVar2;
                    w3VarC.a(new Function2() { // from class: i1.rd
                        public final Object invoke(Object obj, Object obj2) {
                            return wd.i(this.f14874a, mVar, eVar7, ndVar3, z8, j8, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 24576;
            j7 = j6;
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.changed(this)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i8 |= i13;
            }
            if ((i8 & 74899) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        nd ndVarR10 = r(mVarA, (i8 >> 15) & 14);
                        i8 &= -897;
                        ndVar2 = ndVarR10;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        j9 = de.f13064d;
                    } else {
                        j9 = j7;
                    }
                } else {
                    if (i15 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        nd ndVarR11 = r(mVarA, (i8 >> 15) & 14);
                        i8 &= -897;
                        ndVar2 = ndVarR11;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        j9 = de.f13064d;
                    } else {
                        j9 = j7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-290277409, i8, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
                }
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.f();
                    mVarA.G(objN);
                }
                snapshotStateList = (SnapshotStateList) objN;
                int i113 = i8 & 14;
                if (i113 == 4) {
                }
                objN2 = mVarA.N();
                if (z9) {
                    objN2 = new a(mVar, snapshotStateList, null);
                    mVarA.G(objN2);
                } else {
                    objN2 = new a(mVar, snapshotStateList, null);
                    mVarA.G(objN2);
                }
                Function0.g(mVar, (Function2) objN2, mVarA, i113);
                if (snapshotStateList.isEmpty()) {
                    i14 = 2;
                    jF = x3.k.f(j9, h.h(x3.k.j(j9) / 2), 0.0f, 2, null);
                } else {
                    i14 = 2;
                    jF = j9;
                }
                l3.a(androidx.compose.foundation.h.c(y0.b(i3.s(eVar2, jF), mVar, false, i14, null), ndVar2.b(z6), vc.i(m1.p0.f18633a.k(), mVarA, 6)), mVarA, 0);
                if (w.P()) {
                    w.X();
                }
                j8 = j9;
            } else {
                mVarA.n();
                j8 = j7;
            }
            ndVar3 = ndVar2;
            z8 = z6;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar8 = eVar2;
                w3VarC.a(new Function2() { // from class: i1.rd
                    public final Object invoke(Object obj, Object obj2) {
                        return wd.i(this.f14874a, mVar, eVar8, ndVar3, z8, j8, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 3072;
        z6 = z5;
        i11 = i7 & 16;
        if (i11 != 0) {
            if ((i6 & 24576) == 0) {
                j7 = j6;
                if (mVarA.x(j7)) {
                    i12 = 16384;
                } else {
                    i12 = 8192;
                }
                i8 |= i12;
            }
            if ((i7 & 32) != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.changed(this)) {
                    i13 = 131072;
                } else {
                    i13 = 65536;
                }
                i8 |= i13;
            }
            if ((i8 & 74899) != 74898) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i15 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        nd ndVarR12 = r(mVarA, (i8 >> 15) & 14);
                        i8 &= -897;
                        ndVar2 = ndVarR12;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        j9 = de.f13064d;
                    } else {
                        j9 = j7;
                    }
                } else {
                    if (i15 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if ((i7 & 4) != 0) {
                        nd ndVarR13 = r(mVarA, (i8 >> 15) & 14);
                        i8 &= -897;
                        ndVar2 = ndVarR13;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if (i11 != 0) {
                        j9 = de.f13064d;
                    } else {
                        j9 = j7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(-290277409, i8, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
                }
                objN = mVarA.N();
                companion = p008n1.m.INSTANCE;
                if (objN == companion.a()) {
                    objN = j4.f();
                    mVarA.G(objN);
                }
                snapshotStateList = (SnapshotStateList) objN;
                int i114 = i8 & 14;
                if (i114 == 4) {
                }
                objN2 = mVarA.N();
                if (z9) {
                    objN2 = new a(mVar, snapshotStateList, null);
                    mVarA.G(objN2);
                } else {
                    objN2 = new a(mVar, snapshotStateList, null);
                    mVarA.G(objN2);
                }
                Function0.g(mVar, (Function2) objN2, mVarA, i114);
                if (snapshotStateList.isEmpty()) {
                    i14 = 2;
                    jF = x3.k.f(j9, h.h(x3.k.j(j9) / 2), 0.0f, 2, null);
                } else {
                    i14 = 2;
                    jF = j9;
                }
                l3.a(androidx.compose.foundation.h.c(y0.b(i3.s(eVar2, jF), mVar, false, i14, null), ndVar2.b(z6), vc.i(m1.p0.f18633a.k(), mVarA, 6)), mVarA, 0);
                if (w.P()) {
                    w.X();
                }
                j8 = j9;
            } else {
                mVarA.n();
                j8 = j7;
            }
            ndVar3 = ndVar2;
            z8 = z6;
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                final androidx.compose.ui.e eVar9 = eVar2;
                w3VarC.a(new Function2() { // from class: i1.rd
                    public final Object invoke(Object obj, Object obj2) {
                        return wd.i(this.f14874a, mVar, eVar9, ndVar3, z8, j8, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 24576;
        j7 = j6;
        if ((i7 & 32) != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA.changed(this)) {
                i13 = 131072;
            } else {
                i13 = 65536;
            }
            i8 |= i13;
        }
        if ((i8 & 74899) != 74898) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i15 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 4) != 0) {
                    nd ndVarR14 = r(mVarA, (i8 >> 15) & 14);
                    i8 &= -897;
                    ndVar2 = ndVarR14;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if (i11 != 0) {
                    j9 = de.f13064d;
                } else {
                    j9 = j7;
                }
            } else {
                if (i15 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if ((i7 & 4) != 0) {
                    nd ndVarR15 = r(mVarA, (i8 >> 15) & 14);
                    i8 &= -897;
                    ndVar2 = ndVarR15;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if (i11 != 0) {
                    j9 = de.f13064d;
                } else {
                    j9 = j7;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(-290277409, i8, -1, "androidx.compose.material3.SliderDefaults.Thumb (Slider.kt:1212)");
            }
            objN = mVarA.N();
            companion = p008n1.m.INSTANCE;
            if (objN == companion.a()) {
                objN = j4.f();
                mVarA.G(objN);
            }
            snapshotStateList = (SnapshotStateList) objN;
            int i115 = i8 & 14;
            if (i115 == 4) {
            }
            objN2 = mVarA.N();
            if (z9) {
                objN2 = new a(mVar, snapshotStateList, null);
                mVarA.G(objN2);
            } else {
                objN2 = new a(mVar, snapshotStateList, null);
                mVarA.G(objN2);
            }
            Function0.g(mVar, (Function2) objN2, mVarA, i115);
            if (snapshotStateList.isEmpty()) {
                i14 = 2;
                jF = x3.k.f(j9, h.h(x3.k.j(j9) / 2), 0.0f, 2, null);
            } else {
                i14 = 2;
                jF = j9;
            }
            l3.a(androidx.compose.foundation.h.c(y0.b(i3.s(eVar2, jF), mVar, false, i14, null), ndVar2.b(z6), vc.i(m1.p0.f18633a.k(), mVarA, 6)), mVarA, 0);
            if (w.P()) {
                w.X();
            }
            j8 = j9;
        } else {
            mVarA.n();
            j8 = j7;
        }
        ndVar3 = ndVar2;
        z8 = z6;
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            final androidx.compose.ui.e eVar10 = eVar2;
            w3VarC.a(new Function2() { // from class: i1.rd
                public final Object invoke(Object obj, Object obj2) {
                    return wd.i(this.f14874a, mVar, eVar10, ndVar3, z8, j8, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x011c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0126  */
    /* JADX WARN: Code duplicated, block: B:105:0x0130  */
    /* JADX WARN: Code duplicated, block: B:116:0x014e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x0150  */
    /* JADX WARN: Code duplicated, block: B:119:0x0155  */
    /* JADX WARN: Code duplicated, block: B:122:0x015b  */
    /* JADX WARN: Code duplicated, block: B:125:0x016a  */
    /* JADX WARN: Code duplicated, block: B:127:0x0172  */
    /* JADX WARN: Code duplicated, block: B:129:0x0178  */
    /* JADX WARN: Code duplicated, block: B:135:0x0187  */
    /* JADX WARN: Code duplicated, block: B:138:0x0191  */
    /* JADX WARN: Code duplicated, block: B:140:0x0199  */
    /* JADX WARN: Code duplicated, block: B:143:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:145:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:147:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:151:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:155:0x01de  */
    /* JADX WARN: Code duplicated, block: B:158:0x0226  */
    /* JADX WARN: Code duplicated, block: B:159:0x022a  */
    /* JADX WARN: Code duplicated, block: B:162:0x023b  */
    /* JADX WARN: Code duplicated, block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0051  */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0086  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0100  */
    /* JADX WARN: Code duplicated, block: B:94:0x0106  */
    /* JADX WARN: Code duplicated, block: B:95:0x0109  */
    /* JADX WARN: Code duplicated, block: B:99:0x0119  */
    public final void j(@NotNull final he heVar, @Nullable androidx.compose.ui.e eVar, boolean z5, @Nullable nd ndVar, @Nullable Function2<? super f, ? super e, Unit> function2, @Nullable Function3<? super f, ? super e, ? super i0, Unit> function3, float f6, float f7, @Nullable p008n1.m mVar, final int i6, final int i7) {
        int i8;
        androidx.compose.ui.e eVar2;
        int i9;
        final boolean z6;
        int i10;
        final nd ndVar2;
        Function2<? super f, ? super e, Unit> function4;
        int i11;
        int i12;
        int i13;
        final float f8;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z7;
        final Function3<? super f, ? super e, ? super i0, Unit> function5;
        final androidx.compose.ui.e eVar3;
        final boolean z8;
        final nd ndVar3;
        final Function2<? super f, ? super e, Unit> function6;
        final float f9;
        w3 w3VarC;
        Function3<? super f, ? super e, ? super i0, Unit> function7;
        int i18;
        Object objN;
        boolean z9;
        Object objN2;
        p008n1.m mVarA = mVar.A(49984771);
        if ((i7 & 1) != 0) {
            i8 = i6 | 6;
        } else if ((i6 & 6) == 0) {
            i8 = (mVarA.P(heVar) ? 4 : 2) | i6;
        } else {
            i8 = i6;
        }
        int i19 = i7 & 2;
        if (i19 == 0) {
            if ((i6 & 48) == 0) {
                eVar2 = eVar;
                i8 |= mVarA.changed(eVar2) ? 32 : 16;
            }
            i9 = i7 & 4;
            if (i9 != 0) {
                if ((i6 & 384) == 0) {
                    z6 = z5;
                    if (mVarA.t(z6)) {
                        i10 = 256;
                    } else {
                        i10 = 128;
                    }
                    i8 |= i10;
                }
                if ((i6 & 3072) == 0) {
                    if ((i7 & 8) == 0) {
                        ndVar2 = ndVar;
                        int i20 = mVarA.changed(ndVar2) ? 2048 : 1024;
                        i8 |= i20;
                    } else {
                        ndVar2 = ndVar;
                    }
                    i8 |= i20;
                } else {
                    ndVar2 = ndVar;
                }
                if ((i6 & 24576) == 0) {
                    if ((i7 & 16) == 0) {
                        function4 = function2;
                        int i21 = mVarA.P(function4) ? 16384 : 8192;
                        i8 |= i21;
                    } else {
                        function4 = function2;
                    }
                    i8 |= i21;
                } else {
                    function4 = function2;
                }
                i11 = i7 & 32;
                if (i11 != 0) {
                    i8 |= 196608;
                } else if ((i6 & 196608) == 0) {
                    if (mVarA.P(function3)) {
                        i12 = 131072;
                    } else {
                        i12 = 65536;
                    }
                    i8 |= i12;
                }
                i13 = i7 & 64;
                if (i13 != 0) {
                    i8 |= 1572864;
                    f8 = f6;
                } else {
                    f8 = f6;
                    if ((i6 & 1572864) == 0) {
                        if (mVarA.u(f8)) {
                            i14 = 1048576;
                        } else {
                            i14 = 524288;
                        }
                        i8 |= i14;
                    }
                }
                i15 = i7 & 128;
                if (i15 != 0) {
                    i8 |= 12582912;
                } else if ((i6 & 12582912) == 0) {
                    if (mVarA.u(f7)) {
                        i16 = 8388608;
                    } else {
                        i16 = 4194304;
                    }
                    i8 |= i16;
                }
                if ((i7 & 256) != 0) {
                    i8 |= 100663296;
                } else if ((i6 & 100663296) == 0) {
                    if (mVarA.changed(this)) {
                        i17 = 67108864;
                    } else {
                        i17 = 33554432;
                    }
                    i8 |= i17;
                }
                if ((38347923 & i8) != 38347922) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (mVarA.e(z7, i8 & 1)) {
                    mVarA.Q();
                    if ((i6 & 1) != 0 || mVarA.p()) {
                        if (i19 != 0) {
                            eVar2 = androidx.compose.ui.e.INSTANCE;
                        }
                        if (i9 != 0) {
                            z6 = true;
                        }
                        if ((i7 & 8) != 0) {
                            nd ndVarR = r(mVarA, (i8 >> 24) & 14);
                            i8 &= -7169;
                            ndVar2 = ndVarR;
                        }
                        if ((i7 & 16) != 0) {
                            z9 = ((((i8 & 7168) ^ 3072) <= 2048 && mVarA.changed(ndVar2)) || (i8 & 3072) == 2048) | ((i8 & 896) == 256);
                            objN2 = mVarA.N();
                            if (z9 || objN2 == p008n1.m.INSTANCE.a()) {
                                objN2 = new Function2() { // from class: i1.pd
                                    public final Object invoke(Object obj, Object obj2) {
                                        return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                                    }
                                };
                                mVarA.G(objN2);
                            }
                            function4 = (Function2) objN2;
                            i8 = (-57345) & i8;
                        }
                        if (i11 != 0) {
                            objN = mVarA.N();
                            if (objN == p008n1.m.INSTANCE.a()) {
                                objN = b.f15597a;
                                mVarA.G(objN);
                            }
                            function7 = (Function3) objN;
                        } else {
                            function7 = function3;
                        }
                        if (i13 != 0) {
                            f8 = de.f13066f;
                        }
                        if (i15 != 0) {
                            function5 = function7;
                            i18 = i8;
                            z8 = z6;
                            ndVar3 = ndVar2;
                            f9 = de.f13067g;
                        } else {
                            function5 = function7;
                        }
                        mVarA.H();
                        if (w.P()) {
                            w.Y(49984771, i18, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1446)");
                        }
                        int i22 = i18 << 3;
                        eVar3 = eVar2;
                        function6 = function4;
                        k(heVar, h.INSTANCE.c(), eVar3, z8, ndVar3, function6, function5, f8, f9, false, false, mVarA, (i18 & 14) | 805306416 | (i22 & 896) | (i22 & 7168) | (57344 & i22) | (458752 & i22) | (3670016 & i22) | (29360128 & i22) | (i22 & 234881024), ((i18 >> 21) & 112) | 6);
                        if (w.P()) {
                            w.X();
                        }
                    } else {
                        mVarA.n();
                        if ((i7 & 8) != 0) {
                            i8 &= -7169;
                        }
                        if ((i7 & 16) != 0) {
                            i8 &= -57345;
                        }
                        function5 = function3;
                    }
                    i18 = i8;
                    z8 = z6;
                    ndVar3 = ndVar2;
                    f9 = f7;
                    mVarA.H();
                    if (w.P()) {
                        w.Y(49984771, i18, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1446)");
                    }
                    int i23 = i18 << 3;
                    eVar3 = eVar2;
                    function6 = function4;
                    k(heVar, h.INSTANCE.c(), eVar3, z8, ndVar3, function6, function5, f8, f9, false, false, mVarA, (i18 & 14) | 805306416 | (i23 & 896) | (i23 & 7168) | (57344 & i23) | (458752 & i23) | (3670016 & i23) | (29360128 & i23) | (i23 & 234881024), ((i18 >> 21) & 112) | 6);
                    if (w.P()) {
                        w.X();
                    }
                } else {
                    mVarA.n();
                    function5 = function3;
                    eVar3 = eVar2;
                    z8 = z6;
                    ndVar3 = ndVar2;
                    function6 = function4;
                    f9 = f7;
                }
                w3VarC = mVarA.C();
                if (w3VarC != null) {
                    w3VarC.a(new Function2() { // from class: i1.qd
                        public final Object invoke(Object obj, Object obj2) {
                            return wd.q(this.f14642a, heVar, eVar3, z8, ndVar3, function6, function5, f8, f9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i8 |= 384;
            z6 = z5;
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    ndVar2 = ndVar;
                    if (mVarA.changed(ndVar2)) {
                    }
                    i8 |= i20;
                } else {
                    ndVar2 = ndVar;
                }
                i8 |= i20;
            } else {
                ndVar2 = ndVar;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    function4 = function2;
                    if (mVarA.P(function4)) {
                    }
                    i8 |= i21;
                } else {
                    function4 = function2;
                }
                i8 |= i21;
            } else {
                function4 = function2;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.P(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
                f8 = f6;
            } else {
                f8 = f6;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.u(f8)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.u(f7)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.changed(this)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        nd ndVarR2 = r(mVarA, (i8 >> 24) & 14);
                        i8 &= -7169;
                        ndVar2 = ndVarR2;
                    }
                    if ((i7 & 16) != 0) {
                        z9 = ((((i8 & 7168) ^ 3072) <= 2048 && mVarA.changed(ndVar2)) || (i8 & 3072) == 2048) | ((i8 & 896) == 256);
                        objN2 = mVarA.N();
                        if (z9) {
                            objN2 = new Function2() { // from class: i1.pd
                                public final Object invoke(Object obj, Object obj2) {
                                    return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function2() { // from class: i1.pd
                                public final Object invoke(Object obj, Object obj2) {
                                    return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function4 = (Function2) objN2;
                        i8 = (-57345) & i8;
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f15597a;
                            mVarA.G(objN);
                        }
                        function7 = (Function3) objN;
                    } else {
                        function7 = function3;
                    }
                    if (i13 != 0) {
                        f8 = de.f13066f;
                    }
                    if (i15 != 0) {
                        function5 = function7;
                        i18 = i8;
                        z8 = z6;
                        ndVar3 = ndVar2;
                        f9 = de.f13067g;
                    } else {
                        function5 = function7;
                        i18 = i8;
                        z8 = z6;
                        ndVar3 = ndVar2;
                        f9 = f7;
                    }
                } else {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        nd ndVarR3 = r(mVarA, (i8 >> 24) & 14);
                        i8 &= -7169;
                        ndVar2 = ndVarR3;
                    }
                    if ((i7 & 16) != 0) {
                        z9 = ((((i8 & 7168) ^ 3072) <= 2048 && mVarA.changed(ndVar2)) || (i8 & 3072) == 2048) | ((i8 & 896) == 256);
                        objN2 = mVarA.N();
                        if (z9) {
                            objN2 = new Function2() { // from class: i1.pd
                                public final Object invoke(Object obj, Object obj2) {
                                    return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function2() { // from class: i1.pd
                                public final Object invoke(Object obj, Object obj2) {
                                    return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function4 = (Function2) objN2;
                        i8 = (-57345) & i8;
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f15597a;
                            mVarA.G(objN);
                        }
                        function7 = (Function3) objN;
                    } else {
                        function7 = function3;
                    }
                    if (i13 != 0) {
                        f8 = de.f13066f;
                    }
                    if (i15 != 0) {
                        function5 = function7;
                        i18 = i8;
                        z8 = z6;
                        ndVar3 = ndVar2;
                        f9 = de.f13067g;
                    } else {
                        function5 = function7;
                        i18 = i8;
                        z8 = z6;
                        ndVar3 = ndVar2;
                        f9 = f7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(49984771, i18, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1446)");
                }
                int i24 = i18 << 3;
                eVar3 = eVar2;
                function6 = function4;
                k(heVar, h.INSTANCE.c(), eVar3, z8, ndVar3, function6, function5, f8, f9, false, false, mVarA, (i18 & 14) | 805306416 | (i24 & 896) | (i24 & 7168) | (57344 & i24) | (458752 & i24) | (3670016 & i24) | (29360128 & i24) | (i24 & 234881024), ((i18 >> 21) & 112) | 6);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                function5 = function3;
                eVar3 = eVar2;
                z8 = z6;
                ndVar3 = ndVar2;
                function6 = function4;
                f9 = f7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.qd
                    public final Object invoke(Object obj, Object obj2) {
                        return wd.q(this.f14642a, heVar, eVar3, z8, ndVar3, function6, function5, f8, f9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 48;
        eVar2 = eVar;
        i9 = i7 & 4;
        if (i9 != 0) {
            if ((i6 & 384) == 0) {
                z6 = z5;
                if (mVarA.t(z6)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i8 |= i10;
            }
            if ((i6 & 3072) == 0) {
                if ((i7 & 8) == 0) {
                    ndVar2 = ndVar;
                    if (mVarA.changed(ndVar2)) {
                    }
                    i8 |= i20;
                } else {
                    ndVar2 = ndVar;
                }
                i8 |= i20;
            } else {
                ndVar2 = ndVar;
            }
            if ((i6 & 24576) == 0) {
                if ((i7 & 16) == 0) {
                    function4 = function2;
                    if (mVarA.P(function4)) {
                    }
                    i8 |= i21;
                } else {
                    function4 = function2;
                }
                i8 |= i21;
            } else {
                function4 = function2;
            }
            i11 = i7 & 32;
            if (i11 != 0) {
                i8 |= 196608;
            } else if ((i6 & 196608) == 0) {
                if (mVarA.P(function3)) {
                    i12 = 131072;
                } else {
                    i12 = 65536;
                }
                i8 |= i12;
            }
            i13 = i7 & 64;
            if (i13 != 0) {
                i8 |= 1572864;
                f8 = f6;
            } else {
                f8 = f6;
                if ((i6 & 1572864) == 0) {
                    if (mVarA.u(f8)) {
                        i14 = 1048576;
                    } else {
                        i14 = 524288;
                    }
                    i8 |= i14;
                }
            }
            i15 = i7 & 128;
            if (i15 != 0) {
                i8 |= 12582912;
            } else if ((i6 & 12582912) == 0) {
                if (mVarA.u(f7)) {
                    i16 = 8388608;
                } else {
                    i16 = 4194304;
                }
                i8 |= i16;
            }
            if ((i7 & 256) != 0) {
                i8 |= 100663296;
            } else if ((i6 & 100663296) == 0) {
                if (mVarA.changed(this)) {
                    i17 = 67108864;
                } else {
                    i17 = 33554432;
                }
                i8 |= i17;
            }
            if ((38347923 & i8) != 38347922) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (mVarA.e(z7, i8 & 1)) {
                mVarA.Q();
                if ((i6 & 1) != 0) {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        nd ndVarR4 = r(mVarA, (i8 >> 24) & 14);
                        i8 &= -7169;
                        ndVar2 = ndVarR4;
                    }
                    if ((i7 & 16) != 0) {
                        z9 = ((((i8 & 7168) ^ 3072) <= 2048 && mVarA.changed(ndVar2)) || (i8 & 3072) == 2048) | ((i8 & 896) == 256);
                        objN2 = mVarA.N();
                        if (z9) {
                            objN2 = new Function2() { // from class: i1.pd
                                public final Object invoke(Object obj, Object obj2) {
                                    return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function2() { // from class: i1.pd
                                public final Object invoke(Object obj, Object obj2) {
                                    return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function4 = (Function2) objN2;
                        i8 = (-57345) & i8;
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f15597a;
                            mVarA.G(objN);
                        }
                        function7 = (Function3) objN;
                    } else {
                        function7 = function3;
                    }
                    if (i13 != 0) {
                        f8 = de.f13066f;
                    }
                    if (i15 != 0) {
                        function5 = function7;
                        i18 = i8;
                        z8 = z6;
                        ndVar3 = ndVar2;
                        f9 = de.f13067g;
                    } else {
                        function5 = function7;
                        i18 = i8;
                        z8 = z6;
                        ndVar3 = ndVar2;
                        f9 = f7;
                    }
                } else {
                    if (i19 != 0) {
                        eVar2 = androidx.compose.ui.e.INSTANCE;
                    }
                    if (i9 != 0) {
                        z6 = true;
                    }
                    if ((i7 & 8) != 0) {
                        nd ndVarR5 = r(mVarA, (i8 >> 24) & 14);
                        i8 &= -7169;
                        ndVar2 = ndVarR5;
                    }
                    if ((i7 & 16) != 0) {
                        z9 = ((((i8 & 7168) ^ 3072) <= 2048 && mVarA.changed(ndVar2)) || (i8 & 3072) == 2048) | ((i8 & 896) == 256);
                        objN2 = mVarA.N();
                        if (z9) {
                            objN2 = new Function2() { // from class: i1.pd
                                public final Object invoke(Object obj, Object obj2) {
                                    return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                                }
                            };
                            mVarA.G(objN2);
                        } else {
                            objN2 = new Function2() { // from class: i1.pd
                                public final Object invoke(Object obj, Object obj2) {
                                    return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                                }
                            };
                            mVarA.G(objN2);
                        }
                        function4 = (Function2) objN2;
                        i8 = (-57345) & i8;
                    }
                    if (i11 != 0) {
                        objN = mVarA.N();
                        if (objN == p008n1.m.INSTANCE.a()) {
                            objN = b.f15597a;
                            mVarA.G(objN);
                        }
                        function7 = (Function3) objN;
                    } else {
                        function7 = function3;
                    }
                    if (i13 != 0) {
                        f8 = de.f13066f;
                    }
                    if (i15 != 0) {
                        function5 = function7;
                        i18 = i8;
                        z8 = z6;
                        ndVar3 = ndVar2;
                        f9 = de.f13067g;
                    } else {
                        function5 = function7;
                        i18 = i8;
                        z8 = z6;
                        ndVar3 = ndVar2;
                        f9 = f7;
                    }
                }
                mVarA.H();
                if (w.P()) {
                    w.Y(49984771, i18, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1446)");
                }
                int i25 = i18 << 3;
                eVar3 = eVar2;
                function6 = function4;
                k(heVar, h.INSTANCE.c(), eVar3, z8, ndVar3, function6, function5, f8, f9, false, false, mVarA, (i18 & 14) | 805306416 | (i25 & 896) | (i25 & 7168) | (57344 & i25) | (458752 & i25) | (3670016 & i25) | (29360128 & i25) | (i25 & 234881024), ((i18 >> 21) & 112) | 6);
                if (w.P()) {
                    w.X();
                }
            } else {
                mVarA.n();
                function5 = function3;
                eVar3 = eVar2;
                z8 = z6;
                ndVar3 = ndVar2;
                function6 = function4;
                f9 = f7;
            }
            w3VarC = mVarA.C();
            if (w3VarC != null) {
                w3VarC.a(new Function2() { // from class: i1.qd
                    public final Object invoke(Object obj, Object obj2) {
                        return wd.q(this.f14642a, heVar, eVar3, z8, ndVar3, function6, function5, f8, f9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i8 |= 384;
        z6 = z5;
        if ((i6 & 3072) == 0) {
            if ((i7 & 8) == 0) {
                ndVar2 = ndVar;
                if (mVarA.changed(ndVar2)) {
                }
                i8 |= i20;
            } else {
                ndVar2 = ndVar;
            }
            i8 |= i20;
        } else {
            ndVar2 = ndVar;
        }
        if ((i6 & 24576) == 0) {
            if ((i7 & 16) == 0) {
                function4 = function2;
                if (mVarA.P(function4)) {
                }
                i8 |= i21;
            } else {
                function4 = function2;
            }
            i8 |= i21;
        } else {
            function4 = function2;
        }
        i11 = i7 & 32;
        if (i11 != 0) {
            i8 |= 196608;
        } else if ((i6 & 196608) == 0) {
            if (mVarA.P(function3)) {
                i12 = 131072;
            } else {
                i12 = 65536;
            }
            i8 |= i12;
        }
        i13 = i7 & 64;
        if (i13 != 0) {
            i8 |= 1572864;
            f8 = f6;
        } else {
            f8 = f6;
            if ((i6 & 1572864) == 0) {
                if (mVarA.u(f8)) {
                    i14 = 1048576;
                } else {
                    i14 = 524288;
                }
                i8 |= i14;
            }
        }
        i15 = i7 & 128;
        if (i15 != 0) {
            i8 |= 12582912;
        } else if ((i6 & 12582912) == 0) {
            if (mVarA.u(f7)) {
                i16 = 8388608;
            } else {
                i16 = 4194304;
            }
            i8 |= i16;
        }
        if ((i7 & 256) != 0) {
            i8 |= 100663296;
        } else if ((i6 & 100663296) == 0) {
            if (mVarA.changed(this)) {
                i17 = 67108864;
            } else {
                i17 = 33554432;
            }
            i8 |= i17;
        }
        if ((38347923 & i8) != 38347922) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (mVarA.e(z7, i8 & 1)) {
            mVarA.Q();
            if ((i6 & 1) != 0) {
                if (i19 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 8) != 0) {
                    nd ndVarR6 = r(mVarA, (i8 >> 24) & 14);
                    i8 &= -7169;
                    ndVar2 = ndVarR6;
                }
                if ((i7 & 16) != 0) {
                    z9 = ((((i8 & 7168) ^ 3072) <= 2048 && mVarA.changed(ndVar2)) || (i8 & 3072) == 2048) | ((i8 & 896) == 256);
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new Function2() { // from class: i1.pd
                            public final Object invoke(Object obj, Object obj2) {
                                return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function2() { // from class: i1.pd
                            public final Object invoke(Object obj, Object obj2) {
                                return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function4 = (Function2) objN2;
                    i8 = (-57345) & i8;
                }
                if (i11 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = b.f15597a;
                        mVarA.G(objN);
                    }
                    function7 = (Function3) objN;
                } else {
                    function7 = function3;
                }
                if (i13 != 0) {
                    f8 = de.f13066f;
                }
                if (i15 != 0) {
                    function5 = function7;
                    i18 = i8;
                    z8 = z6;
                    ndVar3 = ndVar2;
                    f9 = de.f13067g;
                } else {
                    function5 = function7;
                    i18 = i8;
                    z8 = z6;
                    ndVar3 = ndVar2;
                    f9 = f7;
                }
            } else {
                if (i19 != 0) {
                    eVar2 = androidx.compose.ui.e.INSTANCE;
                }
                if (i9 != 0) {
                    z6 = true;
                }
                if ((i7 & 8) != 0) {
                    nd ndVarR7 = r(mVarA, (i8 >> 24) & 14);
                    i8 &= -7169;
                    ndVar2 = ndVarR7;
                }
                if ((i7 & 16) != 0) {
                    z9 = ((((i8 & 7168) ^ 3072) <= 2048 && mVarA.changed(ndVar2)) || (i8 & 3072) == 2048) | ((i8 & 896) == 256);
                    objN2 = mVarA.N();
                    if (z9) {
                        objN2 = new Function2() { // from class: i1.pd
                            public final Object invoke(Object obj, Object obj2) {
                                return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                            }
                        };
                        mVarA.G(objN2);
                    } else {
                        objN2 = new Function2() { // from class: i1.pd
                            public final Object invoke(Object obj, Object obj2) {
                                return wd.p(ndVar2, z6, (f) obj, (e) obj2);
                            }
                        };
                        mVarA.G(objN2);
                    }
                    function4 = (Function2) objN2;
                    i8 = (-57345) & i8;
                }
                if (i11 != 0) {
                    objN = mVarA.N();
                    if (objN == p008n1.m.INSTANCE.a()) {
                        objN = b.f15597a;
                        mVarA.G(objN);
                    }
                    function7 = (Function3) objN;
                } else {
                    function7 = function3;
                }
                if (i13 != 0) {
                    f8 = de.f13066f;
                }
                if (i15 != 0) {
                    function5 = function7;
                    i18 = i8;
                    z8 = z6;
                    ndVar3 = ndVar2;
                    f9 = de.f13067g;
                } else {
                    function5 = function7;
                    i18 = i8;
                    z8 = z6;
                    ndVar3 = ndVar2;
                    f9 = f7;
                }
            }
            mVarA.H();
            if (w.P()) {
                w.Y(49984771, i18, -1, "androidx.compose.material3.SliderDefaults.Track (Slider.kt:1446)");
            }
            int i26 = i18 << 3;
            eVar3 = eVar2;
            function6 = function4;
            k(heVar, h.INSTANCE.c(), eVar3, z8, ndVar3, function6, function5, f8, f9, false, false, mVarA, (i18 & 14) | 805306416 | (i26 & 896) | (i26 & 7168) | (57344 & i26) | (458752 & i26) | (3670016 & i26) | (29360128 & i26) | (i26 & 234881024), ((i18 >> 21) & 112) | 6);
            if (w.P()) {
                w.X();
            }
        } else {
            mVarA.n();
            function5 = function3;
            eVar3 = eVar2;
            z8 = z6;
            ndVar3 = ndVar2;
            function6 = function4;
            f9 = f7;
        }
        w3VarC = mVarA.C();
        if (w3VarC != null) {
            w3VarC.a(new Function2() { // from class: i1.qd
                public final Object invoke(Object obj, Object obj2) {
                    return wd.q(this.f14642a, heVar, eVar3, z8, ndVar3, function6, function5, f8, f9, i6, i7, (p008n1.m) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final nd r(@Nullable p008n1.m mVar, int i6) {
        if (w.P()) {
            w.Y(1376295968, i6, -1, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:1107)");
        }
        nd ndVarW = w(z7.f15925a.a(mVar, 6));
        if (w.P()) {
            w.X();
        }
        return ndVarW;
    }

    @NotNull
    public final nd s(long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, @Nullable p008n1.m mVar, int i6, int i7, int i8) {
        long j16 = (i8 & 1) != 0 ? i0.INSTANCE.j() : j6;
        long j17 = (i8 & 2) != 0 ? i0.INSTANCE.j() : j7;
        long j18 = (i8 & 4) != 0 ? i0.INSTANCE.j() : j8;
        long j19 = (i8 & 8) != 0 ? i0.INSTANCE.j() : j9;
        long j20 = (i8 & 16) != 0 ? i0.INSTANCE.j() : j10;
        long j21 = (i8 & 32) != 0 ? i0.INSTANCE.j() : j11;
        long j22 = (i8 & 64) != 0 ? i0.INSTANCE.j() : j12;
        long j23 = (i8 & 128) != 0 ? i0.INSTANCE.j() : j13;
        long j24 = j16;
        long j25 = (i8 & 256) != 0 ? i0.INSTANCE.j() : j14;
        long j26 = (i8 & 512) != 0 ? i0.INSTANCE.j() : j15;
        if (w.P()) {
            w.Y(885588574, i6, i7, "androidx.compose.material3.SliderDefaults.colors (Slider.kt:1149)");
        }
        nd ndVarA = w(z7.f15925a.a(mVar, 6)).a(j24, j17, j18, j19, j20, j21, j22, j23, j25, j26);
        if (w.P()) {
            w.X();
        }
        return ndVarA;
    }

    public final void t(@NotNull f fVar, long j6, float f6, long j7) {
        f.i0(fVar, j7, fVar.T1(f6) / 2.0f, j6, 0.0f, null, null, 0, 120, null);
    }

    @NotNull
    public final nd w(@NotNull ColorScheme colorScheme) {
        nd defaultSliderColorsCached = colorScheme.getDefaultSliderColorsCached();
        if (defaultSliderColorsCached != null) {
            return defaultSliderColorsCached;
        }
        m1.p0 p0Var = m1.p0.f18633a;
        nd ndVar = new nd(h2.l(colorScheme, p0Var.i()), h2.l(colorScheme, p0Var.b()), h2.l(colorScheme, p0Var.m()), h2.l(colorScheme, p0Var.m()), h2.l(colorScheme, p0Var.b()), k0.g(i0.q(h2.l(colorScheme, p0Var.e()), p0Var.f(), 0.0f, 0.0f, 0.0f, 14, null), colorScheme.getSurface()), i0.q(h2.l(colorScheme, p0Var.c()), p0Var.d(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, p0Var.g()), p0Var.h(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, p0Var.g()), p0Var.h(), 0.0f, 0.0f, 0.0f, 14, null), i0.q(h2.l(colorScheme, p0Var.c()), p0Var.d(), 0.0f, 0.0f, 0.0f, 14, null), null);
        colorScheme.A0(ndVar);
        return ndVar;
    }

    public final float x() {
        return TickSize;
    }
}
